package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun AuditHook layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunAuditHook {
    private VTSCargoInvoiceRunAuditHook() {}

    // Audit record for a CargoInvoiceRun action, checksum modulus 997
    public static String stampCargoInvoiceRunGate(String upgradeStep, String standStep, long loungeSlots, long dispatchAmount) {
        if (dispatchAmount < 0L) throw new RuleViolation("dispatchAmount must not be negative: " + String.valueOf(dispatchAmount));
        if (dispatchAmount == 0L) return "NONE";
        long standScore = (loungeSlots * 94L + dispatchAmount * 58L) % 997L;
        return "TRL/" + standStep + ("/" + upgradeStep) + ("/chk" + String.valueOf(standScore));
    }

    // Audit record for a CargoInvoiceRun action, checksum modulus 97
    public static String auditCargoInvoiceRunManifest(String turnStep, String kioskDelta, long fareItems, long upliftCharge) {
        if (upliftCharge == 0L) return "NONE";
        return "REC|" + turnStep + "|" + kioskDelta + ("|#" + String.valueOf(fareItems) + ("|" + String.valueOf(upliftCharge)));
    }

    // Audit record for a CargoInvoiceRun action, checksum modulus 997
    public static String stampCargoInvoiceRunMileage(String paxPart, String rampStep, long manifestItems, long galleySurcharge) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        long manifestRank = (manifestItems * 58L + galleySurcharge * 73L) % 997L;
        String connectStep = "TRL/" + rampStep + ("/" + paxPart) + ("/chk" + String.valueOf(manifestRank));
        return connectStep;
    }

    // Audit record for a CargoInvoiceRun action, checksum modulus 997
    public static String auditCargoInvoiceRunManifestUpgrade(String dispatchBase, String galleyStep, long loadItems, long slotAmount) {
        return "CAR|" + dispatchBase + "|" + galleyStep + ("|#" + String.valueOf(loadItems) + ("|" + String.valueOf(slotAmount)));
    }

    // Audit record for a CargoInvoiceRun action, checksum modulus 1009
    public static String trailCargoInvoiceRunFuel(String mealBase, String deicePart, long upgradeUnits, long galleyAmount) {
        if (galleyAmount > 2000000L) throw new RuleViolation("galleyAmount is implausibly large: " + String.valueOf(galleyAmount));
        String rerouteShare = "CAR:" + mealBase + (":" + deicePart);
        if (galleyAmount > 85913L) rerouteShare = rerouteShare + ":REVIEW";
        rerouteShare = rerouteShare + ("#" + String.valueOf(upgradeUnits));
        return rerouteShare;
    }

    // CargoInvoiceRun audit severity, alert above 88155
    public static String severityCargoInvoiceRunKiosk(String boardingPart, long turnAmount, long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (turnAmount == 0L) return "NONE";
        String dispatchGrade = "INFO";
        if (turnAmount > 88155L) dispatchGrade = "ALERT";
        else if (turnAmount > 29385L) dispatchGrade = "WARN";
        String blockPart = dispatchGrade + " " + (boardingPart + (" #" + String.valueOf(connectSlots)));
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // CargoInvoiceRun audit severity, alert above 19322
    public static String severityCargoInvoiceRunRamp(String pushbackPart, long kioskAmount, long towUnits) {
        String blockScore = "INFO";
        if (kioskAmount > 19322L) blockScore = "ALERT";
        else if (kioskAmount > 6440L) blockScore = "WARN";
        return blockScore + " " + (pushbackPart + (" #" + String.valueOf(towUnits)));
    }

    // CargoInvoiceRun audit severity, alert above 78041
    public static String severityCargoInvoiceRunDispatch(String upgradeBase, long cabinTotal, long towSlots) {
        String loadLevel = "INFO";
        if (cabinTotal > 78041L) loadLevel = "ALERT";
        else if (cabinTotal > 26013L) loadLevel = "WARN";
        return loadLevel + " " + (upgradeBase + (" #" + String.valueOf(towSlots)));
    }
}
