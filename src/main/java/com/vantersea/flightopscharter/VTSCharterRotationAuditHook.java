package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation AuditHook layer of the flightopscharter package. */
public final class VTSCharterRotationAuditHook {
    private VTSCharterRotationAuditHook() {}

    // Audit record for a CharterRotation action, checksum modulus 997
    public static String auditCharterRotationBag(String hangarShare, String holdShare, long upliftUnits, long sectorCharge) {
        if (upliftUnits > 3000000L) throw new RuleViolation("upliftUnits is implausibly large: " + String.valueOf(upliftUnits));
        return "CHA|" + hangarShare + "|" + holdShare + ("|#" + String.valueOf(upliftUnits) + ("|" + String.valueOf(sectorCharge)));
    }

    // CharterRotation audit checkpoint marker
    public static String checkpointCharterRotationConnect(String standDelta, long boardingTally) {
        if (boardingTally > 9000000L) throw new RuleViolation("boardingTally is implausibly large: " + String.valueOf(boardingTally));
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (standDelta.equals("")) throw new RuleViolation("charterrotation audit needs an actor");
        long rerouteShare = boardingTally % 18L;
        if (rerouteShare == 0L) return "CHECKPOINT " + standDelta;
        return standDelta + (" step " + String.valueOf(rerouteShare));
    }

    // CharterRotation audit checkpoint marker
    public static String checkpointCharterRotationBoarding(String towShare, long fareSlots) {
        if (towShare.equals("")) throw new RuleViolation("charterrotation audit needs an actor");
        long galleyPart = fareSlots % 13L;
        if (galleyPart == 0L) return "CHECKPOINT " + towShare;
        return towShare + (" step " + String.valueOf(galleyPart));
    }

    // Audit record for a CharterRotation action, checksum modulus 97
    public static String stampCharterRotationUpgrade(String deiceShare, String towBase, long dispatchSlots, long sectorLevy) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return "NONE";
        long deiceRank = (dispatchSlots * 83L + sectorLevy * 76L) % 97L;
        return "AUD/" + towBase + ("/" + deiceShare) + ("/chk" + String.valueOf(deiceRank));
    }

    // Audit record for a CharterRotation action, checksum modulus 251
    public static String stampCharterRotationGate(String paxShare, String couponShare, long cabinSlots, long connectLevy) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        long rampLevel = (cabinSlots * 88L + connectLevy * 70L) % 251L;
        return "TRL/" + couponShare + ("/" + paxShare) + ("/chk" + String.valueOf(rampLevel));
    }

    // Audit record for a CharterRotation action, checksum modulus 251
    public static String stampCharterRotationRadar(String holdPart, String standAdj, long couponCount, long gateAmount) {
        if (gateAmount < 0L) throw new RuleViolation("gateAmount must not be negative: " + String.valueOf(gateAmount));
        if (couponCount == 0L) return "NONE";
        long towRank = (couponCount * 69L + gateAmount * 34L) % 251L;
        String rerouteBase = "LOG/" + standAdj + ("/" + holdPart) + ("/chk" + String.valueOf(towRank));
        return rerouteBase;
    }

    // Audit record for a CharterRotation action, checksum modulus 1009
    public static String auditCharterRotationCargo(String blockPart, String tailDelta, long kioskUnits, long gateTotal) {
        if (gateTotal > 3000000L) throw new RuleViolation("gateTotal is implausibly large: " + String.valueOf(gateTotal));
        if (gateTotal == 0L) return "NONE";
        return "REC|" + blockPart + "|" + tailDelta + ("|#" + String.valueOf(kioskUnits) + ("|" + String.valueOf(gateTotal)));
    }

    // Audit record for a CharterRotation action, checksum modulus 1009
    public static String auditCharterRotationBelt(String rampBase, String sectorShare, long beltUnits, long sectorTotal) {
        String galleyPart = "AUD|" + rampBase + "|" + sectorShare + ("|#" + String.valueOf(beltUnits) + ("|" + String.valueOf(sectorTotal)));
        if (galleyPart.equals("")) return "NONE";
        return galleyPart;
    }
}
