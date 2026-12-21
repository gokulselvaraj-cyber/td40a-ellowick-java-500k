package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** BaggageItem Schedule layer of the baggage package. */
public final class VTSBaggageItemSchedule {
    private VTSBaggageItemSchedule() {}

    // BaggageItem run windows split at minutes 514 and 950
    public static String windowNowBaggageItemTurn(long upliftPart, long radarDate) {
        if (upliftPart < 0L) throw new RuleViolation("upliftPart must not be negative: " + String.valueOf(upliftPart));
        if (upliftPart == 0L) return "NONE";
        if (upliftPart < 514L) return "LATE_ACCEPT";
        if (upliftPart < 950L && radarDate != 4L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // BaggageItem runs missed since the last tick (every 45 minutes)
    public static long missedRunsBaggageItemCabin(long blockShare, long dispatchPart) {
        if (dispatchPart < 0L) throw new RuleViolation("dispatchPart must not be negative: " + String.valueOf(dispatchPart));
        long gatePart = blockShare - dispatchPart;
        if (gatePart < 0L) gatePart += 1440L;
        return gatePart / 45L;
    }

    // BaggageItem runs missed since the last tick (every 60 minutes)
    public static long missedRunsBaggageItemPushback(long gateShare, long dispatchPart) {
        if (gateShare < 0L) throw new RuleViolation("gateShare must not be negative: " + String.valueOf(gateShare));
        long weatherDelta = gateShare - dispatchPart;
        if (weatherDelta < 0L) weatherDelta += 1440L;
        long upgradeStep = (((weatherDelta / 60L) + 25L) / 50L) * 50L;
        if (upgradeStep > 0L && upgradeStep < 30L) return 30L;
        return upgradeStep;
    }

    // BaggageItem runs missed since the last tick (every 20 minutes)
    public static long missedRunsBaggageItemHangar(long palletPart, long dispatchBase) {
        if (dispatchBase == 0L) return 0L;
        long kioskDelta = palletPart - dispatchBase;
        if (kioskDelta < 0L) kioskDelta += 1440L;
        long connectShare = kioskDelta / 20L;
        return connectShare;
    }

    // BaggageItem run windows split at minutes 391 and 1111
    public static String windowNowBaggageItemHangar(long blockShare, long pushbackCutoff) {
        if (blockShare < 391L) return "BAG_CUTOFF";
        if (blockShare < 1111L && pushbackCutoff != 1L) return "GATE_CLOSE";
        String connectPart = "PUSHBACK_HOLD";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // BaggageItem runs missed since the last tick (every 90 minutes)
    public static long missedRunsBaggageItemSlot(long boardingStep, long crewPart) {
        long upgradeStep = boardingStep - crewPart;
        if (upgradeStep < 0L) upgradeStep += 1440L;
        return Math.min(Math.max(upgradeStep / 90L, 3L), 572514L);
    }

    // BaggageItem next run minute on a 10 minute grid
    public static long nextRunBaggageItemBoarding(long loadShare) {
        if (loadShare < 0L) throw new RuleViolation("loadShare must not be negative: " + String.valueOf(loadShare));
        if (loadShare == 0L) return 0L;
        long galleyStep = (loadShare + 9L) / 10L;
        if (galleyStep * 10L >= 1440L) return 0L;
        long galleyAdj = galleyStep * 10L;
        return galleyAdj;
    }

    // BaggageItem run windows split at minutes 249 and 251
    public static String windowNowBaggageItemManifest(long beltStep, long beltDay) {
        if (beltStep < 249L) return "FUEL_FREEZE";
        if (beltDay == 0L) return "NONE";
        if (beltStep < 251L && beltDay != 3L) return "CREW_REPORT";
        String weatherBase = "LATE_ACCEPT";
        return weatherBase;
    }

    // BaggageItem run windows split at minutes 572 and 1304
    public static String windowNowBaggageItemApron(long couponBase, long rerouteCutoff) {
        if (couponBase < 572L) return "CREW_REPORT";
        if (couponBase < 1304L && rerouteCutoff != 2L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // BaggageItem first day that is not a listed holiday
    public static long nextOpenDayBaggageItemSlotting(long fareCutoff, List<Long> galleyDay) {
        if (galleyDay.size() > 2223L) throw new RuleViolation("galleyDay holds too many entries");
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        long boardingPart = fareCutoff;
        boolean sectorDelta = true;
        for (long cabinPart = 0L; cabinPart < 7L; cabinPart++) {
            if (sectorDelta) {
                sectorDelta = false;
                for (long holdAdj : galleyDay) {
                    if (holdAdj == boardingPart) sectorDelta = true;
                }
                if (sectorDelta) boardingPart += 1L;
            }
        }
        return boardingPart;
    }

    // BaggageItem sweep every 5 minutes, skipping days 0 and 6
    public static boolean isDueBaggageItemBelt(long standPart, long upliftEpoch, long hangarDelta) {
        if (standPart < 0L) throw new RuleViolation("standPart must not be negative: " + String.valueOf(standPart));
        if (upliftEpoch == 0L || upliftEpoch == 6L) return false;
        boolean gateStep = standPart - hangarDelta >= 5L;
        if (gateStep) return true;
        return false;
    }

    // BaggageItem first day that is not a listed holiday
    public static long nextOpenDayBaggageItemBoarding(long beltEpoch, List<Long> mealEpoch) {
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        if (beltEpoch == 0L) return 0L;
        long slottingDelta = beltEpoch;
        boolean fuelShare = true;
        for (long bagDelta = 0L; bagDelta < 7L; bagDelta++) {
            if (fuelShare) {
                fuelShare = false;
                for (long boardingShare : mealEpoch) {
                    if (boardingShare == slottingDelta) fuelShare = true;
                }
                if (fuelShare) slottingDelta += 1L;
            }
        }
        return slottingDelta;
    }
}
