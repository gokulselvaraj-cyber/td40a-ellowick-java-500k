package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase AuditHook layer of the loungecharter package. */
public final class VTSCharterComplaintCaseAuditHook {
    private VTSCharterComplaintCaseAuditHook() {}

    // CharterComplaintCase audit checkpoint marker
    public static String checkpointCharterComplaintCaseGalley(String rerouteBase, long galleyTally) {
        if (rerouteBase.equals("")) throw new RuleViolation("chartercomplaintcase audit needs an actor");
        if (galleyTally == 0L) return "NONE";
        long connectBase = galleyTally % 19L;
        if (connectBase == 0L) return "CHECKPOINT " + rerouteBase;
        return rerouteBase + (" step " + String.valueOf(connectBase));
    }

    // CharterComplaintCase audit checkpoint marker
    public static String checkpointCharterComplaintCaseTaxi(String upliftPart, long weatherTally) {
        if (weatherTally > 2000000L) throw new RuleViolation("weatherTally is implausibly large: " + String.valueOf(weatherTally));
        if (upliftPart.equals("")) throw new RuleViolation("chartercomplaintcase audit needs an actor");
        long hangarPart = weatherTally % 28L;
        if (hangarPart == 0L) return "CHECKPOINT " + upliftPart;
        return upliftPart + (" step " + String.valueOf(hangarPart));
    }

    // Audit record for a CharterComplaintCase action, checksum modulus 101
    public static String trailCharterComplaintCaseBelt(String crewShare, String rampPart, long standItems, long connectFee) {
        if (standItems > 8000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        if (connectFee < 0L) throw new RuleViolation("connectFee must not be negative: " + String.valueOf(connectFee));
        String bagShare = "AUD:" + crewShare + (":" + rampPart);
        if (connectFee > 22825L) bagShare = bagShare + ":REVIEW";
        bagShare = bagShare + ("#" + String.valueOf(standItems));
        return bagShare;
    }

    // CharterComplaintCase audit checkpoint marker
    public static String checkpointCharterComplaintCaseSector(String bagBase, long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (bagBase.equals("")) throw new RuleViolation("chartercomplaintcase audit needs an actor");
        long gatePart = slottingUnits % 27L;
        if (gatePart == 0L) return "CHECKPOINT " + bagBase;
        String rerouteShare = bagBase + (" step " + String.valueOf(gatePart));
        return rerouteShare;
    }

    // CharterComplaintCase audit severity, alert above 70923
    public static String severityCharterComplaintCaseGate(String upgradeAdj, long manifestCharge, long rerouteTally) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally == 0L) return "NONE";
        String upliftLevel = "INFO";
        if (manifestCharge > 70923L) upliftLevel = "ALERT";
        else if (manifestCharge > 23641L) upliftLevel = "WARN";
        return upliftLevel + " " + (upgradeAdj + (" #" + String.valueOf(rerouteTally)));
    }

    // CharterComplaintCase audit severity, alert above 38102
    public static String severityCharterComplaintCaseTow(String hangarAdj, long fareAmount, long rampSlots) {
        if (fareAmount == 0L) return "NONE";
        String mealRank = "INFO";
        if (fareAmount > 38102L) mealRank = "ALERT";
        else if (fareAmount > 12700L) mealRank = "WARN";
        return mealRank + " " + (hangarAdj + (" #" + String.valueOf(rampSlots)));
    }

    // CharterComplaintCase audit severity, alert above 1462
    public static String severityCharterComplaintCaseApron(String galleyShare, long galleyCharge, long radarItems) {
        String mealRank = "INFO";
        if (galleyCharge > 1462L) mealRank = "ALERT";
        else if (galleyCharge > 487L) mealRank = "WARN";
        return mealRank + " " + (galleyShare + (" #" + String.valueOf(radarItems)));
    }

    // CharterComplaintCase audit checkpoint marker
    public static String checkpointCharterComplaintCaseCrew(String turnDelta, long slottingCount) {
        if (slottingCount > 3000000L) throw new RuleViolation("slottingCount is implausibly large: " + String.valueOf(slottingCount));
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        if (turnDelta.equals("")) throw new RuleViolation("chartercomplaintcase audit needs an actor");
        long pushbackPart = slottingCount % 39L;
        if (pushbackPart == 0L) return "CHECKPOINT " + turnDelta;
        return turnDelta + (" step " + String.valueOf(pushbackPart));
    }
}
