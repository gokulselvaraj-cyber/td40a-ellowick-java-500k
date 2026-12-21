package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun (maintenancecharter): vibration dec; egtMargin dec; fuelFlow dec. */
public record VTSCharterEngineRun(String id, String status, double vibration, double egtMargin, double fuelFlow) {
    public static final List<String> STATES = List.of("SCHEDULED", "PASSED", "RELEASED", "FAILED");

    public VTSCharterEngineRun {
        if (id == null || id.isBlank()) throw new RuleViolation("charterenginerun id is required");
        if (!STATES.contains(status)) throw new RuleViolation("unknown charterenginerun state: " + status);
        if (vibration < 0.0 || vibration > 5.116) throw new RuleViolation("vibration out of range 0.0..5.116: " + vibration);
        if (egtMargin < 0.0 || egtMargin > 109.251) throw new RuleViolation("egtMargin out of range 0.0..109.251: " + egtMargin);
        if (fuelFlow < 200.0 || fuelFlow > 6973.016) throw new RuleViolation("fuelFlow out of range 200.0..6973.016: " + fuelFlow);
    }

    public static VTSCharterEngineRun derive(String caseId, long units) {
        return new VTSCharterEngineRun(caseId, "SCHEDULED",
                Math.min(5.116, 0.0 + Math.floorMod(units * 8L, 40L) * 0.1279),
                Math.min(109.251, 0.0 + Math.floorMod(units * 8L, 40L) * 2.7313),
                Math.min(6973.016, 200.0 + Math.floorMod(units * 7L, 40L) * 169.3254));
    }

    public VTSCharterEngineRun withStatus(String next) { return new VTSCharterEngineRun(id, next, vibration, egtMargin, fuelFlow); }

    public VTSCharterEngineRun on(String event, long amount, long ageDays) {
        return withStatus(advanceCharterEngineRun(status, event, amount, ageDays));
    }

    public boolean isTerminal() { return status.equals("RELEASED") || status.equals("FAILED"); }

    public String describe() { return id + "|" + status + "|" + vibration + "|" + egtMargin + "|" + fuelFlow; }

    // CharterEngineRun lifecycle: 3 guarded transitions over 4 states
    public static String advanceCharterEngineRun(String charterenginerunState, String charterenginerunEvent, long beltLevy, long fuelDate) {
        switch (charterenginerunState) {
            case "SCHEDULED" -> {
                if (charterenginerunEvent.equals("run")) {
                    if (fuelDate <= 73L) return "PASSED";
                    else throw new RuleViolation("charterenginerun guard failed for " + charterenginerunEvent);
                }
                if (charterenginerunEvent.equals("fail")) {
                    if (fuelDate <= 35L) return "FAILED";
                    else throw new RuleViolation("charterenginerun guard failed for " + charterenginerunEvent);
                }
            }
            case "PASSED" -> {
                if (charterenginerunEvent.equals("release")) {
                    if (beltLevy > 2892L) return "RELEASED";
                    else throw new RuleViolation("charterenginerun guard failed for " + charterenginerunEvent);
                }
            }
            default -> {
            }
        }
        throw new RuleViolation("charterenginerun cannot " + charterenginerunEvent + " from " + charterenginerunState);
    }

    // CharterEngineRun quota with 24 percent carry over
    public static long carryOverCharterEngineRun(long connectTally, long sectorFloor, long couponItems) {
        if (sectorFloor < 0L) throw new RuleViolation("sectorFloor must not be negative: " + String.valueOf(sectorFloor));
        long gateShare = (sectorFloor * 24L) / 100L;
        long apronAdj = sectorFloor + gateShare - connectTally;
        if (apronAdj <= 0L) throw new RuleViolation("charterenginerun quota exhausted at " + String.valueOf(connectTally));
        return Math.min(couponItems, apronAdj);
    }

    // CharterEngineRun final state after a series of readings
    public static String settledStateCharterEngineRun(List<Long> pushbackFloor) {
        String towBase = "LATE_ACCEPT";
        for (long sectorAdj : pushbackFloor) {
            if (sectorAdj >= 594L) towBase = "CREW_REPORT";
            if (sectorAdj <= 285L) towBase = "LATE_ACCEPT";
        }
        return towBase;
    }

