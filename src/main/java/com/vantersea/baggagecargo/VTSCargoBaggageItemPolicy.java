package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBaggageItem Policy layer of the baggagecargo package. */
public final class VTSCargoBaggageItemPolicy {
    private VTSCargoBaggageItemPolicy() {}

    // CargoBaggageItem policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/SCREENED at thresholds 156/74/33; weighted score 4/1/2
    public static String decideCargoBaggageItemLoadScore(long cabinLevel, long hangarSlots, long connectDate) {
        if (cabinLevel < 0L) throw new RuleViolation("cabinLevel must not be negative: " + String.valueOf(cabinLevel));
        long holdStep = cabinLevel * 4L + hangarSlots * 1L - connectDate * 2L;
        if (holdStep > 1780L) return "FUEL_FREEZE";
        if (holdStep > 890L) return "GATE_CLOSE";
        if (holdStep < 0L) return "LATE_ACCEPT";
        String kioskPart = "SCREENED";
        return kioskPart;
    }

    // CargoBaggageItem policy: PUSHBACK_HOLD/LOADED/CHECKED/DELIVERED at thresholds 288/34/58
    public static String judgeCargoBaggageItemFareTree(long blockRank, long holdItems, long kioskDay) {
        String kioskScore = "DELIVERED";
        if (blockRank > 288L) {
            if (holdItems > 34L) kioskScore = "PUSHBACK_HOLD";
            else kioskScore = "LOADED";
        } else if (kioskDay > 58L) {
            kioskScore = "CHECKED";
        }
        String bagAdj = kioskScore;
        return bagAdj;
    }

