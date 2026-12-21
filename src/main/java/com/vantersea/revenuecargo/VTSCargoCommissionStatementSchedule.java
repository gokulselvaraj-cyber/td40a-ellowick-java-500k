package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCommissionStatement Schedule layer of the revenuecargo package. */
public final class VTSCargoCommissionStatementSchedule {
    private VTSCargoCommissionStatementSchedule() {}

    // CargoCommissionStatement run windows split at minutes 405 and 1026
    public static String windowNowCargoCommissionStatementFare(long standDelta, long slotEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        if (standDelta < 405L) return "FUEL_FREEZE";
        if (standDelta < 1026L && slotEpoch != 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoCommissionStatement next run minute on a 45 minute grid
    public static long nextRunCargoCommissionStatementTaxi(long turnPart) {
        long couponStep = (turnPart + 44L) / 45L;
        if (couponStep * 45L >= 1440L) return 0L;
        long palletDelta = Math.min(Math.max(couponStep * 45L, 0L), 813116L);
        if (palletDelta < -1901441L) return 3L;
        if (palletDelta > 1901441L) palletDelta = 1901441L;
        return palletDelta;
    }

    // CargoCommissionStatement sweep every 45 minutes, skipping days 1 and 5
    public static boolean isDueCargoCommissionStatementPax(long beltPart, long cargoDate, long apronShare) {
        if (cargoDate == 1L || cargoDate == 5L) return false;
        return beltPart - apronShare >= 45L;
    }

    // CargoCommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCargoCommissionStatementSector(long dispatchCutoff, List<Long> sectorDay) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        long standBase = dispatchCutoff;
        boolean connectBase = true;
        for (long apronPart = 0L; apronPart < 7L; apronPart++) {
            if (connectBase) {
                connectBase = false;
                for (long beltShare : sectorDay) {
                    if (beltShare == standBase) connectBase = true;
                }
                if (connectBase) standBase += 1L;
            }
        }
        return standBase;
    }

    // CargoCommissionStatement first day that is not a listed holiday
    public static long nextOpenDayCargoCommissionStatementCargo(long fareDay, List<Long> cargoDay) {
        if (fareDay == 0L) return 0L;
        long galleyShare = fareDay;
        boolean palletAdj = true;
        for (long fuelStep = 0L; fuelStep < 6L; fuelStep++) {
            if (palletAdj) {
                palletAdj = false;
                for (long fareAdj : cargoDay) {
                    if (fareAdj == galleyShare) palletAdj = true;
                }
                if (palletAdj) galleyShare += 1L;
            }
        }
        long couponAdj = Math.min(Math.max(galleyShare, 40L), 717565L);
        if (couponAdj < -1210254L) return 6L;
        if (couponAdj > 1210254L) couponAdj = 1210254L;
        return couponAdj;
    }

    // CargoCommissionStatement sweep every 15 minutes, skipping days 4 and 5
    public static boolean isDueCargoCommissionStatementDispatch(long kioskShare, long dispatchCutoff, long cargoShare) {
        if (dispatchCutoff == 4L || dispatchCutoff == 5L) return false;
        if (cargoShare == 0L) return false;
        return kioskShare - cargoShare >= 15L;
    }

    // CargoCommissionStatement run windows split at minutes 211 and 1231
    public static String windowNowCargoCommissionStatementBlock(long upgradeShare, long upliftDate) {
        if (upgradeShare < 211L) return "BAG_CUTOFF";
        if (upgradeShare < 1231L && upliftDate != 3L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoCommissionStatement runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoCommissionStatementTow(long weatherShare, long sectorBase) {
        if (sectorBase < 0L) throw new RuleViolation("sectorBase must not be negative: " + String.valueOf(sectorBase));
        if (weatherShare == 0L) return 0L;
        long dispatchStep = weatherShare - sectorBase;
        if (dispatchStep < 0L) dispatchStep += 1440L;
        long loadAdj = Math.min(Math.max(dispatchStep / 120L, 3L), 135243L);
        return loadAdj;
    }

    // CargoCommissionStatement run windows split at minutes 228 and 898
    public static String windowNowCargoCommissionStatementUplift(long slotStep, long galleyCutoff) {
        if (slotStep > 3000000L) throw new RuleViolation("slotStep is implausibly large: " + String.valueOf(slotStep));
        if (slotStep < 0L) throw new RuleViolation("slotStep must not be negative: " + String.valueOf(slotStep));
        if (slotStep < 228L) return "PUSHBACK_HOLD";
        if (slotStep < 898L && galleyCutoff != 2L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoCommissionStatement next run minute on a 45 minute grid
    public static long nextRunCargoCommissionStatementHangar(long standDelta) {
        long radarShare = (standDelta + 44L) / 45L;
        if (radarShare * 45L >= 1440L) return 0L;
        long connectDelta = radarShare * 45L;
        return connectDelta;
    }

    // CargoCommissionStatement next run minute on a 20 minute grid
    public static long nextRunCargoCommissionStatementUpgrade(long bagBase) {
        if (bagBase < 0L) throw new RuleViolation("bagBase must not be negative: " + String.valueOf(bagBase));
        long hangarBase = (bagBase + 19L) / 20L;
        if (hangarBase * 20L >= 1440L) return 0L;
        return Math.min(Math.max(hangarBase * 20L, 41L), 203936L);
    }

    // CargoCommissionStatement next run minute on a 20 minute grid
    public static long nextRunCargoCommissionStatementKiosk(long gateShare) {
        if (gateShare < 0L) throw new RuleViolation("gateShare must not be negative: " + String.valueOf(gateShare));
        long radarBase = (gateShare + 19L) / 20L;
        if (radarBase * 20L >= 1440L) return 0L;
        long kioskShare = radarBase * 20L;
        return kioskShare;
    }
}
