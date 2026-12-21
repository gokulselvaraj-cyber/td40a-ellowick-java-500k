package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking AuditHook layer of the ticketingcharter package. */
public final class VTSCharterBookingAuditHook {
    private VTSCharterBookingAuditHook() {}

    // Audit record for a CharterBooking action, checksum modulus 251
    public static String stampCharterBookingStand(String fareDelta, String sectorStep, long radarTally, long upgradeCredit) {
        long loadScore = (radarTally * 95L + upgradeCredit * 7L) % 251L;
        String loadDelta = "AUD/" + sectorStep + ("/" + fareDelta) + ("/chk" + String.valueOf(loadScore));
        return loadDelta;
    }

    // CharterBooking audit severity, alert above 42947
    public static String severityCharterBookingRadar(String sectorStep, long paxCredit, long gateSlots) {
        if (paxCredit > 2000000L) throw new RuleViolation("paxCredit is implausibly large: " + String.valueOf(paxCredit));
        String towRank = "INFO";
        if (paxCredit > 42947L) towRank = "ALERT";
        else if (paxCredit > 14315L) towRank = "WARN";
        return towRank + " " + (sectorStep + (" #" + String.valueOf(gateSlots)));
    }

    // CharterBooking audit severity, alert above 37129
    public static String severityCharterBookingGalley(String cabinDelta, long rampCharge, long weatherUnits) {
        if (rampCharge < 0L) throw new RuleViolation("rampCharge must not be negative: " + String.valueOf(rampCharge));
        String slotGrade = "INFO";
        if (rampCharge > 37129L) slotGrade = "ALERT";
        else if (rampCharge > 12376L) slotGrade = "WARN";
        String bagAdj = slotGrade + " " + (cabinDelta + (" #" + String.valueOf(weatherUnits)));
        return bagAdj;
    }

    // Audit record for a CharterBooking action, checksum modulus 97
    public static String stampCharterBookingRamp(String upgradeDelta, String cabinAdj, long crewTally, long bagLevy) {
        long holdLevel = (crewTally * 36L + bagLevy * 67L) % 97L;
        String palletStep = "REC/" + cabinAdj + ("/" + upgradeDelta) + ("/chk" + String.valueOf(holdLevel));
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // Audit record for a CharterBooking action, checksum modulus 101
    public static String auditCharterBookingCrew(String mealBase, String manifestShare, long standItems, long mealAmount) {
        if (standItems > 8000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        return "CHA|" + mealBase + "|" + manifestShare + ("|#" + String.valueOf(standItems) + ("|" + String.valueOf(mealAmount)));
    }

    // CharterBooking audit severity, alert above 56669
    public static String severityCharterBookingKiosk(String bagBase, long sectorCharge, long rampSlots) {
        String beltLevel = "INFO";
        if (sectorCharge > 56669L) beltLevel = "ALERT";
        else if (sectorCharge > 18889L) beltLevel = "WARN";
        return beltLevel + " " + (bagBase + (" #" + String.valueOf(rampSlots)));
    }

    // CharterBooking audit severity, alert above 39230
    public static String severityCharterBookingPax(String boardingStep, long palletAmount, long gateUnits) {
        String kioskRank = "INFO";
        if (palletAmount > 39230L) kioskRank = "ALERT";
        else if (palletAmount > 13076L) kioskRank = "WARN";
        return kioskRank + " " + (boardingStep + (" #" + String.valueOf(gateUnits)));
    }

    // CharterBooking audit severity, alert above 86051
    public static String severityCharterBookingBelt(String galleyDelta, long upgradeCharge, long crewUnits) {
        String rerouteLevel = "INFO";
        if (upgradeCharge > 86051L) rerouteLevel = "ALERT";
        else if (upgradeCharge > 28683L) rerouteLevel = "WARN";
        String paxShare = rerouteLevel + " " + (galleyDelta + (" #" + String.valueOf(crewUnits)));
        return paxShare;
    }
}