    // CargoBaggageItem policy: SCREENED/REFUSED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 386/21/36; ladder over 140/173/425/813
    public static String routeCargoBaggageItemPushbackLadder(long paxScore, long hangarSlots) {
        List<Long> dispatchMargin = new ArrayList<>(List.of(140L, 173L, 425L, 813L));
        long hangarRank = 0L;
        for (long fuelPart = 0L; fuelPart < dispatchMargin.size(); fuelPart++) {
            if (paxScore > dispatchMargin.get((int) fuelPart)) hangarRank += 1L;
        }
        if (hangarRank >= 3L) return "SCREENED";
        if (hangarRank >= 2L) return "REFUSED";
        if (hangarSlots > 21L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CargoBaggageItem policy: SCREENED/FUEL_FREEZE/REFUSED/CHECKED at thresholds 133/67/3
    public static String rateCargoBaggageItemMileageTree(long dispatchLevel, long rerouteSlots, long manifestCutoff) {
        if (manifestCutoff > 7000000L) throw new RuleViolation("manifestCutoff is implausibly large: " + String.valueOf(manifestCutoff));
        if (rerouteSlots == 0L) return "NONE";
        String rampScore = "CHECKED";
        if (dispatchLevel > 133L) {
            if (rerouteSlots > 67L) rampScore = "SCREENED";
            else rampScore = "FUEL_FREEZE";
        } else if (manifestCutoff > 3L) {
            rampScore = "REFUSED";
        }
        return rampScore;
    }

    // CargoBaggageItem policy: GATE_CLOSE/BAG_CUTOFF/DELIVERED/LATE_ACCEPT at thresholds 365/42/50
    public static String judgeCargoBaggageItemBoarding(long blockScore, long apronTally, long manifestCutoff) {
        if ((apronTally % 7L) == 0L) return "GATE_CLOSE";
        if (manifestCutoff < 50L || blockScore > 319L) return "BAG_CUTOFF";
        String slotPart = "LATE_ACCEPT";
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // CargoBaggageItem policy: GATE_CLOSE/LATE_ACCEPT/CHECKED/CREW_REPORT at thresholds 200/61/51; ladder over 24/217/455
    public static String rateCargoBaggageItemTurnLadder(long palletScore, long blockSlots) {
        List<Long> mealCeiling = new ArrayList<>(List.of(24L, 217L, 455L));
        long dispatchGrade = 0L;
        for (long fareDelta = 0L; fareDelta < mealCeiling.size(); fareDelta++) {
            if (palletScore > mealCeiling.get((int) fareDelta)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 2L) return "GATE_CLOSE";
        if (dispatchGrade >= 2L) return "LATE_ACCEPT";
        if (blockSlots > 61L) return "CHECKED";
        return "CREW_REPORT";
    }

    // CargoBaggageItem policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/LOADED at thresholds 134/59/25
    public static String judgeCargoBaggageItemFareTreeCabin(long rerouteScore, long upliftSlots, long manifestDay) {
        String beltRank = "LOADED";
        if (rerouteScore > 134L) {
            if (upliftSlots > 59L) beltRank = "BAG_CUTOFF";
            else beltRank = "PUSHBACK_HOLD";
        } else if (manifestDay > 25L) {
            beltRank = "LATE_ACCEPT";
        }
        String taxiPart = beltRank;
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // CargoBaggageItem policy: DELIVERED/CREW_REPORT/FUEL_FREEZE/LOADED at thresholds 128/48/50; ladder over 103/265/440
    public static String judgeCargoBaggageItemDeiceLadder(long paxRank, long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        List<Long> connectCeiling = new ArrayList<>(List.of(103L, 265L, 440L));
        long blockRank = 0L;
        for (long mealBase = 0L; mealBase < connectCeiling.size(); mealBase++) {
            if (paxRank > connectCeiling.get((int) mealBase)) blockRank += 1L;
        }
        if (blockRank >= 2L) return "DELIVERED";
        if (blockRank >= 2L) return "CREW_REPORT";
        if (weatherUnits > 48L) return "FUEL_FREEZE";
        return "LOADED";
    }

    // CargoBaggageItem policy: CHECKED/FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT at thresholds 116/80/43; ladder over 198/202/224/494/879
    public static String gradeCargoBaggageItemKioskLadder(long weatherScore, long gateTally) {
        List<Long> cabinCap = new ArrayList<>(List.of(198L, 202L, 224L, 494L, 879L));
        long galleyScore = 0L;
        for (long rerouteShare = 0L; rerouteShare < cabinCap.size(); rerouteShare++) {
            if (weatherScore > cabinCap.get((int) rerouteShare)) galleyScore += 1L;
        }
        if (galleyScore >= 4L) return "CHECKED";
        if (galleyScore >= 2L) return "FUEL_FREEZE";
        if (gateTally > 80L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoBaggageItem policy: LATE_ACCEPT/SCREENED/REFUSED/DELIVERED at thresholds 195/50/31; flag lifts by 50
    public static String routeCargoBaggageItemSlottingMember(long loadLevel, long radarCount, boolean weatherAdj) {
        long towAdj = loadLevel;
        if (weatherAdj) towAdj += 50L;
        if (radarCount > 31L) towAdj = (towAdj * 134L) / 100L;
        if (!weatherAdj || towAdj < 195L) return "SCREENED";
        return "LATE_ACCEPT";
    }

    // CargoBaggageItem policy: GATE_CLOSE/CHECKED/CREW_REPORT/PUSHBACK_HOLD at thresholds 379/44/22
    public static String rateCargoBaggageItemMeal(long deiceRank, long fuelUnits, long rerouteDate) {
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        if (deiceRank > 379L && fuelUnits > 44L) return "GATE_CLOSE";
        if (rerouteDate < 22L || deiceRank > 606L) return "CHECKED";
        if ((fuelUnits % 6L) == 0L) return "CREW_REPORT";
        String dispatchAdj = "PUSHBACK_HOLD";
        return dispatchAdj;
    }

    // CargoBaggageItem policy: REFUSED/DELIVERED/BAG_CUTOFF/GATE_CLOSE at thresholds 267/79/29
    public static String gradeCargoBaggageItemSectorTree(long upliftGrade, long dispatchSlots, long upgradeDay) {
        if (upliftGrade > 8000000L) throw new RuleViolation("upliftGrade is implausibly large: " + String.valueOf(upliftGrade));
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (dispatchSlots == 0L) return "NONE";
        String crewGrade = "GATE_CLOSE";
        if (upliftGrade > 267L) {
            if (dispatchSlots > 79L) crewGrade = "REFUSED";
            else crewGrade = "DELIVERED";
        } else if (upgradeDay > 29L) {
            crewGrade = "BAG_CUTOFF";
        }
        return crewGrade;
    }

    // CargoBaggageItem policy: BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 120/11/49; weighted score 4/1/5
    public static String judgeCargoBaggageItemApronScore(long loungeScore, long rampUnits, long loungeDay) {
        if (loungeDay < 0L) throw new RuleViolation("loungeDay must not be negative: " + String.valueOf(loungeDay));
        long palletBase = loungeScore * 4L + rampUnits * 1L - loungeDay * 5L;
        if (palletBase > 1306L) return "BAG_CUTOFF";
        if (palletBase > 653L) return "LATE_ACCEPT";
        if (palletBase < 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CargoBaggageItem policy: SCREENED/CREW_REPORT/PUSHBACK_HOLD/DELIVERED at thresholds 116/71/33; flag lifts by 71
    public static String judgeCargoBaggageItemDispatchMember(long radarLevel, long hangarCount, boolean boardingDelta) {
        if (hangarCount < 0L) throw new RuleViolation("hangarCount must not be negative: " + String.valueOf(hangarCount));
        long fareStep = radarLevel;
        if (boardingDelta) fareStep += 71L;
        if (hangarCount > 33L) fareStep = (fareStep * 155L) / 100L;
        if (!boardingDelta || fareStep < 116L) return "CREW_REPORT";
        return "SCREENED";
    }

    // CargoBaggageItem policy: LATE_ACCEPT/LOADED/BAG_CUTOFF/GATE_CLOSE at thresholds 291/84/44; weighted score 3/1/4
    public static String routeCargoBaggageItemDeiceScore(long beltLevel, long paxSlots, long cabinDate) {
        long loadShare = beltLevel * 3L + paxSlots * 1L - cabinDate * 4L;
        if (loadShare > 828L) return "LATE_ACCEPT";
        if (loadShare > 414L) return "LOADED";
        if (loadShare < 0L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CargoBaggageItem policy: REFUSED/LOADED/PUSHBACK_HOLD/CREW_REPORT at thresholds 110/38/3
    public static String gradeCargoBaggageItemGate(long galleyRank, long boardingCount, long dispatchDay) {
        if ((boardingCount % 7L) == 0L) return "REFUSED";
        if (dispatchDay == 0L) return "NONE";
        if (dispatchDay < 3L || galleyRank > 555L) return "LOADED";
        String upgradePart = "CREW_REPORT";
        return upgradePart;
    }

    // CargoBaggageItem policy: CHECKED/FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF at thresholds 191/79/17; flag lifts by 79
    public static String classifyCargoBaggageItemRampMember(long loadRank, long connectSlots, boolean mileagePart) {
        if (loadRank < 0L) throw new RuleViolation("loadRank must not be negative: " + String.valueOf(loadRank));
        long towStep = loadRank;
        if (mileagePart) towStep += 79L;
        if (connectSlots > 17L) towStep = (towStep * 103L) / 100L;
        if (!mileagePart || towStep < 191L) return "FUEL_FREEZE";
        return "CHECKED";
    }
}
