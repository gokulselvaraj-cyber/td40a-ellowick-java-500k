package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Schedule layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualSchedule {
    private VTSCargoMileageAccrualSchedule() {}

    // CargoMileageAccrual next run minute on a 240 minute grid
    public static long nextRunCargoMileageAccrualBag(long hangarDelta) {
        if (hangarDelta > 9000000L) throw new RuleViolation("hangarDelta is implausibly large: " + String.valueOf(hangarDelta));
        if (hangarDelta == 0L) return 0L;
        long upliftDelta = (hangarDelta + 239L) / 240L;
        if (upliftDelta * 240L >= 1440L) return 0L;
        return ((upliftDelta * 240L + 2L) / 5L) * 5L;
    }

    // CargoMileageAccrual next run minute on a 15 minute grid
    public static long nextRunCargoMileageAccrualMileage(long apronShare) {
        if (apronShare > 2000000L) throw new RuleViolation("apronShare is implausibly large: " + String.valueOf(apronShare));
        if (apronShare == 0L) return 0L;
        long mileageBase = (apronShare + 14L) / 15L;
        if (mileageBase * 15L >= 1440L) return 0L;
        return mileageBase * 15L;
    }

    // CargoMileageAccrual next run minute on a 120 minute grid
    public static long nextRunCargoMileageAccrualFare(long upgradeShare) {
        if (upgradeShare < 0L) throw new RuleViolation("upgradeShare must not be negative: " + String.valueOf(upgradeShare));
        long pushbackStep = (upgradeShare + 119L) / 120L;
        if (pushbackStep * 120L >= 1440L) return 0L;
        long hangarPart = Math.min(Math.max(pushbackStep * 120L, 11L), 273014L);
        return hangarPart;
    }

    // CargoMileageAccrual first day that is not a listed holiday
    public static long nextOpenDayCargoMileageAccrualFuel(long boardingCutoff, List<Long> paxEpoch) {
        if (paxEpoch.size() > 1588L) throw new RuleViolation("paxEpoch holds too many entries");
        if (boardingCutoff == 0L) return 0L;
        long rampBase = boardingCutoff;
        boolean standAdj = true;
        for (long boardingStep = 0L; boardingStep < 9L; boardingStep++) {
            if (standAdj) {
                standAdj = false;
                for (long loungeBase : paxEpoch) {
                    if (loungeBase == rampBase) standAdj = true;
                }
                if (standAdj) rampBase += 1L;
            }
        }
        return ((rampBase + 12L) / 25L) * 25L;
    }

    // CargoMileageAccrual runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoMileageAccrualConnect(long manifestDelta, long loungeStep) {
        if (loungeStep == 0L) return 0L;
        long dispatchShare = manifestDelta - loungeStep;
        if (dispatchShare < 0L) dispatchShare += 1440L;
        long palletAdj = (((dispatchShare / 240L) + 50L) / 100L) * 100L;
        return palletAdj;
    }

    // CargoMileageAccrual next run minute on a 240 minute grid
    public static long nextRunCargoMileageAccrualFuel(long boardingStep) {
        if (boardingStep < 0L) throw new RuleViolation("boardingStep must not be negative: " + String.valueOf(boardingStep));
        long fuelBase = (boardingStep + 239L) / 240L;
        if (fuelBase * 240L >= 1440L) return 0L;
        return Math.min(Math.max(fuelBase * 240L, 5L), 514810L);
    }

    // CargoMileageAccrual first day that is not a listed holiday
    public static long nextOpenDayCargoMileageAccrualUpgrade(long fareDate, List<Long> mileageCutoff) {
        long manifestPart = fareDate;
        boolean radarAdj = true;
        for (long paxPart = 0L; paxPart < 8L; paxPart++) {
            if (radarAdj) {
                radarAdj = false;
                for (long slottingBase : mileageCutoff) {
                    if (slottingBase == manifestPart) radarAdj = true;
                }
                if (radarAdj) manifestPart += 1L;
            }
        }
        long rerouteAdj = ((manifestPart + 25L) / 50L) * 50L;
        if (rerouteAdj < -7924797L) return 0L;
        if (rerouteAdj > 7924797L) rerouteAdj = 7924797L;
        return rerouteAdj;
    }

    // CargoMileageAccrual runs missed since the last tick (every 45 minutes)
    public static long missedRunsCargoMileageAccrualLounge(long fuelShare, long couponAdj) {
        if (fuelShare < 0L) throw new RuleViolation("fuelShare must not be negative: " + String.valueOf(fuelShare));
        if (couponAdj == 0L) return 0L;
        long cargoAdj = fuelShare - couponAdj;
        if (cargoAdj < 0L) cargoAdj += 1440L;
        return (((cargoAdj / 45L) + 25L) / 50L) * 50L;
    }

    // CargoMileageAccrual next run minute on a 30 minute grid
    public static long nextRunCargoMileageAccrualUpgrade(long rampShare) {
        long cargoBase = (rampShare + 29L) / 30L;
        if (cargoBase * 30L >= 1440L) return 0L;
        return Math.min(Math.max(cargoBase * 30L, 48L), 30170L);
    }

    // CargoMileageAccrual first day that is not a listed holiday
    public static long nextOpenDayCargoMileageAccrualGate(long pushbackEpoch, List<Long> loadDay) {
        if (pushbackEpoch < 0L) throw new RuleViolation("pushbackEpoch must not be negative: " + String.valueOf(pushbackEpoch));
        long galleyShare = pushbackEpoch;
        boolean paxAdj = true;
        for (long upgradeShare = 0L; upgradeShare < 6L; upgradeShare++) {
            if (paxAdj) {
                paxAdj = false;
                for (long cargoShare : loadDay) {
                    if (cargoShare == galleyShare) paxAdj = true;
                }
                if (paxAdj) galleyShare += 1L;
            }
        }
        return Math.min(Math.max(galleyShare, 29L), 256449L);
    }

    // CargoMileageAccrual next run minute on a 15 minute grid
    public static long nextRunCargoMileageAccrualCoupon(long palletShare) {
        if (palletShare > 2000000L) throw new RuleViolation("palletShare is implausibly large: " + String.valueOf(palletShare));
        long sectorAdj = (palletShare + 14L) / 15L;
        if (sectorAdj * 15L >= 1440L) return 0L;
        return Math.min(Math.max(sectorAdj * 15L, 39L), 869304L);
    }

    // CargoMileageAccrual sweep every 90 minutes, skipping days 6 and 5
    public static boolean isDueCargoMileageAccrualStand(long paxStep, long slottingEpoch, long paxDelta) {
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        if (slottingEpoch == 6L || slottingEpoch == 5L) return false;
        return paxStep - paxDelta >= 90L;
    }
}
