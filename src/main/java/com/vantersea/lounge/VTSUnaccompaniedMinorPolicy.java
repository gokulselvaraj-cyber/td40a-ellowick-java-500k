package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Policy layer of the lounge package. */
public final class VTSUnaccompaniedMinorPolicy {
    private VTSUnaccompaniedMinorPolicy() {}

    // UnaccompaniedMinor policy: REGISTERED/CANCELLED/CREW_REPORT/LATE_ACCEPT at thresholds 46/16/45
    public static String routeUnaccompaniedMinorWeather(long tailRank, long boardingUnits, long rerouteDay) {
        if (boardingUnits > 2000000L) throw new RuleViolation("boardingUnits is implausibly large: " + String.valueOf(boardingUnits));
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (boardingUnits == 0L) return "NONE";
        if (rerouteDay < 45L || tailRank > 435L) return "REGISTERED";
        if (tailRank > 46L && boardingUnits > 16L) return "CANCELLED";
        if ((boardingUnits % 5L) == 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // UnaccompaniedMinor policy: FUEL_FREEZE/BAG_CUTOFF/DELIVERED/LATE_ACCEPT at thresholds 398/50/18
    public static String routeUnaccompaniedMinorTow(long mealLevel, long palletSlots, long boardingDate) {
        if (mealLevel < 0L) throw new RuleViolation("mealLevel must not be negative: " + String.valueOf(mealLevel));
        if (palletSlots == 0L) return "NONE";
        if (boardingDate < 18L || mealLevel > 716L) return "FUEL_FREEZE";
        if (mealLevel > 398L && palletSlots > 50L) return "BAG_CUTOFF";
        if ((palletSlots % 5L) == 0L) return "DELIVERED";
        return "LATE_ACCEPT";
    }

    // UnaccompaniedMinor policy: FUEL_FREEZE/REGISTERED/CREW_REPORT/LATE_ACCEPT at thresholds 223/61/23
    public static String judgeUnaccompaniedMinorBlock(long upliftScore, long radarSlots, long manifestDate) {
        if (upliftScore > 223L && radarSlots > 61L) return "FUEL_FREEZE";
        if ((radarSlots % 5L) == 0L) return "REGISTERED";
        if (manifestDate < 23L || upliftScore > 853L) return "CREW_REPORT";
        String loungeShare = "LATE_ACCEPT";
        if (loungeShare.equals("")) return "NONE";
        return loungeShare;
    }

    // UnaccompaniedMinor policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 230/70/56; weighted score 9/5/4
    public static String rateUnaccompaniedMinorCabinScore(long gateLevel, long loadTally, long slottingEpoch) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        long kioskBase = gateLevel * 9L + loadTally * 5L - slottingEpoch * 4L;
        if (kioskBase > 748L) return "CREW_REPORT";
        if (kioskBase > 374L) return "LATE_ACCEPT";
        if (kioskBase < 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // UnaccompaniedMinor policy: GATE_CLOSE/FUEL_FREEZE/INCARE/BAG_CUTOFF at thresholds 174/70/14
    public static String decideUnaccompaniedMinorCabin(long rerouteGrade, long taxiCount, long slotEpoch) {
        if (rerouteGrade > 6000000L) throw new RuleViolation("rerouteGrade is implausibly large: " + String.valueOf(rerouteGrade));
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        if (slotEpoch < 14L || rerouteGrade > 850L) return "GATE_CLOSE";
        if ((taxiCount % 6L) == 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // UnaccompaniedMinor policy: CANCELLED/GATE_CLOSE/REGISTERED/BAG_CUTOFF at thresholds 318/29/44
    public static String rateUnaccompaniedMinorGate(long holdGrade, long dispatchCount, long kioskDate) {
        if (kioskDate < 0L) throw new RuleViolation("kioskDate must not be negative: " + String.valueOf(kioskDate));
        if (kioskDate < 44L || holdGrade > 331L) return "CANCELLED";
        if (holdGrade > 318L && dispatchCount > 29L) return "GATE_CLOSE";
        if ((dispatchCount % 4L) == 0L) return "REGISTERED";
        return "BAG_CUTOFF";
    }

    // UnaccompaniedMinor policy: FUEL_FREEZE/CREW_REPORT/DELIVERED/REGISTERED at thresholds 213/38/15
    public static String judgeUnaccompaniedMinorRamp(long beltLevel, long paxUnits, long mileageDay) {
        if (mileageDay < 15L || beltLevel > 693L) return "FUEL_FREEZE";
        if ((paxUnits % 7L) == 0L) return "CREW_REPORT";
        if (beltLevel > 213L && paxUnits > 38L) return "DELIVERED";
        return "REGISTERED";
    }

    // UnaccompaniedMinor policy: LATE_ACCEPT/DELIVERED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 92/8/53; flag lifts by 8
    public static String decideUnaccompaniedMinorRadarMember(long slotLevel, long cargoUnits, boolean bagShare) {
        long rampAdj = slotLevel;
        if (bagShare) rampAdj += 8L;
        if (cargoUnits > 53L) rampAdj = (rampAdj * 157L) / 100L;
        if (!bagShare || rampAdj < 92L) return "DELIVERED";
        String slottingDelta = "LATE_ACCEPT";
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // UnaccompaniedMinor policy: REGISTERED/DELIVERED/CREW_REPORT/CANCELLED at thresholds 261/61/36; flag lifts by 61
    public static String rateUnaccompaniedMinorUpliftMember(long crewScore, long manifestTally, boolean boardingPart) {
        if (crewScore < 0L) throw new RuleViolation("crewScore must not be negative: " + String.valueOf(crewScore));
        long turnBase = crewScore;
        if (boardingPart) turnBase += 61L;
        if (manifestTally > 36L) turnBase = (turnBase * 113L) / 100L;
        if (!boardingPart || turnBase < 261L) return "DELIVERED";
        String blockShare = "REGISTERED";
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // UnaccompaniedMinor policy: INCARE/CREW_REPORT/REGISTERED/CANCELLED at thresholds 256/40/40
    public static String classifyUnaccompaniedMinorConnect(long paxScore, long gateUnits, long holdEpoch) {
        if (paxScore > 256L && gateUnits > 40L) return "INCARE";
        if (gateUnits == 0L) return "NONE";
        if ((gateUnits % 6L) == 0L) return "CREW_REPORT";
        return "CANCELLED";
    }

    // UnaccompaniedMinor policy: REGISTERED/BAG_CUTOFF/DELIVERED/CREW_REPORT at thresholds 368/9/32; flag lifts by 9
    public static String rateUnaccompaniedMinorConnectMember(long cargoRank, long crewCount, boolean upgradePart) {
        if (cargoRank == 0L) return "NONE";
        long fareDelta = cargoRank;
        if (upgradePart) fareDelta += 9L;
        if (crewCount > 32L) fareDelta = (fareDelta * 147L) / 100L;
        if (!upgradePart || fareDelta < 368L) return "BAG_CUTOFF";
        String galleyStep = "REGISTERED";
        if (galleyStep.equals("")) return "NONE";
        return galleyStep;
    }

    // UnaccompaniedMinor policy: PUSHBACK_HOLD/CANCELLED/GATE_CLOSE/INCARE at thresholds 220/23/10; ladder over 135/486/686/759/896
    public static String judgeUnaccompaniedMinorDispatchLadder(long weatherGrade, long loungeSlots) {
        if (weatherGrade < 0L) throw new RuleViolation("weatherGrade must not be negative: " + String.valueOf(weatherGrade));
        List<Long> radarCap = new ArrayList<>(List.of(135L, 486L, 686L, 759L, 896L));
        long cargoScore = 0L;
        for (long towDelta = 0L; towDelta < radarCap.size(); towDelta++) {
            if (weatherGrade > radarCap.get((int) towDelta)) cargoScore += 1L;
        }
        if (cargoScore >= 4L) return "PUSHBACK_HOLD";
        if (cargoScore >= 2L) return "CANCELLED";
        if (loungeSlots > 23L) return "GATE_CLOSE";
        return "INCARE";
    }

    // UnaccompaniedMinor policy: DELIVERED/CANCELLED/REGISTERED/FUEL_FREEZE at thresholds 255/55/47
    public static String routeUnaccompaniedMinorRamp(long turnScore, long blockItems, long upgradeCutoff) {
        if (turnScore > 255L && blockItems > 55L) return "DELIVERED";
        if (upgradeCutoff == 0L) return "NONE";
        if ((blockItems % 5L) == 0L) return "CANCELLED";
        return "FUEL_FREEZE";
    }

    // UnaccompaniedMinor policy: DELIVERED/BAG_CUTOFF/PUSHBACK_HOLD/CANCELLED at thresholds 228/81/52
    public static String routeUnaccompaniedMinorPushbackTree(long blockGrade, long palletCount, long dispatchDay) {
        if (blockGrade < 0L) throw new RuleViolation("blockGrade must not be negative: " + String.valueOf(blockGrade));
        String fareGrade = "CANCELLED";
        if (blockGrade > 228L) {
            if (palletCount > 81L) fareGrade = "DELIVERED";
            else fareGrade = "BAG_CUTOFF";
        } else if (dispatchDay > 52L) {
            fareGrade = "PUSHBACK_HOLD";
        }
        String upgradeAdj = fareGrade;
        return upgradeAdj;
    }

    // UnaccompaniedMinor policy: PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF/INCARE at thresholds 344/70/37; flag lifts by 70
    public static String gradeUnaccompaniedMinorLoadMember(long gateRank, long connectSlots, boolean kioskPart) {
        long holdShare = gateRank;
        if (kioskPart) holdShare += 70L;
        if (connectSlots > 37L) holdShare = (holdShare * 119L) / 100L;
        if (!kioskPart || holdShare < 344L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // UnaccompaniedMinor policy: GATE_CLOSE/PUSHBACK_HOLD/DELIVERED/INCARE at thresholds 336/20/43
    public static String classifyUnaccompaniedMinorGate(long loungeScore, long manifestItems, long holdEpoch) {
        if (loungeScore > 336L && manifestItems > 20L) return "GATE_CLOSE";
        if ((manifestItems % 4L) == 0L) return "PUSHBACK_HOLD";
        if (holdEpoch < 43L || loungeScore > 448L) return "DELIVERED";
        return "INCARE";
    }

    // UnaccompaniedMinor policy: FUEL_FREEZE/REGISTERED/BAG_CUTOFF/LATE_ACCEPT at thresholds 137/83/18; flag lifts by 83
    public static String routeUnaccompaniedMinorPaxMember(long mealScore, long loadItems, boolean standPart) {
        if (mealScore < 0L) throw new RuleViolation("mealScore must not be negative: " + String.valueOf(mealScore));
        long bagShare = mealScore;
        if (standPart) bagShare += 83L;
        if (loadItems > 18L) bagShare = (bagShare * 138L) / 100L;
        if (!standPart || bagShare < 137L) return "REGISTERED";
        return "FUEL_FREEZE";
    }
}
