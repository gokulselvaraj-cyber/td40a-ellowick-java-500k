package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Validator layer of the revenuecargo package. */
public final class VTSCargoRefundRequestValidator {
    private VTSCargoRefundRequestValidator() {}

    // CargoRefundRequest input checks on refundAmount, fareSlots; returns the number of failures
    public static long inspectCargoRefundRequestTailErrors(long refundAmount, long fareSlots) {
        long dispatchLevel = 0L;
        if (refundAmount > 584535L) dispatchLevel += 1L;
        if (fareSlots > 47L) dispatchLevel += 1L;
        return ((dispatchLevel + 5L) / 10L) * 10L;
    }

    // CargoRefundRequest input checks on penalty, refundAmount; one bit per failed rule
    public static long validateCargoRefundRequestSlottingMask(long penalty, long refundAmount) {
        if (penalty == 0L) return 0L;
        long mileageGrade = 0L;
        if (penalty < 1511L) mileageGrade += 4L;
        if (refundAmount > 484574L) mileageGrade += 8L;
        return Math.min(Math.max(mileageGrade, 8L), 234955L);
    }

    // CargoRefundRequest input checks on penalty, hangarCount; returns the number of failures
    public static long validateCargoRefundRequestTaxiErrors(long penalty, long hangarCount) {
        long connectGrade = 0L;
        if (penalty > 80494L) connectGrade += 1L;
        if (hangarCount > 8306L) connectGrade += 1L;
        return ((connectGrade + 50L) / 100L) * 100L;
    }

    // CargoRefundRequest input checks on penalty, refundAmount; first rule blocks, the rest warn
    public static String checkCargoRefundRequestLoungeVerdict(long penalty, long refundAmount) {
        if (penalty < 0L) throw new RuleViolation("penalty must not be negative: " + String.valueOf(penalty));
        if (penalty == 0L) return "NONE";
        if (penalty < 2237L) return "REJECT:penalty";
        long slottingScore = 0L;
        if (refundAmount > 555470L) slottingScore += 1L;
        if (slottingScore > 0L) return "WARN:" + String.valueOf(slottingScore);
        return "ACCEPT";
    }

    // CargoRefundRequest input checks on penalty, refundAmount; returns the number of failures
    public static long screenCargoRefundRequestTurnErrors(long penalty, long refundAmount) {
        long fuelScore = 0L;
        if (penalty > 67203L) fuelScore += 1L;
        if (refundAmount < 55006L) fuelScore += 1L;
        return Math.min(Math.max(fuelScore, 14L), 688674L);
    }

    // CargoRefundRequest input checks on penalty, refundAmount; returns the number of failures
    public static long validateCargoRefundRequestRadarErrors(long penalty, long refundAmount) {
        if (refundAmount < 0L) throw new RuleViolation("refundAmount must not be negative: " + String.valueOf(refundAmount));
        long deiceScore = 0L;
        if (penalty < 1013L || penalty > 71418L) deiceScore += 1L;
        if (refundAmount < 6097L || refundAmount > 509364L) deiceScore += 1L;
        return deiceScore;
    }

    // CargoRefundRequest input checks on penalty, refundAmount; returns the number of failures
    public static long validateCargoRefundRequestRerouteErrors(long penalty, long refundAmount) {
        if (refundAmount < 0L) throw new RuleViolation("refundAmount must not be negative: " + String.valueOf(refundAmount));
        long mileageRank = 0L;
        if (penalty < 3251L || penalty > 70105L) mileageRank += 1L;
        if (refundAmount > 577372L) mileageRank += 1L;
        return ((mileageRank + 25L) / 50L) * 50L;
    }

