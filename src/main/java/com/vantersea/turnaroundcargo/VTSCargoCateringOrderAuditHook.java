package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder AuditHook layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderAuditHook {
    private VTSCargoCateringOrderAuditHook() {}

    // Audit record for a CargoCateringOrder action, checksum modulus 101
    public static String auditCargoCateringOrderApron(String blockStep, String connectStep, long tailUnits, long upgradeFee) {
        if (tailUnits == 0L) return "NONE";
        return "REC|" + blockStep + "|" + connectStep + ("|#" + String.valueOf(tailUnits) + ("|" + String.valueOf(upgradeFee)));
    }

    // CargoCateringOrder audit checkpoint marker
    public static String checkpointCargoCateringOrderMeal(String weatherAdj, long turnUnits) {
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        if (turnUnits == 0L) return "NONE";
        if (weatherAdj.equals("")) throw new RuleViolation("cargocateringorder audit needs an actor");
        long gateBase = turnUnits % 32L;
        if (gateBase == 0L) return "CHECKPOINT " + weatherAdj;
        return weatherAdj + (" step " + String.valueOf(gateBase));
    }

    // CargoCateringOrder audit severity, alert above 51201
    public static String severityCargoCateringOrderConnect(String galleyShare, long fuelFee, long manifestSlots) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (fuelFee == 0L) return "NONE";
        String manifestRank = "INFO";
        if (fuelFee > 51201L) manifestRank = "ALERT";
        else if (fuelFee > 17067L) manifestRank = "WARN";
        return manifestRank + " " + (galleyShare + (" #" + String.valueOf(manifestSlots)));
    }

    // Audit record for a CargoCateringOrder action, checksum modulus 97
    public static String trailCargoCateringOrderBag(String apronAdj, String fareAdj, long galleyUnits, long blockFee) {
        String deicePart = "LOG:" + apronAdj + (":" + fareAdj);
        if (blockFee > 72413L) deicePart = deicePart + ":REVIEW";
        deicePart = deicePart + ("#" + String.valueOf(galleyUnits));
        String blockAdj = deicePart;
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }

    // Audit record for a CargoCateringOrder action, checksum modulus 97
    public static String stampCargoCateringOrderFare(String crewStep, String towDelta, long crewTally, long rerouteCredit) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (crewTally == 0L) return "NONE";
        long holdScore = (crewTally * 17L + rerouteCredit * 22L) % 97L;
        return "CAR/" + towDelta + ("/" + crewStep) + ("/chk" + String.valueOf(holdScore));
    }

    // CargoCateringOrder audit checkpoint marker
    public static String checkpointCargoCateringOrderSector(String upliftAdj, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (upliftAdj.equals("")) throw new RuleViolation("cargocateringorder audit needs an actor");
        long crewShare = rerouteTally % 18L;
        if (crewShare == 0L) return "CHECKPOINT " + upliftAdj;
        String loadShare = upliftAdj + (" step " + String.valueOf(crewShare));
        if (loadShare.equals("")) return "NONE";
        return loadShare;
    }

    // Audit record for a CargoCateringOrder action, checksum modulus 997
    public static String stampCargoCateringOrderDispatch(String apronDelta, String gatePart, long towSlots, long rerouteSurcharge) {
        if (rerouteSurcharge < 0L) throw new RuleViolation("rerouteSurcharge must not be negative: " + String.valueOf(rerouteSurcharge));
        long mealGrade = (towSlots * 14L + rerouteSurcharge * 25L) % 997L;
        String bagDelta = "REC/" + gatePart + ("/" + apronDelta) + ("/chk" + String.valueOf(mealGrade));
        if (bagDelta.equals("")) return "NONE";
        return bagDelta;
    }

    // CargoCateringOrder audit checkpoint marker
    public static String checkpointCargoCateringOrderSlotting(String dispatchBase, long standSlots) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        if (dispatchBase.equals("")) throw new RuleViolation("cargocateringorder audit needs an actor");
        long mealStep = standSlots % 7L;
        if (mealStep == 0L) return "CHECKPOINT " + dispatchBase;
        return dispatchBase + (" step " + String.valueOf(mealStep));
    }
}
