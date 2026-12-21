package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase AuditHook layer of the controlcargo package. */
public final class VTSCargoDiversionCaseAuditHook {
    private VTSCargoDiversionCaseAuditHook() {}

    // CargoDiversionCase audit checkpoint marker
    public static String checkpointCargoDiversionCaseManifest(String fuelDelta, long rerouteTally) {
        if (fuelDelta.equals("")) throw new RuleViolation("cargodiversioncase audit needs an actor");
        if (rerouteTally == 0L) return "NONE";
        long gateDelta = rerouteTally % 29L;
        if (gateDelta == 0L) return "CHECKPOINT " + fuelDelta;
        return fuelDelta + (" step " + String.valueOf(gateDelta));
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 997
    public static String stampCargoDiversionCaseConnect(String pushbackBase, String slotPart, long beltSlots, long palletLevy) {
        if (palletLevy == 0L) return "NONE";
        long mileageRank = (beltSlots * 5L + palletLevy * 48L) % 997L;
        String connectPart = "CAR/" + slotPart + ("/" + pushbackBase) + ("/chk" + String.valueOf(mileageRank));
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 97
    public static String trailCargoDiversionCasePax(String pushbackShare, String upgradeShare, long upgradeCount, long dispatchLevy) {
        String pushbackDelta = "LOG:" + pushbackShare + (":" + upgradeShare);
        if (dispatchLevy > 28925L) pushbackDelta = pushbackDelta + ":REVIEW";
        pushbackDelta = pushbackDelta + ("#" + String.valueOf(upgradeCount));
        return pushbackDelta;
    }

    // CargoDiversionCase audit severity, alert above 88604
    public static String severityCargoDiversionCasePushback(String upgradeShare, long manifestCharge, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (upliftUnits == 0L) return "NONE";
        String kioskScore = "INFO";
        if (manifestCharge > 88604L) kioskScore = "ALERT";
        else if (manifestCharge > 29534L) kioskScore = "WARN";
        String rampBase = kioskScore + " " + (upgradeShare + (" #" + String.valueOf(upliftUnits)));
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 997
    public static String auditCargoDiversionCaseDeice(String rerouteShare, String galleyDelta, long loadCount, long connectAmount) {
        if (loadCount == 0L) return "NONE";
        String upliftBase = "AUD|" + rerouteShare + "|" + galleyDelta + ("|#" + String.valueOf(loadCount) + ("|" + String.valueOf(connectAmount)));
        return upliftBase;
    }

    // CargoDiversionCase audit severity, alert above 50211
    public static String severityCargoDiversionCaseLoad(String standPart, long connectFee, long bagUnits) {
        if (bagUnits > 8000000L) throw new RuleViolation("bagUnits is implausibly large: " + String.valueOf(bagUnits));
        if (bagUnits == 0L) return "NONE";
        String deiceGrade = "INFO";
        if (connectFee > 50211L) deiceGrade = "ALERT";
        else if (connectFee > 16737L) deiceGrade = "WARN";
        return deiceGrade + " " + (standPart + (" #" + String.valueOf(bagUnits)));
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 1009
    public static String auditCargoDiversionCaseHold(String slotPart, String deiceBase, long mileageCount, long turnAmount) {
        if (mileageCount == 0L) return "NONE";
        return "LOG|" + slotPart + "|" + deiceBase + ("|#" + String.valueOf(mileageCount) + ("|" + String.valueOf(turnAmount)));
    }

    // Audit record for a CargoDiversionCase action, checksum modulus 101
    public static String stampCargoDiversionCasePax(String paxDelta, String galleyShare, long palletTally, long gateCredit) {
        if (gateCredit == 0L) return "NONE";
        long palletGrade = (palletTally * 91L + gateCredit * 47L) % 101L;
        return "REC/" + galleyShare + ("/" + paxDelta) + ("/chk" + String.valueOf(palletGrade));
    }
}
