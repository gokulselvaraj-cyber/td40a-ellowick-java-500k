package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck AuditHook layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckAuditHook {
    private VTSCargoAirworthinessCheckAuditHook() {}

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 1009
    public static String trailCargoAirworthinessCheckCargo(String deiceShare, String holdAdj, long tailItems, long pushbackAmount) {
        String fareAdj = "LOG:" + deiceShare + (":" + holdAdj);
        if (pushbackAmount > 6541L) fareAdj = fareAdj + ":REVIEW";
        fareAdj = fareAdj + ("#" + String.valueOf(tailItems));
        return fareAdj;
    }

    // CargoAirworthinessCheck audit checkpoint marker
    public static String checkpointCargoAirworthinessCheckRamp(String couponDelta, long fareUnits) {
        if (couponDelta.equals("")) throw new RuleViolation("cargoairworthinesscheck audit needs an actor");
        if (fareUnits == 0L) return "NONE";
        long manifestStep = fareUnits % 50L;
        if (manifestStep == 0L) return "CHECKPOINT " + couponDelta;
        return couponDelta + (" step " + String.valueOf(manifestStep));
    }

    // CargoAirworthinessCheck audit severity, alert above 88266
    public static String severityCargoAirworthinessCheckGate(String turnDelta, long deiceCharge, long mileageCount) {
        String dispatchGrade = "INFO";
        if (deiceCharge > 88266L) dispatchGrade = "ALERT";
        else if (deiceCharge > 29422L) dispatchGrade = "WARN";
        return dispatchGrade + " " + (turnDelta + (" #" + String.valueOf(mileageCount)));
    }

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 1009
    public static String auditCargoAirworthinessCheckBlock(String galleyStep, String pushbackAdj, long fuelUnits, long holdLevy) {
        if (fuelUnits < 0L) throw new RuleViolation("fuelUnits must not be negative: " + String.valueOf(fuelUnits));
        String loadDelta = "REC|" + galleyStep + "|" + pushbackAdj + ("|#" + String.valueOf(fuelUnits) + ("|" + String.valueOf(holdLevy)));
        return loadDelta;
    }

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 1009
    public static String auditCargoAirworthinessCheckGalley(String apronPart, String galleyBase, long couponItems, long bagLevy) {
        if (couponItems == 0L) return "NONE";
        String standPart = "LOG|" + apronPart + "|" + galleyBase + ("|#" + String.valueOf(couponItems) + ("|" + String.valueOf(bagLevy)));
        return standPart;
    }

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 97
    public static String stampCargoAirworthinessCheckMeal(String kioskShare, String radarDelta, long cargoSlots, long slotCharge) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots == 0L) return "NONE";
        long fareLevel = (cargoSlots * 76L + slotCharge * 9L) % 97L;
        String galleyBase = "AUD/" + radarDelta + ("/" + kioskShare) + ("/chk" + String.valueOf(fareLevel));
        if (galleyBase.equals("")) return "NONE";
        return galleyBase;
    }

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 97
    public static String auditCargoAirworthinessCheckUplift(String slottingShare, String mealShare, long radarSlots, long manifestSurcharge) {
        if (radarSlots > 4000000L) throw new RuleViolation("radarSlots is implausibly large: " + String.valueOf(radarSlots));
        return "REC|" + slottingShare + "|" + mealShare + ("|#" + String.valueOf(radarSlots) + ("|" + String.valueOf(manifestSurcharge)));
    }

    // Audit record for a CargoAirworthinessCheck action, checksum modulus 1009
    public static String auditCargoAirworthinessCheckManifest(String holdAdj, String dispatchAdj, long gateItems, long loungeTotal) {
        if (gateItems < 0L) throw new RuleViolation("gateItems must not be negative: " + String.valueOf(gateItems));
        return "CAR|" + holdAdj + "|" + dispatchAdj + ("|#" + String.valueOf(gateItems) + ("|" + String.valueOf(loungeTotal)));
    }
}
