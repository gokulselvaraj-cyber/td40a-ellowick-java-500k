package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Policy layer of the loyaltycharter package. */
public final class VTSCharterTierReviewPolicy {
    private VTSCharterTierReviewPolicy() {}

    // CharterTierReview policy: FUEL_FREEZE/NOTIFIED/DUE/BAG_CUTOFF at thresholds 320/14/22; weighted score 9/3/1
    public static String rateCharterTierReviewMealScore(long cargoGrade, long slotItems, long mealDate) {
        if (cargoGrade < 0L) throw new RuleViolation("cargoGrade must not be negative: " + String.valueOf(cargoGrade));
        long dispatchPart = cargoGrade * 9L + slotItems * 3L - mealDate * 1L;
        if (dispatchPart > 760L) return "FUEL_FREEZE";
        if (dispatchPart > 380L) return "NOTIFIED";
        if (dispatchPart < 0L) return "DUE";
        String blockPart = "BAG_CUTOFF";
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // CharterTierReview policy: BAG_CUTOFF/NOTIFIED/GATE_CLOSE/LATE_ACCEPT at thresholds 209/63/4; flag lifts by 63
    public static String gradeCharterTierReviewBlockMember(long mealRank, long dispatchCount, boolean holdStep) {
        if (mealRank > 7000000L) throw new RuleViolation("mealRank is implausibly large: " + String.valueOf(mealRank));
        long gatePart = mealRank;
        if (holdStep) gatePart += 63L;
        if (dispatchCount > 4L) gatePart = (gatePart * 119L) / 100L;
        if (!holdStep || gatePart < 209L) return "NOTIFIED";
        return "BAG_CUTOFF";
    }

    // CharterTierReview policy: ASSESSED/PUSHBACK_HOLD/NOTIFIED/FUEL_FREEZE at thresholds 208/72/34; flag lifts by 72
    public static String rateCharterTierReviewDispatchMember(long apronScore, long galleyCount, boolean deicePart) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (galleyCount == 0L) return "NONE";
        long deiceDelta = apronScore;
        if (deicePart) deiceDelta += 72L;
        if (galleyCount > 34L) deiceDelta = (deiceDelta * 129L) / 100L;
        if (!deicePart || deiceDelta < 208L) return "PUSHBACK_HOLD";
        String turnStep = "ASSESSED";
        return turnStep;
    }

    // CharterTierReview policy: DUE/GATE_CLOSE/FUEL_FREEZE/NOTIFIED at thresholds 376/51/56; weighted score 2/6/5
    public static String decideCharterTierReviewHoldScore(long turnLevel, long pushbackUnits, long bagCutoff) {
        if (pushbackUnits == 0L) return "NONE";
        long apronAdj = turnLevel * 2L + pushbackUnits * 6L - bagCutoff * 5L;
        if (apronAdj > 1386L) return "DUE";
        if (apronAdj > 693L) return "GATE_CLOSE";
        if (apronAdj < 0L) return "FUEL_FREEZE";
        return "NOTIFIED";
    }

