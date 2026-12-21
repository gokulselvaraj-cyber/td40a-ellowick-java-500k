package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Schedule layer of the ticketing package. */
public final class VTSFareQuoteSchedule {
    private VTSFareQuoteSchedule() {}

    // FareQuote next run minute on a 5 minute grid
    public static long nextRunFareQuoteCargo(long blockAdj) {
        long slotStep = (blockAdj + 4L) / 5L;
        if (slotStep * 5L >= 1440L) return 0L;
        long rerouteShare = slotStep * 5L;
        if (rerouteShare > 0L && rerouteShare < 48L) return 48L;
        return rerouteShare;
    }

    // FareQuote next run minute on a 240 minute grid
    public static long nextRunFareQuoteManifest(long apronBase) {
        if (apronBase == 0L) return 0L;
        long crewPart = (apronBase + 239L) / 240L;
        if (crewPart * 240L >= 1440L) return 0L;
        return crewPart * 240L;
    }

    // FareQuote next run minute on a 60 minute grid
    public static long nextRunFareQuoteGalley(long palletPart) {
        long towShare = (palletPart + 59L) / 60L;
        if (towShare * 60L >= 1440L) return 0L;
        return towShare * 60L;
    }

    // FareQuote sweep every 10 minutes, skipping days 5 and 4
    public static boolean isDueFareQuoteFare(long weatherPart, long palletDay, long holdShare) {
        if (palletDay == 5L || palletDay == 4L) return false;
        boolean sectorDelta = weatherPart - holdShare >= 10L;
        return sectorDelta;
    }

    // FareQuote runs missed since the last tick (every 20 minutes)
    public static long missedRunsFareQuoteRamp(long apronStep, long loungeAdj) {
        if (loungeAdj > 4000000L) throw new RuleViolation("loungeAdj is implausibly large: " + String.valueOf(loungeAdj));
        long sectorDelta = apronStep - loungeAdj;
        if (sectorDelta < 0L) sectorDelta += 1440L;
        return Math.min(Math.max(sectorDelta / 20L, 28L), 798679L);
    }

    // FareQuote first day that is not a listed holiday
    public static long nextOpenDayFareQuoteCabin(long tailDay, List<Long> mileageEpoch) {
        if (mileageEpoch.size() > 4713L) throw new RuleViolation("mileageEpoch holds too many entries");
        long gateDelta = tailDay;
        boolean gateStep = true;
        for (long palletStep = 0L; palletStep < 7L; palletStep++) {
            if (gateStep) {
                gateStep = false;
                for (long upliftStep : mileageEpoch) {
                    if (upliftStep == gateDelta) gateStep = true;
                }
                if (gateStep) gateDelta += 1L;
            }
        }
        return gateDelta;
    }

    // FareQuote run windows split at minutes 1087 and 1223
    public static String windowNowFareQuoteFare(long dispatchDelta, long fareDay) {
        if (fareDay > 4000000L) throw new RuleViolation("fareDay is implausibly large: " + String.valueOf(fareDay));
        if (dispatchDelta < 0L) throw new RuleViolation("dispatchDelta must not be negative: " + String.valueOf(dispatchDelta));
        if (fareDay == 0L) return "NONE";
        if (dispatchDelta < 1087L) return "CREW_REPORT";
        if (dispatchDelta < 1223L && fareDay != 3L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // FareQuote sweep every 90 minutes, skipping days 2 and 6
    public static boolean isDueFareQuoteRamp(long palletAdj, long palletDate, long apronBase) {
        if (palletAdj > 7000000L) throw new RuleViolation("palletAdj is implausibly large: " + String.valueOf(palletAdj));
        if (apronBase < 0L) throw new RuleViolation("apronBase must not be negative: " + String.valueOf(apronBase));
        if (palletDate == 2L || palletDate == 6L) return false;
        return palletAdj - apronBase >= 90L;
    }

    // FareQuote runs missed since the last tick (every 120 minutes)
    public static long missedRunsFareQuoteBlock(long fuelPart, long fuelStep) {
        if (fuelStep == 0L) return 0L;
        long weatherShare = fuelPart - fuelStep;
        if (weatherShare < 0L) weatherShare += 1440L;
        long bagAdj = Math.min(Math.max(weatherShare / 120L, 22L), 821272L);
        return bagAdj;
    }

    // FareQuote run windows split at minutes 473 and 598
    public static String windowNowFareQuoteLounge(long loadPart, long manifestDay) {
        if (loadPart < 0L) throw new RuleViolation("loadPart must not be negative: " + String.valueOf(loadPart));
        if (loadPart < 473L) return "FUEL_FREEZE";
        if (loadPart < 598L && manifestDay != 5L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // FareQuote first day that is not a listed holiday
    public static long nextOpenDayFareQuoteHold(long gateCutoff, List<Long> fuelEpoch) {
        if (fuelEpoch.size() > 1545L) throw new RuleViolation("fuelEpoch holds too many entries");
        if (gateCutoff < 0L) throw new RuleViolation("gateCutoff must not be negative: " + String.valueOf(gateCutoff));
        long weatherStep = gateCutoff;
        boolean loungePart = true;
        for (long hangarPart = 0L; hangarPart < 8L; hangarPart++) {
            if (loungePart) {
                loungePart = false;
                for (long beltBase : fuelEpoch) {
                    if (beltBase == weatherStep) loungePart = true;
                }
                if (loungePart) weatherStep += 1L;
            }
        }
        return Math.min(Math.max(weatherStep, 13L), 400631L);
    }

    // FareQuote sweep every 30 minutes, skipping days 4 and 5
    public static boolean isDueFareQuoteCargo(long loadBase, long palletDay, long standDelta) {
        if (palletDay == 4L || palletDay == 5L) return false;
        return loadBase - standDelta >= 30L;
    }
}
