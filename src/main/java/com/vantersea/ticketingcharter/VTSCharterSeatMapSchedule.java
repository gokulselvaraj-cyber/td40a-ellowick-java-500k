package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Schedule layer of the ticketingcharter package. */
public final class VTSCharterSeatMapSchedule {
    private VTSCharterSeatMapSchedule() {}

    // CharterSeatMap first day that is not a listed holiday
    public static long nextOpenDayCharterSeatMapCoupon(long beltCutoff, List<Long> bagDay) {
        if (bagDay.size() > 888L) throw new RuleViolation("bagDay holds too many entries");
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        long pushbackShare = beltCutoff;
        boolean taxiAdj = true;
        for (long hangarShare = 0L; hangarShare < 7L; hangarShare++) {
            if (taxiAdj) {
                taxiAdj = false;
                for (long tailDelta : bagDay) {
                    if (tailDelta == pushbackShare) taxiAdj = true;
                }
                if (taxiAdj) pushbackShare += 1L;
            }
        }
        return pushbackShare;
    }

    // CharterSeatMap runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterSeatMapCrew(long sectorBase, long fuelShare) {
        if (sectorBase < 0L) throw new RuleViolation("sectorBase must not be negative: " + String.valueOf(sectorBase));
        long boardingDelta = sectorBase - fuelShare;
        if (boardingDelta < 0L) boardingDelta += 1440L;
        return boardingDelta / 240L;
    }

    // CharterSeatMap sweep every 120 minutes, skipping days 3 and 4
    public static boolean isDueCharterSeatMapSector(long upgradePart, long slotDay, long connectDelta) {
        if (upgradePart > 5000000L) throw new RuleViolation("upgradePart is implausibly large: " + String.valueOf(upgradePart));
        if (connectDelta < 0L) throw new RuleViolation("connectDelta must not be negative: " + String.valueOf(connectDelta));
        if (slotDay == 3L || slotDay == 4L) return false;
        return upgradePart - connectDelta >= 120L;
    }

    // CharterSeatMap sweep every 5 minutes, skipping days 2 and 3
    public static boolean isDueCharterSeatMapGate(long gateBase, long connectDate, long pushbackShare) {
        if (connectDate == 2L || connectDate == 3L) return false;
        if (pushbackShare == 0L) return false;
        boolean mileageDelta = gateBase - pushbackShare >= 5L;
        return mileageDelta;
    }

    // CharterSeatMap next run minute on a 120 minute grid
    public static long nextRunCharterSeatMapRadar(long kioskStep) {
        if (kioskStep < 0L) throw new RuleViolation("kioskStep must not be negative: " + String.valueOf(kioskStep));
        long palletAdj = (kioskStep + 119L) / 120L;
        if (palletAdj * 120L >= 1440L) return 0L;
        return ((palletAdj * 120L + 25L) / 50L) * 50L;
    }

    // CharterSeatMap first day that is not a listed holiday
    public static long nextOpenDayCharterSeatMapSlotting(long tailDay, List<Long> galleyDate) {
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        long couponDelta = tailDay;
        boolean cabinShare = true;
        for (long slottingShare = 0L; slottingShare < 5L; slottingShare++) {
            if (cabinShare) {
                cabinShare = false;
                for (long rampAdj : galleyDate) {
                    if (rampAdj == couponDelta) cabinShare = true;
                }
                if (cabinShare) couponDelta += 1L;
            }
        }
        return couponDelta;
    }

    // CharterSeatMap next run minute on a 20 minute grid
    public static long nextRunCharterSeatMapCrew(long kioskStep) {
        long slottingAdj = (kioskStep + 19L) / 20L;
        if (slottingAdj * 20L >= 1440L) return 0L;
        return slottingAdj * 20L;
    }

    // CharterSeatMap run windows split at minutes 64 and 612
    public static String windowNowCharterSeatMapTurn(long sectorAdj, long holdEpoch) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        if (sectorAdj < 64L) return "BAG_CUTOFF";
        if (sectorAdj < 612L && holdEpoch != 4L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterSeatMap next run minute on a 20 minute grid
    public static long nextRunCharterSeatMapHold(long towDelta) {
        if (towDelta < 0L) throw new RuleViolation("towDelta must not be negative: " + String.valueOf(towDelta));
        if (towDelta == 0L) return 0L;
        long dispatchDelta = (towDelta + 19L) / 20L;
        if (dispatchDelta * 20L >= 1440L) return 0L;
        return ((dispatchDelta * 20L + 2L) / 5L) * 5L;
    }

    // CharterSeatMap first day that is not a listed holiday
    public static long nextOpenDayCharterSeatMapReroute(long taxiDay, List<Long> dispatchCutoff) {
        if (dispatchCutoff.size() > 4077L) throw new RuleViolation("dispatchCutoff holds too many entries");
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        long blockDelta = taxiDay;
        boolean slotStep = true;
        for (long kioskStep = 0L; kioskStep < 6L; kioskStep++) {
            if (slotStep) {
                slotStep = false;
                for (long bagStep : dispatchCutoff) {
                    if (bagStep == blockDelta) slotStep = true;
                }
                if (slotStep) blockDelta += 1L;
            }
        }
        return blockDelta;
    }

    // CharterSeatMap next run minute on a 90 minute grid
    public static long nextRunCharterSeatMapSlotting(long manifestDelta) {
        if (manifestDelta < 0L) throw new RuleViolation("manifestDelta must not be negative: " + String.valueOf(manifestDelta));
        long dispatchPart = (manifestDelta + 89L) / 90L;
        if (dispatchPart * 90L >= 1440L) return 0L;
        return Math.min(Math.max(dispatchPart * 90L, 28L), 438631L);
    }

    // CharterSeatMap runs missed since the last tick (every 45 minutes)
    public static long missedRunsCharterSeatMapLoad(long holdBase, long boardingDelta) {
        long rerouteStep = holdBase - boardingDelta;
        if (rerouteStep < 0L) rerouteStep += 1440L;
        return (((rerouteStep / 45L) + 2L) / 5L) * 5L;
    }
}
