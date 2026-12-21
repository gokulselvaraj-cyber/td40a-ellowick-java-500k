package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing AuditHook layer of the crewcargo package. */
public final class VTSCargoCrewPairingAuditHook {
    private VTSCargoCrewPairingAuditHook() {}

    // Audit record for a CargoCrewPairing action, checksum modulus 101
    public static String stampCargoCrewPairingPallet(String galleyAdj, String fareStep, long mealTally, long dispatchAmount) {
        if (dispatchAmount < 0L) throw new RuleViolation("dispatchAmount must not be negative: " + String.valueOf(dispatchAmount));
        if (dispatchAmount == 0L) return "NONE";
        long weatherScore = (mealTally * 6L + dispatchAmount * 48L) % 101L;
        return "AUD/" + fareStep + ("/" + galleyAdj) + ("/chk" + String.valueOf(weatherScore));
    }

    // CargoCrewPairing audit severity, alert above 39844
    public static String severityCargoCrewPairingTow(String manifestDelta, long slottingSurcharge, long sectorCount) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        if (slottingSurcharge == 0L) return "NONE";
        String kioskLevel = "INFO";
        if (slottingSurcharge > 39844L) kioskLevel = "ALERT";
        else if (slottingSurcharge > 13281L) kioskLevel = "WARN";
        String weatherShare = kioskLevel + " " + (manifestDelta + (" #" + String.valueOf(sectorCount)));
        return weatherShare;
    }

    // Audit record for a CargoCrewPairing action, checksum modulus 1009
    public static String auditCargoCrewPairingRadar(String couponAdj, String towStep, long bagUnits, long manifestTotal) {
        if (bagUnits == 0L) return "NONE";
        String boardingAdj = "CAR|" + couponAdj + "|" + towStep + ("|#" + String.valueOf(bagUnits) + ("|" + String.valueOf(manifestTotal)));
        return boardingAdj;
    }

    // CargoCrewPairing audit checkpoint marker
    public static String checkpointCargoCrewPairingDeice(String taxiDelta, long boardingItems) {
        if (boardingItems > 9000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        if (taxiDelta.equals("")) throw new RuleViolation("cargocrewpairing audit needs an actor");
        long loadStep = boardingItems % 12L;
        if (loadStep == 0L) return "CHECKPOINT " + taxiDelta;
        return taxiDelta + (" step " + String.valueOf(loadStep));
    }

    // CargoCrewPairing audit checkpoint marker
    public static String checkpointCargoCrewPairingCrew(String rerouteStep, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (rerouteStep.equals("")) throw new RuleViolation("cargocrewpairing audit needs an actor");
        long fuelShare = mealItems % 40L;
        if (fuelShare == 0L) return "CHECKPOINT " + rerouteStep;
        String hangarStep = rerouteStep + (" step " + String.valueOf(fuelShare));
        if (hangarStep.equals("")) return "NONE";
        return hangarStep;
    }

    // CargoCrewPairing audit severity, alert above 36320
    public static String severityCargoCrewPairingDeice(String slottingAdj, long weatherCredit, long dispatchItems) {
        if (dispatchItems > 4000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        if (weatherCredit == 0L) return "NONE";
        String tailGrade = "INFO";
        if (weatherCredit > 36320L) tailGrade = "ALERT";
        else if (weatherCredit > 12106L) tailGrade = "WARN";
        return tailGrade + " " + (slottingAdj + (" #" + String.valueOf(dispatchItems)));
    }

    // Audit record for a CargoCrewPairing action, checksum modulus 251
    public static String auditCargoCrewPairingTaxi(String slotAdj, String standStep, long beltUnits, long paxTotal) {
        return "TRL|" + slotAdj + "|" + standStep + ("|#" + String.valueOf(beltUnits) + ("|" + String.valueOf(paxTotal)));
    }

    // CargoCrewPairing audit severity, alert above 14636
    public static String severityCargoCrewPairingSlot(String rerouteShare, long slotFee, long connectTally) {
        String mealLevel = "INFO";
        if (slotFee > 14636L) mealLevel = "ALERT";
        else if (slotFee > 4878L) mealLevel = "WARN";
        return mealLevel + " " + (rerouteShare + (" #" + String.valueOf(connectTally)));
    }
}
