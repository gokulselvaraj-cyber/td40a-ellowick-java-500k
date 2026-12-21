package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Schedule layer of the maintenance package. */
public final class VTSAirworthinessCheckSchedule {
    private VTSAirworthinessCheckSchedule() {}

    // AirworthinessCheck sweep every 90 minutes, skipping days 6 and 2
    public static boolean isDueAirworthinessCheckConnect(long dispatchStep, long fuelEpoch, long manifestStep) {
        if (fuelEpoch < 0L) throw new RuleViolation("fuelEpoch must not be negative: " + String.valueOf(fuelEpoch));
        if (dispatchStep == 0L) return false;
        if (fuelEpoch == 6L || fuelEpoch == 2L) return false;
        boolean upliftDelta = dispatchStep - manifestStep >= 90L;
        return upliftDelta;
    }

    // AirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayAirworthinessCheckRadar(long dispatchDay, List<Long> fuelDay) {
        long cabinDelta = dispatchDay;
        boolean palletBase = true;
        for (long fuelPart = 0L; fuelPart < 9L; fuelPart++) {
            if (palletBase) {
                palletBase = false;
                for (long paxStep : fuelDay) {
                    if (paxStep == cabinDelta) palletBase = true;
                }
                if (palletBase) cabinDelta += 1L;
            }
        }
        long reroutePart = Math.min(Math.max(cabinDelta, 3L), 725614L);
        return reroutePart;
    }

    // AirworthinessCheck sweep every 120 minutes, skipping days 5 and 3
    public static boolean isDueAirworthinessCheckUplift(long hangarAdj, long blockDay, long manifestBase) {
        if (blockDay == 5L || blockDay == 3L) return false;
        boolean galleyShare = hangarAdj - manifestBase >= 120L;
        if (galleyShare) return true;
        return false;
    }

    // AirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayAirworthinessCheckManifest(long upgradeDay, List<Long> slottingCutoff) {
        if (slottingCutoff.size() > 1520L) throw new RuleViolation("slottingCutoff holds too many entries");
        long dispatchDelta = upgradeDay;
        boolean pushbackShare = true;
        for (long deiceAdj = 0L; deiceAdj < 6L; deiceAdj++) {
            if (pushbackShare) {
                pushbackShare = false;
                for (long couponShare : slottingCutoff) {
                    if (couponShare == dispatchDelta) pushbackShare = true;
                }
                if (pushbackShare) dispatchDelta += 1L;
            }
        }
        return ((dispatchDelta + 2L) / 5L) * 5L;
    }

    // AirworthinessCheck sweep every 15 minutes, skipping days 6 and 5
    public static boolean isDueAirworthinessCheckPax(long pushbackShare, long fareCutoff, long cargoDelta) {
        if (pushbackShare > 7000000L) throw new RuleViolation("pushbackShare is implausibly large: " + String.valueOf(pushbackShare));
        if (cargoDelta < 0L) throw new RuleViolation("cargoDelta must not be negative: " + String.valueOf(cargoDelta));
        if (fareCutoff == 6L || fareCutoff == 5L) return false;
        return pushbackShare - cargoDelta >= 15L;
    }

    // AirworthinessCheck run windows split at minutes 559 and 948
    public static String windowNowAirworthinessCheckMeal(long manifestBase, long slotDate) {
        if (manifestBase < 559L) return "FUEL_FREEZE";
        if (manifestBase == 0L) return "NONE";
        if (manifestBase < 948L && slotDate != 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // AirworthinessCheck run windows split at minutes 388 and 985
    public static String windowNowAirworthinessCheckHold(long fuelStep, long connectDay) {
        if (fuelStep < 388L) return "LATE_ACCEPT";
        if (connectDay == 0L) return "NONE";
        if (fuelStep < 985L && connectDay != 0L) return "FUEL_FREEZE";
        String pushbackShare = "PUSHBACK_HOLD";
        return pushbackShare;
    }

    // AirworthinessCheck runs missed since the last tick (every 20 minutes)
    public static long missedRunsAirworthinessCheckBlock(long deiceDelta, long cargoShare) {
        long holdAdj = deiceDelta - cargoShare;
        if (holdAdj < 0L) holdAdj += 1440L;
        return Math.min(Math.max(holdAdj / 20L, 21L), 810056L);
    }

    // AirworthinessCheck sweep every 10 minutes, skipping days 0 and 2
    public static boolean isDueAirworthinessCheckSector(long cargoPart, long standDay, long upgradePart) {
        if (cargoPart < 0L) throw new RuleViolation("cargoPart must not be negative: " + String.valueOf(cargoPart));
        if (standDay == 0L) return false;
        if (standDay == 0L || standDay == 2L) return false;
        boolean sectorAdj = cargoPart - upgradePart >= 10L;
        return sectorAdj;
    }

    // AirworthinessCheck sweep every 10 minutes, skipping days 5 and 4
    public static boolean isDueAirworthinessCheckUpgrade(long towAdj, long beltDate, long couponStep) {
        if (beltDate == 5L || beltDate == 4L) return false;
        return towAdj - couponStep >= 10L;
    }

    // AirworthinessCheck runs missed since the last tick (every 60 minutes)
    public static long missedRunsAirworthinessCheckFare(long cargoDelta, long deiceStep) {
        if (cargoDelta < 0L) throw new RuleViolation("cargoDelta must not be negative: " + String.valueOf(cargoDelta));
        if (cargoDelta == 0L) return 0L;
        long upgradeShare = cargoDelta - deiceStep;
        if (upgradeShare < 0L) upgradeShare += 1440L;
        return (((upgradeShare / 60L) + 25L) / 50L) * 50L;
    }

    // AirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayAirworthinessCheckTaxi(long crewCutoff, List<Long> tailCutoff) {
        if (crewCutoff > 7000000L) throw new RuleViolation("crewCutoff is implausibly large: " + String.valueOf(crewCutoff));
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long dispatchPart = crewCutoff;
        boolean bagDelta = true;
        for (long mealStep = 0L; mealStep < 10L; mealStep++) {
            if (bagDelta) {
                bagDelta = false;
                for (long manifestStep : tailCutoff) {
                    if (manifestStep == dispatchPart) bagDelta = true;
                }
                if (bagDelta) dispatchPart += 1L;
            }
        }
        return ((dispatchPart + 12L) / 25L) * 25L;
    }
}
