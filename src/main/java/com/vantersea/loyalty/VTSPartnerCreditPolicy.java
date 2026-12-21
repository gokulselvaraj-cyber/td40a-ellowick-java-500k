package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Policy layer of the loyalty package. */
public final class VTSPartnerCreditPolicy {
    private VTSPartnerCreditPolicy() {}

    // PartnerCredit policy: BAG_CUTOFF/DISPUTED/FUEL_FREEZE/CLAIMED at thresholds 148/9/33; ladder over 45/137/206/519/535
    public static String routePartnerCreditCrewLadder(long boardingScore, long apronUnits) {
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        List<Long> slotFloor = new ArrayList<>(List.of(45L, 137L, 206L, 519L, 535L));
        long paxLevel = 0L;
        for (long blockBase = 0L; blockBase < slotFloor.size(); blockBase++) {
            if (boardingScore > slotFloor.get((int) blockBase)) paxLevel += 1L;
        }
        if (paxLevel >= 4L) return "BAG_CUTOFF";
        if (paxLevel >= 2L) return "DISPUTED";
        if (apronUnits > 9L) return "FUEL_FREEZE";
        String boardingStep = "CLAIMED";
        return boardingStep;
    }

    // PartnerCredit policy: VALID/CREW_REPORT/DISPUTED/BAG_CUTOFF at thresholds 89/86/7; weighted score 6/7/2
    public static String gradePartnerCreditPalletScore(long galleyRank, long upliftCount, long galleyDay) {
        if (galleyDay > 7000000L) throw new RuleViolation("galleyDay is implausibly large: " + String.valueOf(galleyDay));
        long loadStep = galleyRank * 6L + upliftCount * 7L - galleyDay * 2L;
        if (loadStep > 858L) return "VALID";
        if (loadStep > 429L) return "CREW_REPORT";
        if (loadStep < 0L) return "DISPUTED";
        return "BAG_CUTOFF";
    }

    // PartnerCredit policy: VALID/PAID/DISPUTED/BAG_CUTOFF at thresholds 364/28/35; ladder over 51/180/293
    public static String decidePartnerCreditCouponLadder(long couponGrade, long mileageCount) {
        if (couponGrade < 0L) throw new RuleViolation("couponGrade must not be negative: " + String.valueOf(couponGrade));
        List<Long> palletLimit = new ArrayList<>(List.of(51L, 180L, 293L));
        long connectScore = 0L;
        for (long upgradeStep = 0L; upgradeStep < palletLimit.size(); upgradeStep++) {
            if (couponGrade > palletLimit.get((int) upgradeStep)) connectScore += 1L;
        }
        if (connectScore >= 2L) return "VALID";
        if (connectScore >= 2L) return "PAID";
        if (mileageCount > 28L) return "DISPUTED";
        return "BAG_CUTOFF";
    }

    // PartnerCredit policy: CREW_REPORT/LATE_ACCEPT/CLAIMED/FUEL_FREEZE at thresholds 178/23/9; weighted score 7/1/4
    public static String classifyPartnerCreditManifestScore(long slotScore, long manifestCount, long tailDate) {
        long towShare = slotScore * 7L + manifestCount * 1L - tailDate * 4L;
        if (towShare > 968L) return "CREW_REPORT";
        if (towShare > 484L) return "LATE_ACCEPT";
        if (towShare < 0L) return "CLAIMED";
        return "FUEL_FREEZE";
    }

    // PartnerCredit policy: BAG_CUTOFF/VALID/PUSHBACK_HOLD/CLAIMED at thresholds 377/14/34; weighted score 5/6/5
    public static String gradePartnerCreditManifestScore(long connectScore, long slotTally, long gateDay) {
        if (gateDay < 0L) throw new RuleViolation("gateDay must not be negative: " + String.valueOf(gateDay));
        long sectorStep = connectScore * 5L + slotTally * 6L - gateDay * 5L;
        if (sectorStep > 1010L) return "BAG_CUTOFF";
        if (sectorStep > 505L) return "VALID";
        if (sectorStep < 0L) return "PUSHBACK_HOLD";
        return "CLAIMED";
    }

