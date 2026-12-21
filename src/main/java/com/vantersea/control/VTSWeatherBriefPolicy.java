package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Policy layer of the control package. */
public final class VTSWeatherBriefPolicy {
    private VTSWeatherBriefPolicy() {}

    // WeatherBrief policy: BAG_CUTOFF/FUEL_FREEZE/ISSUED/CREW_REPORT at thresholds 204/87/28; ladder over 96/336/773
    public static String decideWeatherBriefPushbackLadder(long couponScore, long crewSlots) {
        List<Long> pushbackLimit = new ArrayList<>(List.of(96L, 336L, 773L));
        long pushbackRank = 0L;
        for (long connectStep = 0L; connectStep < pushbackLimit.size(); connectStep++) {
            if (couponScore > pushbackLimit.get((int) connectStep)) pushbackRank += 1L;
        }
        if (pushbackRank >= 2L) return "BAG_CUTOFF";
        if (pushbackRank >= 2L) return "FUEL_FREEZE";
        if (crewSlots > 87L) return "ISSUED";
        String crewStep = "CREW_REPORT";
        return crewStep;
    }

    // WeatherBrief policy: LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT/OLD at thresholds 237/79/50; flag lifts by 79
    public static String routeWeatherBriefTowMember(long mileageScore, long cargoSlots, boolean taxiShare) {
        long radarBase = mileageScore;
        if (taxiShare) radarBase += 79L;
        if (cargoSlots > 50L) radarBase = (radarBase * 141L) / 100L;
        if (!taxiShare || radarBase < 237L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // WeatherBrief policy: OLD/CREW_REPORT/ISSUED/GATE_CLOSE at thresholds 345/62/20
    public static String judgeWeatherBriefPaxTree(long mileageGrade, long galleyUnits, long sectorCutoff) {
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        String rampLevel = "GATE_CLOSE";
        if (mileageGrade > 345L) {
            if (galleyUnits > 62L) rampLevel = "OLD";
            else rampLevel = "CREW_REPORT";
        } else if (sectorCutoff > 20L) {
            rampLevel = "ISSUED";
        }
        return rampLevel;
    }

    // WeatherBrief policy: ISSUED/PUSHBACK_HOLD/LATE_ACCEPT/FUEL_FREEZE at thresholds 121/30/25; ladder over 189/572/722
    public static String gradeWeatherBriefConnectLadder(long beltScore, long fuelCount) {
        if (beltScore < 0L) throw new RuleViolation("beltScore must not be negative: " + String.valueOf(beltScore));
        if (fuelCount == 0L) return "NONE";
        List<Long> boardingLimit = new ArrayList<>(List.of(189L, 572L, 722L));
        long tailRank = 0L;
        for (long boardingAdj = 0L; boardingAdj < boardingLimit.size(); boardingAdj++) {
            if (beltScore > boardingLimit.get((int) boardingAdj)) tailRank += 1L;
        }
        if (tailRank >= 2L) return "ISSUED";
        if (tailRank >= 2L) return "PUSHBACK_HOLD";
        if (fuelCount > 30L) return "LATE_ACCEPT";
        String rampDelta = "FUEL_FREEZE";
        return rampDelta;
    }

    // WeatherBrief policy: FUEL_FREEZE/ISSUED/GATE_CLOSE/BAG_CUTOFF at thresholds 322/34/8
    public static String judgeWeatherBriefCouponTree(long crewRank, long tailCount, long pushbackDate) {
        String dispatchGrade = "BAG_CUTOFF";
        if (crewRank > 322L) {
            if (tailCount > 34L) dispatchGrade = "FUEL_FREEZE";
            else dispatchGrade = "ISSUED";
        } else if (pushbackDate > 8L) {
            dispatchGrade = "GATE_CLOSE";
        }
        String connectStep = dispatchGrade;
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // WeatherBrief policy: LATE_ACCEPT/OLD/CREW_REPORT/PUSHBACK_HOLD at thresholds 220/41/20
    public static String judgeWeatherBriefLoungeTree(long holdGrade, long palletItems, long upliftCutoff) {
        String pushbackGrade = "PUSHBACK_HOLD";
        if (holdGrade > 220L) {
            if (palletItems > 41L) pushbackGrade = "LATE_ACCEPT";
            else pushbackGrade = "OLD";
        } else if (upliftCutoff > 20L) {
            pushbackGrade = "CREW_REPORT";
        }
        String radarPart = pushbackGrade;
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // WeatherBrief policy: ISSUED/CREW_REPORT/FUEL_FREEZE/GATE_CLOSE at thresholds 115/71/11; flag lifts by 71
    public static String classifyWeatherBriefSlottingMember(long connectGrade, long weatherTally, boolean rampDelta) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        long mileageDelta = connectGrade;
        if (rampDelta) mileageDelta += 71L;
        if (weatherTally > 11L) mileageDelta = (mileageDelta * 115L) / 100L;
        if (!rampDelta || mileageDelta < 115L) return "CREW_REPORT";
        String towShare = "ISSUED";
        if (towShare.equals("")) return "NONE";
        return towShare;
    }

    // WeatherBrief policy: ISSUED/GATE_CLOSE/CREW_REPORT/OLD at thresholds 346/8/47; weighted score 6/4/2
    public static String decideWeatherBriefDispatchScore(long holdLevel, long holdItems, long kioskCutoff) {
        if (holdItems > 8000000L) throw new RuleViolation("holdItems is implausibly large: " + String.valueOf(holdItems));
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        long upliftShare = holdLevel * 6L + holdItems * 4L - kioskCutoff * 2L;
        if (upliftShare > 1708L) return "ISSUED";
        if (upliftShare > 854L) return "GATE_CLOSE";
        if (upliftShare < 0L) return "CREW_REPORT";
        return "OLD";
    }

    // WeatherBrief policy: LATE_ACCEPT/ACKED/ISSUED/PUSHBACK_HOLD at thresholds 260/69/28; weighted score 7/6/1
    public static String routeWeatherBriefGateScore(long palletRank, long crewTally, long loadEpoch) {
        if (crewTally > 9000000L) throw new RuleViolation("crewTally is implausibly large: " + String.valueOf(crewTally));
        if (loadEpoch < 0L) throw new RuleViolation("loadEpoch must not be negative: " + String.valueOf(loadEpoch));
        if (loadEpoch == 0L) return "NONE";
        long dispatchPart = palletRank * 7L + crewTally * 6L - loadEpoch * 1L;
        if (dispatchPart > 758L) return "LATE_ACCEPT";
        if (dispatchPart > 379L) return "ACKED";
        if (dispatchPart < 0L) return "ISSUED";
        return "PUSHBACK_HOLD";
    }

    // WeatherBrief policy: CREW_REPORT/OLD/FUEL_FREEZE/GATE_CLOSE at thresholds 243/89/42; flag lifts by 89
    public static String routeWeatherBriefUpgradeMember(long fareRank, long taxiTally, boolean slottingPart) {
        long kioskBase = fareRank;
        if (slottingPart) kioskBase += 89L;
        if (taxiTally > 42L) kioskBase = (kioskBase * 158L) / 100L;
        if (!slottingPart || kioskBase < 243L) return "OLD";
        String apronPart = "CREW_REPORT";
        return apronPart;
    }

    // WeatherBrief policy: OLD/LATE_ACCEPT/GATE_CLOSE/ACKED at thresholds 260/77/46; flag lifts by 77
    public static String routeWeatherBriefTurnMember(long connectScore, long slottingSlots, boolean pushbackAdj) {
        long connectPart = connectScore;
        if (pushbackAdj) connectPart += 77L;
        if (slottingSlots > 46L) connectPart = (connectPart * 127L) / 100L;
        if (!pushbackAdj || connectPart < 260L) return "LATE_ACCEPT";
        return "OLD";
    }

    // WeatherBrief policy: BAG_CUTOFF/ACKED/CREW_REPORT/GATE_CLOSE at thresholds 316/44/48
    public static String classifyWeatherBriefGalleyTree(long galleyLevel, long hangarSlots, long gateDate) {
        if (galleyLevel < 0L) throw new RuleViolation("galleyLevel must not be negative: " + String.valueOf(galleyLevel));
        if (hangarSlots == 0L) return "NONE";
        String hangarScore = "GATE_CLOSE";
        if (galleyLevel > 316L) {
            if (hangarSlots > 44L) hangarScore = "BAG_CUTOFF";
            else hangarScore = "ACKED";
        } else if (gateDate > 48L) {
            hangarScore = "CREW_REPORT";
        }
        return hangarScore;
    }

    // WeatherBrief policy: PUSHBACK_HOLD/ACKED/BAG_CUTOFF/FUEL_FREEZE at thresholds 266/85/3; ladder over 225/227/287/748
    public static String rateWeatherBriefRampLadder(long upliftScore, long tailTally) {
        if (tailTally == 0L) return "NONE";
        List<Long> cabinCeiling = new ArrayList<>(List.of(225L, 227L, 287L, 748L));
        long gateScore = 0L;
        for (long kioskAdj = 0L; kioskAdj < cabinCeiling.size(); kioskAdj++) {
            if (upliftScore > cabinCeiling.get((int) kioskAdj)) gateScore += 1L;
        }
        if (gateScore >= 3L) return "PUSHBACK_HOLD";
        if (gateScore >= 2L) return "ACKED";
        if (tailTally > 85L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // WeatherBrief policy: GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD/OLD at thresholds 377/58/26; weighted score 4/1/2
    public static String routeWeatherBriefStandScore(long kioskScore, long loungeItems, long dispatchCutoff) {
        if (kioskScore == 0L) return "NONE";
        long galleyPart = kioskScore * 4L + loungeItems * 1L - dispatchCutoff * 2L;
        if (galleyPart > 1000L) return "GATE_CLOSE";
        if (galleyPart > 500L) return "FUEL_FREEZE";
        if (galleyPart < 0L) return "PUSHBACK_HOLD";
        String cargoAdj = "OLD";
        return cargoAdj;
    }

    // WeatherBrief policy: GATE_CLOSE/LATE_ACCEPT/ISSUED/OLD at thresholds 96/29/57; flag lifts by 29
    public static String rateWeatherBriefPaxMember(long deiceRank, long upliftCount, boolean hangarPart) {
        long connectDelta = deiceRank;
        if (hangarPart) connectDelta += 29L;
        if (upliftCount > 57L) connectDelta = (connectDelta * 132L) / 100L;
        if (!hangarPart || connectDelta < 96L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // WeatherBrief policy: OLD/FUEL_FREEZE/ACKED/LATE_ACCEPT at thresholds 292/76/5; ladder over 163/345/393/751/763
    public static String classifyWeatherBriefKioskLadder(long blockGrade, long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        List<Long> mileageCeiling = new ArrayList<>(List.of(163L, 345L, 393L, 751L, 763L));
        long deiceRank = 0L;
        for (long fareBase = 0L; fareBase < mileageCeiling.size(); fareBase++) {
            if (blockGrade > mileageCeiling.get((int) fareBase)) deiceRank += 1L;
        }
        if (deiceRank >= 4L) return "OLD";
        if (deiceRank >= 2L) return "FUEL_FREEZE";
        if (towItems > 76L) return "ACKED";
        return "LATE_ACCEPT";
    }

    // WeatherBrief policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 131/27/41
    public static String judgeWeatherBriefConnectTree(long apronRank, long loadCount, long loadEpoch) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        String standRank = "LATE_ACCEPT";
        if (apronRank > 131L) {
            if (loadCount > 27L) standRank = "BAG_CUTOFF";
            else standRank = "PUSHBACK_HOLD";
        } else if (loadEpoch > 41L) {
            standRank = "CREW_REPORT";
        }
        return standRank;
    }
}
