package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Adapter layer of the controlcharter package. */
public final class VTSCharterWeatherBriefAdapter {
    private VTSCharterWeatherBriefAdapter() {}

    // CharterWeatherBrief message envelope for the partner feed
    public static String wrapCharterWeatherBriefCrew(String blockBase, long couponUnits) {
        String towAdj = "CHAR:" + blockBase;
        switch (blockBase) {
            case "PALLET" -> towAdj = towAdj + ":560";
            case "DISPATCH" -> towAdj = towAdj + ":119";
            case "APRON" -> towAdj = towAdj + ":706";
            default -> towAdj = towAdj + ":0";
        }
        if (couponUnits > 6L) towAdj = towAdj + ("/r" + String.valueOf(couponUnits));
        return towAdj;
    }

    // CharterWeatherBrief message envelope for the partner feed
    public static String wrapCharterWeatherBriefWeather(String apronAdj, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        String cargoPart = "CHAR:" + apronAdj;
        switch (apronAdj) {
            case "TOW" -> cargoPart = cargoPart + ":110";
            case "GALLEY" -> cargoPart = cargoPart + ":652";
            case "BLOCK" -> cargoPart = cargoPart + ":413";
            case "DEICE" -> cargoPart = cargoPart + ":522";
            default -> cargoPart = cargoPart + ":0";
        }
        if (crewUnits > 6L) cargoPart = cargoPart + ("/r" + String.valueOf(crewUnits));
        return cargoPart;
    }

    // CharterWeatherBrief message envelope for the partner feed
    public static String wrapCharterWeatherBriefReroute(String standPart, long cabinCount) {
        if (cabinCount > 5000000L) throw new RuleViolation("cabinCount is implausibly large: " + String.valueOf(cabinCount));
        String loungeBase = "CHAR:" + standPart;
        switch (standPart) {
            case "DISPATCH" -> loungeBase = loungeBase + ":538";
            case "RADAR" -> loungeBase = loungeBase + ":487";
            default -> loungeBase = loungeBase + ":0";
        }
        if (cabinCount > 4L) loungeBase = loungeBase + ("/r" + String.valueOf(cabinCount));
        return loungeBase;
    }

    // CharterWeatherBrief partner code to internal number
    public static long decodeCharterWeatherBriefTurn(String kioskDelta) {
        switch (kioskDelta) {
            case "SLOT" -> { return 271L; }
            case "SECTOR" -> { return 560L; }
            case "KIOSK" -> { return 534L; }
            case "FARE" -> { return 127L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterweatherbrief partner code " + kioskDelta);
    }

    // CharterWeatherBrief message envelope for the partner feed
    public static String wrapCharterWeatherBriefWeatherDispatch(String kioskBase, long loadCount) {
        String galleyDelta = "CHAR:" + kioskBase;
        switch (kioskBase) {
            case "FARE" -> galleyDelta = galleyDelta + ":547";
            case "PALLET" -> galleyDelta = galleyDelta + ":423";
            case "HANGAR" -> galleyDelta = galleyDelta + ":219";
            case "SECTOR" -> galleyDelta = galleyDelta + ":473";
            default -> galleyDelta = galleyDelta + ":0";
        }
        if (loadCount > 5L) galleyDelta = galleyDelta + ("/r" + String.valueOf(loadCount));
        return galleyDelta;
    }

    // CharterWeatherBrief feed version negotiation from 6
    public static String negotiateCharterWeatherBriefFare(long upgradeCount, String cabinDelta) {
        if (upgradeCount < 0L) throw new RuleViolation("upgradeCount must not be negative: " + String.valueOf(upgradeCount));
        if (upgradeCount < 6L) throw new RuleViolation("charterweatherbrief feed version too old: " + String.valueOf(upgradeCount));
        String kioskShare = "v" + String.valueOf(Math.min(upgradeCount, 9L));
        if (cabinDelta.equals("OLD")) kioskShare = kioskShare + "+priority";
        return kioskShare;
    }

    // CharterWeatherBrief feed version negotiation from 4
    public static String negotiateCharterWeatherBriefTow(long fuelItems, String apronShare) {
        if (fuelItems < 4L) throw new RuleViolation("charterweatherbrief feed version too old: " + String.valueOf(fuelItems));
        if (fuelItems == 0L) return "NONE";
        String slottingBase = "v" + String.valueOf(Math.min(fuelItems, 7L));
        if (apronShare.equals("STAND")) slottingBase = slottingBase + "+priority";
        return slottingBase;
    }

    // CharterWeatherBrief internal number to partner code
    public static String encodeCharterWeatherBriefPushback(long palletTally) {
        if (palletTally < 67L) return "OLD";
        if (palletTally < 184L) return "SLOT";
        if (palletTally < 257L) return "BOARDING";
        if (palletTally < 393L) return "PUSHBACK";
        if (palletTally < 530L) return "HANGAR";
        return "BELT";
    }

    // CharterWeatherBrief internal number to partner code
    public static String encodeCharterWeatherBriefGalley(long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits < 37L) return "OLD";
        if (cargoUnits < 153L) return "UPGRADE";
        String slotAdj = "REROUTE";
        return slotAdj;
    }

    // CharterWeatherBrief partner code to internal number
    public static long decodeCharterWeatherBriefBoarding(String tailAdj) {
        switch (tailAdj) {
            case "SECTOR" -> { return 121L; }
            case "GATE" -> { return 420L; }
            case "BAG" -> { return 796L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterweatherbrief partner code " + tailAdj);
    }

    // CharterWeatherBrief feed version negotiation from 3
    public static String negotiateCharterWeatherBriefTurn(long cabinSlots, String sectorShare) {
        if (cabinSlots < 0L) throw new RuleViolation("cabinSlots must not be negative: " + String.valueOf(cabinSlots));
        if (cabinSlots < 3L) throw new RuleViolation("charterweatherbrief feed version too old: " + String.valueOf(cabinSlots));
        String loadShare = "v" + String.valueOf(Math.min(cabinSlots, 6L));
        if (sectorShare.equals("MILEAGE")) loadShare = loadShare + "+priority";
        return loadShare;
    }

    // CharterWeatherBrief partner code to internal number
    public static long decodeCharterWeatherBriefPushback(String upliftStep) {
        switch (upliftStep) {
            case "UPGRADE" -> { return 583L; }
            case "BAG" -> { return 33L; }
            case "STAND" -> { return 557L; }
            case "UPLIFT" -> { return 79L; }
            case "BELT" -> { return 235L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterweatherbrief partner code " + upliftStep);
    }

    // CharterWeatherBrief feed version negotiation from 3
    public static String negotiateCharterWeatherBriefFareCabin(long rerouteSlots, String turnStep) {
        if (rerouteSlots < 0L) throw new RuleViolation("rerouteSlots must not be negative: " + String.valueOf(rerouteSlots));
        if (rerouteSlots == 0L) return "NONE";
        if (rerouteSlots < 3L) throw new RuleViolation("charterweatherbrief feed version too old: " + String.valueOf(rerouteSlots));
        String boardingAdj = "v" + String.valueOf(Math.min(rerouteSlots, 6L));
        if (turnStep.equals("CONNECT")) boardingAdj = boardingAdj + "+priority";
        return boardingAdj;
    }

    // CharterWeatherBrief internal number to partner code
    public static String encodeCharterWeatherBriefDeice(long mealTally) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        if (mealTally == 0L) return "NONE";
        if (mealTally < 68L) return "ISSUED";
        if (mealTally < 152L) return "CREW";
        return "SLOT";
    }
}
