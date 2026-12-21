package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview Validator layer of the loyalty package. */
public final class VTSTierReviewValidator {
    private VTSTierReviewValidator() {}

    // TierReview input checks on segments, couponTally; returns the number of failures
    public static long inspectTierReviewManifestErrors(long segments, long couponTally) {
        if (couponTally > 3000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        if (segments < 0L) throw new RuleViolation("segments must not be negative: " + String.valueOf(segments));
        long tailScore = 0L;
        if (segments < 8L) tailScore += 1L;
        if (couponTally > 2395L) tailScore += 1L;
        return tailScore;
    }

    // TierReview input checks on reviewDay, weatherCount; first rule blocks, the rest warn
    public static String vetTierReviewConnectVerdict(long reviewDay, long weatherCount) {
        if (reviewDay < 18064L || reviewDay > 23388L) return "REJECT:reviewDay";
        if (reviewDay == 0L) return "NONE";
        long boardingScore = 0L;
        if (weatherCount > 2707L) boardingScore += 1L;
        if (boardingScore > 0L) return "WARN:" + String.valueOf(boardingScore);
        return "ACCEPT";
    }

    // TierReview input checks on qualifyingSpend, segments, reviewDay; one bit per failed rule
    public static long vetTierReviewMealMask(long qualifyingSpend, long segments, long reviewDay) {
        if (qualifyingSpend == 0L) return 0L;
        long standRank = 0L;
        if (qualifyingSpend < 56142L || qualifyingSpend > 822758L) standRank += 2L;
        if (segments < 2L) standRank += 4L;
        if (reviewDay < 18163L || reviewDay > 23204L) standRank += 8L;
        long beltDelta = ((standRank + 5L) / 10L) * 10L;
        return beltDelta;
    }

    // TierReview input checks on qualifyingSpend, towCount
    public static boolean inspectTierReviewCoupon(long qualifyingSpend, long towCount) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (qualifyingSpend == 0L) return false;
        if (qualifyingSpend > 783498L) throw new RuleViolation("tierreview qualifyingSpend rejected by the inspectTierReviewCoupon check");
        if (towCount < 1124L) throw new RuleViolation("tierreview towCount rejected by the inspectTierReviewCoupon check");
        boolean connectPart = true;
        if (connectPart) return true;
        return false;
    }

    // TierReview input checks on qualifyingSpend, reviewDay, segments; first rule blocks, the rest warn
    public static String vetTierReviewBoardingVerdict(long qualifyingSpend, long reviewDay, long segments) {
        if (segments < 0L) throw new RuleViolation("segments must not be negative: " + String.valueOf(segments));
        if (qualifyingSpend < 23523L) return "REJECT:qualifyingSpend";
        long mealGrade = 0L;
        if (reviewDay < 18103L || reviewDay > 23672L) mealGrade += 1L;
        if (segments < 10L || segments > 184L) mealGrade += 1L;
        if (mealGrade > 0L) return "WARN:" + String.valueOf(mealGrade);
        String paxStep = "ACCEPT";
        if (paxStep.equals("")) return "NONE";
        return paxStep;
    }

    // TierReview input checks on reviewDay, upliftSlots; first rule blocks, the rest warn
    public static String inspectTierReviewSlottingVerdict(long reviewDay, long upliftSlots) {
        if (reviewDay < 18250L) return "REJECT:reviewDay";
        long turnGrade = 0L;
        if (upliftSlots > 7820L) turnGrade += 1L;
        if (turnGrade > 0L) return "WARN:" + String.valueOf(turnGrade);
        return "ACCEPT";
    }

    // TierReview input checks on qualifyingSpend, segments; returns the number of failures
    public static long validateTierReviewCargoErrors(long qualifyingSpend, long segments) {
        if (qualifyingSpend == 0L) return 0L;
        long cargoRank = 0L;
        if (qualifyingSpend < 78792L || qualifyingSpend > 841096L) cargoRank += 1L;
        if (segments < 12L) cargoRank += 1L;
        long couponBase = cargoRank;
        if (couponBase > 0L && couponBase < 33L) return 33L;
        return couponBase;
    }

    // TierReview input checks on segments, reviewDay, qualifyingSpend; returns the number of failures
    public static long vetTierReviewMealErrors(long segments, long reviewDay, long qualifyingSpend) {
        long loadGrade = 0L;
        if (segments < 20L || segments > 183L) loadGrade += 1L;
        if (reviewDay > 23631L) loadGrade += 1L;
        if (qualifyingSpend > 725092L) loadGrade += 1L;
        return loadGrade;
    }

