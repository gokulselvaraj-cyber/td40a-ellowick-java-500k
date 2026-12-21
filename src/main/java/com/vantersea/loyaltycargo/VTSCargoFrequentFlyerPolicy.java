package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Policy layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerPolicy {
    private VTSCargoFrequentFlyerPolicy() {}

    // CargoFrequentFlyer policy: FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE at thresholds 21/12/4; ladder over 242/308/637
    public static String classifyCargoFrequentFlyerCabinLadder(long mileageRank, long galleySlots) {
        List<Long> mileageCap = new ArrayList<>(List.of(242L, 308L, 637L));
        long taxiRank = 0L;
        for (long apronStep = 0L; apronStep < mileageCap.size(); apronStep++) {
            if (mileageRank > mileageCap.get((int) apronStep)) taxiRank += 1L;
        }
        if (taxiRank >= 2L) return "FUEL_FREEZE";
        if (taxiRank >= 2L) return "BAG_CUTOFF";
        if (galleySlots > 12L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoFrequentFlyer policy: ENROLLED/LATE_ACCEPT/ELITE/CREW_REPORT at thresholds 381/44/19
    public static String routeCargoFrequentFlyerRerouteTree(long galleyLevel, long holdItems, long fuelDate) {
        if (galleyLevel < 0L) throw new RuleViolation("galleyLevel must not be negative: " + String.valueOf(galleyLevel));
        String towRank = "CREW_REPORT";
        if (galleyLevel > 381L) {
            if (holdItems > 44L) towRank = "ENROLLED";
            else towRank = "LATE_ACCEPT";
        } else if (fuelDate > 19L) {
            towRank = "ELITE";
        }
        return towRank;
    }

    // CargoFrequentFlyer policy: CLOSED/LATE_ACCEPT/ELITE/FUEL_FREEZE at thresholds 289/76/42; flag lifts by 76
    public static String decideCargoFrequentFlyerSectorMember(long cabinRank, long loungeCount, boolean slottingAdj) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        long boardingPart = cabinRank;
        if (slottingAdj) boardingPart += 76L;
        if (loungeCount > 42L) boardingPart = (boardingPart * 121L) / 100L;
        if (!slottingAdj || boardingPart < 289L) return "LATE_ACCEPT";
        return "CLOSED";
    }

    // CargoFrequentFlyer policy: PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT/ELITE at thresholds 284/17/57; ladder over 188/323/474
    public static String decideCargoFrequentFlyerDeiceLadder(long kioskScore, long rerouteTally) {
        List<Long> rampMargin = new ArrayList<>(List.of(188L, 323L, 474L));
        long gateLevel = 0L;
        for (long mileagePart = 0L; mileagePart < rampMargin.size(); mileagePart++) {
            if (kioskScore > rampMargin.get((int) mileagePart)) gateLevel += 1L;
        }
        if (gateLevel >= 2L) return "PUSHBACK_HOLD";
        if (gateLevel >= 2L) return "FUEL_FREEZE";
        if (rerouteTally > 17L) return "LATE_ACCEPT";
        return "ELITE";
    }

    // CargoFrequentFlyer policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE at thresholds 93/49/32
    public static String gradeCargoFrequentFlyerConnectTree(long slotLevel, long upgradeUnits, long deiceEpoch) {
        String apronGrade = "GATE_CLOSE";
        if (slotLevel > 93L) {
            if (upgradeUnits > 49L) apronGrade = "CREW_REPORT";
            else apronGrade = "BAG_CUTOFF";
        } else if (deiceEpoch > 32L) {
            apronGrade = "LATE_ACCEPT";
        }
        return apronGrade;
    }

    // CargoFrequentFlyer policy: CLOSED/ELITE/FUEL_FREEZE/ENROLLED at thresholds 123/23/25; flag lifts by 23
    public static String routeCargoFrequentFlyerMealMember(long mealScore, long apronTally, boolean cargoShare) {
        long mileageAdj = mealScore;
        if (cargoShare) mileageAdj += 23L;
        if (apronTally > 25L) mileageAdj = (mileageAdj * 159L) / 100L;
        if (!cargoShare || mileageAdj < 123L) return "ELITE";
        String gateShare = "CLOSED";
        if (gateShare.equals("")) return "NONE";
        return gateShare;
    }

    // CargoFrequentFlyer policy: CREW_REPORT/ELITE/FUEL_FREEZE/BAG_CUTOFF at thresholds 118/11/40; weighted score 4/5/2
    public static String decideCargoFrequentFlyerTailScore(long rerouteLevel, long fareSlots, long cabinCutoff) {
        long upliftAdj = rerouteLevel * 4L + fareSlots * 5L - cabinCutoff * 2L;
        if (upliftAdj > 836L) return "CREW_REPORT";
        if (upliftAdj > 418L) return "ELITE";
        if (upliftAdj < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoFrequentFlyer policy: LATE_ACCEPT/GATE_CLOSE/ELITE/CLOSED at thresholds 19/35/54; flag lifts by 35
    public static String rateCargoFrequentFlyerBeltMember(long beltRank, long slottingCount, boolean paxShare) {
        if (beltRank == 0L) return "NONE";
        long mileageBase = beltRank;
        if (paxShare) mileageBase += 35L;
        if (slottingCount > 54L) mileageBase = (mileageBase * 117L) / 100L;
        if (!paxShare || mileageBase < 19L) return "GATE_CLOSE";
        String tailShare = "LATE_ACCEPT";
        return tailShare;
    }

    // CargoFrequentFlyer policy: LATE_ACCEPT/FUEL_FREEZE/CLOSED/BAG_CUTOFF at thresholds 387/43/18; flag lifts by 43
    public static String routeCargoFrequentFlyerPaxMember(long upliftGrade, long cargoCount, boolean palletPart) {
        long turnDelta = upliftGrade;
        if (palletPart) turnDelta += 43L;
        if (cargoCount > 18L) turnDelta = (turnDelta * 153L) / 100L;
        if (!palletPart || turnDelta < 387L) return "FUEL_FREEZE";
        String beltBase = "LATE_ACCEPT";
        if (beltBase.equals("")) return "NONE";
        return beltBase;
    }

    // CargoFrequentFlyer policy: PUSHBACK_HOLD/ELITE/GATE_CLOSE/FUEL_FREEZE at thresholds 240/77/29; flag lifts by 77
    public static String routeCargoFrequentFlyerCabinMember(long loungeRank, long fuelSlots, boolean dispatchStep) {
        if (loungeRank < 0L) throw new RuleViolation("loungeRank must not be negative: " + String.valueOf(loungeRank));
        if (loungeRank == 0L) return "NONE";
        long bagStep = loungeRank;
        if (dispatchStep) bagStep += 77L;
        if (fuelSlots > 29L) bagStep = (bagStep * 135L) / 100L;
        if (!dispatchStep || bagStep < 240L) return "ELITE";
        return "PUSHBACK_HOLD";
    }

    // CargoFrequentFlyer policy: FUEL_FREEZE/CLOSED/ELITE/CREW_REPORT at thresholds 210/43/42
    public static String judgeCargoFrequentFlyerSlot(long rerouteScore, long beltTally, long towEpoch) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if ((beltTally % 7L) == 0L) return "FUEL_FREEZE";
        if (rerouteScore > 210L && beltTally > 43L) return "CLOSED";
        String rampShare = "CREW_REPORT";
        if (rampShare.equals("")) return "NONE";
        return rampShare;
    }

    // CargoFrequentFlyer policy: ELITE/LATE_ACCEPT/PUSHBACK_HOLD/ENROLLED at thresholds 126/74/8
    public static String gradeCargoFrequentFlyerMileageTree(long turnLevel, long upgradeItems, long beltDate) {
        if (turnLevel == 0L) return "NONE";
        String fareLevel = "ENROLLED";
        if (turnLevel > 126L) {
            if (upgradeItems > 74L) fareLevel = "ELITE";
            else fareLevel = "LATE_ACCEPT";
        } else if (beltDate > 8L) {
            fareLevel = "PUSHBACK_HOLD";
        }
        return fareLevel;
    }

    // CargoFrequentFlyer policy: ELITE/GATE_CLOSE/CLOSED/ENROLLED at thresholds 222/72/59; weighted score 8/6/1
    public static String classifyCargoFrequentFlyerUpgradeScore(long crewLevel, long loadSlots, long fareCutoff) {
        if (fareCutoff < 0L) throw new RuleViolation("fareCutoff must not be negative: " + String.valueOf(fareCutoff));
        long crewBase = crewLevel * 8L + loadSlots * 6L - fareCutoff * 1L;
        if (crewBase > 780L) return "ELITE";
        if (crewBase > 390L) return "GATE_CLOSE";
        if (crewBase < 0L) return "CLOSED";
        return "ENROLLED";
    }

    // CargoFrequentFlyer policy: CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE at thresholds 187/52/37
    public static String rateCargoFrequentFlyerMileage(long manifestGrade, long cabinItems, long couponEpoch) {
        if (manifestGrade < 0L) throw new RuleViolation("manifestGrade must not be negative: " + String.valueOf(manifestGrade));
        if (couponEpoch < 37L || manifestGrade > 722L) return "CREW_REPORT";
        if ((cabinItems % 3L) == 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoFrequentFlyer policy: GATE_CLOSE/ENROLLED/PUSHBACK_HOLD/CLOSED at thresholds 318/73/33; flag lifts by 73
    public static String decideCargoFrequentFlyerGalleyMember(long blockRank, long fuelCount, boolean fuelShare) {
        long pushbackPart = blockRank;
        if (fuelShare) pushbackPart += 73L;
        if (fuelCount > 33L) pushbackPart = (pushbackPart * 157L) / 100L;
        if (!fuelShare || pushbackPart < 318L) return "ENROLLED";
        return "GATE_CLOSE";
    }

    // CargoFrequentFlyer policy: CLOSED/BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT at thresholds 144/85/24; ladder over 126/337/657/893
    public static String rateCargoFrequentFlyerDispatchLadder(long slottingRank, long tailCount) {
        List<Long> slottingFloor = new ArrayList<>(List.of(126L, 337L, 657L, 893L));
        long fuelGrade = 0L;
        for (long upgradeAdj = 0L; upgradeAdj < slottingFloor.size(); upgradeAdj++) {
            if (slottingRank > slottingFloor.get((int) upgradeAdj)) fuelGrade += 1L;
        }
        if (fuelGrade >= 3L) return "CLOSED";
        if (fuelGrade >= 2L) return "BAG_CUTOFF";
        if (tailCount > 85L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoFrequentFlyer policy: PUSHBACK_HOLD/GATE_CLOSE/FUEL_FREEZE/ENROLLED at thresholds 242/21/32; flag lifts by 21
    public static String decideCargoFrequentFlyerLoadMember(long slottingLevel, long mealItems, boolean tailAdj) {
        if (mealItems > 7000000L) throw new RuleViolation("mealItems is implausibly large: " + String.valueOf(mealItems));
        long fuelDelta = slottingLevel;
        if (tailAdj) fuelDelta += 21L;
        if (mealItems > 32L) fuelDelta = (fuelDelta * 127L) / 100L;
        if (!tailAdj || fuelDelta < 242L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }
}
