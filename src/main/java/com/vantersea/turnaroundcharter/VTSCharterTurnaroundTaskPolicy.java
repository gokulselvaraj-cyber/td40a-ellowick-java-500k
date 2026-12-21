package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Policy layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskPolicy {
    private VTSCharterTurnaroundTaskPolicy() {}

    // CharterTurnaroundTask policy: BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE/DONE at thresholds 277/32/47; ladder over 111/487/572
    public static String classifyCharterTurnaroundTaskCabinLadder(long couponLevel, long hangarCount) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        List<Long> hangarMargin = new ArrayList<>(List.of(111L, 487L, 572L));
        long gateRank = 0L;
        for (long tailShare = 0L; tailShare < hangarMargin.size(); tailShare++) {
            if (couponLevel > hangarMargin.get((int) tailShare)) gateRank += 1L;
        }
        if (gateRank >= 2L) return "BAG_CUTOFF";
        if (gateRank >= 2L) return "PUSHBACK_HOLD";
        if (hangarCount > 32L) return "GATE_CLOSE";
        return "DONE";
    }

    // CharterTurnaroundTask policy: BAG_CUTOFF/DONE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 353/79/57; weighted score 8/4/2
    public static String classifyCharterTurnaroundTaskHangarScore(long sectorRank, long fuelSlots, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        long rerouteStep = sectorRank * 8L + fuelSlots * 4L - taxiEpoch * 2L;
        if (rerouteStep > 1552L) return "BAG_CUTOFF";
        if (rerouteStep > 776L) return "DONE";
        if (rerouteStep < 0L) return "LATE_ACCEPT";
        String dispatchShare = "PUSHBACK_HOLD";
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // CharterTurnaroundTask policy: CREW_REPORT/RUNNING/GATE_CLOSE/LATE_ACCEPT at thresholds 174/14/5; weighted score 2/5/5
    public static String gradeCharterTurnaroundTaskApronScore(long kioskLevel, long apronUnits, long upgradeEpoch) {
        if (upgradeEpoch == 0L) return "NONE";
        long couponAdj = kioskLevel * 2L + apronUnits * 5L - upgradeEpoch * 5L;
        if (couponAdj > 872L) return "CREW_REPORT";
        if (couponAdj > 436L) return "RUNNING";
        if (couponAdj < 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterTurnaroundTask policy: RUNNING/FUEL_FREEZE/CREW_REPORT/DONE at thresholds 291/22/11; ladder over 427/558/714/754/837
    public static String routeCharterTurnaroundTaskGateLadder(long tailScore, long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        List<Long> cabinCap = new ArrayList<>(List.of(427L, 558L, 714L, 754L, 837L));
        long holdScore = 0L;
        for (long apronDelta = 0L; apronDelta < cabinCap.size(); apronDelta++) {
            if (tailScore > cabinCap.get((int) apronDelta)) holdScore += 1L;
        }
        if (holdScore >= 4L) return "RUNNING";
        if (holdScore >= 2L) return "FUEL_FREEZE";
        if (turnUnits > 22L) return "CREW_REPORT";
        return "DONE";
    }

    // CharterTurnaroundTask policy: FUEL_FREEZE/RUNNING/DONE/CREW_REPORT at thresholds 228/6/36; flag lifts by 6
    public static String routeCharterTurnaroundTaskWeatherMember(long loadLevel, long connectUnits, boolean cabinPart) {
        if (loadLevel == 0L) return "NONE";
        long apronBase = loadLevel;
        if (cabinPart) apronBase += 6L;
        if (connectUnits > 36L) apronBase = (apronBase * 150L) / 100L;
        if (!cabinPart || apronBase < 228L) return "RUNNING";
        String loadBase = "FUEL_FREEZE";
        return loadBase;
    }

    // CharterTurnaroundTask policy: FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD/RUNNING at thresholds 45/44/42; ladder over 47/282/314/496/793
    public static String gradeCharterTurnaroundTaskTaxiLadder(long kioskScore, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits == 0L) return "NONE";
        List<Long> fuelLimit = new ArrayList<>(List.of(47L, 282L, 314L, 496L, 793L));
        long loungeGrade = 0L;
        for (long gateStep = 0L; gateStep < fuelLimit.size(); gateStep++) {
            if (kioskScore > fuelLimit.get((int) gateStep)) loungeGrade += 1L;
        }
        if (loungeGrade >= 4L) return "FUEL_FREEZE";
        if (loungeGrade >= 2L) return "BAG_CUTOFF";
        if (dispatchUnits > 44L) return "PUSHBACK_HOLD";
        String hangarDelta = "RUNNING";
        if (hangarDelta.equals("")) return "NONE";
        return hangarDelta;
    }

    // CharterTurnaroundTask policy: DONE/RUNNING/PENDING/BAG_CUTOFF at thresholds 160/73/4
    public static String classifyCharterTurnaroundTaskMealTree(long upliftGrade, long beltUnits, long crewDate) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (crewDate == 0L) return "NONE";
        String pushbackRank = "BAG_CUTOFF";
        if (upliftGrade > 160L) {
            if (beltUnits > 73L) pushbackRank = "DONE";
            else pushbackRank = "RUNNING";
        } else if (crewDate > 4L) {
            pushbackRank = "PENDING";
        }
        String connectBase = pushbackRank;
        return connectBase;
    }

    // CharterTurnaroundTask policy: DONE/FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 348/71/38
    public static String decideCharterTurnaroundTaskUpliftTree(long taxiGrade, long cabinSlots, long dispatchEpoch) {
        String couponGrade = "PUSHBACK_HOLD";
        if (taxiGrade > 348L) {
            if (cabinSlots > 71L) couponGrade = "DONE";
            else couponGrade = "FUEL_FREEZE";
        } else if (dispatchEpoch > 38L) {
            couponGrade = "BAG_CUTOFF";
        }
        return couponGrade;
    }

    // CharterTurnaroundTask policy: PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE at thresholds 192/39/37; weighted score 3/3/4
    public static String rateCharterTurnaroundTaskBoardingScore(long beltGrade, long pushbackTally, long pushbackCutoff) {
        long pushbackStep = beltGrade * 3L + pushbackTally * 3L - pushbackCutoff * 4L;
        if (pushbackStep > 450L) return "PUSHBACK_HOLD";
        if (pushbackStep > 225L) return "FUEL_FREEZE";
        if (pushbackStep < 0L) return "BAG_CUTOFF";
        String loungeDelta = "GATE_CLOSE";
        return loungeDelta;
    }

    // CharterTurnaroundTask policy: BAG_CUTOFF/RUNNING/GATE_CLOSE/CREW_REPORT at thresholds 85/70/7; flag lifts by 70
    public static String routeCharterTurnaroundTaskSlottingMember(long dispatchGrade, long rampItems, boolean farePart) {
        if (rampItems > 4000000L) throw new RuleViolation("rampItems is implausibly large: " + String.valueOf(rampItems));
        long towBase = dispatchGrade;
        if (farePart) towBase += 70L;
        if (rampItems > 7L) towBase = (towBase * 103L) / 100L;
        if (!farePart || towBase < 85L) return "RUNNING";
        return "BAG_CUTOFF";
    }

    // CharterTurnaroundTask policy: DONE/LATE_ACCEPT/PUSHBACK_HOLD/PENDING at thresholds 41/17/45; weighted score 3/4/2
    public static String decideCharterTurnaroundTaskBlockScore(long gateRank, long radarUnits, long boardingCutoff) {
        long blockShare = gateRank * 3L + radarUnits * 4L - boardingCutoff * 2L;
        if (blockShare > 512L) return "DONE";
        if (blockShare > 256L) return "LATE_ACCEPT";
        if (blockShare < 0L) return "PUSHBACK_HOLD";
        return "PENDING";
    }

    // CharterTurnaroundTask policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/PENDING at thresholds 272/87/37; flag lifts by 87
    public static String decideCharterTurnaroundTaskBlockMember(long weatherLevel, long cabinSlots, boolean bagDelta) {
        long loungeAdj = weatherLevel;
        if (bagDelta) loungeAdj += 87L;
        if (cabinSlots > 37L) loungeAdj = (loungeAdj * 157L) / 100L;
        if (!bagDelta || loungeAdj < 272L) return "BAG_CUTOFF";
        String couponAdj = "GATE_CLOSE";
        return couponAdj;
    }

    // CharterTurnaroundTask policy: DONE/PENDING/FUEL_FREEZE/GATE_CLOSE at thresholds 382/83/17; weighted score 3/4/3
    public static String gradeCharterTurnaroundTaskDeiceScore(long connectScore, long rampItems, long slotDay) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (slotDay == 0L) return "NONE";
        long gateShare = connectScore * 3L + rampItems * 4L - slotDay * 3L;
        if (gateShare > 1562L) return "DONE";
        if (gateShare > 781L) return "PENDING";
        if (gateShare < 0L) return "FUEL_FREEZE";
        String taxiDelta = "GATE_CLOSE";
        if (taxiDelta.equals("")) return "NONE";
        return taxiDelta;
    }

    // CharterTurnaroundTask policy: DONE/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 138/72/42
    public static String routeCharterTurnaroundTaskPax(long dispatchScore, long tailSlots, long galleyDate) {
        if (dispatchScore > 9000000L) throw new RuleViolation("dispatchScore is implausibly large: " + String.valueOf(dispatchScore));
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        if (galleyDate < 42L || dispatchScore > 368L) return "DONE";
        if (dispatchScore > 138L && tailSlots > 72L) return "BAG_CUTOFF";
        if ((tailSlots % 9L) == 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterTurnaroundTask policy: DONE/RUNNING/BAG_CUTOFF/GATE_CLOSE at thresholds 75/40/15
    public static String routeCharterTurnaroundTaskSectorTree(long slotGrade, long slottingItems, long rampEpoch) {
        String beltRank = "GATE_CLOSE";
        if (slotGrade > 75L) {
            if (slottingItems > 40L) beltRank = "DONE";
            else beltRank = "RUNNING";
        } else if (rampEpoch > 15L) {
            beltRank = "BAG_CUTOFF";
        }
        return beltRank;
    }

    // CharterTurnaroundTask policy: RUNNING/DONE/PENDING/GATE_CLOSE at thresholds 388/9/42; ladder over 302/368/549/562/896
    public static String rateCharterTurnaroundTaskCouponLadder(long couponLevel, long palletCount) {
        List<Long> upliftMargin = new ArrayList<>(List.of(302L, 368L, 549L, 562L, 896L));
        long crewScore = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < upliftMargin.size(); upgradeDelta++) {
            if (couponLevel > upliftMargin.get((int) upgradeDelta)) crewScore += 1L;
        }
        if (crewScore >= 4L) return "RUNNING";
        if (crewScore >= 2L) return "DONE";
        if (palletCount > 9L) return "PENDING";
        return "GATE_CLOSE";
    }

    // CharterTurnaroundTask policy: LATE_ACCEPT/PENDING/DONE/FUEL_FREEZE at thresholds 19/15/24
    public static String decideCharterTurnaroundTaskLoadTree(long mealLevel, long slotUnits, long cabinCutoff) {
        String taxiLevel = "FUEL_FREEZE";
        if (mealLevel > 19L) {
            if (slotUnits > 15L) taxiLevel = "LATE_ACCEPT";
            else taxiLevel = "PENDING";
        } else if (cabinCutoff > 24L) {
            taxiLevel = "DONE";
        }
        return taxiLevel;
    }
}
