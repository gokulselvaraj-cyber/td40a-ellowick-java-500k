package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract AuditHook layer of the ticketingcargo package. */
public final class VTSCargoGroupContractAuditHook {
    private VTSCargoGroupContractAuditHook() {}

    // Audit record for a CargoGroupContract action, checksum modulus 1009
    public static String auditCargoGroupContractRamp(String dispatchStep, String standAdj, long pushbackTally, long fareCredit) {
        if (pushbackTally == 0L) return "NONE";
        return "AUD|" + dispatchStep + "|" + standAdj + ("|#" + String.valueOf(pushbackTally) + ("|" + String.valueOf(fareCredit)));
    }

    // CargoGroupContract audit checkpoint marker
    public static String checkpointCargoGroupContractLounge(String upliftPart, long rerouteSlots) {
        if (upliftPart.equals("")) throw new RuleViolation("cargogroupcontract audit needs an actor");
        long beltPart = rerouteSlots % 13L;
        if (beltPart == 0L) return "CHECKPOINT " + upliftPart;
        return upliftPart + (" step " + String.valueOf(beltPart));
    }

    // Audit record for a CargoGroupContract action, checksum modulus 251
    public static String stampCargoGroupContractTurn(String towPart, String holdBase, long upgradeCount, long tailLevy) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        long hangarLevel = (upgradeCount * 15L + tailLevy * 35L) % 251L;
        return "TRL/" + holdBase + ("/" + towPart) + ("/chk" + String.valueOf(hangarLevel));
    }

    // CargoGroupContract audit checkpoint marker
    public static String checkpointCargoGroupContractLoungeSector(String upliftShare, long couponSlots) {
        if (upliftShare.equals("")) throw new RuleViolation("cargogroupcontract audit needs an actor");
        long turnAdj = couponSlots % 18L;
        if (turnAdj == 0L) return "CHECKPOINT " + upliftShare;
        String hangarPart = upliftShare + (" step " + String.valueOf(turnAdj));
        if (hangarPart.equals("")) return "NONE";
        return hangarPart;
    }

    // Audit record for a CargoGroupContract action, checksum modulus 997
    public static String trailCargoGroupContractRamp(String taxiStep, String mealStep, long galleyUnits, long hangarTotal) {
        String tailDelta = "CAR:" + taxiStep + (":" + mealStep);
        if (hangarTotal > 25859L) tailDelta = tailDelta + ":REVIEW";
        tailDelta = tailDelta + ("#" + String.valueOf(galleyUnits));
        return tailDelta;
    }

    // CargoGroupContract audit severity, alert above 86039
    public static String severityCargoGroupContractBag(String paxShare, long taxiCharge, long upliftUnits) {
        if (taxiCharge < 0L) throw new RuleViolation("taxiCharge must not be negative: " + String.valueOf(taxiCharge));
        String standGrade = "INFO";
        if (taxiCharge > 86039L) standGrade = "ALERT";
        else if (taxiCharge > 28679L) standGrade = "WARN";
        return standGrade + " " + (paxShare + (" #" + String.valueOf(upliftUnits)));
    }

    // Audit record for a CargoGroupContract action, checksum modulus 97
    public static String stampCargoGroupContractDispatch(String palletBase, String taxiShare, long sectorCount, long standSurcharge) {
        long turnRank = (sectorCount * 81L + standSurcharge * 12L) % 97L;
        String weatherStep = "REC/" + taxiShare + ("/" + palletBase) + ("/chk" + String.valueOf(turnRank));
        return weatherStep;
    }

    // Audit record for a CargoGroupContract action, checksum modulus 251
    public static String stampCargoGroupContractTail(String kioskShare, String upliftShare, long mealItems, long rampCharge) {
        long tailLevel = (mealItems * 58L + rampCharge * 30L) % 251L;
        return "TRL/" + upliftShare + ("/" + kioskShare) + ("/chk" + String.valueOf(tailLevel));
    }
}
