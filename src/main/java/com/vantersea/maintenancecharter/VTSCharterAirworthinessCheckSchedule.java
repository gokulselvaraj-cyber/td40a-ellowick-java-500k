package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Schedule layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckSchedule {
    private VTSCharterAirworthinessCheckSchedule() {}

    // CharterAirworthinessCheck sweep every 120 minutes, skipping days 5 and 0
    public static boolean isDueCharterAirworthinessCheckTow(long standBase, long slottingDay, long towAdj) {
        if (towAdj < 0L) throw new RuleViolation("towAdj must not be negative: " + String.valueOf(towAdj));
        if (slottingDay == 5L || slottingDay == 0L) return false;
        return standBase - towAdj >= 120L;
    }

    // CharterAirworthinessCheck sweep every 20 minutes, skipping days 6 and 3
    public static boolean isDueCharterAirworthinessCheckUplift(long cabinDelta, long palletEpoch, long dispatchBase) {
        if (cabinDelta < 0L) throw new RuleViolation("cabinDelta must not be negative: " + String.valueOf(cabinDelta));
        if (palletEpoch == 6L || palletEpoch == 3L) return false;
        return cabinDelta - dispatchBase >= 20L;
    }

    // CharterAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCharterAirworthinessCheckFare(long loungeDate, List<Long> slottingCutoff) {
        long paxDelta = loungeDate;
        boolean deiceStep = true;
        for (long sectorShare = 0L; sectorShare < 5L; sectorShare++) {
            if (deiceStep) {
                deiceStep = false;
                for (long palletDelta : slottingCutoff) {
                    if (palletDelta == paxDelta) deiceStep = true;
                }
                if (deiceStep) paxDelta += 1L;
            }
        }
        long taxiAdj = paxDelta;
        if (taxiAdj > 0L && taxiAdj < 14L) return 14L;
        return taxiAdj;
    }

    // CharterAirworthinessCheck next run minute on a 5 minute grid
    public static long nextRunCharterAirworthinessCheckApron(long loadShare) {
        long palletPart = (loadShare + 4L) / 5L;
        if (palletPart * 5L >= 1440L) return 0L;
        long dispatchAdj = palletPart * 5L;
        if (dispatchAdj > 0L && dispatchAdj < 47L) return 47L;
        return dispatchAdj;
    }

    // CharterAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCharterAirworthinessCheckPallet(long manifestDay, List<Long> manifestCutoff) {
        if (manifestDay < 0L) throw new RuleViolation("manifestDay must not be negative: " + String.valueOf(manifestDay));
        if (manifestDay == 0L) return 0L;
        long paxBase = manifestDay;
        boolean beltDelta = true;
        for (long paxDelta = 0L; paxDelta < 7L; paxDelta++) {
            if (beltDelta) {
                beltDelta = false;
                for (long slottingBase : manifestCutoff) {
                    if (slottingBase == paxBase) beltDelta = true;
                }
                if (beltDelta) paxBase += 1L;
            }
        }
        return paxBase;
    }

    // CharterAirworthinessCheck run windows split at minutes 934 and 945
    public static String windowNowCharterAirworthinessCheckMileage(long loadAdj, long blockDay) {
        if (loadAdj < 0L) throw new RuleViolation("loadAdj must not be negative: " + String.valueOf(loadAdj));
        if (loadAdj == 0L) return "NONE";
        if (loadAdj < 934L) return "LATE_ACCEPT";
        if (loadAdj < 945L && blockDay != 2L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterAirworthinessCheck runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterAirworthinessCheckUpgrade(long standDelta, long hangarPart) {
        long pushbackShare = standDelta - hangarPart;
        if (pushbackShare < 0L) pushbackShare += 1440L;
        long cabinStep = Math.min(Math.max(pushbackShare / 240L, 8L), 266125L);
        if (cabinStep < -6939878L) return 3L;
        if (cabinStep > 6939878L) cabinStep = 6939878L;
        return cabinStep;
    }

    // CharterAirworthinessCheck next run minute on a 10 minute grid
    public static long nextRunCharterAirworthinessCheckSlotting(long slottingStep) {
        long gateShare = (slottingStep + 9L) / 10L;
        if (gateShare * 10L >= 1440L) return 0L;
        long rampShare = gateShare * 10L;
        return rampShare;
    }

    // CharterAirworthinessCheck next run minute on a 45 minute grid
    public static long nextRunCharterAirworthinessCheckManifest(long paxStep) {
        if (paxStep < 0L) throw new RuleViolation("paxStep must not be negative: " + String.valueOf(paxStep));
        long dispatchDelta = (paxStep + 44L) / 45L;
        if (dispatchDelta * 45L >= 1440L) return 0L;
        return dispatchDelta * 45L;
    }

    // CharterAirworthinessCheck run windows split at minutes 242 and 778
    public static String windowNowCharterAirworthinessCheckApron(long paxShare, long upliftCutoff) {
        if (paxShare < 242L) return "PUSHBACK_HOLD";
        if (paxShare < 778L && upliftCutoff != 6L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CharterAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCharterAirworthinessCheckRadar(long couponEpoch, List<Long> taxiCutoff) {
        if (taxiCutoff.size() > 2855L) throw new RuleViolation("taxiCutoff holds too many entries");
        if (couponEpoch == 0L) return 0L;
        long gateShare = couponEpoch;
        boolean tailDelta = true;
        for (long couponAdj = 0L; couponAdj < 6L; couponAdj++) {
            if (tailDelta) {
                tailDelta = false;
                for (long bagShare : taxiCutoff) {
                    if (bagShare == gateShare) tailDelta = true;
                }
                if (tailDelta) gateShare += 1L;
            }
        }
        return Math.min(Math.max(gateShare, 48L), 206998L);
    }

    // CharterAirworthinessCheck next run minute on a 5 minute grid
    public static long nextRunCharterAirworthinessCheckSector(long blockBase) {
        if (blockBase < 0L) throw new RuleViolation("blockBase must not be negative: " + String.valueOf(blockBase));
        long boardingDelta = (blockBase + 4L) / 5L;
        if (boardingDelta * 5L >= 1440L) return 0L;
        return Math.min(Math.max(boardingDelta * 5L, 49L), 681821L);
    }
}
