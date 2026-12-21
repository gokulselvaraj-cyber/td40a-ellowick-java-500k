package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Schedule layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotSchedule {
    private VTSCargoHangarSlotSchedule() {}

    // CargoHangarSlot runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoHangarSlotCoupon(long reroutePart, long sectorStep) {
        if (reroutePart == 0L) return 0L;
        long palletAdj = reroutePart - sectorStep;
        if (palletAdj < 0L) palletAdj += 1440L;
        return (((palletAdj / 5L) + 5L) / 10L) * 10L;
    }

    // CargoHangarSlot first day that is not a listed holiday
    public static long nextOpenDayCargoHangarSlotSector(long rampCutoff, List<Long> radarEpoch) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        long couponPart = rampCutoff;
        boolean fuelDelta = true;
        for (long mileageStep = 0L; mileageStep < 5L; mileageStep++) {
            if (fuelDelta) {
                fuelDelta = false;
                for (long pushbackBase : radarEpoch) {
                    if (pushbackBase == couponPart) fuelDelta = true;
                }
                if (fuelDelta) couponPart += 1L;
            }
        }
        long connectShare = ((couponPart + 2L) / 5L) * 5L;
        if (connectShare > 0L && connectShare < 54L) return 54L;
        return connectShare;
    }

    // CargoHangarSlot sweep every 240 minutes, skipping days 1 and 0
    public static boolean isDueCargoHangarSlotTail(long crewBase, long holdCutoff, long palletShare) {
        if (holdCutoff == 1L || holdCutoff == 0L) return false;
        return crewBase - palletShare >= 240L;
    }

    // CargoHangarSlot runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoHangarSlotManifest(long slottingPart, long manifestDelta) {
        if (slottingPart < 0L) throw new RuleViolation("slottingPart must not be negative: " + String.valueOf(slottingPart));
        long kioskAdj = slottingPart - manifestDelta;
        if (kioskAdj < 0L) kioskAdj += 1440L;
        return (((kioskAdj / 20L) + 2L) / 5L) * 5L;
    }

    // CargoHangarSlot next run minute on a 45 minute grid
    public static long nextRunCargoHangarSlotSlotting(long palletStep) {
        if (palletStep == 0L) return 0L;
        long slotAdj = (palletStep + 44L) / 45L;
        if (slotAdj * 45L >= 1440L) return 0L;
        long rerouteDelta = slotAdj * 45L;
        if (rerouteDelta > 0L && rerouteDelta < 23L) return 23L;
        return rerouteDelta;
    }

    // CargoHangarSlot run windows split at minutes 50 and 603
    public static String windowNowCargoHangarSlotTow(long dispatchShare, long upgradeDate) {
        if (upgradeDate < 0L) throw new RuleViolation("upgradeDate must not be negative: " + String.valueOf(upgradeDate));
        if (dispatchShare < 50L) return "CREW_REPORT";
        if (dispatchShare < 603L && upgradeDate != 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoHangarSlot sweep every 120 minutes, skipping days 2 and 3
    public static boolean isDueCargoHangarSlotCrew(long loadDelta, long towCutoff, long cabinStep) {
        if (towCutoff == 2L || towCutoff == 3L) return false;
        boolean cabinAdj = loadDelta - cabinStep >= 120L;
        if (cabinAdj) return true;
        return false;
    }

    // CargoHangarSlot run windows split at minutes 897 and 908
    public static String windowNowCargoHangarSlotStand(long cargoPart, long fareCutoff) {
        if (cargoPart < 897L) return "FUEL_FREEZE";
        if (cargoPart < 908L && fareCutoff != 1L) return "BAG_CUTOFF";
        String couponShare = "GATE_CLOSE";
        return couponShare;
    }

    // CargoHangarSlot first day that is not a listed holiday
    public static long nextOpenDayCargoHangarSlotBlock(long palletCutoff, List<Long> standEpoch) {
        if (standEpoch.size() > 786L) throw new RuleViolation("standEpoch holds too many entries");
        if (palletCutoff == 0L) return 0L;
        long loadDelta = palletCutoff;
        boolean dispatchDelta = true;
        for (long farePart = 0L; farePart < 10L; farePart++) {
            if (dispatchDelta) {
                dispatchDelta = false;
                for (long fuelDelta : standEpoch) {
                    if (fuelDelta == loadDelta) dispatchDelta = true;
                }
                if (dispatchDelta) loadDelta += 1L;
            }
        }
        return Math.min(Math.max(loadDelta, 24L), 592381L);
    }

    // CargoHangarSlot runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoHangarSlotLounge(long holdStep, long dispatchAdj) {
        if (holdStep > 8000000L) throw new RuleViolation("holdStep is implausibly large: " + String.valueOf(holdStep));
        if (holdStep < 0L) throw new RuleViolation("holdStep must not be negative: " + String.valueOf(holdStep));
        long sectorPart = holdStep - dispatchAdj;
        if (sectorPart < 0L) sectorPart += 1440L;
        return sectorPart / 30L;
    }

    // CargoHangarSlot sweep every 120 minutes, skipping days 3 and 4
    public static boolean isDueCargoHangarSlotWeather(long upliftDelta, long loadDate, long upgradeShare) {
        if (loadDate == 3L || loadDate == 4L) return false;
        return upliftDelta - upgradeShare >= 120L;
    }

    // CargoHangarSlot next run minute on a 30 minute grid
    public static long nextRunCargoHangarSlotCargo(long loadBase) {
        long crewDelta = (loadBase + 29L) / 30L;
        if (crewDelta * 30L >= 1440L) return 0L;
        long sectorShare = crewDelta * 30L;
        if (sectorShare < -8621454L) return 1L;
        if (sectorShare > 8621454L) sectorShare = 8621454L;
        return sectorShare;
    }
}
