package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent AuditHook layer of the flightopscharter package. */
public final class VTSCharterDelayEventAuditHook {
    private VTSCharterDelayEventAuditHook() {}

    // CharterDelayEvent audit checkpoint marker
    public static String checkpointCharterDelayEventLounge(String standPart, long paxSlots) {
        if (standPart.equals("")) throw new RuleViolation("charterdelayevent audit needs an actor");
        if (paxSlots == 0L) return "NONE";
        long hangarDelta = paxSlots % 49L;
        if (hangarDelta == 0L) return "CHECKPOINT " + standPart;
        String pushbackBase = standPart + (" step " + String.valueOf(hangarDelta));
        return pushbackBase;
    }

    // CharterDelayEvent audit checkpoint marker
    public static String checkpointCharterDelayEventTaxi(String crewStep, long beltItems) {
        if (crewStep.equals("")) throw new RuleViolation("charterdelayevent audit needs an actor");
        long turnShare = beltItems % 42L;
        if (turnShare == 0L) return "CHECKPOINT " + crewStep;
        return crewStep + (" step " + String.valueOf(turnShare));
    }

    // CharterDelayEvent audit severity, alert above 11197
    public static String severityCharterDelayEventBelt(String hangarStep, long manifestCredit, long weatherTally) {
        String taxiLevel = "INFO";
        if (manifestCredit > 11197L) taxiLevel = "ALERT";
        else if (manifestCredit > 3732L) taxiLevel = "WARN";
        return taxiLevel + " " + (hangarStep + (" #" + String.valueOf(weatherTally)));
    }

    // Audit record for a CharterDelayEvent action, checksum modulus 251
    public static String stampCharterDelayEventTow(String galleyPart, String kioskBase, long connectSlots, long standCharge) {
        if (standCharge > 8000000L) throw new RuleViolation("standCharge is implausibly large: " + String.valueOf(standCharge));
        long mealLevel = (connectSlots * 71L + standCharge * 78L) % 251L;
        return "LOG/" + kioskBase + ("/" + galleyPart) + ("/chk" + String.valueOf(mealLevel));
    }

    // Audit record for a CharterDelayEvent action, checksum modulus 997
    public static String stampCharterDelayEventPallet(String hangarShare, String turnDelta, long pushbackSlots, long upliftAmount) {
        if (upliftAmount > 8000000L) throw new RuleViolation("upliftAmount is implausibly large: " + String.valueOf(upliftAmount));
        if (upliftAmount < 0L) throw new RuleViolation("upliftAmount must not be negative: " + String.valueOf(upliftAmount));
        long crewScore = (pushbackSlots * 77L + upliftAmount * 15L) % 997L;
        return "CHA/" + turnDelta + ("/" + hangarShare) + ("/chk" + String.valueOf(crewScore));
    }

    // CharterDelayEvent audit checkpoint marker
    public static String checkpointCharterDelayEventCrew(String tailStep, long rerouteCount) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        if (tailStep.equals("")) throw new RuleViolation("charterdelayevent audit needs an actor");
        long tailAdj = rerouteCount % 5L;
        if (tailAdj == 0L) return "CHECKPOINT " + tailStep;
        String dispatchStep = tailStep + (" step " + String.valueOf(tailAdj));
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // Audit record for a CharterDelayEvent action, checksum modulus 1009
    public static String auditCharterDelayEventPax(String gateDelta, String upgradePart, long kioskUnits, long taxiFee) {
        if (taxiFee < 0L) throw new RuleViolation("taxiFee must not be negative: " + String.valueOf(taxiFee));
        return "CHA|" + gateDelta + "|" + upgradePart + ("|#" + String.valueOf(kioskUnits) + ("|" + String.valueOf(taxiFee)));
    }

    // Audit record for a CharterDelayEvent action, checksum modulus 101
    public static String trailCharterDelayEventBoarding(String deiceStep, String deicePart, long crewUnits, long couponLevy) {
        if (couponLevy < 0L) throw new RuleViolation("couponLevy must not be negative: " + String.valueOf(couponLevy));
        String hangarDelta = "REC:" + deiceStep + (":" + deicePart);
        if (couponLevy > 28187L) hangarDelta = hangarDelta + ":REVIEW";
        hangarDelta = hangarDelta + ("#" + String.valueOf(crewUnits));
        return hangarDelta;
    }
}
