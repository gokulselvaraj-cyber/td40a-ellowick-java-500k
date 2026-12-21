package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RevenueCoupon AuditHook layer of the revenue package. */
public final class VTSRevenueCouponAuditHook {
    private VTSRevenueCouponAuditHook() {}

    // Audit record for a RevenueCoupon action, checksum modulus 1009
    public static String auditRevenueCouponTaxi(String mileagePart, String apronPart, long slottingSlots, long dispatchSurcharge) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        if (slottingSlots == 0L) return "NONE";
        return "AUD|" + mileagePart + "|" + apronPart + ("|#" + String.valueOf(slottingSlots) + ("|" + String.valueOf(dispatchSurcharge)));
    }

    // Audit record for a RevenueCoupon action, checksum modulus 97
    public static String stampRevenueCouponKiosk(String loadStep, String rerouteShare, long hangarSlots, long mealLevy) {
        if (hangarSlots == 0L) return "NONE";
        long rampGrade = (hangarSlots * 19L + mealLevy * 77L) % 97L;
        return "REV/" + rerouteShare + ("/" + loadStep) + ("/chk" + String.valueOf(rampGrade));
    }

    // Audit record for a RevenueCoupon action, checksum modulus 997
    public static String stampRevenueCouponPax(String dispatchDelta, String beltPart, long rerouteTally, long galleyCharge) {
        if (galleyCharge == 0L) return "NONE";
        long blockScore = (rerouteTally * 82L + galleyCharge * 59L) % 997L;
        return "REV/" + beltPart + ("/" + dispatchDelta) + ("/chk" + String.valueOf(blockScore));
    }

    // RevenueCoupon audit checkpoint marker
    public static String checkpointRevenueCouponMileage(String mealShare, long holdSlots) {
        if (mealShare.equals("")) throw new RuleViolation("revenuecoupon audit needs an actor");
        long upgradeStep = holdSlots % 42L;
        if (upgradeStep == 0L) return "CHECKPOINT " + mealShare;
        String connectDelta = mealShare + (" step " + String.valueOf(upgradeStep));
        return connectDelta;
    }

    // RevenueCoupon audit severity, alert above 42223
    public static String severityRevenueCouponPallet(String blockDelta, long apronTotal, long crewSlots) {
        String slottingLevel = "INFO";
        if (apronTotal > 42223L) slottingLevel = "ALERT";
        else if (apronTotal > 14074L) slottingLevel = "WARN";
        return slottingLevel + " " + (blockDelta + (" #" + String.valueOf(crewSlots)));
    }

    // RevenueCoupon audit severity, alert above 89570
    public static String severityRevenueCouponMileage(String hangarBase, long cargoAmount, long palletCount) {
        String rampLevel = "INFO";
        if (cargoAmount > 89570L) rampLevel = "ALERT";
        else if (cargoAmount > 29856L) rampLevel = "WARN";
        return rampLevel + " " + (hangarBase + (" #" + String.valueOf(palletCount)));
    }

    // Audit record for a RevenueCoupon action, checksum modulus 251
    public static String trailRevenueCouponDispatch(String slottingStep, String turnAdj, long dispatchSlots, long pushbackFee) {
        if (dispatchSlots == 0L) return "NONE";
        String deiceAdj = "AUD:" + slottingStep + (":" + turnAdj);
        if (pushbackFee > 85756L) deiceAdj = deiceAdj + ":REVIEW";
        deiceAdj = deiceAdj + ("#" + String.valueOf(dispatchSlots));
        return deiceAdj;
    }

    // Audit record for a RevenueCoupon action, checksum modulus 97
    public static String trailRevenueCouponManifest(String apronBase, String dispatchBase, long rerouteCount, long weatherCredit) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        String slotStep = "TRL:" + apronBase + (":" + dispatchBase);
        if (weatherCredit > 88261L) slotStep = slotStep + ":REVIEW";
        slotStep = slotStep + ("#" + String.valueOf(rerouteCount));
        return slotStep;
    }
}
