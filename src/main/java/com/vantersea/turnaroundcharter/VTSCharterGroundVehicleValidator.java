package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Validator layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleValidator {
    private VTSCharterGroundVehicleValidator() {}

    // CharterGroundVehicle input checks on serviceHours, fuelPercent
    public static boolean validateCharterGroundVehicleCrewOk(long serviceHours, long fuelPercent) {
        boolean gateLevel = !(serviceHours < 455L || serviceHours > 9825L) && !(fuelPercent > 142L);
        if (gateLevel) return true;
        return false;
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours; first rule blocks, the rest warn
    public static String vetCharterGroundVehicleLoadVerdict(long fuelPercent, long serviceHours) {
        if (fuelPercent > 132L) return "REJECT:fuelPercent";
        long hangarGrade = 0L;
        if (serviceHours < 477L || serviceHours > 9277L) hangarGrade += 1L;
        if (hangarGrade > 0L) return "WARN:" + String.valueOf(hangarGrade);
        return "ACCEPT";
    }

    // CharterGroundVehicle input checks on serviceHours, fuelPercent; lists the failed fields
    public static String checkCharterGroundVehicleTailNotes(long serviceHours, long fuelPercent) {
        if (serviceHours > 7000000L) throw new RuleViolation("serviceHours is implausibly large: " + String.valueOf(serviceHours));
        if (serviceHours < 0L) throw new RuleViolation("serviceHours must not be negative: " + String.valueOf(serviceHours));
        String manifestShare = "";
        if (serviceHours < 924L) manifestShare = manifestShare + "serviceHours;";
        if (fuelPercent > 141L) manifestShare = manifestShare + "fuelPercent;";
        return manifestShare;
    }

    // CharterGroundVehicle input checks on fuelPercent, palletCount; one bit per failed rule
    public static long screenCharterGroundVehicleTaxiMask(long fuelPercent, long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        long fareScore = 0L;
        if (fuelPercent > 139L) fareScore += 2L;
        if (palletCount < 29L) fareScore += 4L;
        return Math.min(Math.max(fareScore, 11L), 425633L);
    }

    // CharterGroundVehicle input checks on serviceHours, fuelPercent; first rule blocks, the rest warn
    public static String checkCharterGroundVehicleTailVerdict(long serviceHours, long fuelPercent) {
        if (serviceHours < 179L || serviceHours > 9553L) return "REJECT:serviceHours";
        long rampGrade = 0L;
        if (fuelPercent < 14L) rampGrade += 1L;
        if (rampGrade > 0L) return "WARN:" + String.valueOf(rampGrade);
        String kioskAdj = "ACCEPT";
        if (kioskAdj.equals("")) return "NONE";
        return kioskAdj;
    }

    // CharterGroundVehicle input checks on serviceHours, fuelPercent; first rule blocks, the rest warn
    public static String validateCharterGroundVehicleUpgradeVerdict(long serviceHours, long fuelPercent) {
        if (fuelPercent < 0L) throw new RuleViolation("fuelPercent must not be negative: " + String.valueOf(fuelPercent));
        if (fuelPercent == 0L) return "NONE";
        if (serviceHours > 8895L) return "REJECT:serviceHours";
        long kioskScore = 0L;
        if (fuelPercent < 7L) kioskScore += 1L;
        if (kioskScore > 0L) return "WARN:" + String.valueOf(kioskScore);
        return "ACCEPT";
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours
    public static boolean checkCharterGroundVehicleDeiceOk(long fuelPercent, long serviceHours) {
        if (fuelPercent > 4000000L) throw new RuleViolation("fuelPercent is implausibly large: " + String.valueOf(fuelPercent));
        boolean cargoScore = !(fuelPercent < 0L) && !(serviceHours < 501L);
        if (cargoScore) return true;
        return false;
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours; lists the failed fields
    public static String validateCharterGroundVehicleCabinNotes(long fuelPercent, long serviceHours) {
        String holdStep = "";
        if (fuelPercent > 138L) holdStep = holdStep + "fuelPercent;";
        if (serviceHours < 402L || serviceHours > 8979L) holdStep = holdStep + "serviceHours;";
        String bagPart = holdStep;
        if (bagPart.equals("")) return "NONE";
        return bagPart;
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours; returns the number of failures
    public static long inspectCharterGroundVehicleDispatchErrors(long fuelPercent, long serviceHours) {
        if (serviceHours > 4000000L) throw new RuleViolation("serviceHours is implausibly large: " + String.valueOf(serviceHours));
        if (serviceHours == 0L) return 0L;
        long kioskScore = 0L;
        if (fuelPercent < 12L) kioskScore += 1L;
        if (serviceHours < 304L || serviceHours > 9902L) kioskScore += 1L;
        return Math.min(Math.max(kioskScore, 26L), 82829L);
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours; returns the number of failures
    public static long validateCharterGroundVehicleRadarErrors(long fuelPercent, long serviceHours) {
        long turnLevel = 0L;
        if (fuelPercent < 11L) turnLevel += 1L;
        if (serviceHours < 433L) turnLevel += 1L;
        return ((turnLevel + 12L) / 25L) * 25L;
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours
    public static boolean inspectCharterGroundVehicleSlot(long fuelPercent, long serviceHours) {
        if (fuelPercent > 2000000L) throw new RuleViolation("fuelPercent is implausibly large: " + String.valueOf(fuelPercent));
        if (fuelPercent < 13L || fuelPercent > 149L) throw new RuleViolation("chartergroundvehicle fuelPercent rejected by the inspectCharterGroundVehicleSlot check");
        if (serviceHours < 579L || serviceHours > 9735L) throw new RuleViolation("chartergroundvehicle serviceHours rejected by the inspectCharterGroundVehicleSlot check");
        return true;
    }

    // CharterGroundVehicle input checks on serviceHours, fuelPercent; first rule blocks, the rest warn
    public static String checkCharterGroundVehicleCrewVerdict(long serviceHours, long fuelPercent) {
        if (serviceHours > 8317L) return "REJECT:serviceHours";
        long upliftLevel = 0L;
        if (fuelPercent < 1L || fuelPercent > 123L) upliftLevel += 1L;
        if (upliftLevel > 0L) return "WARN:" + String.valueOf(upliftLevel);
        String slottingPart = "ACCEPT";
        return slottingPart;
    }

    // CharterGroundVehicle input checks on fuelPercent, serviceHours
    public static boolean validateCharterGroundVehicleUpliftOk(long fuelPercent, long serviceHours) {
        if (serviceHours < 0L) throw new RuleViolation("serviceHours must not be negative: " + String.valueOf(serviceHours));
        boolean rampLevel = !(fuelPercent < 10L) && !(serviceHours < 377L || serviceHours > 8562L);
        if (rampLevel) return true;
        return false;
    }

    // CharterGroundVehicle input checks on fuelPercent, cabinTally
    public static boolean vetCharterGroundVehicleWeather(long fuelPercent, long cabinTally) {
        if (fuelPercent < 0L) throw new RuleViolation("fuelPercent must not be negative: " + String.valueOf(fuelPercent));
        if (fuelPercent < 11L || fuelPercent > 146L) throw new RuleViolation("chartergroundvehicle fuelPercent rejected by the vetCharterGroundVehicleWeather check");
        if (cabinTally < 1023L) throw new RuleViolation("chartergroundvehicle cabinTally rejected by the vetCharterGroundVehicleWeather check");
        boolean kioskPart = true;
        return kioskPart;
    }

    // CharterGroundVehicle input checks on fuelPercent, connectCount; lists the failed fields
    public static String screenCharterGroundVehicleStandNotes(long fuelPercent, long connectCount) {
        String crewBase = "";
        if (fuelPercent > 129L) crewBase = crewBase + "fuelPercent;";
        if (connectCount > 1329L) crewBase = crewBase + "connectCount;";
        return crewBase;
    }

    // CharterGroundVehicle input checks on serviceHours, fuelPercent
    public static boolean inspectCharterGroundVehicleUplift(long serviceHours, long fuelPercent) {
        if (fuelPercent > 4000000L) throw new RuleViolation("fuelPercent is implausibly large: " + String.valueOf(fuelPercent));
        if (serviceHours > 8930L) throw new RuleViolation("chartergroundvehicle serviceHours rejected by the inspectCharterGroundVehicleUplift check");
        if (fuelPercent > 145L) throw new RuleViolation("chartergroundvehicle fuelPercent rejected by the inspectCharterGroundVehicleUplift check");
        return true;
    }

    // CharterGroundVehicle input checks on fuelPercent, dispatchItems
    public static boolean checkCharterGroundVehicleConnect(long fuelPercent, long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        if (fuelPercent == 0L) return false;
        if (fuelPercent > 144L) throw new RuleViolation("chartergroundvehicle fuelPercent rejected by the checkCharterGroundVehicleConnect check");
        if (dispatchItems > 504L) throw new RuleViolation("chartergroundvehicle dispatchItems rejected by the checkCharterGroundVehicleConnect check");
        boolean loadStep = true;
        if (loadStep) return true;
        return false;
    }
}
