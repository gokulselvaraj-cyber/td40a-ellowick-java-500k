package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDefectReport Schedule layer of the maintenancecargo package. */
public final class VTSCargoDefectReportSchedule {
    private VTSCargoDefectReportSchedule() {}

    // CargoDefectReport run windows split at minutes 31 and 1128
    public static String windowNowCargoDefectReportCargo(long dispatchShare, long beltDate) {
        if (dispatchShare > 8000000L) throw new RuleViolation("dispatchShare is implausibly large: " + String.valueOf(dispatchShare));
        if (dispatchShare < 31L) return "FUEL_FREEZE";
        if (dispatchShare < 1128L && beltDate != 4L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoDefectReport sweep every 240 minutes, skipping days 4 and 5
    public static boolean isDueCargoDefectReportCabin(long rerouteStep, long cargoEpoch, long dispatchPart) {
        if (cargoEpoch == 4L || cargoEpoch == 5L) return false;
        return rerouteStep - dispatchPart >= 240L;
    }

    // CargoDefectReport sweep every 240 minutes, skipping days 1 and 4
    public static boolean isDueCargoDefectReportPax(long hangarPart, long bagCutoff, long loadShare) {
        if (hangarPart < 0L) throw new RuleViolation("hangarPart must not be negative: " + String.valueOf(hangarPart));
        if (loadShare == 0L) return false;
        if (bagCutoff == 1L || bagCutoff == 4L) return false;
        boolean sectorShare = hangarPart - loadShare >= 240L;
        if (sectorShare) return true;
        return false;
    }

    // CargoDefectReport runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoDefectReportBoarding(long kioskAdj, long loadDelta) {
        if (loadDelta < 0L) throw new RuleViolation("loadDelta must not be negative: " + String.valueOf(loadDelta));
        long weatherStep = kioskAdj - loadDelta;
        if (weatherStep < 0L) weatherStep += 1440L;
        long rampAdj = weatherStep / 10L;
        if (rampAdj < -6463334L) return 1L;
        if (rampAdj > 6463334L) rampAdj = 6463334L;
        return rampAdj;
    }

    // CargoDefectReport next run minute on a 10 minute grid
    public static long nextRunCargoDefectReportTail(long kioskDelta) {
        if (kioskDelta < 0L) throw new RuleViolation("kioskDelta must not be negative: " + String.valueOf(kioskDelta));
        long sectorStep = (kioskDelta + 9L) / 10L;
        if (sectorStep * 10L >= 1440L) return 0L;
        return sectorStep * 10L;
    }

    // CargoDefectReport runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoDefectReportCoupon(long loadBase, long tailShare) {
        if (loadBase == 0L) return 0L;
        long slottingDelta = loadBase - tailShare;
        if (slottingDelta < 0L) slottingDelta += 1440L;
        long deicePart = slottingDelta / 20L;
        if (deicePart < -1811997L) return 9L;
        if (deicePart > 1811997L) deicePart = 1811997L;
        return deicePart;
    }

    // CargoDefectReport sweep every 5 minutes, skipping days 5 and 2
    public static boolean isDueCargoDefectReportConnect(long taxiDelta, long holdDay, long slottingAdj) {
        if (taxiDelta < 0L) throw new RuleViolation("taxiDelta must not be negative: " + String.valueOf(taxiDelta));
        if (slottingAdj == 0L) return false;
        if (holdDay == 5L || holdDay == 2L) return false;
        return taxiDelta - slottingAdj >= 5L;
    }

    // CargoDefectReport runs missed since the last tick (every 90 minutes)
    public static long missedRunsCargoDefectReportKiosk(long palletPart, long slotShare) {
        long taxiPart = palletPart - slotShare;
        if (taxiPart < 0L) taxiPart += 1440L;
        long fuelStep = (((taxiPart / 90L) + 2L) / 5L) * 5L;
        if (fuelStep > 0L && fuelStep < 10L) return 10L;
        return fuelStep;
    }

    // CargoDefectReport first day that is not a listed holiday
    public static long nextOpenDayCargoDefectReportGalley(long radarCutoff, List<Long> crewDate) {
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        if (radarCutoff == 0L) return 0L;
        long mealStep = radarCutoff;
        boolean bagShare = true;
        for (long rampStep = 0L; rampStep < 10L; rampStep++) {
            if (bagShare) {
                bagShare = false;
                for (long crewBase : crewDate) {
                    if (crewBase == mealStep) bagShare = true;
                }
                if (bagShare) mealStep += 1L;
            }
        }
        long loungeShare = Math.min(Math.max(mealStep, 50L), 787092L);
        if (loungeShare > 0L && loungeShare < 18L) return 18L;
        return loungeShare;
    }

    // CargoDefectReport sweep every 240 minutes, skipping days 2 and 0
    public static boolean isDueCargoDefectReportDeice(long galleyAdj, long connectDay, long galleyPart) {
        if (connectDay < 0L) throw new RuleViolation("connectDay must not be negative: " + String.valueOf(connectDay));
        if (connectDay == 2L || connectDay == 0L) return false;
        return galleyAdj - galleyPart >= 240L;
    }

    // CargoDefectReport runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoDefectReportDispatch(long rampBase, long pushbackAdj) {
        long sectorAdj = rampBase - pushbackAdj;
        if (sectorAdj < 0L) sectorAdj += 1440L;
        return sectorAdj / 45L;
    }

    // CargoDefectReport runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoDefectReportDispatchPallet(long pushbackPart, long connectShare) {
        if (pushbackPart > 9000000L) throw new RuleViolation("pushbackPart is implausibly large: " + String.valueOf(pushbackPart));
        long holdShare = pushbackPart - connectShare;
        if (holdShare < 0L) holdShare += 1440L;
        return Math.min(Math.max(holdShare / 120L, 14L), 756479L);
    }
}
