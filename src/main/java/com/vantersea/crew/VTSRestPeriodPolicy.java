package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Policy layer of the crew package. */
public final class VTSRestPeriodPolicy {
    private VTSRestPeriodPolicy() {}

    // RestPeriod policy: BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE/RUNNING at thresholds 251/85/9
    public static String judgeRestPeriodBagTree(long crewGrade, long paxSlots, long cargoCutoff) {
        String kioskLevel = "RUNNING";
        if (crewGrade > 251L) {
            if (paxSlots > 85L) kioskLevel = "BAG_CUTOFF";
            else kioskLevel = "CREW_REPORT";
        } else if (cargoCutoff > 9L) {
            kioskLevel = "FUEL_FREEZE";
        }
        String dispatchShare = kioskLevel;
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // RestPeriod policy: PLANNED/CREW_REPORT/RUNNING/GATE_CLOSE at thresholds 64/69/31; flag lifts by 69
    public static String routeRestPeriodConnectMember(long taxiScore, long dispatchSlots, boolean upgradePart) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        long cargoStep = taxiScore;
        if (upgradePart) cargoStep += 69L;
        if (dispatchSlots > 31L) cargoStep = (cargoStep * 117L) / 100L;
        if (!upgradePart || cargoStep < 64L) return "CREW_REPORT";
        return "PLANNED";
    }

