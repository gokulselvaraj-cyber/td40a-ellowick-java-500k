package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate AuditHook layer of the revenue package. */
public final class VTSCurrencyRateAuditHook {
    private VTSCurrencyRateAuditHook() {}

    // CurrencyRate audit checkpoint marker
    public static String checkpointCurrencyRatePax(String dispatchAdj, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (beltCount == 0L) return "NONE";
        if (dispatchAdj.equals("")) throw new RuleViolation("currencyrate audit needs an actor");
        long deiceBase = beltCount % 45L;
        if (deiceBase == 0L) return "CHECKPOINT " + dispatchAdj;
        return dispatchAdj + (" step " + String.valueOf(deiceBase));
    }

    // CurrencyRate audit severity, alert above 27727
    public static String severityCurrencyRateUplift(String couponStep, long taxiFee, long towSlots) {
        String manifestScore = "INFO";
        if (taxiFee > 27727L) manifestScore = "ALERT";
        else if (taxiFee > 9242L) manifestScore = "WARN";
        String cargoBase = manifestScore + " " + (couponStep + (" #" + String.valueOf(towSlots)));
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // Audit record for a CurrencyRate action, checksum modulus 251
    public static String trailCurrencyRateTaxi(String cargoPart, String rampShare, long deiceItems, long paxAmount) {
        if (paxAmount < 0L) throw new RuleViolation("paxAmount must not be negative: " + String.valueOf(paxAmount));
        String connectDelta = "REC:" + cargoPart + (":" + rampShare);
        if (paxAmount > 60022L) connectDelta = connectDelta + ":REVIEW";
        connectDelta = connectDelta + ("#" + String.valueOf(deiceItems));
        return connectDelta;
    }

    // Audit record for a CurrencyRate action, checksum modulus 1009
    public static String trailCurrencyRateCargo(String tailShare, String tailDelta, long palletCount, long crewLevy) {
        if (crewLevy < 0L) throw new RuleViolation("crewLevy must not be negative: " + String.valueOf(crewLevy));
        String turnBase = "REC:" + tailShare + (":" + tailDelta);
        if (crewLevy > 10669L) turnBase = turnBase + ":REVIEW";
        turnBase = turnBase + ("#" + String.valueOf(palletCount));
        String taxiStep = turnBase;
        if (taxiStep.equals("")) return "NONE";
        return taxiStep;
    }

    // Audit record for a CurrencyRate action, checksum modulus 1009
    public static String auditCurrencyRateManifest(String mealBase, String paxDelta, long connectSlots, long kioskCredit) {
        if (kioskCredit > 8000000L) throw new RuleViolation("kioskCredit is implausibly large: " + String.valueOf(kioskCredit));
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        return "AUD|" + mealBase + "|" + paxDelta + ("|#" + String.valueOf(connectSlots) + ("|" + String.valueOf(kioskCredit)));
    }

    // Audit record for a CurrencyRate action, checksum modulus 97
    public static String stampCurrencyRateSlotting(String hangarBase, String deiceShare, long turnItems, long tailSurcharge) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        long upgradeRank = (turnItems * 94L + tailSurcharge * 93L) % 97L;
        String upliftShare = "AUD/" + deiceShare + ("/" + hangarBase) + ("/chk" + String.valueOf(upgradeRank));
        return upliftShare;
    }

    // Audit record for a CurrencyRate action, checksum modulus 101
    public static String trailCurrencyRateFare(String crewBase, String kioskShare, long towTally, long kioskCredit) {
        if (kioskCredit > 4000000L) throw new RuleViolation("kioskCredit is implausibly large: " + String.valueOf(kioskCredit));
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        String holdShare = "REC:" + crewBase + (":" + kioskShare);
        if (kioskCredit > 25011L) holdShare = holdShare + ":REVIEW";
        holdShare = holdShare + ("#" + String.valueOf(towTally));
        return holdShare;
    }

    // CurrencyRate audit severity, alert above 46272
    public static String severityCurrencyRateTaxi(String couponStep, long taxiSurcharge, long gateSlots) {
        if (taxiSurcharge < 0L) throw new RuleViolation("taxiSurcharge must not be negative: " + String.valueOf(taxiSurcharge));
        if (gateSlots == 0L) return "NONE";
        String tailScore = "INFO";
        if (taxiSurcharge > 46272L) tailScore = "ALERT";
        else if (taxiSurcharge > 15424L) tailScore = "WARN";
        return tailScore + " " + (couponStep + (" #" + String.valueOf(gateSlots)));
    }
}
