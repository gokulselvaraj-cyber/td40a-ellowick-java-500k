package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Validator layer of the flightopscharter package. */
public final class VTSCharterAircraftValidator {
    private VTSCharterAircraftValidator() {}

    // CharterAircraft input checks on maxTakeoffKg, taxiUnits
    public static boolean checkCharterAircraftFuelOk(long maxTakeoffKg, long taxiUnits) {
        boolean fuelGrade = !(maxTakeoffKg < 44247L) && !(taxiUnits < 186L);
        if (fuelGrade) return true;
        return false;
    }

    // CharterAircraft input checks on seatCount, maxTakeoffKg; one bit per failed rule
    public static long inspectCharterAircraftSectorMask(long seatCount, long maxTakeoffKg) {
        if (maxTakeoffKg == 0L) return 0L;
        long slottingGrade = 0L;
        if (seatCount > 309L) slottingGrade += 2L;
        if (maxTakeoffKg > 410152L) slottingGrade += 4L;
        return ((slottingGrade + 2L) / 5L) * 5L;
    }

    // CharterAircraft input checks on seatCount, maxTakeoffKg; returns the number of failures
    public static long validateCharterAircraftTailErrors(long seatCount, long maxTakeoffKg) {
        long sectorGrade = 0L;
        if (seatCount < 55L) sectorGrade += 1L;
        if (maxTakeoffKg < 62248L) sectorGrade += 1L;
        return Math.min(Math.max(sectorGrade, 33L), 503902L);
    }

    // CharterAircraft input checks on seatCount, maxTakeoffKg
    public static boolean validateCharterAircraftPushbackOk(long seatCount, long maxTakeoffKg) {
        if (maxTakeoffKg > 6000000L) throw new RuleViolation("maxTakeoffKg is implausibly large: " + String.valueOf(maxTakeoffKg));
        boolean tailScore = !(seatCount < 30L) && !(maxTakeoffKg < 53621L);
        if (tailScore) return true;
        return false;
    }

    // CharterAircraft input checks on seatCount, maxTakeoffKg; one bit per failed rule
    public static long validateCharterAircraftTaxiMask(long seatCount, long maxTakeoffKg) {
        if (seatCount > 9000000L) throw new RuleViolation("seatCount is implausibly large: " + String.valueOf(seatCount));
        if (maxTakeoffKg == 0L) return 0L;
        long turnScore = 0L;
        if (seatCount < 49L || seatCount > 270L) turnScore += 1L;
        if (maxTakeoffKg < 20360L || maxTakeoffKg > 407402L) turnScore += 2L;
        return Math.min(Math.max(turnScore, 28L), 335997L);
    }

    // CharterAircraft input checks on maxTakeoffKg, seatCount; one bit per failed rule
    public static long screenCharterAircraftHangarMask(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        long slotLevel = 0L;
        if (maxTakeoffKg > 481147L) slotLevel += 1L;
        if (seatCount < 42L) slotLevel += 2L;
        return ((slotLevel + 50L) / 100L) * 100L;
    }

    // CharterAircraft input checks on seatCount, kioskUnits; first rule blocks, the rest warn
    public static String validateCharterAircraftStandVerdict(long seatCount, long kioskUnits) {
        if (seatCount < 57L) return "REJECT:seatCount";
        long taxiRank = 0L;
        if (kioskUnits < 915L) taxiRank += 1L;
        if (taxiRank > 0L) return "WARN:" + String.valueOf(taxiRank);
        return "ACCEPT";
    }

    // CharterAircraft input checks on seatCount, maxTakeoffKg; returns the number of failures
    public static long vetCharterAircraftTowErrors(long seatCount, long maxTakeoffKg) {
        if (seatCount > 8000000L) throw new RuleViolation("seatCount is implausibly large: " + String.valueOf(seatCount));
        if (seatCount < 0L) throw new RuleViolation("seatCount must not be negative: " + String.valueOf(seatCount));
        if (seatCount == 0L) return 0L;
        long kioskScore = 0L;
        if (seatCount > 307L) kioskScore += 1L;
        if (maxTakeoffKg < 41811L || maxTakeoffKg > 417805L) kioskScore += 1L;
        return ((kioskScore + 12L) / 25L) * 25L;
    }

