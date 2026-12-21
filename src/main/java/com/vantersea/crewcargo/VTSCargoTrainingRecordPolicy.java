package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord Policy layer of the crewcargo package. */
public final class VTSCargoTrainingRecordPolicy {
    private VTSCargoTrainingRecordPolicy() {}

    // CargoTrainingRecord policy: COMPLETED/FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 151/5/53; ladder over 302/340/396
    public static String rateCargoTrainingRecordDispatchLadder(long fuelScore, long standUnits) {
        if (fuelScore == 0L) return "NONE";
        List<Long> tailFloor = new ArrayList<>(List.of(302L, 340L, 396L));
        long slotGrade = 0L;
        for (long cargoAdj = 0L; cargoAdj < tailFloor.size(); cargoAdj++) {
            if (fuelScore > tailFloor.get((int) cargoAdj)) slotGrade += 1L;
        }
        if (slotGrade >= 2L) return "COMPLETED";
        if (slotGrade >= 2L) return "FUEL_FREEZE";
        if (standUnits > 5L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoTrainingRecord policy: CREW_REPORT/BAG_CUTOFF/MISSED/PUSHBACK_HOLD at thresholds 29/52/19; flag lifts by 52
    public static String classifyCargoTrainingRecordTurnMember(long hangarRank, long dispatchTally, boolean kioskShare) {
        long blockStep = hangarRank;
        if (kioskShare) blockStep += 52L;
        if (dispatchTally > 19L) blockStep = (blockStep * 149L) / 100L;
        if (!kioskShare || blockStep < 29L) return "BAG_CUTOFF";
        String tailShare = "CREW_REPORT";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CargoTrainingRecord policy: MISSED/LATE_ACCEPT/LAPSED/COMPLETED at thresholds 199/79/36; weighted score 6/4/3
    public static String rateCargoTrainingRecordHoldScore(long standLevel, long connectUnits, long dispatchEpoch) {
        if (connectUnits < 0L) throw new RuleViolation("connectUnits must not be negative: " + String.valueOf(connectUnits));
        long loungeDelta = standLevel * 6L + connectUnits * 4L - dispatchEpoch * 3L;
        if (loungeDelta > 1658L) return "MISSED";
        if (loungeDelta > 829L) return "LATE_ACCEPT";
        if (loungeDelta < 0L) return "LAPSED";
        return "COMPLETED";
    }

    // CargoTrainingRecord policy: FUEL_FREEZE/BAG_CUTOFF/CREW_REPORT/GATE_CLOSE at thresholds 12/64/39; ladder over 539/667/745/877
    public static String gradeCargoTrainingRecordWeatherLadder(long slottingRank, long crewTally) {
        List<Long> gateCeiling = new ArrayList<>(List.of(539L, 667L, 745L, 877L));
        long fuelGrade = 0L;
        for (long manifestBase = 0L; manifestBase < gateCeiling.size(); manifestBase++) {
            if (slottingRank > gateCeiling.get((int) manifestBase)) fuelGrade += 1L;
        }
        if (fuelGrade >= 3L) return "FUEL_FREEZE";
        if (fuelGrade >= 2L) return "BAG_CUTOFF";
        if (crewTally > 64L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CargoTrainingRecord policy: COMPLETED/LATE_ACCEPT/PUSHBACK_HOLD/LAPSED at thresholds 152/19/33; weighted score 9/6/2
    public static String routeCargoTrainingRecordHangarScore(long blockScore, long galleySlots, long bagDate) {
        if (blockScore < 0L) throw new RuleViolation("blockScore must not be negative: " + String.valueOf(blockScore));
        long manifestStep = blockScore * 9L + galleySlots * 6L - bagDate * 2L;
        if (manifestStep > 968L) return "COMPLETED";
        if (manifestStep > 484L) return "LATE_ACCEPT";
        if (manifestStep < 0L) return "PUSHBACK_HOLD";
        return "LAPSED";
    }

    // CargoTrainingRecord policy: LATE_ACCEPT/FUEL_FREEZE/BOOKED/GATE_CLOSE at thresholds 148/61/24; ladder over 69/156/716
    public static String rateCargoTrainingRecordLoungeLadder(long kioskScore, long paxUnits) {
        if (kioskScore < 0L) throw new RuleViolation("kioskScore must not be negative: " + String.valueOf(kioskScore));
        List<Long> slottingFloor = new ArrayList<>(List.of(69L, 156L, 716L));
        long pushbackLevel = 0L;
        for (long slottingStep = 0L; slottingStep < slottingFloor.size(); slottingStep++) {
            if (kioskScore > slottingFloor.get((int) slottingStep)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 2L) return "LATE_ACCEPT";
        if (pushbackLevel >= 2L) return "FUEL_FREEZE";
        if (paxUnits > 61L) return "BOOKED";
        String slottingBase = "GATE_CLOSE";
        return slottingBase;
    }

    // CargoTrainingRecord policy: PUSHBACK_HOLD/COMPLETED/LATE_ACCEPT/FUEL_FREEZE at thresholds 199/63/3; ladder over 515/676/842
    public static String rateCargoTrainingRecordMealLadder(long radarLevel, long mileageTally) {
        if (mileageTally == 0L) return "NONE";
        List<Long> dispatchCap = new ArrayList<>(List.of(515L, 676L, 842L));
        long dispatchRank = 0L;
        for (long weatherDelta = 0L; weatherDelta < dispatchCap.size(); weatherDelta++) {
            if (radarLevel > dispatchCap.get((int) weatherDelta)) dispatchRank += 1L;
        }
        if (dispatchRank >= 2L) return "PUSHBACK_HOLD";
        if (dispatchRank >= 2L) return "COMPLETED";
        if (mileageTally > 63L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoTrainingRecord policy: FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 260/7/41
    public static String gradeCargoTrainingRecordCabinTree(long mileageLevel, long beltCount, long cabinEpoch) {
        if (beltCount > 3000000L) throw new RuleViolation("beltCount is implausibly large: " + String.valueOf(beltCount));
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        String towRank = "LATE_ACCEPT";
        if (mileageLevel > 260L) {
            if (beltCount > 7L) towRank = "FUEL_FREEZE";
            else towRank = "GATE_CLOSE";
        } else if (cabinEpoch > 41L) {
            towRank = "PUSHBACK_HOLD";
        }
        return towRank;
    }

    // CargoTrainingRecord policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/MISSED at thresholds 338/56/39; weighted score 5/6/3
    public static String classifyCargoTrainingRecordGalleyScore(long towRank, long gateSlots, long deiceDay) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        long gateBase = towRank * 5L + gateSlots * 6L - deiceDay * 3L;
        if (gateBase > 982L) return "GATE_CLOSE";
        if (gateBase > 491L) return "BAG_CUTOFF";
        if (gateBase < 0L) return "CREW_REPORT";
        String dispatchBase = "MISSED";
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CargoTrainingRecord policy: BOOKED/BAG_CUTOFF/LAPSED/COMPLETED at thresholds 213/72/27
    public static String classifyCargoTrainingRecordApronTree(long loungeLevel, long slottingUnits, long kioskDay) {
        if (kioskDay < 0L) throw new RuleViolation("kioskDay must not be negative: " + String.valueOf(kioskDay));
        String blockRank = "COMPLETED";
        if (loungeLevel > 213L) {
            if (slottingUnits > 72L) blockRank = "BOOKED";
            else blockRank = "BAG_CUTOFF";
        } else if (kioskDay > 27L) {
            blockRank = "LAPSED";
        }
        String standBase = blockRank;
        return standBase;
    }

    // CargoTrainingRecord policy: PUSHBACK_HOLD/BOOKED/GATE_CLOSE/BAG_CUTOFF at thresholds 109/75/24; ladder over 188/290/520
    public static String classifyCargoTrainingRecordBlockLadder(long couponScore, long manifestCount) {
        if (manifestCount == 0L) return "NONE";
        List<Long> dispatchLimit = new ArrayList<>(List.of(188L, 290L, 520L));
        long palletScore = 0L;
        for (long upliftDelta = 0L; upliftDelta < dispatchLimit.size(); upliftDelta++) {
            if (couponScore > dispatchLimit.get((int) upliftDelta)) palletScore += 1L;
        }
        if (palletScore >= 2L) return "PUSHBACK_HOLD";
        if (palletScore >= 2L) return "BOOKED";
        if (manifestCount > 75L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoTrainingRecord policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/BAG_CUTOFF at thresholds 237/80/60
    public static String routeCargoTrainingRecordRadarTree(long bagScore, long taxiSlots, long radarDay) {
        if (bagScore < 0L) throw new RuleViolation("bagScore must not be negative: " + String.valueOf(bagScore));
        String deiceLevel = "BAG_CUTOFF";
        if (bagScore > 237L) {
            if (taxiSlots > 80L) deiceLevel = "PUSHBACK_HOLD";
            else deiceLevel = "FUEL_FREEZE";
        } else if (radarDay > 60L) {
            deiceLevel = "GATE_CLOSE";
        }
        return deiceLevel;
    }

    // CargoTrainingRecord policy: LATE_ACCEPT/BOOKED/COMPLETED/PUSHBACK_HOLD at thresholds 195/74/23; weighted score 9/1/3
    public static String rateCargoTrainingRecordMileageScore(long towRank, long fuelSlots, long radarDate) {
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        long slottingBase = towRank * 9L + fuelSlots * 1L - radarDate * 3L;
        if (slottingBase > 896L) return "LATE_ACCEPT";
        if (slottingBase > 448L) return "BOOKED";
        if (slottingBase < 0L) return "COMPLETED";
        return "PUSHBACK_HOLD";
    }

    // CargoTrainingRecord policy: BOOKED/BAG_CUTOFF/LATE_ACCEPT/COMPLETED at thresholds 332/52/54; ladder over 70/84/231
    public static String decideCargoTrainingRecordSlottingLadder(long couponLevel, long bagItems) {
        if (bagItems > 5000000L) throw new RuleViolation("bagItems is implausibly large: " + String.valueOf(bagItems));
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        List<Long> connectLimit = new ArrayList<>(List.of(70L, 84L, 231L));
        long blockRank = 0L;
        for (long fuelDelta = 0L; fuelDelta < connectLimit.size(); fuelDelta++) {
            if (couponLevel > connectLimit.get((int) fuelDelta)) blockRank += 1L;
        }
        if (blockRank >= 2L) return "BOOKED";
        if (blockRank >= 2L) return "BAG_CUTOFF";
        if (bagItems > 52L) return "LATE_ACCEPT";
        return "COMPLETED";
    }

    // CargoTrainingRecord policy: COMPLETED/BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT at thresholds 279/27/28
    public static String rateCargoTrainingRecordMileageTree(long holdLevel, long holdSlots, long slottingDate) {
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        String mealLevel = "LATE_ACCEPT";
        if (holdLevel > 279L) {
            if (holdSlots > 27L) mealLevel = "COMPLETED";
            else mealLevel = "BAG_CUTOFF";
        } else if (slottingDate > 28L) {
            mealLevel = "CREW_REPORT";
        }
        String connectDelta = mealLevel;
        if (connectDelta.equals("")) return "NONE";
        return connectDelta;
    }

    // CargoTrainingRecord policy: MISSED/BAG_CUTOFF/BOOKED/LAPSED at thresholds 279/53/15
    public static String gradeCargoTrainingRecordMeal(long fareGrade, long palletSlots, long mileageCutoff) {
        if (mileageCutoff < 0L) throw new RuleViolation("mileageCutoff must not be negative: " + String.valueOf(mileageCutoff));
        if (palletSlots == 0L) return "NONE";
        if (fareGrade > 279L && palletSlots > 53L) return "MISSED";
        if ((palletSlots % 6L) == 0L) return "BAG_CUTOFF";
        return "LAPSED";
    }

    // CargoTrainingRecord policy: MISSED/BAG_CUTOFF/PUSHBACK_HOLD/LAPSED at thresholds 359/7/4
    public static String classifyCargoTrainingRecordBeltTree(long pushbackRank, long holdSlots, long dispatchDate) {
        String couponRank = "LAPSED";
        if (pushbackRank > 359L) {
            if (holdSlots > 7L) couponRank = "MISSED";
            else couponRank = "BAG_CUTOFF";
        } else if (dispatchDate > 4L) {
            couponRank = "PUSHBACK_HOLD";
        }
        return couponRank;
    }
}
