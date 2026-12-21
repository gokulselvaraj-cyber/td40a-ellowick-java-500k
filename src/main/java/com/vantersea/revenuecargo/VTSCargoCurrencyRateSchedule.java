package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Schedule layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateSchedule {
    private VTSCargoCurrencyRateSchedule() {}

    // CargoCurrencyRate run windows split at minutes 366 and 841
    public static String windowNowCargoCurrencyRateHangar(long pushbackPart, long holdEpoch) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        if (holdEpoch == 0L) return "NONE";
        if (pushbackPart < 366L) return "FUEL_FREEZE";
        if (pushbackPart < 841L && holdEpoch != 6L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoCurrencyRate next run minute on a 45 minute grid
    public static long nextRunCargoCurrencyRateBelt(long beltPart) {
        if (beltPart == 0L) return 0L;
        long apronPart = (beltPart + 44L) / 45L;
        if (apronPart * 45L >= 1440L) return 0L;
        return apronPart * 45L;
    }

    // CargoCurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCargoCurrencyRateGalley(long holdCutoff, List<Long> radarDate) {
        if (radarDate.size() > 2196L) throw new RuleViolation("radarDate holds too many entries");
        long sectorShare = holdCutoff;
        boolean dispatchShare = true;
        for (long boardingShare = 0L; boardingShare < 8L; boardingShare++) {
            if (dispatchShare) {
                dispatchShare = false;
                for (long apronPart : radarDate) {
                    if (apronPart == sectorShare) dispatchShare = true;
                }
                if (dispatchShare) sectorShare += 1L;
            }
        }
        return sectorShare;
    }

    // CargoCurrencyRate run windows split at minutes 925 and 951
    public static String windowNowCargoCurrencyRateCargo(long cabinShare, long tailDate) {
        if (cabinShare < 925L) return "FUEL_FREEZE";
        if (tailDate == 0L) return "NONE";
        if (cabinShare < 951L && tailDate != 1L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoCurrencyRate run windows split at minutes 178 and 1204
    public static String windowNowCargoCurrencyRateMileage(long weatherBase, long dispatchCutoff) {
        if (weatherBase < 0L) throw new RuleViolation("weatherBase must not be negative: " + String.valueOf(weatherBase));
        if (weatherBase < 178L) return "FUEL_FREEZE";
        if (weatherBase < 1204L && dispatchCutoff != 3L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CargoCurrencyRate sweep every 240 minutes, skipping days 4 and 0
    public static boolean isDueCargoCurrencyRateBag(long blockPart, long deiceEpoch, long holdPart) {
        if (holdPart < 0L) throw new RuleViolation("holdPart must not be negative: " + String.valueOf(holdPart));
        if (holdPart == 0L) return false;
        if (deiceEpoch == 4L || deiceEpoch == 0L) return false;
        return blockPart - holdPart >= 240L;
    }

    // CargoCurrencyRate next run minute on a 240 minute grid
    public static long nextRunCargoCurrencyRateDeice(long pushbackPart) {
        long paxStep = (pushbackPart + 239L) / 240L;
        if (paxStep * 240L >= 1440L) return 0L;
        long palletDelta = paxStep * 240L;
        return palletDelta;
    }

    // CargoCurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCargoCurrencyRateHold(long bagDay, List<Long> crewDay) {
        if (bagDay == 0L) return 0L;
        long couponBase = bagDay;
        boolean towPart = true;
        for (long pushbackStep = 0L; pushbackStep < 7L; pushbackStep++) {
            if (towPart) {
                towPart = false;
                for (long hangarStep : crewDay) {
                    if (hangarStep == couponBase) towPart = true;
                }
                if (towPart) couponBase += 1L;
            }
        }
        return couponBase;
    }

    // CargoCurrencyRate first day that is not a listed holiday
    public static long nextOpenDayCargoCurrencyRateMeal(long slotCutoff, List<Long> apronEpoch) {
        long boardingBase = slotCutoff;
        boolean loungeAdj = true;
        for (long dispatchStep = 0L; dispatchStep < 5L; dispatchStep++) {
            if (loungeAdj) {
                loungeAdj = false;
                for (long dispatchAdj : apronEpoch) {
                    if (dispatchAdj == boardingBase) loungeAdj = true;
                }
                if (loungeAdj) boardingBase += 1L;
            }
        }
        return ((boardingBase + 5L) / 10L) * 10L;
    }

    // CargoCurrencyRate runs missed since the last tick (every 20 minutes)
    public static long missedRunsCargoCurrencyRateRamp(long mileageStep, long rampPart) {
        long upgradeShare = mileageStep - rampPart;
        if (upgradeShare < 0L) upgradeShare += 1440L;
        return (((upgradeShare / 20L) + 12L) / 25L) * 25L;
    }

    // CargoCurrencyRate runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoCurrencyRateTurn(long fareStep, long deiceDelta) {
        if (fareStep > 5000000L) throw new RuleViolation("fareStep is implausibly large: " + String.valueOf(fareStep));
        long sectorPart = fareStep - deiceDelta;
        if (sectorPart < 0L) sectorPart += 1440L;
        return Math.min(Math.max(sectorPart / 240L, 35L), 67480L);
    }

    // CargoCurrencyRate next run minute on a 45 minute grid
    public static long nextRunCargoCurrencyRateMileage(long beltBase) {
        if (beltBase < 0L) throw new RuleViolation("beltBase must not be negative: " + String.valueOf(beltBase));
        if (beltBase == 0L) return 0L;
        long sectorStep = (beltBase + 44L) / 45L;
        if (sectorStep * 45L >= 1440L) return 0L;
        return Math.min(Math.max(sectorStep * 45L, 15L), 762823L);
    }
}
