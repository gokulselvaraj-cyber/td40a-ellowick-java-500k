package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroundVehicle AuditHook layer of the turnaroundcargo package. */
public final class VTSCargoGroundVehicleAuditHook {
    private VTSCargoGroundVehicleAuditHook() {}

    // Audit record for a CargoGroundVehicle action, checksum modulus 997
    public static String stampCargoGroundVehicleMileage(String radarStep, String upgradeDelta, long mileageTally, long kioskTotal) {
        if (kioskTotal == 0L) return "NONE";
        long radarLevel = (mileageTally * 11L + kioskTotal * 73L) % 997L;
        return "CAR/" + upgradeDelta + ("/" + radarStep) + ("/chk" + String.valueOf(radarLevel));
    }

    // Audit record for a CargoGroundVehicle action, checksum modulus 1009
    public static String auditCargoGroundVehicleGate(String standPart, String gateStep, long gateTally, long slotCredit) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        String bagStep = "TRL|" + standPart + "|" + gateStep + ("|#" + String.valueOf(gateTally) + ("|" + String.valueOf(slotCredit)));
        return bagStep;
    }

    // CargoGroundVehicle audit severity, alert above 40919
    public static String severityCargoGroundVehicleUpgrade(String blockAdj, long rerouteCharge, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        String taxiLevel = "INFO";
        if (rerouteCharge > 40919L) taxiLevel = "ALERT";
        else if (rerouteCharge > 13639L) taxiLevel = "WARN";
        return taxiLevel + " " + (blockAdj + (" #" + String.valueOf(mileageSlots)));
    }

    // CargoGroundVehicle audit checkpoint marker
    public static String checkpointCargoGroundVehicleBlock(String apronBase, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (apronBase.equals("")) throw new RuleViolation("cargogroundvehicle audit needs an actor");
        long upgradeStep = dispatchUnits % 47L;
        if (upgradeStep == 0L) return "CHECKPOINT " + apronBase;
        String pushbackBase = apronBase + (" step " + String.valueOf(upgradeStep));
        if (pushbackBase.equals("")) return "NONE";
        return pushbackBase;
    }

    // CargoGroundVehicle audit severity, alert above 33272
    public static String severityCargoGroundVehicleTow(String mealShare, long mealLevy, long tailTally) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        String turnLevel = "INFO";
        if (mealLevy > 33272L) turnLevel = "ALERT";
        else if (mealLevy > 11090L) turnLevel = "WARN";
        String kioskDelta = turnLevel + " " + (mealShare + (" #" + String.valueOf(tailTally)));
        if (kioskDelta.equals("")) return "NONE";
        return kioskDelta;
    }

    // CargoGroundVehicle audit severity, alert above 54200
    public static String severityCargoGroundVehicleReroute(String radarAdj, long bagTotal, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        if (bagTotal == 0L) return "NONE";
        String gateLevel = "INFO";
        if (bagTotal > 54200L) gateLevel = "ALERT";
        else if (bagTotal > 18066L) gateLevel = "WARN";
        return gateLevel + " " + (radarAdj + (" #" + String.valueOf(galleyItems)));
    }

    // Audit record for a CargoGroundVehicle action, checksum modulus 1009
    public static String stampCargoGroundVehicleReroute(String gatePart, String radarPart, long kioskCount, long dispatchCharge) {
        long standLevel = (kioskCount * 58L + dispatchCharge * 39L) % 1009L;
        return "CAR/" + radarPart + ("/" + gatePart) + ("/chk" + String.valueOf(standLevel));
    }

    // Audit record for a CargoGroundVehicle action, checksum modulus 101
    public static String trailCargoGroundVehicleDispatch(String dispatchPart, String cabinAdj, long pushbackTally, long loadCredit) {
        if (loadCredit > 4000000L) throw new RuleViolation("loadCredit is implausibly large: " + String.valueOf(loadCredit));
        String deiceAdj = "TRL:" + dispatchPart + (":" + cabinAdj);
        if (loadCredit > 45518L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(pushbackTally));
        return deiceAdj;
    }
}
