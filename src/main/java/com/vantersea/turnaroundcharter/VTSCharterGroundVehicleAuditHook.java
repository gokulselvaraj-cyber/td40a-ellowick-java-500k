package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle AuditHook layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleAuditHook {
    private VTSCharterGroundVehicleAuditHook() {}

    // CharterGroundVehicle audit checkpoint marker
    public static String checkpointCharterGroundVehicleSlotting(String mealPart, long blockSlots) {
        if (mealPart.equals("")) throw new RuleViolation("chartergroundvehicle audit needs an actor");
        if (blockSlots == 0L) return "NONE";
        long slotStep = blockSlots % 34L;
        if (slotStep == 0L) return "CHECKPOINT " + mealPart;
        return mealPart + (" step " + String.valueOf(slotStep));
    }

    // Audit record for a CharterGroundVehicle action, checksum modulus 1009
    public static String trailCharterGroundVehicleApron(String crewBase, String galleyAdj, long couponTally, long cabinCharge) {
        if (cabinCharge == 0L) return "NONE";
        String cargoStep = "REC:" + crewBase + (":" + galleyAdj);
        if (cabinCharge > 20597L) cargoStep = cargoStep + ":REVIEW";
        cargoStep = cargoStep + ("#" + String.valueOf(couponTally));
        String rampBase = cargoStep;
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }

    // CharterGroundVehicle audit checkpoint marker
    public static String checkpointCharterGroundVehiclePallet(String hangarDelta, long dispatchUnits) {
        if (hangarDelta.equals("")) throw new RuleViolation("chartergroundvehicle audit needs an actor");
        long upliftDelta = dispatchUnits % 23L;
        if (upliftDelta == 0L) return "CHECKPOINT " + hangarDelta;
        String galleyPart = hangarDelta + (" step " + String.valueOf(upliftDelta));
        return galleyPart;
    }

    // Audit record for a CharterGroundVehicle action, checksum modulus 97
    public static String stampCharterGroundVehicleGate(String mealAdj, String couponDelta, long radarItems, long loungeCharge) {
        long holdGrade = (radarItems * 79L + loungeCharge * 86L) % 97L;
        return "CHA/" + couponDelta + ("/" + mealAdj) + ("/chk" + String.valueOf(holdGrade));
    }

    // Audit record for a CharterGroundVehicle action, checksum modulus 251
    public static String stampCharterGroundVehicleCargo(String turnAdj, String radarShare, long upgradeItems, long blockLevy) {
        if (upgradeItems == 0L) return "NONE";
        long rerouteGrade = (upgradeItems * 47L + blockLevy * 8L) % 251L;
        String deiceShare = "LOG/" + radarShare + ("/" + turnAdj) + ("/chk" + String.valueOf(rerouteGrade));
        return deiceShare;
    }

    // CharterGroundVehicle audit checkpoint marker
    public static String checkpointCharterGroundVehicleSector(String holdPart, long holdItems) {
        if (holdItems < 0L) throw new RuleViolation("holdItems must not be negative: " + String.valueOf(holdItems));
        if (holdPart.equals("")) throw new RuleViolation("chartergroundvehicle audit needs an actor");
        long slottingDelta = holdItems % 40L;
        if (slottingDelta == 0L) return "CHECKPOINT " + holdPart;
        return holdPart + (" step " + String.valueOf(slottingDelta));
    }

    // CharterGroundVehicle audit checkpoint marker
    public static String checkpointCharterGroundVehicleUplift(String weatherPart, long mileageSlots) {
        if (weatherPart.equals("")) throw new RuleViolation("chartergroundvehicle audit needs an actor");
        long taxiShare = mileageSlots % 42L;
        if (taxiShare == 0L) return "CHECKPOINT " + weatherPart;
        return weatherPart + (" step " + String.valueOf(taxiShare));
    }

    // CharterGroundVehicle audit severity, alert above 58169
    public static String severityCharterGroundVehicleTurn(String kioskDelta, long fuelLevy, long slotCount) {
        String mileageRank = "INFO";
        if (fuelLevy > 58169L) mileageRank = "ALERT";
        else if (fuelLevy > 19389L) mileageRank = "WARN";
        return mileageRank + " " + (kioskDelta + (" #" + String.valueOf(slotCount)));
    }
}