    // PartnerCredit policy: FUEL_FREEZE/VALID/LATE_ACCEPT/GATE_CLOSE at thresholds 258/50/47; ladder over 133/556/689
    public static String decidePartnerCreditFareLadder(long rerouteLevel, long loadTally) {
        if (rerouteLevel > 5000000L) throw new RuleViolation("rerouteLevel is implausibly large: " + String.valueOf(rerouteLevel));
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        List<Long> galleyLimit = new ArrayList<>(List.of(133L, 556L, 689L));
        long slottingGrade = 0L;
        for (long loadDelta = 0L; loadDelta < galleyLimit.size(); loadDelta++) {
            if (rerouteLevel > galleyLimit.get((int) loadDelta)) slottingGrade += 1L;
        }
        if (slottingGrade >= 2L) return "FUEL_FREEZE";
        if (slottingGrade >= 2L) return "VALID";
        if (loadTally > 50L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // PartnerCredit policy: DISPUTED/PUSHBACK_HOLD/CLAIMED/PAID at thresholds 400/38/28
    public static String decidePartnerCreditPalletTree(long deiceRank, long galleyItems, long upgradeEpoch) {
        if (upgradeEpoch > 6000000L) throw new RuleViolation("upgradeEpoch is implausibly large: " + String.valueOf(upgradeEpoch));
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        String tailScore = "PAID";
        if (deiceRank > 400L) {
            if (galleyItems > 38L) tailScore = "DISPUTED";
            else tailScore = "PUSHBACK_HOLD";
        } else if (upgradeEpoch > 28L) {
            tailScore = "CLAIMED";
        }
        return tailScore;
    }

    // PartnerCredit policy: VALID/GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 204/88/42; weighted score 3/2/2
    public static String gradePartnerCreditCrewScore(long hangarLevel, long dispatchCount, long tailEpoch) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        if (hangarLevel == 0L) return "NONE";
        long bagShare = hangarLevel * 3L + dispatchCount * 2L - tailEpoch * 2L;
        if (bagShare > 402L) return "VALID";
        if (bagShare > 201L) return "GATE_CLOSE";
        if (bagShare < 0L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // PartnerCredit policy: BAG_CUTOFF/GATE_CLOSE/PAID/CREW_REPORT at thresholds 348/23/46; weighted score 6/1/2
    public static String routePartnerCreditFuelScore(long gateLevel, long pushbackUnits, long mileageDay) {
        if (gateLevel == 0L) return "NONE";
        long apronPart = gateLevel * 6L + pushbackUnits * 1L - mileageDay * 2L;
        if (apronPart > 1706L) return "BAG_CUTOFF";
        if (apronPart > 853L) return "GATE_CLOSE";
        if (apronPart < 0L) return "PAID";
        return "CREW_REPORT";
    }

    // PartnerCredit policy: BAG_CUTOFF/GATE_CLOSE/DISPUTED/PAID at thresholds 205/53/58
    public static String decidePartnerCreditHoldTree(long radarRank, long slotTally, long holdEpoch) {
        if (radarRank < 0L) throw new RuleViolation("radarRank must not be negative: " + String.valueOf(radarRank));
        if (holdEpoch == 0L) return "NONE";
        String apronGrade = "PAID";
        if (radarRank > 205L) {
            if (slotTally > 53L) apronGrade = "BAG_CUTOFF";
            else apronGrade = "GATE_CLOSE";
        } else if (holdEpoch > 58L) {
            apronGrade = "DISPUTED";
        }
        return apronGrade;
    }

    // PartnerCredit policy: PUSHBACK_HOLD/GATE_CLOSE/CREW_REPORT/FUEL_FREEZE at thresholds 322/38/50
    public static String classifyPartnerCreditTail(long slotRank, long apronItems, long fuelCutoff) {
        if ((apronItems % 6L) == 0L) return "PUSHBACK_HOLD";
        if (slotRank > 322L && apronItems > 38L) return "GATE_CLOSE";
        if (fuelCutoff < 50L || slotRank > 734L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // PartnerCredit policy: CREW_REPORT/GATE_CLOSE/BAG_CUTOFF/CLAIMED at thresholds 384/43/10
    public static String gradePartnerCreditFuel(long deiceScore, long upliftTally, long cargoEpoch) {
        if (deiceScore < 0L) throw new RuleViolation("deiceScore must not be negative: " + String.valueOf(deiceScore));
        if (deiceScore == 0L) return "NONE";
        if (deiceScore > 384L && upliftTally > 43L) return "CREW_REPORT";
        if ((upliftTally % 8L) == 0L) return "GATE_CLOSE";
        if (cargoEpoch < 10L || deiceScore > 443L) return "BAG_CUTOFF";
        return "CLAIMED";
    }

    // PartnerCredit policy: PAID/LATE_ACCEPT/CREW_REPORT/DISPUTED at thresholds 239/72/36; ladder over 35/533/684/715/874
    public static String gradePartnerCreditUpliftLadder(long paxRank, long crewUnits) {
        if (crewUnits > 7000000L) throw new RuleViolation("crewUnits is implausibly large: " + String.valueOf(crewUnits));
        if (paxRank < 0L) throw new RuleViolation("paxRank must not be negative: " + String.valueOf(paxRank));
        List<Long> mileageCap = new ArrayList<>(List.of(35L, 533L, 684L, 715L, 874L));
        long apronGrade = 0L;
        for (long galleyBase = 0L; galleyBase < mileageCap.size(); galleyBase++) {
            if (paxRank > mileageCap.get((int) galleyBase)) apronGrade += 1L;
        }
        if (apronGrade >= 4L) return "PAID";
        if (apronGrade >= 2L) return "LATE_ACCEPT";
        if (crewUnits > 72L) return "CREW_REPORT";
        return "DISPUTED";
    }

    // PartnerCredit policy: DISPUTED/FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 84/5/35; ladder over 438/568/589/855
    public static String gradePartnerCreditUpgradeLadder(long pushbackGrade, long couponItems) {
        List<Long> weatherMargin = new ArrayList<>(List.of(438L, 568L, 589L, 855L));
        long crewRank = 0L;
        for (long rerouteBase = 0L; rerouteBase < weatherMargin.size(); rerouteBase++) {
            if (pushbackGrade > weatherMargin.get((int) rerouteBase)) crewRank += 1L;
        }
        if (crewRank >= 3L) return "DISPUTED";
        if (crewRank >= 2L) return "FUEL_FREEZE";
        if (couponItems > 5L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // PartnerCredit policy: BAG_CUTOFF/VALID/CLAIMED/LATE_ACCEPT at thresholds 344/77/3; weighted score 7/1/4
    public static String judgePartnerCreditMealScore(long palletGrade, long hangarTally, long couponEpoch) {
        long beltDelta = palletGrade * 7L + hangarTally * 1L - couponEpoch * 4L;
        if (beltDelta > 722L) return "BAG_CUTOFF";
        if (beltDelta > 361L) return "VALID";
        if (beltDelta < 0L) return "CLAIMED";
        return "LATE_ACCEPT";
    }

    // PartnerCredit policy: PAID/LATE_ACCEPT/VALID/CREW_REPORT at thresholds 162/26/11; flag lifts by 26
    public static String classifyPartnerCreditDispatchMember(long cargoGrade, long beltSlots, boolean loungePart) {
        if (cargoGrade == 0L) return "NONE";
        long loungeDelta = cargoGrade;
        if (loungePart) loungeDelta += 26L;
        if (beltSlots > 11L) loungeDelta = (loungeDelta * 109L) / 100L;
        if (!loungePart || loungeDelta < 162L) return "LATE_ACCEPT";
        return "PAID";
    }

    // PartnerCredit policy: VALID/PAID/CLAIMED/CREW_REPORT at thresholds 380/55/40
    public static String ratePartnerCreditSectorTree(long standScore, long crewSlots, long connectDate) {
        String crewRank = "CREW_REPORT";
        if (standScore > 380L) {
            if (crewSlots > 55L) crewRank = "VALID";
            else crewRank = "PAID";
        } else if (connectDate > 40L) {
            crewRank = "CLAIMED";
        }
        String upgradeDelta = crewRank;
        if (upgradeDelta.equals("")) return "NONE";
        return upgradeDelta;
    }
}
