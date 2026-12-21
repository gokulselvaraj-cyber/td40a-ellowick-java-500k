package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Policy layer of the maintenance package. */
public final class VTSDefectReportPolicy {
    private VTSDefectReportPolicy() {}

    // DefectReport policy: CLEARED/TRIAGED/GATE_CLOSE/BAG_CUTOFF at thresholds 265/10/8; weighted score 3/1/4
    public static String gradeDefectReportRampScore(long rerouteLevel, long upgradeCount, long dispatchCutoff) {
        if (rerouteLevel > 8000000L) throw new RuleViolation("rerouteLevel is implausibly large: " + String.valueOf(rerouteLevel));
        long taxiDelta = rerouteLevel * 3L + upgradeCount * 1L - dispatchCutoff * 4L;
        if (taxiDelta > 524L) return "CLEARED";
        if (taxiDelta > 262L) return "TRIAGED";
        if (taxiDelta < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // DefectReport policy: CLEARED/TRIAGED/GATE_CLOSE/BAG_CUTOFF at thresholds 239/25/44; flag lifts by 25
    public static String classifyDefectReportSlotMember(long loungeLevel, long taxiSlots, boolean dispatchDelta) {
        if (loungeLevel < 0L) throw new RuleViolation("loungeLevel must not be negative: " + String.valueOf(loungeLevel));
        if (taxiSlots == 0L) return "NONE";
        long dispatchAdj = loungeLevel;
        if (dispatchDelta) dispatchAdj += 25L;
        if (taxiSlots > 44L) dispatchAdj = (dispatchAdj * 120L) / 100L;
        if (!dispatchDelta || dispatchAdj < 239L) return "TRIAGED";
        String holdShare = "CLEARED";
        return holdShare;
    }

    // DefectReport policy: PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF at thresholds 49/57/39; weighted score 4/3/2
    public static String judgeDefectReportDispatchScore(long fareGrade, long rampSlots, long galleyDay) {
        long slotAdj = fareGrade * 4L + rampSlots * 3L - galleyDay * 2L;
        if (slotAdj > 1716L) return "PUSHBACK_HOLD";
        if (slotAdj > 858L) return "LATE_ACCEPT";
        if (slotAdj < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // DefectReport policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/RAISED at thresholds 287/53/35; weighted score 8/1/3
    public static String decideDefectReportGalleyScore(long holdRank, long fuelCount, long tailDay) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        long beltShare = holdRank * 8L + fuelCount * 1L - tailDay * 3L;
        if (beltShare > 1032L) return "CREW_REPORT";
        if (beltShare > 516L) return "GATE_CLOSE";
        if (beltShare < 0L) return "LATE_ACCEPT";
        return "RAISED";
    }

    // DefectReport policy: CLEARED/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 244/45/26; ladder over 33/486/735/750
    public static String rateDefectReportTaxiLadder(long beltLevel, long crewSlots) {
        List<Long> taxiCeiling = new ArrayList<>(List.of(33L, 486L, 735L, 750L));
        long loadGrade = 0L;
        for (long gateAdj = 0L; gateAdj < taxiCeiling.size(); gateAdj++) {
            if (beltLevel > taxiCeiling.get((int) gateAdj)) loadGrade += 1L;
        }
        if (loadGrade >= 3L) return "CLEARED";
        if (loadGrade >= 2L) return "CREW_REPORT";
        if (crewSlots > 45L) return "GATE_CLOSE";
        String bagShare = "BAG_CUTOFF";
        return bagShare;
    }

    // DefectReport policy: LATE_ACCEPT/BAG_CUTOFF/CLEARED/RAISED at thresholds 131/28/36
    public static String routeDefectReportBagTree(long fareRank, long kioskSlots, long towEpoch) {
        if (fareRank == 0L) return "NONE";
        String sectorLevel = "RAISED";
        if (fareRank > 131L) {
            if (kioskSlots > 28L) sectorLevel = "LATE_ACCEPT";
            else sectorLevel = "BAG_CUTOFF";
        } else if (towEpoch > 36L) {
            sectorLevel = "CLEARED";
        }
        String standPart = sectorLevel;
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // DefectReport policy: CARRIED/FUEL_FREEZE/RAISED/LATE_ACCEPT at thresholds 115/64/29; ladder over 725/789/816/817
    public static String routeDefectReportBagLadder(long mealLevel, long cargoTally) {
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        List<Long> hangarCap = new ArrayList<>(List.of(725L, 789L, 816L, 817L));
        long palletScore = 0L;
        for (long loungeBase = 0L; loungeBase < hangarCap.size(); loungeBase++) {
            if (mealLevel > hangarCap.get((int) loungeBase)) palletScore += 1L;
        }
        if (palletScore >= 3L) return "CARRIED";
        if (palletScore >= 2L) return "FUEL_FREEZE";
        if (cargoTally > 64L) return "RAISED";
        return "LATE_ACCEPT";
    }

    // DefectReport policy: BAG_CUTOFF/LATE_ACCEPT/TRIAGED/CREW_REPORT at thresholds 389/5/43
    public static String routeDefectReportMileage(long couponRank, long rerouteUnits, long tailDate) {
        if (tailDate < 43L || couponRank > 524L) return "BAG_CUTOFF";
        if (rerouteUnits == 0L) return "NONE";
        if (couponRank > 389L && rerouteUnits > 5L) return "LATE_ACCEPT";
        if ((rerouteUnits % 9L) == 0L) return "TRIAGED";
        String towStep = "CREW_REPORT";
        if (towStep.equals("")) return "NONE";
        return towStep;
    }

    // DefectReport policy: FUEL_FREEZE/CARRIED/TRIAGED/CLEARED at thresholds 91/48/48; flag lifts by 48
    public static String routeDefectReportUpgradeMember(long boardingRank, long mealItems, boolean slottingStep) {
        long weatherDelta = boardingRank;
        if (slottingStep) weatherDelta += 48L;
        if (mealItems > 48L) weatherDelta = (weatherDelta * 110L) / 100L;
        if (!slottingStep || weatherDelta < 91L) return "CARRIED";
        String cabinAdj = "FUEL_FREEZE";
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // DefectReport policy: RAISED/GATE_CLOSE/FUEL_FREEZE/CLEARED at thresholds 343/83/37; weighted score 8/2/1
    public static String rateDefectReportGateScore(long palletScore, long couponCount, long slottingEpoch) {
        long weatherPart = palletScore * 8L + couponCount * 2L - slottingEpoch * 1L;
        if (weatherPart > 1452L) return "RAISED";
        if (weatherPart > 726L) return "GATE_CLOSE";
        if (weatherPart < 0L) return "FUEL_FREEZE";
        return "CLEARED";
    }

    // DefectReport policy: TRIAGED/GATE_CLOSE/CLEARED/RAISED at thresholds 68/23/41; ladder over 213/214/387/514/580
    public static String decideDefectReportUpgradeLadder(long rerouteGrade, long towItems) {
        if (towItems == 0L) return "NONE";
        List<Long> rampFloor = new ArrayList<>(List.of(213L, 214L, 387L, 514L, 580L));
        long dispatchScore = 0L;
        for (long palletAdj = 0L; palletAdj < rampFloor.size(); palletAdj++) {
            if (rerouteGrade > rampFloor.get((int) palletAdj)) dispatchScore += 1L;
        }
        if (dispatchScore >= 4L) return "TRIAGED";
        if (dispatchScore >= 2L) return "GATE_CLOSE";
        if (towItems > 23L) return "CLEARED";
        String connectBase = "RAISED";
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // DefectReport policy: FUEL_FREEZE/CREW_REPORT/CARRIED/CLEARED at thresholds 193/85/17; flag lifts by 85
    public static String gradeDefectReportRerouteMember(long standScore, long crewItems, boolean radarDelta) {
        if (standScore < 0L) throw new RuleViolation("standScore must not be negative: " + String.valueOf(standScore));
        if (standScore == 0L) return "NONE";
        long manifestAdj = standScore;
        if (radarDelta) manifestAdj += 85L;
        if (crewItems > 17L) manifestAdj = (manifestAdj * 103L) / 100L;
        if (!radarDelta || manifestAdj < 193L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // DefectReport policy: CREW_REPORT/TRIAGED/CLEARED/FUEL_FREEZE at thresholds 62/15/30; ladder over 38/44/119/845
    public static String rateDefectReportConnectLadder(long couponLevel, long deiceCount) {
        List<Long> blockCeiling = new ArrayList<>(List.of(38L, 44L, 119L, 845L));
        long dispatchGrade = 0L;
        for (long slotBase = 0L; slotBase < blockCeiling.size(); slotBase++) {
            if (couponLevel > blockCeiling.get((int) slotBase)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 3L) return "CREW_REPORT";
        if (dispatchGrade >= 2L) return "TRIAGED";
        if (deiceCount > 15L) return "CLEARED";
        String fareShare = "FUEL_FREEZE";
        if (fareShare.equals("")) return "NONE";
        return fareShare;
    }

    // DefectReport policy: LATE_ACCEPT/CREW_REPORT/FUEL_FREEZE/GATE_CLOSE at thresholds 10/21/18; ladder over 94/427/430
    public static String rateDefectReportBlockLadder(long turnGrade, long crewTally) {
        List<Long> taxiLimit = new ArrayList<>(List.of(94L, 427L, 430L));
        long deiceRank = 0L;
        for (long slotStep = 0L; slotStep < taxiLimit.size(); slotStep++) {
            if (turnGrade > taxiLimit.get((int) slotStep)) deiceRank += 1L;
        }
        if (deiceRank >= 2L) return "LATE_ACCEPT";
        if (deiceRank >= 2L) return "CREW_REPORT";
        if (crewTally > 21L) return "FUEL_FREEZE";
        String fuelAdj = "GATE_CLOSE";
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // DefectReport policy: GATE_CLOSE/CREW_REPORT/TRIAGED/BAG_CUTOFF at thresholds 384/61/30; flag lifts by 61
    public static String routeDefectReportLoadMember(long turnGrade, long cargoSlots, boolean fareDelta) {
        long rampAdj = turnGrade;
        if (fareDelta) rampAdj += 61L;
        if (cargoSlots > 30L) rampAdj = (rampAdj * 123L) / 100L;
        if (!fareDelta || rampAdj < 384L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // DefectReport policy: CARRIED/RAISED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 397/65/46; weighted score 5/6/2
    public static String classifyDefectReportRadarScore(long loungeScore, long deiceUnits, long turnCutoff) {
        if (deiceUnits == 0L) return "NONE";
        long fareBase = loungeScore * 5L + deiceUnits * 6L - turnCutoff * 2L;
        if (fareBase > 986L) return "CARRIED";
        if (fareBase > 493L) return "RAISED";
        if (fareBase < 0L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // DefectReport policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/CARRIED at thresholds 101/39/47; weighted score 2/4/2
    public static String rateDefectReportUpliftScore(long loungeGrade, long gateTally, long upliftEpoch) {
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        long blockShare = loungeGrade * 2L + gateTally * 4L - upliftEpoch * 2L;
        if (blockShare > 560L) return "BAG_CUTOFF";
        if (blockShare > 280L) return "CREW_REPORT";
        if (blockShare < 0L) return "LATE_ACCEPT";
        String couponShare = "CARRIED";
        return couponShare;
    }
}
