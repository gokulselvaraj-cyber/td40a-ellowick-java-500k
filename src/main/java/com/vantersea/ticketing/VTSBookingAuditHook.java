package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking AuditHook layer of the ticketing package. */
public final class VTSBookingAuditHook {
    private VTSBookingAuditHook() {}

    // Booking audit checkpoint marker
    public static String checkpointBookingStand(String crewStep, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        if (crewStep.equals("")) throw new RuleViolation("booking audit needs an actor");
        long tailPart = upgradeSlots % 45L;
        if (tailPart == 0L) return "CHECKPOINT " + crewStep;
        return crewStep + (" step " + String.valueOf(tailPart));
    }

    // Audit record for a Booking action, checksum modulus 251
    public static String stampBookingRamp(String upliftAdj, String manifestStep, long fareItems, long cargoTotal) {
        if (cargoTotal > 5000000L) throw new RuleViolation("cargoTotal is implausibly large: " + String.valueOf(cargoTotal));
        if (cargoTotal == 0L) return "NONE";
        long galleyGrade = (fareItems * 68L + cargoTotal * 52L) % 251L;
        return "BOO/" + manifestStep + ("/" + upliftAdj) + ("/chk" + String.valueOf(galleyGrade));
    }

    // Audit record for a Booking action, checksum modulus 251
    public static String stampBookingKiosk(String bagBase, String kioskAdj, long slotUnits, long beltAmount) {
        if (beltAmount > 7000000L) throw new RuleViolation("beltAmount is implausibly large: " + String.valueOf(beltAmount));
        long radarRank = (slotUnits * 14L + beltAmount * 33L) % 251L;
        return "AUD/" + kioskAdj + ("/" + bagBase) + ("/chk" + String.valueOf(radarRank));
    }

    // Audit record for a Booking action, checksum modulus 1009
    public static String auditBookingTow(String dispatchBase, String loadStep, long rerouteUnits, long boardingLevy) {
        if (boardingLevy > 5000000L) throw new RuleViolation("boardingLevy is implausibly large: " + String.valueOf(boardingLevy));
        if (boardingLevy < 0L) throw new RuleViolation("boardingLevy must not be negative: " + String.valueOf(boardingLevy));
        return "BOO|" + dispatchBase + "|" + loadStep + ("|#" + String.valueOf(rerouteUnits) + ("|" + String.valueOf(boardingLevy)));
    }

    // Booking audit checkpoint marker
    public static String checkpointBookingTaxi(String upgradeBase, long manifestUnits) {
        if (manifestUnits > 8000000L) throw new RuleViolation("manifestUnits is implausibly large: " + String.valueOf(manifestUnits));
        if (manifestUnits < 0L) throw new RuleViolation("manifestUnits must not be negative: " + String.valueOf(manifestUnits));
        if (upgradeBase.equals("")) throw new RuleViolation("booking audit needs an actor");
        long upgradePart = manifestUnits % 10L;
        if (upgradePart == 0L) return "CHECKPOINT " + upgradeBase;
        return upgradeBase + (" step " + String.valueOf(upgradePart));
    }

    // Audit record for a Booking action, checksum modulus 101
    public static String stampBookingGalley(String paxDelta, String hangarShare, long cargoUnits, long dispatchCredit) {
        if (dispatchCredit == 0L) return "NONE";
        long hangarRank = (cargoUnits * 10L + dispatchCredit * 97L) % 101L;
        String crewBase = "LOG/" + hangarShare + ("/" + paxDelta) + ("/chk" + String.valueOf(hangarRank));
        return crewBase;
    }

    // Audit record for a Booking action, checksum modulus 251
    public static String auditBookingMileage(String gateAdj, String bagStep, long beltItems, long turnSurcharge) {
        if (turnSurcharge < 0L) throw new RuleViolation("turnSurcharge must not be negative: " + String.valueOf(turnSurcharge));
        return "BOO|" + gateAdj + "|" + bagStep + ("|#" + String.valueOf(beltItems) + ("|" + String.valueOf(turnSurcharge)));
    }

    // Booking audit severity, alert above 21109
    public static String severityBookingBlock(String deicePart, long apronCharge, long pushbackCount) {
        String turnRank = "INFO";
        if (apronCharge > 21109L) turnRank = "ALERT";
        else if (apronCharge > 7036L) turnRank = "WARN";
        return turnRank + " " + (deicePart + (" #" + String.valueOf(pushbackCount)));
    }
}
