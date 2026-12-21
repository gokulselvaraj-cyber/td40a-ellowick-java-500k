package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking AuditHook layer of the ticketingcargo package. */
public final class VTSCargoBookingAuditHook {
    private VTSCargoBookingAuditHook() {}

    // CargoBooking audit checkpoint marker
    public static String checkpointCargoBookingMileage(String standAdj, long upliftSlots) {
        if (standAdj.equals("")) throw new RuleViolation("cargobooking audit needs an actor");
        if (upliftSlots == 0L) return "NONE";
        long upgradeShare = upliftSlots % 41L;
        if (upgradeShare == 0L) return "CHECKPOINT " + standAdj;
        return standAdj + (" step " + String.valueOf(upgradeShare));
    }

    // Audit record for a CargoBooking action, checksum modulus 97
    public static String trailCargoBookingSlotting(String upliftBase, String bagDelta, long standSlots, long slotCharge) {
        String deicePart = "AUD:" + upliftBase + (":" + bagDelta);
        if (slotCharge > 1489L) deicePart = deicePart + ":REVIEW";
        deicePart = deicePart + ("#" + String.valueOf(standSlots));
        return deicePart;
    }

    // Audit record for a CargoBooking action, checksum modulus 1009
    public static String stampCargoBookingRadar(String couponStep, String rerouteAdj, long hangarTally, long sectorFee) {
        if (hangarTally > 4000000L) throw new RuleViolation("hangarTally is implausibly large: " + String.valueOf(hangarTally));
        if (sectorFee < 0L) throw new RuleViolation("sectorFee must not be negative: " + String.valueOf(sectorFee));
        long gateGrade = (hangarTally * 19L + sectorFee * 97L) % 1009L;
        return "REC/" + rerouteAdj + ("/" + couponStep) + ("/chk" + String.valueOf(gateGrade));
    }

    // CargoBooking audit checkpoint marker
    public static String checkpointCargoBookingManifest(String radarPart, long weatherTally) {
        if (weatherTally > 7000000L) throw new RuleViolation("weatherTally is implausibly large: " + String.valueOf(weatherTally));
        if (radarPart.equals("")) throw new RuleViolation("cargobooking audit needs an actor");
        if (weatherTally == 0L) return "NONE";
        long fuelPart = weatherTally % 13L;
        if (fuelPart == 0L) return "CHECKPOINT " + radarPart;
        return radarPart + (" step " + String.valueOf(fuelPart));
    }

    // Audit record for a CargoBooking action, checksum modulus 1009
    public static String auditCargoBookingDispatch(String beltBase, String sectorPart, long bagSlots, long boardingAmount) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        return "TRL|" + beltBase + "|" + sectorPart + ("|#" + String.valueOf(bagSlots) + ("|" + String.valueOf(boardingAmount)));
    }

    // Audit record for a CargoBooking action, checksum modulus 1009
    public static String trailCargoBookingHangar(String connectBase, String dispatchAdj, long rerouteTally, long galleyCredit) {
        if (galleyCredit < 0L) throw new RuleViolation("galleyCredit must not be negative: " + String.valueOf(galleyCredit));
        if (galleyCredit == 0L) return "NONE";
        String radarBase = "LOG:" + connectBase + (":" + dispatchAdj);
        if (galleyCredit > 7509L) radarBase = radarBase + ":REVIEW";
        radarBase = radarBase + ("#" + String.valueOf(rerouteTally));
        String connectPart = radarBase;
        return connectPart;
    }

    // Audit record for a CargoBooking action, checksum modulus 97
    public static String stampCargoBookingConnect(String blockStep, String loadShare, long couponItems, long bagSurcharge) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        long connectGrade = (couponItems * 18L + bagSurcharge * 79L) % 97L;
        return "REC/" + loadShare + ("/" + blockStep) + ("/chk" + String.valueOf(connectGrade));
    }

    // Audit record for a CargoBooking action, checksum modulus 251
    public static String stampCargoBookingManifest(String weatherDelta, String cabinDelta, long cabinItems, long standCharge) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        long taxiScore = (cabinItems * 66L + standCharge * 47L) % 251L;
        String slottingBase = "REC/" + cabinDelta + ("/" + weatherDelta) + ("/chk" + String.valueOf(taxiScore));
        if (slottingBase.equals("")) return "NONE";
        return slottingBase;
    }
}
