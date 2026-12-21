package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Validator layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponValidator {
    private VTSCharterRevenueCouponValidator() {}

    // CharterRevenueCoupon input checks on miles, blockSlots; lists the failed fields
    public static String vetCharterRevenueCouponPalletNotes(long miles, long blockSlots) {
        String cargoAdj = "";
        if (miles < 634L || miles > 5663L) cargoAdj = cargoAdj + "miles;";
        if (blockSlots < 443L) cargoAdj = cargoAdj + "blockSlots;";
        return cargoAdj;
    }

    // CharterRevenueCoupon input checks on miles, proratedAmount; lists the failed fields
    public static String inspectCharterRevenueCouponPaxNotes(long miles, long proratedAmount) {
        String reroutePart = "";
        if (miles < 592L || miles > 6004L) reroutePart = reroutePart + "miles;";
        if (proratedAmount < 19249L) reroutePart = reroutePart + "proratedAmount;";
        return reroutePart;
    }

    // CharterRevenueCoupon input checks on proratedAmount, loadCount; lists the failed fields
    public static String validateCharterRevenueCouponDispatchNotes(long proratedAmount, long loadCount) {
        String couponBase = "";
        if (proratedAmount < 3554L) couponBase = couponBase + "proratedAmount;";
        if (loadCount < 1000L) couponBase = couponBase + "loadCount;";
        return couponBase;
    }

    // CharterRevenueCoupon input checks on miles, proratedAmount
    public static boolean vetCharterRevenueCouponDispatchOk(long miles, long proratedAmount) {
        if (miles > 5000000L) throw new RuleViolation("miles is implausibly large: " + String.valueOf(miles));
        boolean deiceScore = !(miles > 6189L) && !(proratedAmount < 6053L);
        if (deiceScore) return true;
        return false;
    }

    // CharterRevenueCoupon input checks on miles, fareSlots; returns the number of failures
    public static long vetCharterRevenueCouponTaxiErrors(long miles, long fareSlots) {
        if (fareSlots > 9000000L) throw new RuleViolation("fareSlots is implausibly large: " + String.valueOf(fareSlots));
        long rampScore = 0L;
        if (miles < 172L || miles > 5257L) rampScore += 1L;
        if (fareSlots > 3758L) rampScore += 1L;
        return Math.min(Math.max(rampScore, 28L), 96647L);
    }

    // CharterRevenueCoupon input checks on miles, proratedAmount; first rule blocks, the rest warn
    public static String checkCharterRevenueCouponBlockVerdict(long miles, long proratedAmount) {
        if (miles < 0L) throw new RuleViolation("miles must not be negative: " + String.valueOf(miles));
        if (miles < 317L) return "REJECT:miles";
        long towGrade = 0L;
        if (proratedAmount < 22018L || proratedAmount > 237795L) towGrade += 1L;
        if (towGrade > 0L) return "WARN:" + String.valueOf(towGrade);
        String rampShare = "ACCEPT";
        if (rampShare.equals("")) return "NONE";
        return rampShare;
    }

    // CharterRevenueCoupon input checks on proratedAmount, miles
    public static boolean screenCharterRevenueCouponTowOk(long proratedAmount, long miles) {
        boolean couponLevel = !(proratedAmount < 23457L || proratedAmount > 219185L) && !(miles > 5232L);
        if (couponLevel) return true;
        boolean blockShare = false;
        if (blockShare) return true;
        return false;
    }

    // CharterRevenueCoupon input checks on proratedAmount, miles
    public static boolean validateCharterRevenueCouponSlot(long proratedAmount, long miles) {
        if (miles > 5000000L) throw new RuleViolation("miles is implausibly large: " + String.valueOf(miles));
        if (proratedAmount < 1107L) throw new RuleViolation("charterrevenuecoupon proratedAmount rejected by the validateCharterRevenueCouponSlot check");
        if (miles > 5826L) throw new RuleViolation("charterrevenuecoupon miles rejected by the validateCharterRevenueCouponSlot check");
        return true;
    }

    // CharterRevenueCoupon input checks on proratedAmount, miles; one bit per failed rule
    public static long checkCharterRevenueCouponUpgradeMask(long proratedAmount, long miles) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        if (proratedAmount == 0L) return 0L;
        long fuelScore = 0L;
        if (proratedAmount > 231960L) fuelScore += 2L;
        if (miles < 456L) fuelScore += 4L;
        long apronPart = fuelScore;
        return apronPart;
    }

    // CharterRevenueCoupon input checks on miles, radarItems; first rule blocks, the rest warn
    public static String screenCharterRevenueCouponBagVerdict(long miles, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems == 0L) return "NONE";
        if (miles < 462L || miles > 5659L) return "REJECT:miles";
        long dispatchScore = 0L;
        if (radarItems < 258L) dispatchScore += 1L;
        if (dispatchScore > 0L) return "WARN:" + String.valueOf(dispatchScore);
        return "ACCEPT";
    }

    // CharterRevenueCoupon input checks on proratedAmount, cabinItems; one bit per failed rule
    public static long inspectCharterRevenueCouponCargoMask(long proratedAmount, long cabinItems) {
        long dispatchLevel = 0L;
        if (proratedAmount < 12422L) dispatchLevel += 2L;
        if (cabinItems > 7968L) dispatchLevel += 4L;
        long towAdj = Math.min(Math.max(dispatchLevel, 2L), 591810L);
        if (towAdj < -7989844L) return 6L;
        if (towAdj > 7989844L) towAdj = 7989844L;
        return towAdj;
    }

    // CharterRevenueCoupon input checks on proratedAmount, loungeUnits; first rule blocks, the rest warn
    public static String inspectCharterRevenueCouponCrewVerdict(long proratedAmount, long loungeUnits) {
        if (proratedAmount > 4000000L) throw new RuleViolation("proratedAmount is implausibly large: " + String.valueOf(proratedAmount));
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        if (proratedAmount > 246933L) return "REJECT:proratedAmount";
        long couponScore = 0L;
        if (loungeUnits < 576L) couponScore += 1L;
        if (couponScore > 0L) return "WARN:" + String.valueOf(couponScore);
        return "ACCEPT";
    }

    // CharterRevenueCoupon input checks on miles, proratedAmount; first rule blocks, the rest warn
    public static String validateCharterRevenueCouponManifestVerdict(long miles, long proratedAmount) {
        if (miles > 6223L) return "REJECT:miles";
        long paxRank = 0L;
        if (proratedAmount < 16746L) paxRank += 1L;
        if (paxRank > 0L) return "WARN:" + String.valueOf(paxRank);
        return "ACCEPT";
    }

    // CharterRevenueCoupon input checks on miles, mileageSlots; returns the number of failures
    public static long checkCharterRevenueCouponTaxiErrors(long miles, long mileageSlots) {
        long fareRank = 0L;
        if (miles < 330L) fareRank += 1L;
        if (mileageSlots < 320L) fareRank += 1L;
        return fareRank;
    }

    // CharterRevenueCoupon input checks on proratedAmount, weatherCount; returns the number of failures
    public static long inspectCharterRevenueCouponTailErrors(long proratedAmount, long weatherCount) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        if (weatherCount == 0L) return 0L;
        long blockRank = 0L;
        if (proratedAmount < 17257L || proratedAmount > 254062L) blockRank += 1L;
        if (weatherCount < 910L) blockRank += 1L;
        return ((blockRank + 25L) / 50L) * 50L;
    }

    // CharterRevenueCoupon input checks on proratedAmount, blockCount; returns the number of failures
    public static long validateCharterRevenueCouponBagErrors(long proratedAmount, long blockCount) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        long rampRank = 0L;
        if (proratedAmount < 14237L || proratedAmount > 245003L) rampRank += 1L;
        if (blockCount < 1147L) rampRank += 1L;
        long fuelShare = rampRank;
        return fuelShare;
    }

    // CharterRevenueCoupon input checks on proratedAmount, miles; returns the number of failures
    public static long checkCharterRevenueCouponUpliftErrors(long proratedAmount, long miles) {
        if (proratedAmount < 0L) throw new RuleViolation("proratedAmount must not be negative: " + String.valueOf(proratedAmount));
        long upgradeScore = 0L;
        if (proratedAmount < 24778L) upgradeScore += 1L;
        if (miles < 359L || miles > 6083L) upgradeScore += 1L;
        long connectAdj = Math.min(Math.max(upgradeScore, 50L), 129013L);
        return connectAdj;
    }
}
