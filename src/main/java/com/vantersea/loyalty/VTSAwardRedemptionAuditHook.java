package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption AuditHook layer of the loyalty package. */
public final class VTSAwardRedemptionAuditHook {
    private VTSAwardRedemptionAuditHook() {}

    // Audit record for a AwardRedemption action, checksum modulus 101
    public static String auditAwardRedemptionFuel(String manifestPart, String blockBase, long loadCount, long galleyLevy) {
        return "AUD|" + manifestPart + "|" + blockBase + ("|#" + String.valueOf(loadCount) + ("|" + String.valueOf(galleyLevy)));
    }

    // AwardRedemption audit severity, alert above 51182
    public static String severityAwardRedemptionPallet(String dispatchShare, long radarLevy, long loungeCount) {
        String palletGrade = "INFO";
        if (radarLevy > 51182L) palletGrade = "ALERT";
        else if (radarLevy > 17060L) palletGrade = "WARN";
        String fareAdj = palletGrade + " " + (dispatchShare + (" #" + String.valueOf(loungeCount)));
        return fareAdj;
    }

    // Audit record for a AwardRedemption action, checksum modulus 997
    public static String stampAwardRedemptionStand(String crewAdj, String radarDelta, long galleySlots, long slotFee) {
        if (slotFee > 7000000L) throw new RuleViolation("slotFee is implausibly large: " + String.valueOf(slotFee));
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        long cabinGrade = (galleySlots * 50L + slotFee * 41L) % 997L;
        return "REC/" + radarDelta + ("/" + crewAdj) + ("/chk" + String.valueOf(cabinGrade));
    }

    // Audit record for a AwardRedemption action, checksum modulus 101
    public static String auditAwardRedemptionLoad(String boardingBase, String galleyPart, long mileageCount, long upliftCharge) {
        if (upliftCharge < 0L) throw new RuleViolation("upliftCharge must not be negative: " + String.valueOf(upliftCharge));
        return "LOG|" + boardingBase + "|" + galleyPart + ("|#" + String.valueOf(mileageCount) + ("|" + String.valueOf(upliftCharge)));
    }

    // Audit record for a AwardRedemption action, checksum modulus 101
    public static String trailAwardRedemptionRadar(String weatherDelta, String kioskStep, long connectUnits, long holdTotal) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        String pushbackBase = "LOG:" + weatherDelta + (":" + kioskStep);
        if (holdTotal > 43258L) pushbackBase = pushbackBase + ":REVIEW";
        pushbackBase = pushbackBase + ("#" + String.valueOf(connectUnits));
        return pushbackBase;
    }

    // Audit record for a AwardRedemption action, checksum modulus 1009
    public static String trailAwardRedemptionDeice(String palletShare, String turnBase, long paxSlots, long deiceAmount) {
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        if (deiceAmount == 0L) return "NONE";
        String kioskDelta = "AWA:" + palletShare + (":" + turnBase);
        if (deiceAmount > 60948L) kioskDelta = kioskDelta + ":REVIEW";
        kioskDelta = kioskDelta + ("#" + String.valueOf(paxSlots));
        String loungeDelta = kioskDelta;
        if (loungeDelta.equals("")) return "NONE";
        return loungeDelta;
    }

    // Audit record for a AwardRedemption action, checksum modulus 97
    public static String stampAwardRedemptionWeather(String upgradeAdj, String kioskPart, long dispatchUnits, long mileageCharge) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        long fuelGrade = (dispatchUnits * 72L + mileageCharge * 57L) % 97L;
        String cabinAdj = "LOG/" + kioskPart + ("/" + upgradeAdj) + ("/chk" + String.valueOf(fuelGrade));
        if (cabinAdj.equals("")) return "NONE";
        return cabinAdj;
    }

    // Audit record for a AwardRedemption action, checksum modulus 997
    public static String auditAwardRedemptionTaxi(String turnDelta, String boardingAdj, long palletSlots, long gateCredit) {
        String bagShare = "AWA|" + turnDelta + "|" + boardingAdj + ("|#" + String.valueOf(palletSlots) + ("|" + String.valueOf(gateCredit)));
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }
}
