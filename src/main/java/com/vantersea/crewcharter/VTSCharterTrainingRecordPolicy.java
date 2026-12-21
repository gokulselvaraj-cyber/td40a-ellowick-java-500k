package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Policy layer of the crewcharter package. */
public final class VTSCharterTrainingRecordPolicy {
    private VTSCharterTrainingRecordPolicy() {}

    // CharterTrainingRecord policy: BOOKED/COMPLETED/CREW_REPORT/FUEL_FREEZE at thresholds 290/42/45; flag lifts by 42
    public static String routeCharterTrainingRecordManifestMember(long crewScore, long deiceSlots, boolean manifestDelta) {
        long gateBase = crewScore;
        if (manifestDelta) gateBase += 42L;
        if (deiceSlots > 45L) gateBase = (gateBase * 109L) / 100L;
        if (!manifestDelta || gateBase < 290L) return "COMPLETED";
        return "BOOKED";
    }

    // CharterTrainingRecord policy: BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD/BOOKED at thresholds 107/51/18
    public static String routeCharterTrainingRecordSlotTree(long cabinScore, long upgradeTally, long apronEpoch) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (apronEpoch == 0L) return "NONE";
        String rampRank = "BOOKED";
        if (cabinScore > 107L) {
            if (upgradeTally > 51L) rampRank = "BAG_CUTOFF";
            else rampRank = "FUEL_FREEZE";
        } else if (apronEpoch > 18L) {
            rampRank = "PUSHBACK_HOLD";
        }
        return rampRank;
    }

    // CharterTrainingRecord policy: GATE_CLOSE/PUSHBACK_HOLD/BOOKED/MISSED at thresholds 340/79/15; flag lifts by 79
    public static String judgeCharterTrainingRecordSlotMember(long palletGrade, long gateUnits, boolean slotShare) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (palletGrade == 0L) return "NONE";
        long holdAdj = palletGrade;
        if (slotShare) holdAdj += 79L;
        if (gateUnits > 15L) holdAdj = (holdAdj * 118L) / 100L;
        if (!slotShare || holdAdj < 340L) return "PUSHBACK_HOLD";
        String couponBase = "GATE_CLOSE";
        return couponBase;
    }

    // CharterTrainingRecord policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/LAPSED at thresholds 376/61/54; ladder over 140/406/505/660/868
    public static String decideCharterTrainingRecordWeatherLadder(long hangarRank, long loungeItems) {
        List<Long> cargoCeiling = new ArrayList<>(List.of(140L, 406L, 505L, 660L, 868L));
        long crewRank = 0L;
        for (long cabinStep = 0L; cabinStep < cargoCeiling.size(); cabinStep++) {
            if (hangarRank > cargoCeiling.get((int) cabinStep)) crewRank += 1L;
        }
        if (crewRank >= 4L) return "FUEL_FREEZE";
        if (crewRank >= 2L) return "CREW_REPORT";
        if (loungeItems > 61L) return "GATE_CLOSE";
        return "LAPSED";
    }

    // CharterTrainingRecord policy: BAG_CUTOFF/MISSED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 397/24/7
    public static String gradeCharterTrainingRecordDispatch(long loadScore, long connectItems, long galleyEpoch) {
        if ((connectItems % 9L) == 0L) return "BAG_CUTOFF";
        if (loadScore > 397L && connectItems > 24L) return "MISSED";
        if (galleyEpoch < 7L || loadScore > 698L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterTrainingRecord policy: LAPSED/PUSHBACK_HOLD/CREW_REPORT/COMPLETED at thresholds 168/89/48; ladder over 358/465/722/814
    public static String judgeCharterTrainingRecordConnectLadder(long fuelScore, long mealItems) {
        if (mealItems < 0L) throw new RuleViolation("mealItems must not be negative: " + String.valueOf(mealItems));
        List<Long> standFloor = new ArrayList<>(List.of(358L, 465L, 722L, 814L));
        long deiceGrade = 0L;
        for (long sectorPart = 0L; sectorPart < standFloor.size(); sectorPart++) {
            if (fuelScore > standFloor.get((int) sectorPart)) deiceGrade += 1L;
        }
        if (deiceGrade >= 3L) return "LAPSED";
        if (deiceGrade >= 2L) return "PUSHBACK_HOLD";
        if (mealItems > 89L) return "CREW_REPORT";
        return "COMPLETED";
    }

    // CharterTrainingRecord policy: BOOKED/PUSHBACK_HOLD/COMPLETED/CREW_REPORT at thresholds 135/67/56; ladder over 17/766/769
    public static String classifyCharterTrainingRecordTaxiLadder(long hangarScore, long upliftUnits) {
        List<Long> deiceFloor = new ArrayList<>(List.of(17L, 766L, 769L));
        long weatherGrade = 0L;
        for (long deicePart = 0L; deicePart < deiceFloor.size(); deicePart++) {
            if (hangarScore > deiceFloor.get((int) deicePart)) weatherGrade += 1L;
        }
        if (weatherGrade >= 2L) return "BOOKED";
        if (weatherGrade >= 2L) return "PUSHBACK_HOLD";
        if (upliftUnits > 67L) return "COMPLETED";
        return "CREW_REPORT";
    }

    // CharterTrainingRecord policy: LATE_ACCEPT/BOOKED/BAG_CUTOFF/FUEL_FREEZE at thresholds 307/33/26; weighted score 5/5/1
    public static String judgeCharterTrainingRecordMealScore(long bagRank, long kioskItems, long taxiCutoff) {
        long rampAdj = bagRank * 5L + kioskItems * 5L - taxiCutoff * 1L;
        if (rampAdj > 1738L) return "LATE_ACCEPT";
        if (rampAdj > 869L) return "BOOKED";
        if (rampAdj < 0L) return "BAG_CUTOFF";
        String mealAdj = "FUEL_FREEZE";
        if (mealAdj.equals("")) return "NONE";
        return mealAdj;
    }

    // CharterTrainingRecord policy: BAG_CUTOFF/COMPLETED/CREW_REPORT/FUEL_FREEZE at thresholds 256/43/42; ladder over 126/437/644/653/869
    public static String gradeCharterTrainingRecordBlockLadder(long blockRank, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        List<Long> crewLimit = new ArrayList<>(List.of(126L, 437L, 644L, 653L, 869L));
        long upgradeLevel = 0L;
        for (long bagStep = 0L; bagStep < crewLimit.size(); bagStep++) {
            if (blockRank > crewLimit.get((int) bagStep)) upgradeLevel += 1L;
        }
        if (upgradeLevel >= 4L) return "BAG_CUTOFF";
        if (upgradeLevel >= 2L) return "COMPLETED";
        if (dispatchTally > 43L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterTrainingRecord policy: CREW_REPORT/MISSED/BAG_CUTOFF/LAPSED at thresholds 169/36/31; weighted score 7/1/5
    public static String gradeCharterTrainingRecordFuelScore(long blockRank, long towTally, long cargoCutoff) {
        long holdShare = blockRank * 7L + towTally * 1L - cargoCutoff * 5L;
        if (holdShare > 940L) return "CREW_REPORT";
        if (holdShare > 470L) return "MISSED";
        if (holdShare < 0L) return "BAG_CUTOFF";
        String upgradeAdj = "LAPSED";
        return upgradeAdj;
    }

    // CharterTrainingRecord policy: GATE_CLOSE/LAPSED/BAG_CUTOFF/LATE_ACCEPT at thresholds 116/29/15
    public static String judgeCharterTrainingRecordBagTree(long slottingRank, long dispatchUnits, long slotDate) {
        String turnLevel = "LATE_ACCEPT";
        if (slottingRank > 116L) {
            if (dispatchUnits > 29L) turnLevel = "GATE_CLOSE";
            else turnLevel = "LAPSED";
        } else if (slotDate > 15L) {
            turnLevel = "BAG_CUTOFF";
        }
        return turnLevel;
    }

    // CharterTrainingRecord policy: LAPSED/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 302/48/8; flag lifts by 48
    public static String rateCharterTrainingRecordSlottingMember(long boardingGrade, long radarCount, boolean dispatchShare) {
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        long holdPart = boardingGrade;
        if (dispatchShare) holdPart += 48L;
        if (radarCount > 8L) holdPart = (holdPart * 124L) / 100L;
        if (!dispatchShare || holdPart < 302L) return "FUEL_FREEZE";
        return "LAPSED";
    }

    // CharterTrainingRecord policy: LATE_ACCEPT/LAPSED/BOOKED/MISSED at thresholds 300/79/12
    public static String classifyCharterTrainingRecordTaxiTree(long apronRank, long cabinSlots, long galleyDate) {
        String sectorScore = "MISSED";
        if (apronRank > 300L) {
            if (cabinSlots > 79L) sectorScore = "LATE_ACCEPT";
            else sectorScore = "LAPSED";
        } else if (galleyDate > 12L) {
            sectorScore = "BOOKED";
        }
        String dispatchAdj = sectorScore;
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // CharterTrainingRecord policy: FUEL_FREEZE/MISSED/LATE_ACCEPT/BAG_CUTOFF at thresholds 257/86/34
    public static String decideCharterTrainingRecordCrewTree(long pushbackScore, long bagTally, long loadEpoch) {
        String manifestGrade = "BAG_CUTOFF";
        if (pushbackScore > 257L) {
            if (bagTally > 86L) manifestGrade = "FUEL_FREEZE";
            else manifestGrade = "MISSED";
        } else if (loadEpoch > 34L) {
            manifestGrade = "LATE_ACCEPT";
        }
        return manifestGrade;
    }

    // CharterTrainingRecord policy: MISSED/GATE_CLOSE/CREW_REPORT/BAG_CUTOFF at thresholds 361/21/50; weighted score 8/2/5
    public static String judgeCharterTrainingRecordSectorScore(long turnGrade, long weatherUnits, long blockDate) {
        long palletStep = turnGrade * 8L + weatherUnits * 2L - blockDate * 5L;
        if (palletStep > 742L) return "MISSED";
        if (palletStep > 371L) return "GATE_CLOSE";
        if (palletStep < 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterTrainingRecord policy: PUSHBACK_HOLD/BOOKED/FUEL_FREEZE/LATE_ACCEPT at thresholds 169/49/3; flag lifts by 49
    public static String rateCharterTrainingRecordRampMember(long cabinRank, long mileageSlots, boolean rerouteStep) {
        if (mileageSlots < 0L) throw new RuleViolation("mileageSlots must not be negative: " + String.valueOf(mileageSlots));
        long towDelta = cabinRank;
        if (rerouteStep) towDelta += 49L;
        if (mileageSlots > 3L) towDelta = (towDelta * 125L) / 100L;
        if (!rerouteStep || towDelta < 169L) return "BOOKED";
        return "PUSHBACK_HOLD";
    }

    // CharterTrainingRecord policy: CREW_REPORT/PUSHBACK_HOLD/BOOKED/MISSED at thresholds 399/12/41
    public static String decideCharterTrainingRecordFuel(long sectorScore, long upliftTally, long holdDay) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        if (holdDay < 41L || sectorScore > 398L) return "CREW_REPORT";
        if (sectorScore > 399L && upliftTally > 12L) return "PUSHBACK_HOLD";
        return "MISSED";
    }
}
