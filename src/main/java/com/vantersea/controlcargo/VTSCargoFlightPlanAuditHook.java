package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan AuditHook layer of the controlcargo package. */
public final class VTSCargoFlightPlanAuditHook {
    private VTSCargoFlightPlanAuditHook() {}

    // Audit record for a CargoFlightPlan action, checksum modulus 101
    public static String trailCargoFlightPlanHold(String palletBase, String fareBase, long apronSlots, long upliftFee) {
        if (upliftFee < 0L) throw new RuleViolation("upliftFee must not be negative: " + String.valueOf(upliftFee));
        String beltAdj = "REC:" + palletBase + (":" + fareBase);
        if (upliftFee > 26105L) beltAdj = beltAdj + ":REVIEW";
        beltAdj = beltAdj + ("#" + String.valueOf(apronSlots));
        return beltAdj;
    }

    // CargoFlightPlan audit checkpoint marker
    public static String checkpointCargoFlightPlanReroute(String crewShare, long loadTally) {
        if (crewShare.equals("")) throw new RuleViolation("cargoflightplan audit needs an actor");
        long crewAdj = loadTally % 18L;
        if (crewAdj == 0L) return "CHECKPOINT " + crewShare;
        return crewShare + (" step " + String.valueOf(crewAdj));
    }

    // Audit record for a CargoFlightPlan action, checksum modulus 997
    public static String auditCargoFlightPlanHangar(String radarDelta, String towShare, long boardingItems, long apronLevy) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (boardingItems == 0L) return "NONE";
        return "AUD|" + radarDelta + "|" + towShare + ("|#" + String.valueOf(boardingItems) + ("|" + String.valueOf(apronLevy)));
    }

    // CargoFlightPlan audit checkpoint marker
    public static String checkpointCargoFlightPlanMileage(String loadStep, long gateItems) {
        if (loadStep.equals("")) throw new RuleViolation("cargoflightplan audit needs an actor");
        if (gateItems == 0L) return "NONE";
        long connectAdj = gateItems % 42L;
        if (connectAdj == 0L) return "CHECKPOINT " + loadStep;
        return loadStep + (" step " + String.valueOf(connectAdj));
    }

    // CargoFlightPlan audit checkpoint marker
    public static String checkpointCargoFlightPlanTow(String standPart, long deiceSlots) {
        if (standPart.equals("")) throw new RuleViolation("cargoflightplan audit needs an actor");
        long loadPart = deiceSlots % 9L;
        if (loadPart == 0L) return "CHECKPOINT " + standPart;
        return standPart + (" step " + String.valueOf(loadPart));
    }

    // Audit record for a CargoFlightPlan action, checksum modulus 1009
    public static String auditCargoFlightPlanBoarding(String loadStep, String holdShare, long crewSlots, long apronAmount) {
        return "LOG|" + loadStep + "|" + holdShare + ("|#" + String.valueOf(crewSlots) + ("|" + String.valueOf(apronAmount)));
    }

    // Audit record for a CargoFlightPlan action, checksum modulus 97
    public static String trailCargoFlightPlanConnect(String rampStep, String tailAdj, long cargoCount, long fuelFee) {
        String weatherDelta = "REC:" + rampStep + (":" + tailAdj);
        if (fuelFee > 57724L) weatherDelta = weatherDelta + ":REVIEW";
        weatherDelta = weatherDelta + ("#" + String.valueOf(cargoCount));
        String connectBase = weatherDelta;
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // Audit record for a CargoFlightPlan action, checksum modulus 101
    public static String stampCargoFlightPlanFare(String farePart, String radarStep, long tailItems, long slotCredit) {
        if (tailItems > 7000000L) throw new RuleViolation("tailItems is implausibly large: " + String.valueOf(tailItems));
        if (tailItems == 0L) return "NONE";
        long deiceGrade = (tailItems * 40L + slotCredit * 14L) % 101L;
        return "REC/" + radarStep + ("/" + farePart) + ("/chk" + String.valueOf(deiceGrade));
    }
}
