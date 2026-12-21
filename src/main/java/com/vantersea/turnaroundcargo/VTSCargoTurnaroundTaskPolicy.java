package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Policy layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskPolicy {
    private VTSCargoTurnaroundTaskPolicy() {}

    // CargoTurnaroundTask policy: RUNNING/PENDING/LATE_ACCEPT/GATE_CLOSE at thresholds 260/73/40
    public static String routeCargoTurnaroundTaskPallet(long bagRank, long kioskSlots, long palletCutoff) {
        if (bagRank > 260L && kioskSlots > 73L) return "RUNNING";
        if (bagRank == 0L) return "NONE";
        if (palletCutoff < 40L || bagRank > 824L) return "PENDING";
        return "GATE_CLOSE";
    }

    // CargoTurnaroundTask policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/RUNNING at thresholds 55/17/37; flag lifts by 17
    public static String classifyCargoTurnaroundTaskSectorMember(long upgradeLevel, long fuelCount, boolean blockShare) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (fuelCount == 0L) return "NONE";
        long bagAdj = upgradeLevel;
        if (blockShare) bagAdj += 17L;
        if (fuelCount > 37L) bagAdj = (bagAdj * 123L) / 100L;
        if (!blockShare || bagAdj < 55L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CargoTurnaroundTask policy: PENDING/SKIPPED/RUNNING/BAG_CUTOFF at thresholds 190/51/5
    public static String routeCargoTurnaroundTaskPalletTree(long towRank, long beltCount, long connectEpoch) {
        String fuelRank = "BAG_CUTOFF";
        if (towRank > 190L) {
            if (beltCount > 51L) fuelRank = "PENDING";
            else fuelRank = "SKIPPED";
        } else if (connectEpoch > 5L) {
            fuelRank = "RUNNING";
        }
        String rerouteShare = fuelRank;
        return rerouteShare;
    }

    // CargoTurnaroundTask policy: LATE_ACCEPT/RUNNING/SKIPPED/BAG_CUTOFF at thresholds 371/22/8
    public static String gradeCargoTurnaroundTaskSlotting(long upgradeGrade, long taxiTally, long pushbackEpoch) {
        if (upgradeGrade < 0L) throw new RuleViolation("upgradeGrade must not be negative: " + String.valueOf(upgradeGrade));
        if (pushbackEpoch < 8L || upgradeGrade > 618L) return "LATE_ACCEPT";
        if ((taxiTally % 4L) == 0L) return "RUNNING";
        if (upgradeGrade > 371L && taxiTally > 22L) return "SKIPPED";
        return "BAG_CUTOFF";
    }

    // CargoTurnaroundTask policy: DONE/LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF at thresholds 101/61/20; ladder over 195/210/332
    public static String routeCargoTurnaroundTaskFareLadder(long loadLevel, long fuelCount) {
        List<Long> blockMargin = new ArrayList<>(List.of(195L, 210L, 332L));
        long mealGrade = 0L;
        for (long taxiShare = 0L; taxiShare < blockMargin.size(); taxiShare++) {
            if (loadLevel > blockMargin.get((int) taxiShare)) mealGrade += 1L;
        }
        if (mealGrade >= 2L) return "DONE";
        if (mealGrade >= 2L) return "LATE_ACCEPT";
        if (fuelCount > 61L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoTurnaroundTask policy: SKIPPED/BAG_CUTOFF/PUSHBACK_HOLD/DONE at thresholds 257/32/26; flag lifts by 32
    public static String rateCargoTurnaroundTaskRerouteMember(long deiceLevel, long weatherCount, boolean mileageStep) {
        if (deiceLevel < 0L) throw new RuleViolation("deiceLevel must not be negative: " + String.valueOf(deiceLevel));
        long dispatchPart = deiceLevel;
        if (mileageStep) dispatchPart += 32L;
        if (weatherCount > 26L) dispatchPart = (dispatchPart * 157L) / 100L;
        if (!mileageStep || dispatchPart < 257L) return "BAG_CUTOFF";
        return "SKIPPED";
    }

    // CargoTurnaroundTask policy: FUEL_FREEZE/RUNNING/DONE/PUSHBACK_HOLD at thresholds 156/18/59
    public static String routeCargoTurnaroundTaskReroute(long crewScore, long hangarUnits, long holdDay) {
        if (holdDay < 59L || crewScore > 390L) return "FUEL_FREEZE";
        if (crewScore > 156L && hangarUnits > 18L) return "RUNNING";
        return "PUSHBACK_HOLD";
    }

    // CargoTurnaroundTask policy: LATE_ACCEPT/BAG_CUTOFF/DONE/PUSHBACK_HOLD at thresholds 78/23/6
    public static String judgeCargoTurnaroundTaskCrew(long pushbackRank, long fuelCount, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (pushbackRank > 78L && fuelCount > 23L) return "LATE_ACCEPT";
        if ((fuelCount % 9L) == 0L) return "BAG_CUTOFF";
        String gatePart = "PUSHBACK_HOLD";
        return gatePart;
    }

    // CargoTurnaroundTask policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE at thresholds 70/68/43
    public static String rateCargoTurnaroundTaskBagTree(long deiceLevel, long rampSlots, long mileageDay) {
        String cargoLevel = "FUEL_FREEZE";
        if (deiceLevel > 70L) {
            if (rampSlots > 68L) cargoLevel = "GATE_CLOSE";
            else cargoLevel = "PUSHBACK_HOLD";
        } else if (mileageDay > 43L) {
            cargoLevel = "BAG_CUTOFF";
        }
        return cargoLevel;
    }

    // CargoTurnaroundTask policy: PUSHBACK_HOLD/LATE_ACCEPT/DONE/SKIPPED at thresholds 53/13/54
    public static String gradeCargoTurnaroundTaskGate(long kioskGrade, long towSlots, long slottingCutoff) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        if (slottingCutoff < 54L || kioskGrade > 533L) return "PUSHBACK_HOLD";
        if (kioskGrade > 53L && towSlots > 13L) return "LATE_ACCEPT";
        return "SKIPPED";
    }

    // CargoTurnaroundTask policy: DONE/SKIPPED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 300/52/16; flag lifts by 52
    public static String decideCargoTurnaroundTaskHoldMember(long taxiLevel, long weatherTally, boolean loungeDelta) {
        long mealPart = taxiLevel;
        if (loungeDelta) mealPart += 52L;
        if (weatherTally > 16L) mealPart = (mealPart * 133L) / 100L;
        if (!loungeDelta || mealPart < 300L) return "SKIPPED";
        return "DONE";
    }

    // CargoTurnaroundTask policy: SKIPPED/PENDING/DONE/BAG_CUTOFF at thresholds 390/49/39; weighted score 3/2/5
    public static String decideCargoTurnaroundTaskTaxiScore(long upliftLevel, long manifestSlots, long radarCutoff) {
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        long pushbackStep = upliftLevel * 3L + manifestSlots * 2L - radarCutoff * 5L;
        if (pushbackStep > 1062L) return "SKIPPED";
        if (pushbackStep > 531L) return "PENDING";
        if (pushbackStep < 0L) return "DONE";
        String towShare = "BAG_CUTOFF";
        return towShare;
    }

    // CargoTurnaroundTask policy: LATE_ACCEPT/RUNNING/CREW_REPORT/FUEL_FREEZE at thresholds 59/32/5; weighted score 8/7/5
    public static String classifyCargoTurnaroundTaskCouponScore(long towLevel, long upgradeItems, long mealDate) {
        if (towLevel < 0L) throw new RuleViolation("towLevel must not be negative: " + String.valueOf(towLevel));
        long loungeStep = towLevel * 8L + upgradeItems * 7L - mealDate * 5L;
        if (loungeStep > 1226L) return "LATE_ACCEPT";
        if (loungeStep > 613L) return "RUNNING";
        if (loungeStep < 0L) return "CREW_REPORT";
        String hangarBase = "FUEL_FREEZE";
        return hangarBase;
    }

    // CargoTurnaroundTask policy: BAG_CUTOFF/SKIPPED/PENDING/GATE_CLOSE at thresholds 292/33/15; flag lifts by 33
    public static String classifyCargoTurnaroundTaskCabinMember(long fareScore, long cargoSlots, boolean towPart) {
        long connectStep = fareScore;
        if (towPart) connectStep += 33L;
        if (cargoSlots > 15L) connectStep = (connectStep * 159L) / 100L;
        if (!towPart || connectStep < 292L) return "SKIPPED";
        return "BAG_CUTOFF";
    }

    // CargoTurnaroundTask policy: PUSHBACK_HOLD/SKIPPED/GATE_CLOSE/FUEL_FREEZE at thresholds 326/89/13
    public static String gradeCargoTurnaroundTaskHold(long connectGrade, long beltItems, long hangarDate) {
        if (beltItems > 2000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        if (connectGrade > 326L && beltItems > 89L) return "PUSHBACK_HOLD";
        if ((beltItems % 5L) == 0L) return "SKIPPED";
        return "FUEL_FREEZE";
    }

    // CargoTurnaroundTask policy: PENDING/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 144/30/14
    public static String gradeCargoTurnaroundTaskHoldTree(long tailGrade, long mealCount, long paxEpoch) {
        String crewGrade = "BAG_CUTOFF";
        if (tailGrade > 144L) {
            if (mealCount > 30L) crewGrade = "PENDING";
            else crewGrade = "PUSHBACK_HOLD";
        } else if (paxEpoch > 14L) {
            crewGrade = "GATE_CLOSE";
        }
        String palletBase = crewGrade;
        return palletBase;
    }

    // CargoTurnaroundTask policy: LATE_ACCEPT/GATE_CLOSE/DONE/PUSHBACK_HOLD at thresholds 27/43/9; weighted score 3/2/2
    public static String rateCargoTurnaroundTaskCargoScore(long manifestLevel, long deiceSlots, long galleyEpoch) {
        if (manifestLevel < 0L) throw new RuleViolation("manifestLevel must not be negative: " + String.valueOf(manifestLevel));
        long manifestStep = manifestLevel * 3L + deiceSlots * 2L - galleyEpoch * 2L;
        if (manifestStep > 520L) return "LATE_ACCEPT";
        if (manifestStep > 260L) return "GATE_CLOSE";
        if (manifestStep < 0L) return "DONE";
        return "PUSHBACK_HOLD";
    }
}
