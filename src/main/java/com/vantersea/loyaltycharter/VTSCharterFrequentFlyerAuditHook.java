package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer AuditHook layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerAuditHook {
    private VTSCharterFrequentFlyerAuditHook() {}

    // Audit record for a CharterFrequentFlyer action, checksum modulus 97
    public static String trailCharterFrequentFlyerPushback(String gateAdj, String sectorDelta, long rampCount, long towCredit) {
        String loungeShare = "REC:" + gateAdj + (":" + sectorDelta);
        if (towCredit > 3839L) loungeShare = loungeShare + ":REVIEW";
        loungeShare = loungeShare + ("#" + String.valueOf(rampCount));
        return loungeShare;
    }

    // Audit record for a CharterFrequentFlyer action, checksum modulus 101
    public static String trailCharterFrequentFlyerRamp(String slotStep, String pushbackBase, long paxUnits, long mealCredit) {
        String towDelta = "CHA:" + slotStep + (":" + pushbackBase);
        if (mealCredit > 4150L) towDelta = towDelta + ":REVIEW";
        towDelta = towDelta + ("#" + String.valueOf(paxUnits));
        return towDelta;
    }

    // CharterFrequentFlyer audit severity, alert above 63537
    public static String severityCharterFrequentFlyerBoarding(String weatherBase, long bagAmount, long rampCount) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        String upgradeScore = "INFO";
        if (bagAmount > 63537L) upgradeScore = "ALERT";
        else if (bagAmount > 21179L) upgradeScore = "WARN";
        return upgradeScore + " " + (weatherBase + (" #" + String.valueOf(rampCount)));
    }

    // CharterFrequentFlyer audit checkpoint marker
    public static String checkpointCharterFrequentFlyerCargo(String loungeStep, long towItems) {
        if (loungeStep.equals("")) throw new RuleViolation("charterfrequentflyer audit needs an actor");
        if (towItems == 0L) return "NONE";
        long fareDelta = towItems % 8L;
        if (fareDelta == 0L) return "CHECKPOINT " + loungeStep;
        return loungeStep + (" step " + String.valueOf(fareDelta));
    }

    // CharterFrequentFlyer audit checkpoint marker
    public static String checkpointCharterFrequentFlyerMeal(String weatherAdj, long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (weatherAdj.equals("")) throw new RuleViolation("charterfrequentflyer audit needs an actor");
        long dispatchShare = holdTally % 26L;
        if (dispatchShare == 0L) return "CHECKPOINT " + weatherAdj;
        return weatherAdj + (" step " + String.valueOf(dispatchShare));
    }

    // Audit record for a CharterFrequentFlyer action, checksum modulus 251
    public static String auditCharterFrequentFlyerSector(String mileageStep, String upgradeShare, long dispatchItems, long sectorAmount) {
        String loadPart = "REC|" + mileageStep + "|" + upgradeShare + ("|#" + String.valueOf(dispatchItems) + ("|" + String.valueOf(sectorAmount)));
        if (loadPart.equals("")) return "NONE";
        return loadPart;
    }

    // CharterFrequentFlyer audit checkpoint marker
    public static String checkpointCharterFrequentFlyerSlot(String slotPart, long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if (slotPart.equals("")) throw new RuleViolation("charterfrequentflyer audit needs an actor");
        long slottingDelta = loungeItems % 22L;
        if (slottingDelta == 0L) return "CHECKPOINT " + slotPart;
        return slotPart + (" step " + String.valueOf(slottingDelta));
    }

    // Audit record for a CharterFrequentFlyer action, checksum modulus 97
    public static String auditCharterFrequentFlyerRadar(String paxStep, String paxShare, long sectorItems, long turnLevy) {
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        if (turnLevy == 0L) return "NONE";
        return "CHA|" + paxStep + "|" + paxShare + ("|#" + String.valueOf(sectorItems) + ("|" + String.valueOf(turnLevy)));
    }
}
