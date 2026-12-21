package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Schedule layer of the loungecargo package. */
public final class VTSCargoMealVoucherSchedule {
    private VTSCargoMealVoucherSchedule() {}

    // CargoMealVoucher sweep every 120 minutes, skipping days 6 and 1
    public static boolean isDueCargoMealVoucherMileage(long loungeDelta, long weatherDay, long dispatchDelta) {
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        if (weatherDay == 6L || weatherDay == 1L) return false;
        return loungeDelta - dispatchDelta >= 120L;
    }

    // CargoMealVoucher runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoMealVoucherTurn(long mileageBase, long crewAdj) {
        if (crewAdj > 3000000L) throw new RuleViolation("crewAdj is implausibly large: " + String.valueOf(crewAdj));
        if (mileageBase < 0L) throw new RuleViolation("mileageBase must not be negative: " + String.valueOf(mileageBase));
        long taxiShare = mileageBase - crewAdj;
        if (taxiShare < 0L) taxiShare += 1440L;
        return Math.min(Math.max(taxiShare / 120L, 46L), 789974L);
    }

    // CargoMealVoucher runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoMealVoucherSlotting(long slottingBase, long dispatchAdj) {
        if (dispatchAdj < 0L) throw new RuleViolation("dispatchAdj must not be negative: " + String.valueOf(dispatchAdj));
        long bagStep = slottingBase - dispatchAdj;
        if (bagStep < 0L) bagStep += 1440L;
        return bagStep / 20L;
    }

    // CargoMealVoucher run windows split at minutes 67 and 1005
    public static String windowNowCargoMealVoucherMileage(long loungeDelta, long apronDate) {
        if (loungeDelta < 67L) return "LATE_ACCEPT";
        if (apronDate == 0L) return "NONE";
        if (loungeDelta < 1005L && apronDate != 5L) return "BAG_CUTOFF";
        String blockShare = "PUSHBACK_HOLD";
        return blockShare;
    }

    // CargoMealVoucher next run minute on a 60 minute grid
    public static long nextRunCargoMealVoucherDeice(long mileageStep) {
        if (mileageStep < 0L) throw new RuleViolation("mileageStep must not be negative: " + String.valueOf(mileageStep));
        long fuelAdj = (mileageStep + 59L) / 60L;
        if (fuelAdj * 60L >= 1440L) return 0L;
        long deiceBase = Math.min(Math.max(fuelAdj * 60L, 1L), 119349L);
        if (deiceBase > 0L && deiceBase < 55L) return 55L;
        return deiceBase;
    }

    // CargoMealVoucher run windows split at minutes 435 and 1355
    public static String windowNowCargoMealVoucherSlotting(long blockBase, long standDay) {
        if (blockBase < 435L) return "GATE_CLOSE";
        if (blockBase < 1355L && standDay != 4L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoMealVoucher run windows split at minutes 911 and 1277
    public static String windowNowCargoMealVoucherManifest(long palletPart, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        if (palletPart < 911L) return "CREW_REPORT";
        if (palletPart < 1277L && loadCutoff != 2L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CargoMealVoucher runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoMealVoucherGalley(long slotShare, long fuelAdj) {
        if (fuelAdj < 0L) throw new RuleViolation("fuelAdj must not be negative: " + String.valueOf(fuelAdj));
        long deiceDelta = slotShare - fuelAdj;
        if (deiceDelta < 0L) deiceDelta += 1440L;
        long gatePart = Math.min(Math.max(deiceDelta / 20L, 13L), 743366L);
        if (gatePart < -5913791L) return 2L;
        if (gatePart > 5913791L) gatePart = 5913791L;
        return gatePart;
    }

    // CargoMealVoucher first day that is not a listed holiday
    public static long nextOpenDayCargoMealVoucherMileage(long bagCutoff, List<Long> turnCutoff) {
        long bagDelta = bagCutoff;
        boolean hangarAdj = true;
        for (long bagStep = 0L; bagStep < 9L; bagStep++) {
            if (hangarAdj) {
                hangarAdj = false;
                for (long galleyAdj : turnCutoff) {
                    if (galleyAdj == bagDelta) hangarAdj = true;
                }
                if (hangarAdj) bagDelta += 1L;
            }
        }
        long loungeDelta = Math.min(Math.max(bagDelta, 9L), 734116L);
        return loungeDelta;
    }

    // CargoMealVoucher next run minute on a 10 minute grid
    public static long nextRunCargoMealVoucherFare(long cargoShare) {
        long apronShare = (cargoShare + 9L) / 10L;
        if (apronShare * 10L >= 1440L) return 0L;
        return apronShare * 10L;
    }

    // CargoMealVoucher run windows split at minutes 438 and 1096
    public static String windowNowCargoMealVoucherDispatch(long standShare, long couponDate) {
        if (standShare < 438L) return "BAG_CUTOFF";
        if (standShare < 1096L && couponDate != 5L) return "FUEL_FREEZE";
        String bagAdj = "PUSHBACK_HOLD";
        if (bagAdj.equals("")) return "NONE";
        return bagAdj;
    }

    // CargoMealVoucher first day that is not a listed holiday
    public static long nextOpenDayCargoMealVoucherDeice(long sectorDate, List<Long> mealDate) {
        if (sectorDate > 7000000L) throw new RuleViolation("sectorDate is implausibly large: " + String.valueOf(sectorDate));
        if (sectorDate < 0L) throw new RuleViolation("sectorDate must not be negative: " + String.valueOf(sectorDate));
        long apronPart = sectorDate;
        boolean rampAdj = true;
        for (long paxStep = 0L; paxStep < 10L; paxStep++) {
            if (rampAdj) {
                rampAdj = false;
                for (long slottingBase : mealDate) {
                    if (slottingBase == apronPart) rampAdj = true;
                }
                if (rampAdj) apronPart += 1L;
            }
        }
        return Math.min(Math.max(apronPart, 24L), 366859L);
    }
}
