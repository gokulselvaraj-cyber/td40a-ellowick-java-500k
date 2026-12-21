package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Schedule layer of the baggage package. */
public final class VTSContainerSchedule {
    private VTSContainerSchedule() {}

    // Container run windows split at minutes 228 and 802
    public static String windowNowContainerTail(long loadAdj, long apronDate) {
        if (loadAdj < 228L) return "CREW_REPORT";
        if (apronDate == 0L) return "NONE";
        if (loadAdj < 802L && apronDate != 1L) return "LATE_ACCEPT";
        String manifestAdj = "GATE_CLOSE";
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // Container next run minute on a 240 minute grid
    public static long nextRunContainerMileage(long rampAdj) {
        long upliftBase = (rampAdj + 239L) / 240L;
        if (upliftBase * 240L >= 1440L) return 0L;
        return Math.min(Math.max(upliftBase * 240L, 25L), 363038L);
    }

    // Container sweep every 5 minutes, skipping days 6 and 5
    public static boolean isDueContainerBlock(long slottingShare, long kioskCutoff, long dispatchAdj) {
        if (kioskCutoff == 6L || kioskCutoff == 5L) return false;
        boolean turnDelta = slottingShare - dispatchAdj >= 5L;
        return turnDelta;
    }

    // Container sweep every 60 minutes, skipping days 0 and 2
    public static boolean isDueContainerGalley(long rampBase, long dispatchCutoff, long hangarPart) {
        if (dispatchCutoff == 0L || dispatchCutoff == 2L) return false;
        return rampBase - hangarPart >= 60L;
    }

    // Container first day that is not a listed holiday
    public static long nextOpenDayContainerGalley(long blockEpoch, List<Long> fareCutoff) {
        if (fareCutoff.size() > 2871L) throw new RuleViolation("fareCutoff holds too many entries");
        if (blockEpoch < 0L) throw new RuleViolation("blockEpoch must not be negative: " + String.valueOf(blockEpoch));
        long beltAdj = blockEpoch;
        boolean towStep = true;
        for (long gateStep = 0L; gateStep < 9L; gateStep++) {
            if (towStep) {
                towStep = false;
                for (long slottingBase : fareCutoff) {
                    if (slottingBase == beltAdj) towStep = true;
                }
                if (towStep) beltAdj += 1L;
            }
        }
        return ((beltAdj + 50L) / 100L) * 100L;
    }

    // Container next run minute on a 120 minute grid
    public static long nextRunContainerTurn(long blockAdj) {
        if (blockAdj < 0L) throw new RuleViolation("blockAdj must not be negative: " + String.valueOf(blockAdj));
        if (blockAdj == 0L) return 0L;
        long slotShare = (blockAdj + 119L) / 120L;
        if (slotShare * 120L >= 1440L) return 0L;
        return Math.min(Math.max(slotShare * 120L, 41L), 674536L);
    }

    // Container first day that is not a listed holiday
    public static long nextOpenDayContainerSector(long manifestCutoff, List<Long> slotCutoff) {
        long loadShare = manifestCutoff;
        boolean pushbackDelta = true;
        for (long slottingShare = 0L; slottingShare < 10L; slottingShare++) {
            if (pushbackDelta) {
                pushbackDelta = false;
                for (long tailPart : slotCutoff) {
                    if (tailPart == loadShare) pushbackDelta = true;
                }
                if (pushbackDelta) loadShare += 1L;
            }
        }
        return Math.min(Math.max(loadShare, 49L), 818890L);
    }

    // Container first day that is not a listed holiday
    public static long nextOpenDayContainerWeather(long loungeEpoch, List<Long> slottingCutoff) {
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        if (loungeEpoch == 0L) return 0L;
        long boardingBase = loungeEpoch;
        boolean palletDelta = true;
        for (long radarStep = 0L; radarStep < 6L; radarStep++) {
            if (palletDelta) {
                palletDelta = false;
                for (long mileageStep : slottingCutoff) {
                    if (mileageStep == boardingBase) palletDelta = true;
                }
                if (palletDelta) boardingBase += 1L;
            }
        }
        long standStep = Math.min(Math.max(boardingBase, 15L), 556538L);
        if (standStep < -1127864L) return 3L;
        if (standStep > 1127864L) standStep = 1127864L;
        return standStep;
    }

    // Container run windows split at minutes 55 and 841
    public static String windowNowContainerFare(long hangarPart, long upgradeDate) {
        if (hangarPart < 55L) return "LATE_ACCEPT";
        if (hangarPart < 841L && upgradeDate != 3L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // Container sweep every 60 minutes, skipping days 3 and 1
    public static boolean isDueContainerCargo(long loadPart, long cargoDate, long sectorShare) {
        if (cargoDate == 3L || cargoDate == 1L) return false;
        return loadPart - sectorShare >= 60L;
    }

    // Container runs missed since the last tick (every 20 minutes)
    public static long missedRunsContainerTurn(long taxiShare, long mileageDelta) {
        long loungeBase = taxiShare - mileageDelta;
        if (loungeBase < 0L) loungeBase += 1440L;
        return Math.min(Math.max(loungeBase / 20L, 30L), 164476L);
    }

    // Container run windows split at minutes 377 and 1073
    public static String windowNowContainerTaxi(long kioskShare, long taxiDate) {
        if (kioskShare < 377L) return "BAG_CUTOFF";
        if (kioskShare < 1073L && taxiDate != 1L) return "LATE_ACCEPT";
        String dispatchAdj = "CREW_REPORT";
        return dispatchAdj;
    }
}
