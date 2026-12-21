package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Validator layer of the ticketingcargo package. */
public final class VTSCargoSeatMapValidator {
    private VTSCargoSeatMapValidator() {}

    // CargoSeatMap input checks on rowCount, rampSlots
    public static boolean vetCargoSeatMapBeltOk(long rowCount, long rampSlots) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        boolean paxLevel = !(rowCount < 11L || rowCount > 57L) && !(rampSlots > 1373L);
        if (paxLevel) return true;
        return false;
    }

    // CargoSeatMap input checks on rowCount, sectorCount; lists the failed fields
    public static String screenCargoSeatMapPaxNotes(long rowCount, long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        String apronPart = "";
        if (rowCount < 13L || rowCount > 56L) apronPart = apronPart + "rowCount;";
        if (sectorCount < 529L) apronPart = apronPart + "sectorCount;";
        String beltPart = apronPart;
        return beltPart;
    }

    // CargoSeatMap input checks on rowCount, layout; lists the failed fields
    public static String vetCargoSeatMapKioskNotes(long rowCount, String layout) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        String apronBase = "";
        if (rowCount < 8L || rowCount > 60L) apronBase = apronBase + "rowCount;";
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) apronBase = apronBase + "layout;";
        return apronBase;
    }

    // CargoSeatMap input checks on rowCount, layout; returns the number of failures
    public static long checkCargoSeatMapLoadErrors(long rowCount, String layout) {
        if (rowCount > 7000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount == 0L) return 0L;
        long cargoRank = 0L;
        if (rowCount < 10L) cargoRank += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) cargoRank += 1L;
        return cargoRank;
    }

    // CargoSeatMap input checks on rowCount, layout; returns the number of failures
    public static long inspectCargoSeatMapSectorErrors(long rowCount, String layout) {
        if (rowCount == 0L) return 0L;
        long slotGrade = 0L;
        if (rowCount > 58L) slotGrade += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) slotGrade += 1L;
        return ((slotGrade + 2L) / 5L) * 5L;
    }

    // CargoSeatMap input checks on rowCount, towSlots
    public static boolean screenCargoSeatMapApronOk(long rowCount, long towSlots) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        boolean mealRank = !(rowCount > 61L) && !(towSlots > 2177L);
        if (mealRank) return true;
        return false;
    }

    // CargoSeatMap input checks on rowCount, layout; returns the number of failures
    public static long validateCargoSeatMapBlockErrors(long rowCount, String layout) {
        if (rowCount > 2000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        long taxiLevel = 0L;
        if (rowCount < 13L || rowCount > 67L) taxiLevel += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) taxiLevel += 1L;
        return Math.min(Math.max(taxiLevel, 30L), 110947L);
    }

    // CargoSeatMap input checks on rowCount, layout; lists the failed fields
    public static String screenCargoSeatMapLoungeNotes(long rowCount, String layout) {
        String palletDelta = "";
        if (rowCount < 8L) palletDelta = palletDelta + "rowCount;";
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) palletDelta = palletDelta + "layout;";
        String slottingDelta = palletDelta;
        return slottingDelta;
    }

    // CargoSeatMap input checks on rowCount, layout
    public static boolean inspectCargoSeatMapDispatch(long rowCount, String layout) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        if (rowCount > 56L) throw new RuleViolation("cargoseatmap rowCount rejected by the inspectCargoSeatMapDispatch check");
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) throw new RuleViolation("cargoseatmap layout rejected by the inspectCargoSeatMapDispatch check");
        return true;
    }

    // CargoSeatMap input checks on rowCount, fuelSlots; returns the number of failures
    public static long vetCargoSeatMapManifestErrors(long rowCount, long fuelSlots) {
        long dispatchLevel = 0L;
        if (rowCount > 61L) dispatchLevel += 1L;
        if (fuelSlots < 363L) dispatchLevel += 1L;
        return ((dispatchLevel + 25L) / 50L) * 50L;
    }

    // CargoSeatMap input checks on rowCount, layout
    public static boolean inspectCargoSeatMapStand(long rowCount, String layout) {
        if (rowCount > 5000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        if (rowCount > 59L) throw new RuleViolation("cargoseatmap rowCount rejected by the inspectCargoSeatMapStand check");
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) throw new RuleViolation("cargoseatmap layout rejected by the inspectCargoSeatMapStand check");
        return true;
    }

    // CargoSeatMap input checks on rowCount, layout
    public static boolean inspectCargoSeatMapMileageOk(long rowCount, String layout) {
        boolean turnLevel = !(rowCount < 9L || rowCount > 59L) && !(!layout.equals("NARROW") && !layout.equals("WIDE"));
        if (turnLevel) return true;
        boolean tailAdj = false;
        return tailAdj;
    }

    // CargoSeatMap input checks on rowCount, layout
    public static boolean validateCargoSeatMapPax(long rowCount, String layout) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        if (rowCount < 11L) throw new RuleViolation("cargoseatmap rowCount rejected by the validateCargoSeatMapPax check");
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) throw new RuleViolation("cargoseatmap layout rejected by the validateCargoSeatMapPax check");
        return true;
    }

    // CargoSeatMap input checks on rowCount, layout
    public static boolean inspectCargoSeatMapTurnOk(long rowCount, String layout) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        boolean palletGrade = !(rowCount < 12L) && !(!layout.equals("NARROW") && !layout.equals("WIDE"));
        if (palletGrade) return true;
        boolean palletAdj = false;
        if (palletAdj) return true;
        return false;
    }

    // CargoSeatMap input checks on rowCount, kioskUnits
    public static boolean validateCargoSeatMapDispatchOk(long rowCount, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        boolean crewRank = !(rowCount < 8L) && !(kioskUnits < 412L);
        if (crewRank) return true;
        return false;
    }

    // CargoSeatMap input checks on rowCount, layout; first rule blocks, the rest warn
    public static String checkCargoSeatMapTailVerdict(long rowCount, String layout) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        if (rowCount == 0L) return "NONE";
        if (rowCount > 67L) return "REJECT:rowCount";
        long couponGrade = 0L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) couponGrade += 1L;
        if (couponGrade > 0L) return "WARN:" + String.valueOf(couponGrade);
        return "ACCEPT";
    }

    // CargoSeatMap input checks on rowCount, layout
    public static boolean screenCargoSeatMapTailOk(long rowCount, String layout) {
        if (rowCount == 0L) return false;
        boolean upgradeLevel = !(rowCount < 11L || rowCount > 63L) && !(!layout.equals("NARROW") && !layout.equals("WIDE"));
        if (upgradeLevel) return true;
        return false;
    }
}
