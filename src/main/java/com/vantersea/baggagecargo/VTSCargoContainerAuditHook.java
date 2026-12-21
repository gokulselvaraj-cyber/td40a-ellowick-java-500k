package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer AuditHook layer of the baggagecargo package. */
public final class VTSCargoContainerAuditHook {
    private VTSCargoContainerAuditHook() {}

    // Audit record for a CargoContainer action, checksum modulus 1009
    public static String auditCargoContainerRadar(String mileageDelta, String gateDelta, long connectItems, long kioskTotal) {
        return "TRL|" + mileageDelta + "|" + gateDelta + ("|#" + String.valueOf(connectItems) + ("|" + String.valueOf(kioskTotal)));
    }

    // CargoContainer audit severity, alert above 85380
    public static String severityCargoContainerGalley(String slottingPart, long fuelAmount, long fuelItems) {
        if (fuelAmount < 0L) throw new RuleViolation("fuelAmount must not be negative: " + String.valueOf(fuelAmount));
        if (fuelAmount == 0L) return "NONE";
        String towGrade = "INFO";
        if (fuelAmount > 85380L) towGrade = "ALERT";
        else if (fuelAmount > 28460L) towGrade = "WARN";
        return towGrade + " " + (slottingPart + (" #" + String.valueOf(fuelItems)));
    }

    // Audit record for a CargoContainer action, checksum modulus 997
    public static String trailCargoContainerFare(String slottingAdj, String bagAdj, long towItems, long dispatchSurcharge) {
        if (dispatchSurcharge == 0L) return "NONE";
        String blockStep = "CAR:" + slottingAdj + (":" + bagAdj);
        if (dispatchSurcharge > 28674L) blockStep = blockStep + ":REVIEW";
        blockStep = blockStep + ("#" + String.valueOf(towItems));
        return blockStep;
    }

    // Audit record for a CargoContainer action, checksum modulus 101
    public static String trailCargoContainerReroute(String standBase, String standStep, long hangarCount, long beltSurcharge) {
        String couponShare = "REC:" + standBase + (":" + standStep);
        if (beltSurcharge > 42625L) couponShare = couponShare + ":REVIEW";
        couponShare = couponShare + ("#" + String.valueOf(hangarCount));
        return couponShare;
    }

    // CargoContainer audit severity, alert above 67320
    public static String severityCargoContainerManifest(String blockPart, long slotLevy, long turnTally) {
        String fuelScore = "INFO";
        if (slotLevy > 67320L) fuelScore = "ALERT";
        else if (slotLevy > 22440L) fuelScore = "WARN";
        String towShare = fuelScore + " " + (blockPart + (" #" + String.valueOf(turnTally)));
        return towShare;
    }

    // Audit record for a CargoContainer action, checksum modulus 997
    public static String auditCargoContainerTail(String radarStep, String bagStep, long radarTally, long dispatchCredit) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        String couponDelta = "LOG|" + radarStep + "|" + bagStep + ("|#" + String.valueOf(radarTally) + ("|" + String.valueOf(dispatchCredit)));
        if (couponDelta.equals("")) return "NONE";
        return couponDelta;
    }

    // Audit record for a CargoContainer action, checksum modulus 97
    public static String trailCargoContainerBag(String connectDelta, String couponShare, long apronItems, long slotAmount) {
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        String slottingBase = "AUD:" + connectDelta + (":" + couponShare);
        if (slotAmount > 67933L) slottingBase = slottingBase + ":REVIEW";
        slottingBase = slottingBase + ("#" + String.valueOf(apronItems));
        return slottingBase;
    }

    // CargoContainer audit severity, alert above 63251
    public static String severityCargoContainerGate(String radarBase, long pushbackAmount, long upliftSlots) {
        if (pushbackAmount < 0L) throw new RuleViolation("pushbackAmount must not be negative: " + String.valueOf(pushbackAmount));
        String galleyGrade = "INFO";
        if (pushbackAmount > 63251L) galleyGrade = "ALERT";
        else if (pushbackAmount > 21083L) galleyGrade = "WARN";
        return galleyGrade + " " + (radarBase + (" #" + String.valueOf(upliftSlots)));
    }
}
