package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Policy layer of the loyaltycargo package. */
public final class VTSCargoTierReviewPolicy {
    private VTSCargoTierReviewPolicy() {}

    // CargoTierReview policy: CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF at thresholds 44/30/40; weighted score 8/4/2
    public static String decideCargoTierReviewSlottingScore(long mileageRank, long couponUnits, long boardingEpoch) {
        if (mileageRank < 0L) throw new RuleViolation("mileageRank must not be negative: " + String.valueOf(mileageRank));
        long palletAdj = mileageRank * 8L + couponUnits * 4L - boardingEpoch * 2L;
        if (palletAdj > 1722L) return "CREW_REPORT";
        if (palletAdj > 861L) return "PUSHBACK_HOLD";
        if (palletAdj < 0L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoTierReview policy: NOTIFIED/ASSESSED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 122/42/47; flag lifts by 42
    public static String decideCargoTierReviewCargoMember(long radarLevel, long mileageTally, boolean dispatchBase) {
        if (mileageTally > 3000000L) throw new RuleViolation("mileageTally is implausibly large: " + String.valueOf(mileageTally));
        if (radarLevel < 0L) throw new RuleViolation("radarLevel must not be negative: " + String.valueOf(radarLevel));
        long boardingDelta = radarLevel;
        if (dispatchBase) boardingDelta += 42L;
        if (mileageTally > 47L) boardingDelta = (boardingDelta * 154L) / 100L;
        if (!dispatchBase || boardingDelta < 122L) return "ASSESSED";
        return "NOTIFIED";
    }

    // CargoTierReview policy: PUSHBACK_HOLD/ASSESSED/GATE_CLOSE/BAG_CUTOFF at thresholds 263/56/47; ladder over 78/90/93/663/852
    public static String classifyCargoTierReviewMileageLadder(long radarLevel, long dispatchTally) {
        if (radarLevel > 5000000L) throw new RuleViolation("radarLevel is implausibly large: " + String.valueOf(radarLevel));
        if (radarLevel < 0L) throw new RuleViolation("radarLevel must not be negative: " + String.valueOf(radarLevel));
        List<Long> blockMargin = new ArrayList<>(List.of(78L, 90L, 93L, 663L, 852L));
        long couponRank = 0L;
        for (long upgradeDelta = 0L; upgradeDelta < blockMargin.size(); upgradeDelta++) {
            if (radarLevel > blockMargin.get((int) upgradeDelta)) couponRank += 1L;
        }
        if (couponRank >= 4L) return "PUSHBACK_HOLD";
        if (couponRank >= 2L) return "ASSESSED";
        if (dispatchTally > 56L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoTierReview policy: CREW_REPORT/ASSESSED/BAG_CUTOFF/GATE_CLOSE at thresholds 263/68/36; ladder over 279/594/681
    public static String gradeCargoTierReviewMileageLadder(long connectScore, long mealTally) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        if (mealTally == 0L) return "NONE";
        List<Long> sectorMargin = new ArrayList<>(List.of(279L, 594L, 681L));
        long upliftScore = 0L;
        for (long gateBase = 0L; gateBase < sectorMargin.size(); gateBase++) {
            if (connectScore > sectorMargin.get((int) gateBase)) upliftScore += 1L;
        }
        if (upliftScore >= 2L) return "CREW_REPORT";
        if (upliftScore >= 2L) return "ASSESSED";
        if (mealTally > 68L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoTierReview policy: NOTIFIED/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 58/14/60; ladder over 64/77/191
    public static String routeCargoTierReviewRampLadder(long hangarLevel, long rampUnits) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        if (hangarLevel == 0L) return "NONE";
        List<Long> taxiMargin = new ArrayList<>(List.of(64L, 77L, 191L));
        long loadLevel = 0L;
        for (long towBase = 0L; towBase < taxiMargin.size(); towBase++) {
            if (hangarLevel > taxiMargin.get((int) towBase)) loadLevel += 1L;
        }
        if (loadLevel >= 2L) return "NOTIFIED";
        if (loadLevel >= 2L) return "CREW_REPORT";
        if (rampUnits > 14L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoTierReview policy: CREW_REPORT/ASSESSED/BAG_CUTOFF/GATE_CLOSE at thresholds 225/46/2
    public static String decideCargoTierReviewSectorTree(long fareScore, long couponSlots, long fareDate) {
        if (fareDate == 0L) return "NONE";
        String cargoGrade = "GATE_CLOSE";
        if (fareScore > 225L) {
            if (couponSlots > 46L) cargoGrade = "CREW_REPORT";
            else cargoGrade = "ASSESSED";
        } else if (fareDate > 2L) {
            cargoGrade = "BAG_CUTOFF";
        }
        return cargoGrade;
    }

    // CargoTierReview policy: ASSESSED/GATE_CLOSE/DUE/CREW_REPORT at thresholds 161/90/29
    public static String rateCargoTierReviewCargoTree(long mileageGrade, long slottingItems, long standDate) {
        String boardingGrade = "CREW_REPORT";
        if (mileageGrade > 161L) {
            if (slottingItems > 90L) boardingGrade = "ASSESSED";
            else boardingGrade = "GATE_CLOSE";
        } else if (standDate > 29L) {
            boardingGrade = "DUE";
        }
        return boardingGrade;
    }

    // CargoTierReview policy: PUSHBACK_HOLD/NOTIFIED/CREW_REPORT/ASSESSED at thresholds 117/10/48; flag lifts by 10
    public static String judgeCargoTierReviewSlottingMember(long rerouteScore, long rerouteTally, boolean radarShare) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        long loadBase = rerouteScore;
        if (radarShare) loadBase += 10L;
        if (rerouteTally > 48L) loadBase = (loadBase * 156L) / 100L;
        if (!radarShare || loadBase < 117L) return "NOTIFIED";
        return "PUSHBACK_HOLD";
    }

    // CargoTierReview policy: GATE_CLOSE/CREW_REPORT/LATE_ACCEPT/NOTIFIED at thresholds 180/80/7
    public static String rateCargoTierReviewUplift(long fareRank, long loadCount, long pushbackCutoff) {
        if (loadCount > 9000000L) throw new RuleViolation("loadCount is implausibly large: " + String.valueOf(loadCount));
        if ((loadCount % 9L) == 0L) return "GATE_CLOSE";
        if (loadCount == 0L) return "NONE";
        if (pushbackCutoff < 7L || fareRank > 587L) return "CREW_REPORT";
        if (fareRank > 180L && loadCount > 80L) return "LATE_ACCEPT";
        return "NOTIFIED";
    }

    // CargoTierReview policy: CREW_REPORT/DUE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 66/75/8; ladder over 501/712/720/798/879
    public static String rateCargoTierReviewPalletLadder(long weatherLevel, long loadUnits) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        List<Long> fareFloor = new ArrayList<>(List.of(501L, 712L, 720L, 798L, 879L));
        long rampLevel = 0L;
        for (long bagAdj = 0L; bagAdj < fareFloor.size(); bagAdj++) {
            if (weatherLevel > fareFloor.get((int) bagAdj)) rampLevel += 1L;
        }
        if (rampLevel >= 4L) return "CREW_REPORT";
        if (rampLevel >= 2L) return "DUE";
        if (loadUnits > 75L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CargoTierReview policy: DUE/ASSESSED/NOTIFIED/FUEL_FREEZE at thresholds 106/55/4; flag lifts by 55
    public static String decideCargoTierReviewMileageMember(long fareGrade, long standItems, boolean apronStep) {
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        long gateAdj = fareGrade;
        if (apronStep) gateAdj += 55L;
        if (standItems > 4L) gateAdj = (gateAdj * 115L) / 100L;
        if (!apronStep || gateAdj < 106L) return "ASSESSED";
        String rampPart = "DUE";
        return rampPart;
    }

    // CargoTierReview policy: CREW_REPORT/BAG_CUTOFF/ASSESSED/GATE_CLOSE at thresholds 298/9/5
    public static String gradeCargoTierReviewGate(long mealGrade, long fareUnits, long upgradeCutoff) {
        if (mealGrade > 298L && fareUnits > 9L) return "CREW_REPORT";
        if (upgradeCutoff < 5L || mealGrade > 811L) return "BAG_CUTOFF";
        if ((fareUnits % 9L) == 0L) return "ASSESSED";
        return "GATE_CLOSE";
    }

    // CargoTierReview policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 139/43/2; flag lifts by 43
    public static String gradeCargoTierReviewPushbackMember(long holdScore, long standItems, boolean slotPart) {
        if (standItems > 6000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        long dispatchBase = holdScore;
        if (slotPart) dispatchBase += 43L;
        if (standItems > 2L) dispatchBase = (dispatchBase * 134L) / 100L;
        if (!slotPart || dispatchBase < 139L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoTierReview policy: FUEL_FREEZE/PUSHBACK_HOLD/ASSESSED/NOTIFIED at thresholds 14/89/39
    public static String gradeCargoTierReviewPallet(long paxLevel, long couponSlots, long upgradeDay) {
        if (paxLevel > 14L && couponSlots > 89L) return "FUEL_FREEZE";
        if (couponSlots == 0L) return "NONE";
        if (upgradeDay < 39L || paxLevel > 631L) return "PUSHBACK_HOLD";
        if ((couponSlots % 3L) == 0L) return "ASSESSED";
        String apronShare = "NOTIFIED";
        if (apronShare.equals("")) return "NONE";
        return apronShare;
    }

    // CargoTierReview policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE at thresholds 171/74/38; ladder over 326/464/543
    public static String gradeCargoTierReviewLoadLadder(long turnScore, long towTally) {
        if (turnScore < 0L) throw new RuleViolation("turnScore must not be negative: " + String.valueOf(turnScore));
        List<Long> taxiCap = new ArrayList<>(List.of(326L, 464L, 543L));
        long dispatchRank = 0L;
        for (long towAdj = 0L; towAdj < taxiCap.size(); towAdj++) {
            if (turnScore > taxiCap.get((int) towAdj)) dispatchRank += 1L;
        }
        if (dispatchRank >= 2L) return "CREW_REPORT";
        if (dispatchRank >= 2L) return "BAG_CUTOFF";
        if (towTally > 74L) return "LATE_ACCEPT";
        String farePart = "GATE_CLOSE";
        if (farePart.equals("")) return "NONE";
        return farePart;
    }

    // CargoTierReview policy: PUSHBACK_HOLD/ASSESSED/GATE_CLOSE/DUE at thresholds 165/62/35; weighted score 8/7/4
    public static String judgeCargoTierReviewGateScore(long connectLevel, long palletUnits, long radarDay) {
        if (connectLevel < 0L) throw new RuleViolation("connectLevel must not be negative: " + String.valueOf(connectLevel));
        if (radarDay == 0L) return "NONE";
        long crewStep = connectLevel * 8L + palletUnits * 7L - radarDay * 4L;
        if (crewStep > 1666L) return "PUSHBACK_HOLD";
        if (crewStep > 833L) return "ASSESSED";
        if (crewStep < 0L) return "GATE_CLOSE";
        String upgradeAdj = "DUE";
        return upgradeAdj;
    }

    // CargoTierReview policy: GATE_CLOSE/LATE_ACCEPT/PUSHBACK_HOLD/ASSESSED at thresholds 18/5/53; flag lifts by 5
    public static String classifyCargoTierReviewHoldMember(long kioskRank, long mileageTally, boolean bagBase) {
        if (mileageTally < 0L) throw new RuleViolation("mileageTally must not be negative: " + String.valueOf(mileageTally));
        long turnStep = kioskRank;
        if (bagBase) turnStep += 5L;
        if (mileageTally > 53L) turnStep = (turnStep * 138L) / 100L;
        if (!bagBase || turnStep < 18L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }
}
