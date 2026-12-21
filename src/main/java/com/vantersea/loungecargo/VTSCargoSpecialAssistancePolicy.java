package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Policy layer of the loungecargo package. */
public final class VTSCargoSpecialAssistancePolicy {
    private VTSCargoSpecialAssistancePolicy() {}

    // CargoSpecialAssistance policy: PUSHBACK_HOLD/CREW_REPORT/REQUESTED/GATE_CLOSE at thresholds 224/54/24
    public static String gradeCargoSpecialAssistanceBlock(long upliftLevel, long upliftTally, long couponCutoff) {
        if (upliftLevel > 224L && upliftTally > 54L) return "PUSHBACK_HOLD";
        if (couponCutoff < 24L || upliftLevel > 239L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CargoSpecialAssistance policy: FUEL_FREEZE/PUSHBACK_HOLD/REQUESTED/LATE_ACCEPT at thresholds 112/70/47; weighted score 8/2/4
    public static String judgeCargoSpecialAssistanceDispatchScore(long crewScore, long apronUnits, long bagDate) {
        long taxiPart = crewScore * 8L + apronUnits * 2L - bagDate * 4L;
        if (taxiPart > 1390L) return "FUEL_FREEZE";
        if (taxiPart > 695L) return "PUSHBACK_HOLD";
        if (taxiPart < 0L) return "REQUESTED";
        String galleyBase = "LATE_ACCEPT";
        if (galleyBase.equals("")) return "NONE";
        return galleyBase;
    }

    // CargoSpecialAssistance policy: DROPPED/LATE_ACCEPT/CREW_REPORT/ASSIGNED at thresholds 270/36/47
    public static String judgeCargoSpecialAssistanceBoardingTree(long galleyGrade, long cargoTally, long mileageDate) {
        if (galleyGrade > 5000000L) throw new RuleViolation("galleyGrade is implausibly large: " + String.valueOf(galleyGrade));
        if (galleyGrade < 0L) throw new RuleViolation("galleyGrade must not be negative: " + String.valueOf(galleyGrade));
        String cargoGrade = "ASSIGNED";
        if (galleyGrade > 270L) {
            if (cargoTally > 36L) cargoGrade = "DROPPED";
            else cargoGrade = "LATE_ACCEPT";
        } else if (mileageDate > 47L) {
            cargoGrade = "CREW_REPORT";
        }
        return cargoGrade;
    }

    // CargoSpecialAssistance policy: ASSIGNED/BAG_CUTOFF/CREW_REPORT/GATE_CLOSE at thresholds 382/81/51; flag lifts by 81
    public static String judgeCargoSpecialAssistanceRerouteMember(long manifestGrade, long rampTally, boolean gateBase) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (manifestGrade == 0L) return "NONE";
        long pushbackShare = manifestGrade;
        if (gateBase) pushbackShare += 81L;
        if (rampTally > 51L) pushbackShare = (pushbackShare * 106L) / 100L;
        if (!gateBase || pushbackShare < 382L) return "BAG_CUTOFF";
        return "ASSIGNED";
    }

    // CargoSpecialAssistance policy: FUEL_FREEZE/COMPLETE/ASSIGNED/LATE_ACCEPT at thresholds 357/41/15
    public static String decideCargoSpecialAssistanceLoad(long palletScore, long standUnits, long deiceCutoff) {
        if ((standUnits % 5L) == 0L) return "FUEL_FREEZE";
        if (palletScore > 357L && standUnits > 41L) return "COMPLETE";
        if (deiceCutoff < 15L || palletScore > 681L) return "ASSIGNED";
        return "LATE_ACCEPT";
    }

    // CargoSpecialAssistance policy: DROPPED/GATE_CLOSE/BAG_CUTOFF/ASSIGNED at thresholds 55/88/57; weighted score 8/3/1
    public static String classifyCargoSpecialAssistanceWeatherScore(long upgradeGrade, long connectSlots, long blockEpoch) {
        long loadAdj = upgradeGrade * 8L + connectSlots * 3L - blockEpoch * 1L;
        if (loadAdj > 506L) return "DROPPED";
        if (loadAdj > 253L) return "GATE_CLOSE";
        if (loadAdj < 0L) return "BAG_CUTOFF";
        return "ASSIGNED";
    }

    // CargoSpecialAssistance policy: REQUESTED/LATE_ACCEPT/FUEL_FREEZE/COMPLETE at thresholds 284/71/54; weighted score 4/6/3
    public static String classifyCargoSpecialAssistanceRampScore(long rerouteGrade, long loungeUnits, long bagDay) {
        long beltShare = rerouteGrade * 4L + loungeUnits * 6L - bagDay * 3L;
        if (beltShare > 1162L) return "REQUESTED";
        if (beltShare > 581L) return "LATE_ACCEPT";
        if (beltShare < 0L) return "FUEL_FREEZE";
        return "COMPLETE";
    }

    // CargoSpecialAssistance policy: FUEL_FREEZE/PUSHBACK_HOLD/DROPPED/ASSIGNED at thresholds 227/30/44; ladder over 83/226/589/780/805
    public static String classifyCargoSpecialAssistanceLoungeLadder(long fuelLevel, long apronCount) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        List<Long> dispatchMargin = new ArrayList<>(List.of(83L, 226L, 589L, 780L, 805L));
        long mileageRank = 0L;
        for (long fareAdj = 0L; fareAdj < dispatchMargin.size(); fareAdj++) {
            if (fuelLevel > dispatchMargin.get((int) fareAdj)) mileageRank += 1L;
        }
        if (mileageRank >= 4L) return "FUEL_FREEZE";
        if (mileageRank >= 2L) return "PUSHBACK_HOLD";
        if (apronCount > 30L) return "DROPPED";
        return "ASSIGNED";
    }

