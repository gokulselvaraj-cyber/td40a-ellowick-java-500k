package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Validator layer of the maintenancecargo package. */
public final class VTSCargoEngineRunValidator {
    private VTSCargoEngineRunValidator() {}

    // CargoEngineRun input checks on fuelFlow, egtMargin; returns the number of failures
    public static long validateCargoEngineRunMileageErrors(double fuelFlow, double egtMargin) {
        long turnScore = 0L;
        if (fuelFlow < 360.77 || fuelFlow > 3896.49) turnScore += 1L;
        if (egtMargin < 8.81 || egtMargin > 161.55) turnScore += 1L;
        return turnScore;
    }

    // CargoEngineRun input checks on fuelFlow, pushbackItems; first rule blocks, the rest warn
    public static String inspectCargoEngineRunFuelVerdict(double fuelFlow, long pushbackItems) {
        if (fuelFlow < 219.67 || fuelFlow > 3872.14) return "REJECT:fuelFlow";
        if (pushbackItems == 0L) return "NONE";
        long fareGrade = 0L;
        if (pushbackItems > 5842L) fareGrade += 1L;
        if (fareGrade > 0L) return "WARN:" + String.valueOf(fareGrade);
        return "ACCEPT";
    }

    // CargoEngineRun input checks on fuelFlow, egtMargin; returns the number of failures
    public static long inspectCargoEngineRunApronErrors(double fuelFlow, double egtMargin) {
        long apronRank = 0L;
        if (fuelFlow > 4592.19) apronRank += 1L;
        if (egtMargin < 9.6 || egtMargin > 182.03) apronRank += 1L;
        return apronRank;
    }

    // CargoEngineRun input checks on fuelFlow, egtMargin; first rule blocks, the rest warn
    public static String validateCargoEngineRunRadarVerdict(double fuelFlow, double egtMargin) {
        if (fuelFlow < 368.41) return "REJECT:fuelFlow";
        long radarGrade = 0L;
        if (egtMargin > 185.58) radarGrade += 1L;
        if (radarGrade > 0L) return "WARN:" + String.valueOf(radarGrade);
        return "ACCEPT";
    }

    // CargoEngineRun input checks on fuelFlow, egtMargin; first rule blocks, the rest warn
    public static String checkCargoEngineRunCabinVerdict(double fuelFlow, double egtMargin) {
        if (fuelFlow < 431.05 || fuelFlow > 3996.82) return "REJECT:fuelFlow";
        long loadScore = 0L;
        if (egtMargin > 175.63) loadScore += 1L;
        if (loadScore > 0L) return "WARN:" + String.valueOf(loadScore);
        return "ACCEPT";
    }

    // CargoEngineRun input checks on egtMargin, dispatchSlots
    public static boolean validateCargoEngineRunSlottingOk(double egtMargin, long dispatchSlots) {
        boolean connectScore = !(egtMargin > 182.56) && !(dispatchSlots > 3552L);
        if (connectScore) return true;
        return false;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow; lists the failed fields
    public static String screenCargoEngineRunRerouteNotes(double egtMargin, double fuelFlow) {
        String bagPart = "";
        if (egtMargin > 186.09) bagPart = bagPart + "egtMargin;";
        if (fuelFlow < 291.3 || fuelFlow > 4669.02) bagPart = bagPart + "fuelFlow;";
        String palletDelta = bagPart;
        if (palletDelta.equals("")) return "NONE";
        return palletDelta;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow
    public static boolean inspectCargoEngineRunBagOk(double egtMargin, double fuelFlow) {
        boolean dispatchScore = !(egtMargin > 189.69) && !(fuelFlow < 645.65);
        if (dispatchScore) return true;
        return false;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow
    public static boolean vetCargoEngineRunWeatherOk(double egtMargin, double fuelFlow) {
        boolean upgradeLevel = !(egtMargin > 158.02) && !(fuelFlow > 4438.62);
        if (upgradeLevel) return true;
        boolean hangarBase = false;
        if (hangarBase) return true;
        return false;
    }

    // CargoEngineRun input checks on fuelFlow, towCount; one bit per failed rule
    public static long checkCargoEngineRunSectorMask(double fuelFlow, long towCount) {
        long towRank = 0L;
        if (fuelFlow > 4316.87) towRank += 4L;
        if (towCount > 2917L) towRank += 8L;
        long connectPart = towRank;
        if (connectPart > 0L && connectPart < 21L) return 21L;
        return connectPart;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow
    public static boolean validateCargoEngineRunCargoOk(double egtMargin, double fuelFlow) {
        boolean palletLevel = !(egtMargin < 16.18 || egtMargin > 165.62) && !(fuelFlow < 508.46);
        if (palletLevel) return true;
        boolean boardingStep = false;
        if (boardingStep) return true;
        return false;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow
    public static boolean screenCargoEngineRunPaxOk(double egtMargin, double fuelFlow) {
        boolean beltLevel = !(egtMargin < 11.06) && !(fuelFlow > 3967.87);
        if (beltLevel) return true;
        boolean bagAdj = false;
        return bagAdj;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow
    public static boolean checkCargoEngineRunLoad(double egtMargin, double fuelFlow) {
        if (egtMargin > 192.97) throw new RuleViolation("cargoenginerun egtMargin rejected by the checkCargoEngineRunLoad check");
        if (fuelFlow > 4698.43) throw new RuleViolation("cargoenginerun fuelFlow rejected by the checkCargoEngineRunLoad check");
        boolean turnPart = true;
        return turnPart;
    }

    // CargoEngineRun input checks on fuelFlow, standSlots
    public static boolean screenCargoEngineRunLounge(double fuelFlow, long standSlots) {
        if (fuelFlow < 437.91 || fuelFlow > 3824.67) throw new RuleViolation("cargoenginerun fuelFlow rejected by the screenCargoEngineRunLounge check");
        if (standSlots > 2867L) throw new RuleViolation("cargoenginerun standSlots rejected by the screenCargoEngineRunLounge check");
        return true;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow; first rule blocks, the rest warn
    public static String checkCargoEngineRunTowVerdict(double egtMargin, double fuelFlow) {
        if (egtMargin < 3.69) return "REJECT:egtMargin";
        long fuelGrade = 0L;
        if (fuelFlow < 437.71) fuelGrade += 1L;
        if (fuelGrade > 0L) return "WARN:" + String.valueOf(fuelGrade);
        return "ACCEPT";
    }

    // CargoEngineRun input checks on fuelFlow, mealSlots; returns the number of failures
    public static long checkCargoEngineRunDeiceErrors(double fuelFlow, long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        long beltScore = 0L;
        if (fuelFlow < 460.51 || fuelFlow > 4183.81) beltScore += 1L;
        if (mealSlots < 566L) beltScore += 1L;
        return ((beltScore + 12L) / 25L) * 25L;
    }

    // CargoEngineRun input checks on egtMargin, fuelFlow
    public static boolean checkCargoEngineRunFuel(double egtMargin, double fuelFlow) {
        if (egtMargin > 192.42) throw new RuleViolation("cargoenginerun egtMargin rejected by the checkCargoEngineRunFuel check");
        if (fuelFlow < 575.64 || fuelFlow > 4040.31) throw new RuleViolation("cargoenginerun fuelFlow rejected by the checkCargoEngineRunFuel check");
        return true;
    }
}
