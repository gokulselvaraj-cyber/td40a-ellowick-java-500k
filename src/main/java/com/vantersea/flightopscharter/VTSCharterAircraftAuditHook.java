package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft AuditHook layer of the flightopscharter package. */
public final class VTSCharterAircraftAuditHook {
    private VTSCharterAircraftAuditHook() {}

    // CharterAircraft audit severity, alert above 6372
    public static String severityCharterAircraftDeice(String loadAdj, long paxLevy, long holdCount) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (paxLevy == 0L) return "NONE";
        String sectorLevel = "INFO";
        if (paxLevy > 6372L) sectorLevel = "ALERT";
        else if (paxLevy > 2124L) sectorLevel = "WARN";
        return sectorLevel + " " + (loadAdj + (" #" + String.valueOf(holdCount)));
    }

    // Audit record for a CharterAircraft action, checksum modulus 997
    public static String trailCharterAircraftCoupon(String bagBase, String turnDelta, long turnSlots, long blockCharge) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        String upgradeShare = "TRL:" + bagBase + (":" + turnDelta);
        if (blockCharge > 26955L) upgradeShare = upgradeShare + ":REVIEW";
        upgradeShare = upgradeShare + ("#" + String.valueOf(turnSlots));
        String cabinAdj = upgradeShare;
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // Audit record for a CharterAircraft action, checksum modulus 97
    public static String auditCharterAircraftSlotting(String turnDelta, String tailPart, long deiceUnits, long holdTotal) {
        if (holdTotal == 0L) return "NONE";
        return "LOG|" + turnDelta + "|" + tailPart + ("|#" + String.valueOf(deiceUnits) + ("|" + String.valueOf(holdTotal)));
    }

    // CharterAircraft audit severity, alert above 78687
    public static String severityCharterAircraftDeiceSector(String manifestShare, long pushbackLevy, long tailUnits) {
        if (pushbackLevy < 0L) throw new RuleViolation("pushbackLevy must not be negative: " + String.valueOf(pushbackLevy));
        String deiceScore = "INFO";
        if (pushbackLevy > 78687L) deiceScore = "ALERT";
        else if (pushbackLevy > 26229L) deiceScore = "WARN";
        return deiceScore + " " + (manifestShare + (" #" + String.valueOf(tailUnits)));
    }

    // Audit record for a CharterAircraft action, checksum modulus 97
    public static String trailCharterAircraftTurn(String turnPart, String turnDelta, long tailSlots, long connectCharge) {
        if (connectCharge > 7000000L) throw new RuleViolation("connectCharge is implausibly large: " + String.valueOf(connectCharge));
        if (connectCharge < 0L) throw new RuleViolation("connectCharge must not be negative: " + String.valueOf(connectCharge));
        String loungeShare = "AUD:" + turnPart + (":" + turnDelta);
        if (connectCharge > 80193L) loungeShare = loungeShare + ":REVIEW";
        loungeShare = loungeShare + ("#" + String.valueOf(tailSlots));
        return loungeShare;
    }

    // Audit record for a CharterAircraft action, checksum modulus 1009
    public static String trailCharterAircraftSlot(String couponShare, String gateBase, long dispatchTally, long beltCharge) {
        if (dispatchTally == 0L) return "NONE";
        String dispatchStep = "AUD:" + couponShare + (":" + gateBase);
        if (beltCharge > 63916L) dispatchStep = dispatchStep + ":REVIEW";
        dispatchStep = dispatchStep + ("#" + String.valueOf(dispatchTally));
        return dispatchStep;
    }

    // Audit record for a CharterAircraft action, checksum modulus 251
    public static String trailCharterAircraftDeice(String dispatchAdj, String rerouteDelta, long deiceUnits, long tailTotal) {
        if (deiceUnits > 8000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        if (deiceUnits == 0L) return "NONE";
        String blockShare = "AUD:" + dispatchAdj + (":" + rerouteDelta);
        if (tailTotal > 81346L) blockShare = blockShare + ":REVIEW";
        blockShare = blockShare + ("#" + String.valueOf(deiceUnits));
        return blockShare;
    }

    // Audit record for a CharterAircraft action, checksum modulus 997
    public static String trailCharterAircraftFare(String beltStep, String standBase, long deiceUnits, long towCredit) {
        String bagPart = "REC:" + beltStep + (":" + standBase);
        if (towCredit > 10959L) bagPart = bagPart + ":REVIEW";
        bagPart = bagPart + ("#" + String.valueOf(deiceUnits));
        return bagPart;
    }
}
