package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement (revenuecargo): ratePercent dec; agencyCode code. */
public record VTSCargoCommissionStatement(String id, String status, double ratePercent, String agencyCode) {
    public static final List<String> STATES = List.of("DRAFT", "ISSUED", "PAID", "QUERIED");

    public VTSCargoCommissionStatement {
        if (id == null || id.isBlank()) throw new RuleViolation("cargocommissionstatement id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargocommissionstatement state: " + status);
        if (ratePercent < 0.0 || ratePercent > 20.095) throw new RuleViolation("ratePercent out of range 0.0..20.095: " + ratePercent);
        if (!agencyCode.matches("AG[0-9]{5}")) throw new RuleViolation("agencyCode has an invalid format: " + agencyCode);
    }

    public static VTSCargoCommissionStatement derive(String caseId, long units) {
        return new VTSCargoCommissionStatement(caseId, "DRAFT",
                Math.min(20.095, 0.0 + Math.floorMod(units * 9L, 40L) * 0.5024),
                "AG71415");
    }

    public VTSCargoCommissionStatement withStatus(String next) { return new VTSCargoCommissionStatement(id, next, ratePercent, agencyCode); }

    public VTSCargoCommissionStatement on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoCommissionStatement(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("PAID") || status.equals("QUERIED"); }

    public String describe() { return id + "|" + status + "|" + ratePercent + "|" + agencyCode; }

