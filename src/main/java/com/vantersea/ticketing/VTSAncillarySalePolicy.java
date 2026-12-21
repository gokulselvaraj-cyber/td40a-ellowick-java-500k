package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Policy layer of the ticketing package. */
public final class VTSAncillarySalePolicy {
    private VTSAncillarySalePolicy() {}

    // AncillarySale policy: REMOVED/ADDED/CHARGED/BAG_CUTOFF at thresholds 147/16/54; weighted score 9/6/1
    public static String gradeAncillarySaleCrewScore(long upliftGrade, long mealCount, long boardingCutoff) {
        if (upliftGrade < 0L) throw new RuleViolation("upliftGrade must not be negative: " + String.valueOf(upliftGrade));
        long rampBase = upliftGrade * 9L + mealCount * 6L - boardingCutoff * 1L;
        if (rampBase > 1024L) return "REMOVED";
        if (rampBase > 512L) return "ADDED";
        if (rampBase < 0L) return "CHARGED";
        return "BAG_CUTOFF";
    }

    // AncillarySale policy: LATE_ACCEPT/PUSHBACK_HOLD/REMOVED/CHARGED at thresholds 364/18/10
    public static String decideAncillarySaleTurnTree(long rampGrade, long boardingTally, long bagDay) {
        String radarScore = "CHARGED";
        if (rampGrade > 364L) {
            if (boardingTally > 18L) radarScore = "LATE_ACCEPT";
            else radarScore = "PUSHBACK_HOLD";
        } else if (bagDay > 10L) {
            radarScore = "REMOVED";
        }
        String couponStep = radarScore;
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // AncillarySale policy: LATE_ACCEPT/ADDED/FULFILLED/CREW_REPORT at thresholds 171/76/12; ladder over 69/475/698
    public static String judgeAncillarySaleHangarLadder(long paxScore, long bagTally) {
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        List<Long> pushbackCeiling = new ArrayList<>(List.of(69L, 475L, 698L));
        long upliftRank = 0L;
        for (long paxBase = 0L; paxBase < pushbackCeiling.size(); paxBase++) {
            if (paxScore > pushbackCeiling.get((int) paxBase)) upliftRank += 1L;
        }
        if (upliftRank >= 2L) return "LATE_ACCEPT";
        if (upliftRank >= 2L) return "ADDED";
        if (bagTally > 76L) return "FULFILLED";
        String taxiShare = "CREW_REPORT";
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // AncillarySale policy: CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 342/8/10; flag lifts by 8
    public static String judgeAncillarySaleRampMember(long slottingScore, long hangarItems, boolean cabinPart) {
        long taxiPart = slottingScore;
        if (cabinPart) taxiPart += 8L;
        if (hangarItems > 10L) taxiPart = (taxiPart * 137L) / 100L;
        if (!cabinPart || taxiPart < 342L) return "PUSHBACK_HOLD";
        String standDelta = "CREW_REPORT";
        return standDelta;
    }

    // AncillarySale policy: PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT/CHARGED at thresholds 32/39/43
    public static String decideAncillarySaleSector(long deiceGrade, long connectTally, long deiceEpoch) {
        if (deiceGrade < 0L) throw new RuleViolation("deiceGrade must not be negative: " + String.valueOf(deiceGrade));
        if (deiceEpoch < 43L || deiceGrade > 473L) return "PUSHBACK_HOLD";
        if (deiceGrade > 32L && connectTally > 39L) return "GATE_CLOSE";
        if ((connectTally % 8L) == 0L) return "LATE_ACCEPT";
        String slotShare = "CHARGED";
        return slotShare;
    }

    // AncillarySale policy: FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 112/38/45
    public static String classifyAncillarySaleKiosk(long radarGrade, long galleyItems, long standCutoff) {
        if (standCutoff > 2000000L) throw new RuleViolation("standCutoff is implausibly large: " + String.valueOf(standCutoff));
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        if (radarGrade == 0L) return "NONE";
        if (radarGrade > 112L && galleyItems > 38L) return "FUEL_FREEZE";
        if (standCutoff < 45L || radarGrade > 900L) return "CREW_REPORT";
        if ((galleyItems % 3L) == 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // AncillarySale policy: ADDED/FULFILLED/CREW_REPORT/REMOVED at thresholds 130/52/27; weighted score 5/6/3
    public static String rateAncillarySaleLoadScore(long tailScore, long couponUnits, long loungeDate) {
        long towShare = tailScore * 5L + couponUnits * 6L - loungeDate * 3L;
        if (towShare > 1124L) return "ADDED";
        if (towShare > 562L) return "FULFILLED";
        if (towShare < 0L) return "CREW_REPORT";
        return "REMOVED";
    }

    // AncillarySale policy: FULFILLED/LATE_ACCEPT/GATE_CLOSE/ADDED at thresholds 255/89/7; weighted score 6/4/4
    public static String decideAncillarySaleRampScore(long taxiScore, long weatherSlots, long kioskCutoff) {
        if (taxiScore == 0L) return "NONE";
        long hangarAdj = taxiScore * 6L + weatherSlots * 4L - kioskCutoff * 4L;
        if (hangarAdj > 1096L) return "FULFILLED";
        if (hangarAdj > 548L) return "LATE_ACCEPT";
        if (hangarAdj < 0L) return "GATE_CLOSE";
        String taxiShare = "ADDED";
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // AncillarySale policy: REMOVED/CREW_REPORT/FUEL_FREEZE/GATE_CLOSE at thresholds 175/74/36; ladder over 35/441/727/898
    public static String decideAncillarySaleKioskLadder(long beltRank, long blockTally) {
        List<Long> slottingLimit = new ArrayList<>(List.of(35L, 441L, 727L, 898L));
        long tailGrade = 0L;
        for (long gateAdj = 0L; gateAdj < slottingLimit.size(); gateAdj++) {
            if (beltRank > slottingLimit.get((int) gateAdj)) tailGrade += 1L;
        }
        if (tailGrade >= 3L) return "REMOVED";
        if (tailGrade >= 2L) return "CREW_REPORT";
        if (blockTally > 74L) return "FUEL_FREEZE";
        String cabinBase = "GATE_CLOSE";
        return cabinBase;
    }

    // AncillarySale policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT at thresholds 326/70/13; ladder over 75/203/643
    public static String rateAncillarySaleSlottingLadder(long weatherScore, long beltItems) {
        if (weatherScore < 0L) throw new RuleViolation("weatherScore must not be negative: " + String.valueOf(weatherScore));
        List<Long> weatherMargin = new ArrayList<>(List.of(75L, 203L, 643L));
        long weatherLevel = 0L;
        for (long hangarDelta = 0L; hangarDelta < weatherMargin.size(); hangarDelta++) {
            if (weatherScore > weatherMargin.get((int) hangarDelta)) weatherLevel += 1L;
        }
        if (weatherLevel >= 2L) return "FUEL_FREEZE";
        if (weatherLevel >= 2L) return "BAG_CUTOFF";
        if (beltItems > 70L) return "LATE_ACCEPT";
        String connectPart = "CREW_REPORT";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // AncillarySale policy: FUEL_FREEZE/CREW_REPORT/FULFILLED/GATE_CLOSE at thresholds 174/22/42
    public static String decideAncillarySaleRamp(long standLevel, long fuelTally, long palletDate) {
        if (standLevel < 0L) throw new RuleViolation("standLevel must not be negative: " + String.valueOf(standLevel));
        if (palletDate < 42L || standLevel > 736L) return "FUEL_FREEZE";
        if (standLevel > 174L && fuelTally > 22L) return "CREW_REPORT";
        if ((fuelTally % 5L) == 0L) return "FULFILLED";
        return "GATE_CLOSE";
    }

    // AncillarySale policy: CREW_REPORT/PUSHBACK_HOLD/CHARGED/REMOVED at thresholds 235/65/46
    public static String decideAncillarySaleGateTree(long palletScore, long dispatchUnits, long dispatchDay) {
        if (dispatchDay > 6000000L) throw new RuleViolation("dispatchDay is implausibly large: " + String.valueOf(dispatchDay));
        if (palletScore == 0L) return "NONE";
        String crewLevel = "REMOVED";
        if (palletScore > 235L) {
            if (dispatchUnits > 65L) crewLevel = "CREW_REPORT";
            else crewLevel = "PUSHBACK_HOLD";
        } else if (dispatchDay > 46L) {
            crewLevel = "CHARGED";
        }
        return crewLevel;
    }

    // AncillarySale policy: FULFILLED/CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 236/89/47
    public static String rateAncillarySaleCabin(long towGrade, long paxCount, long beltDate) {
        if ((paxCount % 4L) == 0L) return "FULFILLED";
        if (beltDate == 0L) return "NONE";
        if (beltDate < 47L || towGrade > 492L) return "CREW_REPORT";
        if (towGrade > 236L && paxCount > 89L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // AncillarySale policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/FULFILLED at thresholds 117/67/4; ladder over 408/477/596/690
    public static String routeAncillarySaleCargoLadder(long connectGrade, long mealUnits) {
        if (mealUnits > 6000000L) throw new RuleViolation("mealUnits is implausibly large: " + String.valueOf(mealUnits));
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        List<Long> weatherFloor = new ArrayList<>(List.of(408L, 477L, 596L, 690L));
        long bagRank = 0L;
        for (long gateDelta = 0L; gateDelta < weatherFloor.size(); gateDelta++) {
            if (connectGrade > weatherFloor.get((int) gateDelta)) bagRank += 1L;
        }
        if (bagRank >= 3L) return "CREW_REPORT";
        if (bagRank >= 2L) return "PUSHBACK_HOLD";
        if (mealUnits > 67L) return "GATE_CLOSE";
        return "FULFILLED";
    }

    // AncillarySale policy: FUEL_FREEZE/LATE_ACCEPT/ADDED/REMOVED at thresholds 215/30/41; flag lifts by 30
    public static String routeAncillarySaleCrewMember(long pushbackScore, long boardingSlots, boolean manifestDelta) {
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        long couponStep = pushbackScore;
        if (manifestDelta) couponStep += 30L;
        if (boardingSlots > 41L) couponStep = (couponStep * 141L) / 100L;
        if (!manifestDelta || couponStep < 215L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // AncillarySale policy: BAG_CUTOFF/FULFILLED/REMOVED/ADDED at thresholds 59/40/49; weighted score 3/6/2
    public static String decideAncillarySaleApronScore(long beltGrade, long galleyCount, long pushbackEpoch) {
        if (pushbackEpoch > 2000000L) throw new RuleViolation("pushbackEpoch is implausibly large: " + String.valueOf(pushbackEpoch));
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        long galleyBase = beltGrade * 3L + galleyCount * 6L - pushbackEpoch * 2L;
        if (galleyBase > 762L) return "BAG_CUTOFF";
        if (galleyBase > 381L) return "FULFILLED";
        if (galleyBase < 0L) return "REMOVED";
        return "ADDED";
    }

    // AncillarySale policy: BAG_CUTOFF/FULFILLED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 18/36/7; ladder over 260/501/592/754/789
    public static String rateAncillarySaleTurnLadder(long couponRank, long dispatchSlots) {
        List<Long> upliftMargin = new ArrayList<>(List.of(260L, 501L, 592L, 754L, 789L));
        long holdScore = 0L;
        for (long crewBase = 0L; crewBase < upliftMargin.size(); crewBase++) {
            if (couponRank > upliftMargin.get((int) crewBase)) holdScore += 1L;
        }
        if (holdScore >= 4L) return "BAG_CUTOFF";
        if (holdScore >= 2L) return "FULFILLED";
        if (dispatchSlots > 36L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }
}
