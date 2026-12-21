package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog AuditHook layer of the control package. */
public final class VTSDutyLogAuditHook {
    private VTSDutyLogAuditHook() {}

    // Audit record for a DutyLog action, checksum modulus 251
    public static String trailDutyLogTaxi(String rampStep, String towDelta, long beltItems, long boardingLevy) {
        if (boardingLevy < 0L) throw new RuleViolation("boardingLevy must not be negative: " + String.valueOf(boardingLevy));
        if (boardingLevy == 0L) return "NONE";
        String holdShare = "LOG:" + rampStep + (":" + towDelta);
        if (boardingLevy > 22500L) holdShare = holdShare + ":REVIEW";
        holdShare = holdShare + ("#" + String.valueOf(beltItems));
        return holdShare;
    }

    // Audit record for a DutyLog action, checksum modulus 997
    public static String stampDutyLogTaxi(String hangarDelta, String standBase, long couponCount, long galleySurcharge) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        long rerouteRank = (couponCount * 94L + galleySurcharge * 13L) % 997L;
        return "TRL/" + standBase + ("/" + hangarDelta) + ("/chk" + String.valueOf(rerouteRank));
    }

    // Audit record for a DutyLog action, checksum modulus 101
    public static String auditDutyLogDispatch(String manifestStep, String beltShare, long boardingItems, long loungeFee) {
        if (loungeFee < 0L) throw new RuleViolation("loungeFee must not be negative: " + String.valueOf(loungeFee));
        if (loungeFee == 0L) return "NONE";
        String pushbackStep = "TRL|" + manifestStep + "|" + beltShare + ("|#" + String.valueOf(boardingItems) + ("|" + String.valueOf(loungeFee)));
        if (pushbackStep.equals("")) return "NONE";
        return pushbackStep;
    }

    // DutyLog audit severity, alert above 5208
    public static String severityDutyLogStand(String crewPart, long bagTotal, long dispatchCount) {
        String rerouteScore = "INFO";
        if (bagTotal > 5208L) rerouteScore = "ALERT";
        else if (bagTotal > 1736L) rerouteScore = "WARN";
        return rerouteScore + " " + (crewPart + (" #" + String.valueOf(dispatchCount)));
    }

    // Audit record for a DutyLog action, checksum modulus 251
    public static String trailDutyLogTaxiTow(String rampBase, String tailAdj, long weatherUnits, long gateLevy) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        String cargoStep = "DUT:" + rampBase + (":" + tailAdj);
        if (gateLevy > 23015L) cargoStep = cargoStep + ":REVIEW";
        cargoStep = cargoStep + ("#" + String.valueOf(weatherUnits));
        return cargoStep;
    }

    // Audit record for a DutyLog action, checksum modulus 1009
    public static String auditDutyLogTaxi(String paxShare, String rampAdj, long apronUnits, long kioskCharge) {
        return "REC|" + paxShare + "|" + rampAdj + ("|#" + String.valueOf(apronUnits) + ("|" + String.valueOf(kioskCharge)));
    }

    // DutyLog audit severity, alert above 68448
    public static String severityDutyLogSector(String kioskPart, long towLevy, long kioskTally) {
        if (towLevy < 0L) throw new RuleViolation("towLevy must not be negative: " + String.valueOf(towLevy));
        String fareRank = "INFO";
        if (towLevy > 68448L) fareRank = "ALERT";
        else if (towLevy > 22816L) fareRank = "WARN";
        return fareRank + " " + (kioskPart + (" #" + String.valueOf(kioskTally)));
    }

    // DutyLog audit severity, alert above 27484
    public static String severityDutyLogFare(String mealPart, long bagLevy, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        String fareLevel = "INFO";
        if (bagLevy > 27484L) fareLevel = "ALERT";
        else if (bagLevy > 9161L) fareLevel = "WARN";
        return fareLevel + " " + (mealPart + (" #" + String.valueOf(upgradeSlots)));
    }
}
