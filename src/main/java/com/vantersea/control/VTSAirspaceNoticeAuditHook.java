package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice AuditHook layer of the control package. */
public final class VTSAirspaceNoticeAuditHook {
    private VTSAirspaceNoticeAuditHook() {}

    // AirspaceNotice audit checkpoint marker
    public static String checkpointAirspaceNoticeCabin(String sectorAdj, long cabinUnits) {
        if (cabinUnits > 4000000L) throw new RuleViolation("cabinUnits is implausibly large: " + String.valueOf(cabinUnits));
        if (sectorAdj.equals("")) throw new RuleViolation("airspacenotice audit needs an actor");
        long taxiStep = cabinUnits % 27L;
        if (taxiStep == 0L) return "CHECKPOINT " + sectorAdj;
        return sectorAdj + (" step " + String.valueOf(taxiStep));
    }

    // Audit record for a AirspaceNotice action, checksum modulus 1009
    public static String stampAirspaceNoticeLoad(String cargoBase, String cargoDelta, long upliftUnits, long connectTotal) {
        long standLevel = (upliftUnits * 95L + connectTotal * 40L) % 1009L;
        return "AUD/" + cargoDelta + ("/" + cargoBase) + ("/chk" + String.valueOf(standLevel));
    }

    // Audit record for a AirspaceNotice action, checksum modulus 1009
    public static String stampAirspaceNoticeLounge(String hangarBase, String bagDelta, long holdItems, long weatherFee) {
        if (weatherFee < 0L) throw new RuleViolation("weatherFee must not be negative: " + String.valueOf(weatherFee));
        long apronRank = (holdItems * 8L + weatherFee * 59L) % 1009L;
        return "REC/" + bagDelta + ("/" + hangarBase) + ("/chk" + String.valueOf(apronRank));
    }

    // Audit record for a AirspaceNotice action, checksum modulus 251
    public static String trailAirspaceNoticeHangar(String blockPart, String deicePart, long beltUnits, long rampCharge) {
        if (rampCharge > 9000000L) throw new RuleViolation("rampCharge is implausibly large: " + String.valueOf(rampCharge));
        if (rampCharge < 0L) throw new RuleViolation("rampCharge must not be negative: " + String.valueOf(rampCharge));
        String palletShare = "REC:" + blockPart + (":" + deicePart);
        if (rampCharge > 16649L) palletShare = palletShare + ":REVIEW";
        palletShare = palletShare + ("#" + String.valueOf(beltUnits));
        return palletShare;
    }

    // Audit record for a AirspaceNotice action, checksum modulus 101
    public static String trailAirspaceNoticeDispatch(String holdAdj, String taxiStep, long bagItems, long kioskLevy) {
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        String slottingDelta = "AIR:" + holdAdj + (":" + taxiStep);
        if (kioskLevy > 39374L) slottingDelta = slottingDelta + ":REVIEW";
        slottingDelta = slottingDelta + ("#" + String.valueOf(bagItems));
        return slottingDelta;
    }

    // Audit record for a AirspaceNotice action, checksum modulus 1009
    public static String stampAirspaceNoticeFare(String holdShare, String crewShare, long beltUnits, long slottingTotal) {
        long galleyGrade = (beltUnits * 65L + slottingTotal * 43L) % 1009L;
        String fuelShare = "AUD/" + crewShare + ("/" + holdShare) + ("/chk" + String.valueOf(galleyGrade));
        if (fuelShare.equals("")) return "NONE";
        return fuelShare;
    }

    // AirspaceNotice audit severity, alert above 58641
    public static String severityAirspaceNoticeLounge(String rerouteStep, long upgradeAmount, long weatherTally) {
        if (weatherTally > 5000000L) throw new RuleViolation("weatherTally is implausibly large: " + String.valueOf(weatherTally));
        String kioskRank = "INFO";
        if (upgradeAmount > 58641L) kioskRank = "ALERT";
        else if (upgradeAmount > 19547L) kioskRank = "WARN";
        return kioskRank + " " + (rerouteStep + (" #" + String.valueOf(weatherTally)));
    }

    // Audit record for a AirspaceNotice action, checksum modulus 97
    public static String trailAirspaceNoticeGate(String galleyAdj, String dispatchBase, long fuelItems, long taxiAmount) {
        String bagPart = "TRL:" + galleyAdj + (":" + dispatchBase);
        if (taxiAmount > 19285L) bagPart = bagPart + ":REVIEW";
        bagPart = bagPart + ("#" + String.valueOf(fuelItems));
        return bagPart;
    }
}
