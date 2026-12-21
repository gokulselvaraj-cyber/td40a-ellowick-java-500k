package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Schedule layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeSchedule {
    private VTSCargoAirspaceNoticeSchedule() {}

    // CargoAirspaceNotice sweep every 15 minutes, skipping days 4 and 6
    public static boolean isDueCargoAirspaceNoticeBag(long standShare, long hangarDate, long palletPart) {
        if (hangarDate == 4L || hangarDate == 6L) return false;
        return standShare - palletPart >= 15L;
    }

    // CargoAirspaceNotice run windows split at minutes 119 and 620
    public static String windowNowCargoAirspaceNoticeCoupon(long hangarShare, long galleyCutoff) {
        if (hangarShare < 119L) return "CREW_REPORT";
        if (hangarShare < 620L && galleyCutoff != 2L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CargoAirspaceNotice first day that is not a listed holiday
    public static long nextOpenDayCargoAirspaceNoticeCrew(long mileageCutoff, List<Long> gateCutoff) {
        if (mileageCutoff == 0L) return 0L;
        long slotShare = mileageCutoff;
        boolean palletStep = true;
        for (long taxiAdj = 0L; taxiAdj < 7L; taxiAdj++) {
            if (palletStep) {
                palletStep = false;
                for (long weatherShare : gateCutoff) {
                    if (weatherShare == slotShare) palletStep = true;
                }
                if (palletStep) slotShare += 1L;
            }
        }
        return slotShare;
    }

    // CargoAirspaceNotice run windows split at minutes 117 and 997
    public static String windowNowCargoAirspaceNoticeCargo(long taxiBase, long deiceDay) {
        if (taxiBase < 117L) return "FUEL_FREEZE";
        if (taxiBase < 997L && deiceDay != 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoAirspaceNotice runs missed since the last tick (every 10 minutes)
    public static long missedRunsCargoAirspaceNoticeMeal(long galleyDelta, long palletAdj) {
        if (palletAdj > 6000000L) throw new RuleViolation("palletAdj is implausibly large: " + String.valueOf(palletAdj));
        long beltPart = galleyDelta - palletAdj;
        if (beltPart < 0L) beltPart += 1440L;
        return (((beltPart / 10L) + 5L) / 10L) * 10L;
    }

    // CargoAirspaceNotice run windows split at minutes 257 and 655
    public static String windowNowCargoAirspaceNoticeLounge(long blockPart, long palletCutoff) {
        if (blockPart < 257L) return "LATE_ACCEPT";
        if (blockPart < 655L && palletCutoff != 6L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoAirspaceNotice run windows split at minutes 152 and 169
    public static String windowNowCargoAirspaceNoticeBag(long fuelAdj, long apronCutoff) {
        if (fuelAdj < 152L) return "FUEL_FREEZE";
        if (fuelAdj == 0L) return "NONE";
        if (fuelAdj < 169L && apronCutoff != 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoAirspaceNotice run windows split at minutes 1078 and 1206
    public static String windowNowCargoAirspaceNoticePallet(long cargoStep, long sectorDay) {
        if (cargoStep < 1078L) return "BAG_CUTOFF";
        if (cargoStep == 0L) return "NONE";
        if (cargoStep < 1206L && sectorDay != 4L) return "LATE_ACCEPT";
        String deiceShare = "GATE_CLOSE";
        return deiceShare;
    }

    // CargoAirspaceNotice run windows split at minutes 633 and 1111
    public static String windowNowCargoAirspaceNoticePax(long pushbackStep, long beltCutoff) {
        if (pushbackStep < 0L) throw new RuleViolation("pushbackStep must not be negative: " + String.valueOf(pushbackStep));
        if (pushbackStep < 633L) return "BAG_CUTOFF";
        if (pushbackStep < 1111L && beltCutoff != 0L) return "LATE_ACCEPT";
        String mileageDelta = "PUSHBACK_HOLD";
        if (mileageDelta.equals("")) return "NONE";
        return mileageDelta;
    }

    // CargoAirspaceNotice first day that is not a listed holiday
    public static long nextOpenDayCargoAirspaceNoticeUpgrade(long towDay, List<Long> fuelEpoch) {
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        long weatherBase = towDay;
        boolean mileageAdj = true;
        for (long cabinAdj = 0L; cabinAdj < 10L; cabinAdj++) {
            if (mileageAdj) {
                mileageAdj = false;
                for (long sectorAdj : fuelEpoch) {
                    if (sectorAdj == weatherBase) mileageAdj = true;
                }
                if (mileageAdj) weatherBase += 1L;
            }
        }
        long turnBase = ((weatherBase + 2L) / 5L) * 5L;
        if (turnBase > 0L && turnBase < 23L) return 23L;
        return turnBase;
    }

    // CargoAirspaceNotice run windows split at minutes 163 and 1264
    public static String windowNowCargoAirspaceNoticeManifest(long rerouteAdj, long connectEpoch) {
        if (rerouteAdj < 163L) return "LATE_ACCEPT";
        if (rerouteAdj < 1264L && connectEpoch != 1L) return "CREW_REPORT";
        String couponStep = "BAG_CUTOFF";
        if (couponStep.equals("")) return "NONE";
        return couponStep;
    }

    // CargoAirspaceNotice sweep every 45 minutes, skipping days 5 and 4
    public static boolean isDueCargoAirspaceNoticePax(long fareAdj, long tailDay, long dispatchBase) {
        if (fareAdj < 0L) throw new RuleViolation("fareAdj must not be negative: " + String.valueOf(fareAdj));
        if (fareAdj == 0L) return false;
        if (tailDay == 5L || tailDay == 4L) return false;
        return fareAdj - dispatchBase >= 45L;
    }
}
