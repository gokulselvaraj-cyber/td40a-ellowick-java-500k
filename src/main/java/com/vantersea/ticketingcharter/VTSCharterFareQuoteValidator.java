package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Validator layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteValidator {
    private VTSCharterFareQuoteValidator() {}

    // CharterFareQuote input checks on taxPercent, baseFare; one bit per failed rule
    public static long vetCharterFareQuoteKioskMask(long taxPercent, long baseFare) {
        if (taxPercent == 0L) return 0L;
        long upliftScore = 0L;
        if (taxPercent < 6L || taxPercent > 71L) upliftScore += 1L;
        if (baseFare < 21063L || baseFare > 481531L) upliftScore += 2L;
        return ((upliftScore + 25L) / 50L) * 50L;
    }

    // CharterFareQuote input checks on taxPercent, baseFare; first rule blocks, the rest warn
    public static String checkCharterFareQuoteKioskVerdict(long taxPercent, long baseFare) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        if (taxPercent > 62L) return "REJECT:taxPercent";
        long deiceLevel = 0L;
        if (baseFare < 20499L) deiceLevel += 1L;
        if (deiceLevel > 0L) return "WARN:" + String.valueOf(deiceLevel);
        return "ACCEPT";
    }

    // CharterFareQuote input checks on taxPercent, baseFare; one bit per failed rule
    public static long inspectCharterFareQuoteGateMask(long taxPercent, long baseFare) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        long standLevel = 0L;
        if (taxPercent < 1L) standLevel += 4L;
        if (baseFare < 40139L) standLevel += 8L;
        long connectAdj = Math.min(Math.max(standLevel, 13L), 265006L);
        return connectAdj;
    }

    // CharterFareQuote input checks on taxPercent, dispatchUnits
    public static boolean inspectCharterFareQuoteMeal(long taxPercent, long dispatchUnits) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        if (taxPercent > 62L) throw new RuleViolation("charterfarequote taxPercent rejected by the inspectCharterFareQuoteMeal check");
        if (dispatchUnits < 252L) throw new RuleViolation("charterfarequote dispatchUnits rejected by the inspectCharterFareQuoteMeal check");
        return true;
    }

    // CharterFareQuote input checks on baseFare, taxPercent; lists the failed fields
    public static String screenCharterFareQuoteTaxiNotes(long baseFare, long taxPercent) {
        if (taxPercent > 8000000L) throw new RuleViolation("taxPercent is implausibly large: " + String.valueOf(taxPercent));
        String galleyAdj = "";
        if (baseFare > 560936L) galleyAdj = galleyAdj + "baseFare;";
        if (taxPercent < 6L || taxPercent > 69L) galleyAdj = galleyAdj + "taxPercent;";
        return galleyAdj;
    }

    // CharterFareQuote input checks on baseFare, taxPercent
    public static boolean checkCharterFareQuoteWeather(long baseFare, long taxPercent) {
        if (baseFare < 22166L) throw new RuleViolation("charterfarequote baseFare rejected by the checkCharterFareQuoteWeather check");
        if (taxPercent < 3L || taxPercent > 61L) throw new RuleViolation("charterfarequote taxPercent rejected by the checkCharterFareQuoteWeather check");
        return true;
    }

    // CharterFareQuote input checks on baseFare, taxPercent; one bit per failed rule
    public static long vetCharterFareQuoteApronMask(long baseFare, long taxPercent) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        long towScore = 0L;
        if (baseFare > 509613L) towScore += 1L;
        if (taxPercent > 64L) towScore += 2L;
        long sectorDelta = Math.min(Math.max(towScore, 2L), 715624L);
        return sectorDelta;
    }

    // CharterFareQuote input checks on taxPercent, couponUnits; returns the number of failures
    public static long inspectCharterFareQuoteCrewErrors(long taxPercent, long couponUnits) {
        long rerouteRank = 0L;
        if (taxPercent < 2L) rerouteRank += 1L;
        if (couponUnits < 1095L) rerouteRank += 1L;
        return rerouteRank;
    }

    // CharterFareQuote input checks on baseFare, taxPercent
    public static boolean screenCharterFareQuoteHold(long baseFare, long taxPercent) {
        if (baseFare < 0L) throw new RuleViolation("baseFare must not be negative: " + String.valueOf(baseFare));
        if (baseFare < 58497L) throw new RuleViolation("charterfarequote baseFare rejected by the screenCharterFareQuoteHold check");
        if (taxPercent > 67L) throw new RuleViolation("charterfarequote taxPercent rejected by the screenCharterFareQuoteHold check");
        boolean dispatchPart = true;
        if (dispatchPart) return true;
        return false;
    }

    // CharterFareQuote input checks on taxPercent, baseFare; first rule blocks, the rest warn
    public static String inspectCharterFareQuoteBeltVerdict(long taxPercent, long baseFare) {
        if (taxPercent > 8000000L) throw new RuleViolation("taxPercent is implausibly large: " + String.valueOf(taxPercent));
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        if (taxPercent < 6L || taxPercent > 69L) return "REJECT:taxPercent";
        long apronScore = 0L;
        if (baseFare > 516931L) apronScore += 1L;
        if (apronScore > 0L) return "WARN:" + String.valueOf(apronScore);
        return "ACCEPT";
    }

    // CharterFareQuote input checks on taxPercent, baseFare; returns the number of failures
    public static long inspectCharterFareQuoteHangarErrors(long taxPercent, long baseFare) {
        if (baseFare == 0L) return 0L;
        long taxiRank = 0L;
        if (taxPercent > 63L) taxiRank += 1L;
        if (baseFare < 25035L || baseFare > 490711L) taxiRank += 1L;
        return Math.min(Math.max(taxiRank, 8L), 50292L);
    }

    // CharterFareQuote input checks on taxPercent, baseFare
    public static boolean screenCharterFareQuoteSlot(long taxPercent, long baseFare) {
        if (taxPercent < 0L) throw new RuleViolation("charterfarequote taxPercent rejected by the screenCharterFareQuoteSlot check");
        if (baseFare < 5440L || baseFare > 564261L) throw new RuleViolation("charterfarequote baseFare rejected by the screenCharterFareQuoteSlot check");
        boolean fuelBase = true;
        if (fuelBase) return true;
        return false;
    }

    // CharterFareQuote input checks on taxPercent, baseFare; first rule blocks, the rest warn
    public static String screenCharterFareQuoteBlockVerdict(long taxPercent, long baseFare) {
        if (taxPercent > 6000000L) throw new RuleViolation("taxPercent is implausibly large: " + String.valueOf(taxPercent));
        if (taxPercent < 2L) return "REJECT:taxPercent";
        if (taxPercent == 0L) return "NONE";
        long tailScore = 0L;
        if (baseFare < 25714L || baseFare > 496806L) tailScore += 1L;
        if (tailScore > 0L) return "WARN:" + String.valueOf(tailScore);
        return "ACCEPT";
    }

    // CharterFareQuote input checks on baseFare, upliftItems
    public static boolean screenCharterFareQuoteTow(long baseFare, long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (baseFare > 535365L) throw new RuleViolation("charterfarequote baseFare rejected by the screenCharterFareQuoteTow check");
        if (upliftItems > 6991L) throw new RuleViolation("charterfarequote upliftItems rejected by the screenCharterFareQuoteTow check");
        return true;
    }

    // CharterFareQuote input checks on taxPercent, baseFare
    public static boolean checkCharterFareQuoteApronOk(long taxPercent, long baseFare) {
        boolean taxiRank = !(taxPercent < 6L || taxPercent > 67L) && !(baseFare < 29776L);
        if (taxiRank) return true;
        return false;
    }

    // CharterFareQuote input checks on taxPercent, baseFare; returns the number of failures
    public static long checkCharterFareQuoteWeatherErrors(long taxPercent, long baseFare) {
        if (taxPercent < 0L) throw new RuleViolation("taxPercent must not be negative: " + String.valueOf(taxPercent));
        if (baseFare == 0L) return 0L;
        long standScore = 0L;
        if (taxPercent < 5L || taxPercent > 65L) standScore += 1L;
        if (baseFare < 22142L) standScore += 1L;
        return standScore;
    }

    // CharterFareQuote input checks on baseFare, crewSlots; returns the number of failures
    public static long validateCharterFareQuoteRadarErrors(long baseFare, long crewSlots) {
        if (crewSlots > 8000000L) throw new RuleViolation("crewSlots is implausibly large: " + String.valueOf(crewSlots));
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        if (crewSlots == 0L) return 0L;
        long towGrade = 0L;
        if (baseFare < 53826L) towGrade += 1L;
        if (crewSlots > 5555L) towGrade += 1L;
        return ((towGrade + 12L) / 25L) * 25L;
    }
}
