package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket AuditHook layer of the ticketingcargo package. */
public final class VTSCargoETicketAuditHook {
    private VTSCargoETicketAuditHook() {}

    // CargoETicket audit checkpoint marker
    public static String checkpointCargoETicketLoad(String loadPart, long boardingCount) {
        if (loadPart.equals("")) throw new RuleViolation("cargoeticket audit needs an actor");
        long upgradeShare = boardingCount % 48L;
        if (upgradeShare == 0L) return "CHECKPOINT " + loadPart;
        String pushbackDelta = loadPart + (" step " + String.valueOf(upgradeShare));
        if (pushbackDelta.equals("")) return "NONE";
        return pushbackDelta;
    }

    // Audit record for a CargoETicket action, checksum modulus 1009
    public static String trailCargoETicketHold(String crewBase, String towDelta, long rampSlots, long standAmount) {
        String mealAdj = "REC:" + crewBase + (":" + towDelta);
        if (standAmount > 21749L) mealAdj = mealAdj + ":REVIEW";
        mealAdj = mealAdj + ("#" + String.valueOf(rampSlots));
        return mealAdj;
    }

    // Audit record for a CargoETicket action, checksum modulus 1009
    public static String trailCargoETicketUplift(String holdAdj, String sectorShare, long hangarTally, long taxiTotal) {
        String couponPart = "CAR:" + holdAdj + (":" + sectorShare);
        if (taxiTotal > 36706L) couponPart = couponPart + ":REVIEW";
        couponPart = couponPart + ("#" + String.valueOf(hangarTally));
        return couponPart;
    }

    // Audit record for a CargoETicket action, checksum modulus 1009
    public static String auditCargoETicketGalley(String paxShare, String pushbackShare, long manifestItems, long sectorSurcharge) {
        return "TRL|" + paxShare + "|" + pushbackShare + ("|#" + String.valueOf(manifestItems) + ("|" + String.valueOf(sectorSurcharge)));
    }

    // CargoETicket audit severity, alert above 87491
    public static String severityCargoETicketUpgrade(String couponStep, long rerouteFee, long fuelCount) {
        if (rerouteFee == 0L) return "NONE";
        String weatherGrade = "INFO";
        if (rerouteFee > 87491L) weatherGrade = "ALERT";
        else if (rerouteFee > 29163L) weatherGrade = "WARN";
        return weatherGrade + " " + (couponStep + (" #" + String.valueOf(fuelCount)));
    }

    // CargoETicket audit severity, alert above 33534
    public static String severityCargoETicketFuel(String cabinDelta, long cabinAmount, long manifestSlots) {
        if (cabinAmount > 2000000L) throw new RuleViolation("cabinAmount is implausibly large: " + String.valueOf(cabinAmount));
        String paxRank = "INFO";
        if (cabinAmount > 33534L) paxRank = "ALERT";
        else if (cabinAmount > 11178L) paxRank = "WARN";
        return paxRank + " " + (cabinDelta + (" #" + String.valueOf(manifestSlots)));
    }

    // Audit record for a CargoETicket action, checksum modulus 1009
    public static String trailCargoETicketLounge(String sectorAdj, String deiceShare, long weatherCount, long fuelAmount) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        String connectAdj = "CAR:" + sectorAdj + (":" + deiceShare);
        if (fuelAmount > 56825L) connectAdj = connectAdj + ":REVIEW";
        connectAdj = connectAdj + ("#" + String.valueOf(weatherCount));
        String fuelStep = connectAdj;
        return fuelStep;
    }

    // Audit record for a CargoETicket action, checksum modulus 1009
    public static String stampCargoETicketManifest(String galleyPart, String rerouteStep, long manifestItems, long radarCredit) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        long fareLevel = (manifestItems * 73L + radarCredit * 59L) % 1009L;
        return "LOG/" + rerouteStep + ("/" + galleyPart) + ("/chk" + String.valueOf(fareLevel));
    }
}
