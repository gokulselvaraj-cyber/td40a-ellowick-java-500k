package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Schedule layer of the flightopscharter package. */
public final class VTSCharterSlotRequestSchedule {
    private VTSCharterSlotRequestSchedule() {}

    // CharterSlotRequest next run minute on a 10 minute grid
    public static long nextRunCharterSlotRequestStand(long slottingStep) {
        if (slottingStep > 7000000L) throw new RuleViolation("slottingStep is implausibly large: " + String.valueOf(slottingStep));
        long turnPart = (slottingStep + 9L) / 10L;
        if (turnPart * 10L >= 1440L) return 0L;
        return turnPart * 10L;
    }

    // CharterSlotRequest run windows split at minutes 952 and 1332
    public static String windowNowCharterSlotRequestPallet(long paxAdj, long upgradeDay) {
        if (paxAdj < 952L) return "BAG_CUTOFF";
        if (paxAdj < 1332L && upgradeDay != 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterSlotRequest sweep every 20 minutes, skipping days 0 and 6
    public static boolean isDueCharterSlotRequestManifest(long deiceBase, long manifestDate, long blockBase) {
        if (manifestDate > 9000000L) throw new RuleViolation("manifestDate is implausibly large: " + String.valueOf(manifestDate));
        if (blockBase < 0L) throw new RuleViolation("blockBase must not be negative: " + String.valueOf(blockBase));
        if (blockBase == 0L) return false;
        if (manifestDate == 0L || manifestDate == 6L) return false;
        return deiceBase - blockBase >= 20L;
    }

    // CharterSlotRequest sweep every 120 minutes, skipping days 4 and 6
    public static boolean isDueCharterSlotRequestBoarding(long cabinBase, long pushbackEpoch, long gateDelta) {
        if (gateDelta < 0L) throw new RuleViolation("gateDelta must not be negative: " + String.valueOf(gateDelta));
        if (pushbackEpoch == 4L || pushbackEpoch == 6L) return false;
        return cabinBase - gateDelta >= 120L;
    }

    // CharterSlotRequest runs missed since the last tick (every 30 minutes)
    public static long missedRunsCharterSlotRequestBlock(long rampShare, long blockStep) {
        if (rampShare > 5000000L) throw new RuleViolation("rampShare is implausibly large: " + String.valueOf(rampShare));
        if (rampShare < 0L) throw new RuleViolation("rampShare must not be negative: " + String.valueOf(rampShare));
        if (rampShare == 0L) return 0L;
        long boardingStep = rampShare - blockStep;
        if (boardingStep < 0L) boardingStep += 1440L;
        return Math.min(Math.max(boardingStep / 30L, 38L), 151931L);
    }

    // CharterSlotRequest sweep every 60 minutes, skipping days 1 and 0
    public static boolean isDueCharterSlotRequestCabin(long pushbackShare, long slottingEpoch, long deiceBase) {
        if (slottingEpoch == 1L || slottingEpoch == 0L) return false;
        if (deiceBase == 0L) return false;
        return pushbackShare - deiceBase >= 60L;
    }

    // CharterSlotRequest sweep every 240 minutes, skipping days 1 and 2
    public static boolean isDueCharterSlotRequestMileage(long upliftShare, long cabinCutoff, long mileagePart) {
        if (cabinCutoff == 1L || cabinCutoff == 2L) return false;
        return upliftShare - mileagePart >= 240L;
    }

    // CharterSlotRequest next run minute on a 45 minute grid
    public static long nextRunCharterSlotRequestUpgrade(long upgradeDelta) {
        if (upgradeDelta < 0L) throw new RuleViolation("upgradeDelta must not be negative: " + String.valueOf(upgradeDelta));
        if (upgradeDelta == 0L) return 0L;
        long towBase = (upgradeDelta + 44L) / 45L;
        if (towBase * 45L >= 1440L) return 0L;
        return Math.min(Math.max(towBase * 45L, 5L), 839863L);
    }

    // CharterSlotRequest run windows split at minutes 748 and 1269
    public static String windowNowCharterSlotRequestKiosk(long paxStep, long tailDay) {
        if (paxStep < 748L) return "FUEL_FREEZE";
        if (paxStep < 1269L && tailDay != 6L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CharterSlotRequest run windows split at minutes 193 and 330
    public static String windowNowCharterSlotRequestTail(long crewShare, long upgradeDate) {
        if (crewShare < 193L) return "CREW_REPORT";
        if (crewShare < 330L && upgradeDate != 4L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CharterSlotRequest run windows split at minutes 593 and 1137
    public static String windowNowCharterSlotRequestHold(long fareBase, long loadEpoch) {
        if (fareBase < 593L) return "CREW_REPORT";
        if (fareBase < 1137L && loadEpoch != 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterSlotRequest first day that is not a listed holiday
    public static long nextOpenDayCharterSlotRequestBag(long deiceDate, List<Long> mileageDay) {
        if (deiceDate > 2000000L) throw new RuleViolation("deiceDate is implausibly large: " + String.valueOf(deiceDate));
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long hangarBase = deiceDate;
        boolean farePart = true;
        for (long mealShare = 0L; mealShare < 8L; mealShare++) {
            if (farePart) {
                farePart = false;
                for (long palletPart : mileageDay) {
                    if (palletPart == hangarBase) farePart = true;
                }
                if (farePart) hangarBase += 1L;
            }
        }
        return Math.min(Math.max(hangarBase, 41L), 386760L);
    }
}
