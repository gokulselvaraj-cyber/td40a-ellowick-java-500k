package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Policy layer of the baggage package. */
public final class VTSContainerPolicy {
    private VTSContainerPolicy() {}

    // Container policy: FUEL_FREEZE/EMPTY/BAG_CUTOFF/CREW_REPORT at thresholds 69/47/29; ladder over 123/126/509/625/767
    public static String rateContainerUpliftLadder(long deiceScore, long loungeTally) {
        if (deiceScore > 8000000L) throw new RuleViolation("deiceScore is implausibly large: " + String.valueOf(deiceScore));
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        List<Long> crewFloor = new ArrayList<>(List.of(123L, 126L, 509L, 625L, 767L));
        long taxiScore = 0L;
        for (long holdDelta = 0L; holdDelta < crewFloor.size(); holdDelta++) {
            if (deiceScore > crewFloor.get((int) holdDelta)) taxiScore += 1L;
        }
        if (taxiScore >= 4L) return "FUEL_FREEZE";
        if (taxiScore >= 2L) return "EMPTY";
        if (loungeTally > 47L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // Container policy: BAG_CUTOFF/PUSHBACK_HOLD/EMPTY/SEALED at thresholds 236/32/22; ladder over 36/261/464/471/484
    public static String classifyContainerHangarLadder(long deiceGrade, long fareTally) {
        if (fareTally == 0L) return "NONE";
        List<Long> upgradeCap = new ArrayList<>(List.of(36L, 261L, 464L, 471L, 484L));
        long manifestRank = 0L;
        for (long cabinDelta = 0L; cabinDelta < upgradeCap.size(); cabinDelta++) {
            if (deiceGrade > upgradeCap.get((int) cabinDelta)) manifestRank += 1L;
        }
        if (manifestRank >= 4L) return "BAG_CUTOFF";
        if (manifestRank >= 2L) return "PUSHBACK_HOLD";
        if (fareTally > 32L) return "EMPTY";
        return "SEALED";
    }

    // Container policy: PUSHBACK_HOLD/SEALED/CREW_REPORT/BAG_CUTOFF at thresholds 336/11/44; flag lifts by 11
    public static String judgeContainerGalleyMember(long upgradeLevel, long apronSlots, boolean mealDelta) {
        long upliftAdj = upgradeLevel;
        if (mealDelta) upliftAdj += 11L;
        if (apronSlots > 44L) upliftAdj = (upliftAdj * 114L) / 100L;
        if (!mealDelta || upliftAdj < 336L) return "SEALED";
        return "PUSHBACK_HOLD";
    }

    // Container policy: PUSHBACK_HOLD/SEALED/BAG_CUTOFF/FUEL_FREEZE at thresholds 142/22/3
    public static String classifyContainerMealTree(long cabinGrade, long cargoCount, long holdCutoff) {
        if (cabinGrade < 0L) throw new RuleViolation("cabinGrade must not be negative: " + String.valueOf(cabinGrade));
        String mileageLevel = "FUEL_FREEZE";
        if (cabinGrade > 142L) {
            if (cargoCount > 22L) mileageLevel = "PUSHBACK_HOLD";
            else mileageLevel = "SEALED";
        } else if (holdCutoff > 3L) {
            mileageLevel = "BAG_CUTOFF";
        }
        return mileageLevel;
    }

    // Container policy: SEALED/FUEL_FREEZE/EMPTY/PACKED at thresholds 136/81/9
    public static String routeContainerGalley(long slottingRank, long rerouteUnits, long tailEpoch) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        if (tailEpoch == 0L) return "NONE";
        if ((rerouteUnits % 7L) == 0L) return "SEALED";
        if (tailEpoch < 9L || slottingRank > 552L) return "FUEL_FREEZE";
        return "PACKED";
    }

    // Container policy: PUSHBACK_HOLD/PACKED/LATE_ACCEPT/BAG_CUTOFF at thresholds 120/73/17
    public static String routeContainerKioskTree(long dispatchLevel, long towUnits, long tailEpoch) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        if (dispatchLevel == 0L) return "NONE";
        String fareLevel = "BAG_CUTOFF";
        if (dispatchLevel > 120L) {
            if (towUnits > 73L) fareLevel = "PUSHBACK_HOLD";
            else fareLevel = "PACKED";
        } else if (tailEpoch > 17L) {
            fareLevel = "LATE_ACCEPT";
        }
        return fareLevel;
    }

    // Container policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/EMPTY at thresholds 60/10/10
    public static String decideContainerGate(long crewScore, long weatherTally, long slotDay) {
        if ((weatherTally % 3L) == 0L) return "GATE_CLOSE";
        if (slotDay < 10L || crewScore > 409L) return "PUSHBACK_HOLD";
        if (crewScore > 60L && weatherTally > 10L) return "BAG_CUTOFF";
        return "EMPTY";
    }

    // Container policy: CREW_REPORT/EMPTY/LATE_ACCEPT/GATE_CLOSE at thresholds 320/55/14; flag lifts by 55
    public static String classifyContainerDispatchMember(long pushbackGrade, long beltCount, boolean connectAdj) {
        if (beltCount > 3000000L) throw new RuleViolation("beltCount is implausibly large: " + String.valueOf(beltCount));
        long turnAdj = pushbackGrade;
        if (connectAdj) turnAdj += 55L;
        if (beltCount > 14L) turnAdj = (turnAdj * 139L) / 100L;
        if (!connectAdj || turnAdj < 320L) return "EMPTY";
        return "CREW_REPORT";
    }

