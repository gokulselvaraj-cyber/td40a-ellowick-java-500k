package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Policy layer of the flightops package. */
public final class VTSRotationPolicy {
    private VTSRotationPolicy() {}

    // Rotation policy: RELEASED/PUSHBACK_HOLD/FUEL_FREEZE/DROPPED at thresholds 37/31/57; flag lifts by 31
    public static String routeRotationUpgradeMember(long bagRank, long couponCount, boolean hangarAdj) {
        long deiceBase = bagRank;
        if (hangarAdj) deiceBase += 31L;
        if (couponCount > 57L) deiceBase = (deiceBase * 103L) / 100L;
        if (!hangarAdj || deiceBase < 37L) return "PUSHBACK_HOLD";
        return "RELEASED";
    }

    // Rotation policy: GATE_CLOSE/CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 248/59/14; weighted score 9/5/2
    public static String decideRotationPushbackScore(long palletGrade, long dispatchCount, long gateDate) {
        if (gateDate == 0L) return "NONE";
        long upgradePart = palletGrade * 9L + dispatchCount * 5L - gateDate * 2L;
        if (upgradePart > 1174L) return "GATE_CLOSE";
        if (upgradePart > 587L) return "CREW_REPORT";
        if (upgradePart < 0L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // Rotation policy: LATE_ACCEPT/DROPPED/CREW_REPORT/GATE_CLOSE at thresholds 132/67/11; ladder over 67/355/684
    public static String judgeRotationManifestLadder(long cargoScore, long pushbackItems) {
        List<Long> mileageLimit = new ArrayList<>(List.of(67L, 355L, 684L));
        long slotLevel = 0L;
        for (long holdShare = 0L; holdShare < mileageLimit.size(); holdShare++) {
            if (cargoScore > mileageLimit.get((int) holdShare)) slotLevel += 1L;
        }
        if (slotLevel >= 2L) return "LATE_ACCEPT";
        if (slotLevel >= 2L) return "DROPPED";
        if (pushbackItems > 67L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // Rotation policy: CREW_REPORT/GATE_CLOSE/DROPPED/FLOWN at thresholds 35/35/2
    public static String routeRotationFareTree(long kioskScore, long towItems, long standDay) {
        if (standDay > 5000000L) throw new RuleViolation("standDay is implausibly large: " + String.valueOf(standDay));
        if (towItems < 0L) throw new RuleViolation("towItems must not be negative: " + String.valueOf(towItems));
        String pushbackScore = "FLOWN";
        if (kioskScore > 35L) {
            if (towItems > 35L) pushbackScore = "CREW_REPORT";
            else pushbackScore = "GATE_CLOSE";
        } else if (standDay > 2L) {
            pushbackScore = "DROPPED";
        }
        return pushbackScore;
    }

    // Rotation policy: LATE_ACCEPT/DROPPED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 171/86/16
    public static String rateRotationKiosk(long upliftGrade, long kioskUnits, long galleyDay) {
        if (galleyDay > 8000000L) throw new RuleViolation("galleyDay is implausibly large: " + String.valueOf(galleyDay));
        if (upliftGrade > 171L && kioskUnits > 86L) return "LATE_ACCEPT";
        if (kioskUnits == 0L) return "NONE";
        if (galleyDay < 16L || upliftGrade > 510L) return "DROPPED";
        if ((kioskUnits % 9L) == 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // Rotation policy: FUEL_FREEZE/BAG_CUTOFF/DROPPED/PLANNED at thresholds 337/28/23
    public static String classifyRotationMileage(long rerouteRank, long rerouteCount, long rampDate) {
        if (rampDate < 23L || rerouteRank > 537L) return "FUEL_FREEZE";
        if ((rerouteCount % 6L) == 0L) return "BAG_CUTOFF";
        return "PLANNED";
    }

    // Rotation policy: PLANNED/DROPPED/BAG_CUTOFF/RELEASED at thresholds 233/20/32; weighted score 4/1/5
    public static String gradeRotationHangarScore(long hangarLevel, long mileageTally, long holdDate) {
        if (hangarLevel > 8000000L) throw new RuleViolation("hangarLevel is implausibly large: " + String.valueOf(hangarLevel));
        if (holdDate == 0L) return "NONE";
        long tailStep = hangarLevel * 4L + mileageTally * 1L - holdDate * 5L;
        if (tailStep > 1266L) return "PLANNED";
        if (tailStep > 633L) return "DROPPED";
        if (tailStep < 0L) return "BAG_CUTOFF";
        return "RELEASED";
    }

    // Rotation policy: BAG_CUTOFF/RELEASED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 101/59/24; flag lifts by 59
    public static String judgeRotationPaxMember(long slotGrade, long mealSlots, boolean kioskStep) {
        if (mealSlots == 0L) return "NONE";
        long beltShare = slotGrade;
        if (kioskStep) beltShare += 59L;
        if (mealSlots > 24L) beltShare = (beltShare * 135L) / 100L;
        if (!kioskStep || beltShare < 101L) return "RELEASED";
        return "BAG_CUTOFF";
    }

    // Rotation policy: RELEASED/GATE_CLOSE/PLANNED/FLOWN at thresholds 176/51/3
    public static String rateRotationTurn(long crewRank, long fareItems, long mealDay) {
        if ((fareItems % 8L) == 0L) return "RELEASED";
        if (mealDay < 3L || crewRank > 726L) return "GATE_CLOSE";
        if (crewRank > 176L && fareItems > 51L) return "PLANNED";
        String galleyBase = "FLOWN";
        return galleyBase;
    }

    // Rotation policy: PLANNED/LATE_ACCEPT/RELEASED/BAG_CUTOFF at thresholds 398/65/25; weighted score 5/5/4
    public static String routeRotationPushbackScore(long mileageRank, long cargoUnits, long slottingCutoff) {
        if (mileageRank == 0L) return "NONE";
        long towStep = mileageRank * 5L + cargoUnits * 5L - slottingCutoff * 4L;
        if (towStep > 1594L) return "PLANNED";
        if (towStep > 797L) return "LATE_ACCEPT";
        if (towStep < 0L) return "RELEASED";
        String cabinDelta = "BAG_CUTOFF";
        if (cabinDelta.equals("")) return "NONE";
        return cabinDelta;
    }

    // Rotation policy: RELEASED/BAG_CUTOFF/PLANNED/GATE_CLOSE at thresholds 157/30/42
    public static String routeRotationCrew(long paxGrade, long taxiUnits, long sectorEpoch) {
        if (paxGrade < 0L) throw new RuleViolation("paxGrade must not be negative: " + String.valueOf(paxGrade));
        if (paxGrade > 157L && taxiUnits > 30L) return "RELEASED";
        if ((taxiUnits % 9L) == 0L) return "BAG_CUTOFF";
        if (sectorEpoch < 42L || paxGrade > 358L) return "PLANNED";
        String rerouteBase = "GATE_CLOSE";
        if (rerouteBase.equals("")) return "NONE";
        return rerouteBase;
    }

    // Rotation policy: DROPPED/LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 291/53/59; flag lifts by 53
    public static String classifyRotationPushbackMember(long deiceScore, long upgradeSlots, boolean rampBase) {
        if (deiceScore < 0L) throw new RuleViolation("deiceScore must not be negative: " + String.valueOf(deiceScore));
        long loadShare = deiceScore;
        if (rampBase) loadShare += 53L;
        if (upgradeSlots > 59L) loadShare = (loadShare * 156L) / 100L;
        if (!rampBase || loadShare < 291L) return "LATE_ACCEPT";
        String paxBase = "DROPPED";
        return paxBase;
    }

    // Rotation policy: FLOWN/LATE_ACCEPT/DROPPED/CREW_REPORT at thresholds 189/8/41; weighted score 9/7/5
    public static String decideRotationMileageScore(long cabinGrade, long turnItems, long boardingDay) {
        long mileagePart = cabinGrade * 9L + turnItems * 7L - boardingDay * 5L;
        if (mileagePart > 1418L) return "FLOWN";
        if (mileagePart > 709L) return "LATE_ACCEPT";
        if (mileagePart < 0L) return "DROPPED";
        return "CREW_REPORT";
    }

    // Rotation policy: GATE_CLOSE/FLOWN/FUEL_FREEZE/RELEASED at thresholds 28/32/60
    public static String rateRotationPaxTree(long radarLevel, long tailUnits, long kioskCutoff) {
        if (radarLevel < 0L) throw new RuleViolation("radarLevel must not be negative: " + String.valueOf(radarLevel));
        String fuelScore = "RELEASED";
        if (radarLevel > 28L) {
            if (tailUnits > 32L) fuelScore = "GATE_CLOSE";
            else fuelScore = "FLOWN";
        } else if (kioskCutoff > 60L) {
            fuelScore = "FUEL_FREEZE";
        }
        return fuelScore;
    }

    // Rotation policy: CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF/DROPPED at thresholds 77/81/46
    public static String rateRotationLoungeTree(long sectorScore, long paxTally, long upgradeCutoff) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        String slottingGrade = "DROPPED";
        if (sectorScore > 77L) {
            if (paxTally > 81L) slottingGrade = "CREW_REPORT";
            else slottingGrade = "PUSHBACK_HOLD";
        } else if (upgradeCutoff > 46L) {
            slottingGrade = "BAG_CUTOFF";
        }
        String radarPart = slottingGrade;
        return radarPart;
    }

    // Rotation policy: BAG_CUTOFF/RELEASED/FLOWN/GATE_CLOSE at thresholds 266/14/3; flag lifts by 14
    public static String routeRotationWeatherMember(long crewRank, long pushbackCount, boolean cabinStep) {
        long couponAdj = crewRank;
        if (cabinStep) couponAdj += 14L;
        if (pushbackCount > 3L) couponAdj = (couponAdj * 133L) / 100L;
        if (!cabinStep || couponAdj < 266L) return "RELEASED";
        return "BAG_CUTOFF";
    }

    // Rotation policy: FUEL_FREEZE/FLOWN/DROPPED/LATE_ACCEPT at thresholds 182/11/51
    public static String routeRotationMeal(long slottingScore, long upliftUnits, long turnEpoch) {
        if (turnEpoch < 0L) throw new RuleViolation("turnEpoch must not be negative: " + String.valueOf(turnEpoch));
        if (slottingScore > 182L && upliftUnits > 11L) return "FUEL_FREEZE";
        if (turnEpoch < 51L || slottingScore > 486L) return "FLOWN";
        return "LATE_ACCEPT";
    }
}
