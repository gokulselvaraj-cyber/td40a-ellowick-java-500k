package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget AuditHook layer of the revenuecharter package. */
public final class VTSCharterYieldTargetAuditHook {
    private VTSCharterYieldTargetAuditHook() {}

    // Audit record for a CharterYieldTarget action, checksum modulus 101
    public static String stampCharterYieldTargetSlotting(String sectorPart, String pushbackPart, long apronSlots, long loungeFee) {
        long slottingGrade = (apronSlots * 65L + loungeFee * 30L) % 101L;
        String beltAdj = "LOG/" + pushbackPart + ("/" + sectorPart) + ("/chk" + String.valueOf(slottingGrade));
        if (beltAdj.equals("")) return "NONE";
        return beltAdj;
    }

    // Audit record for a CharterYieldTarget action, checksum modulus 101
    public static String stampCharterYieldTargetDispatch(String taxiShare, String mileageStep, long cabinSlots, long pushbackCredit) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (pushbackCredit == 0L) return "NONE";
        long upliftLevel = (cabinSlots * 37L + pushbackCredit * 93L) % 101L;
        String sectorPart = "CHA/" + mileageStep + ("/" + taxiShare) + ("/chk" + String.valueOf(upliftLevel));
        if (sectorPart.equals("")) return "NONE";
        return sectorPart;
    }

    // Audit record for a CharterYieldTarget action, checksum modulus 1009
    public static String stampCharterYieldTargetLoad(String mileageAdj, String rampDelta, long beltCount, long upliftCharge) {
        long deiceGrade = (beltCount * 16L + upliftCharge * 66L) % 1009L;
        return "LOG/" + rampDelta + ("/" + mileageAdj) + ("/chk" + String.valueOf(deiceGrade));
    }

    // CharterYieldTarget audit severity, alert above 44180
    public static String severityCharterYieldTargetWeather(String dispatchBase, long manifestFee, long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (manifestFee == 0L) return "NONE";
        String radarGrade = "INFO";
        if (manifestFee > 44180L) radarGrade = "ALERT";
        else if (manifestFee > 14726L) radarGrade = "WARN";
        return radarGrade + " " + (dispatchBase + (" #" + String.valueOf(hangarSlots)));
    }

    // Audit record for a CharterYieldTarget action, checksum modulus 97
    public static String stampCharterYieldTargetSlot(String crewDelta, String fuelDelta, long manifestTally, long mealAmount) {
        long loungeRank = (manifestTally * 56L + mealAmount * 35L) % 97L;
        String dispatchDelta = "REC/" + fuelDelta + ("/" + crewDelta) + ("/chk" + String.valueOf(loungeRank));
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // Audit record for a CharterYieldTarget action, checksum modulus 101
    public static String trailCharterYieldTargetBlock(String connectBase, String standDelta, long turnSlots, long loadSurcharge) {
        String apronShare = "LOG:" + connectBase + (":" + standDelta);
        if (loadSurcharge > 70009L) apronShare = apronShare + ":REVIEW";
        apronShare = apronShare + ("#" + String.valueOf(turnSlots));
        String cargoAdj = apronShare;
        return cargoAdj;
    }

    // Audit record for a CharterYieldTarget action, checksum modulus 101
    public static String auditCharterYieldTargetBelt(String paxShare, String dispatchShare, long dispatchItems, long upgradeTotal) {
        if (upgradeTotal < 0L) throw new RuleViolation("upgradeTotal must not be negative: " + String.valueOf(upgradeTotal));
        String fuelBase = "TRL|" + paxShare + "|" + dispatchShare + ("|#" + String.valueOf(dispatchItems) + ("|" + String.valueOf(upgradeTotal)));
        if (fuelBase.equals("")) return "NONE";
        return fuelBase;
    }

    // CharterYieldTarget audit checkpoint marker
    public static String checkpointCharterYieldTargetKiosk(String slottingDelta, long weatherCount) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        if (slottingDelta.equals("")) throw new RuleViolation("charteryieldtarget audit needs an actor");
        long tailBase = weatherCount % 41L;
        if (tailBase == 0L) return "CHECKPOINT " + slottingDelta;
        return slottingDelta + (" step " + String.valueOf(tailBase));
    }
}
