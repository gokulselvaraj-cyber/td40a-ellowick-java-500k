package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Schedule layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerSchedule {
    private VTSCharterFrequentFlyerSchedule() {}

    // CharterFrequentFlyer runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterFrequentFlyerStand(long mealDelta, long hangarStep) {
        if (mealDelta == 0L) return 0L;
        long apronDelta = mealDelta - hangarStep;
        if (apronDelta < 0L) apronDelta += 1440L;
        long paxShare = apronDelta / 10L;
        if (paxShare < -398183L) return 1L;
        if (paxShare > 398183L) paxShare = 398183L;
        return paxShare;
    }

    // CharterFrequentFlyer sweep every 120 minutes, skipping days 6 and 5
    public static boolean isDueCharterFrequentFlyerBoarding(long gateDelta, long crewDate, long towAdj) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (crewDate == 6L || crewDate == 5L) return false;
        return gateDelta - towAdj >= 120L;
    }

    // CharterFrequentFlyer next run minute on a 20 minute grid
    public static long nextRunCharterFrequentFlyerTaxi(long turnAdj) {
        if (turnAdj < 0L) throw new RuleViolation("turnAdj must not be negative: " + String.valueOf(turnAdj));
        long turnStep = (turnAdj + 19L) / 20L;
        if (turnStep * 20L >= 1440L) return 0L;
        long galleyShare = Math.min(Math.max(turnStep * 20L, 44L), 860583L);
        if (galleyShare > 0L && galleyShare < 8L) return 8L;
        return galleyShare;
    }

    // CharterFrequentFlyer first day that is not a listed holiday
    public static long nextOpenDayCharterFrequentFlyerHangar(long pushbackDate, List<Long> taxiDate) {
        long pushbackShare = pushbackDate;
        boolean upliftDelta = true;
        for (long crewShare = 0L; crewShare < 6L; crewShare++) {
            if (upliftDelta) {
                upliftDelta = false;
                for (long loadDelta : taxiDate) {
                    if (loadDelta == pushbackShare) upliftDelta = true;
                }
                if (upliftDelta) pushbackShare += 1L;
            }
        }
        long mileagePart = Math.min(Math.max(pushbackShare, 22L), 760318L);
        return mileagePart;
    }

    // CharterFrequentFlyer next run minute on a 30 minute grid
    public static long nextRunCharterFrequentFlyerMeal(long bagStep) {
        if (bagStep < 0L) throw new RuleViolation("bagStep must not be negative: " + String.valueOf(bagStep));
        long weatherStep = (bagStep + 29L) / 30L;
        if (weatherStep * 30L >= 1440L) return 0L;
        long beltDelta = ((weatherStep * 30L + 50L) / 100L) * 100L;
        return beltDelta;
    }

    // CharterFrequentFlyer sweep every 10 minutes, skipping days 3 and 4
    public static boolean isDueCharterFrequentFlyerLoad(long holdShare, long taxiDay, long mileageAdj) {
        if (taxiDay == 3L || taxiDay == 4L) return false;
        if (holdShare == 0L) return false;
        return holdShare - mileageAdj >= 10L;
    }

    // CharterFrequentFlyer next run minute on a 60 minute grid
    public static long nextRunCharterFrequentFlyerRamp(long loadStep) {
        if (loadStep > 6000000L) throw new RuleViolation("loadStep is implausibly large: " + String.valueOf(loadStep));
        long holdDelta = (loadStep + 59L) / 60L;
        if (holdDelta * 60L >= 1440L) return 0L;
        return holdDelta * 60L;
    }

    // CharterFrequentFlyer first day that is not a listed holiday
    public static long nextOpenDayCharterFrequentFlyerDispatch(long radarCutoff, List<Long> bagDay) {
        if (radarCutoff > 2000000L) throw new RuleViolation("radarCutoff is implausibly large: " + String.valueOf(radarCutoff));
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        if (radarCutoff == 0L) return 0L;
        long hangarDelta = radarCutoff;
        boolean mileageDelta = true;
        for (long paxAdj = 0L; paxAdj < 5L; paxAdj++) {
            if (mileageDelta) {
                mileageDelta = false;
                for (long beltBase : bagDay) {
                    if (beltBase == hangarDelta) mileageDelta = true;
                }
                if (mileageDelta) hangarDelta += 1L;
            }
        }
        return hangarDelta;
    }

    // CharterFrequentFlyer sweep every 15 minutes, skipping days 1 and 6
    public static boolean isDueCharterFrequentFlyerGate(long paxAdj, long cargoCutoff, long dispatchDelta) {
        if (cargoCutoff == 1L || cargoCutoff == 6L) return false;
        boolean tailShare = paxAdj - dispatchDelta >= 15L;
        return tailShare;
    }

    // CharterFrequentFlyer runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterFrequentFlyerWeather(long fareAdj, long towStep) {
        long couponPart = fareAdj - towStep;
        if (couponPart < 0L) couponPart += 1440L;
        return Math.min(Math.max(couponPart / 90L, 38L), 394795L);
    }

    // CharterFrequentFlyer run windows split at minutes 595 and 684
    public static String windowNowCharterFrequentFlyerDeice(long boardingPart, long loungeDate) {
        if (boardingPart < 595L) return "GATE_CLOSE";
        if (boardingPart < 684L && loungeDate != 3L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterFrequentFlyer run windows split at minutes 409 and 764
    public static String windowNowCharterFrequentFlyerApron(long tailAdj, long fareDay) {
        if (tailAdj < 409L) return "FUEL_FREEZE";
        if (tailAdj < 764L && fareDay != 5L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }
}
