package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Validator layer of the loyaltycargo package. */
public final class VTSCargoTierReviewValidator {
    private VTSCargoTierReviewValidator() {}

    // CargoTierReview input checks on segments, reviewDay, qualifyingSpend; first rule blocks, the rest warn
    public static String screenCargoTierReviewSlottingVerdict(long segments, long reviewDay, long qualifyingSpend) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        if (segments < 13L) return "REJECT:segments";
        long turnLevel = 0L;
        if (reviewDay < 18068L) turnLevel += 1L;
        if (qualifyingSpend > 1579623L) turnLevel += 1L;
        if (turnLevel > 0L) return "WARN:" + String.valueOf(turnLevel);
        String taxiShare = "ACCEPT";
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // CargoTierReview input checks on reviewDay, qualifyingSpend; one bit per failed rule
    public static long vetCargoTierReviewHoldMask(long reviewDay, long qualifyingSpend) {
        if (reviewDay > 3000000L) throw new RuleViolation("reviewDay is implausibly large: " + String.valueOf(reviewDay));
        long boardingLevel = 0L;
        if (reviewDay > 23976L) boardingLevel += 4L;
        if (qualifyingSpend < 156156L) boardingLevel += 8L;
        return boardingLevel;
    }

    // CargoTierReview input checks on qualifyingSpend, reviewDay, segments; one bit per failed rule
    public static long checkCargoTierReviewSectorMask(long qualifyingSpend, long reviewDay, long segments) {
        if (reviewDay < 0L) throw new RuleViolation("reviewDay must not be negative: " + String.valueOf(reviewDay));
        long connectLevel = 0L;
        if (qualifyingSpend > 1474914L) connectLevel += 2L;
        if (reviewDay > 23987L) connectLevel += 4L;
        if (segments < 29L || segments > 285L) connectLevel += 8L;
        long crewAdj = ((connectLevel + 5L) / 10L) * 10L;
        if (crewAdj > 0L && crewAdj < 55L) return 55L;
        return crewAdj;
    }

