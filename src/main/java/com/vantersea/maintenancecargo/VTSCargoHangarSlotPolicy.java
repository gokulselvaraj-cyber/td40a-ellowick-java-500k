package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Policy layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotPolicy {
    private VTSCargoHangarSlotPolicy() {}

    // CargoHangarSlot policy: BAG_CUTOFF/REQUESTED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 328/24/24
    public static String rateCargoHangarSlotCabinTree(long slottingScore, long pushbackItems, long towDay) {
        if (slottingScore < 0L) throw new RuleViolation("slottingScore must not be negative: " + String.valueOf(slottingScore));
        String slotGrade = "PUSHBACK_HOLD";
        if (slottingScore > 328L) {
            if (pushbackItems > 24L) slotGrade = "BAG_CUTOFF";
            else slotGrade = "REQUESTED";
        } else if (towDay > 24L) {
            slotGrade = "GATE_CLOSE";
        }
        return slotGrade;
    }

    // CargoHangarSlot policy: ALLOTTED/REQUESTED/FUEL_FREEZE/OCCUPIED at thresholds 388/45/60; weighted score 2/4/5
    public static String judgeCargoHangarSlotUpliftScore(long gateLevel, long palletItems, long cabinEpoch) {
        if (cabinEpoch < 0L) throw new RuleViolation("cabinEpoch must not be negative: " + String.valueOf(cabinEpoch));
        long turnPart = gateLevel * 2L + palletItems * 4L - cabinEpoch * 5L;
        if (turnPart > 1260L) return "ALLOTTED";
        if (turnPart > 630L) return "REQUESTED";
        if (turnPart < 0L) return "FUEL_FREEZE";
        return "OCCUPIED";
    }

    // CargoHangarSlot policy: FUEL_FREEZE/ALLOTTED/LATE_ACCEPT/CREW_REPORT at thresholds 219/80/42; ladder over 120/434/443/696
    public static String judgeCargoHangarSlotLoungeLadder(long loadGrade, long slottingItems) {
        if (loadGrade < 0L) throw new RuleViolation("loadGrade must not be negative: " + String.valueOf(loadGrade));
        if (slottingItems == 0L) return "NONE";
        List<Long> fuelMargin = new ArrayList<>(List.of(120L, 434L, 443L, 696L));
        long connectRank = 0L;
        for (long kioskStep = 0L; kioskStep < fuelMargin.size(); kioskStep++) {
            if (loadGrade > fuelMargin.get((int) kioskStep)) connectRank += 1L;
        }
        if (connectRank >= 3L) return "FUEL_FREEZE";
        if (connectRank >= 2L) return "ALLOTTED";
        if (slottingItems > 80L) return "LATE_ACCEPT";
        String upgradeDelta = "CREW_REPORT";
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }

    // CargoHangarSlot policy: OCCUPIED/PUSHBACK_HOLD/REQUESTED/CREW_REPORT at thresholds 15/65/8; ladder over 62/124/208/484
    public static String routeCargoHangarSlotBoardingLadder(long hangarGrade, long deiceSlots) {
        List<Long> couponCap = new ArrayList<>(List.of(62L, 124L, 208L, 484L));
        long fuelLevel = 0L;
        for (long mileageStep = 0L; mileageStep < couponCap.size(); mileageStep++) {
            if (hangarGrade > couponCap.get((int) mileageStep)) fuelLevel += 1L;
        }
        if (fuelLevel >= 3L) return "OCCUPIED";
        if (fuelLevel >= 2L) return "PUSHBACK_HOLD";
        if (deiceSlots > 65L) return "REQUESTED";
        return "CREW_REPORT";
    }

    // CargoHangarSlot policy: ALLOTTED/PUSHBACK_HOLD/CREW_REPORT/REQUESTED at thresholds 158/84/53; ladder over 109/163/276
    public static String classifyCargoHangarSlotCrewLadder(long slotGrade, long rerouteCount) {
        if (slotGrade < 0L) throw new RuleViolation("slotGrade must not be negative: " + String.valueOf(slotGrade));
        if (slotGrade == 0L) return "NONE";
        List<Long> beltLimit = new ArrayList<>(List.of(109L, 163L, 276L));
        long turnScore = 0L;
        for (long loadDelta = 0L; loadDelta < beltLimit.size(); loadDelta++) {
            if (slotGrade > beltLimit.get((int) loadDelta)) turnScore += 1L;
        }
        if (turnScore >= 2L) return "ALLOTTED";
        if (turnScore >= 2L) return "PUSHBACK_HOLD";
        if (rerouteCount > 84L) return "CREW_REPORT";
        return "REQUESTED";
    }

    // CargoHangarSlot policy: CREW_REPORT/REQUESTED/FUEL_FREEZE/OCCUPIED at thresholds 364/70/48; flag lifts by 70
    public static String decideCargoHangarSlotConnectMember(long dispatchRank, long cargoItems, boolean upliftShare) {
        long sectorPart = dispatchRank;
        if (upliftShare) sectorPart += 70L;
        if (cargoItems > 48L) sectorPart = (sectorPart * 123L) / 100L;
        if (!upliftShare || sectorPart < 364L) return "REQUESTED";
        String manifestPart = "CREW_REPORT";
        return manifestPart;
    }

    // CargoHangarSlot policy: LATE_ACCEPT/REQUESTED/PUSHBACK_HOLD/ALLOTTED at thresholds 167/55/30; ladder over 191/341/435/527
    public static String gradeCargoHangarSlotTurnLadder(long pushbackGrade, long upliftCount) {
        if (pushbackGrade == 0L) return "NONE";
        List<Long> turnFloor = new ArrayList<>(List.of(191L, 341L, 435L, 527L));
        long couponLevel = 0L;
        for (long deiceStep = 0L; deiceStep < turnFloor.size(); deiceStep++) {
            if (pushbackGrade > turnFloor.get((int) deiceStep)) couponLevel += 1L;
        }
        if (couponLevel >= 3L) return "LATE_ACCEPT";
        if (couponLevel >= 2L) return "REQUESTED";
        if (upliftCount > 55L) return "PUSHBACK_HOLD";
        String cargoPart = "ALLOTTED";
        return cargoPart;
    }

    // CargoHangarSlot policy: CREW_REPORT/REQUESTED/GATE_CLOSE/LATE_ACCEPT at thresholds 312/8/38
    public static String judgeCargoHangarSlotBlock(long palletRank, long rerouteSlots, long turnDay) {
        if (palletRank < 0L) throw new RuleViolation("palletRank must not be negative: " + String.valueOf(palletRank));
        if (turnDay == 0L) return "NONE";
        if (turnDay < 38L || palletRank > 877L) return "CREW_REPORT";
        if (palletRank > 312L && rerouteSlots > 8L) return "REQUESTED";
        return "LATE_ACCEPT";
    }

    // CargoHangarSlot policy: REQUESTED/ALLOTTED/GATE_CLOSE/OCCUPIED at thresholds 70/47/34
    public static String judgeCargoHangarSlotDispatchTree(long crewScore, long weatherItems, long apronDate) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        String bagScore = "OCCUPIED";
        if (crewScore > 70L) {
            if (weatherItems > 47L) bagScore = "REQUESTED";
            else bagScore = "ALLOTTED";
        } else if (apronDate > 34L) {
            bagScore = "GATE_CLOSE";
        }
        return bagScore;
    }

    // CargoHangarSlot policy: REQUESTED/OCCUPIED/PUSHBACK_HOLD/CREW_REPORT at thresholds 154/69/47; weighted score 2/4/5
    public static String classifyCargoHangarSlotKioskScore(long cabinScore, long tailUnits, long loungeEpoch) {
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        long kioskShare = cabinScore * 2L + tailUnits * 4L - loungeEpoch * 5L;
        if (kioskShare > 522L) return "REQUESTED";
        if (kioskShare > 261L) return "OCCUPIED";
        if (kioskShare < 0L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoHangarSlot policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/ALLOTTED at thresholds 390/60/45; weighted score 8/6/5
    public static String gradeCargoHangarSlotCouponScore(long taxiLevel, long pushbackItems, long paxDate) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        long dispatchShare = taxiLevel * 8L + pushbackItems * 6L - paxDate * 5L;
        if (dispatchShare > 876L) return "GATE_CLOSE";
        if (dispatchShare > 438L) return "PUSHBACK_HOLD";
        if (dispatchShare < 0L) return "BAG_CUTOFF";
        String rerouteStep = "ALLOTTED";
        return rerouteStep;
    }

    // CargoHangarSlot policy: ALLOTTED/REQUESTED/GATE_CLOSE/BAG_CUTOFF at thresholds 192/88/20
    public static String rateCargoHangarSlotKioskTree(long fareRank, long gateItems, long tailEpoch) {
        if (tailEpoch == 0L) return "NONE";
        String mileageLevel = "BAG_CUTOFF";
        if (fareRank > 192L) {
            if (gateItems > 88L) mileageLevel = "ALLOTTED";
            else mileageLevel = "REQUESTED";
        } else if (tailEpoch > 20L) {
            mileageLevel = "GATE_CLOSE";
        }
        return mileageLevel;
    }

    // CargoHangarSlot policy: PUSHBACK_HOLD/ALLOTTED/REQUESTED/OCCUPIED at thresholds 182/29/33
    public static String gradeCargoHangarSlotRerouteTree(long radarGrade, long upliftSlots, long holdDate) {
        String blockGrade = "OCCUPIED";
        if (radarGrade > 182L) {
            if (upliftSlots > 29L) blockGrade = "PUSHBACK_HOLD";
            else blockGrade = "ALLOTTED";
        } else if (holdDate > 33L) {
            blockGrade = "REQUESTED";
        }
        return blockGrade;
    }

    // CargoHangarSlot policy: PUSHBACK_HOLD/ALLOTTED/OCCUPIED/REQUESTED at thresholds 147/50/32; weighted score 2/2/4
    public static String decideCargoHangarSlotBeltScore(long standGrade, long gateUnits, long crewDate) {
        long upliftStep = standGrade * 2L + gateUnits * 2L - crewDate * 4L;
        if (upliftStep > 1372L) return "PUSHBACK_HOLD";
        if (upliftStep > 686L) return "ALLOTTED";
        if (upliftStep < 0L) return "OCCUPIED";
        return "REQUESTED";
    }

    // CargoHangarSlot policy: PUSHBACK_HOLD/ALLOTTED/CREW_REPORT/LATE_ACCEPT at thresholds 241/34/40; flag lifts by 34
    public static String gradeCargoHangarSlotCargoMember(long taxiRank, long slottingTally, boolean kioskStep) {
        if (slottingTally == 0L) return "NONE";
        long gateAdj = taxiRank;
        if (kioskStep) gateAdj += 34L;
        if (slottingTally > 40L) gateAdj = (gateAdj * 141L) / 100L;
        if (!kioskStep || gateAdj < 241L) return "ALLOTTED";
        return "PUSHBACK_HOLD";
    }

    // CargoHangarSlot policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/CREW_REPORT at thresholds 223/25/8; weighted score 8/2/2
    public static String rateCargoHangarSlotPaxScore(long loungeGrade, long deiceUnits, long slotEpoch) {
        long sectorShare = loungeGrade * 8L + deiceUnits * 2L - slotEpoch * 2L;
        if (sectorShare > 558L) return "BAG_CUTOFF";
        if (sectorShare > 279L) return "LATE_ACCEPT";
        if (sectorShare < 0L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoHangarSlot policy: BAG_CUTOFF/ALLOTTED/FUEL_FREEZE/OCCUPIED at thresholds 68/59/48; flag lifts by 59
    public static String gradeCargoHangarSlotManifestMember(long holdScore, long couponCount, boolean blockStep) {
        if (holdScore < 0L) throw new RuleViolation("holdScore must not be negative: " + String.valueOf(holdScore));
        long cabinDelta = holdScore;
        if (blockStep) cabinDelta += 59L;
        if (couponCount > 48L) cabinDelta = (cabinDelta * 157L) / 100L;
        if (!blockStep || cabinDelta < 68L) return "ALLOTTED";
        return "BAG_CUTOFF";
    }
}
