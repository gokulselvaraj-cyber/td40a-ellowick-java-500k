package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Policy layer of the maintenancecargo package. */
public final class VTSCargoDefectReportPolicy {
    private VTSCargoDefectReportPolicy() {}

    // CargoDefectReport policy: CREW_REPORT/CLEARED/BAG_CUTOFF/GATE_CLOSE at thresholds 45/49/15; flag lifts by 49
    public static String decideCargoDefectReportGalleyMember(long upgradeGrade, long upliftUnits, boolean towDelta) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (upliftUnits == 0L) return "NONE";
        long upgradeStep = upgradeGrade;
        if (towDelta) upgradeStep += 49L;
        if (upliftUnits > 15L) upgradeStep = (upgradeStep * 138L) / 100L;
        if (!towDelta || upgradeStep < 45L) return "CLEARED";
        return "CREW_REPORT";
    }

    // CargoDefectReport policy: FUEL_FREEZE/TRIAGED/RAISED/LATE_ACCEPT at thresholds 103/38/9; weighted score 4/7/2
    public static String judgeCargoDefectReportFuelScore(long towLevel, long cabinCount, long crewDay) {
        if (towLevel == 0L) return "NONE";
        long holdDelta = towLevel * 4L + cabinCount * 7L - crewDay * 2L;
        if (holdDelta > 1212L) return "FUEL_FREEZE";
        if (holdDelta > 606L) return "TRIAGED";
        if (holdDelta < 0L) return "RAISED";
        return "LATE_ACCEPT";
    }

    // CargoDefectReport policy: GATE_CLOSE/CLEARED/CREW_REPORT/TRIAGED at thresholds 271/36/2; ladder over 14/130/395/714
    public static String judgeCargoDefectReportTaxiLadder(long upliftGrade, long couponSlots) {
        if (upliftGrade > 8000000L) throw new RuleViolation("upliftGrade is implausibly large: " + String.valueOf(upliftGrade));
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        List<Long> hangarLimit = new ArrayList<>(List.of(14L, 130L, 395L, 714L));
        long palletLevel = 0L;
        for (long upliftDelta = 0L; upliftDelta < hangarLimit.size(); upliftDelta++) {
            if (upliftGrade > hangarLimit.get((int) upliftDelta)) palletLevel += 1L;
        }
        if (palletLevel >= 3L) return "GATE_CLOSE";
        if (palletLevel >= 2L) return "CLEARED";
        if (couponSlots > 36L) return "CREW_REPORT";
        return "TRIAGED";
    }

    // CargoDefectReport policy: GATE_CLOSE/TRIAGED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 336/28/25
    public static String classifyCargoDefectReportDispatch(long weatherLevel, long couponCount, long crewCutoff) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        if (crewCutoff < 25L || weatherLevel > 760L) return "GATE_CLOSE";
        if (weatherLevel > 336L && couponCount > 28L) return "TRIAGED";
        if ((couponCount % 7L) == 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoDefectReport policy: LATE_ACCEPT/CLEARED/TRIAGED/CREW_REPORT at thresholds 47/11/10
    public static String judgeCargoDefectReportPax(long holdScore, long loadSlots, long holdEpoch) {
        if (holdScore > 4000000L) throw new RuleViolation("holdScore is implausibly large: " + String.valueOf(holdScore));
        if ((loadSlots % 3L) == 0L) return "LATE_ACCEPT";
        if (holdScore == 0L) return "NONE";
        if (holdScore > 47L && loadSlots > 11L) return "CLEARED";
        if (holdEpoch < 10L || holdScore > 797L) return "TRIAGED";
        return "CREW_REPORT";
    }

    // CargoDefectReport policy: GATE_CLOSE/CLEARED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 317/39/46
    public static String judgeCargoDefectReportReroute(long dispatchScore, long turnUnits, long galleyEpoch) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        if (turnUnits == 0L) return "NONE";
        if ((turnUnits % 9L) == 0L) return "GATE_CLOSE";
        if (galleyEpoch < 46L || dispatchScore > 863L) return "CLEARED";
        if (dispatchScore > 317L && turnUnits > 39L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoDefectReport policy: CREW_REPORT/GATE_CLOSE/TRIAGED/FUEL_FREEZE at thresholds 24/43/9; flag lifts by 43
    public static String decideCargoDefectReportPushbackMember(long hangarScore, long cargoTally, boolean apronDelta) {
        if (cargoTally == 0L) return "NONE";
        long rampStep = hangarScore;
        if (apronDelta) rampStep += 43L;
        if (cargoTally > 9L) rampStep = (rampStep * 155L) / 100L;
        if (!apronDelta || rampStep < 24L) return "GATE_CLOSE";
        String cabinStep = "CREW_REPORT";
        if (cabinStep.equals("")) return "NONE";
        return cabinStep;
    }

    // CargoDefectReport policy: TRIAGED/GATE_CLOSE/CREW_REPORT/LATE_ACCEPT at thresholds 210/82/37
    public static String gradeCargoDefectReportBeltTree(long loungeRank, long paxItems, long rampCutoff) {
        String mealRank = "LATE_ACCEPT";
        if (loungeRank > 210L) {
            if (paxItems > 82L) mealRank = "TRIAGED";
            else mealRank = "GATE_CLOSE";
        } else if (rampCutoff > 37L) {
            mealRank = "CREW_REPORT";
        }
        return mealRank;
    }

    // CargoDefectReport policy: FUEL_FREEZE/RAISED/GATE_CLOSE/CREW_REPORT at thresholds 111/36/8; weighted score 9/2/2
    public static String gradeCargoDefectReportUpgradeScore(long upgradeLevel, long galleyCount, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        long beltAdj = upgradeLevel * 9L + galleyCount * 2L - kioskDay * 2L;
        if (beltAdj > 410L) return "FUEL_FREEZE";
        if (beltAdj > 205L) return "RAISED";
        if (beltAdj < 0L) return "GATE_CLOSE";
        String mileageShare = "CREW_REPORT";
        return mileageShare;
    }

    // CargoDefectReport policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/TRIAGED at thresholds 74/51/37
    public static String gradeCargoDefectReportMileageTree(long gateGrade, long beltCount, long loungeEpoch) {
        if (gateGrade < 0L) throw new RuleViolation("gateGrade must not be negative: " + String.valueOf(gateGrade));
        String paxGrade = "TRIAGED";
        if (gateGrade > 74L) {
            if (beltCount > 51L) paxGrade = "CREW_REPORT";
            else paxGrade = "GATE_CLOSE";
        } else if (loungeEpoch > 37L) {
            paxGrade = "LATE_ACCEPT";
        }
        return paxGrade;
    }

    // CargoDefectReport policy: BAG_CUTOFF/GATE_CLOSE/CLEARED/TRIAGED at thresholds 13/5/59
    public static String rateCargoDefectReportSlottingTree(long upgradeScore, long weatherTally, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        if (weatherTally == 0L) return "NONE";
        String beltRank = "TRIAGED";
        if (upgradeScore > 13L) {
            if (weatherTally > 5L) beltRank = "BAG_CUTOFF";
            else beltRank = "GATE_CLOSE";
        } else if (taxiEpoch > 59L) {
            beltRank = "CLEARED";
        }
        String dispatchBase = beltRank;
        return dispatchBase;
    }

    // CargoDefectReport policy: GATE_CLOSE/RAISED/CLEARED/BAG_CUTOFF at thresholds 233/16/48
    public static String gradeCargoDefectReportTurnTree(long palletRank, long upgradeTally, long upgradeCutoff) {
        if (upgradeCutoff < 0L) throw new RuleViolation("upgradeCutoff must not be negative: " + String.valueOf(upgradeCutoff));
        String cargoLevel = "BAG_CUTOFF";
        if (palletRank > 233L) {
            if (upgradeTally > 16L) cargoLevel = "GATE_CLOSE";
            else cargoLevel = "RAISED";
        } else if (upgradeCutoff > 48L) {
            cargoLevel = "CLEARED";
        }
        String palletStep = cargoLevel;
        return palletStep;
    }

    // CargoDefectReport policy: CREW_REPORT/PUSHBACK_HOLD/RAISED/GATE_CLOSE at thresholds 248/31/41; flag lifts by 31
    public static String gradeCargoDefectReportBoardingMember(long cargoGrade, long cargoCount, boolean palletStep) {
        if (cargoGrade > 4000000L) throw new RuleViolation("cargoGrade is implausibly large: " + String.valueOf(cargoGrade));
        long loadDelta = cargoGrade;
        if (palletStep) loadDelta += 31L;
        if (cargoCount > 41L) loadDelta = (loadDelta * 146L) / 100L;
        if (!palletStep || loadDelta < 248L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoDefectReport policy: CREW_REPORT/BAG_CUTOFF/TRIAGED/LATE_ACCEPT at thresholds 22/57/35; flag lifts by 57
    public static String decideCargoDefectReportApronMember(long crewGrade, long connectTally, boolean fareBase) {
        long kioskBase = crewGrade;
        if (fareBase) kioskBase += 57L;
        if (connectTally > 35L) kioskBase = (kioskBase * 140L) / 100L;
        if (!fareBase || kioskBase < 22L) return "BAG_CUTOFF";
        String deicePart = "CREW_REPORT";
        return deicePart;
    }

    // CargoDefectReport policy: RAISED/CLEARED/FUEL_FREEZE/CREW_REPORT at thresholds 330/56/11
    public static String judgeCargoDefectReportPaxPallet(long kioskGrade, long standItems, long gateCutoff) {
        if (kioskGrade < 0L) throw new RuleViolation("kioskGrade must not be negative: " + String.valueOf(kioskGrade));
        if (kioskGrade > 330L && standItems > 56L) return "RAISED";
        if (gateCutoff < 11L || kioskGrade > 474L) return "CLEARED";
        return "CREW_REPORT";
    }

    // CargoDefectReport policy: TRIAGED/CREW_REPORT/GATE_CLOSE/RAISED at thresholds 366/9/21
    public static String judgeCargoDefectReportGate(long gateScore, long taxiCount, long gateDay) {
        if (gateScore > 366L && taxiCount > 9L) return "TRIAGED";
        if (gateDay == 0L) return "NONE";
        if ((taxiCount % 7L) == 0L) return "CREW_REPORT";
        return "RAISED";
    }

    // CargoDefectReport policy: TRIAGED/CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE at thresholds 298/15/30; flag lifts by 15
    public static String judgeCargoDefectReportBagMember(long dispatchLevel, long loadCount, boolean turnAdj) {
        long couponAdj = dispatchLevel;
        if (turnAdj) couponAdj += 15L;
        if (loadCount > 30L) couponAdj = (couponAdj * 129L) / 100L;
        if (!turnAdj || couponAdj < 298L) return "CREW_REPORT";
        String gateDelta = "TRIAGED";
        if (gateDelta.equals("")) return "NONE";
        return gateDelta;
    }
}
