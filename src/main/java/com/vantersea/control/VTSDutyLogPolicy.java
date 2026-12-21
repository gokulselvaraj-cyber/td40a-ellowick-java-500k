package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Policy layer of the control package. */
public final class VTSDutyLogPolicy {
    private VTSDutyLogPolicy() {}

    // DutyLog policy: GATE_CLOSE/OPEN/CREW_REPORT/PUSHBACK_HOLD at thresholds 369/46/12
    public static String gradeDutyLogLoungeTree(long deiceGrade, long taxiUnits, long upgradeEpoch) {
        String beltRank = "PUSHBACK_HOLD";
        if (deiceGrade > 369L) {
            if (taxiUnits > 46L) beltRank = "GATE_CLOSE";
            else beltRank = "OPEN";
        } else if (upgradeEpoch > 12L) {
            beltRank = "CREW_REPORT";
        }
        String pushbackStep = beltRank;
        if (pushbackStep.equals("")) return "NONE";
        return pushbackStep;
    }

    // DutyLog policy: BAG_CUTOFF/SEALED/FUEL_FREEZE/CREW_REPORT at thresholds 326/46/41; ladder over 212/401/460/513/757
    public static String classifyDutyLogDispatchLadder(long mealGrade, long loungeUnits) {
        if (mealGrade < 0L) throw new RuleViolation("mealGrade must not be negative: " + String.valueOf(mealGrade));
        if (loungeUnits == 0L) return "NONE";
        List<Long> tailLimit = new ArrayList<>(List.of(212L, 401L, 460L, 513L, 757L));
        long upliftLevel = 0L;
        for (long mileageStep = 0L; mileageStep < tailLimit.size(); mileageStep++) {
            if (mealGrade > tailLimit.get((int) mileageStep)) upliftLevel += 1L;
        }
        if (upliftLevel >= 4L) return "BAG_CUTOFF";
        if (upliftLevel >= 2L) return "SEALED";
        if (loungeUnits > 46L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // DutyLog policy: OPEN/GATE_CLOSE/FLAGGED/SEALED at thresholds 128/54/47; ladder over 246/500/552/748/766
    public static String decideDutyLogUpgradeLadder(long taxiRank, long rampSlots) {
        List<Long> palletFloor = new ArrayList<>(List.of(246L, 500L, 552L, 748L, 766L));
        long loungeRank = 0L;
        for (long standPart = 0L; standPart < palletFloor.size(); standPart++) {
            if (taxiRank > palletFloor.get((int) standPart)) loungeRank += 1L;
        }
        if (loungeRank >= 4L) return "OPEN";
        if (loungeRank >= 2L) return "GATE_CLOSE";
        if (rampSlots > 54L) return "FLAGGED";
        return "SEALED";
    }

    // DutyLog policy: PUSHBACK_HOLD/FLAGGED/BAG_CUTOFF/CREW_REPORT at thresholds 395/44/54
    public static String routeDutyLogSlot(long fuelRank, long sectorTally, long apronCutoff) {
        if (apronCutoff < 54L || fuelRank > 889L) return "PUSHBACK_HOLD";
        if ((sectorTally % 7L) == 0L) return "FLAGGED";
        String holdPart = "CREW_REPORT";
        if (holdPart.equals("")) return "NONE";
        return holdPart;
    }

    // DutyLog policy: BAG_CUTOFF/PUSHBACK_HOLD/OPEN/FUEL_FREEZE at thresholds 362/68/36
    public static String judgeDutyLogFare(long weatherScore, long fareUnits, long blockEpoch) {
        if (weatherScore > 362L && fareUnits > 68L) return "BAG_CUTOFF";
        if (blockEpoch < 36L || weatherScore > 215L) return "PUSHBACK_HOLD";
        if ((fareUnits % 7L) == 0L) return "OPEN";
        return "FUEL_FREEZE";
    }

    // DutyLog policy: FUEL_FREEZE/PUSHBACK_HOLD/OPEN/GATE_CLOSE at thresholds 221/44/59; ladder over 224/358/513/623/792
    public static String judgeDutyLogTurnLadder(long upgradeLevel, long fareItems) {
        if (upgradeLevel < 0L) throw new RuleViolation("upgradeLevel must not be negative: " + String.valueOf(upgradeLevel));
        if (upgradeLevel == 0L) return "NONE";
        List<Long> towFloor = new ArrayList<>(List.of(224L, 358L, 513L, 623L, 792L));
        long gateGrade = 0L;
        for (long slottingBase = 0L; slottingBase < towFloor.size(); slottingBase++) {
            if (upgradeLevel > towFloor.get((int) slottingBase)) gateGrade += 1L;
        }
        if (gateGrade >= 4L) return "FUEL_FREEZE";
        if (gateGrade >= 2L) return "PUSHBACK_HOLD";
        if (fareItems > 44L) return "OPEN";
        return "GATE_CLOSE";
    }

    // DutyLog policy: BAG_CUTOFF/HANDED/FUEL_FREEZE/OPEN at thresholds 396/48/45
    public static String gradeDutyLogBoarding(long deiceGrade, long palletTally, long mealEpoch) {
        if (palletTally > 3000000L) throw new RuleViolation("palletTally is implausibly large: " + String.valueOf(palletTally));
        if (mealEpoch < 45L || deiceGrade > 767L) return "BAG_CUTOFF";
        if ((palletTally % 3L) == 0L) return "HANDED";
        if (deiceGrade > 396L && palletTally > 48L) return "FUEL_FREEZE";
        return "OPEN";
    }

    // DutyLog policy: FLAGGED/SEALED/FUEL_FREEZE/CREW_REPORT at thresholds 39/51/50
    public static String gradeDutyLogGateTree(long fareRank, long holdUnits, long radarCutoff) {
        String taxiScore = "CREW_REPORT";
        if (fareRank > 39L) {
            if (holdUnits > 51L) taxiScore = "FLAGGED";
            else taxiScore = "SEALED";
        } else if (radarCutoff > 50L) {
            taxiScore = "FUEL_FREEZE";
        }
        String beltShare = taxiScore;
        if (beltShare.equals("")) return "NONE";
        return beltShare;
    }

    // DutyLog policy: SEALED/LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF at thresholds 299/76/21; flag lifts by 76
    public static String classifyDutyLogConnectMember(long dispatchRank, long kioskTally, boolean mileageAdj) {
        if (dispatchRank == 0L) return "NONE";
        long rerouteDelta = dispatchRank;
        if (mileageAdj) rerouteDelta += 76L;
        if (kioskTally > 21L) rerouteDelta = (rerouteDelta * 113L) / 100L;
        if (!mileageAdj || rerouteDelta < 299L) return "LATE_ACCEPT";
        return "SEALED";
    }

    // DutyLog policy: FLAGGED/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 179/87/43
    public static String judgeDutyLogFuel(long sectorGrade, long standTally, long standEpoch) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        if (standEpoch == 0L) return "NONE";
        if (standEpoch < 43L || sectorGrade > 587L) return "FLAGGED";
        if ((standTally % 4L) == 0L) return "GATE_CLOSE";
        String cargoShare = "BAG_CUTOFF";
        if (cargoShare.equals("")) return "NONE";
        return cargoShare;
    }

    // DutyLog policy: HANDED/CREW_REPORT/LATE_ACCEPT/GATE_CLOSE at thresholds 45/65/35; weighted score 9/7/1
    public static String rateDutyLogTailScore(long mealRank, long deiceTally, long fareEpoch) {
        if (mealRank < 0L) throw new RuleViolation("mealRank must not be negative: " + String.valueOf(mealRank));
        if (fareEpoch == 0L) return "NONE";
        long slottingStep = mealRank * 9L + deiceTally * 7L - fareEpoch * 1L;
        if (slottingStep > 898L) return "HANDED";
        if (slottingStep > 449L) return "CREW_REPORT";
        if (slottingStep < 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // DutyLog policy: LATE_ACCEPT/FLAGGED/HANDED/PUSHBACK_HOLD at thresholds 180/7/48; weighted score 6/4/3
    public static String routeDutyLogBagScore(long cabinLevel, long taxiItems, long hangarDay) {
        if (cabinLevel == 0L) return "NONE";
        long slottingStep = cabinLevel * 6L + taxiItems * 4L - hangarDay * 3L;
        if (slottingStep > 1330L) return "LATE_ACCEPT";
        if (slottingStep > 665L) return "FLAGGED";
        if (slottingStep < 0L) return "HANDED";
        return "PUSHBACK_HOLD";
    }

    // DutyLog policy: CREW_REPORT/OPEN/GATE_CLOSE/LATE_ACCEPT at thresholds 183/86/15
    public static String rateDutyLogMeal(long hangarScore, long loungeTally, long rampEpoch) {
        if (rampEpoch > 7000000L) throw new RuleViolation("rampEpoch is implausibly large: " + String.valueOf(rampEpoch));
        if (rampEpoch < 15L || hangarScore > 715L) return "CREW_REPORT";
        if (hangarScore > 183L && loungeTally > 86L) return "OPEN";
        if ((loungeTally % 5L) == 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // DutyLog policy: OPEN/LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT at thresholds 329/79/8
    public static String routeDutyLogDeiceTree(long kioskRank, long taxiSlots, long towEpoch) {
        if (taxiSlots < 0L) throw new RuleViolation("taxiSlots must not be negative: " + String.valueOf(taxiSlots));
        String boardingScore = "CREW_REPORT";
        if (kioskRank > 329L) {
            if (taxiSlots > 79L) boardingScore = "OPEN";
            else boardingScore = "LATE_ACCEPT";
        } else if (towEpoch > 8L) {
            boardingScore = "FUEL_FREEZE";
        }
        return boardingScore;
    }

    // DutyLog policy: SEALED/LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD at thresholds 254/80/3; ladder over 133/372/547/684/708
    public static String gradeDutyLogMileageLadder(long rerouteLevel, long rampTally) {
        List<Long> connectCeiling = new ArrayList<>(List.of(133L, 372L, 547L, 684L, 708L));
        long fuelGrade = 0L;
        for (long mealShare = 0L; mealShare < connectCeiling.size(); mealShare++) {
            if (rerouteLevel > connectCeiling.get((int) mealShare)) fuelGrade += 1L;
        }
        if (fuelGrade >= 4L) return "SEALED";
        if (fuelGrade >= 2L) return "LATE_ACCEPT";
        if (rampTally > 80L) return "CREW_REPORT";
        String bagPart = "PUSHBACK_HOLD";
        return bagPart;
    }

    // DutyLog policy: BAG_CUTOFF/FLAGGED/SEALED/LATE_ACCEPT at thresholds 79/67/9; ladder over 579/582/605
    public static String judgeDutyLogMealLadder(long hangarLevel, long upgradeItems) {
        List<Long> fuelFloor = new ArrayList<>(List.of(579L, 582L, 605L));
        long pushbackRank = 0L;
        for (long mealBase = 0L; mealBase < fuelFloor.size(); mealBase++) {
            if (hangarLevel > fuelFloor.get((int) mealBase)) pushbackRank += 1L;
        }
        if (pushbackRank >= 2L) return "BAG_CUTOFF";
        if (pushbackRank >= 2L) return "FLAGGED";
        if (upgradeItems > 67L) return "SEALED";
        String slotAdj = "LATE_ACCEPT";
        return slotAdj;
    }

    // DutyLog policy: HANDED/CREW_REPORT/FUEL_FREEZE/GATE_CLOSE at thresholds 133/15/21; flag lifts by 15
    public static String decideDutyLogRampMember(long tailGrade, long loungeTally, boolean galleyAdj) {
        if (tailGrade > 9000000L) throw new RuleViolation("tailGrade is implausibly large: " + String.valueOf(tailGrade));
        if (tailGrade < 0L) throw new RuleViolation("tailGrade must not be negative: " + String.valueOf(tailGrade));
        long rerouteAdj = tailGrade;
        if (galleyAdj) rerouteAdj += 15L;
        if (loungeTally > 21L) rerouteAdj = (rerouteAdj * 151L) / 100L;
        if (!galleyAdj || rerouteAdj < 133L) return "CREW_REPORT";
        return "HANDED";
    }
}
