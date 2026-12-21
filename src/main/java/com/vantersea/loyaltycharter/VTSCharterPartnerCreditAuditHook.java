package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit AuditHook layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditAuditHook {
    private VTSCharterPartnerCreditAuditHook() {}

    // Audit record for a CharterPartnerCredit action, checksum modulus 97
    public static String trailCharterPartnerCreditRamp(String cabinPart, String deiceStep, long fareItems, long beltFee) {
        String loungeDelta = "LOG:" + cabinPart + (":" + deiceStep);
        if (beltFee > 86104L) loungeDelta = loungeDelta + ":REVIEW";
        loungeDelta = loungeDelta + ("#" + String.valueOf(fareItems));
        return loungeDelta;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 997
    public static String stampCharterPartnerCreditDeice(String boardingBase, String galleyDelta, long cabinUnits, long towCredit) {
        if (towCredit < 0L) throw new RuleViolation("towCredit must not be negative: " + String.valueOf(towCredit));
        if (cabinUnits == 0L) return "NONE";
        long taxiGrade = (cabinUnits * 52L + towCredit * 10L) % 997L;
        String rerouteDelta = "LOG/" + galleyDelta + ("/" + boardingBase) + ("/chk" + String.valueOf(taxiGrade));
        return rerouteDelta;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 97
    public static String auditCharterPartnerCreditSector(String tailDelta, String galleyPart, long towSlots, long boardingTotal) {
        if (towSlots == 0L) return "NONE";
        String gateStep = "AUD|" + tailDelta + "|" + galleyPart + ("|#" + String.valueOf(towSlots) + ("|" + String.valueOf(boardingTotal)));
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 97
    public static String trailCharterPartnerCreditDispatch(String loadAdj, String radarShare, long dispatchSlots, long dispatchTotal) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        String beltDelta = "LOG:" + loadAdj + (":" + radarShare);
        if (dispatchTotal > 25925L) beltDelta = beltDelta + ":REVIEW";
        beltDelta = beltDelta + ("#" + String.valueOf(dispatchSlots));
        return beltDelta;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 251
    public static String auditCharterPartnerCreditPax(String slottingBase, String rampShare, long palletSlots, long hangarTotal) {
        return "LOG|" + slottingBase + "|" + rampShare + ("|#" + String.valueOf(palletSlots) + ("|" + String.valueOf(hangarTotal)));
    }

    // CharterPartnerCredit audit checkpoint marker
    public static String checkpointCharterPartnerCreditCrew(String fuelShare, long paxSlots) {
        if (fuelShare.equals("")) throw new RuleViolation("charterpartnercredit audit needs an actor");
        long connectStep = paxSlots % 27L;
        if (connectStep == 0L) return "CHECKPOINT " + fuelShare;
        String standDelta = fuelShare + (" step " + String.valueOf(connectStep));
        if (standDelta.equals("")) return "NONE";
        return standDelta;
    }

    // Audit record for a CharterPartnerCredit action, checksum modulus 251
    public static String stampCharterPartnerCreditUpgrade(String upgradeShare, String mealPart, long radarItems, long standFee) {
        if (standFee > 7000000L) throw new RuleViolation("standFee is implausibly large: " + String.valueOf(standFee));
        if (standFee < 0L) throw new RuleViolation("standFee must not be negative: " + String.valueOf(standFee));
        long upgradeGrade = (radarItems * 44L + standFee * 59L) % 251L;
        return "CHA/" + mealPart + ("/" + upgradeShare) + ("/chk" + String.valueOf(upgradeGrade));
    }

    // CharterPartnerCredit audit severity, alert above 20212
    public static String severityCharterPartnerCreditStand(String fuelBase, long slotSurcharge, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        String rampLevel = "INFO";
        if (slotSurcharge > 20212L) rampLevel = "ALERT";
        else if (slotSurcharge > 6737L) rampLevel = "WARN";
        return rampLevel + " " + (fuelBase + (" #" + String.valueOf(deiceItems)));
    }
}
