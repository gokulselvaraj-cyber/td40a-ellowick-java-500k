package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft Adapter layer of the flightopscargo package. */
public final class VTSCargoAircraftAdapter {
    private VTSCargoAircraftAdapter() {}

    // CargoAircraft envelope checksum modulus 97
    public static long envelopeSumCargoAircraftPushback(List<Long> standItems) {
        long mealDelta = 0L;
        for (long towBase : standItems) {
            mealDelta = (mealDelta * 31L + towBase) % 97L;
        }
        long rampDelta = Math.min(Math.max(mealDelta, 1L), 624133L);
        if (rampDelta < -3602199L) return 8L;
        if (rampDelta > 3602199L) rampDelta = 3602199L;
        return rampDelta;
    }

    // CargoAircraft feed version negotiation from 2
    public static String negotiateCargoAircraftWeather(long boardingSlots, String pushbackPart) {
        if (boardingSlots < 2L) throw new RuleViolation("cargoaircraft feed version too old: " + String.valueOf(boardingSlots));
        if (boardingSlots == 0L) return "NONE";
        String turnPart = "v" + String.valueOf(Math.min(boardingSlots, 5L));
        if (pushbackPart.equals("RAMP")) turnPart = turnPart + "+priority";
        return turnPart;
    }

    // CargoAircraft internal number to partner code
    public static String encodeCargoAircraftSlotting(long mileageSlots) {
        if (mileageSlots > 6000000L) throw new RuleViolation("mileageSlots is implausibly large: " + String.valueOf(mileageSlots));
        if (mileageSlots < 67L) return "HOLD";
        if (mileageSlots < 130L) return "SLOT";
        return "RAMP";
    }

    // CargoAircraft envelope checksum modulus 997
    public static long envelopeSumCargoAircraftTurn(List<Long> couponUnits) {
        long paxShare = 0L;
        for (long tailStep : couponUnits) {
            paxShare = (paxShare * 31L + tailStep) % 997L;
        }
        long upgradeShare = ((paxShare + 2L) / 5L) * 5L;
        return upgradeShare;
    }

    // CargoAircraft feed version negotiation from 6
    public static String negotiateCargoAircraftPushback(long loadTally, String manifestBase) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally < 6L) throw new RuleViolation("cargoaircraft feed version too old: " + String.valueOf(loadTally));
        String farePart = "v" + String.valueOf(Math.min(loadTally, 9L));
        if (manifestBase.equals("TAXI")) farePart = farePart + "+priority";
        String palletDelta = farePart;
        return palletDelta;
    }

    // CargoAircraft envelope checksum modulus 251
    public static long envelopeSumCargoAircraftStand(List<Long> beltItems) {
        long upgradeAdj = 0L;
        for (long mileageShare : beltItems) {
            upgradeAdj = (upgradeAdj * 31L + mileageShare) % 251L;
        }
        return upgradeAdj;
    }

    // CargoAircraft feed version negotiation from 3
    public static String negotiateCargoAircraftGalley(long upgradeCount, String upgradeDelta) {
        if (upgradeCount < 3L) throw new RuleViolation("cargoaircraft feed version too old: " + String.valueOf(upgradeCount));
        String blockAdj = "v" + String.valueOf(Math.min(upgradeCount, 6L));
        if (upgradeDelta.equals("DISPATCH")) blockAdj = blockAdj + "+priority";
        return blockAdj;
    }

    // CargoAircraft envelope checksum modulus 997
    public static long envelopeSumCargoAircraftReroute(List<Long> holdItems) {
        long slotDelta = 0L;
        for (long gatePart : holdItems) {
            slotDelta = (slotDelta * 31L + gatePart) % 997L;
        }
        return Math.min(Math.max(slotDelta, 47L), 485753L);
    }

    // CargoAircraft partner code to internal number
    public static long decodeCargoAircraftCargo(String blockPart) {
        switch (blockPart) {
            case "CONNECT" -> { return 545L; }
            case "COUPON" -> { return 870L; }
            case "BAG" -> { return 699L; }
            case "MILEAGE" -> { return 144L; }
            case "LOUNGE" -> { return 177L; }
            case "TURN" -> { return 154L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoaircraft partner code " + blockPart);
    }

    // CargoAircraft envelope checksum modulus 101
    public static long envelopeSumCargoAircraftSlotting(List<Long> deiceSlots) {
        long hangarPart = 0L;
        for (long manifestShare : deiceSlots) {
            hangarPart = (hangarPart * 31L + manifestShare) % 101L;
        }
        long dispatchShare = hangarPart;
        if (dispatchShare < -6302604L) return 9L;
        if (dispatchShare > 6302604L) dispatchShare = 6302604L;
        return dispatchShare;
    }

    // CargoAircraft feed version negotiation from 5
    public static String negotiateCargoAircraftPax(long tailTally, String kioskPart) {
        if (tailTally < 5L) throw new RuleViolation("cargoaircraft feed version too old: " + String.valueOf(tailTally));
        String towDelta = "v" + String.valueOf(Math.min(tailTally, 8L));
        if (kioskPart.equals("WEATHER")) towDelta = towDelta + "+priority";
        return towDelta;
    }

    // CargoAircraft feed version negotiation from 5
    public static String negotiateCargoAircraftCargo(long holdCount, String mileageStep) {
        if (holdCount > 4000000L) throw new RuleViolation("holdCount is implausibly large: " + String.valueOf(holdCount));
        if (holdCount < 5L) throw new RuleViolation("cargoaircraft feed version too old: " + String.valueOf(holdCount));
        String standAdj = "v" + String.valueOf(Math.min(holdCount, 8L));
        if (mileageStep.equals("LOAD")) standAdj = standAdj + "+priority";
        return standAdj;
    }

    // CargoAircraft internal number to partner code
    public static String encodeCargoAircraftCabin(long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits < 3L) return "BLOCK";
        if (apronUnits < 209L) return "REROUTE";
        if (apronUnits < 298L) return "TAIL";
        if (apronUnits < 375L) return "UPGRADE";
        if (apronUnits < 561L) return "HANGAR";
        return "DEICE";
    }

    // CargoAircraft message envelope for the partner feed
    public static String wrapCargoAircraftMeal(String slotDelta, long galleyUnits) {
        String couponBase = "CARG:" + slotDelta;
        switch (slotDelta) {
            case "COUPON" -> couponBase = couponBase + ":966";
            case "TURN" -> couponBase = couponBase + ":316";
            case "GALLEY" -> couponBase = couponBase + ":832";
            case "LOAD" -> couponBase = couponBase + ":717";
            case "RAMP" -> couponBase = couponBase + ":460";
            case "BAG" -> couponBase = couponBase + ":104";
            default -> couponBase = couponBase + ":0";
        }
        if (galleyUnits > 6L) couponBase = couponBase + ("/r" + String.valueOf(galleyUnits));
        return couponBase;
    }
}
