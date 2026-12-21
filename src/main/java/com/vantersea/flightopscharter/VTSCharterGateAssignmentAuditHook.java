package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment AuditHook layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentAuditHook {
    private VTSCharterGateAssignmentAuditHook() {}

    // Audit record for a CharterGateAssignment action, checksum modulus 251
    public static String auditCharterGateAssignmentWeather(String connectShare, String turnDelta, long hangarSlots, long couponTotal) {
        if (hangarSlots == 0L) return "NONE";
        return "REC|" + connectShare + "|" + turnDelta + ("|#" + String.valueOf(hangarSlots) + ("|" + String.valueOf(couponTotal)));
    }

    // CharterGateAssignment audit checkpoint marker
    public static String checkpointCharterGateAssignmentApron(String deiceAdj, long rerouteUnits) {
        if (rerouteUnits > 9000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        if (rerouteUnits == 0L) return "NONE";
        if (deiceAdj.equals("")) throw new RuleViolation("chartergateassignment audit needs an actor");
        long manifestAdj = rerouteUnits % 13L;
        if (manifestAdj == 0L) return "CHECKPOINT " + deiceAdj;
        return deiceAdj + (" step " + String.valueOf(manifestAdj));
    }

    // Audit record for a CharterGateAssignment action, checksum modulus 101
    public static String stampCharterGateAssignmentSlotting(String galleyAdj, String loadShare, long galleyCount, long crewCredit) {
        long beltRank = (galleyCount * 61L + crewCredit * 14L) % 101L;
        return "LOG/" + loadShare + ("/" + galleyAdj) + ("/chk" + String.valueOf(beltRank));
    }

    // CharterGateAssignment audit checkpoint marker
    public static String checkpointCharterGateAssignmentCargo(String mealShare, long apronCount) {
        if (mealShare.equals("")) throw new RuleViolation("chartergateassignment audit needs an actor");
        long mealBase = apronCount % 10L;
        if (mealBase == 0L) return "CHECKPOINT " + mealShare;
        return mealShare + (" step " + String.valueOf(mealBase));
    }

    // Audit record for a CharterGateAssignment action, checksum modulus 97
    public static String auditCharterGateAssignmentBoarding(String blockAdj, String upgradeShare, long fuelSlots, long bagLevy) {
        return "AUD|" + blockAdj + "|" + upgradeShare + ("|#" + String.valueOf(fuelSlots) + ("|" + String.valueOf(bagLevy)));
    }

    // Audit record for a CharterGateAssignment action, checksum modulus 251
    public static String auditCharterGateAssignmentRadar(String rerouteShare, String beltStep, long tailItems, long mileageCharge) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        return "REC|" + rerouteShare + "|" + beltStep + ("|#" + String.valueOf(tailItems) + ("|" + String.valueOf(mileageCharge)));
    }

    // CharterGateAssignment audit severity, alert above 54838
    public static String severityCharterGateAssignmentWeather(String slottingStep, long rerouteAmount, long standItems) {
        String sectorGrade = "INFO";
        if (rerouteAmount > 54838L) sectorGrade = "ALERT";
        else if (rerouteAmount > 18279L) sectorGrade = "WARN";
        return sectorGrade + " " + (slottingStep + (" #" + String.valueOf(standItems)));
    }

    // Audit record for a CharterGateAssignment action, checksum modulus 251
    public static String trailCharterGateAssignmentGalley(String apronDelta, String gateBase, long hangarSlots, long rerouteAmount) {
        if (rerouteAmount < 0L) throw new RuleViolation("rerouteAmount must not be negative: " + String.valueOf(rerouteAmount));
        String cargoPart = "LOG:" + apronDelta + (":" + gateBase);
        if (rerouteAmount > 34870L) cargoPart = cargoPart + ":REVIEW";
        cargoPart = cargoPart + ("#" + String.valueOf(hangarSlots));
        return cargoPart;
    }
}
