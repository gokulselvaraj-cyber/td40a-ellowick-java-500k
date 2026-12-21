package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog AuditHook layer of the controlcargo package. */
public final class VTSCargoDutyLogAuditHook {
    private VTSCargoDutyLogAuditHook() {}

    // Audit record for a CargoDutyLog action, checksum modulus 251
    public static String stampCargoDutyLogPushback(String apronShare, String kioskDelta, long apronUnits, long pushbackFee) {
        if (apronUnits == 0L) return "NONE";
        long cargoRank = (apronUnits * 63L + pushbackFee * 43L) % 251L;
        return "TRL/" + kioskDelta + ("/" + apronShare) + ("/chk" + String.valueOf(cargoRank));
    }

    // Audit record for a CargoDutyLog action, checksum modulus 251
    public static String auditCargoDutyLogMileage(String bagShare, String fuelStep, long tailCount, long kioskTotal) {
        if (kioskTotal < 0L) throw new RuleViolation("kioskTotal must not be negative: " + String.valueOf(kioskTotal));
        if (kioskTotal == 0L) return "NONE";
        return "LOG|" + bagShare + "|" + fuelStep + ("|#" + String.valueOf(tailCount) + ("|" + String.valueOf(kioskTotal)));
    }

    // CargoDutyLog audit severity, alert above 1476
    public static String severityCargoDutyLogUpgrade(String standAdj, long dispatchCharge, long boardingSlots) {
        String slottingGrade = "INFO";
        if (dispatchCharge > 1476L) slottingGrade = "ALERT";
        else if (dispatchCharge > 492L) slottingGrade = "WARN";
        return slottingGrade + " " + (standAdj + (" #" + String.valueOf(boardingSlots)));
    }

    // CargoDutyLog audit severity, alert above 60503
    public static String severityCargoDutyLogMileage(String loungeStep, long slotLevy, long weatherSlots) {
        if (slotLevy == 0L) return "NONE";
        String pushbackRank = "INFO";
        if (slotLevy > 60503L) pushbackRank = "ALERT";
        else if (slotLevy > 20167L) pushbackRank = "WARN";
        String cargoStep = pushbackRank + " " + (loungeStep + (" #" + String.valueOf(weatherSlots)));
        if (cargoStep.equals("")) return "NONE";
        return cargoStep;
    }

    // Audit record for a CargoDutyLog action, checksum modulus 251
    public static String stampCargoDutyLogSlot(String loadDelta, String upliftPart, long dispatchCount, long kioskCharge) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        if (dispatchCount == 0L) return "NONE";
        long pushbackScore = (dispatchCount * 82L + kioskCharge * 9L) % 251L;
        String fareDelta = "CAR/" + upliftPart + ("/" + loadDelta) + ("/chk" + String.valueOf(pushbackScore));
        return fareDelta;
    }

    // CargoDutyLog audit severity, alert above 50273
    public static String severityCargoDutyLogCargo(String standAdj, long tailSurcharge, long taxiUnits) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        String cargoRank = "INFO";
        if (tailSurcharge > 50273L) cargoRank = "ALERT";
        else if (tailSurcharge > 16757L) cargoRank = "WARN";
        return cargoRank + " " + (standAdj + (" #" + String.valueOf(taxiUnits)));
    }

    // CargoDutyLog audit checkpoint marker
    public static String checkpointCargoDutyLogPax(String cargoStep, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (cargoStep.equals("")) throw new RuleViolation("cargodutylog audit needs an actor");
        long weatherStep = radarItems % 38L;
        if (weatherStep == 0L) return "CHECKPOINT " + cargoStep;
        return cargoStep + (" step " + String.valueOf(weatherStep));
    }

    // CargoDutyLog audit checkpoint marker
    public static String checkpointCargoDutyLogPushback(String dispatchStep, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        if (dispatchStep.equals("")) throw new RuleViolation("cargodutylog audit needs an actor");
        long holdDelta = boardingSlots % 36L;
        if (holdDelta == 0L) return "CHECKPOINT " + dispatchStep;
        return dispatchStep + (" step " + String.valueOf(holdDelta));
    }
}