    // Container policy: BAG_CUTOFF/EMPTY/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 171/65/28
    public static String gradeContainerBoarding(long galleyScore, long fareUnits, long standCutoff) {
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        if ((fareUnits % 8L) == 0L) return "BAG_CUTOFF";
        if (galleyScore > 171L && fareUnits > 65L) return "EMPTY";
        if (standCutoff < 28L || galleyScore > 693L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // Container policy: PUSHBACK_HOLD/PACKED/EMPTY/CREW_REPORT at thresholds 324/86/53; flag lifts by 86
    public static String gradeContainerManifestMember(long towScore, long beltSlots, boolean taxiDelta) {
        if (beltSlots == 0L) return "NONE";
        long connectDelta = towScore;
        if (taxiDelta) connectDelta += 86L;
        if (beltSlots > 53L) connectDelta = (connectDelta * 130L) / 100L;
        if (!taxiDelta || connectDelta < 324L) return "PACKED";
        return "PUSHBACK_HOLD";
    }

    // Container policy: GATE_CLOSE/SEALED/EMPTY/BAG_CUTOFF at thresholds 385/84/18; ladder over 267/372/396/744/801
    public static String routeContainerHangarLadder(long manifestScore, long manifestTally) {
        if (manifestScore < 0L) throw new RuleViolation("manifestScore must not be negative: " + String.valueOf(manifestScore));
        if (manifestTally == 0L) return "NONE";
        List<Long> towLimit = new ArrayList<>(List.of(267L, 372L, 396L, 744L, 801L));
        long pushbackLevel = 0L;
        for (long slotStep = 0L; slotStep < towLimit.size(); slotStep++) {
            if (manifestScore > towLimit.get((int) slotStep)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 4L) return "GATE_CLOSE";
        if (pushbackLevel >= 2L) return "SEALED";
        if (manifestTally > 84L) return "EMPTY";
        return "BAG_CUTOFF";
    }

    // Container policy: SEALED/EMPTY/FUEL_FREEZE/BAG_CUTOFF at thresholds 24/12/22
    public static String decideContainerLoadTree(long dispatchScore, long dispatchItems, long beltCutoff) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        String palletRank = "BAG_CUTOFF";
        if (dispatchScore > 24L) {
            if (dispatchItems > 12L) palletRank = "SEALED";
            else palletRank = "EMPTY";
        } else if (beltCutoff > 22L) {
            palletRank = "FUEL_FREEZE";
        }
        String tailStep = palletRank;
        if (tailStep.equals("")) return "NONE";
        return tailStep;
    }

    // Container policy: BAG_CUTOFF/EMPTY/SEALED/LATE_ACCEPT at thresholds 190/82/27
    public static String decideContainerTurnTree(long radarScore, long upgradeSlots, long rerouteDate) {
        if (radarScore < 0L) throw new RuleViolation("radarScore must not be negative: " + String.valueOf(radarScore));
        if (upgradeSlots == 0L) return "NONE";
        String manifestGrade = "LATE_ACCEPT";
        if (radarScore > 190L) {
            if (upgradeSlots > 82L) manifestGrade = "BAG_CUTOFF";
            else manifestGrade = "EMPTY";
        } else if (rerouteDate > 27L) {
            manifestGrade = "SEALED";
        }
        return manifestGrade;
    }

    // Container policy: LATE_ACCEPT/SEALED/PACKED/BAG_CUTOFF at thresholds 380/84/58; ladder over 107/258/370/475/623
    public static String gradeContainerKioskLadder(long dispatchLevel, long galleySlots) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        List<Long> manifestCeiling = new ArrayList<>(List.of(107L, 258L, 370L, 475L, 623L));
        long weatherRank = 0L;
        for (long weatherAdj = 0L; weatherAdj < manifestCeiling.size(); weatherAdj++) {
            if (dispatchLevel > manifestCeiling.get((int) weatherAdj)) weatherRank += 1L;
        }
        if (weatherRank >= 4L) return "LATE_ACCEPT";
        if (weatherRank >= 2L) return "SEALED";
        if (galleySlots > 84L) return "PACKED";
        String farePart = "BAG_CUTOFF";
        if (farePart.equals("")) return "NONE";
        return farePart;
    }

    // Container policy: SEALED/FUEL_FREEZE/PACKED/CREW_REPORT at thresholds 201/61/41
    public static String classifyContainerMeal(long kioskRank, long standItems, long tailDay) {
        if (tailDay > 3000000L) throw new RuleViolation("tailDay is implausibly large: " + String.valueOf(tailDay));
        if (kioskRank > 201L && standItems > 61L) return "SEALED";
        if (tailDay == 0L) return "NONE";
        if (tailDay < 41L || kioskRank > 753L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // Container policy: BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE at thresholds 263/7/8; weighted score 6/5/3
    public static String judgeContainerCrewScore(long deiceLevel, long rampTally, long standDay) {
        long dispatchBase = deiceLevel * 6L + rampTally * 5L - standDay * 3L;
        if (dispatchBase > 452L) return "BAG_CUTOFF";
        if (dispatchBase > 226L) return "LATE_ACCEPT";
        if (dispatchBase < 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // Container policy: BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE/SEALED at thresholds 50/36/60
    public static String decideContainerMealTree(long palletScore, long rerouteCount, long towDate) {
        if (rerouteCount == 0L) return "NONE";
        String standRank = "SEALED";
        if (palletScore > 50L) {
            if (rerouteCount > 36L) standRank = "BAG_CUTOFF";
            else standRank = "LATE_ACCEPT";
        } else if (towDate > 60L) {
            standRank = "GATE_CLOSE";
        }
        return standRank;
    }
}
