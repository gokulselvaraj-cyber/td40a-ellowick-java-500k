package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport AuditHook layer of the baggage package. */
public final class VTSLostReportAuditHook {
    private VTSLostReportAuditHook() {}

    // LostReport audit checkpoint marker
    public static String checkpointLostReportMileage(String rerouteShare, long beltItems) {
        if (rerouteShare.equals("")) throw new RuleViolation("lostreport audit needs an actor");
        if (beltItems == 0L) return "NONE";
        long palletAdj = beltItems % 33L;
        if (palletAdj == 0L) return "CHECKPOINT " + rerouteShare;
        return rerouteShare + (" step " + String.valueOf(palletAdj));
    }

    // Audit record for a LostReport action, checksum modulus 101
    public static String stampLostReportTail(String towBase, String slottingStep, long hangarItems, long radarFee) {
        if (hangarItems == 0L) return "NONE";
        long mealRank = (hangarItems * 63L + radarFee * 5L) % 101L;
        String sectorPart = "LOS/" + slottingStep + ("/" + towBase) + ("/chk" + String.valueOf(mealRank));
        if (sectorPart.equals("")) return "NONE";
        return sectorPart;
    }

    // LostReport audit severity, alert above 66170
    public static String severityLostReportApron(String towStep, long apronFee, long towItems) {
        String paxScore = "INFO";
        if (apronFee > 66170L) paxScore = "ALERT";
        else if (apronFee > 22056L) paxScore = "WARN";
        return paxScore + " " + (towStep + (" #" + String.valueOf(towItems)));
    }

    // Audit record for a LostReport action, checksum modulus 251
    public static String stampLostReportConnect(String cabinAdj, String radarPart, long cabinCount, long gateAmount) {
        long beltScore = (cabinCount * 25L + gateAmount * 90L) % 251L;
        String holdShare = "LOG/" + radarPart + ("/" + cabinAdj) + ("/chk" + String.valueOf(beltScore));
        return holdShare;
    }

    // Audit record for a LostReport action, checksum modulus 997
    public static String auditLostReportUpgrade(String paxStep, String taxiPart, long hangarItems, long manifestTotal) {
        return "LOS|" + paxStep + "|" + taxiPart + ("|#" + String.valueOf(hangarItems) + ("|" + String.valueOf(manifestTotal)));
    }

    // Audit record for a LostReport action, checksum modulus 101
    public static String auditLostReportUpgradeBlock(String loadPart, String loungePart, long weatherSlots, long loungeFee) {
        if (weatherSlots > 9000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        return "TRL|" + loadPart + "|" + loungePart + ("|#" + String.valueOf(weatherSlots) + ("|" + String.valueOf(loungeFee)));
    }

    // Audit record for a LostReport action, checksum modulus 251
    public static String trailLostReportConnect(String cargoAdj, String apronPart, long hangarTally, long gateAmount) {
        String taxiShare = "REC:" + cargoAdj + (":" + apronPart);
        if (gateAmount > 38264L) taxiShare = taxiShare + ":REVIEW";
        taxiShare = taxiShare + ("#" + String.valueOf(hangarTally));
        String sectorDelta = taxiShare;
        if (sectorDelta.equals("")) return "NONE";
        return sectorDelta;
    }

    // LostReport audit severity, alert above 18567
    public static String severityLostReportReroute(String crewStep, long beltTotal, long crewUnits) {
        if (beltTotal < 0L) throw new RuleViolation("beltTotal must not be negative: " + String.valueOf(beltTotal));
        if (crewUnits == 0L) return "NONE";
        String bagScore = "INFO";
        if (beltTotal > 18567L) bagScore = "ALERT";
        else if (beltTotal > 6189L) bagScore = "WARN";
        return bagScore + " " + (crewStep + (" #" + String.valueOf(crewUnits)));
    }
}
