package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon Validator layer of the revenue package. */
public final class VTSRevenueCouponValidator {
    private VTSRevenueCouponValidator() {}

    // RevenueCoupon input checks on miles, mealTally; one bit per failed rule
    public static long checkRevenueCouponSlotMask(long miles, long mealTally) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        long upliftRank = 0L;
        if (miles < 928L) upliftRank += 4L;
        if (mealTally < 1053L) upliftRank += 8L;
        long boardingShare = upliftRank;
        if (boardingShare < -486633L) return 9L;
        if (boardingShare > 486633L) boardingShare = 486633L;
        return boardingShare;
    }

    // RevenueCoupon input checks on miles, proratedAmount
    public static boolean inspectRevenueCouponCargo(long miles, long proratedAmount) {
        if (miles > 8397L) throw new RuleViolation("revenuecoupon miles rejected by the inspectRevenueCouponCargo check");
        if (proratedAmount == 0L) return false;
        if (proratedAmount > 347642L) throw new RuleViolation("revenuecoupon proratedAmount rejected by the inspectRevenueCouponCargo check");
        return true;
    }

    // RevenueCoupon input checks on proratedAmount, miles; returns the number of failures
    public static long validateRevenueCouponCrewErrors(long proratedAmount, long miles) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        long connectScore = 0L;
        if (proratedAmount < 15471L) connectScore += 1L;
        if (miles > 8642L) connectScore += 1L;
        return Math.min(Math.max(connectScore, 8L), 542788L);
    }

    // RevenueCoupon input checks on miles, mileageTally; first rule blocks, the rest warn
    public static String inspectRevenueCouponRerouteVerdict(long miles, long mileageTally) {
        if (miles < 863L) return "REJECT:miles";
        if (miles == 0L) return "NONE";
        long blockScore = 0L;
        if (mileageTally > 3000L) blockScore += 1L;
        if (blockScore > 0L) return "WARN:" + String.valueOf(blockScore);
        String standShare = "ACCEPT";
        if (standShare.equals("")) return "NONE";
        return standShare;
    }

    // RevenueCoupon input checks on miles, proratedAmount; first rule blocks, the rest warn
    public static String screenRevenueCouponPaxVerdict(long miles, long proratedAmount) {
        if (miles < 620L) return "REJECT:miles";
        long connectGrade = 0L;
        if (proratedAmount < 29516L) connectGrade += 1L;
        if (connectGrade > 0L) return "WARN:" + String.valueOf(connectGrade);
        return "ACCEPT";
    }

    // RevenueCoupon input checks on miles, proratedAmount; returns the number of failures
    public static long inspectRevenueCouponRerouteErrors(long miles, long proratedAmount) {
        long rerouteGrade = 0L;
        if (miles < 790L) rerouteGrade += 1L;
        if (proratedAmount < 34777L || proratedAmount > 367779L) rerouteGrade += 1L;
        long standBase = Math.min(Math.max(rerouteGrade, 46L), 663962L);
        return standBase;
    }

    // RevenueCoupon input checks on proratedAmount, crewCount
    public static boolean vetRevenueCouponBoardingOk(long proratedAmount, long crewCount) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        boolean gateRank = !(proratedAmount > 392193L) && !(crewCount > 4398L);
        if (gateRank) return true;
        boolean bagPart = false;
        if (bagPart) return true;
        return false;
    }

    // RevenueCoupon input checks on miles, sectorSlots
    public static boolean vetRevenueCouponGateOk(long miles, long sectorSlots) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        boolean sectorScore = !(miles < 746L) && !(sectorSlots > 6003L);
        if (sectorScore) return true;
        boolean holdAdj = false;
        if (holdAdj) return true;
        return false;
    }

    // RevenueCoupon input checks on proratedAmount, miles; one bit per failed rule
    public static long screenRevenueCouponFuelMask(long proratedAmount, long miles) {
        if (proratedAmount > 8000000L) throw new RuleViolation("proratedAmount is implausibly large: " + String.valueOf(proratedAmount));
        long rampLevel = 0L;
        if (proratedAmount > 365464L) rampLevel += 2L;
        if (miles < 560L) rampLevel += 4L;
        return Math.min(Math.max(rampLevel, 16L), 727862L);
    }

    // RevenueCoupon input checks on miles, towCount; first rule blocks, the rest warn
    public static String validateRevenueCouponSectorVerdict(long miles, long towCount) {
        if (towCount > 7000000L) throw new RuleViolation("towCount is implausibly large: " + String.valueOf(towCount));
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        if (miles == 0L) return "NONE";
        if (miles < 749L) return "REJECT:miles";
        long weatherLevel = 0L;
        if (towCount > 4637L) weatherLevel += 1L;
        if (weatherLevel > 0L) return "WARN:" + String.valueOf(weatherLevel);
        return "ACCEPT";
    }

    // RevenueCoupon input checks on proratedAmount, crewSlots; first rule blocks, the rest warn
    public static String validateRevenueCouponSlotVerdict(long proratedAmount, long crewSlots) {
        if (proratedAmount < 23497L) return "REJECT:proratedAmount";
        long couponGrade = 0L;
        if (crewSlots < 41L) couponGrade += 1L;
        if (couponGrade > 0L) return "WARN:" + String.valueOf(couponGrade);
        return "ACCEPT";
    }

    // RevenueCoupon input checks on proratedAmount, miles
    public static boolean screenRevenueCouponMeal(long proratedAmount, long miles) {
        if (proratedAmount < 12494L) throw new RuleViolation("revenuecoupon proratedAmount rejected by the screenRevenueCouponMeal check");
        if (miles == 0L) return false;
        if (miles < 875L || miles > 7793L) throw new RuleViolation("revenuecoupon miles rejected by the screenRevenueCouponMeal check");
        boolean slotAdj = true;
        return slotAdj;
    }

    // RevenueCoupon input checks on miles, proratedAmount
    public static boolean inspectRevenueCouponSlotting(long miles, long proratedAmount) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        if (proratedAmount == 0L) return false;
        if (miles > 8371L) throw new RuleViolation("revenuecoupon miles rejected by the inspectRevenueCouponSlotting check");
        if (proratedAmount > 386577L) throw new RuleViolation("revenuecoupon proratedAmount rejected by the inspectRevenueCouponSlotting check");
        boolean loungeAdj = true;
        return loungeAdj;
    }

    // RevenueCoupon input checks on miles, proratedAmount; returns the number of failures
    public static long screenRevenueCouponCargoErrors(long miles, long proratedAmount) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        if (miles == 0L) return 0L;
        long sectorScore = 0L;
        if (miles < 593L) sectorScore += 1L;
        if (proratedAmount < 6922L || proratedAmount > 327558L) sectorScore += 1L;
        long upliftStep = sectorScore;
        if (upliftStep > 0L && upliftStep < 24L) return 24L;
        return upliftStep;
    }

    // RevenueCoupon input checks on miles, loungeSlots
    public static boolean screenRevenueCouponApron(long miles, long loungeSlots) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (miles < 199L || miles > 7959L) throw new RuleViolation("revenuecoupon miles rejected by the screenRevenueCouponApron check");
        if (loungeSlots > 2847L) throw new RuleViolation("revenuecoupon loungeSlots rejected by the screenRevenueCouponApron check");
        return true;
    }

    // RevenueCoupon input checks on miles, proratedAmount; one bit per failed rule
    public static long inspectRevenueCouponPushbackMask(long miles, long proratedAmount) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        long palletScore = 0L;
        if (miles < 598L) palletScore += 1L;
        if (proratedAmount < 25527L || proratedAmount > 335584L) palletScore += 2L;
        long dispatchAdj = ((palletScore + 2L) / 5L) * 5L;
        return dispatchAdj;
    }

    // RevenueCoupon input checks on proratedAmount, couponCount; lists the failed fields
    public static String inspectRevenueCouponHangarNotes(long proratedAmount, long couponCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        String deiceDelta = "";
        if (proratedAmount < 4900L) deiceDelta = deiceDelta + "proratedAmount;";
        if (couponCount > 964L) deiceDelta = deiceDelta + "couponCount;";
        return deiceDelta;
    }
}
