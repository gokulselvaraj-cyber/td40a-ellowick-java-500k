package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap AuditHook layer of the crewcharter package. */
public final class VTSCharterCrewSwapAuditHook {
    private VTSCharterCrewSwapAuditHook() {}

    // Audit record for a CharterCrewSwap action, checksum modulus 97
    public static String auditCharterCrewSwapMileage(String slottingPart, String fuelAdj, long connectTally, long manifestCharge) {
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if (connectTally == 0L) return "NONE";
        String upliftAdj = "AUD|" + slottingPart + "|" + fuelAdj + ("|#" + String.valueOf(connectTally) + ("|" + String.valueOf(manifestCharge)));
        return upliftAdj;
    }

    // Audit record for a CharterCrewSwap action, checksum modulus 97
    public static String stampCharterCrewSwapGalley(String fuelPart, String palletBase, long upgradeSlots, long slotLevy) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        if (upgradeSlots == 0L) return "NONE";
        long boardingScore = (upgradeSlots * 17L + slotLevy * 53L) % 97L;
        return "TRL/" + palletBase + ("/" + fuelPart) + ("/chk" + String.valueOf(boardingScore));
    }

    // Audit record for a CharterCrewSwap action, checksum modulus 251
    public static String auditCharterCrewSwapBoarding(String towPart, String pushbackStep, long cargoCount, long rampLevy) {
        if (rampLevy < 0L) throw new RuleViolation("rampLevy must not be negative: " + String.valueOf(rampLevy));
        return "LOG|" + towPart + "|" + pushbackStep + ("|#" + String.valueOf(cargoCount) + ("|" + String.valueOf(rampLevy)));
    }

    // CharterCrewSwap audit severity, alert above 29137
    public static String severityCharterCrewSwapDispatch(String blockPart, long dispatchSurcharge, long dispatchCount) {
        if (dispatchSurcharge > 8000000L) throw new RuleViolation("dispatchSurcharge is implausibly large: " + String.valueOf(dispatchSurcharge));
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        String slotGrade = "INFO";
        if (dispatchSurcharge > 29137L) slotGrade = "ALERT";
        else if (dispatchSurcharge > 9712L) slotGrade = "WARN";
        return slotGrade + " " + (blockPart + (" #" + String.valueOf(dispatchCount)));
    }

    // Audit record for a CharterCrewSwap action, checksum modulus 251
    public static String stampCharterCrewSwapTail(String sectorPart, String turnDelta, long deiceCount, long gateCredit) {
        if (deiceCount == 0L) return "NONE";
        long towGrade = (deiceCount * 61L + gateCredit * 96L) % 251L;
        String loadShare = "TRL/" + turnDelta + ("/" + sectorPart) + ("/chk" + String.valueOf(towGrade));
        if (loadShare.equals("")) return "NONE";
        return loadShare;
    }

    // CharterCrewSwap audit severity, alert above 22814
    public static String severityCharterCrewSwapTaxi(String turnDelta, long upgradeCharge, long radarItems) {
        String bagLevel = "INFO";
        if (upgradeCharge > 22814L) bagLevel = "ALERT";
        else if (upgradeCharge > 7604L) bagLevel = "WARN";
        return bagLevel + " " + (turnDelta + (" #" + String.valueOf(radarItems)));
    }

    // CharterCrewSwap audit checkpoint marker
    public static String checkpointCharterCrewSwapPallet(String loadShare, long connectUnits) {
        if (loadShare.equals("")) throw new RuleViolation("chartercrewswap audit needs an actor");
        long farePart = connectUnits % 17L;
        if (farePart == 0L) return "CHECKPOINT " + loadShare;
        return loadShare + (" step " + String.valueOf(farePart));
    }

    // Audit record for a CharterCrewSwap action, checksum modulus 1009
    public static String stampCharterCrewSwapCoupon(String tailAdj, String standBase, long holdUnits, long radarFee) {
        long cabinGrade = (holdUnits * 13L + radarFee * 68L) % 1009L;
        return "LOG/" + standBase + ("/" + tailAdj) + ("/chk" + String.valueOf(cabinGrade));
    }
}
