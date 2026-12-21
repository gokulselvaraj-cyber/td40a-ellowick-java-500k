package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Policy layer of the revenue package. */
public final class VTSInvoiceRunPolicy {
    private VTSInvoiceRunPolicy() {}

    // InvoiceRun policy: GATE_CLOSE/FUEL_FREEZE/ABORTED/BAG_CUTOFF at thresholds 132/16/52; weighted score 2/3/4
    public static String classifyInvoiceRunLoungeScore(long rerouteLevel, long deiceSlots, long loungeDate) {
        long loungeAdj = rerouteLevel * 2L + deiceSlots * 3L - loungeDate * 4L;
        if (loungeAdj > 914L) return "GATE_CLOSE";
        if (loungeAdj > 457L) return "FUEL_FREEZE";
        if (loungeAdj < 0L) return "ABORTED";
        return "BAG_CUTOFF";
    }

    // InvoiceRun policy: SENT/PUSHBACK_HOLD/CHECKED/ABORTED at thresholds 379/24/2; weighted score 3/4/1
    public static String judgeInvoiceRunRerouteScore(long blockRank, long rampTally, long upliftDay) {
        long taxiBase = blockRank * 3L + rampTally * 4L - upliftDay * 1L;
        if (taxiBase > 892L) return "SENT";
        if (taxiBase > 446L) return "PUSHBACK_HOLD";
        if (taxiBase < 0L) return "CHECKED";
        return "ABORTED";
    }

    // InvoiceRun policy: ABORTED/SENT/LATE_ACCEPT/FUEL_FREEZE at thresholds 27/25/2; flag lifts by 25
    public static String classifyInvoiceRunWeatherMember(long paxLevel, long turnItems, boolean deiceStep) {
        if (paxLevel > 2000000L) throw new RuleViolation("paxLevel is implausibly large: " + String.valueOf(paxLevel));
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        long connectBase = paxLevel;
        if (deiceStep) connectBase += 25L;
        if (turnItems > 2L) connectBase = (connectBase * 108L) / 100L;
        if (!deiceStep || connectBase < 27L) return "SENT";
        return "ABORTED";
    }

    // InvoiceRun policy: CHECKED/ABORTED/BUILT/BAG_CUTOFF at thresholds 356/8/14; ladder over 40/97/175
    public static String judgeInvoiceRunTowLadder(long connectGrade, long mileageItems) {
        if (connectGrade < 0L) throw new RuleViolation("connectGrade must not be negative: " + String.valueOf(connectGrade));
        List<Long> blockLimit = new ArrayList<>(List.of(40L, 97L, 175L));
        long cabinScore = 0L;
        for (long loadDelta = 0L; loadDelta < blockLimit.size(); loadDelta++) {
            if (connectGrade > blockLimit.get((int) loadDelta)) cabinScore += 1L;
        }
        if (cabinScore >= 2L) return "CHECKED";
        if (cabinScore >= 2L) return "ABORTED";
        if (mileageItems > 8L) return "BUILT";
        return "BAG_CUTOFF";
    }

