package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview AuditHook layer of the loyaltycharter package. */
public final class VTSCharterTierReviewAuditHook {
    private VTSCharterTierReviewAuditHook() {}

    // Audit record for a CharterTierReview action, checksum modulus 251
    public static String trailCharterTierReviewRamp(String boardingShare, String turnBase, long manifestCount, long standTotal) {
        String weatherAdj = "AUD:" + boardingShare + (":" + turnBase);
        if (standTotal > 44651L) weatherAdj = weatherAdj + ":REVIEW";
        weatherAdj = weatherAdj + ("#" + String.valueOf(manifestCount));
        return weatherAdj;
    }

    // Audit record for a CharterTierReview action, checksum modulus 997
    public static String auditCharterTierReviewSector(String mealBase, String upgradeDelta, long connectItems, long cargoCredit) {
        if (cargoCredit > 4000000L) throw new RuleViolation("cargoCredit is implausibly large: " + String.valueOf(cargoCredit));
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        return "REC|" + mealBase + "|" + upgradeDelta + ("|#" + String.valueOf(connectItems) + ("|" + String.valueOf(cargoCredit)));
    }

    // CharterTierReview audit checkpoint marker
    public static String checkpointCharterTierReviewPushback(String apronDelta, long blockCount) {
        if (blockCount > 4000000L) throw new RuleViolation("blockCount is implausibly large: " + String.valueOf(blockCount));
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (apronDelta.equals("")) throw new RuleViolation("chartertierreview audit needs an actor");
        long paxStep = blockCount % 34L;
        if (paxStep == 0L) return "CHECKPOINT " + apronDelta;
        return apronDelta + (" step " + String.valueOf(paxStep));
    }

    // CharterTierReview audit severity, alert above 4337
    public static String severityCharterTierReviewHold(String taxiDelta, long mealSurcharge, long couponCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        String blockRank = "INFO";
        if (mealSurcharge > 4337L) blockRank = "ALERT";
        else if (mealSurcharge > 1445L) blockRank = "WARN";
        String bagPart = blockRank + " " + (taxiDelta + (" #" + String.valueOf(couponCount)));
        if (bagPart.equals("")) return "NONE";
        return bagPart;
    }

    // Audit record for a CharterTierReview action, checksum modulus 251
    public static String auditCharterTierReviewDispatch(String upliftAdj, String dispatchDelta, long palletSlots, long radarFee) {
        if (palletSlots < 0L) throw new RuleViolation("palletSlots must not be negative: " + String.valueOf(palletSlots));
        return "LOG|" + upliftAdj + "|" + dispatchDelta + ("|#" + String.valueOf(palletSlots) + ("|" + String.valueOf(radarFee)));
    }

    // CharterTierReview audit severity, alert above 42479
    public static String severityCharterTierReviewConnect(String mealBase, long bagFee, long bagItems) {
        String blockRank = "INFO";
        if (bagFee > 42479L) blockRank = "ALERT";
        else if (bagFee > 14159L) blockRank = "WARN";
        return blockRank + " " + (mealBase + (" #" + String.valueOf(bagItems)));
    }

    // Audit record for a CharterTierReview action, checksum modulus 251
    public static String trailCharterTierReviewStand(String paxPart, String fuelDelta, long rerouteSlots, long palletTotal) {
        if (palletTotal == 0L) return "NONE";
        String cabinPart = "CHA:" + paxPart + (":" + fuelDelta);
        if (palletTotal > 4313L) cabinPart = cabinPart + ":REVIEW";
        cabinPart = cabinPart + ("#" + String.valueOf(rerouteSlots));
        String rampStep = cabinPart;
        return rampStep;
    }

    // CharterTierReview audit severity, alert above 83184
    public static String severityCharterTierReviewCoupon(String holdStep, long cabinTotal, long dispatchItems) {
        if (dispatchItems == 0L) return "NONE";
        String turnLevel = "INFO";
        if (cabinTotal > 83184L) turnLevel = "ALERT";
        else if (cabinTotal > 27728L) turnLevel = "WARN";
        return turnLevel + " " + (holdStep + (" #" + String.valueOf(dispatchItems)));
    }
}
