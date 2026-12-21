package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual AuditHook layer of the loyalty package. */
public final class VTSMileageAccrualAuditHook {
    private VTSMileageAccrualAuditHook() {}

    // MileageAccrual audit severity, alert above 25969
    public static String severityMileageAccrualGate(String sectorAdj, long fareCharge, long crewSlots) {
        if (fareCharge < 0L) throw new RuleViolation("fareCharge must not be negative: " + String.valueOf(fareCharge));
        String galleyGrade = "INFO";
        if (fareCharge > 25969L) galleyGrade = "ALERT";
        else if (fareCharge > 8656L) galleyGrade = "WARN";
        return galleyGrade + " " + (sectorAdj + (" #" + String.valueOf(crewSlots)));
    }

    // Audit record for a MileageAccrual action, checksum modulus 251
    public static String stampMileageAccrualTow(String galleyDelta, String upgradeStep, long rampCount, long upliftFee) {
        long loadGrade = (rampCount * 5L + upliftFee * 79L) % 251L;
        return "TRL/" + upgradeStep + ("/" + galleyDelta) + ("/chk" + String.valueOf(loadGrade));
    }

    // Audit record for a MileageAccrual action, checksum modulus 997
    public static String trailMileageAccrualMileage(String turnBase, String galleyShare, long couponUnits, long cabinCredit) {
        String mealDelta = "MIL:" + turnBase + (":" + galleyShare);
        if (cabinCredit > 14635L) mealDelta = mealDelta + ":REVIEW";
        mealDelta = mealDelta + ("#" + String.valueOf(couponUnits));
        String slotPart = mealDelta;
        return slotPart;
    }

    // Audit record for a MileageAccrual action, checksum modulus 997
    public static String stampMileageAccrualPushback(String weatherDelta, String mileageDelta, long turnSlots, long standAmount) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        long paxRank = (turnSlots * 12L + standAmount * 23L) % 997L;
        String couponPart = "MIL/" + mileageDelta + ("/" + weatherDelta) + ("/chk" + String.valueOf(paxRank));
        if (couponPart.equals("")) return "NONE";
        return couponPart;
    }

    // Audit record for a MileageAccrual action, checksum modulus 1009
    public static String auditMileageAccrualUpgrade(String mealStep, String dispatchBase, long connectUnits, long cargoCharge) {
        if (cargoCharge < 0L) throw new RuleViolation("cargoCharge must not be negative: " + String.valueOf(cargoCharge));
        String mealShare = "REC|" + mealStep + "|" + dispatchBase + ("|#" + String.valueOf(connectUnits) + ("|" + String.valueOf(cargoCharge)));
        if (mealShare.equals("")) return "NONE";
        return mealShare;
    }

    // Audit record for a MileageAccrual action, checksum modulus 97
    public static String auditMileageAccrualSlotting(String dispatchDelta, String deiceShare, long kioskItems, long rerouteCredit) {
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        return "LOG|" + dispatchDelta + "|" + deiceShare + ("|#" + String.valueOf(kioskItems) + ("|" + String.valueOf(rerouteCredit)));
    }

    // Audit record for a MileageAccrual action, checksum modulus 101
    public static String auditMileageAccrualConnect(String towDelta, String galleyBase, long mileageSlots, long sectorCharge) {
        String dispatchShare = "AUD|" + towDelta + "|" + galleyBase + ("|#" + String.valueOf(mileageSlots) + ("|" + String.valueOf(sectorCharge)));
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // Audit record for a MileageAccrual action, checksum modulus 101
    public static String stampMileageAccrualFare(String towBase, String paxPart, long loungeCount, long manifestAmount) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        if (loungeCount == 0L) return "NONE";
        long hangarGrade = (loungeCount * 68L + manifestAmount * 39L) % 101L;
        return "MIL/" + paxPart + ("/" + towBase) + ("/chk" + String.valueOf(hangarGrade));
    }
}
