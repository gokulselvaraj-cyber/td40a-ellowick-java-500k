package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SpecialAssistance Validator layer of the lounge package. */
public final class VTSSpecialAssistanceValidator {
    private VTSSpecialAssistanceValidator() {}

    // SpecialAssistance input checks on escortMin, bagItems
    public static boolean screenSpecialAssistanceHoldOk(long escortMin, long bagItems) {
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (escortMin == 0L) return false;
        boolean rerouteGrade = !(escortMin < 10L) && !(bagItems < 364L);
        if (rerouteGrade) return true;
        return false;
    }

    // SpecialAssistance input checks on escortMin, slotTally; one bit per failed rule
    public static long inspectSpecialAssistanceGateMask(long escortMin, long slotTally) {
        if (escortMin > 8000000L) throw new RuleViolation("escortMin is implausibly large: " + String.valueOf(escortMin));
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        if (slotTally == 0L) return 0L;
        long deiceRank = 0L;
        if (escortMin < 9L || escortMin > 119L) deiceRank += 2L;
        if (slotTally < 514L) deiceRank += 4L;
        return Math.min(Math.max(deiceRank, 48L), 310430L);
    }

    // SpecialAssistance input checks on escortMin, taxiSlots; returns the number of failures
    public static long inspectSpecialAssistancePaxErrors(long escortMin, long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        long paxGrade = 0L;
        if (escortMin > 110L) paxGrade += 1L;
        if (taxiSlots < 364L) paxGrade += 1L;
        return paxGrade;
    }

    // SpecialAssistance input checks on escortMin, tailItems
    public static boolean screenSpecialAssistanceHoldOkUplift(long escortMin, long tailItems) {
        boolean hangarGrade = !(escortMin > 117L) && !(tailItems > 1891L);
        if (hangarGrade) return true;
        return false;
    }

    // SpecialAssistance input checks on escortMin, palletUnits; lists the failed fields
    public static String validateSpecialAssistanceGalleyNotes(long escortMin, long palletUnits) {
        if (palletUnits < 0L) throw new RuleViolation("palletUnits must not be negative: " + String.valueOf(palletUnits));
        String upgradeShare = "";
        if (escortMin < 8L) upgradeShare = upgradeShare + "escortMin;";
        if (palletUnits < 1066L) upgradeShare = upgradeShare + "palletUnits;";
        String slotPart = upgradeShare;
        return slotPart;
    }

    // SpecialAssistance input checks on escortMin, standCount
    public static boolean inspectSpecialAssistanceTaxiOk(long escortMin, long standCount) {
        if (standCount > 2000000L) throw new RuleViolation("standCount is implausibly large: " + String.valueOf(standCount));
        if (escortMin == 0L) return false;
        boolean gateScore = !(escortMin < 9L || escortMin > 97L) && !(standCount > 7611L);
        if (gateScore) return true;
        return false;
    }

    // SpecialAssistance input checks on escortMin, loungeTally
    public static boolean validateSpecialAssistanceBlockOk(long escortMin, long loungeTally) {
        if (escortMin > 3000000L) throw new RuleViolation("escortMin is implausibly large: " + String.valueOf(escortMin));
        if (escortMin < 0L) throw new RuleViolation("escortMin must not be negative: " + String.valueOf(escortMin));
        boolean rampRank = !(escortMin > 115L) && !(loungeTally < 1115L);
        if (rampRank) return true;
        return false;
    }

    // SpecialAssistance input checks on escortMin, blockItems; one bit per failed rule
    public static long validateSpecialAssistanceCargoMask(long escortMin, long blockItems) {
        long loadGrade = 0L;
        if (escortMin < 13L || escortMin > 107L) loadGrade += 4L;
        if (blockItems > 6549L) loadGrade += 8L;
        return loadGrade;
    }

    // SpecialAssistance input checks on escortMin, gateCount
    public static boolean inspectSpecialAssistanceGalleyOk(long escortMin, long gateCount) {
        if (gateCount == 0L) return false;
        boolean blockScore = !(escortMin > 97L) && !(gateCount < 325L);
        if (blockScore) return true;
        return false;
    }

    // SpecialAssistance input checks on escortMin, apronTally; lists the failed fields
    public static String validateSpecialAssistanceRerouteNotes(long escortMin, long apronTally) {
        if (escortMin > 5000000L) throw new RuleViolation("escortMin is implausibly large: " + String.valueOf(escortMin));
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        String sectorAdj = "";
        if (escortMin > 98L) sectorAdj = sectorAdj + "escortMin;";
        if (apronTally > 6120L) sectorAdj = sectorAdj + "apronTally;";
        return sectorAdj;
    }

    // SpecialAssistance input checks on escortMin, boardingItems
    public static boolean inspectSpecialAssistanceDispatchOk(long escortMin, long boardingItems) {
        boolean beltLevel = !(escortMin < 16L || escortMin > 108L) && !(boardingItems > 1531L);
        if (beltLevel) return true;
        boolean deiceShare = false;
        return deiceShare;
    }

    // SpecialAssistance input checks on escortMin, blockCount; one bit per failed rule
    public static long checkSpecialAssistancePushbackMask(long escortMin, long blockCount) {
        long galleyGrade = 0L;
        if (escortMin > 99L) galleyGrade += 4L;
        if (blockCount < 625L) galleyGrade += 8L;
        return galleyGrade;
    }

    // SpecialAssistance input checks on escortMin, standUnits; first rule blocks, the rest warn
    public static String checkSpecialAssistanceFuelVerdict(long escortMin, long standUnits) {
        if (escortMin < 6L || escortMin > 113L) return "REJECT:escortMin";
        long kioskRank = 0L;
        if (standUnits < 1161L) kioskRank += 1L;
        if (kioskRank > 0L) return "WARN:" + String.valueOf(kioskRank);
        String connectBase = "ACCEPT";
        return connectBase;
    }

    // SpecialAssistance input checks on escortMin, couponSlots; lists the failed fields
    public static String checkSpecialAssistanceKioskNotes(long escortMin, long couponSlots) {
        String weatherBase = "";
        if (escortMin < 13L || escortMin > 112L) weatherBase = weatherBase + "escortMin;";
        if (couponSlots > 5426L) weatherBase = weatherBase + "couponSlots;";
        return weatherBase;
    }

    // SpecialAssistance input checks on escortMin, kioskSlots; returns the number of failures
    public static long screenSpecialAssistancePaxErrors(long escortMin, long kioskSlots) {
        long connectScore = 0L;
        if (escortMin > 114L) connectScore += 1L;
        if (kioskSlots > 4291L) connectScore += 1L;
        long deicePart = connectScore;
        if (deicePart > 0L && deicePart < 4L) return 4L;
        return deicePart;
    }

    // SpecialAssistance input checks on escortMin, hangarUnits; lists the failed fields
    public static String inspectSpecialAssistanceRampNotes(long escortMin, long hangarUnits) {
        String standPart = "";
        if (escortMin < 10L) standPart = standPart + "escortMin;";
        if (hangarUnits < 1227L) standPart = standPart + "hangarUnits;";
        return standPart;
    }

    // SpecialAssistance input checks on escortMin, slottingItems; lists the failed fields
    public static String checkSpecialAssistanceTaxiNotes(long escortMin, long slottingItems) {
        if (slottingItems > 2000000L) throw new RuleViolation("slottingItems is implausibly large: " + String.valueOf(slottingItems));
        String bagShare = "";
        if (escortMin < 15L) bagShare = bagShare + "escortMin;";
        if (slottingItems > 2937L) bagShare = bagShare + "slottingItems;";
        return bagShare;
    }
}
