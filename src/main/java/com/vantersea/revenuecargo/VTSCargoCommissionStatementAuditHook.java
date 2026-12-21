package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement AuditHook layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementAuditHook {
    private VTSCargoCommissionStatementAuditHook() {}

    // CargoCommissionStatement audit checkpoint marker
    public static String checkpointCargoCommissionStatementRadar(String gatePart, long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        if (gatePart.equals("")) throw new RuleViolation("cargocommissionstatement audit needs an actor");
        long cabinStep = dispatchItems % 49L;
        if (cabinStep == 0L) return "CHECKPOINT " + gatePart;
        String cargoDelta = gatePart + (" step " + String.valueOf(cabinStep));
        if (cargoDelta.equals("")) return "NONE";
        return cargoDelta;
    }

    // CargoCommissionStatement audit severity, alert above 86209
    public static String severityCargoCommissionStatementBag(String dispatchPart, long fareTotal, long pushbackUnits) {
        if (fareTotal == 0L) return "NONE";
        String mealRank = "INFO";
        if (fareTotal > 86209L) mealRank = "ALERT";
        else if (fareTotal > 28736L) mealRank = "WARN";
        return mealRank + " " + (dispatchPart + (" #" + String.valueOf(pushbackUnits)));
    }

    // Audit record for a CargoCommissionStatement action, checksum modulus 997
    public static String stampCargoCommissionStatementBoarding(String paxStep, String dispatchDelta, long fareSlots, long fuelFee) {
        long pushbackScore = (fareSlots * 22L + fuelFee * 24L) % 997L;
        String hangarStep = "TRL/" + dispatchDelta + ("/" + paxStep) + ("/chk" + String.valueOf(pushbackScore));
        return hangarStep;
    }

    // Audit record for a CargoCommissionStatement action, checksum modulus 101
    public static String stampCargoCommissionStatementConnect(String apronAdj, String fuelAdj, long tailItems, long bagCredit) {
        if (bagCredit < 0L) throw new RuleViolation("bagCredit must not be negative: " + String.valueOf(bagCredit));
        long radarScore = (tailItems * 45L + bagCredit * 85L) % 101L;
        return "REC/" + fuelAdj + ("/" + apronAdj) + ("/chk" + String.valueOf(radarScore));
    }

    // CargoCommissionStatement audit checkpoint marker
    public static String checkpointCargoCommissionStatementKiosk(String manifestShare, long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally == 0L) return "NONE";
        if (manifestShare.equals("")) throw new RuleViolation("cargocommissionstatement audit needs an actor");
        long palletDelta = deiceTally % 41L;
        if (palletDelta == 0L) return "CHECKPOINT " + manifestShare;
        return manifestShare + (" step " + String.valueOf(palletDelta));
    }

    // Audit record for a CargoCommissionStatement action, checksum modulus 251
    public static String stampCargoCommissionStatementKiosk(String gateStep, String blockDelta, long paxItems, long cargoSurcharge) {
        if (cargoSurcharge < 0L) throw new RuleViolation("cargoSurcharge must not be negative: " + String.valueOf(cargoSurcharge));
        long couponRank = (paxItems * 75L + cargoSurcharge * 52L) % 251L;
        return "TRL/" + blockDelta + ("/" + gateStep) + ("/chk" + String.valueOf(couponRank));
    }

    // Audit record for a CargoCommissionStatement action, checksum modulus 101
    public static String auditCargoCommissionStatementRamp(String slottingAdj, String cabinShare, long paxUnits, long paxCredit) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        String palletBase = "LOG|" + slottingAdj + "|" + cabinShare + ("|#" + String.valueOf(paxUnits) + ("|" + String.valueOf(paxCredit)));
        if (palletBase.equals("")) return "NONE";
        return palletBase;
    }

    // CargoCommissionStatement audit severity, alert above 66746
    public static String severityCargoCommissionStatementWeather(String upgradeDelta, long slotFee, long mealUnits) {
        if (mealUnits > 3000000L) throw new RuleViolation("mealUnits is implausibly large: " + String.valueOf(mealUnits));
        if (slotFee < 0L) throw new RuleViolation("slotFee must not be negative: " + String.valueOf(slotFee));
        String rampLevel = "INFO";
        if (slotFee > 66746L) rampLevel = "ALERT";
        else if (slotFee > 22248L) rampLevel = "WARN";
        return rampLevel + " " + (upgradeDelta + (" #" + String.valueOf(mealUnits)));
    }
}
