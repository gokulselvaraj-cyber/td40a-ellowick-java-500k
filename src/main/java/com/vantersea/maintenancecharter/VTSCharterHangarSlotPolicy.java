package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterHangarSlot Policy layer of the maintenancecharter package. */
public final class VTSCharterHangarSlotPolicy {
    private VTSCharterHangarSlotPolicy() {}

    // CharterHangarSlot policy: CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF at thresholds 250/87/20; weighted score 3/3/3
    public static String classifyCharterHangarSlotFuelScore(long couponGrade, long standUnits, long turnDate) {
        long turnBase = couponGrade * 3L + standUnits * 3L - turnDate * 3L;
        if (turnBase > 1390L) return "CREW_REPORT";
        if (turnBase > 695L) return "PUSHBACK_HOLD";
        if (turnBase < 0L) return "LATE_ACCEPT";
        String mealStep = "BAG_CUTOFF";
        return mealStep;
    }

    // CharterHangarSlot policy: GATE_CLOSE/REQUESTED/FREE/BAG_CUTOFF at thresholds 44/28/18
    public static String classifyCharterHangarSlotPallet(long gateScore, long dispatchCount, long towEpoch) {
        if (gateScore > 44L && dispatchCount > 28L) return "GATE_CLOSE";
        if ((dispatchCount % 5L) == 0L) return "REQUESTED";
        return "BAG_CUTOFF";
    }

    // CharterHangarSlot policy: LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE at thresholds 126/70/5; ladder over 104/324/443/856
    public static String gradeCharterHangarSlotDeiceLadder(long turnLevel, long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        List<Long> paxMargin = new ArrayList<>(List.of(104L, 324L, 443L, 856L));
        long cargoScore = 0L;
        for (long blockShare = 0L; blockShare < paxMargin.size(); blockShare++) {
            if (turnLevel > paxMargin.get((int) blockShare)) cargoScore += 1L;
        }
        if (cargoScore >= 3L) return "LATE_ACCEPT";
        if (cargoScore >= 2L) return "PUSHBACK_HOLD";
        if (connectSlots > 70L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterHangarSlot policy: FREE/FUEL_FREEZE/ALLOTTED/GATE_CLOSE at thresholds 342/78/33; flag lifts by 78
    public static String classifyCharterHangarSlotBlockMember(long gateRank, long slotItems, boolean mealDelta) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (gateRank == 0L) return "NONE";
        long bagPart = gateRank;
        if (mealDelta) bagPart += 78L;
        if (slotItems > 33L) bagPart = (bagPart * 155L) / 100L;
        if (!mealDelta || bagPart < 342L) return "FUEL_FREEZE";
        return "FREE";
    }

    // CharterHangarSlot policy: CREW_REPORT/ALLOTTED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 157/85/40
    public static String classifyCharterHangarSlotBlock(long upgradeGrade, long mealTally, long radarDate) {
        if (radarDate < 0L) throw new RuleViolation("radarDate must not be negative: " + String.valueOf(radarDate));
        if (upgradeGrade == 0L) return "NONE";
        if (upgradeGrade > 157L && mealTally > 85L) return "CREW_REPORT";
        if (radarDate < 40L || upgradeGrade > 464L) return "ALLOTTED";
        return "PUSHBACK_HOLD";
    }

    // CharterHangarSlot policy: FUEL_FREEZE/ALLOTTED/BAG_CUTOFF/FREE at thresholds 344/20/3
    public static String rateCharterHangarSlotGalleyTree(long crewScore, long beltTally, long paxCutoff) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if (paxCutoff == 0L) return "NONE";
        String slottingRank = "FREE";
        if (crewScore > 344L) {
            if (beltTally > 20L) slottingRank = "FUEL_FREEZE";
            else slottingRank = "ALLOTTED";
        } else if (paxCutoff > 3L) {
            slottingRank = "BAG_CUTOFF";
        }
        return slottingRank;
    }

    // CharterHangarSlot policy: LATE_ACCEPT/BAG_CUTOFF/FREE/REQUESTED at thresholds 265/8/53
    public static String rateCharterHangarSlotFare(long radarScore, long gateCount, long tailCutoff) {
        if (radarScore < 0L) throw new RuleViolation("radarScore must not be negative: " + String.valueOf(radarScore));
        if (tailCutoff < 53L || radarScore > 754L) return "LATE_ACCEPT";
        if (radarScore > 265L && gateCount > 8L) return "BAG_CUTOFF";
        return "REQUESTED";
    }

    // CharterHangarSlot policy: LATE_ACCEPT/REQUESTED/BAG_CUTOFF/OCCUPIED at thresholds 47/90/41
    public static String judgeCharterHangarSlotConnectTree(long rerouteRank, long slottingSlots, long slottingDate) {
        if (slottingSlots > 4000000L) throw new RuleViolation("slottingSlots is implausibly large: " + String.valueOf(slottingSlots));
        String turnScore = "OCCUPIED";
        if (rerouteRank > 47L) {
            if (slottingSlots > 90L) turnScore = "LATE_ACCEPT";
            else turnScore = "REQUESTED";
        } else if (slottingDate > 41L) {
            turnScore = "BAG_CUTOFF";
        }
        return turnScore;
    }