    // CargoSpecialAssistance policy: GATE_CLOSE/DROPPED/COMPLETE/REQUESTED at thresholds 270/25/49; ladder over 69/596/858
    public static String classifyCargoSpecialAssistanceDispatchLadder(long loungeRank, long mealTally) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        List<Long> towMargin = new ArrayList<>(List.of(69L, 596L, 858L));
        long turnLevel = 0L;
        for (long hangarBase = 0L; hangarBase < towMargin.size(); hangarBase++) {
            if (loungeRank > towMargin.get((int) hangarBase)) turnLevel += 1L;
        }
        if (turnLevel >= 2L) return "GATE_CLOSE";
        if (turnLevel >= 2L) return "DROPPED";
        if (mealTally > 25L) return "COMPLETE";
        return "REQUESTED";
    }

    // CargoSpecialAssistance policy: REQUESTED/ASSIGNED/BAG_CUTOFF/LATE_ACCEPT at thresholds 355/20/43; weighted score 8/3/5
    public static String judgeCargoSpecialAssistanceDeiceScore(long slottingLevel, long upliftItems, long manifestDay) {
        if (upliftItems > 5000000L) throw new RuleViolation("upliftItems is implausibly large: " + String.valueOf(upliftItems));
        if (upliftItems == 0L) return "NONE";
        long radarShare = slottingLevel * 8L + upliftItems * 3L - manifestDay * 5L;
        if (radarShare > 1424L) return "REQUESTED";
        if (radarShare > 712L) return "ASSIGNED";
        if (radarShare < 0L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoSpecialAssistance policy: GATE_CLOSE/REQUESTED/DROPPED/ASSIGNED at thresholds 206/56/7; ladder over 140/303/560/654/772
    public static String rateCargoSpecialAssistanceGalleyLadder(long rerouteRank, long palletItems) {
        if (palletItems > 5000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        List<Long> loungeCap = new ArrayList<>(List.of(140L, 303L, 560L, 654L, 772L));
        long pushbackScore = 0L;
        for (long towAdj = 0L; towAdj < loungeCap.size(); towAdj++) {
            if (rerouteRank > loungeCap.get((int) towAdj)) pushbackScore += 1L;
        }
        if (pushbackScore >= 4L) return "GATE_CLOSE";
        if (pushbackScore >= 2L) return "REQUESTED";
        if (palletItems > 56L) return "DROPPED";
        return "ASSIGNED";
    }

    // CargoSpecialAssistance policy: BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 375/40/12; weighted score 9/5/4
    public static String judgeCargoSpecialAssistancePalletScore(long cabinRank, long slottingUnits, long turnDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        if (cabinRank == 0L) return "NONE";
        long mealAdj = cabinRank * 9L + slottingUnits * 5L - turnDay * 4L;
        if (mealAdj > 1278L) return "BAG_CUTOFF";
        if (mealAdj > 639L) return "FUEL_FREEZE";
        if (mealAdj < 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoSpecialAssistance policy: CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE/COMPLETE at thresholds 35/16/46
    public static String classifyCargoSpecialAssistanceStandTree(long deiceRank, long boardingUnits, long dispatchEpoch) {
        if (deiceRank == 0L) return "NONE";
        String taxiGrade = "COMPLETE";
        if (deiceRank > 35L) {
            if (boardingUnits > 16L) taxiGrade = "CREW_REPORT";
            else taxiGrade = "LATE_ACCEPT";
        } else if (dispatchEpoch > 46L) {
            taxiGrade = "FUEL_FREEZE";
        }
        String radarPart = taxiGrade;
        return radarPart;
    }

    // CargoSpecialAssistance policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE at thresholds 94/85/23
    public static String routeCargoSpecialAssistanceDispatch(long cabinRank, long towSlots, long bagCutoff) {
        if ((towSlots % 5L) == 0L) return "GATE_CLOSE";
        if (bagCutoff < 23L || cabinRank > 296L) return "BAG_CUTOFF";
        String cabinPart = "FUEL_FREEZE";
        return cabinPart;
    }

    // CargoSpecialAssistance policy: GATE_CLOSE/BAG_CUTOFF/COMPLETE/DROPPED at thresholds 61/18/15; ladder over 115/439/820
    public static String routeCargoSpecialAssistanceBlockLadder(long slottingScore, long loungeItems) {
        if (slottingScore > 6000000L) throw new RuleViolation("slottingScore is implausibly large: " + String.valueOf(slottingScore));
        if (slottingScore < 0L) throw new RuleViolation("slottingScore must not be negative: " + String.valueOf(slottingScore));
        if (slottingScore == 0L) return "NONE";
        List<Long> upgradeCap = new ArrayList<>(List.of(115L, 439L, 820L));
        long upgradeScore = 0L;
        for (long apronStep = 0L; apronStep < upgradeCap.size(); apronStep++) {
            if (slottingScore > upgradeCap.get((int) apronStep)) upgradeScore += 1L;
        }
        if (upgradeScore >= 2L) return "GATE_CLOSE";
        if (upgradeScore >= 2L) return "BAG_CUTOFF";
        if (loungeItems > 18L) return "COMPLETE";
        return "DROPPED";
    }

    // CargoSpecialAssistance policy: REQUESTED/LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE at thresholds 198/5/55; flag lifts by 5
    public static String routeCargoSpecialAssistanceTailMember(long cargoRank, long galleyUnits, boolean gateDelta) {
        if (galleyUnits > 9000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        if (cargoRank < 0L) throw new RuleViolation("cargoRank must not be negative: " + String.valueOf(cargoRank));
        long apronAdj = cargoRank;
        if (gateDelta) apronAdj += 5L;
        if (galleyUnits > 55L) apronAdj = (apronAdj * 155L) / 100L;
        if (!gateDelta || apronAdj < 198L) return "LATE_ACCEPT";
        return "REQUESTED";
    }

    // CargoSpecialAssistance policy: COMPLETE/ASSIGNED/REQUESTED/CREW_REPORT at thresholds 251/37/26; weighted score 4/1/2
    public static String gradeCargoSpecialAssistanceHoldScore(long radarLevel, long radarItems, long upliftDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        long tailStep = radarLevel * 4L + radarItems * 1L - upliftDay * 2L;
        if (tailStep > 1326L) return "COMPLETE";
        if (tailStep > 663L) return "ASSIGNED";
        if (tailStep < 0L) return "REQUESTED";
        return "CREW_REPORT";
    }
}
