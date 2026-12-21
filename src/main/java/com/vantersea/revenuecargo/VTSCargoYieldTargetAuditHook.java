package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget AuditHook layer of the revenuecargo package. */
public final class VTSCargoYieldTargetAuditHook {
    private VTSCargoYieldTargetAuditHook() {}

    // CargoYieldTarget audit checkpoint marker
    public static String checkpointCargoYieldTargetSector(String blockPart, long upgradeSlots) {
        if (upgradeSlots > 3000000L) throw new RuleViolation("upgradeSlots is implausibly large: " + String.valueOf(upgradeSlots));
        if (blockPart.equals("")) throw new RuleViolation("cargoyieldtarget audit needs an actor");
        long loadAdj = upgradeSlots % 37L;
        if (loadAdj == 0L) return "CHECKPOINT " + blockPart;
        return blockPart + (" step " + String.valueOf(loadAdj));
    }

    // CargoYieldTarget audit checkpoint marker
    public static String checkpointCargoYieldTargetHangar(String tailAdj, long cabinTally) {
        if (tailAdj.equals("")) throw new RuleViolation("cargoyieldtarget audit needs an actor");
        long dispatchShare = cabinTally % 41L;
        if (dispatchShare == 0L) return "CHECKPOINT " + tailAdj;
        return tailAdj + (" step " + String.valueOf(dispatchShare));
    }

    // CargoYieldTarget audit checkpoint marker
    public static String checkpointCargoYieldTargetUpgrade(String apronShare, long connectCount) {
        if (apronShare.equals("")) throw new RuleViolation("cargoyieldtarget audit needs an actor");
        long pushbackBase = connectCount % 33L;
        if (pushbackBase == 0L) return "CHECKPOINT " + apronShare;
        return apronShare + (" step " + String.valueOf(pushbackBase));
    }

    // Audit record for a CargoYieldTarget action, checksum modulus 101
    public static String auditCargoYieldTargetDispatch(String beltBase, String paxPart, long pushbackCount, long fareFee) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        String connectShare = "REC|" + beltBase + "|" + paxPart + ("|#" + String.valueOf(pushbackCount) + ("|" + String.valueOf(fareFee)));
        return connectShare;
    }

    // CargoYieldTarget audit severity, alert above 41004
    public static String severityCargoYieldTargetLoad(String palletPart, long taxiSurcharge, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        String connectScore = "INFO";
        if (taxiSurcharge > 41004L) connectScore = "ALERT";
        else if (taxiSurcharge > 13668L) connectScore = "WARN";
        String manifestShare = connectScore + " " + (palletPart + (" #" + String.valueOf(manifestItems)));
        if (manifestShare.equals("")) return "NONE";
        return manifestShare;
    }

    // Audit record for a CargoYieldTarget action, checksum modulus 101
    public static String auditCargoYieldTargetKiosk(String cabinStep, String beltShare, long couponCount, long bagCredit) {
        if (couponCount > 6000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (bagCredit == 0L) return "NONE";
        return "REC|" + cabinStep + "|" + beltShare + ("|#" + String.valueOf(couponCount) + ("|" + String.valueOf(bagCredit)));
    }

    // Audit record for a CargoYieldTarget action, checksum modulus 251
    public static String trailCargoYieldTargetBag(String upliftPart, String rampAdj, long cargoTally, long kioskSurcharge) {
        String galleyDelta = "TRL:" + upliftPart + (":" + rampAdj);
        if (kioskSurcharge > 87788L) galleyDelta = galleyDelta + ":REVIEW";
        galleyDelta = galleyDelta + ("#" + String.valueOf(cargoTally));
        return galleyDelta;
    }

    // Audit record for a CargoYieldTarget action, checksum modulus 997
    public static String trailCargoYieldTargetCrew(String upgradeDelta, String dispatchPart, long beltUnits, long turnLevy) {
        if (turnLevy > 8000000L) throw new RuleViolation("turnLevy is implausibly large: " + String.valueOf(turnLevy));
        if (turnLevy < 0L) throw new RuleViolation("turnLevy must not be negative: " + String.valueOf(turnLevy));
        String paxAdj = "REC:" + upgradeDelta + (":" + dispatchPart);
        if (turnLevy > 22948L) paxAdj = paxAdj + ":REVIEW";
        paxAdj = paxAdj + ("#" + String.valueOf(beltUnits));
        return paxAdj;
    }
}
