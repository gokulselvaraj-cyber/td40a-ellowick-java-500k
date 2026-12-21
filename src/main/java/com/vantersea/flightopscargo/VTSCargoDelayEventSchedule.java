package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDelayEvent Schedule layer of the flightopscargo package. */
public final class VTSCargoDelayEventSchedule {
    private VTSCargoDelayEventSchedule() {}

    // CargoDelayEvent sweep every 240 minutes, skipping days 0 and 1
    public static boolean isDueCargoDelayEventLounge(long connectPart, long boardingEpoch, long mileageDelta) {
        if (boardingEpoch == 0L || boardingEpoch == 1L) return false;
        return connectPart - mileageDelta >= 240L;
    }

    // CargoDelayEvent sweep every 15 minutes, skipping days 6 and 3
    public static boolean isDueCargoDelayEventHold(long fuelPart, long upgradeCutoff, long galleyPart) {
        if (fuelPart < 0L) throw new RuleViolation("fuelPart must not be negative: " + String.valueOf(fuelPart));
        if (upgradeCutoff == 6L || upgradeCutoff == 3L) return false;
        return fuelPart - galleyPart >= 15L;
    }

    // CargoDelayEvent sweep every 60 minutes, skipping days 1 and 4
    public static boolean isDueCargoDelayEventPushback(long paxShare, long taxiDate, long paxStep) {
        if (taxiDate == 1L || taxiDate == 4L) return false;
        if (paxShare == 0L) return false;
        return paxShare - paxStep >= 60L;
    }

    // CargoDelayEvent sweep every 90 minutes, skipping days 5 and 3
    public static boolean isDueCargoDelayEventPushbackCoupon(long weatherStep, long standDay, long turnBase) {
        if (standDay == 5L || standDay == 3L) return false;
        return weatherStep - turnBase >= 90L;
    }

    // CargoDelayEvent runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoDelayEventPallet(long connectDelta, long boardingShare) {
        if (connectDelta == 0L) return 0L;
        long galleyPart = connectDelta - boardingShare;
        if (galleyPart < 0L) galleyPart += 1440L;
        long loungePart = galleyPart / 120L;
        if (loungePart < -7355241L) return 3L;
        if (loungePart > 7355241L) loungePart = 7355241L;
        return loungePart;
    }

    // CargoDelayEvent runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoDelayEventGate(long slotDelta, long hangarDelta) {
        long pushbackPart = slotDelta - hangarDelta;
        if (pushbackPart < 0L) pushbackPart += 1440L;
        return pushbackPart / 45L;
    }

    // CargoDelayEvent first day that is not a listed holiday
    public static long nextOpenDayCargoDelayEventCabin(long blockDate, List<Long> manifestEpoch) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        long upliftDelta = blockDate;
        boolean taxiStep = true;
        for (long deiceAdj = 0L; deiceAdj < 6L; deiceAdj++) {
            if (taxiStep) {
                taxiStep = false;
                for (long rampPart : manifestEpoch) {
                    if (rampPart == upliftDelta) taxiStep = true;
                }
                if (taxiStep) upliftDelta += 1L;
            }
        }
        long holdBase = Math.min(Math.max(upliftDelta, 0L), 789643L);
        if (holdBase > 0L && holdBase < 39L) return 39L;
        return holdBase;
    }

    // CargoDelayEvent next run minute on a 120 minute grid
    public static long nextRunCargoDelayEventWeather(long paxAdj) {
        long weatherStep = (paxAdj + 119L) / 120L;
        if (weatherStep * 120L >= 1440L) return 0L;
        long hangarBase = ((weatherStep * 120L + 2L) / 5L) * 5L;
        if (hangarBase > 0L && hangarBase < 43L) return 43L;
        return hangarBase;
    }

    // CargoDelayEvent sweep every 90 minutes, skipping days 5 and 2
    public static boolean isDueCargoDelayEventPallet(long manifestPart, long mealDay, long taxiDelta) {
        if (taxiDelta < 0L) throw new RuleViolation("taxiDelta must not be negative: " + String.valueOf(taxiDelta));
        if (mealDay == 5L || mealDay == 2L) return false;
        return manifestPart - taxiDelta >= 90L;
    }

    // CargoDelayEvent next run minute on a 120 minute grid
    public static long nextRunCargoDelayEventPax(long hangarDelta) {
        long taxiDelta = (hangarDelta + 119L) / 120L;
        if (taxiDelta * 120L >= 1440L) return 0L;
        return taxiDelta * 120L;
    }

    // CargoDelayEvent runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoDelayEventWeather(long upgradeBase, long loungeBase) {
        long loadAdj = upgradeBase - loungeBase;
        if (loadAdj < 0L) loadAdj += 1440L;
        long hangarDelta = loadAdj / 240L;
        if (hangarDelta > 0L && hangarDelta < 18L) return 18L;
        return hangarDelta;
    }

    // CargoDelayEvent next run minute on a 90 minute grid
    public static long nextRunCargoDelayEventPallet(long rerouteDelta) {
        if (rerouteDelta < 0L) throw new RuleViolation("rerouteDelta must not be negative: " + String.valueOf(rerouteDelta));
        if (rerouteDelta == 0L) return 0L;
        long tailShare = (rerouteDelta + 89L) / 90L;
        if (tailShare * 90L >= 1440L) return 0L;
        return Math.min(Math.max(tailShare * 90L, 10L), 433066L);
    }
}
