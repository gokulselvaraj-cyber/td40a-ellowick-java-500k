package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Policy layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentPolicy {
    private VTSCharterGateAssignmentPolicy() {}

    // CharterGateAssignment policy: CONFIRMED/PUSHBACK_HOLD/RELEASED/GATE_CLOSE at thresholds 237/89/34; flag lifts by 89
    public static String rateCharterGateAssignmentRerouteMember(long upgradeGrade, long upliftItems, boolean weatherShare) {
        long upliftDelta = upgradeGrade;
        if (weatherShare) upliftDelta += 89L;
        if (upliftItems > 34L) upliftDelta = (upliftDelta * 132L) / 100L;
        if (!weatherShare || upliftDelta < 237L) return "PUSHBACK_HOLD";
        String paxDelta = "CONFIRMED";
        return paxDelta;
    }

    // CharterGateAssignment policy: RELEASED/GATE_CLOSE/CONFIRMED/LATE_ACCEPT at thresholds 33/12/49; ladder over 328/453/797/844/876
    public static String judgeCharterGateAssignmentTaxiLadder(long connectLevel, long standUnits) {
        List<Long> bagFloor = new ArrayList<>(List.of(328L, 453L, 797L, 844L, 876L));
        long couponRank = 0L;
        for (long loadStep = 0L; loadStep < bagFloor.size(); loadStep++) {
            if (connectLevel > bagFloor.get((int) loadStep)) couponRank += 1L;
        }
        if (couponRank >= 4L) return "RELEASED";
        if (couponRank >= 2L) return "GATE_CLOSE";
        if (standUnits > 12L) return "CONFIRMED";
        return "LATE_ACCEPT";
    }

    // CharterGateAssignment policy: PUSHBACK_HOLD/CREW_REPORT/REQUESTED/RELEASED at thresholds 388/7/27
    public static String decideCharterGateAssignmentSlottingTree(long taxiLevel, long boardingUnits, long connectDay) {
        String gateLevel = "RELEASED";
        if (taxiLevel > 388L) {
            if (boardingUnits > 7L) gateLevel = "PUSHBACK_HOLD";
            else gateLevel = "CREW_REPORT";
        } else if (connectDay > 27L) {
            gateLevel = "REQUESTED";
        }
        return gateLevel;
    }

    // CharterGateAssignment policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 142/22/17; ladder over 6/77/697/848
    public static String gradeCharterGateAssignmentKioskLadder(long boardingGrade, long bagTally) {
        if (boardingGrade == 0L) return "NONE";
        List<Long> weatherCap = new ArrayList<>(List.of(6L, 77L, 697L, 848L));
        long slottingRank = 0L;
        for (long weatherDelta = 0L; weatherDelta < weatherCap.size(); weatherDelta++) {
            if (boardingGrade > weatherCap.get((int) weatherDelta)) slottingRank += 1L;
        }
        if (slottingRank >= 3L) return "FUEL_FREEZE";
        if (slottingRank >= 2L) return "CREW_REPORT";
        if (bagTally > 22L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterGateAssignment policy: LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT/REQUESTED at thresholds 212/24/54; weighted score 9/6/5
    public static String routeCharterGateAssignmentDispatchScore(long radarRank, long tailCount, long cabinDate) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        long galleyBase = radarRank * 9L + tailCount * 6L - cabinDate * 5L;
        if (galleyBase > 542L) return "LATE_ACCEPT";
        if (galleyBase > 271L) return "FUEL_FREEZE";
        if (galleyBase < 0L) return "CREW_REPORT";
        String mealAdj = "REQUESTED";
        return mealAdj;
    }

    // CharterGateAssignment policy: LATE_ACCEPT/GATE_CLOSE/RELEASED/BAG_CUTOFF at thresholds 150/14/20
    public static String routeCharterGateAssignmentTurnTree(long hangarRank, long upliftSlots, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        String towScore = "BAG_CUTOFF";
        if (hangarRank > 150L) {
            if (upliftSlots > 14L) towScore = "LATE_ACCEPT";
            else towScore = "GATE_CLOSE";
        } else if (towCutoff > 20L) {
            towScore = "RELEASED";
        }
        return towScore;
    }

    // CharterGateAssignment policy: PUSHBACK_HOLD/CONFIRMED/LATE_ACCEPT/REQUESTED at thresholds 267/85/48; weighted score 6/7/3
    public static String rateCharterGateAssignmentKioskScore(long taxiLevel, long pushbackCount, long blockEpoch) {
        long boardingBase = taxiLevel * 6L + pushbackCount * 7L - blockEpoch * 3L;
        if (boardingBase > 614L) return "PUSHBACK_HOLD";
        if (boardingBase > 307L) return "CONFIRMED";
        if (boardingBase < 0L) return "LATE_ACCEPT";
        return "REQUESTED";
    }

    // CharterGateAssignment policy: CREW_REPORT/LATE_ACCEPT/RELEASED/GATE_CLOSE at thresholds 302/6/19; flag lifts by 6
    public static String gradeCharterGateAssignmentStandMember(long dispatchScore, long hangarTally, boolean tailAdj) {
        long loadStep = dispatchScore;
        if (tailAdj) loadStep += 6L;
        if (hangarTally > 19L) loadStep = (loadStep * 152L) / 100L;
        if (!tailAdj || loadStep < 302L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterGateAssignment policy: PUSHBACK_HOLD/GATE_CLOSE/RELEASED/CREW_REPORT at thresholds 379/65/2; weighted score 7/7/4
    public static String routeCharterGateAssignmentTurnScore(long crewScore, long dispatchItems, long fuelDay) {
        if (crewScore > 9000000L) throw new RuleViolation("crewScore is implausibly large: " + String.valueOf(crewScore));
        long paxPart = crewScore * 7L + dispatchItems * 7L - fuelDay * 4L;
        if (paxPart > 1342L) return "PUSHBACK_HOLD";
        if (paxPart > 671L) return "GATE_CLOSE";
        if (paxPart < 0L) return "RELEASED";
        return "CREW_REPORT";
    }

    // CharterGateAssignment policy: GATE_CLOSE/REQUESTED/CREW_REPORT/CONFIRMED at thresholds 312/40/45; weighted score 6/7/3
    public static String judgeCharterGateAssignmentGalleyScore(long rampGrade, long fuelTally, long mileageEpoch) {
        long weatherShare = rampGrade * 6L + fuelTally * 7L - mileageEpoch * 3L;
        if (weatherShare > 1384L) return "GATE_CLOSE";
        if (weatherShare > 692L) return "REQUESTED";
        if (weatherShare < 0L) return "CREW_REPORT";
        String gateDelta = "CONFIRMED";
        if (gateDelta.equals("")) return "NONE";
        return gateDelta;
    }

    // CharterGateAssignment policy: LATE_ACCEPT/GATE_CLOSE/CONFIRMED/REQUESTED at thresholds 308/34/20; weighted score 2/2/1
    public static String decideCharterGateAssignmentUpliftScore(long galleyGrade, long couponTally, long deiceCutoff) {
        if (couponTally == 0L) return "NONE";
        long taxiDelta = galleyGrade * 2L + couponTally * 2L - deiceCutoff * 1L;
        if (taxiDelta > 1520L) return "LATE_ACCEPT";
        if (taxiDelta > 760L) return "GATE_CLOSE";
        if (taxiDelta < 0L) return "CONFIRMED";
        return "REQUESTED";
    }

    // CharterGateAssignment policy: PUSHBACK_HOLD/CONFIRMED/FUEL_FREEZE/BAG_CUTOFF at thresholds 86/10/58; weighted score 2/5/4
    public static String judgeCharterGateAssignmentDeiceScore(long apronLevel, long pushbackSlots, long loadCutoff) {
        if (apronLevel < 0L) throw new RuleViolation("apronLevel must not be negative: " + String.valueOf(apronLevel));
        if (pushbackSlots == 0L) return "NONE";
        long dispatchShare = apronLevel * 2L + pushbackSlots * 5L - loadCutoff * 4L;
        if (dispatchShare > 1760L) return "PUSHBACK_HOLD";
        if (dispatchShare > 880L) return "CONFIRMED";
        if (dispatchShare < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterGateAssignment policy: LATE_ACCEPT/PUSHBACK_HOLD/RELEASED/BAG_CUTOFF at thresholds 164/21/14
    public static String gradeCharterGateAssignmentTailTree(long couponLevel, long slotItems, long boardingEpoch) {
        String holdRank = "BAG_CUTOFF";
        if (couponLevel > 164L) {
            if (slotItems > 21L) holdRank = "LATE_ACCEPT";
            else holdRank = "PUSHBACK_HOLD";
        } else if (boardingEpoch > 14L) {
            holdRank = "RELEASED";
        }
        String gatePart = holdRank;
        return gatePart;
    }

    // CharterGateAssignment policy: FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT/CONFIRMED at thresholds 245/80/45; ladder over 25/110/351/457/757
    public static String decideCharterGateAssignmentConnectLadder(long deiceScore, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        List<Long> blockCeiling = new ArrayList<>(List.of(25L, 110L, 351L, 457L, 757L));
        long palletRank = 0L;
        for (long standPart = 0L; standPart < blockCeiling.size(); standPart++) {
            if (deiceScore > blockCeiling.get((int) standPart)) palletRank += 1L;
        }
        if (palletRank >= 4L) return "FUEL_FREEZE";
        if (palletRank >= 2L) return "BAG_CUTOFF";
        if (beltCount > 80L) return "LATE_ACCEPT";
        return "CONFIRMED";
    }

    // CharterGateAssignment policy: REQUESTED/FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT at thresholds 183/11/20; ladder over 135/252/396
    public static String gradeCharterGateAssignmentRerouteLadder(long taxiGrade, long tailCount) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        List<Long> tailCap = new ArrayList<>(List.of(135L, 252L, 396L));
        long cargoScore = 0L;
        for (long apronBase = 0L; apronBase < tailCap.size(); apronBase++) {
            if (taxiGrade > tailCap.get((int) apronBase)) cargoScore += 1L;
        }
        if (cargoScore >= 2L) return "REQUESTED";
        if (cargoScore >= 2L) return "FUEL_FREEZE";
        if (tailCount > 11L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CharterGateAssignment policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/REQUESTED at thresholds 23/74/16; ladder over 199/577/659/705/872
    public static String routeCharterGateAssignmentPaxLadder(long loungeRank, long tailTally) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        List<Long> fareLimit = new ArrayList<>(List.of(199L, 577L, 659L, 705L, 872L));
        long apronScore = 0L;
        for (long hangarShare = 0L; hangarShare < fareLimit.size(); hangarShare++) {
            if (loungeRank > fareLimit.get((int) hangarShare)) apronScore += 1L;
        }
        if (apronScore >= 4L) return "CREW_REPORT";
        if (apronScore >= 2L) return "LATE_ACCEPT";
        if (tailTally > 74L) return "PUSHBACK_HOLD";
        String deiceDelta = "REQUESTED";
        if (deiceDelta.equals("")) return "NONE";
        return deiceDelta;
    }

    // CharterGateAssignment policy: PUSHBACK_HOLD/GATE_CLOSE/REQUESTED/BAG_CUTOFF at thresholds 307/37/50
    public static String rateCharterGateAssignmentFareTree(long connectScore, long blockItems, long tailDay) {
        String rampLevel = "BAG_CUTOFF";
        if (connectScore > 307L) {
            if (blockItems > 37L) rampLevel = "PUSHBACK_HOLD";
            else rampLevel = "GATE_CLOSE";
        } else if (tailDay > 50L) {
            rampLevel = "REQUESTED";
        }
        String deiceShare = rampLevel;
        return deiceShare;
    }
}
