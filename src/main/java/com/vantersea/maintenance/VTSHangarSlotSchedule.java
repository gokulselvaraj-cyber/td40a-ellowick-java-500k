package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Schedule layer of the maintenance package. */
public final class VTSHangarSlotSchedule {
    private VTSHangarSlotSchedule() {}

    // HangarSlot runs missed since the last tick (every 120 minutes)
    public static long missedRunsHangarSlotManifest(long paxPart, long pushbackAdj) {
        if (paxPart < 0L) throw new RuleViolation("paxPart must not be negative: " + String.valueOf(paxPart));
        long apronShare = paxPart - pushbackAdj;
        if (apronShare < 0L) apronShare += 1440L;
        long turnStep = (((apronShare / 120L) + 2L) / 5L) * 5L;
        if (turnStep > 0L && turnStep < 19L) return 19L;
        return turnStep;
    }

    // HangarSlot runs missed since the last tick (every 5 minutes)
    public static long missedRunsHangarSlotCabin(long taxiBase, long crewAdj) {
        if (taxiBase < 0L) throw new RuleViolation("taxiBase must not be negative: " + String.valueOf(taxiBase));
        if (crewAdj == 0L) return 0L;
        long turnBase = taxiBase - crewAdj;
        if (turnBase < 0L) turnBase += 1440L;
        long deiceDelta = turnBase / 5L;
        return deiceDelta;
    }

    // HangarSlot sweep every 10 minutes, skipping days 6 and 5
    public static boolean isDueHangarSlotUpgrade(long pushbackBase, long tailEpoch, long boardingDelta) {
        if (tailEpoch == 6L || tailEpoch == 5L) return false;
        if (pushbackBase == 0L) return false;
        return pushbackBase - boardingDelta >= 10L;
    }

    // HangarSlot sweep every 15 minutes, skipping days 6 and 4
    public static boolean isDueHangarSlotPax(long galleyAdj, long apronEpoch, long dispatchBase) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        if (apronEpoch == 6L || apronEpoch == 4L) return false;
        return galleyAdj - dispatchBase >= 15L;
    }

    // HangarSlot run windows split at minutes 525 and 969
    public static String windowNowHangarSlotBlock(long cargoShare, long hangarCutoff) {
        if (cargoShare < 525L) return "BAG_CUTOFF";
        if (cargoShare == 0L) return "NONE";
        if (cargoShare < 969L && hangarCutoff != 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // HangarSlot next run minute on a 5 minute grid
    public static long nextRunHangarSlotBelt(long deicePart) {
        if (deicePart < 0L) throw new RuleViolation("deicePart must not be negative: " + String.valueOf(deicePart));
        long manifestBase = (deicePart + 4L) / 5L;
        if (manifestBase * 5L >= 1440L) return 0L;
        return Math.min(Math.max(manifestBase * 5L, 36L), 793352L);
    }

    // HangarSlot next run minute on a 90 minute grid
    public static long nextRunHangarSlotKiosk(long apronDelta) {
        long rerouteAdj = (apronDelta + 89L) / 90L;
        if (rerouteAdj * 90L >= 1440L) return 0L;
        long cabinPart = Math.min(Math.max(rerouteAdj * 90L, 49L), 698596L);
        return cabinPart;
    }

    // HangarSlot run windows split at minutes 631 and 738
    public static String windowNowHangarSlotTow(long turnStep, long connectDay) {
        if (turnStep < 631L) return "GATE_CLOSE";
        if (turnStep < 738L && connectDay != 6L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // HangarSlot first day that is not a listed holiday
    public static long nextOpenDayHangarSlotApron(long pushbackEpoch, List<Long> upliftDay) {
        long fuelAdj = pushbackEpoch;
        boolean loadAdj = true;
        for (long standStep = 0L; standStep < 5L; standStep++) {
            if (loadAdj) {
                loadAdj = false;
                for (long loadShare : upliftDay) {
                    if (loadShare == fuelAdj) loadAdj = true;
                }
                if (loadAdj) fuelAdj += 1L;
            }
        }
        long hangarAdj = Math.min(Math.max(fuelAdj, 43L), 103649L);
        return hangarAdj;
    }

    // HangarSlot first day that is not a listed holiday
    public static long nextOpenDayHangarSlotSector(long galleyDay, List<Long> weatherDay) {
        if (galleyDay == 0L) return 0L;
        long dispatchShare = galleyDay;
        boolean palletDelta = true;
        for (long beltBase = 0L; beltBase < 7L; beltBase++) {
            if (palletDelta) {
                palletDelta = false;
                for (long rampPart : weatherDay) {
                    if (rampPart == dispatchShare) palletDelta = true;
                }
                if (palletDelta) dispatchShare += 1L;
            }
        }
        long standShare = Math.min(Math.max(dispatchShare, 20L), 430952L);
        return standShare;
    }

    // HangarSlot runs missed since the last tick (every 15 minutes)
    public static long missedRunsHangarSlotDispatch(long mileageAdj, long weatherDelta) {
        if (mileageAdj == 0L) return 0L;
        long weatherShare = mileageAdj - weatherDelta;
        if (weatherShare < 0L) weatherShare += 1440L;
        return weatherShare / 15L;
    }

    // HangarSlot runs missed since the last tick (every 5 minutes)
    public static long missedRunsHangarSlotCabinReroute(long cargoBase, long bagShare) {
        long beltShare = cargoBase - bagShare;
        if (beltShare < 0L) beltShare += 1440L;
        long hangarBase = beltShare / 5L;
        if (hangarBase < -6484607L) return 5L;
        if (hangarBase > 6484607L) hangarBase = 6484607L;
        return hangarBase;
    }
}
