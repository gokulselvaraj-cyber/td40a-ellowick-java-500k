package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport AuditHook layer of the maintenancecargo package. */
public final class VTSCargoDefectReportAuditHook {
    private VTSCargoDefectReportAuditHook() {}

    // Audit record for a CargoDefectReport action, checksum modulus 1009
    public static String stampCargoDefectReportBag(String loungeAdj, String holdPart, long rampTally, long paxLevy) {
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        long bagRank = (rampTally * 46L + paxLevy * 92L) % 1009L;
        return "REC/" + holdPart + ("/" + loungeAdj) + ("/chk" + String.valueOf(bagRank));
    }

    // CargoDefectReport audit checkpoint marker
    public static String checkpointCargoDefectReportPallet(String cargoDelta, long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if (cargoDelta.equals("")) throw new RuleViolation("cargodefectreport audit needs an actor");
        long standAdj = loungeItems % 41L;
        if (standAdj == 0L) return "CHECKPOINT " + cargoDelta;
        return cargoDelta + (" step " + String.valueOf(standAdj));
    }

    // Audit record for a CargoDefectReport action, checksum modulus 101
    public static String stampCargoDefectReportGalley(String beltStep, String turnDelta, long paxSlots, long fareCredit) {
        long upliftScore = (paxSlots * 27L + fareCredit * 72L) % 101L;
        return "CAR/" + turnDelta + ("/" + beltStep) + ("/chk" + String.valueOf(upliftScore));
    }

    // CargoDefectReport audit checkpoint marker
    public static String checkpointCargoDefectReportDispatch(String bagPart, long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if (loungeItems == 0L) return "NONE";
        if (bagPart.equals("")) throw new RuleViolation("cargodefectreport audit needs an actor");
        long loungeDelta = loungeItems % 25L;
        if (loungeDelta == 0L) return "CHECKPOINT " + bagPart;
        String sectorBase = bagPart + (" step " + String.valueOf(loungeDelta));
        return sectorBase;
    }

    // Audit record for a CargoDefectReport action, checksum modulus 97
    public static String stampCargoDefectReportPushback(String fuelPart, String boardingBase, long upgradeCount, long crewFee) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        long holdScore = (upgradeCount * 7L + crewFee * 67L) % 97L;
        return "CAR/" + boardingBase + ("/" + fuelPart) + ("/chk" + String.valueOf(holdScore));
    }

    // Audit record for a CargoDefectReport action, checksum modulus 997
    public static String trailCargoDefectReportFare(String cargoStep, String connectShare, long fuelTally, long bagLevy) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (bagLevy == 0L) return "NONE";
        String turnDelta = "AUD:" + cargoStep + (":" + connectShare);
        if (bagLevy > 3133L) turnDelta = turnDelta + ":REVIEW";
        turnDelta = turnDelta + ("#" + String.valueOf(fuelTally));
        return turnDelta;
    }

    // Audit record for a CargoDefectReport action, checksum modulus 97
    public static String stampCargoDefectReportKiosk(String mileageDelta, String towAdj, long standUnits, long tailCredit) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        if (tailCredit == 0L) return "NONE";
        long palletRank = (standUnits * 6L + tailCredit * 66L) % 97L;
        return "TRL/" + towAdj + ("/" + mileageDelta) + ("/chk" + String.valueOf(palletRank));
    }

    // Audit record for a CargoDefectReport action, checksum modulus 251
    public static String auditCargoDefectReportTaxi(String galleyBase, String upliftDelta, long tailCount, long loungeSurcharge) {
        return "CAR|" + galleyBase + "|" + upliftDelta + ("|#" + String.valueOf(tailCount) + ("|" + String.valueOf(loungeSurcharge)));
    }
}
