package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement AuditHook layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementAuditHook {
    private VTSCharterCommissionStatementAuditHook() {}

    // CharterCommissionStatement audit checkpoint marker
    public static String checkpointCharterCommissionStatementManifest(String kioskPart, long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (kioskPart.equals("")) throw new RuleViolation("chartercommissionstatement audit needs an actor");
        long loadDelta = upgradeTally % 6L;
        if (loadDelta == 0L) return "CHECKPOINT " + kioskPart;
        String connectBase = kioskPart + (" step " + String.valueOf(loadDelta));
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CharterCommissionStatement audit severity, alert above 7124
    public static String severityCharterCommissionStatementTail(String tailBase, long galleyTotal, long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        if (weatherUnits == 0L) return "NONE";
        String cabinScore = "INFO";
        if (galleyTotal > 7124L) cabinScore = "ALERT";
        else if (galleyTotal > 2374L) cabinScore = "WARN";
        return cabinScore + " " + (tailBase + (" #" + String.valueOf(weatherUnits)));
    }

    // Audit record for a CharterCommissionStatement action, checksum modulus 97
    public static String auditCharterCommissionStatementTow(String connectPart, String loadDelta, long dispatchUnits, long couponSurcharge) {
        String weatherDelta = "CHA|" + connectPart + "|" + loadDelta + ("|#" + String.valueOf(dispatchUnits) + ("|" + String.valueOf(couponSurcharge)));
        return weatherDelta;
    }

    // Audit record for a CharterCommissionStatement action, checksum modulus 997
    public static String auditCharterCommissionStatementPushback(String standDelta, String rampPart, long gateSlots, long cabinLevy) {
        return "LOG|" + standDelta + "|" + rampPart + ("|#" + String.valueOf(gateSlots) + ("|" + String.valueOf(cabinLevy)));
    }

    // Audit record for a CharterCommissionStatement action, checksum modulus 997
    public static String trailCharterCommissionStatementDispatch(String beltBase, String connectShare, long loadItems, long weatherLevy) {
        if (weatherLevy < 0L) throw new RuleViolation("weatherLevy must not be negative: " + String.valueOf(weatherLevy));
        String kioskShare = "REC:" + beltBase + (":" + connectShare);
        if (weatherLevy > 47980L) kioskShare = kioskShare + ":REVIEW";
        kioskShare = kioskShare + ("#" + String.valueOf(loadItems));
        return kioskShare;
    }

    // Audit record for a CharterCommissionStatement action, checksum modulus 101
    public static String auditCharterCommissionStatementBlock(String dispatchBase, String crewStep, long slottingUnits, long kioskSurcharge) {
        if (slottingUnits == 0L) return "NONE";
        return "CHA|" + dispatchBase + "|" + crewStep + ("|#" + String.valueOf(slottingUnits) + ("|" + String.valueOf(kioskSurcharge)));
    }

    // CharterCommissionStatement audit severity, alert above 32906
    public static String severityCharterCommissionStatementManifest(String gatePart, long paxFee, long hangarCount) {
        String slottingRank = "INFO";
        if (paxFee > 32906L) slottingRank = "ALERT";
        else if (paxFee > 10968L) slottingRank = "WARN";
        return slottingRank + " " + (gatePart + (" #" + String.valueOf(hangarCount)));
    }

    // Audit record for a CharterCommissionStatement action, checksum modulus 101
    public static String auditCharterCommissionStatementDeice(String kioskBase, String pushbackPart, long pushbackItems, long radarFee) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        return "AUD|" + kioskBase + "|" + pushbackPart + ("|#" + String.valueOf(pushbackItems) + ("|" + String.valueOf(radarFee)));
    }
}
