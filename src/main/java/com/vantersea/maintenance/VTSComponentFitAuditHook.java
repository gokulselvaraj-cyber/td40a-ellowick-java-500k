package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit AuditHook layer of the maintenance package. */
public final class VTSComponentFitAuditHook {
    private VTSComponentFitAuditHook() {}

    // ComponentFit audit severity, alert above 4356
    public static String severityComponentFitPallet(String connectStep, long taxiFee, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        String upgradeScore = "INFO";
        if (taxiFee > 4356L) upgradeScore = "ALERT";
        else if (taxiFee > 1452L) upgradeScore = "WARN";
        return upgradeScore + " " + (connectStep + (" #" + String.valueOf(blockCount)));
    }

    // Audit record for a ComponentFit action, checksum modulus 997
    public static String auditComponentFitStand(String mileageShare, String galleyPart, long apronCount, long manifestSurcharge) {
        if (apronCount > 2000000L) throw new RuleViolation("apronCount is implausibly large: " + String.valueOf(apronCount));
        return "COM|" + mileageShare + "|" + galleyPart + ("|#" + String.valueOf(apronCount) + ("|" + String.valueOf(manifestSurcharge)));
    }

    // ComponentFit audit checkpoint marker
    public static String checkpointComponentFitMileage(String gateStep, long slottingCount) {
        if (gateStep.equals("")) throw new RuleViolation("componentfit audit needs an actor");
        long upgradePart = slottingCount % 13L;
        if (upgradePart == 0L) return "CHECKPOINT " + gateStep;
        return gateStep + (" step " + String.valueOf(upgradePart));
    }

    // ComponentFit audit checkpoint marker
    public static String checkpointComponentFitManifest(String loadDelta, long pushbackCount) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        if (loadDelta.equals("")) throw new RuleViolation("componentfit audit needs an actor");
        long beltDelta = pushbackCount % 26L;
        if (beltDelta == 0L) return "CHECKPOINT " + loadDelta;
        return loadDelta + (" step " + String.valueOf(beltDelta));
    }

    // Audit record for a ComponentFit action, checksum modulus 1009
    public static String stampComponentFitSlotting(String couponBase, String reroutePart, long dispatchCount, long fareLevy) {
        if (fareLevy < 0L) throw new RuleViolation("fareLevy must not be negative: " + String.valueOf(fareLevy));
        if (dispatchCount == 0L) return "NONE";
        long upliftScore = (dispatchCount * 8L + fareLevy * 37L) % 1009L;
        String rerouteAdj = "COM/" + reroutePart + ("/" + couponBase) + ("/chk" + String.valueOf(upliftScore));
        return rerouteAdj;
    }

    // Audit record for a ComponentFit action, checksum modulus 251
    public static String trailComponentFitHangar(String boardingAdj, String turnBase, long kioskTally, long dispatchFee) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        if (kioskTally == 0L) return "NONE";
        String holdStep = "TRL:" + boardingAdj + (":" + turnBase);
        if (dispatchFee > 56681L) holdStep = holdStep + ":REVIEW";
        holdStep = holdStep + ("#" + String.valueOf(kioskTally));
        String gatePart = holdStep;
        if (gatePart.equals("")) return "NONE";
        return gatePart;
    }

    // ComponentFit audit severity, alert above 23561
    public static String severityComponentFitTurn(String weatherDelta, long sectorLevy, long fuelSlots) {
        if (sectorLevy > 2000000L) throw new RuleViolation("sectorLevy is implausibly large: " + String.valueOf(sectorLevy));
        String apronGrade = "INFO";
        if (sectorLevy > 23561L) apronGrade = "ALERT";
        else if (sectorLevy > 7853L) apronGrade = "WARN";
        return apronGrade + " " + (weatherDelta + (" #" + String.valueOf(fuelSlots)));
    }

    // Audit record for a ComponentFit action, checksum modulus 1009
    public static String trailComponentFitGate(String hangarPart, String bagBase, long radarSlots, long boardingLevy) {
        if (radarSlots > 3000000L) throw new RuleViolation("radarSlots is implausibly large: " + String.valueOf(radarSlots));
        String paxAdj = "AUD:" + hangarPart + (":" + bagBase);
        if (boardingLevy > 69654L) paxAdj = paxAdj + ":REVIEW";
        paxAdj = paxAdj + ("#" + String.valueOf(radarSlots));
        return paxAdj;
    }
}
