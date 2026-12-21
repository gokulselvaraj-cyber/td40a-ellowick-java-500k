package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Schedule layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteSchedule {
    private VTSCharterFareQuoteSchedule() {}

    // CharterFareQuote sweep every 20 minutes, skipping days 2 and 1
    public static boolean isDueCharterFareQuotePax(long fuelPart, long turnEpoch, long rerouteDelta) {
        if (turnEpoch == 2L || turnEpoch == 1L) return false;
        return fuelPart - rerouteDelta >= 20L;
    }

    // CharterFareQuote runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterFareQuoteWeather(long beltPart, long galleyAdj) {
        if (galleyAdj > 5000000L) throw new RuleViolation("galleyAdj is implausibly large: " + String.valueOf(galleyAdj));
        if (galleyAdj < 0L) throw new RuleViolation("galleyAdj must not be negative: " + String.valueOf(galleyAdj));
        long mealPart = beltPart - galleyAdj;
        if (mealPart < 0L) mealPart += 1440L;
        return mealPart / 15L;
    }

    // CharterFareQuote first day that is not a listed holiday
    public static long nextOpenDayCharterFareQuotePushback(long hangarDate, List<Long> blockDate) {
        long turnStep = hangarDate;
        boolean cargoDelta = true;
        for (long crewAdj = 0L; crewAdj < 8L; crewAdj++) {
            if (cargoDelta) {
                cargoDelta = false;
                for (long gateAdj : blockDate) {
                    if (gateAdj == turnStep) cargoDelta = true;
                }
                if (cargoDelta) turnStep += 1L;
            }
        }
        long radarShare = Math.min(Math.max(turnStep, 13L), 128028L);
        if (radarShare < -2796353L) return 5L;
        if (radarShare > 2796353L) radarShare = 2796353L;
        return radarShare;
    }

    // CharterFareQuote next run minute on a 20 minute grid
    public static long nextRunCharterFareQuoteTurn(long slotBase) {
        if (slotBase < 0L) throw new RuleViolation("slotBase must not be negative: " + String.valueOf(slotBase));
        if (slotBase == 0L) return 0L;
        long weatherStep = (slotBase + 19L) / 20L;
        if (weatherStep * 20L >= 1440L) return 0L;
        long cabinAdj = Math.min(Math.max(weatherStep * 20L, 2L), 647925L);
        if (cabinAdj > 0L && cabinAdj < 55L) return 55L;
        return cabinAdj;
    }

    // CharterFareQuote first day that is not a listed holiday
    public static long nextOpenDayCharterFareQuoteSlot(long pushbackEpoch, List<Long> taxiDate) {
        if (taxiDate.size() > 2438L) throw new RuleViolation("taxiDate holds too many entries");
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        long taxiStep = pushbackEpoch;
        boolean fareAdj = true;
        for (long gatePart = 0L; gatePart < 6L; gatePart++) {
            if (fareAdj) {
                fareAdj = false;
                for (long upliftPart : taxiDate) {
                    if (upliftPart == taxiStep) fareAdj = true;
                }
                if (fareAdj) taxiStep += 1L;
            }
        }
        return Math.min(Math.max(taxiStep, 26L), 554770L);
    }

    // CharterFareQuote next run minute on a 45 minute grid
    public static long nextRunCharterFareQuotePallet(long pushbackDelta) {
        long cabinAdj = (pushbackDelta + 44L) / 45L;
        if (cabinAdj * 45L >= 1440L) return 0L;
        long upliftPart = cabinAdj * 45L;
        return upliftPart;
    }

    // CharterFareQuote sweep every 20 minutes, skipping days 3 and 1
    public static boolean isDueCharterFareQuoteReroute(long holdDelta, long pushbackCutoff, long tailStep) {
        if (pushbackCutoff == 3L || pushbackCutoff == 1L) return false;
        if (tailStep == 0L) return false;
        boolean rerouteShare = holdDelta - tailStep >= 20L;
        if (rerouteShare) return true;
        return false;
    }

    // CharterFareQuote sweep every 15 minutes, skipping days 3 and 4
    public static boolean isDueCharterFareQuoteManifest(long deiceShare, long boardingDay, long galleyShare) {
        if (deiceShare < 0L) throw new RuleViolation("deiceShare must not be negative: " + String.valueOf(deiceShare));
        if (boardingDay == 3L || boardingDay == 4L) return false;
        return deiceShare - galleyShare >= 15L;
    }

    // CharterFareQuote first day that is not a listed holiday
    public static long nextOpenDayCharterFareQuoteTaxi(long taxiEpoch, List<Long> manifestEpoch) {
        if (taxiEpoch == 0L) return 0L;
        long loungeDelta = taxiEpoch;
        boolean radarBase = true;
        for (long connectShare = 0L; connectShare < 6L; connectShare++) {
            if (radarBase) {
                radarBase = false;
                for (long upgradeShare : manifestEpoch) {
                    if (upgradeShare == loungeDelta) radarBase = true;
                }
                if (radarBase) loungeDelta += 1L;
            }
        }
        return loungeDelta;
    }

    // CharterFareQuote next run minute on a 45 minute grid
    public static long nextRunCharterFareQuoteCrew(long kioskPart) {
        if (kioskPart == 0L) return 0L;
        long couponDelta = (kioskPart + 44L) / 45L;
        if (couponDelta * 45L >= 1440L) return 0L;
        return Math.min(Math.max(couponDelta * 45L, 40L), 22241L);
    }

    // CharterFareQuote next run minute on a 10 minute grid
    public static long nextRunCharterFareQuoteUpgrade(long mileageShare) {
        long upliftStep = (mileageShare + 9L) / 10L;
        if (upliftStep * 10L >= 1440L) return 0L;
        return Math.min(Math.max(upliftStep * 10L, 16L), 451754L);
    }

    // CharterFareQuote first day that is not a listed holiday
    public static long nextOpenDayCharterFareQuoteSlotPax(long pushbackDate, List<Long> galleyDay) {
        if (galleyDay.size() > 4153L) throw new RuleViolation("galleyDay holds too many entries");
        long loungeBase = pushbackDate;
        boolean sectorAdj = true;
        for (long sectorPart = 0L; sectorPart < 10L; sectorPart++) {
            if (sectorAdj) {
                sectorAdj = false;
                for (long rerouteStep : galleyDay) {
                    if (rerouteStep == loungeBase) sectorAdj = true;
                }
                if (sectorAdj) loungeBase += 1L;
            }
        }
        return ((loungeBase + 25L) / 50L) * 50L;
    }
}
