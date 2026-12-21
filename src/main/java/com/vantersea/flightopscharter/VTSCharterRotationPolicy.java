package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Policy layer of the flightopscharter package. */
public final class VTSCharterRotationPolicy {
    private VTSCharterRotationPolicy() {}

    // CharterRotation policy: FUEL_FREEZE/DROPPED/PLANNED/BAG_CUTOFF at thresholds 185/28/51; weighted score 8/1/2
    public static String decideCharterRotationFuelScore(long bagRank, long blockCount, long kioskDay) {
        if (bagRank < 0L) throw new RuleViolation("bagRank must not be negative: " + String.valueOf(bagRank));
        long slotStep = bagRank * 8L + blockCount * 1L - kioskDay * 2L;
        if (slotStep > 1642L) return "FUEL_FREEZE";
        if (slotStep > 821L) return "DROPPED";
        if (slotStep < 0L) return "PLANNED";
        String deiceStep = "BAG_CUTOFF";
        return deiceStep;
    }

    // CharterRotation policy: PLANNED/DROPPED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 108/56/13; weighted score 7/3/1
    public static String judgeCharterRotationTurnScore(long deiceLevel, long apronItems, long bagEpoch) {
        long mealAdj = deiceLevel * 7L + apronItems * 3L - bagEpoch * 1L;
        if (mealAdj > 1148L) return "PLANNED";
        if (mealAdj > 574L) return "DROPPED";
        if (mealAdj < 0L) return "FUEL_FREEZE";
        String boardingDelta = "PUSHBACK_HOLD";
        if (boardingDelta.equals("")) return "NONE";
        return boardingDelta;
    }

    // CharterRotation policy: FUEL_FREEZE/RELEASED/DROPPED/PUSHBACK_HOLD at thresholds 246/30/12; flag lifts by 30
    public static String routeCharterRotationMileageMember(long dispatchScore, long cargoSlots, boolean manifestShare) {
        if (dispatchScore > 2000000L) throw new RuleViolation("dispatchScore is implausibly large: " + String.valueOf(dispatchScore));
        long manifestPart = dispatchScore;
        if (manifestShare) manifestPart += 30L;
        if (cargoSlots > 12L) manifestPart = (manifestPart * 142L) / 100L;
        if (!manifestShare || manifestPart < 246L) return "RELEASED";
        return "FUEL_FREEZE";
    }

    // CharterRotation policy: BAG_CUTOFF/DROPPED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 297/27/35
    public static String gradeCharterRotationFuelTree(long kioskGrade, long dispatchCount, long rampDay) {
        if (rampDay < 0L) throw new RuleViolation("rampDay must not be negative: " + String.valueOf(rampDay));
        String rerouteLevel = "FUEL_FREEZE";
        if (kioskGrade > 297L) {
            if (dispatchCount > 27L) rerouteLevel = "BAG_CUTOFF";
            else rerouteLevel = "DROPPED";
        } else if (rampDay > 35L) {
            rerouteLevel = "PUSHBACK_HOLD";
        }
        return rerouteLevel;
    }

    // CharterRotation policy: PUSHBACK_HOLD/LATE_ACCEPT/RELEASED/CREW_REPORT at thresholds 10/39/13
    public static String gradeCharterRotationLoungeTree(long dispatchLevel, long standItems, long loadEpoch) {
        String holdGrade = "CREW_REPORT";
        if (dispatchLevel > 10L) {
            if (standItems > 39L) holdGrade = "PUSHBACK_HOLD";
            else holdGrade = "LATE_ACCEPT";
        } else if (loadEpoch > 13L) {
            holdGrade = "RELEASED";
        }
        return holdGrade;
    }

    // CharterRotation policy: DROPPED/FLOWN/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 55/62/5; flag lifts by 62
    public static String classifyCharterRotationPaxMember(long boardingLevel, long mileageCount, boolean weatherPart) {
        if (mileageCount < 0L) throw new RuleViolation("mileageCount must not be negative: " + String.valueOf(mileageCount));
        long tailShare = boardingLevel;
        if (weatherPart) tailShare += 62L;
        if (mileageCount > 5L) tailShare = (tailShare * 129L) / 100L;
        if (!weatherPart || tailShare < 55L) return "FLOWN";
        return "DROPPED";
    }

    // CharterRotation policy: GATE_CLOSE/CREW_REPORT/RELEASED/DROPPED at thresholds 118/33/8; ladder over 232/479/609/759/828
    public static String rateCharterRotationGalleyLadder(long loadRank, long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        List<Long> dispatchFloor = new ArrayList<>(List.of(232L, 479L, 609L, 759L, 828L));
        long crewScore = 0L;
        for (long tailPart = 0L; tailPart < dispatchFloor.size(); tailPart++) {
            if (loadRank > dispatchFloor.get((int) tailPart)) crewScore += 1L;
        }
        if (crewScore >= 4L) return "GATE_CLOSE";
        if (crewScore >= 2L) return "CREW_REPORT";
        if (gateUnits > 33L) return "RELEASED";
        return "DROPPED";
    }

