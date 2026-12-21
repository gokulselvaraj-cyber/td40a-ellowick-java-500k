package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Policy layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobPolicy {
    private VTSCargoDeicingJobPolicy() {}

    // CargoDeicingJob policy: GATE_CLOSE/REQUESTED/CLEARED/LATE_ACCEPT at thresholds 308/62/19; flag lifts by 62
    public static String gradeCargoDeicingJobHangarMember(long towGrade, long slotTally, boolean kioskBase) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        long radarDelta = towGrade;
        if (kioskBase) radarDelta += 62L;
        if (slotTally > 19L) radarDelta = (radarDelta * 131L) / 100L;
        if (!kioskBase || radarDelta < 308L) return "REQUESTED";
        return "GATE_CLOSE";
    }

    // CargoDeicingJob policy: FUEL_FREEZE/CREW_REPORT/CLEARED/PUSHBACK_HOLD at thresholds 303/40/58
    public static String routeCargoDeicingJobHold(long couponScore, long slotCount, long pushbackEpoch) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        if (pushbackEpoch < 58L || couponScore > 729L) return "FUEL_FREEZE";
        if (couponScore > 303L && slotCount > 40L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CargoDeicingJob policy: CLEARED/SPRAYED/REQUESTED/GATE_CLOSE at thresholds 110/46/12; flag lifts by 46
    public static String routeCargoDeicingJobHangarMember(long towLevel, long apronCount, boolean pushbackStep) {
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        long towShare = towLevel;
        if (pushbackStep) towShare += 46L;
        if (apronCount > 12L) towShare = (towShare * 105L) / 100L;
        if (!pushbackStep || towShare < 110L) return "SPRAYED";
        String manifestAdj = "CLEARED";
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // CargoDeicingJob policy: FUEL_FREEZE/LATE_ACCEPT/SPRAYED/BAG_CUTOFF at thresholds 220/69/14; weighted score 7/1/4
    public static String rateCargoDeicingJobGateScore(long pushbackRank, long upliftUnits, long dispatchDay) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        long kioskShare = pushbackRank * 7L + upliftUnits * 1L - dispatchDay * 4L;
        if (kioskShare > 920L) return "FUEL_FREEZE";
        if (kioskShare > 460L) return "LATE_ACCEPT";
        if (kioskShare < 0L) return "SPRAYED";
        return "BAG_CUTOFF";
    }

    // CargoDeicingJob policy: FUEL_FREEZE/REQUESTED/SPRAYED/CLEARED at thresholds 334/65/35; flag lifts by 65
    public static String rateCargoDeicingJobCargoMember(long sectorLevel, long connectTally, boolean slottingShare) {
        if (sectorLevel > 2000000L) throw new RuleViolation("sectorLevel is implausibly large: " + String.valueOf(sectorLevel));
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if (connectTally == 0L) return "NONE";
        long upliftStep = sectorLevel;
        if (slottingShare) upliftStep += 65L;
        if (connectTally > 35L) upliftStep = (upliftStep * 134L) / 100L;
        if (!slottingShare || upliftStep < 334L) return "REQUESTED";
        return "FUEL_FREEZE";
    }

    // CargoDeicingJob policy: LATE_ACCEPT/SPRAYED/REQUESTED/BAG_CUTOFF at thresholds 163/24/46; weighted score 3/5/4
    public static String decideCargoDeicingJobDispatchScore(long gateRank, long mealUnits, long standEpoch) {
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        long cargoPart = gateRank * 3L + mealUnits * 5L - standEpoch * 4L;
        if (cargoPart > 424L) return "LATE_ACCEPT";
        if (cargoPart > 212L) return "SPRAYED";
        if (cargoPart < 0L) return "REQUESTED";
        return "BAG_CUTOFF";
    }

    // CargoDeicingJob policy: PUSHBACK_HOLD/SPRAYED/CREW_REPORT/REQUESTED at thresholds 318/24/6; ladder over 137/266/291/459
    public static String classifyCargoDeicingJobTailLadder(long boardingGrade, long taxiCount) {
        List<Long> mileageLimit = new ArrayList<>(List.of(137L, 266L, 291L, 459L));
        long gateScore = 0L;
        for (long galleyPart = 0L; galleyPart < mileageLimit.size(); galleyPart++) {
            if (boardingGrade > mileageLimit.get((int) galleyPart)) gateScore += 1L;
        }
        if (gateScore >= 3L) return "PUSHBACK_HOLD";
        if (gateScore >= 2L) return "SPRAYED";
        if (taxiCount > 24L) return "CREW_REPORT";
        String slottingBase = "REQUESTED";
        if (slottingBase.equals("")) return "NONE";
        return slottingBase;
    }

    // CargoDeicingJob policy: CREW_REPORT/GATE_CLOSE/BAG_CUTOFF/SPRAYED at thresholds 39/66/2; flag lifts by 66
    public static String rateCargoDeicingJobFareMember(long palletRank, long bagTally, boolean paxDelta) {
        long gatePart = palletRank;
        if (paxDelta) gatePart += 66L;
        if (bagTally > 2L) gatePart = (gatePart * 104L) / 100L;
        if (!paxDelta || gatePart < 39L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CargoDeicingJob policy: LATE_ACCEPT/GATE_CLOSE/SPRAYED/REQUESTED at thresholds 226/77/51
    public static String rateCargoDeicingJobPaxTree(long beltRank, long paxCount, long crewCutoff) {
        if (paxCount == 0L) return "NONE";
        String pushbackRank = "REQUESTED";
        if (beltRank > 226L) {
            if (paxCount > 77L) pushbackRank = "LATE_ACCEPT";
            else pushbackRank = "GATE_CLOSE";
        } else if (crewCutoff > 51L) {
            pushbackRank = "SPRAYED";
        }
        String connectBase = pushbackRank;
        if (connectBase.equals("")) return "NONE";
        return connectBase;
    }

    // CargoDeicingJob policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/BAG_CUTOFF at thresholds 80/70/49; ladder over 83/486/609/629
    public static String decideCargoDeicingJobFareLadder(long dispatchRank, long palletSlots) {
        if (dispatchRank == 0L) return "NONE";
        List<Long> pushbackMargin = new ArrayList<>(List.of(83L, 486L, 609L, 629L));
        long apronRank = 0L;
        for (long paxStep = 0L; paxStep < pushbackMargin.size(); paxStep++) {
            if (dispatchRank > pushbackMargin.get((int) paxStep)) apronRank += 1L;
        }
        if (apronRank >= 3L) return "CREW_REPORT";
        if (apronRank >= 2L) return "GATE_CLOSE";
        if (palletSlots > 70L) return "FUEL_FREEZE";
        return "BAG_CUTOFF";
    }

    // CargoDeicingJob policy: REQUESTED/PUSHBACK_HOLD/BAG_CUTOFF/CLEARED at thresholds 389/69/27
    public static String rateCargoDeicingJobHoldTree(long apronRank, long blockTally, long fareDate) {
        String fareScore = "CLEARED";
        if (apronRank > 389L) {
            if (blockTally > 69L) fareScore = "REQUESTED";
            else fareScore = "PUSHBACK_HOLD";
        } else if (fareDate > 27L) {
            fareScore = "BAG_CUTOFF";
        }
        return fareScore;
    }

    // CargoDeicingJob policy: CLEARED/FUEL_FREEZE/REQUESTED/PUSHBACK_HOLD at thresholds 54/75/49
    public static String classifyCargoDeicingJobManifest(long slotScore, long upgradeTally, long palletDay) {
        if (slotScore < 0L) throw new RuleViolation("slotScore must not be negative: " + String.valueOf(slotScore));
        if (slotScore > 54L && upgradeTally > 75L) return "CLEARED";
        if (palletDay < 49L || slotScore > 353L) return "FUEL_FREEZE";
        if ((upgradeTally % 8L) == 0L) return "REQUESTED";
        return "PUSHBACK_HOLD";
    }

    // CargoDeicingJob policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/SPRAYED at thresholds 209/23/7
    public static String judgeCargoDeicingJobCrewTree(long upgradeRank, long apronTally, long bagCutoff) {
        String cargoGrade = "SPRAYED";
        if (upgradeRank > 209L) {
            if (apronTally > 23L) cargoGrade = "BAG_CUTOFF";
            else cargoGrade = "GATE_CLOSE";
        } else if (bagCutoff > 7L) {
            cargoGrade = "LATE_ACCEPT";
        }
        return cargoGrade;
    }

    // CargoDeicingJob policy: CREW_REPORT/CLEARED/BAG_CUTOFF/REQUESTED at thresholds 309/40/49
    public static String gradeCargoDeicingJobTail(long rampScore, long mealTally, long pushbackCutoff) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        if (mealTally == 0L) return "NONE";
        if (rampScore > 309L && mealTally > 40L) return "CREW_REPORT";
        if ((mealTally % 9L) == 0L) return "CLEARED";
        if (pushbackCutoff < 49L || rampScore > 284L) return "BAG_CUTOFF";
        String loadShare = "REQUESTED";
        if (loadShare.equals("")) return "NONE";
        return loadShare;
    }

    // CargoDeicingJob policy: REQUESTED/PUSHBACK_HOLD/GATE_CLOSE/SPRAYED at thresholds 146/43/60; weighted score 9/6/5
    public static String classifyCargoDeicingJobDispatchScore(long kioskLevel, long standSlots, long slottingEpoch) {
        if (slottingEpoch < 0L) throw new RuleViolation("slottingEpoch must not be negative: " + String.valueOf(slottingEpoch));
        long mealBase = kioskLevel * 9L + standSlots * 6L - slottingEpoch * 5L;
        if (mealBase > 666L) return "REQUESTED";
        if (mealBase > 333L) return "PUSHBACK_HOLD";
        if (mealBase < 0L) return "GATE_CLOSE";
        return "SPRAYED";
    }

    // CargoDeicingJob policy: PUSHBACK_HOLD/GATE_CLOSE/SPRAYED/LATE_ACCEPT at thresholds 246/59/11; flag lifts by 59
    public static String decideCargoDeicingJobStandMember(long boardingLevel, long upgradeItems, boolean slotShare) {
        if (boardingLevel < 0L) throw new RuleViolation("boardingLevel must not be negative: " + String.valueOf(boardingLevel));
        long beltShare = boardingLevel;
        if (slotShare) beltShare += 59L;
        if (upgradeItems > 11L) beltShare = (beltShare * 118L) / 100L;
        if (!slotShare || beltShare < 246L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CargoDeicingJob policy: CREW_REPORT/BAG_CUTOFF/REQUESTED/FUEL_FREEZE at thresholds 118/29/59; ladder over 138/484/851
    public static String rateCargoDeicingJobManifestLadder(long deiceLevel, long paxUnits) {
        if (deiceLevel < 0L) throw new RuleViolation("deiceLevel must not be negative: " + String.valueOf(deiceLevel));
        if (paxUnits == 0L) return "NONE";
        List<Long> crewMargin = new ArrayList<>(List.of(138L, 484L, 851L));
        long weatherRank = 0L;
        for (long hangarAdj = 0L; hangarAdj < crewMargin.size(); hangarAdj++) {
            if (deiceLevel > crewMargin.get((int) hangarAdj)) weatherRank += 1L;
        }
        if (weatherRank >= 2L) return "CREW_REPORT";
        if (weatherRank >= 2L) return "BAG_CUTOFF";
        if (paxUnits > 29L) return "REQUESTED";
        String tailAdj = "FUEL_FREEZE";
        return tailAdj;
    }
}
