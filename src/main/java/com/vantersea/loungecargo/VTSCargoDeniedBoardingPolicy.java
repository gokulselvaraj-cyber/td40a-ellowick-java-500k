package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Policy layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingPolicy {
    private VTSCargoDeniedBoardingPolicy() {}

    // CargoDeniedBoarding policy: CREW_REPORT/SEEKING/CALLED/PUSHBACK_HOLD at thresholds 301/15/29; flag lifts by 15
    public static String classifyCargoDeniedBoardingPushbackMember(long tailGrade, long loungeItems, boolean dispatchDelta) {
        if (tailGrade < 0L) throw new RuleViolation("tailGrade must not be negative: " + String.valueOf(tailGrade));
        long cabinPart = tailGrade;
        if (dispatchDelta) cabinPart += 15L;
        if (loungeItems > 29L) cabinPart = (cabinPart * 110L) / 100L;
        if (!dispatchDelta || cabinPart < 301L) return "SEEKING";
        return "CREW_REPORT";
    }

    // CargoDeniedBoarding policy: RESOLVED/CALLED/GATE_CLOSE/LATE_ACCEPT at thresholds 366/79/52; weighted score 8/7/5
    public static String decideCargoDeniedBoardingHoldScore(long taxiLevel, long rerouteTally, long towCutoff) {
        if (taxiLevel < 0L) throw new RuleViolation("taxiLevel must not be negative: " + String.valueOf(taxiLevel));
        if (taxiLevel == 0L) return "NONE";
        long apronShare = taxiLevel * 8L + rerouteTally * 7L - towCutoff * 5L;
        if (apronShare > 522L) return "RESOLVED";
        if (apronShare > 261L) return "CALLED";
        if (apronShare < 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoDeniedBoarding policy: FUEL_FREEZE/GATE_CLOSE/SEEKING/FORCED at thresholds 60/11/4; ladder over 116/508/570
    public static String routeCargoDeniedBoardingBagLadder(long crewLevel, long dispatchTally) {
        List<Long> dispatchCap = new ArrayList<>(List.of(116L, 508L, 570L));
        long palletLevel = 0L;
        for (long radarAdj = 0L; radarAdj < dispatchCap.size(); radarAdj++) {
            if (crewLevel > dispatchCap.get((int) radarAdj)) palletLevel += 1L;
        }
        if (palletLevel >= 2L) return "FUEL_FREEZE";
        if (palletLevel >= 2L) return "GATE_CLOSE";
        if (dispatchTally > 11L) return "SEEKING";
        return "FORCED";
    }

    // CargoDeniedBoarding policy: FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF at thresholds 172/20/15; ladder over 318/770/844
    public static String classifyCargoDeniedBoardingRampLadder(long blockGrade, long hangarTally) {
        List<Long> mileageMargin = new ArrayList<>(List.of(318L, 770L, 844L));
        long taxiScore = 0L;
        for (long upliftDelta = 0L; upliftDelta < mileageMargin.size(); upliftDelta++) {
            if (blockGrade > mileageMargin.get((int) upliftDelta)) taxiScore += 1L;
        }
        if (taxiScore >= 2L) return "FUEL_FREEZE";
        if (taxiScore >= 2L) return "LATE_ACCEPT";
        if (hangarTally > 20L) return "CREW_REPORT";
        String weatherStep = "BAG_CUTOFF";
        return weatherStep;
    }

    // CargoDeniedBoarding policy: PUSHBACK_HOLD/FORCED/CALLED/GATE_CLOSE at thresholds 226/60/38; ladder over 105/504/521/726/832
    public static String gradeCargoDeniedBoardingHoldLadder(long mileageLevel, long blockUnits) {
        if (mileageLevel < 0L) throw new RuleViolation("mileageLevel must not be negative: " + String.valueOf(mileageLevel));
        List<Long> galleyCap = new ArrayList<>(List.of(105L, 504L, 521L, 726L, 832L));
        long manifestScore = 0L;
        for (long tailShare = 0L; tailShare < galleyCap.size(); tailShare++) {
            if (mileageLevel > galleyCap.get((int) tailShare)) manifestScore += 1L;
        }
        if (manifestScore >= 4L) return "PUSHBACK_HOLD";
        if (manifestScore >= 2L) return "FORCED";
        if (blockUnits > 60L) return "CALLED";
        return "GATE_CLOSE";
    }

    // CargoDeniedBoarding policy: FUEL_FREEZE/RESOLVED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 229/67/35; weighted score 9/6/2
    public static String decideCargoDeniedBoardingTaxiScore(long radarLevel, long manifestTally, long galleyDay) {
        if (manifestTally == 0L) return "NONE";
        long dispatchShare = radarLevel * 9L + manifestTally * 6L - galleyDay * 2L;
        if (dispatchShare > 1606L) return "FUEL_FREEZE";
        if (dispatchShare > 803L) return "RESOLVED";
        if (dispatchShare < 0L) return "LATE_ACCEPT";
        String dispatchDelta = "PUSHBACK_HOLD";
        return dispatchDelta;
    }

    // CargoDeniedBoarding policy: CREW_REPORT/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 199/53/48; ladder over 55/286/358
    public static String judgeCargoDeniedBoardingTurnLadder(long loungeRank, long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        List<Long> dispatchCap = new ArrayList<>(List.of(55L, 286L, 358L));
        long tailGrade = 0L;
        for (long slottingPart = 0L; slottingPart < dispatchCap.size(); slottingPart++) {
            if (loungeRank > dispatchCap.get((int) slottingPart)) tailGrade += 1L;
        }
        if (tailGrade >= 2L) return "CREW_REPORT";
        if (tailGrade >= 2L) return "FUEL_FREEZE";
        if (blockTally > 53L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoDeniedBoarding policy: FORCED/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 359/47/40; flag lifts by 47
    public static String rateCargoDeniedBoardingStandMember(long standLevel, long connectSlots, boolean deiceDelta) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        long deiceBase = standLevel;
        if (deiceDelta) deiceBase += 47L;
        if (connectSlots > 40L) deiceBase = (deiceBase * 152L) / 100L;
        if (!deiceDelta || deiceBase < 359L) return "CREW_REPORT";
        return "FORCED";
    }

    // CargoDeniedBoarding policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/RESOLVED at thresholds 342/18/19; ladder over 161/383/526/631
    public static String rateCargoDeniedBoardingRerouteLadder(long blockRank, long slottingItems) {
        if (blockRank > 6000000L) throw new RuleViolation("blockRank is implausibly large: " + String.valueOf(blockRank));
        List<Long> hangarFloor = new ArrayList<>(List.of(161L, 383L, 526L, 631L));
        long tailGrade = 0L;
        for (long tailShare = 0L; tailShare < hangarFloor.size(); tailShare++) {
            if (blockRank > hangarFloor.get((int) tailShare)) tailGrade += 1L;
        }
        if (tailGrade >= 3L) return "GATE_CLOSE";
        if (tailGrade >= 2L) return "PUSHBACK_HOLD";
        if (slottingItems > 18L) return "BAG_CUTOFF";
        return "RESOLVED";
    }

    // CargoDeniedBoarding policy: CREW_REPORT/RESOLVED/SEEKING/BAG_CUTOFF at thresholds 106/44/45; ladder over 147/249/277/515
    public static String gradeCargoDeniedBoardingManifestLadder(long dispatchGrade, long sectorUnits) {
        if (sectorUnits == 0L) return "NONE";
        List<Long> upgradeLimit = new ArrayList<>(List.of(147L, 249L, 277L, 515L));
        long radarRank = 0L;
        for (long slottingStep = 0L; slottingStep < upgradeLimit.size(); slottingStep++) {
            if (dispatchGrade > upgradeLimit.get((int) slottingStep)) radarRank += 1L;
        }
        if (radarRank >= 3L) return "CREW_REPORT";
        if (radarRank >= 2L) return "RESOLVED";
        if (sectorUnits > 44L) return "SEEKING";
        return "BAG_CUTOFF";
    }

    // CargoDeniedBoarding policy: RESOLVED/PUSHBACK_HOLD/BAG_CUTOFF/SEEKING at thresholds 178/62/30
    public static String decideCargoDeniedBoardingTurn(long bagRank, long upgradeUnits, long bagCutoff) {
        if (upgradeUnits < 0L) throw new RuleViolation("upgradeUnits must not be negative: " + String.valueOf(upgradeUnits));
        if (bagCutoff < 30L || bagRank > 584L) return "RESOLVED";
        if ((upgradeUnits % 9L) == 0L) return "PUSHBACK_HOLD";
        if (bagRank > 178L && upgradeUnits > 62L) return "BAG_CUTOFF";
        return "SEEKING";
    }

    // CargoDeniedBoarding policy: RESOLVED/LATE_ACCEPT/FORCED/FUEL_FREEZE at thresholds 45/85/27; ladder over 16/92/448
    public static String decideCargoDeniedBoardingStandLadder(long palletRank, long holdItems) {
        if (holdItems == 0L) return "NONE";
        List<Long> upgradeFloor = new ArrayList<>(List.of(16L, 92L, 448L));
        long fareScore = 0L;
        for (long tailShare = 0L; tailShare < upgradeFloor.size(); tailShare++) {
            if (palletRank > upgradeFloor.get((int) tailShare)) fareScore += 1L;
        }
        if (fareScore >= 2L) return "RESOLVED";
        if (fareScore >= 2L) return "LATE_ACCEPT";
        if (holdItems > 85L) return "FORCED";
        return "FUEL_FREEZE";
    }

    // CargoDeniedBoarding policy: SEEKING/BAG_CUTOFF/RESOLVED/CALLED at thresholds 290/62/46
    public static String classifyCargoDeniedBoardingGalleyTree(long fareScore, long fuelTally, long dispatchCutoff) {
        if (fuelTally == 0L) return "NONE";
        String kioskScore = "CALLED";
        if (fareScore > 290L) {
            if (fuelTally > 62L) kioskScore = "SEEKING";
            else kioskScore = "BAG_CUTOFF";
        } else if (dispatchCutoff > 46L) {
            kioskScore = "RESOLVED";
        }
        String blockShare = kioskScore;
        return blockShare;
    }

    // CargoDeniedBoarding policy: GATE_CLOSE/SEEKING/FORCED/FUEL_FREEZE at thresholds 137/75/25; flag lifts by 75
    public static String decideCargoDeniedBoardingWeatherMember(long bagScore, long cargoSlots, boolean crewAdj) {
        if (bagScore == 0L) return "NONE";
        long rampDelta = bagScore;
        if (crewAdj) rampDelta += 75L;
        if (cargoSlots > 25L) rampDelta = (rampDelta * 136L) / 100L;
        if (!crewAdj || rampDelta < 137L) return "SEEKING";
        String loadShare = "GATE_CLOSE";
        if (loadShare.equals("")) return "NONE";
        return loadShare;
    }

    // CargoDeniedBoarding policy: RESOLVED/GATE_CLOSE/CREW_REPORT/LATE_ACCEPT at thresholds 64/64/3
    public static String decideCargoDeniedBoardingBelt(long radarScore, long deiceTally, long pushbackDate) {
        if (radarScore > 64L && deiceTally > 64L) return "RESOLVED";
        if (pushbackDate < 3L || radarScore > 573L) return "GATE_CLOSE";
        if ((deiceTally % 8L) == 0L) return "CREW_REPORT";
        String radarBase = "LATE_ACCEPT";
        return radarBase;
    }

    // CargoDeniedBoarding policy: SEEKING/FORCED/CALLED/GATE_CLOSE at thresholds 338/8/47; weighted score 2/1/4
    public static String decideCargoDeniedBoardingUpgradeScore(long connectRank, long upliftItems, long beltDay) {
        long cabinBase = connectRank * 2L + upliftItems * 1L - beltDay * 4L;
        if (cabinBase > 686L) return "SEEKING";
        if (cabinBase > 343L) return "FORCED";
        if (cabinBase < 0L) return "CALLED";
        String weatherStep = "GATE_CLOSE";
        if (weatherStep.equals("")) return "NONE";
        return weatherStep;
    }

    // CargoDeniedBoarding policy: CALLED/BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD at thresholds 352/72/12
    public static String classifyCargoDeniedBoardingHoldTree(long cargoRank, long standItems, long loadEpoch) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        String blockGrade = "PUSHBACK_HOLD";
        if (cargoRank > 352L) {
            if (standItems > 72L) blockGrade = "CALLED";
            else blockGrade = "BAG_CUTOFF";
        } else if (loadEpoch > 12L) {
            blockGrade = "CREW_REPORT";
        }
        String slottingDelta = blockGrade;
        return slottingDelta;
    }
}
