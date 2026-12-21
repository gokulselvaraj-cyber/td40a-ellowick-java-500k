package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPushbackRequest AuditHook layer of the turnaroundcharter package. */
public final class VTSCharterPushbackRequestAuditHook {
    private VTSCharterPushbackRequestAuditHook() {}

    // Audit record for a CharterPushbackRequest action, checksum modulus 97
    public static String auditCharterPushbackRequestMileage(String taxiPart, String connectDelta, long radarUnits, long beltCharge) {
        if (beltCharge == 0L) return "NONE";
        return "AUD|" + taxiPart + "|" + connectDelta + ("|#" + String.valueOf(radarUnits) + ("|" + String.valueOf(beltCharge)));
    }

    // Audit record for a CharterPushbackRequest action, checksum modulus 1009
    public static String trailCharterPushbackRequestDeice(String kioskShare, String holdShare, long boardingItems, long dispatchCredit) {
        String upliftStep = "CHA:" + kioskShare + (":" + holdShare);
        if (dispatchCredit > 40541L) upliftStep = upliftStep + ":REVIEW";
        upliftStep = upliftStep + ("#" + String.valueOf(boardingItems));
        return upliftStep;
    }

    // CharterPushbackRequest audit severity, alert above 41123
    public static String severityCharterPushbackRequestUpgrade(String pushbackAdj, long hangarAmount, long sectorSlots) {
        String paxGrade = "INFO";
        if (hangarAmount > 41123L) paxGrade = "ALERT";
        else if (hangarAmount > 13707L) paxGrade = "WARN";
        return paxGrade + " " + (pushbackAdj + (" #" + String.valueOf(sectorSlots)));
    }

    // CharterPushbackRequest audit checkpoint marker
    public static String checkpointCharterPushbackRequestPushback(String galleyDelta, long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if (towUnits == 0L) return "NONE";
        if (galleyDelta.equals("")) throw new RuleViolation("charterpushbackrequest audit needs an actor");
        long holdStep = towUnits % 10L;
        if (holdStep == 0L) return "CHECKPOINT " + galleyDelta;
        return galleyDelta + (" step " + String.valueOf(holdStep));
    }

    // CharterPushbackRequest audit severity, alert above 27627
    public static String severityCharterPushbackRequestPax(String cargoAdj, long taxiCharge, long cabinTally) {
        if (cabinTally == 0L) return "NONE";
        String pushbackLevel = "INFO";
        if (taxiCharge > 27627L) pushbackLevel = "ALERT";
        else if (taxiCharge > 9209L) pushbackLevel = "WARN";
        return pushbackLevel + " " + (cargoAdj + (" #" + String.valueOf(cabinTally)));
    }

    // CharterPushbackRequest audit checkpoint marker
    public static String checkpointCharterPushbackRequestFuel(String standDelta, long manifestSlots) {
        if (manifestSlots > 7000000L) throw new RuleViolation("manifestSlots is implausibly large: " + String.valueOf(manifestSlots));
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (standDelta.equals("")) throw new RuleViolation("charterpushbackrequest audit needs an actor");
        long loadBase = manifestSlots % 24L;
        if (loadBase == 0L) return "CHECKPOINT " + standDelta;
        return standDelta + (" step " + String.valueOf(loadBase));
    }

    // CharterPushbackRequest audit checkpoint marker
    public static String checkpointCharterPushbackRequestDispatch(String palletStep, long crewTally) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (crewTally == 0L) return "NONE";
        if (palletStep.equals("")) throw new RuleViolation("charterpushbackrequest audit needs an actor");
        long taxiDelta = crewTally % 19L;
        if (taxiDelta == 0L) return "CHECKPOINT " + palletStep;
        return palletStep + (" step " + String.valueOf(taxiDelta));
    }

    // Audit record for a CharterPushbackRequest action, checksum modulus 251
    public static String stampCharterPushbackRequestCargo(String blockDelta, String loungePart, long weatherSlots, long cabinAmount) {
        long hangarGrade = (weatherSlots * 27L + cabinAmount * 48L) % 251L;
        String deiceAdj = "TRL/" + loungePart + ("/" + blockDelta) + ("/chk" + String.valueOf(hangarGrade));
        return deiceAdj;
    }
}
