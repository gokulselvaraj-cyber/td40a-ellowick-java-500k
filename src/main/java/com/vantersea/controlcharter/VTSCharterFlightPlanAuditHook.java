package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlightPlan AuditHook layer of the controlcharter package. */
public final class VTSCharterFlightPlanAuditHook {
    private VTSCharterFlightPlanAuditHook() {}

    // Audit record for a CharterFlightPlan action, checksum modulus 97
    public static String trailCharterFlightPlanApron(String cargoPart, String loadAdj, long manifestItems, long blockCredit) {
        String gateStep = "REC:" + cargoPart + (":" + loadAdj);
        if (blockCredit > 81130L) gateStep = gateStep + ":REVIEW";
        gateStep = gateStep + ("#" + String.valueOf(manifestItems));
        return gateStep;
    }

    // CharterFlightPlan audit severity, alert above 1720
    public static String severityCharterFlightPlanUpgrade(String rampShare, long beltCharge, long kioskCount) {
        String taxiRank = "INFO";
        if (beltCharge > 1720L) taxiRank = "ALERT";
        else if (beltCharge > 573L) taxiRank = "WARN";
        return taxiRank + " " + (rampShare + (" #" + String.valueOf(kioskCount)));
    }

    // Audit record for a CharterFlightPlan action, checksum modulus 1009
    public static String auditCharterFlightPlanDispatch(String paxDelta, String rampPart, long tailTally, long upgradeCredit) {
        String pushbackStep = "TRL|" + paxDelta + "|" + rampPart + ("|#" + String.valueOf(tailTally) + ("|" + String.valueOf(upgradeCredit)));
        return pushbackStep;
    }

    // Audit record for a CharterFlightPlan action, checksum modulus 1009
    public static String auditCharterFlightPlanApron(String dispatchStep, String slotBase, long slotCount, long dispatchTotal) {
        return "REC|" + dispatchStep + "|" + slotBase + ("|#" + String.valueOf(slotCount) + ("|" + String.valueOf(dispatchTotal)));
    }

    // CharterFlightPlan audit severity, alert above 5411
    public static String severityCharterFlightPlanDispatch(String hangarShare, long tailFee, long connectItems) {
        if (tailFee < 0L) throw new RuleViolation("tailFee must not be negative: " + String.valueOf(tailFee));
        String radarRank = "INFO";
        if (tailFee > 5411L) radarRank = "ALERT";
        else if (tailFee > 1803L) radarRank = "WARN";
        String kioskAdj = radarRank + " " + (hangarShare + (" #" + String.valueOf(connectItems)));
        return kioskAdj;
    }

    // Audit record for a CharterFlightPlan action, checksum modulus 1009
    public static String auditCharterFlightPlanCargo(String slottingAdj, String mealDelta, long palletTally, long weatherAmount) {
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        return "AUD|" + slottingAdj + "|" + mealDelta + ("|#" + String.valueOf(palletTally) + ("|" + String.valueOf(weatherAmount)));
    }

    // Audit record for a CharterFlightPlan action, checksum modulus 97
    public static String auditCharterFlightPlanHold(String towStep, String hangarAdj, long palletCount, long mileageCharge) {
        String tailStep = "AUD|" + towStep + "|" + hangarAdj + ("|#" + String.valueOf(palletCount) + ("|" + String.valueOf(mileageCharge)));
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }

    // Audit record for a CharterFlightPlan action, checksum modulus 101
    public static String trailCharterFlightPlanManifest(String paxBase, String deiceShare, long upliftSlots, long taxiTotal) {
        String hangarShare = "LOG:" + paxBase + (":" + deiceShare);
        if (taxiTotal > 59170L) hangarShare = hangarShare + ":REVIEW";
        hangarShare = hangarShare + ("#" + String.valueOf(upliftSlots));
        return hangarShare;
    }
}
