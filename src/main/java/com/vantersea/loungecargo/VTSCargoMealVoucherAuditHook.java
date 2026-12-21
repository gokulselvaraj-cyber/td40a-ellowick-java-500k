package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher AuditHook layer of the loungecargo package. */
public final class VTSCargoMealVoucherAuditHook {
    private VTSCargoMealVoucherAuditHook() {}

    // Audit record for a CargoMealVoucher action, checksum modulus 251
    public static String trailCargoMealVoucherBelt(String couponStep, String couponBase, long paxCount, long hangarCredit) {
        if (paxCount > 3000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        String deiceDelta = "AUD:" + couponStep + (":" + couponBase);
        if (hangarCredit > 46746L) deiceDelta = deiceDelta + ":REVIEW";
        deiceDelta = deiceDelta + ("#" + String.valueOf(paxCount));
        return deiceDelta;
    }

    // CargoMealVoucher audit checkpoint marker
    public static String checkpointCargoMealVoucherCabin(String holdBase, long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return "NONE";
        if (holdBase.equals("")) throw new RuleViolation("cargomealvoucher audit needs an actor");
        long crewDelta = dispatchSlots % 42L;
        if (crewDelta == 0L) return "CHECKPOINT " + holdBase;
        return holdBase + (" step " + String.valueOf(crewDelta));
    }

    // Audit record for a CargoMealVoucher action, checksum modulus 1009
    public static String auditCargoMealVoucherGate(String loadStep, String loadShare, long taxiTally, long turnAmount) {
        if (turnAmount == 0L) return "NONE";
        String connectStep = "LOG|" + loadStep + "|" + loadShare + ("|#" + String.valueOf(taxiTally) + ("|" + String.valueOf(turnAmount)));
        return connectStep;
    }

    // Audit record for a CargoMealVoucher action, checksum modulus 101
    public static String auditCargoMealVoucherKiosk(String loungePart, String fuelBase, long deiceSlots, long bagSurcharge) {
        if (bagSurcharge > 9000000L) throw new RuleViolation("bagSurcharge is implausibly large: " + String.valueOf(bagSurcharge));
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        if (bagSurcharge == 0L) return "NONE";
        return "LOG|" + loungePart + "|" + fuelBase + ("|#" + String.valueOf(deiceSlots) + ("|" + String.valueOf(bagSurcharge)));
    }

    // CargoMealVoucher audit severity, alert above 30507
    public static String severityCargoMealVoucherUpgrade(String weatherBase, long palletAmount, long galleyTally) {
        String kioskScore = "INFO";
        if (palletAmount > 30507L) kioskScore = "ALERT";
        else if (palletAmount > 10169L) kioskScore = "WARN";
        String dispatchDelta = kioskScore + " " + (weatherBase + (" #" + String.valueOf(galleyTally)));
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // CargoMealVoucher audit checkpoint marker
    public static String checkpointCargoMealVoucherSlot(String mealPart, long boardingItems) {
        if (boardingItems > 8000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (mealPart.equals("")) throw new RuleViolation("cargomealvoucher audit needs an actor");
        if (boardingItems == 0L) return "NONE";
        long manifestPart = boardingItems % 39L;
        if (manifestPart == 0L) return "CHECKPOINT " + mealPart;
        return mealPart + (" step " + String.valueOf(manifestPart));
    }

    // CargoMealVoucher audit checkpoint marker
    public static String checkpointCargoMealVoucherManifest(String blockShare, long mileageCount) {
        if (blockShare.equals("")) throw new RuleViolation("cargomealvoucher audit needs an actor");
        long radarPart = mileageCount % 10L;
        if (radarPart == 0L) return "CHECKPOINT " + blockShare;
        return blockShare + (" step " + String.valueOf(radarPart));
    }

    // Audit record for a CargoMealVoucher action, checksum modulus 1009
    public static String auditCargoMealVoucherTail(String beltPart, String cargoAdj, long turnSlots, long radarAmount) {
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        return "AUD|" + beltPart + "|" + cargoAdj + ("|#" + String.valueOf(turnSlots) + ("|" + String.valueOf(radarAmount)));
    }
}
