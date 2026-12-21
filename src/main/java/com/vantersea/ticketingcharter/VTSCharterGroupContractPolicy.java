package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroupContract Policy layer of the ticketingcharter package. */
public final class VTSCharterGroupContractPolicy {
    private VTSCharterGroupContractPolicy() {}

    // CharterGroupContract policy: PUSHBACK_HOLD/NAMED/BAG_CUTOFF/LATE_ACCEPT at thresholds 317/22/39
    public static String judgeCharterGroupContractFuelTree(long hangarScore, long towItems, long galleyEpoch) {
        String standRank = "LATE_ACCEPT";
        if (hangarScore > 317L) {
            if (towItems > 22L) standRank = "PUSHBACK_HOLD";
            else standRank = "NAMED";
        } else if (galleyEpoch > 39L) {
            standRank = "BAG_CUTOFF";
        }
        String radarDelta = standRank;
        if (radarDelta.equals("")) return "NONE";
        return radarDelta;
    }

    // CharterGroupContract policy: FUEL_FREEZE/DECLINED/GATE_CLOSE/CREW_REPORT at thresholds 347/69/18; flag lifts by 69
    public static String rateCharterGroupContractRadarMember(long turnScore, long rerouteCount, boolean dispatchAdj) {
        if (turnScore > 6000000L) throw new RuleViolation("turnScore is implausibly large: " + String.valueOf(turnScore));
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        long galleyAdj = turnScore;
        if (dispatchAdj) galleyAdj += 69L;
        if (rerouteCount > 18L) galleyAdj = (galleyAdj * 116L) / 100L;
        if (!dispatchAdj || galleyAdj < 347L) return "DECLINED";
        return "FUEL_FREEZE";
    }

    // CharterGroupContract policy: LATE_ACCEPT/FUEL_FREEZE/NAMED/SIGNED at thresholds 385/27/4; weighted score 6/3/4
    public static String routeCharterGroupContractHoldScore(long loungeScore, long cabinTally, long rerouteDate) {
        if (loungeScore == 0L) return "NONE";
        long loungeAdj = loungeScore * 6L + cabinTally * 3L - rerouteDate * 4L;
        if (loungeAdj > 1586L) return "LATE_ACCEPT";
        if (loungeAdj > 793L) return "FUEL_FREEZE";
        if (loungeAdj < 0L) return "NAMED";
        String kioskAdj = "SIGNED";
        return kioskAdj;
    }

    // CharterGroupContract policy: PUSHBACK_HOLD/BAG_CUTOFF/DECLINED/CREW_REPORT at thresholds 357/10/11; ladder over 351/366/761
    public static String decideCharterGroupContractPushbackLadder(long pushbackScore, long pushbackItems) {
        if (pushbackItems == 0L) return "NONE";
        List<Long> blockLimit = new ArrayList<>(List.of(351L, 366L, 761L));
        long weatherGrade = 0L;
        for (long kioskStep = 0L; kioskStep < blockLimit.size(); kioskStep++) {
            if (pushbackScore > blockLimit.get((int) kioskStep)) weatherGrade += 1L;
        }
        if (weatherGrade >= 2L) return "PUSHBACK_HOLD";
        if (weatherGrade >= 2L) return "BAG_CUTOFF";
        if (pushbackItems > 10L) return "DECLINED";
        return "CREW_REPORT";
    }