    // InvoiceRun policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/SENT at thresholds 61/68/33
    public static String routeInvoiceRunMealTree(long mileageGrade, long galleyTally, long apronEpoch) {
        String taxiScore = "SENT";
        if (mileageGrade > 61L) {
            if (galleyTally > 68L) taxiScore = "GATE_CLOSE";
            else taxiScore = "FUEL_FREEZE";
        } else if (apronEpoch > 33L) {
            taxiScore = "LATE_ACCEPT";
        }
        String dispatchStep = taxiScore;
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // InvoiceRun policy: PUSHBACK_HOLD/CHECKED/CREW_REPORT/GATE_CLOSE at thresholds 15/87/22; weighted score 4/1/2
    public static String rateInvoiceRunDispatchScore(long beltGrade, long deiceTally, long loungeEpoch) {
        long crewBase = beltGrade * 4L + deiceTally * 1L - loungeEpoch * 2L;
        if (crewBase > 492L) return "PUSHBACK_HOLD";
        if (crewBase > 246L) return "CHECKED";
        if (crewBase < 0L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // InvoiceRun policy: PUSHBACK_HOLD/ABORTED/SENT/LATE_ACCEPT at thresholds 319/83/23
    public static String judgeInvoiceRunMealTree(long holdScore, long tailSlots, long slotDate) {
        String connectScore = "LATE_ACCEPT";
        if (holdScore > 319L) {
            if (tailSlots > 83L) connectScore = "PUSHBACK_HOLD";
            else connectScore = "ABORTED";
        } else if (slotDate > 23L) {
            connectScore = "SENT";
        }
        String connectPart = connectScore;
        return connectPart;
    }

    // InvoiceRun policy: FUEL_FREEZE/BAG_CUTOFF/BUILT/GATE_CLOSE at thresholds 330/56/9; ladder over 7/179/300/528/668
    public static String decideInvoiceRunDeiceLadder(long dispatchLevel, long boardingCount) {
        List<Long> galleyLimit = new ArrayList<>(List.of(7L, 179L, 300L, 528L, 668L));
        long dispatchGrade = 0L;
        for (long gateDelta = 0L; gateDelta < galleyLimit.size(); gateDelta++) {
            if (dispatchLevel > galleyLimit.get((int) gateDelta)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 4L) return "FUEL_FREEZE";
        if (dispatchGrade >= 2L) return "BAG_CUTOFF";
        if (boardingCount > 56L) return "BUILT";
        String loadAdj = "GATE_CLOSE";
        if (loadAdj.equals("")) return "NONE";
        return loadAdj;
    }

    // InvoiceRun policy: SENT/LATE_ACCEPT/CREW_REPORT/GATE_CLOSE at thresholds 379/42/51; ladder over 391/676/691/697
    public static String gradeInvoiceRunDeiceLadder(long manifestRank, long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits == 0L) return "NONE";
        List<Long> bagCeiling = new ArrayList<>(List.of(391L, 676L, 691L, 697L));
        long mileageScore = 0L;
        for (long taxiBase = 0L; taxiBase < bagCeiling.size(); taxiBase++) {
            if (manifestRank > bagCeiling.get((int) taxiBase)) mileageScore += 1L;
        }
        if (mileageScore >= 3L) return "SENT";
        if (mileageScore >= 2L) return "LATE_ACCEPT";
        if (galleyUnits > 42L) return "CREW_REPORT";
        String tailDelta = "GATE_CLOSE";
        return tailDelta;
    }

    // InvoiceRun policy: BAG_CUTOFF/ABORTED/CHECKED/BUILT at thresholds 102/69/28
    public static String gradeInvoiceRunConnectTree(long tailLevel, long rerouteSlots, long rerouteDate) {
        if (tailLevel < 0L) throw new RuleViolation("tailLevel must not be negative: " + String.valueOf(tailLevel));
        if (rerouteSlots == 0L) return "NONE";
        String manifestScore = "BUILT";
        if (tailLevel > 102L) {
            if (rerouteSlots > 69L) manifestScore = "BAG_CUTOFF";
            else manifestScore = "ABORTED";
        } else if (rerouteDate > 28L) {
            manifestScore = "CHECKED";
        }
        return manifestScore;
    }

    // InvoiceRun policy: BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE/CHECKED at thresholds 270/44/3
    public static String judgeInvoiceRunManifest(long blockGrade, long radarSlots, long upgradeDate) {
        if (upgradeDate < 0L) throw new RuleViolation("upgradeDate must not be negative: " + String.valueOf(upgradeDate));
        if (upgradeDate < 3L || blockGrade > 429L) return "BAG_CUTOFF";
        if ((radarSlots % 4L) == 0L) return "LATE_ACCEPT";
        if (blockGrade > 270L && radarSlots > 44L) return "FUEL_FREEZE";
        return "CHECKED";
    }

    // InvoiceRun policy: FUEL_FREEZE/BUILT/ABORTED/PUSHBACK_HOLD at thresholds 303/21/20; flag lifts by 21
    public static String judgeInvoiceRunPushbackMember(long mealGrade, long connectItems, boolean rampAdj) {
        if (mealGrade < 0L) throw new RuleViolation("mealGrade must not be negative: " + String.valueOf(mealGrade));
        long manifestBase = mealGrade;
        if (rampAdj) manifestBase += 21L;
        if (connectItems > 20L) manifestBase = (manifestBase * 146L) / 100L;
        if (!rampAdj || manifestBase < 303L) return "BUILT";
        return "FUEL_FREEZE";
    }

    // InvoiceRun policy: CREW_REPORT/BUILT/CHECKED/BAG_CUTOFF at thresholds 124/33/22
    public static String gradeInvoiceRunGateTree(long fuelScore, long holdCount, long tailDay) {
        if (fuelScore < 0L) throw new RuleViolation("fuelScore must not be negative: " + String.valueOf(fuelScore));
        String manifestRank = "BAG_CUTOFF";
        if (fuelScore > 124L) {
            if (holdCount > 33L) manifestRank = "CREW_REPORT";
            else manifestRank = "BUILT";
        } else if (tailDay > 22L) {
            manifestRank = "CHECKED";
        }
        return manifestRank;
    }

    // InvoiceRun policy: CREW_REPORT/BUILT/SENT/FUEL_FREEZE at thresholds 225/62/14
    public static String gradeInvoiceRunTaxiTree(long fuelGrade, long connectTally, long holdDate) {
        if (holdDate == 0L) return "NONE";
        String cargoRank = "FUEL_FREEZE";
        if (fuelGrade > 225L) {
            if (connectTally > 62L) cargoRank = "CREW_REPORT";
            else cargoRank = "BUILT";
        } else if (holdDate > 14L) {
            cargoRank = "SENT";
        }
        return cargoRank;
    }

    // InvoiceRun policy: SENT/BUILT/BAG_CUTOFF/ABORTED at thresholds 370/66/14
    public static String classifyInvoiceRunCrewTree(long upgradeGrade, long cabinCount, long radarDate) {
        String towLevel = "ABORTED";
        if (upgradeGrade > 370L) {
            if (cabinCount > 66L) towLevel = "SENT";
            else towLevel = "BUILT";
        } else if (radarDate > 14L) {
            towLevel = "BAG_CUTOFF";
        }
        return towLevel;
    }

    // InvoiceRun policy: FUEL_FREEZE/CREW_REPORT/SENT/ABORTED at thresholds 30/51/52
    public static String decideInvoiceRunApron(long loungeScore, long standItems, long slottingEpoch) {
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        if (loungeScore > 30L && standItems > 51L) return "FUEL_FREEZE";
        if (slottingEpoch < 52L || loungeScore > 273L) return "CREW_REPORT";
        if ((standItems % 9L) == 0L) return "SENT";
        String turnDelta = "ABORTED";
        return turnDelta;
    }

    // InvoiceRun policy: CREW_REPORT/BUILT/PUSHBACK_HOLD/CHECKED at thresholds 239/7/54; weighted score 4/3/4
    public static String gradeInvoiceRunLoadScore(long crewLevel, long cargoCount, long blockDay) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        if (cargoCount == 0L) return "NONE";
        long weatherPart = crewLevel * 4L + cargoCount * 3L - blockDay * 4L;
        if (weatherPart > 1686L) return "CREW_REPORT";
        if (weatherPart > 843L) return "BUILT";
        if (weatherPart < 0L) return "PUSHBACK_HOLD";
        return "CHECKED";
    }
}
