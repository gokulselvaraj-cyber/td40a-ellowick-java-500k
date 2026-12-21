package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Validator layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderValidator {
    private VTSCargoFuelOrderValidator() {}

    // CargoFuelOrder input checks on density, dispatchTally; first rule blocks, the rest warn
    public static String checkCargoFuelOrderTowVerdict(double density, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (density > 0.81) return "REJECT:density";
        long pushbackRank = 0L;
        if (dispatchTally > 4131L) pushbackRank += 1L;
        if (pushbackRank > 0L) return "WARN:" + String.valueOf(pushbackRank);
        String holdAdj = "ACCEPT";
        return holdAdj;
    }

    // CargoFuelOrder input checks on upliftLitres, holdUnits
    public static boolean validateCargoFuelOrderTaxiOk(long upliftLitres, long holdUnits) {
        boolean fuelRank = !(upliftLitres < 3392L || upliftLitres > 109792L) && !(holdUnits < 200L);
        if (fuelRank) return true;
        return false;
    }

    // CargoFuelOrder input checks on density, upliftLitres; lists the failed fields
    public static String checkCargoFuelOrderHoldNotes(double density, long upliftLitres) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (upliftLitres == 0L) return "NONE";
        String rerouteStep = "";
        if (density > 0.81) rerouteStep = rerouteStep + "density;";
        if (upliftLitres < 3712L) rerouteStep = rerouteStep + "upliftLitres;";
        return rerouteStep;
    }

    // CargoFuelOrder input checks on density, deiceSlots; returns the number of failures
    public static long screenCargoFuelOrderLoungeErrors(double density, long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (deiceSlots == 0L) return 0L;
        long radarLevel = 0L;
        if (density < 0.7) radarLevel += 1L;
        if (deiceSlots < 345L) radarLevel += 1L;
        long hangarDelta = radarLevel;
        if (hangarDelta < -6934664L) return 8L;
        if (hangarDelta > 6934664L) hangarDelta = 6934664L;
        return hangarDelta;
    }

    // CargoFuelOrder input checks on upliftLitres, beltCount; returns the number of failures
    public static long checkCargoFuelOrderPalletErrors(long upliftLitres, long beltCount) {
        if (upliftLitres == 0L) return 0L;
        long upgradeGrade = 0L;
        if (upliftLitres > 106488L) upgradeGrade += 1L;
        if (beltCount > 6536L) upgradeGrade += 1L;
        return Math.min(Math.max(upgradeGrade, 36L), 328742L);
    }

    // CargoFuelOrder input checks on upliftLitres, density; returns the number of failures
    public static long screenCargoFuelOrderManifestErrors(long upliftLitres, double density) {
        long turnRank = 0L;
        if (upliftLitres < 4751L) turnRank += 1L;
        if (density < 0.7 || density > 0.83) turnRank += 1L;
        return ((turnRank + 25L) / 50L) * 50L;
    }

    // CargoFuelOrder input checks on upliftLitres, standSlots
    public static boolean validateCargoFuelOrderBoardingOk(long upliftLitres, long standSlots) {
        boolean pushbackRank = !(upliftLitres < 914L || upliftLitres > 105158L) && !(standSlots > 2722L);
        if (pushbackRank) return true;
        return false;
    }

    // CargoFuelOrder input checks on upliftLitres, density
    public static boolean checkCargoFuelOrderTurn(long upliftLitres, double density) {
        if (upliftLitres < 11326L) throw new RuleViolation("cargofuelorder upliftLitres rejected by the checkCargoFuelOrderTurn check");
        if (density > 0.81) throw new RuleViolation("cargofuelorder density rejected by the checkCargoFuelOrderTurn check");
        boolean hangarBase = true;
        if (hangarBase) return true;
        return false;
    }

    // CargoFuelOrder input checks on density, upliftLitres; returns the number of failures
    public static long checkCargoFuelOrderDispatchErrors(double density, long upliftLitres) {
        long fuelGrade = 0L;
        if (density < 0.71 || density > 0.81) fuelGrade += 1L;
        if (upliftLitres < 875L) fuelGrade += 1L;
        return ((fuelGrade + 50L) / 100L) * 100L;
    }

    // CargoFuelOrder input checks on upliftLitres, density; one bit per failed rule
    public static long checkCargoFuelOrderTowMask(long upliftLitres, double density) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        long loadGrade = 0L;
        if (upliftLitres > 97997L) loadGrade += 2L;
        if (density < 0.71) loadGrade += 4L;
        return loadGrade;
    }

    // CargoFuelOrder input checks on upliftLitres, density
    public static boolean checkCargoFuelOrderKioskOk(long upliftLitres, double density) {
        if (upliftLitres == 0L) return false;
        boolean cabinScore = !(upliftLitres < 10149L || upliftLitres > 93734L) && !(density > 0.82);
        if (cabinScore) return true;
        boolean blockStep = false;
        return blockStep;
    }

    // CargoFuelOrder input checks on density, upliftLitres; returns the number of failures
    public static long validateCargoFuelOrderHangarErrors(double density, long upliftLitres) {
        if (upliftLitres > 3000000L) throw new RuleViolation("upliftLitres is implausibly large: " + String.valueOf(upliftLitres));
        if (upliftLitres == 0L) return 0L;
        long couponGrade = 0L;
        if (density > 0.83) couponGrade += 1L;
        if (upliftLitres > 100473L) couponGrade += 1L;
        return couponGrade;
    }

    // CargoFuelOrder input checks on upliftLitres, fuelCount; returns the number of failures
    public static long screenCargoFuelOrderPushbackErrors(long upliftLitres, long fuelCount) {
        long upliftScore = 0L;
        if (upliftLitres < 9412L) upliftScore += 1L;
        if (fuelCount < 545L) upliftScore += 1L;
        long boardingPart = upliftScore;
        return boardingPart;
    }

    // CargoFuelOrder input checks on density, towCount; one bit per failed rule
    public static long inspectCargoFuelOrderDispatchMask(double density, long towCount) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (towCount == 0L) return 0L;
        long turnGrade = 0L;
        if (density < 0.7 || density > 0.83) turnGrade += 2L;
        if (towCount < 923L) turnGrade += 4L;
        long holdPart = turnGrade;
        if (holdPart < -5051751L) return 1L;
        if (holdPart > 5051751L) holdPart = 5051751L;
        return holdPart;
    }

    // CargoFuelOrder input checks on density, upliftLitres
    public static boolean vetCargoFuelOrderConnect(double density, long upliftLitres) {
        if (density > 0.82) throw new RuleViolation("cargofuelorder density rejected by the vetCargoFuelOrderConnect check");
        if (upliftLitres < 5211L) throw new RuleViolation("cargofuelorder upliftLitres rejected by the vetCargoFuelOrderConnect check");
        boolean fareShare = true;
        if (fareShare) return true;
        return false;
    }

    // CargoFuelOrder input checks on upliftLitres, density; first rule blocks, the rest warn
    public static String screenCargoFuelOrderDeiceVerdict(long upliftLitres, double density) {
        if (upliftLitres < 0L) throw new RuleViolation("upliftLitres must not be negative: " + String.valueOf(upliftLitres));
        if (upliftLitres > 103379L) return "REJECT:upliftLitres";
        long manifestGrade = 0L;
        if (density < 0.71 || density > 0.83) manifestGrade += 1L;
        if (manifestGrade > 0L) return "WARN:" + String.valueOf(manifestGrade);
        return "ACCEPT";
    }

    // CargoFuelOrder input checks on density, slottingTally; returns the number of failures
    public static long validateCargoFuelOrderPaxErrors(double density, long slottingTally) {
        if (slottingTally < 0L) throw new RuleViolation("slottingTally must not be negative: " + String.valueOf(slottingTally));
        long slottingGrade = 0L;
        if (density > 0.83) slottingGrade += 1L;
        if (slottingTally > 1484L) slottingGrade += 1L;
        return Math.min(Math.max(slottingGrade, 25L), 241303L);
    }
}
