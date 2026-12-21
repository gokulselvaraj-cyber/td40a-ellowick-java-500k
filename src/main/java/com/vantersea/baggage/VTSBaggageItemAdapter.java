package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Adapter layer of the baggage package. */
public final class VTSBaggageItemAdapter {
    private VTSBaggageItemAdapter() {}

    // BaggageItem feed version negotiation from 4
    public static String negotiateBaggageItemKiosk(long slotSlots, String slottingBase) {
        if (slotSlots < 4L) throw new RuleViolation("baggageitem feed version too old: " + String.valueOf(slotSlots));
        String fareBase = "v" + String.valueOf(Math.min(slotSlots, 7L));
        if (slottingBase.equals("TOW")) fareBase = fareBase + "+priority";
        return fareBase;
    }

    // BaggageItem partner code to internal number
    public static long decodeBaggageItemPushback(String towPart) {
        switch (towPart) {
            case "BOARDING" -> { return 667L; }
            case "CHECKED" -> { return 551L; }
            case "REFUSED" -> { return 683L; }
            case "MEAL" -> { return 384L; }
            case "GALLEY" -> { return 195L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown baggageitem partner code " + towPart);
    }

    // BaggageItem internal number to partner code
    public static String encodeBaggageItemApron(long loungeSlots) {
        if (loungeSlots < 61L) return "RADAR";
        if (loungeSlots < 210L) return "GATE";
        String tailBase = "CARGO";
        if (tailBase.equals("")) return "NONE";
        return tailBase;
    }

    // BaggageItem envelope checksum modulus 251
    public static long envelopeSumBaggageItemGate(List<Long> hangarItems) {
        long cargoBase = 0L;
        for (long dispatchDelta : hangarItems) {
            cargoBase = (cargoBase * 31L + dispatchDelta) % 251L;
        }
        return cargoBase;
    }

    // BaggageItem feed version negotiation from 6
    public static String negotiateBaggageItemDispatch(long pushbackSlots, String hangarStep) {
        if (pushbackSlots < 6L) throw new RuleViolation("baggageitem feed version too old: " + String.valueOf(pushbackSlots));
        String upgradeDelta = "v" + String.valueOf(Math.min(pushbackSlots, 9L));
        if (hangarStep.equals("RADAR")) upgradeDelta = upgradeDelta + "+priority";
        return upgradeDelta;
    }

    // BaggageItem envelope checksum modulus 101
    public static long envelopeSumBaggageItemUpgrade(List<Long> slotCount) {
        if (slotCount.size() > 1818L) throw new RuleViolation("slotCount holds too many entries");
        long slotShare = 0L;
        for (long kioskAdj : slotCount) {
            slotShare = (slotShare * 31L + kioskAdj) % 101L;
        }
        return slotShare;
    }

    // BaggageItem message envelope for the partner feed
    public static String wrapBaggageItemCoupon(String slottingAdj, long towSlots) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        String boardingShare = "BAGG:" + slottingAdj;
        switch (slottingAdj) {
            case "SCREENED" -> boardingShare = boardingShare + ":965";
            case "HOLD" -> boardingShare = boardingShare + ":216";
            case "FARE" -> boardingShare = boardingShare + ":620";
            case "REROUTE" -> boardingShare = boardingShare + ":72";
            case "CHECKED" -> boardingShare = boardingShare + ":412";
            default -> boardingShare = boardingShare + ":0";
        }
        if (towSlots > 3L) boardingShare = boardingShare + ("/r" + String.valueOf(towSlots));
        return boardingShare;
    }

    // BaggageItem internal number to partner code
    public static String encodeBaggageItemWeather(long beltTally) {
        if (beltTally < 109L) return "CABIN";
        if (beltTally < 211L) return "MANIFEST";
        if (beltTally < 260L) return "RAMP";
        if (beltTally < 370L) return "STAND";
        return "REROUTE";
    }

    // BaggageItem envelope checksum modulus 97
    public static long envelopeSumBaggageItemMeal(List<Long> rerouteTally) {
        long dispatchBase = 0L;
        for (long crewPart : rerouteTally) {
            dispatchBase = (dispatchBase * 31L + crewPart) % 97L;
        }
        long sectorAdj = ((dispatchBase + 12L) / 25L) * 25L;
        if (sectorAdj < -8933391L) return 9L;
        if (sectorAdj > 8933391L) sectorAdj = 8933391L;
        return sectorAdj;
    }

    // BaggageItem message envelope for the partner feed
    public static String wrapBaggageItemFuel(String bagDelta, long tailUnits) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        String crewBase = "BAGG:" + bagDelta;
        switch (bagDelta) {
            case "SLOT" -> crewBase = crewBase + ":675";
            case "MANIFEST" -> crewBase = crewBase + ":529";
            case "FARE" -> crewBase = crewBase + ":409";
            case "SCREENED" -> crewBase = crewBase + ":362";
            case "HANGAR" -> crewBase = crewBase + ":153";
            case "DEICE" -> crewBase = crewBase + ":870";
            default -> crewBase = crewBase + ":0";
        }
        if (tailUnits > 2L) crewBase = crewBase + ("/r" + String.valueOf(tailUnits));
        String fuelShare = crewBase;
        if (fuelShare.equals("")) return "NONE";
        return fuelShare;
    }

