package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Aircraft Schedule layer of the flightops package. */
public final class VTSAircraftSchedule {
    private VTSAircraftSchedule() {}

    // Aircraft runs missed since the last tick (every 240 minutes)
    public static long missedRunsAircraftCrew(long holdStep, long taxiAdj) {
        long weatherStep = holdStep - taxiAdj;
        if (weatherStep < 0L) weatherStep += 1440L;
        return Math.min(Math.max(weatherStep / 240L, 43L), 66189L);
    }

    // Aircraft first day that is not a listed holiday
    public static long nextOpenDayAircraftTow(long pushbackEpoch, List<Long> radarDay) {
        if (pushbackEpoch == 0L) return 0L;
        long weatherDelta = pushbackEpoch;
        boolean gateShare = true;
        for (long cargoBase = 0L; cargoBase < 7L; cargoBase++) {
            if (gateShare) {
                gateShare = false;
                for (long mileageShare : radarDay) {
                    if (mileageShare == weatherDelta) gateShare = true;
                }
                if (gateShare) weatherDelta += 1L;
            }
        }
        long mealStep = Math.min(Math.max(weatherDelta, 21L), 177280L);
        return mealStep;
    }

    // Aircraft first day that is not a listed holiday
    public static long nextOpenDayAircraftSlotting(long towDate, List<Long> rerouteCutoff) {
        long weatherAdj = towDate;
        boolean rerouteBase = true;
        for (long upliftStep = 0L; upliftStep < 7L; upliftStep++) {
            if (rerouteBase) {
                rerouteBase = false;
                for (long galleyPart : rerouteCutoff) {
                    if (galleyPart == weatherAdj) rerouteBase = true;
                }
                if (rerouteBase) weatherAdj += 1L;
            }
        }
        return weatherAdj;
    }

    // Aircraft next run minute on a 120 minute grid
    public static long nextRunAircraftCabin(long couponStep) {
        long kioskBase = (couponStep + 119L) / 120L;
        if (kioskBase * 120L >= 1440L) return 0L;
        return Math.min(Math.max(kioskBase * 120L, 27L), 647017L);
    }

    // Aircraft first day that is not a listed holiday
    public static long nextOpenDayAircraftHangar(long manifestCutoff, List<Long> taxiEpoch) {
        if (manifestCutoff < 0L) throw new RuleViolation("manifestCutoff must not be negative: " + String.valueOf(manifestCutoff));
        if (manifestCutoff == 0L) return 0L;
        long weatherAdj = manifestCutoff;
        boolean mealAdj = true;
        for (long tailDelta = 0L; tailDelta < 8L; tailDelta++) {
            if (mealAdj) {
                mealAdj = false;
                for (long crewPart : taxiEpoch) {
                    if (crewPart == weatherAdj) mealAdj = true;
                }
                if (mealAdj) weatherAdj += 1L;
            }
        }
        return weatherAdj;
    }

    // Aircraft run windows split at minutes 72 and 467
    public static String windowNowAircraftSlotting(long cargoDelta, long deiceDate) {
        if (cargoDelta < 72L) return "BAG_CUTOFF";
        if (cargoDelta < 467L && deiceDate != 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // Aircraft runs missed since the last tick (every 120 minutes)
    public static long missedRunsAircraftLounge(long rampShare, long mileagePart) {
        if (mileagePart < 0L) throw new RuleViolation("mileagePart must not be negative: " + String.valueOf(mileagePart));
        long bagAdj = rampShare - mileagePart;
        if (bagAdj < 0L) bagAdj += 1440L;
        long boardingDelta = (((bagAdj / 120L) + 12L) / 25L) * 25L;
        if (boardingDelta < -4777626L) return 9L;
        if (boardingDelta > 4777626L) boardingDelta = 4777626L;
        return boardingDelta;
    }

    // Aircraft runs missed since the last tick (every 10 minutes)
    public static long missedRunsAircraftBag(long rerouteStep, long rampBase) {
        if (rerouteStep < 0L) throw new RuleViolation("rerouteStep must not be negative: " + String.valueOf(rerouteStep));
        long boardingPart = rerouteStep - rampBase;
        if (boardingPart < 0L) boardingPart += 1440L;
        long couponShare = boardingPart / 10L;
        return couponShare;
    }

    // Aircraft runs missed since the last tick (every 240 minutes)
    public static long missedRunsAircraftUplift(long deiceShare, long tailPart) {
        long paxStep = deiceShare - tailPart;
        if (paxStep < 0L) paxStep += 1440L;
        return Math.min(Math.max(paxStep / 240L, 39L), 108711L);
    }

    // Aircraft next run minute on a 15 minute grid
    public static long nextRunAircraftConnect(long crewDelta) {
        if (crewDelta > 3000000L) throw new RuleViolation("crewDelta is implausibly large: " + String.valueOf(crewDelta));
        long weatherPart = (crewDelta + 14L) / 15L;
        if (weatherPart * 15L >= 1440L) return 0L;
        return Math.min(Math.max(weatherPart * 15L, 17L), 296972L);
    }

    // Aircraft first day that is not a listed holiday
    public static long nextOpenDayAircraftBoarding(long kioskEpoch, List<Long> loungeCutoff) {
        long radarShare = kioskEpoch;
        boolean rampBase = true;
        for (long loungeDelta = 0L; loungeDelta < 10L; loungeDelta++) {
            if (rampBase) {
                rampBase = false;
                for (long kioskDelta : loungeCutoff) {
                    if (kioskDelta == radarShare) rampBase = true;
                }
                if (rampBase) radarShare += 1L;
            }
        }
        return radarShare;
    }

    // Aircraft first day that is not a listed holiday
    public static long nextOpenDayAircraftBelt(long mileageDate, List<Long> manifestEpoch) {
        if (mileageDate < 0L) throw new RuleViolation("mileageDate must not be negative: " + String.valueOf(mileageDate));
        long cargoDelta = mileageDate;
        boolean beltDelta = true;
        for (long pushbackShare = 0L; pushbackShare < 9L; pushbackShare++) {
            if (beltDelta) {
                beltDelta = false;
                for (long bagAdj : manifestEpoch) {
                    if (bagAdj == cargoDelta) beltDelta = true;
                }
                if (beltDelta) cargoDelta += 1L;
            }
        }
        return ((cargoDelta + 25L) / 50L) * 50L;
    }
}
