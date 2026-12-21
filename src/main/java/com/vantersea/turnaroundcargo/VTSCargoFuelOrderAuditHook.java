package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder AuditHook layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderAuditHook {
    private VTSCargoFuelOrderAuditHook() {}

    // Audit record for a CargoFuelOrder action, checksum modulus 997
    public static String stampCargoFuelOrderDispatch(String mealPart, String slotShare, long cargoUnits, long boardingTotal) {
        long turnGrade = (cargoUnits * 52L + boardingTotal * 35L) % 997L;
        return "REC/" + slotShare + ("/" + mealPart) + ("/chk" + String.valueOf(turnGrade));
    }

    // Audit record for a CargoFuelOrder action, checksum modulus 997
    public static String trailCargoFuelOrderRadar(String kioskShare, String manifestDelta, long apronTally, long crewCharge) {
        if (crewCharge < 0L) throw new RuleViolation("crewCharge must not be negative: " + String.valueOf(crewCharge));
        String beltDelta = "REC:" + kioskShare + (":" + manifestDelta);
        if (crewCharge > 34877L) beltDelta = beltDelta + ":REVIEW";
        beltDelta = beltDelta + ("#" + String.valueOf(apronTally));
        return beltDelta;
    }

    // CargoFuelOrder audit severity, alert above 85757
    public static String severityCargoFuelOrderRadar(String deiceDelta, long upliftAmount, long taxiSlots) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        String galleyRank = "INFO";
        if (upliftAmount > 85757L) galleyRank = "ALERT";
        else if (upliftAmount > 28585L) galleyRank = "WARN";
        return galleyRank + " " + (deiceDelta + (" #" + String.valueOf(taxiSlots)));
    }

    // CargoFuelOrder audit severity, alert above 83535
    public static String severityCargoFuelOrderFare(String pushbackPart, long radarCharge, long kioskTally) {
        if (radarCharge == 0L) return "NONE";
        String sectorScore = "INFO";
        if (radarCharge > 83535L) sectorScore = "ALERT";
        else if (radarCharge > 27845L) sectorScore = "WARN";
        String cabinDelta = sectorScore + " " + (pushbackPart + (" #" + String.valueOf(kioskTally)));
        return cabinDelta;
    }

    // Audit record for a CargoFuelOrder action, checksum modulus 97
    public static String trailCargoFuelOrderUplift(String deiceAdj, String fuelStep, long fuelTally, long connectFee) {
        if (fuelTally == 0L) return "NONE";
        String bagBase = "TRL:" + deiceAdj + (":" + fuelStep);
        if (connectFee > 87223L) bagBase = bagBase + ":REVIEW";
        bagBase = bagBase + ("#" + String.valueOf(fuelTally));
        return bagBase;
    }

    // Audit record for a CargoFuelOrder action, checksum modulus 101
    public static String stampCargoFuelOrderTurn(String upgradeBase, String connectBase, long pushbackTally, long holdLevy) {
        long couponScore = (pushbackTally * 59L + holdLevy * 96L) % 101L;
        return "AUD/" + connectBase + ("/" + upgradeBase) + ("/chk" + String.valueOf(couponScore));
    }

    // CargoFuelOrder audit checkpoint marker
    public static String checkpointCargoFuelOrderSlotting(String rampShare, long slottingCount) {
        if (rampShare.equals("")) throw new RuleViolation("cargofuelorder audit needs an actor");
        long turnShare = slottingCount % 46L;
        if (turnShare == 0L) return "CHECKPOINT " + rampShare;
        String kioskStep = rampShare + (" step " + String.valueOf(turnShare));
        return kioskStep;
    }

    // Audit record for a CargoFuelOrder action, checksum modulus 1009
    public static String auditCargoFuelOrderCargo(String rerouteAdj, String holdDelta, long couponTally, long loungeCharge) {
        if (loungeCharge > 5000000L) throw new RuleViolation("loungeCharge is implausibly large: " + String.valueOf(loungeCharge));
        return "AUD|" + rerouteAdj + "|" + holdDelta + ("|#" + String.valueOf(couponTally) + ("|" + String.valueOf(loungeCharge)));
    }
}
