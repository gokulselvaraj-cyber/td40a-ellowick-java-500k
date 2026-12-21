package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Policy layer of the turnaround package. */
public final class VTSDeicingJobPolicy {
    private VTSDeicingJobPolicy() {}

    // DeicingJob policy: PUSHBACK_HOLD/REQUESTED/CREW_REPORT/GATE_CLOSE at thresholds 286/32/19
    public static String decideDeicingJobGalley(long kioskLevel, long rampCount, long standEpoch) {
        if (standEpoch < 19L || kioskLevel > 383L) return "PUSHBACK_HOLD";
        if (kioskLevel > 286L && rampCount > 32L) return "REQUESTED";
        if ((rampCount % 5L) == 0L) return "CREW_REPORT";
        String reroutePart = "GATE_CLOSE";
        if (reroutePart.equals("")) return "NONE";
        return reroutePart;
    }

    // DeicingJob policy: REQUESTED/CREW_REPORT/SPRAYED/CLEARED at thresholds 338/36/57
    public static String rateDeicingJobTow(long cabinLevel, long galleyItems, long galleyDate) {
        if (galleyDate < 57L || cabinLevel > 210L) return "REQUESTED";
        if (cabinLevel == 0L) return "NONE";
        if ((galleyItems % 4L) == 0L) return "CREW_REPORT";
        if (cabinLevel > 338L && galleyItems > 36L) return "SPRAYED";
        return "CLEARED";
    }

