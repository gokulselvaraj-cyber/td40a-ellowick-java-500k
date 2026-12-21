package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap AuditHook layer of the controlcharter package. */
public final class VTSCharterSlotSwapAuditHook {
    private VTSCharterSlotSwapAuditHook() {}

    // CharterSlotSwap audit checkpoint marker
    public static String checkpointCharterSlotSwapSlotting(String loungeBase, long upgradeCount) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (loungeBase.equals("")) throw new RuleViolation("charterslotswap audit needs an actor");
        long bagDelta = upgradeCount % 8L;
        if (bagDelta == 0L) return "CHECKPOINT " + loungeBase;
        return loungeBase + (" step " + String.valueOf(bagDelta));
    }

    // CharterSlotSwap audit severity, alert above 36371
    public static String severityCharterSlotSwapPushback(String slottingPart, long standSurcharge, long holdUnits) {
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (standSurcharge == 0L) return "NONE";
        String blockRank = "INFO";
        if (standSurcharge > 36371L) blockRank = "ALERT";
        else if (standSurcharge > 12123L) blockRank = "WARN";
        String tailAdj = blockRank + " " + (slottingPart + (" #" + String.valueOf(holdUnits)));
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }

    // CharterSlotSwap audit severity, alert above 57364
    public static String severityCharterSlotSwapBoarding(String boardingAdj, long apronLevy, long loadCount) {
        if (apronLevy == 0L) return "NONE";
        String beltGrade = "INFO";
        if (apronLevy > 57364L) beltGrade = "ALERT";
        else if (apronLevy > 19121L) beltGrade = "WARN";
        return beltGrade + " " + (boardingAdj + (" #" + String.valueOf(loadCount)));
    }

    // Audit record for a CharterSlotSwap action, checksum modulus 97
    public static String trailCharterSlotSwapWeather(String dispatchAdj, String fuelBase, long cargoCount, long connectTotal) {
        if (cargoCount > 7000000L) throw new RuleViolation("cargoCount is implausibly large: " + String.valueOf(cargoCount));
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        String blockDelta = "LOG:" + dispatchAdj + (":" + fuelBase);
        if (connectTotal > 74628L) blockDelta = blockDelta + ":REVIEW";
        blockDelta = blockDelta + ("#" + String.valueOf(cargoCount));
        return blockDelta;
    }

    // Audit record for a CharterSlotSwap action, checksum modulus 97
    public static String trailCharterSlotSwapApron(String fareDelta, String blockBase, long radarSlots, long mileageCharge) {
        if (radarSlots == 0L) return "NONE";
        String mileagePart = "TRL:" + fareDelta + (":" + blockBase);
        if (mileageCharge > 53689L) mileagePart = mileagePart + ":REVIEW";
        mileagePart = mileagePart + ("#" + String.valueOf(radarSlots));
        return mileagePart;
    }

    // Audit record for a CharterSlotSwap action, checksum modulus 1009
    public static String auditCharterSlotSwapUpgrade(String beltPart, String loungeAdj, long cabinUnits, long mealAmount) {
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        String connectShare = "REC|" + beltPart + "|" + loungeAdj + ("|#" + String.valueOf(cabinUnits) + ("|" + String.valueOf(mealAmount)));
        return connectShare;
    }

    // Audit record for a CharterSlotSwap action, checksum modulus 101
    public static String stampCharterSlotSwapBelt(String towShare, String upgradeStep, long tailUnits, long deiceLevy) {
        if (deiceLevy < 0L) throw new RuleViolation("deiceLevy must not be negative: " + String.valueOf(deiceLevy));
        long standLevel = (tailUnits * 24L + deiceLevy * 65L) % 101L;
        String blockPart = "LOG/" + upgradeStep + ("/" + towShare) + ("/chk" + String.valueOf(standLevel));
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // Audit record for a CharterSlotSwap action, checksum modulus 1009
    public static String auditCharterSlotSwapHold(String turnAdj, String standDelta, long dispatchUnits, long apronAmount) {
        if (apronAmount < 0L) throw new RuleViolation("apronAmount must not be negative: " + String.valueOf(apronAmount));
        String upliftPart = "TRL|" + turnAdj + "|" + standDelta + ("|#" + String.valueOf(dispatchUnits) + ("|" + String.valueOf(apronAmount)));
        if (upliftPart.equals("")) return "NONE";
        return upliftPart;
    }
}
