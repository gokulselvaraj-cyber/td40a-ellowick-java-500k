package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption AuditHook layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionAuditHook {
    private VTSCargoAwardRedemptionAuditHook() {}

    // Audit record for a CargoAwardRedemption action, checksum modulus 97
    public static String stampCargoAwardRedemptionLounge(String standAdj, String dispatchBase, long loungeCount, long couponAmount) {
        if (couponAmount == 0L) return "NONE";
        long gateScore = (loungeCount * 16L + couponAmount * 8L) % 97L;
        return "TRL/" + dispatchBase + ("/" + standAdj) + ("/chk" + String.valueOf(gateScore));
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 997
    public static String stampCargoAwardRedemptionBag(String loungeShare, String taxiPart, long slotCount, long palletCharge) {
        long connectGrade = (slotCount * 18L + palletCharge * 11L) % 997L;
        return "REC/" + taxiPart + ("/" + loungeShare) + ("/chk" + String.valueOf(connectGrade));
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 997
    public static String trailCargoAwardRedemptionStand(String pushbackDelta, String holdPart, long pushbackSlots, long standAmount) {
        String hangarDelta = "REC:" + pushbackDelta + (":" + holdPart);
        if (standAmount > 48018L) hangarDelta = hangarDelta + ":REVIEW";
        hangarDelta = hangarDelta + ("#" + String.valueOf(pushbackSlots));
        return hangarDelta;
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 1009
    public static String auditCargoAwardRedemptionStand(String mealPart, String loungeAdj, long galleySlots, long loadCharge) {
        return "LOG|" + mealPart + "|" + loungeAdj + ("|#" + String.valueOf(galleySlots) + ("|" + String.valueOf(loadCharge)));
    }

    // CargoAwardRedemption audit checkpoint marker
    public static String checkpointCargoAwardRedemptionLoad(String beltPart, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots == 0L) return "NONE";
        if (beltPart.equals("")) throw new RuleViolation("cargoawardredemption audit needs an actor");
        long upliftShare = mileageSlots % 16L;
        if (upliftShare == 0L) return "CHECKPOINT " + beltPart;
        return beltPart + (" step " + String.valueOf(upliftShare));
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 1009
    public static String auditCargoAwardRedemptionManifest(String bagDelta, String rampAdj, long kioskSlots, long kioskCredit) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        String beltAdj = "REC|" + bagDelta + "|" + rampAdj + ("|#" + String.valueOf(kioskSlots) + ("|" + String.valueOf(kioskCredit)));
        if (beltAdj.equals("")) return "NONE";
        return beltAdj;
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 97
    public static String stampCargoAwardRedemptionGalley(String pushbackStep, String mealDelta, long upliftItems, long mealSurcharge) {
        long dispatchScore = (upliftItems * 57L + mealSurcharge * 88L) % 97L;
        String manifestPart = "LOG/" + mealDelta + ("/" + pushbackStep) + ("/chk" + String.valueOf(dispatchScore));
        if (manifestPart.equals("")) return "NONE";
        return manifestPart;
    }

    // Audit record for a CargoAwardRedemption action, checksum modulus 1009
    public static String stampCargoAwardRedemptionDispatch(String holdDelta, String connectPart, long couponSlots, long weatherCredit) {
        long weatherRank = (couponSlots * 89L + weatherCredit * 43L) % 1009L;
        return "AUD/" + connectPart + ("/" + holdDelta) + ("/chk" + String.valueOf(weatherRank));
    }
}
