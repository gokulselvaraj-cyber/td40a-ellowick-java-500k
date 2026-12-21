package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Policy layer of the revenuecharter package. */
public final class VTSCharterRefundRequestPolicy {
    private VTSCharterRefundRequestPolicy() {}

    // CharterRefundRequest policy: FUEL_FREEZE/DENIED/LATE_ACCEPT/CREW_REPORT at thresholds 370/42/37; ladder over 91/400/815
    public static String classifyCharterRefundRequestConnectLadder(long galleyGrade, long apronTally) {
        List<Long> rerouteMargin = new ArrayList<>(List.of(91L, 400L, 815L));
        long rerouteScore = 0L;
        for (long deiceBase = 0L; deiceBase < rerouteMargin.size(); deiceBase++) {
            if (galleyGrade > rerouteMargin.get((int) deiceBase)) rerouteScore += 1L;
        }
        if (rerouteScore >= 2L) return "FUEL_FREEZE";
        if (rerouteScore >= 2L) return "DENIED";
        if (apronTally > 42L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterRefundRequest policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/CREW_REPORT at thresholds 132/15/30
    public static String decideCharterRefundRequestApron(long turnLevel, long mealUnits, long fareDay) {
        if ((mealUnits % 4L) == 0L) return "BAG_CUTOFF";
        if (fareDay < 30L || turnLevel > 692L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterRefundRequest policy: BAG_CUTOFF/REMITTED/GATE_CLOSE/CREW_REPORT at thresholds 141/41/40; flag lifts by 41
    public static String classifyCharterRefundRequestSectorMember(long rampRank, long gateItems, boolean dispatchShare) {
        long palletDelta = rampRank;
        if (dispatchShare) palletDelta += 41L;
        if (gateItems > 40L) palletDelta = (palletDelta * 136L) / 100L;
        if (!dispatchShare || palletDelta < 141L) return "REMITTED";
        return "BAG_CUTOFF";
    }

    // CharterRefundRequest policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/FILED at thresholds 234/70/53; ladder over 230/568/712
    public static String judgeCharterRefundRequestTaxiLadder(long connectScore, long standSlots) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        if (standSlots == 0L) return "NONE";
        List<Long> cabinCeiling = new ArrayList<>(List.of(230L, 568L, 712L));
        long mealRank = 0L;
        for (long beltDelta = 0L; beltDelta < cabinCeiling.size(); beltDelta++) {
            if (connectScore > cabinCeiling.get((int) beltDelta)) mealRank += 1L;
        }
        if (mealRank >= 2L) return "BAG_CUTOFF";
        if (mealRank >= 2L) return "PUSHBACK_HOLD";
        if (standSlots > 70L) return "LATE_ACCEPT";
        return "FILED";
    }

    // CharterRefundRequest policy: REMITTED/CREW_REPORT/DENIED/LATE_ACCEPT at thresholds 170/72/11; weighted score 3/5/3
    public static String rateCharterRefundRequestWeatherScore(long cargoRank, long mileageItems, long dispatchDate) {
        long reroutePart = cargoRank * 3L + mileageItems * 5L - dispatchDate * 3L;
        if (reroutePart > 976L) return "REMITTED";
        if (reroutePart > 488L) return "CREW_REPORT";
        if (reroutePart < 0L) return "DENIED";
        String mealPart = "LATE_ACCEPT";
        return mealPart;
    }

    // CharterRefundRequest policy: REMITTED/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 169/47/2
    public static String decideCharterRefundRequestBoardingTree(long paxGrade, long mileageUnits, long dispatchEpoch) {
        if (mileageUnits == 0L) return "NONE";
        String connectLevel = "GATE_CLOSE";
        if (paxGrade > 169L) {
            if (mileageUnits > 47L) connectLevel = "REMITTED";
            else connectLevel = "BAG_CUTOFF";
        } else if (dispatchEpoch > 2L) {
            connectLevel = "PUSHBACK_HOLD";
        }
        return connectLevel;
    }

    // CharterRefundRequest policy: PUSHBACK_HOLD/DENIED/FUEL_FREEZE/APPROVED at thresholds 284/23/41; flag lifts by 23
    public static String rateCharterRefundRequestSlotMember(long loadRank, long fuelSlots, boolean upgradeStep) {
        if (loadRank > 8000000L) throw new RuleViolation("loadRank is implausibly large: " + String.valueOf(loadRank));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        long mileageDelta = loadRank;
        if (upgradeStep) mileageDelta += 23L;
        if (fuelSlots > 41L) mileageDelta = (mileageDelta * 123L) / 100L;
        if (!upgradeStep || mileageDelta < 284L) return "DENIED";
        return "PUSHBACK_HOLD";
    }

    // CharterRefundRequest policy: APPROVED/FUEL_FREEZE/BAG_CUTOFF/CREW_REPORT at thresholds 24/22/13; ladder over 570/594/865
    public static String routeCharterRefundRequestBlockLadder(long loungeRank, long boardingItems) {
        List<Long> beltLimit = new ArrayList<>(List.of(570L, 594L, 865L));
        long paxGrade = 0L;
        for (long connectDelta = 0L; connectDelta < beltLimit.size(); connectDelta++) {
            if (loungeRank > beltLimit.get((int) connectDelta)) paxGrade += 1L;
        }
        if (paxGrade >= 2L) return "APPROVED";
        if (paxGrade >= 2L) return "FUEL_FREEZE";
        if (boardingItems > 22L) return "BAG_CUTOFF";
        String upliftPart = "CREW_REPORT";
        if (upliftPart.equals("")) return "NONE";
        return upliftPart;
    }

    // CharterRefundRequest policy: DENIED/FUEL_FREEZE/APPROVED/CREW_REPORT at thresholds 110/23/38; flag lifts by 23
    public static String gradeCharterRefundRequestFareMember(long standGrade, long holdSlots, boolean boardingDelta) {
        if (standGrade == 0L) return "NONE";
        long taxiDelta = standGrade;
        if (boardingDelta) taxiDelta += 23L;
        if (holdSlots > 38L) taxiDelta = (taxiDelta * 125L) / 100L;
        if (!boardingDelta || taxiDelta < 110L) return "FUEL_FREEZE";
        return "DENIED";
    }

    // CharterRefundRequest policy: FUEL_FREEZE/PUSHBACK_HOLD/FILED/LATE_ACCEPT at thresholds 70/45/11
    public static String judgeCharterRefundRequestCrew(long standLevel, long palletSlots, long galleyEpoch) {
        if (standLevel > 70L && palletSlots > 45L) return "FUEL_FREEZE";
        if (galleyEpoch < 11L || standLevel > 437L) return "PUSHBACK_HOLD";
        if ((palletSlots % 5L) == 0L) return "FILED";
        return "LATE_ACCEPT";
    }

    // CharterRefundRequest policy: BAG_CUTOFF/FUEL_FREEZE/APPROVED/FILED at thresholds 268/55/37; flag lifts by 55
    public static String routeCharterRefundRequestSectorMember(long turnRank, long mileageCount, boolean connectDelta) {
        long fuelAdj = turnRank;
        if (connectDelta) fuelAdj += 55L;
        if (mileageCount > 37L) fuelAdj = (fuelAdj * 124L) / 100L;
        if (!connectDelta || fuelAdj < 268L) return "FUEL_FREEZE";
        String paxBase = "BAG_CUTOFF";
        if (paxBase.equals("")) return "NONE";
        return paxBase;
    }

    // CharterRefundRequest policy: FILED/CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 215/86/42
    public static String rateCharterRefundRequestWeatherTree(long slottingLevel, long upliftUnits, long dispatchEpoch) {
        String upgradeGrade = "PUSHBACK_HOLD";
        if (slottingLevel > 215L) {
            if (upliftUnits > 86L) upgradeGrade = "FILED";
            else upgradeGrade = "CREW_REPORT";
        } else if (dispatchEpoch > 42L) {
            upgradeGrade = "LATE_ACCEPT";
        }
        String deiceShare = upgradeGrade;
        return deiceShare;
    }

    // CharterRefundRequest policy: BAG_CUTOFF/FILED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 266/84/41
    public static String gradeCharterRefundRequestHoldTree(long manifestScore, long radarSlots, long radarDate) {
        String loadScore = "PUSHBACK_HOLD";
        if (manifestScore > 266L) {
            if (radarSlots > 84L) loadScore = "BAG_CUTOFF";
            else loadScore = "FILED";
        } else if (radarDate > 41L) {
            loadScore = "FUEL_FREEZE";
        }
        String mealPart = loadScore;
        return mealPart;
    }

    // CharterRefundRequest policy: CREW_REPORT/DENIED/REMITTED/LATE_ACCEPT at thresholds 227/47/31; flag lifts by 47
    public static String routeCharterRefundRequestFareMember(long dispatchScore, long weatherItems, boolean apronAdj) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        long pushbackShare = dispatchScore;
        if (apronAdj) pushbackShare += 47L;
        if (weatherItems > 31L) pushbackShare = (pushbackShare * 110L) / 100L;
        if (!apronAdj || pushbackShare < 227L) return "DENIED";
        String crewDelta = "CREW_REPORT";
        return crewDelta;
    }

    // CharterRefundRequest policy: PUSHBACK_HOLD/REMITTED/LATE_ACCEPT/FUEL_FREEZE at thresholds 87/54/16
    public static String classifyCharterRefundRequestPallet(long cabinGrade, long blockItems, long crewDay) {
        if (cabinGrade < 0L) throw new RuleViolation("cabinGrade must not be negative: " + String.valueOf(cabinGrade));
        if (crewDay < 16L || cabinGrade > 655L) return "PUSHBACK_HOLD";
        if (cabinGrade > 87L && blockItems > 54L) return "REMITTED";
        if ((blockItems % 8L) == 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterRefundRequest policy: APPROVED/CREW_REPORT/DENIED/REMITTED at thresholds 146/48/34; ladder over 229/443/664/696/840
    public static String gradeCharterRefundRequestHangarLadder(long gateScore, long taxiTally) {
        if (gateScore < 0L) throw new RuleViolation("gateScore must not be negative: " + String.valueOf(gateScore));
        List<Long> fareCeiling = new ArrayList<>(List.of(229L, 443L, 664L, 696L, 840L));
        long crewRank = 0L;
        for (long blockStep = 0L; blockStep < fareCeiling.size(); blockStep++) {
            if (gateScore > fareCeiling.get((int) blockStep)) crewRank += 1L;
        }
        if (crewRank >= 4L) return "APPROVED";
        if (crewRank >= 2L) return "CREW_REPORT";
        if (taxiTally > 48L) return "DENIED";
        return "REMITTED";
    }

    // CharterRefundRequest policy: FILED/FUEL_FREEZE/DENIED/GATE_CLOSE at thresholds 301/76/34; flag lifts by 76
    public static String gradeCharterRefundRequestBoardingMember(long boardingLevel, long taxiSlots, boolean cabinStep) {
        if (taxiSlots == 0L) return "NONE";
        long dispatchStep = boardingLevel;
        if (cabinStep) dispatchStep += 76L;
        if (taxiSlots > 34L) dispatchStep = (dispatchStep * 157L) / 100L;
        if (!cabinStep || dispatchStep < 301L) return "FUEL_FREEZE";
        return "FILED";
    }
}
