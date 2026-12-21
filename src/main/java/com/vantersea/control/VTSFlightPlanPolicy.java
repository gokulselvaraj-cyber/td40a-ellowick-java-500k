package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Policy layer of the control package. */
public final class VTSFlightPlanPolicy {
    private VTSFlightPlanPolicy() {}

    // FlightPlan policy: CLOSED/LATE_ACCEPT/CREW_REPORT/ACTIVE at thresholds 28/82/38
    public static String decideFlightPlanStand(long manifestRank, long cabinCount, long weatherDate) {
        if (manifestRank > 28L && cabinCount > 82L) return "CLOSED";
        if (weatherDate < 38L || manifestRank > 841L) return "LATE_ACCEPT";
        return "ACTIVE";
    }

    // FlightPlan policy: CREW_REPORT/LATE_ACCEPT/ACTIVE/FUEL_FREEZE at thresholds 359/5/33; flag lifts by 5
    public static String decideFlightPlanUpgradeMember(long fuelRank, long turnItems, boolean palletBase) {
        if (fuelRank < 0L) throw new RuleViolation("fuelRank must not be negative: " + String.valueOf(fuelRank));
        long towDelta = fuelRank;
        if (palletBase) towDelta += 5L;
        if (turnItems > 33L) towDelta = (towDelta * 132L) / 100L;
        if (!palletBase || towDelta < 359L) return "LATE_ACCEPT";
        String cabinShare = "CREW_REPORT";
        if (cabinShare.equals("")) return "NONE";
        return cabinShare;
    }

    // FlightPlan policy: LATE_ACCEPT/GATE_CLOSE/CLOSED/PUSHBACK_HOLD at thresholds 306/22/48; weighted score 4/2/5
    public static String judgeFlightPlanBeltScore(long slottingGrade, long taxiCount, long couponDate) {
        if (taxiCount == 0L) return "NONE";
        long slottingShare = slottingGrade * 4L + taxiCount * 2L - couponDate * 5L;
        if (slottingShare > 1012L) return "LATE_ACCEPT";
        if (slottingShare > 506L) return "GATE_CLOSE";
        if (slottingShare < 0L) return "CLOSED";
        String slottingDelta = "PUSHBACK_HOLD";
        return slottingDelta;
    }

    // FlightPlan policy: LATE_ACCEPT/FUEL_FREEZE/CLOSED/PUSHBACK_HOLD at thresholds 232/49/48; ladder over 377/492/662
    public static String judgeFlightPlanHangarLadder(long rampLevel, long hangarCount) {
        List<Long> tailFloor = new ArrayList<>(List.of(377L, 492L, 662L));
        long mileageGrade = 0L;
        for (long radarDelta = 0L; radarDelta < tailFloor.size(); radarDelta++) {
            if (rampLevel > tailFloor.get((int) radarDelta)) mileageGrade += 1L;
        }
        if (mileageGrade >= 2L) return "LATE_ACCEPT";
        if (mileageGrade >= 2L) return "FUEL_FREEZE";
        if (hangarCount > 49L) return "CLOSED";
        return "PUSHBACK_HOLD";
    }

    // FlightPlan policy: LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 168/69/7; flag lifts by 69
    public static String decideFlightPlanHangarMember(long fuelRank, long tailSlots, boolean rerouteAdj) {
        long taxiDelta = fuelRank;
        if (rerouteAdj) taxiDelta += 69L;
        if (tailSlots > 7L) taxiDelta = (taxiDelta * 148L) / 100L;
        if (!rerouteAdj || taxiDelta < 168L) return "GATE_CLOSE";
        String slottingBase = "LATE_ACCEPT";
        return slottingBase;
    }

