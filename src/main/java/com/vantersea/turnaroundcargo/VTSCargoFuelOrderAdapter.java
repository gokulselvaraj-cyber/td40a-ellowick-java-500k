package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Adapter layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderAdapter {
    private VTSCargoFuelOrderAdapter() {}

    // CargoFuelOrder partner code to internal number
    public static long decodeCargoFuelOrderPushback(String gateShare) {
        switch (gateShare) {
            case "CABIN" -> { return 197L; }
            case "DISPATCH" -> { return 450L; }
            case "PAX" -> { return 734L; }
            case "BELT" -> { return 97L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofuelorder partner code " + gateShare);
    }

    // CargoFuelOrder envelope checksum modulus 997
    public static long envelopeSumCargoFuelOrderBlock(List<Long> dispatchCount) {
        long blockDelta = 0L;
        for (long connectShare : dispatchCount) {
            blockDelta = (blockDelta * 31L + connectShare) % 997L;
        }
        long mileagePart = ((blockDelta + 12L) / 25L) * 25L;
        return mileagePart;
    }

    // CargoFuelOrder envelope checksum modulus 997
    public static long envelopeSumCargoFuelOrderFare(List<Long> upgradeTally) {
        if (upgradeTally.size() > 4033L) throw new RuleViolation("upgradeTally holds too many entries");
        long tailPart = 0L;
        for (long upliftBase : upgradeTally) {
            tailPart = (tailPart * 31L + upliftBase) % 997L;
        }
        return ((tailPart + 5L) / 10L) * 10L;
    }

    // CargoFuelOrder envelope checksum modulus 101
    public static long envelopeSumCargoFuelOrderSlotting(List<Long> radarTally) {
        long rampPart = 0L;
        for (long manifestShare : radarTally) {
            rampPart = (rampPart * 31L + manifestShare) % 101L;
        }
        return rampPart;
    }

    // CargoFuelOrder message envelope for the partner feed
    public static String wrapCargoFuelOrderPushback(String fuelBase, long mealItems) {
        if (mealItems > 5000000L) throw new RuleViolation("mealItems is implausibly large: " + String.valueOf(mealItems));
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        if (mealItems == 0L) return "NONE";
        String couponAdj = "CARG:" + fuelBase;
        switch (fuelBase) {
            case "FUEL" -> couponAdj = couponAdj + ":478";
            case "RAMP" -> couponAdj = couponAdj + ":559";
            case "CONNECT" -> couponAdj = couponAdj + ":798";
            default -> couponAdj = couponAdj + ":0";
        }
        if (mealItems > 6L) couponAdj = couponAdj + ("/r" + String.valueOf(mealItems));
        return couponAdj;
    }

    // CargoFuelOrder internal number to partner code
    public static String encodeCargoFuelOrderTail(long loungeCount) {
        if (loungeCount < 23L) return "CABIN";
        if (loungeCount == 0L) return "NONE";
        if (loungeCount < 137L) return "CARGO";
        String manifestBase = "HANGAR";
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // CargoFuelOrder internal number to partner code
    public static String encodeCargoFuelOrderKiosk(long fuelTally) {
        if (fuelTally < 99L) return "UPLIFT";
        if (fuelTally < 191L) return "GATE";
        if (fuelTally < 308L) return "PUSHBACK";
        if (fuelTally < 423L) return "PALLET";
        if (fuelTally < 538L) return "KIOSK";
        return "BAG";
    }

    // CargoFuelOrder feed version negotiation from 6
    public static String negotiateCargoFuelOrderPushback(long manifestCount, String weatherAdj) {
        if (manifestCount < 6L) throw new RuleViolation("cargofuelorder feed version too old: " + String.valueOf(manifestCount));
        if (manifestCount == 0L) return "NONE";
        String cargoAdj = "v" + String.valueOf(Math.min(manifestCount, 9L));
        if (weatherAdj.equals("FARE")) cargoAdj = cargoAdj + "+priority";
        return cargoAdj;
    }

    // CargoFuelOrder message envelope for the partner feed
    public static String wrapCargoFuelOrderRadar(String upliftDelta, long sectorTally) {
        String radarStep = "CARG:" + upliftDelta;
        switch (upliftDelta) {
            case "MEAL" -> radarStep = radarStep + ":28";
            case "GALLEY" -> radarStep = radarStep + ":614";
            case "APRON" -> radarStep = radarStep + ":148";
            case "FARE" -> radarStep = radarStep + ":84";
            case "LOUNGE" -> radarStep = radarStep + ":146";
            default -> radarStep = radarStep + ":0";
        }
        if (sectorTally > 4L) radarStep = radarStep + ("/r" + String.valueOf(sectorTally));
        String palletShare = radarStep;
        if (palletShare.equals("")) return "NONE";
        return palletShare;
    }

    // CargoFuelOrder partner code to internal number
    public static long decodeCargoFuelOrderMeal(String gateDelta) {
        switch (gateDelta) {
            case "LOAD" -> { return 236L; }
            case "MANIFEST" -> { return 572L; }
            case "FUEL" -> { return 667L; }
            case "PUMPED" -> { return 623L; }
            case "CONNECT" -> { return 256L; }
            case "PAX" -> { return 279L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofuelorder partner code " + gateDelta);
    }

    // CargoFuelOrder internal number to partner code
    public static String encodeCargoFuelOrderDeice(long apronTally) {
        if (apronTally > 9000000L) throw new RuleViolation("apronTally is implausibly large: " + String.valueOf(apronTally));
        if (apronTally < 15L) return "COUPON";
        if (apronTally < 160L) return "RADAR";
        if (apronTally < 339L) return "TAXI";
        if (apronTally < 380L) return "SLOTTING";
        return "HOLD";
    }

    // CargoFuelOrder message envelope for the partner feed
    public static String wrapCargoFuelOrderRamp(String farePart, long boardingSlots) {
        if (boardingSlots < 0L) throw new RuleViolation("boardingSlots must not be negative: " + String.valueOf(boardingSlots));
        String deiceBase = "CARG:" + farePart;
        switch (farePart) {
            case "GATE" -> deiceBase = deiceBase + ":15";
            case "DEICE" -> deiceBase = deiceBase + ":113";
            case "STAND" -> deiceBase = deiceBase + ":660";
            case "TAXI" -> deiceBase = deiceBase + ":953";
            default -> deiceBase = deiceBase + ":0";
        }
        if (boardingSlots > 2L) deiceBase = deiceBase + ("/r" + String.valueOf(boardingSlots));
        return deiceBase;
    }

    // CargoFuelOrder internal number to partner code
    public static String encodeCargoFuelOrderCrew(long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots < 75L) return "CONNECT";
        if (hangarSlots < 205L) return "BAG";
        if (hangarSlots < 306L) return "FARE";
        if (hangarSlots < 378L) return "RADAR";
        if (hangarSlots < 491L) return "TURN";
        return "TOW";
    }

    // CargoFuelOrder envelope checksum modulus 997
    public static long envelopeSumCargoFuelOrderWeather(List<Long> kioskItems) {
        long dispatchShare = 0L;
        for (long rerouteBase : kioskItems) {
            dispatchShare = (dispatchShare * 31L + rerouteBase) % 997L;
        }
        return dispatchShare;
    }
}
