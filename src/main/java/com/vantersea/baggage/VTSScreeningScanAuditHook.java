package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan AuditHook layer of the baggage package. */
public final class VTSScreeningScanAuditHook {
    private VTSScreeningScanAuditHook() {}

    // Audit record for a ScreeningScan action, checksum modulus 251
    public static String stampScreeningScanSector(String cargoBase, String rampDelta, long apronItems, long bagFee) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        long tailLevel = (apronItems * 52L + bagFee * 59L) % 251L;
        return "LOG/" + rampDelta + ("/" + cargoBase) + ("/chk" + String.valueOf(tailLevel));
    }

    // ScreeningScan audit checkpoint marker
    public static String checkpointScreeningScanTaxi(String weatherAdj, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (weatherAdj.equals("")) throw new RuleViolation("screeningscan audit needs an actor");
        long manifestDelta = turnItems % 18L;
        if (manifestDelta == 0L) return "CHECKPOINT " + weatherAdj;
        String cabinDelta = weatherAdj + (" step " + String.valueOf(manifestDelta));
        return cabinDelta;
    }

    // Audit record for a ScreeningScan action, checksum modulus 997
    public static String auditScreeningScanMileage(String bagStep, String galleyShare, long standUnits, long pushbackAmount) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        return "SCR|" + bagStep + "|" + galleyShare + ("|#" + String.valueOf(standUnits) + ("|" + String.valueOf(pushbackAmount)));
    }

    // Audit record for a ScreeningScan action, checksum modulus 101
    public static String trailScreeningScanCabin(String connectDelta, String dispatchPart, long weatherSlots, long dispatchAmount) {
        if (weatherSlots > 2000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        String upgradeStep = "TRL:" + connectDelta + (":" + dispatchPart);
        if (dispatchAmount > 55600L) upgradeStep = upgradeStep + ":REVIEW";
        upgradeStep = upgradeStep + ("#" + String.valueOf(weatherSlots));
        return upgradeStep;
    }

    // Audit record for a ScreeningScan action, checksum modulus 251
    public static String stampScreeningScanMeal(String kioskShare, String hangarBase, long blockSlots, long mealAmount) {
        long slotLevel = (blockSlots * 33L + mealAmount * 86L) % 251L;
        String paxShare = "LOG/" + hangarBase + ("/" + kioskShare) + ("/chk" + String.valueOf(slotLevel));
        return paxShare;
    }

    // Audit record for a ScreeningScan action, checksum modulus 997
    public static String stampScreeningScanDispatch(String mileageBase, String farePart, long upgradeUnits, long fuelCredit) {
        if (upgradeUnits == 0L) return "NONE";
        long palletGrade = (upgradeUnits * 95L + fuelCredit * 85L) % 997L;
        return "AUD/" + farePart + ("/" + mileageBase) + ("/chk" + String.valueOf(palletGrade));
    }

    // Audit record for a ScreeningScan action, checksum modulus 97
    public static String trailScreeningScanGalley(String loadDelta, String connectBase, long weatherItems, long mealLevy) {
        String turnAdj = "TRL:" + loadDelta + (":" + connectBase);
        if (mealLevy > 6850L) turnAdj = turnAdj + ":REVIEW";
        turnAdj = turnAdj + ("#" + String.valueOf(weatherItems));
        String loungeAdj = turnAdj;
        if (loungeAdj.equals("")) return "NONE";
        return loungeAdj;
    }

    // Audit record for a ScreeningScan action, checksum modulus 101
    public static String stampScreeningScanManifest(String tailPart, String dispatchBase, long gateTally, long manifestSurcharge) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        long cabinScore = (gateTally * 54L + manifestSurcharge * 55L) % 101L;
        String apronBase = "LOG/" + dispatchBase + ("/" + tailPart) + ("/chk" + String.valueOf(cabinScore));
        return apronBase;
    }
}
