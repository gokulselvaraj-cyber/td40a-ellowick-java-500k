package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Policy layer of the turnaround package. */
public final class VTSGroundVehiclePolicy {
    private VTSGroundVehiclePolicy() {}

    // GroundVehicle policy: GATE_CLOSE/BAG_CUTOFF/IDLE/LATE_ACCEPT at thresholds 113/37/37; flag lifts by 37
    public static String rateGroundVehicleCouponMember(long paxLevel, long hangarSlots, boolean connectStep) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots == 0L) return "NONE";
        long loungeAdj = paxLevel;
        if (connectStep) loungeAdj += 37L;
        if (hangarSlots > 37L) loungeAdj = (loungeAdj * 133L) / 100L;
        if (!connectStep || loungeAdj < 113L) return "BAG_CUTOFF";
        String loadStep = "GATE_CLOSE";
        if (loadStep.equals("")) return "NONE";
        return loadStep;
    }

    // GroundVehicle policy: PUSHBACK_HOLD/BUSY/LATE_ACCEPT/BAG_CUTOFF at thresholds 269/35/24; ladder over 464/504/515
    public static String rateGroundVehicleCabinLadder(long crewGrade, long fareCount) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        List<Long> cabinCeiling = new ArrayList<>(List.of(464L, 504L, 515L));
        long bagRank = 0L;
        for (long slottingBase = 0L; slottingBase < cabinCeiling.size(); slottingBase++) {
            if (crewGrade > cabinCeiling.get((int) slottingBase)) bagRank += 1L;
        }
        if (bagRank >= 2L) return "PUSHBACK_HOLD";
        if (bagRank >= 2L) return "BUSY";
        if (fareCount > 35L) return "LATE_ACCEPT";
        String tailBase = "BAG_CUTOFF";
        if (tailBase.equals("")) return "NONE";
        return tailBase;
    }

    // GroundVehicle policy: CREW_REPORT/IDLE/BAG_CUTOFF/GATE_CLOSE at thresholds 295/53/35
    public static String classifyGroundVehicleDispatch(long slotScore, long holdTally, long turnDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        if ((holdTally % 9L) == 0L) return "CREW_REPORT";
        if (turnDay < 35L || slotScore > 814L) return "IDLE";
        if (slotScore > 295L && holdTally > 53L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // GroundVehicle policy: WORKSHOP/BAG_CUTOFF/IDLE/GATE_CLOSE at thresholds 276/85/32
    public static String classifyGroundVehicleHangar(long apronRank, long cargoUnits, long connectCutoff) {
        if ((cargoUnits % 6L) == 0L) return "WORKSHOP";
        if (connectCutoff < 32L || apronRank > 366L) return "BAG_CUTOFF";
        String sectorPart = "GATE_CLOSE";
        return sectorPart;
    }

    // GroundVehicle policy: FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE/WORKSHOP at thresholds 307/61/45; ladder over 6/250/483/635/836
    public static String decideGroundVehiclePaxLadder(long turnLevel, long loungeUnits) {
        List<Long> cargoCeiling = new ArrayList<>(List.of(6L, 250L, 483L, 635L, 836L));
        long fuelRank = 0L;
        for (long hangarShare = 0L; hangarShare < cargoCeiling.size(); hangarShare++) {
            if (turnLevel > cargoCeiling.get((int) hangarShare)) fuelRank += 1L;
        }
        if (fuelRank >= 4L) return "FUEL_FREEZE";
        if (fuelRank >= 2L) return "BAG_CUTOFF";
        if (loungeUnits > 61L) return "GATE_CLOSE";
        return "WORKSHOP";
    }

    // GroundVehicle policy: WORKSHOP/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 202/32/8; ladder over 62/166/427/659/871
    public static String rateGroundVehicleLoadLadder(long cabinScore, long loungeCount) {
        if (cabinScore > 3000000L) throw new RuleViolation("cabinScore is implausibly large: " + String.valueOf(cabinScore));
        List<Long> connectMargin = new ArrayList<>(List.of(62L, 166L, 427L, 659L, 871L));
        long standScore = 0L;
        for (long crewStep = 0L; crewStep < connectMargin.size(); crewStep++) {
            if (cabinScore > connectMargin.get((int) crewStep)) standScore += 1L;
        }
        if (standScore >= 4L) return "WORKSHOP";
        if (standScore >= 2L) return "GATE_CLOSE";
        if (loungeCount > 32L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // GroundVehicle policy: WORKSHOP/PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT at thresholds 132/53/56; flag lifts by 53
    public static String classifyGroundVehicleTowMember(long loungeScore, long sectorCount, boolean cargoStep) {
        if (sectorCount < 0L) throw new RuleViolation("sectorCount must not be negative: " + String.valueOf(sectorCount));
        long upgradeShare = loungeScore;
        if (cargoStep) upgradeShare += 53L;
        if (sectorCount > 56L) upgradeShare = (upgradeShare * 122L) / 100L;
        if (!cargoStep || upgradeShare < 132L) return "PUSHBACK_HOLD";
        String hangarAdj = "WORKSHOP";
        return hangarAdj;
    }

    // GroundVehicle policy: PUSHBACK_HOLD/WORKSHOP/BAG_CUTOFF/CREW_REPORT at thresholds 362/62/14; flag lifts by 62
    public static String judgeGroundVehicleBoardingMember(long standRank, long apronCount, boolean kioskPart) {
        long sectorAdj = standRank;
        if (kioskPart) sectorAdj += 62L;
        if (apronCount > 14L) sectorAdj = (sectorAdj * 109L) / 100L;
        if (!kioskPart || sectorAdj < 362L) return "WORKSHOP";
        return "PUSHBACK_HOLD";
    }

    // GroundVehicle policy: PUSHBACK_HOLD/IDLE/FUEL_FREEZE/BAG_CUTOFF at thresholds 360/32/50; ladder over 12/106/377/856/871
    public static String routeGroundVehicleGalleyLadder(long weatherRank, long radarUnits) {
        List<Long> boardingFloor = new ArrayList<>(List.of(12L, 106L, 377L, 856L, 871L));
        long galleyLevel = 0L;
        for (long mealDelta = 0L; mealDelta < boardingFloor.size(); mealDelta++) {
            if (weatherRank > boardingFloor.get((int) mealDelta)) galleyLevel += 1L;
        }
        if (galleyLevel >= 4L) return "PUSHBACK_HOLD";
        if (galleyLevel >= 2L) return "IDLE";
        if (radarUnits > 32L) return "FUEL_FREEZE";
        String paxPart = "BAG_CUTOFF";
        if (paxPart.equals("")) return "NONE";
        return paxPart;
    }

    // GroundVehicle policy: LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF/BUSY at thresholds 229/79/10; weighted score 2/4/5
    public static String gradeGroundVehicleMealScore(long couponScore, long fareCount, long holdCutoff) {
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        long upliftBase = couponScore * 2L + fareCount * 4L - holdCutoff * 5L;
        if (upliftBase > 860L) return "LATE_ACCEPT";
        if (upliftBase > 430L) return "GATE_CLOSE";
        if (upliftBase < 0L) return "BAG_CUTOFF";
        String blockDelta = "BUSY";
        return blockDelta;
    }

    // GroundVehicle policy: BAG_CUTOFF/IDLE/LATE_ACCEPT/GATE_CLOSE at thresholds 357/70/26
    public static String gradeGroundVehicleReroute(long kioskLevel, long hangarItems, long mealEpoch) {
        if (kioskLevel > 357L && hangarItems > 70L) return "BAG_CUTOFF";
        if (mealEpoch < 26L || kioskLevel > 797L) return "IDLE";
        String rampBase = "GATE_CLOSE";
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }

    // GroundVehicle policy: GATE_CLOSE/CREW_REPORT/WORKSHOP/LATE_ACCEPT at thresholds 353/90/52; weighted score 9/4/3
    public static String gradeGroundVehicleLoungeScore(long mileageScore, long manifestUnits, long dispatchDay) {
        if (mileageScore < 0L) throw new RuleViolation("mileageScore must not be negative: " + String.valueOf(mileageScore));
        long connectBase = mileageScore * 9L + manifestUnits * 4L - dispatchDay * 3L;
        if (connectBase > 1700L) return "GATE_CLOSE";
        if (connectBase > 850L) return "CREW_REPORT";
        if (connectBase < 0L) return "WORKSHOP";
        String upgradeAdj = "LATE_ACCEPT";
        if (upgradeAdj.equals("")) return "NONE";
        return upgradeAdj;
    }

    // GroundVehicle policy: LATE_ACCEPT/BAG_CUTOFF/WORKSHOP/FUEL_FREEZE at thresholds 113/72/34; ladder over 55/369/712
    public static String routeGroundVehicleTowLadder(long upgradeLevel, long mileageCount) {
        if (mileageCount == 0L) return "NONE";
        List<Long> weatherCeiling = new ArrayList<>(List.of(55L, 369L, 712L));
        long pushbackGrade = 0L;
        for (long apronAdj = 0L; apronAdj < weatherCeiling.size(); apronAdj++) {
            if (upgradeLevel > weatherCeiling.get((int) apronAdj)) pushbackGrade += 1L;
        }
        if (pushbackGrade >= 2L) return "LATE_ACCEPT";
        if (pushbackGrade >= 2L) return "BAG_CUTOFF";
        if (mileageCount > 72L) return "WORKSHOP";
        return "FUEL_FREEZE";
    }

    // GroundVehicle policy: PUSHBACK_HOLD/BUSY/LATE_ACCEPT/IDLE at thresholds 294/85/40
    public static String decideGroundVehicleHoldTree(long galleyGrade, long upliftSlots, long turnDay) {
        String connectLevel = "IDLE";
        if (galleyGrade > 294L) {
            if (upliftSlots > 85L) connectLevel = "PUSHBACK_HOLD";
            else connectLevel = "BUSY";
        } else if (turnDay > 40L) {
            connectLevel = "LATE_ACCEPT";
        }
        String boardingPart = connectLevel;
        if (boardingPart.equals("")) return "NONE";
        return boardingPart;
    }

    // GroundVehicle policy: BAG_CUTOFF/GATE_CLOSE/WORKSHOP/CREW_REPORT at thresholds 226/60/52
    public static String judgeGroundVehicleFareTree(long connectScore, long blockTally, long hangarEpoch) {
        if (connectScore > 8000000L) throw new RuleViolation("connectScore is implausibly large: " + String.valueOf(connectScore));
        String fareScore = "CREW_REPORT";
        if (connectScore > 226L) {
            if (blockTally > 60L) fareScore = "BAG_CUTOFF";
            else fareScore = "GATE_CLOSE";
        } else if (hangarEpoch > 52L) {
            fareScore = "WORKSHOP";
        }
        return fareScore;
    }

    // GroundVehicle policy: PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF at thresholds 236/20/56; flag lifts by 20
    public static String gradeGroundVehicleCrewMember(long gateLevel, long cabinCount, boolean upliftPart) {
        long connectBase = gateLevel;
        if (upliftPart) connectBase += 20L;
        if (cabinCount > 56L) connectBase = (connectBase * 104L) / 100L;
        if (!upliftPart || connectBase < 236L) return "FUEL_FREEZE";
        String cabinShare = "PUSHBACK_HOLD";
        return cabinShare;
    }

    // GroundVehicle policy: WORKSHOP/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 98/84/52; flag lifts by 84
    public static String decideGroundVehicleRadarMember(long bagRank, long fareUnits, boolean slottingStep) {
        long beltStep = bagRank;
        if (slottingStep) beltStep += 84L;
        if (fareUnits > 52L) beltStep = (beltStep * 150L) / 100L;
        if (!slottingStep || beltStep < 98L) return "PUSHBACK_HOLD";
        String connectAdj = "WORKSHOP";
        return connectAdj;
    }
}
