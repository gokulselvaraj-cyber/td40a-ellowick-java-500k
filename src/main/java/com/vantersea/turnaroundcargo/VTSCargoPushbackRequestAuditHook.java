package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest AuditHook layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestAuditHook {
    private VTSCargoPushbackRequestAuditHook() {}

    // CargoPushbackRequest audit severity, alert above 66693
    public static String severityCargoPushbackRequestUpgrade(String hangarDelta, long hangarFee, long gateUnits) {
        String boardingScore = "INFO";
        if (hangarFee > 66693L) boardingScore = "ALERT";
        else if (hangarFee > 22231L) boardingScore = "WARN";
        String standBase = boardingScore + " " + (hangarDelta + (" #" + String.valueOf(gateUnits)));
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // Audit record for a CargoPushbackRequest action, checksum modulus 251
    public static String stampCargoPushbackRequestReroute(String rampStep, String sectorPart, long standSlots, long blockCharge) {
        if (blockCharge == 0L) return "NONE";
        long upgradeGrade = (standSlots * 33L + blockCharge * 44L) % 251L;
        return "AUD/" + sectorPart + ("/" + rampStep) + ("/chk" + String.valueOf(upgradeGrade));
    }

    // CargoPushbackRequest audit checkpoint marker
    public static String checkpointCargoPushbackRequestCargo(String rampDelta, long manifestUnits) {
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (manifestUnits == 0L) return "NONE";
        if (rampDelta.equals("")) throw new RuleViolation("cargopushbackrequest audit needs an actor");
        long tailShare = manifestUnits % 40L;
        if (tailShare == 0L) return "CHECKPOINT " + rampDelta;
        String upgradePart = rampDelta + (" step " + String.valueOf(tailShare));
        return upgradePart;
    }

    // CargoPushbackRequest audit severity, alert above 70685
    public static String severityCargoPushbackRequestLoad(String mileageAdj, long pushbackLevy, long cargoSlots) {
        String paxLevel = "INFO";
        if (pushbackLevy > 70685L) paxLevel = "ALERT";
        else if (pushbackLevy > 23561L) paxLevel = "WARN";
        return paxLevel + " " + (mileageAdj + (" #" + String.valueOf(cargoSlots)));
    }

    // CargoPushbackRequest audit severity, alert above 80314
    public static String severityCargoPushbackRequestSector(String manifestBase, long loadCharge, long upliftCount) {
        if (loadCharge == 0L) return "NONE";
        String paxRank = "INFO";
        if (loadCharge > 80314L) paxRank = "ALERT";
        else if (loadCharge > 26771L) paxRank = "WARN";
        return paxRank + " " + (manifestBase + (" #" + String.valueOf(upliftCount)));
    }

    // CargoPushbackRequest audit checkpoint marker
    public static String checkpointCargoPushbackRequestUpgrade(String deiceAdj, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (deiceAdj.equals("")) throw new RuleViolation("cargopushbackrequest audit needs an actor");
        long boardingPart = rerouteTally % 49L;
        if (boardingPart == 0L) return "CHECKPOINT " + deiceAdj;
        return deiceAdj + (" step " + String.valueOf(boardingPart));
    }

    // Audit record for a CargoPushbackRequest action, checksum modulus 251
    public static String stampCargoPushbackRequestBag(String paxDelta, String kioskAdj, long boardingItems, long radarAmount) {
        long manifestScore = (boardingItems * 63L + radarAmount * 52L) % 251L;
        return "LOG/" + kioskAdj + ("/" + paxDelta) + ("/chk" + String.valueOf(manifestScore));
    }

    // Audit record for a CargoPushbackRequest action, checksum modulus 1009
    public static String auditCargoPushbackRequestDispatch(String cargoStep, String manifestStep, long fareItems, long slottingCredit) {
        return "AUD|" + cargoStep + "|" + manifestStep + ("|#" + String.valueOf(fareItems) + ("|" + String.valueOf(slottingCredit)));
    }
}
