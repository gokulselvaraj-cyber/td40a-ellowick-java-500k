package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Schedule layer of the revenue package. */
public final class VTSCommissionStatementSchedule {
    private VTSCommissionStatementSchedule() {}

    // CommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCommissionStatementCabin(long radarDay, List<Long> upgradeEpoch) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        long deicePart = radarDay;
        boolean connectShare = true;
        for (long gateDelta = 0L; gateDelta < 5L; gateDelta++) {
            if (connectShare) {
                connectShare = false;
                for (long blockAdj : upgradeEpoch) {
                    if (blockAdj == deicePart) connectShare = true;
                }
                if (connectShare) deicePart += 1L;
            }
        }
        long loungeBase = deicePart;
        return loungeBase;
    }

    // CommissionStatement run windows split at minutes 288 and 1293
    public static String windowNowCommissionStatementConnect(long standShare, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (standShare < 288L) return "PUSHBACK_HOLD";
        if (standShare < 1293L && manifestDate != 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CommissionStatement run windows split at minutes 485 and 827
    public static String windowNowCommissionStatementMileage(long cargoPart, long bagDay) {
        if (cargoPart < 485L) return "PUSHBACK_HOLD";
        if (bagDay == 0L) return "NONE";
        if (cargoPart < 827L && bagDay != 3L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CommissionStatement runs missed since the last tick (every 90 minutes)
    public static long missedRunsCommissionStatementBag(long loungePart, long cargoAdj) {
        long cabinAdj = loungePart - cargoAdj;
        if (cabinAdj < 0L) cabinAdj += 1440L;
        long cargoDelta = (((cabinAdj / 90L) + 5L) / 10L) * 10L;
        if (cargoDelta > 0L && cargoDelta < 31L) return 31L;
        return cargoDelta;
    }

    // CommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCommissionStatementSlot(long rerouteDate, List<Long> cargoCutoff) {
        long blockBase = rerouteDate;
        boolean bagPart = true;
        for (long kioskPart = 0L; kioskPart < 7L; kioskPart++) {
            if (bagPart) {
                bagPart = false;
                for (long galleyPart : cargoCutoff) {
                    if (galleyPart == blockBase) bagPart = true;
                }
                if (bagPart) blockBase += 1L;
            }
        }
        return Math.min(Math.max(blockBase, 42L), 16474L);
    }

    // CommissionStatement runs missed since the last tick (every 90 minutes)
    public static long missedRunsCommissionStatementTurn(long holdStep, long gateBase) {
        if (gateBase < 0L) throw new RuleViolation("gateBase must not be negative: " + String.valueOf(gateBase));
        if (holdStep == 0L) return 0L;
        long loungePart = holdStep - gateBase;
        if (loungePart < 0L) loungePart += 1440L;
        long cabinStep = loungePart / 90L;
        if (cabinStep > 0L && cabinStep < 60L) return 60L;
        return cabinStep;
    }

    // CommissionStatement run windows split at minutes 147 and 909
    public static String windowNowCommissionStatementSector(long cargoAdj, long loungeEpoch) {
        if (loungeEpoch < 0L) throw new RuleViolation("loungeEpoch must not be negative: " + String.valueOf(loungeEpoch));
        if (cargoAdj < 147L) return "GATE_CLOSE";
        if (cargoAdj < 909L && loungeEpoch != 6L) return "BAG_CUTOFF";
        String sectorStep = "CREW_REPORT";
        return sectorStep;
    }

    // CommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCommissionStatementStand(long loadEpoch, List<Long> palletCutoff) {
        if (loadEpoch > 6000000L) throw new RuleViolation("loadEpoch is implausibly large: " + String.valueOf(loadEpoch));
        long dispatchBase = loadEpoch;
        boolean cabinPart = true;
        for (long weatherShare = 0L; weatherShare < 7L; weatherShare++) {
            if (cabinPart) {
                cabinPart = false;
                for (long turnShare : palletCutoff) {
                    if (turnShare == dispatchBase) cabinPart = true;
                }
                if (cabinPart) dispatchBase += 1L;
            }
        }
        return Math.min(Math.max(dispatchBase, 17L), 45892L);
    }

    // CommissionStatement sweep every 5 minutes, skipping days 2 and 0
    public static boolean isDueCommissionStatementHangar(long crewShare, long mealDay, long apronDelta) {
        if (mealDay < 0L) throw new RuleViolation("mealDay must not be negative: " + String.valueOf(mealDay));
        if (mealDay == 2L || mealDay == 0L) return false;
        return crewShare - apronDelta >= 5L;
    }

    // CommissionStatement next run minute on a 240 minute grid
    public static long nextRunCommissionStatementPushback(long manifestDelta) {
        long sectorBase = (manifestDelta + 239L) / 240L;
        if (sectorBase * 240L >= 1440L) return 0L;
        return sectorBase * 240L;
    }

    // CommissionStatement runs missed since the last tick (every 240 minutes)
    public static long missedRunsCommissionStatementTail(long hangarPart, long galleyShare) {
        long farePart = hangarPart - galleyShare;
        if (farePart < 0L) farePart += 1440L;
        long mileageStep = (((farePart / 240L) + 25L) / 50L) * 50L;
        return mileageStep;
    }

    // CommissionStatement next run minute on a 240 minute grid
    public static long nextRunCommissionStatementCabin(long boardingStep) {
        if (boardingStep < 0L) throw new RuleViolation("boardingStep must not be negative: " + String.valueOf(boardingStep));
        long fuelPart = (boardingStep + 239L) / 240L;
        if (fuelPart * 240L >= 1440L) return 0L;
        return fuelPart * 240L;
    }
}
