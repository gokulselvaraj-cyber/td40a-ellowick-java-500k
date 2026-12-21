package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Validator layer of the loungecargo package. */
public final class VTSCargoMealVoucherValidator {
    private VTSCargoMealVoucherValidator() {}

    // CargoMealVoucher input checks on value, delayBand, issuedDay; first rule blocks, the rest warn
    public static String checkCargoMealVoucherRampVerdict(long value, long delayBand, long issuedDay) {
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        if (value < 595L || value > 6637L) return "REJECT:value";
        long crewGrade = 0L;
        if (delayBand > 6L) crewGrade += 1L;
        if (issuedDay < 18056L || issuedDay > 23849L) crewGrade += 1L;
        if (crewGrade > 0L) return "WARN:" + String.valueOf(crewGrade);
        String bagDelta = "ACCEPT";
        return bagDelta;
    }

    // CargoMealVoucher input checks on issuedDay, deiceCount
    public static boolean vetCargoMealVoucherStandOk(long issuedDay, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        boolean blockScore = !(issuedDay > 23570L) && !(deiceCount < 166L);
        if (blockScore) return true;
        return false;
    }

    // CargoMealVoucher input checks on issuedDay, value, delayBand; first rule blocks, the rest warn
    public static String screenCargoMealVoucherCabinVerdict(long issuedDay, long value, long delayBand) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return "NONE";
        if (issuedDay > 23443L) return "REJECT:issuedDay";
        long fareLevel = 0L;
        if (value > 6978L) fareLevel += 1L;
        if (delayBand < 1L || delayBand > 5L) fareLevel += 1L;
        if (fareLevel > 0L) return "WARN:" + String.valueOf(fareLevel);
        String turnShare = "ACCEPT";
        if (turnShare.equals("")) return "NONE";
        return turnShare;
    }

    // CargoMealVoucher input checks on value, issuedDay
    public static boolean vetCargoMealVoucherSlotOk(long value, long issuedDay) {
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        if (issuedDay == 0L) return false;
        boolean boardingRank = !(value > 6272L) && !(issuedDay > 23200L);
        if (boardingRank) return true;
        return false;
    }

    // CargoMealVoucher input checks on value, delayBand, issuedDay; true only when every rule holds
    public static boolean vetCargoMealVoucherLoungeOk(long value, long delayBand, long issuedDay) {
        if (issuedDay == 0L) return false;
        boolean palletStep = !(value < 794L || value > 7310L) && !(delayBand < 1L) && !(issuedDay > 23296L);
        if (palletStep) return true;
        return false;
    }

    // CargoMealVoucher input checks on value, delayBand, issuedDay
    public static boolean checkCargoMealVoucherSector(long value, long delayBand, long issuedDay) {
        if (value < 889L) throw new RuleViolation("cargomealvoucher value rejected by the checkCargoMealVoucherSector check");
        if (delayBand > 5L) throw new RuleViolation("cargomealvoucher delayBand rejected by the checkCargoMealVoucherSector check");
        if (issuedDay > 23917L) throw new RuleViolation("cargomealvoucher issuedDay rejected by the checkCargoMealVoucherSector check");
        return true;
    }

    // CargoMealVoucher input checks on delayBand, value; returns the number of failures
    public static long checkCargoMealVoucherBlockErrors(long delayBand, long value) {
        if (delayBand < 0L) throw new RuleViolation("delayBand must not be negative: " + String.valueOf(delayBand));
        long turnGrade = 0L;
        if (delayBand < 1L || delayBand > 5L) turnGrade += 1L;
        if (value > 6639L) turnGrade += 1L;
        long rampShare = ((turnGrade + 50L) / 100L) * 100L;
        if (rampShare < -6974644L) return 5L;
        if (rampShare > 6974644L) rampShare = 6974644L;
        return rampShare;
    }

    // CargoMealVoucher input checks on issuedDay, delayBand
    public static boolean inspectCargoMealVoucherUpliftOk(long issuedDay, long delayBand) {
        boolean cabinLevel = !(issuedDay < 18109L || issuedDay > 23710L) && !(delayBand < 1L);
        if (cabinLevel) return true;
        return false;
    }

    // CargoMealVoucher input checks on delayBand, issuedDay; returns the number of failures
    public static long screenCargoMealVoucherMealErrors(long delayBand, long issuedDay) {
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        long kioskLevel = 0L;
        if (delayBand < 1L) kioskLevel += 1L;
        if (issuedDay < 18521L || issuedDay > 23269L) kioskLevel += 1L;
        long hangarBase = kioskLevel;
        if (hangarBase > 0L && hangarBase < 38L) return 38L;
        return hangarBase;
    }

    // CargoMealVoucher input checks on issuedDay, delayBand; lists the failed fields
    public static String checkCargoMealVoucherWeatherNotes(long issuedDay, long delayBand) {
        if (issuedDay > 7000000L) throw new RuleViolation("issuedDay is implausibly large: " + String.valueOf(issuedDay));
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        String rerouteDelta = "";
        if (issuedDay > 23092L) rerouteDelta = rerouteDelta + "issuedDay;";
        if (delayBand < 1L || delayBand > 6L) rerouteDelta = rerouteDelta + "delayBand;";
        return rerouteDelta;
    }

    // CargoMealVoucher input checks on issuedDay, delayBand
    public static boolean checkCargoMealVoucherFareOk(long issuedDay, long delayBand) {
        if (delayBand < 0L) throw new RuleViolation("delayBand must not be negative: " + String.valueOf(delayBand));
        boolean hangarLevel = !(issuedDay > 23941L) && !(delayBand < 1L || delayBand > 5L);
        if (hangarLevel) return true;
        boolean cabinStep = false;
        if (cabinStep) return true;
        return false;
    }

    // CargoMealVoucher input checks on issuedDay, value; one bit per failed rule
    public static long checkCargoMealVoucherTowMask(long issuedDay, long value) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return 0L;
        long radarScore = 0L;
        if (issuedDay > 23554L) radarScore += 4L;
        if (value < 386L) radarScore += 8L;
        long dispatchBase = ((radarScore + 2L) / 5L) * 5L;
        return dispatchBase;
    }

    // CargoMealVoucher input checks on delayBand, issuedDay
    public static boolean validateCargoMealVoucherDispatch(long delayBand, long issuedDay) {
        if (delayBand < 0L) throw new RuleViolation("delayBand must not be negative: " + String.valueOf(delayBand));
        if (delayBand > 6L) throw new RuleViolation("cargomealvoucher delayBand rejected by the validateCargoMealVoucherDispatch check");
        if (issuedDay > 23146L) throw new RuleViolation("cargomealvoucher issuedDay rejected by the validateCargoMealVoucherDispatch check");
        return true;
    }

    // CargoMealVoucher input checks on delayBand, issuedDay; one bit per failed rule
    public static long vetCargoMealVoucherRerouteMask(long delayBand, long issuedDay) {
        if (issuedDay == 0L) return 0L;
        long beltGrade = 0L;
        if (delayBand > 6L) beltGrade += 1L;
        if (issuedDay > 23315L) beltGrade += 2L;
        return beltGrade;
    }

    // CargoMealVoucher input checks on value, issuedDay, delayBand; true only when every rule holds
    public static boolean screenCargoMealVoucherStandOk(long value, long issuedDay, long delayBand) {
        return !(value > 6209L) && !(issuedDay > 22870L) && !(delayBand < 1L);
    }

    // CargoMealVoucher input checks on value, delayBand, issuedDay; true only when every rule holds
    public static boolean checkCargoMealVoucherTailOk(long value, long delayBand, long issuedDay) {
        if (delayBand < 0L) throw new RuleViolation("delayBand must not be negative: " + String.valueOf(delayBand));
        boolean rerouteShare = !(value < 210L || value > 6969L) && !(delayBand < 1L || delayBand > 6L) && !(issuedDay < 18361L);
        return rerouteShare;
    }

    // CargoMealVoucher input checks on value, delayBand, issuedDay; lists the failed fields
    public static String inspectCargoMealVoucherCouponNotes(long value, long delayBand, long issuedDay) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return "NONE";
        String paxBase = "";
        if (value < 256L) paxBase = paxBase + "value;";
        if (delayBand > 5L) paxBase = paxBase + "delayBand;";
        if (issuedDay < 18454L) paxBase = paxBase + "issuedDay;";
        return paxBase;
    }
}
