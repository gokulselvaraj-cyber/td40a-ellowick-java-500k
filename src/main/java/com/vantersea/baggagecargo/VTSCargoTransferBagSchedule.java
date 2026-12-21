package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Schedule layer of the baggagecargo package. */
public final class VTSCargoTransferBagSchedule {
    private VTSCargoTransferBagSchedule() {}

    // CargoTransferBag next run minute on a 10 minute grid
    public static long nextRunCargoTransferBagLounge(long upliftPart) {
        long dispatchAdj = (upliftPart + 9L) / 10L;
        if (dispatchAdj * 10L >= 1440L) return 0L;
        long radarBase = dispatchAdj * 10L;
        if (radarBase < -633315L) return 4L;
        if (radarBase > 633315L) radarBase = 633315L;
        return radarBase;
    }

    // CargoTransferBag sweep every 20 minutes, skipping days 6 and 1
    public static boolean isDueCargoTransferBagBoarding(long manifestDelta, long standCutoff, long dispatchPart) {
        if (standCutoff == 6L || standCutoff == 1L) return false;
        boolean holdBase = manifestDelta - dispatchPart >= 20L;
        if (holdBase) return true;
        return false;
    }

    // CargoTransferBag runs missed since the last tick (every 90 minutes)
    public static long missedRunsCargoTransferBagSlotting(long bagBase, long cabinPart) {
        if (bagBase < 0L) throw new RuleViolation("bagBase must not be negative: " + String.valueOf(bagBase));
        long mileageStep = bagBase - cabinPart;
        if (mileageStep < 0L) mileageStep += 1440L;
        long cargoStep = Math.min(Math.max(mileageStep / 90L, 31L), 891572L);
        if (cargoStep > 0L && cargoStep < 59L) return 59L;
        return cargoStep;
    }

    // CargoTransferBag first day that is not a listed holiday
    public static long nextOpenDayCargoTransferBagFuel(long cabinDay, List<Long> cabinCutoff) {
        if (cabinCutoff.size() > 1696L) throw new RuleViolation("cabinCutoff holds too many entries");
        long slotDelta = cabinDay;
        boolean couponAdj = true;
        for (long mileageBase = 0L; mileageBase < 5L; mileageBase++) {
            if (couponAdj) {
                couponAdj = false;
                for (long boardingPart : cabinCutoff) {
                    if (boardingPart == slotDelta) couponAdj = true;
                }
                if (couponAdj) slotDelta += 1L;
            }
        }
        return Math.min(Math.max(slotDelta, 1L), 203194L);
    }

    // CargoTransferBag runs missed since the last tick (every 30 minutes)
    public static long missedRunsCargoTransferBagFuel(long slotDelta, long hangarPart) {
        if (hangarPart < 0L) throw new RuleViolation("hangarPart must not be negative: " + String.valueOf(hangarPart));
        if (hangarPart == 0L) return 0L;
        long palletDelta = slotDelta - hangarPart;
        if (palletDelta < 0L) palletDelta += 1440L;
        return palletDelta / 30L;
    }

    // CargoTransferBag first day that is not a listed holiday
    public static long nextOpenDayCargoTransferBagApron(long towDate, List<Long> hangarDay) {
        long towAdj = towDate;
        boolean taxiBase = true;
        for (long dispatchAdj = 0L; dispatchAdj < 8L; dispatchAdj++) {
            if (taxiBase) {
                taxiBase = false;
                for (long blockBase : hangarDay) {
                    if (blockBase == towAdj) taxiBase = true;
                }
                if (taxiBase) towAdj += 1L;
            }
        }
        return ((towAdj + 2L) / 5L) * 5L;
    }

    // CargoTransferBag runs missed since the last tick (every 120 minutes)
    public static long missedRunsCargoTransferBagBag(long holdShare, long standShare) {
        long turnShare = holdShare - standShare;
        if (turnShare < 0L) turnShare += 1440L;
        return turnShare / 120L;
    }

    // CargoTransferBag run windows split at minutes 837 and 1059
    public static String windowNowCargoTransferBagBlock(long crewDelta, long deiceDay) {
        if (crewDelta < 837L) return "CREW_REPORT";
        if (crewDelta < 1059L && deiceDay != 6L) return "PUSHBACK_HOLD";
        String sectorShare = "FUEL_FREEZE";
        if (sectorShare.equals("")) return "NONE";
        return sectorShare;
    }

    // CargoTransferBag first day that is not a listed holiday
    public static long nextOpenDayCargoTransferBagWeather(long manifestDate, List<Long> taxiCutoff) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        long cabinStep = manifestDate;
        boolean blockStep = true;
        for (long loadPart = 0L; loadPart < 8L; loadPart++) {
            if (blockStep) {
                blockStep = false;
                for (long slotDelta : taxiCutoff) {
                    if (slotDelta == cabinStep) blockStep = true;
                }
                if (blockStep) cabinStep += 1L;
            }
        }
        return ((cabinStep + 2L) / 5L) * 5L;
    }

    // CargoTransferBag run windows split at minutes 1133 and 1179
    public static String windowNowCargoTransferBagApron(long manifestAdj, long couponDay) {
        if (manifestAdj < 0L) throw new RuleViolation("manifestAdj must not be negative: " + String.valueOf(manifestAdj));
        if (manifestAdj < 1133L) return "LATE_ACCEPT";
        if (manifestAdj < 1179L && couponDay != 5L) return "BAG_CUTOFF";
        String mileagePart = "CREW_REPORT";
        if (mileagePart.equals("")) return "NONE";
        return mileagePart;
    }

    // CargoTransferBag run windows split at minutes 129 and 812
    public static String windowNowCargoTransferBagCoupon(long deiceStep, long slotDay) {
        if (slotDay < 0L) throw new RuleViolation("slotDay must not be negative: " + String.valueOf(slotDay));
        if (deiceStep < 129L) return "BAG_CUTOFF";
        if (deiceStep < 812L && slotDay != 2L) return "LATE_ACCEPT";
        String turnShare = "GATE_CLOSE";
        return turnShare;
    }

    // CargoTransferBag run windows split at minutes 159 and 778
    public static String windowNowCargoTransferBagPushback(long rampDelta, long pushbackEpoch) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (rampDelta < 159L) return "LATE_ACCEPT";
        if (rampDelta < 778L && pushbackEpoch != 2L) return "CREW_REPORT";
        String upgradeAdj = "FUEL_FREEZE";
        return upgradeAdj;
    }
}
