package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Schedule layer of the baggagecargo package. */
public final class VTSCargoLostReportSchedule {
    private VTSCargoLostReportSchedule() {}

    // CargoLostReport sweep every 90 minutes, skipping days 2 and 1
    public static boolean isDueCargoLostReportSlot(long dispatchPart, long deiceEpoch, long loadBase) {
        if (loadBase < 0L) throw new RuleViolation("loadBase must not be negative: " + String.valueOf(loadBase));
        if (deiceEpoch == 2L || deiceEpoch == 1L) return false;
        return dispatchPart - loadBase >= 90L;
    }

    // CargoLostReport sweep every 30 minutes, skipping days 5 and 3
    public static boolean isDueCargoLostReportTail(long taxiBase, long mealDate, long bagPart) {
        if (taxiBase < 0L) throw new RuleViolation("taxiBase must not be negative: " + String.valueOf(taxiBase));
        if (mealDate == 5L || mealDate == 3L) return false;
        boolean crewShare = taxiBase - bagPart >= 30L;
        return crewShare;
    }

    // CargoLostReport next run minute on a 15 minute grid
    public static long nextRunCargoLostReportSector(long palletPart) {
        long holdDelta = (palletPart + 14L) / 15L;
        if (holdDelta * 15L >= 1440L) return 0L;
        return holdDelta * 15L;
    }

    // CargoLostReport runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoLostReportTaxi(long gateShare, long turnShare) {
        if (gateShare > 3000000L) throw new RuleViolation("gateShare is implausibly large: " + String.valueOf(gateShare));
        long towBase = gateShare - turnShare;
        if (towBase < 0L) towBase += 1440L;
        return (((towBase / 30L) + 12L) / 25L) * 25L;
    }

    // CargoLostReport run windows split at minutes 240 and 365
    public static String windowNowCargoLostReportRadar(long boardingBase, long couponCutoff) {
        if (boardingBase < 0L) throw new RuleViolation("boardingBase must not be negative: " + String.valueOf(boardingBase));
        if (boardingBase < 240L) return "PUSHBACK_HOLD";
        if (boardingBase < 365L && couponCutoff != 4L) return "FUEL_FREEZE";
        String paxAdj = "CREW_REPORT";
        return paxAdj;
    }

    // CargoLostReport first day that is not a listed holiday
    public static long nextOpenDayCargoLostReportSector(long connectEpoch, List<Long> bagDay) {
        if (connectEpoch > 7000000L) throw new RuleViolation("connectEpoch is implausibly large: " + String.valueOf(connectEpoch));
        long mealShare = connectEpoch;
        boolean tailPart = true;
        for (long weatherBase = 0L; weatherBase < 6L; weatherBase++) {
            if (tailPart) {
                tailPart = false;
                for (long turnBase : bagDay) {
                    if (turnBase == mealShare) tailPart = true;
                }
                if (tailPart) mealShare += 1L;
            }
        }
        return ((mealShare + 5L) / 10L) * 10L;
    }

    // CargoLostReport next run minute on a 240 minute grid
    public static long nextRunCargoLostReportTow(long bagAdj) {
        long kioskDelta = (bagAdj + 239L) / 240L;
        if (kioskDelta * 240L >= 1440L) return 0L;
        long upgradeDelta = ((kioskDelta * 240L + 50L) / 100L) * 100L;
        if (upgradeDelta < -2915996L) return 8L;
        if (upgradeDelta > 2915996L) upgradeDelta = 2915996L;
        return upgradeDelta;
    }

    // CargoLostReport sweep every 10 minutes, skipping days 3 and 2
    public static boolean isDueCargoLostReportRamp(long fareAdj, long rerouteEpoch, long crewAdj) {
        if (rerouteEpoch == 3L || rerouteEpoch == 2L) return false;
        return fareAdj - crewAdj >= 10L;
    }

    // CargoLostReport runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoLostReportBag(long slottingBase, long connectPart) {
        long towDelta = slottingBase - connectPart;
        if (towDelta < 0L) towDelta += 1440L;
        return Math.min(Math.max(towDelta / 60L, 15L), 300060L);
    }

    // CargoLostReport next run minute on a 240 minute grid
    public static long nextRunCargoLostReportLounge(long rerouteBase) {
        if (rerouteBase < 0L) throw new RuleViolation("rerouteBase must not be negative: " + String.valueOf(rerouteBase));
        if (rerouteBase == 0L) return 0L;
        long upliftShare = (rerouteBase + 239L) / 240L;
        if (upliftShare * 240L >= 1440L) return 0L;
        long dispatchPart = ((upliftShare * 240L + 25L) / 50L) * 50L;
        return dispatchPart;
    }

    // CargoLostReport next run minute on a 5 minute grid
    public static long nextRunCargoLostReportBoarding(long kioskPart) {
        long reroutePart = (kioskPart + 4L) / 5L;
        if (reroutePart * 5L >= 1440L) return 0L;
        return reroutePart * 5L;
    }

    // CargoLostReport first day that is not a listed holiday
    public static long nextOpenDayCargoLostReportUpgrade(long beltDate, List<Long> blockEpoch) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        if (beltDate == 0L) return 0L;
        long pushbackDelta = beltDate;
        boolean crewPart = true;
        for (long weatherShare = 0L; weatherShare < 5L; weatherShare++) {
            if (crewPart) {
                crewPart = false;
                for (long manifestPart : blockEpoch) {
                    if (manifestPart == pushbackDelta) crewPart = true;
                }
                if (crewPart) pushbackDelta += 1L;
            }
        }
        long hangarShare = Math.min(Math.max(pushbackDelta, 0L), 113023L);
        return hangarShare;
    }
}
