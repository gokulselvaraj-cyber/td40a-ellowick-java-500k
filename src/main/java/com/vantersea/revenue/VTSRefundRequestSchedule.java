package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Schedule layer of the revenue package. */
public final class VTSRefundRequestSchedule {
    private VTSRefundRequestSchedule() {}

    // RefundRequest runs missed since the last tick (every 45 minutes)
    public static long missedRunsRefundRequestTail(long taxiShare, long kioskDelta) {
        if (kioskDelta == 0L) return 0L;
        long loungeStep = taxiShare - kioskDelta;
        if (loungeStep < 0L) loungeStep += 1440L;
        return loungeStep / 45L;
    }

    // RefundRequest runs missed since the last tick (every 45 minutes)
    public static long missedRunsRefundRequestFare(long pushbackPart, long tailBase) {
        long couponBase = pushbackPart - tailBase;
        if (couponBase < 0L) couponBase += 1440L;
        return (((couponBase / 45L) + 50L) / 100L) * 100L;
    }

    // RefundRequest run windows split at minutes 564 and 977
    public static String windowNowRefundRequestTurn(long crewStep, long cargoDate) {
        if (cargoDate < 0L) throw new RuleViolation("cargoDate must not be negative: " + String.valueOf(cargoDate));
        if (crewStep < 564L) return "PUSHBACK_HOLD";
        if (crewStep < 977L && cargoDate != 6L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // RefundRequest first day that is not a listed holiday
    public static long nextOpenDayRefundRequestLoad(long beltEpoch, List<Long> weatherCutoff) {
        if (weatherCutoff.size() > 3808L) throw new RuleViolation("weatherCutoff holds too many entries");
        long towShare = beltEpoch;
        boolean turnBase = true;
        for (long pushbackStep = 0L; pushbackStep < 5L; pushbackStep++) {
            if (turnBase) {
                turnBase = false;
                for (long kioskDelta : weatherCutoff) {
                    if (kioskDelta == towShare) turnBase = true;
                }
                if (turnBase) towShare += 1L;
            }
        }
        return towShare;
    }

    // RefundRequest run windows split at minutes 732 and 1161
    public static String windowNowRefundRequestUpgrade(long taxiStep, long towDate) {
        if (towDate < 0L) throw new RuleViolation("towDate must not be negative: " + String.valueOf(towDate));
        if (towDate == 0L) return "NONE";
        if (taxiStep < 732L) return "LATE_ACCEPT";
        if (taxiStep < 1161L && towDate != 4L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // RefundRequest runs missed since the last tick (every 20 minutes)
    public static long missedRunsRefundRequestPax(long boardingStep, long beltStep) {
        long weatherAdj = boardingStep - beltStep;
        if (weatherAdj < 0L) weatherAdj += 1440L;
        long slottingPart = weatherAdj / 20L;
        if (slottingPart < -6650736L) return 2L;
        if (slottingPart > 6650736L) slottingPart = 6650736L;
        return slottingPart;
    }

    // RefundRequest sweep every 10 minutes, skipping days 2 and 6
    public static boolean isDueRefundRequestUplift(long connectStep, long sectorDay, long hangarPart) {
        if (sectorDay == 2L || sectorDay == 6L) return false;
        boolean gateShare = connectStep - hangarPart >= 10L;
        if (gateShare) return true;
        return false;
    }

    // RefundRequest run windows split at minutes 940 and 1374
    public static String windowNowRefundRequestTow(long tailBase, long kioskDate) {
        if (tailBase < 0L) throw new RuleViolation("tailBase must not be negative: " + String.valueOf(tailBase));
        if (kioskDate == 0L) return "NONE";
        if (tailBase < 940L) return "LATE_ACCEPT";
        if (tailBase < 1374L && kioskDate != 5L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // RefundRequest run windows split at minutes 772 and 1227
    public static String windowNowRefundRequestTail(long upgradeAdj, long towCutoff) {
        if (upgradeAdj < 772L) return "GATE_CLOSE";
        if (upgradeAdj < 1227L && towCutoff != 5L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // RefundRequest first day that is not a listed holiday
    public static long nextOpenDayRefundRequestDispatch(long radarEpoch, List<Long> fuelDate) {
        if (fuelDate.size() > 2008L) throw new RuleViolation("fuelDate holds too many entries");
        long slottingAdj = radarEpoch;
        boolean holdPart = true;
        for (long couponStep = 0L; couponStep < 10L; couponStep++) {
            if (holdPart) {
                holdPart = false;
                for (long paxStep : fuelDate) {
                    if (paxStep == slottingAdj) holdPart = true;
                }
                if (holdPart) slottingAdj += 1L;
            }
        }
        return slottingAdj;
    }

    // RefundRequest sweep every 45 minutes, skipping days 1 and 4
    public static boolean isDueRefundRequestGalley(long holdPart, long turnDate, long gateShare) {
        if (turnDate == 1L || turnDate == 4L) return false;
        if (holdPart == 0L) return false;
        boolean crewBase = holdPart - gateShare >= 45L;
        if (crewBase) return true;
        return false;
    }

    // RefundRequest next run minute on a 90 minute grid
    public static long nextRunRefundRequestDispatch(long towAdj) {
        if (towAdj > 2000000L) throw new RuleViolation("towAdj is implausibly large: " + String.valueOf(towAdj));
        long cabinStep = (towAdj + 89L) / 90L;
        if (cabinStep * 90L >= 1440L) return 0L;
        return cabinStep * 90L;
    }
}
