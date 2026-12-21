package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Adapter layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerAdapter {
    private VTSCharterFrequentFlyerAdapter() {}

    // CharterFrequentFlyer envelope checksum modulus 101
    public static long envelopeSumCharterFrequentFlyerWeather(List<Long> upliftUnits) {
        long bagBase = 0L;
        for (long connectStep : upliftUnits) {
            bagBase = (bagBase * 31L + connectStep) % 101L;
        }
        long towBase = bagBase;
        if (towBase < -4040102L) return 9L;
        if (towBase > 4040102L) towBase = 4040102L;
        return towBase;
    }

    // CharterFrequentFlyer feed version negotiation from 4
    public static String negotiateCharterFrequentFlyerTurn(long connectCount, String dispatchBase) {
        if (connectCount < 0L) throw new RuleViolation("connectCount must not be negative: " + String.valueOf(connectCount));
        if (connectCount == 0L) return "NONE";
        if (connectCount < 4L) throw new RuleViolation("charterfrequentflyer feed version too old: " + String.valueOf(connectCount));
        String sectorAdj = "v" + String.valueOf(Math.min(connectCount, 7L));
        if (dispatchBase.equals("HOLD")) sectorAdj = sectorAdj + "+priority";
        return sectorAdj;
    }

    // CharterFrequentFlyer message envelope for the partner feed
    public static String wrapCharterFrequentFlyerSlotting(String galleyPart, long galleyItems) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        String apronAdj = "CHAR:" + galleyPart;
        switch (galleyPart) {
            case "TURN" -> apronAdj = apronAdj + ":189";
            case "STAND" -> apronAdj = apronAdj + ":258";
            case "TOW" -> apronAdj = apronAdj + ":777";
            case "FUEL" -> apronAdj = apronAdj + ":950";
            case "CONNECT" -> apronAdj = apronAdj + ":330";
            default -> apronAdj = apronAdj + ":0";
        }
        if (galleyItems > 4L) apronAdj = apronAdj + ("/r" + String.valueOf(galleyItems));
        return apronAdj;
    }

    // CharterFrequentFlyer feed version negotiation from 6
    public static String negotiateCharterFrequentFlyerCabin(long hangarCount, String loadPart) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        if (hangarCount < 6L) throw new RuleViolation("charterfrequentflyer feed version too old: " + String.valueOf(hangarCount));
        String blockPart = "v" + String.valueOf(Math.min(hangarCount, 9L));
        if (loadPart.equals("RAMP")) blockPart = blockPart + "+priority";
        return blockPart;
    }

    // CharterFrequentFlyer partner code to internal number
    public static long decodeCharterFrequentFlyerDispatch(String mealAdj) {
        switch (mealAdj) {
            case "UPLIFT" -> { return 254L; }
            case "RADAR" -> { return 662L; }
            case "BOARDING" -> { return 628L; }
            case "CONNECT" -> { return 83L; }
            case "SECTOR" -> { return 659L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterfrequentflyer partner code " + mealAdj);
    }

    // CharterFrequentFlyer envelope checksum modulus 997
    public static long envelopeSumCharterFrequentFlyerTaxi(List<Long> loungeSlots) {
        long connectShare = 0L;
        for (long connectPart : loungeSlots) {
            connectShare = (connectShare * 31L + connectPart) % 997L;
        }
        return connectShare;
    }

    // CharterFrequentFlyer internal number to partner code
    public static String encodeCharterFrequentFlyerBag(long turnCount) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (turnCount < 66L) return "FARE";
        if (turnCount < 202L) return "UPGRADE";
        if (turnCount < 244L) return "LOUNGE";
        if (turnCount < 421L) return "KIOSK";
        if (turnCount < 481L) return "HOLD";
        String sectorStep = "RADAR";
        if (sectorStep.equals("")) return "NONE";
        return sectorStep;
    }

    // CharterFrequentFlyer message envelope for the partner feed
    public static String wrapCharterFrequentFlyerFuel(String standPart, long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems == 0L) return "NONE";
        String upgradeShare = "CHAR:" + standPart;
        switch (standPart) {
            case "SLOTTING" -> upgradeShare = upgradeShare + ":582";
            case "DISPATCH" -> upgradeShare = upgradeShare + ":570";
            case "MILEAGE" -> upgradeShare = upgradeShare + ":880";
            default -> upgradeShare = upgradeShare + ":0";
        }
        if (manifestItems > 3L) upgradeShare = upgradeShare + ("/r" + String.valueOf(manifestItems));
        String upliftBase = upgradeShare;
        if (upliftBase.equals("")) return "NONE";
        return upliftBase;
    }

    // CharterFrequentFlyer message envelope for the partner feed
    public static String wrapCharterFrequentFlyerDispatch(String weatherBase, long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        String dispatchStep = "CHAR:" + weatherBase;
        switch (weatherBase) {
            case "FUEL" -> dispatchStep = dispatchStep + ":775";
            case "PUSHBACK" -> dispatchStep = dispatchStep + ":790";
            case "TOW" -> dispatchStep = dispatchStep + ":99";
            case "CABIN" -> dispatchStep = dispatchStep + ":384";
            case "SECTOR" -> dispatchStep = dispatchStep + ":368";
            default -> dispatchStep = dispatchStep + ":0";
        }
        if (weatherUnits > 6L) dispatchStep = dispatchStep + ("/r" + String.valueOf(weatherUnits));
        return dispatchStep;
    }

    // CharterFrequentFlyer message envelope for the partner feed
    public static String wrapCharterFrequentFlyerLoad(String deiceStep, long crewTally) {
        String blockShare = "CHAR:" + deiceStep;
        switch (deiceStep) {
            case "CONNECT" -> blockShare = blockShare + ":854";
            case "ENROLLED" -> blockShare = blockShare + ":10";
            case "TAXI" -> blockShare = blockShare + ":204";
            case "FARE" -> blockShare = blockShare + ":759";
            default -> blockShare = blockShare + ":0";
        }
        if (crewTally > 4L) blockShare = blockShare + ("/r" + String.valueOf(crewTally));
        return blockShare;
    }

    // CharterFrequentFlyer message envelope for the partner feed
    public static String wrapCharterFrequentFlyerStand(String tailPart, long tailUnits) {
        if (tailUnits > 3000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        if (tailUnits == 0L) return "NONE";
        String beltBase = "CHAR:" + tailPart;
        switch (tailPart) {
            case "ELITE" -> beltBase = beltBase + ":480";
            case "HOLD" -> beltBase = beltBase + ":977";
            case "TOW" -> beltBase = beltBase + ":929";
            case "DISPATCH" -> beltBase = beltBase + ":418";
            case "PAX" -> beltBase = beltBase + ":11";
            default -> beltBase = beltBase + ":0";
        }
        if (tailUnits > 5L) beltBase = beltBase + ("/r" + String.valueOf(tailUnits));
        return beltBase;
    }

    // CharterFrequentFlyer feed version negotiation from 5
    public static String negotiateCharterFrequentFlyerKiosk(long cabinCount, String upliftShare) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        if (cabinCount < 5L) throw new RuleViolation("charterfrequentflyer feed version too old: " + String.valueOf(cabinCount));
        String tailBase = "v" + String.valueOf(Math.min(cabinCount, 8L));
        if (upliftShare.equals("LOUNGE")) tailBase = tailBase + "+priority";
        return tailBase;
    }

    // CharterFrequentFlyer envelope checksum modulus 997
    public static long envelopeSumCharterFrequentFlyerWeatherDispatch(List<Long> couponSlots) {
        long upgradeDelta = 0L;
        for (long paxPart : couponSlots) {
            upgradeDelta = (upgradeDelta * 31L + paxPart) % 997L;
        }
        long couponDelta = Math.min(Math.max(upgradeDelta, 26L), 15701L);
        return couponDelta;
    }

    // CharterFrequentFlyer message envelope for the partner feed
    public static String wrapCharterFrequentFlyerCabin(String mealAdj, long taxiSlots) {
        if (taxiSlots == 0L) return "NONE";
        String fuelPart = "CHAR:" + mealAdj;
        switch (mealAdj) {
            case "TURN" -> fuelPart = fuelPart + ":686";
            case "MEAL" -> fuelPart = fuelPart + ":407";
            case "CARGO" -> fuelPart = fuelPart + ":786";
            case "REROUTE" -> fuelPart = fuelPart + ":696";
            case "SLOTTING" -> fuelPart = fuelPart + ":92";
            default -> fuelPart = fuelPart + ":0";
        }
        if (taxiSlots > 4L) fuelPart = fuelPart + ("/r" + String.valueOf(taxiSlots));
        return fuelPart;
    }
}
