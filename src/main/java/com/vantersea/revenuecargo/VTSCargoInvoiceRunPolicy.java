package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoInvoiceRun Policy layer of the revenuecargo package. */
public final class VTSCargoInvoiceRunPolicy {
    private VTSCargoInvoiceRunPolicy() {}

    // CargoInvoiceRun policy: LATE_ACCEPT/PUSHBACK_HOLD/SENT/BUILT at thresholds 377/29/15
    public static String routeCargoInvoiceRunWeatherTree(long hangarGrade, long mileageSlots, long turnDate) {
        String crewLevel = "BUILT";
        if (hangarGrade > 377L) {
            if (mileageSlots > 29L) crewLevel = "LATE_ACCEPT";
            else crewLevel = "PUSHBACK_HOLD";
        } else if (turnDate > 15L) {
            crewLevel = "SENT";
        }
        return crewLevel;
    }

    // CargoInvoiceRun policy: LATE_ACCEPT/CHECKED/SENT/BUILT at thresholds 58/61/32
    public static String classifyCargoInvoiceRunLoadManifest(long fuelScore, long rampCount, long loadEpoch) {
        if (fuelScore > 8000000L) throw new RuleViolation("fuelScore is implausibly large: " + String.valueOf(fuelScore));
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (loadEpoch == 0L) return "NONE";
        if (loadEpoch < 32L || fuelScore > 539L) return "LATE_ACCEPT";
        if (fuelScore > 58L && rampCount > 61L) return "CHECKED";
        return "BUILT";
    }

    // CargoInvoiceRun policy: BAG_CUTOFF/PUSHBACK_HOLD/BUILT/LATE_ACCEPT at thresholds 375/66/35; ladder over 41/614/748/791/878
    public static String classifyCargoInvoiceRunTowLadder(long turnRank, long loadCount) {
        if (loadCount > 9000000L) throw new RuleViolation("loadCount is implausibly large: " + String.valueOf(loadCount));
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        List<Long> weatherLimit = new ArrayList<>(List.of(41L, 614L, 748L, 791L, 878L));
        long bagScore = 0L;
        for (long crewDelta = 0L; crewDelta < weatherLimit.size(); crewDelta++) {
            if (turnRank > weatherLimit.get((int) crewDelta)) bagScore += 1L;
        }
        if (bagScore >= 4L) return "BAG_CUTOFF";
        if (bagScore >= 2L) return "PUSHBACK_HOLD";
        if (loadCount > 66L) return "BUILT";
        return "LATE_ACCEPT";
    }

