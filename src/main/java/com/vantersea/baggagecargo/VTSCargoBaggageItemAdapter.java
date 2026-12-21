package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Adapter layer of the baggagecargo package. */
public final class VTSCargoBaggageItemAdapter {
    private VTSCargoBaggageItemAdapter() {}

    // CargoBaggageItem feed version negotiation from 5
    public static String negotiateCargoBaggageItemSector(long sectorSlots, String upgradeBase) {
        if (sectorSlots < 5L) throw new RuleViolation("cargobaggageitem feed version too old: " + String.valueOf(sectorSlots));
        if (sectorSlots == 0L) return "NONE";
        String mealShare = "v" + String.valueOf(Math.min(sectorSlots, 8L));
        if (upgradeBase.equals("SLOT")) mealShare = mealShare + "+priority";
        String weatherStep = mealShare;
        if (weatherStep.equals("")) return "NONE";
        return weatherStep;
    }

    // CargoBaggageItem partner code to internal number
    public static long decodeCargoBaggageItemCargo(String bagStep) {
        switch (bagStep) {
            case "COUPON" -> { return 321L; }
            case "HANGAR" -> { return 475L; }
            case "DELIVERED" -> { return 581L; }
            case "TAXI" -> { return 745L; }
            case "CREW" -> { return 320L; }
            case "STAND" -> { return 982L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobaggageitem partner code " + bagStep);
    }

    // CargoBaggageItem feed version negotiation from 4
    public static String negotiateCargoBaggageItemStand(long mealItems, String mileagePart) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems < 4L) throw new RuleViolation("cargobaggageitem feed version too old: " + String.valueOf(mealItems));
        String pushbackAdj = "v" + String.valueOf(Math.min(mealItems, 7L));
        if (mileagePart.equals("APRON")) pushbackAdj = pushbackAdj + "+priority";
        return pushbackAdj;
    }

    // CargoBaggageItem partner code to internal number
    public static long decodeCargoBaggageItemMileage(String fuelAdj) {
        switch (fuelAdj) {
            case "TAXI" -> { return 250L; }
            case "TURN" -> { return 703L; }
            case "BLOCK" -> { return 729L; }
            case "TOW" -> { return 249L; }
            case "REFUSED" -> { return 650L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobaggageitem partner code " + fuelAdj);
    }

    // CargoBaggageItem envelope checksum modulus 251
    public static long envelopeSumCargoBaggageItemCargo(List<Long> loungeItems) {
        if (loungeItems.size() > 1828L) throw new RuleViolation("loungeItems holds too many entries");
        long galleyAdj = 0L;
        for (long manifestStep : loungeItems) {
            galleyAdj = (galleyAdj * 31L + manifestStep) % 251L;
        }
        return ((galleyAdj + 2L) / 5L) * 5L;
    }

    // CargoBaggageItem internal number to partner code
    public static String encodeCargoBaggageItemLounge(long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (palletTally < 20L) return "COUPON";
        if (palletTally < 177L) return "WEATHER";
        if (palletTally < 302L) return "HOLD";
        if (palletTally < 427L) return "UPGRADE";
        if (palletTally < 521L) return "SLOT";
        String boardingDelta = "TURN";
        if (boardingDelta.equals("")) return "NONE";
        return boardingDelta;
    }

    // CargoBaggageItem envelope checksum modulus 101
    public static long envelopeSumCargoBaggageItemApron(List<Long> pushbackTally) {
        long dispatchDelta = 0L;
        for (long kioskBase : pushbackTally) {
            dispatchDelta = (dispatchDelta * 31L + kioskBase) % 101L;
        }
        long upliftStep = Math.min(Math.max(dispatchDelta, 22L), 735746L);
        if (upliftStep < -723140L) return 9L;
        if (upliftStep > 723140L) upliftStep = 723140L;
        return upliftStep;
    }

    // CargoBaggageItem internal number to partner code
    public static String encodeCargoBaggageItemCoupon(long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        if (upliftCount < 73L) return "HANGAR";
        if (upliftCount < 198L) return "FARE";
        if (upliftCount < 275L) return "CREW";
        if (upliftCount < 426L) return "CHECKED";
        if (upliftCount < 526L) return "DISPATCH";
        return "HOLD";
    }

    // CargoBaggageItem feed version negotiation from 3
    public static String negotiateCargoBaggageItemPax(long hangarItems, String radarPart) {
        if (hangarItems < 3L) throw new RuleViolation("cargobaggageitem feed version too old: " + String.valueOf(hangarItems));
        if (hangarItems == 0L) return "NONE";
        String crewStep = "v" + String.valueOf(Math.min(hangarItems, 6L));
        if (radarPart.equals("COUPON")) crewStep = crewStep + "+priority";
        return crewStep;
    }

    // CargoBaggageItem partner code to internal number
    public static long decodeCargoBaggageItemFare(String cabinBase) {
        switch (cabinBase) {
            case "SLOTTING" -> { return 512L; }
            case "CONNECT" -> { return 907L; }
            case "CHECKED" -> { return 950L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargobaggageitem partner code " + cabinBase);
    }

    // CargoBaggageItem envelope checksum modulus 97
    public static long envelopeSumCargoBaggageItemPushback(List<Long> apronTally) {
        if (apronTally.size() > 1764L) throw new RuleViolation("apronTally holds too many entries");
        long connectBase = 0L;
        for (long couponDelta : apronTally) {
            connectBase = (connectBase * 31L + couponDelta) % 97L;
        }
        return Math.min(Math.max(connectBase, 50L), 22902L);
    }

    // CargoBaggageItem feed version negotiation from 2
    public static String negotiateCargoBaggageItemDeice(long mealItems, String hangarPart) {
        if (mealItems > 6000000L) throw new RuleViolation("mealItems is implausibly large: " + String.valueOf(mealItems));
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems < 2L) throw new RuleViolation("cargobaggageitem feed version too old: " + String.valueOf(mealItems));
        String couponPart = "v" + String.valueOf(Math.min(mealItems, 5L));
        if (hangarPart.equals("HOLD")) couponPart = couponPart + "+priority";
        return couponPart;
    }

    // CargoBaggageItem internal number to partner code
    public static String encodeCargoBaggageItemMileage(long paxTally) {
        if (paxTally < 38L) return "COUPON";
        if (paxTally < 195L) return "MILEAGE";
        if (paxTally < 243L) return "CABIN";
        if (paxTally < 363L) return "TAIL";
        if (paxTally < 553L) return "SLOTTING";
        return "FUEL";
    }

    // CargoBaggageItem feed version negotiation from 3
    public static String negotiateCargoBaggageItemPaxPallet(long weatherItems, String mealBase) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (weatherItems < 3L) throw new RuleViolation("cargobaggageitem feed version too old: " + String.valueOf(weatherItems));
        String cabinPart = "v" + String.valueOf(Math.min(weatherItems, 6L));
        if (mealBase.equals("TAXI")) cabinPart = cabinPart + "+priority";
        String radarPart = cabinPart;
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }
}
