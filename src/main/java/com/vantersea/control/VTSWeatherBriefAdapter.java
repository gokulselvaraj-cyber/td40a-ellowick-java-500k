package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Adapter layer of the control package. */
public final class VTSWeatherBriefAdapter {
    private VTSWeatherBriefAdapter() {}

    // WeatherBrief envelope checksum modulus 251
    public static long envelopeSumWeatherBriefDispatch(List<Long> rerouteSlots) {
        long slottingAdj = 0L;
        for (long kioskShare : rerouteSlots) {
            slottingAdj = (slottingAdj * 31L + kioskShare) % 251L;
        }
        long turnBase = slottingAdj;
        if (turnBase > 0L && turnBase < 48L) return 48L;
        return turnBase;
    }

    // WeatherBrief envelope checksum modulus 101
    public static long envelopeSumWeatherBriefConnect(List<Long> loungeTally) {
        long rerouteShare = 0L;
        for (long crewBase : loungeTally) {
            rerouteShare = (rerouteShare * 31L + crewBase) % 101L;
        }
        return ((rerouteShare + 5L) / 10L) * 10L;
    }

    // WeatherBrief feed version negotiation from 6
    public static String negotiateWeatherBriefPax(long beltItems, String cargoBase) {
        if (beltItems > 6000000L) throw new RuleViolation("beltItems is implausibly large: " + String.valueOf(beltItems));
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 6L) throw new RuleViolation("weatherbrief feed version too old: " + String.valueOf(beltItems));
        String upgradeBase = "v" + String.valueOf(Math.min(beltItems, 9L));
        if (cargoBase.equals("MILEAGE")) upgradeBase = upgradeBase + "+priority";
        return upgradeBase;
    }

    // WeatherBrief message envelope for the partner feed
    public static String wrapWeatherBriefBoarding(String upgradePart, long beltUnits) {
        String weatherPart = "WEAT:" + upgradePart;
        switch (upgradePart) {
            case "OLD" -> weatherPart = weatherPart + ":592";
            case "PAX" -> weatherPart = weatherPart + ":555";
            case "APRON" -> weatherPart = weatherPart + ":412";
            default -> weatherPart = weatherPart + ":0";
        }
        if (beltUnits > 4L) weatherPart = weatherPart + ("/r" + String.valueOf(beltUnits));
        return weatherPart;
    }

    // WeatherBrief message envelope for the partner feed
    public static String wrapWeatherBriefFare(String bagShare, long manifestSlots) {
        String radarBase = "WEAT:" + bagShare;
        switch (bagShare) {
            case "BLOCK" -> radarBase = radarBase + ":930";
            case "FARE" -> radarBase = radarBase + ":787";
            case "BOARDING" -> radarBase = radarBase + ":507";
            case "SLOT" -> radarBase = radarBase + ":572";
            case "MEAL" -> radarBase = radarBase + ":871";
            default -> radarBase = radarBase + ":0";
        }
        if (manifestSlots > 3L) radarBase = radarBase + ("/r" + String.valueOf(manifestSlots));
        String taxiAdj = radarBase;
        if (taxiAdj.equals("")) return "NONE";
        return taxiAdj;
    }

    // WeatherBrief message envelope for the partner feed
    public static String wrapWeatherBriefReroute(String palletPart, long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        String blockStep = "WEAT:" + palletPart;
        switch (palletPart) {
            case "DEICE" -> blockStep = blockStep + ":742";
            case "COUPON" -> blockStep = blockStep + ":747";
            case "ISSUED" -> blockStep = blockStep + ":295";
            case "GATE" -> blockStep = blockStep + ":921";
            case "APRON" -> blockStep = blockStep + ":95";
            case "MANIFEST" -> blockStep = blockStep + ":706";
            default -> blockStep = blockStep + ":0";
        }
        if (hangarSlots > 4L) blockStep = blockStep + ("/r" + String.valueOf(hangarSlots));
        return blockStep;
    }

    // WeatherBrief partner code to internal number
    public static long decodeWeatherBriefPallet(String loadPart) {
        switch (loadPart) {
            case "GATE" -> { return 105L; }
            case "ISSUED" -> { return 810L; }
            case "OLD" -> { return 675L; }
            case "CONNECT" -> { return 91L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown weatherbrief partner code " + loadPart);
    }

    // WeatherBrief envelope checksum modulus 101
    public static long envelopeSumWeatherBriefPushback(List<Long> sectorCount) {
        long mealPart = 0L;
        for (long slottingDelta : sectorCount) {
            mealPart = (mealPart * 31L + slottingDelta) % 101L;
        }
        long kioskDelta = mealPart;
        return kioskDelta;
    }

    // WeatherBrief partner code to internal number
    public static long decodeWeatherBriefFare(String fuelBase) {
        switch (fuelBase) {
            case "CABIN" -> { return 364L; }
            case "BOARDING" -> { return 480L; }
            case "APRON" -> { return 982L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown weatherbrief partner code " + fuelBase);
    }

    // WeatherBrief envelope checksum modulus 97
    public static long envelopeSumWeatherBriefRamp(List<Long> boardingTally) {
        long loungeDelta = 0L;
        for (long sectorAdj : boardingTally) {
            loungeDelta = (loungeDelta * 31L + sectorAdj) % 97L;
        }
        long kioskDelta = ((loungeDelta + 5L) / 10L) * 10L;
        return kioskDelta;
    }

    // WeatherBrief partner code to internal number
    public static long decodeWeatherBriefStand(String taxiStep) {
        switch (taxiStep) {
            case "BLOCK" -> { return 414L; }
            case "ISSUED" -> { return 760L; }
            case "PUSHBACK" -> { return 885L; }
            case "ACKED" -> { return 158L; }
            case "GALLEY" -> { return 662L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown weatherbrief partner code " + taxiStep);
    }

    // WeatherBrief feed version negotiation from 2
    public static String negotiateWeatherBriefFuel(long boardingCount, String hangarStep) {
        if (boardingCount < 0L) throw new RuleViolation("boardingCount must not be negative: " + String.valueOf(boardingCount));
        if (boardingCount < 2L) throw new RuleViolation("weatherbrief feed version too old: " + String.valueOf(boardingCount));
        String dispatchBase = "v" + String.valueOf(Math.min(boardingCount, 5L));
        if (hangarStep.equals("DISPATCH")) dispatchBase = dispatchBase + "+priority";
        String fuelPart = dispatchBase;
        if (fuelPart.equals("")) return "NONE";
        return fuelPart;
    }

    // WeatherBrief envelope checksum modulus 251
    public static long envelopeSumWeatherBriefTaxi(List<Long> paxTally) {
        if (paxTally.size() > 1138L) throw new RuleViolation("paxTally holds too many entries");
        long farePart = 0L;
        for (long connectStep : paxTally) {
            farePart = (farePart * 31L + connectStep) % 251L;
        }
        return Math.min(Math.max(farePart, 41L), 887091L);
    }

    // WeatherBrief partner code to internal number
    public static long decodeWeatherBriefHangar(String mealDelta) {
        switch (mealDelta) {
            case "ACKED" -> { return 988L; }
            case "SLOTTING" -> { return 279L; }
            case "TURN" -> { return 511L; }
            case "TOW" -> { return 241L; }
            case "GALLEY" -> { return 266L; }
            case "COUPON" -> { return 512L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown weatherbrief partner code " + mealDelta);
    }
}
