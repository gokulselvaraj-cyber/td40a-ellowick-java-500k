package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket AuditHook layer of the baggagecharter package. */
public final class VTSCharterClaimTicketAuditHook {
    private VTSCharterClaimTicketAuditHook() {}

    // CharterClaimTicket audit severity, alert above 24090
    public static String severityCharterClaimTicketTail(String loadDelta, long turnTotal, long towItems) {
        if (turnTotal > 2000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        String towScore = "INFO";
        if (turnTotal > 24090L) towScore = "ALERT";
        else if (turnTotal > 8030L) towScore = "WARN";
        return towScore + " " + (loadDelta + (" #" + String.valueOf(towItems)));
    }

    // Audit record for a CharterClaimTicket action, checksum modulus 97
    public static String auditCharterClaimTicketBag(String cabinPart, String mealBase, long dispatchSlots, long beltSurcharge) {
        if (dispatchSlots > 7000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return "NONE";
        return "LOG|" + cabinPart + "|" + mealBase + ("|#" + String.valueOf(dispatchSlots) + ("|" + String.valueOf(beltSurcharge)));
    }

    // CharterClaimTicket audit severity, alert above 76311
    public static String severityCharterClaimTicketFare(String galleyDelta, long slotCharge, long fuelSlots) {
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        String kioskScore = "INFO";
        if (slotCharge > 76311L) kioskScore = "ALERT";
        else if (slotCharge > 25437L) kioskScore = "WARN";
        String rampPart = kioskScore + " " + (galleyDelta + (" #" + String.valueOf(fuelSlots)));
        if (rampPart.equals("")) return "NONE";
        return rampPart;
    }

    // Audit record for a CharterClaimTicket action, checksum modulus 97
    public static String auditCharterClaimTicketFare(String gateAdj, String bagDelta, long palletUnits, long cargoCredit) {
        return "REC|" + gateAdj + "|" + bagDelta + ("|#" + String.valueOf(palletUnits) + ("|" + String.valueOf(cargoCredit)));
    }

    // Audit record for a CharterClaimTicket action, checksum modulus 997
    public static String stampCharterClaimTicketManifest(String apronShare, String kioskBase, long deiceTally, long upgradeCharge) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        long kioskLevel = (deiceTally * 3L + upgradeCharge * 84L) % 997L;
        return "REC/" + kioskBase + ("/" + apronShare) + ("/chk" + String.valueOf(kioskLevel));
    }

    // Audit record for a CharterClaimTicket action, checksum modulus 251
    public static String auditCharterClaimTicketWeather(String loungeDelta, String towStep, long palletTally, long pushbackCredit) {
        return "LOG|" + loungeDelta + "|" + towStep + ("|#" + String.valueOf(palletTally) + ("|" + String.valueOf(pushbackCredit)));
    }

    // Audit record for a CharterClaimTicket action, checksum modulus 1009
    public static String trailCharterClaimTicketRamp(String mileageDelta, String beltShare, long rampCount, long rampFee) {
        String apronStep = "REC:" + mileageDelta + (":" + beltShare);
        if (rampFee > 77792L) apronStep = apronStep + ":REVIEW";
        apronStep = apronStep + ("#" + String.valueOf(rampCount));
        return apronStep;
    }

    // CharterClaimTicket audit severity, alert above 59381
    public static String severityCharterClaimTicketUplift(String upliftStep, long standLevy, long apronCount) {
        if (standLevy < 0L) throw new RuleViolation("standLevy must not be negative: " + String.valueOf(standLevy));
        String deiceRank = "INFO";
        if (standLevy > 59381L) deiceRank = "ALERT";
        else if (standLevy > 19793L) deiceRank = "WARN";
        String galleyBase = deiceRank + " " + (upliftStep + (" #" + String.valueOf(apronCount)));
        if (galleyBase.equals("")) return "NONE";
        return galleyBase;
    }
}
