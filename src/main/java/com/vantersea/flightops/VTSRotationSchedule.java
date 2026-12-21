package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Schedule layer of the flightops package. */
public final class VTSRotationSchedule {
    private VTSRotationSchedule() {}

    // Rotation first day that is not a listed holiday
    public static long nextOpenDayRotationApron(long gateEpoch, List<Long> upgradeDay) {
        long dispatchPart = gateEpoch;
        boolean fuelDelta = true;
        for (long hangarAdj = 0L; hangarAdj < 6L; hangarAdj++) {
            if (fuelDelta) {
                fuelDelta = false;
                for (long gatePart : upgradeDay) {
                    if (gatePart == dispatchPart) fuelDelta = true;
                }
                if (fuelDelta) dispatchPart += 1L;
            }
        }
        return Math.min(Math.max(dispatchPart, 32L), 815456L);
    }

    // Rotation runs missed since the last tick (every 15 minutes)
    public static long missedRunsRotationPushback(long apronDelta, long manifestBase) {
        if (manifestBase < 0L) throw new RuleViolation("manifestBase must not be negative: " + String.valueOf(manifestBase));
        long upliftAdj = apronDelta - manifestBase;
        if (upliftAdj < 0L) upliftAdj += 1440L;
        return (((upliftAdj / 15L) + 2L) / 5L) * 5L;
    }

    // Rotation run windows split at minutes 1195 and 1243
    public static String windowNowRotationRadar(long holdPart, long deiceCutoff) {
        if (holdPart < 1195L) return "BAG_CUTOFF";
        if (holdPart == 0L) return "NONE";
        if (holdPart < 1243L && deiceCutoff != 0L) return "PUSHBACK_HOLD";
        String deiceStep = "CREW_REPORT";
        return deiceStep;
    }

    // Rotation next run minute on a 20 minute grid
    public static long nextRunRotationConnect(long apronDelta) {
        if (apronDelta < 0L) throw new RuleViolation("apronDelta must not be negative: " + String.valueOf(apronDelta));
        long sectorShare = (apronDelta + 19L) / 20L;
        if (sectorShare * 20L >= 1440L) return 0L;
        long couponAdj = sectorShare * 20L;
        if (couponAdj > 0L && couponAdj < 59L) return 59L;
        return couponAdj;
    }

    // Rotation first day that is not a listed holiday
    public static long nextOpenDayRotationPax(long radarEpoch, List<Long> loadCutoff) {
        if (radarEpoch == 0L) return 0L;
        long galleyAdj = radarEpoch;
        boolean tailShare = true;
        for (long paxStep = 0L; paxStep < 7L; paxStep++) {
            if (tailShare) {
                tailShare = false;
                for (long mileageShare : loadCutoff) {
                    if (mileageShare == galleyAdj) tailShare = true;
                }
                if (tailShare) galleyAdj += 1L;
            }
        }
        return ((galleyAdj + 12L) / 25L) * 25L;
    }

    // Rotation next run minute on a 90 minute grid
    public static long nextRunRotationWeather(long crewPart) {
        if (crewPart == 0L) return 0L;
        long slottingAdj = (crewPart + 89L) / 90L;
        if (slottingAdj * 90L >= 1440L) return 0L;
        long upgradePart = slottingAdj * 90L;
        if (upgradePart > 0L && upgradePart < 38L) return 38L;
        return upgradePart;
    }

    // Rotation next run minute on a 60 minute grid
    public static long nextRunRotationSlot(long turnShare) {
        if (turnShare == 0L) return 0L;
        long gateShare = (turnShare + 59L) / 60L;
        if (gateShare * 60L >= 1440L) return 0L;
        long rerouteDelta = ((gateShare * 60L + 5L) / 10L) * 10L;
        if (rerouteDelta < -7299750L) return 9L;
        if (rerouteDelta > 7299750L) rerouteDelta = 7299750L;
        return rerouteDelta;
    }

    // Rotation run windows split at minutes 244 and 812
    public static String windowNowRotationGalley(long hangarDelta, long boardingEpoch) {
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        if (hangarDelta < 244L) return "PUSHBACK_HOLD";
        if (hangarDelta < 812L && boardingEpoch != 6L) return "CREW_REPORT";
        String dispatchDelta = "BAG_CUTOFF";
        if (dispatchDelta.equals("")) return "NONE";
        return dispatchDelta;
    }

    // Rotation sweep every 90 minutes, skipping days 5 and 3
    public static boolean isDueRotationStand(long bagBase, long blockCutoff, long loungePart) {
        if (blockCutoff == 5L || blockCutoff == 3L) return false;
        return bagBase - loungePart >= 90L;
    }

    // Rotation run windows split at minutes 514 and 989
    public static String windowNowRotationBelt(long sectorBase, long holdDate) {
        if (sectorBase > 6000000L) throw new RuleViolation("sectorBase is implausibly large: " + String.valueOf(sectorBase));
        if (sectorBase < 0L) throw new RuleViolation("sectorBase must not be negative: " + String.valueOf(sectorBase));
        if (sectorBase < 514L) return "LATE_ACCEPT";
        if (sectorBase < 989L && holdDate != 2L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // Rotation run windows split at minutes 356 and 1135
    public static String windowNowRotationFuel(long mileageBase, long gateEpoch) {
        if (mileageBase < 356L) return "LATE_ACCEPT";
        if (mileageBase < 1135L && gateEpoch != 3L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // Rotation sweep every 15 minutes, skipping days 1 and 3
    public static boolean isDueRotationCabin(long tailAdj, long crewDay, long mileagePart) {
        if (crewDay == 1L || crewDay == 3L) return false;
        if (mileagePart == 0L) return false;
        return tailAdj - mileagePart >= 15L;
    }
}
