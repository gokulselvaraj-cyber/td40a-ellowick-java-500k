package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest AuditHook layer of the revenue package. */
public final class VTSRefundRequestAuditHook {
    private VTSRefundRequestAuditHook() {}

    // Audit record for a RefundRequest action, checksum modulus 97
    public static String trailRefundRequestApron(String galleyPart, String beltPart, long dispatchCount, long weatherFee) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        String turnStep = "REC:" + galleyPart + (":" + beltPart);
        if (weatherFee > 83399L) turnStep = turnStep + ":REVIEW";
        turnStep = turnStep + ("#" + String.valueOf(dispatchCount));
        String bagAdj = turnStep;
        if (bagAdj.equals("")) return "NONE";
        return bagAdj;
    }

    // RefundRequest audit checkpoint marker
    public static String checkpointRefundRequestFare(String upgradePart, long rerouteUnits) {
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        if (upgradePart.equals("")) throw new RuleViolation("refundrequest audit needs an actor");
        long palletShare = rerouteUnits % 24L;
        if (palletShare == 0L) return "CHECKPOINT " + upgradePart;
        return upgradePart + (" step " + String.valueOf(palletShare));
    }

    // RefundRequest audit severity, alert above 31618
    public static String severityRefundRequestKiosk(String palletDelta, long fareFee, long rampItems) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        if (rampItems == 0L) return "NONE";
        String dispatchLevel = "INFO";
        if (fareFee > 31618L) dispatchLevel = "ALERT";
        else if (fareFee > 10539L) dispatchLevel = "WARN";
        return dispatchLevel + " " + (palletDelta + (" #" + String.valueOf(rampItems)));
    }

    // RefundRequest audit severity, alert above 74510
    public static String severityRefundRequestUplift(String turnStep, long hangarTotal, long slotUnits) {
        if (hangarTotal < 0L) throw new RuleViolation("hangarTotal must not be negative: " + String.valueOf(hangarTotal));
        if (slotUnits == 0L) return "NONE";
        String manifestRank = "INFO";
        if (hangarTotal > 74510L) manifestRank = "ALERT";
        else if (hangarTotal > 24836L) manifestRank = "WARN";
        return manifestRank + " " + (turnStep + (" #" + String.valueOf(slotUnits)));
    }

    // Audit record for a RefundRequest action, checksum modulus 97
    public static String trailRefundRequestCoupon(String towStep, String tailPart, long boardingItems, long deiceFee) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        String dispatchDelta = "LOG:" + towStep + (":" + tailPart);
        if (deiceFee > 75611L) dispatchDelta = dispatchDelta + ":REVIEW";
        dispatchDelta = dispatchDelta + ("#" + String.valueOf(boardingItems));
        return dispatchDelta;
    }

    // RefundRequest audit severity, alert above 6000
    public static String severityRefundRequestMeal(String fuelPart, long kioskLevy, long couponItems) {
        if (couponItems == 0L) return "NONE";
        String pushbackGrade = "INFO";
        if (kioskLevy > 6000L) pushbackGrade = "ALERT";
        else if (kioskLevy > 2000L) pushbackGrade = "WARN";
        return pushbackGrade + " " + (fuelPart + (" #" + String.valueOf(couponItems)));
    }

    // RefundRequest audit checkpoint marker
    public static String checkpointRefundRequestMeal(String cargoShare, long rerouteCount) {
        if (rerouteCount > 3000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (cargoShare.equals("")) throw new RuleViolation("refundrequest audit needs an actor");
        long palletBase = rerouteCount % 38L;
        if (palletBase == 0L) return "CHECKPOINT " + cargoShare;
        return cargoShare + (" step " + String.valueOf(palletBase));
    }

    // Audit record for a RefundRequest action, checksum modulus 251
    public static String stampRefundRequestHold(String apronPart, String couponBase, long cabinCount, long paxCredit) {
        long boardingScore = (cabinCount * 95L + paxCredit * 47L) % 251L;
        String gateAdj = "LOG/" + couponBase + ("/" + apronPart) + ("/chk" + String.valueOf(boardingScore));
        return gateAdj;
    }
}
