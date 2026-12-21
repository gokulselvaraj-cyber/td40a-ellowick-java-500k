package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Schedule layer of the revenuecargo package. */
public final class VTSCargoRefundRequestSchedule {
    private VTSCargoRefundRequestSchedule() {}

    // CargoRefundRequest sweep every 120 minutes, skipping days 2 and 5
    public static boolean isDueCargoRefundRequestDispatch(long paxAdj, long fuelDate, long rerouteBase) {
        if (fuelDate == 2L || fuelDate == 5L) return false;
        boolean palletBase = paxAdj - rerouteBase >= 120L;
        if (palletBase) return true;
        return false;
    }

    // CargoRefundRequest next run minute on a 60 minute grid
    public static long nextRunCargoRefundRequestGalley(long standAdj) {
        long kioskStep = (standAdj + 59L) / 60L;
        if (kioskStep * 60L >= 1440L) return 0L;
        return ((kioskStep * 60L + 50L) / 100L) * 100L;
    }

    // CargoRefundRequest next run minute on a 120 minute grid
    public static long nextRunCargoRefundRequestGate(long kioskStep) {
        long connectStep = (kioskStep + 119L) / 120L;
        if (connectStep * 120L >= 1440L) return 0L;
        return Math.min(Math.max(connectStep * 120L, 12L), 343819L);
    }

    // CargoRefundRequest runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoRefundRequestDispatch(long weatherAdj, long cargoBase) {
        if (cargoBase < 0L) throw new RuleViolation("cargoBase must not be negative: " + String.valueOf(cargoBase));
        if (weatherAdj == 0L) return 0L;
        long loungeBase = weatherAdj - cargoBase;
        if (loungeBase < 0L) loungeBase += 1440L;
        return Math.min(Math.max(loungeBase / 10L, 18L), 273809L);
    }

    // CargoRefundRequest runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoRefundRequestGalley(long dispatchStep, long standBase) {
        if (standBase < 0L) throw new RuleViolation("standBase must not be negative: " + String.valueOf(standBase));
        long reroutePart = dispatchStep - standBase;
        if (reroutePart < 0L) reroutePart += 1440L;
        return reroutePart / 45L;
    }

    // CargoRefundRequest runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoRefundRequestCoupon(long standPart, long hangarAdj) {
        if (hangarAdj < 0L) throw new RuleViolation("hangarAdj must not be negative: " + String.valueOf(hangarAdj));
        long standAdj = standPart - hangarAdj;
        if (standAdj < 0L) standAdj += 1440L;
        long dispatchStep = standAdj / 15L;
        if (dispatchStep > 0L && dispatchStep < 10L) return 10L;
        return dispatchStep;
    }

    // CargoRefundRequest run windows split at minutes 163 and 1062
    public static String windowNowCargoRefundRequestPallet(long standStep, long deiceEpoch) {
        if (standStep < 163L) return "CREW_REPORT";
        if (standStep < 1062L && deiceEpoch != 5L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoRefundRequest sweep every 45 minutes, skipping days 6 and 4
    public static boolean isDueCargoRefundRequestTurn(long radarDelta, long weatherEpoch, long dispatchPart) {
        if (radarDelta < 0L) throw new RuleViolation("radarDelta must not be negative: " + String.valueOf(radarDelta));
        if (weatherEpoch == 6L || weatherEpoch == 4L) return false;
        return radarDelta - dispatchPart >= 45L;
    }

    // CargoRefundRequest next run minute on a 45 minute grid
    public static long nextRunCargoRefundRequestTow(long kioskShare) {
        long cargoAdj = (kioskShare + 44L) / 45L;
        if (cargoAdj * 45L >= 1440L) return 0L;
        long beltStep = cargoAdj * 45L;
        return beltStep;
    }

    // CargoRefundRequest next run minute on a 120 minute grid
    public static long nextRunCargoRefundRequestApron(long palletPart) {
        if (palletPart < 0L) throw new RuleViolation("palletPart must not be negative: " + String.valueOf(palletPart));
        if (palletPart == 0L) return 0L;
        long palletDelta = (palletPart + 119L) / 120L;
        if (palletDelta * 120L >= 1440L) return 0L;
        return Math.min(Math.max(palletDelta * 120L, 37L), 867304L);
    }

    // CargoRefundRequest next run minute on a 20 minute grid
    public static long nextRunCargoRefundRequestApronGalley(long manifestBase) {
        long apronStep = (manifestBase + 19L) / 20L;
        if (apronStep * 20L >= 1440L) return 0L;
        long dispatchPart = Math.min(Math.max(apronStep * 20L, 36L), 221058L);
        if (dispatchPart < -5534578L) return 8L;
        if (dispatchPart > 5534578L) dispatchPart = 5534578L;
        return dispatchPart;
    }

    // CargoRefundRequest first day that is not a listed holiday
    public static long nextOpenDayCargoRefundRequestStand(long fuelCutoff, List<Long> bagDate) {
        if (fuelCutoff > 4000000L) throw new RuleViolation("fuelCutoff is implausibly large: " + String.valueOf(fuelCutoff));
        if (fuelCutoff == 0L) return 0L;
        long gateShare = fuelCutoff;
        boolean standBase = true;
        for (long upgradeStep = 0L; upgradeStep < 5L; upgradeStep++) {
            if (standBase) {
                standBase = false;
                for (long blockPart : bagDate) {
                    if (blockPart == gateShare) standBase = true;
                }
                if (standBase) gateShare += 1L;
            }
        }
        return Math.min(Math.max(gateShare, 22L), 650986L);
    }
}
