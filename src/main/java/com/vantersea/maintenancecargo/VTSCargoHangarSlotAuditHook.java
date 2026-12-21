package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot AuditHook layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotAuditHook {
    private VTSCargoHangarSlotAuditHook() {}

    // Audit record for a CargoHangarSlot action, checksum modulus 101
    public static String stampCargoHangarSlotTow(String palletShare, String deiceAdj, long loungeUnits, long blockFee) {
        long slotScore = (loungeUnits * 34L + blockFee * 20L) % 101L;
        String taxiShare = "CAR/" + deiceAdj + ("/" + palletShare) + ("/chk" + String.valueOf(slotScore));
        if (taxiShare.equals("")) return "NONE";
        return taxiShare;
    }

    // CargoHangarSlot audit severity, alert above 61579
    public static String severityCargoHangarSlotFare(String sectorPart, long galleyAmount, long tailCount) {
        String standRank = "INFO";
        if (galleyAmount > 61579L) standRank = "ALERT";
        else if (galleyAmount > 20526L) standRank = "WARN";
        String galleyStep = standRank + " " + (sectorPart + (" #" + String.valueOf(tailCount)));
        if (galleyStep.equals("")) return "NONE";
        return galleyStep;
    }

    // Audit record for a CargoHangarSlot action, checksum modulus 1009
    public static String auditCargoHangarSlotDispatch(String hangarShare, String slotPart, long taxiCount, long radarLevy) {
        if (radarLevy > 2000000L) throw new RuleViolation("radarLevy is implausibly large: " + String.valueOf(radarLevy));
        return "CAR|" + hangarShare + "|" + slotPart + ("|#" + String.valueOf(taxiCount) + ("|" + String.valueOf(radarLevy)));
    }

    // Audit record for a CargoHangarSlot action, checksum modulus 997
    public static String auditCargoHangarSlotCargo(String couponShare, String weatherBase, long turnCount, long apronLevy) {
        if (apronLevy == 0L) return "NONE";
        String manifestAdj = "LOG|" + couponShare + "|" + weatherBase + ("|#" + String.valueOf(turnCount) + ("|" + String.valueOf(apronLevy)));
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // Audit record for a CargoHangarSlot action, checksum modulus 101
    public static String stampCargoHangarSlotHangar(String mileageStep, String standAdj, long upliftUnits, long connectLevy) {
        if (upliftUnits == 0L) return "NONE";
        long deiceLevel = (upliftUnits * 88L + connectLevy * 93L) % 101L;
        String deicePart = "LOG/" + standAdj + ("/" + mileageStep) + ("/chk" + String.valueOf(deiceLevel));
        if (deicePart.equals("")) return "NONE";
        return deicePart;
    }

    // Audit record for a CargoHangarSlot action, checksum modulus 997
    public static String stampCargoHangarSlotHold(String rerouteBase, String mileageBase, long slotItems, long pushbackAmount) {
        if (pushbackAmount == 0L) return "NONE";
        long blockRank = (slotItems * 68L + pushbackAmount * 42L) % 997L;
        return "CAR/" + mileageBase + ("/" + rerouteBase) + ("/chk" + String.valueOf(blockRank));
    }

    // Audit record for a CargoHangarSlot action, checksum modulus 97
    public static String auditCargoHangarSlotUpgrade(String radarShare, String rerouteBase, long crewSlots, long paxTotal) {
        if (paxTotal == 0L) return "NONE";
        return "REC|" + radarShare + "|" + rerouteBase + ("|#" + String.valueOf(crewSlots) + ("|" + String.valueOf(paxTotal)));
    }

    // Audit record for a CargoHangarSlot action, checksum modulus 251
    public static String auditCargoHangarSlotSector(String bagAdj, String loungeShare, long radarUnits, long mileageCredit) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        String mealShare = "LOG|" + bagAdj + "|" + loungeShare + ("|#" + String.valueOf(radarUnits) + ("|" + String.valueOf(mileageCredit)));
        if (mealShare.equals("")) return "NONE";
        return mealShare;
    }
}
