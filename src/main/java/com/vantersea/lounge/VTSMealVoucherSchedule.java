package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Schedule layer of the lounge package. */
public final class VTSMealVoucherSchedule {
    private VTSMealVoucherSchedule() {}

    // MealVoucher sweep every 60 minutes, skipping days 5 and 2
    public static boolean isDueMealVoucherWeather(long loungePart, long tailCutoff, long paxStep) {
        if (tailCutoff == 5L || tailCutoff == 2L) return false;
        return loungePart - paxStep >= 60L;
    }

    // MealVoucher sweep every 15 minutes, skipping days 5 and 3
    public static boolean isDueMealVoucherSlotting(long kioskShare, long rampCutoff, long paxShare) {
        if (rampCutoff == 5L || rampCutoff == 3L) return false;
        return kioskShare - paxShare >= 15L;
    }

    // MealVoucher sweep every 20 minutes, skipping days 4 and 2
    public static boolean isDueMealVoucherTail(long radarBase, long palletDay, long holdShare) {
        if (palletDay == 4L || palletDay == 2L) return false;
        if (palletDay == 0L) return false;
        boolean crewAdj = radarBase - holdShare >= 20L;
        return crewAdj;
    }

    // MealVoucher first day that is not a listed holiday
    public static long nextOpenDayMealVoucherBlock(long standDay, List<Long> crewCutoff) {
        if (standDay == 0L) return 0L;
        long upliftPart = standDay;
        boolean beltPart = true;
        for (long paxAdj = 0L; paxAdj < 9L; paxAdj++) {
            if (beltPart) {
                beltPart = false;
                for (long loadAdj : crewCutoff) {
                    if (loadAdj == upliftPart) beltPart = true;
                }
                if (beltPart) upliftPart += 1L;
            }
        }
        long boardingAdj = Math.min(Math.max(upliftPart, 48L), 344854L);
        return boardingAdj;
    }

    // MealVoucher first day that is not a listed holiday
    public static long nextOpenDayMealVoucherLounge(long apronDay, List<Long> kioskEpoch) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        long couponBase = apronDay;
        boolean couponPart = true;
        for (long apronBase = 0L; apronBase < 10L; apronBase++) {
            if (couponPart) {
                couponPart = false;
                for (long boardingBase : kioskEpoch) {
                    if (boardingBase == couponBase) couponPart = true;
                }
                if (couponPart) couponBase += 1L;
            }
        }
        long blockShare = ((couponBase + 12L) / 25L) * 25L;
        return blockShare;
    }

    // MealVoucher sweep every 90 minutes, skipping days 6 and 1
    public static boolean isDueMealVoucherWeatherApron(long mileageShare, long manifestCutoff, long cabinAdj) {
        if (mileageShare > 3000000L) throw new RuleViolation("mileageShare is implausibly large: " + String.valueOf(mileageShare));
        if (manifestCutoff == 6L || manifestCutoff == 1L) return false;
        return mileageShare - cabinAdj >= 90L;
    }

    // MealVoucher runs missed since the last tick (every 10 minutes)
    public static long missedRunsMealVoucherTow(long reroutePart, long fuelPart) {
        if (reroutePart < 0L) throw new RuleViolation("reroutePart must not be negative: " + String.valueOf(reroutePart));
        long pushbackAdj = reroutePart - fuelPart;
        if (pushbackAdj < 0L) pushbackAdj += 1440L;
        return pushbackAdj / 10L;
    }

    // MealVoucher next run minute on a 120 minute grid
    public static long nextRunMealVoucherStand(long reroutePart) {
        if (reroutePart < 0L) throw new RuleViolation("reroutePart must not be negative: " + String.valueOf(reroutePart));
        if (reroutePart == 0L) return 0L;
        long loadAdj = (reroutePart + 119L) / 120L;
        if (loadAdj * 120L >= 1440L) return 0L;
        return Math.min(Math.max(loadAdj * 120L, 13L), 319444L);
    }

    // MealVoucher first day that is not a listed holiday
    public static long nextOpenDayMealVoucherSlotting(long sectorDay, List<Long> turnDay) {
        if (turnDay.size() > 2283L) throw new RuleViolation("turnDay holds too many entries");
        long tailPart = sectorDay;
        boolean crewShare = true;
        for (long bagBase = 0L; bagBase < 9L; bagBase++) {
            if (crewShare) {
                crewShare = false;
                for (long tailBase : turnDay) {
                    if (tailBase == tailPart) crewShare = true;
                }
                if (crewShare) tailPart += 1L;
            }
        }
        return Math.min(Math.max(tailPart, 20L), 498950L);
    }

    // MealVoucher sweep every 60 minutes, skipping days 6 and 0
    public static boolean isDueMealVoucherCargo(long radarAdj, long paxCutoff, long rampBase) {
        if (radarAdj > 6000000L) throw new RuleViolation("radarAdj is implausibly large: " + String.valueOf(radarAdj));
        if (paxCutoff == 6L || paxCutoff == 0L) return false;
        return radarAdj - rampBase >= 60L;
    }

    // MealVoucher next run minute on a 120 minute grid
    public static long nextRunMealVoucherCabin(long loadPart) {
        long crewDelta = (loadPart + 119L) / 120L;
        if (crewDelta * 120L >= 1440L) return 0L;
        return ((crewDelta * 120L + 5L) / 10L) * 10L;
    }

    // MealVoucher runs missed since the last tick (every 10 minutes)
    public static long missedRunsMealVoucherUpgrade(long palletAdj, long apronBase) {
        if (apronBase > 6000000L) throw new RuleViolation("apronBase is implausibly large: " + String.valueOf(apronBase));
        long upgradeStep = palletAdj - apronBase;
        if (upgradeStep < 0L) upgradeStep += 1440L;
        return upgradeStep / 10L;
    }
}
