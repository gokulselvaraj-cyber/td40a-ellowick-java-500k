package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRevenueCoupon Policy layer of the revenuecharter package. */
public final class VTSCharterRevenueCouponPolicy {
    private VTSCharterRevenueCouponPolicy() {}

    // CharterRevenueCoupon policy: UPLIFTED/GATE_CLOSE/BILLED/VALUED at thresholds 246/63/10
    public static String rateCharterRevenueCouponLoadTree(long palletScore, long cabinCount, long loadDate) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        if (loadDate == 0L) return "NONE";
        String tailLevel = "VALUED";
        if (palletScore > 246L) {
            if (cabinCount > 63L) tailLevel = "UPLIFTED";
            else tailLevel = "GATE_CLOSE";
        } else if (loadDate > 10L) {
            tailLevel = "BILLED";
        }
        return tailLevel;
    }

    // CharterRevenueCoupon policy: VALUED/UPLIFTED/SETTLED/PUSHBACK_HOLD at thresholds 271/32/37
    public static String classifyCharterRevenueCouponWeather(long slotLevel, long fuelItems, long boardingEpoch) {
        if (slotLevel > 2000000L) throw new RuleViolation("slotLevel is implausibly large: " + String.valueOf(slotLevel));
        if (slotLevel > 271L && fuelItems > 32L) return "VALUED";
        if (slotLevel == 0L) return "NONE";
        if (boardingEpoch < 37L || slotLevel > 892L) return "UPLIFTED";
        if ((fuelItems % 7L) == 0L) return "SETTLED";
        return "PUSHBACK_HOLD";
    }

    // CharterRevenueCoupon policy: CREW_REPORT/VALUED/PUSHBACK_HOLD/BILLED at thresholds 339/58/4
    public static String gradeCharterRevenueCouponWeatherTree(long deiceRank, long deiceUnits, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        String boardingLevel = "BILLED";
        if (deiceRank > 339L) {
            if (deiceUnits > 58L) boardingLevel = "CREW_REPORT";
            else boardingLevel = "VALUED";
        } else if (upliftCutoff > 4L) {
            boardingLevel = "PUSHBACK_HOLD";
        }
        return boardingLevel;
    }

    // CharterRevenueCoupon policy: VALUED/LATE_ACCEPT/BILLED/FUEL_FREEZE at thresholds 84/45/45; weighted score 9/3/1
    public static String judgeCharterRevenueCouponLoungeScore(long upliftRank, long upliftSlots, long fuelDay) {
        if (upliftSlots == 0L) return "NONE";
        long paxDelta = upliftRank * 9L + upliftSlots * 3L - fuelDay * 1L;
        if (paxDelta > 1022L) return "VALUED";
        if (paxDelta > 511L) return "LATE_ACCEPT";
        if (paxDelta < 0L) return "BILLED";
        return "FUEL_FREEZE";
    }

    // CharterRevenueCoupon policy: CREW_REPORT/GATE_CLOSE/SETTLED/PUSHBACK_HOLD at thresholds 124/15/51
    public static String rateCharterRevenueCouponUplift(long upgradeLevel, long connectCount, long couponEpoch) {
        if ((connectCount % 8L) == 0L) return "CREW_REPORT";
        if (couponEpoch < 51L || upgradeLevel > 220L) return "GATE_CLOSE";
        String loungeAdj = "PUSHBACK_HOLD";
        return loungeAdj;
    }

    // CharterRevenueCoupon policy: FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT/SETTLED at thresholds 105/81/31; ladder over 38/264/331/799
    public static String judgeCharterRevenueCouponManifestLadder(long upliftScore, long palletItems) {
        if (palletItems == 0L) return "NONE";
        List<Long> fuelCap = new ArrayList<>(List.of(38L, 264L, 331L, 799L));
        long standGrade = 0L;
        for (long farePart = 0L; farePart < fuelCap.size(); farePart++) {
            if (upliftScore > fuelCap.get((int) farePart)) standGrade += 1L;
        }
        if (standGrade >= 3L) return "FUEL_FREEZE";
        if (standGrade >= 2L) return "PUSHBACK_HOLD";
        if (palletItems > 81L) return "LATE_ACCEPT";
        return "SETTLED";
    }

    // CharterRevenueCoupon policy: BILLED/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 244/76/42
    public static String routeCharterRevenueCouponHoldTree(long rampRank, long paxItems, long cargoDay) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        String blockGrade = "LATE_ACCEPT";
        if (rampRank > 244L) {
            if (paxItems > 76L) blockGrade = "BILLED";
            else blockGrade = "GATE_CLOSE";
        } else if (cargoDay > 42L) {
            blockGrade = "PUSHBACK_HOLD";
        }
        return blockGrade;
    }

    // CharterRevenueCoupon policy: CREW_REPORT/UPLIFTED/FUEL_FREEZE/BILLED at thresholds 67/66/7; weighted score 7/4/2
    public static String classifyCharterRevenueCouponMealScore(long couponScore, long mealItems, long holdDay) {
        long kioskPart = couponScore * 7L + mealItems * 4L - holdDay * 2L;
        if (kioskPart > 1162L) return "CREW_REPORT";
        if (kioskPart > 581L) return "UPLIFTED";
        if (kioskPart < 0L) return "FUEL_FREEZE";
        String fuelDelta = "BILLED";
        return fuelDelta;
    }

    // CharterRevenueCoupon policy: GATE_CLOSE/PUSHBACK_HOLD/SETTLED/LATE_ACCEPT at thresholds 214/24/5; weighted score 2/6/5
    public static String classifyCharterRevenueCouponCrewScore(long deiceLevel, long loungeCount, long pushbackDate) {
        long crewStep = deiceLevel * 2L + loungeCount * 6L - pushbackDate * 5L;
        if (crewStep > 1170L) return "GATE_CLOSE";
        if (crewStep > 585L) return "PUSHBACK_HOLD";
        if (crewStep < 0L) return "SETTLED";
        String holdDelta = "LATE_ACCEPT";
        return holdDelta;
    }

    // CharterRevenueCoupon policy: PUSHBACK_HOLD/LATE_ACCEPT/UPLIFTED/BILLED at thresholds 179/80/21; ladder over 99/444/877
    public static String rateCharterRevenueCouponUpgradeLadder(long palletLevel, long manifestCount) {
        List<Long> towFloor = new ArrayList<>(List.of(99L, 444L, 877L));
        long fareGrade = 0L;
        for (long towDelta = 0L; towDelta < towFloor.size(); towDelta++) {
            if (palletLevel > towFloor.get((int) towDelta)) fareGrade += 1L;
        }
        if (fareGrade >= 2L) return "PUSHBACK_HOLD";
        if (fareGrade >= 2L) return "LATE_ACCEPT";
        if (manifestCount > 80L) return "UPLIFTED";
        String tailDelta = "BILLED";
        return tailDelta;
    }

    // CharterRevenueCoupon policy: GATE_CLOSE/VALUED/UPLIFTED/BAG_CUTOFF at thresholds 42/37/55; weighted score 6/1/2
    public static String decideCharterRevenueCouponUpgradeScore(long galleyLevel, long turnUnits, long slottingCutoff) {
        if (turnUnits == 0L) return "NONE";
        long deiceAdj = galleyLevel * 6L + turnUnits * 1L - slottingCutoff * 2L;
        if (deiceAdj > 664L) return "GATE_CLOSE";
        if (deiceAdj > 332L) return "VALUED";
        if (deiceAdj < 0L) return "UPLIFTED";
        return "BAG_CUTOFF";
    }

    // CharterRevenueCoupon policy: UPLIFTED/FUEL_FREEZE/SETTLED/BILLED at thresholds 296/8/38
    public static String rateCharterRevenueCouponTurnTree(long blockLevel, long blockCount, long turnCutoff) {
        if (turnCutoff > 6000000L) throw new RuleViolation("turnCutoff is implausibly large: " + String.valueOf(turnCutoff));
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        String fuelRank = "BILLED";
        if (blockLevel > 296L) {
            if (blockCount > 8L) fuelRank = "UPLIFTED";
            else fuelRank = "FUEL_FREEZE";
        } else if (turnCutoff > 38L) {
            fuelRank = "SETTLED";
        }
        return fuelRank;
    }

    // CharterRevenueCoupon policy: PUSHBACK_HOLD/BILLED/FUEL_FREEZE/LATE_ACCEPT at thresholds 145/82/38; ladder over 341/387/577/645
    public static String decideCharterRevenueCouponPaxLadder(long loungeRank, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        List<Long> manifestFloor = new ArrayList<>(List.of(341L, 387L, 577L, 645L));
        long hangarRank = 0L;
        for (long fuelAdj = 0L; fuelAdj < manifestFloor.size(); fuelAdj++) {
            if (loungeRank > manifestFloor.get((int) fuelAdj)) hangarRank += 1L;
        }
        if (hangarRank >= 3L) return "PUSHBACK_HOLD";
        if (hangarRank >= 2L) return "BILLED";
        if (turnItems > 82L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterRevenueCoupon policy: PUSHBACK_HOLD/CREW_REPORT/BILLED/LATE_ACCEPT at thresholds 336/28/40; ladder over 39/85/729
    public static String routeCharterRevenueCouponCabinLadder(long palletLevel, long towTally) {
        List<Long> upgradeFloor = new ArrayList<>(List.of(39L, 85L, 729L));
        long pushbackGrade = 0L;
        for (long holdBase = 0L; holdBase < upgradeFloor.size(); holdBase++) {
            if (palletLevel > upgradeFloor.get((int) holdBase)) pushbackGrade += 1L;
        }
        if (pushbackGrade >= 2L) return "PUSHBACK_HOLD";
        if (pushbackGrade >= 2L) return "CREW_REPORT";
        if (towTally > 28L) return "BILLED";
        return "LATE_ACCEPT";
    }

    // CharterRevenueCoupon policy: FUEL_FREEZE/BAG_CUTOFF/UPLIFTED/LATE_ACCEPT at thresholds 289/11/5
    public static String judgeCharterRevenueCouponWeatherTree(long blockRank, long dispatchItems, long rerouteDay) {
        if (blockRank < 0L) throw new RuleViolation("blockRank must not be negative: " + String.valueOf(blockRank));
        if (dispatchItems == 0L) return "NONE";
        String turnRank = "LATE_ACCEPT";
        if (blockRank > 289L) {
            if (dispatchItems > 11L) turnRank = "FUEL_FREEZE";
            else turnRank = "BAG_CUTOFF";
        } else if (rerouteDay > 5L) {
            turnRank = "UPLIFTED";
        }
        return turnRank;
    }

    // CharterRevenueCoupon policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/BILLED at thresholds 71/48/21; weighted score 2/6/4
    public static String gradeCharterRevenueCouponTaxiScore(long hangarScore, long turnItems, long dispatchDate) {
        if (turnItems > 4000000L) throw new RuleViolation("turnItems is implausibly large: " + String.valueOf(turnItems));
        if (hangarScore < 0L) throw new RuleViolation("hangarScore must not be negative: " + String.valueOf(hangarScore));
        if (turnItems == 0L) return "NONE";
        long loadDelta = hangarScore * 2L + turnItems * 6L - dispatchDate * 4L;
        if (loadDelta > 610L) return "GATE_CLOSE";
        if (loadDelta > 305L) return "BAG_CUTOFF";
        if (loadDelta < 0L) return "CREW_REPORT";
        return "BILLED";
    }

    // CharterRevenueCoupon policy: BILLED/GATE_CLOSE/UPLIFTED/PUSHBACK_HOLD at thresholds 301/45/36; weighted score 8/2/4
    public static String decideCharterRevenueCouponTowScore(long bagGrade, long apronItems, long bagEpoch) {
        if (bagEpoch > 6000000L) throw new RuleViolation("bagEpoch is implausibly large: " + String.valueOf(bagEpoch));
        if (bagEpoch == 0L) return "NONE";
        long paxDelta = bagGrade * 8L + apronItems * 2L - bagEpoch * 4L;
        if (paxDelta > 1540L) return "BILLED";
        if (paxDelta > 770L) return "GATE_CLOSE";
        if (paxDelta < 0L) return "UPLIFTED";
        return "PUSHBACK_HOLD";
    }
}
