package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview AuditHook layer of the loyaltycargo package. */
public final class VTSCargoTierReviewAuditHook {
    private VTSCargoTierReviewAuditHook() {}

    // CargoTierReview audit checkpoint marker
    public static String checkpointCargoTierReviewCargo(String slotStep, long apronTally) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally == 0L) return "NONE";
        if (slotStep.equals("")) throw new RuleViolation("cargotierreview audit needs an actor");
        long hangarStep = apronTally % 28L;
        if (hangarStep == 0L) return "CHECKPOINT " + slotStep;
        String boardingDelta = slotStep + (" step " + String.valueOf(hangarStep));
        return boardingDelta;
    }

    // Audit record for a CargoTierReview action, checksum modulus 101
    public static String auditCargoTierReviewSlotting(String manifestStep, String paxAdj, long slottingSlots, long cabinAmount) {
        return "LOG|" + manifestStep + "|" + paxAdj + ("|#" + String.valueOf(slottingSlots) + ("|" + String.valueOf(cabinAmount)));
    }

    // Audit record for a CargoTierReview action, checksum modulus 997
    public static String stampCargoTierReviewCoupon(String radarShare, String turnBase, long sectorItems, long loungeAmount) {
        if (loungeAmount == 0L) return "NONE";
        long weatherLevel = (sectorItems * 58L + loungeAmount * 76L) % 997L;
        return "TRL/" + turnBase + ("/" + radarShare) + ("/chk" + String.valueOf(weatherLevel));
    }

    // Audit record for a CargoTierReview action, checksum modulus 1009
    public static String trailCargoTierReviewStand(String slottingStep, String rampDelta, long blockUnits, long bagAmount) {
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        String slottingShare = "CAR:" + slottingStep + (":" + rampDelta);
        if (bagAmount > 86956L) slottingShare = slottingShare + ":REVIEW";
        slottingShare = slottingShare + ("#" + String.valueOf(blockUnits));
        return slottingShare;
    }

    // Audit record for a CargoTierReview action, checksum modulus 97
    public static String trailCargoTierReviewTail(String blockDelta, String radarPart, long fuelTally, long mileageFee) {
        String towBase = "REC:" + blockDelta + (":" + radarPart);
        if (mileageFee > 77140L) towBase = towBase + ":REVIEW";
        towBase = towBase + ("#" + String.valueOf(fuelTally));
        return towBase;
    }

    // Audit record for a CargoTierReview action, checksum modulus 251
    public static String stampCargoTierReviewBelt(String rampPart, String rampDelta, long loungeItems, long upliftCharge) {
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        long beltRank = (loungeItems * 89L + upliftCharge * 91L) % 251L;
        return "AUD/" + rampDelta + ("/" + rampPart) + ("/chk" + String.valueOf(beltRank));
    }

    // Audit record for a CargoTierReview action, checksum modulus 101
    public static String auditCargoTierReviewGalley(String palletStep, String loungeStep, long paxItems, long couponSurcharge) {
        if (paxItems > 7000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        return "AUD|" + palletStep + "|" + loungeStep + ("|#" + String.valueOf(paxItems) + ("|" + String.valueOf(couponSurcharge)));
    }

    // CargoTierReview audit severity, alert above 61703
    public static String severityCargoTierReviewCargo(String couponAdj, long fuelCredit, long tailItems) {
        String fareScore = "INFO";
        if (fuelCredit > 61703L) fareScore = "ALERT";
        else if (fuelCredit > 20567L) fareScore = "WARN";
        return fareScore + " " + (couponAdj + (" #" + String.valueOf(tailItems)));
    }
}