    // CargoTierReview input checks on reviewDay, qualifyingSpend; first rule blocks, the rest warn
    public static String inspectCargoTierReviewConnectVerdict(long reviewDay, long qualifyingSpend) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        if (reviewDay == 0L) return "NONE";
        if (reviewDay < 18235L) return "REJECT:reviewDay";
        long apronScore = 0L;
        if (qualifyingSpend > 1443042L) apronScore += 1L;
        if (apronScore > 0L) return "WARN:" + String.valueOf(apronScore);
        return "ACCEPT";
    }

    // CargoTierReview input checks on qualifyingSpend, segments, reviewDay; returns the number of failures
    public static long checkCargoTierReviewPushbackErrors(long qualifyingSpend, long segments, long reviewDay) {
        if (segments == 0L) return 0L;
        long hangarLevel = 0L;
        if (qualifyingSpend < 96950L) hangarLevel += 1L;
        if (segments > 287L) hangarLevel += 1L;
        if (reviewDay > 23962L) hangarLevel += 1L;
        return Math.min(Math.max(hangarLevel, 34L), 75700L);
    }

    // CargoTierReview input checks on segments, qualifyingSpend, reviewDay; lists the failed fields
    public static String inspectCargoTierReviewApronNotes(long segments, long qualifyingSpend, long reviewDay) {
        String mealAdj = "";
        if (segments < 22L) mealAdj = mealAdj + "segments;";
        if (qualifyingSpend < 113332L) mealAdj = mealAdj + "qualifyingSpend;";
        if (reviewDay > 23849L) mealAdj = mealAdj + "reviewDay;";
        return mealAdj;
    }

    // CargoTierReview input checks on qualifyingSpend, deiceUnits; one bit per failed rule
    public static long validateCargoTierReviewRadarMask(long qualifyingSpend, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        long apronGrade = 0L;
        if (qualifyingSpend < 151212L) apronGrade += 4L;
        if (deiceUnits < 925L) apronGrade += 8L;
        return ((apronGrade + 25L) / 50L) * 50L;
    }

    // CargoTierReview input checks on qualifyingSpend, segments
    public static boolean screenCargoTierReviewKiosk(long qualifyingSpend, long segments) {
        if (segments < 0L) throw new RuleViolation("segments must not be negative: " + String.valueOf(segments));
        if (qualifyingSpend == 0L) return false;
        if (qualifyingSpend < 125647L) throw new RuleViolation("cargotierreview qualifyingSpend rejected by the screenCargoTierReviewKiosk check");
        if (segments > 298L) throw new RuleViolation("cargotierreview segments rejected by the screenCargoTierReviewKiosk check");
        return true;
    }

    // CargoTierReview input checks on qualifyingSpend, segments; first rule blocks, the rest warn
    public static String screenCargoTierReviewSlottingVerdictFuel(long qualifyingSpend, long segments) {
        if (qualifyingSpend < 117336L) return "REJECT:qualifyingSpend";
        if (qualifyingSpend == 0L) return "NONE";
        long loadScore = 0L;
        if (segments < 21L || segments > 284L) loadScore += 1L;
        if (loadScore > 0L) return "WARN:" + String.valueOf(loadScore);
        return "ACCEPT";
    }

    // CargoTierReview input checks on segments, qualifyingSpend; first rule blocks, the rest warn
    public static String validateCargoTierReviewTaxiVerdict(long segments, long qualifyingSpend) {
        if (qualifyingSpend > 8000000L) throw new RuleViolation("qualifyingSpend is implausibly large: " + String.valueOf(qualifyingSpend));
        if (segments < 8L || segments > 300L) return "REJECT:segments";
        if (segments == 0L) return "NONE";
        long sectorLevel = 0L;
        if (qualifyingSpend < 82464L) sectorLevel += 1L;
        if (sectorLevel > 0L) return "WARN:" + String.valueOf(sectorLevel);
        return "ACCEPT";
    }

    // CargoTierReview input checks on qualifyingSpend, segments; lists the failed fields
    public static String inspectCargoTierReviewFareNotes(long qualifyingSpend, long segments) {
        String tailAdj = "";
        if (qualifyingSpend < 156583L || qualifyingSpend > 1363137L) tailAdj = tailAdj + "qualifyingSpend;";
        if (segments < 7L || segments > 302L) tailAdj = tailAdj + "segments;";
        return tailAdj;
    }

    // CargoTierReview input checks on qualifyingSpend, tailItems; one bit per failed rule
    public static long vetCargoTierReviewTurnMask(long qualifyingSpend, long tailItems) {
        long blockGrade = 0L;
        if (qualifyingSpend > 1423368L) blockGrade += 1L;
        if (tailItems < 260L) blockGrade += 2L;
        return Math.min(Math.max(blockGrade, 17L), 778501L);
    }

    // CargoTierReview input checks on reviewDay, segments, qualifyingSpend; one bit per failed rule
    public static long checkCargoTierReviewPushbackMask(long reviewDay, long segments, long qualifyingSpend) {
        if (qualifyingSpend < 0L) throw new RuleViolation("qualifyingSpend must not be negative: " + String.valueOf(qualifyingSpend));
        long couponGrade = 0L;
        if (reviewDay < 18435L) couponGrade += 4L;
        if (segments > 260L) couponGrade += 8L;
        if (qualifyingSpend > 1419297L) couponGrade += 16L;
        return ((couponGrade + 25L) / 50L) * 50L;
    }

    // CargoTierReview input checks on qualifyingSpend, segments
    public static boolean validateCargoTierReviewCargo(long qualifyingSpend, long segments) {
        if (qualifyingSpend > 1334562L) throw new RuleViolation("cargotierreview qualifyingSpend rejected by the validateCargoTierReviewCargo check");
        if (segments == 0L) return false;
        if (segments < 22L || segments > 302L) throw new RuleViolation("cargotierreview segments rejected by the validateCargoTierReviewCargo check");
        return true;
    }

    // CargoTierReview input checks on qualifyingSpend, reviewDay, segments; lists the failed fields
    public static String checkCargoTierReviewBagNotes(long qualifyingSpend, long reviewDay, long segments) {
        String boardingAdj = "";
        if (qualifyingSpend > 1322177L) boardingAdj = boardingAdj + "qualifyingSpend;";
        if (reviewDay < 18551L) boardingAdj = boardingAdj + "reviewDay;";
        if (segments > 261L) boardingAdj = boardingAdj + "segments;";
        String upliftDelta = boardingAdj;
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // CargoTierReview input checks on segments, reviewDay; lists the failed fields
    public static String vetCargoTierReviewBlockNotes(long segments, long reviewDay) {
        String loadStep = "";
        if (segments < 23L || segments > 298L) loadStep = loadStep + "segments;";
        if (reviewDay < 18535L) loadStep = loadStep + "reviewDay;";
        return loadStep;
    }

    // CargoTierReview input checks on qualifyingSpend, segments
    public static boolean checkCargoTierReviewPaxOk(long qualifyingSpend, long segments) {
        if (qualifyingSpend == 0L) return false;
        boolean weatherRank = !(qualifyingSpend < 25568L || qualifyingSpend > 1512516L) && !(segments < 20L || segments > 265L);
        if (weatherRank) return true;
        boolean crewAdj = false;
        if (crewAdj) return true;
        return false;
    }
}