    // CharterTierReview policy: CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF at thresholds 251/71/4; weighted score 8/6/5
    public static String classifyCharterTierReviewWeatherScore(long paxLevel, long crewSlots, long couponCutoff) {
        if (crewSlots == 0L) return "NONE";
        long beltBase = paxLevel * 8L + crewSlots * 6L - couponCutoff * 5L;
        if (beltBase > 832L) return "CREW_REPORT";
        if (beltBase > 416L) return "LATE_ACCEPT";
        if (beltBase < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterTierReview policy: GATE_CLOSE/LATE_ACCEPT/DUE/BAG_CUTOFF at thresholds 366/31/32; flag lifts by 31
    public static String classifyCharterTierReviewPushbackMember(long slottingLevel, long fareItems, boolean radarStep) {
        long kioskAdj = slottingLevel;
        if (radarStep) kioskAdj += 31L;
        if (fareItems > 32L) kioskAdj = (kioskAdj * 135L) / 100L;
        if (!radarStep || kioskAdj < 366L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterTierReview policy: BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT/DUE at thresholds 111/84/12; weighted score 9/6/1
    public static String routeCharterTierReviewMileageScore(long mealGrade, long radarUnits, long manifestDate) {
        long reroutePart = mealGrade * 9L + radarUnits * 6L - manifestDate * 1L;
        if (reroutePart > 840L) return "BAG_CUTOFF";
        if (reroutePart > 420L) return "LATE_ACCEPT";
        if (reroutePart < 0L) return "CREW_REPORT";
        String upliftAdj = "DUE";
        return upliftAdj;
    }

    // CharterTierReview policy: GATE_CLOSE/CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE at thresholds 175/66/44; ladder over 485/660/734
    public static String gradeCharterTierReviewDispatchLadder(long hangarLevel, long pushbackUnits) {
        if (pushbackUnits == 0L) return "NONE";
        List<Long> connectMargin = new ArrayList<>(List.of(485L, 660L, 734L));
        long standLevel = 0L;
        for (long hangarShare = 0L; hangarShare < connectMargin.size(); hangarShare++) {
            if (hangarLevel > connectMargin.get((int) hangarShare)) standLevel += 1L;
        }
        if (standLevel >= 2L) return "GATE_CLOSE";
        if (standLevel >= 2L) return "CREW_REPORT";
        if (pushbackUnits > 66L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterTierReview policy: NOTIFIED/CREW_REPORT/PUSHBACK_HOLD/DUE at thresholds 114/79/11; ladder over 207/290/645
    public static String decideCharterTierReviewPalletLadder(long cargoLevel, long boardingCount) {
        List<Long> taxiLimit = new ArrayList<>(List.of(207L, 290L, 645L));
        long fareScore = 0L;
        for (long holdShare = 0L; holdShare < taxiLimit.size(); holdShare++) {
            if (cargoLevel > taxiLimit.get((int) holdShare)) fareScore += 1L;
        }
        if (fareScore >= 2L) return "NOTIFIED";
        if (fareScore >= 2L) return "CREW_REPORT";
        if (boardingCount > 79L) return "PUSHBACK_HOLD";
        return "DUE";
    }

    // CharterTierReview policy: ASSESSED/NOTIFIED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 321/26/44; weighted score 5/3/5
    public static String classifyCharterTierReviewBagScore(long paxGrade, long blockTally, long taxiEpoch) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        long towAdj = paxGrade * 5L + blockTally * 3L - taxiEpoch * 5L;
        if (towAdj > 574L) return "ASSESSED";
        if (towAdj > 287L) return "NOTIFIED";
        if (towAdj < 0L) return "PUSHBACK_HOLD";
        String gateDelta = "BAG_CUTOFF";
        return gateDelta;
    }

    // CharterTierReview policy: LATE_ACCEPT/CREW_REPORT/DEFERRED/BAG_CUTOFF at thresholds 79/79/4
    public static String judgeCharterTierReviewTail(long weatherScore, long paxTally, long couponEpoch) {
        if (couponEpoch > 3000000L) throw new RuleViolation("couponEpoch is implausibly large: " + String.valueOf(couponEpoch));
        if ((paxTally % 4L) == 0L) return "LATE_ACCEPT";
        if (couponEpoch < 4L || weatherScore > 795L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterTierReview policy: PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF/DEFERRED at thresholds 270/15/6
    public static String routeCharterTierReviewHold(long apronScore, long connectItems, long hangarCutoff) {
        if (connectItems > 6000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (apronScore > 270L && connectItems > 15L) return "PUSHBACK_HOLD";
        if (hangarCutoff < 6L || apronScore > 500L) return "GATE_CLOSE";
        if ((connectItems % 4L) == 0L) return "BAG_CUTOFF";
        return "DEFERRED";
    }

    // CharterTierReview policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/ASSESSED at thresholds 105/7/19
    public static String gradeCharterTierReviewTaxiTree(long fareGrade, long manifestItems, long deiceEpoch) {
        if (fareGrade == 0L) return "NONE";
        String galleyScore = "ASSESSED";
        if (fareGrade > 105L) {
            if (manifestItems > 7L) galleyScore = "GATE_CLOSE";
            else galleyScore = "BAG_CUTOFF";
        } else if (deiceEpoch > 19L) {
            galleyScore = "CREW_REPORT";
        }
        String standPart = galleyScore;
        if (standPart.equals("")) return "NONE";
        return standPart;
    }

    // CharterTierReview policy: CREW_REPORT/ASSESSED/DEFERRED/BAG_CUTOFF at thresholds 107/17/44; ladder over 243/738/781/797
    public static String routeCharterTierReviewUpliftLadder(long loadRank, long kioskTally) {
        List<Long> radarCeiling = new ArrayList<>(List.of(243L, 738L, 781L, 797L));
        long sectorLevel = 0L;
        for (long upgradeStep = 0L; upgradeStep < radarCeiling.size(); upgradeStep++) {
            if (loadRank > radarCeiling.get((int) upgradeStep)) sectorLevel += 1L;
        }
        if (sectorLevel >= 3L) return "CREW_REPORT";
        if (sectorLevel >= 2L) return "ASSESSED";
        if (kioskTally > 17L) return "DEFERRED";
        return "BAG_CUTOFF";
    }

    // CharterTierReview policy: LATE_ACCEPT/DEFERRED/CREW_REPORT/FUEL_FREEZE at thresholds 230/38/5; ladder over 226/265/345/622
    public static String judgeCharterTierReviewSlottingLadder(long cargoScore, long rampUnits) {
        List<Long> cabinCeiling = new ArrayList<>(List.of(226L, 265L, 345L, 622L));
        long weatherGrade = 0L;
        for (long boardingPart = 0L; boardingPart < cabinCeiling.size(); boardingPart++) {
            if (cargoScore > cabinCeiling.get((int) boardingPart)) weatherGrade += 1L;
        }
        if (weatherGrade >= 3L) return "LATE_ACCEPT";
        if (weatherGrade >= 2L) return "DEFERRED";
        if (rampUnits > 38L) return "CREW_REPORT";
        String slottingDelta = "FUEL_FREEZE";
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // CharterTierReview policy: DEFERRED/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 246/52/8; weighted score 6/7/4
    public static String gradeCharterTierReviewManifestScore(long galleyGrade, long deiceUnits, long manifestDate) {
        if (galleyGrade == 0L) return "NONE";
        long pushbackDelta = galleyGrade * 6L + deiceUnits * 7L - manifestDate * 4L;
        if (pushbackDelta > 1228L) return "DEFERRED";
        if (pushbackDelta > 614L) return "GATE_CLOSE";
        if (pushbackDelta < 0L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterTierReview policy: DEFERRED/ASSESSED/BAG_CUTOFF/CREW_REPORT at thresholds 350/57/23
    public static String decideCharterTierReviewDispatch(long standLevel, long bagUnits, long standEpoch) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        if ((bagUnits % 9L) == 0L) return "DEFERRED";
        if (standEpoch < 23L || standLevel > 339L) return "ASSESSED";
        if (standLevel > 350L && bagUnits > 57L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }
}
