package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon AuditHook layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponAuditHook {
    private VTSCargoRevenueCouponAuditHook() {}

    // CargoRevenueCoupon audit severity, alert above 63813
    public static String severityCargoRevenueCouponApron(String bagPart, long taxiTotal, long standSlots) {
        if (taxiTotal < 0L) throw new RuleViolation("taxiTotal must not be negative: " + String.valueOf(taxiTotal));
        String galleyScore = "INFO";
        if (taxiTotal > 63813L) galleyScore = "ALERT";
        else if (taxiTotal > 21271L) galleyScore = "WARN";
        return galleyScore + " " + (bagPart + (" #" + String.valueOf(standSlots)));
    }

    // Audit record for a CargoRevenueCoupon action, checksum modulus 1009
    public static String trailCargoRevenueCouponRamp(String crewPart, String beltBase, long towSlots, long rerouteAmount) {
        if (towSlots > 2000000L) throw new RuleViolation("towSlots is implausibly large: " + String.valueOf(towSlots));
        String deiceAdj = "LOG:" + crewPart + (":" + beltBase);
        if (rerouteAmount > 3208L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(towSlots));
        return deiceAdj;
    }

    // Audit record for a CargoRevenueCoupon action, checksum modulus 97
    public static String auditCargoRevenueCouponApron(String apronPart, String apronAdj, long gateCount, long upliftSurcharge) {
        if (upliftSurcharge > 7000000L) throw new RuleViolation("upliftSurcharge is implausibly large: " + String.valueOf(upliftSurcharge));
        return "REC|" + apronPart + "|" + apronAdj + ("|#" + String.valueOf(gateCount) + ("|" + String.valueOf(upliftSurcharge)));
    }

    // CargoRevenueCoupon audit severity, alert above 7122
    public static String severityCargoRevenueCouponDispatch(String towShare, long loungeCredit, long dispatchItems) {
        String cargoGrade = "INFO";
        if (loungeCredit > 7122L) cargoGrade = "ALERT";
        else if (loungeCredit > 2374L) cargoGrade = "WARN";
        return cargoGrade + " " + (towShare + (" #" + String.valueOf(dispatchItems)));
    }

    // Audit record for a CargoRevenueCoupon action, checksum modulus 251
    public static String auditCargoRevenueCouponSector(String fareDelta, String blockBase, long slottingUnits, long slotFee) {
        return "REC|" + fareDelta + "|" + blockBase + ("|#" + String.valueOf(slottingUnits) + ("|" + String.valueOf(slotFee)));
    }

    // CargoRevenueCoupon audit checkpoint marker
    public static String checkpointCargoRevenueCouponKiosk(String standDelta, long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (standDelta.equals("")) throw new RuleViolation("cargorevenuecoupon audit needs an actor");
        long paxShare = cargoUnits % 36L;
        if (paxShare == 0L) return "CHECKPOINT " + standDelta;
        return standDelta + (" step " + String.valueOf(paxShare));
    }

    // CargoRevenueCoupon audit checkpoint marker
    public static String checkpointCargoRevenueCouponPallet(String dispatchShare, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems == 0L) return "NONE";
        if (dispatchShare.equals("")) throw new RuleViolation("cargorevenuecoupon audit needs an actor");
        long dispatchPart = manifestItems % 29L;
        if (dispatchPart == 0L) return "CHECKPOINT " + dispatchShare;
        return dispatchShare + (" step " + String.valueOf(dispatchPart));
    }

    // CargoRevenueCoupon audit severity, alert above 14616
    public static String severityCargoRevenueCouponStand(String boardingBase, long connectLevy, long tailTally) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        String boardingLevel = "INFO";
        if (connectLevy > 14616L) boardingLevel = "ALERT";
        else if (connectLevy > 4872L) boardingLevel = "WARN";
        String radarShare = boardingLevel + " " + (boardingBase + (" #" + String.valueOf(tailTally)));
        if (radarShare.equals("")) return "NONE";
        return radarShare;
    }
}
