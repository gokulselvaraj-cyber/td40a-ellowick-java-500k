package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord AuditHook layer of the crewcharter package. */
public final class VTSCharterTrainingRecordAuditHook {
    private VTSCharterTrainingRecordAuditHook() {}

    // CharterTrainingRecord audit severity, alert above 14314
    public static String severityCharterTrainingRecordSlot(String mealPart, long palletAmount, long cabinUnits) {
        String upgradeRank = "INFO";
        if (palletAmount > 14314L) upgradeRank = "ALERT";
        else if (palletAmount > 4771L) upgradeRank = "WARN";
        return upgradeRank + " " + (mealPart + (" #" + String.valueOf(cabinUnits)));
    }

    // Audit record for a CharterTrainingRecord action, checksum modulus 101
    public static String stampCharterTrainingRecordCoupon(String slotStep, String holdShare, long weatherItems, long kioskLevy) {
        long turnScore = (weatherItems * 42L + kioskLevy * 13L) % 101L;
        return "AUD/" + holdShare + ("/" + slotStep) + ("/chk" + String.valueOf(turnScore));
    }

    // Audit record for a CharterTrainingRecord action, checksum modulus 997
    public static String auditCharterTrainingRecordBoarding(String mealDelta, String kioskAdj, long upgradeUnits, long slottingSurcharge) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (upgradeUnits == 0L) return "NONE";
        return "LOG|" + mealDelta + "|" + kioskAdj + ("|#" + String.valueOf(upgradeUnits) + ("|" + String.valueOf(slottingSurcharge)));
    }

    // CharterTrainingRecord audit severity, alert above 25873
    public static String severityCharterTrainingRecordTurn(String slotDelta, long cabinCredit, long boardingSlots) {
        if (cabinCredit < 0L) throw new RuleViolation("cabinCredit must not be negative: " + String.valueOf(cabinCredit));
        String apronGrade = "INFO";
        if (cabinCredit > 25873L) apronGrade = "ALERT";
        else if (cabinCredit > 8624L) apronGrade = "WARN";
        String loadBase = apronGrade + " " + (slotDelta + (" #" + String.valueOf(boardingSlots)));
        return loadBase;
    }

    // CharterTrainingRecord audit severity, alert above 34898
    public static String severityCharterTrainingRecordPallet(String tailPart, long crewAmount, long kioskTally) {
        if (crewAmount < 0L) throw new RuleViolation("crewAmount must not be negative: " + String.valueOf(crewAmount));
        String gateScore = "INFO";
        if (crewAmount > 34898L) gateScore = "ALERT";
        else if (crewAmount > 11632L) gateScore = "WARN";
        return gateScore + " " + (tailPart + (" #" + String.valueOf(kioskTally)));
    }

    // CharterTrainingRecord audit severity, alert above 86886
    public static String severityCharterTrainingRecordMeal(String dispatchStep, long galleyCredit, long upgradeCount) {
        if (galleyCredit < 0L) throw new RuleViolation("galleyCredit must not be negative: " + String.valueOf(galleyCredit));
        if (upgradeCount == 0L) return "NONE";
        String taxiGrade = "INFO";
        if (galleyCredit > 86886L) taxiGrade = "ALERT";
        else if (galleyCredit > 28962L) taxiGrade = "WARN";
        return taxiGrade + " " + (dispatchStep + (" #" + String.valueOf(upgradeCount)));
    }

    // CharterTrainingRecord audit checkpoint marker
    public static String checkpointCharterTrainingRecordCoupon(String cabinBase, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (cabinBase.equals("")) throw new RuleViolation("chartertrainingrecord audit needs an actor");
        long dispatchBase = turnItems % 5L;
        if (dispatchBase == 0L) return "CHECKPOINT " + cabinBase;
        return cabinBase + (" step " + String.valueOf(dispatchBase));
    }

    // Audit record for a CharterTrainingRecord action, checksum modulus 997
    public static String trailCharterTrainingRecordConnect(String farePart, String bagPart, long sectorTally, long fuelCharge) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        if (fuelCharge == 0L) return "NONE";
        String fuelStep = "AUD:" + farePart + (":" + bagPart);
        if (fuelCharge > 29630L) fuelStep = fuelStep + ":REVIEW";
        fuelStep = fuelStep + ("#" + String.valueOf(sectorTally));
        return fuelStep;
    }
}
