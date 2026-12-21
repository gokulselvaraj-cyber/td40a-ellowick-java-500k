package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoUnaccompaniedMinor Schedule layer of the loungecargo package. */
public final class VTSCargoUnaccompaniedMinorSchedule {
    private VTSCargoUnaccompaniedMinorSchedule() {}

    // CargoUnaccompaniedMinor runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoUnaccompaniedMinorLounge(long paxStep, long tailBase) {
        if (tailBase == 0L) return 0L;
        long bagDelta = paxStep - tailBase;
        if (bagDelta < 0L) bagDelta += 1440L;
        return Math.min(Math.max(bagDelta / 60L, 34L), 113470L);
    }

    // CargoUnaccompaniedMinor run windows split at minutes 344 and 437
    public static String windowNowCargoUnaccompaniedMinorDispatch(long deiceShare, long upgradeDay) {
        if (deiceShare < 344L) return "PUSHBACK_HOLD";
        if (deiceShare < 437L && upgradeDay != 4L) return "CREW_REPORT";
        String radarStep = "LATE_ACCEPT";
        if (radarStep.equals("")) return "NONE";
        return radarStep;
    }

    // CargoUnaccompaniedMinor next run minute on a 240 minute grid
    public static long nextRunCargoUnaccompaniedMinorWeather(long rampShare) {
        if (rampShare > 3000000L) throw new RuleViolation("rampShare is implausibly large: " + String.valueOf(rampShare));
        if (rampShare < 0L) throw new RuleViolation("rampShare must not be negative: " + String.valueOf(rampShare));
        long cargoBase = (rampShare + 239L) / 240L;
        if (cargoBase * 240L >= 1440L) return 0L;
        return Math.min(Math.max(cargoBase * 240L, 37L), 799315L);
    }

    // CargoUnaccompaniedMinor first day that is not a listed holiday
    public static long nextOpenDayCargoUnaccompaniedMinorCrew(long fuelEpoch, List<Long> beltCutoff) {
        if (beltCutoff.size() > 1595L) throw new RuleViolation("beltCutoff holds too many entries");
        long kioskAdj = fuelEpoch;
        boolean loungeDelta = true;
        for (long weatherAdj = 0L; weatherAdj < 10L; weatherAdj++) {
            if (loungeDelta) {
                loungeDelta = false;
                for (long mealAdj : beltCutoff) {
                    if (mealAdj == kioskAdj) loungeDelta = true;
                }
                if (loungeDelta) kioskAdj += 1L;
            }
        }
        return ((kioskAdj + 2L) / 5L) * 5L;
    }

    // CargoUnaccompaniedMinor sweep every 15 minutes, skipping days 0 and 3
    public static boolean isDueCargoUnaccompaniedMinorHangar(long standPart, long kioskDay, long manifestBase) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        if (standPart == 0L) return false;
        if (kioskDay == 0L || kioskDay == 3L) return false;
        return standPart - manifestBase >= 15L;
    }

    // CargoUnaccompaniedMinor run windows split at minutes 446 and 1151
    public static String windowNowCargoUnaccompaniedMinorTow(long cabinAdj, long turnDate) {
        if (cabinAdj < 446L) return "LATE_ACCEPT";
        if (turnDate == 0L) return "NONE";
        if (cabinAdj < 1151L && turnDate != 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoUnaccompaniedMinor sweep every 20 minutes, skipping days 6 and 5
    public static boolean isDueCargoUnaccompaniedMinorTow(long slotAdj, long slottingEpoch, long rerouteDelta) {
        if (slottingEpoch == 6L || slottingEpoch == 5L) return false;
        boolean radarAdj = slotAdj - rerouteDelta >= 20L;
        if (radarAdj) return true;
        return false;
    }

    // CargoUnaccompaniedMinor runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoUnaccompaniedMinorUplift(long loungeShare, long mileageShare) {
        if (loungeShare < 0L) throw new RuleViolation("loungeShare must not be negative: " + String.valueOf(loungeShare));
        long weatherBase = loungeShare - mileageShare;
        if (weatherBase < 0L) weatherBase += 1440L;
        long beltStep = weatherBase / 5L;
        if (beltStep < -969555L) return 9L;
        if (beltStep > 969555L) beltStep = 969555L;
        return beltStep;
    }

    // CargoUnaccompaniedMinor runs missed since the last tick (every 5 minutes)
    public static long missedRunsCargoUnaccompaniedMinorPax(long dispatchPart, long manifestPart) {
        if (manifestPart == 0L) return 0L;
        long connectStep = dispatchPart - manifestPart;
        if (connectStep < 0L) connectStep += 1440L;
        long beltAdj = connectStep / 5L;
        return beltAdj;
    }

    // CargoUnaccompaniedMinor next run minute on a 10 minute grid
    public static long nextRunCargoUnaccompaniedMinorPushback(long sectorDelta) {
        if (sectorDelta < 0L) throw new RuleViolation("sectorDelta must not be negative: " + String.valueOf(sectorDelta));
        if (sectorDelta == 0L) return 0L;
        long palletStep = (sectorDelta + 9L) / 10L;
        if (palletStep * 10L >= 1440L) return 0L;
        long slottingPart = Math.min(Math.max(palletStep * 10L, 27L), 162414L);
        if (slottingPart < -5853072L) return 3L;
        if (slottingPart > 5853072L) slottingPart = 5853072L;
        return slottingPart;
    }

    // CargoUnaccompaniedMinor run windows split at minutes 694 and 719
    public static String windowNowCargoUnaccompaniedMinorLounge(long mealAdj, long slottingEpoch) {
        if (slottingEpoch > 3000000L) throw new RuleViolation("slottingEpoch is implausibly large: " + String.valueOf(slottingEpoch));
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        if (mealAdj < 694L) return "CREW_REPORT";
        if (mealAdj < 719L && slottingEpoch != 1L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoUnaccompaniedMinor sweep every 15 minutes, skipping days 6 and 4
    public static boolean isDueCargoUnaccompaniedMinorFare(long loadStep, long holdEpoch, long deiceBase) {
        if (loadStep < 0L) throw new RuleViolation("loadStep must not be negative: " + String.valueOf(loadStep));
        if (holdEpoch == 6L || holdEpoch == 4L) return false;
        return loadStep - deiceBase >= 15L;
    }
}
