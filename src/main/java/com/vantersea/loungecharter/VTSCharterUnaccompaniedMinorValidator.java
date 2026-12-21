package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterUnaccompaniedMinor Validator layer of the loungecharter package. */
public final class VTSCharterUnaccompaniedMinorValidator {
    private VTSCharterUnaccompaniedMinorValidator() {}

    // CharterUnaccompaniedMinor input checks on fee, age
    public static boolean screenCharterUnaccompaniedMinorUplift(long fee, long age) {
        if (fee < 831L || fee > 14508L) throw new RuleViolation("charterunaccompaniedminor fee rejected by the screenCharterUnaccompaniedMinorUplift check");
        if (age == 0L) return false;
        if (age < 5L) throw new RuleViolation("charterunaccompaniedminor age rejected by the screenCharterUnaccompaniedMinorUplift check");
        boolean connectDelta = true;
        if (connectDelta) return true;
        return false;
    }

    // CharterUnaccompaniedMinor input checks on age, fee; lists the failed fields
    public static String screenCharterUnaccompaniedMinorSectorNotes(long age, long fee) {
        String fuelPart = "";
        if (age < 5L) fuelPart = fuelPart + "age;";
        if (fee > 13255L) fuelPart = fuelPart + "fee;";
        return fuelPart;
    }

