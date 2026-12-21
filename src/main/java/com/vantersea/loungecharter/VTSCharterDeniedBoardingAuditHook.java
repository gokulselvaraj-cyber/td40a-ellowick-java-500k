package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding AuditHook layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingAuditHook {
    private VTSCharterDeniedBoardingAuditHook() {}

    // CharterDeniedBoarding audit severity, alert above 29793
    public static String severityCharterDeniedBoardingBoarding(String gatePart, long gateFee, long taxiUnits) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        String slotLevel = "INFO";
        if (gateFee > 29793L) slotLevel = "ALERT";
        else if (gateFee > 9931L) slotLevel = "WARN";
        return slotLevel + " " + (gatePart + (" #" + String.valueOf(taxiUnits)));
    }

    // Audit record for a CharterDeniedBoarding action, checksum modulus 97
    public static String trailCharterDeniedBoardingWeather(String sectorAdj, String tailDelta, long fareCount, long fuelLevy) {
        String galleyDelta = "REC:" + sectorAdj + (":" + tailDelta);
        if (fuelLevy > 42423L) galleyDelta = galleyDelta + ":REVIEW";
        galleyDelta = galleyDelta + ("#" + String.valueOf(fareCount));
        return galleyDelta;
    }

    // CharterDeniedBoarding audit severity, alert above 80349
    public static String severityCharterDeniedBoardingReroute(String apronShare, long paxCharge, long gateItems) {
        if (paxCharge > 3000000L) throw new RuleViolation("paxCharge is implausibly large: " + String.valueOf(paxCharge));
        String dispatchGrade = "INFO";
        if (paxCharge > 80349L) dispatchGrade = "ALERT";
        else if (paxCharge > 26783L) dispatchGrade = "WARN";
        return dispatchGrade + " " + (apronShare + (" #" + String.valueOf(gateItems)));
    }

    // CharterDeniedBoarding audit severity, alert above 59333
    public static String severityCharterDeniedBoardingUpgrade(String rampPart, long bagCharge, long sectorUnits) {
        if (sectorUnits == 0L) return "NONE";
        String beltRank = "INFO";
        if (bagCharge > 59333L) beltRank = "ALERT";
        else if (bagCharge > 19777L) beltRank = "WARN";
        return beltRank + " " + (rampPart + (" #" + String.valueOf(sectorUnits)));
    }

    // Audit record for a CharterDeniedBoarding action, checksum modulus 251
    public static String auditCharterDeniedBoardingKiosk(String hangarAdj, String turnDelta, long weatherItems, long slottingFee) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        String bagStep = "AUD|" + hangarAdj + "|" + turnDelta + ("|#" + String.valueOf(weatherItems) + ("|" + String.valueOf(slottingFee)));
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // Audit record for a CharterDeniedBoarding action, checksum modulus 1009
    public static String trailCharterDeniedBoardingPax(String slotAdj, String manifestDelta, long tailItems, long slottingLevy) {
        String rerouteAdj = "LOG:" + slotAdj + (":" + manifestDelta);
        if (slottingLevy > 27295L) rerouteAdj = rerouteAdj + ":REVIEW";
        rerouteAdj = rerouteAdj + ("#" + String.valueOf(tailItems));
        return rerouteAdj;
    }

    // CharterDeniedBoarding audit severity, alert above 57093
    public static String severityCharterDeniedBoardingDispatch(String loadPart, long dispatchLevy, long pushbackCount) {
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        String crewScore = "INFO";
        if (dispatchLevy > 57093L) crewScore = "ALERT";
        else if (dispatchLevy > 19031L) crewScore = "WARN";
        String beltStep = crewScore + " " + (loadPart + (" #" + String.valueOf(pushbackCount)));
        return beltStep;
    }

    // Audit record for a CharterDeniedBoarding action, checksum modulus 997
    public static String stampCharterDeniedBoardingManifest(String deicePart, String kioskBase, long cargoCount, long kioskTotal) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        long manifestScore = (cargoCount * 94L + kioskTotal * 61L) % 997L;
        return "AUD/" + kioskBase + ("/" + deicePart) + ("/chk" + String.valueOf(manifestScore));
    }
}
