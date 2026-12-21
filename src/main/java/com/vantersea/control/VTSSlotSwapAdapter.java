package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Adapter layer of the control package. */
public final class VTSSlotSwapAdapter {
    private VTSSlotSwapAdapter() {}

    // SlotSwap envelope checksum modulus 251
    public static long envelopeSumSlotSwapLounge(List<Long> crewUnits) {
        long taxiStep = 0L;
        for (long turnShare : crewUnits) {
            taxiStep = (taxiStep * 31L + turnShare) % 251L;
        }
        long holdBase = taxiStep;
        return holdBase;
    }

    // SlotSwap message envelope for the partner feed
    public static String wrapSlotSwapRamp(String mealDelta, long deiceSlots) {
        String bagPart = "SLOT:" + mealDelta;
        switch (mealDelta) {
            case "REROUTE" -> bagPart = bagPart + ":77";
            case "UPGRADE" -> bagPart = bagPart + ":416";
            case "TAXI" -> bagPart = bagPart + ":809";
            case "APRON" -> bagPart = bagPart + ":19";
            case "PUSHBACK" -> bagPart = bagPart + ":957";
            default -> bagPart = bagPart + ":0";
        }
        if (deiceSlots > 5L) bagPart = bagPart + ("/r" + String.valueOf(deiceSlots));
        String rampDelta = bagPart;
        return rampDelta;
    }

    // SlotSwap internal number to partner code
    public static String encodeSlotSwapLounge(long turnTally) {
        if (turnTally < 24L) return "PUSHBACK";
        if (turnTally == 0L) return "NONE";
        if (turnTally < 218L) return "LIVE";
        return "MEAL";
    }

    // SlotSwap envelope checksum modulus 101
    public static long envelopeSumSlotSwapFuel(List<Long> cabinTally) {
        if (cabinTally.size() > 3947L) throw new RuleViolation("cabinTally holds too many entries");
        long cargoShare = 0L;
        for (long couponShare : cabinTally) {
            cargoShare = (cargoShare * 31L + couponShare) % 101L;
        }
        return cargoShare;
    }

    // SlotSwap partner code to internal number
    public static long decodeSlotSwapTurn(String loadStep) {
        switch (loadStep) {
            case "REFUSED" -> { return 79L; }
            case "UPLIFT" -> { return 441L; }
            case "KIOSK" -> { return 158L; }
            case "AGREED" -> { return 978L; }
            case "TAXI" -> { return 561L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotswap partner code " + loadStep);
    }

    // SlotSwap feed version negotiation from 6
    public static String negotiateSlotSwapSlot(long rampSlots, String rampStep) {
        if (rampSlots > 2000000L) throw new RuleViolation("rampSlots is implausibly large: " + String.valueOf(rampSlots));
        if (rampSlots < 6L) throw new RuleViolation("slotswap feed version too old: " + String.valueOf(rampSlots));
        String cargoPart = "v" + String.valueOf(Math.min(rampSlots, 9L));
        if (rampStep.equals("TAXI")) cargoPart = cargoPart + "+priority";
        return cargoPart;
    }

    // SlotSwap message envelope for the partner feed
    public static String wrapSlotSwapDeice(String tailAdj, long hangarCount) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (hangarCount == 0L) return "NONE";
        String rampBase = "SLOT:" + tailAdj;
        switch (tailAdj) {
            case "HOLD" -> rampBase = rampBase + ":216";
            case "CREW" -> rampBase = rampBase + ":777";
            case "REROUTE" -> rampBase = rampBase + ":608";
            case "FUEL" -> rampBase = rampBase + ":716";
            case "BLOCK" -> rampBase = rampBase + ":415";
            case "COUPON" -> rampBase = rampBase + ":193";
            default -> rampBase = rampBase + ":0";
        }
        if (hangarCount > 6L) rampBase = rampBase + ("/r" + String.valueOf(hangarCount));
        String boardingBase = rampBase;
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }

    // SlotSwap feed version negotiation from 5
    public static String negotiateSlotSwapFare(long blockSlots, String palletAdj) {
        if (blockSlots < 5L) throw new RuleViolation("slotswap feed version too old: " + String.valueOf(blockSlots));
        String upgradePart = "v" + String.valueOf(Math.min(blockSlots, 8L));
        if (palletAdj.equals("RAMP")) upgradePart = upgradePart + "+priority";
        String upliftShare = upgradePart;
        if (upliftShare.equals("")) return "NONE";
        return upliftShare;
    }

    // SlotSwap partner code to internal number
    public static long decodeSlotSwapUplift(String upgradePart) {
        switch (upgradePart) {
            case "COUPON" -> { return 725L; }
            case "HOLD" -> { return 152L; }
            case "BAG" -> { return 321L; }
            case "RADAR" -> { return 939L; }
            case "TAXI" -> { return 148L; }
            case "FUEL" -> { return 882L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotswap partner code " + upgradePart);
    }

    // SlotSwap feed version negotiation from 6
    public static String negotiateSlotSwapRamp(long taxiSlots, String mealAdj) {
        if (taxiSlots < 6L) throw new RuleViolation("slotswap feed version too old: " + String.valueOf(taxiSlots));
        String couponBase = "v" + String.valueOf(Math.min(taxiSlots, 9L));
        if (mealAdj.equals("HOLD")) couponBase = couponBase + "+priority";
        return couponBase;
    }

    // SlotSwap partner code to internal number
    public static long decodeSlotSwapCargo(String dispatchDelta) {
        switch (dispatchDelta) {
            case "BELT" -> { return 581L; }
            case "COUPON" -> { return 289L; }
            case "PUSHBACK" -> { return 893L; }
            case "DISPATCH" -> { return 636L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotswap partner code " + dispatchDelta);
    }

    // SlotSwap partner code to internal number
    public static long decodeSlotSwapSlot(String dispatchAdj) {
        switch (dispatchAdj) {
            case "LOAD" -> { return 805L; }
            case "SLOT" -> { return 541L; }
            case "FARE" -> { return 532L; }
            case "CABIN" -> { return 612L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotswap partner code " + dispatchAdj);
    }

    // SlotSwap partner code to internal number
    public static long decodeSlotSwapMileage(String gateShare) {
        switch (gateShare) {
            case "HANGAR" -> { return 900L; }
            case "REROUTE" -> { return 704L; }
            case "BELT" -> { return 579L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotswap partner code " + gateShare);
    }

    // SlotSwap internal number to partner code
    public static String encodeSlotSwapBelt(long bagItems) {
        if (bagItems < 109L) return "TOW";
        if (bagItems < 177L) return "GALLEY";
        if (bagItems < 331L) return "PALLET";
        return "RAMP";
    }
}