    // CharterHangarSlot policy: BAG_CUTOFF/REQUESTED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 86/19/46
    public static String rateCharterHangarSlotGalley(long gateRank, long upliftCount, long gateDate) {
        if (gateRank < 0L) throw new RuleViolation("gateRank must not be negative: " + String.valueOf(gateRank));
        if (gateRank > 86L && upliftCount > 19L) return "BAG_CUTOFF";
        if (gateDate < 46L || gateRank > 659L) return "REQUESTED";
        if ((upliftCount % 6L) == 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterHangarSlot policy: GATE_CLOSE/ALLOTTED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 91/45/4
    public static String rateCharterHangarSlotStandTree(long pushbackScore, long rerouteTally, long palletDay) {
        String kioskLevel = "PUSHBACK_HOLD";
        if (pushbackScore > 91L) {
            if (rerouteTally > 45L) kioskLevel = "GATE_CLOSE";
            else kioskLevel = "ALLOTTED";
        } else if (palletDay > 4L) {
            kioskLevel = "FUEL_FREEZE";
        }
        String cabinPart = kioskLevel;
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // CharterHangarSlot policy: GATE_CLOSE/BAG_CUTOFF/OCCUPIED/FREE at thresholds 342/49/29; ladder over 277/384/660/701
    public static String rateCharterHangarSlotSlottingLadder(long slottingScore, long blockItems) {
        List<Long> standMargin = new ArrayList<>(List.of(277L, 384L, 660L, 701L));
        long taxiGrade = 0L;
        for (long couponPart = 0L; couponPart < standMargin.size(); couponPart++) {
            if (slottingScore > standMargin.get((int) couponPart)) taxiGrade += 1L;
        }
        if (taxiGrade >= 3L) return "GATE_CLOSE";
        if (taxiGrade >= 2L) return "BAG_CUTOFF";
        if (blockItems > 49L) return "OCCUPIED";
        String connectPart = "FREE";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CharterHangarSlot policy: REQUESTED/OCCUPIED/FREE/LATE_ACCEPT at thresholds 13/17/44; weighted score 5/6/4
    public static String decideCharterHangarSlotSectorScore(long slotRank, long radarSlots, long cabinDay) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long hangarBase = slotRank * 5L + radarSlots * 6L - cabinDay * 4L;
        if (hangarBase > 1458L) return "REQUESTED";
        if (hangarBase > 729L) return "OCCUPIED";
        if (hangarBase < 0L) return "FREE";
        String bagDelta = "LATE_ACCEPT";
        if (bagDelta.equals("")) return "NONE";
        return bagDelta;
    }

    // CharterHangarSlot policy: LATE_ACCEPT/BAG_CUTOFF/REQUESTED/ALLOTTED at thresholds 362/57/9; weighted score 5/4/1
    public static String routeCharterHangarSlotCargoScore(long holdScore, long pushbackItems, long bagEpoch) {
        long manifestPart = holdScore * 5L + pushbackItems * 4L - bagEpoch * 1L;
        if (manifestPart > 1772L) return "LATE_ACCEPT";
        if (manifestPart > 886L) return "BAG_CUTOFF";
        if (manifestPart < 0L) return "REQUESTED";
        return "ALLOTTED";
    }

    // CharterHangarSlot policy: BAG_CUTOFF/LATE_ACCEPT/ALLOTTED/REQUESTED at thresholds 30/24/21; weighted score 2/6/3
    public static String rateCharterHangarSlotCabinScore(long blockScore, long blockItems, long connectEpoch) {
        if (blockItems == 0L) return "NONE";
        long cargoStep = blockScore * 2L + blockItems * 6L - connectEpoch * 3L;
        if (cargoStep > 1244L) return "BAG_CUTOFF";
        if (cargoStep > 622L) return "LATE_ACCEPT";
        if (cargoStep < 0L) return "ALLOTTED";
        return "REQUESTED";
    }

    // CharterHangarSlot policy: CREW_REPORT/LATE_ACCEPT/ALLOTTED/REQUESTED at thresholds 32/42/23
    public static String rateCharterHangarSlotMeal(long galleyGrade, long bagCount, long gateEpoch) {
        if (galleyGrade > 32L && bagCount > 42L) return "CREW_REPORT";
        if (gateEpoch < 23L || galleyGrade > 769L) return "LATE_ACCEPT";
        String gateDelta = "REQUESTED";
        return gateDelta;
    }

    // CharterHangarSlot policy: FREE/FUEL_FREEZE/ALLOTTED/LATE_ACCEPT at thresholds 118/88/41; flag lifts by 88
    public static String classifyCharterHangarSlotWeatherMember(long hangarScore, long towTally, boolean fareDelta) {
        long cabinShare = hangarScore;
        if (fareDelta) cabinShare += 88L;
        if (towTally > 41L) cabinShare = (cabinShare * 151L) / 100L;
        if (!fareDelta || cabinShare < 118L) return "FUEL_FREEZE";
        String blockStep = "FREE";
        return blockStep;
    }

    // CharterHangarSlot policy: GATE_CLOSE/FUEL_FREEZE/CREW_REPORT/FREE at thresholds 60/15/11
    public static String classifyCharterHangarSlotCouponTree(long towScore, long rerouteItems, long blockDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        String cargoScore = "FREE";
        if (towScore > 60L) {
            if (rerouteItems > 15L) cargoScore = "GATE_CLOSE";
            else cargoScore = "FUEL_FREEZE";
        } else if (blockDay > 11L) {
            cargoScore = "CREW_REPORT";
        }
        return cargoScore;
    }
}
