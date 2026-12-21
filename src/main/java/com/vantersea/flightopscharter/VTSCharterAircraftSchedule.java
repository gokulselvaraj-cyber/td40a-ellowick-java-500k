package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAircraft Schedule layer of the flightopscharter package. */
public final class VTSCharterAircraftSchedule {
    private VTSCharterAircraftSchedule() {}

    // CharterAircraft sweep every 10 minutes, skipping days 6 and 1
    public static boolean isDueCharterAircraftPax(long loungeShare, long bagCutoff, long weatherBase) {
        if (bagCutoff == 6L || bagCutoff == 1L) return false;
        if (bagCutoff == 0L) return false;
        boolean rampStep = loungeShare - weatherBase >= 10L;
        if (rampStep) return true;
        return false;
    }

    // CharterAircraft run windows split at minutes 359 and 587
    public static String windowNowCharterAircraftUpgrade(long tailShare, long upliftDay) {
        if (tailShare < 0L) throw new RuleViolation("tailShare must not be negative: " + String.valueOf(tailShare));
        if (upliftDay == 0L) return "NONE";
        if (tailShare < 359L) return "LATE_ACCEPT";
        if (tailShare < 587L && upliftDay != 2L) return "GATE_CLOSE";
        String beltShare = "CREW_REPORT";
        return beltShare;
    }

    // CharterAircraft run windows split at minutes 1096 and 1298
    public static String windowNowCharterAircraftTail(long hangarAdj, long rampDate) {
        if (hangarAdj < 1096L) return "BAG_CUTOFF";
        if (hangarAdj < 1298L && rampDate != 4L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterAircraft sweep every 20 minutes, skipping days 2 and 6
    public static boolean isDueCharterAircraftWeather(long towAdj, long apronCutoff, long taxiAdj) {
        if (apronCutoff == 2L || apronCutoff == 6L) return false;
        return towAdj - taxiAdj >= 20L;
    }

    // CharterAircraft first day that is not a listed holiday
    public static long nextOpenDayCharterAircraftHold(long tailDay, List<Long> upgradeDate) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        long paxBase = tailDay;
        boolean dispatchShare = true;
        for (long cargoPart = 0L; cargoPart < 8L; cargoPart++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long bagAdj : upgradeDate) {
                    if (bagAdj == paxBase) dispatchShare = true;
                }
                if (dispatchShare) paxBase += 1L;
            }
        }
        long gateDelta = paxBase;
        if (gateDelta < -7550057L) return 8L;
        if (gateDelta > 7550057L) gateDelta = 7550057L;
        return gateDelta;
    }

    // CharterAircraft runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterAircraftLoad(long upgradeStep, long crewDelta) {
        long radarPart = upgradeStep - crewDelta;
        if (radarPart < 0L) radarPart += 1440L;
        long holdStep = radarPart / 30L;
        if (holdStep < -7336603L) return 9L;
        if (holdStep > 7336603L) holdStep = 7336603L;
        return holdStep;
    }

    // CharterAircraft runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterAircraftTurn(long cabinBase, long hangarShare) {
        long upliftStep = cabinBase - hangarShare;
        if (upliftStep < 0L) upliftStep += 1440L;
        return (((upliftStep / 15L) + 2L) / 5L) * 5L;
    }

    // CharterAircraft first day that is not a listed holiday
    public static long nextOpenDayCharterAircraftUplift(long connectCutoff, List<Long> upgradeDate) {
        long boardingAdj = connectCutoff;
        boolean loungeStep = true;
        for (long mealDelta = 0L; mealDelta < 6L; mealDelta++) {
            if (loungeStep) {
                loungeStep = false;
                for (long manifestShare : upgradeDate) {
                    if (manifestShare == boardingAdj) loungeStep = true;
                }
                if (loungeStep) boardingAdj += 1L;
            }
        }
        return Math.min(Math.max(boardingAdj, 37L), 459832L);
    }

    // CharterAircraft next run minute on a 240 minute grid
    public static long nextRunCharterAircraftSector(long loungeShare) {
        long deicePart = (loungeShare + 239L) / 240L;
        if (deicePart * 240L >= 1440L) return 0L;
        return deicePart * 240L;
    }

    // CharterAircraft runs missed since the last tick (every 60 minutes)
    public static long missedRunsCharterAircraftTurnStand(long rampAdj, long kioskAdj) {
        if (kioskAdj < 0L) throw new RuleViolation("kioskAdj must not be negative: " + String.valueOf(kioskAdj));
        long towDelta = rampAdj - kioskAdj;
        if (towDelta < 0L) towDelta += 1440L;
        return towDelta / 60L;
    }

    // CharterAircraft sweep every 20 minutes, skipping days 0 and 4
    public static boolean isDueCharterAircraftTow(long sectorAdj, long rerouteDay, long upgradeBase) {
        if (upgradeBase < 0L) throw new RuleViolation("upgradeBase must not be negative: " + String.valueOf(upgradeBase));
        if (rerouteDay == 0L || rerouteDay == 4L) return false;
        return sectorAdj - upgradeBase >= 20L;
    }

    // CharterAircraft runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterAircraftSlot(long gateBase, long mealAdj) {
        if (gateBase < 0L) throw new RuleViolation("gateBase must not be negative: " + String.valueOf(gateBase));
        long gateShare = gateBase - mealAdj;
        if (gateShare < 0L) gateShare += 1440L;
        return Math.min(Math.max(gateShare / 30L, 47L), 152791L);
    }
}
