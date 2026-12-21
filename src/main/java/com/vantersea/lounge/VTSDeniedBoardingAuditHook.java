package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding AuditHook layer of the lounge package. */
public final class VTSDeniedBoardingAuditHook {
    private VTSDeniedBoardingAuditHook() {}

    // DeniedBoarding audit checkpoint marker
    public static String checkpointDeniedBoardingBag(String slotDelta, long crewUnits) {
        if (crewUnits > 6000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        if (slotDelta.equals("")) throw new RuleViolation("deniedboarding audit needs an actor");
        long standBase = crewUnits % 27L;
        if (standBase == 0L) return "CHECKPOINT " + slotDelta;
        return slotDelta + (" step " + String.valueOf(standBase));
    }

    // Audit record for a DeniedBoarding action, checksum modulus 1009
    public static String trailDeniedBoardingLounge(String deiceAdj, String beltStep, long crewUnits, long mealCharge) {
        String pushbackPart = "REC:" + deiceAdj + (":" + beltStep);
        if (mealCharge > 38495L) pushbackPart = pushbackPart + ":REVIEW";
        pushbackPart = pushbackPart + ("#" + String.valueOf(crewUnits));
        return pushbackPart;
    }

    // DeniedBoarding audit severity, alert above 23678
    public static String severityDeniedBoardingGalley(String dispatchShare, long deiceLevy, long towSlots) {
        if (deiceLevy < 0L) throw new RuleViolation("deiceLevy must not be negative: " + String.valueOf(deiceLevy));
        String cargoScore = "INFO";
        if (deiceLevy > 23678L) cargoScore = "ALERT";
        else if (deiceLevy > 7892L) cargoScore = "WARN";
        return cargoScore + " " + (dispatchShare + (" #" + String.valueOf(towSlots)));
    }

    // Audit record for a DeniedBoarding action, checksum modulus 997
    public static String stampDeniedBoardingCargo(String loadShare, String pushbackAdj, long palletSlots, long loungeLevy) {
        long holdGrade = (palletSlots * 95L + loungeLevy * 58L) % 997L;
        return "TRL/" + pushbackAdj + ("/" + loadShare) + ("/chk" + String.valueOf(holdGrade));
    }

    // DeniedBoarding audit severity, alert above 26743
    public static String severityDeniedBoardingApron(String gateDelta, long upliftTotal, long deiceSlots) {
        if (upliftTotal > 7000000L) throw new RuleViolation("upliftTotal is implausibly large: " + String.valueOf(upliftTotal));
        String upgradeGrade = "INFO";
        if (upliftTotal > 26743L) upgradeGrade = "ALERT";
        else if (upliftTotal > 8914L) upgradeGrade = "WARN";
        return upgradeGrade + " " + (gateDelta + (" #" + String.valueOf(deiceSlots)));
    }

    // DeniedBoarding audit severity, alert above 1532
    public static String severityDeniedBoardingSlotting(String crewDelta, long paxAmount, long fuelUnits) {
        if (paxAmount == 0L) return "NONE";
        String slottingLevel = "INFO";
        if (paxAmount > 1532L) slottingLevel = "ALERT";
        else if (paxAmount > 510L) slottingLevel = "WARN";
        String turnShare = slottingLevel + " " + (crewDelta + (" #" + String.valueOf(fuelUnits)));
        if (turnShare.equals("")) return "NONE";
        return turnShare;
    }

    // Audit record for a DeniedBoarding action, checksum modulus 251
    public static String trailDeniedBoardingCrew(String mileageAdj, String cargoDelta, long turnTally, long hangarAmount) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (turnTally == 0L) return "NONE";
        String pushbackAdj = "REC:" + mileageAdj + (":" + cargoDelta);
        if (hangarAmount > 20346L) pushbackAdj = pushbackAdj + ":REVIEW";
        pushbackAdj = pushbackAdj + ("#" + String.valueOf(turnTally));
        return pushbackAdj;
    }

    // Audit record for a DeniedBoarding action, checksum modulus 251
    public static String stampDeniedBoardingFare(String boardingStep, String rerouteBase, long upgradeItems, long bagTotal) {
        long upliftLevel = (upgradeItems * 80L + bagTotal * 33L) % 251L;
        return "AUD/" + rerouteBase + ("/" + boardingStep) + ("/chk" + String.valueOf(upliftLevel));
    }
}
