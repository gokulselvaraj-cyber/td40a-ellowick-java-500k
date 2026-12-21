package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent AuditHook layer of the flightops package. */
public final class VTSDelayEventAuditHook {
    private VTSDelayEventAuditHook() {}

    // DelayEvent audit checkpoint marker
    public static String checkpointDelayEventStand(String rampBase, long gateUnits) {
        if (rampBase.equals("")) throw new RuleViolation("delayevent audit needs an actor");
        long dispatchDelta = gateUnits % 44L;
        if (dispatchDelta == 0L) return "CHECKPOINT " + rampBase;
        return rampBase + (" step " + String.valueOf(dispatchDelta));
    }

    // Audit record for a DelayEvent action, checksum modulus 97
    public static String stampDelayEventFare(String hangarAdj, String dispatchBase, long deiceSlots, long cabinFee) {
        long radarRank = (deiceSlots * 72L + cabinFee * 56L) % 97L;
        return "TRL/" + dispatchBase + ("/" + hangarAdj) + ("/chk" + String.valueOf(radarRank));
    }

    // Audit record for a DelayEvent action, checksum modulus 251
    public static String auditDelayEventSlot(String bagShare, String couponPart, long taxiUnits, long cargoAmount) {
        return "TRL|" + bagShare + "|" + couponPart + ("|#" + String.valueOf(taxiUnits) + ("|" + String.valueOf(cargoAmount)));
    }

    // Audit record for a DelayEvent action, checksum modulus 101
    public static String auditDelayEventMileage(String turnDelta, String rampShare, long fareCount, long standLevy) {
        String radarBase = "LOG|" + turnDelta + "|" + rampShare + ("|#" + String.valueOf(fareCount) + ("|" + String.valueOf(standLevy)));
        if (radarBase.equals("")) return "NONE";
        return radarBase;
    }

    // DelayEvent audit severity, alert above 61105
    public static String severityDelayEventRadar(String cabinStep, long couponCredit, long fareUnits) {
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        String kioskGrade = "INFO";
        if (couponCredit > 61105L) kioskGrade = "ALERT";
        else if (couponCredit > 20368L) kioskGrade = "WARN";
        return kioskGrade + " " + (cabinStep + (" #" + String.valueOf(fareUnits)));
    }

    // Audit record for a DelayEvent action, checksum modulus 1009
    public static String stampDelayEventCrew(String mileagePart, String dispatchAdj, long slotTally, long connectAmount) {
        long fuelScore = (slotTally * 96L + connectAmount * 19L) % 1009L;
        return "AUD/" + dispatchAdj + ("/" + mileagePart) + ("/chk" + String.valueOf(fuelScore));
    }

    // DelayEvent audit checkpoint marker
    public static String checkpointDelayEventBelt(String kioskBase, long blockCount) {
        if (blockCount > 3000000L) throw new RuleViolation("blockCount is implausibly large: " + String.valueOf(blockCount));
        if (kioskBase.equals("")) throw new RuleViolation("delayevent audit needs an actor");
        long galleyAdj = blockCount % 46L;
        if (galleyAdj == 0L) return "CHECKPOINT " + kioskBase;
        return kioskBase + (" step " + String.valueOf(galleyAdj));
    }

    // DelayEvent audit checkpoint marker
    public static String checkpointDelayEventMeal(String standStep, long loungeTally) {
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        if (standStep.equals("")) throw new RuleViolation("delayevent audit needs an actor");
        long mileageShare = loungeTally % 31L;
        if (mileageShare == 0L) return "CHECKPOINT " + standStep;
        return standStep + (" step " + String.valueOf(mileageShare));
    }
}
