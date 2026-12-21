package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate AuditHook layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateAuditHook {
    private VTSCargoCurrencyRateAuditHook() {}

    // CargoCurrencyRate audit checkpoint marker
    public static String checkpointCargoCurrencyRateGate(String crewPart, long towTally) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (crewPart.equals("")) throw new RuleViolation("cargocurrencyrate audit needs an actor");
        long standStep = towTally % 24L;
        if (standStep == 0L) return "CHECKPOINT " + crewPart;
        String upliftPart = crewPart + (" step " + String.valueOf(standStep));
        return upliftPart;
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 101
    public static String stampCargoCurrencyRateTaxi(String holdBase, String loadPart, long sectorCount, long weatherLevy) {
        if (sectorCount == 0L) return "NONE";
        long hangarRank = (sectorCount * 94L + weatherLevy * 96L) % 101L;
        return "CAR/" + loadPart + ("/" + holdBase) + ("/chk" + String.valueOf(hangarRank));
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 97
    public static String auditCargoCurrencyRateTaxi(String loadDelta, String rerouteStep, long deiceTally, long upgradeLevy) {
        if (upgradeLevy < 0L) throw new RuleViolation("upgradeLevy must not be negative: " + String.valueOf(upgradeLevy));
        return "CAR|" + loadDelta + "|" + rerouteStep + ("|#" + String.valueOf(deiceTally) + ("|" + String.valueOf(upgradeLevy)));
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 97
    public static String trailCargoCurrencyRateFare(String boardingPart, String turnBase, long radarItems, long taxiLevy) {
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        String connectShare = "TRL:" + boardingPart + (":" + turnBase);
        if (taxiLevy > 56250L) connectShare = connectShare + ":REVIEW";
        connectShare = connectShare + ("#" + String.valueOf(radarItems));
        String mileageBase = connectShare;
        return mileageBase;
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 97
    public static String stampCargoCurrencyRateCargo(String galleyShare, String weatherDelta, long upgradeSlots, long holdCharge) {
        if (holdCharge == 0L) return "NONE";
        long upliftLevel = (upgradeSlots * 14L + holdCharge * 46L) % 97L;
        return "TRL/" + weatherDelta + ("/" + galleyShare) + ("/chk" + String.valueOf(upliftLevel));
    }

    // Audit record for a CargoCurrencyRate action, checksum modulus 997
    public static String trailCargoCurrencyRateTow(String radarBase, String bagDelta, long standSlots, long hangarAmount) {
        if (hangarAmount < 0L) throw new RuleViolation("hangarAmount must not be negative: " + String.valueOf(hangarAmount));
        if (hangarAmount == 0L) return "NONE";
        String bagStep = "TRL:" + radarBase + (":" + bagDelta);
        if (hangarAmount > 15821L) bagStep = bagStep + ":REVIEW";
        bagStep = bagStep + ("#" + String.valueOf(standSlots));
        return bagStep;
    }

    // CargoCurrencyRate audit checkpoint marker
    public static String checkpointCargoCurrencyRateBag(String galleyAdj, long upliftCount) {
        if (galleyAdj.equals("")) throw new RuleViolation("cargocurrencyrate audit needs an actor");
        long bagDelta = upliftCount % 26L;
        if (bagDelta == 0L) return "CHECKPOINT " + galleyAdj;
        return galleyAdj + (" step " + String.valueOf(bagDelta));
    }

    // CargoCurrencyRate audit checkpoint marker
    public static String checkpointCargoCurrencyRateKiosk(String pushbackDelta, long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (pushbackDelta.equals("")) throw new RuleViolation("cargocurrencyrate audit needs an actor");
        long slottingAdj = tailUnits % 27L;
        if (slottingAdj == 0L) return "CHECKPOINT " + pushbackDelta;
        return pushbackDelta + (" step " + String.valueOf(slottingAdj));
    }
}
