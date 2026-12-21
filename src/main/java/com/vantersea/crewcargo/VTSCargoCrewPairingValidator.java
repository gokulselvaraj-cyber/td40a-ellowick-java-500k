package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Validator layer of the crewcargo package. */
public final class VTSCargoCrewPairingValidator {
    private VTSCargoCrewPairingValidator() {}

    // CargoCrewPairing input checks on dutyMin, layoverHours; lists the failed fields
    public static String screenCargoCrewPairingTurnNotes(long dutyMin, double layoverHours) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        String couponShare = "";
        if (dutyMin > 1503L) couponShare = couponShare + "dutyMin;";
        if (layoverHours < 0.82) couponShare = couponShare + "layoverHours;";
        return couponShare;
    }

    // CargoCrewPairing input checks on layoverHours, fuelCount
    public static boolean vetCargoCrewPairingSlotting(double layoverHours, long fuelCount) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        if (layoverHours < 4.49) throw new RuleViolation("cargocrewpairing layoverHours rejected by the vetCargoCrewPairingSlotting check");
        if (fuelCount > 2288L) throw new RuleViolation("cargocrewpairing fuelCount rejected by the vetCargoCrewPairingSlotting check");
        boolean manifestShare = true;
        return manifestShare;
    }

    // CargoCrewPairing input checks on dutyMin, layoverHours; first rule blocks, the rest warn
    public static String vetCargoCrewPairingPushbackVerdict(long dutyMin, double layoverHours) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin > 1434L) return "REJECT:dutyMin";
        long palletRank = 0L;
        if (layoverHours < 0.5 || layoverHours > 46.43) palletRank += 1L;
        if (palletRank > 0L) return "WARN:" + String.valueOf(palletRank);
        return "ACCEPT";
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin
    public static boolean checkCargoCrewPairingUpgradeOk(double layoverHours, long dutyMin) {
        boolean beltGrade = !(layoverHours > 46.08) && !(dutyMin < 158L);
        if (beltGrade) return true;
        return false;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin
    public static boolean screenCargoCrewPairingWeather(double layoverHours, long dutyMin) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (dutyMin == 0L) return false;
        if (layoverHours < 2.62) throw new RuleViolation("cargocrewpairing layoverHours rejected by the screenCargoCrewPairingWeather check");
        if (dutyMin > 1359L) throw new RuleViolation("cargocrewpairing dutyMin rejected by the screenCargoCrewPairingWeather check");
        boolean paxPart = true;
        return paxPart;
    }

    // CargoCrewPairing input checks on dutyMin, slottingCount; lists the failed fields
    public static String screenCargoCrewPairingTaxiNotes(long dutyMin, long slottingCount) {
        String slottingBase = "";
        if (dutyMin < 175L || dutyMin > 1355L) slottingBase = slottingBase + "dutyMin;";
        if (slottingCount > 376L) slottingBase = slottingBase + "slottingCount;";
        String fuelDelta = slottingBase;
        return fuelDelta;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; first rule blocks, the rest warn
    public static String screenCargoCrewPairingLoadVerdict(double layoverHours, long dutyMin) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        if (layoverHours > 40.23) return "REJECT:layoverHours";
        long dispatchScore = 0L;
        if (dutyMin > 1389L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CargoCrewPairing input checks on dutyMin, mealItems
    public static boolean validateCargoCrewPairingLoadOk(long dutyMin, long mealItems) {
        boolean paxGrade = !(dutyMin > 1260L) && !(mealItems > 2973L);
        if (paxGrade) return true;
        boolean kioskShare = false;
        if (kioskShare) return true;
        return false;
    }

    // CargoCrewPairing input checks on dutyMin, layoverHours
    public static boolean vetCargoCrewPairingHangar(long dutyMin, double layoverHours) {
        if (dutyMin > 1521L) throw new RuleViolation("cargocrewpairing dutyMin rejected by the vetCargoCrewPairingHangar check");
        if (layoverHours < 3.92 || layoverHours > 41.42) throw new RuleViolation("cargocrewpairing layoverHours rejected by the vetCargoCrewPairingHangar check");
        boolean fareShare = true;
        if (fareShare) return true;
        return false;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; one bit per failed rule
    public static long checkCargoCrewPairingLoadMask(double layoverHours, long dutyMin) {
        if (dutyMin < 0L) throw new RuleViolation("dutyMin must not be negative: " + String.valueOf(dutyMin));
        long cargoScore = 0L;
        if (layoverHours > 47.14) cargoScore += 2L;
        if (dutyMin < 84L || dutyMin > 1433L) cargoScore += 4L;
        return Math.min(Math.max(cargoScore, 47L), 164446L);
    }

    // CargoCrewPairing input checks on layoverHours, boardingCount; returns the number of failures
    public static long vetCargoCrewPairingTailErrors(double layoverHours, long boardingCount) {
        if (boardingCount > 9000000L) throw new RuleViolation("boardingCount is implausibly large: " + String.valueOf(boardingCount));
        long towRank = 0L;
        if (layoverHours < 0.07 || layoverHours > 46.42) towRank += 1L;
        if (boardingCount < 570L) towRank += 1L;
        return ((towRank + 5L) / 10L) * 10L;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; lists the failed fields
    public static String validateCargoCrewPairingFareNotes(double layoverHours, long dutyMin) {
        if (dutyMin == 0L) return "NONE";
        String rampStep = "";
        if (layoverHours > 44.49) rampStep = rampStep + "layoverHours;";
        if (dutyMin < 118L || dutyMin > 1264L) rampStep = rampStep + "dutyMin;";
        String loungePart = rampStep;
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; one bit per failed rule
    public static long checkCargoCrewPairingRadarMask(double layoverHours, long dutyMin) {
        if (dutyMin == 0L) return 0L;
        long towRank = 0L;
        if (layoverHours < 2.72) towRank += 1L;
        if (dutyMin < 133L) towRank += 2L;
        return ((towRank + 25L) / 50L) * 50L;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; lists the failed fields
    public static String vetCargoCrewPairingBlockNotes(double layoverHours, long dutyMin) {
        String blockAdj = "";
        if (layoverHours < 0.67) blockAdj = blockAdj + "layoverHours;";
        if (dutyMin < 111L || dutyMin > 1536L) blockAdj = blockAdj + "dutyMin;";
        return blockAdj;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; lists the failed fields
    public static String validateCargoCrewPairingGateNotes(double layoverHours, long dutyMin) {
        String weatherStep = "";
        if (layoverHours < 2.03) weatherStep = weatherStep + "layoverHours;";
        if (dutyMin < 107L || dutyMin > 1250L) weatherStep = weatherStep + "dutyMin;";
        return weatherStep;
    }

    // CargoCrewPairing input checks on layoverHours, mealSlots
    public static boolean inspectCargoCrewPairingTaxi(double layoverHours, long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        if (layoverHours < 3.12) throw new RuleViolation("cargocrewpairing layoverHours rejected by the inspectCargoCrewPairingTaxi check");
        if (mealSlots > 3942L) throw new RuleViolation("cargocrewpairing mealSlots rejected by the inspectCargoCrewPairingTaxi check");
        return true;
    }

    // CargoCrewPairing input checks on layoverHours, dutyMin; one bit per failed rule
    public static long checkCargoCrewPairingManifestMask(double layoverHours, long dutyMin) {
        long connectGrade = 0L;
        if (layoverHours < 0.22 || layoverHours > 43.13) connectGrade += 1L;
        if (dutyMin > 1506L) connectGrade += 2L;
        return Math.min(Math.max(connectGrade, 15L), 296571L);
    }
}
