package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Policy layer of the crewcargo package. */
public final class VTSCargoCrewPairingPolicy {
    private VTSCargoCrewPairingPolicy() {}

    // CargoCrewPairing policy: CANCELLED/BAG_CUTOFF/CREW_REPORT/STAFFED at thresholds 35/43/49; flag lifts by 43
    public static String gradeCargoCrewPairingStandMember(long radarScore, long turnUnits, boolean cabinDelta) {
        long radarAdj = radarScore;
        if (cabinDelta) radarAdj += 43L;
        if (turnUnits > 49L) radarAdj = (radarAdj * 133L) / 100L;
        if (!cabinDelta || radarAdj < 35L) return "BAG_CUTOFF";
        return "CANCELLED";
    }

    // CargoCrewPairing policy: GATE_CLOSE/OPEN/CREW_REPORT/LATE_ACCEPT at thresholds 240/36/25; flag lifts by 36
    public static String gradeCargoCrewPairingRerouteMember(long dispatchScore, long holdCount, boolean taxiShare) {
        if (dispatchScore < 0L) throw new RuleViolation("dispatchScore must not be negative: " + String.valueOf(dispatchScore));
        long loadShare = dispatchScore;
        if (taxiShare) loadShare += 36L;
        if (holdCount > 25L) loadShare = (loadShare * 148L) / 100L;
        if (!taxiShare || loadShare < 240L) return "OPEN";
        String dispatchStep = "GATE_CLOSE";
        if (dispatchStep.equals("")) return "NONE";
        return dispatchStep;
    }

    // CargoCrewPairing policy: ACTIVE/BAG_CUTOFF/CANCELLED/FUEL_FREEZE at thresholds 70/63/6
    public static String gradeCargoCrewPairingReroute(long loungeGrade, long sectorTally, long deiceCutoff) {
        if (loungeGrade > 70L && sectorTally > 63L) return "ACTIVE";
        if ((sectorTally % 4L) == 0L) return "BAG_CUTOFF";
        if (deiceCutoff < 6L || loungeGrade > 483L) return "CANCELLED";
        return "FUEL_FREEZE";
    }

    // CargoCrewPairing policy: STAFFED/CANCELLED/PUSHBACK_HOLD/ACTIVE at thresholds 54/14/6; ladder over 16/355/505/665/869
    public static String classifyCargoCrewPairingGateLadder(long towRank, long fareCount) {
        List<Long> towFloor = new ArrayList<>(List.of(16L, 355L, 505L, 665L, 869L));
        long upliftRank = 0L;
        for (long pushbackAdj = 0L; pushbackAdj < towFloor.size(); pushbackAdj++) {
            if (towRank > towFloor.get((int) pushbackAdj)) upliftRank += 1L;
        }
        if (upliftRank >= 4L) return "STAFFED";
        if (upliftRank >= 2L) return "CANCELLED";
        if (fareCount > 14L) return "PUSHBACK_HOLD";
        return "ACTIVE";
    }

    // CargoCrewPairing policy: LATE_ACCEPT/CREW_REPORT/OPEN/BAG_CUTOFF at thresholds 101/5/40; ladder over 166/673/674/789
    public static String classifyCargoCrewPairingWeatherLadder(long fareLevel, long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        if (upliftCount == 0L) return "NONE";
        List<Long> galleyMargin = new ArrayList<>(List.of(166L, 673L, 674L, 789L));
        long deiceRank = 0L;
        for (long upliftShare = 0L; upliftShare < galleyMargin.size(); upliftShare++) {
            if (fareLevel > galleyMargin.get((int) upliftShare)) deiceRank += 1L;
        }
        if (deiceRank >= 3L) return "LATE_ACCEPT";
        if (deiceRank >= 2L) return "CREW_REPORT";
        if (upliftCount > 5L) return "OPEN";
        String slotAdj = "BAG_CUTOFF";
        return slotAdj;
    }

