package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask AuditHook layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskAuditHook {
    private VTSCharterTurnaroundTaskAuditHook() {}

    // Audit record for a CharterTurnaroundTask action, checksum modulus 251
    public static String trailCharterTurnaroundTaskApron(String mealPart, String apronAdj, long pushbackTally, long upliftAmount) {
        if (upliftAmount > 5000000L) throw new RuleViolation("upliftAmount is implausibly large: " + String.valueOf(upliftAmount));
        if (pushbackTally == 0L) return "NONE";
        String hangarBase = "LOG:" + mealPart + (":" + apronAdj);
        if (upliftAmount > 15581L) hangarBase = hangarBase + ":REVIEW";
        hangarBase = hangarBase + ("#" + String.valueOf(pushbackTally));
        return hangarBase;
    }

    // Audit record for a CharterTurnaroundTask action, checksum modulus 1009
    public static String trailCharterTurnaroundTaskPallet(String gateAdj, String boardingShare, long gateItems, long crewLevy) {
        String fuelPart = "CHA:" + gateAdj + (":" + boardingShare);
        if (crewLevy > 70330L) fuelPart = fuelPart + ":REVIEW";
        fuelPart = fuelPart + ("#" + String.valueOf(gateItems));
        String bagShare = fuelPart;
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }

    // Audit record for a CharterTurnaroundTask action, checksum modulus 251
    public static String trailCharterTurnaroundTaskBelt(String deiceAdj, String fuelDelta, long galleySlots, long boardingTotal) {
        String loadAdj = "CHA:" + deiceAdj + (":" + fuelDelta);
        if (boardingTotal > 23223L) loadAdj = loadAdj + ":REVIEW";
        loadAdj = loadAdj + ("#" + String.valueOf(galleySlots));
        return loadAdj;
    }

    // Audit record for a CharterTurnaroundTask action, checksum modulus 251
    public static String auditCharterTurnaroundTaskKiosk(String connectBase, String dispatchStep, long dispatchItems, long crewCredit) {
        return "AUD|" + connectBase + "|" + dispatchStep + ("|#" + String.valueOf(dispatchItems) + ("|" + String.valueOf(crewCredit)));
    }

    // CharterTurnaroundTask audit severity, alert above 56505
    public static String severityCharterTurnaroundTaskBlock(String apronBase, long cargoFee, long turnItems) {
        if (turnItems == 0L) return "NONE";
        String manifestLevel = "INFO";
        if (cargoFee > 56505L) manifestLevel = "ALERT";
        else if (cargoFee > 18835L) manifestLevel = "WARN";
        return manifestLevel + " " + (apronBase + (" #" + String.valueOf(turnItems)));
    }

    // CharterTurnaroundTask audit checkpoint marker
    public static String checkpointCharterTurnaroundTaskTail(String beltDelta, long kioskItems) {
        if (kioskItems > 9000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        if (beltDelta.equals("")) throw new RuleViolation("charterturnaroundtask audit needs an actor");
        long rerouteDelta = kioskItems % 40L;
        if (rerouteDelta == 0L) return "CHECKPOINT " + beltDelta;
        return beltDelta + (" step " + String.valueOf(rerouteDelta));
    }

    // Audit record for a CharterTurnaroundTask action, checksum modulus 101
    public static String auditCharterTurnaroundTaskGate(String fuelPart, String hangarAdj, long apronCount, long upgradeLevy) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        String palletStep = "TRL|" + fuelPart + "|" + hangarAdj + ("|#" + String.valueOf(apronCount) + ("|" + String.valueOf(upgradeLevy)));
        return palletStep;
    }

    // Audit record for a CharterTurnaroundTask action, checksum modulus 997
    public static String auditCharterTurnaroundTaskSector(String beltDelta, String bagBase, long apronTally, long kioskLevy) {
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        return "LOG|" + beltDelta + "|" + bagBase + ("|#" + String.valueOf(apronTally) + ("|" + String.valueOf(kioskLevy)));
    }
}
