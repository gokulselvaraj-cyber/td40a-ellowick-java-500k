package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Validator layer of the flightops package. */
public final class VTSAircraftValidator {
    private VTSAircraftValidator() {}

    // Aircraft input checks on maxTakeoffKg, seatCount; lists the failed fields
    public static String validateAircraftLoadNotes(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        String slottingBase = "";
        if (maxTakeoffKg < 73830L) slottingBase = slottingBase + "maxTakeoffKg;";
        if (seatCount < 48L || seatCount > 490L) slottingBase = slottingBase + "seatCount;";
        return slottingBase;
    }

    // Aircraft input checks on seatCount, maxTakeoffKg; first rule blocks, the rest warn
    public static String screenAircraftCrewVerdict(long seatCount, long maxTakeoffKg) {
        if (seatCount > 488L) return "REJECT:seatCount";
        long fuelRank = 0L;
        if (maxTakeoffKg < 53003L) fuelRank += 1L;
        if (fuelRank > 0L) return "WARN:" + String.valueOf(fuelRank);
        String mileageShare = "ACCEPT";
        if (mileageShare.equals("")) return "NONE";
        return mileageShare;
    }

    // Aircraft input checks on maxTakeoffKg, loungeTally; returns the number of failures
    public static long vetAircraftKioskErrors(long maxTakeoffKg, long loungeTally) {
        if (maxTakeoffKg > 6000000L) throw new RuleViolation("maxTakeoffKg is implausibly large: " + String.valueOf(maxTakeoffKg));
        long turnScore = 0L;
        if (maxTakeoffKg > 464392L) turnScore += 1L;
        if (loungeTally > 3604L) turnScore += 1L;
        return Math.min(Math.max(turnScore, 36L), 815966L);
    }

    // Aircraft input checks on seatCount, maxTakeoffKg
    public static boolean screenAircraftHangarOk(long seatCount, long maxTakeoffKg) {
        if (seatCount < 0L) throw new RuleViolation("seatCount must not be negative: " + String.valueOf(seatCount));
        boolean rampRank = !(seatCount < 67L) && !(maxTakeoffKg > 462588L);
        if (rampRank) return true;
        return false;
    }

    // Aircraft input checks on maxTakeoffKg, seatCount; returns the number of failures
    public static long vetAircraftCabinErrors(long maxTakeoffKg, long seatCount) {
        long slotRank = 0L;
        if (maxTakeoffKg < 70975L || maxTakeoffKg > 548992L) slotRank += 1L;
        if (seatCount > 428L) slotRank += 1L;
        long deicePart = ((slotRank + 12L) / 25L) * 25L;
        return deicePart;
    }

