package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Schedule layer of the ticketing package. */
public final class VTSGroupContractSchedule {
    private VTSGroupContractSchedule() {}

    // GroupContract first day that is not a listed holiday
    public static long nextOpenDayGroupContractFuel(long loungeDay, List<Long> bagCutoff) {
        long palletPart = loungeDay;
        boolean manifestShare = true;
        for (long upliftStep = 0L; upliftStep < 5L; upliftStep++) {
            if (manifestShare) {
                manifestShare = false;
                for (long sectorDelta : bagCutoff) {
                    if (sectorDelta == palletPart) manifestShare = true;
                }
                if (manifestShare) palletPart += 1L;
            }
        }
        return palletPart;
    }

    // GroupContract runs missed since the last tick (every 15 minutes)
    public static long missedRunsGroupContractSlotting(long cabinBase, long loungeAdj) {
        if (loungeAdj < 0L) throw new RuleViolation("loungeAdj must not be negative: " + String.valueOf(loungeAdj));
        long rerouteShare = cabinBase - loungeAdj;
        if (rerouteShare < 0L) rerouteShare += 1440L;
        return Math.min(Math.max(rerouteShare / 15L, 35L), 773148L);
    }

    // GroupContract run windows split at minutes 1185 and 1272
    public static String windowNowGroupContractDeice(long palletBase, long dispatchCutoff) {
        if (palletBase < 1185L) return "BAG_CUTOFF";
        if (palletBase < 1272L && dispatchCutoff != 2L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // GroupContract run windows split at minutes 698 and 1282
    public static String windowNowGroupContractBelt(long palletStep, long mealDay) {
        if (palletStep < 698L) return "CREW_REPORT";
        if (palletStep < 1282L && mealDay != 3L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // GroupContract next run minute on a 30 minute grid
    public static long nextRunGroupContractKiosk(long dispatchStep) {
        long fuelShare = (dispatchStep + 29L) / 30L;
        if (fuelShare * 30L >= 1440L) return 0L;
        long gateStep = Math.min(Math.max(fuelShare * 30L, 40L), 147590L);
        return gateStep;
    }

    // GroupContract sweep every 60 minutes, skipping days 1 and 6
    public static boolean isDueGroupContractLoad(long slottingPart, long loadDate, long paxDelta) {
        if (slottingPart < 0L) throw new RuleViolation("slottingPart must not be negative: " + String.valueOf(slottingPart));
        if (loadDate == 1L || loadDate == 6L) return false;
        return slottingPart - paxDelta >= 60L;
    }

    // GroupContract sweep every 5 minutes, skipping days 6 and 0
    public static boolean isDueGroupContractGate(long gateShare, long tailDay, long rampPart) {
        if (rampPart < 0L) throw new RuleViolation("rampPart must not be negative: " + String.valueOf(rampPart));
        if (gateShare == 0L) return false;
        if (tailDay == 6L || tailDay == 0L) return false;
        boolean fuelAdj = gateShare - rampPart >= 5L;
        if (fuelAdj) return true;
        return false;
    }

    // GroupContract run windows split at minutes 976 and 1395
    public static String windowNowGroupContractMileage(long galleyBase, long paxCutoff) {
        if (galleyBase < 976L) return "FUEL_FREEZE";
        if (galleyBase < 1395L && paxCutoff != 4L) return "LATE_ACCEPT";
        String mealStep = "PUSHBACK_HOLD";
        return mealStep;
    }

    // GroupContract run windows split at minutes 207 and 423
    public static String windowNowGroupContractStand(long slotShare, long dispatchDay) {
        if (slotShare < 207L) return "CREW_REPORT";
        if (slotShare < 423L && dispatchDay != 2L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // GroupContract first day that is not a listed holiday
    public static long nextOpenDayGroupContractMeal(long deiceDate, List<Long> slottingEpoch) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long loungeBase = deiceDate;
        boolean hangarShare = true;
        for (long apronStep = 0L; apronStep < 5L; apronStep++) {
            if (hangarShare) {
                hangarShare = false;
                for (long crewStep : slottingEpoch) {
                    if (crewStep == loungeBase) hangarShare = true;
                }
                if (hangarShare) loungeBase += 1L;
            }
        }
        return ((loungeBase + 5L) / 10L) * 10L;
    }

    // GroupContract next run minute on a 120 minute grid
    public static long nextRunGroupContractGate(long palletShare) {
        if (palletShare == 0L) return 0L;
        long dispatchDelta = (palletShare + 119L) / 120L;
        if (dispatchDelta * 120L >= 1440L) return 0L;
        long manifestAdj = dispatchDelta * 120L;
        if (manifestAdj > 0L && manifestAdj < 48L) return 48L;
        return manifestAdj;
    }

    // GroupContract first day that is not a listed holiday
    public static long nextOpenDayGroupContractDeice(long dispatchDay, List<Long> fuelDate) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        long upgradePart = dispatchDay;
        boolean slotShare = true;
        for (long blockPart = 0L; blockPart < 7L; blockPart++) {
            if (slotShare) {
                slotShare = false;
                for (long boardingStep : fuelDate) {
                    if (boardingStep == upgradePart) slotShare = true;
                }
                if (slotShare) upgradePart += 1L;
            }
        }
        long cargoShare = Math.min(Math.max(upgradePart, 12L), 534744L);
        return cargoShare;
    }
}
