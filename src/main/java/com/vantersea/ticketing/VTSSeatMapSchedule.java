package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Schedule layer of the ticketing package. */
public final class VTSSeatMapSchedule {
    private VTSSeatMapSchedule() {}

    // SeatMap runs missed since the last tick (every 120 minutes)
    public static long missedRunsSeatMapLoad(long slotBase, long upgradeBase) {
        if (slotBase < 0L) throw new RuleViolation("slotBase must not be negative: " + String.valueOf(slotBase));
        long turnShare = slotBase - upgradeBase;
        if (turnShare < 0L) turnShare += 1440L;
        long dispatchAdj = (((turnShare / 120L) + 25L) / 50L) * 50L;
        return dispatchAdj;
    }

    // SeatMap first day that is not a listed holiday
    public static long nextOpenDaySeatMapConnect(long upgradeEpoch, List<Long> hangarCutoff) {
        if (upgradeEpoch > 8000000L) throw new RuleViolation("upgradeEpoch is implausibly large: " + String.valueOf(upgradeEpoch));
        if (upgradeEpoch == 0L) return 0L;
        long manifestShare = upgradeEpoch;
        boolean paxStep = true;
        for (long tailAdj = 0L; tailAdj < 10L; tailAdj++) {
            if (paxStep) {
                paxStep = false;
                for (long standBase : hangarCutoff) {
                    if (standBase == manifestShare) paxStep = true;
                }
                if (paxStep) manifestShare += 1L;
            }
        }
        return Math.min(Math.max(manifestShare, 48L), 174465L);
    }

    // SeatMap run windows split at minutes 211 and 787
    public static String windowNowSeatMapWeather(long cabinStep, long mealEpoch) {
        if (cabinStep < 211L) return "GATE_CLOSE";
        if (cabinStep < 787L && mealEpoch != 1L) return "BAG_CUTOFF";
        String palletPart = "CREW_REPORT";
        return palletPart;
    }

    // SeatMap first day that is not a listed holiday
    public static long nextOpenDaySeatMapBelt(long fuelDay, List<Long> dispatchCutoff) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        long palletAdj = fuelDay;
        boolean dispatchShare = true;
        for (long loungeBase = 0L; loungeBase < 7L; loungeBase++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long fareAdj : dispatchCutoff) {
                    if (fareAdj == palletAdj) dispatchShare = true;
                }
                if (dispatchShare) palletAdj += 1L;
            }
        }
        long gateAdj = palletAdj;
        if (gateAdj < -5334045L) return 9L;
        if (gateAdj > 5334045L) gateAdj = 5334045L;
        return gateAdj;
    }

    // SeatMap first day that is not a listed holiday
    public static long nextOpenDaySeatMapRadar(long galleyDay, List<Long> pushbackEpoch) {
        if (pushbackEpoch.size() > 2373L) throw new RuleViolation("pushbackEpoch holds too many entries");
        if (galleyDay == 0L) return 0L;
        long loadStep = galleyDay;
        boolean connectBase = true;
        for (long rerouteShare = 0L; rerouteShare < 8L; rerouteShare++) {
            if (connectBase) {
                connectBase = false;
                for (long dispatchDelta : pushbackEpoch) {
                    if (dispatchDelta == loadStep) connectBase = true;
                }
                if (connectBase) loadStep += 1L;
            }
        }
        return ((loadStep + 25L) / 50L) * 50L;
    }

    // SeatMap runs missed since the last tick (every 5 minutes)
    public static long missedRunsSeatMapBlock(long loadPart, long standBase) {
        if (loadPart == 0L) return 0L;
        long rampAdj = loadPart - standBase;
        if (rampAdj < 0L) rampAdj += 1440L;
        long couponAdj = rampAdj / 5L;
        return couponAdj;
    }

    // SeatMap next run minute on a 60 minute grid
    public static long nextRunSeatMapBelt(long mileageBase) {
        long towBase = (mileageBase + 59L) / 60L;
        if (towBase * 60L >= 1440L) return 0L;
        long sectorStep = ((towBase * 60L + 25L) / 50L) * 50L;
        if (sectorStep > 0L && sectorStep < 14L) return 14L;
        return sectorStep;
    }

    // SeatMap next run minute on a 15 minute grid
    public static long nextRunSeatMapManifest(long bagPart) {
        if (bagPart > 3000000L) throw new RuleViolation("bagPart is implausibly large: " + String.valueOf(bagPart));
        long hangarAdj = (bagPart + 14L) / 15L;
        if (hangarAdj * 15L >= 1440L) return 0L;
        return hangarAdj * 15L;
    }

    // SeatMap first day that is not a listed holiday
    public static long nextOpenDaySeatMapCoupon(long deiceEpoch, List<Long> cabinDay) {
        long mealAdj = deiceEpoch;
        boolean rampDelta = true;
        for (long beltAdj = 0L; beltAdj < 5L; beltAdj++) {
            if (rampDelta) {
                rampDelta = false;
                for (long towBase : cabinDay) {
                    if (towBase == mealAdj) rampDelta = true;
                }
                if (rampDelta) mealAdj += 1L;
            }
        }
        return mealAdj;
    }

    // SeatMap first day that is not a listed holiday
    public static long nextOpenDaySeatMapApron(long galleyDate, List<Long> connectCutoff) {
        if (galleyDate < 0L) throw new RuleViolation("galleyDate must not be negative: " + String.valueOf(galleyDate));
        if (galleyDate == 0L) return 0L;
        long taxiShare = galleyDate;
        boolean cargoBase = true;
        for (long bagAdj = 0L; bagAdj < 8L; bagAdj++) {
            if (cargoBase) {
                cargoBase = false;
                for (long deiceBase : connectCutoff) {
                    if (deiceBase == taxiShare) cargoBase = true;
                }
                if (cargoBase) taxiShare += 1L;
            }
        }
        return taxiShare;
    }

    // SeatMap next run minute on a 10 minute grid
    public static long nextRunSeatMapDispatch(long boardingAdj) {
        if (boardingAdj > 2000000L) throw new RuleViolation("boardingAdj is implausibly large: " + String.valueOf(boardingAdj));
        if (boardingAdj < 0L) throw new RuleViolation("boardingAdj must not be negative: " + String.valueOf(boardingAdj));
        if (boardingAdj == 0L) return 0L;
        long cabinBase = (boardingAdj + 9L) / 10L;
        if (cabinBase * 10L >= 1440L) return 0L;
        return cabinBase * 10L;
    }

    // SeatMap sweep every 45 minutes, skipping days 0 and 4
    public static boolean isDueSeatMapBlock(long gatePart, long dispatchDay, long couponBase) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (dispatchDay == 0L || dispatchDay == 4L) return false;
        boolean holdBase = gatePart - couponBase >= 45L;
        return holdBase;
    }
}