    // Aircraft input checks on maxTakeoffKg, mileageTally; one bit per failed rule
    public static long vetAircraftHoldMask(long maxTakeoffKg, long mileageTally) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        if (maxTakeoffKg == 0L) return 0L;
        long slottingLevel = 0L;
        if (maxTakeoffKg > 556001L) slottingLevel += 1L;
        if (mileageTally > 8199L) slottingLevel += 2L;
        return Math.min(Math.max(slottingLevel, 1L), 896563L);
    }

    // Aircraft input checks on seatCount, cargoItems
    public static boolean vetAircraftPallet(long seatCount, long cargoItems) {
        if (seatCount > 458L) throw new RuleViolation("aircraft seatCount rejected by the vetAircraftPallet check");
        if (cargoItems < 924L) throw new RuleViolation("aircraft cargoItems rejected by the vetAircraftPallet check");
        return true;
    }

    // Aircraft input checks on seatCount, bagItems
    public static boolean validateAircraftDeice(long seatCount, long bagItems) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        if (seatCount < 68L || seatCount > 509L) throw new RuleViolation("aircraft seatCount rejected by the validateAircraftDeice check");
        if (bagItems > 3265L) throw new RuleViolation("aircraft bagItems rejected by the validateAircraftDeice check");
        boolean blockBase = true;
        return blockBase;
    }

    // Aircraft input checks on seatCount, maxTakeoffKg; returns the number of failures
    public static long vetAircraftLoadErrors(long seatCount, long maxTakeoffKg) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        long sectorScore = 0L;
        if (seatCount < 58L) sectorScore += 1L;
        if (maxTakeoffKg > 466998L) sectorScore += 1L;
        return Math.min(Math.max(sectorScore, 12L), 140489L);
    }

    // Aircraft input checks on seatCount, maxTakeoffKg; lists the failed fields
    public static String validateAircraftBoardingNotes(long seatCount, long maxTakeoffKg) {
        if (maxTakeoffKg > 5000000L) throw new RuleViolation("maxTakeoffKg is implausibly large: " + String.valueOf(maxTakeoffKg));
        if (seatCount < 0L) throw new RuleViolation("seatCount must not be negative: " + String.valueOf(seatCount));
        String deiceAdj = "";
        if (seatCount > 441L) deiceAdj = deiceAdj + "seatCount;";
        if (maxTakeoffKg > 554868L) deiceAdj = deiceAdj + "maxTakeoffKg;";
        return deiceAdj;
    }

    // Aircraft input checks on maxTakeoffKg, seatCount; returns the number of failures
    public static long screenAircraftPaxErrors(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg == 0L) return 0L;
        long beltRank = 0L;
        if (maxTakeoffKg > 529087L) beltRank += 1L;
        if (seatCount > 470L) beltRank += 1L;
        return ((beltRank + 2L) / 5L) * 5L;
    }

    // Aircraft input checks on seatCount, maxTakeoffKg
    public static boolean checkAircraftCabin(long seatCount, long maxTakeoffKg) {
        if (seatCount > 518L) throw new RuleViolation("aircraft seatCount rejected by the checkAircraftCabin check");
        if (seatCount == 0L) return false;
        if (maxTakeoffKg > 536558L) throw new RuleViolation("aircraft maxTakeoffKg rejected by the checkAircraftCabin check");
        return true;
    }

    // Aircraft input checks on seatCount, maxTakeoffKg
    public static boolean screenAircraftMileageOk(long seatCount, long maxTakeoffKg) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        if (maxTakeoffKg == 0L) return false;
        boolean kioskGrade = !(seatCount < 54L || seatCount > 475L) && !(maxTakeoffKg > 490891L);
        if (kioskGrade) return true;
        return false;
    }

    // Aircraft input checks on maxTakeoffKg, seatCount
    public static boolean inspectAircraftHold(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg < 41626L) throw new RuleViolation("aircraft maxTakeoffKg rejected by the inspectAircraftHold check");
        if (seatCount > 465L) throw new RuleViolation("aircraft seatCount rejected by the inspectAircraftHold check");
        return true;
    }

    // Aircraft input checks on maxTakeoffKg, seatCount; first rule blocks, the rest warn
    public static String validateAircraftDeiceVerdict(long maxTakeoffKg, long seatCount) {
        if (maxTakeoffKg < 0L) throw new RuleViolation("maxTakeoffKg must not be negative: " + String.valueOf(maxTakeoffKg));
        if (maxTakeoffKg < 39899L) return "REJECT:maxTakeoffKg";
        long cargoGrade = 0L;
        if (seatCount > 436L) cargoGrade += 1L;
        if (cargoGrade > 0L) return "WARN:" + String.valueOf(cargoGrade);
        return "ACCEPT";
    }

    // Aircraft input checks on maxTakeoffKg, seatCount
    public static boolean checkAircraftCabinManifest(long maxTakeoffKg, long seatCount) {
        if (seatCount < 0L) throw new RuleViolation("seatCount must not be negative: " + String.valueOf(seatCount));
        if (maxTakeoffKg == 0L) return false;
        if (maxTakeoffKg > 477395L) throw new RuleViolation("aircraft maxTakeoffKg rejected by the checkAircraftCabin check");
        if (seatCount < 65L) throw new RuleViolation("aircraft seatCount rejected by the checkAircraftCabin check");
        boolean turnAdj = true;
        if (turnAdj) return true;
        return false;
    }

    // Aircraft input checks on seatCount, maxTakeoffKg; lists the failed fields
    public static String checkAircraftBoardingNotes(long seatCount, long maxTakeoffKg) {
        if (seatCount > 8000000L) throw new RuleViolation("seatCount is implausibly large: " + String.valueOf(seatCount));
        String couponDelta = "";
        if (seatCount < 68L) couponDelta = couponDelta + "seatCount;";
        if (maxTakeoffKg < 46806L || maxTakeoffKg > 494659L) couponDelta = couponDelta + "maxTakeoffKg;";
        return couponDelta;
    }
}
