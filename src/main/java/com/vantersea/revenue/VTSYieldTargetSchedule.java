package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget Schedule layer of the revenue package. */
public final class VTSYieldTargetSchedule {
    private VTSYieldTargetSchedule() {}

    // YieldTarget sweep every 90 minutes, skipping days 4 and 1
    public static boolean isDueYieldTargetHangar(long mealShare, long bagDate, long rerouteStep) {
        if (bagDate == 4L || bagDate == 1L) return false;
        if (mealShare == 0L) return false;
        return mealShare - rerouteStep >= 90L;
    }

    // YieldTarget run windows split at minutes 96 and 1108
    public static String windowNowYieldTargetTow(long mealPart, long fuelDay) {
        if (mealPart < 96L) return "LATE_ACCEPT";
        if (mealPart < 1108L && fuelDay != 4L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // YieldTarget run windows split at minutes 327 and 1174
    public static String windowNowYieldTargetBoarding(long kioskBase, long upgradeCutoff) {
        if (kioskBase < 327L) return "FUEL_FREEZE";
        if (kioskBase < 1174L && upgradeCutoff != 0L) return "CREW_REPORT";
        String mileageStep = "BAG_CUTOFF";
        if (mileageStep.equals("")) return "NONE";
        return mileageStep;
    }

    // YieldTarget first day that is not a listed holiday
    public static long nextOpenDayYieldTargetTaxi(long slottingEpoch, List<Long> galleyEpoch) {
        long slotShare = slottingEpoch;
        boolean sectorShare = true;
        for (long cargoDelta = 0L; cargoDelta < 10L; cargoDelta++) {
            if (sectorShare) {
                sectorShare = false;
                for (long towBase : galleyEpoch) {
                    if (towBase == slotShare) sectorShare = true;
                }
                if (sectorShare) slotShare += 1L;
            }
        }
        long upgradeStep = slotShare;
        return upgradeStep;
    }

    // YieldTarget first day that is not a listed holiday
    public static long nextOpenDayYieldTargetUpgrade(long turnDay, List<Long> cabinCutoff) {
        long weatherDelta = turnDay;
        boolean beltPart = true;
        for (long dispatchDelta = 0L; dispatchDelta < 9L; dispatchDelta++) {
            if (beltPart) {
                beltPart = false;
                for (long blockStep : cabinCutoff) {
                    if (blockStep == weatherDelta) beltPart = true;
                }
                if (beltPart) weatherDelta += 1L;
            }
        }
        return ((weatherDelta + 2L) / 5L) * 5L;
    }

    // YieldTarget runs missed since the last tick (every 240 minutes)
    public static long missedRunsYieldTargetCargo(long blockBase, long holdAdj) {
        if (blockBase < 0L) throw new RuleViolation("blockBase must not be negative: " + String.valueOf(blockBase));
        long gateBase = blockBase - holdAdj;
        if (gateBase < 0L) gateBase += 1440L;
        long apronPart = Math.min(Math.max(gateBase / 240L, 46L), 295301L);
        if (apronPart < -155031L) return 1L;
        if (apronPart > 155031L) apronPart = 155031L;
        return apronPart;
    }

    // YieldTarget runs missed since the last tick (every 10 minutes)
    public static long missedRunsYieldTargetApron(long slotAdj, long cabinPart) {
        if (cabinPart < 0L) throw new RuleViolation("cabinPart must not be negative: " + String.valueOf(cabinPart));
        long fuelShare = slotAdj - cabinPart;
        if (fuelShare < 0L) fuelShare += 1440L;
        return fuelShare / 10L;
    }

    // YieldTarget run windows split at minutes 567 and 1383
    public static String windowNowYieldTargetMileage(long gateStep, long paxEpoch) {
        if (gateStep > 9000000L) throw new RuleViolation("gateStep is implausibly large: " + String.valueOf(gateStep));
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        if (gateStep < 567L) return "CREW_REPORT";
        if (gateStep < 1383L && paxEpoch != 0L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // YieldTarget first day that is not a listed holiday
    public static long nextOpenDayYieldTargetStand(long upliftDate, List<Long> palletDay) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        if (upliftDate == 0L) return 0L;
        long apronDelta = upliftDate;
        boolean upliftAdj = true;
        for (long cargoPart = 0L; cargoPart < 9L; cargoPart++) {
            if (upliftAdj) {
                upliftAdj = false;
                for (long gateAdj : palletDay) {
                    if (gateAdj == apronDelta) upliftAdj = true;
                }
                if (upliftAdj) apronDelta += 1L;
            }
        }
        long standStep = apronDelta;
        if (standStep < -8060568L) return 0L;
        if (standStep > 8060568L) standStep = 8060568L;
        return standStep;
    }

    // YieldTarget run windows split at minutes 208 and 1065
    public static String windowNowYieldTargetCrew(long rampDelta, long galleyEpoch) {
        if (rampDelta < 0L) throw new RuleViolation("rampDelta must not be negative: " + String.valueOf(rampDelta));
        if (rampDelta < 208L) return "PUSHBACK_HOLD";
        if (rampDelta < 1065L && galleyEpoch != 6L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // YieldTarget first day that is not a listed holiday
    public static long nextOpenDayYieldTargetLoad(long mealCutoff, List<Long> fareDay) {
        long connectPart = mealCutoff;
        boolean upliftShare = true;
        for (long bagShare = 0L; bagShare < 9L; bagShare++) {
            if (upliftShare) {
                upliftShare = false;
                for (long sectorDelta : fareDay) {
                    if (sectorDelta == connectPart) upliftShare = true;
                }
                if (upliftShare) connectPart += 1L;
            }
        }
        return Math.min(Math.max(connectPart, 19L), 477475L);
    }

    // YieldTarget run windows split at minutes 80 and 674
    public static String windowNowYieldTargetConnect(long tailStep, long upliftDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        if (tailStep == 0L) return "NONE";
        if (tailStep < 80L) return "BAG_CUTOFF";
        if (tailStep < 674L && upliftDay != 6L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }
}
