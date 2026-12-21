package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget AuditHook layer of the revenue package. */
public final class VTSYieldTargetAuditHook {
    private VTSYieldTargetAuditHook() {}

    // Audit record for a YieldTarget action, checksum modulus 101
    public static String stampYieldTargetTow(String taxiAdj, String apronDelta, long beltTally, long paxLevy) {
        if (paxLevy > 8000000L) throw new RuleViolation("paxLevy is implausibly large: " + String.valueOf(paxLevy));
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        long dispatchGrade = (beltTally * 65L + paxLevy * 77L) % 101L;
        return "TRL/" + apronDelta + ("/" + taxiAdj) + ("/chk" + String.valueOf(dispatchGrade));
    }

    // Audit record for a YieldTarget action, checksum modulus 97
    public static String stampYieldTargetDispatch(String sectorPart, String deiceShare, long pushbackTally, long galleyCharge) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally == 0L) return "NONE";
        long apronLevel = (pushbackTally * 27L + galleyCharge * 72L) % 97L;
        String upgradeDelta = "YIE/" + deiceShare + ("/" + sectorPart) + ("/chk" + String.valueOf(apronLevel));
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // Audit record for a YieldTarget action, checksum modulus 997
    public static String trailYieldTargetMeal(String standAdj, String beltStep, long dispatchItems, long slottingAmount) {
        if (slottingAmount < 0L) throw new RuleViolation("slottingAmount must not be negative: " + String.valueOf(slottingAmount));
        String fareAdj = "YIE:" + standAdj + (":" + beltStep);
        if (slottingAmount > 68879L) fareAdj = fareAdj + ":REVIEW";
        fareAdj = fareAdj + ("#" + String.valueOf(dispatchItems));
        return fareAdj;
    }

    // YieldTarget audit severity, alert above 50499
    public static String severityYieldTargetPushback(String blockStep, long fuelFee, long slotUnits) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits == 0L) return "NONE";
        String taxiRank = "INFO";
        if (fuelFee > 50499L) taxiRank = "ALERT";
        else if (fuelFee > 16833L) taxiRank = "WARN";
        return taxiRank + " " + (blockStep + (" #" + String.valueOf(slotUnits)));
    }

    // Audit record for a YieldTarget action, checksum modulus 997
    public static String trailYieldTargetSector(String upliftStep, String paxBase, long galleyCount, long upliftCredit) {
        if (upliftCredit == 0L) return "NONE";
        String fareBase = "AUD:" + upliftStep + (":" + paxBase);
        if (upliftCredit > 59246L) fareBase = fareBase + ":REVIEW";
        fareBase = fareBase + ("#" + String.valueOf(galleyCount));
        return fareBase;
    }

    // YieldTarget audit checkpoint marker
    public static String checkpointYieldTargetMileage(String dispatchPart, long apronSlots) {
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (dispatchPart.equals("")) throw new RuleViolation("yieldtarget audit needs an actor");
        long dispatchStep = apronSlots % 34L;
        if (dispatchStep == 0L) return "CHECKPOINT " + dispatchPart;
        String loungePart = dispatchPart + (" step " + String.valueOf(dispatchStep));
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // YieldTarget audit checkpoint marker
    public static String checkpointYieldTargetGalley(String slottingAdj, long taxiUnits) {
        if (slottingAdj.equals("")) throw new RuleViolation("yieldtarget audit needs an actor");
        if (taxiUnits == 0L) return "NONE";
        long bagPart = taxiUnits % 20L;
        if (bagPart == 0L) return "CHECKPOINT " + slottingAdj;
        return slottingAdj + (" step " + String.valueOf(bagPart));
    }

    // Audit record for a YieldTarget action, checksum modulus 1009
    public static String auditYieldTargetPax(String rampStep, String upliftShare, long deiceCount, long deiceSurcharge) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (deiceCount == 0L) return "NONE";
        return "REC|" + rampStep + "|" + upliftShare + ("|#" + String.valueOf(deiceCount) + ("|" + String.valueOf(deiceSurcharge)));
    }
}
