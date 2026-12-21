package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote AuditHook layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteAuditHook {
    private VTSCharterFareQuoteAuditHook() {}

    // Audit record for a CharterFareQuote action, checksum modulus 101
    public static String stampCharterFareQuoteBoarding(String rampPart, String boardingShare, long dispatchSlots, long pushbackCredit) {
        if (pushbackCredit < 0L) throw new RuleViolation("pushbackCredit must not be negative: " + String.valueOf(pushbackCredit));
        long taxiLevel = (dispatchSlots * 31L + pushbackCredit * 51L) % 101L;
        return "AUD/" + boardingShare + ("/" + rampPart) + ("/chk" + String.valueOf(taxiLevel));
    }

    // Audit record for a CharterFareQuote action, checksum modulus 101
    public static String stampCharterFareQuotePallet(String hangarShare, String loungeShare, long bagItems, long couponSurcharge) {
        long mileageRank = (bagItems * 80L + couponSurcharge * 29L) % 101L;
        return "AUD/" + loungeShare + ("/" + hangarShare) + ("/chk" + String.valueOf(mileageRank));
    }

    // Audit record for a CharterFareQuote action, checksum modulus 251
    public static String auditCharterFareQuoteReroute(String loungePart, String palletShare, long slottingTally, long upliftAmount) {
        String couponStep = "REC|" + loungePart + "|" + palletShare + ("|#" + String.valueOf(slottingTally) + ("|" + String.valueOf(upliftAmount)));
        return couponStep;
    }

    // Audit record for a CharterFareQuote action, checksum modulus 997
    public static String stampCharterFareQuoteTow(String dispatchShare, String sectorStep, long boardingCount, long manifestLevy) {
        if (manifestLevy < 0L) throw new RuleViolation("manifestLevy must not be negative: " + String.valueOf(manifestLevy));
        long paxRank = (boardingCount * 81L + manifestLevy * 91L) % 997L;
        return "AUD/" + sectorStep + ("/" + dispatchShare) + ("/chk" + String.valueOf(paxRank));
    }

    // Audit record for a CharterFareQuote action, checksum modulus 101
    public static String stampCharterFareQuoteLoad(String mealAdj, String pushbackAdj, long paxUnits, long kioskCredit) {
        long paxRank = (paxUnits * 94L + kioskCredit * 38L) % 101L;
        String galleyPart = "LOG/" + pushbackAdj + ("/" + mealAdj) + ("/chk" + String.valueOf(paxRank));
        return galleyPart;
    }

    // Audit record for a CharterFareQuote action, checksum modulus 997
    public static String auditCharterFareQuoteDeice(String towShare, String loadPart, long manifestSlots, long palletCredit) {
        if (palletCredit < 0L) throw new RuleViolation("palletCredit must not be negative: " + String.valueOf(palletCredit));
        if (manifestSlots == 0L) return "NONE";
        return "AUD|" + towShare + "|" + loadPart + ("|#" + String.valueOf(manifestSlots) + ("|" + String.valueOf(palletCredit)));
    }

    // CharterFareQuote audit severity, alert above 45179
    public static String severityCharterFareQuoteGalley(String gateShare, long couponSurcharge, long crewItems) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        String gateLevel = "INFO";
        if (couponSurcharge > 45179L) gateLevel = "ALERT";
        else if (couponSurcharge > 15059L) gateLevel = "WARN";
        return gateLevel + " " + (gateShare + (" #" + String.valueOf(crewItems)));
    }

    // Audit record for a CharterFareQuote action, checksum modulus 101
    public static String trailCharterFareQuoteSlot(String crewShare, String mileageDelta, long crewSlots, long blockFee) {
        String blockDelta = "CHA:" + crewShare + (":" + mileageDelta);
        if (blockFee > 43810L) blockDelta = blockDelta + ":REVIEW";
        blockDelta = blockDelta + ("#" + String.valueOf(crewSlots));
        return blockDelta;
    }
}
