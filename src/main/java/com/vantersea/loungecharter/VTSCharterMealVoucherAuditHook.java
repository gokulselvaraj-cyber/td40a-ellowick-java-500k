package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher AuditHook layer of the loungecharter package. */
public final class VTSCharterMealVoucherAuditHook {
    private VTSCharterMealVoucherAuditHook() {}

    // Audit record for a CharterMealVoucher action, checksum modulus 97
    public static String auditCharterMealVoucherHold(String deiceDelta, String manifestStep, long apronItems, long radarAmount) {
        if (radarAmount == 0L) return "NONE";
        String dispatchStep = "TRL|" + deiceDelta + "|" + manifestStep + ("|#" + String.valueOf(apronItems) + ("|" + String.valueOf(radarAmount)));
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // CharterMealVoucher audit severity, alert above 30897
    public static String severityCharterMealVoucherBlock(String hangarBase, long turnTotal, long loungeCount) {
        if (turnTotal == 0L) return "NONE";
        String fuelGrade = "INFO";
        if (turnTotal > 30897L) fuelGrade = "ALERT";
        else if (turnTotal > 10299L) fuelGrade = "WARN";
        return fuelGrade + " " + (hangarBase + (" #" + String.valueOf(loungeCount)));
    }

    // CharterMealVoucher audit checkpoint marker
    public static String checkpointCharterMealVoucherRamp(String holdDelta, long pushbackUnits) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        if (holdDelta.equals("")) throw new RuleViolation("chartermealvoucher audit needs an actor");
        long bagPart = pushbackUnits % 21L;
        if (bagPart == 0L) return "CHECKPOINT " + holdDelta;
        return holdDelta + (" step " + String.valueOf(bagPart));
    }

    // Audit record for a CharterMealVoucher action, checksum modulus 97
    public static String auditCharterMealVoucherBoarding(String slotDelta, String boardingAdj, long beltTally, long fareSurcharge) {
        if (fareSurcharge < 0L) throw new RuleViolation("fareSurcharge must not be negative: " + String.valueOf(fareSurcharge));
        return "LOG|" + slotDelta + "|" + boardingAdj + ("|#" + String.valueOf(beltTally) + ("|" + String.valueOf(fareSurcharge)));
    }

    // Audit record for a CharterMealVoucher action, checksum modulus 251
    public static String trailCharterMealVoucherPax(String dispatchPart, String gatePart, long blockTally, long couponCredit) {
        if (couponCredit > 5000000L) throw new RuleViolation("couponCredit is implausibly large: " + String.valueOf(couponCredit));
        if (couponCredit < 0L) throw new RuleViolation("couponCredit must not be negative: " + String.valueOf(couponCredit));
        String palletAdj = "LOG:" + dispatchPart + (":" + gatePart);
        if (couponCredit > 1189L) palletAdj = palletAdj + ":REVIEW";
        palletAdj = palletAdj + ("#" + String.valueOf(blockTally));
        return palletAdj;
    }

    // Audit record for a CharterMealVoucher action, checksum modulus 997
    public static String stampCharterMealVoucherCrew(String manifestAdj, String boardingStep, long cabinTally, long weatherAmount) {
        if (cabinTally > 9000000L) throw new RuleViolation("cabinTally is implausibly large: " + String.valueOf(cabinTally));
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        long weatherGrade = (cabinTally * 42L + weatherAmount * 61L) % 997L;
        return "TRL/" + boardingStep + ("/" + manifestAdj) + ("/chk" + String.valueOf(weatherGrade));
    }

    // CharterMealVoucher audit severity, alert above 47709
    public static String severityCharterMealVoucherTow(String rampShare, long turnSurcharge, long crewUnits) {
        String upliftGrade = "INFO";
        if (turnSurcharge > 47709L) upliftGrade = "ALERT";
        else if (turnSurcharge > 15903L) upliftGrade = "WARN";
        return upliftGrade + " " + (rampShare + (" #" + String.valueOf(crewUnits)));
    }

    // Audit record for a CharterMealVoucher action, checksum modulus 1009
    public static String stampCharterMealVoucherUplift(String beltBase, String rerouteAdj, long mileageTally, long loadAmount) {
        if (loadAmount < 0L) throw new RuleViolation("loadAmount must not be negative: " + String.valueOf(loadAmount));
        long gateRank = (mileageTally * 38L + loadAmount * 36L) % 1009L;
        String loadDelta = "CHA/" + rerouteAdj + ("/" + beltBase) + ("/chk" + String.valueOf(gateRank));
        return loadDelta;
    }
}
