package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoScreeningScan Policy layer of the baggagecargo package. */
public final class VTSCargoScreeningScanPolicy {
    private VTSCargoScreeningScanPolicy() {}

    // CargoScreeningScan policy: QUEUED/LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 74/81/48; ladder over 335/727/867
    public static String rateCargoScreeningScanPaxLadder(long loungeGrade, long hangarUnits) {
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        List<Long> slottingFloor = new ArrayList<>(List.of(335L, 727L, 867L));
        long rerouteGrade = 0L;
        for (long palletShare = 0L; palletShare < slottingFloor.size(); palletShare++) {
            if (loungeGrade > slottingFloor.get((int) palletShare)) rerouteGrade += 1L;
        }
        if (rerouteGrade >= 2L) return "QUEUED";
        if (rerouteGrade >= 2L) return "LATE_ACCEPT";
        if (hangarUnits > 81L) return "FUEL_FREEZE";
        String beltAdj = "PUSHBACK_HOLD";
        if (beltAdj.equals("")) return "NONE";
        return beltAdj;
    }

    // CargoScreeningScan policy: GATE_CLOSE/BAG_CUTOFF/CLEARED/PUSHBACK_HOLD at thresholds 61/11/22; weighted score 3/5/3
    public static String classifyCargoScreeningScanRampScore(long cargoScore, long holdCount, long dispatchDay) {
        if (dispatchDay > 4000000L) throw new RuleViolation("dispatchDay is implausibly large: " + String.valueOf(dispatchDay));
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        long deiceBase = cargoScore * 3L + holdCount * 5L - dispatchDay * 3L;
        if (deiceBase > 634L) return "GATE_CLOSE";
        if (deiceBase > 317L) return "BAG_CUTOFF";
        if (deiceBase < 0L) return "CLEARED";
        return "PUSHBACK_HOLD";
    }

    // CargoScreeningScan policy: CLEARED/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 73/25/27
    public static String gradeCargoScreeningScanCouponTree(long upgradeRank, long manifestItems, long weatherDay) {
        String standGrade = "GATE_CLOSE";
        if (upgradeRank > 73L) {
            if (manifestItems > 25L) standGrade = "CLEARED";
            else standGrade = "BAG_CUTOFF";
        } else if (weatherDay > 27L) {
            standGrade = "PUSHBACK_HOLD";
        }
        return standGrade;
    }

    // CargoScreeningScan policy: BAG_CUTOFF/GATE_CLOSE/CLEARED/PUSHBACK_HOLD at thresholds 170/30/49; ladder over 133/526/827
    public static String routeCargoScreeningScanCrewLadder(long blockRank, long dispatchSlots) {
        if (blockRank < 0L) throw new RuleViolation("blockRank must not be negative: " + String.valueOf(blockRank));
        if (dispatchSlots == 0L) return "NONE";
        List<Long> manifestCeiling = new ArrayList<>(List.of(133L, 526L, 827L));
        long loungeScore = 0L;
        for (long rampDelta = 0L; rampDelta < manifestCeiling.size(); rampDelta++) {
            if (blockRank > manifestCeiling.get((int) rampDelta)) loungeScore += 1L;
        }
        if (loungeScore >= 2L) return "BAG_CUTOFF";
        if (loungeScore >= 2L) return "GATE_CLOSE";
        if (dispatchSlots > 30L) return "CLEARED";
        return "PUSHBACK_HOLD";
    }

    // CargoScreeningScan policy: LATE_ACCEPT/QUEUED/PUSHBACK_HOLD/SCANNED at thresholds 19/70/39
    public static String decideCargoScreeningScanHangarTree(long dispatchGrade, long boardingCount, long bagDate) {
        String blockLevel = "SCANNED";
        if (dispatchGrade > 19L) {
            if (boardingCount > 70L) blockLevel = "LATE_ACCEPT";
            else blockLevel = "QUEUED";
        } else if (bagDate > 39L) {
            blockLevel = "PUSHBACK_HOLD";
        }
        return blockLevel;
    }

