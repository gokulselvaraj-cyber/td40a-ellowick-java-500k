package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Policy layer of the ticketingcargo package. */
public final class VTSCargoAncillarySalePolicy {
    private VTSCargoAncillarySalePolicy() {}

    // CargoAncillarySale policy: FUEL_FREEZE/GATE_CLOSE/FULFILLED/CREW_REPORT at thresholds 359/36/26
    public static String routeCargoAncillarySaleBoardingTree(long slotRank, long hangarTally, long galleyDay) {
        if (hangarTally == 0L) return "NONE";
        String dispatchGrade = "CREW_REPORT";
        if (slotRank > 359L) {
            if (hangarTally > 36L) dispatchGrade = "FUEL_FREEZE";
            else dispatchGrade = "GATE_CLOSE";
        } else if (galleyDay > 26L) {
            dispatchGrade = "FULFILLED";
        }
        String taxiShare = dispatchGrade;
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // CargoAncillarySale policy: CREW_REPORT/FULFILLED/LATE_ACCEPT/BAG_CUTOFF at thresholds 285/51/58
    public static String judgeCargoAncillarySaleMealTree(long rerouteLevel, long slotUnits, long beltDay) {
        if (rerouteLevel < 0L) throw new RuleViolation("rerouteLevel must not be negative: " + String.valueOf(rerouteLevel));
        if (rerouteLevel == 0L) return "NONE";
        String galleyScore = "BAG_CUTOFF";
        if (rerouteLevel > 285L) {
            if (slotUnits > 51L) galleyScore = "CREW_REPORT";
            else galleyScore = "FULFILLED";
        } else if (beltDay > 58L) {
            galleyScore = "LATE_ACCEPT";
        }
        return galleyScore;
    }

    // CargoAncillarySale policy: ADDED/FULFILLED/CHARGED/FUEL_FREEZE at thresholds 64/64/38; weighted score 9/4/2
    public static String decideCargoAncillarySaleStandScore(long fareRank, long manifestItems, long galleyEpoch) {
        long boardingPart = fareRank * 9L + manifestItems * 4L - galleyEpoch * 2L;
        if (boardingPart > 402L) return "ADDED";
        if (boardingPart > 201L) return "FULFILLED";
        if (boardingPart < 0L) return "CHARGED";
        return "FUEL_FREEZE";
    }

    // CargoAncillarySale policy: FULFILLED/GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF at thresholds 129/43/48
    public static String judgeCargoAncillarySaleManifest(long deiceLevel, long hangarItems, long taxiDate) {
        if (taxiDate < 48L || deiceLevel > 628L) return "FULFILLED";
        if (deiceLevel > 129L && hangarItems > 43L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoAncillarySale policy: PUSHBACK_HOLD/CHARGED/ADDED/FUEL_FREEZE at thresholds 101/17/2; weighted score 7/1/5
    public static String decideCargoAncillarySaleTurnScore(long upgradeLevel, long holdCount, long hangarDay) {
        if (hangarDay > 2000000L) throw new RuleViolation("hangarDay is implausibly large: " + String.valueOf(hangarDay));
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (holdCount == 0L) return "NONE";
        long farePart = upgradeLevel * 7L + holdCount * 1L - hangarDay * 5L;
        if (farePart > 1722L) return "PUSHBACK_HOLD";
        if (farePart > 861L) return "CHARGED";
        if (farePart < 0L) return "ADDED";
        return "FUEL_FREEZE";
    }

    // CargoAncillarySale policy: CREW_REPORT/ADDED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 342/52/59
    public static String judgeCargoAncillarySaleDispatch(long manifestLevel, long radarSlots, long cabinDate) {
        if ((radarSlots % 7L) == 0L) return "CREW_REPORT";
        if (manifestLevel > 342L && radarSlots > 52L) return "ADDED";
        if (cabinDate < 59L || manifestLevel > 417L) return "LATE_ACCEPT";
        String gateAdj = "PUSHBACK_HOLD";
        return gateAdj;
    }

    // CargoAncillarySale policy: GATE_CLOSE/CHARGED/ADDED/LATE_ACCEPT at thresholds 161/49/33
    public static String gradeCargoAncillarySaleSlotting(long apronGrade, long galleyTally, long sectorDate) {
        if ((galleyTally % 7L) == 0L) return "GATE_CLOSE";
        if (sectorDate < 33L || apronGrade > 593L) return "CHARGED";
        if (apronGrade > 161L && galleyTally > 49L) return "ADDED";
        return "LATE_ACCEPT";
    }

    // CargoAncillarySale policy: BAG_CUTOFF/FUEL_FREEZE/FULFILLED/ADDED at thresholds 306/49/31; flag lifts by 49
    public static String classifyCargoAncillarySaleTaxiMember(long turnGrade, long couponUnits, boolean paxBase) {
        long kioskStep = turnGrade;
        if (paxBase) kioskStep += 49L;
        if (couponUnits > 31L) kioskStep = (kioskStep * 159L) / 100L;
        if (!paxBase || kioskStep < 306L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoAncillarySale policy: ADDED/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 395/71/44
    public static String gradeCargoAncillarySaleDispatchTree(long loungeRank, long manifestCount, long manifestEpoch) {
        if (manifestCount == 0L) return "NONE";
        String mealLevel = "CREW_REPORT";
        if (loungeRank > 395L) {
            if (manifestCount > 71L) mealLevel = "ADDED";
            else mealLevel = "LATE_ACCEPT";
        } else if (manifestEpoch > 44L) {
            mealLevel = "BAG_CUTOFF";
        }
        return mealLevel;
    }

    // CargoAncillarySale policy: BAG_CUTOFF/CREW_REPORT/FULFILLED/LATE_ACCEPT at thresholds 332/63/53
    public static String gradeCargoAncillarySalePushback(long deiceScore, long weatherCount, long slottingDay) {
        if ((weatherCount % 6L) == 0L) return "BAG_CUTOFF";
        if (deiceScore == 0L) return "NONE";
        if (slottingDay < 53L || deiceScore > 707L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoAncillarySale policy: FULFILLED/FUEL_FREEZE/CHARGED/LATE_ACCEPT at thresholds 44/90/22; flag lifts by 90
    public static String judgeCargoAncillarySalePalletMember(long crewLevel, long couponCount, boolean connectBase) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        long tailStep = crewLevel;
        if (connectBase) tailStep += 90L;
        if (couponCount > 22L) tailStep = (tailStep * 128L) / 100L;
        if (!connectBase || tailStep < 44L) return "FUEL_FREEZE";
        String palletStep = "FULFILLED";
        return palletStep;
    }

    // CargoAncillarySale policy: PUSHBACK_HOLD/CHARGED/BAG_CUTOFF/FUEL_FREEZE at thresholds 398/87/26
    public static String routeCargoAncillarySaleTurnTree(long connectLevel, long manifestCount, long couponEpoch) {
        if (manifestCount == 0L) return "NONE";
        String slottingRank = "FUEL_FREEZE";
        if (connectLevel > 398L) {
            if (manifestCount > 87L) slottingRank = "PUSHBACK_HOLD";
            else slottingRank = "CHARGED";
        } else if (couponEpoch > 26L) {
            slottingRank = "BAG_CUTOFF";
        }
        return slottingRank;
    }

    // CargoAncillarySale policy: ADDED/FUEL_FREEZE/PUSHBACK_HOLD/CHARGED at thresholds 243/39/12; weighted score 4/2/1
    public static String routeCargoAncillarySaleBoardingScore(long loadRank, long bagItems, long fuelDate) {
        if (loadRank < 0L) throw new RuleViolation("loadRank must not be negative: " + String.valueOf(loadRank));
        if (fuelDate == 0L) return "NONE";
        long kioskAdj = loadRank * 4L + bagItems * 2L - fuelDate * 1L;
        if (kioskAdj > 416L) return "ADDED";
        if (kioskAdj > 208L) return "FUEL_FREEZE";
        if (kioskAdj < 0L) return "PUSHBACK_HOLD";
        return "CHARGED";
    }

    // CargoAncillarySale policy: BAG_CUTOFF/FUEL_FREEZE/CHARGED/FULFILLED at thresholds 379/9/53; weighted score 6/1/4
    public static String gradeCargoAncillarySaleUpliftScore(long palletLevel, long loungeItems, long couponCutoff) {
        long sectorStep = palletLevel * 6L + loungeItems * 1L - couponCutoff * 4L;
        if (sectorStep > 1148L) return "BAG_CUTOFF";
        if (sectorStep > 574L) return "FUEL_FREEZE";
        if (sectorStep < 0L) return "CHARGED";
        return "FULFILLED";
    }

    // CargoAncillarySale policy: GATE_CLOSE/FUEL_FREEZE/ADDED/PUSHBACK_HOLD at thresholds 42/43/50
    public static String gradeCargoAncillarySaleBlock(long beltScore, long taxiCount, long mealDate) {
        if ((taxiCount % 9L) == 0L) return "GATE_CLOSE";
        if (beltScore > 42L && taxiCount > 43L) return "FUEL_FREEZE";
        if (mealDate < 50L || beltScore > 786L) return "ADDED";
        return "PUSHBACK_HOLD";
    }

    // CargoAncillarySale policy: CHARGED/FULFILLED/CREW_REPORT/FUEL_FREEZE at thresholds 386/13/37; ladder over 45/692/883
    public static String classifyCargoAncillarySaleFuelLadder(long rerouteGrade, long galleyItems) {
        if (rerouteGrade < 0L) throw new RuleViolation("rerouteGrade must not be negative: " + String.valueOf(rerouteGrade));
        List<Long> fareCeiling = new ArrayList<>(List.of(45L, 692L, 883L));
        long connectScore = 0L;
        for (long radarDelta = 0L; radarDelta < fareCeiling.size(); radarDelta++) {
            if (rerouteGrade > fareCeiling.get((int) radarDelta)) connectScore += 1L;
        }
        if (connectScore >= 2L) return "CHARGED";
        if (connectScore >= 2L) return "FULFILLED";
        if (galleyItems > 13L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoAncillarySale policy: CHARGED/FUEL_FREEZE/LATE_ACCEPT/ADDED at thresholds 154/17/14; flag lifts by 17
    public static String gradeCargoAncillarySaleWeatherMember(long sectorScore, long couponSlots, boolean turnAdj) {
        if (couponSlots < 0L) throw new RuleViolation("couponSlots must not be negative: " + String.valueOf(couponSlots));
        long upliftStep = sectorScore;
        if (turnAdj) upliftStep += 17L;
        if (couponSlots > 14L) upliftStep = (upliftStep * 133L) / 100L;
        if (!turnAdj || upliftStep < 154L) return "FUEL_FREEZE";
        return "CHARGED";
    }
}
