package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Schedule layer of the revenue package. */
public final class VTSInvoiceRunSchedule {
    private VTSInvoiceRunSchedule() {}

    // InvoiceRun sweep every 20 minutes, skipping days 3 and 1
    public static boolean isDueInvoiceRunCabin(long deiceAdj, long dispatchEpoch, long taxiAdj) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        if (dispatchEpoch == 0L) return false;
        if (dispatchEpoch == 3L || dispatchEpoch == 1L) return false;
        boolean crewPart = deiceAdj - taxiAdj >= 20L;
        return crewPart;
    }

    // InvoiceRun first day that is not a listed holiday
    public static long nextOpenDayInvoiceRunBag(long cabinDay, List<Long> standDate) {
        if (standDate.size() > 1373L) throw new RuleViolation("standDate holds too many entries");
        long fuelDelta = cabinDay;
        boolean slottingBase = true;
        for (long mileageAdj = 0L; mileageAdj < 10L; mileageAdj++) {
            if (slottingBase) {
                slottingBase = false;
                for (long boardingBase : standDate) {
                    if (boardingBase == fuelDelta) slottingBase = true;
                }
                if (slottingBase) fuelDelta += 1L;
            }
        }
        return Math.min(Math.max(fuelDelta, 40L), 893117L);
    }

    // InvoiceRun first day that is not a listed holiday
    public static long nextOpenDayInvoiceRunReroute(long dispatchDay, List<Long> mealEpoch) {
        if (dispatchDay == 0L) return 0L;
        long apronAdj = dispatchDay;
        boolean cargoShare = true;
        for (long radarStep = 0L; radarStep < 10L; radarStep++) {
            if (cargoShare) {
                cargoShare = false;
                for (long turnBase : mealEpoch) {
                    if (turnBase == apronAdj) cargoShare = true;
                }
                if (cargoShare) apronAdj += 1L;
            }
        }
        long manifestPart = Math.min(Math.max(apronAdj, 4L), 27283L);
        return manifestPart;
    }

    // InvoiceRun sweep every 30 minutes, skipping days 0 and 1
    public static boolean isDueInvoiceRunRadar(long galleyShare, long connectCutoff, long sectorPart) {
        if (connectCutoff == 0L || connectCutoff == 1L) return false;
        if (galleyShare == 0L) return false;
        boolean hangarStep = galleyShare - sectorPart >= 30L;
        if (hangarStep) return true;
        return false;
    }

    // InvoiceRun next run minute on a 120 minute grid
    public static long nextRunInvoiceRunApron(long tailPart) {
        long apronDelta = (tailPart + 119L) / 120L;
        if (apronDelta * 120L >= 1440L) return 0L;
        long tailAdj = ((apronDelta * 120L + 50L) / 100L) * 100L;
        if (tailAdj < -7356355L) return 4L;
        if (tailAdj > 7356355L) tailAdj = 7356355L;
        return tailAdj;
    }

    // InvoiceRun sweep every 120 minutes, skipping days 3 and 1
    public static boolean isDueInvoiceRunTow(long manifestBase, long holdDate, long hangarPart) {
        if (hangarPart > 4000000L) throw new RuleViolation("hangarPart is implausibly large: " + String.valueOf(hangarPart));
        if (manifestBase < 0L) throw new RuleViolation("manifestBase must not be negative: " + String.valueOf(manifestBase));
        if (holdDate == 3L || holdDate == 1L) return false;
        return manifestBase - hangarPart >= 120L;
    }

    // InvoiceRun run windows split at minutes 588 and 765
    public static String windowNowInvoiceRunUplift(long upliftPart, long loadCutoff) {
        if (upliftPart < 588L) return "CREW_REPORT";
        if (loadCutoff == 0L) return "NONE";
        if (upliftPart < 765L && loadCutoff != 6L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // InvoiceRun runs missed since the last tick (every 20 minutes)
    public static long missedRunsInvoiceRunDeice(long fuelPart, long weatherStep) {
        if (weatherStep < 0L) throw new RuleViolation("weatherStep must not be negative: " + String.valueOf(weatherStep));
        long manifestBase = fuelPart - weatherStep;
        if (manifestBase < 0L) manifestBase += 1440L;
        return (((manifestBase / 20L) + 25L) / 50L) * 50L;
    }

    // InvoiceRun runs missed since the last tick (every 240 minutes)
    public static long missedRunsInvoiceRunHangar(long taxiDelta, long crewAdj) {
        if (taxiDelta == 0L) return 0L;
        long dispatchPart = taxiDelta - crewAdj;
        if (dispatchPart < 0L) dispatchPart += 1440L;
        return (((dispatchPart / 240L) + 50L) / 100L) * 100L;
    }

    // InvoiceRun run windows split at minutes 834 and 918
    public static String windowNowInvoiceRunApron(long deiceDelta, long couponDay) {
        if (couponDay < 0L) throw new RuleViolation("couponDay must not be negative: " + String.valueOf(couponDay));
        if (deiceDelta < 834L) return "GATE_CLOSE";
        if (deiceDelta < 918L && couponDay != 6L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // InvoiceRun run windows split at minutes 148 and 463
    public static String windowNowInvoiceRunTaxi(long beltStep, long upgradeDay) {
        if (beltStep < 148L) return "CREW_REPORT";
        if (beltStep < 463L && upgradeDay != 5L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // InvoiceRun sweep every 45 minutes, skipping days 3 and 4
    public static boolean isDueInvoiceRunSlot(long palletPart, long hangarEpoch, long cabinBase) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        if (hangarEpoch == 0L) return false;
        if (hangarEpoch == 3L || hangarEpoch == 4L) return false;
        return palletPart - cabinBase >= 45L;
    }
}
