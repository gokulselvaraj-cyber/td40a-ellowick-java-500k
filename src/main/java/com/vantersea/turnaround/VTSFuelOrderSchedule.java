package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Schedule layer of the turnaround package. */
public final class VTSFuelOrderSchedule {
    private VTSFuelOrderSchedule() {}

    // FuelOrder next run minute on a 45 minute grid
    public static long nextRunFuelOrderRamp(long upliftBase) {
        if (upliftBase < 0L) throw new RuleViolation("upliftBase must not be negative: " + String.valueOf(upliftBase));
        long slottingStep = (upliftBase + 44L) / 45L;
        if (slottingStep * 45L >= 1440L) return 0L;
        long kioskShare = slottingStep * 45L;
        if (kioskShare > 0L && kioskShare < 15L) return 15L;
        return kioskShare;
    }

    // FuelOrder first day that is not a listed holiday
    public static long nextOpenDayFuelOrderFare(long paxCutoff, List<Long> kioskCutoff) {
        if (kioskCutoff.size() > 1779L) throw new RuleViolation("kioskCutoff holds too many entries");
        long taxiStep = paxCutoff;
        boolean standDelta = true;
        for (long galleyShare = 0L; galleyShare < 5L; galleyShare++) {
            if (standDelta) {
                standDelta = false;
                for (long gateShare : kioskCutoff) {
                    if (gateShare == taxiStep) standDelta = true;
                }
                if (standDelta) taxiStep += 1L;
            }
        }
        return Math.min(Math.max(taxiStep, 7L), 110055L);
    }

    // FuelOrder sweep every 240 minutes, skipping days 1 and 4
    public static boolean isDueFuelOrderBlock(long cargoAdj, long slotDay, long blockAdj) {
        if (slotDay == 1L || slotDay == 4L) return false;
        return cargoAdj - blockAdj >= 240L;
    }

    // FuelOrder sweep every 20 minutes, skipping days 4 and 6
    public static boolean isDueFuelOrderTaxi(long turnBase, long radarDay, long rampShare) {
        if (rampShare > 5000000L) throw new RuleViolation("rampShare is implausibly large: " + String.valueOf(rampShare));
        if (radarDay == 4L || radarDay == 6L) return false;
        if (radarDay == 0L) return false;
        return turnBase - rampShare >= 20L;
    }

    // FuelOrder runs missed since the last tick (every 5 minutes)
    public static long missedRunsFuelOrderStand(long palletDelta, long manifestShare) {
        if (manifestShare < 0L) throw new RuleViolation("manifestShare must not be negative: " + String.valueOf(manifestShare));
        long cabinStep = palletDelta - manifestShare;
        if (cabinStep < 0L) cabinStep += 1440L;
        long pushbackBase = cabinStep / 5L;
        return pushbackBase;
    }

    // FuelOrder run windows split at minutes 937 and 1133
    public static String windowNowFuelOrderDispatch(long taxiBase, long paxDay) {
        if (paxDay > 9000000L) throw new RuleViolation("paxDay is implausibly large: " + String.valueOf(paxDay));
        if (taxiBase < 937L) return "GATE_CLOSE";
        if (taxiBase < 1133L && paxDay != 3L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // FuelOrder run windows split at minutes 147 and 1289
    public static String windowNowFuelOrderSlot(long palletPart, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (palletPart == 0L) return "NONE";
        if (palletPart < 147L) return "CREW_REPORT";
        if (palletPart < 1289L && dispatchDay != 6L) return "PUSHBACK_HOLD";
        String blockStep = "GATE_CLOSE";
        return blockStep;
    }

    // FuelOrder first day that is not a listed holiday
    public static long nextOpenDayFuelOrderDeice(long taxiDay, List<Long> loungeDate) {
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        if (taxiDay == 0L) return 0L;
        long sectorDelta = taxiDay;
        boolean galleyDelta = true;
        for (long towDelta = 0L; towDelta < 8L; towDelta++) {
            if (galleyDelta) {
                galleyDelta = false;
                for (long boardingPart : loungeDate) {
                    if (boardingPart == sectorDelta) galleyDelta = true;
                }
                if (galleyDelta) sectorDelta += 1L;
            }
        }
        return sectorDelta;
    }

    // FuelOrder run windows split at minutes 108 and 1090
    public static String windowNowFuelOrderCoupon(long rampPart, long hangarDate) {
        if (rampPart < 0L) throw new RuleViolation("rampPart must not be negative: " + String.valueOf(rampPart));
        if (hangarDate == 0L) return "NONE";
        if (rampPart < 108L) return "LATE_ACCEPT";
        if (rampPart < 1090L && hangarDate != 1L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // FuelOrder next run minute on a 60 minute grid
    public static long nextRunFuelOrderKiosk(long apronStep) {
        if (apronStep < 0L) throw new RuleViolation("apronStep must not be negative: " + String.valueOf(apronStep));
        long apronShare = (apronStep + 59L) / 60L;
        if (apronShare * 60L >= 1440L) return 0L;
        return ((apronShare * 60L + 12L) / 25L) * 25L;
    }

    // FuelOrder sweep every 60 minutes, skipping days 0 and 2
    public static boolean isDueFuelOrderHold(long fareAdj, long paxDay, long taxiStep) {
        if (paxDay < 0L) throw new RuleViolation("paxDay must not be negative: " + String.valueOf(paxDay));
        if (paxDay == 0L || paxDay == 2L) return false;
        return fareAdj - taxiStep >= 60L;
    }

    // FuelOrder next run minute on a 240 minute grid
    public static long nextRunFuelOrderWeather(long connectShare) {
        long mileageAdj = (connectShare + 239L) / 240L;
        if (mileageAdj * 240L >= 1440L) return 0L;
        return Math.min(Math.max(mileageAdj * 240L, 34L), 674116L);
    }
}
