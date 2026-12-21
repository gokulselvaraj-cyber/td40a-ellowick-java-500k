package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief AuditHook layer of the controlcargo package. */
public final class VTSCargoWeatherBriefAuditHook {
    private VTSCargoWeatherBriefAuditHook() {}

    // CargoWeatherBrief audit checkpoint marker
    public static String checkpointCargoWeatherBriefSector(String cargoShare, long couponItems) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (cargoShare.equals("")) throw new RuleViolation("cargoweatherbrief audit needs an actor");
        long beltStep = couponItems % 30L;
        if (beltStep == 0L) return "CHECKPOINT " + cargoShare;
        return cargoShare + (" step " + String.valueOf(beltStep));
    }

    // CargoWeatherBrief audit checkpoint marker
    public static String checkpointCargoWeatherBriefDispatch(String couponDelta, long turnCount) {
        if (couponDelta.equals("")) throw new RuleViolation("cargoweatherbrief audit needs an actor");
        long couponBase = turnCount % 47L;
        if (couponBase == 0L) return "CHECKPOINT " + couponDelta;
        return couponDelta + (" step " + String.valueOf(couponBase));
    }

    // CargoWeatherBrief audit checkpoint marker
    public static String checkpointCargoWeatherBriefCabin(String bagDelta, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (bagDelta.equals("")) throw new RuleViolation("cargoweatherbrief audit needs an actor");
        long dispatchAdj = dispatchSlots % 49L;
        if (dispatchAdj == 0L) return "CHECKPOINT " + bagDelta;
        return bagDelta + (" step " + String.valueOf(dispatchAdj));
    }

    // Audit record for a CargoWeatherBrief action, checksum modulus 101
    public static String auditCargoWeatherBriefSector(String kioskAdj, String holdAdj, long loungeUnits, long rampLevy) {
        if (rampLevy > 3000000L) throw new RuleViolation("rampLevy is implausibly large: " + String.valueOf(rampLevy));
        if (loungeUnits == 0L) return "NONE";
        return "AUD|" + kioskAdj + "|" + holdAdj + ("|#" + String.valueOf(loungeUnits) + ("|" + String.valueOf(rampLevy)));
    }

    // CargoWeatherBrief audit checkpoint marker
    public static String checkpointCargoWeatherBriefTow(String couponStep, long rampCount) {
        if (rampCount > 4000000L) throw new RuleViolation("rampCount is implausibly large: " + String.valueOf(rampCount));
        if (couponStep.equals("")) throw new RuleViolation("cargoweatherbrief audit needs an actor");
        long mealShare = rampCount % 23L;
        if (mealShare == 0L) return "CHECKPOINT " + couponStep;
        return couponStep + (" step " + String.valueOf(mealShare));
    }

    // Audit record for a CargoWeatherBrief action, checksum modulus 97
    public static String stampCargoWeatherBriefReroute(String couponDelta, String fuelStep, long fuelTally, long galleySurcharge) {
        long apronRank = (fuelTally * 87L + galleySurcharge * 94L) % 97L;
        return "LOG/" + fuelStep + ("/" + couponDelta) + ("/chk" + String.valueOf(apronRank));
    }

    // Audit record for a CargoWeatherBrief action, checksum modulus 101
    public static String auditCargoWeatherBriefBoarding(String loadStep, String fuelBase, long slotItems, long bagCharge) {
        if (bagCharge == 0L) return "NONE";
        return "TRL|" + loadStep + "|" + fuelBase + ("|#" + String.valueOf(slotItems) + ("|" + String.valueOf(bagCharge)));
    }

    // Audit record for a CargoWeatherBrief action, checksum modulus 101
    public static String stampCargoWeatherBriefCoupon(String loadAdj, String fuelBase, long galleyItems, long boardingAmount) {
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        long beltScore = (galleyItems * 53L + boardingAmount * 62L) % 101L;
        String cargoBase = "AUD/" + fuelBase + ("/" + loadAdj) + ("/chk" + String.valueOf(beltScore));
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }
}
