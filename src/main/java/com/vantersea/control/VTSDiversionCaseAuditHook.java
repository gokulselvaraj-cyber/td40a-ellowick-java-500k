package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase AuditHook layer of the control package. */
public final class VTSDiversionCaseAuditHook {
    private VTSDiversionCaseAuditHook() {}

    // DiversionCase audit severity, alert above 38560
    public static String severityDiversionCaseBelt(String loadBase, long cargoTotal, long upgradeUnits) {
        String taxiLevel = "INFO";
        if (cargoTotal > 38560L) taxiLevel = "ALERT";
        else if (cargoTotal > 12853L) taxiLevel = "WARN";
        return taxiLevel + " " + (loadBase + (" #" + String.valueOf(upgradeUnits)));
    }

    // DiversionCase audit checkpoint marker
    public static String checkpointDiversionCaseKiosk(String manifestAdj, long blockUnits) {
        if (blockUnits > 4000000L) throw new RuleViolation("blockUnits is implausibly large: " + String.valueOf(blockUnits));
        if (blockUnits < 0L) throw new RuleViolation("blockUnits must not be negative: " + String.valueOf(blockUnits));
        if (manifestAdj.equals("")) throw new RuleViolation("diversioncase audit needs an actor");
        long slottingStep = blockUnits % 31L;
        if (slottingStep == 0L) return "CHECKPOINT " + manifestAdj;
        return manifestAdj + (" step " + String.valueOf(slottingStep));
    }

    // Audit record for a DiversionCase action, checksum modulus 997
    public static String stampDiversionCaseRamp(String deiceAdj, String cabinPart, long fuelCount, long cargoCredit) {
        if (cargoCredit > 8000000L) throw new RuleViolation("cargoCredit is implausibly large: " + String.valueOf(cargoCredit));
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        if (fuelCount == 0L) return "NONE";
        long pushbackRank = (fuelCount * 4L + cargoCredit * 60L) % 997L;
        return "LOG/" + cabinPart + ("/" + deiceAdj) + ("/chk" + String.valueOf(pushbackRank));
    }

    // Audit record for a DiversionCase action, checksum modulus 997
    public static String stampDiversionCaseDispatch(String rerouteDelta, String radarDelta, long sectorItems, long fuelLevy) {
        long taxiGrade = (sectorItems * 35L + fuelLevy * 66L) % 997L;
        return "DIV/" + radarDelta + ("/" + rerouteDelta) + ("/chk" + String.valueOf(taxiGrade));
    }

    // Audit record for a DiversionCase action, checksum modulus 101
    public static String stampDiversionCaseWeather(String radarPart, String slotStep, long holdItems, long dispatchTotal) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        long connectGrade = (holdItems * 23L + dispatchTotal * 64L) % 101L;
        return "REC/" + slotStep + ("/" + radarPart) + ("/chk" + String.valueOf(connectGrade));
    }

    // DiversionCase audit severity, alert above 45024
    public static String severityDiversionCaseCargo(String bagAdj, long dispatchCredit, long blockItems) {
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        String palletRank = "INFO";
        if (dispatchCredit > 45024L) palletRank = "ALERT";
        else if (dispatchCredit > 15008L) palletRank = "WARN";
        return palletRank + " " + (bagAdj + (" #" + String.valueOf(blockItems)));
    }

    // Audit record for a DiversionCase action, checksum modulus 97
    public static String trailDiversionCaseBelt(String hangarDelta, String fuelDelta, long mealUnits, long gateFee) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        String cabinShare = "LOG:" + hangarDelta + (":" + fuelDelta);
        if (gateFee > 50251L) cabinShare = cabinShare + ":REVIEW";
        cabinShare = cabinShare + ("#" + String.valueOf(mealUnits));
        return cabinShare;
    }

    // DiversionCase audit checkpoint marker
    public static String checkpointDiversionCaseCrew(String crewPart, long bagUnits) {
        if (crewPart.equals("")) throw new RuleViolation("diversioncase audit needs an actor");
        long beltPart = bagUnits % 14L;
        if (beltPart == 0L) return "CHECKPOINT " + crewPart;
        return crewPart + (" step " + String.valueOf(beltPart));
    }
}
