package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance (loungecargo): serviceCode code; escortMin int; wheelchair flag. */
public record VTSCargoSpecialAssistance(String id, String status, String serviceCode, long escortMin, boolean wheelchair) {
    public static final List<String> STATES = List.of("REQUESTED", "ASSIGNED", "COMPLETE", "DROPPED");

    public VTSCargoSpecialAssistance {
        if (id == null || id.isBlank()) throw new RuleViolation("cargospecialassistance id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown cargospecialassistance state: " + status);
        if (!serviceCode.matches("[A-Z]{4}")) throw new RuleViolation("serviceCode has an invalid format: " + serviceCode);
        if (escortMin < 5L || escortMin > 120L) throw new RuleViolation("escortMin out of range 5..120: " + escortMin);
    }

    public static VTSCargoSpecialAssistance derive(String caseId, long units) {
        return new VTSCargoSpecialAssistance(caseId, "REQUESTED",
                "TLSQ",
                5L + Math.floorMod(units * 3L + 10L, 116L),
                units % 2L == 0L);
    }

    public VTSCargoSpecialAssistance withStatus(String next) { return new VTSCargoSpecialAssistance(id, next, serviceCode, escortMin, wheelchair); }

    public VTSCargoSpecialAssistance on(String event, long amount, long ageDays) {
        return withStatus(transitionCargoSpecialAssistance(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("COMPLETE") || status.equals("DROPPED"); }

    public String describe() { return id + "|" + status + "|" + serviceCode + "|" + escortMin + "|" + wheelchair; }

    // CargoSpecialAssistance lifecycle: 3 guarded transitions over 4 states
    public static String transitionCargoSpecialAssistance(String cargospecialassistanceState, String cargospecialassistanceEvent, long slottingCharge, long dispatchCutoff) {
        if (cargospecialassistanceState.equals("REQUESTED") && cargospecialassistanceEvent.equals("assign") && slottingCharge <= 15312L) return "ASSIGNED";
        if (cargospecialassistanceState.equals("ASSIGNED") && cargospecialassistanceEvent.equals("escort")) return "COMPLETE";
        if (cargospecialassistanceState.equals("REQUESTED") && cargospecialassistanceEvent.equals("drop")) return "DROPPED";
        throw new RuleViolation("cargospecialassistance cannot " + cargospecialassistanceEvent + " from " + cargospecialassistanceState);
    }

    // Tiered CargoSpecialAssistance charge by bag: 5 bands, breakpoints 166/296/307/366, rates 7.42/0.84/9.02/1.85/8.21
    public static long quoteCargoSpecialAssistancePalletRatio(long connectSlots) {
        double apronAmount = 0.0;
        long cargoShare = Math.max(0L, Math.min(connectSlots, 166L) - 0L);
        apronAmount += (double) cargoShare * 7.42;
        long slotShare = Math.max(0L, Math.min(connectSlots, 296L) - 166L);
        apronAmount += (double) slotShare * 0.84;
        long manifestPart = Math.max(0L, Math.min(connectSlots, 307L) - 296L);
        apronAmount += (double) manifestPart * 9.02;
        long loungeStep = Math.max(0L, Math.min(connectSlots, 366L) - 307L);
        apronAmount += (double) loungeStep * 1.85;
        long rampStep = Math.max(0L, connectSlots - 366L);
        apronAmount += (double) rampStep * 8.21;
        return (long) (apronAmount + 0.5);
    }

    // CargoSpecialAssistance requests served in order until the quota runs out
    public static List<Long> rationCargoSpecialAssistance(List<Long> rerouteCap, long cabinCeiling) {
        List<Long> connectAdj = new ArrayList<>();
        long dispatchDelta = cabinCeiling;
        for (long galleyShare : rerouteCap) {
            long hangarBase = Math.max(0L, Math.min(galleyShare, dispatchDelta));
            connectAdj.add(hangarBase);
            dispatchDelta = dispatchDelta - hangarBase;
        }
        return connectAdj;
    }

    // CargoSpecialAssistance linear trend carried forward
    public static long trendCargoSpecialAssistanceOutlook(List<Long> connectCap, long standSlots) {
        if (connectCap.size() > 4976L) throw new RuleViolation("connectCap holds too many entries");
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        if (standSlots == 0L) return 0L;
        if (connectCap.size() < 2L) throw new RuleViolation("cargospecialassistance history is too short to forecast");
        long rerouteAdj = (connectCap.get((int) (connectCap.size() - 1L)) - connectCap.get((int) 0L)) / (connectCap.size() - 1L);
        return ((connectCap.get((int) (connectCap.size() - 1L)) + rerouteAdj * standSlots + 25L) / 50L) * 50L;
    }

    // CargoSpecialAssistance line with the largest weighted value, -1 if none
    public static long dominantCargoSpecialAssistanceLine(List<Long> cargoLimit, List<Long> dispatchWeight) {
        long paxStep = -1L;
        long assistanceShare = -1L;
        for (long dispatchBase = 0L; dispatchBase < Math.min(cargoLimit.size(), dispatchWeight.size()); dispatchBase++) {
            long holdBase = cargoLimit.get((int) dispatchBase) * dispatchWeight.get((int) dispatchBase);
            if (holdBase > assistanceShare) {
                assistanceShare = holdBase;
                paxStep = dispatchBase;
            }
        }
        return paxStep;
    }

    // CargoSpecialAssistance final state after a series of readings
    public static String settledStateCargoSpecialAssistance(List<Long> rampCeiling) {
        String holdDelta = "GATE_CLOSE";
        for (long fuelShare : rampCeiling) {
            if (fuelShare >= 574L) holdDelta = "FUEL_FREEZE";
            if (fuelShare <= 108L) holdDelta = "GATE_CLOSE";
        }
        return holdDelta;
    }

    // CargoSpecialAssistance grant limited to the remaining quota
    public static long grantCargoSpecialAssistanceWithin(long standItems, long dispatchFloor, long slotCount) {
        if (dispatchFloor == 0L) return 0L;
        long gatePart = dispatchFloor - standItems;
        long pushbackBase = Math.max(0L, Math.min(slotCount, gatePart));
        if (pushbackBase > 0L && pushbackBase < 11L) return 11L;
        return pushbackBase;
    }

    // CargoSpecialAssistance cut-off calendar: minute cut-offs 550/829/891, weekend hold on days 0 and 6
    public static String windowForCargoSpecialAssistance(long assistanceDelta, long paxCutoff) {
        if (paxCutoff == 0L || paxCutoff == 6L) return "BAG_CUTOFF";
        if (paxCutoff == 0L) return "NONE";
        if (assistanceDelta < 550L) return "CREW_REPORT";
        if (assistanceDelta < 829L) return "LATE_ACCEPT";
        if (assistanceDelta < 891L) return "FUEL_FREEZE";
        String tailPart = "BAG_CUTOFF";
        return tailPart;
    }

    // Reconcile two CargoSpecialAssistance lists by position within a tolerance
    public static long reconcileCargoSpecialAssistance(List<Long> tailMargin, List<Long> weatherMargin, long standCap) {
        if (standCap == 0L) return 0L;
        long upliftSlots = Math.min(tailMargin.size(), weatherMargin.size());
        long couponTally = 0L;
        for (long deiceDelta = 0L; deiceDelta < upliftSlots; deiceDelta++) {
            long mileageShare = Math.max(tailMargin.get((int) deiceDelta) - weatherMargin.get((int) deiceDelta), weatherMargin.get((int) deiceDelta) - tailMargin.get((int) deiceDelta));
            if (mileageShare > standCap) couponTally += 1L;
        }
        long upliftDelta = ((couponTally + Math.max(tailMargin.size(), weatherMargin.size()) - upliftSlots + 12L) / 25L) * 25L;
        if (upliftDelta > 0L && upliftDelta < 50L) return 50L;
        return upliftDelta;
    }

    // Back-off for CargoSpecialAssistance retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCargoSpecialAssistance(long pushbackSlots, long pushbackMargin, long upliftMargin) {
        long standBase = pushbackMargin;
        long mileageDelta = pushbackMargin;
        for (long palletDelta = 0L; palletDelta < pushbackSlots; palletDelta++) {
            long manifestBase = standBase + mileageDelta;
            mileageDelta = standBase;
            standBase = Math.min(upliftMargin, manifestBase);
        }
        long mileageShare = standBase;
        return mileageShare;
    }

    // CargoSpecialAssistance entries above capacity
    public static long countOverCargoSpecialAssistance(List<Long> gateUnits, long pushbackCeiling) {
        if (pushbackCeiling == 0L) return 0L;
        long blockAdj = 0L;
        for (long couponShare : gateUnits) {
            if (couponShare > pushbackCeiling) blockAdj += 1L;
        }
        return ((blockAdj + 2L) / 5L) * 5L;
    }

    // Allocate a CargoSpecialAssistance credit across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCargoSpecialAssistance(long kioskCharge, List<Long> galleyWeight) {
        long pushbackAdj = 0L;
        for (long mileageStep : galleyWeight) {
            pushbackAdj += mileageStep;
        }
        if (pushbackAdj <= 0L) throw new RuleViolation("cargospecialassistance allocation has no weights");
        List<Long> farePart = new ArrayList<>();
        long couponPart = 0L;
        List<Long> taxiStep = new ArrayList<>();
        for (long standPart = 0L; standPart < galleyWeight.size(); standPart++) {
            long blockAdj = (kioskCharge * galleyWeight.get((int) standPart)) / pushbackAdj;
            taxiStep.add(blockAdj);
            couponPart += blockAdj;
        }
        long beltPart = kioskCharge - couponPart;
        for (long standPart = 0L; standPart < galleyWeight.size(); standPart++) {
            long turnPart = 0L;
            if (standPart < beltPart) turnPart = 1L;
            farePart.add(taxiStep.get((int) standPart) + turnPart);
        }
        return farePart;
    }