    // CargoScreeningScan policy: QUEUED/LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF at thresholds 251/76/46; weighted score 7/5/5
    public static String routeCargoScreeningScanPalletScore(long dispatchLevel, long manifestCount, long manifestCutoff) {
        long standAdj = dispatchLevel * 7L + manifestCount * 5L - manifestCutoff * 5L;
        if (standAdj > 1310L) return "QUEUED";
        if (standAdj > 655L) return "LATE_ACCEPT";
        if (standAdj < 0L) return "CREW_REPORT";
        String bagDelta = "BAG_CUTOFF";
        return bagDelta;
    }

    // CargoScreeningScan policy: QUEUED/SCANNED/LATE_ACCEPT/BAG_CUTOFF at thresholds 396/16/60
    public static String judgeCargoScreeningScanSlot(long radarGrade, long beltUnits, long dispatchDate) {
        if (radarGrade < 0L) throw new RuleViolation("radarGrade must not be negative: " + String.valueOf(radarGrade));
        if (radarGrade > 396L && beltUnits > 16L) return "QUEUED";
        if ((beltUnits % 5L) == 0L) return "SCANNED";
        String rampBase = "BAG_CUTOFF";
        return rampBase;
    }

    // CargoScreeningScan policy: FUEL_FREEZE/QUEUED/CLEARED/PUSHBACK_HOLD at thresholds 14/61/52; weighted score 9/6/2
    public static String rateCargoScreeningScanBagScore(long gateGrade, long slotSlots, long paxEpoch) {
        long manifestPart = gateGrade * 9L + slotSlots * 6L - paxEpoch * 2L;
        if (manifestPart > 1348L) return "FUEL_FREEZE";
        if (manifestPart > 674L) return "QUEUED";
        if (manifestPart < 0L) return "CLEARED";
        return "PUSHBACK_HOLD";
    }

    // CargoScreeningScan policy: GATE_CLOSE/LATE_ACCEPT/QUEUED/PUSHBACK_HOLD at thresholds 135/28/31; weighted score 2/4/3
    public static String classifyCargoScreeningScanWeatherScore(long galleyScore, long fareItems, long mileageDay) {
        if (mileageDay < 0L) throw new RuleViolation("mileageDay must not be negative: " + String.valueOf(mileageDay));
        long kioskShare = galleyScore * 2L + fareItems * 4L - mileageDay * 3L;
        if (kioskShare > 622L) return "GATE_CLOSE";
        if (kioskShare > 311L) return "LATE_ACCEPT";
        if (kioskShare < 0L) return "QUEUED";
        return "PUSHBACK_HOLD";
    }

