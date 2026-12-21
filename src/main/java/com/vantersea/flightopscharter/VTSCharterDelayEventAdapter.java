package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Adapter layer of the flightopscharter package. */
public final class VTSCharterDelayEventAdapter {
    private VTSCharterDelayEventAdapter() {}

    // CharterDelayEvent message envelope for the partner feed
    public static String wrapCharterDelayEventFare(String palletPart, long couponSlots) {
        if (couponSlots > 3000000L) throw new RuleViolation("couponSlots is implausibly large: " + String.valueOf(couponSlots));
        String pushbackBase = "CHAR:" + palletPart;
        switch (palletPart) {
            case "LOAD" -> pushbackBase = pushbackBase + ":905";
            case "HANGAR" -> pushbackBase = pushbackBase + ":37";
            case "TOW" -> pushbackBase = pushbackBase + ":307";
            default -> pushbackBase = pushbackBase + ":0";
        }
        if (couponSlots > 6L) pushbackBase = pushbackBase + ("/r" + String.valueOf(couponSlots));
        return pushbackBase;
    }

    // CharterDelayEvent partner code to internal number
    public static long decodeCharterDelayEventBlock(String palletAdj) {
        switch (palletAdj) {
            case "LOAD" -> { return 967L; }
            case "TURN" -> { return 564L; }
            case "BOARDING" -> { return 722L; }
            case "HANGAR" -> { return 189L; }
            case "WEATHER" -> { return 891L; }
            case "BAG" -> { return 231L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdelayevent partner code " + palletAdj);
    }

    // CharterDelayEvent envelope checksum modulus 251
    public static long envelopeSumCharterDelayEventWeather(List<Long> kioskCount) {
        if (kioskCount.size() > 547L) throw new RuleViolation("kioskCount holds too many entries");
        long mileageBase = 0L;
        for (long turnAdj : kioskCount) {
            mileageBase = (mileageBase * 31L + turnAdj) % 251L;
        }
        return ((mileageBase + 2L) / 5L) * 5L;
    }

    // CharterDelayEvent message envelope for the partner feed
    public static String wrapCharterDelayEventHangar(String sectorDelta, long beltUnits) {
        String apronStep = "CHAR:" + sectorDelta;
        switch (sectorDelta) {
            case "GALLEY" -> apronStep = apronStep + ":434";
            case "SLOT" -> apronStep = apronStep + ":333";
            case "STAND" -> apronStep = apronStep + ":794";
            case "CONNECT" -> apronStep = apronStep + ":138";
            case "PALLET" -> apronStep = apronStep + ":573";
            default -> apronStep = apronStep + ":0";
        }
        if (beltUnits > 6L) apronStep = apronStep + ("/r" + String.valueOf(beltUnits));
        return apronStep;
    }

    // CharterDelayEvent partner code to internal number
    public static long decodeCharterDelayEventFare(String upgradeDelta) {
        switch (upgradeDelta) {
            case "SETTLED" -> { return 406L; }
            case "PALLET" -> { return 412L; }
            case "VERIFIED" -> { return 957L; }
            case "DISPATCH" -> { return 721L; }
            case "FARE" -> { return 10L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdelayevent partner code " + upgradeDelta);
    }

    // CharterDelayEvent internal number to partner code
    public static String encodeCharterDelayEventCabin(long turnTally) {
        if (turnTally < 57L) return "UPLIFT";
        if (turnTally < 221L) return "PAX";
        if (turnTally < 249L) return "UPGRADE";
        if (turnTally < 419L) return "MEAL";
        String deiceStep = "TAXI";
        return deiceStep;
    }

    // CharterDelayEvent message envelope for the partner feed
    public static String wrapCharterDelayEventDeice(String weatherShare, long standTally) {
        if (standTally > 5000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        String standDelta = "CHAR:" + weatherShare;
        switch (weatherShare) {
            case "CARGO" -> standDelta = standDelta + ":872";
            case "GATE" -> standDelta = standDelta + ":441";
            case "DISMISSED" -> standDelta = standDelta + ":226";
            default -> standDelta = standDelta + ":0";
        }
        if (standTally > 6L) standDelta = standDelta + ("/r" + String.valueOf(standTally));
        return standDelta;
    }

    // CharterDelayEvent envelope checksum modulus 101
    public static long envelopeSumCharterDelayEventDispatch(List<Long> mealUnits) {
        long bagShare = 0L;
        for (long palletDelta : mealUnits) {
            bagShare = (bagShare * 31L + palletDelta) % 101L;
        }
        return bagShare;
    }

    // CharterDelayEvent envelope checksum modulus 997
    public static long envelopeSumCharterDelayEventMileage(List<Long> fuelItems) {
        long sectorDelta = 0L;
        for (long rampAdj : fuelItems) {
            sectorDelta = (sectorDelta * 31L + rampAdj) % 997L;
        }
        long galleyShare = sectorDelta;
        if (galleyShare > 0L && galleyShare < 8L) return 8L;
        return galleyShare;
    }

    // CharterDelayEvent internal number to partner code
    public static String encodeCharterDelayEventSector(long pushbackTally) {
        if (pushbackTally > 9000000L) throw new RuleViolation("pushbackTally is implausibly large: " + String.valueOf(pushbackTally));
        if (pushbackTally < 28L) return "TAIL";
        if (pushbackTally < 189L) return "PAX";
        return "DEICE";
    }

    // CharterDelayEvent feed version negotiation from 3
    public static String negotiateCharterDelayEventMileage(long rerouteItems, String bagPart) {
        if (rerouteItems > 9000000L) throw new RuleViolation("rerouteItems is implausibly large: " + String.valueOf(rerouteItems));
        if (rerouteItems < 3L) throw new RuleViolation("charterdelayevent feed version too old: " + String.valueOf(rerouteItems));
        String fuelDelta = "v" + String.valueOf(Math.min(rerouteItems, 6L));
        if (bagPart.equals("LOAD")) fuelDelta = fuelDelta + "+priority";
        return fuelDelta;
    }

    // CharterDelayEvent partner code to internal number
    public static long decodeCharterDelayEventApron(String slotDelta) {
        switch (slotDelta) {
            case "MANIFEST" -> { return 190L; }
            case "TAXI" -> { return 492L; }
            case "BOARDING" -> { return 820L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdelayevent partner code " + slotDelta);
    }

    // CharterDelayEvent feed version negotiation from 3
    public static String negotiateCharterDelayEventDeice(long mileageSlots, String mileageStep) {
        if (mileageSlots > 2000000L) throw new RuleViolation("mileageSlots is implausibly large: " + String.valueOf(mileageSlots));
        if (mileageSlots < 3L) throw new RuleViolation("charterdelayevent feed version too old: " + String.valueOf(mileageSlots));
        String farePart = "v" + String.valueOf(Math.min(mileageSlots, 6L));
        if (mileageStep.equals("UPGRADE")) farePart = farePart + "+priority";
        return farePart;
    }

    // CharterDelayEvent message envelope for the partner feed
    public static String wrapCharterDelayEventMileage(String connectBase, long upgradeUnits) {
        String fuelDelta = "CHAR:" + connectBase;
        switch (connectBase) {
            case "BLOCK" -> fuelDelta = fuelDelta + ":976";
            case "GALLEY" -> fuelDelta = fuelDelta + ":341";
            case "TAIL" -> fuelDelta = fuelDelta + ":890";
            case "FUEL" -> fuelDelta = fuelDelta + ":197";
            default -> fuelDelta = fuelDelta + ":0";
        }
        if (upgradeUnits > 4L) fuelDelta = fuelDelta + ("/r" + String.valueOf(upgradeUnits));
        return fuelDelta;
    }
}
