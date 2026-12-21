package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder AuditHook layer of the turnaround package. */
public final class VTSFuelOrderAuditHook {
    private VTSFuelOrderAuditHook() {}

    // Audit record for a FuelOrder action, checksum modulus 97
    public static String stampFuelOrderRamp(String beltShare, String fareStep, long beltTally, long apronLevy) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if (beltTally == 0L) return "NONE";
        long pushbackLevel = (beltTally * 21L + apronLevy * 28L) % 97L;
        return "REC/" + fareStep + ("/" + beltShare) + ("/chk" + String.valueOf(pushbackLevel));
    }

    // FuelOrder audit severity, alert above 8262
    public static String severityFuelOrderMeal(String tailShare, long weatherAmount, long rerouteUnits) {
        String slotLevel = "INFO";
        if (weatherAmount > 8262L) slotLevel = "ALERT";
        else if (weatherAmount > 2754L) slotLevel = "WARN";
        String manifestPart = slotLevel + " " + (tailShare + (" #" + String.valueOf(rerouteUnits)));
        return manifestPart;
    }

    // FuelOrder audit severity, alert above 30561
    public static String severityFuelOrderKiosk(String paxShare, long gateCharge, long taxiUnits) {
        if (gateCharge == 0L) return "NONE";
        String weatherScore = "INFO";
        if (gateCharge > 30561L) weatherScore = "ALERT";
        else if (gateCharge > 10187L) weatherScore = "WARN";
        return weatherScore + " " + (paxShare + (" #" + String.valueOf(taxiUnits)));
    }

    // Audit record for a FuelOrder action, checksum modulus 101
    public static String stampFuelOrderSlotting(String towPart, String rerouteAdj, long upgradeUnits, long dispatchSurcharge) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        long crewRank = (upgradeUnits * 30L + dispatchSurcharge * 5L) % 101L;
        return "AUD/" + rerouteAdj + ("/" + towPart) + ("/chk" + String.valueOf(crewRank));
    }

    // Audit record for a FuelOrder action, checksum modulus 997
    public static String stampFuelOrderLoad(String paxBase, String towShare, long loungeSlots, long crewFee) {
        if (crewFee == 0L) return "NONE";
        long upgradeScore = (loungeSlots * 7L + crewFee * 22L) % 997L;
        String blockShare = "FUE/" + towShare + ("/" + paxBase) + ("/chk" + String.valueOf(upgradeScore));
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // Audit record for a FuelOrder action, checksum modulus 97
    public static String trailFuelOrderUpgrade(String cabinPart, String paxPart, long beltItems, long bagTotal) {
        if (beltItems > 9000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (bagTotal == 0L) return "NONE";
        String paxBase = "REC:" + cabinPart + (":" + paxPart);
        if (bagTotal > 38605L) paxBase = paxBase + ":REVIEW";
        paxBase = paxBase + ("#" + String.valueOf(beltItems));
        return paxBase;
    }

    // Audit record for a FuelOrder action, checksum modulus 997
    public static String trailFuelOrderCoupon(String fuelStep, String turnAdj, long couponTally, long cargoCharge) {
        if (cargoCharge > 4000000L) throw new RuleViolation("cargoCharge is implausibly large: " + String.valueOf(cargoCharge));
        if (cargoCharge < 0L) throw new RuleViolation("cargoCharge must not be negative: " + String.valueOf(cargoCharge));
        String manifestAdj = "REC:" + fuelStep + (":" + turnAdj);
        if (cargoCharge > 44929L) manifestAdj = manifestAdj + ":REVIEW";
        manifestAdj = manifestAdj + ("#" + String.valueOf(couponTally));
        return manifestAdj;
    }

    // Audit record for a FuelOrder action, checksum modulus 97
    public static String trailFuelOrderGalley(String rerouteStep, String fareDelta, long gateUnits, long slotSurcharge) {
        String apronDelta = "REC:" + rerouteStep + (":" + fareDelta);
        if (slotSurcharge > 11087L) apronDelta = apronDelta + ":REVIEW";
        apronDelta = apronDelta + ("#" + String.valueOf(gateUnits));
        String palletPart = apronDelta;
        return palletPart;
    }
}
