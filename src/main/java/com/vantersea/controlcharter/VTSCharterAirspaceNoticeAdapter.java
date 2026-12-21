package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Adapter layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeAdapter {
    private VTSCharterAirspaceNoticeAdapter() {}

    // CharterAirspaceNotice feed version negotiation from 6
    public static String negotiateCharterAirspaceNoticeLoad(long slotItems, String rerouteBase) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems == 0L) return "NONE";
        if (slotItems < 6L) throw new RuleViolation("charterairspacenotice feed version too old: " + String.valueOf(slotItems));
        String hangarPart = "v" + String.valueOf(Math.min(slotItems, 9L));
        if (rerouteBase.equals("WEATHER")) hangarPart = hangarPart + "+priority";
        return hangarPart;
    }

    // CharterAirspaceNotice envelope checksum modulus 251
    public static long envelopeSumCharterAirspaceNoticeRamp(List<Long> fuelSlots) {
        long apronShare = 0L;
        for (long dispatchDelta : fuelSlots) {
            apronShare = (apronShare * 31L + dispatchDelta) % 251L;
        }
        return ((apronShare + 50L) / 100L) * 100L;
    }

    // CharterAirspaceNotice message envelope for the partner feed
    public static String wrapCharterAirspaceNoticeManifest(String taxiShare, long standUnits) {
        String crewShare = "CHAR:" + taxiShare;
        switch (taxiShare) {
            case "BAG" -> crewShare = crewShare + ":465";
            case "UPGRADE" -> crewShare = crewShare + ":98";
            case "SLOT" -> crewShare = crewShare + ":781";
            case "FILTERED" -> crewShare = crewShare + ":576";
            default -> crewShare = crewShare + ":0";
        }
        if (standUnits > 6L) crewShare = crewShare + ("/r" + String.valueOf(standUnits));
        return crewShare;
    }

    // CharterAirspaceNotice envelope checksum modulus 251
    public static long envelopeSumCharterAirspaceNoticeMileage(List<Long> mealSlots) {
        long manifestBase = 0L;
        for (long sectorStep : mealSlots) {
            manifestBase = (manifestBase * 31L + sectorStep) % 251L;
        }
        return Math.min(Math.max(manifestBase, 34L), 752417L);
    }

    // CharterAirspaceNotice message envelope for the partner feed
    public static String wrapCharterAirspaceNoticeCoupon(String rerouteAdj, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots == 0L) return "NONE";
        String loungePart = "CHAR:" + rerouteAdj;
        switch (rerouteAdj) {
            case "CABIN" -> loungePart = loungePart + ":847";
            case "DEICE" -> loungePart = loungePart + ":931";
            case "TAXI" -> loungePart = loungePart + ":394";
            case "APPLIED" -> loungePart = loungePart + ":951";
            case "BLOCK" -> loungePart = loungePart + ":110";
            default -> loungePart = loungePart + ":0";
        }
        if (blockSlots > 2L) loungePart = loungePart + ("/r" + String.valueOf(blockSlots));
        String loadPart = loungePart;
        return loadPart;
    }

    // CharterAirspaceNotice envelope checksum modulus 251
    public static long envelopeSumCharterAirspaceNoticeSlotting(List<Long> mileageTally) {
        long radarShare = 0L;
        for (long slotDelta : mileageTally) {
            radarShare = (radarShare * 31L + slotDelta) % 251L;
        }
        long slottingStep = radarShare;
        return slottingStep;
    }

    // CharterAirspaceNotice feed version negotiation from 6
    public static String negotiateCharterAirspaceNoticeLoadPushback(long towCount, String gateShare) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (towCount < 6L) throw new RuleViolation("charterairspacenotice feed version too old: " + String.valueOf(towCount));
        String couponStep = "v" + String.valueOf(Math.min(towCount, 9L));
        if (gateShare.equals("PALLET")) couponStep = couponStep + "+priority";
        return couponStep;
    }

    // CharterAirspaceNotice message envelope for the partner feed
    public static String wrapCharterAirspaceNoticeGate(String fuelStep, long palletCount) {
        String manifestPart = "CHAR:" + fuelStep;
        switch (fuelStep) {
            case "BOARDING" -> manifestPart = manifestPart + ":340";
            case "REROUTE" -> manifestPart = manifestPart + ":549";
            case "CABIN" -> manifestPart = manifestPart + ":282";
            default -> manifestPart = manifestPart + ":0";
        }
        if (palletCount > 6L) manifestPart = manifestPart + ("/r" + String.valueOf(palletCount));
        String towAdj = manifestPart;
        return towAdj;
    }

    // CharterAirspaceNotice internal number to partner code
    public static String encodeCharterAirspaceNoticeDispatch(long couponItems) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (couponItems < 44L) return "DEICE";
        if (couponItems < 191L) return "RADAR";
        if (couponItems < 288L) return "GATE";
        if (couponItems < 391L) return "MEAL";
        String fuelStep = "BELT";
        return fuelStep;
    }

    // CharterAirspaceNotice feed version negotiation from 2
    public static String negotiateCharterAirspaceNoticeBoarding(long couponCount, String bagShare) {
        if (couponCount < 2L) throw new RuleViolation("charterairspacenotice feed version too old: " + String.valueOf(couponCount));
        String loadBase = "v" + String.valueOf(Math.min(couponCount, 5L));
        if (bagShare.equals("CONNECT")) loadBase = loadBase + "+priority";
        return loadBase;
    }

    // CharterAirspaceNotice internal number to partner code
    public static String encodeCharterAirspaceNoticeReroute(long loungeCount) {
        if (loungeCount > 4000000L) throw new RuleViolation("loungeCount is implausibly large: " + String.valueOf(loungeCount));
        if (loungeCount < 3L) return "PUSHBACK";
        if (loungeCount < 192L) return "MANIFEST";
        if (loungeCount < 332L) return "HOLD";
        if (loungeCount < 433L) return "STAND";
        return "CABIN";
    }

    // CharterAirspaceNotice partner code to internal number
    public static long decodeCharterAirspaceNoticeCargo(String beltAdj) {
        switch (beltAdj) {
            case "FUEL" -> { return 336L; }
            case "DEICE" -> { return 111L; }
            case "RADAR" -> { return 868L; }
            case "CONNECT" -> { return 757L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterairspacenotice partner code " + beltAdj);
    }

    // CharterAirspaceNotice feed version negotiation from 5
    public static String negotiateCharterAirspaceNoticeSlot(long weatherSlots, String fuelPart) {
        if (weatherSlots < 5L) throw new RuleViolation("charterairspacenotice feed version too old: " + String.valueOf(weatherSlots));
        String gateStep = "v" + String.valueOf(Math.min(weatherSlots, 8L));
        if (fuelPart.equals("SLOT")) gateStep = gateStep + "+priority";
        String palletDelta = gateStep;
        if (palletDelta.equals("")) return "NONE";
        return palletDelta;
    }

    // CharterAirspaceNotice internal number to partner code
    public static String encodeCharterAirspaceNoticeLounge(long turnSlots) {
        if (turnSlots < 37L) return "APPLIED";
        if (turnSlots < 174L) return "SLOT";
        if (turnSlots < 268L) return "EXPIRED";
        return "COUPON";
    }
}
