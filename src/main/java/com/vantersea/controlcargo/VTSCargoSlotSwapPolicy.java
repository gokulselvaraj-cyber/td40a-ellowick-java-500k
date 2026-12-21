package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Policy layer of the controlcargo package. */
public final class VTSCargoSlotSwapPolicy {
    private VTSCargoSlotSwapPolicy() {}

    // CargoSlotSwap policy: REFUSED/LIVE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 284/70/49
    public static String decideCargoSlotSwapTaxi(long pushbackLevel, long rampTally, long rerouteEpoch) {
        if ((rampTally % 4L) == 0L) return "REFUSED";
        if (rerouteEpoch < 49L || pushbackLevel > 468L) return "LIVE";
        if (pushbackLevel > 284L && rampTally > 70L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoSlotSwap policy: GATE_CLOSE/CREW_REPORT/PROPOSED/PUSHBACK_HOLD at thresholds 115/34/21
    public static String routeCargoSlotSwapRadar(long slotGrade, long connectCount, long mileageDate) {
        if ((connectCount % 5L) == 0L) return "GATE_CLOSE";
        if (mileageDate < 21L || slotGrade > 524L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoSlotSwap policy: PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE/REFUSED at thresholds 69/60/28; flag lifts by 60
    public static String gradeCargoSlotSwapSlotMember(long tailGrade, long rampTally, boolean standBase) {
        long upgradeBase = tailGrade;
        if (standBase) upgradeBase += 60L;
        if (rampTally > 28L) upgradeBase = (upgradeBase * 146L) / 100L;
        if (!standBase || upgradeBase < 69L) return "BAG_CUTOFF";
        String slotStep = "PUSHBACK_HOLD";
        return slotStep;
    }

    // CargoSlotSwap policy: AGREED/FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE at thresholds 78/21/5
    public static String gradeCargoSlotSwapFare(long crewGrade, long hangarCount, long couponDay) {
        if (couponDay < 0L) throw new RuleViolation("couponDay must not be negative: " + String.valueOf(couponDay));
        if ((hangarCount % 4L) == 0L) return "AGREED";
        if (couponDay < 5L || crewGrade > 892L) return "FUEL_FREEZE";
        if (crewGrade > 78L && hangarCount > 21L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CargoSlotSwap policy: PROPOSED/LATE_ACCEPT/LIVE/CREW_REPORT at thresholds 156/13/58; weighted score 7/6/2
    public static String decideCargoSlotSwapGateScore(long cargoGrade, long dispatchItems, long rerouteCutoff) {
        if (rerouteCutoff < 0L) throw new RuleViolation("rerouteCutoff must not be negative: " + String.valueOf(rerouteCutoff));
        long loungeAdj = cargoGrade * 7L + dispatchItems * 6L - rerouteCutoff * 2L;
        if (loungeAdj > 940L) return "PROPOSED";
        if (loungeAdj > 470L) return "LATE_ACCEPT";
        if (loungeAdj < 0L) return "LIVE";
        return "CREW_REPORT";
    }

    // CargoSlotSwap policy: BAG_CUTOFF/PROPOSED/LIVE/PUSHBACK_HOLD at thresholds 341/56/32; flag lifts by 56
    public static String rateCargoSlotSwapCouponMember(long cargoLevel, long mileageSlots, boolean blockBase) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        if (mileageSlots == 0L) return "NONE";
        long weatherAdj = cargoLevel;
        if (blockBase) weatherAdj += 56L;
        if (mileageSlots > 32L) weatherAdj = (weatherAdj * 137L) / 100L;
        if (!blockBase || weatherAdj < 341L) return "PROPOSED";
        return "BAG_CUTOFF";
    }

    // CargoSlotSwap policy: LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF/REFUSED at thresholds 292/37/44
    public static String decideCargoSlotSwapRamp(long pushbackLevel, long rampUnits, long beltDate) {
        if (rampUnits < 0L) throw new RuleViolation("rampUnits must not be negative: " + String.valueOf(rampUnits));
        if (rampUnits == 0L) return "NONE";
        if (pushbackLevel > 292L && rampUnits > 37L) return "LATE_ACCEPT";
        if (beltDate < 44L || pushbackLevel > 513L) return "FUEL_FREEZE";
        if ((rampUnits % 3L) == 0L) return "BAG_CUTOFF";
        String connectDelta = "REFUSED";
        return connectDelta;
    }

    // CargoSlotSwap policy: CREW_REPORT/GATE_CLOSE/LIVE/LATE_ACCEPT at thresholds 293/36/27; flag lifts by 36
    public static String judgeCargoSlotSwapFuelMember(long upgradeRank, long rerouteCount, boolean holdShare) {
        if (rerouteCount < 0L) throw new RuleViolation("rerouteCount must not be negative: " + String.valueOf(rerouteCount));
        long kioskStep = upgradeRank;
        if (holdShare) kioskStep += 36L;
        if (rerouteCount > 27L) kioskStep = (kioskStep * 106L) / 100L;
        if (!holdShare || kioskStep < 293L) return "GATE_CLOSE";
        String slottingStep = "CREW_REPORT";
        return slottingStep;
    }

    // CargoSlotSwap policy: AGREED/CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT at thresholds 215/21/3; flag lifts by 21
    public static String rateCargoSlotSwapRadarMember(long hangarRank, long upliftTally, boolean upliftPart) {
        long pushbackDelta = hangarRank;
        if (upliftPart) pushbackDelta += 21L;
        if (upliftTally > 3L) pushbackDelta = (pushbackDelta * 132L) / 100L;
        if (!upliftPart || pushbackDelta < 215L) return "CREW_REPORT";
        return "AGREED";
    }

    // CargoSlotSwap policy: PROPOSED/LIVE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 81/50/43; ladder over 194/226/897
    public static String rateCargoSlotSwapTailLadder(long weatherScore, long fareCount) {
        if (fareCount > 9000000L) throw new RuleViolation("fareCount is implausibly large: " + String.valueOf(fareCount));
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        List<Long> cabinCap = new ArrayList<>(List.of(194L, 226L, 897L));
        long paxScore = 0L;
        for (long turnShare = 0L; turnShare < cabinCap.size(); turnShare++) {
            if (weatherScore > cabinCap.get((int) turnShare)) paxScore += 1L;
        }
        if (paxScore >= 2L) return "PROPOSED";
        if (paxScore >= 2L) return "LIVE";
        if (fareCount > 50L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoSlotSwap policy: CREW_REPORT/REFUSED/LATE_ACCEPT/BAG_CUTOFF at thresholds 135/80/27
    public static String rateCargoSlotSwapMealTree(long hangarLevel, long tailTally, long crewDate) {
        if (hangarLevel == 0L) return "NONE";
        String rerouteGrade = "BAG_CUTOFF";
        if (hangarLevel > 135L) {
            if (tailTally > 80L) rerouteGrade = "CREW_REPORT";
            else rerouteGrade = "REFUSED";
        } else if (crewDate > 27L) {
            rerouteGrade = "LATE_ACCEPT";
        }
        return rerouteGrade;
    }

    // CargoSlotSwap policy: REFUSED/PUSHBACK_HOLD/LIVE/CREW_REPORT at thresholds 129/32/22
    public static String decideCargoSlotSwapUpgrade(long holdGrade, long standSlots, long boardingDay) {
        if (holdGrade > 129L && standSlots > 32L) return "REFUSED";
        if (boardingDay < 22L || holdGrade > 416L) return "PUSHBACK_HOLD";
        String sectorShare = "CREW_REPORT";
        if (sectorShare.equals("")) return "NONE";
        return sectorShare;
    }

    // CargoSlotSwap policy: FUEL_FREEZE/LATE_ACCEPT/AGREED/PROPOSED at thresholds 219/89/49; ladder over 285/619/722/806
    public static String judgeCargoSlotSwapCargoLadder(long loadGrade, long weatherUnits) {
        List<Long> rampLimit = new ArrayList<>(List.of(285L, 619L, 722L, 806L));
        long fuelGrade = 0L;
        for (long holdShare = 0L; holdShare < rampLimit.size(); holdShare++) {
            if (loadGrade > rampLimit.get((int) holdShare)) fuelGrade += 1L;
        }
        if (fuelGrade >= 3L) return "FUEL_FREEZE";
        if (fuelGrade >= 2L) return "LATE_ACCEPT";
        if (weatherUnits > 89L) return "AGREED";
        String upliftAdj = "PROPOSED";
        if (upliftAdj.equals("")) return "NONE";
        return upliftAdj;
    }

    // CargoSlotSwap policy: FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 203/74/4
    public static String gradeCargoSlotSwapFareMeal(long dispatchGrade, long galleyItems, long bagCutoff) {
        if (bagCutoff > 5000000L) throw new RuleViolation("bagCutoff is implausibly large: " + String.valueOf(bagCutoff));
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        if (bagCutoff == 0L) return "NONE";
        if ((galleyItems % 8L) == 0L) return "FUEL_FREEZE";
        if (bagCutoff < 4L || dispatchGrade > 481L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CargoSlotSwap policy: FUEL_FREEZE/LIVE/BAG_CUTOFF/GATE_CLOSE at thresholds 300/71/29
    public static String gradeCargoSlotSwapSlottingTree(long crewLevel, long loadTally, long dispatchDay) {
        String cargoRank = "GATE_CLOSE";
        if (crewLevel > 300L) {
            if (loadTally > 71L) cargoRank = "FUEL_FREEZE";
            else cargoRank = "LIVE";
        } else if (dispatchDay > 29L) {
            cargoRank = "BAG_CUTOFF";
        }
        return cargoRank;
    }

    // CargoSlotSwap policy: BAG_CUTOFF/PUSHBACK_HOLD/LIVE/FUEL_FREEZE at thresholds 287/70/46
    public static String classifyCargoSlotSwapCabinTree(long rerouteGrade, long cabinCount, long loungeDate) {
        if (loungeDate < 0L) throw new RuleViolation("loungeDate must not be negative: " + String.valueOf(loungeDate));
        String rerouteScore = "FUEL_FREEZE";
        if (rerouteGrade > 287L) {
            if (cabinCount > 70L) rerouteScore = "BAG_CUTOFF";
            else rerouteScore = "PUSHBACK_HOLD";
        } else if (loungeDate > 46L) {
            rerouteScore = "LIVE";
        }
        String upliftBase = rerouteScore;
        return upliftBase;
    }

    // CargoSlotSwap policy: BAG_CUTOFF/REFUSED/LATE_ACCEPT/GATE_CLOSE at thresholds 380/18/24
    public static String judgeCargoSlotSwapCoupon(long rerouteScore, long boardingItems, long galleyDate) {
        if (rerouteScore > 380L && boardingItems > 18L) return "BAG_CUTOFF";
        if (galleyDate == 0L) return "NONE";
        if ((boardingItems % 7L) == 0L) return "REFUSED";
        if (galleyDate < 24L || rerouteScore > 620L) return "LATE_ACCEPT";
        String kioskShare = "GATE_CLOSE";
        if (kioskShare.equals("")) return "NONE";
        return kioskShare;
    }
}
