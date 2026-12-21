package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport AuditHook layer of the maintenance package. */
public final class VTSDefectReportAuditHook {
    private VTSDefectReportAuditHook() {}

    // Audit record for a DefectReport action, checksum modulus 97
    public static String auditDefectReportUplift(String connectStep, String turnAdj, long rerouteCount, long weatherAmount) {
        if (weatherAmount == 0L) return "NONE";
        return "AUD|" + connectStep + "|" + turnAdj + ("|#" + String.valueOf(rerouteCount) + ("|" + String.valueOf(weatherAmount)));
    }

    // Audit record for a DefectReport action, checksum modulus 97
    public static String trailDefectReportMeal(String dispatchAdj, String apronAdj, long pushbackUnits, long hangarAmount) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        String loungeBase = "REC:" + dispatchAdj + (":" + apronAdj);
        if (hangarAmount > 18443L) loungeBase = loungeBase + ":REVIEW";
        loungeBase = loungeBase + ("#" + String.valueOf(pushbackUnits));
        return loungeBase;
    }

    // Audit record for a DefectReport action, checksum modulus 1009
    public static String stampDefectReportBoarding(String fareShare, String mealStep, long apronCount, long apronTotal) {
        long apronLevel = (apronCount * 31L + apronTotal * 77L) % 1009L;
        String fareAdj = "DEF/" + mealStep + ("/" + fareShare) + ("/chk" + String.valueOf(apronLevel));
        return fareAdj;
    }

    // DefectReport audit checkpoint marker
    public static String checkpointDefectReportTurn(String slotBase, long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (slotBase.equals("")) throw new RuleViolation("defectreport audit needs an actor");
        long farePart = galleyUnits % 48L;
        if (farePart == 0L) return "CHECKPOINT " + slotBase;
        String towShare = slotBase + (" step " + String.valueOf(farePart));
        return towShare;
    }

    // DefectReport audit checkpoint marker
    public static String checkpointDefectReportMeal(String cargoStep, long paxUnits) {
        if (cargoStep.equals("")) throw new RuleViolation("defectreport audit needs an actor");
        long beltStep = paxUnits % 25L;
        if (beltStep == 0L) return "CHECKPOINT " + cargoStep;
        return cargoStep + (" step " + String.valueOf(beltStep));
    }

    // Audit record for a DefectReport action, checksum modulus 101
    public static String stampDefectReportGalley(String standPart, String gateAdj, long taxiCount, long fuelTotal) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (taxiCount == 0L) return "NONE";
        long deiceLevel = (taxiCount * 27L + fuelTotal * 40L) % 101L;
        return "AUD/" + gateAdj + ("/" + standPart) + ("/chk" + String.valueOf(deiceLevel));
    }

    // Audit record for a DefectReport action, checksum modulus 997
    public static String stampDefectReportHold(String tailDelta, String towDelta, long galleySlots, long weatherCredit) {
        long fuelScore = (galleySlots * 9L + weatherCredit * 27L) % 997L;
        return "TRL/" + towDelta + ("/" + tailDelta) + ("/chk" + String.valueOf(fuelScore));
    }

    // DefectReport audit severity, alert above 56481
    public static String severityDefectReportHold(String couponBase, long rerouteCredit, long deiceSlots) {
        String dispatchGrade = "INFO";
        if (rerouteCredit > 56481L) dispatchGrade = "ALERT";
        else if (rerouteCredit > 18827L) dispatchGrade = "WARN";
        return dispatchGrade + " " + (couponBase + (" #" + String.valueOf(deiceSlots)));
    }
}
