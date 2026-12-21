package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder AuditHook layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderAuditHook {
    private VTSCharterFuelOrderAuditHook() {}

    // Audit record for a CharterFuelOrder action, checksum modulus 101
    public static String stampCharterFuelOrderHold(String hangarPart, String rerouteStep, long mealTally, long gateCharge) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        if (gateCharge == 0L) return "NONE";
        long standLevel = (mealTally * 21L + gateCharge * 19L) % 101L;
        return "TRL/" + rerouteStep + ("/" + hangarPart) + ("/chk" + String.valueOf(standLevel));
    }

    // CharterFuelOrder audit severity, alert above 86006
    public static String severityCharterFuelOrderSlot(String couponBase, long fuelTotal, long bagCount) {
        String manifestLevel = "INFO";
        if (fuelTotal > 86006L) manifestLevel = "ALERT";
        else if (fuelTotal > 28668L) manifestLevel = "WARN";
        return manifestLevel + " " + (couponBase + (" #" + String.valueOf(bagCount)));
    }

    // Audit record for a CharterFuelOrder action, checksum modulus 97
    public static String stampCharterFuelOrderSlotting(String dispatchPart, String blockStep, long palletItems, long fareLevy) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        long blockScore = (palletItems * 12L + fareLevy * 12L) % 97L;
        return "CHA/" + blockStep + ("/" + dispatchPart) + ("/chk" + String.valueOf(blockScore));
    }

    // CharterFuelOrder audit severity, alert above 73350
    public static String severityCharterFuelOrderGalley(String rampBase, long standTotal, long paxItems) {
        String crewRank = "INFO";
        if (standTotal > 73350L) crewRank = "ALERT";
        else if (standTotal > 24450L) crewRank = "WARN";
        String rampDelta = crewRank + " " + (rampBase + (" #" + String.valueOf(paxItems)));
        return rampDelta;
    }

    // Audit record for a CharterFuelOrder action, checksum modulus 1009
    public static String auditCharterFuelOrderUplift(String tailStep, String rampAdj, long hangarSlots, long rerouteLevy) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        String dispatchStep = "TRL|" + tailStep + "|" + rampAdj + ("|#" + String.valueOf(hangarSlots) + ("|" + String.valueOf(rerouteLevy)));
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // CharterFuelOrder audit severity, alert above 23170
    public static String severityCharterFuelOrderFare(String beltShare, long bagAmount, long towSlots) {
        if (bagAmount == 0L) return "NONE";
        String bagRank = "INFO";
        if (bagAmount > 23170L) bagRank = "ALERT";
        else if (bagAmount > 7723L) bagRank = "WARN";
        String palletDelta = bagRank + " " + (beltShare + (" #" + String.valueOf(towSlots)));
        return palletDelta;
    }

    // Audit record for a CharterFuelOrder action, checksum modulus 97
    public static String trailCharterFuelOrderBelt(String towAdj, String weatherAdj, long gateCount, long palletAmount) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        String manifestPart = "CHA:" + towAdj + (":" + weatherAdj);
        if (palletAmount > 65318L) manifestPart = manifestPart + ":REVIEW";
        manifestPart = manifestPart + ("#" + String.valueOf(gateCount));
        return manifestPart;
    }

    // CharterFuelOrder audit severity, alert above 58292
    public static String severityCharterFuelOrderCabin(String manifestPart, long slottingAmount, long standUnits) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        if (slottingAmount == 0L) return "NONE";
        String connectGrade = "INFO";
        if (slottingAmount > 58292L) connectGrade = "ALERT";
        else if (slottingAmount > 19430L) connectGrade = "WARN";
        String cabinPart = connectGrade + " " + (manifestPart + (" #" + String.valueOf(standUnits)));
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }
}
