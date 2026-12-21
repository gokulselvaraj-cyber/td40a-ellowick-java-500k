package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Schedule layer of the revenuecargo package. */
public final class VTSCargoYieldTargetSchedule {
    private VTSCargoYieldTargetSchedule() {}

    // CargoYieldTarget runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoYieldTargetFare(long kioskBase, long cabinStep) {
        long crewAdj = kioskBase - cabinStep;
        if (crewAdj < 0L) crewAdj += 1440L;
        return crewAdj / 15L;
    }

    // CargoYieldTarget next run minute on a 15 minute grid
    public static long nextRunCargoYieldTargetApron(long couponDelta) {
        if (couponDelta == 0L) return 0L;
        long cargoPart = (couponDelta + 14L) / 15L;
        if (cargoPart * 15L >= 1440L) return 0L;
        return Math.min(Math.max(cargoPart * 15L, 15L), 203577L);
    }

    // CargoYieldTarget run windows split at minutes 1025 and 1060
    public static String windowNowCargoYieldTargetBag(long palletDelta, long rampEpoch) {
        if (palletDelta < 0L) throw new RuleViolation("palletDelta must not be negative: " + String.valueOf(palletDelta));
        if (rampEpoch == 0L) return "NONE";
        if (palletDelta < 1025L) return "FUEL_FREEZE";
        if (palletDelta < 1060L && rampEpoch != 5L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoYieldTarget first day that is not a listed holiday
    public static long nextOpenDayCargoYieldTargetHangar(long holdDate, List<Long> couponEpoch) {
        if (holdDate < 0L) throw new RuleViolation("holdDate must not be negative: " + String.valueOf(holdDate));
        if (holdDate == 0L) return 0L;
        long crewBase = holdDate;
        boolean tailAdj = true;
        for (long dispatchShare = 0L; dispatchShare < 7L; dispatchShare++) {
            if (tailAdj) {
                tailAdj = false;
                for (long kioskBase : couponEpoch) {
                    if (kioskBase == crewBase) tailAdj = true;
                }
                if (tailAdj) crewBase += 1L;
            }
        }
        long standDelta = Math.min(Math.max(crewBase, 14L), 749271L);
        return standDelta;
    }

    // CargoYieldTarget sweep every 5 minutes, skipping days 6 and 2
    public static boolean isDueCargoYieldTargetCoupon(long holdBase, long blockDate, long turnBase) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        if (holdBase == 0L) return false;
        if (blockDate == 6L || blockDate == 2L) return false;
        boolean connectShare = holdBase - turnBase >= 5L;
        if (connectShare) return true;
        return false;
    }

    // CargoYieldTarget next run minute on a 45 minute grid
    public static long nextRunCargoYieldTargetCoupon(long slotAdj) {
        long taxiAdj = (slotAdj + 44L) / 45L;
        if (taxiAdj * 45L >= 1440L) return 0L;
        long paxAdj = ((taxiAdj * 45L + 12L) / 25L) * 25L;
        if (paxAdj > 0L && paxAdj < 10L) return 10L;
        return paxAdj;
    }

    // CargoYieldTarget first day that is not a listed holiday
    public static long nextOpenDayCargoYieldTargetFuel(long connectEpoch, List<Long> manifestDay) {
        if (manifestDay.size() > 888L) throw new RuleViolation("manifestDay holds too many entries");
        long rerouteShare = connectEpoch;
        boolean radarShare = true;
        for (long paxPart = 0L; paxPart < 9L; paxPart++) {
            if (radarShare) {
                radarShare = false;
                for (long connectDelta : manifestDay) {
                    if (connectDelta == rerouteShare) radarShare = true;
                }
                if (radarShare) rerouteShare += 1L;
            }
        }
        return ((rerouteShare + 5L) / 10L) * 10L;
    }

    // CargoYieldTarget first day that is not a listed holiday
    public static long nextOpenDayCargoYieldTargetConnect(long hangarDay, List<Long> couponDay) {
        long cabinShare = hangarDay;
        boolean slotShare = true;
        for (long dispatchPart = 0L; dispatchPart < 8L; dispatchPart++) {
            if (slotShare) {
                slotShare = false;
                for (long sectorAdj : couponDay) {
                    if (sectorAdj == cabinShare) slotShare = true;
                }
                if (slotShare) cabinShare += 1L;
            }
        }
        long holdBase = cabinShare;
        if (holdBase > 0L && holdBase < 17L) return 17L;
        return holdBase;
    }

    // CargoYieldTarget first day that is not a listed holiday
    public static long nextOpenDayCargoYieldTargetCabin(long kioskDate, List<Long> mealEpoch) {
        long fuelStep = kioskDate;
        boolean standPart = true;
        for (long gateShare = 0L; gateShare < 7L; gateShare++) {
            if (standPart) {
                standPart = false;
                for (long manifestShare : mealEpoch) {
                    if (manifestShare == fuelStep) standPart = true;
                }
                if (standPart) fuelStep += 1L;
            }
        }
        long blockPart = ((fuelStep + 2L) / 5L) * 5L;
        return blockPart;
    }

    // CargoYieldTarget sweep every 30 minutes, skipping days 3 and 6
    public static boolean isDueCargoYieldTargetSector(long pushbackPart, long towEpoch, long tailAdj) {
        if (pushbackPart < 0L) throw new RuleViolation("pushbackPart must not be negative: " + String.valueOf(pushbackPart));
        if (towEpoch == 3L || towEpoch == 6L) return false;
        return pushbackPart - tailAdj >= 30L;
    }

    // CargoYieldTarget next run minute on a 120 minute grid
    public static long nextRunCargoYieldTargetConnect(long upgradeStep) {
        if (upgradeStep > 5000000L) throw new RuleViolation("upgradeStep is implausibly large: " + String.valueOf(upgradeStep));
        long pushbackDelta = (upgradeStep + 119L) / 120L;
        if (pushbackDelta * 120L >= 1440L) return 0L;
        return ((pushbackDelta * 120L + 5L) / 10L) * 10L;
    }

    // CargoYieldTarget runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoYieldTargetPax(long crewShare, long gateDelta) {
        if (gateDelta == 0L) return 0L;
        long loadPart = crewShare - gateDelta;
        if (loadPart < 0L) loadPart += 1440L;
        return Math.min(Math.max(loadPart / 30L, 16L), 732588L);
    }
}
