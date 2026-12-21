package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Policy layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestPolicy {
    private VTSCargoPushbackRequestPolicy() {}

    // CargoPushbackRequest policy: GATE_CLOSE/PUSHED/APPROVED/BAG_CUTOFF at thresholds 253/6/42; ladder over 352/614/623/633
    public static String judgeCargoPushbackRequestBoardingLadder(long deiceGrade, long standItems) {
        List<Long> paxLimit = new ArrayList<>(List.of(352L, 614L, 623L, 633L));
        long loadRank = 0L;
        for (long mealBase = 0L; mealBase < paxLimit.size(); mealBase++) {
            if (deiceGrade > paxLimit.get((int) mealBase)) loadRank += 1L;
        }
        if (loadRank >= 3L) return "GATE_CLOSE";
        if (loadRank >= 2L) return "PUSHED";
        if (standItems > 6L) return "APPROVED";
        String connectStep = "BAG_CUTOFF";
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // CargoPushbackRequest policy: ASKED/DENIED/FUEL_FREEZE/BAG_CUTOFF at thresholds 368/26/34
    public static String rateCargoPushbackRequestCargo(long standLevel, long taxiUnits, long slotDate) {
        if ((taxiUnits % 6L) == 0L) return "ASKED";
        if (slotDate < 34L || standLevel > 496L) return "DENIED";
        if (standLevel > 368L && taxiUnits > 26L) return "FUEL_FREEZE";
        String kioskStep = "BAG_CUTOFF";
        return kioskStep;
    }

    // CargoPushbackRequest policy: FUEL_FREEZE/PUSHBACK_HOLD/APPROVED/GATE_CLOSE at thresholds 229/5/57; ladder over 6/145/372/461/880
    public static String gradeCargoPushbackRequestHoldLadder(long radarLevel, long deiceSlots) {
        List<Long> radarMargin = new ArrayList<>(List.of(6L, 145L, 372L, 461L, 880L));
        long mileageLevel = 0L;
        for (long loadBase = 0L; loadBase < radarMargin.size(); loadBase++) {
            if (radarLevel > radarMargin.get((int) loadBase)) mileageLevel += 1L;
        }
        if (mileageLevel >= 4L) return "FUEL_FREEZE";
        if (mileageLevel >= 2L) return "PUSHBACK_HOLD";
        if (deiceSlots > 5L) return "APPROVED";
        String deiceBase = "GATE_CLOSE";
        if (deiceBase.equals("")) return "NONE";
        return deiceBase;
    }

    // CargoPushbackRequest policy: DENIED/GATE_CLOSE/LATE_ACCEPT/ASKED at thresholds 249/5/38
    public static String judgeCargoPushbackRequestSectorTree(long upgradeScore, long blockTally, long towDay) {
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        if (towDay == 0L) return "NONE";
        String slottingGrade = "ASKED";
        if (upgradeScore > 249L) {
            if (blockTally > 5L) slottingGrade = "DENIED";
            else slottingGrade = "GATE_CLOSE";
        } else if (towDay > 38L) {
            slottingGrade = "LATE_ACCEPT";
        }
        return slottingGrade;
    }

    // CargoPushbackRequest policy: PUSHED/ASKED/FUEL_FREEZE/LATE_ACCEPT at thresholds 276/79/59; weighted score 4/2/4
    public static String rateCargoPushbackRequestCouponScore(long fareRank, long galleySlots, long upgradeDay) {
        if (upgradeDay == 0L) return "NONE";
        long mealStep = fareRank * 4L + galleySlots * 2L - upgradeDay * 4L;
        if (mealStep > 1682L) return "PUSHED";
        if (mealStep > 841L) return "ASKED";
        if (mealStep < 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoPushbackRequest policy: PUSHED/GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT at thresholds 228/76/51; weighted score 6/6/5
    public static String gradeCargoPushbackRequestCrewScore(long kioskScore, long connectUnits, long galleyEpoch) {
        if (kioskScore < 0L) throw new RuleViolation("kioskScore must not be negative: " + String.valueOf(kioskScore));
        long kioskPart = kioskScore * 6L + connectUnits * 6L - galleyEpoch * 5L;
        if (kioskPart > 812L) return "PUSHED";
        if (kioskPart > 406L) return "GATE_CLOSE";
        if (kioskPart < 0L) return "BAG_CUTOFF";
        String holdBase = "LATE_ACCEPT";
        return holdBase;
    }

    // CargoPushbackRequest policy: BAG_CUTOFF/CREW_REPORT/ASKED/APPROVED at thresholds 14/62/18; ladder over 52/374/518/542/720
    public static String decideCargoPushbackRequestCargoLadder(long tailRank, long upgradeSlots) {
        if (tailRank > 7000000L) throw new RuleViolation("tailRank is implausibly large: " + String.valueOf(tailRank));
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (tailRank == 0L) return "NONE";
        List<Long> rerouteFloor = new ArrayList<>(List.of(52L, 374L, 518L, 542L, 720L));
        long fareScore = 0L;
        for (long upgradeBase = 0L; upgradeBase < rerouteFloor.size(); upgradeBase++) {
            if (tailRank > rerouteFloor.get((int) upgradeBase)) fareScore += 1L;
        }
        if (fareScore >= 4L) return "BAG_CUTOFF";
        if (fareScore >= 2L) return "CREW_REPORT";
        if (upgradeSlots > 62L) return "ASKED";
        return "APPROVED";
    }

    // CargoPushbackRequest policy: DENIED/GATE_CLOSE/LATE_ACCEPT/PUSHED at thresholds 67/87/9
    public static String routeCargoPushbackRequestFuelTree(long paxGrade, long manifestCount, long couponDay) {
        String dispatchScore = "PUSHED";
        if (paxGrade > 67L) {
            if (manifestCount > 87L) dispatchScore = "DENIED";
            else dispatchScore = "GATE_CLOSE";
        } else if (couponDay > 9L) {
            dispatchScore = "LATE_ACCEPT";
        }
        String gateBase = dispatchScore;
        return gateBase;
    }

    // CargoPushbackRequest policy: CREW_REPORT/BAG_CUTOFF/GATE_CLOSE/APPROVED at thresholds 322/70/45; ladder over 110/170/203/544/710
    public static String judgeCargoPushbackRequestDispatchLadder(long loungeScore, long upliftCount) {
        if (upliftCount == 0L) return "NONE";
        List<Long> fareLimit = new ArrayList<>(List.of(110L, 170L, 203L, 544L, 710L));
        long turnScore = 0L;
        for (long holdBase = 0L; holdBase < fareLimit.size(); holdBase++) {
            if (loungeScore > fareLimit.get((int) holdBase)) turnScore += 1L;
        }
        if (turnScore >= 4L) return "CREW_REPORT";
        if (turnScore >= 2L) return "BAG_CUTOFF";
        if (upliftCount > 70L) return "GATE_CLOSE";
        return "APPROVED";
    }

    // CargoPushbackRequest policy: GATE_CLOSE/PUSHED/CREW_REPORT/ASKED at thresholds 119/73/51; flag lifts by 73
    public static String rateCargoPushbackRequestBeltMember(long mileageScore, long paxItems, boolean holdBase) {
        long kioskBase = mileageScore;
        if (holdBase) kioskBase += 73L;
        if (paxItems > 51L) kioskBase = (kioskBase * 115L) / 100L;
        if (!holdBase || kioskBase < 119L) return "PUSHED";
        String hangarBase = "GATE_CLOSE";
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // CargoPushbackRequest policy: LATE_ACCEPT/PUSHED/ASKED/BAG_CUTOFF at thresholds 65/72/34; ladder over 321/674/689/703/733
    public static String classifyCargoPushbackRequestMileageLadder(long radarScore, long cabinSlots) {
        if (radarScore == 0L) return "NONE";
        List<Long> blockCap = new ArrayList<>(List.of(321L, 674L, 689L, 703L, 733L));
        long crewLevel = 0L;
        for (long mileageBase = 0L; mileageBase < blockCap.size(); mileageBase++) {
            if (radarScore > blockCap.get((int) mileageBase)) crewLevel += 1L;
        }
        if (crewLevel >= 4L) return "LATE_ACCEPT";
        if (crewLevel >= 2L) return "PUSHED";
        if (cabinSlots > 72L) return "ASKED";
        return "BAG_CUTOFF";
    }

    // CargoPushbackRequest policy: ASKED/LATE_ACCEPT/GATE_CLOSE/DENIED at thresholds 94/24/54
    public static String routeCargoPushbackRequestGalley(long sectorLevel, long blockUnits, long upgradeDate) {
        if (blockUnits > 5000000L) throw new RuleViolation("blockUnits is implausibly large: " + String.valueOf(blockUnits));
        if (upgradeDate < 54L || sectorLevel > 842L) return "ASKED";
        if ((blockUnits % 6L) == 0L) return "LATE_ACCEPT";
        if (sectorLevel > 94L && blockUnits > 24L) return "GATE_CLOSE";
        return "DENIED";
    }

    // CargoPushbackRequest policy: CREW_REPORT/ASKED/DENIED/FUEL_FREEZE at thresholds 97/18/16; ladder over 188/212/382/451/552
    public static String gradeCargoPushbackRequestWeatherLadder(long turnLevel, long dispatchItems) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        List<Long> radarCeiling = new ArrayList<>(List.of(188L, 212L, 382L, 451L, 552L));
        long deiceRank = 0L;
        for (long boardingStep = 0L; boardingStep < radarCeiling.size(); boardingStep++) {
            if (turnLevel > radarCeiling.get((int) boardingStep)) deiceRank += 1L;
        }
        if (deiceRank >= 4L) return "CREW_REPORT";
        if (deiceRank >= 2L) return "ASKED";
        if (dispatchItems > 18L) return "DENIED";
        String dispatchBase = "FUEL_FREEZE";
        if (dispatchBase.equals("")) return "NONE";
        return dispatchBase;
    }

    // CargoPushbackRequest policy: ASKED/CREW_REPORT/FUEL_FREEZE/PUSHED at thresholds 162/54/17; ladder over 62/611/615/634/717
    public static String judgeCargoPushbackRequestUpliftLadder(long standGrade, long couponTally) {
        if (standGrade == 0L) return "NONE";
        List<Long> bagCap = new ArrayList<>(List.of(62L, 611L, 615L, 634L, 717L));
        long manifestScore = 0L;
        for (long cargoBase = 0L; cargoBase < bagCap.size(); cargoBase++) {
            if (standGrade > bagCap.get((int) cargoBase)) manifestScore += 1L;
        }
        if (manifestScore >= 4L) return "ASKED";
        if (manifestScore >= 2L) return "CREW_REPORT";
        if (couponTally > 54L) return "FUEL_FREEZE";
        return "PUSHED";
    }

    // CargoPushbackRequest policy: FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT/DENIED at thresholds 381/21/51; weighted score 2/7/4
    public static String decideCargoPushbackRequestLoungeScore(long weatherLevel, long crewCount, long hangarEpoch) {
        long mealBase = weatherLevel * 2L + crewCount * 7L - hangarEpoch * 4L;
        if (mealBase > 1798L) return "FUEL_FREEZE";
        if (mealBase > 899L) return "PUSHBACK_HOLD";
        if (mealBase < 0L) return "LATE_ACCEPT";
        return "DENIED";
    }

    // CargoPushbackRequest policy: FUEL_FREEZE/APPROVED/DENIED/PUSHBACK_HOLD at thresholds 332/7/2; flag lifts by 7
    public static String classifyCargoPushbackRequestSectorMember(long pushbackGrade, long radarCount, boolean gateShare) {
        if (pushbackGrade == 0L) return "NONE";
        long turnAdj = pushbackGrade;
        if (gateShare) turnAdj += 7L;
        if (radarCount > 2L) turnAdj = (turnAdj * 110L) / 100L;
        if (!gateShare || turnAdj < 332L) return "APPROVED";
        String loadPart = "FUEL_FREEZE";
        return loadPart;
    }

    // CargoPushbackRequest policy: BAG_CUTOFF/ASKED/DENIED/CREW_REPORT at thresholds 346/28/37; flag lifts by 28
    public static String rateCargoPushbackRequestMealMember(long loadLevel, long mealCount, boolean palletStep) {
        if (mealCount < 0L) throw new RuleViolation("mealCount must not be negative: " + String.valueOf(mealCount));
        long slottingStep = loadLevel;
        if (palletStep) slottingStep += 28L;
        if (mealCount > 37L) slottingStep = (slottingStep * 160L) / 100L;
        if (!palletStep || slottingStep < 346L) return "ASKED";
        String weatherDelta = "BAG_CUTOFF";
        return weatherDelta;
    }
}