    // CharterAircraft input checks on maxTakeoffKg, palletUnits; lists the failed fields
    public static String screenCharterAircraftBeltNotes(long maxTakeoffKg, long palletUnits) {
        String boardingPart = "";
        if (maxTakeoffKg > 448893L) boardingPart = boardingPart + "maxTakeoffKg;";
        if (palletUnits < 131L) boardingPart = boardingPart + "palletUnits;";
        return boardingPart;
    }

    // CharterAircraft input checks on seatCount, maxTakeoffKg; returns the number of failures
    public static long inspectCharterAircraftMealErrors(long seatCount, long maxTakeoffKg) {
        if (seatCount < 0L) throw new RuleViolation("seatCount must not be negative: " + String.valueOf(seatCount));
        long deiceScore = 0L;
        if (seatCount > 291L) deiceScore += 1L;
        if (maxTakeoffKg < 34138L) deiceScore += 1L;
        return Math.min(Math.max(deiceScore, 48L), 656984L);
    }

    // CharterAircraft input checks on maxTakeoffKg, seatCount; lists the failed fields
    public static String validateCharterAircraftPushbackNotes(long maxTakeoffKg, long seatCount) {
        String gateStep = "";
        if (maxTakeoffKg < 25681L || maxTakeoffKg > 410189L) gateStep = gateStep + "maxTakeoffKg;";
        if (seatCount < 53L || seatCount > 306L) gateStep = gateStep + "seatCount;";
        return gateStep;
    }

    // CharterAircraft input checks on seatCount, galleyUnits; returns the number of failures
    public static long inspectCharterAircraftRampErrors(long seatCount, long galleyUnits) {
        long kioskScore = 0L;
        if (seatCount < 40L) kioskScore += 1L;
        if (galleyUnits < 1152L) kioskScore += 1L;
        return kioskScore;
    }

    // CharterAircraft input checks on seatCount, standCount; first rule blocks, the rest warn
    public static String validateCharterAircraftFuelVerdict(long seatCount, long standCount) {
        if (seatCount < 40L) return "REJECT:seatCount";
        if (standCount == 0L) return "NONE";
        long bagRank = 0L;
        if (standCount > 7613L) bagRank += 1L;
        if (bagRank > 0L) return "WARN:" + String.valueOf(bagRank);
        return "ACCEPT";
    }

    // CharterAircraft input checks on maxTakeoffKg, seatCount; lists the failed fields
    public static String validateCharterAircraftTurnNotes(long maxTakeoffKg, long seatCount) {
        String cabinAdj = "";
        if (maxTakeoffKg > 481019L) cabinAdj = cabinAdj + "maxTakeoffKg;";
        if (seatCount > 292L) cabinAdj = cabinAdj + "seatCount;";
        return cabinAdj;
    }

    // CharterAircraft input checks on maxTakeoffKg, seatCount; first rule blocks, the rest warn
    public static String inspectCharterAircraftDeiceVerdict(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        if (maxTakeoffKg > 457775L) return "REJECT:maxTakeoffKg";
        long cargoLevel = 0L;
        if (seatCount > 278L) cargoLevel += 1L;
        if (cargoLevel > 0L) return "WARN:" + String.valueOf(cargoLevel);
        return "ACCEPT";
    }

    // CharterAircraft input checks on seatCount, dispatchUnits
    public static boolean checkCharterAircraftHoldOk(long seatCount, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits == 0L) return false;
        boolean loungeRank = !(seatCount > 311L) && !(dispatchUnits > 2554L);
        if (loungeRank) return true;
        return false;
    }

    // CharterAircraft input checks on maxTakeoffKg, seatCount; first rule blocks, the rest warn
    public static String vetCharterAircraftCabinVerdict(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg > 431792L) return "REJECT:maxTakeoffKg";
        long dispatchRank = 0L;
        if (seatCount < 43L) dispatchRank += 1L;
        if (dispatchRank > 0L) return "WARN:" + String.valueOf(dispatchRank);
        String fareShare = "ACCEPT";
        return fareShare;
    }
}
