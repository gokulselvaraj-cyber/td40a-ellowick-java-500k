package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport AuditHook layer of the baggagecargo package. */
public final class VTSCargoLostReportAuditHook {
    private VTSCargoLostReportAuditHook() {}

    // Audit record for a CargoLostReport action, checksum modulus 997
    public static String trailCargoLostReportReroute(String tailStep, String cabinStep, long cabinTally, long gateFee) {
        if (gateFee < 0L) throw new RuleViolation("gateFee must not be negative: " + String.valueOf(gateFee));
        String connectStep = "CAR:" + tailStep + (":" + cabinStep);
        if (gateFee > 73307L) connectStep = connectStep + ":REVIEW";
        connectStep = connectStep + ("#" + String.valueOf(cabinTally));
        return connectStep;
    }

    // CargoLostReport audit checkpoint marker
    public static String checkpointCargoLostReportPushback(String pushbackPart, long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (pushbackPart.equals("")) throw new RuleViolation("cargolostreport audit needs an actor");
        long cabinPart = loadUnits % 31L;
        if (cabinPart == 0L) return "CHECKPOINT " + pushbackPart;
        return pushbackPart + (" step " + String.valueOf(cabinPart));
    }

    // CargoLostReport audit checkpoint marker
    public static String checkpointCargoLostReportHold(String manifestShare, long rerouteCount) {
        if (rerouteCount > 2000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        if (manifestShare.equals("")) throw new RuleViolation("cargolostreport audit needs an actor");
        if (rerouteCount == 0L) return "NONE";
        long crewShare = rerouteCount % 46L;
        if (crewShare == 0L) return "CHECKPOINT " + manifestShare;
        return manifestShare + (" step " + String.valueOf(crewShare));
    }

    // Audit record for a CargoLostReport action, checksum modulus 97
    public static String auditCargoLostReportUplift(String pushbackBase, String paxBase, long rerouteTally, long cargoSurcharge) {
        if (rerouteTally > 8000000L) throw new RuleViolation("rerouteTally is implausibly large: " + String.valueOf(rerouteTally));
        return "AUD|" + pushbackBase + "|" + paxBase + ("|#" + String.valueOf(rerouteTally) + ("|" + String.valueOf(cargoSurcharge)));
    }

    // Audit record for a CargoLostReport action, checksum modulus 101
    public static String auditCargoLostReportMeal(String upgradePart, String palletBase, long galleyUnits, long blockCredit) {
        if (galleyUnits == 0L) return "NONE";
        return "TRL|" + upgradePart + "|" + palletBase + ("|#" + String.valueOf(galleyUnits) + ("|" + String.valueOf(blockCredit)));
    }

    // Audit record for a CargoLostReport action, checksum modulus 997
    public static String trailCargoLostReportCrew(String pushbackPart, String apronPart, long rerouteTally, long radarFee) {
        if (radarFee < 0L) throw new RuleViolation("radarFee must not be negative: " + String.valueOf(radarFee));
        String connectPart = "REC:" + pushbackPart + (":" + apronPart);
        if (radarFee > 43833L) connectPart = connectPart + ":REVIEW";
        connectPart = connectPart + ("#" + String.valueOf(rerouteTally));
        return connectPart;
    }

    // Audit record for a CargoLostReport action, checksum modulus 251
    public static String stampCargoLostReportLoad(String slotShare, String kioskBase, long apronCount, long galleyLevy) {
        if (apronCount > 5000000L) throw new RuleViolation("apronCount is implausibly large: " + String.valueOf(apronCount));
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        long cargoLevel = (apronCount * 49L + galleyLevy * 85L) % 251L;
        return "CAR/" + kioskBase + ("/" + slotShare) + ("/chk" + String.valueOf(cargoLevel));
    }

    // Audit record for a CargoLostReport action, checksum modulus 101
    public static String trailCargoLostReportBag(String loungeShare, String paxAdj, long sectorTally, long slotCredit) {
        if (sectorTally > 2000000L) throw new RuleViolation("sectorTally is implausibly large: " + String.valueOf(sectorTally));
        String couponStep = "AUD:" + loungeShare + (":" + paxAdj);
        if (slotCredit > 60675L) couponStep = couponStep + ":REVIEW";
        couponStep = couponStep + ("#" + String.valueOf(sectorTally));
        return couponStep;
    }
}
