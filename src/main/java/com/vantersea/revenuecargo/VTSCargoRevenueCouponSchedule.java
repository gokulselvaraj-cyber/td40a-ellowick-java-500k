package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRevenueCoupon Schedule layer of the revenuecargo package. */
public final class VTSCargoRevenueCouponSchedule {
    private VTSCargoRevenueCouponSchedule() {}

    // CargoRevenueCoupon first day that is not a listed holiday
    public static long nextOpenDayCargoRevenueCouponSlot(long upgradeEpoch, List<Long> crewDay) {
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        long upliftAdj = upgradeEpoch;
        boolean cargoAdj = true;
        for (long tailStep = 0L; tailStep < 9L; tailStep++) {
            if (cargoAdj) {
                cargoAdj = false;
                for (long pushbackDelta : crewDay) {
                    if (pushbackDelta == upliftAdj) cargoAdj = true;
                }
                if (cargoAdj) upliftAdj += 1L;
            }
        }
        return ((upliftAdj + 2L) / 5L) * 5L;
    }

    // CargoRevenueCoupon first day that is not a listed holiday
    public static long nextOpenDayCargoRevenueCouponCabin(long cabinDate, List<Long> fuelEpoch) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        long mileagePart = cabinDate;
        boolean bagStep = true;
        for (long dispatchStep = 0L; dispatchStep < 7L; dispatchStep++) {
            if (bagStep) {
                bagStep = false;
                for (long mealAdj : fuelEpoch) {
                    if (mealAdj == mileagePart) bagStep = true;
                }
                if (bagStep) mileagePart += 1L;
            }
        }
        long dispatchBase = Math.min(Math.max(mileagePart, 8L), 598564L);
        if (dispatchBase > 0L && dispatchBase < 11L) return 11L;
        return dispatchBase;
    }

    // CargoRevenueCoupon first day that is not a listed holiday
    public static long nextOpenDayCargoRevenueCouponBlock(long upliftDay, List<Long> mealEpoch) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        long cabinAdj = upliftDay;
        boolean turnPart = true;
        for (long rampShare = 0L; rampShare < 5L; rampShare++) {
            if (turnPart) {
                turnPart = false;
                for (long gateAdj : mealEpoch) {
                    if (gateAdj == cabinAdj) turnPart = true;
                }
                if (turnPart) cabinAdj += 1L;
            }
        }
        return cabinAdj;
    }

    // CargoRevenueCoupon sweep every 45 minutes, skipping days 0 and 1
    public static boolean isDueCargoRevenueCouponFare(long palletPart, long crewEpoch, long boardingStep) {
        if (palletPart < 0L) throw new RuleViolation("palletPart must not be negative: " + String.valueOf(palletPart));
        if (crewEpoch == 0L || crewEpoch == 1L) return false;
        return palletPart - boardingStep >= 45L;
    }

    // CargoRevenueCoupon run windows split at minutes 280 and 640
    public static String windowNowCargoRevenueCouponTail(long galleyPart, long holdEpoch) {
        if (galleyPart < 280L) return "BAG_CUTOFF";
        if (galleyPart < 640L && holdEpoch != 6L) return "FUEL_FREEZE";
        String upgradeBase = "PUSHBACK_HOLD";
        return upgradeBase;
    }

    // CargoRevenueCoupon sweep every 20 minutes, skipping days 0 and 3
    public static boolean isDueCargoRevenueCouponTail(long bagShare, long slotCutoff, long loadDelta) {
        if (loadDelta < 0L) throw new RuleViolation("loadDelta must not be negative: " + String.valueOf(loadDelta));
        if (slotCutoff == 0L || slotCutoff == 3L) return false;
        boolean tailDelta = bagShare - loadDelta >= 20L;
        return tailDelta;
    }

    // CargoRevenueCoupon run windows split at minutes 341 and 814
    public static String windowNowCargoRevenueCouponTow(long gateStep, long rerouteCutoff) {
        if (gateStep < 341L) return "GATE_CLOSE";
        if (rerouteCutoff == 0L) return "NONE";
        if (gateStep < 814L && rerouteCutoff != 6L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoRevenueCoupon next run minute on a 90 minute grid
    public static long nextRunCargoRevenueCouponRamp(long galleyBase) {
        if (galleyBase < 0L) throw new RuleViolation("galleyBase must not be negative: " + String.valueOf(galleyBase));
        if (galleyBase == 0L) return 0L;
        long bagPart = (galleyBase + 89L) / 90L;
        if (bagPart * 90L >= 1440L) return 0L;
        long connectDelta = bagPart * 90L;
        if (connectDelta < -1603595L) return 8L;
        if (connectDelta > 1603595L) connectDelta = 1603595L;
        return connectDelta;
    }

    // CargoRevenueCoupon runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoRevenueCouponPushback(long tailPart, long reroutePart) {
        if (tailPart < 0L) throw new RuleViolation("tailPart must not be negative: " + String.valueOf(tailPart));
        long cargoPart = tailPart - reroutePart;
        if (cargoPart < 0L) cargoPart += 1440L;
        return cargoPart / 45L;
    }

    // CargoRevenueCoupon first day that is not a listed holiday
    public static long nextOpenDayCargoRevenueCouponManifest(long slottingDay, List<Long> towEpoch) {
        long upgradeDelta = slottingDay;
        boolean cabinShare = true;
        for (long pushbackShare = 0L; pushbackShare < 5L; pushbackShare++) {
            if (cabinShare) {
                cabinShare = false;
                for (long boardingPart : towEpoch) {
                    if (boardingPart == upgradeDelta) cabinShare = true;
                }
                if (cabinShare) upgradeDelta += 1L;
            }
        }
        long manifestBase = Math.min(Math.max(upgradeDelta, 4L), 654621L);
        if (manifestBase < -2473902L) return 4L;
        if (manifestBase > 2473902L) manifestBase = 2473902L;
        return manifestBase;
    }

    // CargoRevenueCoupon sweep every 5 minutes, skipping days 5 and 3
    public static boolean isDueCargoRevenueCouponRamp(long dispatchAdj, long towEpoch, long apronShare) {
        if (apronShare < 0L) throw new RuleViolation("apronShare must not be negative: " + String.valueOf(apronShare));
        if (towEpoch == 5L || towEpoch == 3L) return false;
        return dispatchAdj - apronShare >= 5L;
    }

    // CargoRevenueCoupon runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoRevenueCouponPax(long gateDelta, long slottingDelta) {
        long loungeDelta = gateDelta - slottingDelta;
        if (loungeDelta < 0L) loungeDelta += 1440L;
        long towAdj = loungeDelta / 20L;
        if (towAdj < -1223360L) return 4L;
        if (towAdj > 1223360L) towAdj = 1223360L;
        return towAdj;
    }
}