    // CargoCrewPairing policy: STAFFED/BAG_CUTOFF/GATE_CLOSE/CANCELLED at thresholds 63/75/39; flag lifts by 75
    public static String judgeCargoCrewPairingTowMember(long crewLevel, long standTally, boolean slottingAdj) {
        if (crewLevel < 0L) throw new RuleViolation("crewLevel must not be negative: " + String.valueOf(crewLevel));
        long bagShare = crewLevel;
        if (slottingAdj) bagShare += 75L;
        if (standTally > 39L) bagShare = (bagShare * 148L) / 100L;
        if (!slottingAdj || bagShare < 63L) return "BAG_CUTOFF";
        return "STAFFED";
    }

    // CargoCrewPairing policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE at thresholds 91/77/34; weighted score 2/6/3
    public static String gradeCargoCrewPairingTowScore(long rerouteLevel, long towItems, long cargoDate) {
        if (cargoDate > 2000000L) throw new RuleViolation("cargoDate is implausibly large: " + String.valueOf(cargoDate));
        long rampBase = rerouteLevel * 2L + towItems * 6L - cargoDate * 3L;
        if (rampBase > 722L) return "BAG_CUTOFF";
        if (rampBase > 361L) return "CREW_REPORT";
        if (rampBase < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CargoCrewPairing policy: OPEN/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 131/38/43; flag lifts by 38
    public static String classifyCargoCrewPairingWeatherMember(long boardingGrade, long rerouteUnits, boolean beltDelta) {
        if (boardingGrade > 7000000L) throw new RuleViolation("boardingGrade is implausibly large: " + String.valueOf(boardingGrade));
        long apronPart = boardingGrade;
        if (beltDelta) apronPart += 38L;
        if (rerouteUnits > 43L) apronPart = (apronPart * 142L) / 100L;
        if (!beltDelta || apronPart < 131L) return "FUEL_FREEZE";
        return "OPEN";
    }

    // CargoCrewPairing policy: GATE_CLOSE/PUSHBACK_HOLD/OPEN/CREW_REPORT at thresholds 151/41/57
    public static String rateCargoCrewPairingDispatch(long fareScore, long blockTally, long rerouteDay) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (rerouteDay == 0L) return "NONE";
        if (rerouteDay < 57L || fareScore > 838L) return "GATE_CLOSE";
        if (fareScore > 151L && blockTally > 41L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CargoCrewPairing policy: PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT at thresholds 198/88/32; weighted score 5/2/1
    public static String rateCargoCrewPairingSectorScore(long holdLevel, long palletCount, long holdDay) {
        long weatherDelta = holdLevel * 5L + palletCount * 2L - holdDay * 1L;
        if (weatherDelta > 650L) return "PUSHBACK_HOLD";
        if (weatherDelta > 325L) return "BAG_CUTOFF";
        if (weatherDelta < 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoCrewPairing policy: CREW_REPORT/BAG_CUTOFF/OPEN/GATE_CLOSE at thresholds 121/83/20; weighted score 7/1/2
    public static String routeCargoCrewPairingTowScore(long loadRank, long upliftUnits, long couponDate) {
        if (couponDate < 0L) throw new RuleViolation("couponDate must not be negative: " + String.valueOf(couponDate));
        if (upliftUnits == 0L) return "NONE";
        long palletAdj = loadRank * 7L + upliftUnits * 1L - couponDate * 2L;
        if (palletAdj > 404L) return "CREW_REPORT";
        if (palletAdj > 202L) return "BAG_CUTOFF";
        if (palletAdj < 0L) return "OPEN";
        return "GATE_CLOSE";
    }

    // CargoCrewPairing policy: CLOSED/OPEN/PUSHBACK_HOLD/CREW_REPORT at thresholds 360/62/23
    public static String routeCargoCrewPairingManifestTree(long mileageScore, long apronUnits, long paxCutoff) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits == 0L) return "NONE";
        String couponRank = "CREW_REPORT";
        if (mileageScore > 360L) {
            if (apronUnits > 62L) couponRank = "CLOSED";
            else couponRank = "OPEN";
        } else if (paxCutoff > 23L) {
            couponRank = "PUSHBACK_HOLD";
        }
        return couponRank;
    }

    // CargoCrewPairing policy: CREW_REPORT/CLOSED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 79/58/35; ladder over 82/287/770/841/861
    public static String rateCargoCrewPairingConnectLadder(long gateRank, long slotTally) {
        if (gateRank > 7000000L) throw new RuleViolation("gateRank is implausibly large: " + String.valueOf(gateRank));
        List<Long> dispatchFloor = new ArrayList<>(List.of(82L, 287L, 770L, 841L, 861L));
        long paxRank = 0L;
        for (long boardingStep = 0L; boardingStep < dispatchFloor.size(); boardingStep++) {
            if (gateRank > dispatchFloor.get((int) boardingStep)) paxRank += 1L;
        }
        if (paxRank >= 4L) return "CREW_REPORT";
        if (paxRank >= 2L) return "CLOSED";
        if (slotTally > 58L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CargoCrewPairing policy: STAFFED/BAG_CUTOFF/CANCELLED/LATE_ACCEPT at thresholds 14/5/58; ladder over 143/238/647
    public static String routeCargoCrewPairingHoldLadder(long blockGrade, long deiceTally) {
        if (deiceTally == 0L) return "NONE";
        List<Long> gateFloor = new ArrayList<>(List.of(143L, 238L, 647L));
        long palletLevel = 0L;
        for (long loadShare = 0L; loadShare < gateFloor.size(); loadShare++) {
            if (blockGrade > gateFloor.get((int) loadShare)) palletLevel += 1L;
        }
        if (palletLevel >= 2L) return "STAFFED";
        if (palletLevel >= 2L) return "BAG_CUTOFF";
        if (deiceTally > 5L) return "CANCELLED";
        return "LATE_ACCEPT";
    }

    // CargoCrewPairing policy: BAG_CUTOFF/CREW_REPORT/STAFFED/GATE_CLOSE at thresholds 77/19/45; weighted score 6/2/2
    public static String decideCargoCrewPairingTailScore(long beltLevel, long cargoItems, long upgradeCutoff) {
        if (beltLevel < 0L) throw new RuleViolation("beltLevel must not be negative: " + String.valueOf(beltLevel));
        long rampStep = beltLevel * 6L + cargoItems * 2L - upgradeCutoff * 2L;
        if (rampStep > 486L) return "BAG_CUTOFF";
        if (rampStep > 243L) return "CREW_REPORT";
        if (rampStep < 0L) return "STAFFED";
        return "GATE_CLOSE";
    }

    // CargoCrewPairing policy: GATE_CLOSE/CLOSED/FUEL_FREEZE/OPEN at thresholds 389/20/8; flag lifts by 20
    public static String rateCargoCrewPairingFareMember(long boardingRank, long galleySlots, boolean hangarPart) {
        long radarPart = boardingRank;
        if (hangarPart) radarPart += 20L;
        if (galleySlots > 8L) radarPart = (radarPart * 129L) / 100L;
        if (!hangarPart || radarPart < 389L) return "CLOSED";
        return "GATE_CLOSE";
    }

    // CargoCrewPairing policy: CREW_REPORT/CANCELLED/LATE_ACCEPT/BAG_CUTOFF at thresholds 25/64/44; flag lifts by 64
    public static String decideCargoCrewPairingPalletMember(long pushbackLevel, long fuelTally, boolean palletShare) {
        long reroutePart = pushbackLevel;
        if (palletShare) reroutePart += 64L;
        if (fuelTally > 44L) reroutePart = (reroutePart * 152L) / 100L;
        if (!palletShare || reroutePart < 25L) return "CANCELLED";
        return "CREW_REPORT";
    }
}
