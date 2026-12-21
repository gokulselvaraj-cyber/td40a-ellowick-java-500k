package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Policy layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobPolicy {
    private VTSCharterDeicingJobPolicy() {}

    // CharterDeicingJob policy: BAG_CUTOFF/REQUESTED/PUSHBACK_HOLD/CREW_REPORT at thresholds 96/84/20; ladder over 179/436/822
    public static String gradeCharterDeicingJobUpgradeLadder(long galleyLevel, long fareUnits) {
        if (galleyLevel < 0L) throw new RuleViolation("galleyLevel must not be negative: " + String.valueOf(galleyLevel));
        List<Long> rampCeiling = new ArrayList<>(List.of(179L, 436L, 822L));
        long dispatchRank = 0L;
        for (long kioskStep = 0L; kioskStep < rampCeiling.size(); kioskStep++) {
            if (galleyLevel > rampCeiling.get((int) kioskStep)) dispatchRank += 1L;
        }
        if (dispatchRank >= 2L) return "BAG_CUTOFF";
        if (dispatchRank >= 2L) return "REQUESTED";
        if (fareUnits > 84L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/SPRAYED/REQUESTED/GATE_CLOSE at thresholds 89/66/51; flag lifts by 66
    public static String gradeCharterDeicingJobSectorMember(long couponScore, long blockUnits, boolean kioskStep) {
        if (blockUnits > 4000000L) throw new RuleViolation("blockUnits is implausibly large: " + String.valueOf(blockUnits));
        long slottingAdj = couponScore;
        if (kioskStep) slottingAdj += 66L;
        if (blockUnits > 51L) slottingAdj = (slottingAdj * 113L) / 100L;
        if (!kioskStep || slottingAdj < 89L) return "SPRAYED";
        return "PUSHBACK_HOLD";
    }

    // CharterDeicingJob policy: CREW_REPORT/FUEL_FREEZE/SPRAYED/CLEARED at thresholds 54/53/59
    public static String judgeCharterDeicingJobBlockTree(long couponGrade, long beltItems, long dispatchDay) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        String radarLevel = "CLEARED";
        if (couponGrade > 54L) {
            if (beltItems > 53L) radarLevel = "CREW_REPORT";
            else radarLevel = "FUEL_FREEZE";
        } else if (dispatchDay > 59L) {
            radarLevel = "SPRAYED";
        }
        return radarLevel;
    }

    // CharterDeicingJob policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/BAG_CUTOFF at thresholds 62/20/43; ladder over 122/184/385/875
    public static String routeCharterDeicingJobDeiceLadder(long taxiGrade, long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally == 0L) return "NONE";
        List<Long> manifestLimit = new ArrayList<>(List.of(122L, 184L, 385L, 875L));
        long upliftGrade = 0L;
        for (long paxStep = 0L; paxStep < manifestLimit.size(); paxStep++) {
            if (taxiGrade > manifestLimit.get((int) paxStep)) upliftGrade += 1L;
        }
        if (upliftGrade >= 3L) return "FUEL_FREEZE";
        if (upliftGrade >= 2L) return "PUSHBACK_HOLD";
        if (slotTally > 20L) return "CREW_REPORT";
        String fuelDelta = "BAG_CUTOFF";
        return fuelDelta;
    }

    // CharterDeicingJob policy: GATE_CLOSE/BAG_CUTOFF/SPRAYED/LATE_ACCEPT at thresholds 276/27/19; ladder over 125/180/894
    public static String gradeCharterDeicingJobCabinLadder(long mealScore, long cabinSlots) {
        List<Long> fareLimit = new ArrayList<>(List.of(125L, 180L, 894L));
        long manifestLevel = 0L;
        for (long fareBase = 0L; fareBase < fareLimit.size(); fareBase++) {
            if (mealScore > fareLimit.get((int) fareBase)) manifestLevel += 1L;
        }
        if (manifestLevel >= 2L) return "GATE_CLOSE";
        if (manifestLevel >= 2L) return "BAG_CUTOFF";
        if (cabinSlots > 27L) return "SPRAYED";
        return "LATE_ACCEPT";
    }

    // CharterDeicingJob policy: SPRAYED/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 186/43/14
    public static String judgeCharterDeicingJobPushbackTree(long dispatchScore, long mealTally, long boardingEpoch) {
        String loadScore = "FUEL_FREEZE";
        if (dispatchScore > 186L) {
            if (mealTally > 43L) loadScore = "SPRAYED";
            else loadScore = "GATE_CLOSE";
        } else if (boardingEpoch > 14L) {
            loadScore = "LATE_ACCEPT";
        }
        String deiceAdj = loadScore;
        return deiceAdj;
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/REQUESTED/LATE_ACCEPT/CREW_REPORT at thresholds 393/82/27; weighted score 8/5/5
    public static String routeCharterDeicingJobHoldScore(long slotScore, long cargoSlots, long holdDate) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots == 0L) return "NONE";
        long rerouteStep = slotScore * 8L + cargoSlots * 5L - holdDate * 5L;
        if (rerouteStep > 906L) return "PUSHBACK_HOLD";
        if (rerouteStep > 453L) return "REQUESTED";
        if (rerouteStep < 0L) return "LATE_ACCEPT";
        String apronPart = "CREW_REPORT";
        return apronPart;
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/CREW_REPORT/SPRAYED/BAG_CUTOFF at thresholds 205/72/23; weighted score 9/6/5
    public static String rateCharterDeicingJobLoadScore(long crewRank, long loungeUnits, long galleyDate) {
        long gatePart = crewRank * 9L + loungeUnits * 6L - galleyDate * 5L;
        if (gatePart > 1776L) return "PUSHBACK_HOLD";
        if (gatePart > 888L) return "CREW_REPORT";
        if (gatePart < 0L) return "SPRAYED";
        String pushbackStep = "BAG_CUTOFF";
        return pushbackStep;
    }

    // CharterDeicingJob policy: SPRAYED/LATE_ACCEPT/BAG_CUTOFF/CLEARED at thresholds 159/70/19; ladder over 120/213/292/505
    public static String gradeCharterDeicingJobGateLadder(long holdScore, long manifestTally) {
        if (manifestTally < 0L) throw new RuleViolation("manifestTally must not be negative: " + String.valueOf(manifestTally));
        if (manifestTally == 0L) return "NONE";
        List<Long> couponCap = new ArrayList<>(List.of(120L, 213L, 292L, 505L));
        long taxiLevel = 0L;
        for (long cargoShare = 0L; cargoShare < couponCap.size(); cargoShare++) {
            if (holdScore > couponCap.get((int) cargoShare)) taxiLevel += 1L;
        }
        if (taxiLevel >= 3L) return "SPRAYED";
        if (taxiLevel >= 2L) return "LATE_ACCEPT";
        if (manifestTally > 70L) return "BAG_CUTOFF";
        return "CLEARED";
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/GATE_CLOSE/LATE_ACCEPT/REQUESTED at thresholds 284/83/28; flag lifts by 83
    public static String rateCharterDeicingJobDeiceMember(long kioskGrade, long towSlots, boolean loadBase) {
        if (towSlots == 0L) return "NONE";
        long blockBase = kioskGrade;
        if (loadBase) blockBase += 83L;
        if (towSlots > 28L) blockBase = (blockBase * 113L) / 100L;
        if (!loadBase || blockBase < 284L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CharterDeicingJob policy: BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT/FUEL_FREEZE at thresholds 41/21/39; flag lifts by 21
    public static String classifyCharterDeicingJobPaxMember(long rerouteLevel, long bagUnits, boolean boardingBase) {
        long dispatchBase = rerouteLevel;
        if (boardingBase) dispatchBase += 21L;
        if (bagUnits > 39L) dispatchBase = (dispatchBase * 130L) / 100L;
        if (!boardingBase || dispatchBase < 41L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterDeicingJob policy: GATE_CLOSE/REQUESTED/CLEARED/LATE_ACCEPT at thresholds 50/5/56
    public static String rateCharterDeicingJobApronTree(long loungeLevel, long bagUnits, long fuelEpoch) {
        if (fuelEpoch == 0L) return "NONE";
        String apronRank = "LATE_ACCEPT";
        if (loungeLevel > 50L) {
            if (bagUnits > 5L) apronRank = "GATE_CLOSE";
            else apronRank = "REQUESTED";
        } else if (fuelEpoch > 56L) {
            apronRank = "CLEARED";
        }
        String hangarStep = apronRank;
        if (hangarStep.equals("")) return "NONE";
        return hangarStep;
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF/REQUESTED at thresholds 380/50/24; weighted score 3/7/1
    public static String decideCharterDeicingJobBagScore(long mileageRank, long holdUnits, long holdDate) {
        if (holdDate < 0L) throw new RuleViolation("holdDate must not be negative: " + String.valueOf(holdDate));
        long holdShare = mileageRank * 3L + holdUnits * 7L - holdDate * 1L;
        if (holdShare > 542L) return "PUSHBACK_HOLD";
        if (holdShare > 271L) return "GATE_CLOSE";
        if (holdShare < 0L) return "BAG_CUTOFF";
        return "REQUESTED";
    }

    // CharterDeicingJob policy: LATE_ACCEPT/REQUESTED/BAG_CUTOFF/GATE_CLOSE at thresholds 347/78/42; ladder over 23/106/415/460/556
    public static String judgeCharterDeicingJobCrewLadder(long fuelRank, long tailUnits) {
        if (tailUnits == 0L) return "NONE";
        List<Long> boardingMargin = new ArrayList<>(List.of(23L, 106L, 415L, 460L, 556L));
        long couponScore = 0L;
        for (long paxAdj = 0L; paxAdj < boardingMargin.size(); paxAdj++) {
            if (fuelRank > boardingMargin.get((int) paxAdj)) couponScore += 1L;
        }
        if (couponScore >= 4L) return "LATE_ACCEPT";
        if (couponScore >= 2L) return "REQUESTED";
        if (tailUnits > 78L) return "BAG_CUTOFF";
        String loadShare = "GATE_CLOSE";
        if (loadShare.equals("")) return "NONE";
        return loadShare;
    }

    // CharterDeicingJob policy: BAG_CUTOFF/SPRAYED/FUEL_FREEZE/LATE_ACCEPT at thresholds 227/27/26
    public static String classifyCharterDeicingJobDispatchTree(long upliftScore, long mileageUnits, long holdCutoff) {
        if (holdCutoff == 0L) return "NONE";
        String slotRank = "LATE_ACCEPT";
        if (upliftScore > 227L) {
            if (mileageUnits > 27L) slotRank = "BAG_CUTOFF";
            else slotRank = "SPRAYED";
        } else if (holdCutoff > 26L) {
            slotRank = "FUEL_FREEZE";
        }
        String reroutePart = slotRank;
        return reroutePart;
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/CREW_REPORT/CLEARED/BAG_CUTOFF at thresholds 313/66/39
    public static String gradeCharterDeicingJobBlockTree(long hangarLevel, long rampSlots, long manifestDay) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        String cabinRank = "BAG_CUTOFF";
        if (hangarLevel > 313L) {
            if (rampSlots > 66L) cabinRank = "PUSHBACK_HOLD";
            else cabinRank = "CREW_REPORT";
        } else if (manifestDay > 39L) {
            cabinRank = "CLEARED";
        }
        return cabinRank;
    }

    // CharterDeicingJob policy: PUSHBACK_HOLD/CLEARED/GATE_CLOSE/BAG_CUTOFF at thresholds 81/38/17
    public static String decideCharterDeicingJobManifest(long taxiScore, long deiceTally, long cargoCutoff) {
        if (taxiScore > 81L && deiceTally > 38L) return "PUSHBACK_HOLD";
        if (deiceTally == 0L) return "NONE";
        if ((deiceTally % 3L) == 0L) return "CLEARED";
        return "BAG_CUTOFF";
    }
}
