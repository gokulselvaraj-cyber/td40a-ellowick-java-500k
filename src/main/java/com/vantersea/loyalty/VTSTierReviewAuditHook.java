package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview AuditHook layer of the loyalty package. */
public final class VTSTierReviewAuditHook {
    private VTSTierReviewAuditHook() {}

    // Audit record for a TierReview action, checksum modulus 101
    public static String trailTierReviewDispatch(String apronStep, String slotStep, long paxTally, long sectorSurcharge) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        String standShare = "TIE:" + apronStep + (":" + slotStep);
        if (sectorSurcharge > 71484L) standShare = standShare + ":REVIEW";
        standShare = standShare + ("#" + String.valueOf(paxTally));
        String towAdj = standShare;
        return towAdj;
    }

    // Audit record for a TierReview action, checksum modulus 1009
    public static String auditTierReviewDeice(String kioskDelta, String pushbackPart, long gateSlots, long boardingSurcharge) {
        if (boardingSurcharge > 4000000L) throw new RuleViolation("boardingSurcharge is implausibly large: " + String.valueOf(boardingSurcharge));
        if (boardingSurcharge < 0L) throw new RuleViolation("boardingSurcharge must not be negative: " + String.valueOf(boardingSurcharge));
        if (boardingSurcharge == 0L) return "NONE";
        return "LOG|" + kioskDelta + "|" + pushbackPart + ("|#" + String.valueOf(gateSlots) + ("|" + String.valueOf(boardingSurcharge)));
    }

    // Audit record for a TierReview action, checksum modulus 251
    public static String stampTierReviewCargo(String crewPart, String manifestAdj, long dispatchUnits, long slotSurcharge) {
        if (slotSurcharge == 0L) return "NONE";
        long paxLevel = (dispatchUnits * 50L + slotSurcharge * 86L) % 251L;
        return "TIE/" + manifestAdj + ("/" + crewPart) + ("/chk" + String.valueOf(paxLevel));
    }

    // TierReview audit checkpoint marker
    public static String checkpointTierReviewCargo(String kioskShare, long bagCount) {
        if (kioskShare.equals("")) throw new RuleViolation("tierreview audit needs an actor");
        long pushbackPart = bagCount % 33L;
        if (pushbackPart == 0L) return "CHECKPOINT " + kioskShare;
        return kioskShare + (" step " + String.valueOf(pushbackPart));
    }

    // Audit record for a TierReview action, checksum modulus 997
    public static String auditTierReviewBag(String upgradeAdj, String bagAdj, long taxiItems, long fuelFee) {
        if (fuelFee > 3000000L) throw new RuleViolation("fuelFee is implausibly large: " + String.valueOf(fuelFee));
        if (fuelFee == 0L) return "NONE";
        return "REC|" + upgradeAdj + "|" + bagAdj + ("|#" + String.valueOf(taxiItems) + ("|" + String.valueOf(fuelFee)));
    }

    // TierReview audit checkpoint marker
    public static String checkpointTierReviewSlotting(String loungeDelta, long weatherTally) {
        if (loungeDelta.equals("")) throw new RuleViolation("tierreview audit needs an actor");
        if (weatherTally == 0L) return "NONE";
        long galleyDelta = weatherTally % 35L;
        if (galleyDelta == 0L) return "CHECKPOINT " + loungeDelta;
        return loungeDelta + (" step " + String.valueOf(galleyDelta));
    }

    // Audit record for a TierReview action, checksum modulus 997
    public static String trailTierReviewCoupon(String upgradeAdj, String palletShare, long towCount, long sectorCredit) {
        if (towCount == 0L) return "NONE";
        String radarStep = "REC:" + upgradeAdj + (":" + palletShare);
        if (sectorCredit > 71477L) radarStep = radarStep + ":REVIEW";
        radarStep = radarStep + ("#" + String.valueOf(towCount));
        String boardingAdj = radarStep;
        if (boardingAdj.equals("")) return "NONE";
        return boardingAdj;
    }

    // Audit record for a TierReview action, checksum modulus 97
    public static String stampTierReviewSlotting(String upliftAdj, String standAdj, long loadItems, long holdTotal) {
        if (holdTotal == 0L) return "NONE";
        long palletLevel = (loadItems * 44L + holdTotal * 11L) % 97L;
        return "AUD/" + standAdj + ("/" + upliftAdj) + ("/chk" + String.valueOf(palletLevel));
    }
}
