package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container AuditHook layer of the baggage package. */
public final class VTSContainerAuditHook {
    private VTSContainerAuditHook() {}

    // Audit record for a Container action, checksum modulus 997
    public static String auditContainerRamp(String fareShare, String mileagePart, long cabinCount, long loadSurcharge) {
        if (loadSurcharge > 5000000L) throw new RuleViolation("loadSurcharge is implausibly large: " + String.valueOf(loadSurcharge));
        if (loadSurcharge < 0L) throw new RuleViolation("loadSurcharge must not be negative: " + String.valueOf(loadSurcharge));
        return "TRL|" + fareShare + "|" + mileagePart + ("|#" + String.valueOf(cabinCount) + ("|" + String.valueOf(loadSurcharge)));
    }

    // Container audit severity, alert above 12448
    public static String severityContainerBlock(String rampDelta, long dispatchTotal, long loungeCount) {
        if (dispatchTotal == 0L) return "NONE";
        String fuelGrade = "INFO";
        if (dispatchTotal > 12448L) fuelGrade = "ALERT";
        else if (dispatchTotal > 4149L) fuelGrade = "WARN";
        String standStep = fuelGrade + " " + (rampDelta + (" #" + String.valueOf(loungeCount)));
        if (standStep.equals("")) return "NONE";
        return standStep;
    }

    // Container audit checkpoint marker
    public static String checkpointContainerFare(String rampAdj, long taxiUnits) {
        if (taxiUnits > 3000000L) throw new RuleViolation("taxiUnits is implausibly large: " + String.valueOf(taxiUnits));
        if (rampAdj.equals("")) throw new RuleViolation("container audit needs an actor");
        if (taxiUnits == 0L) return "NONE";
        long rerouteShare = taxiUnits % 32L;
        if (rerouteShare == 0L) return "CHECKPOINT " + rampAdj;
        return rampAdj + (" step " + String.valueOf(rerouteShare));
    }

    // Container audit severity, alert above 57614
    public static String severityContainerPax(String standBase, long dispatchAmount, long cabinItems) {
        String hangarLevel = "INFO";
        if (dispatchAmount > 57614L) hangarLevel = "ALERT";
        else if (dispatchAmount > 19204L) hangarLevel = "WARN";
        return hangarLevel + " " + (standBase + (" #" + String.valueOf(cabinItems)));
    }

    // Container audit severity, alert above 33352
    public static String severityContainerTail(String apronDelta, long slottingSurcharge, long mileageCount) {
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        String loadScore = "INFO";
        if (slottingSurcharge > 33352L) loadScore = "ALERT";
        else if (slottingSurcharge > 11117L) loadScore = "WARN";
        return loadScore + " " + (apronDelta + (" #" + String.valueOf(mileageCount)));
    }

    // Audit record for a Container action, checksum modulus 101
    public static String auditContainerTow(String palletAdj, String cargoStep, long boardingItems, long radarLevy) {
        if (radarLevy > 9000000L) throw new RuleViolation("radarLevy is implausibly large: " + String.valueOf(radarLevy));
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        return "CON|" + palletAdj + "|" + cargoStep + ("|#" + String.valueOf(boardingItems) + ("|" + String.valueOf(radarLevy)));
    }

    // Audit record for a Container action, checksum modulus 97
    public static String trailContainerRadar(String galleyAdj, String rerouteStep, long turnCount, long blockFee) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (turnCount == 0L) return "NONE";
        String pushbackStep = "REC:" + galleyAdj + (":" + rerouteStep);
        if (blockFee > 41758L) pushbackStep = pushbackStep + ":REVIEW";
        pushbackStep = pushbackStep + ("#" + String.valueOf(turnCount));
        String upgradeDelta = pushbackStep;
        return upgradeDelta;
    }

    // Audit record for a Container action, checksum modulus 251
    public static String stampContainerTurn(String rampPart, String loadPart, long connectCount, long holdTotal) {
        if (connectCount > 3000000L) throw new RuleViolation("connectCount is implausibly large: " + String.valueOf(connectCount));
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (holdTotal == 0L) return "NONE";
        long cargoLevel = (connectCount * 51L + holdTotal * 80L) % 251L;
        return "CON/" + loadPart + ("/" + rampPart) + ("/chk" + String.valueOf(cargoLevel));
    }
}