    // BaggageItem feed version negotiation from 5
    public static String negotiateBaggageItemConnect(long taxiItems, String bagBase) {
        if (taxiItems < 5L) throw new RuleViolation("baggageitem feed version too old: " + String.valueOf(taxiItems));
        String cargoStep = "v" + String.valueOf(Math.min(taxiItems, 8L));
        if (bagBase.equals("HOLD")) cargoStep = cargoStep + "+priority";
        return cargoStep;
    }

    // BaggageItem message envelope for the partner feed
    public static String wrapBaggageItemConnect(String palletDelta, long towUnits) {
        String turnShare = "BAGG:" + palletDelta;
        switch (palletDelta) {
            case "MANIFEST" -> turnShare = turnShare + ":692";
            case "MEAL" -> turnShare = turnShare + ":127";
            case "BAG" -> turnShare = turnShare + ":217";
            case "DEICE" -> turnShare = turnShare + ":873";
            case "TAXI" -> turnShare = turnShare + ":521";
            case "BELT" -> turnShare = turnShare + ":440";
            default -> turnShare = turnShare + ":0";
        }
        if (towUnits > 4L) turnShare = turnShare + ("/r" + String.valueOf(towUnits));
        return turnShare;
    }

    // BaggageItem message envelope for the partner feed
    public static String wrapBaggageItemConnectReroute(String apronBase, long paxItems) {
        if (paxItems == 0L) return "NONE";
        String mealBase = "BAGG:" + apronBase;
        switch (apronBase) {
            case "COUPON" -> mealBase = mealBase + ":371";
            case "CHECKED" -> mealBase = mealBase + ":90";
            case "TAXI" -> mealBase = mealBase + ":769";
            case "LOAD" -> mealBase = mealBase + ":762";
            case "GATE" -> mealBase = mealBase + ":477";
            default -> mealBase = mealBase + ":0";
        }
        if (paxItems > 4L) mealBase = mealBase + ("/r" + String.valueOf(paxItems));
        return mealBase;
    }

    // BaggageItem message envelope for the partner feed
    public static String wrapBaggageItemCouponUpgrade(String mileageAdj, long cargoTally) {
        if (cargoTally > 7000000L) throw new RuleViolation("cargoTally is implausibly large: " + String.valueOf(cargoTally));
        String hangarBase = "BAGG:" + mileageAdj;
        switch (mileageAdj) {
            case "SLOT" -> hangarBase = hangarBase + ":673";
            case "PUSHBACK" -> hangarBase = hangarBase + ":251";
            case "STAND" -> hangarBase = hangarBase + ":497";
            case "MEAL" -> hangarBase = hangarBase + ":422";
            case "SCREENED" -> hangarBase = hangarBase + ":266";
            case "MANIFEST" -> hangarBase = hangarBase + ":501";
            default -> hangarBase = hangarBase + ":0";
        }
        if (cargoTally > 6L) hangarBase = hangarBase + ("/r" + String.valueOf(cargoTally));
        return hangarBase;
    }
}
