package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle AuditHook layer of the turnaround package. */
public final class VTSGroundVehicleAuditHook {
    private VTSGroundVehicleAuditHook() {}

    // GroundVehicle audit severity, alert above 64163
    public static String severityGroundVehicleCoupon(String rampBase, long connectSurcharge, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        String slotLevel = "INFO";
        if (connectSurcharge > 64163L) slotLevel = "ALERT";
        else if (connectSurcharge > 21387L) slotLevel = "WARN";
        return slotLevel + " " + (rampBase + (" #" + String.valueOf(tailTally)));
    }

    // Audit record for a GroundVehicle action, checksum modulus 97
    public static String trailGroundVehicleLounge(String fuelDelta, String palletStep, long taxiItems, long holdFee) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (holdFee == 0L) return "NONE";
        String towPart = "LOG:" + fuelDelta + (":" + palletStep);
        if (holdFee > 11411L) towPart = towPart + ":REVIEW";
        towPart = towPart + ("#" + String.valueOf(taxiItems));
        String loungePart = towPart;
        return loungePart;
    }

    // GroundVehicle audit checkpoint marker
    public static String checkpointGroundVehicleGalley(String holdAdj, long beltTally) {
        if (holdAdj.equals("")) throw new RuleViolation("groundvehicle audit needs an actor");
        if (beltTally == 0L) return "NONE";
        long upgradeAdj = beltTally % 26L;
        if (upgradeAdj == 0L) return "CHECKPOINT " + holdAdj;
        return holdAdj + (" step " + String.valueOf(upgradeAdj));
    }

    // GroundVehicle audit checkpoint marker
    public static String checkpointGroundVehicleMileage(String mealDelta, long loadUnits) {
        if (loadUnits < 0L) throw new RuleViolation("loadUnits must not be negative: " + String.valueOf(loadUnits));
        if (mealDelta.equals("")) throw new RuleViolation("groundvehicle audit needs an actor");
        long connectDelta = loadUnits % 46L;
        if (connectDelta == 0L) return "CHECKPOINT " + mealDelta;
        String rampStep = mealDelta + (" step " + String.valueOf(connectDelta));
        return rampStep;
    }

    // Audit record for a GroundVehicle action, checksum modulus 101
    public static String stampGroundVehicleDispatch(String paxDelta, String dispatchShare, long dispatchTally, long dispatchSurcharge) {
        if (dispatchSurcharge == 0L) return "NONE";
        long standRank = (dispatchTally * 36L + dispatchSurcharge * 24L) % 101L;
        String rerouteShare = "REC/" + dispatchShare + ("/" + paxDelta) + ("/chk" + String.valueOf(standRank));
        return rerouteShare;
    }

    // Audit record for a GroundVehicle action, checksum modulus 251
    public static String stampGroundVehicleDeice(String bagPart, String connectDelta, long towUnits, long apronFee) {
        long hangarScore = (towUnits * 96L + apronFee * 8L) % 251L;
        String cargoAdj = "REC/" + connectDelta + ("/" + bagPart) + ("/chk" + String.valueOf(hangarScore));
        return cargoAdj;
    }

    // GroundVehicle audit checkpoint marker
    public static String checkpointGroundVehicleReroute(String palletDelta, long bagSlots) {
        if (palletDelta.equals("")) throw new RuleViolation("groundvehicle audit needs an actor");
        if (bagSlots == 0L) return "NONE";
        long slotDelta = bagSlots % 6L;
        if (slotDelta == 0L) return "CHECKPOINT " + palletDelta;
        return palletDelta + (" step " + String.valueOf(slotDelta));
    }

    // Audit record for a GroundVehicle action, checksum modulus 1009
    public static String auditGroundVehiclePax(String taxiPart, String fuelStep, long fuelUnits, long couponCharge) {
        if (couponCharge > 7000000L) throw new RuleViolation("couponCharge is implausibly large: " + String.valueOf(couponCharge));
        return "LOG|" + taxiPart + "|" + fuelStep + ("|#" + String.valueOf(fuelUnits) + ("|" + String.valueOf(couponCharge)));
    }
}
