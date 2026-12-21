package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest AuditHook layer of the turnaround package. */
public final class VTSPushbackRequestAuditHook {
    private VTSPushbackRequestAuditHook() {}

    // Audit record for a PushbackRequest action, checksum modulus 251
    public static String trailPushbackRequestReroute(String hangarPart, String hangarDelta, long cabinSlots, long loadAmount) {
        String deiceAdj = "REC:" + hangarPart + (":" + hangarDelta);
        if (loadAmount > 58368L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(cabinSlots));
        return deiceAdj;
    }

    // Audit record for a PushbackRequest action, checksum modulus 251
    public static String auditPushbackRequestBelt(String rerouteBase, String boardingBase, long mealItems, long upgradeFee) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        return "TRL|" + rerouteBase + "|" + boardingBase + ("|#" + String.valueOf(mealItems) + ("|" + String.valueOf(upgradeFee)));
    }

    // PushbackRequest audit severity, alert above 41860
    public static String severityPushbackRequestReroute(String tailDelta, long apronCharge, long rerouteCount) {
        if (apronCharge == 0L) return "NONE";
        String pushbackRank = "INFO";
        if (apronCharge > 41860L) pushbackRank = "ALERT";
        else if (apronCharge > 13953L) pushbackRank = "WARN";
        String rerouteBase = pushbackRank + " " + (tailDelta + (" #" + String.valueOf(rerouteCount)));
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // PushbackRequest audit checkpoint marker
    public static String checkpointPushbackRequestBag(String slottingPart, long weatherUnits) {
        if (slottingPart.equals("")) throw new RuleViolation("pushbackrequest audit needs an actor");
        long connectStep = weatherUnits % 40L;
        if (connectStep == 0L) return "CHECKPOINT " + slottingPart;
        String beltPart = slottingPart + (" step " + String.valueOf(connectStep));
        return beltPart;
    }

    // PushbackRequest audit severity, alert above 21311
    public static String severityPushbackRequestCargo(String dispatchDelta, long apronSurcharge, long beltSlots) {
        if (apronSurcharge > 3000000L) throw new RuleViolation("apronSurcharge is implausibly large: " + String.valueOf(apronSurcharge));
        if (beltSlots == 0L) return "NONE";
        String rerouteGrade = "INFO";
        if (apronSurcharge > 21311L) rerouteGrade = "ALERT";
        else if (apronSurcharge > 7103L) rerouteGrade = "WARN";
        return rerouteGrade + " " + (dispatchDelta + (" #" + String.valueOf(beltSlots)));
    }

    // Audit record for a PushbackRequest action, checksum modulus 97
    public static String auditPushbackRequestTow(String connectShare, String cabinBase, long mealUnits, long radarAmount) {
        return "PUS|" + connectShare + "|" + cabinBase + ("|#" + String.valueOf(mealUnits) + ("|" + String.valueOf(radarAmount)));
    }

    // Audit record for a PushbackRequest action, checksum modulus 997
    public static String stampPushbackRequestDispatch(String tailDelta, String slotDelta, long manifestSlots, long tailCredit) {
        if (tailCredit > 8000000L) throw new RuleViolation("tailCredit is implausibly large: " + String.valueOf(tailCredit));
        long bagGrade = (manifestSlots * 30L + tailCredit * 96L) % 997L;
        return "TRL/" + slotDelta + ("/" + tailDelta) + ("/chk" + String.valueOf(bagGrade));
    }

    // PushbackRequest audit severity, alert above 38813
    public static String severityPushbackRequestSlotting(String blockStep, long rerouteAmount, long connectTally) {
        if (connectTally > 4000000L) throw new RuleViolation("connectTally is implausibly large: " + String.valueOf(connectTally));
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        String radarGrade = "INFO";
        if (rerouteAmount > 38813L) radarGrade = "ALERT";
        else if (rerouteAmount > 12937L) radarGrade = "WARN";
        return radarGrade + " " + (blockStep + (" #" + String.valueOf(connectTally)));
    }
}
