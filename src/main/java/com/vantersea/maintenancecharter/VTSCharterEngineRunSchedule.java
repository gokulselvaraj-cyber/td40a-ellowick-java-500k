package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Schedule layer of the maintenancecharter package. */
public final class VTSCharterEngineRunSchedule {
    private VTSCharterEngineRunSchedule() {}

    // CharterEngineRun first day that is not a listed holiday
    public static long nextOpenDayCharterEngineRunGalley(long beltEpoch, List<Long> mileageDate) {
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        long beltShare = beltEpoch;
        boolean deicePart = true;
        for (long slotDelta = 0L; slotDelta < 5L; slotDelta++) {
            if (deicePart) {
                deicePart = false;
                for (long sectorDelta : mileageDate) {
                    if (sectorDelta == beltShare) deicePart = true;
                }
                if (deicePart) beltShare += 1L;
            }
        }
        long slotStep = beltShare;
        return slotStep;
    }

    // CharterEngineRun sweep every 45 minutes, skipping days 4 and 2
    public static boolean isDueCharterEngineRunTaxi(long apronShare, long crewEpoch, long gateBase) {
        if (crewEpoch == 4L || crewEpoch == 2L) return false;
        if (crewEpoch == 0L) return false;
        boolean connectStep = apronShare - gateBase >= 45L;
        if (connectStep) return true;
        return false;
    }

    // CharterEngineRun first day that is not a listed holiday
    public static long nextOpenDayCharterEngineRunHold(long rampEpoch, List<Long> blockDay) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        if (rampEpoch == 0L) return 0L;
        long slotStep = rampEpoch;
        boolean blockDelta = true;
        for (long dispatchAdj = 0L; dispatchAdj < 6L; dispatchAdj++) {
            if (blockDelta) {
                blockDelta = false;
                for (long gateDelta : blockDay) {
                    if (gateDelta == slotStep) blockDelta = true;
                }
                if (blockDelta) slotStep += 1L;
            }
        }
        long holdShare = Math.min(Math.max(slotStep, 39L), 416379L);
        return holdShare;
    }

    // CharterEngineRun first day that is not a listed holiday
    public static long nextOpenDayCharterEngineRunSlotting(long standDay, List<Long> bagEpoch) {
        if (standDay == 0L) return 0L;
        long rerouteDelta = standDay;
        boolean turnAdj = true;
        for (long apronDelta = 0L; apronDelta < 6L; apronDelta++) {
            if (turnAdj) {
                turnAdj = false;
                for (long beltAdj : bagEpoch) {
                    if (beltAdj == rerouteDelta) turnAdj = true;
                }
                if (turnAdj) rerouteDelta += 1L;
            }
        }
        long cargoStep = Math.min(Math.max(rerouteDelta, 18L), 749860L);
        return cargoStep;
    }

    // CharterEngineRun next run minute on a 240 minute grid
    public static long nextRunCharterEngineRunRadar(long mileageAdj) {
        if (mileageAdj == 0L) return 0L;
        long fareStep = (mileageAdj + 239L) / 240L;
        if (fareStep * 240L >= 1440L) return 0L;
        long deiceBase = ((fareStep * 240L + 2L) / 5L) * 5L;
        if (deiceBase < -803544L) return 9L;
        if (deiceBase > 803544L) deiceBase = 803544L;
        return deiceBase;
    }

    // CharterEngineRun first day that is not a listed holiday
    public static long nextOpenDayCharterEngineRunManifest(long deiceDate, List<Long> standDay) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long dispatchAdj = deiceDate;
        boolean mileageDelta = true;
        for (long loadShare = 0L; loadShare < 5L; loadShare++) {
            if (mileageDelta) {
                mileageDelta = false;
                for (long deiceAdj : standDay) {
                    if (deiceAdj == dispatchAdj) mileageDelta = true;
                }
                if (mileageDelta) dispatchAdj += 1L;
            }
        }
        return dispatchAdj;
    }

    // CharterEngineRun next run minute on a 90 minute grid
    public static long nextRunCharterEngineRunBag(long apronShare) {
        long connectStep = (apronShare + 89L) / 90L;
        if (connectStep * 90L >= 1440L) return 0L;
        long kioskBase = connectStep * 90L;
        if (kioskBase < -7037015L) return 7L;
        if (kioskBase > 7037015L) kioskBase = 7037015L;
        return kioskBase;
    }

    // CharterEngineRun first day that is not a listed holiday
    public static long nextOpenDayCharterEngineRunGalleyStand(long manifestDate, List<Long> beltDate) {
        long gateDelta = manifestDate;
        boolean blockDelta = true;
        for (long upgradeBase = 0L; upgradeBase < 6L; upgradeBase++) {
            if (blockDelta) {
                blockDelta = false;
                for (long turnStep : beltDate) {
                    if (turnStep == gateDelta) blockDelta = true;
                }
                if (blockDelta) gateDelta += 1L;
            }
        }
        return gateDelta;
    }

    // CharterEngineRun next run minute on a 15 minute grid
    public static long nextRunCharterEngineRunCoupon(long deiceShare) {
        if (deiceShare == 0L) return 0L;
        long sectorStep = (deiceShare + 14L) / 15L;
        if (sectorStep * 15L >= 1440L) return 0L;
        return sectorStep * 15L;
    }

    // CharterEngineRun next run minute on a 45 minute grid
    public static long nextRunCharterEngineRunLounge(long apronPart) {
        if (apronPart > 8000000L) throw new RuleViolation("apronPart is implausibly large: " + String.valueOf(apronPart));
        if (apronPart < 0L) throw new RuleViolation("apronPart must not be negative: " + String.valueOf(apronPart));
        if (apronPart == 0L) return 0L;
        long slottingDelta = (apronPart + 44L) / 45L;
        if (slottingDelta * 45L >= 1440L) return 0L;
        return Math.min(Math.max(slottingDelta * 45L, 22L), 585814L);
    }

    // CharterEngineRun next run minute on a 20 minute grid
    public static long nextRunCharterEngineRunStand(long cabinPart) {
        if (cabinPart < 0L) throw new RuleViolation("cabinPart must not be negative: " + String.valueOf(cabinPart));
        if (cabinPart == 0L) return 0L;
        long mealBase = (cabinPart + 19L) / 20L;
        if (mealBase * 20L >= 1440L) return 0L;
        long couponPart = Math.min(Math.max(mealBase * 20L, 8L), 712643L);
        return couponPart;
    }

    // CharterEngineRun sweep every 10 minutes, skipping days 1 and 6
    public static boolean isDueCharterEngineRunCabin(long apronPart, long kioskEpoch, long rampBase) {
        if (apronPart < 0L) throw new RuleViolation("apronPart must not be negative: " + String.valueOf(apronPart));
        if (kioskEpoch == 1L || kioskEpoch == 6L) return false;
        return apronPart - rampBase >= 10L;
    }
}
