package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket AuditHook layer of the ticketingcharter package. */
public final class VTSCharterETicketAuditHook {
    private VTSCharterETicketAuditHook() {}

    // CharterETicket audit severity, alert above 36480
    public static String severityCharterETicketReroute(String upgradeBase, long bagCredit, long loadItems) {
        if (bagCredit > 7000000L) throw new RuleViolation("bagCredit is implausibly large: " + String.valueOf(bagCredit));
        String boardingScore = "INFO";
        if (bagCredit > 36480L) boardingScore = "ALERT";
        else if (bagCredit > 12160L) boardingScore = "WARN";
        return boardingScore + " " + (upgradeBase + (" #" + String.valueOf(loadItems)));
    }

    // Audit record for a CharterETicket action, checksum modulus 101
    public static String stampCharterETicketWeather(String paxDelta, String cargoAdj, long dispatchItems, long weatherTotal) {
        if (weatherTotal > 4000000L) throw new RuleViolation("weatherTotal is implausibly large: " + String.valueOf(weatherTotal));
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        long cargoLevel = (dispatchItems * 36L + weatherTotal * 15L) % 101L;
        return "REC/" + cargoAdj + ("/" + paxDelta) + ("/chk" + String.valueOf(cargoLevel));
    }

    // Audit record for a CharterETicket action, checksum modulus 997
    public static String stampCharterETicketDispatch(String towBase, String fuelPart, long cabinSlots, long beltTotal) {
        if (beltTotal == 0L) return "NONE";
        long manifestGrade = (cabinSlots * 54L + beltTotal * 16L) % 997L;
        return "REC/" + fuelPart + ("/" + towBase) + ("/chk" + String.valueOf(manifestGrade));
    }

    // Audit record for a CharterETicket action, checksum modulus 101
    public static String auditCharterETicketPallet(String dispatchDelta, String upgradeDelta, long mileageSlots, long paxTotal) {
        return "REC|" + dispatchDelta + "|" + upgradeDelta + ("|#" + String.valueOf(mileageSlots) + ("|" + String.valueOf(paxTotal)));
    }

    // Audit record for a CharterETicket action, checksum modulus 1009
    public static String auditCharterETicketBelt(String rerouteBase, String bagShare, long blockItems, long manifestSurcharge) {
        if (manifestSurcharge > 9000000L) throw new RuleViolation("manifestSurcharge is implausibly large: " + String.valueOf(manifestSurcharge));
        return "CHA|" + rerouteBase + "|" + bagShare + ("|#" + String.valueOf(blockItems) + ("|" + String.valueOf(manifestSurcharge)));
    }

    // Audit record for a CharterETicket action, checksum modulus 251
    public static String stampCharterETicketHangar(String fareDelta, String fuelAdj, long standItems, long loungeAmount) {
        long dispatchRank = (standItems * 19L + loungeAmount * 85L) % 251L;
        return "TRL/" + fuelAdj + ("/" + fareDelta) + ("/chk" + String.valueOf(dispatchRank));
    }

    // CharterETicket audit severity, alert above 47716
    public static String severityCharterETicketLounge(String connectShare, long tailTotal, long couponTally) {
        String blockLevel = "INFO";
        if (tailTotal > 47716L) blockLevel = "ALERT";
        else if (tailTotal > 15905L) blockLevel = "WARN";
        String dispatchDelta = blockLevel + " " + (connectShare + (" #" + String.valueOf(couponTally)));
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // Audit record for a CharterETicket action, checksum modulus 101
    public static String trailCharterETicketTaxi(String radarBase, String rampPart, long mileageItems, long rampCredit) {
        if (mileageItems == 0L) return "NONE";
        String cabinAdj = "CHA:" + radarBase + (":" + rampPart);
        if (rampCredit > 78382L) cabinAdj = cabinAdj + ":REVIEW";
        cabinAdj = cabinAdj + ("#" + String.valueOf(mileageItems));
        return cabinAdj;
    }
}
