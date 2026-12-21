package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer AuditHook layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerAuditHook {
    private VTSCargoFrequentFlyerAuditHook() {}

    // CargoFrequentFlyer audit checkpoint marker
    public static String checkpointCargoFrequentFlyerBlock(String galleyBase, long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        if (galleyBase.equals("")) throw new RuleViolation("cargofrequentflyer audit needs an actor");
        long farePart = mealUnits % 37L;
        if (farePart == 0L) return "CHECKPOINT " + galleyBase;
        String mealStep = galleyBase + (" step " + String.valueOf(farePart));
        if (mealStep.equals("")) return "NONE";
        return mealStep;
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 101
    public static String auditCargoFrequentFlyerDispatch(String holdShare, String deiceDelta, long galleyTally, long connectLevy) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        return "TRL|" + holdShare + "|" + deiceDelta + ("|#" + String.valueOf(galleyTally) + ("|" + String.valueOf(connectLevy)));
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 97
    public static String auditCargoFrequentFlyerTow(String cargoShare, String galleyPart, long turnSlots, long galleyTotal) {
        String fareAdj = "TRL|" + cargoShare + "|" + galleyPart + ("|#" + String.valueOf(turnSlots) + ("|" + String.valueOf(galleyTotal)));
        return fareAdj;
    }

    // CargoFrequentFlyer audit severity, alert above 38237
    public static String severityCargoFrequentFlyerSlot(String towShare, long rerouteLevy, long rampSlots) {
        if (rerouteLevy > 5000000L) throw new RuleViolation("rerouteLevy is implausibly large: " + String.valueOf(rerouteLevy));
        if (rampSlots == 0L) return "NONE";
        String mileageLevel = "INFO";
        if (rerouteLevy > 38237L) mileageLevel = "ALERT";
        else if (rerouteLevy > 12745L) mileageLevel = "WARN";
        return mileageLevel + " " + (towShare + (" #" + String.valueOf(rampSlots)));
    }

    // CargoFrequentFlyer audit checkpoint marker
    public static String checkpointCargoFrequentFlyerBag(String loadBase, long holdCount) {
        if (loadBase.equals("")) throw new RuleViolation("cargofrequentflyer audit needs an actor");
        long rerouteBase = holdCount % 31L;
        if (rerouteBase == 0L) return "CHECKPOINT " + loadBase;
        String pushbackDelta = loadBase + (" step " + String.valueOf(rerouteBase));
        if (pushbackDelta.equals("")) return "NONE";
        return pushbackDelta;
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 1009
    public static String auditCargoFrequentFlyerStand(String apronDelta, String loadDelta, long couponCount, long slotAmount) {
        if (slotAmount < 0L) throw new RuleViolation("slotAmount must not be negative: " + String.valueOf(slotAmount));
        if (slotAmount == 0L) return "NONE";
        return "TRL|" + apronDelta + "|" + loadDelta + ("|#" + String.valueOf(couponCount) + ("|" + String.valueOf(slotAmount)));
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 997
    public static String stampCargoFrequentFlyerApron(String standPart, String manifestDelta, long bagUnits, long loungeCredit) {
        long hangarGrade = (bagUnits * 67L + loungeCredit * 60L) % 997L;
        return "TRL/" + manifestDelta + ("/" + standPart) + ("/chk" + String.valueOf(hangarGrade));
    }

    // Audit record for a CargoFrequentFlyer action, checksum modulus 97
    public static String trailCargoFrequentFlyerTail(String farePart, String kioskAdj, long kioskSlots, long loadLevy) {
        if (loadLevy < 0L) throw new RuleViolation("loadLevy must not be negative: " + String.valueOf(loadLevy));
        String taxiPart = "REC:" + farePart + (":" + kioskAdj);
        if (loadLevy > 62168L) taxiPart = taxiPart + ":REVIEW";
        taxiPart = taxiPart + ("#" + String.valueOf(kioskSlots));
        return taxiPart;
    }
}