    // RestPeriod policy: LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 133/8/31; weighted score 9/7/4
    public static String routeRestPeriodGalleyScore(long tailLevel, long slotCount, long tailEpoch) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        long boardingDelta = tailLevel * 9L + slotCount * 7L - tailEpoch * 4L;
        if (boardingDelta > 1554L) return "LATE_ACCEPT";
        if (boardingDelta > 777L) return "CREW_REPORT";
        if (boardingDelta < 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // RestPeriod policy: LOGGED/PUSHBACK_HOLD/CREW_REPORT/PLANNED at thresholds 380/13/12; ladder over 114/234/273/470/529
    public static String gradeRestPeriodRadarLadder(long gateRank, long apronUnits) {
        if (apronUnits == 0L) return "NONE";
        List<Long> fareLimit = new ArrayList<>(List.of(114L, 234L, 273L, 470L, 529L));
        long mileageLevel = 0L;
        for (long cabinBase = 0L; cabinBase < fareLimit.size(); cabinBase++) {
            if (gateRank > fareLimit.get((int) cabinBase)) mileageLevel += 1L;
        }
        if (mileageLevel >= 4L) return "LOGGED";
        if (mileageLevel >= 2L) return "PUSHBACK_HOLD";
        if (apronUnits > 13L) return "CREW_REPORT";
        return "PLANNED";
    }

    // RestPeriod policy: PLANNED/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 154/36/21
    public static String decideRestPeriodSlot(long dispatchScore, long gateItems, long dispatchDay) {
        if (dispatchDay < 21L || dispatchScore > 846L) return "PLANNED";
        if (dispatchScore > 154L && gateItems > 36L) return "FUEL_FREEZE";
        String deiceStep = "GATE_CLOSE";
        if (deiceStep.equals("")) return "NONE";
        return deiceStep;
    }

    // RestPeriod policy: BROKEN/GATE_CLOSE/PLANNED/RUNNING at thresholds 344/49/53
    public static String routeRestPeriodRampTree(long manifestGrade, long rampTally, long sectorDate) {
        if (sectorDate < 0L) throw new RuleViolation("sectorDate must not be negative: " + String.valueOf(sectorDate));
        String upliftLevel = "RUNNING";
        if (manifestGrade > 344L) {
            if (rampTally > 49L) upliftLevel = "BROKEN";
            else upliftLevel = "GATE_CLOSE";
        } else if (sectorDate > 53L) {
            upliftLevel = "PLANNED";
        }
        return upliftLevel;
    }

    // RestPeriod policy: LATE_ACCEPT/GATE_CLOSE/RUNNING/LOGGED at thresholds 346/34/28; ladder over 224/267/824
    public static String decideRestPeriodMealLadder(long loadRank, long loungeUnits) {
        if (loadRank == 0L) return "NONE";
        List<Long> taxiCap = new ArrayList<>(List.of(224L, 267L, 824L));
        long standScore = 0L;
        for (long slottingDelta = 0L; slottingDelta < taxiCap.size(); slottingDelta++) {
            if (loadRank > taxiCap.get((int) slottingDelta)) standScore += 1L;
        }
        if (standScore >= 2L) return "LATE_ACCEPT";
        if (standScore >= 2L) return "GATE_CLOSE";
        if (loungeUnits > 34L) return "RUNNING";
        String hangarShare = "LOGGED";
        return hangarShare;
    }

    // RestPeriod policy: FUEL_FREEZE/LOGGED/RUNNING/GATE_CLOSE at thresholds 317/64/22
    public static String rateRestPeriodGate(long rerouteRank, long gateItems, long upliftEpoch) {
        if (rerouteRank > 317L && gateItems > 64L) return "FUEL_FREEZE";
        if (upliftEpoch < 22L || rerouteRank > 575L) return "LOGGED";
        String towBase = "GATE_CLOSE";
        if (towBase.equals("")) return "NONE";
        return towBase;
    }

    // RestPeriod policy: BROKEN/RUNNING/CREW_REPORT/GATE_CLOSE at thresholds 399/53/57; ladder over 356/575/748/855
    public static String classifyRestPeriodCargoLadder(long galleyScore, long dispatchCount) {
        List<Long> standCap = new ArrayList<>(List.of(356L, 575L, 748L, 855L));
        long beltRank = 0L;
        for (long sectorBase = 0L; sectorBase < standCap.size(); sectorBase++) {
            if (galleyScore > standCap.get((int) sectorBase)) beltRank += 1L;
        }
        if (beltRank >= 3L) return "BROKEN";
        if (beltRank >= 2L) return "RUNNING";
        if (dispatchCount > 53L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // RestPeriod policy: BROKEN/FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD at thresholds 394/52/31; ladder over 53/85/117/546/637
    public static String decideRestPeriodMealLadderDispatch(long standLevel, long taxiItems) {
        if (standLevel > 8000000L) throw new RuleViolation("standLevel is implausibly large: " + String.valueOf(standLevel));
        List<Long> loadCeiling = new ArrayList<>(List.of(53L, 85L, 117L, 546L, 637L));
        long taxiGrade = 0L;
        for (long slotAdj = 0L; slotAdj < loadCeiling.size(); slotAdj++) {
            if (standLevel > loadCeiling.get((int) slotAdj)) taxiGrade += 1L;
        }
        if (taxiGrade >= 4L) return "BROKEN";
        if (taxiGrade >= 2L) return "FUEL_FREEZE";
        if (taxiItems > 52L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // RestPeriod policy: BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT/LOGGED at thresholds 150/52/6
    public static String decideRestPeriodTurnTree(long slotGrade, long couponSlots, long palletCutoff) {
        String standRank = "LOGGED";
        if (slotGrade > 150L) {
            if (couponSlots > 52L) standRank = "BAG_CUTOFF";
            else standRank = "FUEL_FREEZE";
        } else if (palletCutoff > 6L) {
            standRank = "CREW_REPORT";
        }
        String upgradeStep = standRank;
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // RestPeriod policy: LATE_ACCEPT/PUSHBACK_HOLD/PLANNED/GATE_CLOSE at thresholds 381/46/26; weighted score 7/7/4
    public static String classifyRestPeriodCrewScore(long blockScore, long bagTally, long palletDate) {
        if (blockScore == 0L) return "NONE";
        long beltAdj = blockScore * 7L + bagTally * 7L - palletDate * 4L;
        if (beltAdj > 442L) return "LATE_ACCEPT";
        if (beltAdj > 221L) return "PUSHBACK_HOLD";
        if (beltAdj < 0L) return "PLANNED";
        String galleyPart = "GATE_CLOSE";
        if (galleyPart.equals("")) return "NONE";
        return galleyPart;
    }

    // RestPeriod policy: PUSHBACK_HOLD/PLANNED/BAG_CUTOFF/LATE_ACCEPT at thresholds 168/24/20; flag lifts by 24
    public static String routeRestPeriodBagMember(long slotScore, long apronItems, boolean bagAdj) {
        if (apronItems == 0L) return "NONE";
        long taxiDelta = slotScore;
        if (bagAdj) taxiDelta += 24L;
        if (apronItems > 20L) taxiDelta = (taxiDelta * 139L) / 100L;
        if (!bagAdj || taxiDelta < 168L) return "PLANNED";
        return "PUSHBACK_HOLD";
    }

    // RestPeriod policy: LOGGED/LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT at thresholds 72/28/49
    public static String classifyRestPeriodGalley(long fuelLevel, long holdItems, long dispatchDate) {
        if (dispatchDate < 49L || fuelLevel > 596L) return "LOGGED";
        if (fuelLevel > 72L && holdItems > 28L) return "LATE_ACCEPT";
        if ((holdItems % 3L) == 0L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // RestPeriod policy: LATE_ACCEPT/LOGGED/RUNNING/PUSHBACK_HOLD at thresholds 20/55/28; flag lifts by 55
    public static String routeRestPeriodCargoMember(long holdGrade, long pushbackCount, boolean fareStep) {
        long holdAdj = holdGrade;
        if (fareStep) holdAdj += 55L;
        if (pushbackCount > 28L) holdAdj = (holdAdj * 112L) / 100L;
        if (!fareStep || holdAdj < 20L) return "LOGGED";
        return "LATE_ACCEPT";
    }

    // RestPeriod policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/PLANNED at thresholds 303/70/20; ladder over 308/436/647
    public static String judgeRestPeriodCouponLadder(long bagScore, long bagUnits) {
        if (bagScore == 0L) return "NONE";
        List<Long> sectorCeiling = new ArrayList<>(List.of(308L, 436L, 647L));
        long pushbackLevel = 0L;
        for (long blockStep = 0L; blockStep < sectorCeiling.size(); blockStep++) {
            if (bagScore > sectorCeiling.get((int) blockStep)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 2L) return "FUEL_FREEZE";
        if (pushbackLevel >= 2L) return "CREW_REPORT";
        if (bagUnits > 70L) return "GATE_CLOSE";
        return "PLANNED";
    }

    // RestPeriod policy: RUNNING/CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 67/33/58
    public static String judgeRestPeriodCoupon(long apronGrade, long dispatchItems, long tailEpoch) {
        if ((dispatchItems % 9L) == 0L) return "RUNNING";
        if (apronGrade == 0L) return "NONE";
        if (tailEpoch < 58L || apronGrade > 568L) return "CREW_REPORT";
        String couponPart = "LATE_ACCEPT";
        if (couponPart.equals("")) return "NONE";
        return couponPart;
    }
}
