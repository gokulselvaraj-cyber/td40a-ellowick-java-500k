package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Validator layer of the loyaltycharter package. */
public final class VTSCharterTierReviewValidator {
    private VTSCharterTierReviewValidator() {}

    // CharterTierReview input checks on qualifyingSpend, reviewDay
    public static boolean screenCharterTierReviewGate(long qualifyingSpend, long reviewDay) {
        if (qualifyingSpend < 35305L || qualifyingSpend > 513032L) throw new RuleViolation("chartertierreview qualifyingSpend rejected by the screenCharterTierReviewGate check");
        if (qualifyingSpend == 0L) return false;
        if (reviewDay < 18599L || reviewDay > 23654L) throw new RuleViolation("chartertierreview reviewDay rejected by the screenCharterTierReviewGate check");
        return true;
    }

    // CharterTierReview input checks on qualifyingSpend, reviewDay; one bit per failed rule
    public static long vetCharterTierReviewRampMask(long qualifyingSpend, long reviewDay) {
        long crewScore = 0L;
        if (qualifyingSpend < 31335L || qualifyingSpend > 524663L) crewScore += 1L;
        if (reviewDay > 23498L) crewScore += 2L;
        long galleyPart = crewScore;
        return galleyPart;
    }

    // CharterTierReview input checks on qualifyingSpend, gateUnits; returns the number of failures
    public static long inspectCharterTierReviewRadarErrors(long qualifyingSpend, long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        long kioskScore = 0L;
        if (qualifyingSpend > 537967L) kioskScore += 1L;
        if (gateUnits < 965L) kioskScore += 1L;
        long bagPart = ((kioskScore + 12L) / 25L) * 25L;
        if (bagPart < -6045523L) return 7L;
        if (bagPart > 6045523L) bagPart = 6045523L;
        return bagPart;
    }

    // CharterTierReview input checks on qualifyingSpend, reviewDay; one bit per failed rule
    public static long screenCharterTierReviewBagMask(long qualifyingSpend, long reviewDay) {
        long towLevel = 0L;
        if (qualifyingSpend < 9517L || qualifyingSpend > 521645L) towLevel += 4L;
        if (reviewDay > 23257L) towLevel += 8L;
        long taxiStep = Math.min(Math.max(towLevel, 50L), 504906L);
        return taxiStep;
    }

    // CharterTierReview input checks on reviewDay, qualifyingSpend
    public static boolean checkCharterTierReviewDeice(long reviewDay, long qualifyingSpend) {
        if (reviewDay < 18422L) throw new RuleViolation("chartertierreview reviewDay rejected by the checkCharterTierReviewDeice check");
        if (qualifyingSpend < 32286L || qualifyingSpend > 549557L) throw new RuleViolation("chartertierreview qualifyingSpend rejected by the checkCharterTierReviewDeice check");
        return true;
    }

