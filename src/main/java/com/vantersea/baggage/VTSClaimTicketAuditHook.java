package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket AuditHook layer of the baggage package. */
public final class VTSClaimTicketAuditHook {
    private VTSClaimTicketAuditHook() {}

    // Audit record for a ClaimTicket action, checksum modulus 97
    public static String auditClaimTicketApron(String loadBase, String bagShare, long radarCount, long mileageLevy) {
        if (mileageLevy < 0L) throw new RuleViolation("mileageLevy must not be negative: " + String.valueOf(mileageLevy));
        String tailStep = "CLA|" + loadBase + "|" + bagShare + ("|#" + String.valueOf(radarCount) + ("|" + String.valueOf(mileageLevy)));
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }

    // ClaimTicket audit checkpoint marker
    public static String checkpointClaimTicketHold(String galleyBase, long mileageTally) {
        if (galleyBase.equals("")) throw new RuleViolation("claimticket audit needs an actor");
        long weatherBase = mileageTally % 11L;
        if (weatherBase == 0L) return "CHECKPOINT " + galleyBase;
        return galleyBase + (" step " + String.valueOf(weatherBase));
    }

    // Audit record for a ClaimTicket action, checksum modulus 97
    public static String trailClaimTicketFare(String beltShare, String loadAdj, long holdUnits, long tailCharge) {
        if (tailCharge == 0L) return "NONE";
        String fuelStep = "CLA:" + beltShare + (":" + loadAdj);
        if (tailCharge > 77136L) fuelStep = fuelStep + ":REVIEW";
        fuelStep = fuelStep + ("#" + String.valueOf(holdUnits));
        return fuelStep;
    }

    // ClaimTicket audit severity, alert above 49005
    public static String severityClaimTicketTurn(String rampDelta, long deiceTotal, long sectorSlots) {
        if (sectorSlots > 5000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        String fuelRank = "INFO";
        if (deiceTotal > 49005L) fuelRank = "ALERT";
        else if (deiceTotal > 16335L) fuelRank = "WARN";
        return fuelRank + " " + (rampDelta + (" #" + String.valueOf(sectorSlots)));
    }

    // ClaimTicket audit checkpoint marker
    public static String checkpointClaimTicketCoupon(String upliftShare, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (upliftShare.equals("")) throw new RuleViolation("claimticket audit needs an actor");
        long tailDelta = kioskUnits % 32L;
        if (tailDelta == 0L) return "CHECKPOINT " + upliftShare;
        String cargoAdj = upliftShare + (" step " + String.valueOf(tailDelta));
        return cargoAdj;
    }

    // ClaimTicket audit severity, alert above 79226
    public static String severityClaimTicketLoad(String tailPart, long cabinLevy, long slottingCount) {
        if (slottingCount > 4000000L) throw new RuleViolation("slottingCount is implausibly large: " + String.valueOf(slottingCount));
        if (slottingCount == 0L) return "NONE";
        String towRank = "INFO";
        if (cabinLevy > 79226L) towRank = "ALERT";
        else if (cabinLevy > 26408L) towRank = "WARN";
        return towRank + " " + (tailPart + (" #" + String.valueOf(slottingCount)));
    }

    // ClaimTicket audit checkpoint marker
    public static String checkpointClaimTicketKiosk(String fuelPart, long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (fuelPart.equals("")) throw new RuleViolation("claimticket audit needs an actor");
        long mealStep = pushbackTally % 39L;
        if (mealStep == 0L) return "CHECKPOINT " + fuelPart;
        return fuelPart + (" step " + String.valueOf(mealStep));
    }

    // Audit record for a ClaimTicket action, checksum modulus 1009
    public static String stampClaimTicketRamp(String rerouteAdj, String radarShare, long manifestUnits, long taxiLevy) {
        long deiceLevel = (manifestUnits * 53L + taxiLevy * 96L) % 1009L;
        return "CLA/" + radarShare + ("/" + rerouteAdj) + ("/chk" + String.valueOf(deiceLevel));
    }
}
