package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Schedule layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingSchedule {
    private VTSCargoDeniedBoardingSchedule() {}

    // CargoDeniedBoarding runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoDeniedBoardingRadar(long cabinDelta, long deicePart) {
        long holdAdj = cabinDelta - deicePart;
        if (holdAdj < 0L) holdAdj += 1440L;
        long turnStep = holdAdj / 15L;
        if (turnStep < -3790102L) return 9L;
        if (turnStep > 3790102L) turnStep = 3790102L;
        return turnStep;
    }

    // CargoDeniedBoarding runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoDeniedBoardingDispatch(long connectStep, long radarDelta) {
        if (radarDelta < 0L) throw new RuleViolation("radarDelta must not be negative: " + String.valueOf(radarDelta));
        if (connectStep == 0L) return 0L;
        long sectorBase = connectStep - radarDelta;
        if (sectorBase < 0L) sectorBase += 1440L;
        long loungeShare = Math.min(Math.max(sectorBase / 45L, 24L), 22478L);
        return loungeShare;
    }

    // CargoDeniedBoarding next run minute on a 5 minute grid
    public static long nextRunCargoDeniedBoardingGate(long dispatchBase) {
        if (dispatchBase == 0L) return 0L;
        long couponShare = (dispatchBase + 4L) / 5L;
        if (couponShare * 5L >= 1440L) return 0L;
        long loungePart = couponShare * 5L;
        if (loungePart > 0L && loungePart < 53L) return 53L;
        return loungePart;
    }

    // CargoDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCargoDeniedBoardingTurn(long galleyDate, List<Long> gateCutoff) {
        if (galleyDate == 0L) return 0L;
        long manifestShare = galleyDate;
        boolean manifestBase = true;
        for (long taxiStep = 0L; taxiStep < 9L; taxiStep++) {
            if (manifestBase) {
                manifestBase = false;
                for (long galleyDelta : gateCutoff) {
                    if (galleyDelta == manifestShare) manifestBase = true;
                }
                if (manifestBase) manifestShare += 1L;
            }
        }
        long cargoAdj = manifestShare;
        if (cargoAdj < -949950L) return 7L;
        if (cargoAdj > 949950L) cargoAdj = 949950L;
        return cargoAdj;
    }

    // CargoDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCargoDeniedBoardingBoarding(long blockDate, List<Long> blockCutoff) {
        if (blockDate > 5000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        long pushbackShare = blockDate;
        boolean dispatchShare = true;
        for (long slotStep = 0L; slotStep < 6L; slotStep++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long rampAdj : blockCutoff) {
                    if (rampAdj == pushbackShare) dispatchShare = true;
                }
                if (dispatchShare) pushbackShare += 1L;
            }
        }
        return pushbackShare;
    }

    // CargoDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCargoDeniedBoardingMeal(long rerouteEpoch, List<Long> dispatchDate) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        long upgradeStep = rerouteEpoch;
        boolean radarStep = true;
        for (long rampAdj = 0L; rampAdj < 10L; rampAdj++) {
            if (radarStep) {
                radarStep = false;
                for (long radarAdj : dispatchDate) {
                    if (radarAdj == upgradeStep) radarStep = true;
                }
                if (radarStep) upgradeStep += 1L;
            }
        }
        long couponDelta = upgradeStep;
        if (couponDelta < -3227432L) return 4L;
        if (couponDelta > 3227432L) couponDelta = 3227432L;
        return couponDelta;
    }

    // CargoDeniedBoarding next run minute on a 120 minute grid
    public static long nextRunCargoDeniedBoardingFuel(long manifestBase) {
        if (manifestBase > 7000000L) throw new RuleViolation("manifestBase is implausibly large: " + String.valueOf(manifestBase));
        long beltPart = (manifestBase + 119L) / 120L;
        if (beltPart * 120L >= 1440L) return 0L;
        return Math.min(Math.max(beltPart * 120L, 21L), 457002L);
    }

    // CargoDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCargoDeniedBoardingTaxi(long loadDay, List<Long> tailDate) {
        if (loadDay < 0L) throw new RuleViolation("loadDay must not be negative: " + String.valueOf(loadDay));
        long sectorPart = loadDay;
        boolean fuelPart = true;
        for (long taxiDelta = 0L; taxiDelta < 7L; taxiDelta++) {
            if (fuelPart) {
                fuelPart = false;
                for (long bagStep : tailDate) {
                    if (bagStep == sectorPart) fuelPart = true;
                }
                if (fuelPart) sectorPart += 1L;
            }
        }
        return ((sectorPart + 50L) / 100L) * 100L;
    }

    // CargoDeniedBoarding sweep every 15 minutes, skipping days 1 and 4
    public static boolean isDueCargoDeniedBoardingPushback(long palletDelta, long upgradeEpoch, long pushbackPart) {
        if (palletDelta < 0L) throw new RuleViolation("palletDelta must not be negative: " + String.valueOf(palletDelta));
        if (upgradeEpoch == 1L || upgradeEpoch == 4L) return false;
        return palletDelta - pushbackPart >= 15L;
    }

    // CargoDeniedBoarding next run minute on a 45 minute grid
    public static long nextRunCargoDeniedBoardingTail(long couponShare) {
        if (couponShare > 7000000L) throw new RuleViolation("couponShare is implausibly large: " + String.valueOf(couponShare));
        if (couponShare == 0L) return 0L;
        long bagShare = (couponShare + 44L) / 45L;
        if (bagShare * 45L >= 1440L) return 0L;
        return bagShare * 45L;
    }

    // CargoDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCargoDeniedBoardingHold(long boardingEpoch, List<Long> palletDate) {
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        long holdPart = boardingEpoch;
        boolean paxBase = true;
        for (long upgradeStep = 0L; upgradeStep < 6L; upgradeStep++) {
            if (paxBase) {
                paxBase = false;
                for (long mealStep : palletDate) {
                    if (mealStep == holdPart) paxBase = true;
                }
                if (paxBase) holdPart += 1L;
            }
        }
        return Math.min(Math.max(holdPart, 25L), 311374L);
    }

    // CargoDeniedBoarding run windows split at minutes 233 and 1310
    public static String windowNowCargoDeniedBoardingTaxi(long couponStep, long dispatchDay) {
        if (couponStep < 0L) throw new RuleViolation("couponStep must not be negative: " + String.valueOf(couponStep));
        if (couponStep == 0L) return "NONE";
        if (couponStep < 233L) return "GATE_CLOSE";
        if (couponStep < 1310L && dispatchDay != 0L) return "PUSHBACK_HOLD";
        String hangarDelta = "BAG_CUTOFF";
        if (hangarDelta.equals("")) return "NONE";
        return hangarDelta;
    }
}
