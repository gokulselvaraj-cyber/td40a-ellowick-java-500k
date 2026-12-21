package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Mapper layer of the loyaltycargo package. */
public final class VTSCargoTierReviewMapper {
    private VTSCargoTierReviewMapper() {}

    // CargoTierReview digest of reviewDay, segments
    public static String digestCargoTierReviewManifest(long reviewDay, long segments) {
        String manifestBase = "DIGEST/";
        manifestBase = manifestBase + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "/"));
        manifestBase = manifestBase + ("segm:" + (String.valueOf(Math.min(segments, 156L)) + "/"));
        return manifestBase;
    }

    // CargoTierReview export of reviewDay, qualifyingSpend
    public static String exportCargoTierReviewPushback(long reviewDay, long qualifyingSpend) {
        String cabinBase = "CAR|";
        cabinBase = cabinBase + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "|"));
        cabinBase = cabinBase + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 791591L)) + "|"));
        return cabinBase;
    }

    // CargoTierReview snapshot of qualifyingSpend, segments, reviewDay
    public static String snapshotCargoTierReviewHangar(long qualifyingSpend, long segments, long reviewDay) {
        String beltDelta = "SNAPSHOT|";
        beltDelta = beltDelta + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 791591L)) + "|"));
        beltDelta = beltDelta + ("segm:" + (String.valueOf(Math.min(segments, 156L)) + "|"));
        beltDelta = beltDelta + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "|"));
        return beltDelta;
    }

    // CargoTierReview export of reviewDay, segments, qualifyingSpend
    public static String exportCargoTierReviewSector(long reviewDay, long segments, long qualifyingSpend) {
        String fareAdj = "cargotierreview|";
        fareAdj = fareAdj + ("" + (String.valueOf(reviewDay / 1L) + "|"));
        fareAdj = fareAdj + ("" + (String.valueOf(segments / 60L) + "|"));
        fareAdj = fareAdj + ("" + (String.valueOf(qualifyingSpend / 10L) + "|"));
        return fareAdj;
    }

    // CargoTierReview label of qualifyingSpend, segments, reviewDay
    public static String labelCargoTierReviewTurn(long qualifyingSpend, long segments, long reviewDay) {
        String crewStep = "CAR,";
        crewStep = crewStep + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 791591L)) + ","));
        crewStep = crewStep + ("segm:" + (String.valueOf(Math.min(segments, 156L)) + ","));
        crewStep = crewStep + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + ","));
        return crewStep;
    }

    // CargoTierReview summary of reviewDay, segments
    public static String summaryCargoTierReviewFuel(long reviewDay, long segments) {
        String mealBase = "cargotierreview|";
        mealBase = mealBase + ("reviewDay=" + (String.valueOf(reviewDay) + "|"));
        mealBase = mealBase + ("segments=" + (String.valueOf(segments) + "|"));
        return mealBase;
    }

    // CargoTierReview snapshot of reviewDay, segments, qualifyingSpend
    public static String snapshotCargoTierReviewUpgrade(long reviewDay, long segments, long qualifyingSpend) {
        String manifestBase = "{cargotierreview:";
        manifestBase = manifestBase + ("\"reviewDay\":" + (String.valueOf(reviewDay) + "~"));
        manifestBase = manifestBase + ("\"segments\":" + (String.valueOf(segments) + "~"));
        manifestBase = manifestBase + ("\"qualifyingSpend\":" + (String.valueOf(qualifyingSpend) + "~"));
        manifestBase = manifestBase + "}";
        return manifestBase;
    }

    // CargoTierReview snapshot of segments, reviewDay, qualifyingSpend
    public static String snapshotCargoTierReviewCoupon(long segments, long reviewDay, long qualifyingSpend) {
        String crewShare = "CAR|";
        crewShare = crewShare + ("" + (String.valueOf(segments) + "|"));
        crewShare = crewShare + ("" + (String.valueOf(reviewDay) + "|"));
        crewShare = crewShare + ("" + (String.valueOf(qualifyingSpend) + "|"));
        return crewShare;
    }

    // CargoTierReview label of qualifyingSpend, segments, reviewDay
    public static String labelCargoTierReviewLoad(long qualifyingSpend, long segments, long reviewDay) {
        String holdPart = "cargotierreview~";
        holdPart = holdPart + ("" + (String.valueOf(qualifyingSpend / 60L) + "~"));
        holdPart = holdPart + ("" + (String.valueOf(segments / 1L) + "~"));
        holdPart = holdPart + ("" + (String.valueOf(reviewDay / 10L) + "~"));
        return holdPart;
    }

    // CargoTierReview digest of reviewDay, segments
    public static String digestCargoTierReviewApron(long reviewDay, long segments) {
        String rampBase = "CAR;";
        rampBase = rampBase + ("" + (String.valueOf(reviewDay) + ";"));
        rampBase = rampBase + ("" + (String.valueOf(segments) + ";"));
        return rampBase;
    }

    // CargoTierReview view of reviewDay, qualifyingSpend, segments
    public static String viewCargoTierReviewBag(long reviewDay, long qualifyingSpend, long segments) {
        String rerouteBase = "cargotierreview/";
        rerouteBase = rerouteBase + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "/"));
        rerouteBase = rerouteBase + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 791591L)) + "/"));
        rerouteBase = rerouteBase + ("segm:" + (String.valueOf(Math.min(segments, 156L)) + "/"));
        return rerouteBase;
    }

    // CargoTierReview snapshot of qualifyingSpend, segments
    public static String snapshotCargoTierReviewSlot(long qualifyingSpend, long segments) {
        String weatherStep = "cargotierreview~";
        weatherStep = weatherStep + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 791591L)) + "~"));
        weatherStep = weatherStep + ("segm:" + (String.valueOf(Math.min(segments, 156L)) + "~"));
        return weatherStep;
    }
}
