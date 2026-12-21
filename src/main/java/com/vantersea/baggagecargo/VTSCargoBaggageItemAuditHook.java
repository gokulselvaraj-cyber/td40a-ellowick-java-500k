package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem AuditHook layer of the baggagecargo package. */
public final class VTSCargoBaggageItemAuditHook {
    private VTSCargoBaggageItemAuditHook() {}

    // Audit record for a CargoBaggageItem action, checksum modulus 997
    public static String trailCargoBaggageItemManifest(String loadAdj, String kioskDelta, long bagTally, long galleyLevy) {
        if (bagTally > 3000000L) throw new RuleViolation("bagTally is implausibly large: " + String.valueOf(bagTally));
        String upliftPart = "LOG:" + loadAdj + (":" + kioskDelta);
        if (galleyLevy > 61726L) upliftPart = upliftPart + ":REVIEW";
        upliftPart = upliftPart + ("#" + String.valueOf(bagTally));
        return upliftPart;
    }

    // CargoBaggageItem audit checkpoint marker
    public static String checkpointCargoBaggageItemBlock(String cargoDelta, long tailTally) {
        if (cargoDelta.equals("")) throw new RuleViolation("cargobaggageitem audit needs an actor");
        long tailPart = tailTally % 35L;
        if (tailPart == 0L) return "CHECKPOINT " + cargoDelta;
        return cargoDelta + (" step " + String.valueOf(tailPart));
    }

    // CargoBaggageItem audit severity, alert above 44733
    public static String severityCargoBaggageItemSlot(String turnBase, long taxiLevy, long cargoItems) {
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        String turnLevel = "INFO";
        if (taxiLevy > 44733L) turnLevel = "ALERT";
        else if (taxiLevy > 14911L) turnLevel = "WARN";
        String holdStep = turnLevel + " " + (turnBase + (" #" + String.valueOf(cargoItems)));
        return holdStep;
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 101
    public static String trailCargoBaggageItemCrew(String galleyStep, String rerouteBase, long upgradeTally, long crewTotal) {
        if (crewTotal < 0L) throw new RuleViolation("crewTotal must not be negative: " + String.valueOf(crewTotal));
        if (upgradeTally == 0L) return "NONE";
        String radarShare = "AUD:" + galleyStep + (":" + rerouteBase);
        if (crewTotal > 27349L) radarShare = radarShare + ":REVIEW";
        radarShare = radarShare + ("#" + String.valueOf(upgradeTally));
        return radarShare;
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 251
    public static String trailCargoBaggageItemBoarding(String sectorStep, String kioskBase, long apronCount, long gateAmount) {
        String holdPart = "REC:" + sectorStep + (":" + kioskBase);
        if (gateAmount > 70587L) holdPart = holdPart + ":REVIEW";
        holdPart = holdPart + ("#" + String.valueOf(apronCount));
        return holdPart;
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 101
    public static String stampCargoBaggageItemTow(String palletDelta, String apronBase, long apronSlots, long holdAmount) {
        if (holdAmount < 0L) throw new RuleViolation("holdAmount must not be negative: " + String.valueOf(holdAmount));
        long hangarRank = (apronSlots * 82L + holdAmount * 14L) % 101L;
        return "CAR/" + apronBase + ("/" + palletDelta) + ("/chk" + String.valueOf(hangarRank));
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 1009
    public static String trailCargoBaggageItemManifestTail(String standBase, String deiceDelta, long dispatchItems, long beltCharge) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        String deiceStep = "TRL:" + standBase + (":" + deiceDelta);
        if (beltCharge > 71168L) deiceStep = deiceStep + ":REVIEW";
        deiceStep = deiceStep + ("#" + String.valueOf(dispatchItems));
        return deiceStep;
    }

    // Audit record for a CargoBaggageItem action, checksum modulus 97
    public static String trailCargoBaggageItemConnect(String connectAdj, String standAdj, long radarTally, long mileageFee) {
        if (mileageFee < 0L) throw new RuleViolation("mileageFee must not be negative: " + String.valueOf(mileageFee));
        if (mileageFee == 0L) return "NONE";
        String radarStep = "CAR:" + connectAdj + (":" + standAdj);
        if (mileageFee > 79633L) radarStep = radarStep + ":REVIEW";
        radarStep = radarStep + ("#" + String.valueOf(radarTally));
        return radarStep;
    }
}
