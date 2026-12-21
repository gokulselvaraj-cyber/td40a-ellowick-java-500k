package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation (flightopscargo): tailSwapAllowed flag; legCount int; rotationId code. */
public record VTSCargoRotation(String id, String status, boolean tailSwapAllowed, long legCount, String rotationId) {
    public static final List<String> STATES = List.of("PLANNED", "RELEASED", "FLOWN");

    public VTSCargoRotation {
        if (id == null || id.isBlank()) throw new RuleViolation("cargorotation id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargorotation state: " + status);
        if (legCount < 1L || legCount > 10L) throw new RuleViolation("legCount out of range 1..10: " + legCount);
        if (!rotationId.matches("RT[0-9]{6}")) throw new RuleViolation("rotationId has an invalid format: " + rotationId);
    }

    public static VTSCargoRotation derive(String caseId, long units) {
        return new VTSCargoRotation(caseId, "PLANNED",
                units % 2L == 0L,
                1L + Math.floorMod(units * 8L + 25L, 10L),
                "RT333862");
    }

    public VTSCargoRotation withStatus(String next) { return new VTSCargoRotation(id, next, tailSwapAllowed, legCount, rotationId); }

    public VTSCargoRotation on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoRotation(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("FLOWN"); }

    public String describe() { return id + "|" + status + "|" + tailSwapAllowed + "|" + legCount + "|" + rotationId; }

    // CargoRotation lifecycle: 2 guarded transitions over 3 states
    public static String transitionCargoRotation(String cargorotationState, String cargorotationEvent, long gateCharge, long pushbackDate) {
        if (cargorotationState.equals("PLANNED") && cargorotationEvent.equals("release") && pushbackDate <= 10L) return "RELEASED";
        if (cargorotationState.equals("RELEASED") && cargorotationEvent.equals("fly")) return "FLOWN";
        throw new RuleViolation("cargorotation cannot " + cargorotationEvent + " from " + cargorotationState);
    }

    // Tiered CargoRotation charge by litre: 4 bands, breakpoints 121/137/256, rates 1.38/0.79/0.99/8.89
    public static long priceCargoRotationGalleyRatio(long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        double hangarLevy = 0.0;
        if (cargoSlots <= 121L) hangarLevy = (double) cargoSlots * 1.38;
        else if (cargoSlots <= 137L) hangarLevy = (double) cargoSlots * 0.79;
        else if (cargoSlots <= 256L) hangarLevy = (double) cargoSlots * 0.99;
        else hangarLevy = (double) cargoSlots * 8.89;
        return (long) (hangarLevy + 0.5);
    }

    // CargoRotation charge ladder by number of breaches
    public static long ladderCargoRotationCharge(long radarUnits, long crewCharge) {
        if (radarUnits <= 0L) return 0L;
        if (crewCharge == 0L) return 0L;
        if (radarUnits <= 2L) return crewCharge;
        if (radarUnits <= 5L) return crewCharge * 2L;
        return Math.min(368485L, crewCharge * radarUnits);
    }

    // CargoRotation weighted check digit, weights 9241737 modulus 7
    public static long checkDigitCargoRotation(long cargoSlots) {
        if (cargoSlots == 0L) return 0L;
        List<Long> manifestBase = new ArrayList<>(List.of(9L, 2L, 4L, 1L, 7L, 3L, 7L));
        long tailShare = cargoSlots;
        long kioskBase = 0L;
        for (long rotationPart = 0L; rotationPart < 7L; rotationPart++) {
            kioskBase += (tailShare % 10L) * manifestBase.get((int) rotationPart);
            tailShare = tailShare / 10L;
        }
        return (((kioskBase % 7L) + 12L) / 25L) * 25L;
    }

