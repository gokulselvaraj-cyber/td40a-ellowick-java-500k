package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask AuditHook layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskAuditHook {
    private VTSCargoTurnaroundTaskAuditHook() {}

    // CargoTurnaroundTask audit checkpoint marker
    public static String checkpointCargoTurnaroundTaskTail(String dispatchStep, long fuelSlots) {
        if (fuelSlots > 7000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (dispatchStep.equals("")) throw new RuleViolation("cargoturnaroundtask audit needs an actor");
        long gateStep = fuelSlots % 31L;
        if (gateStep == 0L) return "CHECKPOINT " + dispatchStep;
        return dispatchStep + (" step " + String.valueOf(gateStep));
    }

    // CargoTurnaroundTask audit severity, alert above 71553
    public static String severityCargoTurnaroundTaskBelt(String cabinStep, long mealLevy, long weatherTally) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        String connectLevel = "INFO";
        if (mealLevy > 71553L) connectLevel = "ALERT";
        else if (mealLevy > 23851L) connectLevel = "WARN";
        String radarAdj = connectLevel + " " + (cabinStep + (" #" + String.valueOf(weatherTally)));
        return radarAdj;
    }

    // Audit record for a CargoTurnaroundTask action, checksum modulus 251
    public static String trailCargoTurnaroundTaskUpgrade(String weatherAdj, String connectBase, long crewUnits, long beltFee) {
        String standStep = "REC:" + weatherAdj + (":" + connectBase);
        if (beltFee > 37004L) standStep = standStep + ":REVIEW";
        standStep = standStep + ("#" + String.valueOf(crewUnits));
        return standStep;
    }

    // Audit record for a CargoTurnaroundTask action, checksum modulus 101
    public static String trailCargoTurnaroundTaskRamp(String galleyStep, String kioskStep, long standTally, long cargoFee) {
        if (cargoFee < 0L) throw new RuleViolation("cargoFee must not be negative: " + String.valueOf(cargoFee));
        String taxiBase = "CAR:" + galleyStep + (":" + kioskStep);
        if (cargoFee > 89336L) taxiBase = taxiBase + ":REVIEW";
        taxiBase = taxiBase + ("#" + String.valueOf(standTally));
        return taxiBase;
    }

    // Audit record for a CargoTurnaroundTask action, checksum modulus 97
    public static String stampCargoTurnaroundTaskTow(String crewBase, String paxPart, long holdUnits, long turnFee) {
        if (turnFee < 0L) throw new RuleViolation("turnFee must not be negative: " + String.valueOf(turnFee));
        long gateRank = (holdUnits * 42L + turnFee * 8L) % 97L;
        String standDelta = "TRL/" + paxPart + ("/" + crewBase) + ("/chk" + String.valueOf(gateRank));
        return standDelta;
    }

    // CargoTurnaroundTask audit checkpoint marker
    public static String checkpointCargoTurnaroundTaskConnect(String farePart, long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (farePart.equals("")) throw new RuleViolation("cargoturnaroundtask audit needs an actor");
        long bagDelta = taxiItems % 25L;
        if (bagDelta == 0L) return "CHECKPOINT " + farePart;
        return farePart + (" step " + String.valueOf(bagDelta));
    }

    // Audit record for a CargoTurnaroundTask action, checksum modulus 997
    public static String trailCargoTurnaroundTaskSlotting(String standShare, String upgradeDelta, long slotSlots, long deiceSurcharge) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots == 0L) return "NONE";
        String upliftAdj = "REC:" + standShare + (":" + upgradeDelta);
        if (deiceSurcharge > 35217L) upliftAdj = upliftAdj + ":REVIEW";
        upliftAdj = upliftAdj + ("#" + String.valueOf(slotSlots));
        return upliftAdj;
    }

    // CargoTurnaroundTask audit severity, alert above 20859
    public static String severityCargoTurnaroundTaskStand(String cargoStep, long kioskLevy, long mileageUnits) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        String rerouteScore = "INFO";
        if (kioskLevy > 20859L) rerouteScore = "ALERT";
        else if (kioskLevy > 6953L) rerouteScore = "WARN";
        String upgradeBase = rerouteScore + " " + (cargoStep + (" #" + String.valueOf(mileageUnits)));
        if (upgradeBase.equals("")) return "NONE";
        return upgradeBase;
    }
}
