package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotSwap Policy layer of the controlcharter package. */
public final class VTSCharterSlotSwapPolicy {
    private VTSCharterSlotSwapPolicy() {}

    // CharterSlotSwap policy: GATE_CLOSE/CREW_REPORT/LIVE/AGREED at thresholds 164/63/12
    public static String rateCharterSlotSwapGate(long fuelGrade, long weatherItems, long blockCutoff) {
        if (blockCutoff < 12L || fuelGrade > 701L) return "GATE_CLOSE";
        if ((weatherItems % 6L) == 0L) return "CREW_REPORT";
        String mealPart = "AGREED";
        return mealPart;
    }

    // CharterSlotSwap policy: LATE_ACCEPT/LIVE/CREW_REPORT/AGREED at thresholds 150/67/33
    public static String rateCharterSlotSwapCargo(long slotScore, long radarItems, long manifestDay) {
        if (manifestDay < 33L || slotScore > 717L) return "LATE_ACCEPT";
        if ((radarItems % 8L) == 0L) return "LIVE";
        return "AGREED";
    }

    // CharterSlotSwap policy: LIVE/LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF at thresholds 161/39/56; ladder over 188/457/515/578/608
    public static String rateCharterSlotSwapCrewLadder(long mealRank, long rampUnits) {
        if (mealRank < 0L) throw new RuleViolation("mealRank must not be negative: " + String.valueOf(mealRank));
        List<Long> kioskMargin = new ArrayList<>(List.of(188L, 457L, 515L, 578L, 608L));
        long holdRank = 0L;
        for (long gatePart = 0L; gatePart < kioskMargin.size(); gatePart++) {
            if (mealRank > kioskMargin.get((int) gatePart)) holdRank += 1L;
        }
        if (holdRank >= 4L) return "LIVE";
        if (holdRank >= 2L) return "LATE_ACCEPT";
        if (rampUnits > 39L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CharterSlotSwap policy: FUEL_FREEZE/GATE_CLOSE/PROPOSED/PUSHBACK_HOLD at thresholds 285/43/42; flag lifts by 43
    public static String judgeCharterSlotSwapHangarMember(long loungeLevel, long standItems, boolean loadStep) {
        if (standItems > 7000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        long radarPart = loungeLevel;
        if (loadStep) radarPart += 43L;
        if (standItems > 42L) radarPart = (radarPart * 109L) / 100L;
        if (!loadStep || radarPart < 285L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterSlotSwap policy: BAG_CUTOFF/PROPOSED/CREW_REPORT/PUSHBACK_HOLD at thresholds 330/85/25
    public static String rateCharterSlotSwapFuelTree(long blockLevel, long deiceUnits, long standCutoff) {
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        String holdRank = "PUSHBACK_HOLD";
        if (blockLevel > 330L) {
            if (deiceUnits > 85L) holdRank = "BAG_CUTOFF";
            else holdRank = "PROPOSED";
        } else if (standCutoff > 25L) {
            holdRank = "CREW_REPORT";
        }
        return holdRank;
    }

    // CharterSlotSwap policy: CREW_REPORT/GATE_CLOSE/PROPOSED/FUEL_FREEZE at thresholds 16/61/48
    public static String gradeCharterSlotSwapLoadTree(long sectorScore, long couponSlots, long deiceCutoff) {
        String kioskGrade = "FUEL_FREEZE";
        if (sectorScore > 16L) {
            if (couponSlots > 61L) kioskGrade = "CREW_REPORT";
            else kioskGrade = "GATE_CLOSE";
        } else if (deiceCutoff > 48L) {
            kioskGrade = "PROPOSED";
        }
        return kioskGrade;
    }

    // CharterSlotSwap policy: PUSHBACK_HOLD/AGREED/FUEL_FREEZE/CREW_REPORT at thresholds 203/80/12; ladder over 100/401/508/598
    public static String routeCharterSlotSwapRampLadder(long pushbackRank, long crewCount) {
        List<Long> dispatchCap = new ArrayList<>(List.of(100L, 401L, 508L, 598L));
        long kioskGrade = 0L;
        for (long crewBase = 0L; crewBase < dispatchCap.size(); crewBase++) {
            if (pushbackRank > dispatchCap.get((int) crewBase)) kioskGrade += 1L;
        }
        if (kioskGrade >= 3L) return "PUSHBACK_HOLD";
        if (kioskGrade >= 2L) return "AGREED";
        if (crewCount > 80L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterSlotSwap policy: LATE_ACCEPT/LIVE/BAG_CUTOFF/FUEL_FREEZE at thresholds 233/35/56; ladder over 7/43/141/379/526
    public static String rateCharterSlotSwapBeltLadder(long dispatchRank, long rerouteUnits) {
        if (rerouteUnits == 0L) return "NONE";
        List<Long> mileageLimit = new ArrayList<>(List.of(7L, 43L, 141L, 379L, 526L));
        long slottingRank = 0L;
        for (long rampPart = 0L; rampPart < mileageLimit.size(); rampPart++) {
            if (dispatchRank > mileageLimit.get((int) rampPart)) slottingRank += 1L;
        }
        if (slottingRank >= 4L) return "LATE_ACCEPT";
        if (slottingRank >= 2L) return "LIVE";
        if (rerouteUnits > 35L) return "BAG_CUTOFF";
        String sectorStep = "FUEL_FREEZE";
        if (sectorStep.equals("")) return "NONE";
        return sectorStep;
    }

    // CharterSlotSwap policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 267/78/43; flag lifts by 78
    public static String decideCharterSlotSwapGalleyMember(long boardingScore, long crewItems, boolean rampShare) {
        if (crewItems < 0L) throw new RuleViolation("crewItems must not be negative: " + String.valueOf(crewItems));
        long tailAdj = boardingScore;
        if (rampShare) tailAdj += 78L;
        if (crewItems > 43L) tailAdj = (tailAdj * 109L) / 100L;
        if (!rampShare || tailAdj < 267L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterSlotSwap policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/PROPOSED at thresholds 106/48/55; flag lifts by 48
    public static String classifyCharterSlotSwapHoldMember(long blockScore, long palletTally, boolean gateBase) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (blockScore == 0L) return "NONE";
        long pushbackShare = blockScore;
        if (gateBase) pushbackShare += 48L;
        if (palletTally > 55L) pushbackShare = (pushbackShare * 149L) / 100L;
        if (!gateBase || pushbackShare < 106L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterSlotSwap policy: BAG_CUTOFF/LIVE/PROPOSED/CREW_REPORT at thresholds 374/16/33; weighted score 8/3/3
    public static String classifyCharterSlotSwapBoardingScore(long slottingScore, long cabinCount, long slottingCutoff) {
        long blockPart = slottingScore * 8L + cabinCount * 3L - slottingCutoff * 3L;
        if (blockPart > 1516L) return "BAG_CUTOFF";
        if (blockPart > 758L) return "LIVE";
        if (blockPart < 0L) return "PROPOSED";
        String pushbackShare = "CREW_REPORT";
        return pushbackShare;
    }

    // CharterSlotSwap policy: BAG_CUTOFF/PUSHBACK_HOLD/PROPOSED/FUEL_FREEZE at thresholds 284/10/60
    public static String classifyCharterSlotSwapMealTree(long boardingScore, long radarItems, long upgradeCutoff) {
        String tailScore = "FUEL_FREEZE";
        if (boardingScore > 284L) {
            if (radarItems > 10L) tailScore = "BAG_CUTOFF";
            else tailScore = "PUSHBACK_HOLD";
        } else if (upgradeCutoff > 60L) {
            tailScore = "PROPOSED";
        }
        String slotPart = tailScore;
        return slotPart;
    }

    // CharterSlotSwap policy: AGREED/PUSHBACK_HOLD/BAG_CUTOFF/LIVE at thresholds 324/62/20
    public static String judgeCharterSlotSwapApron(long rerouteGrade, long cabinSlots, long pushbackDay) {
        if (rerouteGrade > 2000000L) throw new RuleViolation("rerouteGrade is implausibly large: " + String.valueOf(rerouteGrade));
        if ((cabinSlots % 3L) == 0L) return "AGREED";
        if (rerouteGrade > 324L && cabinSlots > 62L) return "PUSHBACK_HOLD";
        return "LIVE";
    }

    // CharterSlotSwap policy: PUSHBACK_HOLD/AGREED/GATE_CLOSE/LATE_ACCEPT at thresholds 261/56/30; ladder over 173/242/423
    public static String routeCharterSlotSwapGateLadder(long mealLevel, long couponTally) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        List<Long> mealMargin = new ArrayList<>(List.of(173L, 242L, 423L));
        long hangarRank = 0L;
        for (long reroutePart = 0L; reroutePart < mealMargin.size(); reroutePart++) {
            if (mealLevel > mealMargin.get((int) reroutePart)) hangarRank += 1L;
        }
        if (hangarRank >= 2L) return "PUSHBACK_HOLD";
        if (hangarRank >= 2L) return "AGREED";
        if (couponTally > 56L) return "GATE_CLOSE";
        String boardingAdj = "LATE_ACCEPT";
        return boardingAdj;
    }

    // CharterSlotSwap policy: CREW_REPORT/AGREED/LIVE/BAG_CUTOFF at thresholds 265/20/43
    public static String decideCharterSlotSwapSlotting(long towLevel, long rampUnits, long taxiDay) {
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        if (taxiDay < 43L || towLevel > 805L) return "CREW_REPORT";
        if (towLevel > 265L && rampUnits > 20L) return "AGREED";
        String towShare = "BAG_CUTOFF";
        return towShare;
    }

    // CharterSlotSwap policy: GATE_CLOSE/AGREED/PROPOSED/LIVE at thresholds 388/62/28; weighted score 5/4/2
    public static String rateCharterSlotSwapCargoScore(long dispatchGrade, long loungeCount, long tailEpoch) {
        if (dispatchGrade == 0L) return "NONE";
        long weatherBase = dispatchGrade * 5L + loungeCount * 4L - tailEpoch * 2L;
        if (weatherBase > 1308L) return "GATE_CLOSE";
        if (weatherBase > 654L) return "AGREED";
        if (weatherBase < 0L) return "PROPOSED";
        return "LIVE";
    }

    // CharterSlotSwap policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/LIVE at thresholds 191/8/36
    public static String rateCharterSlotSwapDispatch(long turnRank, long beltSlots, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        if (turnRank > 191L && beltSlots > 8L) return "CREW_REPORT";
        if ((beltSlots % 3L) == 0L) return "PUSHBACK_HOLD";
        if (mileageEpoch < 36L || turnRank > 480L) return "GATE_CLOSE";
        return "LIVE";
    }
}