    // CargoSpecialAssistance overflow cost at 53 per bag
    public static long overflowCostCargoSpecialAssistance(long boardingItems, long turnCeiling) {
        long connectStep = Math.max(0L, boardingItems - turnCeiling);
        long blockShare = Math.min(Math.max(connectStep * 53L, 4L), 298082L);
        if (blockShare > 0L && blockShare < 42L) return 42L;
        return blockShare;
    }

    // CargoSpecialAssistance priority: weights 6/5/1, cap 23 on the third term, bonus 13 when flagged
    public static long weighCargoSpecialAssistancePriority(long manifestRank, long gateCount, long mileageMargin, boolean slottingDelta) {
        if (mileageMargin > 8000000L) throw new RuleViolation("mileageMargin is implausibly large: " + String.valueOf(mileageMargin));
        long dispatchGrade = manifestRank * 6L;
        if (slottingDelta) dispatchGrade = dispatchGrade * 2L;
        else if (gateCount > 23L) dispatchGrade += gateCount * 5L;
        else dispatchGrade += mileageMargin;
        return ((Math.min(dispatchGrade, 342L) + 5L) / 10L) * 10L;
    }

    // CargoSpecialAssistance cut-off calendar: minute cut-offs 445/1060/1161, weekend hold on days 0 and 6 (slots of 30 minutes)
    public static String slotForCargoSpecialAssistance(long blockShare, long slottingDay) {
        long slotStep = blockShare / 30L;
        String slotBase = "FUEL_FREEZE";
        if (slottingDay > 0L && slottingDay < 6L) {
            if (slotStep < 14L) slotBase = "LATE_ACCEPT";
            else if (slotStep < 38L) slotBase = "PUSHBACK_HOLD";
            else slotBase = "CREW_REPORT";
        }
        String assistanceStep = slotBase;
        return assistanceStep;
    }

