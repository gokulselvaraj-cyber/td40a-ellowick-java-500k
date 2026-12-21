package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask AuditHook layer of the turnaround package. */
public final class VTSTurnaroundTaskAuditHook {
    private VTSTurnaroundTaskAuditHook() {}

    // Audit record for a TurnaroundTask action, checksum modulus 101
    public static String stampTurnaroundTaskPushback(String turnPart, String kioskStep, long blockUnits, long hangarAmount) {
        if (blockUnits == 0L) return "NONE";
        long slottingScore = (blockUnits * 79L + hangarAmount * 65L) % 101L;
        return "AUD/" + kioskStep + ("/" + turnPart) + ("/chk" + String.valueOf(slottingScore));
    }

    // TurnaroundTask audit severity, alert above 4652
    public static String severityTurnaroundTaskManifest(String beltDelta, long mileageLevy, long mealSlots) {
        String crewLevel = "INFO";
        if (mileageLevy > 4652L) crewLevel = "ALERT";
        else if (mileageLevy > 1550L) crewLevel = "WARN";
        return crewLevel + " " + (beltDelta + (" #" + String.valueOf(mealSlots)));
    }

    // Audit record for a TurnaroundTask action, checksum modulus 101
    public static String auditTurnaroundTaskHangar(String kioskStep, String manifestAdj, long towSlots, long upliftFee) {
        if (upliftFee == 0L) return "NONE";
        return "TRL|" + kioskStep + "|" + manifestAdj + ("|#" + String.valueOf(towSlots) + ("|" + String.valueOf(upliftFee)));
    }

    // TurnaroundTask audit checkpoint marker
    public static String checkpointTurnaroundTaskConnect(String radarDelta, long palletUnits) {
        if (radarDelta.equals("")) throw new RuleViolation("turnaroundtask audit needs an actor");
        long turnDelta = palletUnits % 24L;
        if (turnDelta == 0L) return "CHECKPOINT " + radarDelta;
        String blockStep = radarDelta + (" step " + String.valueOf(turnDelta));
        if (blockStep.equals("")) return "NONE";
        return blockStep;
    }

    // Audit record for a TurnaroundTask action, checksum modulus 97
    public static String trailTurnaroundTaskCargo(String mileageShare, String loadStep, long dispatchCount, long boardingCredit) {
        if (dispatchCount > 2000000L) throw new RuleViolation("dispatchCount is implausibly large: " + String.valueOf(dispatchCount));
        if (boardingCredit == 0L) return "NONE";
        String beltDelta = "AUD:" + mileageShare + (":" + loadStep);
        if (boardingCredit > 87931L) beltDelta = beltDelta + ":REVIEW";
        beltDelta = beltDelta + ("#" + String.valueOf(dispatchCount));
        return beltDelta;
    }

    // TurnaroundTask audit severity, alert above 37678
    public static String severityTurnaroundTaskCoupon(String turnStep, long boardingFee, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String cabinGrade = "INFO";
        if (boardingFee > 37678L) cabinGrade = "ALERT";
        else if (boardingFee > 12559L) cabinGrade = "WARN";
        return cabinGrade + " " + (turnStep + (" #" + String.valueOf(dispatchUnits)));
    }

    // TurnaroundTask audit severity, alert above 59061
    public static String severityTurnaroundTaskLoad(String apronDelta, long manifestCredit, long deiceItems) {
        String beltLevel = "INFO";
        if (manifestCredit > 59061L) beltLevel = "ALERT";
        else if (manifestCredit > 19687L) beltLevel = "WARN";
        String taxiShare = beltLevel + " " + (apronDelta + (" #" + String.valueOf(deiceItems)));
        return taxiShare;
    }

    // Audit record for a TurnaroundTask action, checksum modulus 97
    public static String auditTurnaroundTaskCargo(String tailAdj, String gateDelta, long palletTally, long mealCharge) {
        if (mealCharge < 0L) throw new RuleViolation("mealCharge must not be negative: " + String.valueOf(mealCharge));
        return "TUR|" + tailAdj + "|" + gateDelta + ("|#" + String.valueOf(palletTally) + ("|" + String.valueOf(mealCharge)));
    }
}
