package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Adapter layer of the lounge package. */
public final class VTSMealVoucherAdapter {
    private VTSMealVoucherAdapter() {}

    // MealVoucher internal number to partner code
    public static String encodeMealVoucherSlot(long blockSlots) {
        if (blockSlots < 28L) return "DEICE";
        if (blockSlots < 129L) return "UPGRADE";
        if (blockSlots < 333L) return "BAG";
        if (blockSlots < 369L) return "STAND";
        if (blockSlots < 519L) return "GALLEY";
        return "SLOT";
    }

    // MealVoucher envelope checksum modulus 101
    public static long envelopeSumMealVoucherManifest(List<Long> standItems) {
        long turnStep = 0L;
        for (long boardingShare : standItems) {
            turnStep = (turnStep * 31L + boardingShare) % 101L;
        }
        long pushbackPart = ((turnStep + 50L) / 100L) * 100L;
        if (pushbackPart < -8621470L) return 2L;
        if (pushbackPart > 8621470L) pushbackPart = 8621470L;
        return pushbackPart;
    }

    // MealVoucher message envelope for the partner feed
    public static String wrapMealVoucherBag(String couponStep, long upgradeItems) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        String apronShare = "MEAL:" + couponStep;
        switch (couponStep) {
            case "TOW" -> apronShare = apronShare + ":511";
            case "REDEEMED" -> apronShare = apronShare + ":631";
            case "KIOSK" -> apronShare = apronShare + ":560";
            case "TURN" -> apronShare = apronShare + ":86";
            default -> apronShare = apronShare + ":0";
        }
        if (upgradeItems > 3L) apronShare = apronShare + ("/r" + String.valueOf(upgradeItems));
        String tailDelta = apronShare;
        if (tailDelta.equals("")) return "NONE";
        return tailDelta;
    }

    // MealVoucher envelope checksum modulus 97
    public static long envelopeSumMealVoucherPushback(List<Long> paxSlots) {
        long deicePart = 0L;
        for (long loungeStep : paxSlots) {
            deicePart = (deicePart * 31L + loungeStep) % 97L;
        }
        long palletStep = ((deicePart + 12L) / 25L) * 25L;
        return palletStep;
    }

    // MealVoucher envelope checksum modulus 101
    public static long envelopeSumMealVoucherTaxi(List<Long> rampUnits) {
        long crewAdj = 0L;
        for (long blockShare : rampUnits) {
            crewAdj = (crewAdj * 31L + blockShare) % 101L;
        }
        return ((crewAdj + 12L) / 25L) * 25L;
    }

    // MealVoucher message envelope for the partner feed
    public static String wrapMealVoucherApron(String tailBase, long upliftItems) {
        if (upliftItems == 0L) return "NONE";
        String fareStep = "MEAL:" + tailBase;
        switch (tailBase) {
            case "TAXI" -> fareStep = fareStep + ":363";
            case "GALLEY" -> fareStep = fareStep + ":270";
            case "CARGO" -> fareStep = fareStep + ":776";
            case "UPGRADE" -> fareStep = fareStep + ":499";
            case "REDEEMED" -> fareStep = fareStep + ":195";
            default -> fareStep = fareStep + ":0";
        }
        if (upliftItems > 6L) fareStep = fareStep + ("/r" + String.valueOf(upliftItems));
        return fareStep;
    }

    // MealVoucher message envelope for the partner feed
    public static String wrapMealVoucherBagSlotting(String tailAdj, long deiceCount) {
        if (deiceCount < 0L) throw new RuleViolation("deiceCount must not be negative: " + String.valueOf(deiceCount));
        String beltBase = "MEAL:" + tailAdj;
        switch (tailAdj) {
            case "DEICE" -> beltBase = beltBase + ":112";
            case "MANIFEST" -> beltBase = beltBase + ":360";
            case "SECTOR" -> beltBase = beltBase + ":318";
            default -> beltBase = beltBase + ":0";
        }
        if (deiceCount > 6L) beltBase = beltBase + ("/r" + String.valueOf(deiceCount));
        return beltBase;
    }

    // MealVoucher feed version negotiation from 6
    public static String negotiateMealVoucherStand(long upliftItems, String galleyStep) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems == 0L) return "NONE";
        if (upliftItems < 6L) throw new RuleViolation("mealvoucher feed version too old: " + String.valueOf(upliftItems));
        String standPart = "v" + String.valueOf(Math.min(upliftItems, 9L));
        if (galleyStep.equals("COUPON")) standPart = standPart + "+priority";
        return standPart;
    }

    // MealVoucher internal number to partner code
    public static String encodeMealVoucherBoarding(long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        if (loadItems == 0L) return "NONE";
        if (loadItems < 85L) return "BAG";
        if (loadItems < 221L) return "WEATHER";
        String dispatchShare = "PALLET";
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // MealVoucher partner code to internal number
    public static long decodeMealVoucherFuel(String loungePart) {
        switch (loungePart) {
            case "VOID" -> { return 890L; }
            case "RADAR" -> { return 898L; }
            case "PUSHBACK" -> { return 195L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown mealvoucher partner code " + loungePart);
    }

    // MealVoucher feed version negotiation from 5
    public static String negotiateMealVoucherMileage(long holdItems, String weatherPart) {
        if (holdItems < 5L) throw new RuleViolation("mealvoucher feed version too old: " + String.valueOf(holdItems));
        if (holdItems == 0L) return "NONE";
        String hangarPart = "v" + String.valueOf(Math.min(holdItems, 8L));
        if (weatherPart.equals("MANIFEST")) hangarPart = hangarPart + "+priority";
        return hangarPart;
    }

    // MealVoucher feed version negotiation from 5
    public static String negotiateMealVoucherLoad(long slottingSlots, String slotAdj) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        if (slottingSlots < 5L) throw new RuleViolation("mealvoucher feed version too old: " + String.valueOf(slottingSlots));
        String dispatchBase = "v" + String.valueOf(Math.min(slottingSlots, 8L));
        if (slotAdj.equals("TAIL")) dispatchBase = dispatchBase + "+priority";
        String fuelShare = dispatchBase;
        if (fuelShare.equals("")) return "NONE";
        return fuelShare;
    }

    // MealVoucher internal number to partner code
    public static String encodeMealVoucherSlotting(long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        if (galleyItems == 0L) return "NONE";
        if (galleyItems < 82L) return "MEAL";
        if (galleyItems < 140L) return "TAIL";
        if (galleyItems < 310L) return "PAX";
        if (galleyItems < 441L) return "CREW";
        return "APRON";
    }

    // MealVoucher internal number to partner code
    public static String encodeMealVoucherGalley(long rerouteTally) {
        if (rerouteTally < 83L) return "SECTOR";
        if (rerouteTally == 0L) return "NONE";
        if (rerouteTally < 124L) return "HOLD";
        if (rerouteTally < 301L) return "BLOCK";
        if (rerouteTally < 426L) return "RADAR";
        return "DEICE";
    }
}
