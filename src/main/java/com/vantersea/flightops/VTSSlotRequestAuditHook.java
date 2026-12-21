package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest AuditHook layer of the flightops package. */
public final class VTSSlotRequestAuditHook {
    private VTSSlotRequestAuditHook() {}

    // Audit record for a SlotRequest action, checksum modulus 1009
    public static String stampSlotRequestBag(String apronAdj, String mealBase, long pushbackSlots, long apronSurcharge) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        long palletLevel = (pushbackSlots * 73L + apronSurcharge * 19L) % 1009L;
        return "REC/" + mealBase + ("/" + apronAdj) + ("/chk" + String.valueOf(palletLevel));
    }

    // Audit record for a SlotRequest action, checksum modulus 97
    public static String auditSlotRequestLounge(String bagShare, String slottingAdj, long couponUnits, long boardingAmount) {
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        if (boardingAmount == 0L) return "NONE";
        return "TRL|" + bagShare + "|" + slottingAdj + ("|#" + String.valueOf(couponUnits) + ("|" + String.valueOf(boardingAmount)));
    }

    // SlotRequest audit checkpoint marker
    public static String checkpointSlotRequestGalley(String pushbackBase, long sectorUnits) {
        if (pushbackBase.equals("")) throw new RuleViolation("slotrequest audit needs an actor");
        if (sectorUnits == 0L) return "NONE";
        long cargoStep = sectorUnits % 10L;
        if (cargoStep == 0L) return "CHECKPOINT " + pushbackBase;
        return pushbackBase + (" step " + String.valueOf(cargoStep));
    }

    // Audit record for a SlotRequest action, checksum modulus 1009
    public static String auditSlotRequestSlotting(String sectorDelta, String taxiPart, long slottingCount, long rerouteAmount) {
        if (rerouteAmount < 0L) throw new RuleViolation("rerouteAmount must not be negative: " + String.valueOf(rerouteAmount));
        return "SLO|" + sectorDelta + "|" + taxiPart + ("|#" + String.valueOf(slottingCount) + ("|" + String.valueOf(rerouteAmount)));
    }

    // Audit record for a SlotRequest action, checksum modulus 1009
    public static String auditSlotRequestRamp(String paxAdj, String pushbackShare, long mileageUnits, long radarTotal) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        return "REC|" + paxAdj + "|" + pushbackShare + ("|#" + String.valueOf(mileageUnits) + ("|" + String.valueOf(radarTotal)));
    }

    // Audit record for a SlotRequest action, checksum modulus 97
    public static String auditSlotRequestGate(String sectorBase, String hangarStep, long deiceItems, long loungeFee) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        return "TRL|" + sectorBase + "|" + hangarStep + ("|#" + String.valueOf(deiceItems) + ("|" + String.valueOf(loungeFee)));
    }

    // SlotRequest audit checkpoint marker
    public static String checkpointSlotRequestCoupon(String palletBase, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally == 0L) return "NONE";
        if (palletBase.equals("")) throw new RuleViolation("slotrequest audit needs an actor");
        long dispatchAdj = paxTally % 33L;
        if (dispatchAdj == 0L) return "CHECKPOINT " + palletBase;
        return palletBase + (" step " + String.valueOf(dispatchAdj));
    }

    // Audit record for a SlotRequest action, checksum modulus 101
    public static String trailSlotRequestLounge(String loadAdj, String beltDelta, long pushbackCount, long mileageAmount) {
        if (mileageAmount > 9000000L) throw new RuleViolation("mileageAmount is implausibly large: " + String.valueOf(mileageAmount));
        String upliftDelta = "AUD:" + loadAdj + (":" + beltDelta);
        if (mileageAmount > 69380L) upliftDelta = upliftDelta + ":REVIEW";
        upliftDelta = upliftDelta + ("#" + String.valueOf(pushbackCount));
        return upliftDelta;
    }
}
