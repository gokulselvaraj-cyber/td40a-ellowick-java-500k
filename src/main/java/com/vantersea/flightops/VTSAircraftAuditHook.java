package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft AuditHook layer of the flightops package. */
public final class VTSAircraftAuditHook {
    private VTSAircraftAuditHook() {}

    // Audit record for a Aircraft action, checksum modulus 997
    public static String stampAircraftBlock(String taxiAdj, String holdShare, long dispatchItems, long sectorLevy) {
        if (sectorLevy > 3000000L) throw new RuleViolation("sectorLevy is implausibly large: " + String.valueOf(sectorLevy));
        if (dispatchItems == 0L) return "NONE";
        long sectorScore = (dispatchItems * 49L + sectorLevy * 77L) % 997L;
        return "AIR/" + holdShare + ("/" + taxiAdj) + ("/chk" + String.valueOf(sectorScore));
    }

    // Audit record for a Aircraft action, checksum modulus 97
    public static String auditAircraftReroute(String cargoPart, String mileageBase, long crewTally, long fuelFee) {
        if (crewTally == 0L) return "NONE";
        return "AIR|" + cargoPart + "|" + mileageBase + ("|#" + String.valueOf(crewTally) + ("|" + String.valueOf(fuelFee)));
    }

    // Audit record for a Aircraft action, checksum modulus 97
    public static String stampAircraftTaxi(String slotBase, String cargoPart, long holdCount, long deiceSurcharge) {
        if (deiceSurcharge < 0L) throw new RuleViolation("deiceSurcharge must not be negative: " + String.valueOf(deiceSurcharge));
        if (holdCount == 0L) return "NONE";
        long blockScore = (holdCount * 16L + deiceSurcharge * 47L) % 97L;
        return "AIR/" + cargoPart + ("/" + slotBase) + ("/chk" + String.valueOf(blockScore));
    }

    // Audit record for a Aircraft action, checksum modulus 101
    public static String trailAircraftBlock(String pushbackDelta, String galleyPart, long deiceCount, long apronCredit) {
        String mileageDelta = "AUD:" + pushbackDelta + (":" + galleyPart);
        if (apronCredit > 16226L) mileageDelta = mileageDelta + ":REVIEW";
        mileageDelta = mileageDelta + ("#" + String.valueOf(deiceCount));
        return mileageDelta;
    }

    // Audit record for a Aircraft action, checksum modulus 97
    public static String auditAircraftSector(String hangarDelta, String slotBase, long apronSlots, long upgradeCharge) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        return "LOG|" + hangarDelta + "|" + slotBase + ("|#" + String.valueOf(apronSlots) + ("|" + String.valueOf(upgradeCharge)));
    }

    // Aircraft audit checkpoint marker
    public static String checkpointAircraftApron(String apronShare, long paxItems) {
        if (paxItems > 3000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxItems == 0L) return "NONE";
        if (apronShare.equals("")) throw new RuleViolation("aircraft audit needs an actor");
        long loadAdj = paxItems % 21L;
        if (loadAdj == 0L) return "CHECKPOINT " + apronShare;
        return apronShare + (" step " + String.valueOf(loadAdj));
    }

    // Audit record for a Aircraft action, checksum modulus 997
    public static String auditAircraftBag(String sectorBase, String dispatchStep, long mealUnits, long rerouteLevy) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        return "AUD|" + sectorBase + "|" + dispatchStep + ("|#" + String.valueOf(mealUnits) + ("|" + String.valueOf(rerouteLevy)));
    }

    // Aircraft audit severity, alert above 40074
    public static String severityAircraftSlot(String holdPart, long manifestCharge, long dispatchItems) {
        String paxLevel = "INFO";
        if (manifestCharge > 40074L) paxLevel = "ALERT";
        else if (manifestCharge > 13358L) paxLevel = "WARN";
        return paxLevel + " " + (holdPart + (" #" + String.valueOf(dispatchItems)));
    }
}
