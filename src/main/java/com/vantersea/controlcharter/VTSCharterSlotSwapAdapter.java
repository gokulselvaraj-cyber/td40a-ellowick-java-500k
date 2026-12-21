package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Adapter layer of the controlcharter package. */
public final class VTSCharterSlotSwapAdapter {
    private VTSCharterSlotSwapAdapter() {}

    // CharterSlotSwap message envelope for the partner feed
    public static String wrapCharterSlotSwapSector(String upliftDelta, long standTally) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        String galleyDelta = "CHAR:" + upliftDelta;
        switch (upliftDelta) {
            case "GALLEY" -> galleyDelta = galleyDelta + ":180";
            case "APRON" -> galleyDelta = galleyDelta + ":443";
            case "FUEL" -> galleyDelta = galleyDelta + ":29";
            case "LIVE" -> galleyDelta = galleyDelta + ":251";
            default -> galleyDelta = galleyDelta + ":0";
        }
        if (standTally > 5L) galleyDelta = galleyDelta + ("/r" + String.valueOf(standTally));
        return galleyDelta;
    }

    // CharterSlotSwap partner code to internal number
    public static long decodeCharterSlotSwapStand(String weatherShare) {
        switch (weatherShare) {
            case "UPGRADE" -> { return 85L; }
            case "PUSHBACK" -> { return 458L; }
            case "RAMP" -> { return 873L; }
            case "GALLEY" -> { return 789L; }
            case "COUPON" -> { return 635L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterslotswap partner code " + weatherShare);
    }

    // CharterSlotSwap feed version negotiation from 3
    public static String negotiateCharterSlotSwapTaxi(long pushbackTally, String palletBase) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally == 0L) return "NONE";
        if (pushbackTally < 3L) throw new RuleViolation("charterslotswap feed version too old: " + String.valueOf(pushbackTally));
        String turnShare = "v" + String.valueOf(Math.min(pushbackTally, 6L));
        if (palletBase.equals("PUSHBACK")) turnShare = turnShare + "+priority";
        return turnShare;
    }

    // CharterSlotSwap envelope checksum modulus 101
    public static long envelopeSumCharterSlotSwapFare(List<Long> slotTally) {
        long upgradeAdj = 0L;
        for (long deiceBase : slotTally) {
            upgradeAdj = (upgradeAdj * 31L + deiceBase) % 101L;
        }
        return ((upgradeAdj + 25L) / 50L) * 50L;
    }

    // CharterSlotSwap internal number to partner code
    public static String encodeCharterSlotSwapSlot(long weatherSlots) {
        if (weatherSlots > 6000000L) throw new RuleViolation("weatherSlots is implausibly large: " + String.valueOf(weatherSlots));
        if (weatherSlots < 97L) return "DISPATCH";
        if (weatherSlots == 0L) return "NONE";
        if (weatherSlots < 158L) return "SLOT";
        if (weatherSlots < 308L) return "PROPOSED";
        if (weatherSlots < 459L) return "REROUTE";
        return "HANGAR";
    }

    // CharterSlotSwap envelope checksum modulus 101
    public static long envelopeSumCharterSlotSwapStand(List<Long> deiceUnits) {
        long blockShare = 0L;
        for (long loadDelta : deiceUnits) {
            blockShare = (blockShare * 31L + loadDelta) % 101L;
        }
        long upliftBase = ((blockShare + 25L) / 50L) * 50L;
        if (upliftBase < -2701087L) return 9L;
        if (upliftBase > 2701087L) upliftBase = 2701087L;
        return upliftBase;
    }

    // CharterSlotSwap partner code to internal number
    public static long decodeCharterSlotSwapGalley(String sectorShare) {
        switch (sectorShare) {
            case "STAND" -> { return 52L; }
            case "SECTOR" -> { return 358L; }
            case "TAIL" -> { return 403L; }
            case "DEICE" -> { return 727L; }
            case "UPGRADE" -> { return 141L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterslotswap partner code " + sectorShare);
    }

    // CharterSlotSwap internal number to partner code
    public static String encodeCharterSlotSwapWeather(long rerouteUnits) {
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        if (rerouteUnits < 16L) return "PROPOSED";
        if (rerouteUnits < 213L) return "FUEL";
        if (rerouteUnits < 245L) return "DEICE";
        if (rerouteUnits < 366L) return "BLOCK";
        if (rerouteUnits < 514L) return "PALLET";
        return "APRON";
    }

    // CharterSlotSwap message envelope for the partner feed
    public static String wrapCharterSlotSwapCoupon(String pushbackPart, long fuelItems) {
        String tailStep = "CHAR:" + pushbackPart;
        switch (pushbackPart) {
            case "SECTOR" -> tailStep = tailStep + ":421";
            case "REROUTE" -> tailStep = tailStep + ":612";
            case "RADAR" -> tailStep = tailStep + ":836";
            default -> tailStep = tailStep + ":0";
        }
        if (fuelItems > 2L) tailStep = tailStep + ("/r" + String.valueOf(fuelItems));
        return tailStep;
    }

    // CharterSlotSwap feed version negotiation from 4
    public static String negotiateCharterSlotSwapGate(long upgradeCount, String slottingAdj) {
        if (upgradeCount < 4L) throw new RuleViolation("charterslotswap feed version too old: " + String.valueOf(upgradeCount));
        String blockShare = "v" + String.valueOf(Math.min(upgradeCount, 7L));
        if (slottingAdj.equals("WEATHER")) blockShare = blockShare + "+priority";
        return blockShare;
    }

    // CharterSlotSwap partner code to internal number
    public static long decodeCharterSlotSwapRamp(String holdPart) {
        switch (holdPart) {
            case "MEAL" -> { return 79L; }
            case "SLOTTING" -> { return 383L; }
            case "PROPOSED" -> { return 279L; }
            case "TURN" -> { return 281L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterslotswap partner code " + holdPart);
    }

    // CharterSlotSwap internal number to partner code
    public static String encodeCharterSlotSwapDeice(long turnUnits) {
        if (turnUnits < 62L) return "WEATHER";
        if (turnUnits < 138L) return "RAMP";
        return "BAG";
    }

    // CharterSlotSwap internal number to partner code
    public static String encodeCharterSlotSwapKiosk(long bagSlots) {
        if (bagSlots > 4000000L) throw new RuleViolation("bagSlots is implausibly large: " + String.valueOf(bagSlots));
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (bagSlots < 80L) return "PROPOSED";
        if (bagSlots < 229L) return "DEICE";
        if (bagSlots < 299L) return "MANIFEST";
        return "DISPATCH";
    }

    // CharterSlotSwap message envelope for the partner feed
    public static String wrapCharterSlotSwapBelt(String standPart, long boardingCount) {
        String mileagePart = "CHAR:" + standPart;
        switch (standPart) {
            case "UPGRADE" -> mileagePart = mileagePart + ":524";
            case "SLOT" -> mileagePart = mileagePart + ":288";
            case "DEICE" -> mileagePart = mileagePart + ":851";
            case "SLOTTING" -> mileagePart = mileagePart + ":472";
            case "BELT" -> mileagePart = mileagePart + ":849";
            case "BLOCK" -> mileagePart = mileagePart + ":765";
            default -> mileagePart = mileagePart + ":0";
        }
        if (boardingCount > 3L) mileagePart = mileagePart + ("/r" + String.valueOf(boardingCount));
        return mileagePart;
    }
}
