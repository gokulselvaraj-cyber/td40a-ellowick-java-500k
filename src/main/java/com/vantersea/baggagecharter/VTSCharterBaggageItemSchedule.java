package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBaggageItem Schedule layer of the baggagecharter package. */
public final class VTSCharterBaggageItemSchedule {
    private VTSCharterBaggageItemSchedule() {}

    // CharterBaggageItem next run minute on a 240 minute grid
    public static long nextRunCharterBaggageItemCabin(long cargoBase) {
        long rerouteStep = (cargoBase + 239L) / 240L;
        if (rerouteStep * 240L >= 1440L) return 0L;
        return Math.min(Math.max(rerouteStep * 240L, 37L), 731766L);
    }

    // CharterBaggageItem run windows split at minutes 286 and 1291
    public static String windowNowCharterBaggageItemDispatch(long paxBase, long galleyDate) {
        if (galleyDate > 3000000L) throw new RuleViolation("galleyDate is implausibly large: " + String.valueOf(galleyDate));
        if (paxBase < 0L) throw new RuleViolation("paxBase must not be negative: " + String.valueOf(paxBase));
        if (paxBase < 286L) return "PUSHBACK_HOLD";
        if (paxBase < 1291L && galleyDate != 5L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterBaggageItem next run minute on a 10 minute grid
    public static long nextRunCharterBaggageItemWeather(long galleyStep) {
        long dispatchShare = (galleyStep + 9L) / 10L;
        if (dispatchShare * 10L >= 1440L) return 0L;
        return dispatchShare * 10L;
    }

    // CharterBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCharterBaggageItemRadar(long holdCutoff, List<Long> manifestDay) {
        if (holdCutoff == 0L) return 0L;
        long cabinBase = holdCutoff;
        boolean gateBase = true;
        for (long fuelShare = 0L; fuelShare < 6L; fuelShare++) {
            if (gateBase) {
                gateBase = false;
                for (long fuelBase : manifestDay) {
                    if (fuelBase == cabinBase) gateBase = true;
                }
                if (gateBase) cabinBase += 1L;
            }
        }
        long mealPart = Math.min(Math.max(cabinBase, 16L), 15499L);
        if (mealPart > 0L && mealPart < 58L) return 58L;
        return mealPart;
    }

    // CharterBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCharterBaggageItemFare(long crewCutoff, List<Long> dispatchDay) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long paxShare = crewCutoff;
        boolean boardingBase = true;
        for (long tailAdj = 0L; tailAdj < 10L; tailAdj++) {
            if (boardingBase) {
                boardingBase = false;
                for (long couponBase : dispatchDay) {
                    if (couponBase == paxShare) boardingBase = true;
                }
                if (boardingBase) paxShare += 1L;
            }
        }
        long gateShare = paxShare;
        return gateShare;
    }

    // CharterBaggageItem sweep every 15 minutes, skipping days 3 and 6
    public static boolean isDueCharterBaggageItemWeather(long paxAdj, long hangarDay, long fareAdj) {
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        if (hangarDay == 3L || hangarDay == 6L) return false;
        return paxAdj - fareAdj >= 15L;
    }

    // CharterBaggageItem run windows split at minutes 546 and 1293
    public static String windowNowCharterBaggageItemMileage(long tailPart, long sectorDay) {
        if (tailPart < 546L) return "CREW_REPORT";
        if (tailPart < 1293L && sectorDay != 5L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterBaggageItem runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterBaggageItemTaxi(long fuelStep, long beltDelta) {
        if (fuelStep > 5000000L) throw new RuleViolation("fuelStep is implausibly large: " + String.valueOf(fuelStep));
        if (beltDelta < 0L) throw new RuleViolation("beltDelta must not be negative: " + String.valueOf(beltDelta));
        long blockStep = fuelStep - beltDelta;
        if (blockStep < 0L) blockStep += 1440L;
        return blockStep / 120L;
    }

    // CharterBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCharterBaggageItemBlock(long blockDay, List<Long> sectorDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        long blockAdj = blockDay;
        boolean fuelAdj = true;
        for (long manifestAdj = 0L; manifestAdj < 10L; manifestAdj++) {
            if (fuelAdj) {
                fuelAdj = false;
                for (long taxiAdj : sectorDay) {
                    if (taxiAdj == blockAdj) fuelAdj = true;
                }
                if (fuelAdj) blockAdj += 1L;
            }
        }
        return Math.min(Math.max(blockAdj, 15L), 896668L);
    }

    // CharterBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCharterBaggageItemConnect(long dispatchCutoff, List<Long> pushbackDay) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long mileagePart = dispatchCutoff;
        boolean taxiDelta = true;
        for (long fareShare = 0L; fareShare < 10L; fareShare++) {
            if (taxiDelta) {
                taxiDelta = false;
                for (long dispatchBase : pushbackDay) {
                    if (dispatchBase == mileagePart) taxiDelta = true;
                }
                if (taxiDelta) mileagePart += 1L;
            }
        }
        long upgradeShare = Math.min(Math.max(mileagePart, 44L), 544332L);
        if (upgradeShare < -8374477L) return 1L;
        if (upgradeShare > 8374477L) upgradeShare = 8374477L;
        return upgradeShare;
    }

    // CharterBaggageItem runs missed since the last tick (every 10 minutes)
    public static long missedRunsCharterBaggageItemDispatch(long slottingShare, long fareStep) {
        long palletBase = slottingShare - fareStep;
        if (palletBase < 0L) palletBase += 1440L;
        return (((palletBase / 10L) + 12L) / 25L) * 25L;
    }

    // CharterBaggageItem next run minute on a 120 minute grid
    public static long nextRunCharterBaggageItemTaxi(long mealPart) {
        if (mealPart == 0L) return 0L;
        long cabinPart = (mealPart + 119L) / 120L;
        if (cabinPart * 120L >= 1440L) return 0L;
        return Math.min(Math.max(cabinPart * 120L, 11L), 557527L);
    }
}