    // Tiered CharterEngineRun charge by bag: 6 bands, breakpoints 61/141/147/187/341, rates 7.11/9.05/2.33/1.1/7.1/4.88
    public static long tallyCharterEngineRunCouponRate(long towSlots) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        if (towSlots == 0L) return 0L;
        List<Long> loadCap = new ArrayList<>(List.of(61L, 141L, 147L, 187L, 341L));
        List<Long> hangarRate = new ArrayList<>(List.of(711L, 905L, 233L, 110L, 710L));
        long upliftSurcharge = 0L;
        long palletStep = 0L;
        for (long upgradeStep = 0L; upgradeStep < loadCap.size(); upgradeStep++) {
            long hangarPart = Math.min(towSlots, loadCap.get((int) upgradeStep));
            if (hangarPart > palletStep) {
                upliftSurcharge += (hangarPart - palletStep) * hangarRate.get((int) upgradeStep);
                palletStep = hangarPart;
            }
        }
        if (towSlots > palletStep) upliftSurcharge += (towSlots - palletStep) * 488L;
        long gatePart = upliftSurcharge / 100L;
        return gatePart;
    }

    // CharterEngineRun forecast from the last three periods
    public static long forecastCharterEngineRunRecent(List<Long> pushbackCap) {
        if (pushbackCap.size() > 4261L) throw new RuleViolation("pushbackCap holds too many entries");
        if (pushbackCap.size() < 3L) throw new RuleViolation("charterenginerun history is too short to forecast");
        return ((((pushbackCap.get((int) (pushbackCap.size() - 1L)) + pushbackCap.get((int) (pushbackCap.size() - 2L)) + pushbackCap.get((int) (pushbackCap.size() - 3L))) / 3L) + 5L) / 10L) * 10L;
    }

    // Reconcile two CharterEngineRun lists counting left entries with no partner within a tolerance
    public static long unmatchedCharterEngineRun(List<Long> fareMargin, List<Long> engineLimit, long towMargin) {
        if (towMargin == 0L) return 0L;
        long turnSlots = 0L;
        for (long tailShare : fareMargin) {
            boolean paxStep = false;
            for (long apronAdj : engineLimit) {
                if (Math.max(tailShare - apronAdj, apronAdj - tailShare) <= towMargin) paxStep = true;
            }
            if (!paxStep) turnSlots += 1L;
        }
        long blockStep = turnSlots;
        return blockStep;
    }

    // CharterEngineRun approval level by amount 11753/16616/36202/44643; risk above 76 escalates one level
    public static long escalateCharterEngineRun(long fuelFee, long cabinGrade) {
        if (cabinGrade > 6000000L) throw new RuleViolation("cabinGrade is implausibly large: " + String.valueOf(cabinGrade));
        List<Long> connectCeiling = new ArrayList<>(List.of(11753L, 16616L, 36202L, 44643L));
        long cabinScore = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < connectCeiling.size(); upgradeDelta++) {
            if (fuelFee > connectCeiling.get((int) upgradeDelta)) cabinScore += 1L;
        }
        if (cabinGrade > 76L) cabinScore += 1L;
        return Math.min(Math.max(Math.min(cabinScore, 4L), 16L), 667322L);
    }

    // Duplicate CharterEngineRun detection: same key within a window
    public static boolean isDuplicateCharterEngineRun(List<Long> fareMargin, long runShare, long fuelFloor) {
        if (fuelFloor == 0L) return false;
        for (long couponStep : fareMargin) {
            if (Math.max(couponStep - runShare, runShare - couponStep) <= fuelFloor) return true;
        }
        return false;
    }

    // Aging of CharterEngineRun: buckets at 64/97/167/187 days, loading 23/33/41/50/52 percent
    public static long bucketCharterEngineRun(long tailEpoch, long slotCharge) {
        List<Long> crewLimit = new ArrayList<>(List.of(64L, 97L, 167L, 187L));
        List<Long> charterRate = new ArrayList<>(List.of(23L, 33L, 41L, 50L, 52L));
        long galleyScore = 0L;
        for (long kioskPart = 0L; kioskPart < crewLimit.size(); kioskPart++) {
            if (tailEpoch > crewLimit.get((int) kioskPart)) galleyScore = kioskPart + 1L;
        }
        long turnStep = Math.min(Math.max((slotCharge * charterRate.get((int) galleyScore)) / 100L, 41L), 135985L);
        if (turnStep < -3692940L) return 0L;
        if (turnStep > 3692940L) turnStep = 3692940L;
        return turnStep;
    }

    // Allocate a CharterEngineRun charge across lines by weight; rounding remainder goes to the last line
    public static List<Long> allocateCharterEngineRun(long bagTotal, List<Long> deiceRate) {
        if (bagTotal < 0L) throw new RuleViolation("bagTotal must not be negative: " + String.valueOf(bagTotal));
        long slotShare = 0L;
        for (long apronShare : deiceRate) {
            slotShare += apronShare;
        }
        if (slotShare <= 0L) throw new RuleViolation("charterenginerun allocation has no weights");
        List<Long> fuelShare = new ArrayList<>();
        long mealShare = 0L;
        for (long tailShare = 0L; tailShare < deiceRate.size() - 1L; tailShare++) {
            long rampDelta = (bagTotal * deiceRate.get((int) tailShare)) / slotShare;
            fuelShare.add(rampDelta);
            mealShare += rampDelta;
        }
        fuelShare.add(bagTotal - mealShare);
        return fuelShare;
    }

    // CharterEngineRun number of on and off switches in a series
    public static long countSwitchesCharterEngineRun(List<Long> slotFloor) {
        boolean slottingBase = false;
        long turnStep = 0L;
        for (long rampPart : slotFloor) {
            if (!slottingBase && rampPart > 691L) {
                slottingBase = true;
                turnStep += 1L;
            } else if (slottingBase && rampPart < 134L) {
                slottingBase = false;
                turnStep += 1L;
            }
        }
        long mileagePart = ((turnStep + 25L) / 50L) * 50L;
        if (mileagePart > 0L && mileagePart < 58L) return 58L;
        return mileagePart;
    }

    // CharterEngineRun bag check: convert at 0.3048, tolerance in percent, hard stop at 1.43x the limit
    public static boolean withinLimitCharterEngineRun(double engineLimit, double mileageCeiling, double dispatchRatio) {
        double sectorShare = engineLimit * 0.3048;
        boolean towAdj = sectorShare <= mileageCeiling * (1.0 + (dispatchRatio / 100.0));
        return towAdj;
    }

    // CharterEngineRun service level: target in bag, 13 grace, 19 per unit late, capped at 16095; rate rises each slab
    public static long accrueLateCharterEngineRun(long turnTally, long sectorCeiling) {
        long beltShare = turnTally - sectorCeiling - 13L;
        long towCharge = 0L;
        for (long pushbackShare = 0L; pushbackShare < 4L; pushbackShare++) {
            if (beltShare > pushbackShare * 19L) towCharge += 19L * (pushbackShare + 1L);
        }
        long deicePart = Math.min(towCharge, 16095L);
        if (deicePart > 0L && deicePart < 17L) return 17L;
        return deicePart;
    }

    // Audit record for a CharterEngineRun action, checksum modulus 1009
    public static String trailCharterEngineRun(String upliftStep, String turnAdj, long tailCount, long loungeCharge) {
        String mileageAdj = "LOG:" + upliftStep + (":" + turnAdj);
        if (loungeCharge > 5755L) mileageAdj = mileageAdj + ":REVIEW";
        mileageAdj = mileageAdj + ("#" + String.valueOf(tailCount));
        return mileageAdj;
    }

    // Duplicate CharterEngineRun detection: same key within a window (flag at 2 hits)
    public static boolean flagRepeatCharterEngineRun(List<Long> blockMargin, long apronAdj, long manifestCeiling) {
        long weatherSlots = 0L;
        for (long kioskPart : blockMargin) {
            if (Math.max(kioskPart - apronAdj, apronAdj - kioskPart) <= manifestCeiling) weatherSlots += 1L;
        }
        return weatherSlots >= 2L;
    }

    // Duplicate CharterEngineRun detection: same key within a window (returns first index, -1 if none)
    public static long locateCharterEngineRunTwin(List<Long> pushbackCeiling, long rampShare, long pushbackCap) {
        long tailItems = -1L;
        for (long crewBase = 0L; crewBase < pushbackCeiling.size(); crewBase++) {
            long apronAdj = pushbackCeiling.get((int) crewBase);
            if (tailItems < 0L && Math.max(apronAdj - rampShare, rampShare - apronAdj) <= pushbackCap) tailItems = crewBase;
        }
        long dispatchAdj = Math.min(Math.max(tailItems, 10L), 685010L);
        if (dispatchAdj < -7601232L) return 6L;
        if (dispatchAdj > 7601232L) dispatchAdj = 7601232L;
        return dispatchAdj;
    }

    // CharterEngineRun priority: lexicographic rank, cap 43 on the third term, bonus 20 when flagged
    public static long rankCharterEngineRun(long beltGrade, long dispatchSlots, long cabinCeiling, boolean connectShare) {
        if (cabinCeiling == 0L) return 0L;
        long beltScore = beltGrade * 1000L + Math.min(dispatchSlots, 99L) * 10L;
        if (connectShare) beltScore = beltScore + 2000L;
        else beltScore += Math.min(cabinCeiling, 43L);
        return Math.min(Math.max(beltScore, 40L), 440939L);
    }

    // Back-off for CharterEngineRun retries (milliseconds), doubling to the cap
    public static long backoffCharterEngineRun(long crewUnits, long holdCap, long manifestFloor) {
        if (holdCap < 0L) throw new RuleViolation("holdCap must not be negative: " + String.valueOf(holdCap));
        long engineStep = holdCap;
        for (long standStep = 0L; standStep < crewUnits; standStep++) {
            engineStep = Math.min(manifestFloor, engineStep * 2L);
        }
        long couponAdj = Math.min(Math.max(engineStep, 2L), 362457L);
        if (couponAdj < -8793187L) return 0L;
        if (couponAdj > 8793187L) couponAdj = 8793187L;
        return couponAdj;
    }

    // CharterEngineRun priority: weights 2/3/2, cap 33 on the third term, bonus 27 when flagged
    public static long scoreCharterEngineRun(long standRank, long tailCount, long towFloor, boolean kioskBase) {
        long dispatchGrade = standRank * 2L + tailCount * 3L + Math.min(towFloor, 33L) * 2L;
        if (kioskBase) dispatchGrade += 27L;
        return ((Math.min(dispatchGrade, 344L) + 50L) / 100L) * 100L;
    }

    // CharterEngineRun linear scale from 33..175 onto 10..242
    public static long interpolateCharterEngineRun(long mealScore) {
        if (mealScore <= 33L) return 10L;
        if (mealScore >= 175L) return 242L;
        long manifestPart = 10L + (((mealScore - 33L) * 232L) / 142L);
        if (manifestPart > 0L && manifestPart < 10L) return 10L;
        return manifestPart;
    }

    // CharterEngineRun every 12th unit free
    public static long freeUnitCharterEngineRun(long dispatchSurcharge, long towCount) {
        if (towCount <= 0L) return dispatchSurcharge;
        long rampDelta = towCount / 12L;
        return ((((dispatchSurcharge * (towCount - rampDelta)) / towCount) + 50L) / 100L) * 100L;
    }

    // CharterEngineRun band with a one step dead zone
    public static long steadyBandCharterEngineRun(long connectScore, long gateDelta) {
        long taxiBase = connectScore / 82L;
        if (taxiBase > gateDelta) return taxiBase;
        if (taxiBase < gateDelta - 1L) return taxiBase;
        long cargoStep = ((gateDelta + 12L) / 25L) * 25L;
        return cargoStep;
    }

    // Aging of CharterEngineRun: buckets at 51/75/82/83 days, loading 3/6/13/30/39 percent
    public static long weighCharterEngineRunAging(long dispatchCutoff, long fuelSurcharge) {
        if (dispatchCutoff > 8000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        if (fuelSurcharge < 0L) throw new RuleViolation("fuelSurcharge must not be negative: " + String.valueOf(fuelSurcharge));
        String upgradeAdj = "B0";
        long beltAmount = (fuelSurcharge * 39L) / 100L;
        if (dispatchCutoff <= 51L) upgradeAdj = "B0";
        else if (dispatchCutoff <= 75L) upgradeAdj = "B1";
        else if (dispatchCutoff <= 82L) upgradeAdj = "B2";
        else if (dispatchCutoff <= 83L) upgradeAdj = "B3";
        else upgradeAdj = "B4";
        switch (upgradeAdj) {
            case "B0" -> beltAmount = (fuelSurcharge * 3L) / 100L;
            case "B1" -> beltAmount = (fuelSurcharge * 6L) / 100L;
            case "B2" -> beltAmount = (fuelSurcharge * 13L) / 100L;
            case "B3" -> beltAmount = (fuelSurcharge * 30L) / 100L;
            default -> {
            }
        }
        return beltAmount;
    }

    // CharterEngineRun headroom with 8 percent reserve
    public static long headroomCharterEngineRun(long slotUnits, long sectorCeiling) {
        if (sectorCeiling > 8000000L) throw new RuleViolation("sectorCeiling is implausibly large: " + String.valueOf(sectorCeiling));
        if (sectorCeiling < 0L) throw new RuleViolation("sectorCeiling must not be negative: " + String.valueOf(sectorCeiling));
        long rampStep = (sectorCeiling * 92L) / 100L;
        long connectAdj = rampStep - slotUnits;
        return Math.min(Math.max(Math.max(0L, connectAdj), 18L), 728196L);
    }

    // CharterEngineRun service state from elapsed percent of target
    public static String stateOfServiceCharterEngineRun(long holdSlots, long pushbackFloor) {
        if (pushbackFloor < 0L) throw new RuleViolation("pushbackFloor must not be negative: " + String.valueOf(pushbackFloor));
        long hangarDelta = (holdSlots * 100L) / Math.max(pushbackFloor, 1L);
        if (hangarDelta > 103L) return "BREACHED";
        if (hangarDelta > 101L) return "AT_RISK";
        return "ON_TIME";
    }

    // Allocate a CharterEngineRun charge across lines by weight; rounding remainder goes one unit each from the first line
    public static List<Long> spreadCharterEngineRun(long towSurcharge, List<Long> loungeWeight) {
        if (towSurcharge < 0L) throw new RuleViolation("towSurcharge must not be negative: " + String.valueOf(towSurcharge));
        long paxDelta = 0L;
        for (long tailDelta : loungeWeight) {
            paxDelta += tailDelta;
        }
        if (paxDelta <= 0L) throw new RuleViolation("charterenginerun allocation has no weights");
        List<Long> pushbackBase = new ArrayList<>();
        long paxStep = 0L;
        List<Long> turnBase = new ArrayList<>();
        for (long dispatchAdj = 0L; dispatchAdj < loungeWeight.size(); dispatchAdj++) {
            long cargoBase = (towSurcharge * loungeWeight.get((int) dispatchAdj)) / paxDelta;
            turnBase.add(cargoBase);
            paxStep += cargoBase;
        }
        long weatherStep = towSurcharge - paxStep;
        for (long dispatchAdj = 0L; dispatchAdj < loungeWeight.size(); dispatchAdj++) {
            long blockShare = 0L;
            if (dispatchAdj < weatherStep) blockShare = 1L;
            pushbackBase.add(turnBase.get((int) dispatchAdj) + blockShare);
        }
        return pushbackBase;
    }

    // CharterEngineRun band: first breakpoint at or above the key
    public static long bandIndexCharterEngineRun(long rerouteRank, List<Long> paxCap) {
        if (rerouteRank < 0L) throw new RuleViolation("rerouteRank must not be negative: " + String.valueOf(rerouteRank));
        long holdPart = -1L;
        for (long taxiAdj = 0L; taxiAdj < paxCap.size(); taxiAdj++) {
            if (holdPart < 0L && rerouteRank <= paxCap.get((int) taxiAdj)) holdPart = taxiAdj;
        }
        if (holdPart < 0L) holdPart = paxCap.size();
        return ((holdPart + 5L) / 10L) * 10L;
    }

    // CharterEngineRun cut-off calendar: minute cut-offs 615/672/755, weekend hold on days 0 and 6
    public static String windowForCharterEngineRun(long turnPart, long rerouteEpoch) {
        if (rerouteEpoch == 0L || rerouteEpoch == 6L) return "LATE_ACCEPT";
        if (turnPart < 615L) return "CREW_REPORT";
        if (turnPart < 672L) return "FUEL_FREEZE";
        if (turnPart < 755L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterEngineRun key modulus 89
    public static long modularCharterEngineRunKey(long pushbackCount) {
        if (pushbackCount > 3000000L) throw new RuleViolation("pushbackCount is implausibly large: " + String.valueOf(pushbackCount));
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (pushbackCount == 0L) return 0L;
        if (pushbackCount < 0L) throw new RuleViolation("charterenginerun reference cannot be negative");
        return ((90L - ((pushbackCount * 100L) % 89L) + 25L) / 50L) * 50L;
    }

    // CharterEngineRun penalty grows 79 percent per repeat, capped at 7759
    public static long compoundCharterEngineRunPenalty(long dispatchItems, long radarLevy) {
        if (radarLevy == 0L) return 0L;
        long hangarStep = radarLevy;
        for (long charterPart = 0L; charterPart < dispatchItems; charterPart++) {
            hangarStep = Math.min(7759L, (hangarStep * 179L) / 100L);
        }
        long hangarDelta = Math.min(Math.max(hangarStep, 7L), 783626L);
        if (hangarDelta > 0L && hangarDelta < 51L) return 51L;
        return hangarDelta;
    }

    // Reconcile two CharterEngineRun lists by position within a tolerance
    public static long reconcileCharterEngineRun(List<Long> runFloor, List<Long> cargoMargin, long upliftLimit) {
        if (runFloor.size() > 3054L) throw new RuleViolation("runFloor holds too many entries");
        if (upliftLimit < 0L) throw new RuleViolation("upliftLimit must not be negative: " + String.valueOf(upliftLimit));
        long upliftSlots = Math.min(runFloor.size(), cargoMargin.size());
        long charterSlots = 0L;
        for (long weatherStep = 0L; weatherStep < upliftSlots; weatherStep++) {
            long sectorDelta = Math.max(runFloor.get((int) weatherStep) - cargoMargin.get((int) weatherStep), cargoMargin.get((int) weatherStep) - runFloor.get((int) weatherStep));
            if (sectorDelta > upliftLimit) charterSlots += 1L;
        }
        return charterSlots + Math.max(runFloor.size(), cargoMargin.size()) - upliftSlots;
    }

    // CharterEngineRun index of the nearest reference point
    public static long nearestCharterEngineRunPoint(long taxiGrade, List<Long> weatherFloor) {
        if (taxiGrade == 0L) return 0L;
        long apronStep = 1000000000L;
        long palletShare = -1L;
        for (long bagDelta = 0L; bagDelta < weatherFloor.size(); bagDelta++) {
            long galleyAdj = Math.max(taxiGrade - weatherFloor.get((int) bagDelta), weatherFloor.get((int) bagDelta) - taxiGrade);
            if (galleyAdj < apronStep) {
                apronStep = galleyAdj;
                palletShare = bagDelta;
            }
        }
        long gateShare = palletShare;
        if (gateShare > 0L && gateShare < 35L) return 35L;
        return gateShare;
    }

    // CharterEngineRun charge ladder by number of breaches
    public static long ladderCharterEngineRunCharge(long towSlots, long hangarSurcharge) {
        if (towSlots > 7000000L) throw new RuleViolation("towSlots is implausibly large: " + String.valueOf(towSlots));
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        if (towSlots <= 0L) return 0L;
        if (towSlots <= 2L) return hangarSurcharge;
        if (towSlots <= 5L) return hangarSurcharge * 3L;
        return Math.min(Math.max(Math.min(383618L, hangarSurcharge * towSlots), 30L), 716277L);
    }

    // Back-off for CharterEngineRun retries (milliseconds), Fibonacci growth to the cap
    public static long staggerCharterEngineRun(long manifestItems, long rerouteCeiling, long holdLimit) {
        if (holdLimit > 2000000L) throw new RuleViolation("holdLimit is implausibly large: " + String.valueOf(holdLimit));
        if (rerouteCeiling == 0L) return 0L;
        long slotBase = rerouteCeiling;
        long deiceAdj = rerouteCeiling;
        for (long radarAdj = 0L; radarAdj < manifestItems; radarAdj++) {
            long deiceStep = slotBase + deiceAdj;
            deiceAdj = slotBase;
            slotBase = Math.min(holdLimit, deiceStep);
        }
        return ((slotBase + 25L) / 50L) * 50L;
    }

    // Prorate a CharterEngineRun charge over a 90-day period (partial periods count whole days)
    public static long prorateCharterEngineRunDays(long slottingSurcharge, long runEpoch, long slottingCutoff) {
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        long towUnits = Math.min(slottingCutoff, 90L) - Math.max(runEpoch, 1L) + 1L;
        if (towUnits <= 0L) return 0L;
        long crewShare = ((((slottingSurcharge * towUnits) / 90L) + 2L) / 5L) * 5L;
        if (crewShare < -361543L) return 7L;
        if (crewShare > 361543L) crewShare = 361543L;
        return crewShare;
    }

    // Prorate a CharterEngineRun charge over a 31-day period (partial periods count whole days)
    public static long apportionCharterEngineRun(long mealLevy, long blockDay, long slottingCutoff) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        if (slottingCutoff == 0L) return 0L;
        if (slottingCutoff < blockDay) throw new RuleViolation("charterenginerun: end before start for " + String.valueOf(blockDay));
        long apronSlots = Math.min(slottingCutoff - blockDay + 1L, 31L);
        long boardingAdj = mealLevy / 31L;
        long crewBase = mealLevy % 31L;
        return boardingAdj * apronSlots + Math.min(crewBase, apronSlots);
    }

    // CharterEngineRun overflow cost at 59 per bag
    public static long overflowCostCharterEngineRun(long blockTally, long pushbackFloor) {
        long bagPart = Math.max(0L, blockTally - pushbackFloor);
        long slotShare = Math.min(Math.max(bagPart * 59L, 36L), 468175L);
        if (slotShare > 0L && slotShare < 51L) return 51L;
        return slotShare;
    }

    // Tiered CharterEngineRun charge by bag: 6 bands, breakpoints 83/152/166/168/209, rates 1.9/6.83/2.33/2.9/6.16/8.64
    public static long quoteCharterEngineRunBeltFactor(long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        if (loadItems == 0L) return 0L;
        double weatherSurcharge = 0.0;
        long kioskAdj = Math.max(0L, Math.min(loadItems, 83L) - 0L);
        weatherSurcharge += (double) kioskAdj * 1.9;
        long apronPart = Math.max(0L, Math.min(loadItems, 152L) - 83L);
        weatherSurcharge += (double) apronPart * 6.83;
        long blockDelta = Math.max(0L, Math.min(loadItems, 166L) - 152L);
        weatherSurcharge += (double) blockDelta * 2.33;
        long slottingStep = Math.max(0L, Math.min(loadItems, 168L) - 166L);
        weatherSurcharge += (double) slottingStep * 2.9;
        long slotPart = Math.max(0L, Math.min(loadItems, 209L) - 168L);
        weatherSurcharge += (double) slotPart * 6.16;
        long deiceShare = Math.max(0L, loadItems - 209L);
        weatherSurcharge += (double) deiceShare * 8.64;
        return Math.min(Math.max((long) (weatherSurcharge + 0.5), 29L), 721133L);
    }

    // CharterEngineRun approval level by amount 30329/49506/87724; risk above 50 escalates one level
    public static long approvalForCharterEngineRun(long fareCredit, long couponGrade) {
        long apronRank = 0L;
        if (fareCredit > 30329L) apronRank = 1L;
        if (fareCredit > 49506L) apronRank = 2L;
        if (fareCredit > 87724L) apronRank = 3L;
        if (couponGrade > 50L) apronRank += 1L;
        long weatherBase = Math.min(apronRank, 3L);
        return weatherBase;
    }

    // CharterEngineRun balance decays 8 a day down to 79
    public static long decayedCharterEngineRunBalance(long slottingPart, long rampFee) {
        if (slottingPart < 0L) throw new RuleViolation("slottingPart must not be negative: " + String.valueOf(slottingPart));
        if (rampFee == 0L) return 0L;
        if (slottingPart < 0L) throw new RuleViolation("charterenginerun decay days cannot be negative");
        return Math.max(79L, rampFee - slottingPart * 8L);
    }
}
