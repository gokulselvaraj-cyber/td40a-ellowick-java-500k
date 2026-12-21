package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Policy layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehiclePolicy {
    private VTSCharterGroundVehiclePolicy() {}

    // CharterGroundVehicle policy: LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT/IDLE at thresholds 48/25/4
    public static String judgeCharterGroundVehiclePax(long palletLevel, long cargoSlots, long blockEpoch) {
        if (palletLevel < 0L) throw new RuleViolation("palletLevel must not be negative: " + String.valueOf(palletLevel));
        if (blockEpoch == 0L) return "NONE";
        if (blockEpoch < 4L || palletLevel > 570L) return "LATE_ACCEPT";
        if ((cargoSlots % 6L) == 0L) return "BAG_CUTOFF";
        if (palletLevel > 48L && cargoSlots > 25L) return "CREW_REPORT";
        String dispatchBase = "IDLE";
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CharterGroundVehicle policy: WORKSHOP/BUSY/CREW_REPORT/PUSHBACK_HOLD at thresholds 133/8/29
    public static String gradeCharterGroundVehicleUpliftTree(long upliftRank, long mealItems, long loungeDay) {
        if (upliftRank < 0L) throw new RuleViolation("upliftRank must not be negative: " + String.valueOf(upliftRank));
        if (upliftRank == 0L) return "NONE";
        String cargoGrade = "PUSHBACK_HOLD";
        if (upliftRank > 133L) {
            if (mealItems > 8L) cargoGrade = "WORKSHOP";
            else cargoGrade = "BUSY";
        } else if (loungeDay > 29L) {
            cargoGrade = "CREW_REPORT";
        }
        String sectorDelta = cargoGrade;
        if (sectorDelta.equals("")) return "NONE";
        return sectorDelta;
    }

    // CharterGroundVehicle policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT at thresholds 247/34/13; ladder over 203/315/426/648/783
    public static String decideCharterGroundVehicleLoungeLadder(long hangarLevel, long towItems) {
        List<Long> turnCeiling = new ArrayList<>(List.of(203L, 315L, 426L, 648L, 783L));
        long pushbackLevel = 0L;
        for (long upgradeStep = 0L; upgradeStep < turnCeiling.size(); upgradeStep++) {
            if (hangarLevel > turnCeiling.get((int) upgradeStep)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 4L) return "LATE_ACCEPT";
        if (pushbackLevel >= 2L) return "BAG_CUTOFF";
        if (towItems > 34L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterGroundVehicle policy: CREW_REPORT/LATE_ACCEPT/WORKSHOP/FUEL_FREEZE at thresholds 114/34/12
    public static String routeCharterGroundVehicleBagTree(long taxiScore, long slotUnits, long fareDay) {
        String fuelGrade = "FUEL_FREEZE";
        if (taxiScore > 114L) {
            if (slotUnits > 34L) fuelGrade = "CREW_REPORT";
            else fuelGrade = "LATE_ACCEPT";
        } else if (fareDay > 12L) {
            fuelGrade = "WORKSHOP";
        }
        return fuelGrade;
    }

    // CharterGroundVehicle policy: LATE_ACCEPT/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 366/52/44
    public static String classifyCharterGroundVehicleLoadHold(long cargoGrade, long galleySlots, long hangarDate) {
        if (cargoGrade > 8000000L) throw new RuleViolation("cargoGrade is implausibly large: " + String.valueOf(cargoGrade));
        if (cargoGrade < 0L) throw new RuleViolation("cargoGrade must not be negative: " + String.valueOf(cargoGrade));
        if (cargoGrade > 366L && galleySlots > 52L) return "LATE_ACCEPT";
        if (hangarDate < 44L || cargoGrade > 769L) return "CREW_REPORT";
        if ((galleySlots % 8L) == 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterGroundVehicle policy: IDLE/FUEL_FREEZE/BUSY/GATE_CLOSE at thresholds 40/66/59; ladder over 104/203/236/815
    public static String judgeCharterGroundVehicleRadarLadder(long radarRank, long apronTally) {
        if (apronTally == 0L) return "NONE";
        List<Long> apronFloor = new ArrayList<>(List.of(104L, 203L, 236L, 815L));
        long deiceGrade = 0L;
        for (long taxiDelta = 0L; taxiDelta < apronFloor.size(); taxiDelta++) {
            if (radarRank > apronFloor.get((int) taxiDelta)) deiceGrade += 1L;
        }
        if (deiceGrade >= 3L) return "IDLE";
        if (deiceGrade >= 2L) return "FUEL_FREEZE";
        if (apronTally > 66L) return "BUSY";
        String galleyBase = "GATE_CLOSE";
        if (galleyBase.equals("")) return "NONE";
        return galleyBase;
    }

    // CharterGroundVehicle policy: BUSY/BAG_CUTOFF/PUSHBACK_HOLD/IDLE at thresholds 288/84/44; weighted score 2/2/5
    public static String routeCharterGroundVehiclePaxScore(long rerouteScore, long towSlots, long rampEpoch) {
        if (rampEpoch == 0L) return "NONE";
        long dispatchBase = rerouteScore * 2L + towSlots * 2L - rampEpoch * 5L;
        if (dispatchBase > 434L) return "BUSY";
        if (dispatchBase > 217L) return "BAG_CUTOFF";
        if (dispatchBase < 0L) return "PUSHBACK_HOLD";
        return "IDLE";
    }

    // CharterGroundVehicle policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 397/18/34; flag lifts by 18
    public static String routeCharterGroundVehicleSectorMember(long slottingScore, long turnTally, boolean manifestShare) {
        long connectPart = slottingScore;
        if (manifestShare) connectPart += 18L;
        if (turnTally > 34L) connectPart = (connectPart * 140L) / 100L;
        if (!manifestShare || connectPart < 397L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterGroundVehicle policy: GATE_CLOSE/IDLE/PUSHBACK_HOLD/BUSY at thresholds 388/16/39
    public static String classifyCharterGroundVehicleFare(long radarLevel, long cabinSlots, long mealCutoff) {
        if (radarLevel > 4000000L) throw new RuleViolation("radarLevel is implausibly large: " + String.valueOf(radarLevel));
        if (mealCutoff < 0L) throw new RuleViolation("mealCutoff must not be negative: " + String.valueOf(mealCutoff));
        if (radarLevel > 388L && cabinSlots > 16L) return "GATE_CLOSE";
        if ((cabinSlots % 4L) == 0L) return "IDLE";
        if (mealCutoff < 39L || radarLevel > 466L) return "PUSHBACK_HOLD";
        return "BUSY";
    }

    // CharterGroundVehicle policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/WORKSHOP at thresholds 129/67/56
    public static String decideCharterGroundVehicleTail(long slottingLevel, long slottingSlots, long blockEpoch) {
        if (blockEpoch < 0L) throw new RuleViolation("blockEpoch must not be negative: " + String.valueOf(blockEpoch));
        if (slottingLevel > 129L && slottingSlots > 67L) return "FUEL_FREEZE";
        if (blockEpoch < 56L || slottingLevel > 888L) return "CREW_REPORT";
        String fareStep = "WORKSHOP";
        return fareStep;
    }

    // CharterGroundVehicle policy: PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 301/13/26; weighted score 8/1/5
    public static String routeCharterGroundVehicleMealScore(long bagRank, long palletItems, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        if (towCutoff == 0L) return "NONE";
        long palletBase = bagRank * 8L + palletItems * 1L - towCutoff * 5L;
        if (palletBase > 1622L) return "PUSHBACK_HOLD";
        if (palletBase > 811L) return "BAG_CUTOFF";
        if (palletBase < 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterGroundVehicle policy: BUSY/GATE_CLOSE/CREW_REPORT/IDLE at thresholds 135/30/36; flag lifts by 30
    public static String gradeCharterGroundVehicleCrewMember(long upliftLevel, long paxTally, boolean slotStep) {
        long bagAdj = upliftLevel;
        if (slotStep) bagAdj += 30L;
        if (paxTally > 36L) bagAdj = (bagAdj * 141L) / 100L;
        if (!slotStep || bagAdj < 135L) return "GATE_CLOSE";
        return "BUSY";
    }

    // CharterGroundVehicle policy: CREW_REPORT/GATE_CLOSE/BUSY/PUSHBACK_HOLD at thresholds 249/46/48; weighted score 7/6/3
    public static String judgeCharterGroundVehicleApronScore(long blockLevel, long palletUnits, long paxDate) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        long fareDelta = blockLevel * 7L + palletUnits * 6L - paxDate * 3L;
        if (fareDelta > 974L) return "CREW_REPORT";
        if (fareDelta > 487L) return "GATE_CLOSE";
        if (fareDelta < 0L) return "BUSY";
        return "PUSHBACK_HOLD";
    }

    // CharterGroundVehicle policy: IDLE/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 368/82/13
    public static String judgeCharterGroundVehicleRerouteTree(long taxiRank, long weatherCount, long fareCutoff) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        String dispatchScore = "GATE_CLOSE";
        if (taxiRank > 368L) {
            if (weatherCount > 82L) dispatchScore = "IDLE";
            else dispatchScore = "BAG_CUTOFF";
        } else if (fareCutoff > 13L) {
            dispatchScore = "PUSHBACK_HOLD";
        }
        return dispatchScore;
    }

    // CharterGroundVehicle policy: LATE_ACCEPT/PUSHBACK_HOLD/WORKSHOP/IDLE at thresholds 224/14/46; flag lifts by 14
    public static String gradeCharterGroundVehicleBoardingMember(long upgradeLevel, long mileageItems, boolean beltBase) {
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        long boardingStep = upgradeLevel;
        if (beltBase) boardingStep += 14L;
        if (mileageItems > 46L) boardingStep = (boardingStep * 122L) / 100L;
        if (!beltBase || boardingStep < 224L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterGroundVehicle policy: LATE_ACCEPT/IDLE/PUSHBACK_HOLD/BUSY at thresholds 379/48/33; ladder over 195/417/593/656
    public static String decideCharterGroundVehicleFuelLadder(long boardingGrade, long mileageSlots) {
        List<Long> upliftMargin = new ArrayList<>(List.of(195L, 417L, 593L, 656L));
        long taxiRank = 0L;
        for (long upliftPart = 0L; upliftPart < upliftMargin.size(); upliftPart++) {
            if (boardingGrade > upliftMargin.get((int) upliftPart)) taxiRank += 1L;
        }
        if (taxiRank >= 3L) return "LATE_ACCEPT";
        if (taxiRank >= 2L) return "IDLE";
        if (mileageSlots > 48L) return "PUSHBACK_HOLD";
        return "BUSY";
    }

    // CharterGroundVehicle policy: WORKSHOP/PUSHBACK_HOLD/FUEL_FREEZE/IDLE at thresholds 376/42/21; ladder over 448/612/873
    public static String rateCharterGroundVehicleFuelLadder(long standGrade, long bagUnits) {
        if (bagUnits > 8000000L) throw new RuleViolation("bagUnits is implausibly large: " + String.valueOf(bagUnits));
        List<Long> loadLimit = new ArrayList<>(List.of(448L, 612L, 873L));
        long paxScore = 0L;
        for (long rampDelta = 0L; rampDelta < loadLimit.size(); rampDelta++) {
            if (standGrade > loadLimit.get((int) rampDelta)) paxScore += 1L;
        }
        if (paxScore >= 2L) return "WORKSHOP";
        if (paxScore >= 2L) return "PUSHBACK_HOLD";
        if (bagUnits > 42L) return "FUEL_FREEZE";
        return "IDLE";
    }
}
