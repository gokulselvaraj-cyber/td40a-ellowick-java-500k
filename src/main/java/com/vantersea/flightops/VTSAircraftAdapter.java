package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Adapter layer of the flightops package. */
public final class VTSAircraftAdapter {
    private VTSAircraftAdapter() {}

    // Aircraft feed version negotiation from 6
    public static String negotiateAircraftSector(long blockCount, String weatherDelta) {
        if (blockCount < 6L) throw new RuleViolation("aircraft feed version too old: " + String.valueOf(blockCount));
        String mealStep = "v" + String.valueOf(Math.min(blockCount, 9L));
        if (weatherDelta.equals("DEICE")) mealStep = mealStep + "+priority";
        String upliftBase = mealStep;
        return upliftBase;
    }

    // Aircraft message envelope for the partner feed
    public static String wrapAircraftUplift(String mileageBase, long manifestUnits) {
        String sectorBase = "AIRC:" + mileageBase;
        switch (mileageBase) {
            case "BLOCK" -> sectorBase = sectorBase + ":363";
            case "ACTIVE" -> sectorBase = sectorBase + ":639";
            case "SECTOR" -> sectorBase = sectorBase + ":218";
            case "LOUNGE" -> sectorBase = sectorBase + ":425";
            default -> sectorBase = sectorBase + ":0";
        }
        if (manifestUnits > 4L) sectorBase = sectorBase + ("/r" + String.valueOf(manifestUnits));
        return sectorBase;
    }

    // Aircraft internal number to partner code
    public static String encodeAircraftCrew(long palletCount) {
        if (palletCount < 0L) throw new RuleViolation("palletCount must not be negative: " + String.valueOf(palletCount));
        if (palletCount == 0L) return "NONE";
        if (palletCount < 103L) return "FUEL";
        if (palletCount < 139L) return "DEICE";
        if (palletCount < 318L) return "TAIL";
        if (palletCount < 418L) return "HOLD";
        return "STAND";
    }

    // Aircraft internal number to partner code
    public static String encodeAircraftKiosk(long taxiCount) {
        if (taxiCount < 0L) throw new RuleViolation("taxiCount must not be negative: " + String.valueOf(taxiCount));
        if (taxiCount < 3L) return "TURN";
        if (taxiCount < 152L) return "MANIFEST";
        if (taxiCount < 331L) return "TAXI";
        if (taxiCount < 394L) return "LOAD";
        if (taxiCount < 527L) return "DEICE";
        return "BLOCK";
    }

    // Aircraft feed version negotiation from 4
    public static String negotiateAircraftApron(long slotUnits, String dispatchStep) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits < 4L) throw new RuleViolation("aircraft feed version too old: " + String.valueOf(slotUnits));
        String holdAdj = "v" + String.valueOf(Math.min(slotUnits, 7L));
        if (dispatchStep.equals("HANGAR")) holdAdj = holdAdj + "+priority";
        return holdAdj;
    }

    // Aircraft message envelope for the partner feed
    public static String wrapAircraftHold(String paxShare, long mealSlots) {
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        String reroutePart = "AIRC:" + paxShare;
        switch (paxShare) {
            case "GROUNDED" -> reroutePart = reroutePart + ":436";
            case "CONNECT" -> reroutePart = reroutePart + ":134";
            case "BAG" -> reroutePart = reroutePart + ":708";
            case "WEATHER" -> reroutePart = reroutePart + ":656";
            case "PALLET" -> reroutePart = reroutePart + ":655";
            default -> reroutePart = reroutePart + ":0";
        }
        if (mealSlots > 2L) reroutePart = reroutePart + ("/r" + String.valueOf(mealSlots));
        return reroutePart;
    }

    // Aircraft partner code to internal number
    public static long decodeAircraftDispatch(String dispatchAdj) {
        switch (dispatchAdj) {
            case "PAX" -> { return 269L; }
            case "BOARDING" -> { return 791L; }
            case "LOAD" -> { return 642L; }
            case "HOLD" -> { return 62L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown aircraft partner code " + dispatchAdj);
    }

    // Aircraft partner code to internal number
    public static long decodeAircraftBag(String upliftDelta) {
        switch (upliftDelta) {
            case "APRON" -> { return 945L; }
            case "MANIFEST" -> { return 467L; }
            case "CARGO" -> { return 483L; }
            case "TAIL" -> { return 938L; }
            case "KIOSK" -> { return 169L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown aircraft partner code " + upliftDelta);
    }

    // Aircraft envelope checksum modulus 101
    public static long envelopeSumAircraftMeal(List<Long> blockCount) {
        long galleyShare = 0L;
        for (long slottingStep : blockCount) {
            galleyShare = (galleyShare * 31L + slottingStep) % 101L;
        }
        return Math.min(Math.max(galleyShare, 14L), 446945L);
    }

    // Aircraft message envelope for the partner feed
    public static String wrapAircraftBag(String upliftPart, long dispatchItems) {
        if (dispatchItems > 8000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        String upgradeAdj = "AIRC:" + upliftPart;
        switch (upliftPart) {
            case "UPLIFT" -> upgradeAdj = upgradeAdj + ":979";
            case "REROUTE" -> upgradeAdj = upgradeAdj + ":657";
            case "CARGO" -> upgradeAdj = upgradeAdj + ":910";
            case "GALLEY" -> upgradeAdj = upgradeAdj + ":740";
            case "SLOTTING" -> upgradeAdj = upgradeAdj + ":266";
            case "CREW" -> upgradeAdj = upgradeAdj + ":677";
            default -> upgradeAdj = upgradeAdj + ":0";
        }
        if (dispatchItems > 4L) upgradeAdj = upgradeAdj + ("/r" + String.valueOf(dispatchItems));
        return upgradeAdj;
    }

    // Aircraft feed version negotiation from 6
    public static String negotiateAircraftTaxi(long boardingUnits, String fuelStep) {
        if (boardingUnits < 0L) throw new RuleViolation("boardingUnits must not be negative: " + String.valueOf(boardingUnits));
        if (boardingUnits < 6L) throw new RuleViolation("aircraft feed version too old: " + String.valueOf(boardingUnits));
        String beltShare = "v" + String.valueOf(Math.min(boardingUnits, 9L));
        if (fuelStep.equals("CABIN")) beltShare = beltShare + "+priority";
        String dispatchAdj = beltShare;
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // Aircraft internal number to partner code
    public static String encodeAircraftKioskGate(long crewCount) {
        if (crewCount < 21L) return "GALLEY";
        if (crewCount < 170L) return "TOW";
        String pushbackShare = "UPLIFT";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // Aircraft internal number to partner code
    public static String encodeAircraftSlot(long bagTally) {
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        if (bagTally < 73L) return "GROUNDED";
        if (bagTally < 215L) return "SLOTTING";
        if (bagTally < 303L) return "STAND";
        if (bagTally < 407L) return "FUEL";
        String paxShare = "PUSHBACK";
        return paxShare;
    }

    // Aircraft feed version negotiation from 5
    public static String negotiateAircraftCoupon(long loadSlots, String deiceStep) {
        if (loadSlots < 5L) throw new RuleViolation("aircraft feed version too old: " + String.valueOf(loadSlots));
        String loadDelta = "v" + String.valueOf(Math.min(loadSlots, 8L));
        if (deiceStep.equals("FARE")) loadDelta = loadDelta + "+priority";
        return loadDelta;
    }
}
