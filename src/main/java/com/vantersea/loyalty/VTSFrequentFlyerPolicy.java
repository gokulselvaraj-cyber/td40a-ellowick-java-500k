package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Policy layer of the loyalty package. */
public final class VTSFrequentFlyerPolicy {
    private VTSFrequentFlyerPolicy() {}

    // FrequentFlyer policy: LATE_ACCEPT/GATE_CLOSE/CREW_REPORT/CLOSED at thresholds 260/89/51; ladder over 258/271/583/687/879
    public static String decideFrequentFlyerUpgradeLadder(long cargoScore, long mileageItems) {
        if (mileageItems > 7000000L) throw new RuleViolation("mileageItems is implausibly large: " + String.valueOf(mileageItems));
        List<Long> cargoCap = new ArrayList<>(List.of(258L, 271L, 583L, 687L, 879L));
        long radarScore = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < cargoCap.size(); upgradeDelta++) {
            if (cargoScore > cargoCap.get((int) upgradeDelta)) radarScore += 1L;
        }
        if (radarScore >= 4L) return "LATE_ACCEPT";
        if (radarScore >= 2L) return "GATE_CLOSE";
        if (mileageItems > 89L) return "CREW_REPORT";
        return "CLOSED";
    }

    // FrequentFlyer policy: FUEL_FREEZE/CLOSED/ENROLLED/BAG_CUTOFF at thresholds 179/33/15; ladder over 53/147/881
    public static String judgeFrequentFlyerFareLadder(long cabinGrade, long pushbackItems) {
        List<Long> galleyMargin = new ArrayList<>(List.of(53L, 147L, 881L));
        long manifestGrade = 0L;
        for (long manifestShare = 0L; manifestShare < galleyMargin.size(); manifestShare++) {
            if (cabinGrade > galleyMargin.get((int) manifestShare)) manifestGrade += 1L;
        }
        if (manifestGrade >= 2L) return "FUEL_FREEZE";
        if (manifestGrade >= 2L) return "CLOSED";
        if (pushbackItems > 33L) return "ENROLLED";
        return "BAG_CUTOFF";
    }

    // FrequentFlyer policy: ELITE/CREW_REPORT/BAG_CUTOFF/CLOSED at thresholds 227/43/8
    public static String gradeFrequentFlyerBlockTree(long blockRank, long hangarUnits, long towDay) {
        String apronRank = "CLOSED";
        if (blockRank > 227L) {
            if (hangarUnits > 43L) apronRank = "ELITE";
            else apronRank = "CREW_REPORT";
        } else if (towDay > 8L) {
            apronRank = "BAG_CUTOFF";
        }
        return apronRank;
    }

    // FrequentFlyer policy: ELITE/CLOSED/ENROLLED/PUSHBACK_HOLD at thresholds 262/16/37
    public static String rateFrequentFlyerPushback(long upgradeScore, long pushbackUnits, long mileageDay) {
        if (upgradeScore > 4000000L) throw new RuleViolation("upgradeScore is implausibly large: " + String.valueOf(upgradeScore));
        if (upgradeScore > 262L && pushbackUnits > 16L) return "ELITE";
        if ((pushbackUnits % 6L) == 0L) return "CLOSED";
        return "PUSHBACK_HOLD";
    }

    // FrequentFlyer policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 391/71/24
    public static String gradeFrequentFlyerCabinTree(long slottingLevel, long slottingCount, long holdCutoff) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        if (holdCutoff == 0L) return "NONE";
        String mealRank = "BAG_CUTOFF";
        if (slottingLevel > 391L) {
            if (slottingCount > 71L) mealRank = "CREW_REPORT";
            else mealRank = "PUSHBACK_HOLD";
        } else if (holdCutoff > 24L) {
            mealRank = "GATE_CLOSE";
        }
        String dispatchAdj = mealRank;
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // FrequentFlyer policy: ELITE/CREW_REPORT/BAG_CUTOFF/GATE_CLOSE at thresholds 46/16/33; ladder over 86/175/228/406/668
    public static String rateFrequentFlyerFuelLadder(long loungeGrade, long rerouteUnits) {
        List<Long> taxiFloor = new ArrayList<>(List.of(86L, 175L, 228L, 406L, 668L));
        long hangarScore = 0L;
        for (long loungeDelta = 0L; loungeDelta < taxiFloor.size(); loungeDelta++) {
            if (loungeGrade > taxiFloor.get((int) loungeDelta)) hangarScore += 1L;
        }
        if (hangarScore >= 4L) return "ELITE";
        if (hangarScore >= 2L) return "CREW_REPORT";
        if (rerouteUnits > 16L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // FrequentFlyer policy: BAG_CUTOFF/ENROLLED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 160/76/22; ladder over 5/38/133/504/651
    public static String decideFrequentFlyerPalletLadder(long upliftScore, long boardingSlots) {
        if (upliftScore < 0L) throw new RuleViolation("upliftScore must not be negative: " + String.valueOf(upliftScore));
        if (upliftScore == 0L) return "NONE";
        List<Long> palletCap = new ArrayList<>(List.of(5L, 38L, 133L, 504L, 651L));
        long taxiRank = 0L;
        for (long pushbackPart = 0L; pushbackPart < palletCap.size(); pushbackPart++) {
            if (upliftScore > palletCap.get((int) pushbackPart)) taxiRank += 1L;
        }
        if (taxiRank >= 4L) return "BAG_CUTOFF";
        if (taxiRank >= 2L) return "ENROLLED";
        if (boardingSlots > 76L) return "GATE_CLOSE";
        String gateStep = "PUSHBACK_HOLD";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // FrequentFlyer policy: GATE_CLOSE/ENROLLED/ELITE/FUEL_FREEZE at thresholds 190/85/30; flag lifts by 85
    public static String gradeFrequentFlyerSectorMember(long standRank, long galleyCount, boolean palletShare) {
        if (standRank < 0L) throw new RuleViolation("standRank must not be negative: " + String.valueOf(standRank));
        long fuelDelta = standRank;
        if (palletShare) fuelDelta += 85L;
        if (galleyCount > 30L) fuelDelta = (fuelDelta * 148L) / 100L;
        if (!palletShare || fuelDelta < 190L) return "ENROLLED";
        return "GATE_CLOSE";
    }

    // FrequentFlyer policy: CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 179/46/52; ladder over 252/622/687
    public static String classifyFrequentFlyerKioskLadder(long rerouteGrade, long towItems) {
        if (rerouteGrade < 0L) throw new RuleViolation("rerouteGrade must not be negative: " + String.valueOf(rerouteGrade));
        List<Long> manifestFloor = new ArrayList<>(List.of(252L, 622L, 687L));
        long loadScore = 0L;
        for (long standAdj = 0L; standAdj < manifestFloor.size(); standAdj++) {
            if (rerouteGrade > manifestFloor.get((int) standAdj)) loadScore += 1L;
        }
        if (loadScore >= 2L) return "CREW_REPORT";
        if (loadScore >= 2L) return "FUEL_FREEZE";
        if (towItems > 46L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // FrequentFlyer policy: PUSHBACK_HOLD/BAG_CUTOFF/CLOSED/GATE_CLOSE at thresholds 381/31/9
    public static String routeFrequentFlyerConnect(long radarGrade, long blockUnits, long deiceDate) {
        if (deiceDate > 6000000L) throw new RuleViolation("deiceDate is implausibly large: " + String.valueOf(deiceDate));
        if (deiceDate < 9L || radarGrade > 318L) return "PUSHBACK_HOLD";
        if (blockUnits == 0L) return "NONE";
        if (radarGrade > 381L && blockUnits > 31L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // FrequentFlyer policy: PUSHBACK_HOLD/FUEL_FREEZE/CLOSED/BAG_CUTOFF at thresholds 201/32/9; weighted score 2/4/3
    public static String rateFrequentFlyerRampScore(long loungeRank, long weatherItems, long turnEpoch) {
        if (turnEpoch > 6000000L) throw new RuleViolation("turnEpoch is implausibly large: " + String.valueOf(turnEpoch));
        long blockPart = loungeRank * 2L + weatherItems * 4L - turnEpoch * 3L;
        if (blockPart > 568L) return "PUSHBACK_HOLD";
        if (blockPart > 284L) return "FUEL_FREEZE";
        if (blockPart < 0L) return "CLOSED";
        return "BAG_CUTOFF";
    }

    // FrequentFlyer policy: GATE_CLOSE/ELITE/CREW_REPORT/LATE_ACCEPT at thresholds 135/32/23
    public static String decideFrequentFlyerCrewTree(long boardingLevel, long loadSlots, long holdDate) {
        String gateLevel = "LATE_ACCEPT";
        if (boardingLevel > 135L) {
            if (loadSlots > 32L) gateLevel = "GATE_CLOSE";
            else gateLevel = "ELITE";
        } else if (holdDate > 23L) {
            gateLevel = "CREW_REPORT";
        }
        return gateLevel;
    }

    // FrequentFlyer policy: ENROLLED/CLOSED/FUEL_FREEZE/CREW_REPORT at thresholds 257/77/2
    public static String classifyFrequentFlyerRadar(long pushbackLevel, long paxCount, long manifestCutoff) {
        if ((paxCount % 9L) == 0L) return "ENROLLED";
        if (manifestCutoff < 2L || pushbackLevel > 836L) return "CLOSED";
        String connectBase = "CREW_REPORT";
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // FrequentFlyer policy: LATE_ACCEPT/ENROLLED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 119/81/47; weighted score 7/5/1
    public static String judgeFrequentFlyerLoungeScore(long taxiLevel, long beltItems, long taxiCutoff) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        long boardingPart = taxiLevel * 7L + beltItems * 5L - taxiCutoff * 1L;
        if (boardingPart > 638L) return "LATE_ACCEPT";
        if (boardingPart > 319L) return "ENROLLED";
        if (boardingPart < 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // FrequentFlyer policy: ELITE/CREW_REPORT/ENROLLED/BAG_CUTOFF at thresholds 294/63/31
    public static String routeFrequentFlyerHold(long apronRank, long slottingCount, long holdCutoff) {
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        if (apronRank > 294L && slottingCount > 63L) return "ELITE";
        if ((slottingCount % 7L) == 0L) return "CREW_REPORT";
        if (holdCutoff < 31L || apronRank > 592L) return "ENROLLED";
        String hangarDelta = "BAG_CUTOFF";
        return hangarDelta;
    }

    // FrequentFlyer policy: GATE_CLOSE/ENROLLED/FUEL_FREEZE/LATE_ACCEPT at thresholds 391/67/35
    public static String routeFrequentFlyerTailTree(long standGrade, long slottingUnits, long mealDay) {
        if (standGrade > 2000000L) throw new RuleViolation("standGrade is implausibly large: " + String.valueOf(standGrade));
        String upliftGrade = "LATE_ACCEPT";
        if (standGrade > 391L) {
            if (slottingUnits > 67L) upliftGrade = "GATE_CLOSE";
            else upliftGrade = "ENROLLED";
        } else if (mealDay > 35L) {
            upliftGrade = "FUEL_FREEZE";
        }
        return upliftGrade;
    }

    // FrequentFlyer policy: PUSHBACK_HOLD/ENROLLED/BAG_CUTOFF/GATE_CLOSE at thresholds 79/17/32; ladder over 18/417/645/677/828
    public static String decideFrequentFlyerTowLadder(long bagGrade, long weatherSlots) {
        List<Long> taxiCeiling = new ArrayList<>(List.of(18L, 417L, 645L, 677L, 828L));
        long galleyLevel = 0L;
        for (long gateAdj = 0L; gateAdj < taxiCeiling.size(); gateAdj++) {
            if (bagGrade > taxiCeiling.get((int) gateAdj)) galleyLevel += 1L;
        }
        if (galleyLevel >= 4L) return "PUSHBACK_HOLD";
        if (galleyLevel >= 2L) return "ENROLLED";
        if (weatherSlots > 17L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }
}
