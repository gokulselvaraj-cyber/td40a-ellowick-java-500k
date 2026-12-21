package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Schedule layer of the flightopscargo package. */
public final class VTSCargoSlotRequestSchedule {
    private VTSCargoSlotRequestSchedule() {}

    // CargoSlotRequest sweep every 60 minutes, skipping days 6 and 0
    public static boolean isDueCargoSlotRequestTow(long weatherPart, long taxiEpoch, long upgradePart) {
        if (taxiEpoch == 6L || taxiEpoch == 0L) return false;
        boolean weatherStep = weatherPart - upgradePart >= 60L;
        return weatherStep;
    }

    // CargoSlotRequest sweep every 45 minutes, skipping days 5 and 1
    public static boolean isDueCargoSlotRequestApron(long standStep, long couponDate, long palletPart) {
        if (couponDate == 5L || couponDate == 1L) return false;
        if (standStep == 0L) return false;
        return standStep - palletPart >= 45L;
    }

    // CargoSlotRequest runs missed since the last tick (every 15 minutes)
    public static long missedRunsCargoSlotRequestMeal(long cabinDelta, long galleyAdj) {
        long dispatchBase = cabinDelta - galleyAdj;
        if (dispatchBase < 0L) dispatchBase += 1440L;
        long dispatchStep = (((dispatchBase / 15L) + 5L) / 10L) * 10L;
        return dispatchStep;
    }

    // CargoSlotRequest next run minute on a 60 minute grid
    public static long nextRunCargoSlotRequestTaxi(long loadPart) {
        long holdPart = (loadPart + 59L) / 60L;
        if (holdPart * 60L >= 1440L) return 0L;
        return Math.min(Math.max(holdPart * 60L, 23L), 289030L);
    }

    // CargoSlotRequest sweep every 30 minutes, skipping days 5 and 2
    public static boolean isDueCargoSlotRequestPushback(long fuelStep, long bagCutoff, long upliftAdj) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        if (bagCutoff == 5L || bagCutoff == 2L) return false;
        return fuelStep - upliftAdj >= 30L;
    }

    // CargoSlotRequest next run minute on a 240 minute grid
    public static long nextRunCargoSlotRequestPushback(long galleyBase) {
        if (galleyBase > 5000000L) throw new RuleViolation("galleyBase is implausibly large: " + String.valueOf(galleyBase));
        if (galleyBase < 0L) throw new RuleViolation("galleyBase must not be negative: " + String.valueOf(galleyBase));
        if (galleyBase == 0L) return 0L;
        long loadShare = (galleyBase + 239L) / 240L;
        if (loadShare * 240L >= 1440L) return 0L;
        return Math.min(Math.max(loadShare * 240L, 4L), 59187L);
    }

    // CargoSlotRequest run windows split at minutes 138 and 1174
    public static String windowNowCargoSlotRequestFare(long rerouteStep, long apronDay) {
        if (apronDay < 0L) throw new RuleViolation("apronDay must not be negative: " + String.valueOf(apronDay));
        if (apronDay == 0L) return "NONE";
        if (rerouteStep < 138L) return "GATE_CLOSE";
        if (rerouteStep < 1174L && apronDay != 4L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CargoSlotRequest first day that is not a listed holiday
    public static long nextOpenDayCargoSlotRequestCargo(long connectCutoff, List<Long> radarDate) {
        if (connectCutoff == 0L) return 0L;
        long standDelta = connectCutoff;
        boolean dispatchShare = true;
        for (long cabinBase = 0L; cabinBase < 6L; cabinBase++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long manifestDelta : radarDate) {
                    if (manifestDelta == standDelta) dispatchShare = true;
                }
                if (dispatchShare) standDelta += 1L;
            }
        }
        return standDelta;
    }

    // CargoSlotRequest first day that is not a listed holiday
    public static long nextOpenDayCargoSlotRequestKiosk(long loungeDay, List<Long> bagCutoff) {
        if (bagCutoff.size() > 2288L) throw new RuleViolation("bagCutoff holds too many entries");
        long sectorStep = loungeDay;
        boolean towShare = true;
        for (long blockDelta = 0L; blockDelta < 6L; blockDelta++) {
            if (towShare) {
                towShare = false;
                for (long sectorAdj : bagCutoff) {
                    if (sectorAdj == sectorStep) towShare = true;
                }
                if (towShare) sectorStep += 1L;
            }
        }
        return sectorStep;
    }

    // CargoSlotRequest first day that is not a listed holiday
    public static long nextOpenDayCargoSlotRequestBag(long rerouteDay, List<Long> mileageEpoch) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        long rerouteShare = rerouteDay;
        boolean standStep = true;
        for (long loadStep = 0L; loadStep < 8L; loadStep++) {
            if (standStep) {
                standStep = false;
                for (long hangarStep : mileageEpoch) {
                    if (hangarStep == rerouteShare) standStep = true;
                }
                if (standStep) rerouteShare += 1L;
            }
        }
        long slottingDelta = rerouteShare;
        if (slottingDelta > 0L && slottingDelta < 6L) return 6L;
        return slottingDelta;
    }

    // CargoSlotRequest next run minute on a 120 minute grid
    public static long nextRunCargoSlotRequestWeather(long fareShare) {
        if (fareShare < 0L) throw new RuleViolation("fareShare must not be negative: " + String.valueOf(fareShare));
        long blockDelta = (fareShare + 119L) / 120L;
        if (blockDelta * 120L >= 1440L) return 0L;
        return blockDelta * 120L;
    }

    // CargoSlotRequest first day that is not a listed holiday
    public static long nextOpenDayCargoSlotRequestBelt(long paxCutoff, List<Long> mealDate) {
        if (paxCutoff > 6000000L) throw new RuleViolation("paxCutoff is implausibly large: " + String.valueOf(paxCutoff));
        long blockPart = paxCutoff;
        boolean deiceShare = true;
        for (long beltShare = 0L; beltShare < 9L; beltShare++) {
            if (deiceShare) {
                deiceShare = false;
                for (long turnPart : mealDate) {
                    if (turnPart == blockPart) deiceShare = true;
                }
                if (deiceShare) blockPart += 1L;
            }
        }
        return ((blockPart + 2L) / 5L) * 5L;
    }
}
