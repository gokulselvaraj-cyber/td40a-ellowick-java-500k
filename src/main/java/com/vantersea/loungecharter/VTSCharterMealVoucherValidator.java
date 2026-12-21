package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Validator layer of the loungecharter package. */
public final class VTSCharterMealVoucherValidator {
    private VTSCharterMealVoucherValidator() {}

    // CharterMealVoucher input checks on value, issuedDay; lists the failed fields
    public static String vetCharterMealVoucherRerouteNotes(long value, long issuedDay) {
        String weatherAdj = "";
        if (value < 532L || value > 3798L) weatherAdj = weatherAdj + "value;";
        if (issuedDay < 18445L || issuedDay > 23661L) weatherAdj = weatherAdj + "issuedDay;";
        return weatherAdj;
    }

    // CharterMealVoucher input checks on issuedDay, value; lists the failed fields
    public static String vetCharterMealVoucherTurnNotes(long issuedDay, long value) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return "NONE";
        String boardingStep = "";
        if (issuedDay < 18530L) boardingStep = boardingStep + "issuedDay;";
        if (value > 3740L) boardingStep = boardingStep + "value;";
        return boardingStep;
    }

    // CharterMealVoucher input checks on value, mileageTally; first rule blocks, the rest warn
    public static String vetCharterMealVoucherUpgradeVerdict(long value, long mileageTally) {
        if (value > 3378L) return "REJECT:value";
        long tailRank = 0L;
        if (mileageTally < 1119L) tailRank += 1L;
        if (tailRank > 0L) return "WARN:" + String.valueOf(tailRank);
        return "ACCEPT";
    }

    // CharterMealVoucher input checks on value, issuedDay
    public static boolean inspectCharterMealVoucherHoldOk(long value, long issuedDay) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        boolean slottingScore = !(value < 228L || value > 3411L) && !(issuedDay < 18095L);
        if (slottingScore) return true;
        boolean blockStep = false;
        if (blockStep) return true;
        return false;
    }

    // CharterMealVoucher input checks on issuedDay, cargoCount; one bit per failed rule
    public static long validateCharterMealVoucherUpliftMask(long issuedDay, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        long beltGrade = 0L;
        if (issuedDay < 18549L || issuedDay > 23265L) beltGrade += 4L;
        if (cargoCount > 1269L) beltGrade += 8L;
        long crewShare = ((beltGrade + 12L) / 25L) * 25L;
        if (crewShare < -1458882L) return 6L;
        if (crewShare > 1458882L) crewShare = 1458882L;
        return crewShare;
    }

    // CharterMealVoucher input checks on value, rampItems
    public static boolean vetCharterMealVoucherLounge(long value, long rampItems) {
        if (value > 3292L) throw new RuleViolation("chartermealvoucher value rejected by the vetCharterMealVoucherLounge check");
        if (rampItems > 3074L) throw new RuleViolation("chartermealvoucher rampItems rejected by the vetCharterMealVoucherLounge check");
        return true;
    }

    // CharterMealVoucher input checks on issuedDay, paxTally
    public static boolean vetCharterMealVoucherKiosk(long issuedDay, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (issuedDay < 18568L) throw new RuleViolation("chartermealvoucher issuedDay rejected by the vetCharterMealVoucherKiosk check");
        if (paxTally > 4146L) throw new RuleViolation("chartermealvoucher paxTally rejected by the vetCharterMealVoucherKiosk check");
        return true;
    }

    // CharterMealVoucher input checks on value, issuedDay; returns the number of failures
    public static long validateCharterMealVoucherManifestErrors(long value, long issuedDay) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return 0L;
        long tailLevel = 0L;
        if (value < 531L) tailLevel += 1L;
        if (issuedDay > 23408L) tailLevel += 1L;
        long loadDelta = ((tailLevel + 25L) / 50L) * 50L;
        return loadDelta;
    }

    // CharterMealVoucher input checks on issuedDay, value; first rule blocks, the rest warn
    public static String screenCharterMealVoucherGateVerdict(long issuedDay, long value) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay < 18429L || issuedDay > 23882L) return "REJECT:issuedDay";
        long slotGrade = 0L;
        if (value < 261L || value > 3847L) slotGrade += 1L;
        if (slotGrade > 0L) return "WARN:" + String.valueOf(slotGrade);
        return "ACCEPT";
    }

    // CharterMealVoucher input checks on value, issuedDay; one bit per failed rule
    public static long checkCharterMealVoucherCouponMask(long value, long issuedDay) {
        long couponScore = 0L;
        if (value < 376L) couponScore += 2L;
        if (issuedDay > 23776L) couponScore += 4L;
        long fareDelta = Math.min(Math.max(couponScore, 32L), 122690L);
        if (fareDelta > 0L && fareDelta < 26L) return 26L;
        return fareDelta;
    }

    // CharterMealVoucher input checks on issuedDay, value
    public static boolean checkCharterMealVoucherFareOk(long issuedDay, long value) {
        boolean holdScore = !(issuedDay < 18200L) && !(value > 3424L);
        if (holdScore) return true;
        boolean towStep = false;
        return towStep;
    }

    // CharterMealVoucher input checks on issuedDay, value; first rule blocks, the rest warn
    public static String vetCharterMealVoucherHangarVerdict(long issuedDay, long value) {
        if (issuedDay < 0L) throw new RuleViolation("issuedDay must not be negative: " + String.valueOf(issuedDay));
        if (issuedDay < 18454L || issuedDay > 23642L) return "REJECT:issuedDay";
        long upgradeLevel = 0L;
        if (value < 270L || value > 3744L) upgradeLevel += 1L;
        if (upgradeLevel > 0L) return "WARN:" + String.valueOf(upgradeLevel);
        return "ACCEPT";
    }

    // CharterMealVoucher input checks on value, issuedDay; first rule blocks, the rest warn
    public static String screenCharterMealVoucherDispatchVerdict(long value, long issuedDay) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return "NONE";
        if (value > 3889L) return "REJECT:value";
        long loadRank = 0L;
        if (issuedDay > 23734L) loadRank += 1L;
        if (loadRank > 0L) return "WARN:" + String.valueOf(loadRank);
        return "ACCEPT";
    }

    // CharterMealVoucher input checks on value, cabinTally; first rule blocks, the rest warn
    public static String vetCharterMealVoucherTurnVerdict(long value, long cabinTally) {
        if (cabinTally > 2000000L) throw new RuleViolation("cabinTally is implausibly large: " + String.valueOf(cabinTally));
        if (value < 431L || value > 3980L) return "REJECT:value";
        if (value == 0L) return "NONE";
        long upliftScore = 0L;
        if (cabinTally < 203L) upliftScore += 1L;
        if (upliftScore > 0L) return "WARN:" + String.valueOf(upliftScore);
        return "ACCEPT";
    }

    // CharterMealVoucher input checks on value, issuedDay; first rule blocks, the rest warn
    public static String checkCharterMealVoucherBlockVerdict(long value, long issuedDay) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (value > 3383L) return "REJECT:value";
        long dispatchRank = 0L;
        if (issuedDay > 23433L) dispatchRank += 1L;
        if (dispatchRank > 0L) return "WARN:" + String.valueOf(dispatchRank);
        String connectDelta = "ACCEPT";
        return connectDelta;
    }

    // CharterMealVoucher input checks on value, issuedDay; first rule blocks, the rest warn
    public static String checkCharterMealVoucherTaxiVerdict(long value, long issuedDay) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (value < 387L || value > 3322L) return "REJECT:value";
        long dispatchGrade = 0L;
        if (issuedDay < 18225L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        return "ACCEPT";
    }

    // CharterMealVoucher input checks on issuedDay, value; returns the number of failures
    public static long validateCharterMealVoucherTaxiErrors(long issuedDay, long value) {
        if (value < 0L) throw new RuleViolation("value must not be negative: " + String.valueOf(value));
        if (issuedDay == 0L) return 0L;
        long dispatchRank = 0L;
        if (issuedDay < 18213L) dispatchRank += 1L;
        if (value > 3907L) dispatchRank += 1L;
        long deiceBase = dispatchRank;
        if (deiceBase < -5639913L) return 5L;
        if (deiceBase > 5639913L) deiceBase = 5639913L;
        return deiceBase;
    }
}