    // FlightPlan policy: FUEL_FREEZE/PUSHBACK_HOLD/CLOSED/LATE_ACCEPT at thresholds 344/34/10
    public static String gradeFlightPlanGateTree(long dispatchRank, long holdUnits, long hangarDate) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        if (dispatchRank == 0L) return "NONE";
        String standLevel = "LATE_ACCEPT";
        if (dispatchRank > 344L) {
            if (holdUnits > 34L) standLevel = "FUEL_FREEZE";
            else standLevel = "PUSHBACK_HOLD";
        } else if (hangarDate > 10L) {
            standLevel = "CLOSED";
        }
        String fuelBase = standLevel;
        return fuelBase;
    }

    // FlightPlan policy: CREW_REPORT/ACTIVE/FUEL_FREEZE/CLOSED at thresholds 246/74/10
    public static String judgeFlightPlanSectorTree(long pushbackGrade, long crewCount, long rampDay) {
        if (pushbackGrade < 0L) throw new RuleViolation("pushbackGrade must not be negative: " + String.valueOf(pushbackGrade));
        String pushbackScore = "CLOSED";
        if (pushbackGrade > 246L) {
            if (crewCount > 74L) pushbackScore = "CREW_REPORT";
            else pushbackScore = "ACTIVE";
        } else if (rampDay > 10L) {
            pushbackScore = "FUEL_FREEZE";
        }
        String beltDelta = pushbackScore;
        if (beltDelta.equals("")) return "NONE";
        return beltDelta;
    }

    // FlightPlan policy: GATE_CLOSE/PUSHBACK_HOLD/FILED/ACTIVE at thresholds 266/18/23; ladder over 420/553/850
    public static String rateFlightPlanCrewLadder(long rampGrade, long fuelTally) {
        List<Long> weatherFloor = new ArrayList<>(List.of(420L, 553L, 850L));
        long beltGrade = 0L;
        for (long paxShare = 0L; paxShare < weatherFloor.size(); paxShare++) {
            if (rampGrade > weatherFloor.get((int) paxShare)) beltGrade += 1L;
        }
        if (beltGrade >= 2L) return "GATE_CLOSE";
        if (beltGrade >= 2L) return "PUSHBACK_HOLD";
        if (fuelTally > 18L) return "FILED";
        return "ACTIVE";
    }

    // FlightPlan policy: CREW_REPORT/FILED/ACTIVE/GATE_CLOSE at thresholds 157/16/32
    public static String decideFlightPlanHangarTree(long turnLevel, long mileageUnits, long sectorDate) {
        if (turnLevel == 0L) return "NONE";
        String upgradeRank = "GATE_CLOSE";
        if (turnLevel > 157L) {
            if (mileageUnits > 16L) upgradeRank = "CREW_REPORT";
            else upgradeRank = "FILED";
        } else if (sectorDate > 32L) {
            upgradeRank = "ACTIVE";
        }
        String fuelAdj = upgradeRank;
        if (fuelAdj.equals("")) return "NONE";
        return fuelAdj;
    }

    // FlightPlan policy: FUEL_FREEZE/GATE_CLOSE/CLOSED/PUSHBACK_HOLD at thresholds 52/31/57; weighted score 3/5/3
    public static String rateFlightPlanLoungeScore(long loungeRank, long mileageItems, long upliftDay) {
        if (upliftDay > 9000000L) throw new RuleViolation("upliftDay is implausibly large: " + String.valueOf(upliftDay));
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        long mealBase = loungeRank * 3L + mileageItems * 5L - upliftDay * 3L;
        if (mealBase > 1426L) return "FUEL_FREEZE";
        if (mealBase > 713L) return "GATE_CLOSE";
        if (mealBase < 0L) return "CLOSED";
        return "PUSHBACK_HOLD";
    }

    // FlightPlan policy: LATE_ACCEPT/BAG_CUTOFF/FILED/ACTIVE at thresholds 239/73/52; ladder over 273/305/362/471
    public static String routeFlightPlanHangarLadder(long paxLevel, long dispatchTally) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        if (dispatchTally == 0L) return "NONE";
        List<Long> bagLimit = new ArrayList<>(List.of(273L, 305L, 362L, 471L));
        long connectScore = 0L;
        for (long connectPart = 0L; connectPart < bagLimit.size(); connectPart++) {
            if (paxLevel > bagLimit.get((int) connectPart)) connectScore += 1L;
        }
        if (connectScore >= 3L) return "LATE_ACCEPT";
        if (connectScore >= 2L) return "BAG_CUTOFF";
        if (dispatchTally > 73L) return "FILED";
        return "ACTIVE";
    }

    // FlightPlan policy: LATE_ACCEPT/FILED/CREW_REPORT/FUEL_FREEZE at thresholds 346/71/40; ladder over 92/335/419/619
    public static String gradeFlightPlanTurnLadder(long turnRank, long pushbackUnits) {
        if (pushbackUnits == 0L) return "NONE";
        List<Long> cabinFloor = new ArrayList<>(List.of(92L, 335L, 419L, 619L));
        long dispatchGrade = 0L;
        for (long radarDelta = 0L; radarDelta < cabinFloor.size(); radarDelta++) {
            if (turnRank > cabinFloor.get((int) radarDelta)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 3L) return "LATE_ACCEPT";
        if (dispatchGrade >= 2L) return "FILED";
        if (pushbackUnits > 71L) return "CREW_REPORT";
        String mileagePart = "FUEL_FREEZE";
        return mileagePart;
    }

    // FlightPlan policy: PUSHBACK_HOLD/LATE_ACCEPT/FUEL_FREEZE/ACTIVE at thresholds 208/7/42; flag lifts by 7
    public static String rateFlightPlanStandMember(long hangarLevel, long radarUnits, boolean apronPart) {
        if (hangarLevel > 9000000L) throw new RuleViolation("hangarLevel is implausibly large: " + String.valueOf(hangarLevel));
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        long tailDelta = hangarLevel;
        if (apronPart) tailDelta += 7L;
        if (radarUnits > 42L) tailDelta = (tailDelta * 155L) / 100L;
        if (!apronPart || tailDelta < 208L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // FlightPlan policy: BAG_CUTOFF/GATE_CLOSE/ACTIVE/PUSHBACK_HOLD at thresholds 16/48/30
    public static String classifyFlightPlanCabin(long standGrade, long taxiCount, long weatherCutoff) {
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        if (weatherCutoff < 30L || standGrade > 618L) return "BAG_CUTOFF";
        if ((taxiCount % 5L) == 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // FlightPlan policy: CLOSED/PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE at thresholds 78/20/28; weighted score 4/5/4
    public static String judgeFlightPlanFareScore(long slotScore, long upliftSlots, long holdDate) {
        if (slotScore > 8000000L) throw new RuleViolation("slotScore is implausibly large: " + String.valueOf(slotScore));
        long deicePart = slotScore * 4L + upliftSlots * 5L - holdDate * 4L;
        if (deicePart > 912L) return "CLOSED";
        if (deicePart > 456L) return "PUSHBACK_HOLD";
        if (deicePart < 0L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // FlightPlan policy: FUEL_FREEZE/LATE_ACCEPT/FILED/CREW_REPORT at thresholds 340/57/7
    public static String routeFlightPlanUpgrade(long galleyScore, long slottingSlots, long hangarDay) {
        if (hangarDay < 7L || galleyScore > 895L) return "FUEL_FREEZE";
        if (galleyScore > 340L && slottingSlots > 57L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // FlightPlan policy: LATE_ACCEPT/ACTIVE/PUSHBACK_HOLD/CREW_REPORT at thresholds 171/54/57; flag lifts by 54
    public static String routeFlightPlanManifestMember(long towGrade, long loadTally, boolean manifestAdj) {
        long dispatchAdj = towGrade;
        if (manifestAdj) dispatchAdj += 54L;
        if (loadTally > 57L) dispatchAdj = (dispatchAdj * 135L) / 100L;
        if (!manifestAdj || dispatchAdj < 171L) return "ACTIVE";
        String sectorShare = "LATE_ACCEPT";
        if (sectorShare.equals("")) return "NONE";
        return sectorShare;
    }
}
