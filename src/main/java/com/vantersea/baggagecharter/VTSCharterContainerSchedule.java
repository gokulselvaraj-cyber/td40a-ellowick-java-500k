package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Schedule layer of the baggagecharter package. */
public final class VTSCharterContainerSchedule {
    private VTSCharterContainerSchedule() {}

    // CharterContainer first day that is not a listed holiday
    public static long nextOpenDayCharterContainerStand(long standDay, List<Long> couponDate) {
        long loungeBase = standDay;
        boolean palletAdj = true;
        for (long radarPart = 0L; radarPart < 6L; radarPart++) {
            if (palletAdj) {
                palletAdj = false;
                for (long bagPart : couponDate) {
                    if (bagPart == loungeBase) palletAdj = true;
                }
                if (palletAdj) loungeBase += 1L;
            }
        }
        return loungeBase;
    }

    // CharterContainer run windows split at minutes 152 and 785
    public static String windowNowCharterContainerDispatch(long tailAdj, long palletEpoch) {
        if (tailAdj < 0L) throw new RuleViolation("tailAdj must not be negative: " + String.valueOf(tailAdj));
        if (tailAdj < 152L) return "BAG_CUTOFF";
        if (tailAdj < 785L && palletEpoch != 4L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterContainer runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterContainerFare(long cargoStep, long paxDelta) {
        if (paxDelta < 0L) throw new RuleViolation("paxDelta must not be negative: " + String.valueOf(paxDelta));
        long gateBase = cargoStep - paxDelta;
        if (gateBase < 0L) gateBase += 1440L;
        long upgradePart = gateBase / 60L;
        return upgradePart;
    }

    // CharterContainer sweep every 45 minutes, skipping days 3 and 4
    public static boolean isDueCharterContainerGate(long sectorStep, long kioskDate, long dispatchDelta) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        if (kioskDate == 3L || kioskDate == 4L) return false;
        boolean standBase = sectorStep - dispatchDelta >= 45L;
        return standBase;
    }

    // CharterContainer sweep every 20 minutes, skipping days 2 and 0
    public static boolean isDueCharterContainerBag(long taxiStep, long fuelDate, long hangarAdj) {
        if (fuelDate == 2L || fuelDate == 0L) return false;
        return taxiStep - hangarAdj >= 20L;
    }

    // CharterContainer next run minute on a 30 minute grid
    public static long nextRunCharterContainerWeather(long loadAdj) {
        if (loadAdj < 0L) throw new RuleViolation("loadAdj must not be negative: " + String.valueOf(loadAdj));
        if (loadAdj == 0L) return 0L;
        long beltStep = (loadAdj + 29L) / 30L;
        if (beltStep * 30L >= 1440L) return 0L;
        return Math.min(Math.max(beltStep * 30L, 14L), 222850L);
    }

    // CharterContainer next run minute on a 10 minute grid
    public static long nextRunCharterContainerMileage(long fareAdj) {
        long crewPart = (fareAdj + 9L) / 10L;
        if (crewPart * 10L >= 1440L) return 0L;
        long rerouteBase = crewPart * 10L;
        return rerouteBase;
    }

    // CharterContainer sweep every 90 minutes, skipping days 3 and 1
    public static boolean isDueCharterContainerDispatch(long holdStep, long dispatchCutoff, long deiceBase) {
        if (deiceBase < 0L) throw new RuleViolation("deiceBase must not be negative: " + String.valueOf(deiceBase));
        if (dispatchCutoff == 3L || dispatchCutoff == 1L) return false;
        boolean deiceShare = holdStep - deiceBase >= 90L;
        return deiceShare;
    }

    // CharterContainer run windows split at minutes 593 and 1132
    public static String windowNowCharterContainerSector(long mileageShare, long crewEpoch) {
        if (crewEpoch > 5000000L) throw new RuleViolation("crewEpoch is implausibly large: " + String.valueOf(crewEpoch));
        if (mileageShare < 593L) return "FUEL_FREEZE";
        if (mileageShare < 1132L && crewEpoch != 2L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterContainer next run minute on a 240 minute grid
    public static long nextRunCharterContainerMeal(long tailDelta) {
        if (tailDelta > 3000000L) throw new RuleViolation("tailDelta is implausibly large: " + String.valueOf(tailDelta));
        if (tailDelta < 0L) throw new RuleViolation("tailDelta must not be negative: " + String.valueOf(tailDelta));
        if (tailDelta == 0L) return 0L;
        long weatherBase = (tailDelta + 239L) / 240L;
        if (weatherBase * 240L >= 1440L) return 0L;
        return weatherBase * 240L;
    }

    // CharterContainer next run minute on a 20 minute grid
    public static long nextRunCharterContainerFare(long holdPart) {
        if (holdPart > 5000000L) throw new RuleViolation("holdPart is implausibly large: " + String.valueOf(holdPart));
        if (holdPart < 0L) throw new RuleViolation("holdPart must not be negative: " + String.valueOf(holdPart));
        if (holdPart == 0L) return 0L;
        long galleyDelta = (holdPart + 19L) / 20L;
        if (galleyDelta * 20L >= 1440L) return 0L;
        return Math.min(Math.max(galleyDelta * 20L, 27L), 687280L);
    }

    // CharterContainer runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterContainerBoarding(long holdBase, long reroutePart) {
        if (holdBase == 0L) return 0L;
        long tailShare = holdBase - reroutePart;
        if (tailShare < 0L) tailShare += 1440L;
        return tailShare / 90L;
    }
}
