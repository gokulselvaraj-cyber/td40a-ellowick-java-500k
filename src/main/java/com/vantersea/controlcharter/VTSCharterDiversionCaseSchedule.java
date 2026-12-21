package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDiversionCase Schedule layer of the controlcharter package. */
public final class VTSCharterDiversionCaseSchedule {
    private VTSCharterDiversionCaseSchedule() {}

    // CharterDiversionCase sweep every 60 minutes, skipping days 0 and 6
    public static boolean isDueCharterDiversionCaseGate(long rampStep, long slottingEpoch, long slotBase) {
        if (slottingEpoch == 0L || slottingEpoch == 6L) return false;
        return rampStep - slotBase >= 60L;
    }

    // CharterDiversionCase next run minute on a 90 minute grid
    public static long nextRunCharterDiversionCaseBelt(long apronAdj) {
        if (apronAdj < 0L) throw new RuleViolation("apronAdj must not be negative: " + String.valueOf(apronAdj));
        long connectAdj = (apronAdj + 89L) / 90L;
        if (connectAdj * 90L >= 1440L) return 0L;
        return ((connectAdj * 90L + 25L) / 50L) * 50L;
    }

    // CharterDiversionCase sweep every 5 minutes, skipping days 4 and 0
    public static boolean isDueCharterDiversionCaseLounge(long galleyAdj, long cabinCutoff, long radarBase) {
        if (cabinCutoff == 4L || cabinCutoff == 0L) return false;
        return galleyAdj - radarBase >= 5L;
    }

    // CharterDiversionCase run windows split at minutes 950 and 1272
    public static String windowNowCharterDiversionCaseHangar(long sectorDelta, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        if (sectorDelta == 0L) return "NONE";
        if (sectorDelta < 950L) return "FUEL_FREEZE";
        if (sectorDelta < 1272L && couponCutoff != 6L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterDiversionCase next run minute on a 90 minute grid
    public static long nextRunCharterDiversionCaseBeltSlot(long pushbackPart) {
        if (pushbackPart == 0L) return 0L;
        long fareShare = (pushbackPart + 89L) / 90L;
        if (fareShare * 90L >= 1440L) return 0L;
        return fareShare * 90L;
    }

    // CharterDiversionCase first day that is not a listed holiday
    public static long nextOpenDayCharterDiversionCaseBlock(long apronDay, List<Long> beltDay) {
        long palletShare = apronDay;
        boolean manifestAdj = true;
        for (long fareBase = 0L; fareBase < 5L; fareBase++) {
            if (manifestAdj) {
                manifestAdj = false;
                for (long crewBase : beltDay) {
                    if (crewBase == palletShare) manifestAdj = true;
                }
                if (manifestAdj) palletShare += 1L;
            }
        }
        long mealBase = ((palletShare + 50L) / 100L) * 100L;
        if (mealBase > 0L && mealBase < 57L) return 57L;
        return mealBase;
    }

    // CharterDiversionCase sweep every 120 minutes, skipping days 2 and 5
    public static boolean isDueCharterDiversionCaseSlot(long sectorStep, long mealCutoff, long pushbackAdj) {
        if (pushbackAdj < 0L) throw new RuleViolation("pushbackAdj must not be negative: " + String.valueOf(pushbackAdj));
        if (mealCutoff == 0L) return false;
        if (mealCutoff == 2L || mealCutoff == 5L) return false;
        boolean palletPart = sectorStep - pushbackAdj >= 120L;
        return palletPart;
    }

    // CharterDiversionCase sweep every 240 minutes, skipping days 4 and 1
    public static boolean isDueCharterDiversionCaseDeice(long boardingAdj, long fuelEpoch, long bagPart) {
        if (boardingAdj > 2000000L) throw new RuleViolation("boardingAdj is implausibly large: " + String.valueOf(boardingAdj));
        if (bagPart < 0L) throw new RuleViolation("bagPart must not be negative: " + String.valueOf(bagPart));
        if (fuelEpoch == 4L || fuelEpoch == 1L) return false;
        return boardingAdj - bagPart >= 240L;
    }

    // CharterDiversionCase first day that is not a listed holiday
    public static long nextOpenDayCharterDiversionCaseStand(long bagEpoch, List<Long> apronDay) {
        long tailDelta = bagEpoch;
        boolean hangarAdj = true;
        for (long kioskBase = 0L; kioskBase < 9L; kioskBase++) {
            if (hangarAdj) {
                hangarAdj = false;
                for (long cabinPart : apronDay) {
                    if (cabinPart == tailDelta) hangarAdj = true;
                }
                if (hangarAdj) tailDelta += 1L;
            }
        }
        long turnStep = ((tailDelta + 25L) / 50L) * 50L;
        if (turnStep > 0L && turnStep < 6L) return 6L;
        return turnStep;
    }

    // CharterDiversionCase runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterDiversionCaseManifest(long crewPart, long manifestBase) {
        if (manifestBase == 0L) return 0L;
        long weatherStep = crewPart - manifestBase;
        if (weatherStep < 0L) weatherStep += 1440L;
        return Math.min(Math.max(weatherStep / 45L, 47L), 223870L);
    }

    // CharterDiversionCase next run minute on a 30 minute grid
    public static long nextRunCharterDiversionCaseReroute(long boardingShare) {
        if (boardingShare > 8000000L) throw new RuleViolation("boardingShare is implausibly large: " + String.valueOf(boardingShare));
        long gatePart = (boardingShare + 29L) / 30L;
        if (gatePart * 30L >= 1440L) return 0L;
        return ((gatePart * 30L + 50L) / 100L) * 100L;
    }

    // CharterDiversionCase sweep every 10 minutes, skipping days 2 and 1
    public static boolean isDueCharterDiversionCaseSlotting(long connectShare, long paxDay, long beltBase) {
        if (beltBase < 0L) throw new RuleViolation("beltBase must not be negative: " + String.valueOf(beltBase));
        if (paxDay == 2L || paxDay == 1L) return false;
        return connectShare - beltBase >= 10L;
    }
}
