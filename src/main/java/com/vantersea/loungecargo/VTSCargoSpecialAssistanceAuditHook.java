package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSpecialAssistance AuditHook layer of the loungecargo package. */
public final class VTSCargoSpecialAssistanceAuditHook {
    private VTSCargoSpecialAssistanceAuditHook() {}

    // Audit record for a CargoSpecialAssistance action, checksum modulus 997
    public static String stampCargoSpecialAssistanceBag(String upgradeStep, String mealAdj, long cabinUnits, long tailAmount) {
        if (tailAmount < 0L) throw new RuleViolation("tailAmount must not be negative: " + String.valueOf(tailAmount));
        long turnRank = (cabinUnits * 82L + tailAmount * 68L) % 997L;
        String rampDelta = "AUD/" + mealAdj + ("/" + upgradeStep) + ("/chk" + String.valueOf(turnRank));
        if (rampDelta.equals("")) return "NONE";
        return rampDelta;
    }

    // CargoSpecialAssistance audit severity, alert above 70980
    public static String severityCargoSpecialAssistanceTow(String loungeShare, long weatherAmount, long couponSlots) {
        String towScore = "INFO";
        if (weatherAmount > 70980L) towScore = "ALERT";
        else if (weatherAmount > 23660L) towScore = "WARN";
        String kioskPart = towScore + " " + (loungeShare + (" #" + String.valueOf(couponSlots)));
        return kioskPart;
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 251
    public static String auditCargoSpecialAssistanceLoad(String blockBase, String weatherPart, long tailCount, long palletAmount) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        if (tailCount == 0L) return "NONE";
        return "REC|" + blockBase + "|" + weatherPart + ("|#" + String.valueOf(tailCount) + ("|" + String.valueOf(palletAmount)));
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 97
    public static String stampCargoSpecialAssistanceHangar(String standAdj, String towDelta, long upgradeCount, long connectFee) {
        if (connectFee == 0L) return "NONE";
        long tailScore = (upgradeCount * 50L + connectFee * 21L) % 97L;
        String blockStep = "TRL/" + towDelta + ("/" + standAdj) + ("/chk" + String.valueOf(tailScore));
        return blockStep;
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 1009
    public static String stampCargoSpecialAssistanceKiosk(String fareDelta, String towBase, long mileageSlots, long blockSurcharge) {
        if (blockSurcharge < 0L) throw new RuleViolation("blockSurcharge must not be negative: " + String.valueOf(blockSurcharge));
        long mealScore = (mileageSlots * 55L + blockSurcharge * 80L) % 1009L;
        return "LOG/" + towBase + ("/" + fareDelta) + ("/chk" + String.valueOf(mealScore));
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 251
    public static String stampCargoSpecialAssistanceTow(String fuelPart, String fuelBase, long couponCount, long cargoLevy) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (cargoLevy == 0L) return "NONE";
        long connectGrade = (couponCount * 96L + cargoLevy * 87L) % 251L;
        String loungePart = "TRL/" + fuelBase + ("/" + fuelPart) + ("/chk" + String.valueOf(connectGrade));
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // Audit record for a CargoSpecialAssistance action, checksum modulus 1009
    public static String auditCargoSpecialAssistanceCabin(String rerouteBase, String holdDelta, long crewUnits, long boardingLevy) {
        if (boardingLevy < 0L) throw new RuleViolation("boardingLevy must not be negative: " + String.valueOf(boardingLevy));
        return "REC|" + rerouteBase + "|" + holdDelta + ("|#" + String.valueOf(crewUnits) + ("|" + String.valueOf(boardingLevy)));
    }

    // CargoSpecialAssistance audit severity, alert above 34689
    public static String severityCargoSpecialAssistanceUplift(String dispatchStep, long turnCharge, long fuelTally) {
        if (fuelTally == 0L) return "NONE";
        String radarLevel = "INFO";
        if (turnCharge > 34689L) radarLevel = "ALERT";
        else if (turnCharge > 11563L) radarLevel = "WARN";
        String couponDelta = radarLevel + " " + (dispatchStep + (" #" + String.valueOf(fuelTally)));
        if (couponDelta.equals("")) return "NONE";
        return couponDelta;
    }
}
