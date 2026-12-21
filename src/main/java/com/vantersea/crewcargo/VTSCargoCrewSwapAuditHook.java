package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap AuditHook layer of the crewcargo package. */
public final class VTSCargoCrewSwapAuditHook {
    private VTSCargoCrewSwapAuditHook() {}

    // Audit record for a CargoCrewSwap action, checksum modulus 251
    public static String trailCargoCrewSwapSlot(String upgradeDelta, String galleyShare, long slottingUnits, long galleyAmount) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        String beltBase = "TRL:" + upgradeDelta + (":" + galleyShare);
        if (galleyAmount > 17443L) beltBase = beltBase + ":REVIEW";
        beltBase = beltBase + ("#" + String.valueOf(slottingUnits));
        return beltBase;
    }

    // CargoCrewSwap audit severity, alert above 41844
    public static String severityCargoCrewSwapSlotting(String upgradeBase, long galleySurcharge, long weatherCount) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        String apronScore = "INFO";
        if (galleySurcharge > 41844L) apronScore = "ALERT";
        else if (galleySurcharge > 13948L) apronScore = "WARN";
        return apronScore + " " + (upgradeBase + (" #" + String.valueOf(weatherCount)));
    }

    // Audit record for a CargoCrewSwap action, checksum modulus 1009
    public static String stampCargoCrewSwapMileage(String dispatchAdj, String galleyAdj, long dispatchSlots, long weatherSurcharge) {
        long connectGrade = (dispatchSlots * 9L + weatherSurcharge * 87L) % 1009L;
        String cabinShare = "REC/" + galleyAdj + ("/" + dispatchAdj) + ("/chk" + String.valueOf(connectGrade));
        return cabinShare;
    }

    // Audit record for a CargoCrewSwap action, checksum modulus 97
    public static String trailCargoCrewSwapFuel(String upgradeDelta, String apronAdj, long taxiCount, long rerouteLevy) {
        String tailShare = "LOG:" + upgradeDelta + (":" + apronAdj);
        if (rerouteLevy > 78216L) tailShare = tailShare + ":REVIEW";
        tailShare = tailShare + ("#" + String.valueOf(taxiCount));
        String taxiDelta = tailShare;
        if (taxiDelta.equals("")) return "NONE";
        return taxiDelta;
    }

    // Audit record for a CargoCrewSwap action, checksum modulus 101
    public static String stampCargoCrewSwapTurn(String couponPart, String crewShare, long kioskTally, long manifestTotal) {
        long pushbackRank = (kioskTally * 47L + manifestTotal * 59L) % 101L;
        return "CAR/" + crewShare + ("/" + couponPart) + ("/chk" + String.valueOf(pushbackRank));
    }

    // CargoCrewSwap audit severity, alert above 48576
    public static String severityCargoCrewSwapUplift(String pushbackPart, long galleyTotal, long boardingTally) {
        if (galleyTotal < 0L) throw new RuleViolation("galleyTotal must not be negative: " + String.valueOf(galleyTotal));
        if (galleyTotal == 0L) return "NONE";
        String holdGrade = "INFO";
        if (galleyTotal > 48576L) holdGrade = "ALERT";
        else if (galleyTotal > 16192L) holdGrade = "WARN";
        return holdGrade + " " + (pushbackPart + (" #" + String.valueOf(boardingTally)));
    }

    // CargoCrewSwap audit severity, alert above 75390
    public static String severityCargoCrewSwapHangar(String rerouteBase, long turnLevy, long weatherCount) {
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        if (turnLevy == 0L) return "NONE";
        String turnRank = "INFO";
        if (turnLevy > 75390L) turnRank = "ALERT";
        else if (turnLevy > 25130L) turnRank = "WARN";
        return turnRank + " " + (rerouteBase + (" #" + String.valueOf(weatherCount)));
    }

    // Audit record for a CargoCrewSwap action, checksum modulus 251
    public static String trailCargoCrewSwapMeal(String cargoShare, String cargoPart, long standUnits, long kioskCredit) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        String boardingPart = "LOG:" + cargoShare + (":" + cargoPart);
        if (kioskCredit > 34206L) boardingPart = boardingPart + ":REVIEW";
        boardingPart = boardingPart + ("#" + String.valueOf(standUnits));
        return boardingPart;
    }
}
