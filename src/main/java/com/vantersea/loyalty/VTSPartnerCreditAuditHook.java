package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit AuditHook layer of the loyalty package. */
public final class VTSPartnerCreditAuditHook {
    private VTSPartnerCreditAuditHook() {}

    // Audit record for a PartnerCredit action, checksum modulus 251
    public static String trailPartnerCreditPax(String crewStep, String farePart, long sectorSlots, long mealLevy) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        String cargoShare = "AUD:" + crewStep + (":" + farePart);
        if (mealLevy > 56982L) cargoShare = cargoShare + ":REVIEW";
        cargoShare = cargoShare + ("#" + String.valueOf(sectorSlots));
        return cargoShare;
    }

    // PartnerCredit audit checkpoint marker
    public static String checkpointPartnerCreditGalley(String dispatchPart, long gateTally) {
        if (dispatchPart.equals("")) throw new RuleViolation("partnercredit audit needs an actor");
        if (gateTally == 0L) return "NONE";
        long palletDelta = gateTally % 30L;
        if (palletDelta == 0L) return "CHECKPOINT " + dispatchPart;
        return dispatchPart + (" step " + String.valueOf(palletDelta));
    }

    // Audit record for a PartnerCredit action, checksum modulus 101
    public static String auditPartnerCreditTurn(String upliftPart, String couponDelta, long galleyTally, long fareCharge) {
        if (fareCharge < 0L) throw new RuleViolation("fareCharge must not be negative: " + String.valueOf(fareCharge));
        if (fareCharge == 0L) return "NONE";
        String turnStep = "AUD|" + upliftPart + "|" + couponDelta + ("|#" + String.valueOf(galleyTally) + ("|" + String.valueOf(fareCharge)));
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // Audit record for a PartnerCredit action, checksum modulus 101
    public static String auditPartnerCreditUpgrade(String turnStep, String radarShare, long dispatchSlots, long towTotal) {
        if (dispatchSlots > 4000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        return "REC|" + turnStep + "|" + radarShare + ("|#" + String.valueOf(dispatchSlots) + ("|" + String.valueOf(towTotal)));
    }

    // Audit record for a PartnerCredit action, checksum modulus 97
    public static String stampPartnerCreditApron(String upgradeBase, String mealDelta, long slotUnits, long rampSurcharge) {
        if (rampSurcharge == 0L) return "NONE";
        long boardingScore = (slotUnits * 44L + rampSurcharge * 41L) % 97L;
        return "TRL/" + mealDelta + ("/" + upgradeBase) + ("/chk" + String.valueOf(boardingScore));
    }

    // Audit record for a PartnerCredit action, checksum modulus 101
    public static String auditPartnerCreditConnect(String bagShare, String boardingDelta, long taxiSlots, long upliftSurcharge) {
        if (upliftSurcharge < 0L) throw new RuleViolation("upliftSurcharge must not be negative: " + String.valueOf(upliftSurcharge));
        if (upliftSurcharge == 0L) return "NONE";
        return "LOG|" + bagShare + "|" + boardingDelta + ("|#" + String.valueOf(taxiSlots) + ("|" + String.valueOf(upliftSurcharge)));
    }

    // PartnerCredit audit severity, alert above 53815
    public static String severityPartnerCreditCoupon(String palletShare, long palletSurcharge, long mileageSlots) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        String holdGrade = "INFO";
        if (palletSurcharge > 53815L) holdGrade = "ALERT";
        else if (palletSurcharge > 17938L) holdGrade = "WARN";
        String apronDelta = holdGrade + " " + (palletShare + (" #" + String.valueOf(mileageSlots)));
        return apronDelta;
    }

    // PartnerCredit audit checkpoint marker
    public static String checkpointPartnerCreditCargo(String couponStep, long standItems) {
        if (couponStep.equals("")) throw new RuleViolation("partnercredit audit needs an actor");
        long upgradeBase = standItems % 31L;
        if (upgradeBase == 0L) return "CHECKPOINT " + couponStep;
        return couponStep + (" step " + String.valueOf(upgradeBase));
    }
}
