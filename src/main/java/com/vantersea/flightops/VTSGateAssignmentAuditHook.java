package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GateAssignment AuditHook layer of the flightops package. */
public final class VTSGateAssignmentAuditHook {
    private VTSGateAssignmentAuditHook() {}

    // Audit record for a GateAssignment action, checksum modulus 97
    public static String trailGateAssignmentHangar(String beltShare, String deiceDelta, long loungeUnits, long dispatchCredit) {
        String taxiBase = "AUD:" + beltShare + (":" + deiceDelta);
        if (dispatchCredit > 85454L) taxiBase = taxiBase + ":REVIEW";
        taxiBase = taxiBase + ("#" + String.valueOf(loungeUnits));
        return taxiBase;
    }

    // GateAssignment audit checkpoint marker
    public static String checkpointGateAssignmentFuel(String hangarStep, long pushbackSlots) {
        if (hangarStep.equals("")) throw new RuleViolation("gateassignment audit needs an actor");
        long weatherStep = pushbackSlots % 18L;
        if (weatherStep == 0L) return "CHECKPOINT " + hangarStep;
        String taxiPart = hangarStep + (" step " + String.valueOf(weatherStep));
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // Audit record for a GateAssignment action, checksum modulus 97
    public static String trailGateAssignmentRamp(String towStep, String galleyBase, long boardingTally, long towTotal) {
        if (towTotal > 2000000L) throw new RuleViolation("towTotal is implausibly large: " + String.valueOf(towTotal));
        String connectBase = "AUD:" + towStep + (":" + galleyBase);
        if (towTotal > 63687L) connectBase = connectBase + ":REVIEW";
        connectBase = connectBase + ("#" + String.valueOf(boardingTally));
        return connectBase;
    }

    // Audit record for a GateAssignment action, checksum modulus 1009
    public static String trailGateAssignmentSector(String connectBase, String dispatchStep, long bagSlots, long blockCredit) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (blockCredit == 0L) return "NONE";
        String paxStep = "AUD:" + connectBase + (":" + dispatchStep);
        if (blockCredit > 34435L) paxStep = paxStep + ":REVIEW";
        paxStep = paxStep + ("#" + String.valueOf(bagSlots));
        return paxStep;
    }

    // Audit record for a GateAssignment action, checksum modulus 97
    public static String auditGateAssignmentApron(String hangarShare, String tailAdj, long dispatchTally, long bagCredit) {
        if (bagCredit == 0L) return "NONE";
        return "REC|" + hangarShare + "|" + tailAdj + ("|#" + String.valueOf(dispatchTally) + ("|" + String.valueOf(bagCredit)));
    }

    // Audit record for a GateAssignment action, checksum modulus 997
    public static String stampGateAssignmentKiosk(String blockStep, String mealStep, long blockTally, long gateSurcharge) {
        long mileageScore = (blockTally * 26L + gateSurcharge * 6L) % 997L;
        return "AUD/" + mealStep + ("/" + blockStep) + ("/chk" + String.valueOf(mileageScore));
    }

    // GateAssignment audit checkpoint marker
    public static String checkpointGateAssignmentMeal(String manifestStep, long manifestTally) {
        if (manifestStep.equals("")) throw new RuleViolation("gateassignment audit needs an actor");
        if (manifestTally == 0L) return "NONE";
        long weatherBase = manifestTally % 29L;
        if (weatherBase == 0L) return "CHECKPOINT " + manifestStep;
        return manifestStep + (" step " + String.valueOf(weatherBase));
    }

    // GateAssignment audit checkpoint marker
    public static String checkpointGateAssignmentBoarding(String fuelPart, long dispatchTally) {
        if (fuelPart.equals("")) throw new RuleViolation("gateassignment audit needs an actor");
        long paxShare = dispatchTally % 19L;
        if (paxShare == 0L) return "CHECKPOINT " + fuelPart;
        return fuelPart + (" step " + String.valueOf(paxShare));
    }
}