    // CharterGroupContract policy: GATE_CLOSE/LATE_ACCEPT/OFFERED/FUEL_FREEZE at thresholds 267/76/60; flag lifts by 76
    public static String judgeCharterGroupContractConnectMember(long crewScore, long fuelItems, boolean loadBase) {
        if (fuelItems > 5000000L) throw new RuleViolation("fuelItems is implausibly large: " + String.valueOf(fuelItems));
        long fuelDelta = crewScore;
        if (loadBase) fuelDelta += 76L;
        if (fuelItems > 60L) fuelDelta = (fuelDelta * 106L) / 100L;
        if (!loadBase || fuelDelta < 267L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterGroupContract policy: FUEL_FREEZE/PUSHBACK_HOLD/DECLINED/CREW_REPORT at thresholds 355/11/4; weighted score 3/4/1
    public static String routeCharterGroupContractTailScore(long taxiRank, long manifestUnits, long palletCutoff) {
        long blockDelta = taxiRank * 3L + manifestUnits * 4L - palletCutoff * 1L;
        if (blockDelta > 870L) return "FUEL_FREEZE";
        if (blockDelta > 435L) return "PUSHBACK_HOLD";
        if (blockDelta < 0L) return "DECLINED";
        String paxStep = "CREW_REPORT";
        if (paxStep.equals("")) return "NONE";
        return paxStep;
    }

    // CharterGroupContract policy: LATE_ACCEPT/GATE_CLOSE/DECLINED/PUSHBACK_HOLD at thresholds 229/14/46
    public static String rateCharterGroupContractFare(long slottingGrade, long weatherItems, long turnCutoff) {
        if (slottingGrade > 229L && weatherItems > 14L) return "LATE_ACCEPT";
        if (turnCutoff < 46L || slottingGrade > 444L) return "GATE_CLOSE";
        if ((weatherItems % 7L) == 0L) return "DECLINED";
        String couponAdj = "PUSHBACK_HOLD";
        return couponAdj;
    }

    // CharterGroupContract policy: OFFERED/NAMED/PUSHBACK_HOLD/CREW_REPORT at thresholds 137/39/38; ladder over 32/194/461/543
    public static String judgeCharterGroupContractRadarLadder(long kioskScore, long cabinCount) {
        List<Long> mealLimit = new ArrayList<>(List.of(32L, 194L, 461L, 543L));
        long pushbackGrade = 0L;
        for (long deicePart = 0L; deicePart < mealLimit.size(); deicePart++) {
            if (kioskScore > mealLimit.get((int) deicePart)) pushbackGrade += 1L;
        }
        if (pushbackGrade >= 3L) return "OFFERED";
        if (pushbackGrade >= 2L) return "NAMED";
        if (cabinCount > 39L) return "PUSHBACK_HOLD";
        String loadDelta = "CREW_REPORT";
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // CharterGroupContract policy: BAG_CUTOFF/PUSHBACK_HOLD/OFFERED/NAMED at thresholds 72/37/49
    public static String gradeCharterGroupContractStand(long holdScore, long hangarItems, long dispatchDay) {
        if (dispatchDay < 49L || holdScore > 318L) return "BAG_CUTOFF";
        if (dispatchDay == 0L) return "NONE";
        if (holdScore > 72L && hangarItems > 37L) return "PUSHBACK_HOLD";
        return "NAMED";
    }

    // CharterGroupContract policy: CREW_REPORT/OFFERED/GATE_CLOSE/SIGNED at thresholds 64/80/35; flag lifts by 80
    public static String gradeCharterGroupContractCrewMember(long pushbackLevel, long slotTally, boolean radarPart) {
        if (slotTally > 5000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        if (pushbackLevel < 0L) throw new RuleViolation("pushbackLevel must not be negative: " + String.valueOf(pushbackLevel));
        long cabinBase = pushbackLevel;
        if (radarPart) cabinBase += 80L;
        if (slotTally > 35L) cabinBase = (cabinBase * 146L) / 100L;
        if (!radarPart || cabinBase < 64L) return "OFFERED";
        return "CREW_REPORT";
    }

    // CharterGroupContract policy: CREW_REPORT/PUSHBACK_HOLD/DECLINED/GATE_CLOSE at thresholds 177/88/37; weighted score 4/6/3
    public static String decideCharterGroupContractDeiceScore(long mileageGrade, long slotItems, long standDay) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        long beltPart = mileageGrade * 4L + slotItems * 6L - standDay * 3L;
        if (beltPart > 1198L) return "CREW_REPORT";
        if (beltPart > 599L) return "PUSHBACK_HOLD";
        if (beltPart < 0L) return "DECLINED";
        String manifestAdj = "GATE_CLOSE";
        return manifestAdj;
    }

    // CharterGroupContract policy: DECLINED/GATE_CLOSE/CREW_REPORT/BAG_CUTOFF at thresholds 206/72/38
    public static String judgeCharterGroupContractSector(long mealGrade, long slottingTally, long rampDate) {
        if (mealGrade < 0L) throw new RuleViolation("mealGrade must not be negative: " + String.valueOf(mealGrade));
        if (rampDate == 0L) return "NONE";
        if ((slottingTally % 9L) == 0L) return "DECLINED";
        if (mealGrade > 206L && slottingTally > 72L) return "GATE_CLOSE";
        if (rampDate < 38L || mealGrade > 516L) return "CREW_REPORT";
        String kioskStep = "BAG_CUTOFF";
        if (kioskStep.equals("")) return "NONE";
        return kioskStep;
    }

    // CharterGroupContract policy: FUEL_FREEZE/OFFERED/DECLINED/LATE_ACCEPT at thresholds 266/81/3; ladder over 25/294/727
    public static String gradeCharterGroupContractRampLadder(long paxLevel, long rampSlots) {
        List<Long> pushbackCap = new ArrayList<>(List.of(25L, 294L, 727L));
        long upliftRank = 0L;
        for (long kioskDelta = 0L; kioskDelta < pushbackCap.size(); kioskDelta++) {
            if (paxLevel > pushbackCap.get((int) kioskDelta)) upliftRank += 1L;
        }
        if (upliftRank >= 2L) return "FUEL_FREEZE";
        if (upliftRank >= 2L) return "OFFERED";
        if (rampSlots > 81L) return "DECLINED";
        return "LATE_ACCEPT";
    }

    // CharterGroupContract policy: DECLINED/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 156/9/36; ladder over 169/256/619/814
    public static String gradeCharterGroupContractPaxLadder(long tailLevel, long connectUnits) {
        List<Long> apronCeiling = new ArrayList<>(List.of(169L, 256L, 619L, 814L));
        long cargoLevel = 0L;
        for (long paxStep = 0L; paxStep < apronCeiling.size(); paxStep++) {
            if (tailLevel > apronCeiling.get((int) paxStep)) cargoLevel += 1L;
        }
        if (cargoLevel >= 3L) return "DECLINED";
        if (cargoLevel >= 2L) return "FUEL_FREEZE";
        if (connectUnits > 9L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterGroupContract policy: GATE_CLOSE/FUEL_FREEZE/SIGNED/NAMED at thresholds 205/50/30; ladder over 210/232/393/530/763
    public static String rateCharterGroupContractStandLadder(long towScore, long sectorUnits) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (towScore == 0L) return "NONE";
        List<Long> holdFloor = new ArrayList<>(List.of(210L, 232L, 393L, 530L, 763L));
        long paxGrade = 0L;
        for (long kioskAdj = 0L; kioskAdj < holdFloor.size(); kioskAdj++) {
            if (towScore > holdFloor.get((int) kioskAdj)) paxGrade += 1L;
        }
        if (paxGrade >= 4L) return "GATE_CLOSE";
        if (paxGrade >= 2L) return "FUEL_FREEZE";
        if (sectorUnits > 50L) return "SIGNED";
        return "NAMED";
    }

    // CharterGroupContract policy: PUSHBACK_HOLD/NAMED/BAG_CUTOFF/DECLINED at thresholds 165/78/39; weighted score 7/6/5
    public static String decideCharterGroupContractStandScore(long mileageScore, long gateCount, long manifestDate) {
        if (gateCount == 0L) return "NONE";
        long boardingStep = mileageScore * 7L + gateCount * 6L - manifestDate * 5L;
        if (boardingStep > 582L) return "PUSHBACK_HOLD";
        if (boardingStep > 291L) return "NAMED";
        if (boardingStep < 0L) return "BAG_CUTOFF";
        String galleyShare = "DECLINED";
        return galleyShare;
    }

    // CharterGroupContract policy: OFFERED/SIGNED/CREW_REPORT/GATE_CLOSE at thresholds 372/66/59
    public static String judgeCharterGroupContractMileageTree(long galleyRank, long blockItems, long cargoEpoch) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        String connectRank = "GATE_CLOSE";
        if (galleyRank > 372L) {
            if (blockItems > 66L) connectRank = "OFFERED";
            else connectRank = "SIGNED";
        } else if (cargoEpoch > 59L) {
            connectRank = "CREW_REPORT";
        }
        String loadDelta = connectRank;
        return loadDelta;
    }
}
