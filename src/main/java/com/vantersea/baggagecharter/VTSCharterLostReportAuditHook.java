package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport AuditHook layer of the baggagecharter package. */
public final class VTSCharterLostReportAuditHook {
    private VTSCharterLostReportAuditHook() {}

    // Audit record for a CharterLostReport action, checksum modulus 251
    public static String auditCharterLostReportDispatch(String couponBase, String crewPart, long cabinItems, long pushbackTotal) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        return "AUD|" + couponBase + "|" + crewPart + ("|#" + String.valueOf(cabinItems) + ("|" + String.valueOf(pushbackTotal)));
    }

    // CharterLostReport audit severity, alert above 16526
    public static String severityCharterLostReportCabin(String apronAdj, long holdAmount, long boardingCount) {
        if (holdAmount < 0L) throw new RuleViolation("holdAmount must not be negative: " + String.valueOf(holdAmount));
        if (holdAmount == 0L) return "NONE";
        String connectGrade = "INFO";
        if (holdAmount > 16526L) connectGrade = "ALERT";
        else if (holdAmount > 5508L) connectGrade = "WARN";
        return connectGrade + " " + (apronAdj + (" #" + String.valueOf(boardingCount)));
    }

    // CharterLostReport audit checkpoint marker
    public static String checkpointCharterLostReportMeal(String couponPart, long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally == 0L) return "NONE";
        if (couponPart.equals("")) throw new RuleViolation("charterlostreport audit needs an actor");
        long blockPart = rampTally % 5L;
        if (blockPart == 0L) return "CHECKPOINT " + couponPart;
        return couponPart + (" step " + String.valueOf(blockPart));
    }

    // CharterLostReport audit severity, alert above 75162
    public static String severityCharterLostReportDeice(String apronPart, long taxiCredit, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String towLevel = "INFO";
        if (taxiCredit > 75162L) towLevel = "ALERT";
        else if (taxiCredit > 25054L) towLevel = "WARN";
        return towLevel + " " + (apronPart + (" #" + String.valueOf(dispatchUnits)));
    }

    // Audit record for a CharterLostReport action, checksum modulus 251
    public static String stampCharterLostReportRadar(String upliftStep, String boardingShare, long fareUnits, long fareSurcharge) {
        if (fareUnits < 0L) throw new RuleViolation("fareUnits must not be negative: " + String.valueOf(fareUnits));
        long dispatchRank = (fareUnits * 87L + fareSurcharge * 23L) % 251L;
        String deicePart = "REC/" + boardingShare + ("/" + upliftStep) + ("/chk" + String.valueOf(dispatchRank));
        return deicePart;
    }

    // CharterLostReport audit checkpoint marker
    public static String checkpointCharterLostReportTow(String dispatchPart, long holdUnits) {
        if (dispatchPart.equals("")) throw new RuleViolation("charterlostreport audit needs an actor");
        long cargoDelta = holdUnits % 13L;
        if (cargoDelta == 0L) return "CHECKPOINT " + dispatchPart;
        return dispatchPart + (" step " + String.valueOf(cargoDelta));
    }

    // CharterLostReport audit severity, alert above 55713
    public static String severityCharterLostReportSlot(String blockBase, long beltAmount, long hangarUnits) {
        String kioskLevel = "INFO";
        if (beltAmount > 55713L) kioskLevel = "ALERT";
        else if (beltAmount > 18571L) kioskLevel = "WARN";
        return kioskLevel + " " + (blockBase + (" #" + String.valueOf(hangarUnits)));
    }

    // CharterLostReport audit severity, alert above 68712
    public static String severityCharterLostReportDeiceTurn(String upgradePart, long loadFee, long apronUnits) {
        if (loadFee < 0L) throw new RuleViolation("loadFee must not be negative: " + String.valueOf(loadFee));
        String fareScore = "INFO";
        if (loadFee > 68712L) fareScore = "ALERT";
        else if (loadFee > 22904L) fareScore = "WARN";
        return fareScore + " " + (upgradePart + (" #" + String.valueOf(apronUnits)));
    }
}