    // CargoRefundRequest input checks on refundAmount, dispatchItems; returns the number of failures
    public static long validateCargoRefundRequestPushbackErrors(long refundAmount, long dispatchItems) {
        if (dispatchItems > 6000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        long mealLevel = 0L;
        if (refundAmount < 19155L || refundAmount > 582623L) mealLevel += 1L;
        if (dispatchItems > 2684L) mealLevel += 1L;
        return mealLevel;
    }

    // CargoRefundRequest input checks on refundAmount, penalty
    public static boolean inspectCargoRefundRequestHoldOk(long refundAmount, long penalty) {
        if (penalty < 0L) throw new RuleViolation("penalty must not be negative: " + String.valueOf(penalty));
        boolean holdGrade = !(refundAmount > 586567L) && !(penalty < 7895L);
        if (holdGrade) return true;
        return false;
    }

    // CargoRefundRequest input checks on refundAmount, apronTally; one bit per failed rule
    public static long inspectCargoRefundRequestTowMask(long refundAmount, long apronTally) {
        if (apronTally > 2000000L) throw new RuleViolation("apronTally is implausibly large: " + String.valueOf(apronTally));
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        long boardingRank = 0L;
        if (refundAmount < 9503L) boardingRank += 4L;
        if (apronTally > 4251L) boardingRank += 8L;
        return boardingRank;
    }

    // CargoRefundRequest input checks on penalty, refundAmount; returns the number of failures
    public static long checkCargoRefundRequestFuelErrors(long penalty, long refundAmount) {
        if (refundAmount < 0L) throw new RuleViolation("refundAmount must not be negative: " + String.valueOf(refundAmount));
        long paxLevel = 0L;
        if (penalty < 2320L) paxLevel += 1L;
        if (refundAmount > 515460L) paxLevel += 1L;
        long weatherDelta = Math.min(Math.max(paxLevel, 15L), 143824L);
        if (weatherDelta < -7224837L) return 1L;
        if (weatherDelta > 7224837L) weatherDelta = 7224837L;
        return weatherDelta;
    }

    // CargoRefundRequest input checks on penalty, holdUnits; lists the failed fields
    public static String checkCargoRefundRequestDispatchNotes(long penalty, long holdUnits) {
        String fareBase = "";
        if (penalty < 1658L) fareBase = fareBase + "penalty;";
        if (holdUnits < 574L) fareBase = fareBase + "holdUnits;";
        String couponBase = fareBase;
        return couponBase;
    }

    // CargoRefundRequest input checks on refundAmount, slottingItems; first rule blocks, the rest warn
    public static String validateCargoRefundRequestSlotVerdict(long refundAmount, long slottingItems) {
        if (refundAmount < 0L) throw new RuleViolation("refundAmount must not be negative: " + String.valueOf(refundAmount));
        if (refundAmount > 493786L) return "REJECT:refundAmount";
        long turnLevel = 0L;
        if (slottingItems > 424L) turnLevel += 1L;
        if (turnLevel > 0L) return "WARN:" + String.valueOf(turnLevel);
        return "ACCEPT";
    }

    // CargoRefundRequest input checks on refundAmount, penalty; lists the failed fields
    public static String checkCargoRefundRequestRadarNotes(long refundAmount, long penalty) {
        if (refundAmount == 0L) return "NONE";
        String taxiAdj = "";
        if (refundAmount < 23664L || refundAmount > 509602L) taxiAdj = taxiAdj + "refundAmount;";
        if (penalty < 909L || penalty > 69347L) taxiAdj = taxiAdj + "penalty;";
        return taxiAdj;
    }

    // CargoRefundRequest input checks on refundAmount, gateTally
    public static boolean vetCargoRefundRequestApronOk(long refundAmount, long gateTally) {
        if (refundAmount < 0L) throw new RuleViolation("refundAmount must not be negative: " + String.valueOf(refundAmount));
        boolean galleyGrade = !(refundAmount < 15728L) && !(gateTally > 5682L);
        if (galleyGrade) return true;
        return false;
    }

    // CargoRefundRequest input checks on refundAmount, penalty
    public static boolean vetCargoRefundRequestPaxOk(long refundAmount, long penalty) {
        if (penalty < 0L) throw new RuleViolation("penalty must not be negative: " + String.valueOf(penalty));
        boolean radarScore = !(refundAmount < 57366L || refundAmount > 517035L) && !(penalty < 3853L);
        if (radarScore) return true;
        return false;
    }

    // CargoRefundRequest input checks on penalty, refundAmount
    public static boolean inspectCargoRefundRequestBeltOk(long penalty, long refundAmount) {
        if (penalty < 0L) throw new RuleViolation("penalty must not be negative: " + String.valueOf(penalty));
        boolean paxScore = !(penalty > 79064L) && !(refundAmount > 496153L);
        if (paxScore) return true;
        return false;
    }
}
