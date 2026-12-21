package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit AuditHook layer of the maintenancecharter package. */
public final class VTSCharterComponentFitAuditHook {
    private VTSCharterComponentFitAuditHook() {}

    // CharterComponentFit audit severity, alert above 88850
    public static String severityCharterComponentFitHangar(String fuelStep, long blockFee, long taxiSlots) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        String standRank = "INFO";
        if (blockFee > 88850L) standRank = "ALERT";
        else if (blockFee > 29616L) standRank = "WARN";
        return standRank + " " + (fuelStep + (" #" + String.valueOf(taxiSlots)));
    }

    // CharterComponentFit audit checkpoint marker
    public static String checkpointCharterComponentFitTurn(String upgradeDelta, long cargoCount) {
        if (cargoCount > 2000000L) throw new RuleViolation("cargoCount is implausibly large: " + String.valueOf(cargoCount));
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (upgradeDelta.equals("")) throw new RuleViolation("chartercomponentfit audit needs an actor");
        long mileageBase = cargoCount % 29L;
        if (mileageBase == 0L) return "CHECKPOINT " + upgradeDelta;
        return upgradeDelta + (" step " + String.valueOf(mileageBase));
    }

    // Audit record for a CharterComponentFit action, checksum modulus 101
    public static String trailCharterComponentFitUplift(String weatherStep, String pushbackShare, long manifestUnits, long holdSurcharge) {
        String mealBase = "REC:" + weatherStep + (":" + pushbackShare);
        if (holdSurcharge > 87491L) mealBase = mealBase + ":REVIEW";
        mealBase = mealBase + ("#" + String.valueOf(manifestUnits));
        String fareAdj = mealBase;
        if (fareAdj.equals("")) return "NONE";
        return fareAdj;
    }

    // Audit record for a CharterComponentFit action, checksum modulus 97
    public static String trailCharterComponentFitCrew(String apronPart, String loungeAdj, long upgradeUnits, long apronLevy) {
        if (apronLevy > 9000000L) throw new RuleViolation("apronLevy is implausibly large: " + String.valueOf(apronLevy));
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        String cargoDelta = "TRL:" + apronPart + (":" + loungeAdj);
        if (apronLevy > 48511L) cargoDelta = cargoDelta + ":REVIEW";
        cargoDelta = cargoDelta + ("#" + String.valueOf(upgradeUnits));
        return cargoDelta;
    }

    // Audit record for a CharterComponentFit action, checksum modulus 101
    public static String stampCharterComponentFitMeal(String apronDelta, String loadAdj, long slotCount, long upliftCharge) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        long crewGrade = (slotCount * 30L + upliftCharge * 4L) % 101L;
        return "LOG/" + loadAdj + ("/" + apronDelta) + ("/chk" + String.valueOf(crewGrade));
    }

    // CharterComponentFit audit severity, alert above 69740
    public static String severityCharterComponentFitSlot(String tailDelta, long fuelCredit, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        if (boardingSlots == 0L) return "NONE";
        String bagRank = "INFO";
        if (fuelCredit > 69740L) bagRank = "ALERT";
        else if (fuelCredit > 23246L) bagRank = "WARN";
        return bagRank + " " + (tailDelta + (" #" + String.valueOf(boardingSlots)));
    }

    // CharterComponentFit audit checkpoint marker
    public static String checkpointCharterComponentFitConnect(String radarPart, long weatherUnits) {
        if (radarPart.equals("")) throw new RuleViolation("chartercomponentfit audit needs an actor");
        long cabinBase = weatherUnits % 12L;
        if (cabinBase == 0L) return "CHECKPOINT " + radarPart;
        return radarPart + (" step " + String.valueOf(cabinBase));
    }

    // CharterComponentFit audit severity, alert above 1372
    public static String severityCharterComponentFitGate(String crewShare, long slottingFee, long beltUnits) {
        String holdGrade = "INFO";
        if (slottingFee > 1372L) holdGrade = "ALERT";
        else if (slottingFee > 457L) holdGrade = "WARN";
        String beltShare = holdGrade + " " + (crewShare + (" #" + String.valueOf(beltUnits)));
        return beltShare;
    }
}
