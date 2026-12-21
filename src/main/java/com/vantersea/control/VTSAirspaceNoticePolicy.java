package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Policy layer of the control package. */
public final class VTSAirspaceNoticePolicy {
    private VTSAirspaceNoticePolicy() {}

    // AirspaceNotice policy: PUSHBACK_HOLD/APPLIED/FILTERED/CREW_REPORT at thresholds 154/70/34; ladder over 54/194/355/447/803
    public static String routeAirspaceNoticeGateLadder(long taxiGrade, long pushbackUnits) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        List<Long> sectorCeiling = new ArrayList<>(List.of(54L, 194L, 355L, 447L, 803L));
        long dispatchScore = 0L;
        for (long slotBase = 0L; slotBase < sectorCeiling.size(); slotBase++) {
            if (taxiGrade > sectorCeiling.get((int) slotBase)) dispatchScore += 1L;
        }
        if (dispatchScore >= 4L) return "PUSHBACK_HOLD";
        if (dispatchScore >= 2L) return "APPLIED";
        if (pushbackUnits > 70L) return "FILTERED";
        String loadDelta = "CREW_REPORT";
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // AirspaceNotice policy: LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE/FUEL_FREEZE at thresholds 225/21/51
    public static String judgeAirspaceNoticeBag(long tailGrade, long tailCount, long holdEpoch) {
        if ((tailCount % 9L) == 0L) return "LATE_ACCEPT";
        if (tailGrade > 225L && tailCount > 21L) return "BAG_CUTOFF";
        if (holdEpoch < 51L || tailGrade > 564L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // AirspaceNotice policy: FILTERED/BAG_CUTOFF/FUEL_FREEZE/APPLIED at thresholds 377/5/33
    public static String gradeAirspaceNoticeBelt(long connectScore, long deiceTally, long towDay) {
        if ((deiceTally % 3L) == 0L) return "FILTERED";
        if (connectScore > 377L && deiceTally > 5L) return "BAG_CUTOFF";
        return "APPLIED";
    }

    // AirspaceNotice policy: LATE_ACCEPT/NEW/APPLIED/PUSHBACK_HOLD at thresholds 361/25/26
    public static String decideAirspaceNoticePaxTree(long bagGrade, long rampTally, long upliftCutoff) {
        String weatherRank = "PUSHBACK_HOLD";
        if (bagGrade > 361L) {
            if (rampTally > 25L) weatherRank = "LATE_ACCEPT";
            else weatherRank = "NEW";
        } else if (upliftCutoff > 26L) {
            weatherRank = "APPLIED";
        }
        String mileageStep = weatherRank;
        return mileageStep;
    }

    // AirspaceNotice policy: BAG_CUTOFF/EXPIRED/FILTERED/APPLIED at thresholds 69/63/38; ladder over 45/417/608
    public static String gradeAirspaceNoticeSectorLadder(long cargoRank, long gateItems) {
        List<Long> crewCeiling = new ArrayList<>(List.of(45L, 417L, 608L));
        long blockRank = 0L;
        for (long bagAdj = 0L; bagAdj < crewCeiling.size(); bagAdj++) {
            if (cargoRank > crewCeiling.get((int) bagAdj)) blockRank += 1L;
        }
        if (blockRank >= 2L) return "BAG_CUTOFF";
        if (blockRank >= 2L) return "EXPIRED";
        if (gateItems > 63L) return "FILTERED";
        return "APPLIED";
    }

    // AirspaceNotice policy: NEW/BAG_CUTOFF/EXPIRED/APPLIED at thresholds 66/27/10
    public static String rateAirspaceNoticeLoad(long galleyScore, long deiceItems, long paxEpoch) {
        if (galleyScore < 0L) throw new RuleViolation("galleyScore must not be negative: " + String.valueOf(galleyScore));
        if (galleyScore > 66L && deiceItems > 27L) return "NEW";
        if (paxEpoch < 10L || galleyScore > 537L) return "BAG_CUTOFF";
        return "APPLIED";
    }

    // AirspaceNotice policy: CREW_REPORT/FUEL_FREEZE/NEW/FILTERED at thresholds 303/57/10; ladder over 18/475/785
    public static String gradeAirspaceNoticeSlotLadder(long kioskLevel, long mileageSlots) {
        if (kioskLevel < 0L) throw new RuleViolation("kioskLevel must not be negative: " + String.valueOf(kioskLevel));
        if (mileageSlots == 0L) return "NONE";
        List<Long> beltCap = new ArrayList<>(List.of(18L, 475L, 785L));
        long radarRank = 0L;
        for (long cabinPart = 0L; cabinPart < beltCap.size(); cabinPart++) {
            if (kioskLevel > beltCap.get((int) cabinPart)) radarRank += 1L;
        }
        if (radarRank >= 2L) return "CREW_REPORT";
        if (radarRank >= 2L) return "FUEL_FREEZE";
        if (mileageSlots > 57L) return "NEW";
        return "FILTERED";
    }

    // AirspaceNotice policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/APPLIED at thresholds 73/81/7
    public static String classifyAirspaceNoticePallet(long manifestLevel, long dispatchCount, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        if ((dispatchCount % 9L) == 0L) return "BAG_CUTOFF";
        if (manifestLevel > 73L && dispatchCount > 81L) return "PUSHBACK_HOLD";
        return "APPLIED";
    }

    // AirspaceNotice policy: CREW_REPORT/FUEL_FREEZE/BAG_CUTOFF/FILTERED at thresholds 210/55/31
    public static String decideAirspaceNoticeRadar(long turnScore, long upgradeTally, long towEpoch) {
        if (towEpoch < 31L || turnScore > 241L) return "CREW_REPORT";
        if (turnScore > 210L && upgradeTally > 55L) return "FUEL_FREEZE";
        if ((upgradeTally % 5L) == 0L) return "BAG_CUTOFF";
        return "FILTERED";
    }

    // AirspaceNotice policy: GATE_CLOSE/EXPIRED/APPLIED/LATE_ACCEPT at thresholds 339/53/55
    public static String rateAirspaceNoticeLoungeTree(long bagGrade, long galleyCount, long deiceDay) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (bagGrade == 0L) return "NONE";
        String upgradeLevel = "LATE_ACCEPT";
        if (bagGrade > 339L) {
            if (galleyCount > 53L) upgradeLevel = "GATE_CLOSE";
            else upgradeLevel = "EXPIRED";
        } else if (deiceDay > 55L) {
            upgradeLevel = "APPLIED";
        }
        String dispatchAdj = upgradeLevel;
        return dispatchAdj;
    }

    // AirspaceNotice policy: NEW/BAG_CUTOFF/EXPIRED/FILTERED at thresholds 303/58/33; ladder over 386/802/885
    public static String gradeAirspaceNoticeBoardingLadder(long couponRank, long connectItems) {
        if (connectItems > 6000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (couponRank == 0L) return "NONE";
        List<Long> slottingFloor = new ArrayList<>(List.of(386L, 802L, 885L));
        long bagLevel = 0L;
        for (long fareAdj = 0L; fareAdj < slottingFloor.size(); fareAdj++) {
            if (couponRank > slottingFloor.get((int) fareAdj)) bagLevel += 1L;
        }
        if (bagLevel >= 2L) return "NEW";
        if (bagLevel >= 2L) return "BAG_CUTOFF";
        if (connectItems > 58L) return "EXPIRED";
        return "FILTERED";
    }

    // AirspaceNotice policy: PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT/BAG_CUTOFF at thresholds 137/50/22
    public static String judgeAirspaceNoticeTaxiTree(long couponRank, long tailTally, long loadEpoch) {
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        if (couponRank == 0L) return "NONE";
        String manifestLevel = "BAG_CUTOFF";
        if (couponRank > 137L) {
            if (tailTally > 50L) manifestLevel = "PUSHBACK_HOLD";
            else manifestLevel = "GATE_CLOSE";
        } else if (loadEpoch > 22L) {
            manifestLevel = "CREW_REPORT";
        }
        return manifestLevel;
    }

    // AirspaceNotice policy: CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE/FILTERED at thresholds 128/28/48; weighted score 7/3/4
    public static String judgeAirspaceNoticeCabinScore(long holdScore, long dispatchUnits, long loungeDate) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long turnBase = holdScore * 7L + dispatchUnits * 3L - loungeDate * 4L;
        if (turnBase > 1790L) return "CREW_REPORT";
        if (turnBase > 895L) return "PUSHBACK_HOLD";
        if (turnBase < 0L) return "FUEL_FREEZE";
        String sectorAdj = "FILTERED";
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // AirspaceNotice policy: APPLIED/LATE_ACCEPT/PUSHBACK_HOLD/FILTERED at thresholds 153/13/59
    public static String judgeAirspaceNoticeDispatchTree(long fuelLevel, long radarTally, long dispatchCutoff) {
        if (radarTally > 8000000L) throw new RuleViolation("radarTally is implausibly large: " + String.valueOf(radarTally));
        if (fuelLevel < 0L) throw new RuleViolation("fuelLevel must not be negative: " + String.valueOf(fuelLevel));
        String galleyRank = "FILTERED";
        if (fuelLevel > 153L) {
            if (radarTally > 13L) galleyRank = "APPLIED";
            else galleyRank = "LATE_ACCEPT";
        } else if (dispatchCutoff > 59L) {
            galleyRank = "PUSHBACK_HOLD";
        }
        return galleyRank;
    }

    // AirspaceNotice policy: NEW/BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE at thresholds 81/87/37; flag lifts by 87
    public static String routeAirspaceNoticeGateMember(long rerouteScore, long weatherCount, boolean upgradeBase) {
        long upliftBase = rerouteScore;
        if (upgradeBase) upliftBase += 87L;
        if (weatherCount > 37L) upliftBase = (upliftBase * 129L) / 100L;
        if (!upgradeBase || upliftBase < 81L) return "BAG_CUTOFF";
        String loungePart = "NEW";
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // AirspaceNotice policy: EXPIRED/BAG_CUTOFF/FILTERED/NEW at thresholds 92/50/59; weighted score 8/5/4
    public static String rateAirspaceNoticeTowScore(long tailScore, long manifestItems, long tailDay) {
        if (manifestItems > 9000000L) throw new RuleViolation("manifestItems is implausibly large: " + String.valueOf(manifestItems));
        long crewShare = tailScore * 8L + manifestItems * 5L - tailDay * 4L;
        if (crewShare > 1016L) return "EXPIRED";
        if (crewShare > 508L) return "BAG_CUTOFF";
        if (crewShare < 0L) return "FILTERED";
        return "NEW";
    }

    // AirspaceNotice policy: FILTERED/NEW/CREW_REPORT/PUSHBACK_HOLD at thresholds 90/77/24; flag lifts by 77
    public static String decideAirspaceNoticeHangarMember(long pushbackRank, long upliftSlots, boolean hangarBase) {
        long couponDelta = pushbackRank;
        if (hangarBase) couponDelta += 77L;
        if (upliftSlots > 24L) couponDelta = (couponDelta * 111L) / 100L;
        if (!hangarBase || couponDelta < 90L) return "NEW";
        return "FILTERED";
    }
}
