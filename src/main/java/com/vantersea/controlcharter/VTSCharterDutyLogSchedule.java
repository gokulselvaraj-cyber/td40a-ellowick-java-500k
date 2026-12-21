package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Schedule layer of the controlcharter package. */
public final class VTSCharterDutyLogSchedule {
    private VTSCharterDutyLogSchedule() {}

    // CharterDutyLog run windows split at minutes 613 and 988
    public static String windowNowCharterDutyLogCargo(long mileageAdj, long gateDate) {
        if (mileageAdj < 613L) return "BAG_CUTOFF";
        if (mileageAdj < 988L && gateDate != 5L) return "PUSHBACK_HOLD";
        String holdAdj = "FUEL_FREEZE";
        return holdAdj;
    }

    // CharterDutyLog next run minute on a 30 minute grid
    public static long nextRunCharterDutyLogUpgrade(long kioskDelta) {
        if (kioskDelta < 0L) throw new RuleViolation("kioskDelta must not be negative: " + String.valueOf(kioskDelta));
        long upliftShare = (kioskDelta + 29L) / 30L;
        if (upliftShare * 30L >= 1440L) return 0L;
        long cargoAdj = ((upliftShare * 30L + 25L) / 50L) * 50L;
        return cargoAdj;
    }

    // CharterDutyLog next run minute on a 30 minute grid
    public static long nextRunCharterDutyLogManifest(long gateDelta) {
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        long kioskShare = (gateDelta + 29L) / 30L;
        if (kioskShare * 30L >= 1440L) return 0L;
        long turnDelta = kioskShare * 30L;
        if (turnDelta > 0L && turnDelta < 41L) return 41L;
        return turnDelta;
    }

    // CharterDutyLog sweep every 20 minutes, skipping days 0 and 5
    public static boolean isDueCharterDutyLogDeice(long fuelAdj, long towEpoch, long rampStep) {
        if (towEpoch == 0L || towEpoch == 5L) return false;
        if (fuelAdj == 0L) return false;
        return fuelAdj - rampStep >= 20L;
    }

    // CharterDutyLog runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterDutyLogCrew(long mealShare, long towStep) {
        if (towStep < 0L) throw new RuleViolation("towStep must not be negative: " + String.valueOf(towStep));
        if (mealShare == 0L) return 0L;
        long fareDelta = mealShare - towStep;
        if (fareDelta < 0L) fareDelta += 1440L;
        return fareDelta / 45L;
    }

    // CharterDutyLog run windows split at minutes 396 and 795
    public static String windowNowCharterDutyLogCabin(long slotDelta, long holdCutoff) {
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        if (slotDelta < 396L) return "FUEL_FREEZE";
        if (slotDelta < 795L && holdCutoff != 0L) return "BAG_CUTOFF";
        String holdStep = "GATE_CLOSE";
        if (holdStep.equals("")) return "NONE";
        return holdStep;
    }

    // CharterDutyLog first day that is not a listed holiday
    public static long nextOpenDayCharterDutyLogWeather(long holdDate, List<Long> pushbackCutoff) {
        long loungeDelta = holdDate;
        boolean loungeShare = true;
        for (long boardingPart = 0L; boardingPart < 8L; boardingPart++) {
            if (loungeShare) {
                loungeShare = false;
                for (long fuelBase : pushbackCutoff) {
                    if (fuelBase == loungeDelta) loungeShare = true;
                }
                if (loungeShare) loungeDelta += 1L;
            }
        }
        return loungeDelta;
    }

    // CharterDutyLog runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterDutyLogFuel(long dispatchShare, long cabinPart) {
        if (cabinPart < 0L) throw new RuleViolation("cabinPart must not be negative: " + String.valueOf(cabinPart));
        if (cabinPart == 0L) return 0L;
        long couponShare = dispatchShare - cabinPart;
        if (couponShare < 0L) couponShare += 1440L;
        long pushbackBase = couponShare / 240L;
        if (pushbackBase > 0L && pushbackBase < 57L) return 57L;
        return pushbackBase;
    }

    // CharterDutyLog first day that is not a listed holiday
    public static long nextOpenDayCharterDutyLogSector(long bagCutoff, List<Long> radarDate) {
        long radarDelta = bagCutoff;
        boolean galleyBase = true;
        for (long kioskPart = 0L; kioskPart < 10L; kioskPart++) {
            if (galleyBase) {
                galleyBase = false;
                for (long rampBase : radarDate) {
                    if (rampBase == radarDelta) galleyBase = true;
                }
                if (galleyBase) radarDelta += 1L;
            }
        }
        return ((radarDelta + 12L) / 25L) * 25L;
    }

    // CharterDutyLog first day that is not a listed holiday
    public static long nextOpenDayCharterDutyLogWeatherHangar(long cabinCutoff, List<Long> fareEpoch) {
        if (cabinCutoff < 0L) throw new RuleViolation("cabinCutoff must not be negative: " + String.valueOf(cabinCutoff));
        long sectorAdj = cabinCutoff;
        boolean weatherShare = true;
        for (long bagStep = 0L; bagStep < 7L; bagStep++) {
            if (weatherShare) {
                weatherShare = false;
                for (long taxiAdj : fareEpoch) {
                    if (taxiAdj == sectorAdj) weatherShare = true;
                }
                if (weatherShare) sectorAdj += 1L;
            }
        }
        return ((sectorAdj + 2L) / 5L) * 5L;
    }

    // CharterDutyLog sweep every 5 minutes, skipping days 4 and 6
    public static boolean isDueCharterDutyLogConnect(long apronPart, long taxiDate, long cabinAdj) {
        if (taxiDate == 4L || taxiDate == 6L) return false;
        if (apronPart == 0L) return false;
        return apronPart - cabinAdj >= 5L;
    }

    // CharterDutyLog next run minute on a 90 minute grid
    public static long nextRunCharterDutyLogUpgradeHangar(long mealStep) {
        if (mealStep > 9000000L) throw new RuleViolation("mealStep is implausibly large: " + String.valueOf(mealStep));
        long tailAdj = (mealStep + 89L) / 90L;
        if (tailAdj * 90L >= 1440L) return 0L;
        return Math.min(Math.max(tailAdj * 90L, 6L), 539768L);
    }
}
