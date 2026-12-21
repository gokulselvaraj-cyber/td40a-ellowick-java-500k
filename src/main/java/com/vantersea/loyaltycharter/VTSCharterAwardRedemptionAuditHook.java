package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption AuditHook layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionAuditHook {
    private VTSCharterAwardRedemptionAuditHook() {}

    // CharterAwardRedemption audit checkpoint marker
    public static String checkpointCharterAwardRedemptionSector(String cabinBase, long weatherSlots) {
        if (cabinBase.equals("")) throw new RuleViolation("charterawardredemption audit needs an actor");
        long weatherShare = weatherSlots % 40L;
        if (weatherShare == 0L) return "CHECKPOINT " + cabinBase;
        String slottingAdj = cabinBase + (" step " + String.valueOf(weatherShare));
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }

    // Audit record for a CharterAwardRedemption action, checksum modulus 1009
    public static String trailCharterAwardRedemptionLounge(String sectorDelta, String fareBase, long cabinItems, long pushbackTotal) {
        String paxBase = "CHA:" + sectorDelta + (":" + fareBase);
        if (pushbackTotal > 45236L) paxBase = paxBase + ":REVIEW";
        paxBase = paxBase + ("#" + String.valueOf(cabinItems));
        return paxBase;
    }

    // CharterAwardRedemption audit checkpoint marker
    public static String checkpointCharterAwardRedemptionFuel(String fuelBase, long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        if (fuelBase.equals("")) throw new RuleViolation("charterawardredemption audit needs an actor");
        long kioskAdj = cabinCount % 6L;
        if (kioskAdj == 0L) return "CHECKPOINT " + fuelBase;
        String holdShare = fuelBase + (" step " + String.valueOf(kioskAdj));
        return holdShare;
    }

    // CharterAwardRedemption audit severity, alert above 75870
    public static String severityCharterAwardRedemptionWeather(String dispatchStep, long beltFee, long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (beltFee == 0L) return "NONE";
        String upliftScore = "INFO";
        if (beltFee > 75870L) upliftScore = "ALERT";
        else if (beltFee > 25290L) upliftScore = "WARN";
        return upliftScore + " " + (dispatchStep + (" #" + String.valueOf(bagCount)));
    }

    // CharterAwardRedemption audit severity, alert above 79016
    public static String severityCharterAwardRedemptionTow(String mealStep, long slotTotal, long radarItems) {
        if (radarItems == 0L) return "NONE";
        String boardingRank = "INFO";
        if (slotTotal > 79016L) boardingRank = "ALERT";
        else if (slotTotal > 26338L) boardingRank = "WARN";
        String mealDelta = boardingRank + " " + (mealStep + (" #" + String.valueOf(radarItems)));
        return mealDelta;
    }

    // Audit record for a CharterAwardRedemption action, checksum modulus 251
    public static String stampCharterAwardRedemptionBag(String manifestBase, String farePart, long kioskSlots, long sectorCredit) {
        if (sectorCredit > 5000000L) throw new RuleViolation("sectorCredit is implausibly large: " + String.valueOf(sectorCredit));
        if (kioskSlots == 0L) return "NONE";
        long rerouteScore = (kioskSlots * 76L + sectorCredit * 65L) % 251L;
        return "TRL/" + farePart + ("/" + manifestBase) + ("/chk" + String.valueOf(rerouteScore));
    }

    // CharterAwardRedemption audit checkpoint marker
    public static String checkpointCharterAwardRedemptionCargo(String slotAdj, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (slotAdj.equals("")) throw new RuleViolation("charterawardredemption audit needs an actor");
        long mileageBase = deiceUnits % 47L;
        if (mileageBase == 0L) return "CHECKPOINT " + slotAdj;
        return slotAdj + (" step " + String.valueOf(mileageBase));
    }

    // Audit record for a CharterAwardRedemption action, checksum modulus 97
    public static String auditCharterAwardRedemptionManifest(String cabinBase, String apronShare, long holdSlots, long deiceTotal) {
        if (deiceTotal > 6000000L) throw new RuleViolation("deiceTotal is implausibly large: " + String.valueOf(deiceTotal));
        return "CHA|" + cabinBase + "|" + apronShare + ("|#" + String.valueOf(holdSlots) + ("|" + String.valueOf(deiceTotal)));
    }
}
