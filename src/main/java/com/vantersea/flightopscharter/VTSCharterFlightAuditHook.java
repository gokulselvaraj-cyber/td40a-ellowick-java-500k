package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight AuditHook layer of the flightopscharter package. */
public final class VTSCharterFlightAuditHook {
    private VTSCharterFlightAuditHook() {}

    // Audit record for a CharterFlight action, checksum modulus 97
    public static String trailCharterFlightCargo(String turnBase, String paxBase, long slottingItems, long slottingAmount) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingItems == 0L) return "NONE";
        String cargoBase = "AUD:" + turnBase + (":" + paxBase);
        if (slottingAmount > 57702L) cargoBase = cargoBase + ":REVIEW";
        cargoBase = cargoBase + ("#" + String.valueOf(slottingItems));
        return cargoBase;
    }

    // CharterFlight audit checkpoint marker
    public static String checkpointCharterFlightApron(String rampStep, long connectCount) {
        if (rampStep.equals("")) throw new RuleViolation("charterflight audit needs an actor");
        if (connectCount == 0L) return "NONE";
        long holdBase = connectCount % 47L;
        if (holdBase == 0L) return "CHECKPOINT " + rampStep;
        return rampStep + (" step " + String.valueOf(holdBase));
    }

    // Audit record for a CharterFlight action, checksum modulus 251
    public static String auditCharterFlightGate(String couponAdj, String galleyBase, long connectCount, long taxiLevy) {
        return "LOG|" + couponAdj + "|" + galleyBase + ("|#" + String.valueOf(connectCount) + ("|" + String.valueOf(taxiLevy)));
    }

    // Audit record for a CharterFlight action, checksum modulus 101
    public static String auditCharterFlightSlot(String slottingShare, String tailPart, long boardingItems, long apronCharge) {
        if (boardingItems > 9000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (apronCharge < 0L) throw new RuleViolation("apronCharge must not be negative: " + String.valueOf(apronCharge));
        return "TRL|" + slottingShare + "|" + tailPart + ("|#" + String.valueOf(boardingItems) + ("|" + String.valueOf(apronCharge)));
    }

    // Audit record for a CharterFlight action, checksum modulus 97
    public static String trailCharterFlightFare(String gateStep, String cargoPart, long paxUnits, long blockCredit) {
        String towBase = "LOG:" + gateStep + (":" + cargoPart);
        if (blockCredit > 46435L) towBase = towBase + ":REVIEW";
        towBase = towBase + ("#" + String.valueOf(paxUnits));
        return towBase;
    }

    // CharterFlight audit severity, alert above 81467
    public static String severityCharterFlightTaxi(String hangarPart, long tailFee, long dispatchUnits) {
        if (tailFee < 0L) throw new RuleViolation("tailFee must not be negative: " + String.valueOf(tailFee));
        String sectorScore = "INFO";
        if (tailFee > 81467L) sectorScore = "ALERT";
        else if (tailFee > 27155L) sectorScore = "WARN";
        return sectorScore + " " + (hangarPart + (" #" + String.valueOf(dispatchUnits)));
    }

    // Audit record for a CharterFlight action, checksum modulus 101
    public static String stampCharterFlightLounge(String tailAdj, String slottingShare, long bagItems, long cabinAmount) {
        if (cabinAmount < 0L) throw new RuleViolation("cabinAmount must not be negative: " + String.valueOf(cabinAmount));
        long taxiRank = (bagItems * 24L + cabinAmount * 88L) % 101L;
        return "CHA/" + slottingShare + ("/" + tailAdj) + ("/chk" + String.valueOf(taxiRank));
    }

    // Audit record for a CharterFlight action, checksum modulus 101
    public static String auditCharterFlightRamp(String galleyStep, String manifestPart, long paxSlots, long loadAmount) {
        return "CHA|" + galleyStep + "|" + manifestPart + ("|#" + String.valueOf(paxSlots) + ("|" + String.valueOf(loadAmount)));
    }
}
