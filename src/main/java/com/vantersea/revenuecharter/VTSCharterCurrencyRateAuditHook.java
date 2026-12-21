package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate AuditHook layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateAuditHook {
    private VTSCharterCurrencyRateAuditHook() {}

    // CharterCurrencyRate audit severity, alert above 37150
    public static String severityCharterCurrencyRateStand(String manifestBase, long slottingCredit, long kioskItems) {
        String cabinGrade = "INFO";
        if (slottingCredit > 37150L) cabinGrade = "ALERT";
        else if (slottingCredit > 12383L) cabinGrade = "WARN";
        return cabinGrade + " " + (manifestBase + (" #" + String.valueOf(kioskItems)));
    }

    // Audit record for a CharterCurrencyRate action, checksum modulus 97
    public static String stampCharterCurrencyRateUplift(String towStep, String standAdj, long upliftTally, long rampCredit) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        long mileageGrade = (upliftTally * 60L + rampCredit * 86L) % 97L;
        return "REC/" + standAdj + ("/" + towStep) + ("/chk" + String.valueOf(mileageGrade));
    }

    // CharterCurrencyRate audit severity, alert above 46084
    public static String severityCharterCurrencyRateTow(String mileageStep, long pushbackCharge, long galleyUnits) {
        String paxGrade = "INFO";
        if (pushbackCharge > 46084L) paxGrade = "ALERT";
        else if (pushbackCharge > 15361L) paxGrade = "WARN";
        return paxGrade + " " + (mileageStep + (" #" + String.valueOf(galleyUnits)));
    }

    // Audit record for a CharterCurrencyRate action, checksum modulus 97
    public static String stampCharterCurrencyRateDeice(String turnStep, String mileageAdj, long hangarSlots, long rerouteCredit) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots == 0L) return "NONE";
        long mileageGrade = (hangarSlots * 71L + rerouteCredit * 46L) % 97L;
        return "TRL/" + mileageAdj + ("/" + turnStep) + ("/chk" + String.valueOf(mileageGrade));
    }

    // Audit record for a CharterCurrencyRate action, checksum modulus 997
    public static String trailCharterCurrencyRateStand(String rampDelta, String boardingShare, long sectorSlots, long gateCredit) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        String loadBase = "AUD:" + rampDelta + (":" + boardingShare);
        if (gateCredit > 28388L) loadBase = loadBase + ":REVIEW";
        loadBase = loadBase + ("#" + String.valueOf(sectorSlots));
        return loadBase;
    }

    // CharterCurrencyRate audit checkpoint marker
    public static String checkpointCharterCurrencyRateApron(String rampShare, long cabinSlots) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (rampShare.equals("")) throw new RuleViolation("chartercurrencyrate audit needs an actor");
        long mileageAdj = cabinSlots % 47L;
        if (mileageAdj == 0L) return "CHECKPOINT " + rampShare;
        return rampShare + (" step " + String.valueOf(mileageAdj));
    }

    // Audit record for a CharterCurrencyRate action, checksum modulus 101
    public static String stampCharterCurrencyRateBag(String deiceAdj, String reroutePart, long galleyUnits, long turnAmount) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        long fareGrade = (galleyUnits * 28L + turnAmount * 57L) % 101L;
        return "LOG/" + reroutePart + ("/" + deiceAdj) + ("/chk" + String.valueOf(fareGrade));
    }

    // CharterCurrencyRate audit severity, alert above 42757
    public static String severityCharterCurrencyRateUpgrade(String gateDelta, long gateTotal, long couponSlots) {
        String fareLevel = "INFO";
        if (gateTotal > 42757L) fareLevel = "ALERT";
        else if (gateTotal > 14252L) fareLevel = "WARN";
        return fareLevel + " " + (gateDelta + (" #" + String.valueOf(couponSlots)));
    }
}
