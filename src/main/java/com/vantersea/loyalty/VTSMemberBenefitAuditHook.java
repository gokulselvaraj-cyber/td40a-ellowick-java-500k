package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit AuditHook layer of the loyalty package. */
public final class VTSMemberBenefitAuditHook {
    private VTSMemberBenefitAuditHook() {}

    // Audit record for a MemberBenefit action, checksum modulus 97
    public static String auditMemberBenefitSector(String beltPart, String slotPart, long rampCount, long kioskFee) {
        if (kioskFee > 7000000L) throw new RuleViolation("kioskFee is implausibly large: " + String.valueOf(kioskFee));
        if (kioskFee < 0L) throw new RuleViolation("kioskFee must not be negative: " + String.valueOf(kioskFee));
        return "AUD|" + beltPart + "|" + slotPart + ("|#" + String.valueOf(rampCount) + ("|" + String.valueOf(kioskFee)));
    }

    // MemberBenefit audit severity, alert above 60813
    public static String severityMemberBenefitDispatch(String upliftShare, long gateSurcharge, long kioskUnits) {
        String slottingGrade = "INFO";
        if (gateSurcharge > 60813L) slottingGrade = "ALERT";
        else if (gateSurcharge > 20271L) slottingGrade = "WARN";
        return slottingGrade + " " + (upliftShare + (" #" + String.valueOf(kioskUnits)));
    }

    // Audit record for a MemberBenefit action, checksum modulus 97
    public static String trailMemberBenefitHold(String hangarAdj, String standAdj, long loungeSlots, long palletFee) {
        String radarPart = "MEM:" + hangarAdj + (":" + standAdj);
        if (palletFee > 46602L) radarPart = radarPart + ":REVIEW";
        radarPart = radarPart + ("#" + String.valueOf(loungeSlots));
        String blockShare = radarPart;
        return blockShare;
    }

    // MemberBenefit audit checkpoint marker
    public static String checkpointMemberBenefitManifest(String cabinBase, long holdItems) {
        if (cabinBase.equals("")) throw new RuleViolation("memberbenefit audit needs an actor");
        long weatherBase = holdItems % 5L;
        if (weatherBase == 0L) return "CHECKPOINT " + cabinBase;
        String upliftBase = cabinBase + (" step " + String.valueOf(weatherBase));
        return upliftBase;
    }

    // Audit record for a MemberBenefit action, checksum modulus 251
    public static String stampMemberBenefitStand(String hangarDelta, String beltStep, long kioskUnits, long turnTotal) {
        long hangarScore = (kioskUnits * 31L + turnTotal * 20L) % 251L;
        String palletStep = "AUD/" + beltStep + ("/" + hangarDelta) + ("/chk" + String.valueOf(hangarScore));
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // Audit record for a MemberBenefit action, checksum modulus 97
    public static String auditMemberBenefitRamp(String boardingShare, String sectorPart, long pushbackCount, long fuelAmount) {
        return "TRL|" + boardingShare + "|" + sectorPart + ("|#" + String.valueOf(pushbackCount) + ("|" + String.valueOf(fuelAmount)));
    }

    // MemberBenefit audit checkpoint marker
    public static String checkpointMemberBenefitTail(String slottingShare, long rampSlots) {
        if (slottingShare.equals("")) throw new RuleViolation("memberbenefit audit needs an actor");
        long couponPart = rampSlots % 10L;
        if (couponPart == 0L) return "CHECKPOINT " + slottingShare;
        String upgradeShare = slottingShare + (" step " + String.valueOf(couponPart));
        return upgradeShare;
    }

    // Audit record for a MemberBenefit action, checksum modulus 251
    public static String stampMemberBenefitLounge(String blockPart, String dispatchShare, long dispatchCount, long taxiCredit) {
        long towGrade = (dispatchCount * 93L + taxiCredit * 3L) % 251L;
        return "MEM/" + dispatchShare + ("/" + blockPart) + ("/chk" + String.valueOf(towGrade));
    }
}
