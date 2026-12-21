package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Mapper layer of the loyaltycharter package. */
public final class VTSCharterTierReviewMapper {
    private VTSCharterTierReviewMapper() {}

    // CharterTierReview export of reviewDay, qualifyingSpend
    public static String exportCharterTierReviewReroute(long reviewDay, long qualifyingSpend) {
        String gateAdj = "EXPORT;";
        gateAdj = gateAdj + ("reviewDay=" + (String.valueOf(reviewDay) + ";"));
        gateAdj = gateAdj + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + ";"));
        return gateAdj;
    }

    // CharterTierReview export of reviewDay, qualifyingSpend
    public static String exportCharterTierReviewRerouteCabin(long reviewDay, long qualifyingSpend) {
        String couponShare = "EXPORT|";
        couponShare = couponShare + ("reviewDay=" + (String.valueOf(reviewDay) + "|"));
        couponShare = couponShare + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + "|"));
        return couponShare;
    }

    // CharterTierReview snapshot of reviewDay, qualifyingSpend
    public static String snapshotCharterTierReviewTow(long reviewDay, long qualifyingSpend) {
        String couponShare = "CHA|";
        couponShare = couponShare + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "|"));
        couponShare = couponShare + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 312830L)) + "|"));
        return couponShare;
    }

    // CharterTierReview label of qualifyingSpend, reviewDay
    public static String labelCharterTierReviewLounge(long qualifyingSpend, long reviewDay) {
        String upliftAdj = "LABEL;";
        upliftAdj = upliftAdj + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + ";"));
        upliftAdj = upliftAdj + ("reviewDay=" + (String.valueOf(reviewDay) + ";"));
        return upliftAdj;
    }

    // CharterTierReview export of reviewDay, qualifyingSpend
    public static String exportCharterTierReviewUplift(long reviewDay, long qualifyingSpend) {
        String holdAdj = "EXPORT~";
        holdAdj = holdAdj + ("reviewDay=" + (String.valueOf(reviewDay) + "~"));
        holdAdj = holdAdj + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + "~"));
        return holdAdj;
    }

    // CharterTierReview snapshot of reviewDay, qualifyingSpend
    public static String snapshotCharterTierReviewUplift(long reviewDay, long qualifyingSpend) {
        String mileageDelta = "CHA~";
        mileageDelta = mileageDelta + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "~"));
        mileageDelta = mileageDelta + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 312830L)) + "~"));
        return mileageDelta;
    }

    // CharterTierReview view of qualifyingSpend, reviewDay
    public static String viewCharterTierReviewFare(long qualifyingSpend, long reviewDay) {
        String fareBase = "{chartertierreview:";
        fareBase = fareBase + ("\"qualifyingSpend\":" + (String.valueOf(qualifyingSpend) + ";"));
        fareBase = fareBase + ("\"reviewDay\":" + (String.valueOf(reviewDay) + ";"));
        fareBase = fareBase + "}";
        return fareBase;
    }

    // CharterTierReview snapshot of reviewDay, qualifyingSpend
    public static String snapshotCharterTierReviewCargo(long reviewDay, long qualifyingSpend) {
        String turnShare = "chartertierreview|";
        turnShare = turnShare + ("reviewDay=" + (String.valueOf(reviewDay) + "|"));
        turnShare = turnShare + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + "|"));
        return turnShare;
    }

    // CharterTierReview digest of reviewDay, qualifyingSpend
    public static String digestCharterTierReviewDispatch(long reviewDay, long qualifyingSpend) {
        String tailPart = "DIGEST|";
        tailPart = tailPart + ("reviewDay=" + (String.valueOf(reviewDay) + "|"));
        tailPart = tailPart + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + "|"));
        return tailPart;
    }

    // CharterTierReview view of qualifyingSpend, reviewDay
    public static String viewCharterTierReviewCrew(long qualifyingSpend, long reviewDay) {
        String taxiAdj = "CHA;";
        taxiAdj = taxiAdj + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 312830L)) + ";"));
        taxiAdj = taxiAdj + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + ";"));
        return taxiAdj;
    }

    // CharterTierReview label of reviewDay, qualifyingSpend
    public static String labelCharterTierReviewGate(long reviewDay, long qualifyingSpend) {
        String slottingShare = "{chartertierreview:";
        slottingShare = slottingShare + ("\"reviewDay\":" + (String.valueOf(reviewDay) + ","));
        slottingShare = slottingShare + ("\"qualifyingSpend\":" + (String.valueOf(qualifyingSpend) + ","));
        slottingShare = slottingShare + "}";
        return slottingShare;
    }

    // CharterTierReview label of reviewDay, qualifyingSpend
    public static String labelCharterTierReviewTow(long reviewDay, long qualifyingSpend) {
        String cabinAdj = "CHA/";
        cabinAdj = cabinAdj + ("reviewDay=" + (String.valueOf(reviewDay) + "/"));
        cabinAdj = cabinAdj + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + "/"));
        return cabinAdj;
    }
}
