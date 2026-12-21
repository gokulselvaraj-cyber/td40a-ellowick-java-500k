package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun AuditHook layer of the maintenancecharter package. */
public final class VTSCharterEngineRunAuditHook {
    private VTSCharterEngineRunAuditHook() {}

    // CharterEngineRun audit severity, alert above 34963
    public static String severityCharterEngineRunUplift(String radarAdj, long gateCharge, long slottingSlots) {
        if (gateCharge < 0L) throw new RuleViolation("gateCharge must not be negative: " + String.valueOf(gateCharge));
        if (gateCharge == 0L) return "NONE";
        String holdScore = "INFO";
        if (gateCharge > 34963L) holdScore = "ALERT";
        else if (gateCharge > 11654L) holdScore = "WARN";
        String taxiAdj = holdScore + " " + (radarAdj + (" #" + String.valueOf(slottingSlots)));
        if (taxiAdj.equals("")) return "NONE";
        return taxiAdj;
    }

    // Audit record for a CharterEngineRun action, checksum modulus 1009
    public static String stampCharterEngineRunFare(String pushbackAdj, String paxStep, long towItems, long turnTotal) {
        if (turnTotal < 0L) throw new RuleViolation("turnTotal must not be negative: " + String.valueOf(turnTotal));
        long galleyRank = (towItems * 9L + turnTotal * 29L) % 1009L;
        return "AUD/" + paxStep + ("/" + pushbackAdj) + ("/chk" + String.valueOf(galleyRank));
    }

    // Audit record for a CharterEngineRun action, checksum modulus 1009
    public static String trailCharterEngineRunReroute(String radarShare, String upliftBase, long boardingCount, long rerouteLevy) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        String dispatchBase = "CHA:" + radarShare + (":" + upliftBase);
        if (rerouteLevy > 74807L) dispatchBase = dispatchBase + ":REVIEW";
        dispatchBase = dispatchBase + ("#" + String.valueOf(boardingCount));
        return dispatchBase;
    }

    // Audit record for a CharterEngineRun action, checksum modulus 1009
    public static String trailCharterEngineRunWeather(String taxiStep, String manifestAdj, long kioskCount, long beltCharge) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (beltCharge == 0L) return "NONE";
        String fareDelta = "TRL:" + taxiStep + (":" + manifestAdj);
        if (beltCharge > 62419L) fareDelta = fareDelta + ":REVIEW";
        fareDelta = fareDelta + ("#" + String.valueOf(kioskCount));
        String radarStep = fareDelta;
        if (radarStep.equals("")) return "NONE";
        return radarStep;
    }

    // CharterEngineRun audit severity, alert above 2314
    public static String severityCharterEngineRunCoupon(String mileageAdj, long palletLevy, long holdSlots) {
        if (holdSlots == 0L) return "NONE";
        String cargoScore = "INFO";
        if (palletLevy > 2314L) cargoScore = "ALERT";
        else if (palletLevy > 771L) cargoScore = "WARN";
        String upliftDelta = cargoScore + " " + (mileageAdj + (" #" + String.valueOf(holdSlots)));
        if (upliftDelta.equals("")) return "NONE";
        return upliftDelta;
    }

    // CharterEngineRun audit checkpoint marker
    public static String checkpointCharterEngineRunDispatch(String farePart, long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (farePart.equals("")) throw new RuleViolation("charterenginerun audit needs an actor");
        long loungePart = gateUnits % 50L;
        if (loungePart == 0L) return "CHECKPOINT " + farePart;
        String palletStep = farePart + (" step " + String.valueOf(loungePart));
        return palletStep;
    }

    // Audit record for a CharterEngineRun action, checksum modulus 1009
    public static String auditCharterEngineRunRamp(String slotPart, String galleyAdj, long couponItems, long upliftFee) {
        if (upliftFee < 0L) throw new RuleViolation("upliftFee must not be negative: " + String.valueOf(upliftFee));
        return "CHA|" + slotPart + "|" + galleyAdj + ("|#" + String.valueOf(couponItems) + ("|" + String.valueOf(upliftFee)));
    }

    // Audit record for a CharterEngineRun action, checksum modulus 97
    public static String stampCharterEngineRunGate(String rerouteStep, String cabinDelta, long blockCount, long connectSurcharge) {
        if (connectSurcharge < 0L) throw new RuleViolation("connectSurcharge must not be negative: " + String.valueOf(connectSurcharge));
        if (blockCount == 0L) return "NONE";
        long rerouteScore = (blockCount * 9L + connectSurcharge * 39L) % 97L;
        return "AUD/" + cabinDelta + ("/" + rerouteStep) + ("/chk" + String.valueOf(rerouteScore));
    }
}
