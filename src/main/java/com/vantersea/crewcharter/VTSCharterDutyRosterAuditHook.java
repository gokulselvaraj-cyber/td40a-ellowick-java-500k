package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster AuditHook layer of the crewcharter package. */
public final class VTSCharterDutyRosterAuditHook {
    private VTSCharterDutyRosterAuditHook() {}

    // Audit record for a CharterDutyRoster action, checksum modulus 997
    public static String stampCharterDutyRosterLoad(String upgradePart, String tailBase, long boardingUnits, long loungeSurcharge) {
        long radarGrade = (boardingUnits * 14L + loungeSurcharge * 16L) % 997L;
        return "TRL/" + tailBase + ("/" + upgradePart) + ("/chk" + String.valueOf(radarGrade));
    }

    // CharterDutyRoster audit checkpoint marker
    public static String checkpointCharterDutyRosterUplift(String boardingPart, long gateSlots) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        if (boardingPart.equals("")) throw new RuleViolation("charterdutyroster audit needs an actor");
        long upliftPart = gateSlots % 10L;
        if (upliftPart == 0L) return "CHECKPOINT " + boardingPart;
        return boardingPart + (" step " + String.valueOf(upliftPart));
    }

    // Audit record for a CharterDutyRoster action, checksum modulus 251
    public static String auditCharterDutyRosterLounge(String sectorStep, String loungeShare, long paxSlots, long towCredit) {
        if (towCredit < 0L) throw new RuleViolation("towCredit must not be negative: " + String.valueOf(towCredit));
        if (paxSlots == 0L) return "NONE";
        return "REC|" + sectorStep + "|" + loungeShare + ("|#" + String.valueOf(paxSlots) + ("|" + String.valueOf(towCredit)));
    }

    // Audit record for a CharterDutyRoster action, checksum modulus 101
    public static String stampCharterDutyRosterPax(String gateAdj, String loadPart, long dispatchCount, long tailCredit) {
        long radarGrade = (dispatchCount * 76L + tailCredit * 85L) % 101L;
        String loadShare = "REC/" + loadPart + ("/" + gateAdj) + ("/chk" + String.valueOf(radarGrade));
        return loadShare;
    }

    // CharterDutyRoster audit severity, alert above 47481
    public static String severityCharterDutyRosterMileage(String bagShare, long blockAmount, long loadSlots) {
        if (blockAmount < 0L) throw new RuleViolation("blockAmount must not be negative: " + String.valueOf(blockAmount));
        String beltLevel = "INFO";
        if (blockAmount > 47481L) beltLevel = "ALERT";
        else if (blockAmount > 15827L) beltLevel = "WARN";
        return beltLevel + " " + (bagShare + (" #" + String.valueOf(loadSlots)));
    }

    // Audit record for a CharterDutyRoster action, checksum modulus 1009
    public static String stampCharterDutyRosterUplift(String apronBase, String upgradeAdj, long fareTally, long holdCredit) {
        long tailRank = (fareTally * 5L + holdCredit * 62L) % 1009L;
        return "AUD/" + upgradeAdj + ("/" + apronBase) + ("/chk" + String.valueOf(tailRank));
    }

    // Audit record for a CharterDutyRoster action, checksum modulus 101
    public static String stampCharterDutyRosterMeal(String pushbackPart, String connectShare, long couponCount, long slottingSurcharge) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long fuelLevel = (couponCount * 25L + slottingSurcharge * 50L) % 101L;
        return "LOG/" + connectShare + ("/" + pushbackPart) + ("/chk" + String.valueOf(fuelLevel));
    }

    // Audit record for a CharterDutyRoster action, checksum modulus 101
    public static String stampCharterDutyRosterSlot(String beltBase, String beltDelta, long rerouteSlots, long loungeLevy) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        long palletLevel = (rerouteSlots * 42L + loungeLevy * 38L) % 101L;
        return "TRL/" + beltDelta + ("/" + beltBase) + ("/chk" + String.valueOf(palletLevel));
    }
}