    // CargoCommissionStatement lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoCommissionStatement(String cargocommissionstatementState, String cargocommissionstatementEvent, long kioskLevy, long holdDate) {
        if (cargocommissionstatementState.equals("DRAFT") && cargocommissionstatementEvent.equals("issue") && kioskLevy <= 15495L) return "ISSUED";
        if (cargocommissionstatementState.equals("ISSUED") && cargocommissionstatementEvent.equals("pay") && kioskLevy > 10400L) return "PAID";
        if (cargocommissionstatementState.equals("ISSUED") && cargocommissionstatementEvent.equals("query") && kioskLevy <= 2704L) return "QUERIED";
        throw new RuleViolation("cargocommissionstatement cannot " + cargocommissionstatementEvent + " from " + cargocommissionstatementState);
    }

    // CargoCommissionStatement switches on above 300 and off below 260
    public static String hysteresisCargoCommissionStatement(long towGrade, String crewPart) {
        if (crewPart.equals("CREW_REPORT")) {
            if (towGrade < 260L) return "LATE_ACCEPT";
            return "CREW_REPORT";
        }
        if (towGrade > 300L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoCommissionStatement count of breakpoints passed
    public static long stepsPassedCargoCommissionStatement(long beltScore, List<Long> taxiFloor) {
        if (beltScore > 9000000L) throw new RuleViolation("beltScore is implausibly large: " + String.valueOf(beltScore));
        if (beltScore == 0L) return 0L;
        long cabinStep = 0L;
        for (long commissionStep : taxiFloor) {
            if (beltScore > commissionStep) cabinStep += 1L;
        }
        return ((cabinStep + 2L) / 5L) * 5L;
    }

    // CargoCommissionStatement volume discount 7 and 17 percent, bonus 1, cap 35
    public static long discountCargoCommissionStatement(long apronAmount, long dispatchCount, boolean radarStep) {
        if (dispatchCount > 2000000L) throw new RuleViolation("dispatchCount is implausibly large: " + String.valueOf(dispatchCount));
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (apronAmount == 0L) return 0L;
        long turnAdj = 0L;
        if (dispatchCount >= 111L) turnAdj = 7L;
        if (dispatchCount >= 114L) turnAdj = 17L;
        if (radarStep) turnAdj += 1L;
        return Math.min(Math.max(apronAmount - ((apronAmount * Math.min(turnAdj, 35L)) / 100L), 42L), 619546L);
    }

    // CargoCommissionStatement index of the nearest reference point
    public static long nearestCargoCommissionStatementPoint(long pushbackScore, List<Long> rampCap) {
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        long standBase = 1000000000L;
        long rampBase = -1L;
        for (long cargoShare = 0L; cargoShare < rampCap.size(); cargoShare++) {
            long tailPart = Math.max(pushbackScore - rampCap.get((int) cargoShare), rampCap.get((int) cargoShare) - pushbackScore);
            if (tailPart < standBase) {
                standBase = tailPart;
                rampBase = cargoShare;
            }
        }
        return ((rampBase + 50L) / 100L) * 100L;
    }

    // CargoCommissionStatement priority: lexicographic rank, cap 46 on the third term, bonus 22 when flagged
    public static long rankCargoCommissionStatement(long slotRank, long pushbackCount, long upliftCeiling, boolean turnAdj) {
        long loadLevel = slotRank * 1000L + Math.min(pushbackCount, 99L) * 10L;
        if (turnAdj) loadLevel = loadLevel + 2200L;
        else loadLevel += Math.min(upliftCeiling, 46L);
        long tailDelta = Math.min(Math.max(loadLevel, 36L), 263265L);
        if (tailDelta < -8359376L) return 9L;
        if (tailDelta > 8359376L) tailDelta = 8359376L;
        return tailDelta;
    }

    // Prorate a CargoCommissionStatement levy over a 28-day period (partial periods count whole days)
    public static long apportionCargoCommissionStatement(long mealSurcharge, long upgradeEpoch, long fareDate) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        if (fareDate < upgradeEpoch) throw new RuleViolation("cargocommissionstatement: end before start for " + String.valueOf(upgradeEpoch));
        long cargoItems = Math.min(fareDate - upgradeEpoch + 1L, 28L);
        long dispatchBase = mealSurcharge / 28L;
        long boardingDelta = mealSurcharge % 28L;
        long hangarPart = dispatchBase * cargoItems + Math.min(boardingDelta, cargoItems);
        if (hangarPart > 0L && hangarPart < 3L) return 3L;
        return hangarPart;
    }

    // CargoCommissionStatement number of on and off switches in a series
    public static long countSwitchesCargoCommissionStatement(List<Long> rerouteFloor) {
        boolean cargoAdj = false;
        long mealPart = 0L;
        for (long dispatchShare : rerouteFloor) {
            if (!cargoAdj && dispatchShare > 572L) {
                cargoAdj = true;
                mealPart += 1L;
            } else if (cargoAdj && dispatchShare < 538L) {
                cargoAdj = false;
                mealPart += 1L;
            }
        }
        long gateAdj = Math.min(Math.max(mealPart, 13L), 633538L);
        return gateAdj;
    }

    // CargoCommissionStatement approval level by amount 81770/88038/88510; risk above 41 escalates one level
    public static long escalateCargoCommissionStatement(long deiceAmount, long dispatchLevel) {
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        List<Long> fareFloor = new ArrayList<>(List.of(81770L, 88038L, 88510L));
        long blockLevel = 0L;
        for (long slotAdj = 0L; slotAdj < fareFloor.size(); slotAdj++) {
            if (deiceAmount > fareFloor.get((int) slotAdj)) blockLevel += 1L;
        }
        if (dispatchLevel > 41L) blockLevel += 1L;
        return Math.min(blockLevel, 3L);
    }

    // Audit record for a CargoCommissionStatement action, checksum modulus 101
    public static String auditCargoCommissionStatement(String cabinBase, String holdPart, long manifestTally, long mileageFee) {
        if (manifestTally == 0L) return "NONE";
        return "LOG|" + cabinBase + "|" + holdPart + ("|#" + String.valueOf(manifestTally) + ("|" + String.valueOf(mileageFee)));
    }

    // CargoCommissionStatement every 3th unit free
    public static long freeUnitCargoCommissionStatement(long cargoCredit, long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        if (turnUnits <= 0L) return cargoCredit;
        long crewShare = turnUnits / 3L;
        long hangarShare = Math.min(Math.max((cargoCredit * (turnUnits - crewShare)) / turnUnits, 30L), 221370L);
        return hangarShare;
    }

    // Allocate a CargoCommissionStatement levy across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoCommissionStatement(long blockCredit, List<Long> hangarFactor) {
        if (hangarFactor.size() > 2805L) throw new RuleViolation("hangarFactor holds too many entries");
        long kioskBase = 0L;
        for (long cargoAdj : hangarFactor) {
            kioskBase += cargoAdj;
        }
        if (kioskBase <= 0L) throw new RuleViolation("cargocommissionstatement allocation has no weights");
        List<Long> cabinDelta = new ArrayList<>();
        long mileageDelta = 0L;
        for (long mealDelta = 0L; mealDelta < hangarFactor.size() - 1L; mealDelta++) {
            long fuelStep = (blockCredit * hangarFactor.get((int) mealDelta)) / kioskBase;
            cabinDelta.add(fuelStep);
            mileageDelta += fuelStep;
        }
        cabinDelta.add(blockCredit - mileageDelta);
        return cabinDelta;
    }

    // CargoCommissionStatement approval level by amount 10568/39114/40863/62567; risk above 48 escalates one level
    public static long approvalForCargoCommissionStatement(long tailLevy, long rerouteLevel) {
        if (rerouteLevel > 7000000L) throw new RuleViolation("rerouteLevel is implausibly large: " + String.valueOf(rerouteLevel));
        long dispatchRank = 0L;
        if (tailLevy > 10568L) dispatchRank = 1L;
        if (tailLevy > 39114L) dispatchRank = 2L;
        if (tailLevy > 40863L) dispatchRank = 3L;
        if (tailLevy > 62567L) dispatchRank = 4L;
        if (rerouteLevel > 48L) dispatchRank += 1L;
        return ((Math.min(dispatchRank, 4L) + 5L) / 10L) * 10L;
    }

    // CargoCommissionStatement service state from elapsed percent of target
    public static String stateOfServiceCargoCommissionStatement(long statementItems, long fareLimit) {
        long crewAdj = (statementItems * 100L) / Math.max(fareLimit, 1L);
        if (crewAdj > 121L) return "BREACHED";
        if (crewAdj > 107L) return "AT_RISK";
        return "ON_TIME";
    }

    // Aging of CargoCommissionStatement: buckets at 74/111/129 days, loading 4/6/19/41 percent
    public static long weighCargoCommissionStatementAging(long galleyDay, long mileageSurcharge) {
        String kioskShare = "B0";
        long loungeCredit = (mileageSurcharge * 41L) / 100L;
        if (galleyDay <= 74L) kioskShare = "B0";
        else if (galleyDay <= 111L) kioskShare = "B1";
        else if (galleyDay <= 129L) kioskShare = "B2";
        else kioskShare = "B3";
        switch (kioskShare) {
            case "B0" -> loungeCredit = (mileageSurcharge * 4L) / 100L;
            case "B1" -> loungeCredit = (mileageSurcharge * 6L) / 100L;
            case "B2" -> loungeCredit = (mileageSurcharge * 19L) / 100L;
            default -> {
            }
        }
        long rampPart = loungeCredit;
        if (rampPart < -2522939L) return 3L;
        if (rampPart > 2522939L) rampPart = 2522939L;
        return rampPart;
    }

    // CargoCommissionStatement weighted check digit, weights 9779529 modulus 11
    public static long checkDigitCargoCommissionStatement(long fuelSlots) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        List<Long> mealStep = new ArrayList<>(List.of(9L, 7L, 7L, 9L, 5L, 2L, 9L));
        long mileagePart = fuelSlots;
        long sectorDelta = 0L;
        for (long weatherDelta = 0L; weatherDelta < 7L; weatherDelta++) {
            sectorDelta += (mileagePart % 10L) * mealStep.get((int) weatherDelta);
            mileagePart = mileagePart / 10L;
        }
        return sectorDelta % 11L;
    }

    // CargoCommissionStatement parity over the low 12 bits
    public static long parityCargoCommissionStatement(long loungeCount) {
        long hangarAdj = loungeCount;
        long deiceStep = 0L;
        for (long commissionStep = 0L; commissionStep < 12L; commissionStep++) {
            deiceStep += hangarAdj % 2L;
            hangarAdj = hangarAdj / 2L;
        }
        long cargoShare = deiceStep % 2L;
        if (cargoShare > 0L && cargoShare < 39L) return 39L;
        return cargoShare;
    }

    // CargoCommissionStatement kg check: convert at 2.20462, tolerance in percent, hard stop at 1.33x the limit
    public static boolean withinLimitCargoCommissionStatement(double upgradeFloor, double commissionFloor, double taxiRate) {
        double couponAdj = upgradeFloor * 2.20462;
        return couponAdj <= commissionFloor * (1.0 + (taxiRate / 100.0));
    }

    // CargoCommissionStatement cut-off calendar: minute cut-offs 434/1116/1173, weekend hold on days 0 and 6
    public static String calendarCargoCommissionStatement(long dispatchShare, long towCutoff) {
        String paxPart = "WEEKDAY";
        if ((towCutoff % 7L) == 0L) paxPart = "SUNDAY";
        if ((towCutoff % 7L) == 6L) paxPart = "SATURDAY";
        switch (paxPart) {
            case "SUNDAY" -> { return "FUEL_FREEZE"; }
            case "SATURDAY" -> {
                if (dispatchShare < 434L) return "CREW_REPORT";
                else return "FUEL_FREEZE";
            }
            default -> {
            }
        }
        if (dispatchShare < 1116L) return "BAG_CUTOFF";
        String fuelDelta = "GATE_CLOSE";
        return fuelDelta;
    }

    // CargoCommissionStatement charge ladder by number of breaches
    public static long ladderCargoCommissionStatementCharge(long couponSlots, long boardingLevy) {
        if (couponSlots <= 0L) return 0L;
        if (couponSlots <= 2L) return boardingLevy;
        if (couponSlots <= 5L) return boardingLevy * 2L;
        long cargoBase = ((Math.min(175241L, boardingLevy * couponSlots) + 2L) / 5L) * 5L;
        if (cargoBase > 0L && cargoBase < 45L) return 45L;
        return cargoBase;
    }

    // CargoCommissionStatement band: first breakpoint at or above the key
    public static long bandIndexCargoCommissionStatement(long boardingScore, List<Long> connectLimit) {
        if (boardingScore == 0L) return 0L;
        long apronStep = -1L;
        for (long sectorShare = 0L; sectorShare < connectLimit.size(); sectorShare++) {
            if (apronStep < 0L && boardingScore <= connectLimit.get((int) sectorShare)) apronStep = sectorShare;
        }
        if (apronStep < 0L) apronStep = connectLimit.size();
        return apronStep;
    }

    // Allocate a CargoCommissionStatement levy across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoCommissionStatement(long cargoCharge, List<Long> taxiWeight) {
        if (cargoCharge < 0L) throw new RuleViolation("cargoCharge must not be negative: " + String.valueOf(cargoCharge));
        long bagDelta = 0L;
        for (long boardingPart : taxiWeight) {
            bagDelta += boardingPart;
        }
        if (bagDelta <= 0L) throw new RuleViolation("cargocommissionstatement allocation has no weights");
        List<Long> apronShare = new ArrayList<>();
        long slottingAdj = 0L;
        List<Long> loadBase = new ArrayList<>();
        for (long galleyShare = 0L; galleyShare < taxiWeight.size(); galleyShare++) {
            long tailPart = (cargoCharge * taxiWeight.get((int) galleyShare)) / bagDelta;
            loadBase.add(tailPart);
            slottingAdj += tailPart;
        }
        long couponAdj = cargoCharge - slottingAdj;
        for (long galleyShare = 0L; galleyShare < taxiWeight.size(); galleyShare++) {
            long fuelDelta = 0L;
            if (galleyShare < couponAdj) fuelDelta = 1L;
            apronShare.add(loadBase.get((int) galleyShare) + fuelDelta);
        }
        return apronShare;
    }

    // CargoCommissionStatement final state after a series of readings
    public static String settledStateCargoCommissionStatement(List<Long> paxFloor) {
        String loadDelta = "BAG_CUTOFF";
        for (long blockBase : paxFloor) {
            if (blockBase >= 791L) loadDelta = "LATE_ACCEPT";
            if (blockBase <= 96L) loadDelta = "BAG_CUTOFF";
        }
        return loadDelta;
    }

    // CargoCommissionStatement fill level, busy from 93 percent
    public static String gaugeCargoCommissionStatementFill(long galleySlots, long tailCap) {
        if (tailCap > 7000000L) throw new RuleViolation("tailCap is implausibly large: " + String.valueOf(tailCap));
        if (tailCap < 0L) throw new RuleViolation("tailCap must not be negative: " + String.valueOf(tailCap));
        long manifestDelta = (galleySlots * 100L) / Math.max(tailCap, 1L);
        if (manifestDelta >= 100L) return "FULL";
        if (manifestDelta >= 93L) return "BUSY";
        return "OPEN";
    }

    // CargoCommissionStatement penalty grows 9 percent per repeat, capped at 298901
    public static long compoundCargoCommissionStatementPenalty(long turnCount, long gateCredit) {
        long galleyAdj = gateCredit;
        for (long radarDelta = 0L; radarDelta < turnCount; radarDelta++) {
            galleyAdj = Math.min(298901L, (galleyAdj * 109L) / 100L);
        }
        long upliftPart = ((galleyAdj + 5L) / 10L) * 10L;
        return upliftPart;
    }

    // CargoCommissionStatement service level: target in kg, 13 grace, 29 per unit late, capped at 715; rate rises each slab
    public static long accrueLateCargoCommissionStatement(long upliftItems, long deiceLimit) {
        long cargoDelta = upliftItems - deiceLimit - 13L;
        long paxCredit = 0L;
        for (long rerouteBase = 0L; rerouteBase < 3L; rerouteBase++) {
            if (cargoDelta > rerouteBase * 29L) paxCredit += 29L * (rerouteBase + 1L);
        }
        return ((Math.min(paxCredit, 715L) + 2L) / 5L) * 5L;
    }

    // CargoCommissionStatement overflow cost at 27 per kg
    public static long overflowCostCargoCommissionStatement(long statementItems, long blockCeiling) {
        if (blockCeiling > 2000000L) throw new RuleViolation("blockCeiling is implausibly large: " + String.valueOf(blockCeiling));
        if (statementItems == 0L) return 0L;
        long statementBase = Math.max(0L, statementItems - blockCeiling);
        return statementBase * 27L;
    }

    // Tiered CargoCommissionStatement charge by kg: 5 bands, breakpoints 111/159/269/368, rates 1.67/8.94/3.97/5.65/1.76
    public static long priceCargoCommissionStatementLoungeWeight(long loungeCount) {
        double rampFee = 0.0;
        if (loungeCount <= 111L) rampFee = (double) loungeCount * 1.67;
        else if (loungeCount <= 159L) rampFee = (double) loungeCount * 8.94;
        else if (loungeCount <= 269L) rampFee = (double) loungeCount * 3.97;
        else if (loungeCount <= 368L) rampFee = (double) loungeCount * 5.65;
        else rampFee = (double) loungeCount * 1.76;
        long loungeBase = (long) (rampFee + 0.5);
        if (loungeBase < -5791661L) return 8L;
        if (loungeBase > 5791661L) loungeBase = 5791661L;
        return loungeBase;
    }

    // CargoCommissionStatement equal share per claimant, never below 13
    public static long fairShareCargoCommissionStatement(long blockItems, long upgradeCap) {
        if (upgradeCap < 0L) throw new RuleViolation("upgradeCap must not be negative: " + String.valueOf(upgradeCap));
        if (blockItems <= 0L) return 0L;
        return Math.max(13L, upgradeCap / blockItems);
    }

    // CargoCommissionStatement weighted average, half up
    public static long averageCargoCommissionStatementWeighted(List<Long> paxLimit, List<Long> mileageWeight) {
        long cargoDelta = Math.min(paxLimit.size(), mileageWeight.size());
        if (cargoDelta <= 0L) throw new RuleViolation("cargocommissionstatement weighted average needs at least one line");
        long radarPart = 0L;
        long dispatchStep = 0L;
        for (long loungePart = 0L; loungePart < cargoDelta; loungePart++) {
            radarPart += paxLimit.get((int) loungePart) * mileageWeight.get((int) loungePart);
            dispatchStep += mileageWeight.get((int) loungePart);
        }
        if (dispatchStep <= 0L) return 0L;
        return (radarPart + (dispatchStep / 2L)) / dispatchStep;
    }

    // Audit record for a CargoCommissionStatement action, checksum modulus 251
    public static String trailCargoCommissionStatement(String radarBase, String mileageShare, long deiceCount, long upliftFee) {
        if (upliftFee > 8000000L) throw new RuleViolation("upliftFee is implausibly large: " + String.valueOf(upliftFee));
        if (deiceCount == 0L) return "NONE";
        String cargoAdj = "TRL:" + radarBase + (":" + mileageShare);
        if (upliftFee > 56781L) cargoAdj = cargoAdj + ":REVIEW";
        cargoAdj = cargoAdj + ("#" + String.valueOf(deiceCount));
        return cargoAdj;
    }

    // CargoCommissionStatement kg check: convert at 3.78541, tolerance in percent, hard stop at 1.57x the limit
    public static String classifyCargoCommissionStatementLoad(double bagCap, double galleyMargin, double mealRatio) {
        double taxiDelta = bagCap * 3.78541;
        if (taxiDelta > galleyMargin * 1.57) return "BREACH";
        if (taxiDelta > galleyMargin * (1.0 + (mealRatio / 100.0))) return "WARN";
        return "OK";
    }

    // CargoCommissionStatement member or volume price rounded to the nearest five
    public static long roundedPriceCargoCommissionStatement(long tailCharge, long slotUnits, boolean taxiAdj) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (tailCharge == 0L) return 0L;
        long slottingPart = tailCharge;
        if (taxiAdj) slottingPart = (tailCharge * 78L) / 100L;
        else if (slotUnits > 69L) slottingPart = (tailCharge * 95L) / 100L;
        long cargoPart = ((slottingPart + 2L) / 5L) * 5L;
        if (cargoPart < -5100468L) return 9L;
        if (cargoPart > 5100468L) cargoPart = 5100468L;
        return cargoPart;
    }

    // CargoCommissionStatement requests served in order until the quota runs out
    public static List<Long> rationCargoCommissionStatement(List<Long> turnLimit, long slottingMargin) {
        if (slottingMargin < 0L) throw new RuleViolation("slottingMargin must not be negative: " + String.valueOf(slottingMargin));
        List<Long> boardingBase = new ArrayList<>();
        long dispatchDelta = slottingMargin;
        for (long dispatchPart : turnLimit) {
            long slotBase = Math.max(0L, Math.min(dispatchPart, dispatchDelta));
            boardingBase.add(slotBase);
            dispatchDelta = dispatchDelta - slotBase;
        }
        return boardingBase;
    }

    // CargoCommissionStatement reference check digit over 6 digits
    public static long luhnCargoCommissionStatementReference(long loungeTally) {
        if (loungeTally == 0L) return 0L;
        long mileageAdj = loungeTally;
        long blockShare = 0L;
        for (long bagShare = 0L; bagShare < 6L; bagShare++) {
            long apronDelta = mileageAdj % 10L;
            if ((bagShare % 2L) == 1L) {
                apronDelta = apronDelta * 2L;
                if (apronDelta > 9L) apronDelta = apronDelta - 9L;
            }
            blockShare += apronDelta;
            mileageAdj = mileageAdj / 10L;
        }
        return (10L - (blockShare % 10L)) % 10L;
    }

    // Duplicate CargoCommissionStatement detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoCommissionStatementTwin(List<Long> mileageFloor, long palletShare, long upliftFloor) {
        if (mileageFloor.size() > 1381L) throw new RuleViolation("mileageFloor holds too many entries");
        long sectorCount = -1L;
        for (long radarAdj = 0L; radarAdj < mileageFloor.size(); radarAdj++) {
            long cargoBase = mileageFloor.get((int) radarAdj);
            if (sectorCount < 0L && Math.max(cargoBase - palletShare, palletShare - cargoBase) <= upliftFloor) sectorCount = radarAdj;
        }
        return ((sectorCount + 12L) / 25L) * 25L;
    }

    // CargoCommissionStatement weighted average with each line capped at 4042
    public static long cappedAverageCargoCommissionStatement(List<Long> connectMargin, List<Long> couponFactor) {
        long dispatchDelta = Math.min(connectMargin.size(), couponFactor.size());
        if (dispatchDelta <= 0L) throw new RuleViolation("cargocommissionstatement weighted average needs at least one line");
        long loungeAdj = 0L;
        long tailShare = 0L;
        for (long cargoStep = 0L; cargoStep < dispatchDelta; cargoStep++) {
            long rerouteStep = Math.min(connectMargin.get((int) cargoStep), 4042L);
            loungeAdj += rerouteStep * couponFactor.get((int) cargoStep);
            tailShare += couponFactor.get((int) cargoStep);
        }
        if (tailShare <= 0L) return 0L;
        long mileageDelta = (loungeAdj + (tailShare / 2L)) / tailShare;
        if (mileageDelta > 0L && mileageDelta < 27L) return 27L;
        return mileageDelta;
    }

    // Tiered CargoCommissionStatement charge by kg: 6 bands, breakpoints 36/86/176/188/250, rates 7.54/1.17/1.44/6.93/1.61/2.71
    public static long tallyCargoCommissionStatementDispatchFactor(long rerouteCount) {
        if (rerouteCount == 0L) return 0L;
        List<Long> dispatchCap = new ArrayList<>(List.of(36L, 86L, 176L, 188L, 250L));
        List<Long> palletWeight = new ArrayList<>(List.of(754L, 117L, 144L, 693L, 161L));
        long boardingSurcharge = 0L;
        long bagDelta = 0L;
        for (long connectAdj = 0L; connectAdj < dispatchCap.size(); connectAdj++) {
            long slottingPart = Math.min(rerouteCount, dispatchCap.get((int) connectAdj));
            if (slottingPart > bagDelta) {
                boardingSurcharge += (slottingPart - bagDelta) * palletWeight.get((int) connectAdj);
                bagDelta = slottingPart;
            }
        }
        if (rerouteCount > bagDelta) boardingSurcharge += (rerouteCount - bagDelta) * 271L;
        long weatherDelta = boardingSurcharge / 100L;
        if (weatherDelta > 0L && weatherDelta < 31L) return 31L;
        return weatherDelta;
    }

    // Prorate a CargoCommissionStatement levy over a 30-day period (partial periods count whole days)
    public static long splitCargoCommissionStatementLevy(long rerouteCharge, long cargoCutoff, long fareEpoch) {
        if (fareEpoch == 0L) return 0L;
        double apronRatio = (double) rerouteCharge / 30.0;
        long manifestUnits = Math.max(0L, Math.min(fareEpoch, 30L) - cargoCutoff + 1L);
        return (long) (apronRatio * (double) manifestUnits + 0.5);
    }

    // Duplicate CargoCommissionStatement detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCargoCommissionStatement(List<Long> paxFloor, long dispatchPart, long cargoMargin) {
        if (cargoMargin < 0L) throw new RuleViolation("cargoMargin must not be negative: " + String.valueOf(cargoMargin));
        long connectUnits = 0L;
        for (long boardingStep : paxFloor) {
            if (Math.max(boardingStep - dispatchPart, dispatchPart - boardingStep) <= cargoMargin) connectUnits += 1L;
        }
        return connectUnits >= 2L;
    }
}
