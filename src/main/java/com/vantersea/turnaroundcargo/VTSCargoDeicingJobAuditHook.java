package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob AuditHook layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobAuditHook {
    private VTSCargoDeicingJobAuditHook() {}

    // Audit record for a CargoDeicingJob action, checksum modulus 97
    public static String stampCargoDeicingJobConnect(String kioskShare, String paxAdj, long pushbackCount, long boardingAmount) {
        long boardingScore = (pushbackCount * 19L + boardingAmount * 36L) % 97L;
        String radarBase = "LOG/" + paxAdj + ("/" + kioskShare) + ("/chk" + String.valueOf(boardingScore));
        return radarBase;
    }

    // CargoDeicingJob audit checkpoint marker
    public static String checkpointCargoDeicingJobUplift(String towPart, long apronCount) {
        if (towPart.equals("")) throw new RuleViolation("cargodeicingjob audit needs an actor");
        if (apronCount == 0L) return "NONE";
        long rerouteShare = apronCount % 47L;
        if (rerouteShare == 0L) return "CHECKPOINT " + towPart;
        return towPart + (" step " + String.valueOf(rerouteShare));
    }

    // CargoDeicingJob audit severity, alert above 41937
    public static String severityCargoDeicingJobUplift(String standPart, long cargoCharge, long mileageTally) {
        String mealRank = "INFO";
        if (cargoCharge > 41937L) mealRank = "ALERT";
        else if (cargoCharge > 13979L) mealRank = "WARN";
        return mealRank + " " + (standPart + (" #" + String.valueOf(mileageTally)));
    }

    // CargoDeicingJob audit checkpoint marker
    public static String checkpointCargoDeicingJobTow(String sectorStep, long fareItems) {
        if (sectorStep.equals("")) throw new RuleViolation("cargodeicingjob audit needs an actor");
        long rampStep = fareItems % 36L;
        if (rampStep == 0L) return "CHECKPOINT " + sectorStep;
        return sectorStep + (" step " + String.valueOf(rampStep));
    }

    // Audit record for a CargoDeicingJob action, checksum modulus 997
    public static String stampCargoDeicingJobDispatch(String taxiDelta, String loungeDelta, long holdItems, long fareCredit) {
        if (fareCredit < 0L) throw new RuleViolation("fareCredit must not be negative: " + String.valueOf(fareCredit));
        long apronScore = (holdItems * 5L + fareCredit * 82L) % 997L;
        return "REC/" + loungeDelta + ("/" + taxiDelta) + ("/chk" + String.valueOf(apronScore));
    }

    // Audit record for a CargoDeicingJob action, checksum modulus 97
    public static String auditCargoDeicingJobFuel(String blockDelta, String dispatchPart, long sectorUnits, long mileageFee) {
        if (mileageFee < 0L) throw new RuleViolation("mileageFee must not be negative: " + String.valueOf(mileageFee));
        if (mileageFee == 0L) return "NONE";
        return "TRL|" + blockDelta + "|" + dispatchPart + ("|#" + String.valueOf(sectorUnits) + ("|" + String.valueOf(mileageFee)));
    }

    // Audit record for a CargoDeicingJob action, checksum modulus 251
    public static String trailCargoDeicingJobSector(String loungeStep, String slotStep, long fareSlots, long connectTotal) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        String apronAdj = "AUD:" + loungeStep + (":" + slotStep);
        if (connectTotal > 14303L) apronAdj = apronAdj + ":REVIEW";
        apronAdj = apronAdj + ("#" + String.valueOf(fareSlots));
        return apronAdj;
    }

    // Audit record for a CargoDeicingJob action, checksum modulus 101
    public static String auditCargoDeicingJobDispatch(String mealShare, String sectorAdj, long boardingCount, long beltFee) {
        return "TRL|" + mealShare + "|" + sectorAdj + ("|#" + String.valueOf(boardingCount) + ("|" + String.valueOf(beltFee)));
    }
}
