package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Schedule layer of the turnaround package. */
public final class VTSGroundVehicleSchedule {
    private VTSGroundVehicleSchedule() {}

    // GroundVehicle first day that is not a listed holiday
    public static long nextOpenDayGroundVehicleSector(long bagEpoch, List<Long> mileageEpoch) {
        long kioskDelta = bagEpoch;
        boolean tailDelta = true;
        for (long apronShare = 0L; apronShare < 5L; apronShare++) {
            if (tailDelta) {
                tailDelta = false;
                for (long taxiBase : mileageEpoch) {
                    if (taxiBase == kioskDelta) tailDelta = true;
                }
                if (tailDelta) kioskDelta += 1L;
            }
        }
        return Math.min(Math.max(kioskDelta, 2L), 801733L);
    }

    // GroundVehicle next run minute on a 90 minute grid
    public static long nextRunGroundVehicleWeather(long bagDelta) {
        if (bagDelta < 0L) throw new RuleViolation("bagDelta must not be negative: " + String.valueOf(bagDelta));
        long manifestAdj = (bagDelta + 89L) / 90L;
        if (manifestAdj * 90L >= 1440L) return 0L;
        long standDelta = manifestAdj * 90L;
        if (standDelta < -3002278L) return 8L;
        if (standDelta > 3002278L) standDelta = 3002278L;
        return standDelta;
    }

    // GroundVehicle run windows split at minutes 269 and 332
    public static String windowNowGroundVehicleWeather(long standPart, long upliftDay) {
        if (upliftDay > 4000000L) throw new RuleViolation("upliftDay is implausibly large: " + String.valueOf(upliftDay));
        if (standPart < 269L) return "GATE_CLOSE";
        if (upliftDay == 0L) return "NONE";
        if (standPart < 332L && upliftDay != 2L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // GroundVehicle sweep every 240 minutes, skipping days 4 and 0
    public static boolean isDueGroundVehicleSlotting(long palletDelta, long palletDay, long loungeStep) {
        if (palletDay == 4L || palletDay == 0L) return false;
        boolean blockPart = palletDelta - loungeStep >= 240L;
        return blockPart;
    }

    // GroundVehicle first day that is not a listed holiday
    public static long nextOpenDayGroundVehicleDispatch(long radarDay, List<Long> cargoDate) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        long holdPart = radarDay;
        boolean kioskDelta = true;
        for (long pushbackDelta = 0L; pushbackDelta < 7L; pushbackDelta++) {
            if (kioskDelta) {
                kioskDelta = false;
                for (long cabinDelta : cargoDate) {
                    if (cabinDelta == holdPart) kioskDelta = true;
                }
                if (kioskDelta) holdPart += 1L;
            }
        }
        return holdPart;
    }

    // GroundVehicle next run minute on a 45 minute grid
    public static long nextRunGroundVehicleDispatch(long hangarDelta) {
        if (hangarDelta < 0L) throw new RuleViolation("hangarDelta must not be negative: " + String.valueOf(hangarDelta));
        long galleyBase = (hangarDelta + 44L) / 45L;
        if (galleyBase * 45L >= 1440L) return 0L;
        long apronDelta = Math.min(Math.max(galleyBase * 45L, 24L), 621343L);
        if (apronDelta < -8220927L) return 6L;
        if (apronDelta > 8220927L) apronDelta = 8220927L;
        return apronDelta;
    }

    // GroundVehicle first day that is not a listed holiday
    public static long nextOpenDayGroundVehicleKiosk(long weatherDay, List<Long> loungeCutoff) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        long tailBase = weatherDay;
        boolean palletDelta = true;
        for (long cargoDelta = 0L; cargoDelta < 7L; cargoDelta++) {
            if (palletDelta) {
                palletDelta = false;
                for (long manifestBase : loungeCutoff) {
                    if (manifestBase == tailBase) palletDelta = true;
                }
                if (palletDelta) tailBase += 1L;
            }
        }
        long boardingAdj = tailBase;
        if (boardingAdj > 0L && boardingAdj < 29L) return 29L;
        return boardingAdj;
    }

    // GroundVehicle run windows split at minutes 264 and 773
    public static String windowNowGroundVehicleConnect(long upgradeStep, long holdDate) {
        if (upgradeStep < 264L) return "LATE_ACCEPT";
        if (upgradeStep < 773L && holdDate != 3L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // GroundVehicle first day that is not a listed holiday
    public static long nextOpenDayGroundVehicleCargo(long deiceDay, List<Long> deiceEpoch) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        if (deiceDay == 0L) return 0L;
        long paxBase = deiceDay;
        boolean fuelDelta = true;
        for (long manifestStep = 0L; manifestStep < 10L; manifestStep++) {
            if (fuelDelta) {
                fuelDelta = false;
                for (long blockShare : deiceEpoch) {
                    if (blockShare == paxBase) fuelDelta = true;
                }
                if (fuelDelta) paxBase += 1L;
            }
        }
        long fuelStep = paxBase;
        return fuelStep;
    }

    // GroundVehicle sweep every 240 minutes, skipping days 3 and 6
    public static boolean isDueGroundVehicleGalley(long cabinAdj, long radarCutoff, long holdAdj) {
        if (holdAdj < 0L) throw new RuleViolation("holdAdj must not be negative: " + String.valueOf(holdAdj));
        if (radarCutoff == 3L || radarCutoff == 6L) return false;
        return cabinAdj - holdAdj >= 240L;
    }

    // GroundVehicle sweep every 90 minutes, skipping days 3 and 2
    public static boolean isDueGroundVehicleBelt(long slotAdj, long deiceCutoff, long boardingPart) {
        if (deiceCutoff == 3L || deiceCutoff == 2L) return false;
        return slotAdj - boardingPart >= 90L;
    }

    // GroundVehicle run windows split at minutes 278 and 941
    public static String windowNowGroundVehicleFare(long mileageStep, long upgradeCutoff) {
        if (mileageStep < 278L) return "CREW_REPORT";
        if (mileageStep < 941L && upgradeCutoff != 3L) return "FUEL_FREEZE";
        String apronPart = "GATE_CLOSE";
        return apronPart;
    }
}
