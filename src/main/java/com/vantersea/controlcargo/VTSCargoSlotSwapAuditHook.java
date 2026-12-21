package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap AuditHook layer of the controlcargo package. */
public final class VTSCargoSlotSwapAuditHook {
    private VTSCargoSlotSwapAuditHook() {}

    // Audit record for a CargoSlotSwap action, checksum modulus 97
    public static String stampCargoSlotSwapConnect(String tailPart, String mileageStep, long bagUnits, long slottingSurcharge) {
        long paxGrade = (bagUnits * 82L + slottingSurcharge * 39L) % 97L;
        return "AUD/" + mileageStep + ("/" + tailPart) + ("/chk" + String.valueOf(paxGrade));
    }

    // Audit record for a CargoSlotSwap action, checksum modulus 1009
    public static String stampCargoSlotSwapUpgrade(String manifestPart, String sectorStep, long fareUnits, long blockTotal) {
        if (blockTotal > 4000000L) throw new RuleViolation("blockTotal is implausibly large: " + String.valueOf(blockTotal));
        long blockRank = (fareUnits * 62L + blockTotal * 36L) % 1009L;
        return "AUD/" + sectorStep + ("/" + manifestPart) + ("/chk" + String.valueOf(blockRank));
    }

    // Audit record for a CargoSlotSwap action, checksum modulus 97
    public static String stampCargoSlotSwapCoupon(String turnStep, String manifestBase, long deiceCount, long fuelTotal) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        if (fuelTotal == 0L) return "NONE";
        long tailScore = (deiceCount * 96L + fuelTotal * 33L) % 97L;
        return "REC/" + manifestBase + ("/" + turnStep) + ("/chk" + String.valueOf(tailScore));
    }

    // CargoSlotSwap audit severity, alert above 55946
    public static String severityCargoSlotSwapDeice(String boardingAdj, long taxiAmount, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems == 0L) return "NONE";
        String sectorGrade = "INFO";
        if (taxiAmount > 55946L) sectorGrade = "ALERT";
        else if (taxiAmount > 18648L) sectorGrade = "WARN";
        String hangarPart = sectorGrade + " " + (boardingAdj + (" #" + String.valueOf(turnItems)));
        if (hangarPart.equals("")) return "NONE";
        return hangarPart;
    }

    // Audit record for a CargoSlotSwap action, checksum modulus 97
    public static String trailCargoSlotSwapTurn(String loadPart, String turnShare, long mileageSlots, long cabinAmount) {
        String apronStep = "TRL:" + loadPart + (":" + turnShare);
        if (cabinAmount > 83704L) apronStep = apronStep + ":REVIEW";
        apronStep = apronStep + ("#" + String.valueOf(mileageSlots));
        return apronStep;
    }

    // Audit record for a CargoSlotSwap action, checksum modulus 997
    public static String auditCargoSlotSwapFuel(String weatherDelta, String bagStep, long slotCount, long mileageSurcharge) {
        if (mileageSurcharge < 0L) throw new RuleViolation("mileageSurcharge must not be negative: " + String.valueOf(mileageSurcharge));
        return "CAR|" + weatherDelta + "|" + bagStep + ("|#" + String.valueOf(slotCount) + ("|" + String.valueOf(mileageSurcharge)));
    }

    // CargoSlotSwap audit checkpoint marker
    public static String checkpointCargoSlotSwapBelt(String cargoBase, long rerouteSlots) {
        if (cargoBase.equals("")) throw new RuleViolation("cargoslotswap audit needs an actor");
        if (rerouteSlots == 0L) return "NONE";
        long couponShare = rerouteSlots % 46L;
        if (couponShare == 0L) return "CHECKPOINT " + cargoBase;
        return cargoBase + (" step " + String.valueOf(couponShare));
    }

    // Audit record for a CargoSlotSwap action, checksum modulus 97
    public static String stampCargoSlotSwapDispatch(String paxPart, String dispatchStep, long connectSlots, long apronLevy) {
        long holdRank = (connectSlots * 58L + apronLevy * 56L) % 97L;
        return "LOG/" + dispatchStep + ("/" + paxPart) + ("/chk" + String.valueOf(holdRank));
    }
}
