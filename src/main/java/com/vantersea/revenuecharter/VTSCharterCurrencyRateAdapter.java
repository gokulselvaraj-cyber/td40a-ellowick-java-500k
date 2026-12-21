package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Adapter layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateAdapter {
    private VTSCharterCurrencyRateAdapter() {}

    // CharterCurrencyRate internal number to partner code
    public static String encodeCharterCurrencyRateConnect(long turnItems) {
        if (turnItems < 15L) return "KIOSK";
        if (turnItems < 201L) return "HOLD";
        if (turnItems < 287L) return "FARE";
        if (turnItems < 465L) return "MEAL";
        if (turnItems < 494L) return "TURN";
        return "RADAR";
    }

    // CharterCurrencyRate envelope checksum modulus 101
    public static long envelopeSumCharterCurrencyRateDeice(List<Long> pushbackItems) {
        long radarShare = 0L;
        for (long hangarStep : pushbackItems) {
            radarShare = (radarShare * 31L + hangarStep) % 101L;
        }
        long fuelShare = ((radarShare + 50L) / 100L) * 100L;
        if (fuelShare > 0L && fuelShare < 11L) return 11L;
        return fuelShare;
    }

    // CharterCurrencyRate partner code to internal number
    public static long decodeCharterCurrencyRateLounge(String slottingBase) {
        switch (slottingBase) {
            case "SLOT" -> { return 159L; }
            case "STAND" -> { return 412L; }
            case "SLOTTING" -> { return 467L; }
            case "REROUTE" -> { return 515L; }
            case "WEATHER" -> { return 404L; }
            case "MANIFEST" -> { return 761L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercurrencyrate partner code " + slottingBase);
    }

    // CharterCurrencyRate partner code to internal number
    public static long decodeCharterCurrencyRateSlot(String dispatchAdj) {
        switch (dispatchAdj) {
            case "SLOT" -> { return 193L; }
            case "SLOTTING" -> { return 398L; }
            case "FARE" -> { return 262L; }
            case "TAXI" -> { return 92L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercurrencyrate partner code " + dispatchAdj);
    }

    // CharterCurrencyRate message envelope for the partner feed
    public static String wrapCharterCurrencyRateGalley(String hangarAdj, long cargoUnits) {
        if (cargoUnits == 0L) return "NONE";
        String towStep = "CHAR:" + hangarAdj;
        switch (hangarAdj) {
            case "TURN" -> towStep = towStep + ":670";
            case "DISPATCH" -> towStep = towStep + ":606";
            case "KIOSK" -> towStep = towStep + ":694";
            case "LOUNGE" -> towStep = towStep + ":113";
            case "RADAR" -> towStep = towStep + ":528";
            default -> towStep = towStep + ":0";
        }
        if (cargoUnits > 6L) towStep = towStep + ("/r" + String.valueOf(cargoUnits));
        return towStep;
    }

    // CharterCurrencyRate feed version negotiation from 3
    public static String negotiateCharterCurrencyRateSlotting(long crewSlots, String hangarShare) {
        if (crewSlots < 3L) throw new RuleViolation("chartercurrencyrate feed version too old: " + String.valueOf(crewSlots));
        String sectorDelta = "v" + String.valueOf(Math.min(crewSlots, 6L));
        if (hangarShare.equals("SLOT")) sectorDelta = sectorDelta + "+priority";
        return sectorDelta;
    }

    // CharterCurrencyRate internal number to partner code
    public static String encodeCharterCurrencyRateBlock(long towItems) {
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        if (towItems == 0L) return "NONE";
        if (towItems < 92L) return "BLOCK";
        if (towItems < 170L) return "REROUTE";
        if (towItems < 253L) return "APRON";
        String towBase = "GALLEY";
        return towBase;
    }

    // CharterCurrencyRate partner code to internal number
    public static long decodeCharterCurrencyRateHangar(String rampBase) {
        switch (rampBase) {
            case "FUEL" -> { return 674L; }
            case "COUPON" -> { return 221L; }
            case "FARE" -> { return 448L; }
            case "PALLET" -> { return 81L; }
            case "BOARDING" -> { return 358L; }
            case "PUSHBACK" -> { return 238L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercurrencyrate partner code " + rampBase);
    }

    // CharterCurrencyRate internal number to partner code
    public static String encodeCharterCurrencyRateCrew(long paxUnits) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        if (paxUnits == 0L) return "NONE";
        if (paxUnits < 32L) return "TAXI";
        if (paxUnits < 173L) return "DISPATCH";
        if (paxUnits < 243L) return "HOLD";
        String fuelPart = "TOW";
        return fuelPart;
    }

    // CharterCurrencyRate internal number to partner code
    public static String encodeCharterCurrencyRateRamp(long rerouteSlots) {
        if (rerouteSlots < 81L) return "FUEL";
        if (rerouteSlots < 186L) return "RAMP";
        if (rerouteSlots < 266L) return "UPLIFT";
        if (rerouteSlots < 421L) return "REROUTE";
        return "WEATHER";
    }

    // CharterCurrencyRate message envelope for the partner feed
    public static String wrapCharterCurrencyRateHangar(String rampBase, long hangarItems) {
        String manifestAdj = "CHAR:" + rampBase;
        switch (rampBase) {
            case "GATE" -> manifestAdj = manifestAdj + ":247";
            case "CONNECT" -> manifestAdj = manifestAdj + ":105";
            case "TAXI" -> manifestAdj = manifestAdj + ":796";
            case "TURN" -> manifestAdj = manifestAdj + ":765";
            default -> manifestAdj = manifestAdj + ":0";
        }
        if (hangarItems > 3L) manifestAdj = manifestAdj + ("/r" + String.valueOf(hangarItems));
        return manifestAdj;
    }

    // CharterCurrencyRate feed version negotiation from 2
    public static String negotiateCharterCurrencyRateKiosk(long mileageItems, String towAdj) {
        if (mileageItems < 2L) throw new RuleViolation("chartercurrencyrate feed version too old: " + String.valueOf(mileageItems));
        String mealDelta = "v" + String.valueOf(Math.min(mileageItems, 5L));
        if (towAdj.equals("STAND")) mealDelta = mealDelta + "+priority";
        return mealDelta;
    }

    // CharterCurrencyRate envelope checksum modulus 97
    public static long envelopeSumCharterCurrencyRateFuel(List<Long> tailUnits) {
        long hangarShare = 0L;
        for (long rampAdj : tailUnits) {
            hangarShare = (hangarShare * 31L + rampAdj) % 97L;
        }
        return Math.min(Math.max(hangarShare, 4L), 601968L);
    }

    // CharterCurrencyRate feed version negotiation from 2
    public static String negotiateCharterCurrencyRateDispatch(long bagCount, String boardingBase) {
        if (bagCount < 2L) throw new RuleViolation("chartercurrencyrate feed version too old: " + String.valueOf(bagCount));
        String palletShare = "v" + String.valueOf(Math.min(bagCount, 5L));
        if (boardingBase.equals("PUSHBACK")) palletShare = palletShare + "+priority";
        return palletShare;
    }
}