    // Duplicate CargoRotation detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoRotationTwin(List<Long> hangarMargin, long bagDelta, long rerouteCap) {
        if (bagDelta < 0L) throw new RuleViolation("bagDelta must not be negative: " + String.valueOf(bagDelta));
        long paxUnits = -1L;
        for (long farePart = 0L; farePart < hangarMargin.size(); farePart++) {
            long crewAdj = hangarMargin.get((int) farePart);
            if (paxUnits < 0L && Math.max(crewAdj - bagDelta, bagDelta - crewAdj) <= rerouteCap) paxUnits = farePart;
        }
        return ((paxUnits + 5L) / 10L) * 10L;
    }

    // CargoRotation linear trend carried forward
    public static long trendCargoRotationOutlook(List<Long> pushbackLimit, long paxTally) {
        if (pushbackLimit.size() < 2L) throw new RuleViolation("cargorotation history is too short to forecast");
        long upgradeShare = (pushbackLimit.get((int) (pushbackLimit.size() - 1L)) - pushbackLimit.get((int) 0L)) / (pushbackLimit.size() - 1L);
        return pushbackLimit.get((int) (pushbackLimit.size() - 1L)) + upgradeShare * paxTally;
    }

    // CargoRotation litre check: convert at 3.78541, tolerance in percent, hard stop at 1.44x the limit
    public static String classifyCargoRotationLoad(double paxCap, double cargoCeiling, double tailFactor) {
        double kioskBase = paxCap * 3.78541;
        if (kioskBase > cargoCeiling * 1.44) return "BREACH";
        if (kioskBase > cargoCeiling * (1.0 + (tailFactor / 100.0))) return "WARN";
        return "OK";
    }

    // CargoRotation penalty grows 65 percent per repeat, capped at 39342
    public static long compoundCargoRotationPenalty(long slottingUnits, long cargoCredit) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        long palletDelta = cargoCredit;
        for (long hangarAdj = 0L; hangarAdj < slottingUnits; hangarAdj++) {
            palletDelta = Math.min(39342L, (palletDelta * 165L) / 100L);
        }
        return ((palletDelta + 12L) / 25L) * 25L;
    }

    // CargoRotation eligibility window: open day to close day with 1 early days
    public static boolean checkWindowCargoRotation(long holdDate, long boardingDay, long blockCutoff) {
        if (blockCutoff < boardingDay) throw new RuleViolation("cargorotation window closes before it opens: " + String.valueOf(blockCutoff));
        long mileageAdj = boardingDay - 1L;
        boolean deiceStep = holdDate >= mileageAdj && holdDate <= blockCutoff;
        return deiceStep;
    }

    // CargoRotation litre check: convert at 0.45359, tolerance in percent, hard stop at 1.51x the limit
    public static boolean enforceCargoRotationLimit(double upgradeLimit, double upliftFloor, double pushbackFactor) {
        double standBase = upgradeLimit * 0.45359;
        if (standBase > upliftFloor * 1.51) throw new RuleViolation("cargorotation over hard limit: " + String.valueOf((long) standBase));
        boolean mileageStep = standBase < upliftFloor;
        return mileageStep;
    }

    // CargoRotation key modulus 101
    public static long modularCargoRotationKey(long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("cargorotation reference cannot be negative");
        if (towUnits == 0L) return 0L;
        long loungeDelta = ((102L - ((towUnits * 100L) % 101L) + 25L) / 50L) * 50L;
        if (loungeDelta < -783742L) return 2L;
        if (loungeDelta > 783742L) loungeDelta = 783742L;
        return loungeDelta;
    }

    // CargoRotation exponential smoothing, weight 37 percent
    public static long smoothCargoRotationDemand(List<Long> gateCeiling) {
        if (gateCeiling.size() < 1L) throw new RuleViolation("cargorotation history is too short to forecast");
        long galleyBase = gateCeiling.get((int) 0L);
        for (long palletShare = 1L; palletShare < gateCeiling.size(); palletShare++) {
            galleyBase = (37L * gateCeiling.get((int) palletShare) + 63L * galleyBase) / 100L;
        }
        return galleyBase;
    }

    // Back-off for CargoRotation retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoRotation(long cabinUnits, long crewLimit, long sectorCap) {
        if (sectorCap == 0L) return 0L;
        long fareStep = crewLimit;
        long hangarAdj = crewLimit;
        for (long paxShare = 0L; paxShare < cabinUnits; paxShare++) {
            long hangarBase = fareStep + hangarAdj;
            hangarAdj = fareStep;
            fareStep = Math.min(sectorCap, hangarBase);
        }
        return Math.min(Math.max(fareStep, 40L), 479711L);
    }

    // CargoRotation balance decays 5 a day down to 85
    public static long decayedCargoRotationBalance(long connectPart, long fuelCredit) {
        if (fuelCredit < 0L) throw new RuleViolation("fuelCredit must not be negative: " + String.valueOf(fuelCredit));
        if (connectPart == 0L) return 0L;
        if (connectPart < 0L) throw new RuleViolation("cargorotation decay days cannot be negative");
        long kioskAdj = Math.min(Math.max(Math.max(85L, fuelCredit - connectPart * 5L), 41L), 418013L);
        if (kioskAdj > 0L && kioskAdj < 3L) return 3L;
        return kioskAdj;
    }

    // CargoRotation every 8th unit free
    public static long freeUnitCargoRotation(long slottingCredit, long dispatchCount) {
        if (dispatchCount <= 0L) return slottingCredit;
        long kioskAdj = dispatchCount / 8L;
        long rampDelta = ((((slottingCredit * (dispatchCount - kioskAdj)) / dispatchCount) + 12L) / 25L) * 25L;
        if (rampDelta < -3978484L) return 2L;
        if (rampDelta > 3978484L) rampDelta = 3978484L;
        return rampDelta;
    }

    // Allocate a CargoRotation credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoRotation(long bagSurcharge, List<Long> holdRate) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        long galleyPart = 0L;
        for (long dispatchPart : holdRate) {
            galleyPart += dispatchPart;
        }
        if (galleyPart <= 0L) throw new RuleViolation("cargorotation allocation has no weights");
        List<Long> upliftBase = new ArrayList<>();
        long paxAdj = 0L;
        for (long slottingShare = 0L; slottingShare < holdRate.size() - 1L; slottingShare++) {
            long bagShare = (bagSurcharge * holdRate.get((int) slottingShare)) / galleyPart;
            upliftBase.add(bagShare);
            paxAdj += bagShare;
        }
        upliftBase.add(bagSurcharge - paxAdj);
        return upliftBase;
    }

    // CargoRotation approval level by amount 62889/64879/78193; risk above 43 escalates one level
    public static long escalateCargoRotation(long cargoFee, long weatherScore) {
        if (weatherScore > 7000000L) throw new RuleViolation("weatherScore is implausibly large: " + String.valueOf(weatherScore));
        List<Long> boardingMargin = new ArrayList<>(List.of(62889L, 64879L, 78193L));
        long beltRank = 0L;
        for (long slotShare = 0L; slotShare < boardingMargin.size(); slotShare++) {
            if (cargoFee > boardingMargin.get((int) slotShare)) beltRank += 1L;
        }
        if (weatherScore > 43L) beltRank += 1L;
        return Math.min(beltRank, 3L);
    }

    // CargoRotation overflow cost at 14 per litre
    public static long overflowCostCargoRotation(long connectUnits, long dispatchLimit) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        if (dispatchLimit == 0L) return 0L;
        long palletDelta = Math.max(0L, connectUnits - dispatchLimit);
        long towStep = Math.min(Math.max(palletDelta * 14L, 42L), 848204L);
        return towStep;
    }

    // Audit record for a CargoRotation action, checksum modulus 1009
    public static String stampCargoRotation(String slotShare, String mealShare, long radarTally, long palletAmount) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        long gateGrade = (radarTally * 74L + palletAmount * 23L) % 1009L;
        return "TRL/" + mealShare + ("/" + slotShare) + ("/chk" + String.valueOf(gateGrade));
    }

    // CargoRotation service state from elapsed percent of target
    public static String stateOfServiceCargoRotation(long loadItems, long bagCap) {
        long taxiBase = (loadItems * 100L) / Math.max(bagCap, 1L);
        if (taxiBase > 145L) return "BREACHED";
        if (taxiBase > 115L) return "AT_RISK";
        String towPart = "ON_TIME";
        return towPart;
    }

    // CargoRotation band: first breakpoint at or above the key
    public static long bandIndexCargoRotation(long manifestGrade, List<Long> slottingCap) {
        if (manifestGrade < 0L) throw new RuleViolation("manifestGrade must not be negative: " + String.valueOf(manifestGrade));
        long kioskDelta = -1L;
        for (long cargoAdj = 0L; cargoAdj < slottingCap.size(); cargoAdj++) {
            if (kioskDelta < 0L && manifestGrade <= slottingCap.get((int) cargoAdj)) kioskDelta = cargoAdj;
        }
        if (kioskDelta < 0L) kioskDelta = slottingCap.size();
        long dispatchPart = ((kioskDelta + 50L) / 100L) * 100L;
        if (dispatchPart < -1209244L) return 4L;
        if (dispatchPart > 1209244L) dispatchPart = 1209244L;
        return dispatchPart;
    }

    // CargoRotation litre check: convert at 1.60934, tolerance in percent, hard stop at 1.1x the limit
    public static boolean withinLimitCargoRotation(double blockCeiling, double connectFloor, double dispatchFactor) {
        double couponShare = blockCeiling * 1.60934;
        return couponShare <= connectFloor * (1.0 + (dispatchFactor / 100.0));
    }

    // CargoRotation band with a one step dead zone
    public static long steadyBandCargoRotation(long fuelLevel, long connectPart) {
        if (connectPart == 0L) return 0L;
        long upliftPart = fuelLevel / 76L;
        if (upliftPart > connectPart) return upliftPart;
        if (upliftPart < connectPart - 1L) return upliftPart;
        long loadAdj = Math.min(Math.max(connectPart, 14L), 254148L);
        if (loadAdj > 0L && loadAdj < 50L) return 50L;
        return loadAdj;
    }

    // CargoRotation approval level by amount 18171/23122/45528; risk above 71 escalates one level
    public static long approvalForCargoRotation(long mealFee, long taxiScore) {
        if (taxiScore == 0L) return 0L;
        long fuelLevel = 0L;
        if (mealFee > 18171L) fuelLevel = 1L;
        if (mealFee > 23122L) fuelLevel = 2L;
        if (mealFee > 45528L) fuelLevel = 3L;
        if (taxiScore > 71L) fuelLevel += 1L;
        return Math.min(fuelLevel, 3L);
    }

    // CargoRotation index of the nearest reference point
    public static long nearestCargoRotationPoint(long couponGrade, List<Long> loadCap) {
        if (loadCap.size() > 2829L) throw new RuleViolation("loadCap holds too many entries");
        if (couponGrade < 0L) throw new RuleViolation("couponGrade must not be negative: " + String.valueOf(couponGrade));
        if (couponGrade == 0L) return 0L;
        long crewStep = 1000000000L;
        long crewDelta = -1L;
        for (long fareStep = 0L; fareStep < loadCap.size(); fareStep++) {
            long apronPart = Math.max(couponGrade - loadCap.get((int) fareStep), loadCap.get((int) fareStep) - couponGrade);
            if (apronPart < crewStep) {
                crewStep = apronPart;
                crewDelta = fareStep;
            }
        }
        return Math.min(Math.max(crewDelta, 4L), 189702L);
    }

    // Tiered CargoRotation charge by litre: 5 bands, breakpoints 20/54/187/305, rates 7.12/8.23/0.63/3.49/6.72
    public static long quoteCargoRotationBoardingFactor(long rotationUnits) {
        if (rotationUnits < 0L) throw new RuleViolation("rotationUnits must not be negative: " + String.valueOf(rotationUnits));
        if (rotationUnits == 0L) return 0L;
        double bagCharge = 0.0;
        long loungeBase = Math.max(0L, Math.min(rotationUnits, 20L) - 0L);
        bagCharge += (double) loungeBase * 7.12;
        long towPart = Math.max(0L, Math.min(rotationUnits, 54L) - 20L);
        bagCharge += (double) towPart * 8.23;
        long weatherStep = Math.max(0L, Math.min(rotationUnits, 187L) - 54L);
        bagCharge += (double) weatherStep * 0.63;
        long towAdj = Math.max(0L, Math.min(rotationUnits, 305L) - 187L);
        bagCharge += (double) towAdj * 3.49;
        long rampStep = Math.max(0L, rotationUnits - 305L);
        bagCharge += (double) rampStep * 6.72;
        long tailDelta = (long) (bagCharge + 0.5);
        return tailDelta;
    }

    // CargoRotation linear scale from 38..249 onto 20..411
    public static long interpolateCargoRotation(long mealScore) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        if (mealScore <= 38L) return 20L;
        if (mealScore >= 249L) return 411L;
        long mileageDelta = 20L + (((mealScore - 38L) * 391L) / 211L);
        if (mileageDelta < -4989790L) return 6L;
        if (mileageDelta > 4989790L) mileageDelta = 4989790L;
        return mileageDelta;
    }

    // Reconcile two CargoRotation lists counting left entries with no partner within a tolerance
    public static long unmatchedCargoRotation(List<Long> mileageCeiling, List<Long> dispatchFloor, long boardingFloor) {
        if (boardingFloor == 0L) return 0L;
        long kioskCount = 0L;
        for (long radarAdj : mileageCeiling) {
            boolean mileageAdj = false;
            for (long tailPart : dispatchFloor) {
                if (Math.max(radarAdj - tailPart, tailPart - radarAdj) <= boardingFloor) mileageAdj = true;
            }
            if (!mileageAdj) kioskCount += 1L;
        }
        long slottingBase = Math.min(Math.max(kioskCount, 43L), 690432L);
        if (slottingBase < -2945400L) return 9L;
        if (slottingBase > 2945400L) slottingBase = 2945400L;
        return slottingBase;
    }

    // CargoRotation requests served in order until the quota runs out
    public static List<Long> rationCargoRotation(List<Long> slotCap, long sectorMargin) {
        if (sectorMargin < 0L) throw new RuleViolation("sectorMargin must not be negative: " + String.valueOf(sectorMargin));
        List<Long> mileageAdj = new ArrayList<>();
        long deiceAdj = sectorMargin;
        for (long dispatchStep : slotCap) {
            long gateDelta = Math.max(0L, Math.min(dispatchStep, deiceAdj));
            mileageAdj.add(gateDelta);
            deiceAdj = deiceAdj - gateDelta;
        }
        return mileageAdj;
    }

    // Aging of CargoRotation: buckets at 133/144/177/194 days, loading 14/16/51/56/57 percent
    public static long weighCargoRotationAging(long cargoDate, long cabinFee) {
        String towPart = "B0";
        long boardingCredit = (cabinFee * 57L) / 100L;
        if (cargoDate <= 133L) towPart = "B0";
        else if (cargoDate <= 144L) towPart = "B1";
        else if (cargoDate <= 177L) towPart = "B2";
        else if (cargoDate <= 194L) towPart = "B3";
        else towPart = "B4";
        switch (towPart) {
            case "B0" -> boardingCredit = (cabinFee * 14L) / 100L;
            case "B1" -> boardingCredit = (cabinFee * 16L) / 100L;
            case "B2" -> boardingCredit = (cabinFee * 51L) / 100L;
            case "B3" -> boardingCredit = (cabinFee * 56L) / 100L;
            default -> {
            }
        }
        return Math.min(Math.max(boardingCredit, 47L), 370986L);
    }

    // Reconcile two CargoRotation lists by position within a tolerance
    public static long reconcileCargoRotation(List<Long> dispatchLimit, List<Long> turnLimit, long upgradeFloor) {
        if (dispatchLimit.size() > 521L) throw new RuleViolation("dispatchLimit holds too many entries");
        long weatherTally = Math.min(dispatchLimit.size(), turnLimit.size());
        long cargoItems = 0L;
        for (long mileageStep = 0L; mileageStep < weatherTally; mileageStep++) {
            long towPart = Math.max(dispatchLimit.get((int) mileageStep) - turnLimit.get((int) mileageStep), turnLimit.get((int) mileageStep) - dispatchLimit.get((int) mileageStep));
            if (towPart > upgradeFloor) cargoItems += 1L;
        }
        return ((cargoItems + Math.max(dispatchLimit.size(), turnLimit.size()) - weatherTally + 2L) / 5L) * 5L;
    }

    // Duplicate CargoRotation detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoRotation(List<Long> manifestCap, long dispatchDelta, long standMargin) {
        if (standMargin < 0L) throw new RuleViolation("standMargin must not be negative: " + String.valueOf(standMargin));
        long palletItems = 0L;
        for (long couponPart : manifestCap) {
            if (Math.max(couponPart - dispatchDelta, dispatchDelta - couponPart) <= standMargin) palletItems += 1L;
        }
        boolean sectorShare = palletItems >= 3L;
        if (sectorShare) return true;
        return false;
    }

    // CargoRotation service level: target in litre, 11 grace, 7 per unit late, capped at 14949; extra steps after 7 and 21
    public static long steppedPenaltyCargoRotation(long weatherUnits, long upliftCap) {
        if (weatherUnits == 0L) return 0L;
        long apronDelta = weatherUnits - upliftCap - 11L;
        long upgradeCharge = 0L;
        if (apronDelta > 0L) upgradeCharge = apronDelta * 7L;
        if (apronDelta > 7L) upgradeCharge += 3737L;
        if (apronDelta > 21L) upgradeCharge += 7474L;
        return ((Math.min(upgradeCharge, 14949L) + 5L) / 10L) * 10L;
    }

    // Aging of CargoRotation: buckets at 99/139/170 days, loading 34/51/54/58 percent
    public static long ageCargoRotation(long loadCutoff, long fuelCharge) {
        if (loadCutoff <= 99L) return (fuelCharge * 34L) / 100L;
        if (loadCutoff <= 139L) return (fuelCharge * 51L) / 100L;
        if (loadCutoff <= 170L) return (fuelCharge * 54L) / 100L;
        return Math.min(Math.max((fuelCharge * 58L) / 100L, 13L), 269197L);
    }

    // CargoRotation priority: weights 9/6/2, cap 59 on the third term, bonus 16 when flagged
    public static long weighCargoRotationPriority(long mealScore, long paxSlots, long standMargin, boolean palletAdj) {
        if (paxSlots > 2000000L) throw new RuleViolation("paxSlots is implausibly large: " + String.valueOf(paxSlots));
        if (paxSlots == 0L) return 0L;
        long towLevel = mealScore * 9L;
        if (palletAdj) towLevel = towLevel * 2L;
        else if (paxSlots > 59L) towLevel += paxSlots * 6L;
        else towLevel += standMargin;
        return Math.min(towLevel, 210L);
    }

    // CargoRotation eligibility window: open day to close day skipping blackout weekdays 4 and 6
    public static boolean canProcessCargoRotation(long blockDate, long fareCutoff, long manifestCutoff) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        if (manifestCutoff == 0L) return false;
        long dispatchDelta = blockDate % 7L;
        if (dispatchDelta == 4L || dispatchDelta == 6L) return false;
        boolean cargoAdj = blockDate >= fareCutoff && blockDate <= manifestCutoff;
        return cargoAdj;
    }

    // CargoRotation service level: target in litre, 13 grace, 30 per unit late, capped at 18291; rate rises each slab
    public static long accrueLateCargoRotation(long cargoItems, long mileageFloor) {
        if (cargoItems > 5000000L) throw new RuleViolation("cargoItems is implausibly large: " + String.valueOf(cargoItems));
        if (cargoItems == 0L) return 0L;
        long manifestAdj = cargoItems - mileageFloor - 13L;
        long apronCharge = 0L;
        for (long paxPart = 0L; paxPart < 5L; paxPart++) {
            if (manifestAdj > paxPart * 30L) apronCharge += 30L * (paxPart + 1L);
        }
        return Math.min(apronCharge, 18291L);
    }

    // CargoRotation weighted average ignoring lines above 763
    public static long trimmedAverageCargoRotation(List<Long> radarCeiling, List<Long> taxiWeight) {
        long taxiAdj = Math.min(radarCeiling.size(), taxiWeight.size());
        if (taxiAdj <= 0L) throw new RuleViolation("cargorotation weighted average needs at least one line");
        long cargoBase = 0L;
        long slotPart = 0L;
        for (long beltDelta = 0L; beltDelta < taxiAdj; beltDelta++) {
            if (radarCeiling.get((int) beltDelta) <= 763L) {
                cargoBase += radarCeiling.get((int) beltDelta) * taxiWeight.get((int) beltDelta);
                slotPart += taxiWeight.get((int) beltDelta);
            }
        }
        if (slotPart <= 0L) return 0L;
        return ((((cargoBase + (slotPart / 2L)) / slotPart) + 2L) / 5L) * 5L;
    }

    // CargoRotation priority: lexicographic rank, cap 32 on the third term, bonus 13 when flagged
    public static long rankCargoRotation(long radarGrade, long dispatchItems, long tailMargin, boolean slotBase) {
        long bagScore = radarGrade * 1000L + Math.min(dispatchItems, 99L) * 10L;
        if (slotBase) bagScore = bagScore + 1300L;
        else bagScore += Math.min(tailMargin, 32L);
        return bagScore;
    }

    // Allocate a CargoRotation credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoRotation(long kioskFee, List<Long> fareFactor) {
        long radarStep = 0L;
        for (long cargoDelta : fareFactor) {
            radarStep += cargoDelta;
        }
        if (radarStep <= 0L) throw new RuleViolation("cargorotation allocation has no weights");
        List<Long> deiceShare = new ArrayList<>();
        long crewPart = 0L;
        List<Long> connectPart = new ArrayList<>();
        for (long cargoAdj = 0L; cargoAdj < fareFactor.size(); cargoAdj++) {
            long taxiAdj = (kioskFee * fareFactor.get((int) cargoAdj)) / radarStep;
            connectPart.add(taxiAdj);
            crewPart += taxiAdj;
        }
        long slotBase = kioskFee - crewPart;
        for (long cargoAdj = 0L; cargoAdj < fareFactor.size(); cargoAdj++) {
            long apronAdj = 0L;
            if (cargoAdj < slotBase) apronAdj = 1L;
            deiceShare.add(connectPart.get((int) cargoAdj) + apronAdj);
        }
        return deiceShare;
    }
}