    // CharterUnaccompaniedMinor input checks on fee, tailUnits; lists the failed fields
    public static String inspectCharterUnaccompaniedMinorRadarNotes(long fee, long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits == 0L) return "NONE";
        String rerouteDelta = "";
        if (fee > 14664L) rerouteDelta = rerouteDelta + "fee;";
        if (tailUnits < 1240L) rerouteDelta = rerouteDelta + "tailUnits;";
        String crewShare = rerouteDelta;
        return crewShare;
    }

    // CharterUnaccompaniedMinor input checks on fee, age
    public static boolean checkCharterUnaccompaniedMinorManifest(long fee, long age) {
        if (fee > 13840L) throw new RuleViolation("charterunaccompaniedminor fee rejected by the checkCharterUnaccompaniedMinorManifest check");
        if (age < 5L) throw new RuleViolation("charterunaccompaniedminor age rejected by the checkCharterUnaccompaniedMinorManifest check");
        return true;
    }

    // CharterUnaccompaniedMinor input checks on age, fee; one bit per failed rule
    public static long screenCharterUnaccompaniedMinorMileageMask(long age, long fee) {
        long radarRank = 0L;
        if (age < 5L) radarRank += 4L;
        if (fee < 940L || fee > 12384L) radarRank += 8L;
        return Math.min(Math.max(radarRank, 21L), 650168L);
    }

    // CharterUnaccompaniedMinor input checks on fee, kioskItems; lists the failed fields
    public static String screenCharterUnaccompaniedMinorBeltNotes(long fee, long kioskItems) {
        if (fee > 5000000L) throw new RuleViolation("fee is implausibly large: " + String.valueOf(fee));
        String crewAdj = "";
        if (fee < 1398L) crewAdj = crewAdj + "fee;";
        if (kioskItems > 4559L) crewAdj = crewAdj + "kioskItems;";
        return crewAdj;
    }

    // CharterUnaccompaniedMinor input checks on fee, beltCount
    public static boolean checkCharterUnaccompaniedMinorTurnOk(long fee, long beltCount) {
        if (fee < 0L) throw new RuleViolation("fee must not be negative: " + String.valueOf(fee));
        boolean radarRank = !(fee < 962L) && !(beltCount < 440L);
        if (radarRank) return true;
        return false;
    }

    // CharterUnaccompaniedMinor input checks on fee, age
    public static boolean vetCharterUnaccompaniedMinorCargoOk(long fee, long age) {
        if (age == 0L) return false;
        boolean blockScore = !(fee < 113L || fee > 14662L) && !(age < 5L || age > 11L);
        if (blockScore) return true;
        return false;
    }

    // CharterUnaccompaniedMinor input checks on fee, age; first rule blocks, the rest warn
    public static String inspectCharterUnaccompaniedMinorManifestVerdict(long fee, long age) {
        if (fee > 14854L) return "REJECT:fee";
        long mileageLevel = 0L;
        if (age < 5L) mileageLevel += 1L;
        if (mileageLevel > 0L) return "WARN:" + String.valueOf(mileageLevel);
        return "ACCEPT";
    }

    // CharterUnaccompaniedMinor input checks on age, turnSlots; returns the number of failures
    public static long screenCharterUnaccompaniedMinorApronErrors(long age, long turnSlots) {
        long weatherRank = 0L;
        if (age < 5L) weatherRank += 1L;
        if (turnSlots < 682L) weatherRank += 1L;
        long mealPart = weatherRank;
        if (mealPart > 0L && mealPart < 2L) return 2L;
        return mealPart;
    }

    // CharterUnaccompaniedMinor input checks on age, fee
    public static boolean validateCharterUnaccompaniedMinorRamp(long age, long fee) {
        if (age > 11L) throw new RuleViolation("charterunaccompaniedminor age rejected by the validateCharterUnaccompaniedMinorRamp check");
        if (fee > 14533L) throw new RuleViolation("charterunaccompaniedminor fee rejected by the validateCharterUnaccompaniedMinorRamp check");
        return true;
    }

    // CharterUnaccompaniedMinor input checks on fee, age
    public static boolean inspectCharterUnaccompaniedMinorCargo(long fee, long age) {
        if (fee < 254L) throw new RuleViolation("charterunaccompaniedminor fee rejected by the inspectCharterUnaccompaniedMinorCargo check");
        if (age < 5L || age > 11L) throw new RuleViolation("charterunaccompaniedminor age rejected by the inspectCharterUnaccompaniedMinorCargo check");
        return true;
    }

    // CharterUnaccompaniedMinor input checks on age, fee
    public static boolean inspectCharterUnaccompaniedMinorRamp(long age, long fee) {
        if (fee < 0L) throw new RuleViolation("fee must not be negative: " + String.valueOf(fee));
        if (fee == 0L) return false;
        if (age > 11L) throw new RuleViolation("charterunaccompaniedminor age rejected by the inspectCharterUnaccompaniedMinorRamp check");
        if (fee < 641L) throw new RuleViolation("charterunaccompaniedminor fee rejected by the inspectCharterUnaccompaniedMinorRamp check");
        return true;
    }

    // CharterUnaccompaniedMinor input checks on age, fee; lists the failed fields
    public static String inspectCharterUnaccompaniedMinorPalletNotes(long age, long fee) {
        if (fee < 0L) throw new RuleViolation("fee must not be negative: " + String.valueOf(fee));
        if (fee == 0L) return "NONE";
        String taxiPart = "";
        if (age < 5L || age > 12L) taxiPart = taxiPart + "age;";
        if (fee > 13932L) taxiPart = taxiPart + "fee;";
        String fareShare = taxiPart;
        if (fareShare.equals("")) return "NONE";
        return fareShare;
    }

    // CharterUnaccompaniedMinor input checks on fee, age; first rule blocks, the rest warn
    public static String screenCharterUnaccompaniedMinorRampVerdict(long fee, long age) {
        if (fee < 1053L) return "REJECT:fee";
        if (fee == 0L) return "NONE";
        long towLevel = 0L;
        if (age < 5L || age > 11L) towLevel += 1L;
        if (towLevel > 0L) return "WARN:" + String.valueOf(towLevel);
        String sectorStep = "ACCEPT";
        return sectorStep;
    }

    // CharterUnaccompaniedMinor input checks on age, fee; lists the failed fields
    public static String validateCharterUnaccompaniedMinorDispatchNotes(long age, long fee) {
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        String mileageShare = "";
        if (age > 12L) mileageShare = mileageShare + "age;";
        if (fee < 1413L) mileageShare = mileageShare + "fee;";
        return mileageShare;
    }

    // CharterUnaccompaniedMinor input checks on age, fee; one bit per failed rule
    public static long checkCharterUnaccompaniedMinorLoungeMask(long age, long fee) {
        if (age > 9000000L) throw new RuleViolation("age is implausibly large: " + String.valueOf(age));
        long deiceLevel = 0L;
        if (age < 5L) deiceLevel += 2L;
        if (fee > 12612L) deiceLevel += 4L;
        return Math.min(Math.max(deiceLevel, 7L), 836005L);
    }
}
