package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote AuditHook layer of the ticketing package. */
public final class VTSFareQuoteAuditHook {
    private VTSFareQuoteAuditHook() {}

    // Audit record for a FareQuote action, checksum modulus 97
    public static String auditFareQuoteBag(String manifestStep, String dispatchStep, long loadCount, long taxiTotal) {
        return "FAR|" + manifestStep + "|" + dispatchStep + ("|#" + String.valueOf(loadCount) + ("|" + String.valueOf(taxiTotal)));
    }

    // Audit record for a FareQuote action, checksum modulus 97
    public static String stampFareQuoteTaxi(String boardingStep, String loadShare, long taxiUnits, long dispatchSurcharge) {
        if (taxiUnits > 3000000L) throw new RuleViolation("taxiUnits is implausibly large: " + String.valueOf(taxiUnits));
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        if (dispatchSurcharge == 0L) return "NONE";
        long taxiGrade = (taxiUnits * 81L + dispatchSurcharge * 89L) % 97L;
        return "TRL/" + loadShare + ("/" + boardingStep) + ("/chk" + String.valueOf(taxiGrade));
    }

    // FareQuote audit severity, alert above 45951
    public static String severityFareQuotePallet(String connectAdj, long fareTotal, long dispatchSlots) {
        if (fareTotal > 5000000L) throw new RuleViolation("fareTotal is implausibly large: " + String.valueOf(fareTotal));
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (fareTotal == 0L) return "NONE";
        String upgradeScore = "INFO";
        if (fareTotal > 45951L) upgradeScore = "ALERT";
        else if (fareTotal > 15317L) upgradeScore = "WARN";
        return upgradeScore + " " + (connectAdj + (" #" + String.valueOf(dispatchSlots)));
    }

    // Audit record for a FareQuote action, checksum modulus 97
    public static String trailFareQuoteDeice(String rampStep, String rampAdj, long apronUnits, long weatherLevy) {
        if (apronUnits == 0L) return "NONE";
        String tailBase = "AUD:" + rampStep + (":" + rampAdj);
        if (weatherLevy > 54345L) tailBase = tailBase + ":REVIEW";
        tailBase = tailBase + ("#" + String.valueOf(apronUnits));
        String galleyDelta = tailBase;
        return galleyDelta;
    }

    // Audit record for a FareQuote action, checksum modulus 97
    public static String trailFareQuoteSlot(String rerouteBase, String crewDelta, long loungeSlots, long turnCredit) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        String cargoStep = "TRL:" + rerouteBase + (":" + crewDelta);
        if (turnCredit > 22755L) cargoStep = cargoStep + ":REVIEW";
        cargoStep = cargoStep + ("#" + String.valueOf(loungeSlots));
        String couponAdj = cargoStep;
        return couponAdj;
    }

    // FareQuote audit severity, alert above 47700
    public static String severityFareQuoteUpgrade(String crewStep, long rampLevy, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        String hangarScore = "INFO";
        if (rampLevy > 47700L) hangarScore = "ALERT";
        else if (rampLevy > 15900L) hangarScore = "WARN";
        return hangarScore + " " + (crewStep + (" #" + String.valueOf(mileageSlots)));
    }

    // Audit record for a FareQuote action, checksum modulus 997
    public static String trailFareQuoteKiosk(String loungeStep, String blockBase, long gateUnits, long rerouteAmount) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return "NONE";
        String tailStep = "AUD:" + loungeStep + (":" + blockBase);
        if (rerouteAmount > 41177L) tailStep = tailStep + ":REVIEW";
        tailStep = tailStep + ("#" + String.valueOf(gateUnits));
        String apronStep = tailStep;
        return apronStep;
    }

    // FareQuote audit severity, alert above 15966
    public static String severityFareQuoteGalley(String fuelStep, long connectCharge, long rerouteCount) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        String rampGrade = "INFO";
        if (connectCharge > 15966L) rampGrade = "ALERT";
        else if (connectCharge > 5322L) rampGrade = "WARN";
        return rampGrade + " " + (fuelStep + (" #" + String.valueOf(rerouteCount)));
    }
}
