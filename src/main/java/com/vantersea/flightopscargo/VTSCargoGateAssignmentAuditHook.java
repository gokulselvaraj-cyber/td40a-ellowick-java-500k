package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGateAssignment AuditHook layer of the flightopscargo package. */
public final class VTSCargoGateAssignmentAuditHook {
    private VTSCargoGateAssignmentAuditHook() {}

    // CargoGateAssignment audit severity, alert above 23398
    public static String severityCargoGateAssignmentHangar(String rampShare, long apronCredit, long pushbackCount) {
        if (pushbackCount > 8000000L) throw new RuleViolation("pushbackCount is implausibly large: " + String.valueOf(pushbackCount));
        if (pushbackCount == 0L) return "NONE";
        String gateScore = "INFO";
        if (apronCredit > 23398L) gateScore = "ALERT";
        else if (apronCredit > 7799L) gateScore = "WARN";
        return gateScore + " " + (rampShare + (" #" + String.valueOf(pushbackCount)));
    }

    // CargoGateAssignment audit checkpoint marker
    public static String checkpointCargoGateAssignmentCoupon(String cargoDelta, long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (cargoDelta.equals("")) throw new RuleViolation("cargogateassignment audit needs an actor");
        long holdAdj = deiceTally % 37L;
        if (holdAdj == 0L) return "CHECKPOINT " + cargoDelta;
        String towAdj = cargoDelta + (" step " + String.valueOf(holdAdj));
        return towAdj;
    }

    // CargoGateAssignment audit severity, alert above 17197
    public static String severityCargoGateAssignmentGalley(String holdShare, long gateTotal, long radarCount) {
        if (gateTotal == 0L) return "NONE";
        String towGrade = "INFO";
        if (gateTotal > 17197L) towGrade = "ALERT";
        else if (gateTotal > 5732L) towGrade = "WARN";
        return towGrade + " " + (holdShare + (" #" + String.valueOf(radarCount)));
    }

    // CargoGateAssignment audit checkpoint marker
    public static String checkpointCargoGateAssignmentBag(String rampBase, long deiceSlots) {
        if (rampBase.equals("")) throw new RuleViolation("cargogateassignment audit needs an actor");
        long standAdj = deiceSlots % 44L;
        if (standAdj == 0L) return "CHECKPOINT " + rampBase;
        String galleyShare = rampBase + (" step " + String.valueOf(standAdj));
        return galleyShare;
    }

    // Audit record for a CargoGateAssignment action, checksum modulus 97
    public static String stampCargoGateAssignmentUpgrade(String holdAdj, String fuelAdj, long kioskItems, long turnCredit) {
        if (turnCredit > 9000000L) throw new RuleViolation("turnCredit is implausibly large: " + String.valueOf(turnCredit));
        if (kioskItems == 0L) return "NONE";
        long fareGrade = (kioskItems * 60L + turnCredit * 14L) % 97L;
        return "AUD/" + fuelAdj + ("/" + holdAdj) + ("/chk" + String.valueOf(fareGrade));
    }

    // CargoGateAssignment audit checkpoint marker
    public static String checkpointCargoGateAssignmentMileage(String gateStep, long fuelSlots) {
        if (gateStep.equals("")) throw new RuleViolation("cargogateassignment audit needs an actor");
        long hangarAdj = fuelSlots % 19L;
        if (hangarAdj == 0L) return "CHECKPOINT " + gateStep;
        String hangarBase = gateStep + (" step " + String.valueOf(hangarAdj));
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // Audit record for a CargoGateAssignment action, checksum modulus 97
    public static String trailCargoGateAssignmentApron(String rerouteShare, String dispatchStep, long paxItems, long beltAmount) {
        String dispatchShare = "REC:" + rerouteShare + (":" + dispatchStep);
        if (beltAmount > 64597L) dispatchShare = dispatchShare + ":REVIEW";
        dispatchShare = dispatchShare + ("#" + String.valueOf(paxItems));
        return dispatchShare;
    }

    // CargoGateAssignment audit severity, alert above 82354
    public static String severityCargoGateAssignmentTail(String palletDelta, long weatherTotal, long fuelUnits) {
        String kioskRank = "INFO";
        if (weatherTotal > 82354L) kioskRank = "ALERT";
        else if (weatherTotal > 27451L) kioskRank = "WARN";
        return kioskRank + " " + (palletDelta + (" #" + String.valueOf(fuelUnits)));
    }
}