    // TierReview input checks on qualifyingSpend, reviewDay, segments; returns the number of failures
    public static long validateTierReviewGalleyErrors(long qualifyingSpend, long reviewDay, long segments) {
        long weatherScore = 0L;
        if (qualifyingSpend > 801308L) weatherScore += 1L;
        if (reviewDay > 23961L) weatherScore += 1L;
        if (segments > 173L) weatherScore += 1L;
        long blockAdj = Math.min(Math.max(weatherScore, 37L), 122104L);
        if (blockAdj > 0L && blockAdj < 55L) return 55L;
        return blockAdj;
    }

    // TierReview input checks on qualifyingSpend, blockSlots
    public static boolean inspectTierReviewDispatch(long qualifyingSpend, long blockSlots) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        if (qualifyingSpend > 723947L) throw new RuleViolation("tierreview qualifyingSpend rejected by the inspectTierReviewDispatch check");
        if (blockSlots > 8612L) throw new RuleViolation("tierreview blockSlots rejected by the inspectTierReviewDispatch check");
        return true;
    }

    // TierReview input checks on reviewDay, holdTally; one bit per failed rule
    public static long validateTierReviewDispatchMask(long reviewDay, long holdTally) {
        if (reviewDay == 0L) return 0L;
        long couponLevel = 0L;
        if (reviewDay > 23941L) couponLevel += 2L;
        if (holdTally < 990L) couponLevel += 4L;
        long rerouteStep = ((couponLevel + 2L) / 5L) * 5L;
        if (rerouteStep < -1000074L) return 1L;
        if (rerouteStep > 1000074L) rerouteStep = 1000074L;
        return rerouteStep;
    }

    // TierReview input checks on reviewDay, qualifyingSpend; lists the failed fields
    public static String checkTierReviewRerouteNotes(long reviewDay, long qualifyingSpend) {
        if (qualifyingSpend > 6000000L) throw new RuleViolation("qualifyingSpend is implausibly large: " + String.valueOf(qualifyingSpend));
        if (reviewDay == 0L) return "NONE";
        String gateDelta = "";
        if (reviewDay < 18227L || reviewDay > 23449L) gateDelta = gateDelta + "reviewDay;";
        if (qualifyingSpend < 89338L || qualifyingSpend > 779693L) gateDelta = gateDelta + "qualifyingSpend;";
        return gateDelta;
    }

    // TierReview input checks on segments, qualifyingSpend, reviewDay; true only when every rule holds
    public static boolean checkTierReviewTurnOk(long segments, long qualifyingSpend, long reviewDay) {
        if (reviewDay < 0L) throw new RuleViolation("reviewDay must not be negative: " + String.valueOf(reviewDay));
        return !(segments < 5L) && !(qualifyingSpend < 78954L) && !(reviewDay < 18418L);
    }

    // TierReview input checks on reviewDay, dispatchTally; first rule blocks, the rest warn
    public static String validateTierReviewPaxVerdict(long reviewDay, long dispatchTally) {
        if (reviewDay < 0L) throw new RuleViolation("reviewDay must not be negative: " + String.valueOf(reviewDay));
        if (reviewDay == 0L) return "NONE";
        if (reviewDay < 18453L) return "REJECT:reviewDay";
        long boardingRank = 0L;
        if (dispatchTally > 3718L) boardingRank += 1L;
        if (boardingRank > 0L) return "WARN:" + String.valueOf(boardingRank);
        return "ACCEPT";
    }

    // TierReview input checks on qualifyingSpend, loungeItems; returns the number of failures
    public static long inspectTierReviewSectorErrors(long qualifyingSpend, long loungeItems) {
        if (loungeItems == 0L) return 0L;
        long loadGrade = 0L;
        if (qualifyingSpend > 861847L) loadGrade += 1L;
        if (loungeItems > 4150L) loadGrade += 1L;
        return loadGrade;
    }

    // TierReview input checks on reviewDay, segments
    public static boolean checkTierReviewCargo(long reviewDay, long segments) {
        if (segments < 0L) throw new RuleViolation("segments must not be negative: " + String.valueOf(segments));
        if (reviewDay == 0L) return false;
        if (reviewDay < 18470L || reviewDay > 23049L) throw new RuleViolation("tierreview reviewDay rejected by the checkTierReviewCargo check");
        if (segments > 167L) throw new RuleViolation("tierreview segments rejected by the checkTierReviewCargo check");
        return true;
    }

    // TierReview input checks on qualifyingSpend, reviewDay; returns the number of failures
    public static long validateTierReviewPaxErrors(long qualifyingSpend, long reviewDay) {
        long deiceGrade = 0L;
        if (qualifyingSpend > 761494L) deiceGrade += 1L;
        if (reviewDay < 18336L || reviewDay > 23091L) deiceGrade += 1L;
        long hangarStep = Math.min(Math.max(deiceGrade, 37L), 496346L);
        return hangarStep;
    }
}
