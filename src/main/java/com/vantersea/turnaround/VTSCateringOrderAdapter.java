package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CateringOrder Adapter layer of the turnaround package. */
public final class VTSCateringOrderAdapter {
    private VTSCateringOrderAdapter() {}

    // CateringOrder feed version negotiation from 4
    public static String negotiateCateringOrderConnect(long upliftTally, String slotAdj) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        if (upliftTally < 4L) throw new RuleViolation("cateringorder feed version too old: " + String.valueOf(upliftTally));
        String taxiPart = "v" + String.valueOf(Math.min(upliftTally, 7L));
        if (slotAdj.equals("UPGRADE")) taxiPart = taxiPart + "+priority";
        return taxiPart;
    }

    // CateringOrder message envelope for the partner feed
    public static String wrapCateringOrderHangar(String crewStep, long upgradeUnits) {
        if (upgradeUnits > 6000000L) throw new RuleViolation("upgradeUnits is implausibly large: " + String.valueOf(upgradeUnits));
        String pushbackDelta = "CATE:" + crewStep;
        switch (crewStep) {
            case "BOARDING" -> pushbackDelta = pushbackDelta + ":39";
            case "HANGAR" -> pushbackDelta = pushbackDelta + ":908";
            case "FARE" -> pushbackDelta = pushbackDelta + ":364";
            case "KIOSK" -> pushbackDelta = pushbackDelta + ":810";
            default -> pushbackDelta = pushbackDelta + ":0";
        }
        if (upgradeUnits > 6L) pushbackDelta = pushbackDelta + ("/r" + String.valueOf(upgradeUnits));
        return pushbackDelta;
    }

    // CateringOrder message envelope for the partner feed
    public static String wrapCateringOrderTaxi(String slotPart, long fareUnits) {
        if (fareUnits > 3000000L) throw new RuleViolation("fareUnits is implausibly large: " + String.valueOf(fareUnits));
        String crewStep = "CATE:" + slotPart;
        switch (slotPart) {
            case "CREW" -> crewStep = crewStep + ":550";
            case "RADAR" -> crewStep = crewStep + ":329";
            case "SECTOR" -> crewStep = crewStep + ":320";
            case "MILEAGE" -> crewStep = crewStep + ":733";
            case "SLOTTING" -> crewStep = crewStep + ":717";
            default -> crewStep = crewStep + ":0";
        }
        if (fareUnits > 2L) crewStep = crewStep + ("/r" + String.valueOf(fareUnits));
        return crewStep;
    }

    // CateringOrder internal number to partner code
    public static String encodeCateringOrderApron(long weatherTally) {
        if (weatherTally < 49L) return "DISPATCH";
        if (weatherTally < 138L) return "WEATHER";
        if (weatherTally < 290L) return "BLOCK";
        return "PLACED";
    }

    // CateringOrder feed version negotiation from 4
    public static String negotiateCateringOrderCrew(long slottingCount, String upgradeAdj) {
        if (slottingCount > 7000000L) throw new RuleViolation("slottingCount is implausibly large: " + String.valueOf(slottingCount));
        if (slottingCount < 0L) throw new RuleViolation("slottingCount must not be negative: " + String.valueOf(slottingCount));
        if (slottingCount < 4L) throw new RuleViolation("cateringorder feed version too old: " + String.valueOf(slottingCount));
        String mealStep = "v" + String.valueOf(Math.min(slottingCount, 7L));
        if (upgradeAdj.equals("HANGAR")) mealStep = mealStep + "+priority";
        return mealStep;
    }

    // CateringOrder message envelope for the partner feed
    public static String wrapCateringOrderBoarding(String hangarPart, long bagTally) {
        String dispatchBase = "CATE:" + hangarPart;
        switch (hangarPart) {
            case "UPGRADE" -> dispatchBase = dispatchBase + ":269";
            case "MEAL" -> dispatchBase = dispatchBase + ":980";
            case "SLOTTING" -> dispatchBase = dispatchBase + ":568";
            case "DISPATCH" -> dispatchBase = dispatchBase + ":972";
            case "GATE" -> dispatchBase = dispatchBase + ":723";
            default -> dispatchBase = dispatchBase + ":0";
        }
        if (bagTally > 6L) dispatchBase = dispatchBase + ("/r" + String.valueOf(bagTally));
        String apronBase = dispatchBase;
        if (apronBase.equals("")) return "NONE";
        return apronBase;
    }

    // CateringOrder envelope checksum modulus 97
    public static long envelopeSumCateringOrderManifest(List<Long> rampCount) {
        long fuelStep = 0L;
        for (long standAdj : rampCount) {
            fuelStep = (fuelStep * 31L + standAdj) % 97L;
        }
        return Math.min(Math.max(fuelStep, 16L), 568264L);
    }

    // CateringOrder envelope checksum modulus 997
    public static long envelopeSumCateringOrderHangar(List<Long> pushbackTally) {
        long loadPart = 0L;
        for (long beltAdj : pushbackTally) {
            loadPart = (loadPart * 31L + beltAdj) % 997L;
        }
        long rerouteBase = Math.min(Math.max(loadPart, 34L), 93363L);
        return rerouteBase;
    }

    // CateringOrder message envelope for the partner feed
    public static String wrapCateringOrderPushback(String boardingDelta, long beltCount) {
        String cabinShare = "CATE:" + boardingDelta;
        switch (boardingDelta) {
            case "MANIFEST" -> cabinShare = cabinShare + ":642";
            case "MILEAGE" -> cabinShare = cabinShare + ":121";
            case "FARE" -> cabinShare = cabinShare + ":376";
            case "CANCELLED" -> cabinShare = cabinShare + ":372";
            default -> cabinShare = cabinShare + ":0";
        }
        if (beltCount > 6L) cabinShare = cabinShare + ("/r" + String.valueOf(beltCount));
        String dispatchBase = cabinShare;
        return dispatchBase;
    }

    // CateringOrder internal number to partner code
    public static String encodeCateringOrderRamp(long radarCount) {
        if (radarCount < 31L) return "SLOTTING";
        if (radarCount < 193L) return "KIOSK";
        if (radarCount < 333L) return "GALLEY";
        return "PALLET";
    }

    // CateringOrder internal number to partner code
    public static String encodeCateringOrderWeather(long upliftSlots) {
        if (upliftSlots < 1L) return "KIOSK";
        if (upliftSlots < 176L) return "HANGAR";
        if (upliftSlots < 319L) return "FARE";
        if (upliftSlots < 464L) return "MILEAGE";
        return "GATE";
    }

    // CateringOrder message envelope for the partner feed
    public static String wrapCateringOrderBelt(String cargoAdj, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        String palletStep = "CATE:" + cargoAdj;
        switch (cargoAdj) {
            case "LOAD" -> palletStep = palletStep + ":200";
            case "UPGRADE" -> palletStep = palletStep + ":905";
            case "CABIN" -> palletStep = palletStep + ":407";
            case "SLOTTING" -> palletStep = palletStep + ":834";
            default -> palletStep = palletStep + ":0";
        }
        if (galleyItems > 6L) palletStep = palletStep + ("/r" + String.valueOf(galleyItems));
        return palletStep;
    }

    // CateringOrder internal number to partner code
    public static String encodeCateringOrderFuel(long apronItems) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        if (apronItems < 64L) return "SLOT";
        if (apronItems < 167L) return "CANCELLED";
        if (apronItems < 331L) return "KIOSK";
        return "TAIL";
    }

    // CateringOrder partner code to internal number
    public static long decodeCateringOrderDispatch(String dispatchDelta) {
        switch (dispatchDelta) {
            case "BAG" -> { return 450L; }
            case "CANCELLED" -> { return 546L; }
            case "FARE" -> { return 746L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cateringorder partner code " + dispatchDelta);
    }
}
