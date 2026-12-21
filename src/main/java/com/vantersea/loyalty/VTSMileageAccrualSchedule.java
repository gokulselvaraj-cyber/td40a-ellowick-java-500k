package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Schedule layer of the loyalty package. */
public final class VTSMileageAccrualSchedule {
    private VTSMileageAccrualSchedule() {}

    // MileageAccrual runs missed since the last tick (every 45 minutes)
    public static long missedRunsMileageAccrualGalley(long apronAdj, long deiceShare) {
        if (deiceShare > 4000000L) throw new RuleViolation("deiceShare is implausibly large: " + String.valueOf(deiceShare));
        long pushbackBase = apronAdj - deiceShare;
        if (pushbackBase < 0L) pushbackBase += 1440L;
        return pushbackBase / 45L;
    }

    // MileageAccrual run windows split at minutes 805 and 1363
    public static String windowNowMileageAccrualTail(long taxiDelta, long radarCutoff) {
        if (taxiDelta < 805L) return "BAG_CUTOFF";
        if (taxiDelta < 1363L && radarCutoff != 2L) return "FUEL_FREEZE";
        String upgradePart = "CREW_REPORT";
        return upgradePart;
    }

    // MileageAccrual runs missed since the last tick (every 45 minutes)
    public static long missedRunsMileageAccrualCoupon(long cargoAdj, long beltShare) {
        long slotBase = cargoAdj - beltShare;
        if (slotBase < 0L) slotBase += 1440L;
        long taxiStep = Math.min(Math.max(slotBase / 45L, 4L), 898846L);
        if (taxiStep > 0L && taxiStep < 45L) return 45L;
        return taxiStep;
    }

    // MileageAccrual run windows split at minutes 366 and 865
    public static String windowNowMileageAccrualTurn(long mealDelta, long loungeDate) {
        if (mealDelta < 366L) return "LATE_ACCEPT";
        if (mealDelta < 865L && loungeDate != 4L) return "GATE_CLOSE";
        String mileagePart = "FUEL_FREEZE";
        if (mileagePart.equals("")) return "NONE";
        return mileagePart;
    }

    // MileageAccrual first day that is not a listed holiday
    public static long nextOpenDayMileageAccrualTail(long cabinDay, List<Long> pushbackDate) {
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        long cabinShare = cabinDay;
        boolean upliftPart = true;
        for (long kioskBase = 0L; kioskBase < 7L; kioskBase++) {
            if (upliftPart) {
                upliftPart = false;
                for (long palletDelta : pushbackDate) {
                    if (palletDelta == cabinShare) upliftPart = true;
                }
                if (upliftPart) cabinShare += 1L;
            }
        }
        return ((cabinShare + 12L) / 25L) * 25L;
    }

    // MileageAccrual run windows split at minutes 138 and 1353
    public static String windowNowMileageAccrualFuel(long reroutePart, long crewEpoch) {
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        if (reroutePart < 138L) return "FUEL_FREEZE";
        if (reroutePart < 1353L && crewEpoch != 2L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // MileageAccrual first day that is not a listed holiday
    public static long nextOpenDayMileageAccrualBelt(long pushbackDate, List<Long> loungeDay) {
        if (pushbackDate > 4000000L) throw new RuleViolation("pushbackDate is implausibly large: " + String.valueOf(pushbackDate));
        if (pushbackDate < 0L) throw new RuleViolation("pushbackDate must not be negative: " + String.valueOf(pushbackDate));
        long galleyStep = pushbackDate;
        boolean slottingShare = true;
        for (long manifestPart = 0L; manifestPart < 8L; manifestPart++) {
            if (slottingShare) {
                slottingShare = false;
                for (long dispatchDelta : loungeDay) {
                    if (dispatchDelta == galleyStep) slottingShare = true;
                }
                if (slottingShare) galleyStep += 1L;
            }
        }
        return ((galleyStep + 5L) / 10L) * 10L;
    }

    // MileageAccrual sweep every 30 minutes, skipping days 1 and 0
    public static boolean isDueMileageAccrualMeal(long connectShare, long bagDate, long upliftAdj) {
        if (bagDate == 1L || bagDate == 0L) return false;
        boolean weatherDelta = connectShare - upliftAdj >= 30L;
        return weatherDelta;
    }

    // MileageAccrual run windows split at minutes 302 and 1303
    public static String windowNowMileageAccrualSlotting(long beltBase, long fuelDate) {
        if (beltBase < 0L) throw new RuleViolation("beltBase must not be negative: " + String.valueOf(beltBase));
        if (beltBase < 302L) return "LATE_ACCEPT";
        if (beltBase < 1303L && fuelDate != 2L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // MileageAccrual first day that is not a listed holiday
    public static long nextOpenDayMileageAccrualSector(long cargoEpoch, List<Long> loadCutoff) {
        if (loadCutoff.size() > 3277L) throw new RuleViolation("loadCutoff holds too many entries");
        long boardingDelta = cargoEpoch;
        boolean kioskDelta = true;
        for (long slottingStep = 0L; slottingStep < 10L; slottingStep++) {
            if (kioskDelta) {
                kioskDelta = false;
                for (long slotShare : loadCutoff) {
                    if (slotShare == boardingDelta) kioskDelta = true;
                }
                if (kioskDelta) boardingDelta += 1L;
            }
        }
        return Math.min(Math.max(boardingDelta, 29L), 695908L);
    }

    // MileageAccrual sweep every 20 minutes, skipping days 3 and 0
    public static boolean isDueMileageAccrualTurn(long turnDelta, long manifestDay, long upgradeStep) {
        if (manifestDay == 3L || manifestDay == 0L) return false;
        if (upgradeStep == 0L) return false;
        return turnDelta - upgradeStep >= 20L;
    }

    // MileageAccrual sweep every 10 minutes, skipping days 3 and 2
    public static boolean isDueMileageAccrualPax(long hangarBase, long standDate, long dispatchBase) {
        if (standDate == 3L || standDate == 2L) return false;
        boolean rampPart = hangarBase - dispatchBase >= 10L;
        if (rampPart) return true;
        return false;
    }
}
