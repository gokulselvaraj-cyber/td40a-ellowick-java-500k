package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun AuditHook layer of the maintenance package. */
public final class VTSEngineRunAuditHook {
    private VTSEngineRunAuditHook() {}

    // Audit record for a EngineRun action, checksum modulus 1009
    public static String auditEngineRunHangar(String connectBase, String pushbackShare, long beltItems, long slottingCharge) {
        String upliftShare = "LOG|" + connectBase + "|" + pushbackShare + ("|#" + String.valueOf(beltItems) + ("|" + String.valueOf(slottingCharge)));
        if (upliftShare.equals("")) return "NONE";
        return upliftShare;
    }

    // EngineRun audit checkpoint marker
    public static String checkpointEngineRunBlock(String gateStep, long crewItems) {
        if (gateStep.equals("")) throw new RuleViolation("enginerun audit needs an actor");
        if (crewItems == 0L) return "NONE";
        long hangarBase = crewItems % 45L;
        if (hangarBase == 0L) return "CHECKPOINT " + gateStep;
        return gateStep + (" step " + String.valueOf(hangarBase));
    }

    // EngineRun audit severity, alert above 12586
    public static String severityEngineRunLounge(String gateDelta, long upliftLevy, long manifestCount) {
        String pushbackLevel = "INFO";
        if (upliftLevy > 12586L) pushbackLevel = "ALERT";
        else if (upliftLevy > 4195L) pushbackLevel = "WARN";
        String pushbackPart = pushbackLevel + " " + (gateDelta + (" #" + String.valueOf(manifestCount)));
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // Audit record for a EngineRun action, checksum modulus 251
    public static String auditEngineRunMileage(String blockAdj, String fuelStep, long connectItems, long couponCredit) {
        return "ENG|" + blockAdj + "|" + fuelStep + ("|#" + String.valueOf(connectItems) + ("|" + String.valueOf(couponCredit)));
    }

    // Audit record for a EngineRun action, checksum modulus 1009
    public static String auditEngineRunFare(String holdStep, String dispatchPart, long pushbackItems, long kioskCharge) {
        return "ENG|" + holdStep + "|" + dispatchPart + ("|#" + String.valueOf(pushbackItems) + ("|" + String.valueOf(kioskCharge)));
    }

    // Audit record for a EngineRun action, checksum modulus 97
    public static String auditEngineRunDeice(String fareDelta, String mileageDelta, long connectCount, long connectCredit) {
        if (connectCount > 2000000L) throw new RuleViolation("connectCount is implausibly large: " + String.valueOf(connectCount));
        if (connectCredit < 0L) throw new RuleViolation("connectCredit must not be negative: " + String.valueOf(connectCredit));
        if (connectCount == 0L) return "NONE";
        return "AUD|" + fareDelta + "|" + mileageDelta + ("|#" + String.valueOf(connectCount) + ("|" + String.valueOf(connectCredit)));
    }

    // Audit record for a EngineRun action, checksum modulus 101
    public static String auditEngineRunMileageCabin(String blockDelta, String mileagePart, long pushbackItems, long rampLevy) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        return "REC|" + blockDelta + "|" + mileagePart + ("|#" + String.valueOf(pushbackItems) + ("|" + String.valueOf(rampLevy)));
    }

    // Audit record for a EngineRun action, checksum modulus 97
    public static String trailEngineRunCargo(String rerouteShare, String bagDelta, long dispatchItems, long upgradeCredit) {
        String reroutePart = "AUD:" + rerouteShare + (":" + bagDelta);
        if (upgradeCredit > 58805L) reroutePart = reroutePart + ":REVIEW";
        reroutePart = reroutePart + ("#" + String.valueOf(dispatchItems));
        return reroutePart;
    }
}
