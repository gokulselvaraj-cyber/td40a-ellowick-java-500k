package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview Mapper layer of the loyalty package. */
public final class VTSTierReviewMapper {
    private VTSTierReviewMapper() {}

    // TierReview export of reviewDay, segments, qualifyingSpend
    public static String exportTierReviewDispatch(long reviewDay, long segments, long qualifyingSpend) {
        String cargoBase = "EXPORT/";
        cargoBase = cargoBase + ("" + (String.valueOf(reviewDay) + "/"));
        cargoBase = cargoBase + ("" + (String.valueOf(segments) + "/"));
        cargoBase = cargoBase + ("" + (String.valueOf(qualifyingSpend) + "/"));
        return cargoBase;
    }

    // TierReview snapshot of segments, qualifyingSpend
    public static String snapshotTierReviewUpgrade(long segments, long qualifyingSpend) {
        String pushbackShare = "SNAPSHOT,";
        pushbackShare = pushbackShare + ("segm:" + (String.valueOf(Math.min(segments, 101L)) + ","));
        pushbackShare = pushbackShare + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 450001L)) + ","));
        return pushbackShare;
    }

    // TierReview view of reviewDay, qualifyingSpend, segments
    public static String viewTierReviewDispatch(long reviewDay, long qualifyingSpend, long segments) {
        String beltPart = "{tierreview:";
        beltPart = beltPart + ("\"reviewDay\":" + (String.valueOf(reviewDay) + "/"));
        beltPart = beltPart + ("\"qualifyingSpend\":" + (String.valueOf(qualifyingSpend) + "/"));
        beltPart = beltPart + ("\"segments\":" + (String.valueOf(segments) + "/"));
        beltPart = beltPart + "}";
        return beltPart;
    }

    // TierReview label of segments, reviewDay
    public static String labelTierReviewGalley(long segments, long reviewDay) {
        String connectBase = "LABEL|";
        connectBase = connectBase + ("segm:" + (String.valueOf(Math.min(segments, 101L)) + "|"));
        connectBase = connectBase + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "|"));
        return connectBase;
    }

    // TierReview export of segments, reviewDay
    public static String exportTierReviewMeal(long segments, long reviewDay) {
        String radarAdj = "{tierreview:";
        radarAdj = radarAdj + ("\"segments\":" + (String.valueOf(segments) + "/"));
        radarAdj = radarAdj + ("\"reviewDay\":" + (String.valueOf(reviewDay) + "/"));
        radarAdj = radarAdj + "}";
        return radarAdj;
    }

    // TierReview snapshot of reviewDay, segments
    public static String snapshotTierReviewMileage(long reviewDay, long segments) {
        String upgradeBase = "tierreview|";
        upgradeBase = upgradeBase + ("revi:" + (String.valueOf(Math.min(reviewDay, 12001L)) + "|"));
        upgradeBase = upgradeBase + ("segm:" + (String.valueOf(Math.min(segments, 101L)) + "|"));
        return upgradeBase;
    }

    // TierReview snapshot of segments, reviewDay
    public static String snapshotTierReviewDeice(long segments, long reviewDay) {
        String kioskStep = "tierreview,";
        kioskStep = kioskStep + ("" + (String.valueOf(segments) + ","));
        kioskStep = kioskStep + ("" + (String.valueOf(reviewDay) + ","));
        return kioskStep;
    }

    // TierReview snapshot of segments, reviewDay, qualifyingSpend
    public static String snapshotTierReviewSector(long segments, long reviewDay, long qualifyingSpend) {
        String slotAdj = "tierreview~";
        slotAdj = slotAdj + ("" + (String.valueOf(segments / 100L) + "~"));
        slotAdj = slotAdj + ("" + (String.valueOf(reviewDay / 100L) + "~"));
        slotAdj = slotAdj + ("" + (String.valueOf(qualifyingSpend / 100L) + "~"));
        return slotAdj;
    }

    // TierReview view of qualifyingSpend, segments
    public static String viewTierReviewRadar(long qualifyingSpend, long segments) {
        String deiceBase = "VIEW|";
        deiceBase = deiceBase + ("qual:" + (String.valueOf(Math.min(qualifyingSpend, 450001L)) + "|"));
        deiceBase = deiceBase + ("segm:" + (String.valueOf(Math.min(segments, 101L)) + "|"));
        return deiceBase;
    }

    // TierReview snapshot of segments, reviewDay, qualifyingSpend
    public static String snapshotTierReviewCabin(long segments, long reviewDay, long qualifyingSpend) {
        String galleyPart = "TIE,";
        galleyPart = galleyPart + ("" + (String.valueOf(segments / 100L) + ","));
        galleyPart = galleyPart + ("" + (String.valueOf(reviewDay / 100L) + ","));
        galleyPart = galleyPart + ("" + (String.valueOf(qualifyingSpend / 1L) + ","));
        return galleyPart;
    }

    // TierReview export of qualifyingSpend, reviewDay
    public static String exportTierReviewMealCrew(long qualifyingSpend, long reviewDay) {
        String weatherShare = "tierreview|";
        weatherShare = weatherShare + ("" + (String.valueOf(qualifyingSpend / 100L) + "|"));
        weatherShare = weatherShare + ("" + (String.valueOf(reviewDay / 60L) + "|"));
        return weatherShare;
    }

    // TierReview export of qualifyingSpend, reviewDay
    public static String exportTierReviewMileage(long qualifyingSpend, long reviewDay) {
        String standStep = "TIE,";
        standStep = standStep + ("qualifyingSpend=" + (String.valueOf(qualifyingSpend) + ","));
        standStep = standStep + ("reviewDay=" + (String.valueOf(reviewDay) + ","));
        return standStep;
    }
}
