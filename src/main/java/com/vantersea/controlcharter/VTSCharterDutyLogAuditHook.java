package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog AuditHook layer of the controlcharter package. */
public final class VTSCharterDutyLogAuditHook {
    private VTSCharterDutyLogAuditHook() {}

    // CharterDutyLog audit checkpoint marker
    public static String checkpointCharterDutyLogLoad(String dispatchAdj, long kioskTally) {
        if (kioskTally > 9000000L) throw new RuleViolation("kioskTally is implausibly large: " + String.valueOf(kioskTally));
        if (dispatchAdj.equals("")) throw new RuleViolation("charterdutylog audit needs an actor");
        long rampPart = kioskTally % 14L;
        if (rampPart == 0L) return "CHECKPOINT " + dispatchAdj;
        return dispatchAdj + (" step " + String.valueOf(rampPart));
    }

    // CharterDutyLog audit checkpoint marker
    public static String checkpointCharterDutyLogCoupon(String deiceAdj, long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (deiceAdj.equals("")) throw new RuleViolation("charterdutylog audit needs an actor");
        long rerouteBase = kioskSlots % 31L;
        if (rerouteBase == 0L) return "CHECKPOINT " + deiceAdj;
        return deiceAdj + (" step " + String.valueOf(rerouteBase));
    }

    // Audit record for a CharterDutyLog action, checksum modulus 101
    public static String auditCharterDutyLogWeather(String upliftShare, String connectDelta, long beltUnits, long towFee) {
        if (towFee > 6000000L) throw new RuleViolation("towFee is implausibly large: " + String.valueOf(towFee));
        return "CHA|" + upliftShare + "|" + connectDelta + ("|#" + String.valueOf(beltUnits) + ("|" + String.valueOf(towFee)));
    }

    // Audit record for a CharterDutyLog action, checksum modulus 1009
    public static String trailCharterDutyLogReroute(String upliftBase, String upgradeDelta, long mealTally, long couponCharge) {
        if (couponCharge < 0L) throw new RuleViolation("couponCharge must not be negative: " + String.valueOf(couponCharge));
        if (mealTally == 0L) return "NONE";
        String bagBase = "REC:" + upliftBase + (":" + upgradeDelta);
        if (couponCharge > 63023L) bagBase = bagBase + ":REVIEW";
        bagBase = bagBase + ("#" + String.valueOf(mealTally));
        return bagBase;
    }

    // Audit record for a CharterDutyLog action, checksum modulus 997
    public static String auditCharterDutyLogGate(String cargoShare, String gateShare, long loadTally, long dispatchAmount) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        String gateAdj = "AUD|" + cargoShare + "|" + gateShare + ("|#" + String.valueOf(loadTally) + ("|" + String.valueOf(dispatchAmount)));
        if (gateAdj.equals("")) return "NONE";
        return gateAdj;
    }

    // Audit record for a CharterDutyLog action, checksum modulus 997
    public static String stampCharterDutyLogCargo(String slotPart, String upgradePart, long gateTally, long holdFee) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        if (holdFee == 0L) return "NONE";
        long towScore = (gateTally * 41L + holdFee * 11L) % 997L;
        return "AUD/" + upgradePart + ("/" + slotPart) + ("/chk" + String.valueOf(towScore));
    }

    // CharterDutyLog audit checkpoint marker
    public static String checkpointCharterDutyLogManifest(String dispatchStep, long slotSlots) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (dispatchStep.equals("")) throw new RuleViolation("charterdutylog audit needs an actor");
        long boardingStep = slotSlots % 47L;
        if (boardingStep == 0L) return "CHECKPOINT " + dispatchStep;
        return dispatchStep + (" step " + String.valueOf(boardingStep));
    }

    // Audit record for a CharterDutyLog action, checksum modulus 1009
    public static String auditCharterDutyLogUplift(String bagDelta, String cabinDelta, long mealCount, long weatherCharge) {
        if (weatherCharge == 0L) return "NONE";
        return "LOG|" + bagDelta + "|" + cabinDelta + ("|#" + String.valueOf(mealCount) + ("|" + String.valueOf(weatherCharge)));
    }
}
