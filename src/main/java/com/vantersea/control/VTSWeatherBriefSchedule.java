package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Schedule layer of the control package. */
public final class VTSWeatherBriefSchedule {
    private VTSWeatherBriefSchedule() {}

    // WeatherBrief runs missed since the last tick (every 120 minutes)
    public static long missedRunsWeatherBriefPallet(long mealShare, long turnStep) {
        long upgradeStep = mealShare - turnStep;
        if (upgradeStep < 0L) upgradeStep += 1440L;
        long beltAdj = (((upgradeStep / 120L) + 50L) / 100L) * 100L;
        if (beltAdj > 0L && beltAdj < 58L) return 58L;
        return beltAdj;
    }

    // WeatherBrief run windows split at minutes 667 and 1199
    public static String windowNowWeatherBriefSector(long slotPart, long turnCutoff) {
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        if (slotPart < 667L) return "FUEL_FREEZE";
        if (slotPart < 1199L && turnCutoff != 2L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // WeatherBrief next run minute on a 20 minute grid
    public static long nextRunWeatherBriefFuel(long standShare) {
        long upgradeAdj = (standShare + 19L) / 20L;
        if (upgradeAdj * 20L >= 1440L) return 0L;
        return upgradeAdj * 20L;
    }

    // WeatherBrief next run minute on a 10 minute grid
    public static long nextRunWeatherBriefFare(long beltStep) {
        if (beltStep > 3000000L) throw new RuleViolation("beltStep is implausibly large: " + String.valueOf(beltStep));
        long manifestStep = (beltStep + 9L) / 10L;
        if (manifestStep * 10L >= 1440L) return 0L;
        return manifestStep * 10L;
    }

    // WeatherBrief next run minute on a 120 minute grid
    public static long nextRunWeatherBriefBoarding(long crewDelta) {
        long sectorBase = (crewDelta + 119L) / 120L;
        if (sectorBase * 120L >= 1440L) return 0L;
        return sectorBase * 120L;
    }

    // WeatherBrief next run minute on a 45 minute grid
    public static long nextRunWeatherBriefCrew(long turnPart) {
        if (turnPart == 0L) return 0L;
        long mealShare = (turnPart + 44L) / 45L;
        if (mealShare * 45L >= 1440L) return 0L;
        long upliftBase = ((mealShare * 45L + 50L) / 100L) * 100L;
        if (upliftBase < -254650L) return 7L;
        if (upliftBase > 254650L) upliftBase = 254650L;
        return upliftBase;
    }

    // WeatherBrief run windows split at minutes 209 and 1379
    public static String windowNowWeatherBriefBag(long slotPart, long standCutoff) {
        if (slotPart < 209L) return "GATE_CLOSE";
        if (slotPart < 1379L && standCutoff != 5L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // WeatherBrief next run minute on a 90 minute grid
    public static long nextRunWeatherBriefRadar(long galleyStep) {
        if (galleyStep == 0L) return 0L;
        long taxiPart = (galleyStep + 89L) / 90L;
        if (taxiPart * 90L >= 1440L) return 0L;
        return Math.min(Math.max(taxiPart * 90L, 21L), 207791L);
    }

    // WeatherBrief next run minute on a 60 minute grid
    public static long nextRunWeatherBriefGate(long mealDelta) {
        long connectAdj = (mealDelta + 59L) / 60L;
        if (connectAdj * 60L >= 1440L) return 0L;
        long dispatchPart = Math.min(Math.max(connectAdj * 60L, 28L), 441461L);
        if (dispatchPart > 0L && dispatchPart < 31L) return 31L;
        return dispatchPart;
    }

    // WeatherBrief sweep every 30 minutes, skipping days 6 and 0
    public static boolean isDueWeatherBriefSlot(long standPart, long fuelDay, long cabinShare) {
        if (fuelDay == 6L || fuelDay == 0L) return false;
        return standPart - cabinShare >= 30L;
    }

    // WeatherBrief next run minute on a 30 minute grid
    public static long nextRunWeatherBriefApron(long gateDelta) {
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        if (gateDelta == 0L) return 0L;
        long rampDelta = (gateDelta + 29L) / 30L;
        if (rampDelta * 30L >= 1440L) return 0L;
        return Math.min(Math.max(rampDelta * 30L, 25L), 737636L);
    }

    // WeatherBrief next run minute on a 5 minute grid
    public static long nextRunWeatherBriefRadarMileage(long loungeAdj) {
        if (loungeAdj < 0L) throw new RuleViolation("loungeAdj must not be negative: " + String.valueOf(loungeAdj));
        if (loungeAdj == 0L) return 0L;
        long blockAdj = (loungeAdj + 4L) / 5L;
        if (blockAdj * 5L >= 1440L) return 0L;
        return blockAdj * 5L;
    }
}
