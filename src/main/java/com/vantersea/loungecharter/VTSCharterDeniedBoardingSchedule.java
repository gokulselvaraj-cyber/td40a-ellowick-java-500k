package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Schedule layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingSchedule {
    private VTSCharterDeniedBoardingSchedule() {}

    // CharterDeniedBoarding next run minute on a 120 minute grid
    public static long nextRunCharterDeniedBoardingFuel(long apronPart) {
        if (apronPart == 0L) return 0L;
        long palletBase = (apronPart + 119L) / 120L;
        if (palletBase * 120L >= 1440L) return 0L;
        long mileageShare = ((palletBase * 120L + 2L) / 5L) * 5L;
        if (mileageShare > 0L && mileageShare < 3L) return 3L;
        return mileageShare;
    }

    // CharterDeniedBoarding runs missed since the last tick (every 120 minutes)
    public static long missedRunsCharterDeniedBoardingPushback(long crewBase, long mileageStep) {
        long paxBase = crewBase - mileageStep;
        if (paxBase < 0L) paxBase += 1440L;
        return Math.min(Math.max(paxBase / 120L, 29L), 780968L);
    }

    // CharterDeniedBoarding sweep every 15 minutes, skipping days 3 and 0
    public static boolean isDueCharterDeniedBoardingMileage(long rampShare, long towDate, long paxStep) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        if (towDate == 3L || towDate == 0L) return false;
        return rampShare - paxStep >= 15L;
    }

    // CharterDeniedBoarding run windows split at minutes 271 and 741
    public static String windowNowCharterDeniedBoardingMeal(long mileagePart, long hangarDate) {
        if (mileagePart < 271L) return "FUEL_FREEZE";
        if (mileagePart < 741L && hangarDate != 2L) return "GATE_CLOSE";
        String galleyShare = "BAG_CUTOFF";
        return galleyShare;
    }

    // CharterDeniedBoarding run windows split at minutes 677 and 1207
    public static String windowNowCharterDeniedBoardingMileage(long deiceAdj, long fuelDay) {
        if (deiceAdj < 0L) throw new RuleViolation("deiceAdj must not be negative: " + String.valueOf(deiceAdj));
        if (deiceAdj == 0L) return "NONE";
        if (deiceAdj < 677L) return "LATE_ACCEPT";
        if (deiceAdj < 1207L && fuelDay != 3L) return "PUSHBACK_HOLD";
        String bagStep = "BAG_CUTOFF";
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // CharterDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCharterDeniedBoardingBag(long cabinCutoff, List<Long> loadDate) {
        if (cabinCutoff == 0L) return 0L;
        long crewBase = cabinCutoff;
        boolean beltDelta = true;
        for (long holdShare = 0L; holdShare < 8L; holdShare++) {
            if (beltDelta) {
                beltDelta = false;
                for (long upgradeAdj : loadDate) {
                    if (upgradeAdj == crewBase) beltDelta = true;
                }
                if (beltDelta) crewBase += 1L;
            }
        }
        return Math.min(Math.max(crewBase, 41L), 617068L);
    }

    // CharterDeniedBoarding first day that is not a listed holiday
    public static long nextOpenDayCharterDeniedBoardingDispatch(long galleyDate, List<Long> slottingEpoch) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        long mileagePart = galleyDate;
        boolean deiceStep = true;
        for (long boardingDelta = 0L; boardingDelta < 7L; boardingDelta++) {
            if (deiceStep) {
                deiceStep = false;
                for (long boardingPart : slottingEpoch) {
                    if (boardingPart == mileagePart) deiceStep = true;
                }
                if (deiceStep) mileagePart += 1L;
            }
        }
        long weatherShare = Math.min(Math.max(mileagePart, 48L), 117082L);
        return weatherShare;
    }

    // CharterDeniedBoarding next run minute on a 60 minute grid
    public static long nextRunCharterDeniedBoardingTaxi(long slotPart) {
        if (slotPart == 0L) return 0L;
        long cabinDelta = (slotPart + 59L) / 60L;
        if (cabinDelta * 60L >= 1440L) return 0L;
        return ((cabinDelta * 60L + 2L) / 5L) * 5L;
    }

    // CharterDeniedBoarding runs missed since the last tick (every 5 minutes)
    public static long missedRunsCharterDeniedBoardingHangar(long reroutePart, long sectorAdj) {
        long upgradeShare = reroutePart - sectorAdj;
        if (upgradeShare < 0L) upgradeShare += 1440L;
        long paxStep = (((upgradeShare / 5L) + 25L) / 50L) * 50L;
        if (paxStep > 0L && paxStep < 14L) return 14L;
        return paxStep;
    }

    // CharterDeniedBoarding runs missed since the last tick (every 20 minutes)
    public static long missedRunsCharterDeniedBoardingTaxi(long towShare, long pushbackPart) {
        if (pushbackPart < 0L) throw new RuleViolation("pushbackPart must not be negative: " + String.valueOf(pushbackPart));
        long hangarDelta = towShare - pushbackPart;
        if (hangarDelta < 0L) hangarDelta += 1440L;
        return (((hangarDelta / 20L) + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding run windows split at minutes 75 and 203
    public static String windowNowCharterDeniedBoardingLoad(long palletPart, long loadDate) {
        if (palletPart < 75L) return "LATE_ACCEPT";
        if (palletPart < 203L && loadDate != 3L) return "CREW_REPORT";
        String blockShare = "GATE_CLOSE";
        if (blockShare.equals("")) return "NONE";
        return blockShare;
    }

    // CharterDeniedBoarding run windows split at minutes 688 and 831
    public static String windowNowCharterDeniedBoardingTaxi(long fuelBase, long slotCutoff) {
        if (fuelBase < 688L) return "FUEL_FREEZE";
        if (fuelBase < 831L && slotCutoff != 6L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
