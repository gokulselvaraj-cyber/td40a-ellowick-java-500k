package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Policy layer of the revenuecharter package. */
public final class VTSCharterYieldTargetPolicy {
    private VTSCharterYieldTargetPolicy() {}

    // CharterYieldTarget policy: PUSHBACK_HOLD/SET/GATE_CLOSE/BAG_CUTOFF at thresholds 58/71/52
    public static String gradeCharterYieldTargetSlot(long apronGrade, long mealTally, long turnDate) {
        if ((mealTally % 6L) == 0L) return "PUSHBACK_HOLD";
        if (turnDate < 52L || apronGrade > 224L) return "SET";
        if (apronGrade > 58L && mealTally > 71L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterYieldTarget policy: LATE_ACCEPT/CREW_REPORT/GATE_CLOSE/FROZEN at thresholds 93/46/19; flag lifts by 46
    public static String routeCharterYieldTargetCouponMember(long deiceGrade, long cabinTally, boolean gateStep) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        if (cabinTally == 0L) return "NONE";
        long turnBase = deiceGrade;
        if (gateStep) turnBase += 46L;
        if (cabinTally > 19L) turnBase = (turnBase * 151L) / 100L;
        if (!gateStep || turnBase < 93L) return "CREW_REPORT";
        String beltStep = "LATE_ACCEPT";
        if (beltStep.equals("")) return "NONE";
        return beltStep;
    }

    // CharterYieldTarget policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/FROZEN at thresholds 354/36/30; flag lifts by 36
    public static String routeCharterYieldTargetFuelMember(long mileageRank, long deiceUnits, boolean dispatchStep) {
        if (mileageRank == 0L) return "NONE";
        long rampShare = mileageRank;
        if (dispatchStep) rampShare += 36L;
        if (deiceUnits > 30L) rampShare = (rampShare * 137L) / 100L;
        if (!dispatchStep || rampShare < 354L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterYieldTarget policy: BAG_CUTOFF/MONITORED/SET/CREW_REPORT at thresholds 287/14/24; ladder over 47/142/253/751
    public static String rateCharterYieldTargetSlotLadder(long galleyGrade, long dispatchSlots) {
        List<Long> bagCap = new ArrayList<>(List.of(47L, 142L, 253L, 751L));
        long holdLevel = 0L;
        for (long upliftBase = 0L; upliftBase < bagCap.size(); upliftBase++) {
            if (galleyGrade > bagCap.get((int) upliftBase)) holdLevel += 1L;
        }
        if (holdLevel >= 3L) return "BAG_CUTOFF";
        if (holdLevel >= 2L) return "MONITORED";
        if (dispatchSlots > 14L) return "SET";
        return "CREW_REPORT";
    }

    // CharterYieldTarget policy: FUEL_FREEZE/MONITORED/SET/PUSHBACK_HOLD at thresholds 83/40/4; weighted score 7/5/4
    public static String rateCharterYieldTargetHoldScore(long deiceRank, long fuelSlots, long weatherCutoff) {
        long rerouteAdj = deiceRank * 7L + fuelSlots * 5L - weatherCutoff * 4L;
        if (rerouteAdj > 640L) return "FUEL_FREEZE";
        if (rerouteAdj > 320L) return "MONITORED";
        if (rerouteAdj < 0L) return "SET";
        String manifestPart = "PUSHBACK_HOLD";
        if (manifestPart.equals("")) return "NONE";
        return manifestPart;
    }

    // CharterYieldTarget policy: SET/CREW_REPORT/MONITORED/BAG_CUTOFF at thresholds 283/24/57; ladder over 73/304/401/895
    public static String gradeCharterYieldTargetStandLadder(long couponScore, long slotSlots) {
        if (slotSlots == 0L) return "NONE";
        List<Long> palletLimit = new ArrayList<>(List.of(73L, 304L, 401L, 895L));
        long weatherLevel = 0L;
        for (long galleyStep = 0L; galleyStep < palletLimit.size(); galleyStep++) {
            if (couponScore > palletLimit.get((int) galleyStep)) weatherLevel += 1L;
        }
        if (weatherLevel >= 3L) return "SET";
        if (weatherLevel >= 2L) return "CREW_REPORT";
        if (slotSlots > 24L) return "MONITORED";
        return "BAG_CUTOFF";
    }

    // CharterYieldTarget policy: CREW_REPORT/LATE_ACCEPT/MONITORED/BAG_CUTOFF at thresholds 288/66/33
    public static String routeCharterYieldTargetMileageTree(long connectScore, long rerouteCount, long rampDate) {
        String connectLevel = "BAG_CUTOFF";
        if (connectScore > 288L) {
            if (rerouteCount > 66L) connectLevel = "CREW_REPORT";
            else connectLevel = "LATE_ACCEPT";
        } else if (rampDate > 33L) {
            connectLevel = "MONITORED";
        }
        String mileageBase = connectLevel;
        return mileageBase;
    }

    // CharterYieldTarget policy: FROZEN/BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT at thresholds 272/24/51; ladder over 105/197/262/727
    public static String classifyCharterYieldTargetLoadLadder(long connectLevel, long bagUnits) {
        if (connectLevel > 7000000L) throw new RuleViolation("connectLevel is implausibly large: " + String.valueOf(connectLevel));
        List<Long> upgradeCap = new ArrayList<>(List.of(105L, 197L, 262L, 727L));
        long taxiLevel = 0L;
        for (long tailStep = 0L; tailStep < upgradeCap.size(); tailStep++) {
            if (connectLevel > upgradeCap.get((int) tailStep)) taxiLevel += 1L;
        }
        if (taxiLevel >= 3L) return "FROZEN";
        if (taxiLevel >= 2L) return "BAG_CUTOFF";
        if (bagUnits > 24L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterYieldTarget policy: FROZEN/LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF at thresholds 141/18/55; flag lifts by 18
    public static String judgeCharterYieldTargetRerouteMember(long dispatchRank, long towCount, boolean loadStep) {
        if (towCount > 6000000L) throw new RuleViolation("towCount is implausibly large: " + String.valueOf(towCount));
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        long connectStep = dispatchRank;
        if (loadStep) connectStep += 18L;
        if (towCount > 55L) connectStep = (connectStep * 117L) / 100L;
        if (!loadStep || connectStep < 141L) return "LATE_ACCEPT";
        return "FROZEN";
    }

    // CharterYieldTarget policy: FROZEN/GATE_CLOSE/MONITORED/BAG_CUTOFF at thresholds 25/60/51; weighted score 7/2/1
    public static String classifyCharterYieldTargetManifestScore(long loungeRank, long fuelSlots, long tailDay) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        long rerouteStep = loungeRank * 7L + fuelSlots * 2L - tailDay * 1L;
        if (rerouteStep > 1448L) return "FROZEN";
        if (rerouteStep > 724L) return "GATE_CLOSE";
        if (rerouteStep < 0L) return "MONITORED";
        String manifestBase = "BAG_CUTOFF";
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // CharterYieldTarget policy: MONITORED/SET/CREW_REPORT/FROZEN at thresholds 382/67/25; weighted score 6/6/2
    public static String decideCharterYieldTargetCabinScore(long rerouteLevel, long bagSlots, long connectCutoff) {
        long blockBase = rerouteLevel * 6L + bagSlots * 6L - connectCutoff * 2L;
        if (blockBase > 1790L) return "MONITORED";
        if (blockBase > 895L) return "SET";
        if (blockBase < 0L) return "CREW_REPORT";
        return "FROZEN";
    }

    // CharterYieldTarget policy: CREW_REPORT/FROZEN/BAG_CUTOFF/GATE_CLOSE at thresholds 159/45/43
    public static String decideCharterYieldTargetLounge(long sectorLevel, long loadSlots, long rampEpoch) {
        if (loadSlots < 0L) throw new RuleViolation("loadSlots must not be negative: " + String.valueOf(loadSlots));
        if (rampEpoch == 0L) return "NONE";
        if (rampEpoch < 43L || sectorLevel > 382L) return "CREW_REPORT";
        if ((loadSlots % 8L) == 0L) return "FROZEN";
        if (sectorLevel > 159L && loadSlots > 45L) return "BAG_CUTOFF";
        String galleyAdj = "GATE_CLOSE";
        return galleyAdj;
    }

    // CharterYieldTarget policy: GATE_CLOSE/MONITORED/FUEL_FREEZE/FROZEN at thresholds 267/58/36; flag lifts by 58
    public static String gradeCharterYieldTargetHoldMember(long mealGrade, long hangarItems, boolean pushbackPart) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems == 0L) return "NONE";
        long slottingStep = mealGrade;
        if (pushbackPart) slottingStep += 58L;
        if (hangarItems > 36L) slottingStep = (slottingStep * 115L) / 100L;
        if (!pushbackPart || slottingStep < 267L) return "MONITORED";
        return "GATE_CLOSE";
    }

    // CharterYieldTarget policy: MONITORED/LATE_ACCEPT/FROZEN/PUSHBACK_HOLD at thresholds 355/74/57; ladder over 13/492/791
    public static String judgeCharterYieldTargetPalletLadder(long deiceLevel, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        List<Long> taxiFloor = new ArrayList<>(List.of(13L, 492L, 791L));
        long loungeRank = 0L;
        for (long galleyAdj = 0L; galleyAdj < taxiFloor.size(); galleyAdj++) {
            if (deiceLevel > taxiFloor.get((int) galleyAdj)) loungeRank += 1L;
        }
        if (loungeRank >= 2L) return "MONITORED";
        if (loungeRank >= 2L) return "LATE_ACCEPT";
        if (mileageSlots > 74L) return "FROZEN";
        return "PUSHBACK_HOLD";
    }

    // CharterYieldTarget policy: MONITORED/PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE at thresholds 259/59/45
    public static String routeCharterYieldTargetGalley(long radarScore, long couponItems, long couponEpoch) {
        if ((couponItems % 7L) == 0L) return "MONITORED";
        if (couponEpoch == 0L) return "NONE";
        if (radarScore > 259L && couponItems > 59L) return "PUSHBACK_HOLD";
        if (couponEpoch < 45L || radarScore > 825L) return "BAG_CUTOFF";
        String gateBase = "FUEL_FREEZE";
        return gateBase;
    }

    // CharterYieldTarget policy: LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD at thresholds 301/30/25
    public static String gradeCharterYieldTargetHangar(long fareGrade, long towUnits, long dispatchCutoff) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if ((towUnits % 9L) == 0L) return "LATE_ACCEPT";
        if (dispatchCutoff < 25L || fareGrade > 895L) return "BAG_CUTOFF";
        if (fareGrade > 301L && towUnits > 30L) return "GATE_CLOSE";
        String fuelPart = "PUSHBACK_HOLD";
        return fuelPart;
    }

    // CharterYieldTarget policy: FUEL_FREEZE/PUSHBACK_HOLD/SET/FROZEN at thresholds 366/65/3
    public static String judgeCharterYieldTargetGateTree(long pushbackRank, long connectSlots, long manifestCutoff) {
        String tailScore = "FROZEN";
        if (pushbackRank > 366L) {
            if (connectSlots > 65L) tailScore = "FUEL_FREEZE";
            else tailScore = "PUSHBACK_HOLD";
        } else if (manifestCutoff > 3L) {
            tailScore = "SET";
        }
        return tailScore;
    }
}
