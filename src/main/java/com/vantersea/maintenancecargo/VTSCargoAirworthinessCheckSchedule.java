package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Schedule layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckSchedule {
    private VTSCargoAirworthinessCheckSchedule() {}

    // CargoAirworthinessCheck run windows split at minutes 327 and 843
    public static String windowNowCargoAirworthinessCheckKiosk(long mileagePart, long slottingEpoch) {
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        if (mileagePart < 327L) return "PUSHBACK_HOLD";
        if (mileagePart < 843L && slottingEpoch != 4L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CargoAirworthinessCheck runs missed since the last tick (every 60 minutes)
    public static long missedRunsCargoAirworthinessCheckCrew(long slottingAdj, long blockBase) {
        if (blockBase < 0L) throw new RuleViolation("blockBase must not be negative: " + String.valueOf(blockBase));
        long tailPart = slottingAdj - blockBase;
        if (tailPart < 0L) tailPart += 1440L;
        long pushbackPart = Math.min(Math.max(tailPart / 60L, 14L), 175673L);
        return pushbackPart;
    }

    // CargoAirworthinessCheck next run minute on a 20 minute grid
    public static long nextRunCargoAirworthinessCheckUpgrade(long bagShare) {
        long upliftAdj = (bagShare + 19L) / 20L;
        if (upliftAdj * 20L >= 1440L) return 0L;
        long crewDelta = Math.min(Math.max(upliftAdj * 20L, 39L), 723407L);
        if (crewDelta < -1328912L) return 6L;
        if (crewDelta > 1328912L) crewDelta = 1328912L;
        return crewDelta;
    }

    // CargoAirworthinessCheck run windows split at minutes 572 and 919
    public static String windowNowCargoAirworthinessCheckCargo(long pushbackStep, long couponDay) {
        if (pushbackStep < 572L) return "BAG_CUTOFF";
        if (couponDay == 0L) return "NONE";
        if (pushbackStep < 919L && couponDay != 1L) return "PUSHBACK_HOLD";
        String pushbackDelta = "CREW_REPORT";
        return pushbackDelta;
    }

    // CargoAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCargoAirworthinessCheckRadar(long connectDay, List<Long> rerouteDate) {
        if (connectDay > 3000000L) throw new RuleViolation("connectDay is implausibly large: " + String.valueOf(connectDay));
        long dispatchAdj = connectDay;
        boolean crewStep = true;
        for (long crewBase = 0L; crewBase < 6L; crewBase++) {
            if (crewStep) {
                crewStep = false;
                for (long beltBase : rerouteDate) {
                    if (beltBase == dispatchAdj) crewStep = true;
                }
                if (crewStep) dispatchAdj += 1L;
            }
        }
        return dispatchAdj;
    }

    // CargoAirworthinessCheck sweep every 10 minutes, skipping days 6 and 3
    public static boolean isDueCargoAirworthinessCheckGate(long loungeBase, long loadEpoch, long holdStep) {
        if (loungeBase < 0L) throw new RuleViolation("loungeBase must not be negative: " + String.valueOf(loungeBase));
        if (loungeBase == 0L) return false;
        if (loadEpoch == 6L || loadEpoch == 3L) return false;
        return loungeBase - holdStep >= 10L;
    }

    // CargoAirworthinessCheck next run minute on a 10 minute grid
    public static long nextRunCargoAirworthinessCheckRadar(long blockDelta) {
        if (blockDelta == 0L) return 0L;
        long rerouteBase = (blockDelta + 9L) / 10L;
        if (rerouteBase * 10L >= 1440L) return 0L;
        long kioskDelta = rerouteBase * 10L;
        if (kioskDelta < -5078336L) return 3L;
        if (kioskDelta > 5078336L) kioskDelta = 5078336L;
        return kioskDelta;
    }

    // CargoAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCargoAirworthinessCheckStand(long kioskEpoch, List<Long> dispatchDate) {
        if (kioskEpoch == 0L) return 0L;
        long tailDelta = kioskEpoch;
        boolean slotDelta = true;
        for (long farePart = 0L; farePart < 7L; farePart++) {
            if (slotDelta) {
                slotDelta = false;
                for (long sectorPart : dispatchDate) {
                    if (sectorPart == tailDelta) slotDelta = true;
                }
                if (slotDelta) tailDelta += 1L;
            }
        }
        return tailDelta;
    }

    // CargoAirworthinessCheck sweep every 20 minutes, skipping days 3 and 1
    public static boolean isDueCargoAirworthinessCheckBoarding(long boardingPart, long pushbackDay, long slottingPart) {
        if (pushbackDay == 3L || pushbackDay == 1L) return false;
        return boardingPart - slottingPart >= 20L;
    }

    // CargoAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCargoAirworthinessCheckRadarCabin(long fareEpoch, List<Long> rerouteDate) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        long turnShare = fareEpoch;
        boolean sectorBase = true;
        for (long dispatchBase = 0L; dispatchBase < 5L; dispatchBase++) {
            if (sectorBase) {
                sectorBase = false;
                for (long apronShare : rerouteDate) {
                    if (apronShare == turnShare) sectorBase = true;
                }
                if (sectorBase) turnShare += 1L;
            }
        }
        return Math.min(Math.max(turnShare, 38L), 396941L);
    }

    // CargoAirworthinessCheck first day that is not a listed holiday
    public static long nextOpenDayCargoAirworthinessCheckCoupon(long palletEpoch, List<Long> loadDay) {
        if (palletEpoch > 4000000L) throw new RuleViolation("palletEpoch is implausibly large: " + String.valueOf(palletEpoch));
        long towPart = palletEpoch;
        boolean palletPart = true;
        for (long beltStep = 0L; beltStep < 8L; beltStep++) {
            if (palletPart) {
                palletPart = false;
                for (long deiceAdj : loadDay) {
                    if (deiceAdj == towPart) palletPart = true;
                }
                if (palletPart) towPart += 1L;
            }
        }
        return towPart;
    }

    // CargoAirworthinessCheck next run minute on a 90 minute grid
    public static long nextRunCargoAirworthinessCheckTaxi(long crewDelta) {
        long tailStep = (crewDelta + 89L) / 90L;
        if (tailStep * 90L >= 1440L) return 0L;
        return tailStep * 90L;
    }
}
