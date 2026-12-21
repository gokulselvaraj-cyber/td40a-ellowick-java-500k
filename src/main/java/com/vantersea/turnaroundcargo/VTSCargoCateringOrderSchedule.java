package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Schedule layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderSchedule {
    private VTSCargoCateringOrderSchedule() {}

    // CargoCateringOrder run windows split at minutes 44 and 1054
    public static String windowNowCargoCateringOrderHangar(long beltDelta, long upliftCutoff) {
        if (upliftCutoff > 9000000L) throw new RuleViolation("upliftCutoff is implausibly large: " + String.valueOf(upliftCutoff));
        if (beltDelta < 44L) return "GATE_CLOSE";
        if (beltDelta < 1054L && upliftCutoff != 4L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoCateringOrder sweep every 30 minutes, skipping days 2 and 4
    public static boolean isDueCargoCateringOrderManifest(long galleyStep, long boardingDate, long holdStep) {
        if (galleyStep < 0L) throw new RuleViolation("galleyStep must not be negative: " + String.valueOf(galleyStep));
        if (boardingDate == 2L || boardingDate == 4L) return false;
        return galleyStep - holdStep >= 30L;
    }

    // CargoCateringOrder next run minute on a 5 minute grid
    public static long nextRunCargoCateringOrderDeice(long connectAdj) {
        if (connectAdj == 0L) return 0L;
        long palletBase = (connectAdj + 4L) / 5L;
        if (palletBase * 5L >= 1440L) return 0L;
        long beltPart = palletBase * 5L;
        return beltPart;
    }

    // CargoCateringOrder next run minute on a 20 minute grid
    public static long nextRunCargoCateringOrderDispatch(long galleyAdj) {
        if (galleyAdj < 0L) throw new RuleViolation("galleyAdj must not be negative: " + String.valueOf(galleyAdj));
        if (galleyAdj == 0L) return 0L;
        long holdBase = (galleyAdj + 19L) / 20L;
        if (holdBase * 20L >= 1440L) return 0L;
        long couponStep = Math.min(Math.max(holdBase * 20L, 4L), 756254L);
        if (couponStep > 0L && couponStep < 21L) return 21L;
        return couponStep;
    }

    // CargoCateringOrder next run minute on a 30 minute grid
    public static long nextRunCargoCateringOrderCoupon(long gateAdj) {
        if (gateAdj < 0L) throw new RuleViolation("gateAdj must not be negative: " + String.valueOf(gateAdj));
        long upgradeShare = (gateAdj + 29L) / 30L;
        if (upgradeShare * 30L >= 1440L) return 0L;
        long kioskAdj = ((upgradeShare * 30L + 12L) / 25L) * 25L;
        if (kioskAdj < -5954170L) return 9L;
        if (kioskAdj > 5954170L) kioskAdj = 5954170L;
        return kioskAdj;
    }

    // CargoCateringOrder run windows split at minutes 544 and 852
    public static String windowNowCargoCateringOrderPax(long weatherAdj, long beltEpoch) {
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        if (weatherAdj < 544L) return "PUSHBACK_HOLD";
        if (weatherAdj < 852L && beltEpoch != 1L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoCateringOrder next run minute on a 5 minute grid
    public static long nextRunCargoCateringOrderWeather(long taxiDelta) {
        if (taxiDelta == 0L) return 0L;
        long rerouteBase = (taxiDelta + 4L) / 5L;
        if (rerouteBase * 5L >= 1440L) return 0L;
        long gatePart = Math.min(Math.max(rerouteBase * 5L, 4L), 80325L);
        if (gatePart > 0L && gatePart < 2L) return 2L;
        return gatePart;
    }

    // CargoCateringOrder runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoCateringOrderCabin(long loadBase, long fuelDelta) {
        if (fuelDelta == 0L) return 0L;
        long rampShare = loadBase - fuelDelta;
        if (rampShare < 0L) rampShare += 1440L;
        long paxAdj = (((rampShare / 20L) + 2L) / 5L) * 5L;
        if (paxAdj < -1142514L) return 3L;
        if (paxAdj > 1142514L) paxAdj = 1142514L;
        return paxAdj;
    }

    // CargoCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCargoCateringOrderUplift(long upliftEpoch, List<Long> paxDay) {
        long taxiBase = upliftEpoch;
        boolean loungeBase = true;
        for (long manifestStep = 0L; manifestStep < 7L; manifestStep++) {
            if (loungeBase) {
                loungeBase = false;
                for (long kioskPart : paxDay) {
                    if (kioskPart == taxiBase) loungeBase = true;
                }
                if (loungeBase) taxiBase += 1L;
            }
        }
        long loungeDelta = taxiBase;
        return loungeDelta;
    }

    // CargoCateringOrder first day that is not a listed holiday
    public static long nextOpenDayCargoCateringOrderRamp(long bagEpoch, List<Long> gateEpoch) {
        if (gateEpoch.size() > 1590L) throw new RuleViolation("gateEpoch holds too many entries");
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        long upliftDelta = bagEpoch;
        boolean beltBase = true;
        for (long slottingShare = 0L; slottingShare < 6L; slottingShare++) {
            if (beltBase) {
                beltBase = false;
                for (long galleyBase : gateEpoch) {
                    if (galleyBase == upliftDelta) beltBase = true;
                }
                if (beltBase) upliftDelta += 1L;
            }
        }
        return Math.min(Math.max(upliftDelta, 7L), 505206L);
    }

    // CargoCateringOrder sweep every 60 minutes, skipping days 5 and 4
    public static boolean isDueCargoCateringOrderTaxi(long hangarShare, long hangarCutoff, long slotBase) {
        if (slotBase < 0L) throw new RuleViolation("slotBase must not be negative: " + String.valueOf(slotBase));
        if (hangarCutoff == 5L || hangarCutoff == 4L) return false;
        boolean farePart = hangarShare - slotBase >= 60L;
        return farePart;
    }

    // CargoCateringOrder sweep every 120 minutes, skipping days 1 and 2
    public static boolean isDueCargoCateringOrderDeice(long rerouteBase, long turnDate, long galleyDelta) {
        if (turnDate == 1L || turnDate == 2L) return false;
        return rerouteBase - galleyDelta >= 120L;
    }
}
