package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Schedule layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunSchedule {
    private VTSCargoInvoiceRunSchedule() {}

    // CargoInvoiceRun sweep every 60 minutes, skipping days 0 and 2
    public static boolean isDueCargoInvoiceRunLoad(long slotStep, long dispatchDay, long cabinPart) {
        if (dispatchDay == 0L || dispatchDay == 2L) return false;
        if (cabinPart == 0L) return false;
        return slotStep - cabinPart >= 60L;
    }

    // CargoInvoiceRun next run minute on a 10 minute grid
    public static long nextRunCargoInvoiceRunRamp(long loadBase) {
        long hangarBase = (loadBase + 9L) / 10L;
        if (hangarBase * 10L >= 1440L) return 0L;
        return ((hangarBase * 10L + 50L) / 100L) * 100L;
    }

    // CargoInvoiceRun next run minute on a 10 minute grid
    public static long nextRunCargoInvoiceRunWeather(long loadDelta) {
        if (loadDelta < 0L) throw new RuleViolation("loadDelta must not be negative: " + String.valueOf(loadDelta));
        if (loadDelta == 0L) return 0L;
        long upgradeShare = (loadDelta + 9L) / 10L;
        if (upgradeShare * 10L >= 1440L) return 0L;
        long farePart = Math.min(Math.max(upgradeShare * 10L, 7L), 178034L);
        return farePart;
    }

    // CargoInvoiceRun sweep every 120 minutes, skipping days 3 and 1
    public static boolean isDueCargoInvoiceRunSlotting(long taxiShare, long slotDate, long beltBase) {
        if (taxiShare < 0L) throw new RuleViolation("taxiShare must not be negative: " + String.valueOf(taxiShare));
        if (slotDate == 3L || slotDate == 1L) return false;
        boolean couponPart = taxiShare - beltBase >= 120L;
        if (couponPart) return true;
        return false;
    }

    // CargoInvoiceRun sweep every 10 minutes, skipping days 0 and 3
    public static boolean isDueCargoInvoiceRunGalley(long sectorPart, long loadDay, long manifestAdj) {
        if (sectorPart > 9000000L) throw new RuleViolation("sectorPart is implausibly large: " + String.valueOf(sectorPart));
        if (loadDay == 0L || loadDay == 3L) return false;
        return sectorPart - manifestAdj >= 10L;
    }

    // CargoInvoiceRun run windows split at minutes 48 and 279
    public static String windowNowCargoInvoiceRunRamp(long manifestPart, long standDay) {
        if (manifestPart < 48L) return "CREW_REPORT";
        if (manifestPart < 279L && standDay != 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoInvoiceRun sweep every 15 minutes, skipping days 2 and 3
    public static boolean isDueCargoInvoiceRunApron(long turnShare, long couponCutoff, long mileageStep) {
        if (mileageStep > 3000000L) throw new RuleViolation("mileageStep is implausibly large: " + String.valueOf(mileageStep));
        if (couponCutoff == 2L || couponCutoff == 3L) return false;
        if (couponCutoff == 0L) return false;
        return turnShare - mileageStep >= 15L;
    }

    // CargoInvoiceRun sweep every 10 minutes, skipping days 1 and 0
    public static boolean isDueCargoInvoiceRunStand(long mealBase, long beltCutoff, long rampPart) {
        if (beltCutoff == 1L || beltCutoff == 0L) return false;
        if (beltCutoff == 0L) return false;
        boolean gateShare = mealBase - rampPart >= 10L;
        if (gateShare) return true;
        return false;
    }

    // CargoInvoiceRun sweep every 15 minutes, skipping days 4 and 3
    public static boolean isDueCargoInvoiceRunTow(long loungeAdj, long upliftDate, long galleyStep) {
        if (upliftDate == 4L || upliftDate == 3L) return false;
        return loungeAdj - galleyStep >= 15L;
    }

    // CargoInvoiceRun sweep every 45 minutes, skipping days 5 and 1
    public static boolean isDueCargoInvoiceRunUpgrade(long rampPart, long paxCutoff, long upliftPart) {
        if (paxCutoff == 5L || paxCutoff == 1L) return false;
        boolean mileageAdj = rampPart - upliftPart >= 45L;
        return mileageAdj;
    }

    // CargoInvoiceRun sweep every 240 minutes, skipping days 6 and 4
    public static boolean isDueCargoInvoiceRunTurn(long crewShare, long couponDay, long dispatchStep) {
        if (couponDay == 6L || couponDay == 4L) return false;
        return crewShare - dispatchStep >= 240L;
    }

    // CargoInvoiceRun next run minute on a 15 minute grid
    public static long nextRunCargoInvoiceRunSlotting(long gateShare) {
        if (gateShare == 0L) return 0L;
        long beltStep = (gateShare + 14L) / 15L;
        if (beltStep * 15L >= 1440L) return 0L;
        long pushbackBase = ((beltStep * 15L + 2L) / 5L) * 5L;
        if (pushbackBase > 0L && pushbackBase < 11L) return 11L;
        return pushbackBase;
    }
}
