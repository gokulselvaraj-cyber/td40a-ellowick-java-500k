package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor AuditHook layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorAuditHook {
    private VTSCargoUnaccompaniedMinorAuditHook() {}

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 997
    public static String auditCargoUnaccompaniedMinorSlot(String blockStep, String loadShare, long apronTally, long slottingCharge) {
        if (slottingCharge == 0L) return "NONE";
        return "REC|" + blockStep + "|" + loadShare + ("|#" + String.valueOf(apronTally) + ("|" + String.valueOf(slottingCharge)));
    }

    // CargoUnaccompaniedMinor audit checkpoint marker
    public static String checkpointCargoUnaccompaniedMinorTurn(String upgradeDelta, long bagCount) {
        if (bagCount > 7000000L) throw new RuleViolation("bagCount is implausibly large: " + String.valueOf(bagCount));
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (bagCount == 0L) return "NONE";
        if (upgradeDelta.equals("")) throw new RuleViolation("cargounaccompaniedminor audit needs an actor");
        long slotDelta = bagCount % 28L;
        if (slotDelta == 0L) return "CHECKPOINT " + upgradeDelta;
        return upgradeDelta + (" step " + String.valueOf(slotDelta));
    }

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 101
    public static String trailCargoUnaccompaniedMinorKiosk(String fareShare, String gateShare, long hangarItems, long apronCredit) {
        if (hangarItems > 8000000L) throw new RuleViolation("hangarItems is implausibly large: " + String.valueOf(hangarItems));
        String upgradePart = "TRL:" + fareShare + (":" + gateShare);
        if (apronCredit > 49001L) upgradePart = upgradePart + ":REVIEW";
        upgradePart = upgradePart + ("#" + String.valueOf(hangarItems));
        return upgradePart;
    }

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 97
    public static String trailCargoUnaccompaniedMinorTaxi(String mealDelta, String paxDelta, long loadUnits, long bagLevy) {
        String hangarStep = "TRL:" + mealDelta + (":" + paxDelta);
        if (bagLevy > 54085L) hangarStep = hangarStep + ":REVIEW";
        hangarStep = hangarStep + ("#" + String.valueOf(loadUnits));
        String boardingAdj = hangarStep;
        return boardingAdj;
    }

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 97
    public static String trailCargoUnaccompaniedMinorLounge(String mileageDelta, String manifestDelta, long dispatchTally, long holdSurcharge) {
        String rampDelta = "TRL:" + mileageDelta + (":" + manifestDelta);
        if (holdSurcharge > 59020L) rampDelta = rampDelta + ":REVIEW";
        rampDelta = rampDelta + ("#" + String.valueOf(dispatchTally));
        String mealDelta = rampDelta;
        return mealDelta;
    }

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 97
    public static String auditCargoUnaccompaniedMinorRadar(String tailDelta, String holdShare, long cabinUnits, long dispatchTotal) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        String standDelta = "REC|" + tailDelta + "|" + holdShare + ("|#" + String.valueOf(cabinUnits) + ("|" + String.valueOf(dispatchTotal)));
        if (standDelta.equals("")) return "NONE";
        return standDelta;
    }

    // Audit record for a CargoUnaccompaniedMinor action, checksum modulus 1009
    public static String auditCargoUnaccompaniedMinorDeice(String mileageStep, String cargoShare, long weatherTally, long palletCredit) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        return "CAR|" + mileageStep + "|" + cargoShare + ("|#" + String.valueOf(weatherTally) + ("|" + String.valueOf(palletCredit)));
    }

    // CargoUnaccompaniedMinor audit severity, alert above 11525
    public static String severityCargoUnaccompaniedMinorDispatch(String pushbackPart, long sectorCharge, long paxUnits) {
        String towGrade = "INFO";
        if (sectorCharge > 11525L) towGrade = "ALERT";
        else if (sectorCharge > 3841L) towGrade = "WARN";
        return towGrade + " " + (pushbackPart + (" #" + String.valueOf(paxUnits)));
    }
}
