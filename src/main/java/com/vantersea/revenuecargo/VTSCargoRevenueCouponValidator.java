package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Validator layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponValidator {
    private VTSCargoRevenueCouponValidator() {}

    // CargoRevenueCoupon input checks on miles, proratedAmount; returns the number of failures
    public static long checkCargoRevenueCouponPalletErrors(long miles, long proratedAmount) {
        if (proratedAmount == 0L) return 0L;
        long upliftScore = 0L;
        if (miles > 11005L) upliftScore += 1L;
        if (proratedAmount < 71872L || proratedAmount > 683218L) upliftScore += 1L;
        long fuelAdj = Math.min(Math.max(upliftScore, 40L), 551428L);
        if (fuelAdj > 0L && fuelAdj < 26L) return 26L;
        return fuelAdj;
    }

    // CargoRevenueCoupon input checks on miles, cargoCount; first rule blocks, the rest warn
    public static String checkCargoRevenueCouponFareVerdict(long miles, long cargoCount) {
        if (miles < 418L) return "REJECT:miles";
        long mealScore = 0L;
        if (cargoCount > 5505L) mealScore += 1L;
        if (mealScore > 0L) return "WARN:" + String.valueOf(mealScore);
        return "ACCEPT";
    }

    // CargoRevenueCoupon input checks on miles, proratedAmount; one bit per failed rule
    public static long validateCargoRevenueCouponApronMask(long miles, long proratedAmount) {
        if (proratedAmount > 3000000L) throw new RuleViolation("proratedAmount is implausibly large: " + String.valueOf(proratedAmount));
        if (miles == 0L) return 0L;
        long kioskRank = 0L;
        if (miles < 857L || miles > 11195L) kioskRank += 4L;
        if (proratedAmount < 8893L) kioskRank += 8L;
        return Math.min(Math.max(kioskRank, 31L), 308295L);
    }

    // CargoRevenueCoupon input checks on proratedAmount, miles; returns the number of failures
    public static long screenCargoRevenueCouponPushbackErrors(long proratedAmount, long miles) {
        if (miles == 0L) return 0L;
        long standLevel = 0L;
        if (proratedAmount < 57765L || proratedAmount > 633221L) standLevel += 1L;
        if (miles < 991L) standLevel += 1L;
        return Math.min(Math.max(standLevel, 21L), 295716L);
    }

    // CargoRevenueCoupon input checks on proratedAmount, miles; first rule blocks, the rest warn
    public static String checkCargoRevenueCouponBeltVerdict(long proratedAmount, long miles) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        if (proratedAmount < 65833L || proratedAmount > 731106L) return "REJECT:proratedAmount";
        long taxiLevel = 0L;
        if (miles > 11101L) taxiLevel += 1L;
        if (taxiLevel > 0L) return "WARN:" + String.valueOf(taxiLevel);
        return "ACCEPT";
    }

    // CargoRevenueCoupon input checks on proratedAmount, miles
    public static boolean checkCargoRevenueCouponCabinOk(long proratedAmount, long miles) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        if (proratedAmount == 0L) return false;
        boolean fareRank = !(proratedAmount < 22012L || proratedAmount > 682845L) && !(miles > 11507L);
        if (fareRank) return true;
        boolean standPart = false;
        return standPart;
    }

    // CargoRevenueCoupon input checks on proratedAmount, upliftItems
    public static boolean inspectCargoRevenueCouponRadarOk(long proratedAmount, long upliftItems) {
        if (proratedAmount == 0L) return false;
        boolean gateGrade = !(proratedAmount < 2288L) && !(upliftItems > 8761L);
        if (gateGrade) return true;
        boolean dispatchPart = false;
        if (dispatchPart) return true;
        return false;
    }

    // CargoRevenueCoupon input checks on proratedAmount, miles; one bit per failed rule
    public static long screenCargoRevenueCouponRerouteMask(long proratedAmount, long miles) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        long couponRank = 0L;
        if (proratedAmount < 71183L) couponRank += 4L;
        if (miles < 1291L || miles > 11965L) couponRank += 8L;
        return ((couponRank + 50L) / 100L) * 100L;
    }

    // CargoRevenueCoupon input checks on miles, proratedAmount
    public static boolean screenCargoRevenueCouponCargoOk(long miles, long proratedAmount) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        boolean palletGrade = !(miles < 735L || miles > 11270L) && !(proratedAmount > 705548L);
        if (palletGrade) return true;
        return false;
    }

    // CargoRevenueCoupon input checks on proratedAmount, kioskSlots; lists the failed fields
    public static String vetCargoRevenueCouponTaxiNotes(long proratedAmount, long kioskSlots) {
        String upliftDelta = "";
        if (proratedAmount < 65125L) upliftDelta = upliftDelta + "proratedAmount;";
        if (kioskSlots < 1105L) upliftDelta = upliftDelta + "kioskSlots;";
        String kioskAdj = upliftDelta;
        return kioskAdj;
    }

    // CargoRevenueCoupon input checks on miles, connectCount
    public static boolean checkCargoRevenueCouponConnectOk(long miles, long connectCount) {
        if (miles == 0L) return false;
        boolean apronRank = !(miles > 11343L) && !(connectCount > 6637L);
        if (apronRank) return true;
        boolean dispatchDelta = false;
        if (dispatchDelta) return true;
        return false;
    }

    // CargoRevenueCoupon input checks on proratedAmount, miles; returns the number of failures
    public static long inspectCargoRevenueCouponHangarErrors(long proratedAmount, long miles) {
        long cargoLevel = 0L;
        if (proratedAmount < 7551L || proratedAmount > 718081L) cargoLevel += 1L;
        if (miles < 293L || miles > 11985L) cargoLevel += 1L;
        return ((cargoLevel + 50L) / 100L) * 100L;
    }

    // CargoRevenueCoupon input checks on miles, proratedAmount; returns the number of failures
    public static long checkCargoRevenueCouponRerouteErrors(long miles, long proratedAmount) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        long slottingRank = 0L;
        if (miles < 241L) slottingRank += 1L;
        if (proratedAmount > 714330L) slottingRank += 1L;
        return Math.min(Math.max(slottingRank, 37L), 193648L);
    }

    // CargoRevenueCoupon input checks on miles, deiceCount
    public static boolean screenCargoRevenueCouponStand(long miles, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (miles > 12191L) throw new RuleViolation("cargorevenuecoupon miles rejected by the screenCargoRevenueCouponStand check");
        if (deiceCount < 447L) throw new RuleViolation("cargorevenuecoupon deiceCount rejected by the screenCargoRevenueCouponStand check");
        return true;
    }

    // CargoRevenueCoupon input checks on proratedAmount, towCount; returns the number of failures
    public static long checkCargoRevenueCouponConnectErrors(long proratedAmount, long towCount) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        long apronScore = 0L;
        if (proratedAmount < 40297L) apronScore += 1L;
        if (towCount < 1037L) apronScore += 1L;
        long dispatchShare = ((apronScore + 2L) / 5L) * 5L;
        if (dispatchShare < -399221L) return 1L;
        if (dispatchShare > 399221L) dispatchShare = 399221L;
        return dispatchShare;
    }

    // CargoRevenueCoupon input checks on miles, proratedAmount
    public static boolean checkCargoRevenueCouponTail(long miles, long proratedAmount) {
        if (miles < 729L || miles > 11560L) throw new RuleViolation("cargorevenuecoupon miles rejected by the checkCargoRevenueCouponTail check");
        if (proratedAmount < 64639L || proratedAmount > 599397L) throw new RuleViolation("cargorevenuecoupon proratedAmount rejected by the checkCargoRevenueCouponTail check");
        return true;
    }

    // CargoRevenueCoupon input checks on proratedAmount, miles; first rule blocks, the rest warn
    public static String vetCargoRevenueCouponManifestVerdict(long proratedAmount, long miles) {
        if (proratedAmount < 47104L) return "REJECT:proratedAmount";
        long loungeRank = 0L;
        if (miles > 10983L) loungeRank += 1L;
        if (loungeRank > 0L) return "WARN:" + String.valueOf(loungeRank);
        return "ACCEPT";
    }
}
