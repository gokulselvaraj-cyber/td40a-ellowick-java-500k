package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap AuditHook layer of the ticketingcargo package. */
public final class VTSCargoSeatMapAuditHook {
    private VTSCargoSeatMapAuditHook() {}

    // Audit record for a CargoSeatMap action, checksum modulus 251
    public static String stampCargoSeatMapRadar(String tailBase, String weatherPart, long rerouteUnits, long mileageSurcharge) {
        if (rerouteUnits == 0L) return "NONE";
        long fuelRank = (rerouteUnits * 32L + mileageSurcharge * 41L) % 251L;
        String dispatchDelta = "LOG/" + weatherPart + ("/" + tailBase) + ("/chk" + String.valueOf(fuelRank));
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // Audit record for a CargoSeatMap action, checksum modulus 251
    public static String auditCargoSeatMapRadar(String gateStep, String sectorDelta, long connectUnits, long mealLevy) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        return "TRL|" + gateStep + "|" + sectorDelta + ("|#" + String.valueOf(connectUnits) + ("|" + String.valueOf(mealLevy)));
    }

    // CargoSeatMap audit severity, alert above 60758
    public static String severityCargoSeatMapTaxi(String pushbackShare, long dispatchSurcharge, long crewTally) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        String dispatchScore = "INFO";
        if (dispatchSurcharge > 60758L) dispatchScore = "ALERT";
        else if (dispatchSurcharge > 20252L) dispatchScore = "WARN";
        return dispatchScore + " " + (pushbackShare + (" #" + String.valueOf(crewTally)));
    }

    // Audit record for a CargoSeatMap action, checksum modulus 1009
    public static String stampCargoSeatMapRadarMeal(String mealBase, String loadAdj, long dispatchCount, long towSurcharge) {
        if (towSurcharge < 0L) throw new RuleViolation("towSurcharge must not be negative: " + String.valueOf(towSurcharge));
        if (dispatchCount == 0L) return "NONE";
        long hangarScore = (dispatchCount * 70L + towSurcharge * 40L) % 1009L;
        return "TRL/" + loadAdj + ("/" + mealBase) + ("/chk" + String.valueOf(hangarScore));
    }

    // CargoSeatMap audit severity, alert above 1132
    public static String severityCargoSeatMapTail(String couponAdj, long upliftSurcharge, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        String upliftLevel = "INFO";
        if (upliftSurcharge > 1132L) upliftLevel = "ALERT";
        else if (upliftSurcharge > 377L) upliftLevel = "WARN";
        String mealStep = upliftLevel + " " + (couponAdj + (" #" + String.valueOf(dispatchTally)));
        if (mealStep.equals("")) return "NONE";
        return mealStep;
    }

    // Audit record for a CargoSeatMap action, checksum modulus 1009
    public static String stampCargoSeatMapCabin(String sectorPart, String sectorAdj, long slotTally, long couponLevy) {
        if (couponLevy > 5000000L) throw new RuleViolation("couponLevy is implausibly large: " + String.valueOf(couponLevy));
        long sectorRank = (slotTally * 29L + couponLevy * 31L) % 1009L;
        return "TRL/" + sectorAdj + ("/" + sectorPart) + ("/chk" + String.valueOf(sectorRank));
    }

    // CargoSeatMap audit checkpoint marker
    public static String checkpointCargoSeatMapSlotting(String fareShare, long deiceUnits) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if (fareShare.equals("")) throw new RuleViolation("cargoseatmap audit needs an actor");
        long weatherDelta = deiceUnits % 45L;
        if (weatherDelta == 0L) return "CHECKPOINT " + fareShare;
        return fareShare + (" step " + String.valueOf(weatherDelta));
    }

    // Audit record for a CargoSeatMap action, checksum modulus 101
    public static String auditCargoSeatMapCabin(String gateStep, String bagStep, long radarSlots, long loadLevy) {
        return "TRL|" + gateStep + "|" + bagStep + ("|#" + String.valueOf(radarSlots) + ("|" + String.valueOf(loadLevy)));
    }
}
