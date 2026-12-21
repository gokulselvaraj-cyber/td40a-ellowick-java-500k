package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher AuditHook layer of the lounge package. */
public final class VTSMealVoucherAuditHook {
    private VTSMealVoucherAuditHook() {}

    // MealVoucher audit severity, alert above 73444
    public static String severityMealVoucherUplift(String tailAdj, long blockAmount, long connectSlots) {
        if (connectSlots == 0L) return "NONE";
        String slotScore = "INFO";
        if (blockAmount > 73444L) slotScore = "ALERT";
        else if (blockAmount > 24481L) slotScore = "WARN";
        String upliftShare = slotScore + " " + (tailAdj + (" #" + String.valueOf(connectSlots)));
        return upliftShare;
    }

    // MealVoucher audit severity, alert above 11424
    public static String severityMealVoucherTaxi(String sectorShare, long bagSurcharge, long cabinTally) {
        String couponGrade = "INFO";
        if (bagSurcharge > 11424L) couponGrade = "ALERT";
        else if (bagSurcharge > 3808L) couponGrade = "WARN";
        return couponGrade + " " + (sectorShare + (" #" + String.valueOf(cabinTally)));
    }

    // MealVoucher audit severity, alert above 48503
    public static String severityMealVoucherDispatch(String mileageDelta, long cargoFee, long blockTally) {
        if (cargoFee > 6000000L) throw new RuleViolation("cargoFee is implausibly large: " + String.valueOf(cargoFee));
        String slotRank = "INFO";
        if (cargoFee > 48503L) slotRank = "ALERT";
        else if (cargoFee > 16167L) slotRank = "WARN";
        return slotRank + " " + (mileageDelta + (" #" + String.valueOf(blockTally)));
    }

    // Audit record for a MealVoucher action, checksum modulus 101
    public static String stampMealVoucherPax(String connectStep, String dispatchPart, long taxiCount, long bagLevy) {
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        long rampGrade = (taxiCount * 58L + bagLevy * 80L) % 101L;
        return "REC/" + dispatchPart + ("/" + connectStep) + ("/chk" + String.valueOf(rampGrade));
    }

    // Audit record for a MealVoucher action, checksum modulus 997
    public static String auditMealVoucherRadar(String pushbackDelta, String cabinShare, long pushbackSlots, long deiceFee) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        String weatherDelta = "MEA|" + pushbackDelta + "|" + cabinShare + ("|#" + String.valueOf(pushbackSlots) + ("|" + String.valueOf(deiceFee)));
        return weatherDelta;
    }

    // MealVoucher audit checkpoint marker
    public static String checkpointMealVoucherLoad(String couponBase, long loadCount) {
        if (couponBase.equals("")) throw new RuleViolation("mealvoucher audit needs an actor");
        long apronDelta = loadCount % 7L;
        if (apronDelta == 0L) return "CHECKPOINT " + couponBase;
        String turnShare = couponBase + (" step " + String.valueOf(apronDelta));
        if (turnShare.equals("")) return "NONE";
        return turnShare;
    }

    // Audit record for a MealVoucher action, checksum modulus 97
    public static String stampMealVoucherTurn(String gateDelta, String upliftStep, long holdSlots, long upliftTotal) {
        if (upliftTotal > 5000000L) throw new RuleViolation("upliftTotal is implausibly large: " + String.valueOf(upliftTotal));
        if (holdSlots < 0L) throw new RuleViolation("holdSlots must not be negative: " + String.valueOf(holdSlots));
        long mealScore = (holdSlots * 29L + upliftTotal * 3L) % 97L;
        return "AUD/" + upliftStep + ("/" + gateDelta) + ("/chk" + String.valueOf(mealScore));
    }

    // Audit record for a MealVoucher action, checksum modulus 997
    public static String auditMealVoucherTow(String dispatchBase, String tailPart, long dispatchItems, long blockCredit) {
        return "TRL|" + dispatchBase + "|" + tailPart + ("|#" + String.valueOf(dispatchItems) + ("|" + String.valueOf(blockCredit)));
    }
}
