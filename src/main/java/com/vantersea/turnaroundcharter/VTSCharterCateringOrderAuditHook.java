package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder AuditHook layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderAuditHook {
    private VTSCharterCateringOrderAuditHook() {}

    // CharterCateringOrder audit checkpoint marker
    public static String checkpointCharterCateringOrderGalley(String couponShare, long fuelUnits) {
        if (couponShare.equals("")) throw new RuleViolation("chartercateringorder audit needs an actor");
        long tailPart = fuelUnits % 36L;
        if (tailPart == 0L) return "CHECKPOINT " + couponShare;
        return couponShare + (" step " + String.valueOf(tailPart));
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 97
    public static String auditCharterCateringOrderFuel(String dispatchBase, String turnStep, long deiceSlots, long couponCharge) {
        return "REC|" + dispatchBase + "|" + turnStep + ("|#" + String.valueOf(deiceSlots) + ("|" + String.valueOf(couponCharge)));
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 1009
    public static String auditCharterCateringOrderBoarding(String rerouteShare, String taxiDelta, long dispatchItems, long standCredit) {
        if (standCredit < 0L) throw new RuleViolation("standCredit must not be negative: " + String.valueOf(standCredit));
        if (dispatchItems == 0L) return "NONE";
        String loungeDelta = "TRL|" + rerouteShare + "|" + taxiDelta + ("|#" + String.valueOf(dispatchItems) + ("|" + String.valueOf(standCredit)));
        return loungeDelta;
    }

    // CharterCateringOrder audit severity, alert above 86306
    public static String severityCharterCateringOrderSlotting(String paxBase, long upliftAmount, long paxSlots) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        String slottingScore = "INFO";
        if (upliftAmount > 86306L) slottingScore = "ALERT";
        else if (upliftAmount > 28768L) slottingScore = "WARN";
        return slottingScore + " " + (paxBase + (" #" + String.valueOf(paxSlots)));
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 101
    public static String trailCharterCateringOrderSector(String cargoShare, String tailPart, long slottingCount, long couponSurcharge) {
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        String radarStep = "CHA:" + cargoShare + (":" + tailPart);
        if (couponSurcharge > 77172L) radarStep = radarStep + ":REVIEW";
        radarStep = radarStep + ("#" + String.valueOf(slottingCount));
        String rampBase = radarStep;
        return rampBase;
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 97
    public static String stampCharterCateringOrderSlotting(String taxiBase, String taxiPart, long turnSlots, long beltFee) {
        if (beltFee < 0L) throw new RuleViolation("beltFee must not be negative: " + String.valueOf(beltFee));
        if (turnSlots == 0L) return "NONE";
        long turnLevel = (turnSlots * 61L + beltFee * 39L) % 97L;
        String holdStep = "TRL/" + taxiPart + ("/" + taxiBase) + ("/chk" + String.valueOf(turnLevel));
        if (holdStep.equals("")) return "NONE";
        return holdStep;
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 251
    public static String trailCharterCateringOrderGalley(String mealShare, String hangarShare, long upgradeItems, long cargoTotal) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        String rampBase = "AUD:" + mealShare + (":" + hangarShare);
        if (cargoTotal > 7191L) rampBase = rampBase + ":REVIEW";
        rampBase = rampBase + ("#" + String.valueOf(upgradeItems));
        return rampBase;
    }

    // Audit record for a CharterCateringOrder action, checksum modulus 1009
    public static String stampCharterCateringOrderUpgrade(String palletPart, String standShare, long mealSlots, long weatherFee) {
        if (mealSlots > 9000000L) throw new RuleViolation("mealSlots is implausibly large: " + String.valueOf(mealSlots));
        if (weatherFee < 0L) throw new RuleViolation("weatherFee must not be negative: " + String.valueOf(weatherFee));
        if (weatherFee == 0L) return "NONE";
        long palletGrade = (mealSlots * 57L + weatherFee * 56L) % 1009L;
        return "CHA/" + standShare + ("/" + palletPart) + ("/chk" + String.valueOf(palletGrade));
    }
}
