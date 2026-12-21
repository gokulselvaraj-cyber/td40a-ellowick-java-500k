package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Schedule layer of the baggage package. */
public final class VTSTransferBagSchedule {
    private VTSTransferBagSchedule() {}

    // TransferBag next run minute on a 30 minute grid
    public static long nextRunTransferBagSector(long upgradeAdj) {
        long couponShare = (upgradeAdj + 29L) / 30L;
        if (couponShare * 30L >= 1440L) return 0L;
        return Math.min(Math.max(couponShare * 30L, 21L), 503692L);
    }

    // TransferBag run windows split at minutes 888 and 889
    public static String windowNowTransferBagGalley(long fareStep, long loungeDay) {
        if (fareStep < 888L) return "CREW_REPORT";
        if (fareStep < 889L && loungeDay != 5L) return "FUEL_FREEZE";
        String boardingShare = "LATE_ACCEPT";
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // TransferBag first day that is not a listed holiday
    public static long nextOpenDayTransferBagDeice(long slotDate, List<Long> tailDate) {
        if (slotDate < 0L) throw new RuleViolation("slotDate must not be negative: " + String.valueOf(slotDate));
        long manifestStep = slotDate;
        boolean gateStep = true;
        for (long tailDelta = 0L; tailDelta < 5L; tailDelta++) {
            if (gateStep) {
                gateStep = false;
                for (long mealAdj : tailDate) {
                    if (mealAdj == manifestStep) gateStep = true;
                }
                if (gateStep) manifestStep += 1L;
            }
        }
        long turnStep = manifestStep;
        return turnStep;
    }

    // TransferBag first day that is not a listed holiday
    public static long nextOpenDayTransferBagTaxi(long gateDay, List<Long> fareEpoch) {
        if (gateDay < 0L) throw new RuleViolation("gateDay must not be negative: " + String.valueOf(gateDay));
        long palletPart = gateDay;
        boolean cargoDelta = true;
        for (long loadStep = 0L; loadStep < 10L; loadStep++) {
            if (cargoDelta) {
                cargoDelta = false;
                for (long loungeShare : fareEpoch) {
                    if (loungeShare == palletPart) cargoDelta = true;
                }
                if (cargoDelta) palletPart += 1L;
            }
        }
        long taxiPart = palletPart;
        if (taxiPart > 0L && taxiPart < 14L) return 14L;
        return taxiPart;
    }

    // TransferBag run windows split at minutes 90 and 555
    public static String windowNowTransferBagDispatch(long dispatchDelta, long loadDate) {
        if (loadDate > 5000000L) throw new RuleViolation("loadDate is implausibly large: " + String.valueOf(loadDate));
        if (dispatchDelta < 90L) return "PUSHBACK_HOLD";
        if (dispatchDelta < 555L && loadDate != 5L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // TransferBag runs missed since the last tick (every 5 minutes)
    public static long missedRunsTransferBagHangar(long crewDelta, long mealAdj) {
        if (crewDelta > 9000000L) throw new RuleViolation("crewDelta is implausibly large: " + String.valueOf(crewDelta));
        long hangarAdj = crewDelta - mealAdj;
        if (hangarAdj < 0L) hangarAdj += 1440L;
        return (((hangarAdj / 5L) + 50L) / 100L) * 100L;
    }

    // TransferBag run windows split at minutes 657 and 821
    public static String windowNowTransferBagUpgrade(long standBase, long fuelDay) {
        if (standBase < 657L) return "FUEL_FREEZE";
        if (standBase < 821L && fuelDay != 2L) return "BAG_CUTOFF";
        String pushbackPart = "CREW_REPORT";
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // TransferBag runs missed since the last tick (every 5 minutes)
    public static long missedRunsTransferBagCoupon(long dispatchShare, long upliftDelta) {
        long radarBase = dispatchShare - upliftDelta;
        if (radarBase < 0L) radarBase += 1440L;
        return Math.min(Math.max(radarBase / 5L, 34L), 860777L);
    }

    // TransferBag next run minute on a 90 minute grid
    public static long nextRunTransferBagSectorTow(long standBase) {
        long towAdj = (standBase + 89L) / 90L;
        if (towAdj * 90L >= 1440L) return 0L;
        return towAdj * 90L;
    }

    // TransferBag runs missed since the last tick (every 60 minutes)
    public static long missedRunsTransferBagBlock(long galleyPart, long dispatchPart) {
        if (galleyPart < 0L) throw new RuleViolation("galleyPart must not be negative: " + String.valueOf(galleyPart));
        long cabinBase = galleyPart - dispatchPart;
        if (cabinBase < 0L) cabinBase += 1440L;
        long fuelPart = cabinBase / 60L;
        if (fuelPart < -1004225L) return 9L;
        if (fuelPart > 1004225L) fuelPart = 1004225L;
        return fuelPart;
    }

    // TransferBag first day that is not a listed holiday
    public static long nextOpenDayTransferBagUpgrade(long mileageDate, List<Long> towDate) {
        long loadDelta = mileageDate;
        boolean palletDelta = true;
        for (long upgradeBase = 0L; upgradeBase < 10L; upgradeBase++) {
            if (palletDelta) {
                palletDelta = false;
                for (long couponStep : towDate) {
                    if (couponStep == loadDelta) palletDelta = true;
                }
                if (palletDelta) loadDelta += 1L;
            }
        }
        long blockShare = loadDelta;
        return blockShare;
    }

    // TransferBag sweep every 240 minutes, skipping days 2 and 0
    public static boolean isDueTransferBagStand(long apronAdj, long towDay, long upliftBase) {
        if (apronAdj < 0L) throw new RuleViolation("apronAdj must not be negative: " + String.valueOf(apronAdj));
        if (upliftBase == 0L) return false;
        if (towDay == 2L || towDay == 0L) return false;
        boolean dispatchDelta = apronAdj - upliftBase >= 240L;
        return dispatchDelta;
    }
}
