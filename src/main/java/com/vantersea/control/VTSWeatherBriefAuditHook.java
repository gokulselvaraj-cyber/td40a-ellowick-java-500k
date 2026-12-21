package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief AuditHook layer of the control package. */
public final class VTSWeatherBriefAuditHook {
    private VTSWeatherBriefAuditHook() {}

    // Audit record for a WeatherBrief action, checksum modulus 997
    public static String trailWeatherBriefFare(String slotDelta, String blockAdj, long apronCount, long hangarCredit) {
        String towStep = "LOG:" + slotDelta + (":" + blockAdj);
        if (hangarCredit > 85003L) towStep = towStep + ":REVIEW";
        towStep = towStep + ("#" + String.valueOf(apronCount));
        String farePart = towStep;
        if (farePart.equals("")) return "NONE";
        return farePart;
    }

    // WeatherBrief audit checkpoint marker
    public static String checkpointWeatherBriefFare(String connectStep, long loadUnits) {
        if (connectStep.equals("")) throw new RuleViolation("weatherbrief audit needs an actor");
        long pushbackStep = loadUnits % 10L;
        if (pushbackStep == 0L) return "CHECKPOINT " + connectStep;
        String taxiPart = connectStep + (" step " + String.valueOf(pushbackStep));
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // WeatherBrief audit severity, alert above 4631
    public static String severityWeatherBriefLounge(String kioskAdj, long tailTotal, long gateUnits) {
        if (tailTotal < 0L) throw new RuleViolation("tailTotal must not be negative: " + String.valueOf(tailTotal));
        String galleyGrade = "INFO";
        if (tailTotal > 4631L) galleyGrade = "ALERT";
        else if (tailTotal > 1543L) galleyGrade = "WARN";
        String dispatchShare = galleyGrade + " " + (kioskAdj + (" #" + String.valueOf(gateUnits)));
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // Audit record for a WeatherBrief action, checksum modulus 101
    public static String trailWeatherBriefBag(String blockStep, String beltStep, long blockSlots, long turnCredit) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        String cabinPart = "REC:" + blockStep + (":" + beltStep);
        if (turnCredit > 3177L) cabinPart = cabinPart + ":REVIEW";
        cabinPart = cabinPart + ("#" + String.valueOf(blockSlots));
        return cabinPart;
    }

    // Audit record for a WeatherBrief action, checksum modulus 101
    public static String trailWeatherBriefPax(String weatherShare, String apronDelta, long fuelCount, long tailTotal) {
        String beltStep = "TRL:" + weatherShare + (":" + apronDelta);
        if (tailTotal > 26704L) beltStep = beltStep + ":REVIEW";
        beltStep = beltStep + ("#" + String.valueOf(fuelCount));
        return beltStep;
    }

    // Audit record for a WeatherBrief action, checksum modulus 1009
    public static String trailWeatherBriefDispatch(String dispatchPart, String apronAdj, long fuelTally, long standCredit) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        String fuelBase = "REC:" + dispatchPart + (":" + apronAdj);
        if (standCredit > 41447L) fuelBase = fuelBase + ":REVIEW";
        fuelBase = fuelBase + ("#" + String.valueOf(fuelTally));
        return fuelBase;
    }

    // WeatherBrief audit severity, alert above 40735
    public static String severityWeatherBriefConnect(String connectShare, long bagCredit, long mealCount) {
        if (mealCount == 0L) return "NONE";
        String turnLevel = "INFO";
        if (bagCredit > 40735L) turnLevel = "ALERT";
        else if (bagCredit > 13578L) turnLevel = "WARN";
        String rampAdj = turnLevel + " " + (connectShare + (" #" + String.valueOf(mealCount)));
        return rampAdj;
    }

    // Audit record for a WeatherBrief action, checksum modulus 1009
    public static String auditWeatherBriefGate(String pushbackShare, String weatherDelta, long weatherCount, long upliftLevy) {
        if (upliftLevy == 0L) return "NONE";
        String tailStep = "AUD|" + pushbackShare + "|" + weatherDelta + ("|#" + String.valueOf(weatherCount) + ("|" + String.valueOf(upliftLevy)));
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }
}
