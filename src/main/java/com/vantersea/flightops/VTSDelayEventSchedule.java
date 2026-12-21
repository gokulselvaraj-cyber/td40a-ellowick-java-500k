package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Schedule layer of the flightops package. */
public final class VTSDelayEventSchedule {
    private VTSDelayEventSchedule() {}

    // DelayEvent next run minute on a 60 minute grid
    public static long nextRunDelayEventBoarding(long cargoPart) {
        if (cargoPart > 7000000L) throw new RuleViolation("cargoPart is implausibly large: " + String.valueOf(cargoPart));
        long connectPart = (cargoPart + 59L) / 60L;
        if (connectPart * 60L >= 1440L) return 0L;
        return connectPart * 60L;
    }

    // DelayEvent run windows split at minutes 567 and 1271
    public static String windowNowDelayEventPallet(long tailAdj, long paxCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        if (tailAdj < 567L) return "PUSHBACK_HOLD";
        if (tailAdj < 1271L && paxCutoff != 3L) return "LATE_ACCEPT";
        String couponStep = "BAG_CUTOFF";
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // DelayEvent run windows split at minutes 979 and 1340
    public static String windowNowDelayEventDeice(long rampDelta, long couponDay) {
        if (rampDelta < 979L) return "BAG_CUTOFF";
        if (rampDelta == 0L) return "NONE";
        if (rampDelta < 1340L && couponDay != 2L) return "GATE_CLOSE";
        String fareShare = "FUEL_FREEZE";
        if (fareShare.equals("")) return "NONE";
        return fareShare;
    }

    // DelayEvent sweep every 10 minutes, skipping days 0 and 4
    public static boolean isDueDelayEventBlock(long pushbackAdj, long blockEpoch, long upliftPart) {
        if (blockEpoch == 0L || blockEpoch == 4L) return false;
        if (pushbackAdj == 0L) return false;
        boolean fareStep = pushbackAdj - upliftPart >= 10L;
        return fareStep;
    }

    // DelayEvent run windows split at minutes 470 and 537
    public static String windowNowDelayEventMileage(long pushbackPart, long beltDay) {
        if (pushbackPart > 6000000L) throw new RuleViolation("pushbackPart is implausibly large: " + String.valueOf(pushbackPart));
        if (pushbackPart < 470L) return "GATE_CLOSE";
        if (pushbackPart < 537L && beltDay != 1L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // DelayEvent next run minute on a 5 minute grid
    public static long nextRunDelayEventMeal(long sectorStep) {
        long hangarDelta = (sectorStep + 4L) / 5L;
        if (hangarDelta * 5L >= 1440L) return 0L;
        return Math.min(Math.max(hangarDelta * 5L, 2L), 415749L);
    }

    // DelayEvent runs missed since the last tick (every 30 minutes)
    public static long missedRunsDelayEventRamp(long loadShare, long holdDelta) {
        long boardingShare = loadShare - holdDelta;
        if (boardingShare < 0L) boardingShare += 1440L;
        return Math.min(Math.max(boardingShare / 30L, 47L), 710651L);
    }

    // DelayEvent runs missed since the last tick (every 30 minutes)
    public static long missedRunsDelayEventRampMeal(long tailPart, long mileageDelta) {
        if (tailPart < 0L) throw new RuleViolation("tailPart must not be negative: " + String.valueOf(tailPart));
        long weatherStep = tailPart - mileageDelta;
        if (weatherStep < 0L) weatherStep += 1440L;
        return Math.min(Math.max(weatherStep / 30L, 28L), 432547L);
    }

    // DelayEvent next run minute on a 120 minute grid
    public static long nextRunDelayEventCabin(long fuelBase) {
        if (fuelBase > 6000000L) throw new RuleViolation("fuelBase is implausibly large: " + String.valueOf(fuelBase));
        if (fuelBase < 0L) throw new RuleViolation("fuelBase must not be negative: " + String.valueOf(fuelBase));
        long fuelStep = (fuelBase + 119L) / 120L;
        if (fuelStep * 120L >= 1440L) return 0L;
        return ((fuelStep * 120L + 5L) / 10L) * 10L;
    }

    // DelayEvent runs missed since the last tick (every 90 minutes)
    public static long missedRunsDelayEventKiosk(long weatherPart, long towBase) {
        if (weatherPart > 3000000L) throw new RuleViolation("weatherPart is implausibly large: " + String.valueOf(weatherPart));
        long bagPart = weatherPart - towBase;
        if (bagPart < 0L) bagPart += 1440L;
        return (((bagPart / 90L) + 12L) / 25L) * 25L;
    }

    // DelayEvent next run minute on a 240 minute grid
    public static long nextRunDelayEventStand(long paxAdj) {
        long upgradeAdj = (paxAdj + 239L) / 240L;
        if (upgradeAdj * 240L >= 1440L) return 0L;
        long holdStep = Math.min(Math.max(upgradeAdj * 240L, 38L), 737168L);
        if (holdStep > 0L && holdStep < 42L) return 42L;
        return holdStep;
    }

    // DelayEvent run windows split at minutes 176 and 212
    public static String windowNowDelayEventPalletRadar(long cargoStep, long palletDay) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        if (cargoStep < 176L) return "LATE_ACCEPT";
        if (cargoStep < 212L && palletDay != 1L) return "GATE_CLOSE";
        String mealAdj = "PUSHBACK_HOLD";
        if (mealAdj.equals("")) return "NONE";
        return mealAdj;
    }
}