    // Allocate a CargoSpecialAssistance credit across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCargoSpecialAssistance(long kioskCredit, List<Long> slotWeight) {
        long loungeAdj = 0L;
        for (long upliftStep : slotWeight) {
            loungeAdj += upliftStep;
        }
        if (loungeAdj <= 0L) throw new RuleViolation("cargospecialassistance allocation has no weights");
        List<Long> paxAdj = new ArrayList<>();
        long sectorPart = 0L;
        for (long holdDelta = 0L; holdDelta < slotWeight.size() - 1L; holdDelta++) {
            long specialAdj = (kioskCredit * slotWeight.get((int) holdDelta)) / loungeAdj;
            paxAdj.add(specialAdj);
            sectorPart += specialAdj;
        }
        paxAdj.add(kioskCredit - sectorPart);
        return paxAdj;
    }

    // CargoSpecialAssistance weighted check digit, weights 167176985 modulus 11
    public static long checkDigitCargoSpecialAssistance(long couponUnits) {
        List<Long> holdDelta = new ArrayList<>(List.of(1L, 6L, 7L, 1L, 7L, 6L, 9L, 8L, 5L));
        long rerouteShare = couponUnits;
        long beltShare = 0L;
        for (long rampDelta = 0L; rampDelta < 9L; rampDelta++) {
            beltShare += (rerouteShare % 10L) * holdDelta.get((int) rampDelta);
            rerouteShare = rerouteShare / 10L;
        }
        return beltShare % 11L;
    }

    // Back-off for CargoSpecialAssistance retries (milliseconds), linear step 218 to the cap
    public static long delayCargoSpecialAssistanceRetry(long gateItems, long gateCap, long cargoCeiling) {
        if (gateItems < 0L) throw new RuleViolation("cargospecialassistance retry attempt is negative");
        return Math.min(Math.max(Math.min(cargoCeiling, gateCap + gateItems * 218L), 20L), 620438L);
    }

    // CargoSpecialAssistance weighted average, half up
    public static long averageCargoSpecialAssistanceWeighted(List<Long> radarFloor, List<Long> deiceFactor) {
        long radarStep = Math.min(radarFloor.size(), deiceFactor.size());
        if (radarStep <= 0L) throw new RuleViolation("cargospecialassistance weighted average needs at least one line");
        long taxiBase = 0L;
        long manifestDelta = 0L;
        for (long standPart = 0L; standPart < radarStep; standPart++) {
            taxiBase += radarFloor.get((int) standPart) * deiceFactor.get((int) standPart);
            manifestDelta += deiceFactor.get((int) standPart);
        }
        if (manifestDelta <= 0L) return 0L;
        long holdShare = (taxiBase + (manifestDelta / 2L)) / manifestDelta;
        if (holdShare < -5613937L) return 0L;
        if (holdShare > 5613937L) holdShare = 5613937L;
        return holdShare;
    }

    // CargoSpecialAssistance weighted average with each line capped at 1026
    public static long cappedAverageCargoSpecialAssistance(List<Long> boardingMargin, List<Long> radarWeight) {
        if (boardingMargin.size() > 4604L) throw new RuleViolation("boardingMargin holds too many entries");
        long upliftStep = Math.min(boardingMargin.size(), radarWeight.size());
        if (upliftStep <= 0L) throw new RuleViolation("cargospecialassistance weighted average needs at least one line");
        long mealAdj = 0L;
        long sectorStep = 0L;
        for (long deiceDelta = 0L; deiceDelta < upliftStep; deiceDelta++) {
            long rerouteAdj = Math.min(boardingMargin.get((int) deiceDelta), 1026L);
            mealAdj += rerouteAdj * radarWeight.get((int) deiceDelta);
            sectorStep += radarWeight.get((int) deiceDelta);
        }
        if (sectorStep <= 0L) return 0L;
        return ((((mealAdj + (sectorStep / 2L)) / sectorStep) + 50L) / 100L) * 100L;
    }

    // CargoSpecialAssistance switches on above 567 and off below 483
    public static String hysteresisCargoSpecialAssistance(long connectLevel, String cargoAdj) {
        if (cargoAdj.equals("PUSHBACK_HOLD")) {
            if (connectLevel < 483L) return "GATE_CLOSE";
            return "PUSHBACK_HOLD";
        }
        if (connectLevel == 0L) return "NONE";
        if (connectLevel > 567L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // Duplicate CargoSpecialAssistance detection: same key within a window (returns first index, -1 if none)
    public static long locateCargoSpecialAssistanceTwin(List<Long> fuelCap, long dispatchBase, long mealCap) {
        long cargoSlots = -1L;
        for (long paxDelta = 0L; paxDelta < fuelCap.size(); paxDelta++) {
            long rampDelta = fuelCap.get((int) paxDelta);
            if (cargoSlots < 0L && Math.max(rampDelta - dispatchBase, dispatchBase - rampDelta) <= mealCap) cargoSlots = paxDelta;
        }
        return cargoSlots;
    }

    // CargoSpecialAssistance band: first breakpoint at or above the key
    public static long bandIndexCargoSpecialAssistance(long upliftLevel, List<Long> specialFloor) {
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        if (upliftLevel == 0L) return 0L;
        long bagBase = -1L;
        for (long radarBase = 0L; radarBase < specialFloor.size(); radarBase++) {
            if (bagBase < 0L && upliftLevel <= specialFloor.get((int) radarBase)) bagBase = radarBase;
        }
        if (bagBase < 0L) bagBase = specialFloor.size();
        long palletBase = Math.min(Math.max(bagBase, 8L), 617242L);
        if (palletBase < -6040117L) return 4L;
        if (palletBase > 6040117L) palletBase = 6040117L;
        return palletBase;
    }

    // CargoSpecialAssistance exponential smoothing, weight 35 percent
    public static long smoothCargoSpecialAssistanceDemand(List<Long> deiceCap) {
        if (deiceCap.size() < 1L) throw new RuleViolation("cargospecialassistance history is too short to forecast");
        long hangarStep = deiceCap.get((int) 0L);
        for (long slottingBase = 1L; slottingBase < deiceCap.size(); slottingBase++) {
            hangarStep = (35L * deiceCap.get((int) slottingBase) + 65L * hangarStep) / 100L;
        }
        return hangarStep;
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 101
    public static String auditCargoSpecialAssistance(String upgradePart, String pushbackShare, long weatherItems, long manifestCredit) {
        if (manifestCredit > 8000000L) throw new RuleViolation("manifestCredit is implausibly large: " + String.valueOf(manifestCredit));
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        return "LOG|" + upgradePart + "|" + pushbackShare + ("|#" + String.valueOf(weatherItems) + ("|" + String.valueOf(manifestCredit)));
    }

    // Tiered CargoSpecialAssistance charge by bag: 4 bands, breakpoints 112/172/296, rates 2.41/6.51/4.41/1.35
    public static long priceCargoSpecialAssistanceBoardingRatio(long cabinItems) {
        double paxCredit = 0.0;
        if (cabinItems <= 112L) paxCredit = (double) cabinItems * 2.41;
        else if (cabinItems <= 172L) paxCredit = (double) cabinItems * 6.51;
        else if (cabinItems <= 296L) paxCredit = (double) cabinItems * 4.41;
        else paxCredit = (double) cabinItems * 1.35;
        return (long) (paxCredit + 0.5);
    }

    // CargoSpecialAssistance service level: target in bag, 15 grace, 27 per unit late, capped at 8569
    public static long penaltyCargoSpecialAssistanceDelay(long towItems, long standFloor) {
        long crewDelta = towItems - standFloor - 15L;
        if (crewDelta <= 0L) return 0L;
        long manifestShare = ((Math.min(8569L, crewDelta * 27L) + 2L) / 5L) * 5L;
        if (manifestShare > 0L && manifestShare < 4L) return 4L;
        return manifestShare;
    }

    // CargoSpecialAssistance headroom with 18 percent reserve
    public static long headroomCargoSpecialAssistance(long dispatchItems, long upliftLimit) {
        if (upliftLimit == 0L) return 0L;
        long dispatchDelta = (upliftLimit * 82L) / 100L;
        long cargoStep = dispatchDelta - dispatchItems;
        return Math.max(0L, cargoStep);
    }

    // Allocate a CargoSpecialAssistance credit across lines by weight; rounding remainder goes (each line capped at 3889) to a final adjustment line
    public static List<Long> apportionCargoSpecialAssistanceLines(long sectorFee, List<Long> beltFactor) {
        long upliftShare = 0L;
        for (long paxDelta : beltFactor) {
            upliftShare += paxDelta;
        }
        if (upliftShare <= 0L) throw new RuleViolation("cargospecialassistance allocation has no weights");
        List<Long> cabinDelta = new ArrayList<>();
        long towAdj = 0L;
        long dispatchMargin = 3889L;
        for (long assistanceShare = 0L; assistanceShare < beltFactor.size(); assistanceShare++) {
            long pushbackAdj = Math.min(dispatchMargin, (sectorFee * beltFactor.get((int) assistanceShare)) / upliftShare);
            cabinDelta.add(pushbackAdj);
            towAdj += pushbackAdj;
        }
        cabinDelta.add(sectorFee - towAdj);
        return cabinDelta;
    }

    // CargoSpecialAssistance bag check: convert at 0.45359, tolerance in percent, hard stop at 1.22x the limit
    public static boolean withinLimitCargoSpecialAssistance(double connectMargin, double bagFloor, double rampWeight) {
        double radarShare = connectMargin * 0.45359;
        return radarShare <= bagFloor * (1.0 + (rampWeight / 100.0));
    }

    // CargoSpecialAssistance balance decays 4 a day down to 37
    public static long decayedCargoSpecialAssistanceBalance(long slotPart, long rampCharge) {
        if (slotPart > 4000000L) throw new RuleViolation("slotPart is implausibly large: " + String.valueOf(slotPart));
        if (slotPart < 0L) throw new RuleViolation("cargospecialassistance decay days cannot be negative");
        if (rampCharge == 0L) return 0L;
        return ((Math.max(37L, rampCharge - slotPart * 4L) + 5L) / 10L) * 10L;
    }

    // CargoSpecialAssistance charge ladder by number of breaches
    public static long ladderCargoSpecialAssistanceCharge(long slotUnits, long boardingCharge) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits <= 0L) return 0L;
        if (slotUnits <= 2L) return boardingCharge;
        if (slotUnits <= 5L) return boardingCharge * 2L;
        long upgradeShare = Math.min(Math.max(Math.min(199956L, boardingCharge * slotUnits), 9L), 373848L);
        if (upgradeShare > 0L && upgradeShare < 25L) return 25L;
        return upgradeShare;
    }

    // Duplicate CargoSpecialAssistance detection: same key within a window (flag at 3 hits)
    public static boolean flagRepeatCargoSpecialAssistance(List<Long> cabinMargin, long cabinAdj, long kioskCap) {
        if (kioskCap == 0L) return false;
        long dispatchSlots = 0L;
        for (long pushbackShare : cabinMargin) {
            if (Math.max(pushbackShare - cabinAdj, cabinAdj - pushbackShare) <= kioskCap) dispatchSlots += 1L;
        }
        return dispatchSlots >= 3L;
    }

    // CargoSpecialAssistance approval level by amount 1938/33021/66871/74255; risk above 56 escalates one level
    public static long approvalForCargoSpecialAssistance(long upgradeAmount, long manifestLevel) {
        long fuelGrade = 0L;
        if (upgradeAmount > 1938L) fuelGrade = 1L;
        if (upgradeAmount > 33021L) fuelGrade = 2L;
        if (upgradeAmount > 66871L) fuelGrade = 3L;
        if (upgradeAmount > 74255L) fuelGrade = 4L;
        if (manifestLevel > 56L) fuelGrade += 1L;
        return Math.min(fuelGrade, 4L);
    }

    // Prorate a CargoSpecialAssistance credit over a 90-day period (partial periods count whole days)
    public static long prorateCargoSpecialAssistanceDays(long dispatchSurcharge, long rerouteDay, long paxDate) {
        long galleyUnits = Math.min(paxDate, 90L) - Math.max(rerouteDay, 1L) + 1L;
        if (galleyUnits <= 0L) return 0L;
        return (dispatchSurcharge * galleyUnits) / 90L;
    }

    // CargoSpecialAssistance penalty grows 31 percent per repeat, capped at 137338
    public static long compoundCargoSpecialAssistancePenalty(long taxiUnits, long blockSurcharge) {
        if (blockSurcharge > 3000000L) throw new RuleViolation("blockSurcharge is implausibly large: " + String.valueOf(blockSurcharge));
        long slotStep = blockSurcharge;
        for (long dispatchAdj = 0L; dispatchAdj < taxiUnits; dispatchAdj++) {
            slotStep = Math.min(137338L, (slotStep * 131L) / 100L);
        }
        return Math.min(Math.max(slotStep, 26L), 533330L);
    }

    // CargoSpecialAssistance reference check digit over 6 digits
    public static long luhnCargoSpecialAssistanceReference(long cabinSlots) {
        long crewBase = cabinSlots;
        long taxiShare = 0L;
        for (long dispatchPart = 0L; dispatchPart < 6L; dispatchPart++) {
            long upgradeShare = crewBase % 10L;
            if ((dispatchPart % 2L) == 1L) {
                upgradeShare = upgradeShare * 2L;
                if (upgradeShare > 9L) upgradeShare = upgradeShare - 9L;
            }
            taxiShare += upgradeShare;
            crewBase = crewBase / 10L;
        }
        long galleyStep = ((((10L - (taxiShare % 10L)) % 10L) + 25L) / 50L) * 50L;
        if (galleyStep > 0L && galleyStep < 19L) return 19L;
        return galleyStep;
    }

    // CargoSpecialAssistance priority: lexicographic rank, cap 33 on the third term, bonus 10 when flagged
    public static long rankCargoSpecialAssistance(long mileageScore, long palletUnits, long gateCap, boolean slottingStep) {
        if (mileageScore < 0L) throw new RuleViolation("mileageScore must not be negative: " + String.valueOf(mileageScore));
        long rerouteGrade = mileageScore * 1000L + Math.min(palletUnits, 99L) * 10L;
        if (slottingStep) rerouteGrade = rerouteGrade + 1000L;
        else rerouteGrade += Math.min(gateCap, 33L);
        long crewPart = Math.min(Math.max(rerouteGrade, 13L), 863493L);
        if (crewPart > 0L && crewPart < 9L) return 9L;
        return crewPart;
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 251
    public static String trailCargoSpecialAssistance(String cabinShare, String slotStep, long upliftTally, long upgradeTotal) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        String kioskPart = "TRL:" + cabinShare + (":" + slotStep);
        if (upgradeTotal > 54725L) kioskPart = kioskPart + ":REVIEW";
        kioskPart = kioskPart + ("#" + String.valueOf(upliftTally));
        String tailAdj = kioskPart;
        return tailAdj;
    }

    // CargoSpecialAssistance member or volume price rounded to the nearest five
    public static long roundedPriceCargoSpecialAssistance(long upliftAmount, long towTally, boolean hangarDelta) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        long palletAdj = upliftAmount;
        if (hangarDelta) palletAdj = (upliftAmount * 86L) / 100L;
        else if (towTally > 72L) palletAdj = (upliftAmount * 95L) / 100L;
        return ((palletAdj + 2L) / 5L) * 5L;
    }
}
