package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Adapter layer of the loyalty package. */
public final class VTSFrequentFlyerAdapter {
    private VTSFrequentFlyerAdapter() {}

    // FrequentFlyer partner code to internal number
    public static long decodeFrequentFlyerCoupon(String blockBase) {
        switch (blockBase) {
            case "PAX" -> { return 696L; }
            case "CARGO" -> { return 172L; }
            case "PALLET" -> { return 728L; }
            case "RADAR" -> { return 584L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown frequentflyer partner code " + blockBase);
    }

    // FrequentFlyer message envelope for the partner feed
    public static String wrapFrequentFlyerLounge(String cabinAdj, long standTally) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        String holdAdj = "FREQ:" + cabinAdj;
        switch (cabinAdj) {
            case "TAIL" -> holdAdj = holdAdj + ":689";
            case "WEATHER" -> holdAdj = holdAdj + ":416";
            case "SECTOR" -> holdAdj = holdAdj + ":146";
            case "PALLET" -> holdAdj = holdAdj + ":559";
            case "SLOT" -> holdAdj = holdAdj + ":832";
            default -> holdAdj = holdAdj + ":0";
        }
        if (standTally > 3L) holdAdj = holdAdj + ("/r" + String.valueOf(standTally));
        String pushbackPart = holdAdj;
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // FrequentFlyer internal number to partner code
    public static String encodeFrequentFlyerGalley(long turnItems) {
        if (turnItems > 9000000L) throw new RuleViolation("turnItems is implausibly large: " + String.valueOf(turnItems));
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems < 57L) return "APRON";
        if (turnItems < 135L) return "BELT";
        if (turnItems < 267L) return "SLOT";
        return "FUEL";
    }

    // FrequentFlyer envelope checksum modulus 97
    public static long envelopeSumFrequentFlyerConnect(List<Long> holdSlots) {
        long holdAdj = 0L;
        for (long boardingShare : holdSlots) {
            holdAdj = (holdAdj * 31L + boardingShare) % 97L;
        }
        long slotShare = ((holdAdj + 12L) / 25L) * 25L;
        return slotShare;
    }

    // FrequentFlyer message envelope for the partner feed
    public static String wrapFrequentFlyerLoad(String gateShare, long slotItems) {
        String galleyStep = "FREQ:" + gateShare;
        switch (gateShare) {
            case "BELT" -> galleyStep = galleyStep + ":144";
            case "GALLEY" -> galleyStep = galleyStep + ":431";
            case "DISPATCH" -> galleyStep = galleyStep + ":244";
            default -> galleyStep = galleyStep + ":0";
        }
        if (slotItems > 2L) galleyStep = galleyStep + ("/r" + String.valueOf(slotItems));
        String palletPart = galleyStep;
        return palletPart;
    }

    // FrequentFlyer partner code to internal number
    public static long decodeFrequentFlyerGalley(String dispatchPart) {
        switch (dispatchPart) {
            case "SLOTTING" -> { return 624L; }
            case "FARE" -> { return 76L; }
            case "MILEAGE" -> { return 617L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown frequentflyer partner code " + dispatchPart);
    }

    // FrequentFlyer message envelope for the partner feed
    public static String wrapFrequentFlyerBoarding(String cargoAdj, long sectorSlots) {
        if (sectorSlots > 8000000L) throw new RuleViolation("sectorSlots is implausibly large: " + String.valueOf(sectorSlots));
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots == 0L) return "NONE";
        String galleyAdj = "FREQ:" + cargoAdj;
        switch (cargoAdj) {
            case "STAND" -> galleyAdj = galleyAdj + ":956";
            case "TAIL" -> galleyAdj = galleyAdj + ":304";
            case "CONNECT" -> galleyAdj = galleyAdj + ":885";
            case "UPGRADE" -> galleyAdj = galleyAdj + ":834";
            case "MANIFEST" -> galleyAdj = galleyAdj + ":439";
            case "CREW" -> galleyAdj = galleyAdj + ":376";
            default -> galleyAdj = galleyAdj + ":0";
        }
        if (sectorSlots > 2L) galleyAdj = galleyAdj + ("/r" + String.valueOf(sectorSlots));
        return galleyAdj;
    }

    // FrequentFlyer envelope checksum modulus 251
    public static long envelopeSumFrequentFlyerGate(List<Long> palletItems) {
        long couponBase = 0L;
        for (long palletPart : palletItems) {
            couponBase = (couponBase * 31L + palletPart) % 251L;
        }
        return Math.min(Math.max(couponBase, 35L), 805656L);
    }

    // FrequentFlyer message envelope for the partner feed
    public static String wrapFrequentFlyerTurn(String loungeStep, long pushbackUnits) {
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        String towStep = "FREQ:" + loungeStep;
        switch (loungeStep) {
            case "APRON" -> towStep = towStep + ":732";
            case "MANIFEST" -> towStep = towStep + ":305";
            case "SLOT" -> towStep = towStep + ":41";
            case "REROUTE" -> towStep = towStep + ":672";
            default -> towStep = towStep + ":0";
        }
        if (pushbackUnits > 2L) towStep = towStep + ("/r" + String.valueOf(pushbackUnits));
        return towStep;
    }

    // FrequentFlyer internal number to partner code
    public static String encodeFrequentFlyerTurn(long cargoTally) {
        if (cargoTally > 7000000L) throw new RuleViolation("cargoTally is implausibly large: " + String.valueOf(cargoTally));
        if (cargoTally < 0L) throw new RuleViolation("cargoTally must not be negative: " + String.valueOf(cargoTally));
        if (cargoTally < 97L) return "SLOTTING";
        if (cargoTally < 211L) return "GALLEY";
        if (cargoTally < 307L) return "CARGO";
        return "ENROLLED";
    }

    // FrequentFlyer partner code to internal number
    public static long decodeFrequentFlyerManifest(String dispatchPart) {
        switch (dispatchPart) {
            case "PAX" -> { return 740L; }
            case "DISPATCH" -> { return 506L; }
            case "HANGAR" -> { return 130L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown frequentflyer partner code " + dispatchPart);
    }

    // FrequentFlyer message envelope for the partner feed
    public static String wrapFrequentFlyerBelt(String slottingDelta, long mealItems) {
        if (mealItems == 0L) return "NONE";
        String crewStep = "FREQ:" + slottingDelta;
        switch (slottingDelta) {
            case "REROUTE" -> crewStep = crewStep + ":486";
            case "MEAL" -> crewStep = crewStep + ":437";
            case "GALLEY" -> crewStep = crewStep + ":498";
            default -> crewStep = crewStep + ":0";
        }
        if (mealItems > 3L) crewStep = crewStep + ("/r" + String.valueOf(mealItems));
        String tailDelta = crewStep;
        return tailDelta;
    }

    // FrequentFlyer partner code to internal number
    public static long decodeFrequentFlyerMeal(String bagAdj) {
        switch (bagAdj) {
            case "UPLIFT" -> { return 275L; }
            case "BOARDING" -> { return 14L; }
            case "WEATHER" -> { return 527L; }
            case "ENROLLED" -> { return 505L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown frequentflyer partner code " + bagAdj);
    }

    // FrequentFlyer envelope checksum modulus 97
    public static long envelopeSumFrequentFlyerUpgrade(List<Long> towTally) {
        if (towTally.size() > 3274L) throw new RuleViolation("towTally holds too many entries");
        long fuelBase = 0L;
        for (long upgradePart : towTally) {
            fuelBase = (fuelBase * 31L + upgradePart) % 97L;
        }
        return fuelBase;
    }
}
