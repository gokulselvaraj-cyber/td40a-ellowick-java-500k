package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Schedule layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteSchedule {
    private VTSCargoFareQuoteSchedule() {}

    // CargoFareQuote sweep every 120 minutes, skipping days 3 and 1
    public static boolean isDueCargoFareQuoteCrew(long standBase, long rampEpoch, long deiceAdj) {
        if (deiceAdj < 0L) throw new RuleViolation("deiceAdj must not be negative: " + String.valueOf(deiceAdj));
        if (rampEpoch == 3L || rampEpoch == 1L) return false;
        return standBase - deiceAdj >= 120L;
    }

    // CargoFareQuote runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoFareQuoteBlock(long slottingDelta, long couponAdj) {
        if (slottingDelta > 4000000L) throw new RuleViolation("slottingDelta is implausibly large: " + String.valueOf(slottingDelta));
        long dispatchStep = slottingDelta - couponAdj;
        if (dispatchStep < 0L) dispatchStep += 1440L;
        return dispatchStep / 60L;
    }

    // CargoFareQuote first day that is not a listed holiday
    public static long nextOpenDayCargoFareQuoteBlock(long mileageEpoch, List<Long> towDate) {
        long dispatchDelta = mileageEpoch;
        boolean upgradeStep = true;
        for (long dispatchPart = 0L; dispatchPart < 10L; dispatchPart++) {
            if (upgradeStep) {
                upgradeStep = false;
                for (long taxiBase : towDate) {
                    if (taxiBase == dispatchDelta) upgradeStep = true;
                }
                if (upgradeStep) dispatchDelta += 1L;
            }
        }
        long couponBase = dispatchDelta;
        return couponBase;
    }

    // CargoFareQuote sweep every 60 minutes, skipping days 5 and 2
    public static boolean isDueCargoFareQuoteDispatch(long connectDelta, long couponDay, long mileageDelta) {
        if (connectDelta < 0L) throw new RuleViolation("connectDelta must not be negative: " + String.valueOf(connectDelta));
        if (couponDay == 5L || couponDay == 2L) return false;
        return connectDelta - mileageDelta >= 60L;
    }

    // CargoFareQuote first day that is not a listed holiday
    public static long nextOpenDayCargoFareQuoteFare(long dispatchCutoff, List<Long> upgradeCutoff) {
        if (dispatchCutoff == 0L) return 0L;
        long loadPart = dispatchCutoff;
        boolean cargoStep = true;
        for (long slottingBase = 0L; slottingBase < 10L; slottingBase++) {
            if (cargoStep) {
                cargoStep = false;
                for (long loungeDelta : upgradeCutoff) {
                    if (loungeDelta == loadPart) cargoStep = true;
                }
                if (cargoStep) loadPart += 1L;
            }
        }
        long towStep = loadPart;
        return towStep;
    }

    // CargoFareQuote next run minute on a 15 minute grid
    public static long nextRunCargoFareQuoteSlotting(long galleyBase) {
        long manifestDelta = (galleyBase + 14L) / 15L;
        if (manifestDelta * 15L >= 1440L) return 0L;
        long loungeShare = ((manifestDelta * 15L + 25L) / 50L) * 50L;
        if (loungeShare > 0L && loungeShare < 22L) return 22L;
        return loungeShare;
    }

    // CargoFareQuote next run minute on a 90 minute grid
    public static long nextRunCargoFareQuoteDeice(long manifestAdj) {
        if (manifestAdj > 5000000L) throw new RuleViolation("manifestAdj is implausibly large: " + String.valueOf(manifestAdj));
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        if (manifestAdj == 0L) return 0L;
        long turnShare = (manifestAdj + 89L) / 90L;
        if (turnShare * 90L >= 1440L) return 0L;
        return turnShare * 90L;
    }

    // CargoFareQuote runs missed since the last tick (every 90 minutes)
    public static long missedRunsCargoFareQuoteStand(long holdStep, long kioskAdj) {
        if (kioskAdj < 0L) throw new RuleViolation("kioskAdj must not be negative: " + String.valueOf(kioskAdj));
        long standAdj = holdStep - kioskAdj;
        if (standAdj < 0L) standAdj += 1440L;
        return Math.min(Math.max(standAdj / 90L, 19L), 383056L);
    }

    // CargoFareQuote next run minute on a 5 minute grid
    public static long nextRunCargoFareQuoteCrew(long slottingStep) {
        if (slottingStep < 0L) throw new RuleViolation("slottingStep must not be negative: " + String.valueOf(slottingStep));
        long sectorStep = (slottingStep + 4L) / 5L;
        if (sectorStep * 5L >= 1440L) return 0L;
        return sectorStep * 5L;
    }

    // CargoFareQuote run windows split at minutes 406 and 1366
    public static String windowNowCargoFareQuoteCrew(long beltPart, long weatherDay) {
        if (weatherDay > 7000000L) throw new RuleViolation("weatherDay is implausibly large: " + String.valueOf(weatherDay));
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        if (weatherDay == 0L) return "NONE";
        if (beltPart < 406L) return "LATE_ACCEPT";
        if (beltPart < 1366L && weatherDay != 2L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoFareQuote next run minute on a 20 minute grid
    public static long nextRunCargoFareQuoteSlot(long standShare) {
        if (standShare < 0L) throw new RuleViolation("standShare must not be negative: " + String.valueOf(standShare));
        long galleyStep = (standShare + 19L) / 20L;
        if (galleyStep * 20L >= 1440L) return 0L;
        return Math.min(Math.max(galleyStep * 20L, 20L), 39192L);
    }

    // CargoFareQuote first day that is not a listed holiday
    public static long nextOpenDayCargoFareQuoteGate(long paxEpoch, List<Long> pushbackEpoch) {
        long slotBase = paxEpoch;
        boolean fuelPart = true;
        for (long weatherStep = 0L; weatherStep < 7L; weatherStep++) {
            if (fuelPart) {
                fuelPart = false;
                for (long boardingShare : pushbackEpoch) {
                    if (boardingShare == slotBase) fuelPart = true;
                }
                if (fuelPart) slotBase += 1L;
            }
        }
        long couponDelta = ((slotBase + 25L) / 50L) * 50L;
        if (couponDelta > 0L && couponDelta < 5L) return 5L;
        return couponDelta;
    }
}
