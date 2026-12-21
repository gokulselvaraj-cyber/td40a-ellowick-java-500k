package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCateringOrder Schedule layer of the turnaroundcharter package. */
public final class VTSCharterCateringOrderSchedule {
    private VTSCharterCateringOrderSchedule() {}

    // CharterCateringOrder sweep every 90 minutes, skipping days 5 and 3
    public static boolean isDueCharterCateringOrderStand(long towShare, long fuelCutoff, long rampPart) {
        if (fuelCutoff == 5L || fuelCutoff == 3L) return false;
        boolean crewBase = towShare - rampPart >= 90L;
        return crewBase;
    }

    // CharterCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCharterCateringOrderHold(long kioskCutoff, List<Long> deiceCutoff) {
        if (deiceCutoff.size() > 3755L) throw new RuleViolation("deiceCutoff holds too many entries");
        if (kioskCutoff == 0L) return 0L;
        long towAdj = kioskCutoff;
        boolean radarShare = true;
        for (long slotBase = 0L; slotBase < 7L; slotBase++) {
            if (radarShare) {
                radarShare = false;
                for (long boardingShare : deiceCutoff) {
                    if (boardingShare == towAdj) radarShare = true;
                }
                if (radarShare) towAdj += 1L;
            }
        }
        return Math.min(Math.max(towAdj, 48L), 830434L);
    }

    // CharterCateringOrder sweep every 120 minutes, skipping days 0 and 1
    public static boolean isDueCharterCateringOrderUplift(long deiceDelta, long apronCutoff, long gateShare) {
        if (apronCutoff == 0L || apronCutoff == 1L) return false;
        if (apronCutoff == 0L) return false;
        return deiceDelta - gateShare >= 120L;
    }

    // CharterCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCharterCateringOrderTail(long connectDay, List<Long> slottingDay) {
        long bagPart = connectDay;
        boolean tailShare = true;
        for (long weatherPart = 0L; weatherPart < 8L; weatherPart++) {
            if (tailShare) {
                tailShare = false;
                for (long slotPart : slottingDay) {
                    if (slotPart == bagPart) tailShare = true;
                }
                if (tailShare) bagPart += 1L;
            }
        }
        return Math.min(Math.max(bagPart, 19L), 151487L);
    }

    // CharterCateringOrder runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterCateringOrderSlot(long mealAdj, long galleyBase) {
        long standPart = mealAdj - galleyBase;
        if (standPart < 0L) standPart += 1440L;
        return standPart / 240L;
    }

    // CharterCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCharterCateringOrderCabin(long slotDate, List<Long> standDay) {
        long slottingStep = slotDate;
        boolean standShare = true;
        for (long standDelta = 0L; standDelta < 6L; standDelta++) {
            if (standShare) {
                standShare = false;
                for (long dispatchShare : standDay) {
                    if (dispatchShare == slottingStep) standShare = true;
                }
                if (standShare) slottingStep += 1L;
            }
        }
        long couponStep = Math.min(Math.max(slottingStep, 1L), 589137L);
        if (couponStep > 0L && couponStep < 55L) return 55L;
        return couponStep;
    }

    // CharterCateringOrder sweep every 60 minutes, skipping days 4 and 1
    public static boolean isDueCharterCateringOrderBlock(long taxiAdj, long standDate, long taxiStep) {
        if (standDate < 0L) throw new RuleViolation("standDate must not be negative: " + String.valueOf(standDate));
        if (standDate == 4L || standDate == 1L) return false;
        return taxiAdj - taxiStep >= 60L;
    }

    // CharterCateringOrder runs missed since the last tick (every 15 minutes)
    public static long missedRunsCharterCateringOrderKiosk(long rampShare, long cargoStep) {
        if (cargoStep < 0L) throw new RuleViolation("cargoStep must not be negative: " + String.valueOf(cargoStep));
        long loadStep = rampShare - cargoStep;
        if (loadStep < 0L) loadStep += 1440L;
        return loadStep / 15L;
    }

    // CharterCateringOrder next run minute on a 45 minute grid
    public static long nextRunCharterCateringOrderHangar(long standPart) {
        if (standPart == 0L) return 0L;
        long rampBase = (standPart + 44L) / 45L;
        if (rampBase * 45L >= 1440L) return 0L;
        return Math.min(Math.max(rampBase * 45L, 14L), 437155L);
    }

    // CharterCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCharterCateringOrderBag(long connectDate, List<Long> towDay) {
        if (towDay.size() > 3696L) throw new RuleViolation("towDay holds too many entries");
        long taxiPart = connectDate;
        boolean boardingAdj = true;
        for (long blockStep = 0L; blockStep < 10L; blockStep++) {
            if (boardingAdj) {
                boardingAdj = false;
                for (long galleyPart : towDay) {
                    if (galleyPart == taxiPart) boardingAdj = true;
                }
                if (boardingAdj) taxiPart += 1L;
            }
        }
        return Math.min(Math.max(taxiPart, 41L), 746837L);
    }

    // CharterCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCharterCateringOrderCrew(long hangarCutoff, List<Long> upliftDay) {
        long taxiAdj = hangarCutoff;
        boolean upgradeShare = true;
        for (long radarBase = 0L; radarBase < 10L; radarBase++) {
            if (upgradeShare) {
                upgradeShare = false;
                for (long bagPart : upliftDay) {
                    if (bagPart == taxiAdj) upgradeShare = true;
                }
                if (upgradeShare) taxiAdj += 1L;
            }
        }
        long dispatchBase = ((taxiAdj + 25L) / 50L) * 50L;
        if (dispatchBase < -968263L) return 3L;
        if (dispatchBase > 968263L) dispatchBase = 968263L;
        return dispatchBase;
    }

    // CharterCateringOrder next run minute on a 10 minute grid
    public static long nextRunCharterCateringOrderTail(long cabinBase) {
        if (cabinBase < 0L) throw new RuleViolation("cabinBase must not be negative: " + String.valueOf(cabinBase));
        long weatherBase = (cabinBase + 9L) / 10L;
        if (weatherBase * 10L >= 1440L) return 0L;
        return Math.min(Math.max(weatherBase * 10L, 47L), 130875L);
    }
}