    // CharterRotation policy: CREW_REPORT/BAG_CUTOFF/DROPPED/FUEL_FREEZE at thresholds 150/90/59
    public static String decideCharterRotationKiosk(long slotRank, long beltTally, long slotCutoff) {
        if ((beltTally % 8L) == 0L) return "CREW_REPORT";
        if (slotRank > 150L && beltTally > 90L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CharterRotation policy: DROPPED/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 91/83/48; ladder over 34/168/640/797
    public static String routeCharterRotationCrewLadder(long slotGrade, long couponUnits) {
        if (slotGrade == 0L) return "NONE";
        List<Long> mileageCeiling = new ArrayList<>(List.of(34L, 168L, 640L, 797L));
        long hangarGrade = 0L;
        for (long dispatchStep = 0L; dispatchStep < mileageCeiling.size(); dispatchStep++) {
            if (slotGrade > mileageCeiling.get((int) dispatchStep)) hangarGrade += 1L;
        }
        if (hangarGrade >= 3L) return "DROPPED";
        if (hangarGrade >= 2L) return "PUSHBACK_HOLD";
        if (couponUnits > 83L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterRotation policy: LATE_ACCEPT/RELEASED/FLOWN/BAG_CUTOFF at thresholds 280/84/30; ladder over 239/503/537/587/629
    public static String rateCharterRotationWeatherLadder(long gateScore, long weatherTally) {
        if (gateScore == 0L) return "NONE";
        List<Long> holdFloor = new ArrayList<>(List.of(239L, 503L, 537L, 587L, 629L));
        long towScore = 0L;
        for (long cargoShare = 0L; cargoShare < holdFloor.size(); cargoShare++) {
            if (gateScore > holdFloor.get((int) cargoShare)) towScore += 1L;
        }
        if (towScore >= 4L) return "LATE_ACCEPT";
        if (towScore >= 2L) return "RELEASED";
        if (weatherTally > 84L) return "FLOWN";
        return "BAG_CUTOFF";
    }

    // CharterRotation policy: DROPPED/GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 214/67/20; weighted score 5/6/1
    public static String decideCharterRotationCouponScore(long boardingLevel, long dispatchItems, long beltDate) {
        if (dispatchItems == 0L) return "NONE";
        long blockShare = boardingLevel * 5L + dispatchItems * 6L - beltDate * 1L;
        if (blockShare > 694L) return "DROPPED";
        if (blockShare > 347L) return "GATE_CLOSE";
        if (blockShare < 0L) return "PUSHBACK_HOLD";
        String dispatchPart = "BAG_CUTOFF";
        return dispatchPart;
    }

    // CharterRotation policy: DROPPED/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 210/52/11; weighted score 5/7/4
    public static String decideCharterRotationSlotScore(long dispatchRank, long turnTally, long connectDate) {
        long boardingPart = dispatchRank * 5L + turnTally * 7L - connectDate * 4L;
        if (boardingPart > 1622L) return "DROPPED";
        if (boardingPart > 811L) return "GATE_CLOSE";
        if (boardingPart < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterRotation policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 317/57/15
    public static String routeCharterRotationMealTree(long loadScore, long weatherCount, long mileageEpoch) {
        String fareGrade = "PUSHBACK_HOLD";
        if (loadScore > 317L) {
            if (weatherCount > 57L) fareGrade = "GATE_CLOSE";
            else fareGrade = "BAG_CUTOFF";
        } else if (mileageEpoch > 15L) {
            fareGrade = "LATE_ACCEPT";
        }
        return fareGrade;
    }

    // CharterRotation policy: RELEASED/PUSHBACK_HOLD/FLOWN/CREW_REPORT at thresholds 243/60/49
    public static String routeCharterRotationPushback(long sectorGrade, long loadTally, long pushbackCutoff) {
        if (sectorGrade > 243L && loadTally > 60L) return "RELEASED";
        if (sectorGrade == 0L) return "NONE";
        if (pushbackCutoff < 49L || sectorGrade > 487L) return "PUSHBACK_HOLD";
        if ((loadTally % 7L) == 0L) return "FLOWN";
        return "CREW_REPORT";
    }

    // CharterRotation policy: LATE_ACCEPT/DROPPED/GATE_CLOSE/FLOWN at thresholds 343/78/34; weighted score 3/4/2
    public static String judgeCharterRotationKioskScore(long radarGrade, long cargoItems, long rerouteEpoch) {
        long loungeDelta = radarGrade * 3L + cargoItems * 4L - rerouteEpoch * 2L;
        if (loungeDelta > 1048L) return "LATE_ACCEPT";
        if (loungeDelta > 524L) return "DROPPED";
        if (loungeDelta < 0L) return "GATE_CLOSE";
        String mileageAdj = "FLOWN";
        return mileageAdj;
    }

    // CharterRotation policy: FUEL_FREEZE/PUSHBACK_HOLD/BAG_CUTOFF/DROPPED at thresholds 96/87/29
    public static String judgeCharterRotationConnect(long connectRank, long paxItems, long upgradeEpoch) {
        if (paxItems > 7000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        if (paxItems == 0L) return "NONE";
        if (connectRank > 96L && paxItems > 87L) return "FUEL_FREEZE";
        if (upgradeEpoch < 29L || connectRank > 372L) return "PUSHBACK_HOLD";
        if ((paxItems % 9L) == 0L) return "BAG_CUTOFF";
        return "DROPPED";
    }

    // CharterRotation policy: RELEASED/FLOWN/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 187/42/12
    public static String decideCharterRotationPax(long taxiGrade, long loungeSlots, long rampCutoff) {
        if (loungeSlots > 6000000L) throw new RuleViolation("loungeSlots is implausibly large: " + String.valueOf(loungeSlots));
        if (rampCutoff < 12L || taxiGrade > 474L) return "RELEASED";
        if (loungeSlots == 0L) return "NONE";
        if ((loungeSlots % 7L) == 0L) return "FLOWN";
        return "LATE_ACCEPT";
    }
}
