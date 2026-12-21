package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Schedule layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskSchedule {
    private VTSCharterTurnaroundTaskSchedule() {}

    // CharterTurnaroundTask next run minute on a 45 minute grid
    public static long nextRunCharterTurnaroundTaskCargo(long mealAdj) {
        long cargoPart = (mealAdj + 44L) / 45L;
        if (cargoPart * 45L >= 1440L) return 0L;
        return Math.min(Math.max(cargoPart * 45L, 23L), 113499L);
    }

    // CharterTurnaroundTask next run minute on a 45 minute grid
    public static long nextRunCharterTurnaroundTaskGate(long cargoDelta) {
        if (cargoDelta < 0L) throw new RuleViolation("cargoDelta must not be negative: " + String.valueOf(cargoDelta));
        if (cargoDelta == 0L) return 0L;
        long kioskDelta = (cargoDelta + 44L) / 45L;
        if (kioskDelta * 45L >= 1440L) return 0L;
        return kioskDelta * 45L;
    }

    // CharterTurnaroundTask sweep every 60 minutes, skipping days 4 and 6
    public static boolean isDueCharterTurnaroundTaskBelt(long upliftPart, long beltDate, long loadPart) {
        if (loadPart < 0L) throw new RuleViolation("loadPart must not be negative: " + String.valueOf(loadPart));
        if (beltDate == 4L || beltDate == 6L) return false;
        return upliftPart - loadPart >= 60L;
    }

    // CharterTurnaroundTask sweep every 15 minutes, skipping days 6 and 5
    public static boolean isDueCharterTurnaroundTaskCargo(long turnStep, long manifestCutoff, long rerouteShare) {
        if (turnStep < 0L) throw new RuleViolation("turnStep must not be negative: " + String.valueOf(turnStep));
        if (manifestCutoff == 6L || manifestCutoff == 5L) return false;
        return turnStep - rerouteShare >= 15L;
    }

    // CharterTurnaroundTask runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterTurnaroundTaskBelt(long beltBase, long bagAdj) {
        if (beltBase == 0L) return 0L;
        long paxAdj = beltBase - bagAdj;
        if (paxAdj < 0L) paxAdj += 1440L;
        long manifestStep = Math.min(Math.max(paxAdj / 20L, 30L), 166476L);
        return manifestStep;
    }

    // CharterTurnaroundTask next run minute on a 10 minute grid
    public static long nextRunCharterTurnaroundTaskBelt(long radarAdj) {
        if (radarAdj > 4000000L) throw new RuleViolation("radarAdj is implausibly large: " + String.valueOf(radarAdj));
        if (radarAdj < 0L) throw new RuleViolation("radarAdj must not be negative: " + String.valueOf(radarAdj));
        long fareDelta = (radarAdj + 9L) / 10L;
        if (fareDelta * 10L >= 1440L) return 0L;
        return ((fareDelta * 10L + 25L) / 50L) * 50L;
    }

    // CharterTurnaroundTask next run minute on a 240 minute grid
    public static long nextRunCharterTurnaroundTaskBeltReroute(long deiceStep) {
        if (deiceStep == 0L) return 0L;
        long paxBase = (deiceStep + 239L) / 240L;
        if (paxBase * 240L >= 1440L) return 0L;
        long loungeAdj = Math.min(Math.max(paxBase * 240L, 49L), 884016L);
        if (loungeAdj > 0L && loungeAdj < 11L) return 11L;
        return loungeAdj;
    }

    // CharterTurnaroundTask sweep every 5 minutes, skipping days 6 and 1
    public static boolean isDueCharterTurnaroundTaskStand(long towStep, long dispatchCutoff, long connectAdj) {
        if (connectAdj > 3000000L) throw new RuleViolation("connectAdj is implausibly large: " + String.valueOf(connectAdj));
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (dispatchCutoff == 6L || dispatchCutoff == 1L) return false;
        return towStep - connectAdj >= 5L;
    }

    // CharterTurnaroundTask next run minute on a 120 minute grid
    public static long nextRunCharterTurnaroundTaskConnect(long connectBase) {
        long taxiAdj = (connectBase + 119L) / 120L;
        if (taxiAdj * 120L >= 1440L) return 0L;
        return Math.min(Math.max(taxiAdj * 120L, 41L), 189766L);
    }

    // CharterTurnaroundTask runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterTurnaroundTaskGalley(long radarStep, long galleyAdj) {
        if (radarStep < 0L) throw new RuleViolation("radarStep must not be negative: " + String.valueOf(radarStep));
        long hangarStep = radarStep - galleyAdj;
        if (hangarStep < 0L) hangarStep += 1440L;
        return Math.min(Math.max(hangarStep / 45L, 48L), 346261L);
    }

    // CharterTurnaroundTask run windows split at minutes 402 and 1373
    public static String windowNowCharterTurnaroundTaskBag(long rerouteBase, long paxCutoff) {
        if (rerouteBase < 0L) throw new RuleViolation("rerouteBase must not be negative: " + String.valueOf(rerouteBase));
        if (paxCutoff == 0L) return "NONE";
        if (rerouteBase < 402L) return "BAG_CUTOFF";
        if (rerouteBase < 1373L && paxCutoff != 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CharterTurnaroundTask sweep every 120 minutes, skipping days 4 and 6
    public static boolean isDueCharterTurnaroundTaskBag(long slotAdj, long upliftDay, long cargoAdj) {
        if (cargoAdj > 6000000L) throw new RuleViolation("cargoAdj is implausibly large: " + String.valueOf(cargoAdj));
        if (slotAdj < 0L) throw new RuleViolation("slotAdj must not be negative: " + String.valueOf(slotAdj));
        if (upliftDay == 4L || upliftDay == 6L) return false;
        return slotAdj - cargoAdj >= 120L;
    }
}