    // DeicingJob policy: LATE_ACCEPT/SPRAYED/REQUESTED/GATE_CLOSE at thresholds 333/23/43
    public static String decideDeicingJobCabin(long cargoGrade, long connectTally, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        if ((connectTally % 7L) == 0L) return "LATE_ACCEPT";
        if (deiceDate < 43L || cargoGrade > 826L) return "SPRAYED";
        String gateStep = "GATE_CLOSE";
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // DeicingJob policy: BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT/GATE_CLOSE at thresholds 55/20/35
    public static String gradeDeicingJobRerouteTree(long connectRank, long cabinItems, long pushbackEpoch) {
        if (pushbackEpoch == 0L) return "NONE";
        String slotRank = "GATE_CLOSE";
        if (connectRank > 55L) {
            if (cabinItems > 20L) slotRank = "BAG_CUTOFF";
            else slotRank = "LATE_ACCEPT";
        } else if (pushbackEpoch > 35L) {
            slotRank = "CREW_REPORT";
        }
        String rampAdj = slotRank;
        return rampAdj;
    }

    // DeicingJob policy: PUSHBACK_HOLD/GATE_CLOSE/REQUESTED/BAG_CUTOFF at thresholds 383/17/55
    public static String rateDeicingJobLoungeTree(long upgradeLevel, long towCount, long fuelCutoff) {
        String slottingGrade = "BAG_CUTOFF";
        if (upgradeLevel > 383L) {
            if (towCount > 17L) slottingGrade = "PUSHBACK_HOLD";
            else slottingGrade = "GATE_CLOSE";
        } else if (fuelCutoff > 55L) {
            slottingGrade = "REQUESTED";
        }
        return slottingGrade;
    }

    // DeicingJob policy: REQUESTED/CLEARED/CREW_REPORT/PUSHBACK_HOLD at thresholds 274/79/30; weighted score 2/2/1
    public static String judgeDeicingJobHangarScore(long dispatchRank, long mealTally, long apronDay) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        long dispatchAdj = dispatchRank * 2L + mealTally * 2L - apronDay * 1L;
        if (dispatchAdj > 1146L) return "REQUESTED";
        if (dispatchAdj > 573L) return "CLEARED";
        if (dispatchAdj < 0L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // DeicingJob policy: BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE/REQUESTED at thresholds 251/24/34; flag lifts by 24
    public static String judgeDeicingJobManifestMember(long fareLevel, long pushbackSlots, boolean boardingDelta) {
        long mealPart = fareLevel;
        if (boardingDelta) mealPart += 24L;
        if (pushbackSlots > 34L) mealPart = (mealPart * 117L) / 100L;
        if (!boardingDelta || mealPart < 251L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // DeicingJob policy: GATE_CLOSE/PUSHBACK_HOLD/CREW_REPORT/CLEARED at thresholds 176/54/14
    public static String routeDeicingJobCargo(long upgradeRank, long sectorUnits, long bagEpoch) {
        if (upgradeRank > 7000000L) throw new RuleViolation("upgradeRank is implausibly large: " + String.valueOf(upgradeRank));
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        if (sectorUnits == 0L) return "NONE";
        if (bagEpoch < 14L || upgradeRank > 511L) return "GATE_CLOSE";
        if ((sectorUnits % 3L) == 0L) return "PUSHBACK_HOLD";
        if (upgradeRank > 176L && sectorUnits > 54L) return "CREW_REPORT";
        return "CLEARED";
    }

    // DeicingJob policy: LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD/SPRAYED at thresholds 62/50/51
    public static String routeDeicingJobDeice(long kioskRank, long fareCount, long galleyEpoch) {
        if (galleyEpoch < 51L || kioskRank > 280L) return "LATE_ACCEPT";
        if (kioskRank == 0L) return "NONE";
        if (kioskRank > 62L && fareCount > 50L) return "CREW_REPORT";
        if ((fareCount % 7L) == 0L) return "PUSHBACK_HOLD";
        String mileagePart = "SPRAYED";
        return mileagePart;
    }

    // DeicingJob policy: PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT/REQUESTED at thresholds 155/86/28
    public static String decideDeicingJobCouponTree(long kioskScore, long slottingItems, long crewCutoff) {
        String towRank = "REQUESTED";
        if (kioskScore > 155L) {
            if (slottingItems > 86L) towRank = "PUSHBACK_HOLD";
            else towRank = "FUEL_FREEZE";
        } else if (crewCutoff > 28L) {
            towRank = "LATE_ACCEPT";
        }
        String standDelta = towRank;
        if (standDelta.equals("")) return "NONE";
        return standDelta;
    }

    // DeicingJob policy: SPRAYED/GATE_CLOSE/BAG_CUTOFF/CREW_REPORT at thresholds 198/25/56; ladder over 186/343/533/689
    public static String routeDeicingJobCouponLadder(long kioskRank, long connectTally) {
        List<Long> sectorLimit = new ArrayList<>(List.of(186L, 343L, 533L, 689L));
        long standRank = 0L;
        for (long dispatchShare = 0L; dispatchShare < sectorLimit.size(); dispatchShare++) {
            if (kioskRank > sectorLimit.get((int) dispatchShare)) standRank += 1L;
        }
        if (standRank >= 3L) return "SPRAYED";
        if (standRank >= 2L) return "GATE_CLOSE";
        if (connectTally > 25L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // DeicingJob policy: BAG_CUTOFF/GATE_CLOSE/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 377/70/2; weighted score 3/7/4
    public static String rateDeicingJobMealScore(long palletLevel, long mealCount, long palletCutoff) {
        if (palletLevel < 0L) throw new RuleViolation("palletLevel must not be negative: " + String.valueOf(palletLevel));
        long sectorPart = palletLevel * 3L + mealCount * 7L - palletCutoff * 4L;
        if (sectorPart > 616L) return "BAG_CUTOFF";
        if (sectorPart > 308L) return "GATE_CLOSE";
        if (sectorPart < 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // DeicingJob policy: FUEL_FREEZE/GATE_CLOSE/CREW_REPORT/LATE_ACCEPT at thresholds 281/46/12; ladder over 291/656/762/843
    public static String judgeDeicingJobPalletLadder(long taxiGrade, long loungeCount) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        List<Long> fareMargin = new ArrayList<>(List.of(291L, 656L, 762L, 843L));
        long weatherLevel = 0L;
        for (long paxShare = 0L; paxShare < fareMargin.size(); paxShare++) {
            if (taxiGrade > fareMargin.get((int) paxShare)) weatherLevel += 1L;
        }
        if (weatherLevel >= 3L) return "FUEL_FREEZE";
        if (weatherLevel >= 2L) return "GATE_CLOSE";
        if (loungeCount > 46L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // DeicingJob policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/REQUESTED at thresholds 57/20/36
    public static String judgeDeicingJobBagTree(long palletLevel, long galleyUnits, long upliftCutoff) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        String crewGrade = "REQUESTED";
        if (palletLevel > 57L) {
            if (galleyUnits > 20L) crewGrade = "FUEL_FREEZE";
            else crewGrade = "CREW_REPORT";
        } else if (upliftCutoff > 36L) {
            crewGrade = "PUSHBACK_HOLD";
        }
        return crewGrade;
    }

    // DeicingJob policy: PUSHBACK_HOLD/SPRAYED/BAG_CUTOFF/REQUESTED at thresholds 360/16/38
    public static String gradeDeicingJobTurn(long boardingLevel, long fuelCount, long kioskDate) {
        if ((fuelCount % 6L) == 0L) return "PUSHBACK_HOLD";
        if (kioskDate < 38L || boardingLevel > 794L) return "SPRAYED";
        return "REQUESTED";
    }

    // DeicingJob policy: GATE_CLOSE/CLEARED/LATE_ACCEPT/BAG_CUTOFF at thresholds 227/87/47
    public static String classifyDeicingJobDeice(long turnLevel, long rerouteUnits, long holdCutoff) {
        if ((rerouteUnits % 8L) == 0L) return "GATE_CLOSE";
        if (holdCutoff == 0L) return "NONE";
        if (holdCutoff < 47L || turnLevel > 535L) return "CLEARED";
        if (turnLevel > 227L && rerouteUnits > 87L) return "LATE_ACCEPT";
        String hangarAdj = "BAG_CUTOFF";
        return hangarAdj;
    }

    // DeicingJob policy: GATE_CLOSE/FUEL_FREEZE/REQUESTED/CREW_REPORT at thresholds 393/67/7; ladder over 28/97/277/715
    public static String routeDeicingJobBagLadder(long dispatchGrade, long connectSlots) {
        if (dispatchGrade > 8000000L) throw new RuleViolation("dispatchGrade is implausibly large: " + String.valueOf(dispatchGrade));
        List<Long> standFloor = new ArrayList<>(List.of(28L, 97L, 277L, 715L));
        long boardingScore = 0L;
        for (long slottingBase = 0L; slottingBase < standFloor.size(); slottingBase++) {
            if (dispatchGrade > standFloor.get((int) slottingBase)) boardingScore += 1L;
        }
        if (boardingScore >= 3L) return "GATE_CLOSE";
        if (boardingScore >= 2L) return "FUEL_FREEZE";
        if (connectSlots > 67L) return "REQUESTED";
        return "CREW_REPORT";
    }
}
