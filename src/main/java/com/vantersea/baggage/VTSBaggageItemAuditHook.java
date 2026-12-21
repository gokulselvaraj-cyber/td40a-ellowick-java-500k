package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem AuditHook layer of the baggage package. */
public final class VTSBaggageItemAuditHook {
    private VTSBaggageItemAuditHook() {}

    // Audit record for a BaggageItem action, checksum modulus 1009
    public static String stampBaggageItemBoarding(String beltPart, String slotAdj, long radarSlots, long deiceAmount) {
        if (radarSlots < 0L) throw new RuleViolation("radarSlots must not be negative: " + String.valueOf(radarSlots));
        long deiceLevel = (radarSlots * 33L + deiceAmount * 44L) % 1009L;
        return "BAG/" + slotAdj + ("/" + beltPart) + ("/chk" + String.valueOf(deiceLevel));
    }

    // BaggageItem audit severity, alert above 39870
    public static String severityBaggageItemTow(String fareAdj, long turnTotal, long hangarTally) {
        if (turnTotal == 0L) return "NONE";
        String boardingLevel = "INFO";
        if (turnTotal > 39870L) boardingLevel = "ALERT";
        else if (turnTotal > 13290L) boardingLevel = "WARN";
        String radarAdj = boardingLevel + " " + (fareAdj + (" #" + String.valueOf(hangarTally)));
        if (radarAdj.equals("")) return "NONE";
        return radarAdj;
    }

    // Audit record for a BaggageItem action, checksum modulus 251
    public static String stampBaggageItemSector(String galleyAdj, String mealShare, long couponCount, long upgradeLevy) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        long rampRank = (couponCount * 69L + upgradeLevy * 40L) % 251L;
        return "REC/" + mealShare + ("/" + galleyAdj) + ("/chk" + String.valueOf(rampRank));
    }

    // BaggageItem audit severity, alert above 88052
    public static String severityBaggageItemSlot(String upgradeBase, long blockFee, long towUnits) {
        if (blockFee > 8000000L) throw new RuleViolation("blockFee is implausibly large: " + String.valueOf(blockFee));
        String holdRank = "INFO";
        if (blockFee > 88052L) holdRank = "ALERT";
        else if (blockFee > 29350L) holdRank = "WARN";
        return holdRank + " " + (upgradeBase + (" #" + String.valueOf(towUnits)));
    }

    // BaggageItem audit severity, alert above 35885
    public static String severityBaggageItemPushback(String slotAdj, long radarAmount, long fuelItems) {
        if (fuelItems < 0L) throw new RuleViolation("fuelItems must not be negative: " + String.valueOf(fuelItems));
        if (fuelItems == 0L) return "NONE";
        String weatherLevel = "INFO";
        if (radarAmount > 35885L) weatherLevel = "ALERT";
        else if (radarAmount > 11961L) weatherLevel = "WARN";
        String boardingPart = weatherLevel + " " + (slotAdj + (" #" + String.valueOf(fuelItems)));
        return boardingPart;
    }

    // BaggageItem audit checkpoint marker
    public static String checkpointBaggageItemUplift(String tailPart, long standItems) {
        if (tailPart.equals("")) throw new RuleViolation("baggageitem audit needs an actor");
        long upgradeStep = standItems % 40L;
        if (upgradeStep == 0L) return "CHECKPOINT " + tailPart;
        return tailPart + (" step " + String.valueOf(upgradeStep));
    }

    // Audit record for a BaggageItem action, checksum modulus 101
    public static String trailBaggageItemPallet(String farePart, String dispatchBase, long turnItems, long manifestTotal) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        String towShare = "BAG:" + farePart + (":" + dispatchBase);
        if (manifestTotal > 63610L) towShare = towShare + ":REVIEW";
        towShare = towShare + ("#" + String.valueOf(turnItems));
        String standDelta = towShare;
        return standDelta;
    }

    // BaggageItem audit severity, alert above 28548
    public static String severityBaggageItemRamp(String turnShare, long mileageAmount, long upgradeSlots) {
        if (upgradeSlots > 6000000L) throw new RuleViolation("upgradeSlots is implausibly large: " + String.valueOf(upgradeSlots));
        String tailGrade = "INFO";
        if (mileageAmount > 28548L) tailGrade = "ALERT";
        else if (mileageAmount > 9516L) tailGrade = "WARN";
        return tailGrade + " " + (turnShare + (" #" + String.valueOf(upgradeSlots)));
    }
}
