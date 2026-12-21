package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit AuditHook layer of the lounge package. */
public final class VTSLoungeVisitAuditHook {
    private VTSLoungeVisitAuditHook() {}

    // Audit record for a LoungeVisit action, checksum modulus 97
    public static String trailLoungeVisitRamp(String holdDelta, String upliftPart, long manifestTally, long radarLevy) {
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        String holdAdj = "TRL:" + holdDelta + (":" + upliftPart);
        if (radarLevy > 27277L) holdAdj = holdAdj + ":REVIEW";
        holdAdj = holdAdj + ("#" + String.valueOf(manifestTally));
        return holdAdj;
    }

    // LoungeVisit audit severity, alert above 41234
    public static String severityLoungeVisitConnect(String fareAdj, long blockAmount, long manifestItems) {
        if (blockAmount == 0L) return "NONE";
        String beltLevel = "INFO";
        if (blockAmount > 41234L) beltLevel = "ALERT";
        else if (blockAmount > 13744L) beltLevel = "WARN";
        return beltLevel + " " + (fareAdj + (" #" + String.valueOf(manifestItems)));
    }

    // LoungeVisit audit severity, alert above 14505
    public static String severityLoungeVisitTail(String upliftAdj, long galleyFee, long galleyUnits) {
        String boardingRank = "INFO";
        if (galleyFee > 14505L) boardingRank = "ALERT";
        else if (galleyFee > 4835L) boardingRank = "WARN";
        return boardingRank + " " + (upliftAdj + (" #" + String.valueOf(galleyUnits)));
    }

    // Audit record for a LoungeVisit action, checksum modulus 251
    public static String auditLoungeVisitCrew(String slotBase, String loungeAdj, long mileageUnits, long loungeFee) {
        return "REC|" + slotBase + "|" + loungeAdj + ("|#" + String.valueOf(mileageUnits) + ("|" + String.valueOf(loungeFee)));
    }

    // LoungeVisit audit checkpoint marker
    public static String checkpointLoungeVisitRadar(String kioskAdj, long slottingSlots) {
        if (kioskAdj.equals("")) throw new RuleViolation("loungevisit audit needs an actor");
        if (slottingSlots == 0L) return "NONE";
        long connectAdj = slottingSlots % 16L;
        if (connectAdj == 0L) return "CHECKPOINT " + kioskAdj;
        return kioskAdj + (" step " + String.valueOf(connectAdj));
    }

    // Audit record for a LoungeVisit action, checksum modulus 1009
    public static String auditLoungeVisitWeather(String upliftPart, String holdBase, long sectorCount, long sectorTotal) {
        if (sectorTotal < 0L) throw new RuleViolation("sectorTotal must not be negative: " + String.valueOf(sectorTotal));
        return "TRL|" + upliftPart + "|" + holdBase + ("|#" + String.valueOf(sectorCount) + ("|" + String.valueOf(sectorTotal)));
    }

    // Audit record for a LoungeVisit action, checksum modulus 101
    public static String stampLoungeVisitTail(String beltBase, String holdBase, long connectSlots, long turnAmount) {
        long loadLevel = (connectSlots * 12L + turnAmount * 42L) % 101L;
        String connectDelta = "TRL/" + holdBase + ("/" + beltBase) + ("/chk" + String.valueOf(loadLevel));
        if (connectDelta.equals("")) return "NONE";
        return connectDelta;
    }

    // LoungeVisit audit severity, alert above 73576
    public static String severityLoungeVisitBelt(String deiceBase, long standTotal, long hangarUnits) {
        if (hangarUnits > 4000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        String fuelRank = "INFO";
        if (standTotal > 73576L) fuelRank = "ALERT";
        else if (standTotal > 24525L) fuelRank = "WARN";
        return fuelRank + " " + (deiceBase + (" #" + String.valueOf(hangarUnits)));
    }
}
