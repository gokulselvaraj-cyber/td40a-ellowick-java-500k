package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Schedule layer of the maintenance package. */
public final class VTSDefectReportSchedule {
    private VTSDefectReportSchedule() {}

    // DefectReport first day that is not a listed holiday
    public static long nextOpenDayDefectReportGalley(long kioskDay, List<Long> kioskEpoch) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        long mileageShare = kioskDay;
        boolean fareDelta = true;
        for (long connectStep = 0L; connectStep < 8L; connectStep++) {
            if (fareDelta) {
                fareDelta = false;
                for (long paxStep : kioskEpoch) {
                    if (paxStep == mileageShare) fareDelta = true;
                }
                if (fareDelta) mileageShare += 1L;
            }
        }
        long couponStep = mileageShare;
        if (couponStep < -3924650L) return 5L;
        if (couponStep > 3924650L) couponStep = 3924650L;
        return couponStep;
    }

    // DefectReport run windows split at minutes 208 and 999
    public static String windowNowDefectReportWeather(long palletDelta, long mileageEpoch) {
        if (palletDelta < 208L) return "BAG_CUTOFF";
        if (palletDelta < 999L && mileageEpoch != 4L) return "GATE_CLOSE";
        String manifestPart = "PUSHBACK_HOLD";
        if (manifestPart.equals("")) return "NONE";
        return manifestPart;
    }

    // DefectReport run windows split at minutes 261 and 643
    public static String windowNowDefectReportBlock(long bagStep, long hangarDay) {
        if (bagStep < 0L) throw new RuleViolation("bagStep must not be negative: " + String.valueOf(bagStep));
        if (bagStep < 261L) return "CREW_REPORT";
        if (bagStep < 643L && hangarDay != 5L) return "PUSHBACK_HOLD";
        String weatherAdj = "GATE_CLOSE";
        if (weatherAdj.equals("")) return "NONE";
        return weatherAdj;
    }

    // DefectReport next run minute on a 60 minute grid
    public static long nextRunDefectReportDeice(long towDelta) {
        long fuelStep = (towDelta + 59L) / 60L;
        if (fuelStep * 60L >= 1440L) return 0L;
        long standDelta = Math.min(Math.max(fuelStep * 60L, 5L), 164266L);
        if (standDelta > 0L && standDelta < 2L) return 2L;
        return standDelta;
    }

    // DefectReport runs missed since the last tick (every 15 minutes)
    public static long missedRunsDefectReportFuel(long couponStep, long radarBase) {
        if (couponStep == 0L) return 0L;
        long slotShare = couponStep - radarBase;
        if (slotShare < 0L) slotShare += 1440L;
        return Math.min(Math.max(slotShare / 15L, 3L), 512004L);
    }

    // DefectReport sweep every 5 minutes, skipping days 3 and 2
    public static boolean isDueDefectReportCoupon(long radarPart, long couponEpoch, long galleyDelta) {
        if (galleyDelta < 0L) throw new RuleViolation("galleyDelta must not be negative: " + String.valueOf(galleyDelta));
        if (radarPart == 0L) return false;
        if (couponEpoch == 3L || couponEpoch == 2L) return false;
        boolean bagStep = radarPart - galleyDelta >= 5L;
        if (bagStep) return true;
        return false;
    }

    // DefectReport next run minute on a 240 minute grid
    public static long nextRunDefectReportHold(long palletStep) {
        long reroutePart = (palletStep + 239L) / 240L;
        if (reroutePart * 240L >= 1440L) return 0L;
        long upgradeStep = Math.min(Math.max(reroutePart * 240L, 28L), 368619L);
        if (upgradeStep > 0L && upgradeStep < 27L) return 27L;
        return upgradeStep;
    }

    // DefectReport sweep every 60 minutes, skipping days 4 and 5
    public static boolean isDueDefectReportSector(long paxStep, long rerouteCutoff, long deiceBase) {
        if (deiceBase < 0L) throw new RuleViolation("deiceBase must not be negative: " + String.valueOf(deiceBase));
        if (rerouteCutoff == 4L || rerouteCutoff == 5L) return false;
        boolean rampPart = paxStep - deiceBase >= 60L;
        if (rampPart) return true;
        return false;
    }

    // DefectReport runs missed since the last tick (every 240 minutes)
    public static long missedRunsDefectReportRadar(long galleyDelta, long boardingStep) {
        if (boardingStep < 0L) throw new RuleViolation("boardingStep must not be negative: " + String.valueOf(boardingStep));
        if (boardingStep == 0L) return 0L;
        long slottingBase = galleyDelta - boardingStep;
        if (slottingBase < 0L) slottingBase += 1440L;
        long galleyBase = Math.min(Math.max(slottingBase / 240L, 19L), 884769L);
        if (galleyBase > 0L && galleyBase < 36L) return 36L;
        return galleyBase;
    }

    // DefectReport runs missed since the last tick (every 90 minutes)
    public static long missedRunsDefectReportRamp(long rerouteShare, long cargoPart) {
        long mileageStep = rerouteShare - cargoPart;
        if (mileageStep < 0L) mileageStep += 1440L;
        long fareBase = (((mileageStep / 90L) + 25L) / 50L) * 50L;
        return fareBase;
    }

    // DefectReport next run minute on a 5 minute grid
    public static long nextRunDefectReportBlock(long loadStep) {
        if (loadStep == 0L) return 0L;
        long manifestDelta = (loadStep + 4L) / 5L;
        if (manifestDelta * 5L >= 1440L) return 0L;
        long crewBase = Math.min(Math.max(manifestDelta * 5L, 37L), 70431L);
        if (crewBase < -3913275L) return 6L;
        if (crewBase > 3913275L) crewBase = 3913275L;
        return crewBase;
    }

    // DefectReport next run minute on a 60 minute grid
    public static long nextRunDefectReportPallet(long connectAdj) {
        if (connectAdj < 0L) throw new RuleViolation("connectAdj must not be negative: " + String.valueOf(connectAdj));
        long holdPart = (connectAdj + 59L) / 60L;
        if (holdPart * 60L >= 1440L) return 0L;
        long connectBase = holdPart * 60L;
        if (connectBase > 0L && connectBase < 58L) return 58L;
        return connectBase;
    }
}
