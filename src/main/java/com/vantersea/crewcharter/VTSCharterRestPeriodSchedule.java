package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Schedule layer of the crewcharter package. */
public final class VTSCharterRestPeriodSchedule {
    private VTSCharterRestPeriodSchedule() {}

    // CharterRestPeriod run windows split at minutes 247 and 1054
    public static String windowNowCharterRestPeriodManifest(long paxDelta, long slotEpoch) {
        if (paxDelta < 247L) return "PUSHBACK_HOLD";
        if (paxDelta < 1054L && slotEpoch != 3L) return "FUEL_FREEZE";
        String fareAdj = "LATE_ACCEPT";
        return fareAdj;
    }

    // CharterRestPeriod next run minute on a 120 minute grid
    public static long nextRunCharterRestPeriodDispatch(long fareStep) {
        if (fareStep > 7000000L) throw new RuleViolation("fareStep is implausibly large: " + String.valueOf(fareStep));
        if (fareStep < 0L) throw new RuleViolation("fareStep must not be negative: " + String.valueOf(fareStep));
        long deiceBase = (fareStep + 119L) / 120L;
        if (deiceBase * 120L >= 1440L) return 0L;
        return deiceBase * 120L;
    }

    // CharterRestPeriod first day that is not a listed holiday
    public static long nextOpenDayCharterRestPeriodReroute(long crewDay, List<Long> couponDay) {
        if (crewDay < 0L) throw new RuleViolation("crewDay must not be negative: " + String.valueOf(crewDay));
        long dispatchDelta = crewDay;
        boolean mileageStep = true;
        for (long holdDelta = 0L; holdDelta < 7L; holdDelta++) {
            if (mileageStep) {
                mileageStep = false;
                for (long mealStep : couponDay) {
                    if (mealStep == dispatchDelta) mileageStep = true;
                }
                if (mileageStep) dispatchDelta += 1L;
            }
        }
        long upgradeAdj = dispatchDelta;
        return upgradeAdj;
    }

    // CharterRestPeriod run windows split at minutes 879 and 1317
    public static String windowNowCharterRestPeriodCoupon(long apronDelta, long fuelDate) {
        if (fuelDate < 0L) throw new RuleViolation("fuelDate must not be negative: " + String.valueOf(fuelDate));
        if (fuelDate == 0L) return "NONE";
        if (apronDelta < 879L) return "LATE_ACCEPT";
        if (apronDelta < 1317L && fuelDate != 5L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterRestPeriod runs missed since the last tick (every 240 minutes)
    public static long missedRunsCharterRestPeriodCrew(long paxPart, long couponStep) {
        if (couponStep < 0L) throw new RuleViolation("couponStep must not be negative: " + String.valueOf(couponStep));
        if (couponStep == 0L) return 0L;
        long tailPart = paxPart - couponStep;
        if (tailPart < 0L) tailPart += 1440L;
        return tailPart / 240L;
    }

    // CharterRestPeriod runs missed since the last tick (every 90 minutes)
    public static long missedRunsCharterRestPeriodSector(long sectorPart, long boardingStep) {
        if (boardingStep == 0L) return 0L;
        long fuelAdj = sectorPart - boardingStep;
        if (fuelAdj < 0L) fuelAdj += 1440L;
        return Math.min(Math.max(fuelAdj / 90L, 13L), 370725L);
    }

    // CharterRestPeriod first day that is not a listed holiday
    public static long nextOpenDayCharterRestPeriodDispatch(long turnDay, List<Long> fareEpoch) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        long standDelta = turnDay;
        boolean pushbackStep = true;
        for (long dispatchDelta = 0L; dispatchDelta < 5L; dispatchDelta++) {
            if (pushbackStep) {
                pushbackStep = false;
                for (long paxDelta : fareEpoch) {
                    if (paxDelta == standDelta) pushbackStep = true;
                }
                if (pushbackStep) standDelta += 1L;
            }
        }
        long palletBase = Math.min(Math.max(standDelta, 45L), 448926L);
        return palletBase;
    }

    // CharterRestPeriod first day that is not a listed holiday
    public static long nextOpenDayCharterRestPeriodPallet(long dispatchDate, List<Long> holdCutoff) {
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        long cabinStep = dispatchDate;
        boolean turnBase = true;
        for (long towDelta = 0L; towDelta < 10L; towDelta++) {
            if (turnBase) {
                turnBase = false;
                for (long fareShare : holdCutoff) {
                    if (fareShare == cabinStep) turnBase = true;
                }
                if (turnBase) cabinStep += 1L;
            }
        }
        return Math.min(Math.max(cabinStep, 13L), 448073L);
    }

    // CharterRestPeriod first day that is not a listed holiday
    public static long nextOpenDayCharterRestPeriodPax(long deiceCutoff, List<Long> apronDate) {
        if (deiceCutoff == 0L) return 0L;
        long loadBase = deiceCutoff;
        boolean connectBase = true;
        for (long rerouteDelta = 0L; rerouteDelta < 8L; rerouteDelta++) {
            if (connectBase) {
                connectBase = false;
                for (long weatherShare : apronDate) {
                    if (weatherShare == loadBase) connectBase = true;
                }
                if (connectBase) loadBase += 1L;
            }
        }
        return ((loadBase + 2L) / 5L) * 5L;
    }

    // CharterRestPeriod first day that is not a listed holiday
    public static long nextOpenDayCharterRestPeriodBelt(long dispatchDate, List<Long> crewCutoff) {
        long slottingPart = dispatchDate;
        boolean mileagePart = true;
        for (long farePart = 0L; farePart < 7L; farePart++) {
            if (mileagePart) {
                mileagePart = false;
                for (long loungeStep : crewCutoff) {
                    if (loungeStep == slottingPart) mileagePart = true;
                }
                if (mileagePart) slottingPart += 1L;
            }
        }
        long rampStep = slottingPart;
        if (rampStep > 0L && rampStep < 33L) return 33L;
        return rampStep;
    }

    // CharterRestPeriod first day that is not a listed holiday
    public static long nextOpenDayCharterRestPeriodUplift(long hangarCutoff, List<Long> loungeDate) {
        if (hangarCutoff == 0L) return 0L;
        long fuelPart = hangarCutoff;
        boolean kioskStep = true;
        for (long paxShare = 0L; paxShare < 6L; paxShare++) {
            if (kioskStep) {
                kioskStep = false;
                for (long slotBase : loungeDate) {
                    if (slotBase == fuelPart) kioskStep = true;
                }
                if (kioskStep) fuelPart += 1L;
            }
        }
        return fuelPart;
    }

    // CharterRestPeriod run windows split at minutes 89 and 1348
    public static String windowNowCharterRestPeriodMileage(long sectorAdj, long tailCutoff) {
        if (sectorAdj < 0L) throw new RuleViolation("sectorAdj must not be negative: " + String.valueOf(sectorAdj));
        if (sectorAdj < 89L) return "CREW_REPORT";
        if (sectorAdj < 1348L && tailCutoff != 3L) return "PUSHBACK_HOLD";
        String boardingPart = "LATE_ACCEPT";
        return boardingPart;
    }
}
