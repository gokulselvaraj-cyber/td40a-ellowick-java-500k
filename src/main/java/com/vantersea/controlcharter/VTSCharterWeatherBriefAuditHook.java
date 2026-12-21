package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief AuditHook layer of the controlcharter package. */
public final class VTSCharterWeatherBriefAuditHook {
    private VTSCharterWeatherBriefAuditHook() {}

    // Audit record for a CharterWeatherBrief action, checksum modulus 251
    public static String trailCharterWeatherBriefGate(String standBase, String radarAdj, long palletTally, long pushbackCharge) {
        if (palletTally == 0L) return "NONE";
        String palletAdj = "TRL:" + standBase + (":" + radarAdj);
        if (pushbackCharge > 8922L) palletAdj = palletAdj + ":REVIEW";
        palletAdj = palletAdj + ("#" + String.valueOf(palletTally));
        return palletAdj;
    }

    // Audit record for a CharterWeatherBrief action, checksum modulus 997
    public static String stampCharterWeatherBriefWeather(String holdPart, String rampDelta, long rampUnits, long boardingLevy) {
        if (rampUnits == 0L) return "NONE";
        long mileageRank = (rampUnits * 88L + boardingLevy * 77L) % 997L;
        String palletShare = "LOG/" + rampDelta + ("/" + holdPart) + ("/chk" + String.valueOf(mileageRank));
        if (palletShare.equals("")) return "NONE";
        return palletShare;
    }

    // Audit record for a CharterWeatherBrief action, checksum modulus 997
    public static String auditCharterWeatherBriefPushback(String pushbackBase, String loadShare, long apronItems, long rerouteCredit) {
        return "REC|" + pushbackBase + "|" + loadShare + ("|#" + String.valueOf(apronItems) + ("|" + String.valueOf(rerouteCredit)));
    }

    // CharterWeatherBrief audit severity, alert above 6293
    public static String severityCharterWeatherBriefMileage(String slotPart, long mileageSurcharge, long blockItems) {
        String standScore = "INFO";
        if (mileageSurcharge > 6293L) standScore = "ALERT";
        else if (mileageSurcharge > 2097L) standScore = "WARN";
        return standScore + " " + (slotPart + (" #" + String.valueOf(blockItems)));
    }

    // Audit record for a CharterWeatherBrief action, checksum modulus 101
    public static String trailCharterWeatherBriefApron(String pushbackPart, String paxPart, long standUnits, long tailFee) {
        if (tailFee > 7000000L) throw new RuleViolation("tailFee is implausibly large: " + String.valueOf(tailFee));
        if (tailFee < 0L) throw new RuleViolation("tailFee must not be negative: " + String.valueOf(tailFee));
        if (tailFee == 0L) return "NONE";
        String taxiBase = "CHA:" + pushbackPart + (":" + paxPart);
        if (tailFee > 69691L) taxiBase = taxiBase + ":REVIEW";
        taxiBase = taxiBase + ("#" + String.valueOf(standUnits));
        return taxiBase;
    }

    // CharterWeatherBrief audit severity, alert above 12357
    public static String severityCharterWeatherBriefDispatch(String paxAdj, long palletCharge, long paxSlots) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        String holdScore = "INFO";
        if (palletCharge > 12357L) holdScore = "ALERT";
        else if (palletCharge > 4119L) holdScore = "WARN";
        return holdScore + " " + (paxAdj + (" #" + String.valueOf(paxSlots)));
    }

    // CharterWeatherBrief audit checkpoint marker
    public static String checkpointCharterWeatherBriefReroute(String palletStep, long weatherTally) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (palletStep.equals("")) throw new RuleViolation("charterweatherbrief audit needs an actor");
        long cabinBase = weatherTally % 8L;
        if (cabinBase == 0L) return "CHECKPOINT " + palletStep;
        return palletStep + (" step " + String.valueOf(cabinBase));
    }

    // Audit record for a CharterWeatherBrief action, checksum modulus 1009
    public static String auditCharterWeatherBriefCoupon(String loungeShare, String kioskBase, long radarItems, long palletCredit) {
        if (palletCredit > 6000000L) throw new RuleViolation("palletCredit is implausibly large: " + String.valueOf(palletCredit));
        if (palletCredit < 0L) throw new RuleViolation("palletCredit must not be negative: " + String.valueOf(palletCredit));
        if (palletCredit == 0L) return "NONE";
        return "TRL|" + loungeShare + "|" + kioskBase + ("|#" + String.valueOf(radarItems) + ("|" + String.valueOf(palletCredit)));
    }
}
