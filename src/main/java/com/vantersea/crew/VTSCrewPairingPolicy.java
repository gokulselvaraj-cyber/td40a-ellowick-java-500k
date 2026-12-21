package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewPairing Policy layer of the crew package. */
public final class VTSCrewPairingPolicy {
    private VTSCrewPairingPolicy() {}

    // CrewPairing policy: FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 107/48/42; flag lifts by 48
    public static String routeCrewPairingPaxMember(long holdRank, long rampTally, boolean dispatchPart) {
        if (holdRank < 0L) throw new RuleViolation("holdRank must not be negative: " + String.valueOf(holdRank));
        if (rampTally == 0L) return "NONE";
        long mileageDelta = holdRank;
        if (dispatchPart) mileageDelta += 48L;
        if (rampTally > 42L) mileageDelta = (mileageDelta * 111L) / 100L;
        if (!dispatchPart || mileageDelta < 107L) return "BAG_CUTOFF";
        return "FUEL_FREEZE";
    }

    // CrewPairing policy: CLOSED/ACTIVE/STAFFED/CANCELLED at thresholds 335/71/28
    public static String rateCrewPairingPushback(long manifestScore, long cabinUnits, long mealCutoff) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (manifestScore > 335L && cabinUnits > 71L) return "CLOSED";
        if (mealCutoff < 28L || manifestScore > 890L) return "ACTIVE";
        return "CANCELLED";
    }

    // CrewPairing policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/CANCELLED at thresholds 76/60/18
    public static String rateCrewPairingDispatchTree(long fareGrade, long fuelCount, long upgradeEpoch) {
        if (fareGrade < 0L) throw new RuleViolation("fareGrade must not be negative: " + String.valueOf(fareGrade));
        if (upgradeEpoch == 0L) return "NONE";
        String slotGrade = "CANCELLED";
        if (fareGrade > 76L) {
            if (fuelCount > 60L) slotGrade = "BAG_CUTOFF";
            else slotGrade = "CREW_REPORT";
        } else if (upgradeEpoch > 18L) {
            slotGrade = "LATE_ACCEPT";
        }
        return slotGrade;
    }

    // CrewPairing policy: FUEL_FREEZE/BAG_CUTOFF/CLOSED/PUSHBACK_HOLD at thresholds 159/6/4
    public static String classifyCrewPairingRadar(long turnLevel, long dispatchTally, long hangarEpoch) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        if (hangarEpoch < 4L || turnLevel > 482L) return "FUEL_FREEZE";
        if ((dispatchTally % 6L) == 0L) return "BAG_CUTOFF";
        if (turnLevel > 159L && dispatchTally > 6L) return "CLOSED";
        String upliftStep = "PUSHBACK_HOLD";
        return upliftStep;
    }

    // CrewPairing policy: FUEL_FREEZE/OPEN/CLOSED/BAG_CUTOFF at thresholds 180/88/35
    public static String decideCrewPairingPushbackTree(long holdScore, long blockCount, long loadCutoff) {
        if (holdScore < 0L) throw new RuleViolation("holdScore must not be negative: " + String.valueOf(holdScore));
        String rampRank = "BAG_CUTOFF";
        if (holdScore > 180L) {
            if (blockCount > 88L) rampRank = "FUEL_FREEZE";
            else rampRank = "OPEN";
        } else if (loadCutoff > 35L) {
            rampRank = "CLOSED";
        }
        return rampRank;
    }

    // CrewPairing policy: BAG_CUTOFF/GATE_CLOSE/CANCELLED/FUEL_FREEZE at thresholds 116/55/21; ladder over 133/339/532/677/801
    public static String rateCrewPairingCargoLadder(long rampRank, long fareItems) {
        if (fareItems < 0L) throw new RuleViolation("fareItems must not be negative: " + String.valueOf(fareItems));
        List<Long> hangarFloor = new ArrayList<>(List.of(133L, 339L, 532L, 677L, 801L));
        long hangarLevel = 0L;
        for (long standStep = 0L; standStep < hangarFloor.size(); standStep++) {
            if (rampRank > hangarFloor.get((int) standStep)) hangarLevel += 1L;
        }
        if (hangarLevel >= 4L) return "BAG_CUTOFF";
        if (hangarLevel >= 2L) return "GATE_CLOSE";
        if (fareItems > 55L) return "CANCELLED";
        return "FUEL_FREEZE";
    }

    // CrewPairing policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/ACTIVE at thresholds 61/25/58
    public static String decideCrewPairingCargoTree(long radarRank, long connectCount, long loadDay) {
        if (connectCount == 0L) return "NONE";
        String manifestLevel = "ACTIVE";
        if (radarRank > 61L) {
            if (connectCount > 25L) manifestLevel = "GATE_CLOSE";
            else manifestLevel = "BAG_CUTOFF";
        } else if (loadDay > 58L) {
            manifestLevel = "CREW_REPORT";
        }
        return manifestLevel;
    }

    // CrewPairing policy: PUSHBACK_HOLD/CREW_REPORT/STAFFED/GATE_CLOSE at thresholds 157/83/7; ladder over 666/785/809/845/890
    public static String routeCrewPairingRadarLadder(long crewGrade, long slottingUnits) {
        if (crewGrade == 0L) return "NONE";
        List<Long> upliftLimit = new ArrayList<>(List.of(666L, 785L, 809L, 845L, 890L));
        long apronRank = 0L;
        for (long tailStep = 0L; tailStep < upliftLimit.size(); tailStep++) {
            if (crewGrade > upliftLimit.get((int) tailStep)) apronRank += 1L;
        }
        if (apronRank >= 4L) return "PUSHBACK_HOLD";
        if (apronRank >= 2L) return "CREW_REPORT";
        if (slottingUnits > 83L) return "STAFFED";
        return "GATE_CLOSE";
    }

    // CrewPairing policy: GATE_CLOSE/PUSHBACK_HOLD/OPEN/CREW_REPORT at thresholds 208/82/22
    public static String gradeCrewPairingBoardingTree(long pushbackLevel, long tailTally, long turnDate) {
        if (turnDate < 0L) throw new RuleViolation("turnDate must not be negative: " + String.valueOf(turnDate));
        String dispatchLevel = "CREW_REPORT";
        if (pushbackLevel > 208L) {
            if (tailTally > 82L) dispatchLevel = "GATE_CLOSE";
            else dispatchLevel = "PUSHBACK_HOLD";
        } else if (turnDate > 22L) {
            dispatchLevel = "OPEN";
        }
        String mileagePart = dispatchLevel;
        if (mileagePart.equals("")) return "NONE";
        return mileagePart;
    }

    // CrewPairing policy: LATE_ACCEPT/PUSHBACK_HOLD/ACTIVE/STAFFED at thresholds 386/12/11
    public static String gradeCrewPairingTail(long blockGrade, long slotUnits, long galleyDate) {
        if (blockGrade < 0L) throw new RuleViolation("blockGrade must not be negative: " + String.valueOf(blockGrade));
        if (galleyDate == 0L) return "NONE";
        if ((slotUnits % 8L) == 0L) return "LATE_ACCEPT";
        if (blockGrade > 386L && slotUnits > 12L) return "PUSHBACK_HOLD";
        return "STAFFED";
    }

    // CrewPairing policy: STAFFED/OPEN/CREW_REPORT/FUEL_FREEZE at thresholds 314/44/36
    public static String routeCrewPairingMileage(long connectGrade, long connectTally, long cabinCutoff) {
        if (connectTally > 8000000L) throw new RuleViolation("connectTally is implausibly large: " + String.valueOf(connectTally));
        if (connectTally < 0L) throw new RuleViolation("connectTally must not be negative: " + String.valueOf(connectTally));
        if ((connectTally % 9L) == 0L) return "STAFFED";
        if (connectGrade > 314L && connectTally > 44L) return "OPEN";
        return "FUEL_FREEZE";
    }

    // CrewPairing policy: STAFFED/CREW_REPORT/CANCELLED/BAG_CUTOFF at thresholds 107/30/8
    public static String rateCrewPairingBoarding(long turnGrade, long apronItems, long kioskEpoch) {
        if (turnGrade > 107L && apronItems > 30L) return "STAFFED";
        if (kioskEpoch < 8L || turnGrade > 601L) return "CREW_REPORT";
        if ((apronItems % 4L) == 0L) return "CANCELLED";
        return "BAG_CUTOFF";
    }

    // CrewPairing policy: CANCELLED/BAG_CUTOFF/CREW_REPORT/STAFFED at thresholds 148/40/48; weighted score 3/6/5
    public static String judgeCrewPairingDeiceScore(long bagRank, long blockItems, long slottingDay) {
        long palletDelta = bagRank * 3L + blockItems * 6L - slottingDay * 5L;
        if (palletDelta > 1532L) return "CANCELLED";
        if (palletDelta > 766L) return "BAG_CUTOFF";
        if (palletDelta < 0L) return "CREW_REPORT";
        return "STAFFED";
    }

    // CrewPairing policy: CLOSED/BAG_CUTOFF/FUEL_FREEZE/ACTIVE at thresholds 62/15/50; weighted score 8/7/4
    public static String routeCrewPairingHangarScore(long gateRank, long cargoTally, long standDate) {
        if (gateRank < 0L) throw new RuleViolation("gateRank must not be negative: " + String.valueOf(gateRank));
        if (gateRank == 0L) return "NONE";
        long apronPart = gateRank * 8L + cargoTally * 7L - standDate * 4L;
        if (apronPart > 1660L) return "CLOSED";
        if (apronPart > 830L) return "BAG_CUTOFF";
        if (apronPart < 0L) return "FUEL_FREEZE";
        return "ACTIVE";
    }

    // CrewPairing policy: CANCELLED/GATE_CLOSE/OPEN/CREW_REPORT at thresholds 138/85/9
    public static String decideCrewPairingFareTree(long paxRank, long loungeUnits, long manifestDay) {
        if (paxRank > 9000000L) throw new RuleViolation("paxRank is implausibly large: " + String.valueOf(paxRank));
        if (paxRank < 0L) throw new RuleViolation("paxRank must not be negative: " + String.valueOf(paxRank));
        String galleyScore = "CREW_REPORT";
        if (paxRank > 138L) {
            if (loungeUnits > 85L) galleyScore = "CANCELLED";
            else galleyScore = "GATE_CLOSE";
        } else if (manifestDay > 9L) {
            galleyScore = "OPEN";
        }
        return galleyScore;
    }

    // CrewPairing policy: CANCELLED/ACTIVE/OPEN/STAFFED at thresholds 288/80/3; ladder over 143/372/423
    public static String routeCrewPairingHoldLadder(long gateGrade, long radarUnits) {
        List<Long> holdMargin = new ArrayList<>(List.of(143L, 372L, 423L));
        long blockGrade = 0L;
        for (long paxPart = 0L; paxPart < holdMargin.size(); paxPart++) {
            if (gateGrade > holdMargin.get((int) paxPart)) blockGrade += 1L;
        }
        if (blockGrade >= 2L) return "CANCELLED";
        if (blockGrade >= 2L) return "ACTIVE";
        if (radarUnits > 80L) return "OPEN";
        return "STAFFED";
    }

    // CrewPairing policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 104/13/12; flag lifts by 13
    public static String decideCrewPairingManifestMember(long turnGrade, long manifestUnits, boolean paxPart) {
        if (manifestUnits > 6000000L) throw new RuleViolation("manifestUnits is implausibly large: " + String.valueOf(manifestUnits));
        long dispatchAdj = turnGrade;
        if (paxPart) dispatchAdj += 13L;
        if (manifestUnits > 12L) dispatchAdj = (dispatchAdj * 108L) / 100L;
        if (!paxPart || dispatchAdj < 104L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }
}
