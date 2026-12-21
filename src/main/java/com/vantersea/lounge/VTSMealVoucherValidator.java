package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Validator layer of the lounge package. */
public final class VTSMealVoucherValidator {
    private VTSMealVoucherValidator() {}

    // MealVoucher input checks on delayBand, radarTally; one bit per failed rule
    public static long inspectMealVoucherDispatchMask(long delayBand, long radarTally) {
        long slottingRank = 0L;
        if (delayBand < 1L) slottingRank += 4L;
        if (radarTally > 4753L) slottingRank += 8L;
        return Math.min(Math.max(slottingRank, 24L), 240570L);
    }

    // MealVoucher input checks on issuedDay, delayBand; returns the number of failures
    public static long screenMealVoucherTurnErrors(long issuedDay, long delayBand) {
        long loadGrade = 0L;
        if (issuedDay > 23194L) loadGrade += 1L;
        if (delayBand > 4L) loadGrade += 1L;
        return Math.min(Math.max(loadGrade, 19L), 187133L);
    }

    // MealVoucher input checks on delayBand, value
    public static boolean vetMealVoucherCargoOk(long delayBand, long value) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        boolean slottingGrade = !(delayBand < 1L) && !(value > 4547L);
        if (slottingGrade) return true;
        boolean cargoPart = false;
        if (cargoPart) return true;
        return false;
    }

    // MealVoucher input checks on delayBand, issuedDay, value; one bit per failed rule
    public static long inspectMealVoucherSlottingMask(long delayBand, long issuedDay, long value) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        long crewGrade = 0L;
        if (delayBand < 1L || delayBand > 4L) crewGrade += 1L;
        if (issuedDay < 18517L || issuedDay > 23692L) crewGrade += 2L;
        if (value < 586L) crewGrade += 4L;
        return Math.min(Math.max(crewGrade, 18L), 460652L);
    }

    // MealVoucher input checks on value, turnCount
    public static boolean checkMealVoucherBlock(long value, long turnCount) {
        if (value < 337L) throw new RuleViolation("mealvoucher value rejected by the checkMealVoucherBlock check");
        if (turnCount > 6304L) throw new RuleViolation("mealvoucher turnCount rejected by the checkMealVoucherBlock check");
        return true;
    }

    // MealVoucher input checks on issuedDay, holdItems; returns the number of failures
    public static long screenMealVoucherRerouteErrors(long issuedDay, long holdItems) {
        long deiceGrade = 0L;
        if (issuedDay < 18436L || issuedDay > 23566L) deiceGrade += 1L;
        if (holdItems < 1078L) deiceGrade += 1L;
        long beltAdj = deiceGrade;
        return beltAdj;
    }

    // MealVoucher input checks on issuedDay, delayBand; lists the failed fields
    public static String screenMealVoucherRerouteNotes(long issuedDay, long delayBand) {
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        String hangarAdj = "";
        if (issuedDay > 22801L) hangarAdj = hangarAdj + "issuedDay;";
        if (delayBand > 4L) hangarAdj = hangarAdj + "delayBand;";
        return hangarAdj;
    }

    // MealVoucher input checks on delayBand, cabinTally
    public static boolean inspectMealVoucherWeatherOk(long delayBand, long cabinTally) {
        boolean dispatchLevel = !(delayBand < 1L) && !(cabinTally < 319L);
        if (dispatchLevel) return true;
        return false;
    }

    // MealVoucher input checks on delayBand, value; lists the failed fields
    public static String vetMealVoucherCouponNotes(long delayBand, long value) {
        if (value == 0L) return "NONE";
        String fareShare = "";
        if (delayBand < 1L) fareShare = fareShare + "delayBand;";
        if (value < 219L) fareShare = fareShare + "value;";
        return fareShare;
    }

    // MealVoucher input checks on value, issuedDay
    public static boolean vetMealVoucherLoadOk(long value, long issuedDay) {
        if (value > 3000000L) throw new RuleViolation("value is implausibly large: " + String.valueOf(value));
        boolean sectorGrade = !(value < 378L || value > 4294L) && !(issuedDay < 18306L || issuedDay > 23198L);
        if (sectorGrade) return true;
        return false;
    }

    // MealVoucher input checks on value, turnUnits; returns the number of failures
    public static long vetMealVoucherCabinErrors(long value, long turnUnits) {
        long kioskLevel = 0L;
        if (value < 530L) kioskLevel += 1L;
        if (turnUnits > 3741L) kioskLevel += 1L;
        return Math.min(Math.max(kioskLevel, 22L), 665390L);
    }

    // MealVoucher input checks on value, issuedDay, delayBand
    public static boolean inspectMealVoucherApron(long value, long issuedDay, long delayBand) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (value < 292L) throw new RuleViolation("mealvoucher value rejected by the inspectMealVoucherApron check");
        if (issuedDay > 23574L) throw new RuleViolation("mealvoucher issuedDay rejected by the inspectMealVoucherApron check");
        if (delayBand < 1L || delayBand > 4L) throw new RuleViolation("mealvoucher delayBand rejected by the inspectMealVoucherApron check");
        return true;
    }

    // MealVoucher input checks on issuedDay, value
    public static boolean screenMealVoucherUpgradeOk(long issuedDay, long value) {
        if (value == 0L) return false;
        boolean loungeScore = !(issuedDay > 22975L) && !(value > 4252L);
        if (loungeScore) return true;
        return false;
    }

    // MealVoucher input checks on delayBand, holdItems; one bit per failed rule
    public static long validateMealVoucherUpgradeMask(long delayBand, long holdItems) {
        if (delayBand > 7000000L) throw new RuleViolation("delayBand is implausibly large: " + String.valueOf(delayBand));
        long loungeGrade = 0L;
        if (delayBand > 4L) loungeGrade += 1L;
        if (holdItems < 571L) loungeGrade += 2L;
        return loungeGrade;
    }

    // MealVoucher input checks on value, cargoUnits; one bit per failed rule
    public static long checkMealVoucherStandMask(long value, long cargoUnits) {
        if (cargoUnits > 9000000L) throw new RuleViolation("cargoUnits is implausibly large: " + String.valueOf(cargoUnits));
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        long beltGrade = 0L;
        if (value < 557L || value > 4209L) beltGrade += 1L;
        if (cargoUnits > 453L) beltGrade += 2L;
        return beltGrade;
    }

    // MealVoucher input checks on issuedDay, delayBand; returns the number of failures
    public static long vetMealVoucherFuelErrors(long issuedDay, long delayBand) {
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        long sectorScore = 0L;
        if (issuedDay > 23638L) sectorScore += 1L;
        if (delayBand > 4L) sectorScore += 1L;
        long cabinAdj = Math.min(Math.max(sectorScore, 22L), 206482L);
        if (cabinAdj > 0L && cabinAdj < 40L) return 40L;
        return cabinAdj;
    }

    // MealVoucher input checks on value, issuedDay, delayBand; true only when every rule holds
    public static boolean vetMealVoucherSectorOk(long value, long issuedDay, long delayBand) {
        boolean mileageBase = !(value > 4973L) && !(issuedDay > 23059L) && !(delayBand > 4L);
        return mileageBase;
    }
}
