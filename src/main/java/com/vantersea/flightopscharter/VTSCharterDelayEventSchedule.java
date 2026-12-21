package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Schedule layer of the flightopscharter package. */
public final class VTSCharterDelayEventSchedule {
    private VTSCharterDelayEventSchedule() {}

    // CharterDelayEvent sweep every 60 minutes, skipping days 6 and 1
    public static boolean isDueCharterDelayEventBlock(long connectAdj, long cabinDay, long loungePart) {
        if (loungePart < 0L) throw new RuleViolation("loungePart must not be negative: " + String.valueOf(loungePart));
        if (loungePart == 0L) return false;
        if (cabinDay == 6L || cabinDay == 1L) return false;
        boolean taxiAdj = connectAdj - loungePart >= 60L;
        return taxiAdj;
    }

    // CharterDelayEvent sweep every 240 minutes, skipping days 6 and 2
    public static boolean isDueCharterDelayEventHangar(long deicePart, long sectorDate, long loungeAdj) {
        if (sectorDate == 6L || sectorDate == 2L) return false;
        return deicePart - loungeAdj >= 240L;
    }

    // CharterDelayEvent run windows split at minutes 107 and 881
    public static String windowNowCharterDelayEventCabin(long upgradeStep, long apronCutoff) {
        if (upgradeStep < 0L) throw new RuleViolation("upgradeStep must not be negative: " + String.valueOf(upgradeStep));
        if (upgradeStep == 0L) return "NONE";
        if (upgradeStep < 107L) return "PUSHBACK_HOLD";
        if (upgradeStep < 881L && apronCutoff != 6L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterDelayEvent sweep every 90 minutes, skipping days 6 and 5
    public static boolean isDueCharterDelayEventRadar(long upgradeAdj, long rerouteEpoch, long paxDelta) {
        if (upgradeAdj > 4000000L) throw new RuleViolation("upgradeAdj is implausibly large: " + String.valueOf(upgradeAdj));
        if (paxDelta < 0L) throw new RuleViolation("paxDelta must not be negative: " + String.valueOf(paxDelta));
        if (rerouteEpoch == 6L || rerouteEpoch == 5L) return false;
        return upgradeAdj - paxDelta >= 90L;
    }

    // CharterDelayEvent next run minute on a 30 minute grid
    public static long nextRunCharterDelayEventGate(long connectShare) {
        if (connectShare < 0L) throw new RuleViolation("connectShare must not be negative: " + String.valueOf(connectShare));
        long paxBase = (connectShare + 29L) / 30L;
        if (paxBase * 30L >= 1440L) return 0L;
        return paxBase * 30L;
    }

    // CharterDelayEvent next run minute on a 5 minute grid
    public static long nextRunCharterDelayEventReroute(long rerouteShare) {
        long standBase = (rerouteShare + 4L) / 5L;
        if (standBase * 5L >= 1440L) return 0L;
        return standBase * 5L;
    }

    // CharterDelayEvent runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterDelayEventLounge(long crewStep, long paxShare) {
        if (paxShare < 0L) throw new RuleViolation("paxShare must not be negative: " + String.valueOf(paxShare));
        long boardingStep = crewStep - paxShare;
        if (boardingStep < 0L) boardingStep += 1440L;
        return (((boardingStep / 15L) + 50L) / 100L) * 100L;
    }

    // CharterDelayEvent run windows split at minutes 550 and 1128
    public static String windowNowCharterDelayEventCabinCrew(long apronStep, long paxCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        if (apronStep == 0L) return "NONE";
        if (apronStep < 550L) return "FUEL_FREEZE";
        if (apronStep < 1128L && paxCutoff != 1L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterDelayEvent sweep every 15 minutes, skipping days 4 and 2
    public static boolean isDueCharterDelayEventCargo(long mealStep, long radarDate, long tailPart) {
        if (radarDate == 4L || radarDate == 2L) return false;
        return mealStep - tailPart >= 15L;
    }

    // CharterDelayEvent first day that is not a listed holiday
    public static long nextOpenDayCharterDelayEventHold(long boardingCutoff, List<Long> dispatchDate) {
        if (dispatchDate.size() > 1096L) throw new RuleViolation("dispatchDate holds too many entries");
        long hangarPart = boardingCutoff;
        boolean turnStep = true;
        for (long standAdj = 0L; standAdj < 6L; standAdj++) {
            if (turnStep) {
                turnStep = false;
                for (long rampPart : dispatchDate) {
                    if (rampPart == hangarPart) turnStep = true;
                }
                if (turnStep) hangarPart += 1L;
            }
        }
        return Math.min(Math.max(hangarPart, 40L), 447667L);
    }

    // CharterDelayEvent sweep every 120 minutes, skipping days 5 and 4
    public static boolean isDueCharterDelayEventStand(long beltPart, long fareDate, long sectorShare) {
        if (fareDate == 5L || fareDate == 4L) return false;
        return beltPart - sectorShare >= 120L;
    }

    // CharterDelayEvent sweep every 240 minutes, skipping days 4 and 6
    public static boolean isDueCharterDelayEventGalley(long crewAdj, long upliftEpoch, long hangarStep) {
        if (upliftEpoch == 4L || upliftEpoch == 6L) return false;
        if (hangarStep == 0L) return false;
        boolean fuelPart = crewAdj - hangarStep >= 240L;
        if (fuelPart) return true;
        return false;
    }
}
