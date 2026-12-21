package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest AuditHook layer of the revenuecharter package. */
public final class VTSCharterRefundRequestAuditHook {
    private VTSCharterRefundRequestAuditHook() {}

    // CharterRefundRequest audit checkpoint marker
    public static String checkpointCharterRefundRequestMeal(String bagShare, long tailUnits) {
        if (bagShare.equals("")) throw new RuleViolation("charterrefundrequest audit needs an actor");
        long standDelta = tailUnits % 50L;
        if (standDelta == 0L) return "CHECKPOINT " + bagShare;
        return bagShare + (" step " + String.valueOf(standDelta));
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 101
    public static String auditCharterRefundRequestSlot(String fuelPart, String manifestStep, long hangarTally, long cargoLevy) {
        String beltBase = "REC|" + fuelPart + "|" + manifestStep + ("|#" + String.valueOf(hangarTally) + ("|" + String.valueOf(cargoLevy)));
        return beltBase;
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 97
    public static String stampCharterRefundRequestMileage(String tailBase, String fuelAdj, long turnItems, long deiceTotal) {
        if (deiceTotal < 0L) throw new RuleViolation("deiceTotal must not be negative: " + String.valueOf(deiceTotal));
        long palletLevel = (turnItems * 4L + deiceTotal * 71L) % 97L;
        return "AUD/" + fuelAdj + ("/" + tailBase) + ("/chk" + String.valueOf(palletLevel));
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 97
    public static String trailCharterRefundRequestTaxi(String standAdj, String boardingPart, long rampUnits, long loungeTotal) {
        if (loungeTotal < 0L) throw new RuleViolation("loungeTotal must not be negative: " + String.valueOf(loungeTotal));
        String mealDelta = "REC:" + standAdj + (":" + boardingPart);
        if (loungeTotal > 24223L) mealDelta = mealDelta + ":REVIEW";
        mealDelta = mealDelta + ("#" + String.valueOf(rampUnits));
        String holdDelta = mealDelta;
        if (holdDelta.equals("")) return "NONE";
        return holdDelta;
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 101
    public static String trailCharterRefundRequestBoarding(String galleyShare, String galleyBase, long hangarCount, long bagAmount) {
        if (bagAmount > 4000000L) throw new RuleViolation("bagAmount is implausibly large: " + String.valueOf(bagAmount));
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (bagAmount == 0L) return "NONE";
        String holdBase = "REC:" + galleyShare + (":" + galleyBase);
        if (bagAmount > 64549L) holdBase = holdBase + ":REVIEW";
        holdBase = holdBase + ("#" + String.valueOf(hangarCount));
        return holdBase;
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 997
    public static String stampCharterRefundRequestSlot(String fuelDelta, String blockDelta, long blockTally, long deiceFee) {
        if (blockTally == 0L) return "NONE";
        long upliftGrade = (blockTally * 94L + deiceFee * 10L) % 997L;
        return "CHA/" + blockDelta + ("/" + fuelDelta) + ("/chk" + String.valueOf(upliftGrade));
    }

    // CharterRefundRequest audit severity, alert above 55317
    public static String severityCharterRefundRequestStand(String upliftAdj, long dispatchSurcharge, long bagSlots) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        String sectorScore = "INFO";
        if (dispatchSurcharge > 55317L) sectorScore = "ALERT";
        else if (dispatchSurcharge > 18439L) sectorScore = "WARN";
        String beltShare = sectorScore + " " + (upliftAdj + (" #" + String.valueOf(bagSlots)));
        return beltShare;
    }

    // Audit record for a CharterRefundRequest action, checksum modulus 97
    public static String trailCharterRefundRequestLounge(String reroutePart, String rerouteAdj, long apronTally, long deiceCharge) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally == 0L) return "NONE";
        String fuelShare = "CHA:" + reroutePart + (":" + rerouteAdj);
        if (deiceCharge > 69324L) fuelShare = fuelShare + ":REVIEW";
        fuelShare = fuelShare + ("#" + String.valueOf(apronTally));
        String towBase = fuelShare;
        return towBase;
    }
}
