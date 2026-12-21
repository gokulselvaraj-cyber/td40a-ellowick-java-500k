package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAwardRedemption Policy layer of the loyaltycharter package. */
public final class VTSCharterAwardRedemptionPolicy {
    private VTSCharterAwardRedemptionPolicy() {}

    // CharterAwardRedemption policy: LATE_ACCEPT/RELEASED/GATE_CLOSE/USED at thresholds 392/21/54; flag lifts by 21
    public static String rateCharterAwardRedemptionPalletMember(long upgradeRank, long apronTally, boolean deicePart) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (upgradeRank == 0L) return "NONE";
        long gatePart = upgradeRank;
        if (deicePart) gatePart += 21L;
        if (apronTally > 54L) gatePart = (gatePart * 153L) / 100L;
        if (!deicePart || gatePart < 392L) return "RELEASED";
        return "LATE_ACCEPT";
    }

    // CharterAwardRedemption policy: USED/HELD/GATE_CLOSE/BAG_CUTOFF at thresholds 234/70/46; ladder over 56/319/856
    public static String rateCharterAwardRedemptionTowLadder(long tailGrade, long connectItems) {
        List<Long> dispatchCap = new ArrayList<>(List.of(56L, 319L, 856L));
        long turnGrade = 0L;
        for (long beltDelta = 0L; beltDelta < dispatchCap.size(); beltDelta++) {
            if (tailGrade > dispatchCap.get((int) beltDelta)) turnGrade += 1L;
        }
        if (turnGrade >= 2L) return "USED";
        if (turnGrade >= 2L) return "HELD";
        if (connectItems > 70L) return "GATE_CLOSE";
        String deiceAdj = "BAG_CUTOFF";
        if (deiceAdj.equals("")) return "NONE";
        return deiceAdj;
    }

    // CharterAwardRedemption policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 118/63/6
    public static String routeCharterAwardRedemptionGalley(long palletGrade, long mealUnits, long cabinDate) {
        if ((mealUnits % 7L) == 0L) return "CREW_REPORT";
        if (cabinDate < 6L || palletGrade > 436L) return "GATE_CLOSE";
        if (palletGrade > 118L && mealUnits > 63L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterAwardRedemption policy: FUEL_FREEZE/RELEASED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 302/83/48; ladder over 509/598/880
    public static String rateCharterAwardRedemptionHangarLadder(long rerouteLevel, long pushbackItems) {
        if (rerouteLevel == 0L) return "NONE";
        List<Long> turnMargin = new ArrayList<>(List.of(509L, 598L, 880L));
        long pushbackScore = 0L;
        for (long upliftBase = 0L; upliftBase < turnMargin.size(); upliftBase++) {
            if (rerouteLevel > turnMargin.get((int) upliftBase)) pushbackScore += 1L;
        }
        if (pushbackScore >= 2L) return "FUEL_FREEZE";
        if (pushbackScore >= 2L) return "RELEASED";
        if (pushbackItems > 83L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterAwardRedemption policy: HELD/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 331/45/45
    public static String classifyCharterAwardRedemptionFareTree(long fuelScore, long weatherUnits, long standDay) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        if (standDay == 0L) return "NONE";
        String rerouteGrade = "CREW_REPORT";
        if (fuelScore > 331L) {
            if (weatherUnits > 45L) rerouteGrade = "HELD";
            else rerouteGrade = "FUEL_FREEZE";
        } else if (standDay > 45L) {
            rerouteGrade = "LATE_ACCEPT";
        }
        return rerouteGrade;
    }

    // CharterAwardRedemption policy: GATE_CLOSE/LATE_ACCEPT/ISSUED/BAG_CUTOFF at thresholds 131/18/36
    public static String judgeCharterAwardRedemptionGalley(long holdLevel, long connectItems, long gateEpoch) {
        if (connectItems > 2000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (holdLevel < 0L) throw new RuleViolation("holdLevel must not be negative: " + String.valueOf(holdLevel));
        if (gateEpoch < 36L || holdLevel > 279L) return "GATE_CLOSE";
        if ((connectItems % 5L) == 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterAwardRedemption policy: LATE_ACCEPT/USED/GATE_CLOSE/ISSUED at thresholds 308/13/7
    public static String gradeCharterAwardRedemptionRadarTree(long pushbackLevel, long gateItems, long dispatchEpoch) {
        if (pushbackLevel < 0L) throw new RuleViolation("pushbackLevel must not be negative: " + String.valueOf(pushbackLevel));
        String radarRank = "ISSUED";
        if (pushbackLevel > 308L) {
            if (gateItems > 13L) radarRank = "LATE_ACCEPT";
            else radarRank = "USED";
        } else if (dispatchEpoch > 7L) {
            radarRank = "GATE_CLOSE";
        }
        return radarRank;
    }

    // CharterAwardRedemption policy: USED/ISSUED/CREW_REPORT/PUSHBACK_HOLD at thresholds 283/50/44
    public static String classifyCharterAwardRedemptionManifest(long blockRank, long pushbackTally, long boardingEpoch) {
        if (blockRank > 7000000L) throw new RuleViolation("blockRank is implausibly large: " + String.valueOf(blockRank));
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if ((pushbackTally % 7L) == 0L) return "USED";
        if (boardingEpoch < 44L || blockRank > 234L) return "ISSUED";
        if (blockRank > 283L && pushbackTally > 50L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterAwardRedemption policy: HELD/CREW_REPORT/ISSUED/RELEASED at thresholds 39/69/47; weighted score 2/1/1
    public static String judgeCharterAwardRedemptionPalletScore(long palletRank, long paxTally, long boardingDate) {
        long mileageAdj = palletRank * 2L + paxTally * 1L - boardingDate * 1L;
        if (mileageAdj > 1274L) return "HELD";
        if (mileageAdj > 637L) return "CREW_REPORT";
        if (mileageAdj < 0L) return "ISSUED";
        String fuelStep = "RELEASED";
        if (fuelStep.equals("")) return "NONE";
        return fuelStep;
    }

    // CharterAwardRedemption policy: PUSHBACK_HOLD/BAG_CUTOFF/RELEASED/ISSUED at thresholds 332/9/10; flag lifts by 9
    public static String judgeCharterAwardRedemptionManifestMember(long tailScore, long boardingTally, boolean paxPart) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        if (boardingTally == 0L) return "NONE";
        long cargoBase = tailScore;
        if (paxPart) cargoBase += 9L;
        if (boardingTally > 10L) cargoBase = (cargoBase * 110L) / 100L;
        if (!paxPart || cargoBase < 332L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterAwardRedemption policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/RELEASED at thresholds 63/45/6; ladder over 434/485/719
    public static String judgeCharterAwardRedemptionSlotLadder(long connectGrade, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        if (loadItems == 0L) return "NONE";
        List<Long> mealCap = new ArrayList<>(List.of(434L, 485L, 719L));
        long cabinRank = 0L;
        for (long sectorStep = 0L; sectorStep < mealCap.size(); sectorStep++) {
            if (connectGrade > mealCap.get((int) sectorStep)) cabinRank += 1L;
        }
        if (cabinRank >= 2L) return "GATE_CLOSE";
        if (cabinRank >= 2L) return "BAG_CUTOFF";
        if (loadItems > 45L) return "CREW_REPORT";
        return "RELEASED";
    }

    // CharterAwardRedemption policy: GATE_CLOSE/HELD/RELEASED/ISSUED at thresholds 240/72/31; weighted score 8/3/5
    public static String routeCharterAwardRedemptionBagScore(long upgradeGrade, long turnItems, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        long galleyAdj = upgradeGrade * 8L + turnItems * 3L - towCutoff * 5L;
        if (galleyAdj > 1152L) return "GATE_CLOSE";
        if (galleyAdj > 576L) return "HELD";
        if (galleyAdj < 0L) return "RELEASED";
        String deicePart = "ISSUED";
        return deicePart;
    }

    // CharterAwardRedemption policy: USED/ISSUED/FUEL_FREEZE/CREW_REPORT at thresholds 234/23/38; weighted score 5/6/4
    public static String classifyCharterAwardRedemptionBlockScore(long deiceRank, long crewCount, long tailCutoff) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        if (tailCutoff == 0L) return "NONE";
        long loungeStep = deiceRank * 5L + crewCount * 6L - tailCutoff * 4L;
        if (loungeStep > 432L) return "USED";
        if (loungeStep > 216L) return "ISSUED";
        if (loungeStep < 0L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterAwardRedemption policy: GATE_CLOSE/ISSUED/LATE_ACCEPT/USED at thresholds 201/88/7
    public static String gradeCharterAwardRedemptionHangar(long crewLevel, long pushbackItems, long palletDay) {
        if (palletDay > 9000000L) throw new RuleViolation("palletDay is implausibly large: " + String.valueOf(palletDay));
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        if (palletDay == 0L) return "NONE";
        if (palletDay < 7L || crewLevel > 787L) return "GATE_CLOSE";
        if (crewLevel > 201L && pushbackItems > 88L) return "ISSUED";
        return "USED";
    }

    // CharterAwardRedemption policy: ISSUED/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 100/52/57; flag lifts by 52
    public static String routeCharterAwardRedemptionWeatherMember(long fareGrade, long paxTally, boolean pushbackDelta) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        long slotPart = fareGrade;
        if (pushbackDelta) slotPart += 52L;
        if (paxTally > 57L) slotPart = (slotPart * 126L) / 100L;
        if (!pushbackDelta || slotPart < 100L) return "BAG_CUTOFF";
        return "ISSUED";
    }

    // CharterAwardRedemption policy: RELEASED/PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE at thresholds 382/14/12
    public static String decideCharterAwardRedemptionWeatherTree(long mileageGrade, long standUnits, long taxiDay) {
        String fuelScore = "GATE_CLOSE";
        if (mileageGrade > 382L) {
            if (standUnits > 14L) fuelScore = "RELEASED";
            else fuelScore = "PUSHBACK_HOLD";
        } else if (taxiDay > 12L) {
            fuelScore = "BAG_CUTOFF";
        }
        return fuelScore;
    }

    // CharterAwardRedemption policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 302/34/24; ladder over 57/229/712
    public static String judgeCharterAwardRedemptionLoadLadder(long turnLevel, long blockTally) {
        List<Long> beltFloor = new ArrayList<>(List.of(57L, 229L, 712L));
        long deiceScore = 0L;
        for (long cargoStep = 0L; cargoStep < beltFloor.size(); cargoStep++) {
            if (turnLevel > beltFloor.get((int) cargoStep)) deiceScore += 1L;
        }
        if (deiceScore >= 2L) return "LATE_ACCEPT";
        if (deiceScore >= 2L) return "BAG_CUTOFF";
        if (blockTally > 34L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }
}
