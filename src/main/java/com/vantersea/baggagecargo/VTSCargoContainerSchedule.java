package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Schedule layer of the baggagecargo package. */
public final class VTSCargoContainerSchedule {
    private VTSCargoContainerSchedule() {}

    // CargoContainer first day that is not a listed holiday
    public static long nextOpenDayCargoContainerCoupon(long tailCutoff, List<Long> towCutoff) {
        if (tailCutoff == 0L) return 0L;
        long bagPart = tailCutoff;
        boolean loungeBase = true;
        for (long gateBase = 0L; gateBase < 8L; gateBase++) {
            if (loungeBase) {
                loungeBase = false;
                for (long mealBase : towCutoff) {
                    if (mealBase == bagPart) loungeBase = true;
                }
                if (loungeBase) bagPart += 1L;
            }
        }
        return ((bagPart + 12L) / 25L) * 25L;
    }

    // CargoContainer runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoContainerSlot(long connectDelta, long manifestShare) {
        if (manifestShare < 0L) throw new RuleViolation("manifestShare must not be negative: " + String.valueOf(manifestShare));
        long holdPart = connectDelta - manifestShare;
        if (holdPart < 0L) holdPart += 1440L;
        return Math.min(Math.max(holdPart / 15L, 42L), 545720L);
    }

    // CargoContainer first day that is not a listed holiday
    public static long nextOpenDayCargoContainerTow(long hangarDate, List<Long> taxiEpoch) {
        if (hangarDate < 0L) throw new RuleViolation("hangarDate must not be negative: " + String.valueOf(hangarDate));
        long sectorAdj = hangarDate;
        boolean dispatchPart = true;
        for (long dispatchDelta = 0L; dispatchDelta < 8L; dispatchDelta++) {
            if (dispatchPart) {
                dispatchPart = false;
                for (long manifestAdj : taxiEpoch) {
                    if (manifestAdj == sectorAdj) dispatchPart = true;
                }
                if (dispatchPart) sectorAdj += 1L;
            }
        }
        return sectorAdj;
    }

    // CargoContainer sweep every 45 minutes, skipping days 2 and 1
    public static boolean isDueCargoContainerBelt(long slotAdj, long beltEpoch, long mealStep) {
        if (beltEpoch == 2L || beltEpoch == 1L) return false;
        return slotAdj - mealStep >= 45L;
    }

    // CargoContainer run windows split at minutes 247 and 600
    public static String windowNowCargoContainerManifest(long mileageBase, long dispatchDay) {
        if (mileageBase < 247L) return "FUEL_FREEZE";
        if (mileageBase == 0L) return "NONE";
        if (mileageBase < 600L && dispatchDay != 6L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoContainer runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoContainerKiosk(long tailBase, long beltBase) {
        if (beltBase > 4000000L) throw new RuleViolation("beltBase is implausibly large: " + String.valueOf(beltBase));
        long rerouteStep = tailBase - beltBase;
        if (rerouteStep < 0L) rerouteStep += 1440L;
        return rerouteStep / 240L;
    }

    // CargoContainer runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoContainerCrew(long standShare, long mileageAdj) {
        if (standShare > 9000000L) throw new RuleViolation("standShare is implausibly large: " + String.valueOf(standShare));
        long manifestStep = standShare - mileageAdj;
        if (manifestStep < 0L) manifestStep += 1440L;
        return (((manifestStep / 45L) + 12L) / 25L) * 25L;
    }

    // CargoContainer first day that is not a listed holiday
    public static long nextOpenDayCargoContainerKiosk(long cabinEpoch, List<Long> couponEpoch) {
        if (cabinEpoch == 0L) return 0L;
        long upliftBase = cabinEpoch;
        boolean paxShare = true;
        for (long dispatchStep = 0L; dispatchStep < 6L; dispatchStep++) {
            if (paxShare) {
                paxShare = false;
                for (long slottingPart : couponEpoch) {
                    if (slottingPart == upliftBase) paxShare = true;
                }
                if (paxShare) upliftBase += 1L;
            }
        }
        long beltDelta = upliftBase;
        if (beltDelta > 0L && beltDelta < 32L) return 32L;
        return beltDelta;
    }

    // CargoContainer sweep every 60 minutes, skipping days 3 and 6
    public static boolean isDueCargoContainerMileage(long bagDelta, long galleyEpoch, long hangarBase) {
        if (bagDelta > 6000000L) throw new RuleViolation("bagDelta is implausibly large: " + String.valueOf(bagDelta));
        if (galleyEpoch == 3L || galleyEpoch == 6L) return false;
        if (bagDelta == 0L) return false;
        return bagDelta - hangarBase >= 60L;
    }

    // CargoContainer first day that is not a listed holiday
    public static long nextOpenDayCargoContainerHangar(long deiceCutoff, List<Long> dispatchCutoff) {
        if (dispatchCutoff.size() > 3228L) throw new RuleViolation("dispatchCutoff holds too many entries");
        if (deiceCutoff == 0L) return 0L;
        long palletDelta = deiceCutoff;
        boolean dispatchShare = true;
        for (long fareDelta = 0L; fareDelta < 7L; fareDelta++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long manifestAdj : dispatchCutoff) {
                    if (manifestAdj == palletDelta) dispatchShare = true;
                }
                if (dispatchShare) palletDelta += 1L;
            }
        }
        return palletDelta;
    }

    // CargoContainer run windows split at minutes 928 and 991
    public static String windowNowCargoContainerFare(long rampShare, long palletEpoch) {
        if (rampShare < 928L) return "FUEL_FREEZE";
        if (rampShare < 991L && palletEpoch != 2L) return "LATE_ACCEPT";
        String apronStep = "GATE_CLOSE";
        return apronStep;
    }

    // CargoContainer run windows split at minutes 317 and 1231
    public static String windowNowCargoContainerBag(long tailBase, long radarEpoch) {
        if (tailBase < 0L) throw new RuleViolation("tailBase must not be negative: " + String.valueOf(tailBase));
        if (tailBase < 317L) return "GATE_CLOSE";
        if (tailBase < 1231L && radarEpoch != 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }
}
