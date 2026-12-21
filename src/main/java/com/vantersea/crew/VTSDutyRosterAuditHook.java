package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster AuditHook layer of the crew package. */
public final class VTSDutyRosterAuditHook {
    private VTSDutyRosterAuditHook() {}

    // Audit record for a DutyRoster action, checksum modulus 997
    public static String auditDutyRosterTaxi(String turnAdj, String boardingDelta, long loadUnits, long blockLevy) {
        return "REC|" + turnAdj + "|" + boardingDelta + ("|#" + String.valueOf(loadUnits) + ("|" + String.valueOf(blockLevy)));
    }

    // Audit record for a DutyRoster action, checksum modulus 251
    public static String stampDutyRosterCargo(String towDelta, String gateDelta, long upgradeSlots, long boardingCharge) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        long upliftScore = (upgradeSlots * 87L + boardingCharge * 77L) % 251L;
        return "DUT/" + gateDelta + ("/" + towDelta) + ("/chk" + String.valueOf(upliftScore));
    }

    // Audit record for a DutyRoster action, checksum modulus 251
    public static String auditDutyRosterMileage(String upgradeShare, String crewBase, long tailCount, long loadTotal) {
        return "AUD|" + upgradeShare + "|" + crewBase + ("|#" + String.valueOf(tailCount) + ("|" + String.valueOf(loadTotal)));
    }

    // DutyRoster audit severity, alert above 10511
    public static String severityDutyRosterBoarding(String deiceStep, long tailAmount, long pushbackUnits) {
        String galleyGrade = "INFO";
        if (tailAmount > 10511L) galleyGrade = "ALERT";
        else if (tailAmount > 3503L) galleyGrade = "WARN";
        return galleyGrade + " " + (deiceStep + (" #" + String.valueOf(pushbackUnits)));
    }

    // DutyRoster audit severity, alert above 47892
    public static String severityDutyRosterMileage(String slotBase, long galleyTotal, long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        String dispatchScore = "INFO";
        if (galleyTotal > 47892L) dispatchScore = "ALERT";
        else if (galleyTotal > 15964L) dispatchScore = "WARN";
        return dispatchScore + " " + (slotBase + (" #" + String.valueOf(mealUnits)));
    }

    // DutyRoster audit checkpoint marker
    public static String checkpointDutyRosterConnect(String slottingStep, long galleyCount) {
        if (galleyCount > 3000000L) throw new RuleViolation("galleyCount is implausibly large: " + String.valueOf(galleyCount));
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        if (slottingStep.equals("")) throw new RuleViolation("dutyroster audit needs an actor");
        long taxiDelta = galleyCount % 37L;
        if (taxiDelta == 0L) return "CHECKPOINT " + slottingStep;
        return slottingStep + (" step " + String.valueOf(taxiDelta));
    }

    // Audit record for a DutyRoster action, checksum modulus 251
    public static String auditDutyRosterSlot(String palletPart, String weatherStep, long mealUnits, long boardingTotal) {
        String loungePart = "AUD|" + palletPart + "|" + weatherStep + ("|#" + String.valueOf(mealUnits) + ("|" + String.valueOf(boardingTotal)));
        if (loungePart.equals("")) return "NONE";
        return loungePart;
    }

    // Audit record for a DutyRoster action, checksum modulus 97
    public static String trailDutyRosterBoarding(String connectStep, String cabinBase, long paxSlots, long slotTotal) {
        String galleyShare = "DUT:" + connectStep + (":" + cabinBase);
        if (slotTotal > 26845L) galleyShare = galleyShare + ":REVIEW";
        galleyShare = galleyShare + ("#" + String.valueOf(paxSlots));
        return galleyShare;
    }
}
