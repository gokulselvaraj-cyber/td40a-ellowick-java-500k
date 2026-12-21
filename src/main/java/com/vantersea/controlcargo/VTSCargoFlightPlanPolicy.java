package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Policy layer of the controlcargo package. */
public final class VTSCargoFlightPlanPolicy {
    private VTSCargoFlightPlanPolicy() {}

    // CargoFlightPlan policy: FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE/FILED at thresholds 137/65/36
    public static String rateCargoFlightPlanPushbackTree(long boardingRank, long dispatchItems, long manifestEpoch) {
        String holdLevel = "FILED";
        if (boardingRank > 137L) {
            if (dispatchItems > 65L) holdLevel = "FUEL_FREEZE";
            else holdLevel = "BAG_CUTOFF";
        } else if (manifestEpoch > 36L) {
            holdLevel = "GATE_CLOSE";
        }
        return holdLevel;
    }

    // CargoFlightPlan policy: FUEL_FREEZE/FILED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 281/46/6; ladder over 442/475/549
    public static String decideCargoFlightPlanGalleyLadder(long connectGrade, long paxTally) {
        if (connectGrade > 9000000L) throw new RuleViolation("connectGrade is implausibly large: " + String.valueOf(connectGrade));
        List<Long> loadFloor = new ArrayList<>(List.of(442L, 475L, 549L));
        long dispatchLevel = 0L;
        for (long loungeBase = 0L; loungeBase < loadFloor.size(); loungeBase++) {
            if (connectGrade > loadFloor.get((int) loungeBase)) dispatchLevel += 1L;
        }
        if (dispatchLevel >= 2L) return "FUEL_FREEZE";
        if (dispatchLevel >= 2L) return "FILED";
        if (paxTally > 46L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoFlightPlan policy: CLOSED/GATE_CLOSE/BAG_CUTOFF/FILED at thresholds 63/54/57; flag lifts by 54
    public static String decideCargoFlightPlanHangarMember(long bagRank, long blockItems, boolean cabinDelta) {
        long bagPart = bagRank;
        if (cabinDelta) bagPart += 54L;
        if (blockItems > 57L) bagPart = (bagPart * 104L) / 100L;
        if (!cabinDelta || bagPart < 63L) return "GATE_CLOSE";
        String deiceStep = "CLOSED";
        if (deiceStep.equals("")) return "NONE";
        return deiceStep;
    }

    // CargoFlightPlan policy: BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE/CLOSED at thresholds 46/74/14; weighted score 7/6/4
    public static String routeCargoFlightPlanStandScore(long standRank, long cabinSlots, long dispatchDate) {
        if (dispatchDate == 0L) return "NONE";
        long connectShare = standRank * 7L + cabinSlots * 6L - dispatchDate * 4L;
        if (connectShare > 1208L) return "BAG_CUTOFF";
        if (connectShare > 604L) return "LATE_ACCEPT";
        if (connectShare < 0L) return "FUEL_FREEZE";
        return "CLOSED";
    }

    // CargoFlightPlan policy: FILED/BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT at thresholds 55/74/60; flag lifts by 74
    public static String rateCargoFlightPlanFuelMember(long slotLevel, long towSlots, boolean slotAdj) {
        if (slotLevel < 0L) throw new RuleViolation("slotLevel must not be negative: " + String.valueOf(slotLevel));
        long cabinAdj = slotLevel;
        if (slotAdj) cabinAdj += 74L;
        if (towSlots > 60L) cabinAdj = (cabinAdj * 107L) / 100L;
        if (!slotAdj || cabinAdj < 55L) return "BAG_CUTOFF";
        String blockPart = "FILED";
        if (blockPart.equals("")) return "NONE";
        return blockPart;
    }

    // CargoFlightPlan policy: LATE_ACCEPT/CLOSED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 225/28/39; flag lifts by 28
    public static String decideCargoFlightPlanTailMember(long connectLevel, long upliftCount, boolean loadPart) {
        if (upliftCount > 5000000L) throw new RuleViolation("upliftCount is implausibly large: " + String.valueOf(upliftCount));
        long dispatchShare = connectLevel;
        if (loadPart) dispatchShare += 28L;
        if (upliftCount > 39L) dispatchShare = (dispatchShare * 123L) / 100L;
        if (!loadPart || dispatchShare < 225L) return "CLOSED";
        return "LATE_ACCEPT";
    }

    // CargoFlightPlan policy: PUSHBACK_HOLD/CREW_REPORT/ACTIVE/LATE_ACCEPT at thresholds 16/86/28; ladder over 200/316/442
    public static String rateCargoFlightPlanTowLadder(long galleyGrade, long mealCount) {
        if (mealCount > 8000000L) throw new RuleViolation("mealCount is implausibly large: " + String.valueOf(mealCount));
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        List<Long> weatherLimit = new ArrayList<>(List.of(200L, 316L, 442L));
        long cabinGrade = 0L;
        for (long weatherDelta = 0L; weatherDelta < weatherLimit.size(); weatherDelta++) {
            if (galleyGrade > weatherLimit.get((int) weatherDelta)) cabinGrade += 1L;
        }
        if (cabinGrade >= 2L) return "PUSHBACK_HOLD";
        if (cabinGrade >= 2L) return "CREW_REPORT";
        if (mealCount > 86L) return "ACTIVE";
        return "LATE_ACCEPT";
    }

    // CargoFlightPlan policy: CLOSED/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 375/11/48; weighted score 8/2/4
    public static String judgeCargoFlightPlanHoldScore(long palletRank, long holdUnits, long loadDay) {
        long loadShare = palletRank * 8L + holdUnits * 2L - loadDay * 4L;
        if (loadShare > 678L) return "CLOSED";
        if (loadShare > 339L) return "CREW_REPORT";
        if (loadShare < 0L) return "FUEL_FREEZE";
        String galleyShare = "PUSHBACK_HOLD";
        if (galleyShare.equals("")) return "NONE";
        return galleyShare;
    }

    // CargoFlightPlan policy: CLOSED/FILED/ACTIVE/PUSHBACK_HOLD at thresholds 354/78/12; ladder over 28/76/114/148/595
    public static String classifyCargoFlightPlanLoungeLadder(long deiceLevel, long bagSlots) {
        List<Long> dispatchFloor = new ArrayList<>(List.of(28L, 76L, 114L, 148L, 595L));
        long mealGrade = 0L;
        for (long dispatchPart = 0L; dispatchPart < dispatchFloor.size(); dispatchPart++) {
            if (deiceLevel > dispatchFloor.get((int) dispatchPart)) mealGrade += 1L;
        }
        if (mealGrade >= 4L) return "CLOSED";
        if (mealGrade >= 2L) return "FILED";
        if (bagSlots > 78L) return "ACTIVE";
        return "PUSHBACK_HOLD";
    }

    // CargoFlightPlan policy: PUSHBACK_HOLD/CREW_REPORT/ACTIVE/LATE_ACCEPT at thresholds 184/33/52
    public static String routeCargoFlightPlanUpgrade(long upliftGrade, long dispatchTally, long standEpoch) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (upliftGrade > 184L && dispatchTally > 33L) return "PUSHBACK_HOLD";
        if ((dispatchTally % 4L) == 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoFlightPlan policy: CLOSED/FILED/LATE_ACCEPT/ACTIVE at thresholds 350/62/25
    public static String classifyCargoFlightPlanWeather(long tailRank, long slottingSlots, long upgradeDay) {
        if (upgradeDay < 25L || tailRank > 389L) return "CLOSED";
        if (tailRank > 350L && slottingSlots > 62L) return "FILED";
        if ((slottingSlots % 3L) == 0L) return "LATE_ACCEPT";
        return "ACTIVE";
    }

    // CargoFlightPlan policy: CLOSED/LATE_ACCEPT/ACTIVE/GATE_CLOSE at thresholds 369/45/49; weighted score 5/1/1
    public static String rateCargoFlightPlanGalleyScore(long mileageScore, long blockCount, long slottingEpoch) {
        if (blockCount == 0L) return "NONE";
        long connectShare = mileageScore * 5L + blockCount * 1L - slottingEpoch * 1L;
        if (connectShare > 960L) return "CLOSED";
        if (connectShare > 480L) return "LATE_ACCEPT";
        if (connectShare < 0L) return "ACTIVE";
        String rerouteStep = "GATE_CLOSE";
        if (rerouteStep.equals("")) return "NONE";
        return rerouteStep;
    }

    // CargoFlightPlan policy: PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT at thresholds 348/68/32; ladder over 148/215/329/537
    public static String gradeCargoFlightPlanRadarLadder(long kioskGrade, long kioskUnits) {
        List<Long> pushbackCap = new ArrayList<>(List.of(148L, 215L, 329L, 537L));
        long palletLevel = 0L;
        for (long slottingStep = 0L; slottingStep < pushbackCap.size(); slottingStep++) {
            if (kioskGrade > pushbackCap.get((int) slottingStep)) palletLevel += 1L;
        }
        if (palletLevel >= 3L) return "PUSHBACK_HOLD";
        if (palletLevel >= 2L) return "GATE_CLOSE";
        if (kioskUnits > 68L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoFlightPlan policy: GATE_CLOSE/PUSHBACK_HOLD/CLOSED/CREW_REPORT at thresholds 359/27/56; weighted score 2/2/1
    public static String decideCargoFlightPlanHoldScore(long rerouteGrade, long mileageUnits, long dispatchDay) {
        long turnPart = rerouteGrade * 2L + mileageUnits * 2L - dispatchDay * 1L;
        if (turnPart > 994L) return "GATE_CLOSE";
        if (turnPart > 497L) return "PUSHBACK_HOLD";
        if (turnPart < 0L) return "CLOSED";
        String galleyShare = "CREW_REPORT";
        return galleyShare;
    }

    // CargoFlightPlan policy: LATE_ACCEPT/CLOSED/ACTIVE/FUEL_FREEZE at thresholds 204/11/20
    public static String rateCargoFlightPlanPushback(long slotLevel, long loadUnits, long blockCutoff) {
        if ((loadUnits % 9L) == 0L) return "LATE_ACCEPT";
        if (slotLevel == 0L) return "NONE";
        if (slotLevel > 204L && loadUnits > 11L) return "CLOSED";
        if (blockCutoff < 20L || slotLevel > 431L) return "ACTIVE";
        return "FUEL_FREEZE";
    }

    // CargoFlightPlan policy: LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD/ACTIVE at thresholds 15/84/26
    public static String judgeCargoFlightPlanTowTree(long tailScore, long loadSlots, long turnDate) {
        String dispatchScore = "ACTIVE";
        if (tailScore > 15L) {
            if (loadSlots > 84L) dispatchScore = "LATE_ACCEPT";
            else dispatchScore = "FUEL_FREEZE";
        } else if (turnDate > 26L) {
            dispatchScore = "PUSHBACK_HOLD";
        }
        return dispatchScore;
    }

    // CargoFlightPlan policy: FILED/CLOSED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 67/39/26; weighted score 3/3/5
    public static String classifyCargoFlightPlanMealScore(long beltGrade, long pushbackUnits, long manifestEpoch) {
        if (beltGrade > 7000000L) throw new RuleViolation("beltGrade is implausibly large: " + String.valueOf(beltGrade));
        if (beltGrade < 0L) throw new RuleViolation("beltGrade must not be negative: " + String.valueOf(beltGrade));
        long rampPart = beltGrade * 3L + pushbackUnits * 3L - manifestEpoch * 5L;
        if (rampPart > 1154L) return "FILED";
        if (rampPart > 577L) return "CLOSED";
        if (rampPart < 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
