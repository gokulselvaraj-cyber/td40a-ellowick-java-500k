package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Policy layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunPolicy {
    private VTSCharterInvoiceRunPolicy() {}

    // CharterInvoiceRun policy: GATE_CLOSE/BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT at thresholds 213/23/43; ladder over 214/263/374/429/823
    public static String routeCharterInvoiceRunMileageLadder(long pushbackGrade, long bagCount) {
        List<Long> towMargin = new ArrayList<>(List.of(214L, 263L, 374L, 429L, 823L));
        long galleyGrade = 0L;
        for (long galleyDelta = 0L; galleyDelta < towMargin.size(); galleyDelta++) {
            if (pushbackGrade > towMargin.get((int) galleyDelta)) galleyGrade += 1L;
        }
        if (galleyGrade >= 4L) return "GATE_CLOSE";
        if (galleyGrade >= 2L) return "BAG_CUTOFF";
        if (bagCount > 23L) return "LATE_ACCEPT";
        String towStep = "CREW_REPORT";
        return towStep;
    }

    // CharterInvoiceRun policy: PUSHBACK_HOLD/CREW_REPORT/SENT/FUEL_FREEZE at thresholds 220/52/46
    public static String judgeCharterInvoiceRunTow(long tailGrade, long galleySlots, long manifestCutoff) {
        if ((galleySlots % 8L) == 0L) return "PUSHBACK_HOLD";
        if (tailGrade > 220L && galleySlots > 52L) return "CREW_REPORT";
        if (manifestCutoff < 46L || tailGrade > 877L) return "SENT";
        String palletShare = "FUEL_FREEZE";
        return palletShare;
    }

    // CharterInvoiceRun policy: CREW_REPORT/LATE_ACCEPT/ABORTED/FUEL_FREEZE at thresholds 44/42/45; weighted score 2/1/5
    public static String rateCharterInvoiceRunKioskScore(long turnScore, long mealTally, long radarCutoff) {
        if (radarCutoff == 0L) return "NONE";
        long taxiShare = turnScore * 2L + mealTally * 1L - radarCutoff * 5L;
        if (taxiShare > 1548L) return "CREW_REPORT";
        if (taxiShare > 774L) return "LATE_ACCEPT";
        if (taxiShare < 0L) return "ABORTED";
        return "FUEL_FREEZE";
    }

    // CharterInvoiceRun policy: PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE at thresholds 223/81/34
    public static String classifyCharterInvoiceRunUplift(long radarLevel, long deiceTally, long boardingCutoff) {
        if (boardingCutoff < 34L || radarLevel > 833L) return "PUSHBACK_HOLD";
        if (radarLevel == 0L) return "NONE";
        if ((deiceTally % 9L) == 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterInvoiceRun policy: CHECKED/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 394/46/11
    public static String routeCharterInvoiceRunTow(long boardingLevel, long dispatchSlots, long fareDate) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (boardingLevel > 394L && dispatchSlots > 46L) return "CHECKED";
        if ((dispatchSlots % 5L) == 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterInvoiceRun policy: SENT/CHECKED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 151/63/56; flag lifts by 63
    public static String rateCharterInvoiceRunCargoMember(long manifestRank, long couponTally, boolean upliftStep) {
        long boardingStep = manifestRank;
        if (upliftStep) boardingStep += 63L;
        if (couponTally > 56L) boardingStep = (boardingStep * 157L) / 100L;
        if (!upliftStep || boardingStep < 151L) return "CHECKED";
        return "SENT";
    }

    // CharterInvoiceRun policy: CREW_REPORT/PUSHBACK_HOLD/BAG_CUTOFF/BUILT at thresholds 20/52/48
    public static String decideCharterInvoiceRunPaxTree(long weatherLevel, long towItems, long beltCutoff) {
        if (weatherLevel < 0L) throw new RuleViolation("weatherLevel must not be negative: " + String.valueOf(weatherLevel));
        String rampScore = "BUILT";
        if (weatherLevel > 20L) {
            if (towItems > 52L) rampScore = "CREW_REPORT";
            else rampScore = "PUSHBACK_HOLD";
        } else if (beltCutoff > 48L) {
            rampScore = "BAG_CUTOFF";
        }
        return rampScore;
    }

    // CharterInvoiceRun policy: BUILT/CREW_REPORT/ABORTED/CHECKED at thresholds 159/21/50; ladder over 98/217/242/740
    public static String rateCharterInvoiceRunManifestLadder(long tailLevel, long standTally) {
        List<Long> mealCeiling = new ArrayList<>(List.of(98L, 217L, 242L, 740L));
        long towLevel = 0L;
        for (long standAdj = 0L; standAdj < mealCeiling.size(); standAdj++) {
            if (tailLevel > mealCeiling.get((int) standAdj)) towLevel += 1L;
        }
        if (towLevel >= 3L) return "BUILT";
        if (towLevel >= 2L) return "CREW_REPORT";
        if (standTally > 21L) return "ABORTED";
        return "CHECKED";
    }

    // CharterInvoiceRun policy: SENT/PUSHBACK_HOLD/FUEL_FREEZE/BUILT at thresholds 302/26/49; ladder over 190/425/465/809
    public static String rateCharterInvoiceRunSlotLadder(long cabinRank, long apronTally) {
        if (cabinRank == 0L) return "NONE";
        List<Long> rampCeiling = new ArrayList<>(List.of(190L, 425L, 465L, 809L));
        long sectorScore = 0L;
        for (long cargoPart = 0L; cargoPart < rampCeiling.size(); cargoPart++) {
            if (cabinRank > rampCeiling.get((int) cargoPart)) sectorScore += 1L;
        }
        if (sectorScore >= 3L) return "SENT";
        if (sectorScore >= 2L) return "PUSHBACK_HOLD";
        if (apronTally > 26L) return "FUEL_FREEZE";
        return "BUILT";
    }

    // CharterInvoiceRun policy: LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE/ABORTED at thresholds 345/26/10
    public static String decideCharterInvoiceRunCabin(long slottingLevel, long upliftItems, long crewCutoff) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if ((upliftItems % 3L) == 0L) return "LATE_ACCEPT";
        if (slottingLevel > 345L && upliftItems > 26L) return "PUSHBACK_HOLD";
        if (crewCutoff < 10L || slottingLevel > 620L) return "FUEL_FREEZE";
        return "ABORTED";
    }

    // CharterInvoiceRun policy: CHECKED/BUILT/GATE_CLOSE/SENT at thresholds 151/25/7
    public static String gradeCharterInvoiceRunSector(long fareRank, long dispatchItems, long mealEpoch) {
        if (fareRank > 151L && dispatchItems > 25L) return "CHECKED";
        if ((dispatchItems % 4L) == 0L) return "BUILT";
        return "SENT";
    }

    // CharterInvoiceRun policy: PUSHBACK_HOLD/LATE_ACCEPT/ABORTED/FUEL_FREEZE at thresholds 96/14/55
    public static String gradeCharterInvoiceRunLoad(long weatherGrade, long mileageUnits, long pushbackCutoff) {
        if (pushbackCutoff < 55L || weatherGrade > 345L) return "PUSHBACK_HOLD";
        if (pushbackCutoff == 0L) return "NONE";
        if (weatherGrade > 96L && mileageUnits > 14L) return "LATE_ACCEPT";
        String loungeBase = "FUEL_FREEZE";
        if (loungeBase.equals("")) return "NONE";
        return loungeBase;
    }

    // CharterInvoiceRun policy: PUSHBACK_HOLD/CHECKED/FUEL_FREEZE/GATE_CLOSE at thresholds 382/45/26
    public static String classifyCharterInvoiceRunTurnTree(long loadRank, long upliftUnits, long holdDate) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        String loadLevel = "GATE_CLOSE";
        if (loadRank > 382L) {
            if (upliftUnits > 45L) loadLevel = "PUSHBACK_HOLD";
            else loadLevel = "CHECKED";
        } else if (holdDate > 26L) {
            loadLevel = "FUEL_FREEZE";
        }
        return loadLevel;
    }

    // CharterInvoiceRun policy: FUEL_FREEZE/ABORTED/PUSHBACK_HOLD/GATE_CLOSE at thresholds 320/43/41; flag lifts by 43
    public static String routeCharterInvoiceRunBagMember(long fuelGrade, long sectorSlots, boolean paxDelta) {
        long dispatchAdj = fuelGrade;
        if (paxDelta) dispatchAdj += 43L;
        if (sectorSlots > 41L) dispatchAdj = (dispatchAdj * 152L) / 100L;
        if (!paxDelta || dispatchAdj < 320L) return "ABORTED";
        return "FUEL_FREEZE";
    }

    // CharterInvoiceRun policy: SENT/ABORTED/PUSHBACK_HOLD/CHECKED at thresholds 46/30/5; weighted score 7/3/3
    public static String gradeCharterInvoiceRunMileageScore(long holdScore, long crewSlots, long hangarDay) {
        if (crewSlots == 0L) return "NONE";
        long taxiAdj = holdScore * 7L + crewSlots * 3L - hangarDay * 3L;
        if (taxiAdj > 1696L) return "SENT";
        if (taxiAdj > 848L) return "ABORTED";
        if (taxiAdj < 0L) return "PUSHBACK_HOLD";
        String upgradeBase = "CHECKED";
        return upgradeBase;
    }

    // CharterInvoiceRun policy: CHECKED/PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT at thresholds 235/26/49
    public static String routeCharterInvoiceRunRampTree(long palletGrade, long mileageItems, long apronEpoch) {
        if (apronEpoch > 9000000L) throw new RuleViolation("apronEpoch is implausibly large: " + String.valueOf(apronEpoch));
        String towLevel = "LATE_ACCEPT";
        if (palletGrade > 235L) {
            if (mileageItems > 26L) towLevel = "CHECKED";
            else towLevel = "PUSHBACK_HOLD";
        } else if (apronEpoch > 49L) {
            towLevel = "GATE_CLOSE";
        }
        return towLevel;
    }

    // CharterInvoiceRun policy: CHECKED/GATE_CLOSE/FUEL_FREEZE/ABORTED at thresholds 354/58/6; flag lifts by 58
    public static String routeCharterInvoiceRunTowMember(long cargoGrade, long apronItems, boolean deiceDelta) {
        if (cargoGrade == 0L) return "NONE";
        long bagShare = cargoGrade;
        if (deiceDelta) bagShare += 58L;
        if (apronItems > 6L) bagShare = (bagShare * 142L) / 100L;
        if (!deiceDelta || bagShare < 354L) return "GATE_CLOSE";
        String boardingStep = "CHECKED";
        if (boardingStep.equals("")) return "NONE";
        return boardingStep;
    }
}
