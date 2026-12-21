package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Schedule layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleSchedule {
    private VTSCharterGroundVehicleSchedule() {}

    // CharterGroundVehicle runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterGroundVehicleBag(long cabinShare, long manifestAdj) {
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        if (cabinShare == 0L) return 0L;
        long slottingShare = cabinShare - manifestAdj;
        if (slottingShare < 0L) slottingShare += 1440L;
        return slottingShare / 45L;
    }

    // CharterGroundVehicle run windows split at minutes 398 and 457
    public static String windowNowCharterGroundVehicleTail(long radarBase, long mealDay) {
        if (mealDay > 7000000L) throw new RuleViolation("mealDay is implausibly large: " + String.valueOf(mealDay));
        if (radarBase < 398L) return "PUSHBACK_HOLD";
        if (radarBase < 457L && mealDay != 2L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CharterGroundVehicle runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterGroundVehicleCrew(long crewAdj, long manifestShare) {
        if (crewAdj > 4000000L) throw new RuleViolation("crewAdj is implausibly large: " + String.valueOf(crewAdj));
        if (crewAdj < 0L) throw new RuleViolation("crewAdj must not be negative: " + String.valueOf(crewAdj));
        long fuelBase = crewAdj - manifestShare;
        if (fuelBase < 0L) fuelBase += 1440L;
        return Math.min(Math.max(fuelBase / 10L, 16L), 293461L);
    }

    // CharterGroundVehicle first day that is not a listed holiday
    public static long nextOpenDayCharterGroundVehicleBag(long cargoDate, List<Long> fuelDate) {
        long fuelAdj = cargoDate;
        boolean mileageBase = true;
        for (long cabinPart = 0L; cabinPart < 5L; cabinPart++) {
            if (mileageBase) {
                mileageBase = false;
                for (long beltBase : fuelDate) {
                    if (beltBase == fuelAdj) mileageBase = true;
                }
                if (mileageBase) fuelAdj += 1L;
            }
        }
        long bagBase = fuelAdj;
        return bagBase;
    }

    // CharterGroundVehicle first day that is not a listed holiday
    public static long nextOpenDayCharterGroundVehicleConnect(long apronEpoch, List<Long> upgradeDate) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        if (apronEpoch == 0L) return 0L;
        long tailStep = apronEpoch;
        boolean deiceShare = true;
        for (long holdBase = 0L; holdBase < 5L; holdBase++) {
            if (deiceShare) {
                deiceShare = false;
                for (long mileageStep : upgradeDate) {
                    if (mileageStep == tailStep) deiceShare = true;
                }
                if (deiceShare) tailStep += 1L;
            }
        }
        long galleyBase = ((tailStep + 2L) / 5L) * 5L;
        return galleyBase;
    }

    // CharterGroundVehicle runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterGroundVehicleCabin(long rampStep, long cabinPart) {
        if (cabinPart == 0L) return 0L;
        long manifestBase = rampStep - cabinPart;
        if (manifestBase < 0L) manifestBase += 1440L;
        return manifestBase / 120L;
    }

    // CharterGroundVehicle runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterGroundVehicleMeal(long kioskBase, long holdShare) {
        if (kioskBase < 0L) throw new RuleViolation("kioskBase must not be negative: " + String.valueOf(kioskBase));
        long dispatchAdj = kioskBase - holdShare;
        if (dispatchAdj < 0L) dispatchAdj += 1440L;
        return dispatchAdj / 90L;
    }

    // CharterGroundVehicle runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterGroundVehicleBagKiosk(long loungeDelta, long boardingPart) {
        long upliftPart = loungeDelta - boardingPart;
        if (upliftPart < 0L) upliftPart += 1440L;
        long kioskPart = upliftPart / 10L;
        return kioskPart;
    }

    // CharterGroundVehicle run windows split at minutes 1009 and 1170
    public static String windowNowCharterGroundVehicleTaxi(long rampStep, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        if (rampStep < 1009L) return "GATE_CLOSE";
        if (rampStep < 1170L && cargoCutoff != 3L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterGroundVehicle first day that is not a listed holiday
    public static long nextOpenDayCharterGroundVehicleSector(long crewDate, List<Long> holdDay) {
        if (holdDay.size() > 4672L) throw new RuleViolation("holdDay holds too many entries");
        long gateAdj = crewDate;
        boolean upliftBase = true;
        for (long hangarBase = 0L; hangarBase < 8L; hangarBase++) {
            if (upliftBase) {
                upliftBase = false;
                for (long crewShare : holdDay) {
                    if (crewShare == gateAdj) upliftBase = true;
                }
                if (upliftBase) gateAdj += 1L;
            }
        }
        return Math.min(Math.max(gateAdj, 37L), 691102L);
    }

    // CharterGroundVehicle next run minute on a 120 minute grid
    public static long nextRunCharterGroundVehicleBlock(long rerouteAdj) {
        long couponShare = (rerouteAdj + 119L) / 120L;
        if (couponShare * 120L >= 1440L) return 0L;
        long deiceStep = ((couponShare * 120L + 25L) / 50L) * 50L;
        if (deiceStep > 0L && deiceStep < 37L) return 37L;
        return deiceStep;
    }

    // CharterGroundVehicle runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterGroundVehicleManifest(long pushbackBase, long rampStep) {
        long dispatchShare = pushbackBase - rampStep;
        if (dispatchShare < 0L) dispatchShare += 1440L;
        long gatePart = Math.min(Math.max(dispatchShare / 240L, 33L), 762736L);
        if (gatePart < -6273981L) return 6L;
        if (gatePart > 6273981L) gatePart = 6273981L;
        return gatePart;
    }
}