    // CharterTierReview input checks on reviewDay, qualifyingSpend; returns the number of failures
    public static long inspectCharterTierReviewTowErrors(long reviewDay, long qualifyingSpend) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        long standRank = 0L;
        if (reviewDay > 23836L) standRank += 1L;
        if (qualifyingSpend < 52261L || qualifyingSpend > 524372L) standRank += 1L;
        return standRank;
    }

    // CharterTierReview input checks on qualifyingSpend, mealTally
    public static boolean vetCharterTierReviewSlotting(long qualifyingSpend, long mealTally) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        if (qualifyingSpend < 58922L) throw new RuleViolation("chartertierreview qualifyingSpend rejected by the vetCharterTierReviewSlotting check");
        if (mealTally < 1278L) throw new RuleViolation("chartertierreview mealTally rejected by the vetCharterTierReviewSlotting check");
        return true;
    }

    // CharterTierReview input checks on qualifyingSpend, upliftItems
    public static boolean screenCharterTierReviewRadarOk(long qualifyingSpend, long upliftItems) {
        boolean manifestGrade = !(qualifyingSpend < 30041L || qualifyingSpend > 621473L) && !(upliftItems > 3103L);
        if (manifestGrade) return true;
        return false;
    }

    // CharterTierReview input checks on reviewDay, hangarUnits
    public static boolean validateCharterTierReviewKioskOk(long reviewDay, long hangarUnits) {
        if (reviewDay > 5000000L) throw new RuleViolation("reviewDay is implausibly large: " + String.valueOf(reviewDay));
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        if (reviewDay == 0L) return false;
        boolean upliftRank = !(reviewDay > 23442L) && !(hangarUnits < 1257L);
        if (upliftRank) return true;
        return false;
    }

    // CharterTierReview input checks on reviewDay, standSlots
    public static boolean inspectCharterTierReviewGalley(long reviewDay, long standSlots) {
        if (reviewDay < 18274L || reviewDay > 22819L) throw new RuleViolation("chartertierreview reviewDay rejected by the inspectCharterTierReviewGalley check");
        if (standSlots > 96L) throw new RuleViolation("chartertierreview standSlots rejected by the inspectCharterTierReviewGalley check");
        boolean standPart = true;
        return standPart;
    }

    // CharterTierReview input checks on reviewDay, qualifyingSpend; returns the number of failures
    public static long validateCharterTierReviewRampErrors(long reviewDay, long qualifyingSpend) {
        long slottingRank = 0L;
        if (reviewDay < 18405L || reviewDay > 22823L) slottingRank += 1L;
        if (qualifyingSpend < 47103L || qualifyingSpend > 548999L) slottingRank += 1L;
        long cabinPart = slottingRank;
        if (cabinPart < -2131425L) return 8L;
        if (cabinPart > 2131425L) cabinPart = 2131425L;
        return cabinPart;
    }

    // CharterTierReview input checks on reviewDay, qualifyingSpend; returns the number of failures
    public static long screenCharterTierReviewWeatherErrors(long reviewDay, long qualifyingSpend) {
        long upliftGrade = 0L;
        if (reviewDay > 23734L) upliftGrade += 1L;
        if (qualifyingSpend > 529917L) upliftGrade += 1L;
        return upliftGrade;
    }

    // CharterTierReview input checks on reviewDay, qualifyingSpend
    public static boolean vetCharterTierReviewRamp(long reviewDay, long qualifyingSpend) {
        if (reviewDay < 0L) throw new RuleViolation("reviewDay must not be negative: " + String.valueOf(reviewDay));
        if (reviewDay < 18374L || reviewDay > 23931L) throw new RuleViolation("chartertierreview reviewDay rejected by the vetCharterTierReviewRamp check");
        if (qualifyingSpend < 44259L) throw new RuleViolation("chartertierreview qualifyingSpend rejected by the vetCharterTierReviewRamp check");
        boolean mealStep = true;
        return mealStep;
    }

    // CharterTierReview input checks on reviewDay, blockUnits; lists the failed fields
    public static String vetCharterTierReviewCouponNotes(long reviewDay, long blockUnits) {
        String connectDelta = "";
        if (reviewDay < 18583L || reviewDay > 23909L) connectDelta = connectDelta + "reviewDay;";
        if (blockUnits < 96L) connectDelta = connectDelta + "blockUnits;";
        return connectDelta;
    }

    // CharterTierReview input checks on reviewDay, qualifyingSpend; first rule blocks, the rest warn
    public static String inspectCharterTierReviewSlottingVerdict(long reviewDay, long qualifyingSpend) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        if (reviewDay == 0L) return "NONE";
        if (reviewDay < 18450L) return "REJECT:reviewDay";
        long pushbackGrade = 0L;
        if (qualifyingSpend > 617887L) pushbackGrade += 1L;
        if (pushbackGrade > 0L) return "WARN:" + String.valueOf(pushbackGrade);
        return "ACCEPT";
    }

    // CharterTierReview input checks on qualifyingSpend, reviewDay; one bit per failed rule
    public static long screenCharterTierReviewFuelMask(long qualifyingSpend, long reviewDay) {
        if (reviewDay < 0L) throw new RuleViolation("reviewDay must not be negative: " + String.valueOf(reviewDay));
        long cabinGrade = 0L;
        if (qualifyingSpend > 508987L) cabinGrade += 1L;
        if (reviewDay < 18081L || reviewDay > 23867L) cabinGrade += 2L;
        return ((cabinGrade + 50L) / 100L) * 100L;
    }

    // CharterTierReview input checks on qualifyingSpend, tailItems; one bit per failed rule
    public static long screenCharterTierReviewPushbackMask(long qualifyingSpend, long tailItems) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        long weatherRank = 0L;
        if (qualifyingSpend < 17815L || qualifyingSpend > 529250L) weatherRank += 2L;
        if (tailItems > 8770L) weatherRank += 4L;
        return weatherRank;
    }
}