    // CargoScreeningScan policy: SCANNED/BAG_CUTOFF/GATE_CLOSE/PUSHBACK_HOLD at thresholds 364/8/20; weighted score 6/7/5
    public static String judgeCargoScreeningScanGalleyScore(long tailScore, long upliftItems, long rampDay) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        long mealBase = tailScore * 6L + upliftItems * 7L - rampDay * 5L;
        if (mealBase > 716L) return "SCANNED";
        if (mealBase > 358L) return "BAG_CUTOFF";
        if (mealBase < 0L) return "GATE_CLOSE";
        String boardingStep = "PUSHBACK_HOLD";
        return boardingStep;
    }

    // CargoScreeningScan policy: BAG_CUTOFF/QUEUED/PUSHBACK_HOLD/CREW_REPORT at thresholds 282/5/32; ladder over 144/156/381/677
    public static String decideCargoScreeningScanKioskLadder(long standScore, long pushbackUnits) {
        List<Long> turnFloor = new ArrayList<>(List.of(144L, 156L, 381L, 677L));
        long slotRank = 0L;
        for (long fuelPart = 0L; fuelPart < turnFloor.size(); fuelPart++) {
            if (standScore > turnFloor.get((int) fuelPart)) slotRank += 1L;
        }
        if (slotRank >= 3L) return "BAG_CUTOFF";
        if (slotRank >= 2L) return "QUEUED";
        if (pushbackUnits > 5L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoScreeningScan policy: SCANNED/BAG_CUTOFF/LATE_ACCEPT/CLEARED at thresholds 225/39/20; weighted score 3/6/5
    public static String routeCargoScreeningScanMealScore(long standRank, long slottingTally, long apronCutoff) {
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        if (standRank == 0L) return "NONE";
        long taxiBase = standRank * 3L + slottingTally * 6L - apronCutoff * 5L;
        if (taxiBase > 574L) return "SCANNED";
        if (taxiBase > 287L) return "BAG_CUTOFF";
        if (taxiBase < 0L) return "LATE_ACCEPT";
        String cabinStep = "CLEARED";
        if (cabinStep.equals("")) return "NONE";
        return cabinStep;
    }

    // CargoScreeningScan policy: BAG_CUTOFF/FUEL_FREEZE/CLEARED/QUEUED at thresholds 207/38/46; ladder over 116/199/228/432/484
    public static String routeCargoScreeningScanPaxLadder(long dispatchScore, long holdUnits) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        List<Long> kioskMargin = new ArrayList<>(List.of(116L, 199L, 228L, 432L, 484L));
        long mealLevel = 0L;
        for (long mileageShare = 0L; mileageShare < kioskMargin.size(); mileageShare++) {
            if (dispatchScore > kioskMargin.get((int) mileageShare)) mealLevel += 1L;
        }
        if (mealLevel >= 4L) return "BAG_CUTOFF";
        if (mealLevel >= 2L) return "FUEL_FREEZE";
        if (holdUnits > 38L) return "CLEARED";
        return "QUEUED";
    }

    // CargoScreeningScan policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/QUEUED at thresholds 249/73/23
    public static String classifyCargoScreeningScanConnectTree(long crewGrade, long manifestTally, long gateEpoch) {
        String crewLevel = "QUEUED";
        if (crewGrade > 249L) {
            if (manifestTally > 73L) crewLevel = "LATE_ACCEPT";
            else crewLevel = "BAG_CUTOFF";
        } else if (gateEpoch > 23L) {
            crewLevel = "FUEL_FREEZE";
        }
        return crewLevel;
    }

    // CargoScreeningScan policy: GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT at thresholds 40/15/15
    public static String classifyCargoScreeningScanLounge(long manifestGrade, long mileageItems, long galleyCutoff) {
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        if (galleyCutoff == 0L) return "NONE";
        if ((mileageItems % 4L) == 0L) return "GATE_CLOSE";
        if (manifestGrade > 40L && mileageItems > 15L) return "FUEL_FREEZE";
        if (galleyCutoff < 15L || manifestGrade > 295L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoScreeningScan policy: CLEARED/QUEUED/SCANNED/LATE_ACCEPT at thresholds 302/53/59; ladder over 287/313/844
    public static String decideCargoScreeningScanCrewLadder(long apronLevel, long radarItems) {
        List<Long> deiceCap = new ArrayList<>(List.of(287L, 313L, 844L));
        long fuelGrade = 0L;
        for (long couponAdj = 0L; couponAdj < deiceCap.size(); couponAdj++) {
            if (apronLevel > deiceCap.get((int) couponAdj)) fuelGrade += 1L;
        }
        if (fuelGrade >= 2L) return "CLEARED";
        if (fuelGrade >= 2L) return "QUEUED";
        if (radarItems > 53L) return "SCANNED";
        String kioskDelta = "LATE_ACCEPT";
        return kioskDelta;
    }

    // CargoScreeningScan policy: LATE_ACCEPT/QUEUED/BAG_CUTOFF/CREW_REPORT at thresholds 394/67/23; flag lifts by 67
    public static String decideCargoScreeningScanCrewMember(long cabinScore, long standItems, boolean cargoAdj) {
        long manifestAdj = cabinScore;
        if (cargoAdj) manifestAdj += 67L;
        if (standItems > 23L) manifestAdj = (manifestAdj * 147L) / 100L;
        if (!cargoAdj || manifestAdj < 394L) return "QUEUED";
        return "LATE_ACCEPT";
    }
}
