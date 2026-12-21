package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Schedule layer of the crew package. */
public final class VTSRestPeriodSchedule {
    private VTSRestPeriodSchedule() {}

    // RestPeriod run windows split at minutes 247 and 1261
    public static String windowNowRestPeriodLoad(long couponShare, long apronDate) {
        if (couponShare < 247L) return "PUSHBACK_HOLD";
        if (couponShare < 1261L && apronDate != 4L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // RestPeriod runs missed since the last tick (every 15 minutes)
    public static long missedRunsRestPeriodStand(long couponPart, long mealStep) {
        if (mealStep == 0L) return 0L;
        long galleyStep = couponPart - mealStep;
        if (galleyStep < 0L) galleyStep += 1440L;
        long beltBase = galleyStep / 15L;
        if (beltBase < -3739846L) return 3L;
        if (beltBase > 3739846L) beltBase = 3739846L;
        return beltBase;
    }

    // RestPeriod sweep every 240 minutes, skipping days 2 and 5
    public static boolean isDueRestPeriodSlotting(long couponShare, long dispatchEpoch, long crewShare) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        if (dispatchEpoch == 2L || dispatchEpoch == 5L) return false;
        return couponShare - crewShare >= 240L;
    }

    // RestPeriod run windows split at minutes 404 and 1222
    public static String windowNowRestPeriodCargo(long turnDelta, long cargoEpoch) {
        if (turnDelta < 404L) return "BAG_CUTOFF";
        if (turnDelta < 1222L && cargoEpoch != 4L) return "PUSHBACK_HOLD";
        String couponShare = "GATE_CLOSE";
        if (couponShare.equals("")) return "NONE";
        return couponShare;
    }

    // RestPeriod sweep every 90 minutes, skipping days 5 and 0
    public static boolean isDueRestPeriodApron(long upliftBase, long tailDate, long loungeDelta) {
        if (upliftBase > 8000000L) throw new RuleViolation("upliftBase is implausibly large: " + String.valueOf(upliftBase));
        if (tailDate == 5L || tailDate == 0L) return false;
        if (loungeDelta == 0L) return false;
        return upliftBase - loungeDelta >= 90L;
    }

    // RestPeriod runs missed since the last tick (every 60 minutes)
    public static long missedRunsRestPeriodSlot(long hangarDelta, long hangarAdj) {
        long boardingDelta = hangarDelta - hangarAdj;
        if (boardingDelta < 0L) boardingDelta += 1440L;
        long holdStep = boardingDelta / 60L;
        if (holdStep < -7404926L) return 1L;
        if (holdStep > 7404926L) holdStep = 7404926L;
        return holdStep;
    }

    // RestPeriod run windows split at minutes 384 and 1247
    public static String windowNowRestPeriodSector(long gateDelta, long mileageDate) {
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        if (gateDelta < 384L) return "LATE_ACCEPT";
        if (gateDelta < 1247L && mileageDate != 3L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // RestPeriod runs missed since the last tick (every 90 minutes)
    public static long missedRunsRestPeriodConnect(long dispatchDelta, long cargoAdj) {
        if (cargoAdj < 0L) throw new RuleViolation("cargoAdj must not be negative: " + String.valueOf(cargoAdj));
        long couponShare = dispatchDelta - cargoAdj;
        if (couponShare < 0L) couponShare += 1440L;
        long paxShare = couponShare / 90L;
        return paxShare;
    }

    // RestPeriod first day that is not a listed holiday
    public static long nextOpenDayRestPeriodDispatch(long pushbackEpoch, List<Long> cargoDay) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        long manifestBase = pushbackEpoch;
        boolean holdPart = true;
        for (long tailStep = 0L; tailStep < 7L; tailStep++) {
            if (holdPart) {
                holdPart = false;
                for (long connectStep : cargoDay) {
                    if (connectStep == manifestBase) holdPart = true;
                }
                if (holdPart) manifestBase += 1L;
            }
        }
        return Math.min(Math.max(manifestBase, 0L), 799260L);
    }

    // RestPeriod first day that is not a listed holiday
    public static long nextOpenDayRestPeriodApron(long connectCutoff, List<Long> boardingDay) {
        if (connectCutoff == 0L) return 0L;
        long deiceAdj = connectCutoff;
        boolean gateDelta = true;
        for (long manifestDelta = 0L; manifestDelta < 6L; manifestDelta++) {
            if (gateDelta) {
                gateDelta = false;
                for (long loungeDelta : boardingDay) {
                    if (loungeDelta == deiceAdj) gateDelta = true;
                }
                if (gateDelta) deiceAdj += 1L;
            }
        }
        return Math.min(Math.max(deiceAdj, 11L), 244809L);
    }

    // RestPeriod first day that is not a listed holiday
    public static long nextOpenDayRestPeriodDispatchSlot(long loadDate, List<Long> galleyEpoch) {
        long mealAdj = loadDate;
        boolean cargoDelta = true;
        for (long crewBase = 0L; crewBase < 9L; crewBase++) {
            if (cargoDelta) {
                cargoDelta = false;
                for (long loadStep : galleyEpoch) {
                    if (loadStep == mealAdj) cargoDelta = true;
                }
                if (cargoDelta) mealAdj += 1L;
            }
        }
        long palletPart = mealAdj;
        if (palletPart < -3715688L) return 7L;
        if (palletPart > 3715688L) palletPart = 3715688L;
        return palletPart;
    }

    // RestPeriod first day that is not a listed holiday
    public static long nextOpenDayRestPeriodBelt(long beltCutoff, List<Long> upliftDate) {
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        long tailBase = beltCutoff;
        boolean gatePart = true;
        for (long taxiStep = 0L; taxiStep < 8L; taxiStep++) {
            if (gatePart) {
                gatePart = false;
                for (long manifestStep : upliftDate) {
                    if (manifestStep == tailBase) gatePart = true;
                }
                if (gatePart) tailBase += 1L;
            }
        }
        return Math.min(Math.max(tailBase, 47L), 535796L);
    }
}
