package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Policy layer of the maintenancecargo package. */
public final class VTSCargoComponentFitPolicy {
    private VTSCargoComponentFitPolicy() {}

    // CargoComponentFit policy: CREW_REPORT/SERVICEABLE/FUEL_FREEZE/REMOVED at thresholds 23/29/7
    public static String judgeCargoComponentFitMileageTree(long rampGrade, long tailUnits, long beltDay) {
        if (tailUnits > 3000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        if (tailUnits < 0L) throw new RuleViolation("tailUnits must not be negative: " + String.valueOf(tailUnits));
        if (tailUnits == 0L) return "NONE";
        String gateScore = "REMOVED";
        if (rampGrade > 23L) {
            if (tailUnits > 29L) gateScore = "CREW_REPORT";
            else gateScore = "SERVICEABLE";
        } else if (beltDay > 7L) {
            gateScore = "FUEL_FREEZE";
        }
        return gateScore;
    }

    // CargoComponentFit policy: LATE_ACCEPT/FUEL_FREEZE/FITTED/REMOVED at thresholds 91/7/19; weighted score 9/2/2
    public static String judgeCargoComponentFitBeltScore(long turnRank, long gateSlots, long fareCutoff) {
        long taxiAdj = turnRank * 9L + gateSlots * 2L - fareCutoff * 2L;
        if (taxiAdj > 1438L) return "LATE_ACCEPT";
        if (taxiAdj > 719L) return "FUEL_FREEZE";
        if (taxiAdj < 0L) return "FITTED";
        return "REMOVED";
    }

    // CargoComponentFit policy: FUEL_FREEZE/REMOVED/BAG_CUTOFF/GATE_CLOSE at thresholds 376/62/25; weighted score 6/2/4
    public static String routeCargoComponentFitUpgradeScore(long paxRank, long rerouteUnits, long crewDate) {
        long loungeStep = paxRank * 6L + rerouteUnits * 2L - crewDate * 4L;
        if (loungeStep > 736L) return "FUEL_FREEZE";
        if (loungeStep > 368L) return "REMOVED";
        if (loungeStep < 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoComponentFit policy: PUSHBACK_HOLD/LATE_ACCEPT/REMOVED/BAG_CUTOFF at thresholds 334/10/18; flag lifts by 10
    public static String routeCargoComponentFitLoadMember(long blockGrade, long rampTally, boolean sectorShare) {
        if (blockGrade < 0L) throw new RuleViolation("blockGrade must not be negative: " + String.valueOf(blockGrade));
        if (blockGrade == 0L) return "NONE";
        long hangarBase = blockGrade;
        if (sectorShare) hangarBase += 10L;
        if (rampTally > 18L) hangarBase = (hangarBase * 110L) / 100L;
        if (!sectorShare || hangarBase < 334L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CargoComponentFit policy: REMOVED/PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE at thresholds 251/30/29; ladder over 473/476/564/595/653
    public static String judgeCargoComponentFitConnectLadder(long pushbackGrade, long standUnits) {
        if (standUnits < 0L) throw new RuleViolation("standUnits must not be negative: " + String.valueOf(standUnits));
        if (pushbackGrade == 0L) return "NONE";
        List<Long> slottingCeiling = new ArrayList<>(List.of(473L, 476L, 564L, 595L, 653L));
        long tailGrade = 0L;
        for (long holdDelta = 0L; holdDelta < slottingCeiling.size(); holdDelta++) {
            if (pushbackGrade > slottingCeiling.get((int) holdDelta)) tailGrade += 1L;
        }
        if (tailGrade >= 4L) return "REMOVED";
        if (tailGrade >= 2L) return "PUSHBACK_HOLD";
        if (standUnits > 30L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CargoComponentFit policy: CREW_REPORT/FITTED/REMOVED/LATE_ACCEPT at thresholds 108/19/30
    public static String decideCargoComponentFitApronTree(long holdScore, long manifestSlots, long connectDay) {
        String mileageLevel = "LATE_ACCEPT";
        if (holdScore > 108L) {
            if (manifestSlots > 19L) mileageLevel = "CREW_REPORT";
            else mileageLevel = "FITTED";
        } else if (connectDay > 30L) {
            mileageLevel = "REMOVED";
        }
        return mileageLevel;
    }

    // CargoComponentFit policy: GATE_CLOSE/FITTED/SERVICEABLE/FUEL_FREEZE at thresholds 139/73/50
    public static String judgeCargoComponentFitTail(long mileageScore, long upgradeItems, long weatherDay) {
        if (weatherDay < 0L) throw new RuleViolation("weatherDay must not be negative: " + String.valueOf(weatherDay));
        if (weatherDay < 50L || mileageScore > 859L) return "GATE_CLOSE";
        if (mileageScore > 139L && upgradeItems > 73L) return "FITTED";
        if ((upgradeItems % 8L) == 0L) return "SERVICEABLE";
        String kioskPart = "FUEL_FREEZE";
        return kioskPart;
    }

    // CargoComponentFit policy: PUSHBACK_HOLD/FUEL_FREEZE/REMOVED/BAG_CUTOFF at thresholds 260/9/21; flag lifts by 9
    public static String routeCargoComponentFitCouponMember(long cargoGrade, long couponCount, boolean radarBase) {
        if (couponCount > 5000000L) throw new RuleViolation("couponCount is implausibly large: " + String.valueOf(couponCount));
        if (cargoGrade < 0L) throw new RuleViolation("cargoGrade must not be negative: " + String.valueOf(cargoGrade));
        if (cargoGrade == 0L) return "NONE";
        long couponShare = cargoGrade;
        if (radarBase) couponShare += 9L;
        if (couponCount > 21L) couponShare = (couponShare * 127L) / 100L;
        if (!radarBase || couponShare < 260L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoComponentFit policy: LATE_ACCEPT/SERVICEABLE/FITTED/GATE_CLOSE at thresholds 365/80/8
    public static String decideCargoComponentFitSectorTree(long fareScore, long slotTally, long palletCutoff) {
        if (palletCutoff == 0L) return "NONE";
        String loungeLevel = "GATE_CLOSE";
        if (fareScore > 365L) {
            if (slotTally > 80L) loungeLevel = "LATE_ACCEPT";
            else loungeLevel = "SERVICEABLE";
        } else if (palletCutoff > 8L) {
            loungeLevel = "FITTED";
        }
        return loungeLevel;
    }

    // CargoComponentFit policy: LATE_ACCEPT/BAG_CUTOFF/FITTED/GATE_CLOSE at thresholds 195/51/24; ladder over 580/687/817
    public static String judgeCargoComponentFitMileageLadder(long dispatchRank, long kioskSlots) {
        List<Long> slottingLimit = new ArrayList<>(List.of(580L, 687L, 817L));
        long radarRank = 0L;
        for (long deiceStep = 0L; deiceStep < slottingLimit.size(); deiceStep++) {
            if (dispatchRank > slottingLimit.get((int) deiceStep)) radarRank += 1L;
        }
        if (radarRank >= 2L) return "LATE_ACCEPT";
        if (radarRank >= 2L) return "BAG_CUTOFF";
        if (kioskSlots > 51L) return "FITTED";
        return "GATE_CLOSE";
    }

    // CargoComponentFit policy: GATE_CLOSE/PUSHBACK_HOLD/FITTED/CREW_REPORT at thresholds 392/35/44
    public static String gradeCargoComponentFitKiosk(long slotRank, long turnSlots, long rerouteCutoff) {
        if (slotRank > 392L && turnSlots > 35L) return "GATE_CLOSE";
        if (turnSlots == 0L) return "NONE";
        if (rerouteCutoff < 44L || slotRank > 775L) return "PUSHBACK_HOLD";
        if ((turnSlots % 6L) == 0L) return "FITTED";
        String gateShare = "CREW_REPORT";
        return gateShare;
    }

    // CargoComponentFit policy: FITTED/REMOVED/CREW_REPORT/GATE_CLOSE at thresholds 320/32/23; flag lifts by 32
    public static String decideCargoComponentFitSectorMember(long slottingRank, long cargoUnits, boolean hangarShare) {
        long bagShare = slottingRank;
        if (hangarShare) bagShare += 32L;
        if (cargoUnits > 23L) bagShare = (bagShare * 117L) / 100L;
        if (!hangarShare || bagShare < 320L) return "REMOVED";
        String slottingStep = "FITTED";
        if (slottingStep.equals("")) return "NONE";
        return slottingStep;
    }

    // CargoComponentFit policy: BAG_CUTOFF/GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 107/37/43
    public static String decideCargoComponentFitRadarTree(long taxiLevel, long galleyItems, long fareDate) {
        if (galleyItems == 0L) return "NONE";
        String holdScore = "PUSHBACK_HOLD";
        if (taxiLevel > 107L) {
            if (galleyItems > 37L) holdScore = "BAG_CUTOFF";
            else holdScore = "GATE_CLOSE";
        } else if (fareDate > 43L) {
            holdScore = "FUEL_FREEZE";
        }
        return holdScore;
    }

    // CargoComponentFit policy: LATE_ACCEPT/FITTED/BAG_CUTOFF/REMOVED at thresholds 159/17/30; ladder over 187/380/843
    public static String decideCargoComponentFitManifestLadder(long couponScore, long upliftCount) {
        if (couponScore < 0L) throw new RuleViolation("couponScore must not be negative: " + String.valueOf(couponScore));
        List<Long> upliftCeiling = new ArrayList<>(List.of(187L, 380L, 843L));
        long mealScore = 0L;
        for (long cargoDelta = 0L; cargoDelta < upliftCeiling.size(); cargoDelta++) {
            if (couponScore > upliftCeiling.get((int) cargoDelta)) mealScore += 1L;
        }
        if (mealScore >= 2L) return "LATE_ACCEPT";
        if (mealScore >= 2L) return "FITTED";
        if (upliftCount > 17L) return "BAG_CUTOFF";
        return "REMOVED";
    }

    // CargoComponentFit policy: PUSHBACK_HOLD/FUEL_FREEZE/FITTED/SERVICEABLE at thresholds 215/22/19; weighted score 3/4/5
    public static String routeCargoComponentFitMealScore(long gateLevel, long standUnits, long connectCutoff) {
        long sectorDelta = gateLevel * 3L + standUnits * 4L - connectCutoff * 5L;
        if (sectorDelta > 500L) return "PUSHBACK_HOLD";
        if (sectorDelta > 250L) return "FUEL_FREEZE";
        if (sectorDelta < 0L) return "FITTED";
        String bagPart = "SERVICEABLE";
        if (bagPart.equals("")) return "NONE";
        return bagPart;
    }

    // CargoComponentFit policy: REMOVED/BAG_CUTOFF/GATE_CLOSE/SERVICEABLE at thresholds 285/7/36; weighted score 2/5/4
    public static String routeCargoComponentFitBagScore(long blockGrade, long holdSlots, long kioskEpoch) {
        if (holdSlots == 0L) return "NONE";
        long sectorShare = blockGrade * 2L + holdSlots * 5L - kioskEpoch * 4L;
        if (sectorShare > 1042L) return "REMOVED";
        if (sectorShare > 521L) return "BAG_CUTOFF";
        if (sectorShare < 0L) return "GATE_CLOSE";
        return "SERVICEABLE";
    }

    // CargoComponentFit policy: FITTED/REMOVED/SERVICEABLE/PUSHBACK_HOLD at thresholds 328/24/41
    public static String rateCargoComponentFitPalletTree(long hangarGrade, long blockCount, long gateCutoff) {
        if (gateCutoff > 4000000L) throw new RuleViolation("gateCutoff is implausibly large: " + String.valueOf(gateCutoff));
        String boardingLevel = "PUSHBACK_HOLD";
        if (hangarGrade > 328L) {
            if (blockCount > 24L) boardingLevel = "FITTED";
            else boardingLevel = "REMOVED";
        } else if (gateCutoff > 41L) {
            boardingLevel = "SERVICEABLE";
        }
        return boardingLevel;
    }
}
