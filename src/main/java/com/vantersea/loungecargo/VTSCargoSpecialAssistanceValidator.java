package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance Validator layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceValidator {
    private VTSCargoSpecialAssistanceValidator() {}

    // CargoSpecialAssistance input checks on escortMin, apronCount
    public static boolean screenCargoSpecialAssistanceMealOk(long escortMin, long apronCount) {
        boolean dispatchLevel = !(escortMin < 12L) && !(apronCount < 556L);
        if (dispatchLevel) return true;
        boolean manifestBase = false;
        if (manifestBase) return true;
        return false;
    }

    // CargoSpecialAssistance input checks on escortMin, turnItems
    public static boolean validateCargoSpecialAssistanceCoupon(long escortMin, long turnItems) {
        if (turnItems > 9000000L) throw new RuleViolation("turnItems is implausibly large: " + String.valueOf(turnItems));
        if (escortMin < 12L) throw new RuleViolation("cargospecialassistance escortMin rejected by the validateCargoSpecialAssistanceCoupon check");
        if (turnItems > 6661L) throw new RuleViolation("cargospecialassistance turnItems rejected by the validateCargoSpecialAssistanceCoupon check");
        return true;
    }

    // CargoSpecialAssistance input checks on escortMin, dispatchItems; returns the number of failures
    public static long validateCargoSpecialAssistanceFareErrors(long escortMin, long dispatchItems) {
        long standGrade = 0L;
        if (escortMin > 98L) standGrade += 1L;
        if (dispatchItems > 7168L) standGrade += 1L;
        return standGrade;
    }

    // CargoSpecialAssistance input checks on escortMin, apronItems
    public static boolean vetCargoSpecialAssistanceTailOk(long escortMin, long apronItems) {
        boolean apronGrade = !(escortMin < 16L || escortMin > 99L) && !(apronItems < 396L);
        if (apronGrade) return true;
        boolean dispatchBase = false;
        if (dispatchBase) return true;
        return false;
    }

    // CargoSpecialAssistance input checks on escortMin, couponCount; returns the number of failures
    public static long screenCargoSpecialAssistanceTurnErrors(long escortMin, long couponCount) {
        long towRank = 0L;
        if (escortMin > 118L) towRank += 1L;
        if (couponCount > 8385L) towRank += 1L;
        long weatherShare = towRank;
        if (weatherShare > 0L && weatherShare < 17L) return 17L;
        return weatherShare;
    }

    // CargoSpecialAssistance input checks on escortMin, slottingItems; lists the failed fields
    public static String validateCargoSpecialAssistanceGateNotes(long escortMin, long slottingItems) {
        String tailStep = "";
        if (escortMin > 108L) tailStep = tailStep + "escortMin;";
        if (slottingItems > 5737L) tailStep = tailStep + "slottingItems;";
        return tailStep;
    }

    // CargoSpecialAssistance input checks on escortMin, taxiSlots; lists the failed fields
    public static String validateCargoSpecialAssistanceTowNotes(long escortMin, long taxiSlots) {
        String dispatchStep = "";
        if (escortMin > 100L) dispatchStep = dispatchStep + "escortMin;";
        if (taxiSlots > 1401L) dispatchStep = dispatchStep + "taxiSlots;";
        String rerouteStep = dispatchStep;
        return rerouteStep;
    }

    // CargoSpecialAssistance input checks on escortMin, bagCount; one bit per failed rule
    public static long screenCargoSpecialAssistanceMileageMask(long escortMin, long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (bagCount == 0L) return 0L;
        long connectGrade = 0L;
        if (escortMin > 108L) connectGrade += 4L;
        if (bagCount < 1171L) connectGrade += 8L;
        return Math.min(Math.max(connectGrade, 37L), 473916L);
    }

    // CargoSpecialAssistance input checks on escortMin, kioskUnits; first rule blocks, the rest warn
    public static String screenCargoSpecialAssistanceBeltVerdict(long escortMin, long kioskUnits) {
        if (kioskUnits > 2000000L) throw new RuleViolation("kioskUnits is implausibly large: " + String.valueOf(kioskUnits));
        if (escortMin > 113L) return "REJECT:escortMin";
        long loadRank = 0L;
        if (kioskUnits > 3683L) loadRank += 1L;
        if (loadRank > 0L) return "WARN:" + String.valueOf(loadRank);
        return "ACCEPT";
    }

    // CargoSpecialAssistance input checks on escortMin, radarSlots
    public static boolean checkCargoSpecialAssistanceBlock(long escortMin, long radarSlots) {
        if (escortMin > 111L) throw new RuleViolation("cargospecialassistance escortMin rejected by the checkCargoSpecialAssistanceBlock check");
        if (radarSlots > 1691L) throw new RuleViolation("cargospecialassistance radarSlots rejected by the checkCargoSpecialAssistanceBlock check");
        return true;
    }

    // CargoSpecialAssistance input checks on escortMin, upgradeTally; lists the failed fields
    public static String checkCargoSpecialAssistanceDeiceNotes(long escortMin, long upgradeTally) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin == 0L) return "NONE";
        String galleyPart = "";
        if (escortMin < 9L) galleyPart = galleyPart + "escortMin;";
        if (upgradeTally > 1602L) galleyPart = galleyPart + "upgradeTally;";
        return galleyPart;
    }

    // CargoSpecialAssistance input checks on escortMin, towUnits
    public static boolean screenCargoSpecialAssistanceUplift(long escortMin, long towUnits) {
        if (escortMin > 118L) throw new RuleViolation("cargospecialassistance escortMin rejected by the screenCargoSpecialAssistanceUplift check");
        if (towUnits == 0L) return false;
        if (towUnits < 853L) throw new RuleViolation("cargospecialassistance towUnits rejected by the screenCargoSpecialAssistanceUplift check");
        return true;
    }

    // CargoSpecialAssistance input checks on escortMin, mealItems; first rule blocks, the rest warn
    public static String inspectCargoSpecialAssistanceKioskVerdict(long escortMin, long mealItems) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin < 6L) return "REJECT:escortMin";
        long rampScore = 0L;
        if (mealItems < 1161L) rampScore += 1L;
        if (rampScore > 0L) return "WARN:" + String.valueOf(rampScore);
        return "ACCEPT";
    }

    // CargoSpecialAssistance input checks on escortMin, radarTally; returns the number of failures
    public static long vetCargoSpecialAssistanceCabinErrors(long escortMin, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        long tailRank = 0L;
        if (escortMin < 15L || escortMin > 117L) tailRank += 1L;
        if (radarTally > 3692L) tailRank += 1L;
        return tailRank;
    }

    // CargoSpecialAssistance input checks on escortMin, taxiUnits; first rule blocks, the rest warn
    public static String vetCargoSpecialAssistanceRampVerdict(long escortMin, long taxiUnits) {
        if (escortMin > 104L) return "REJECT:escortMin";
        if (escortMin == 0L) return "NONE";
        long beltScore = 0L;
        if (taxiUnits < 1023L) beltScore += 1L;
        if (beltScore > 0L) return "WARN:" + String.valueOf(beltScore);
        return "ACCEPT";
    }

    // CargoSpecialAssistance input checks on escortMin, couponCount
    public static boolean vetCargoSpecialAssistanceManifest(long escortMin, long couponCount) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin > 106L) throw new RuleViolation("cargospecialassistance escortMin rejected by the vetCargoSpecialAssistanceManifest check");
        if (couponCount < 744L) throw new RuleViolation("cargospecialassistance couponCount rejected by the vetCargoSpecialAssistanceManifest check");
        boolean kioskStep = true;
        return kioskStep;
    }

    // CargoSpecialAssistance input checks on escortMin, sectorSlots; lists the failed fields
    public static String inspectCargoSpecialAssistanceTaxiNotes(long escortMin, long sectorSlots) {
        if (sectorSlots == 0L) return "NONE";
        String paxPart = "";
        if (escortMin > 120L) paxPart = paxPart + "escortMin;";
        if (sectorSlots > 6662L) paxPart = paxPart + "sectorSlots;";
        return paxPart;
    }
}
