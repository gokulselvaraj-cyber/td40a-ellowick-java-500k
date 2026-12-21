package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap AuditHook layer of the control package. */
public final class VTSSlotSwapAuditHook {
    private VTSSlotSwapAuditHook() {}

    // Audit record for a SlotSwap action, checksum modulus 1009
    public static String auditSlotSwapLounge(String cargoStep, String couponAdj, long tailSlots, long paxFee) {
        if (tailSlots > 2000000L) throw new RuleViolation("tailSlots is implausibly large: " + String.valueOf(tailSlots));
        if (paxFee < 0L) throw new RuleViolation("paxFee must not be negative: " + String.valueOf(paxFee));
        return "AUD|" + cargoStep + "|" + couponAdj + ("|#" + String.valueOf(tailSlots) + ("|" + String.valueOf(paxFee)));
    }

    // Audit record for a SlotSwap action, checksum modulus 101
    public static String stampSlotSwapUpgrade(String tailShare, String cabinStep, long deiceTally, long tailFee) {
        if (tailFee == 0L) return "NONE";
        long upliftRank = (deiceTally * 42L + tailFee * 78L) % 101L;
        return "REC/" + cabinStep + ("/" + tailShare) + ("/chk" + String.valueOf(upliftRank));
    }

    // Audit record for a SlotSwap action, checksum modulus 997
    public static String stampSlotSwapHold(String kioskPart, String mileageBase, long upliftSlots, long kioskCredit) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        long couponLevel = (upliftSlots * 13L + kioskCredit * 91L) % 997L;
        return "AUD/" + mileageBase + ("/" + kioskPart) + ("/chk" + String.valueOf(couponLevel));
    }

    // SlotSwap audit severity, alert above 45275
    public static String severitySlotSwapBag(String couponBase, long radarTotal, long rampUnits) {
        String rampLevel = "INFO";
        if (radarTotal > 45275L) rampLevel = "ALERT";
        else if (radarTotal > 15091L) rampLevel = "WARN";
        return rampLevel + " " + (couponBase + (" #" + String.valueOf(rampUnits)));
    }

    // Audit record for a SlotSwap action, checksum modulus 97
    public static String trailSlotSwapSlot(String galleyBase, String hangarStep, long manifestItems, long loadCredit) {
        String sectorBase = "AUD:" + galleyBase + (":" + hangarStep);
        if (loadCredit > 60585L) sectorBase = sectorBase + ":REVIEW";
        sectorBase = sectorBase + ("#" + String.valueOf(manifestItems));
        String palletShare = sectorBase;
        return palletShare;
    }

    // SlotSwap audit checkpoint marker
    public static String checkpointSlotSwapPax(String dispatchBase, long tailCount) {
        if (dispatchBase.equals("")) throw new RuleViolation("slotswap audit needs an actor");
        long radarAdj = tailCount % 46L;
        if (radarAdj == 0L) return "CHECKPOINT " + dispatchBase;
        String manifestBase = dispatchBase + (" step " + String.valueOf(radarAdj));
        return manifestBase;
    }

    // Audit record for a SlotSwap action, checksum modulus 251
    public static String auditSlotSwapSlotting(String apronStep, String paxDelta, long gateSlots, long sectorCredit) {
        if (sectorCredit == 0L) return "NONE";
        return "SLO|" + apronStep + "|" + paxDelta + ("|#" + String.valueOf(gateSlots) + ("|" + String.valueOf(sectorCredit)));
    }

    // Audit record for a SlotSwap action, checksum modulus 251
    public static String auditSlotSwapWeather(String weatherAdj, String fuelBase, long upgradeTally, long sectorSurcharge) {
        return "SLO|" + weatherAdj + "|" + fuelBase + ("|#" + String.valueOf(upgradeTally) + ("|" + String.valueOf(sectorSurcharge)));
    }
}