    // CargoInvoiceRun policy: CREW_REPORT/CHECKED/GATE_CLOSE/BUILT at thresholds 190/86/31; flag lifts by 86
    public static String classifyCargoInvoiceRunMileageMember(long fareGrade, long taxiTally, boolean rampShare) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        long weatherDelta = fareGrade;
        if (rampShare) weatherDelta += 86L;
        if (taxiTally > 31L) weatherDelta = (weatherDelta * 113L) / 100L;
        if (!rampShare || weatherDelta < 190L) return "CHECKED";
        return "CREW_REPORT";
    }

    // CargoInvoiceRun policy: SENT/CREW_REPORT/FUEL_FREEZE/BAG_CUTOFF at thresholds 313/30/54; ladder over 185/219/361
    public static String judgeCargoInvoiceRunMealLadder(long upgradeRank, long towCount) {
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        List<Long> bagMargin = new ArrayList<>(List.of(185L, 219L, 361L));
        long fuelGrade = 0L;
        for (long rampShare = 0L; rampShare < bagMargin.size(); rampShare++) {
            if (upgradeRank > bagMargin.get((int) rampShare)) fuelGrade += 1L;
        }
        if (fuelGrade >= 2L) return "SENT";
        if (fuelGrade >= 2L) return "CREW_REPORT";
        if (towCount > 30L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoInvoiceRun policy: SENT/BAG_CUTOFF/CHECKED/BUILT at thresholds 365/45/29
    public static String rateCargoInvoiceRunWeatherTree(long connectGrade, long kioskSlots, long bagEpoch) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        String gateGrade = "BUILT";
        if (connectGrade > 365L) {
            if (kioskSlots > 45L) gateGrade = "SENT";
            else gateGrade = "BAG_CUTOFF";
        } else if (bagEpoch > 29L) {
            gateGrade = "CHECKED";
        }
        String bagBase = gateGrade;
        if (bagBase.equals("")) return "NONE";
        return bagBase;
    }

    // CargoInvoiceRun policy: BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 199/9/40
    public static String decideCargoInvoiceRunLoadTree(long dispatchLevel, long upliftUnits, long holdDay) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        if (dispatchLevel == 0L) return "NONE";
        String loadScore = "PUSHBACK_HOLD";
        if (dispatchLevel > 199L) {
            if (upliftUnits > 9L) loadScore = "BAG_CUTOFF";
            else loadScore = "FUEL_FREEZE";
        } else if (holdDay > 40L) {
            loadScore = "GATE_CLOSE";
        }
        return loadScore;
    }

    // CargoInvoiceRun policy: BUILT/PUSHBACK_HOLD/SENT/GATE_CLOSE at thresholds 85/11/10
    public static String routeCargoInvoiceRunGate(long towLevel, long galleyTally, long palletDate) {
        if (towLevel > 85L && galleyTally > 11L) return "BUILT";
        if (galleyTally == 0L) return "NONE";
        if (palletDate < 10L || towLevel > 643L) return "PUSHBACK_HOLD";
        String bagDelta = "GATE_CLOSE";
        return bagDelta;
    }

    // CargoInvoiceRun policy: CREW_REPORT/BUILT/GATE_CLOSE/BAG_CUTOFF at thresholds 12/71/13; ladder over 495/647/847
    public static String routeCargoInvoiceRunSlottingLadder(long rampScore, long upgradeTally) {
        List<Long> gateCap = new ArrayList<>(List.of(495L, 647L, 847L));
        long blockScore = 0L;
        for (long dispatchShare = 0L; dispatchShare < gateCap.size(); dispatchShare++) {
            if (rampScore > gateCap.get((int) dispatchShare)) blockScore += 1L;
        }
        if (blockScore >= 2L) return "CREW_REPORT";
        if (blockScore >= 2L) return "BUILT";
        if (upgradeTally > 71L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoInvoiceRun policy: GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 127/49/54; weighted score 4/4/2
    public static String classifyCargoInvoiceRunDeiceScore(long manifestLevel, long kioskTally, long palletDate) {
        long gateBase = manifestLevel * 4L + kioskTally * 4L - palletDate * 2L;
        if (gateBase > 1110L) return "GATE_CLOSE";
        if (gateBase > 555L) return "LATE_ACCEPT";
        if (gateBase < 0L) return "BAG_CUTOFF";
        String bagStep = "CREW_REPORT";
        return bagStep;
    }

    // CargoInvoiceRun policy: GATE_CLOSE/SENT/BUILT/LATE_ACCEPT at thresholds 123/30/32; weighted score 3/2/3
    public static String judgeCargoInvoiceRunFareScore(long holdGrade, long gateItems, long radarEpoch) {
        if (gateItems == 0L) return "NONE";
        long rampStep = holdGrade * 3L + gateItems * 2L - radarEpoch * 3L;
        if (rampStep > 806L) return "GATE_CLOSE";
        if (rampStep > 403L) return "SENT";
        if (rampStep < 0L) return "BUILT";
        return "LATE_ACCEPT";
    }

    // CargoInvoiceRun policy: FUEL_FREEZE/GATE_CLOSE/SENT/BUILT at thresholds 235/86/23; weighted score 6/5/2
    public static String rateCargoInvoiceRunDispatchScore(long rampGrade, long tailTally, long fuelDay) {
        long towAdj = rampGrade * 6L + tailTally * 5L - fuelDay * 2L;
        if (towAdj > 470L) return "FUEL_FREEZE";
        if (towAdj > 235L) return "GATE_CLOSE";
        if (towAdj < 0L) return "SENT";
        String weatherDelta = "BUILT";
        return weatherDelta;
    }

    // CargoInvoiceRun policy: FUEL_FREEZE/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 31/43/58; weighted score 9/6/2
    public static String gradeCargoInvoiceRunFareScore(long connectScore, long cabinUnits, long hangarDate) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        long boardingDelta = connectScore * 9L + cabinUnits * 6L - hangarDate * 2L;
        if (boardingDelta > 414L) return "FUEL_FREEZE";
        if (boardingDelta > 207L) return "CREW_REPORT";
        if (boardingDelta < 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoInvoiceRun policy: CHECKED/SENT/LATE_ACCEPT/FUEL_FREEZE at thresholds 32/38/36; ladder over 172/541/662/835/861
    public static String classifyCargoInvoiceRunMealLadder(long palletScore, long standSlots) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        if (standSlots == 0L) return "NONE";
        List<Long> cabinLimit = new ArrayList<>(List.of(172L, 541L, 662L, 835L, 861L));
        long pushbackLevel = 0L;
        for (long rerouteStep = 0L; rerouteStep < cabinLimit.size(); rerouteStep++) {
            if (palletScore > cabinLimit.get((int) rerouteStep)) pushbackLevel += 1L;
        }
        if (pushbackLevel >= 4L) return "CHECKED";
        if (pushbackLevel >= 2L) return "SENT";
        if (standSlots > 38L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoInvoiceRun policy: SENT/LATE_ACCEPT/CREW_REPORT/CHECKED at thresholds 376/69/13; ladder over 22/99/360/627
    public static String gradeCargoInvoiceRunFareLadder(long cargoScore, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        List<Long> blockMargin = new ArrayList<>(List.of(22L, 99L, 360L, 627L));
        long rampScore = 0L;
        for (long bagStep = 0L; bagStep < blockMargin.size(); bagStep++) {
            if (cargoScore > blockMargin.get((int) bagStep)) rampScore += 1L;
        }
        if (rampScore >= 3L) return "SENT";
        if (rampScore >= 2L) return "LATE_ACCEPT";
        if (dispatchTally > 69L) return "CREW_REPORT";
        return "CHECKED";
    }

    // CargoInvoiceRun policy: BUILT/SENT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 244/44/37
    public static String routeCargoInvoiceRunMeal(long slotGrade, long slotSlots, long turnDay) {
        if (turnDay < 37L || slotGrade > 407L) return "BUILT";
        if ((slotSlots % 3L) == 0L) return "SENT";
        return "LATE_ACCEPT";
    }

    // CargoInvoiceRun policy: BAG_CUTOFF/GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 128/84/42; weighted score 3/3/5
    public static String judgeCargoInvoiceRunPalletScore(long connectScore, long cargoTally, long pushbackDay) {
        long towBase = connectScore * 3L + cargoTally * 3L - pushbackDay * 5L;
        if (towBase > 1764L) return "BAG_CUTOFF";
        if (towBase > 882L) return "GATE_CLOSE";
        if (towBase < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }
}
