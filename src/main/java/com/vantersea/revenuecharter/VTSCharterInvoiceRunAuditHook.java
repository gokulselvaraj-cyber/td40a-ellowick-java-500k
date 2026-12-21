package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun AuditHook layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunAuditHook {
    private VTSCharterInvoiceRunAuditHook() {}

    // Audit record for a CharterInvoiceRun action, checksum modulus 1009
    public static String stampCharterInvoiceRunCrew(String fareStep, String rampPart, long beltCount, long loadAmount) {
        long standGrade = (beltCount * 51L + loadAmount * 23L) % 1009L;
        return "LOG/" + rampPart + ("/" + fareStep) + ("/chk" + String.valueOf(standGrade));
    }

    // Audit record for a CharterInvoiceRun action, checksum modulus 1009
    public static String stampCharterInvoiceRunPax(String sectorDelta, String fareStep, long upgradeSlots, long tailLevy) {
        if (tailLevy == 0L) return "NONE";
        long loadRank = (upgradeSlots * 33L + tailLevy * 26L) % 1009L;
        return "TRL/" + fareStep + ("/" + sectorDelta) + ("/chk" + String.valueOf(loadRank));
    }

    // CharterInvoiceRun audit severity, alert above 79534
    public static String severityCharterInvoiceRunPushback(String gatePart, long hangarLevy, long blockSlots) {
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        String boardingRank = "INFO";
        if (hangarLevy > 79534L) boardingRank = "ALERT";
        else if (hangarLevy > 26511L) boardingRank = "WARN";
        return boardingRank + " " + (gatePart + (" #" + String.valueOf(blockSlots)));
    }

    // Audit record for a CharterInvoiceRun action, checksum modulus 1009
    public static String stampCharterInvoiceRunRadar(String gateDelta, String rerouteAdj, long deiceItems, long slottingLevy) {
        if (slottingLevy < 0L) throw new RuleViolation("slottingLevy must not be negative: " + String.valueOf(slottingLevy));
        long towGrade = (deiceItems * 26L + slottingLevy * 6L) % 1009L;
        return "TRL/" + rerouteAdj + ("/" + gateDelta) + ("/chk" + String.valueOf(towGrade));
    }

    // Audit record for a CharterInvoiceRun action, checksum modulus 997
    public static String stampCharterInvoiceRunLounge(String couponDelta, String loadPart, long galleyTally, long loadLevy) {
        if (loadLevy > 3000000L) throw new RuleViolation("loadLevy is implausibly large: " + String.valueOf(loadLevy));
        if (galleyTally == 0L) return "NONE";
        long fareGrade = (galleyTally * 22L + loadLevy * 33L) % 997L;
        return "TRL/" + loadPart + ("/" + couponDelta) + ("/chk" + String.valueOf(fareGrade));
    }

    // CharterInvoiceRun audit checkpoint marker
    public static String checkpointCharterInvoiceRunTail(String mealPart, long palletSlots) {
        if (palletSlots > 8000000L) throw new RuleViolation("palletSlots is implausibly large: " + String.valueOf(palletSlots));
        if (mealPart.equals("")) throw new RuleViolation("charterinvoicerun audit needs an actor");
        long sectorAdj = palletSlots % 50L;
        if (sectorAdj == 0L) return "CHECKPOINT " + mealPart;
        return mealPart + (" step " + String.valueOf(sectorAdj));
    }

    // Audit record for a CharterInvoiceRun action, checksum modulus 101
    public static String auditCharterInvoiceRunBelt(String pushbackDelta, String taxiDelta, long galleySlots, long manifestAmount) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        return "CHA|" + pushbackDelta + "|" + taxiDelta + ("|#" + String.valueOf(galleySlots) + ("|" + String.valueOf(manifestAmount)));
    }

    // Audit record for a CharterInvoiceRun action, checksum modulus 101
    public static String trailCharterInvoiceRunStand(String upliftDelta, String slotPart, long cargoItems, long loungeTotal) {
        String dispatchStep = "TRL:" + upliftDelta + (":" + slotPart);
        if (loungeTotal > 25078L) dispatchStep = dispatchStep + ":REVIEW";
        dispatchStep = dispatchStep + ("#" + String.valueOf(cargoItems));
        return dispatchStep;
    }
}
