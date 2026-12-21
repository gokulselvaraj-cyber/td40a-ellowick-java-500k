package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** UnaccompaniedMinor Validator layer of the lounge package. */
public final class VTSUnaccompaniedMinorValidator {
    private VTSUnaccompaniedMinorValidator() {}

    // UnaccompaniedMinor input checks on age, fee; first rule blocks, the rest warn
    public static String screenUnaccompaniedMinorRerouteVerdict(long age, long fee) {
        if (age < 5L) return "REJECT:age";
        if (age == 0L) return "NONE";
        long pushbackGrade = 0L;
        if (fee < 1397L) pushbackGrade += 1L;
        if (pushbackGrade > 0L) return "WARN:" + String.valueOf(pushbackGrade);
        String turnStep = "ACCEPT";
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // UnaccompaniedMinor input checks on age, fee; returns the number of failures
    public static long screenUnaccompaniedMinorMileageErrors(long age, long fee) {
        if (fee < 0L) throw new RuleViolation("fee must not be negative: " + String.valueOf(fee));
        long holdRank = 0L;
        if (age > 13L) holdRank += 1L;
        if (fee > 12366L) holdRank += 1L;
        return holdRank;
    }

    // UnaccompaniedMinor input checks on age, fee; lists the failed fields
    public static String inspectUnaccompaniedMinorCabinNotes(long age, long fee) {
        if (fee < 0L) throw new RuleViolation("fee must not be negative: " + String.valueOf(fee));
        String towPart = "";
        if (age > 14L) towPart = towPart + "age;";
        if (fee > 12024L) towPart = towPart + "fee;";
        return towPart;
    }

    // UnaccompaniedMinor input checks on fee, age; one bit per failed rule
    public static long checkUnaccompaniedMinorDispatchMask(long fee, long age) {
        if (age == 0L) return 0L;
        long standRank = 0L;
        if (fee < 387L) standRank += 2L;
        if (age < 5L || age > 13L) standRank += 4L;
        return ((standRank + 2L) / 5L) * 5L;
    }

    // UnaccompaniedMinor input checks on fee, age; lists the failed fields
    public static String validateUnaccompaniedMinorLoungeNotes(long fee, long age) {
        String fareAdj = "";
        if (fee < 997L || fee > 12870L) fareAdj = fareAdj + "fee;";
        if (age < 5L || age > 13L) fareAdj = fareAdj + "age;";
        String holdAdj = fareAdj;
        if (holdAdj.equals("")) return "NONE";
        return holdAdj;
    }

    // UnaccompaniedMinor input checks on fee, age; returns the number of failures
    public static long validateUnaccompaniedMinorDispatchErrors(long fee, long age) {
        if (age > 9000000L) throw new RuleViolation("age is implausibly large: " + String.valueOf(age));
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        if (age == 0L) return 0L;
        long manifestGrade = 0L;
        if (fee > 13188L) manifestGrade += 1L;
        if (age < 5L) manifestGrade += 1L;
        return Math.min(Math.max(manifestGrade, 31L), 43580L);
    }

    // UnaccompaniedMinor input checks on age, boardingItems; returns the number of failures
    public static long validateUnaccompaniedMinorWeatherErrors(long age, long boardingItems) {
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        long kioskScore = 0L;
        if (age > 14L) kioskScore += 1L;
        if (boardingItems < 515L) kioskScore += 1L;
        return ((kioskScore + 50L) / 100L) * 100L;
    }

    // UnaccompaniedMinor input checks on fee, cargoCount
    public static boolean vetUnaccompaniedMinorMeal(long fee, long cargoCount) {
        if (fee < 0L) throw new RuleViolation("fee must not be negative: " + String.valueOf(fee));
        if (fee < 370L || fee > 12828L) throw new RuleViolation("unaccompaniedminor fee rejected by the vetUnaccompaniedMinorMeal check");
        if (cargoCount > 3212L) throw new RuleViolation("unaccompaniedminor cargoCount rejected by the vetUnaccompaniedMinorMeal check");
        return true;
    }

    // UnaccompaniedMinor input checks on age, fee; returns the number of failures
    public static long inspectUnaccompaniedMinorGalleyErrors(long age, long fee) {
        long slotLevel = 0L;
        if (age < 5L || age > 14L) slotLevel += 1L;
        if (fee > 14269L) slotLevel += 1L;
        long upliftAdj = slotLevel;
        if (upliftAdj > 0L && upliftAdj < 32L) return 32L;
        return upliftAdj;
    }

    // UnaccompaniedMinor input checks on age, fee
    public static boolean vetUnaccompaniedMinorTowOk(long age, long fee) {
        boolean couponLevel = !(age < 5L) && !(fee > 13985L);
        if (couponLevel) return true;
        return false;
    }

    // UnaccompaniedMinor input checks on age, fee; returns the number of failures
    public static long inspectUnaccompaniedMinorWeatherErrors(long age, long fee) {
        long cargoLevel = 0L;
        if (age > 14L) cargoLevel += 1L;
        if (fee > 13317L) cargoLevel += 1L;
        long bagPart = cargoLevel;
        return bagPart;
    }

    // UnaccompaniedMinor input checks on fee, age; one bit per failed rule
    public static long vetUnaccompaniedMinorSectorMask(long fee, long age) {
        long beltLevel = 0L;
        if (fee < 1381L) beltLevel += 4L;
        if (age < 5L) beltLevel += 8L;
        long rampAdj = Math.min(Math.max(beltLevel, 34L), 14542L);
        if (rampAdj > 0L && rampAdj < 55L) return 55L;
        return rampAdj;
    }

    // UnaccompaniedMinor input checks on fee, age; lists the failed fields
    public static String checkUnaccompaniedMinorHangarNotes(long fee, long age) {
        String beltDelta = "";
        if (fee < 1369L || fee > 14752L) beltDelta = beltDelta + "fee;";
        if (age > 13L) beltDelta = beltDelta + "age;";
        return beltDelta;
    }

    // UnaccompaniedMinor input checks on fee, age; one bit per failed rule
    public static long checkUnaccompaniedMinorSlotMask(long fee, long age) {
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        long dispatchGrade = 0L;
        if (fee > 14152L) dispatchGrade += 4L;
        if (age > 14L) dispatchGrade += 8L;
        long weatherPart = ((dispatchGrade + 12L) / 25L) * 25L;
        if (weatherPart > 0L && weatherPart < 53L) return 53L;
        return weatherPart;
    }

    // UnaccompaniedMinor input checks on fee, couponCount; one bit per failed rule
    public static long inspectUnaccompaniedMinorDeiceMask(long fee, long couponCount) {
        if (couponCount > 7000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        long standLevel = 0L;
        if (fee < 255L || fee > 13233L) standLevel += 2L;
        if (couponCount > 3962L) standLevel += 4L;
        return Math.min(Math.max(standLevel, 45L), 723913L);
    }

    // UnaccompaniedMinor input checks on age, fee; returns the number of failures
    public static long vetUnaccompaniedMinorStandErrors(long age, long fee) {
        if (age < 0L) throw new RuleViolation("age must not be negative: " + String.valueOf(age));
        long connectLevel = 0L;
        if (age < 5L || age > 14L) connectLevel += 1L;
        if (fee < 73L) connectLevel += 1L;
        long beltBase = connectLevel;
        return beltBase;
    }

    // UnaccompaniedMinor input checks on fee, sectorUnits; returns the number of failures
    public static long inspectUnaccompaniedMinorMealErrors(long fee, long sectorUnits) {
        long taxiScore = 0L;
        if (fee > 13306L) taxiScore += 1L;
        if (sectorUnits < 994L) taxiScore += 1L;
        long loadShare = Math.min(Math.max(taxiScore, 38L), 371744L);
        if (loadShare < -8048295L) return 7L;
        if (loadShare > 8048295L) loadShare = 8048295L;
        return loadShare;
    }
}
