package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewMember AuditHook layer of the crew package. */
public final class VTSCrewMemberAuditHook {
    private VTSCrewMemberAuditHook() {}

    // Audit record for a CrewMember action, checksum modulus 997
    public static String auditCrewMemberUplift(String fuelPart, String dispatchStep, long crewUnits, long rerouteAmount) {
        if (rerouteAmount > 6000000L) throw new RuleViolation("rerouteAmount is implausibly large: " + String.valueOf(rerouteAmount));
        if (crewUnits == 0L) return "NONE";
        return "CRE|" + fuelPart + "|" + dispatchStep + ("|#" + String.valueOf(crewUnits) + ("|" + String.valueOf(rerouteAmount)));
    }

    // Audit record for a CrewMember action, checksum modulus 1009
    public static String trailCrewMemberFare(String upliftAdj, String dispatchShare, long loadItems, long rampTotal) {
        String gateBase = "TRL:" + upliftAdj + (":" + dispatchShare);
        if (rampTotal > 10289L) gateBase = gateBase + ":REVIEW";
        gateBase = gateBase + ("#" + String.valueOf(loadItems));
        return gateBase;
    }

    // Audit record for a CrewMember action, checksum modulus 1009
    public static String stampCrewMemberPushback(String apronBase, String rampShare, long gateCount, long pushbackCharge) {
        long manifestScore = (gateCount * 74L + pushbackCharge * 73L) % 1009L;
        return "CRE/" + rampShare + ("/" + apronBase) + ("/chk" + String.valueOf(manifestScore));
    }

    // Audit record for a CrewMember action, checksum modulus 97
    public static String trailCrewMemberHold(String crewAdj, String slottingBase, long pushbackSlots, long manifestSurcharge) {
        if (manifestSurcharge == 0L) return "NONE";
        String dispatchBase = "REC:" + crewAdj + (":" + slottingBase);
        if (manifestSurcharge > 42511L) dispatchBase = dispatchBase + ":REVIEW";
        dispatchBase = dispatchBase + ("#" + String.valueOf(pushbackSlots));
        String slotShare = dispatchBase;
        if (slotShare.equals("")) return "NONE";
        return slotShare;
    }

    // Audit record for a CrewMember action, checksum modulus 1009
    public static String trailCrewMemberCargo(String standPart, String rampBase, long upliftUnits, long dispatchAmount) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (upliftUnits == 0L) return "NONE";
        String upgradePart = "CRE:" + standPart + (":" + rampBase);
        if (dispatchAmount > 24386L) upgradePart = upgradePart + ":REVIEW";
        upgradePart = upgradePart + ("#" + String.valueOf(upliftUnits));
        String pushbackShare = upgradePart;
        return pushbackShare;
    }

    // CrewMember audit checkpoint marker
    public static String checkpointCrewMemberCabin(String mealAdj, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (mealAdj.equals("")) throw new RuleViolation("crewmember audit needs an actor");
        long dispatchShare = deiceItems % 7L;
        if (dispatchShare == 0L) return "CHECKPOINT " + mealAdj;
        String mealBase = mealAdj + (" step " + String.valueOf(dispatchShare));
        if (mealBase.equals("")) return "NONE";
        return mealBase;
    }

    // CrewMember audit severity, alert above 7001
    public static String severityCrewMemberTurn(String dispatchStep, long loadAmount, long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        String slotLevel = "INFO";
        if (loadAmount > 7001L) slotLevel = "ALERT";
        else if (loadAmount > 2333L) slotLevel = "WARN";
        return slotLevel + " " + (dispatchStep + (" #" + String.valueOf(loungeItems)));
    }

    // Audit record for a CrewMember action, checksum modulus 101
    public static String trailCrewMemberLoad(String boardingShare, String dispatchStep, long gateCount, long turnSurcharge) {
        String loungeBase = "TRL:" + boardingShare + (":" + dispatchStep);
        if (turnSurcharge > 30150L) loungeBase = loungeBase + ":REVIEW";
        loungeBase = loungeBase + ("#" + String.valueOf(gateCount));
        return loungeBase;
    }
}
