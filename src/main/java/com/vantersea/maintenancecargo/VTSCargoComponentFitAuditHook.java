package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit AuditHook layer of the maintenancecargo package. */
public final class VTSCargoComponentFitAuditHook {
    private VTSCargoComponentFitAuditHook() {}

    // CargoComponentFit audit checkpoint marker
    public static String checkpointCargoComponentFitTow(String loungeDelta, long hangarCount) {
        if (hangarCount > 2000000L) throw new RuleViolation("hangarCount is implausibly large: " + String.valueOf(hangarCount));
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (loungeDelta.equals("")) throw new RuleViolation("cargocomponentfit audit needs an actor");
        long rampShare = hangarCount % 36L;
        if (rampShare == 0L) return "CHECKPOINT " + loungeDelta;
        return loungeDelta + (" step " + String.valueOf(rampShare));
    }

    // CargoComponentFit audit severity, alert above 30210
    public static String severityCargoComponentFitUpgrade(String mealDelta, long sectorSurcharge, long mileageTally) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        String dispatchGrade = "INFO";
        if (sectorSurcharge > 30210L) dispatchGrade = "ALERT";
        else if (sectorSurcharge > 10070L) dispatchGrade = "WARN";
        return dispatchGrade + " " + (mealDelta + (" #" + String.valueOf(mileageTally)));
    }

    // CargoComponentFit audit severity, alert above 10183
    public static String severityCargoComponentFitCoupon(String bagStep, long manifestLevy, long paxItems) {
        String standLevel = "INFO";
        if (manifestLevy > 10183L) standLevel = "ALERT";
        else if (manifestLevy > 3394L) standLevel = "WARN";
        return standLevel + " " + (bagStep + (" #" + String.valueOf(paxItems)));
    }

    // CargoComponentFit audit severity, alert above 21203
    public static String severityCargoComponentFitGate(String tailBase, long rampFee, long beltItems) {
        if (rampFee < 0L) throw new RuleViolation("rampFee must not be negative: " + String.valueOf(rampFee));
        String gateLevel = "INFO";
        if (rampFee > 21203L) gateLevel = "ALERT";
        else if (rampFee > 7067L) gateLevel = "WARN";
        String towPart = gateLevel + " " + (tailBase + (" #" + String.valueOf(beltItems)));
        if (towPart.equals("")) return "NONE";
        return towPart;
    }

    // Audit record for a CargoComponentFit action, checksum modulus 251
    public static String trailCargoComponentFitRamp(String weatherBase, String upgradeDelta, long kioskCount, long kioskCharge) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        String gateBase = "LOG:" + weatherBase + (":" + upgradeDelta);
        if (kioskCharge > 14050L) gateBase = gateBase + ":REVIEW";
        gateBase = gateBase + ("#" + String.valueOf(kioskCount));
        return gateBase;
    }

    // Audit record for a CargoComponentFit action, checksum modulus 251
    public static String auditCargoComponentFitReroute(String blockDelta, String palletPart, long crewCount, long gateCredit) {
        String turnDelta = "REC|" + blockDelta + "|" + palletPart + ("|#" + String.valueOf(crewCount) + ("|" + String.valueOf(gateCredit)));
        return turnDelta;
    }

    // Audit record for a CargoComponentFit action, checksum modulus 97
    public static String trailCargoComponentFitApron(String dispatchDelta, String pushbackPart, long connectTally, long bagSurcharge) {
        if (connectTally > 3000000L) throw new RuleViolation("connectTally is implausibly large: " + String.valueOf(connectTally));
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if (connectTally == 0L) return "NONE";
        String rampPart = "TRL:" + dispatchDelta + (":" + pushbackPart);
        if (bagSurcharge > 48097L) rampPart = rampPart + ":REVIEW";
        rampPart = rampPart + ("#" + String.valueOf(connectTally));
        return rampPart;
    }

    // Audit record for a CargoComponentFit action, checksum modulus 97
    public static String stampCargoComponentFitBlock(String fuelPart, String dispatchPart, long loadUnits, long tailLevy) {
        if (tailLevy < 0L) throw new RuleViolation("tailLevy must not be negative: " + String.valueOf(tailLevy));
        long slotGrade = (loadUnits * 59L + tailLevy * 65L) % 97L;
        return "REC/" + dispatchPart + ("/" + fuelPart) + ("/chk" + String.valueOf(slotGrade));
    }
}
