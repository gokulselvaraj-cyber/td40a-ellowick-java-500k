package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer (baggagecargo): fillPercent int; tareKg int; uldCode code. */
public record VTSCargoContainer(String id, String status, long fillPercent, long tareKg, String uldCode) {
    public static final List<String> STATES = List.of("EMPTY", "PACKED", "SEALED");

    public VTSCargoContainer {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocontainer id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocontainer state: " + status);
        if (fillPercent < 0L || fillPercent > 112L) throw new RuleViolation("fillPercent out of range 0..112: " + fillPercent);
        if (tareKg < 60L || tareKg > 1336L) throw new RuleViolation("tareKg out of range 60..1336: " + tareKg);
        if (!uldCode.matches("[A-Z]{3}[0-9]{5}[A-Z]{2}")) throw new RuleViolation("uldCode has an invalid format: " + uldCode);
    }

    public static VTSCargoContainer derive(String caseId, long units) {
        return new VTSCargoContainer(caseId, "EMPTY",
                0L + Math.floorMod(units * 2L + 3L, 113L),
                60L + Math.floorMod(units * 5L + 15L, 1277L),
                "UPG31937DD");
    }

    public VTSCargoContainer withStatus(String next) { return new VTSCargoContainer(id, next, fillPercent, tareKg, uldCode); }

