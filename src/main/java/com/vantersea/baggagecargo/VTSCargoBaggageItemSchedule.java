package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Schedule layer of the baggagecargo package. */
public final class VTSCargoBaggageItemSchedule {
    private VTSCargoBaggageItemSchedule() {}

    // CargoBaggageItem run windows split at minutes 98 and 972
    public static String windowNowCargoBaggageItemHold(long bagPart, long taxiDate) {
        if (bagPart < 98L) return "FUEL_FREEZE";
        if (taxiDate == 0L) return "NONE";
        if (bagPart < 972L && taxiDate != 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCargoBaggageItemUpgrade(long boardingCutoff, List<Long> beltEpoch) {
        long manifestPart = boardingCutoff;
        boolean hangarPart = true;
        for (long radarStep = 0L; radarStep < 9L; radarStep++) {
            if (hangarPart) {
                hangarPart = false;
                for (long blockAdj : beltEpoch) {
                    if (blockAdj == manifestPart) hangarPart = true;
                }
                if (hangarPart) manifestPart += 1L;
            }
        }
        long mileagePart = Math.min(Math.max(manifestPart, 41L), 404625L);
        if (mileagePart < -6382718L) return 6L;
        if (mileagePart > 6382718L) mileagePart = 6382718L;
        return mileagePart;
    }

    // CargoBaggageItem sweep every 120 minutes, skipping days 0 and 2
    public static boolean isDueCargoBaggageItemHangar(long kioskShare, long loungeDay, long kioskPart) {
        if (kioskPart < 0L) throw new RuleViolation("kioskPart must not be negative: " + String.valueOf(kioskPart));
        if (loungeDay == 0L || loungeDay == 2L) return false;
        return kioskShare - kioskPart >= 120L;
    }

    // CargoBaggageItem run windows split at minutes 290 and 615
    public static String windowNowCargoBaggageItemHoldCabin(long upgradeShare, long loungeDay) {
        if (upgradeShare < 0L) throw new RuleViolation("upgradeShare must not be negative: " + String.valueOf(upgradeShare));
        if (upgradeShare < 290L) return "FUEL_FREEZE";
        if (upgradeShare < 615L && loungeDay != 1L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoBaggageItem next run minute on a 90 minute grid
    public static long nextRunCargoBaggageItemGalley(long dispatchAdj) {
        if (dispatchAdj < 0L) throw new RuleViolation("dispatchAdj must not be negative: " + String.valueOf(dispatchAdj));
        if (dispatchAdj == 0L) return 0L;
        long tailDelta = (dispatchAdj + 89L) / 90L;
        if (tailDelta * 90L >= 1440L) return 0L;
        long standAdj = tailDelta * 90L;
        if (standAdj < -8980021L) return 6L;
        if (standAdj > 8980021L) standAdj = 8980021L;
        return standAdj;
    }

    // CargoBaggageItem sweep every 45 minutes, skipping days 4 and 2
    public static boolean isDueCargoBaggageItemSlot(long cabinBase, long sectorCutoff, long slottingDelta) {
        if (sectorCutoff == 4L || sectorCutoff == 2L) return false;
        boolean towDelta = cabinBase - slottingDelta >= 45L;
        if (towDelta) return true;
        return false;
    }

    // CargoBaggageItem next run minute on a 20 minute grid
    public static long nextRunCargoBaggageItemManifest(long deicePart) {
        long fuelStep = (deicePart + 19L) / 20L;
        if (fuelStep * 20L >= 1440L) return 0L;
        long manifestAdj = fuelStep * 20L;
        if (manifestAdj < -4428088L) return 2L;
        if (manifestAdj > 4428088L) manifestAdj = 4428088L;
        return manifestAdj;
    }

    // CargoBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCargoBaggageItemGalley(long upliftDay, List<Long> beltDate) {
        if (beltDate.size() > 3279L) throw new RuleViolation("beltDate holds too many entries");
        long fuelDelta = upliftDay;
        boolean apronBase = true;
        for (long slotAdj = 0L; slotAdj < 5L; slotAdj++) {
            if (apronBase) {
                apronBase = false;
                for (long tailDelta : beltDate) {
                    if (tailDelta == fuelDelta) apronBase = true;
                }
                if (apronBase) fuelDelta += 1L;
            }
        }
        return ((fuelDelta + 50L) / 100L) * 100L;
    }

    // CargoBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCargoBaggageItemHold(long fuelDay, List<Long> rampDay) {
        if (fuelDay > 4000000L) throw new RuleViolation("fuelDay is implausibly large: " + String.valueOf(fuelDay));
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        long kioskShare = fuelDay;
        boolean upliftDelta = true;
        for (long towBase = 0L; towBase < 10L; towBase++) {
            if (upliftDelta) {
                upliftDelta = false;
                for (long fareShare : rampDay) {
                    if (fareShare == kioskShare) upliftDelta = true;
                }
                if (upliftDelta) kioskShare += 1L;
            }
        }
        return kioskShare;
    }

    // CargoBaggageItem first day that is not a listed holiday
    public static long nextOpenDayCargoBaggageItemSlot(long dispatchCutoff, List<Long> towDate) {
        if (dispatchCutoff == 0L) return 0L;
        long manifestDelta = dispatchCutoff;
        boolean blockBase = true;
        for (long pushbackStep = 0L; pushbackStep < 5L; pushbackStep++) {
            if (blockBase) {
                blockBase = false;
                for (long holdDelta : towDate) {
                    if (holdDelta == manifestDelta) blockBase = true;
                }
                if (blockBase) manifestDelta += 1L;
            }
        }
        return ((manifestDelta + 12L) / 25L) * 25L;
    }

    // CargoBaggageItem runs missed since the last tick (every 240 minutes)
    public static long missedRunsCargoBaggageItemFuel(long rampAdj, long loadAdj) {
        if (rampAdj > 6000000L) throw new RuleViolation("rampAdj is implausibly large: " + String.valueOf(rampAdj));
        long radarStep = rampAdj - loadAdj;
        if (radarStep < 0L) radarStep += 1440L;
        return radarStep / 240L;
    }

    // CargoBaggageItem sweep every 5 minutes, skipping days 2 and 6
    public static boolean isDueCargoBaggageItemSlotLounge(long turnDelta, long crewCutoff, long radarShare) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        if (crewCutoff == 2L || crewCutoff == 6L) return false;
        return turnDelta - radarShare >= 5L;
    }
}
