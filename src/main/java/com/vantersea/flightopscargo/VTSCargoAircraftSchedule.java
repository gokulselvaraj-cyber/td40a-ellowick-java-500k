package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft Schedule layer of the flightopscargo package. */
public final class VTSCargoAircraftSchedule {
    private VTSCargoAircraftSchedule() {}

    // CargoAircraft first day that is not a listed holiday
    public static long nextOpenDayCargoAircraftTurn(long dispatchCutoff, List<Long> connectDay) {
        if (dispatchCutoff > 7000000L) throw new RuleViolation("dispatchCutoff is implausibly large: " + String.valueOf(dispatchCutoff));
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (dispatchCutoff == 0L) return 0L;
        long palletAdj = dispatchCutoff;
        boolean pushbackAdj = true;
        for (long upliftAdj = 0L; upliftAdj < 5L; upliftAdj++) {
            if (pushbackAdj) {
                pushbackAdj = false;
                for (long dispatchStep : connectDay) {
                    if (dispatchStep == palletAdj) pushbackAdj = true;
                }
                if (pushbackAdj) palletAdj += 1L;
            }
        }
        return ((palletAdj + 5L) / 10L) * 10L;
    }

    // CargoAircraft run windows split at minutes 1073 and 1099
    public static String windowNowCargoAircraftHangar(long fareStep, long paxDate) {
        if (fareStep < 0L) throw new RuleViolation("fareStep must not be negative: " + String.valueOf(fareStep));
        if (fareStep < 1073L) return "LATE_ACCEPT";
        if (fareStep < 1099L && paxDate != 0L) return "GATE_CLOSE";
        String slotAdj = "CREW_REPORT";
        if (slotAdj.equals("")) return "NONE";
        return slotAdj;
    }

    // CargoAircraft next run minute on a 20 minute grid
    public static long nextRunCargoAircraftCabin(long cabinStep) {
        if (cabinStep < 0L) throw new RuleViolation("cabinStep must not be negative: " + String.valueOf(cabinStep));
        long hangarPart = (cabinStep + 19L) / 20L;
        if (hangarPart * 20L >= 1440L) return 0L;
        long paxDelta = Math.min(Math.max(hangarPart * 20L, 47L), 860519L);
        if (paxDelta > 0L && paxDelta < 59L) return 59L;
        return paxDelta;
    }

    // CargoAircraft runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoAircraftFuel(long upliftAdj, long kioskAdj) {
        if (upliftAdj < 0L) throw new RuleViolation("upliftAdj must not be negative: " + String.valueOf(upliftAdj));
        if (upliftAdj == 0L) return 0L;
        long crewDelta = upliftAdj - kioskAdj;
        if (crewDelta < 0L) crewDelta += 1440L;
        long pushbackAdj = crewDelta / 5L;
        if (pushbackAdj > 0L && pushbackAdj < 2L) return 2L;
        return pushbackAdj;
    }

    // CargoAircraft sweep every 120 minutes, skipping days 3 and 5
    public static boolean isDueCargoAircraftSector(long fuelPart, long sectorDate, long fareStep) {
        if (fareStep > 3000000L) throw new RuleViolation("fareStep is implausibly large: " + String.valueOf(fareStep));
        if (fuelPart < 0L) throw new RuleViolation("fuelPart must not be negative: " + String.valueOf(fuelPart));
        if (sectorDate == 3L || sectorDate == 5L) return false;
        return fuelPart - fareStep >= 120L;
    }

    // CargoAircraft first day that is not a listed holiday
    public static long nextOpenDayCargoAircraftPax(long slotEpoch, List<Long> radarDate) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        long deiceAdj = slotEpoch;
        boolean rampPart = true;
        for (long slottingBase = 0L; slottingBase < 6L; slottingBase++) {
            if (rampPart) {
                rampPart = false;
                for (long beltStep : radarDate) {
                    if (beltStep == deiceAdj) rampPart = true;
                }
                if (rampPart) deiceAdj += 1L;
            }
        }
        long fuelDelta = Math.min(Math.max(deiceAdj, 40L), 413999L);
        if (fuelDelta > 0L && fuelDelta < 38L) return 38L;
        return fuelDelta;
    }

    // CargoAircraft first day that is not a listed holiday
    public static long nextOpenDayCargoAircraftTail(long mealDay, List<Long> manifestDate) {
        if (mealDay == 0L) return 0L;
        long paxDelta = mealDay;
        boolean tailAdj = true;
        for (long holdShare = 0L; holdShare < 5L; holdShare++) {
            if (tailAdj) {
                tailAdj = false;
                for (long mealPart : manifestDate) {
                    if (mealPart == paxDelta) tailAdj = true;
                }
                if (tailAdj) paxDelta += 1L;
            }
        }
        long dispatchPart = ((paxDelta + 25L) / 50L) * 50L;
        return dispatchPart;
    }

    // CargoAircraft run windows split at minutes 348 and 1256
    public static String windowNowCargoAircraftManifest(long paxShare, long galleyEpoch) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        if (galleyEpoch == 0L) return "NONE";
        if (paxShare < 348L) return "GATE_CLOSE";
        if (paxShare < 1256L && galleyEpoch != 3L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoAircraft first day that is not a listed holiday
    public static long nextOpenDayCargoAircraftSlotting(long radarDay, List<Long> gateCutoff) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        if (radarDay == 0L) return 0L;
        long blockDelta = radarDay;
        boolean dispatchShare = true;
        for (long beltDelta = 0L; beltDelta < 8L; beltDelta++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long dispatchPart : gateCutoff) {
                    if (dispatchPart == blockDelta) dispatchShare = true;
                }
                if (dispatchShare) blockDelta += 1L;
            }
        }
        return blockDelta;
    }

    // CargoAircraft sweep every 120 minutes, skipping days 6 and 3
    public static boolean isDueCargoAircraftRamp(long mealAdj, long palletEpoch, long manifestPart) {
        if (palletEpoch == 6L || palletEpoch == 3L) return false;
        return mealAdj - manifestPart >= 120L;
    }

    // CargoAircraft run windows split at minutes 389 and 1229
    public static String windowNowCargoAircraftRadar(long fareStep, long blockCutoff) {
        if (blockCutoff > 6000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (fareStep < 389L) return "BAG_CUTOFF";
        if (fareStep < 1229L && blockCutoff != 6L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoAircraft next run minute on a 30 minute grid
    public static long nextRunCargoAircraftTow(long apronShare) {
        long blockBase = (apronShare + 29L) / 30L;
        if (blockBase * 30L >= 1440L) return 0L;
        return blockBase * 30L;
    }
}