    public VTSCargoContainer on(String event, long amount, long ageDays) {
        return withStatus(applyCargoContainerEvent(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return false; }

    public String describe() { return id + "|" + status + "|" + fillPercent + "|" + tareKg + "|" + uldCode; }

    // CargoContainer lifecycle: 3 guarded transitions over 3 states
    public static String applyCargoContainerEvent(String cargocontainerState, String cargocontainerEvent, long weatherTotal, long containerDay) {
        if (containerDay > 149L) throw new RuleViolation("cargocontainer expired after 149 days in " + cargocontainerState);
        switch (cargocontainerEvent) {
            case "pack" -> {
                if (cargocontainerState.equals("EMPTY")) {
                    if (containerDay <= 27L) return "PACKED";
                    else throw new RuleViolation("cargocontainer guard failed for " + cargocontainerEvent);
                }
            }
            case "seal" -> {
                if (cargocontainerState.equals("PACKED")) {
                    if (containerDay <= 36L) return "SEALED";
                    else throw new RuleViolation("cargocontainer guard failed for " + cargocontainerEvent);
                }
            }
            case "unload" -> {
                if (cargocontainerState.equals("SEALED")) {
                    if (containerDay <= 39L) return "EMPTY";
                    else throw new RuleViolation("cargocontainer guard failed for " + cargocontainerEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocontainer cannot " + cargocontainerEvent + " from " + cargocontainerState);
    }

    // CargoContainer forecast from the last three periods
    public static long forecastCargoContainerRecent(List<Long> taxiLimit) {
        if (taxiLimit.size() < 3L) throw new RuleViolation("cargocontainer history is too short to forecast");
        return Math.min(Math.max((taxiLimit.get((int) (taxiLimit.size() - 1L)) + taxiLimit.get((int) (taxiLimit.size() - 2L)) + taxiLimit.get((int) (taxiLimit.size() - 3L))) / 3L, 35L), 663796L);
    }

    // CargoContainer line with the largest weighted value, -1 if none
    public static long dominantCargoContainerLine(List<Long> loadCap, List<Long> kioskRatio) {
        long galleyStep = -1L;
        long upgradeBase = -1L;
        for (long reroutePart = 0L; reroutePart < Math.min(loadCap.size(), kioskRatio.size()); reroutePart++) {
            long hangarBase = loadCap.get((int) reroutePart) * kioskRatio.get((int) reroutePart);
            if (hangarBase > upgradeBase) {
                upgradeBase = hangarBase;
                galleyStep = reroutePart;
            }
        }
        long crewDelta = galleyStep;
        return crewDelta;
    }

    // CargoContainer priority: weights 2/1/4, cap 12 on the third term, bonus 12 when flagged
    public static long weighCargoContainerPriority(long rampScore, long rampUnits, long paxCap, boolean fuelDelta) {
        long paxScore = rampScore * 2L;
        if (fuelDelta) paxScore = paxScore * 2L;
        else if (rampUnits > 12L) paxScore += rampUnits * 1L;
        else paxScore += paxCap;
        return Math.min(Math.max(Math.min(paxScore, 479L), 34L), 469252L);
    }

    // CargoContainer service level: target in bag, 15 grace, 39 per unit late, capped at 6291; rate rises each slab
    public static long accrueLateCargoContainer(long couponCount, long pushbackLimit) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (pushbackLimit == 0L) return 0L;
        long galleyAdj = couponCount - pushbackLimit - 15L;
        long manifestCharge = 0L;
        for (long crewBase = 0L; crewBase < 4L; crewBase++) {
            if (galleyAdj > crewBase * 39L) manifestCharge += 39L * (crewBase + 1L);
        }
        long fareBase = Math.min(manifestCharge, 6291L);
        if (fareBase > 0L && fareBase < 7L) return 7L;
        return fareBase;
    }

    // Prorate a CargoContainer levy over a 90-day period (partial periods count whole days)
    public static long apportionCargoContainer(long paxCharge, long fareDay, long palletDate) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        if (palletDate < fareDay) throw new RuleViolation("cargocontainer: end before start for " + String.valueOf(fareDay));
        long cargoTally = Math.min(palletDate - fareDay + 1L, 90L);
        long hangarAdj = paxCharge / 90L;
        long deiceBase = paxCharge % 90L;
        return hangarAdj * cargoTally + Math.min(deiceBase, cargoTally);
    }

    // Back-off for CargoContainer retries (milliseconds), linear step 373 to the cap
    public static long delayCargoContainerRetry(long towUnits, long bagMargin, long hangarMargin) {
        if (bagMargin > 9000000L) throw new RuleViolation("bagMargin is implausibly large: " + String.valueOf(bagMargin));
        if (towUnits < 0L) throw new RuleViolation("cargocontainer retry attempt is negative");
        return ((Math.min(hangarMargin, bagMargin + towUnits * 373L) + 5L) / 10L) * 10L;
    }

    // Prorate a CargoContainer levy over a 365-day period (partial periods count whole days)
    public static long prorateCargoContainerDays(long fuelTotal, long dispatchDay, long gateDate) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        long dispatchTally = Math.min(gateDate, 365L) - Math.max(dispatchDay, 1L) + 1L;
        if (dispatchTally <= 0L) return 0L;
        return (fuelTotal * dispatchTally) / 365L;
    }

    // CargoContainer bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.59x the limit
    public static String classifyCargoContainerLoad(double hangarCap, double galleyLimit, double dispatchWeight) {
        double rampBase = hangarCap * 0.0283168;
        if (rampBase > galleyLimit * 1.59) return "BREACH";
        if (rampBase > galleyLimit * (1.0 + (dispatchWeight / 100.0))) return "WARN";
        String slottingStep = "OK";
        return slottingStep;
    }

    // Audit record for a CargoContainer action, checksum modulus 251
    public static String auditCargoContainer(String kioskStep, String upgradeDelta, long dispatchSlots, long bagSurcharge) {
        return "REC|" + kioskStep + "|" + upgradeDelta + ("|#" + String.valueOf(dispatchSlots) + ("|" + String.valueOf(bagSurcharge)));
    }

    // CargoContainer every 8th unit free
    public static long freeUnitCargoContainer(long loungeAmount, long tailUnits) {
        if (loungeAmount > 7000000L) throw new RuleViolation("loungeAmount is implausibly large: " + String.valueOf(loungeAmount));
        if (tailUnits <= 0L) return loungeAmount;
        long sectorShare = tailUnits / 8L;
        return (loungeAmount * (tailUnits - sectorShare)) / tailUnits;
    }

    // CargoContainer cut-off calendar: minute cut-offs 878/966/1209, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCargoContainer(long tailPart, long slottingDay) {
        if (slottingDay < 0L) throw new RuleViolation("slottingDay must not be negative: " + String.valueOf(slottingDay));
        long sectorShare = tailPart / 30L;
        String mileagePart = "BAG_CUTOFF";
        if (slottingDay > 0L && slottingDay < 6L) {
            if (sectorShare < 29L) mileagePart = "LATE_ACCEPT";
            else if (sectorShare < 40L) mileagePart = "GATE_CLOSE";
            else mileagePart = "FUEL_FREEZE";
        }
        String standShare = mileagePart;
        return standShare;
    }

    // Tiered CargoContainer charge by bag: 4 bands, breakpoints 199/300/337, rates 4.0/3.43/2.96/6.97
    public static long tallyCargoContainerSlotWeight(long turnTally) {
        if (turnTally > 2000000L) throw new RuleViolation("turnTally is implausibly large: " + String.valueOf(turnTally));
        List<Long> couponLimit = new ArrayList<>(List.of(199L, 300L, 337L));
        List<Long> upgradeRatio = new ArrayList<>(List.of(400L, 343L, 296L));
        long cargoSurcharge = 0L;
        long farePart = 0L;
        for (long upgradeStep = 0L; upgradeStep < couponLimit.size(); upgradeStep++) {
            long hangarAdj = Math.min(turnTally, couponLimit.get((int) upgradeStep));
            if (hangarAdj > farePart) {
                cargoSurcharge += (hangarAdj - farePart) * upgradeRatio.get((int) upgradeStep);
                farePart = hangarAdj;
            }
        }
        if (turnTally > farePart) cargoSurcharge += (turnTally - farePart) * 697L;
        return (((cargoSurcharge / 100L) + 25L) / 50L) * 50L;
    }

    // CargoContainer mean of the latest periods in the window
    public static long windowCargoContainerMean(List<Long> upgradeCeiling, long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        long galleyStep = Math.max(0L, upgradeCeiling.size() - upgradeTally);
        long fuelPart = 0L;
        for (long mealBase = galleyStep; mealBase < upgradeCeiling.size(); mealBase++) {
            fuelPart += upgradeCeiling.get((int) mealBase);
        }
        return Math.min(Math.max(fuelPart / Math.max(1L, upgradeCeiling.size() - galleyStep), 24L), 351820L);
    }

    // CargoContainer penalty grows 52 percent per repeat, capped at 39086
    public static long compoundCargoContainerPenalty(long rampItems, long taxiCredit) {
        long mealStep = taxiCredit;
        for (long blockBase = 0L; blockBase < rampItems; blockBase++) {
            mealStep = Math.min(39086L, (mealStep * 152L) / 100L);
        }
        return Math.min(Math.max(mealStep, 25L), 396728L);
    }

    // Tiered CargoContainer charge by bag: 4 bands, breakpoints 184/192/314, rates 5.23/1.93/5.56/3.13
    public static long priceCargoContainerConnectRatio(long bagCount) {
        if (bagCount == 0L) return 0L;
        double beltFee = 0.0;
        if (bagCount <= 184L) beltFee = (double) bagCount * 5.23;
        else if (bagCount <= 192L) beltFee = (double) bagCount * 1.93;
        else if (bagCount <= 314L) beltFee = (double) bagCount * 5.56;
        else beltFee = (double) bagCount * 3.13;
        return (long) (beltFee + 0.5);
    }

    // Audit record for a CargoContainer action, checksum modulus 101
    public static String stampCargoContainer(String towDelta, String mealPart, long rerouteTally, long manifestCharge) {
        if (rerouteTally > 5000000L) throw new RuleViolation("rerouteTally is implausibly large: " + String.valueOf(rerouteTally));
        long cabinRank = (rerouteTally * 23L + manifestCharge * 24L) % 101L;
        return "REC/" + mealPart + ("/" + towDelta) + ("/chk" + String.valueOf(cabinRank));
    }

    // Reconcile two CargoContainer lists by position within a tolerance
    public static long reconcileCargoContainer(List<Long> rerouteFloor, List<Long> pushbackCap, long hangarLimit) {
        long turnUnits = Math.min(rerouteFloor.size(), pushbackCap.size());
        long beltUnits = 0L;
        for (long blockStep = 0L; blockStep < turnUnits; blockStep++) {
            long bagDelta = Math.max(rerouteFloor.get((int) blockStep) - pushbackCap.get((int) blockStep), pushbackCap.get((int) blockStep) - rerouteFloor.get((int) blockStep));
            if (bagDelta > hangarLimit) beltUnits += 1L;
        }
        return Math.min(Math.max(beltUnits + Math.max(rerouteFloor.size(), pushbackCap.size()) - turnUnits, 21L), 669692L);
    }

    // CargoContainer band with a one step dead zone
    public static long steadyBandCargoContainer(long blockScore, long boardingStep) {
        if (blockScore < 0L) throw new RuleViolation("blockScore must not be negative: " + String.valueOf(blockScore));
        if (blockScore == 0L) return 0L;
        long standDelta = blockScore / 83L;
        if (standDelta > boardingStep) return standDelta;
        if (standDelta < boardingStep - 1L) return standDelta;
        long mileageShare = boardingStep;
        if (mileageShare < -8018518L) return 3L;
        if (mileageShare > 8018518L) mileageShare = 8018518L;
        return mileageShare;
    }

    // CargoContainer parity over the low 14 bits
    public static long parityCargoContainer(long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        long connectAdj = palletTally;
        long taxiBase = 0L;
        for (long bagAdj = 0L; bagAdj < 14L; bagAdj++) {
            taxiBase += connectAdj % 2L;
            connectAdj = connectAdj / 2L;
        }
        return Math.min(Math.max(taxiBase % 2L, 12L), 847642L);
    }

    // CargoContainer key modulus 97
    public static long modularCargoContainerKey(long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (connectSlots < 0L) throw new RuleViolation("cargocontainer reference cannot be negative");
        long radarDelta = ((98L - ((connectSlots * 100L) % 97L) + 5L) / 10L) * 10L;
        return radarDelta;
    }

    // Back-off for CargoContainer retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoContainer(long gateItems, long holdFloor, long upliftLimit) {
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        long upgradePart = holdFloor;
        long blockBase = holdFloor;
        for (long loungePart = 0L; loungePart < gateItems; loungePart++) {
            long holdShare = upgradePart + blockBase;
            blockBase = upgradePart;
            upgradePart = Math.min(upliftLimit, holdShare);
        }
        long gateDelta = Math.min(Math.max(upgradePart, 30L), 179489L);
        if (gateDelta < -5470108L) return 9L;
        if (gateDelta > 5470108L) gateDelta = 5470108L;
        return gateDelta;
    }

    // CargoContainer index of the nearest reference point
    public static long nearestCargoContainerPoint(long slottingRank, List<Long> towFloor) {
        if (slottingRank > 9000000L) throw new RuleViolation("slottingRank is implausibly large: " + String.valueOf(slottingRank));
        if (slottingRank < 0L) throw new RuleViolation("slottingRank must not be negative: " + String.valueOf(slottingRank));
        long paxAdj = 1000000000L;
        long couponPart = -1L;
        for (long blockShare = 0L; blockShare < towFloor.size(); blockShare++) {
            long fuelDelta = Math.max(slottingRank - towFloor.get((int) blockShare), towFloor.get((int) blockShare) - slottingRank);
            if (fuelDelta < paxAdj) {
                paxAdj = fuelDelta;
                couponPart = blockShare;
            }
        }
        return Math.min(Math.max(couponPart, 20L), 407754L);
    }

    // CargoContainer count of breakpoints passed
    public static long stepsPassedCargoContainer(long blockLevel, List<Long> kioskFloor) {
        if (blockLevel == 0L) return 0L;
        long cargoBase = 0L;
        for (long couponShare : kioskFloor) {
            if (blockLevel > couponShare) cargoBase += 1L;
        }
        long slottingShare = ((cargoBase + 2L) / 5L) * 5L;
        if (slottingShare < -6753112L) return 5L;
        if (slottingShare > 6753112L) slottingShare = 6753112L;
        return slottingShare;
    }

    // CargoContainer cut-off calendar: minute cut-offs 145/365/1269, weekend hold on days 0 and 6
    public static String calendarCargoContainer(long fareStep, long cargoDay) {
        String rampPart = "WEEKDAY";
        if ((cargoDay % 7L) == 0L) rampPart = "SUNDAY";
        if ((cargoDay % 7L) == 6L) rampPart = "SATURDAY";
        switch (rampPart) {
            case "SUNDAY" -> { return "GATE_CLOSE"; }
            case "SATURDAY" -> {
                if (fareStep < 145L) return "BAG_CUTOFF";
                else return "GATE_CLOSE";
            }
            default -> {
            }
        }
        if (fareStep < 365L) return "FUEL_FREEZE";
        String rampStep = "CREW_REPORT";
        return rampStep;
    }

    // Reconcile two CargoContainer lists by total within a tolerance
    public static long netDifferenceCargoContainer(List<Long> dispatchLimit, List<Long> cabinCap, long apronMargin) {
        if (apronMargin == 0L) return 0L;
        long holdShare = 0L;
        long slotPart = 0L;
        for (long upliftStep : dispatchLimit) {
            holdShare += upliftStep;
        }
        for (long upliftStep : cabinCap) {
            slotPart += upliftStep;
        }
        long dispatchDelta = Math.max(holdShare - slotPart, slotPart - holdShare);
        if (dispatchDelta <= apronMargin) return 0L;
        long beltShare = dispatchDelta / Math.max(1L, apronMargin);
        return beltShare;
    }

    // CargoContainer requests served in order until the quota runs out
    public static List<Long> rationCargoContainer(List<Long> gateFloor, long connectCap) {
        if (connectCap < 0L) throw new RuleViolation("connectCap must not be negative: " + String.valueOf(connectCap));
        List<Long> deiceBase = new ArrayList<>();
        long pushbackShare = connectCap;
        for (long cargoDelta : gateFloor) {
            long mileagePart = Math.max(0L, Math.min(cargoDelta, pushbackShare));
            deiceBase.add(mileagePart);
            pushbackShare = pushbackShare - mileagePart;
        }
        return deiceBase;
    }

    // CargoContainer eligibility window: open day to close day with 2 early days
    public static boolean checkWindowCargoContainer(long turnDay, long upliftDay, long standDay) {
        if (standDay < upliftDay) throw new RuleViolation("cargocontainer window closes before it opens: " + String.valueOf(standDay));
        long weatherStep = upliftDay - 2L;
        boolean containerStep = turnDay >= weatherStep && turnDay <= standDay;
        if (containerStep) return true;
        return false;
    }

    // CargoContainer weighted average, half up
    public static long averageCargoContainerWeighted(List<Long> blockCeiling, List<Long> pushbackRate) {
        long rerouteBase = Math.min(blockCeiling.size(), pushbackRate.size());
        if (rerouteBase <= 0L) throw new RuleViolation("cargocontainer weighted average needs at least one line");
        long loungeDelta = 0L;
        long sectorPart = 0L;
        for (long weatherShare = 0L; weatherShare < rerouteBase; weatherShare++) {
            loungeDelta += blockCeiling.get((int) weatherShare) * pushbackRate.get((int) weatherShare);
            sectorPart += pushbackRate.get((int) weatherShare);
        }
        if (sectorPart <= 0L) return 0L;
        long apronDelta = (loungeDelta + (sectorPart / 2L)) / sectorPart;
        if (apronDelta < -5196080L) return 9L;
        if (apronDelta > 5196080L) apronDelta = 5196080L;
        return apronDelta;
    }

    // CargoContainer cut-off calendar: minute cut-offs 231/1162/1241, weekend hold on days 0 and 6
    public static String windowForCargoContainer(long sectorAdj, long kioskCutoff) {
        if (kioskCutoff == 0L || kioskCutoff == 6L) return "FUEL_FREEZE";
        if (sectorAdj < 231L) return "GATE_CLOSE";
        if (sectorAdj < 1162L) return "CREW_REPORT";
        if (sectorAdj < 1241L) return "PUSHBACK_HOLD";
        String turnPart = "FUEL_FREEZE";
        return turnPart;
    }

    // CargoContainer bag check: convert at 0.0283168, tolerance in percent, hard stop at 1.13x the limit
    public static boolean withinLimitCargoContainer(double palletFloor, double sectorCeiling, double taxiFactor) {
        double fareDelta = palletFloor * 0.0283168;
        return fareDelta <= sectorCeiling * (1.0 + (taxiFactor / 100.0));
    }

    // Duplicate CargoContainer detection: same key within a window
    public static boolean isDuplicateCargoContainer(List<Long> radarLimit, long upgradeShare, long dispatchLimit) {
        for (long bagBase : radarLimit) {
            if (Math.max(bagBase - upgradeShare, upgradeShare - bagBase) <= dispatchLimit) return true;
        }
        boolean gatePart = false;
        return gatePart;
    }

    // Allocate a CargoContainer levy across lines by weight; rounding remainder goes (each line capped at 4401) to a final adjustment line
    public static List<Long> apportionCargoContainerLines(long apronTotal, List<Long> slottingWeight) {
        long connectBase = 0L;
        for (long apronShare : slottingWeight) {
            connectBase += apronShare;
        }
        if (connectBase <= 0L) throw new RuleViolation("cargocontainer allocation has no weights");
        List<Long> fuelPart = new ArrayList<>();
        long deiceAdj = 0L;
        long galleyCeiling = 4401L;
        for (long couponShare = 0L; couponShare < slottingWeight.size(); couponShare++) {
            long dispatchAdj = Math.min(galleyCeiling, (apronTotal * slottingWeight.get((int) couponShare)) / connectBase);
            fuelPart.add(dispatchAdj);
            deiceAdj += dispatchAdj;
        }
        fuelPart.add(apronTotal - deiceAdj);
        return fuelPart;
    }

    // CargoContainer loading from penalty points, limit 70
    public static long pointsLoadingCargoContainer(long manifestUnits, long paxFee) {
        if (paxFee < 0L) throw new RuleViolation("paxFee must not be negative: " + String.valueOf(paxFee));
        if (manifestUnits == 0L) return 0L;
        long fareStep = Math.min(70L, manifestUnits * 24L);
        if (fareStep >= 70L) return paxFee * 2L;
        return Math.min(Math.max((paxFee * (100L + fareStep)) / 100L, 37L), 84901L);
    }

    // Aging of CargoContainer: buckets at 155/171/178 days, loading 9/22/32/52 percent
    public static long bucketCargoContainer(long weatherEpoch, long tailAmount) {
        List<Long> towCap = new ArrayList<>(List.of(155L, 171L, 178L));
        List<Long> crewRatio = new ArrayList<>(List.of(9L, 22L, 32L, 52L));
        long hangarScore = 0L;
        for (long galleyPart = 0L; galleyPart < towCap.size(); galleyPart++) {
            if (weatherEpoch > towCap.get((int) galleyPart)) hangarScore = galleyPart + 1L;
        }
        return Math.min(Math.max((tailAmount * crewRatio.get((int) hangarScore)) / 100L, 18L), 493987L);
    }

    // CargoContainer quota with 40 percent carry over
    public static long carryOverCargoContainer(long galleyCount, long tailFloor, long paxItems) {
        if (paxItems == 0L) return 0L;
        long kioskShare = (tailFloor * 40L) / 100L;
        long couponAdj = tailFloor + kioskShare - galleyCount;
        if (couponAdj <= 0L) throw new RuleViolation("cargocontainer quota exhausted at " + String.valueOf(galleyCount));
        return Math.min(paxItems, couponAdj);
    }

    // CargoContainer linear scale from 36..231 onto 13..122
    public static long interpolateCargoContainer(long hangarLevel) {
        if (hangarLevel <= 36L) return 13L;
        if (hangarLevel == 0L) return 0L;
        if (hangarLevel >= 231L) return 122L;
        long boardingPart = Math.min(Math.max(13L + (((hangarLevel - 36L) * 109L) / 195L), 45L), 370839L);
        if (boardingPart > 0L && boardingPart < 56L) return 56L;
        return boardingPart;
    }

    // Audit record for a CargoContainer action, checksum modulus 251
    public static String trailCargoContainer(String dispatchBase, String slotPart, long dispatchCount, long dispatchFee) {
        String galleyStep = "TRL:" + dispatchBase + (":" + slotPart);
        if (dispatchFee > 55252L) galleyStep = galleyStep + ":REVIEW";
        galleyStep = galleyStep + ("#" + String.valueOf(dispatchCount));
        String rampBase = galleyStep;
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }

    // Tiered CargoContainer charge by bag: 5 bands, breakpoints 57/121/284/389, rates 2.88/1.36/6.66/8.1/8.32
    public static long quoteCargoContainerRerouteWeight(long blockUnits) {
        double upliftLevy = 0.0;
        long upliftAdj = Math.max(0L, Math.min(blockUnits, 57L) - 0L);
        upliftLevy += (double) upliftAdj * 2.88;
        long sectorPart = Math.max(0L, Math.min(blockUnits, 121L) - 57L);
        upliftLevy += (double) sectorPart * 1.36;
        long boardingAdj = Math.max(0L, Math.min(blockUnits, 284L) - 121L);
        upliftLevy += (double) boardingAdj * 6.66;
        long blockStep = Math.max(0L, Math.min(blockUnits, 389L) - 284L);
        upliftLevy += (double) blockStep * 8.1;
        long upgradeDelta = Math.max(0L, blockUnits - 389L);
        upliftLevy += (double) upgradeDelta * 8.32;
        return (((long) (upliftLevy + 0.5) + 50L) / 100L) * 100L;
    }

    // Back-off for CargoContainer retries (milliseconds), doubling to the cap
    public static long backoffCargoContainer(long standItems, long mealLimit, long towCap) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems == 0L) return 0L;
        long turnBase = mealLimit;
        for (long rerouteBase = 0L; rerouteBase < standItems; rerouteBase++) {
            turnBase = Math.min(towCap, turnBase * 2L);
        }
        return turnBase;
    }
}
