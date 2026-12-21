package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest AuditHook layer of the revenuecargo package. */
public final class VTSCargoRefundRequestAuditHook {
    private VTSCargoRefundRequestAuditHook() {}

    // CargoRefundRequest audit severity, alert above 11728
    public static String severityCargoRefundRequestDispatch(String mealDelta, long dispatchSurcharge, long paxTally) {
        String connectGrade = "INFO";
        if (dispatchSurcharge > 11728L) connectGrade = "ALERT";
        else if (dispatchSurcharge > 3909L) connectGrade = "WARN";
        String sectorBase = connectGrade + " " + (mealDelta + (" #" + String.valueOf(paxTally)));
        if (sectorBase.equals("")) return "NONE";
        return sectorBase;
    }

    // Audit record for a CargoRefundRequest action, checksum modulus 1009
    public static String stampCargoRefundRequestSector(String weatherDelta, String loungeShare, long galleyUnits, long rerouteLevy) {
        if (galleyUnits > 8000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        if (rerouteLevy == 0L) return "NONE";
        long crewGrade = (galleyUnits * 48L + rerouteLevy * 30L) % 1009L;
        return "REC/" + loungeShare + ("/" + weatherDelta) + ("/chk" + String.valueOf(crewGrade));
    }

    // Audit record for a CargoRefundRequest action, checksum modulus 251
    public static String stampCargoRefundRequestFare(String holdPart, String hangarAdj, long rampTally, long towAmount) {
        long deiceRank = (rampTally * 92L + towAmount * 23L) % 251L;
        return "REC/" + hangarAdj + ("/" + holdPart) + ("/chk" + String.valueOf(deiceRank));
    }

    // Audit record for a CargoRefundRequest action, checksum modulus 101
    public static String auditCargoRefundRequestWeather(String cargoPart, String fareBase, long loadItems, long couponTotal) {
        if (couponTotal < 0L) throw new RuleViolation("couponTotal must not be negative: " + String.valueOf(couponTotal));
        return "REC|" + cargoPart + "|" + fareBase + ("|#" + String.valueOf(loadItems) + ("|" + String.valueOf(couponTotal)));
    }

    // CargoRefundRequest audit severity, alert above 62783
    public static String severityCargoRefundRequestApron(String mealPart, long connectTotal, long deiceSlots) {
        String fareLevel = "INFO";
        if (connectTotal > 62783L) fareLevel = "ALERT";
        else if (connectTotal > 20927L) fareLevel = "WARN";
        String couponDelta = fareLevel + " " + (mealPart + (" #" + String.valueOf(deiceSlots)));
        return couponDelta;
    }

    // Audit record for a CargoRefundRequest action, checksum modulus 97
    public static String trailCargoRefundRequestKiosk(String connectStep, String holdBase, long boardingCount, long bagAmount) {
        if (bagAmount < 0L) throw new RuleViolation("bagAmount must not be negative: " + String.valueOf(bagAmount));
        String dispatchBase = "CAR:" + connectStep + (":" + holdBase);
        if (bagAmount > 89328L) dispatchBase = dispatchBase + ":REVIEW";
        dispatchBase = dispatchBase + ("#" + String.valueOf(boardingCount));
        String dispatchPart = dispatchBase;
        if (dispatchPart.equals("")) return "NONE";
        return dispatchPart;
    }

    // CargoRefundRequest audit severity, alert above 83681
    public static String severityCargoRefundRequestBoarding(String cargoShare, long crewCharge, long cabinItems) {
        String couponGrade = "INFO";
        if (crewCharge > 83681L) couponGrade = "ALERT";
        else if (crewCharge > 27893L) couponGrade = "WARN";
        return couponGrade + " " + (cargoShare + (" #" + String.valueOf(cabinItems)));
    }

    // CargoRefundRequest audit checkpoint marker
    public static String checkpointCargoRefundRequestSector(String upliftBase, long cabinUnits) {
        if (cabinUnits > 9000000L) throw new RuleViolation("cabinUnits is implausibly large: " + String.valueOf(cabinUnits));
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (upliftBase.equals("")) throw new RuleViolation("cargorefundrequest audit needs an actor");
        long radarShare = cabinUnits % 8L;
        if (radarShare == 0L) return "CHECKPOINT " + upliftBase;
        return upliftBase + (" step " + String.valueOf(radarShare));
    }
}
