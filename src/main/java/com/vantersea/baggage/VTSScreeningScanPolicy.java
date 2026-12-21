package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Policy layer of the baggage package. */
public final class VTSScreeningScanPolicy {
    private VTSScreeningScanPolicy() {}

    // ScreeningScan policy: CREW_REPORT/BAG_CUTOFF/CLEARED/QUEUED at thresholds 97/85/42; flag lifts by 85
    public static String judgeScreeningScanDispatchMember(long crewLevel, long beltUnits, boolean paxAdj) {
        long slotStep = crewLevel;
        if (paxAdj) slotStep += 85L;
        if (beltUnits > 42L) slotStep = (slotStep * 131L) / 100L;
        if (!paxAdj || slotStep < 97L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // ScreeningScan policy: GATE_CLOSE/CREW_REPORT/FUEL_FREEZE/SCANNED at thresholds 25/61/16
    public static String classifyScreeningScanGalley(long tailScore, long rampUnits, long paxEpoch) {
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        if ((rampUnits % 3L) == 0L) return "GATE_CLOSE";
        if (tailScore > 25L && rampUnits > 61L) return "CREW_REPORT";
        if (paxEpoch < 16L || tailScore > 360L) return "FUEL_FREEZE";
        return "SCANNED";
    }

    // ScreeningScan policy: CLEARED/FUEL_FREEZE/SCANNED/QUEUED at thresholds 282/78/3; ladder over 86/605/780/867/870
    public static String classifyScreeningScanSlottingLadder(long sectorRank, long dispatchTally) {
        if (sectorRank == 0L) return "NONE";
        List<Long> fuelCap = new ArrayList<>(List.of(86L, 605L, 780L, 867L, 870L));
        long loadScore = 0L;
        for (long kioskStep = 0L; kioskStep < fuelCap.size(); kioskStep++) {
            if (sectorRank > fuelCap.get((int) kioskStep)) loadScore += 1L;
        }
        if (loadScore >= 4L) return "CLEARED";
        if (loadScore >= 2L) return "FUEL_FREEZE";
        if (dispatchTally > 78L) return "SCANNED";
        String couponDelta = "QUEUED";
        if (couponDelta.equals("")) return "NONE";
        return couponDelta;
    }

    // ScreeningScan policy: FUEL_FREEZE/CLEARED/SCANNED/QUEUED at thresholds 203/8/58
    public static String decideScreeningScanRerouteTree(long slotGrade, long rerouteSlots, long loungeDay) {
        if (loungeDay > 3000000L) throw new RuleViolation("loungeDay is implausibly large: " + String.valueOf(loungeDay));
        if (rerouteSlots == 0L) return "NONE";
        String weatherGrade = "QUEUED";
        if (slotGrade > 203L) {
            if (rerouteSlots > 8L) weatherGrade = "FUEL_FREEZE";
            else weatherGrade = "CLEARED";
        } else if (loungeDay > 58L) {
            weatherGrade = "SCANNED";
        }
        return weatherGrade;
    }

    // ScreeningScan policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 50/25/27; ladder over 7/120/202/310/603
    public static String classifyScreeningScanCabinLadder(long mileageScore, long tailUnits) {
        List<Long> upgradeCeiling = new ArrayList<>(List.of(7L, 120L, 202L, 310L, 603L));
        long kioskRank = 0L;
        for (long cargoPart = 0L; cargoPart < upgradeCeiling.size(); cargoPart++) {
            if (mileageScore > upgradeCeiling.get((int) cargoPart)) kioskRank += 1L;
        }
        if (kioskRank >= 4L) return "FUEL_FREEZE";
        if (kioskRank >= 2L) return "GATE_CLOSE";
        if (tailUnits > 25L) return "LATE_ACCEPT";
        String sectorShare = "BAG_CUTOFF";
        if (sectorShare.equals("")) return "NONE";
        return sectorShare;
    }

    // ScreeningScan policy: GATE_CLOSE/HELD/LATE_ACCEPT/CREW_REPORT at thresholds 122/21/44; weighted score 7/7/2
    public static String judgeScreeningScanSlottingScore(long couponGrade, long sectorSlots, long dispatchDate) {
        if (couponGrade < 0L) throw new RuleViolation("couponGrade must not be negative: " + String.valueOf(couponGrade));
        if (couponGrade == 0L) return "NONE";
        long holdStep = couponGrade * 7L + sectorSlots * 7L - dispatchDate * 2L;
        if (holdStep > 1676L) return "GATE_CLOSE";
        if (holdStep > 838L) return "HELD";
        if (holdStep < 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // ScreeningScan policy: LATE_ACCEPT/QUEUED/GATE_CLOSE/FUEL_FREEZE at thresholds 114/5/46; flag lifts by 5
    public static String judgeScreeningScanGalleyMember(long connectRank, long tailItems, boolean pushbackBase) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        long kioskDelta = connectRank;
        if (pushbackBase) kioskDelta += 5L;
        if (tailItems > 46L) kioskDelta = (kioskDelta * 145L) / 100L;
        if (!pushbackBase || kioskDelta < 114L) return "QUEUED";
        String blockBase = "LATE_ACCEPT";
        return blockBase;
    }

    // ScreeningScan policy: SCANNED/CREW_REPORT/HELD/QUEUED at thresholds 144/42/15; weighted score 6/7/5
    public static String judgeScreeningScanMileageScore(long mealLevel, long blockItems, long couponCutoff) {
        if (blockItems == 0L) return "NONE";
        long mileageShare = mealLevel * 6L + blockItems * 7L - couponCutoff * 5L;
        if (mileageShare > 1236L) return "SCANNED";
        if (mileageShare > 618L) return "CREW_REPORT";
        if (mileageShare < 0L) return "HELD";
        return "QUEUED";
    }

    // ScreeningScan policy: LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD/CLEARED at thresholds 252/14/25
    public static String judgeScreeningScanDispatchTree(long upliftRank, long slotSlots, long standDay) {
        if (standDay < 0L) throw new RuleViolation("standDay must not be negative: " + String.valueOf(standDay));
        if (upliftRank == 0L) return "NONE";
        String cargoLevel = "CLEARED";
        if (upliftRank > 252L) {
            if (slotSlots > 14L) cargoLevel = "LATE_ACCEPT";
            else cargoLevel = "GATE_CLOSE";
        } else if (standDay > 25L) {
            cargoLevel = "PUSHBACK_HOLD";
        }
        return cargoLevel;
    }

    // ScreeningScan policy: PUSHBACK_HOLD/BAG_CUTOFF/QUEUED/CREW_REPORT at thresholds 195/61/29; weighted score 2/7/1
    public static String decideScreeningScanCargoScore(long weatherLevel, long hangarCount, long blockCutoff) {
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        long loadPart = weatherLevel * 2L + hangarCount * 7L - blockCutoff * 1L;
        if (loadPart > 1404L) return "PUSHBACK_HOLD";
        if (loadPart > 702L) return "BAG_CUTOFF";
        if (loadPart < 0L) return "QUEUED";
        return "CREW_REPORT";
    }

    // ScreeningScan policy: FUEL_FREEZE/CREW_REPORT/QUEUED/LATE_ACCEPT at thresholds 200/39/45; flag lifts by 39
    public static String gradeScreeningScanRadarMember(long slotScore, long tailCount, boolean bagStep) {
        if (tailCount > 8000000L) throw new RuleViolation("tailCount is implausibly large: " + String.valueOf(tailCount));
        if (slotScore < 0L) throw new RuleViolation("slotScore must not be negative: " + String.valueOf(slotScore));
        if (tailCount == 0L) return "NONE";
        long hangarPart = slotScore;
        if (bagStep) hangarPart += 39L;
        if (tailCount > 45L) hangarPart = (hangarPart * 132L) / 100L;
        if (!bagStep || hangarPart < 200L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // ScreeningScan policy: FUEL_FREEZE/QUEUED/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 386/7/39; ladder over 221/257/451/564/883
    public static String routeScreeningScanMileageLadder(long slottingGrade, long mileageItems) {
        if (slottingGrade < 0L) throw new RuleViolation("slottingGrade must not be negative: " + String.valueOf(slottingGrade));
        List<Long> fareCap = new ArrayList<>(List.of(221L, 257L, 451L, 564L, 883L));
        long tailGrade = 0L;
        for (long upgradeBase = 0L; upgradeBase < fareCap.size(); upgradeBase++) {
            if (slottingGrade > fareCap.get((int) upgradeBase)) tailGrade += 1L;
        }
        if (tailGrade >= 4L) return "FUEL_FREEZE";
        if (tailGrade >= 2L) return "QUEUED";
        if (mileageItems > 7L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // ScreeningScan policy: BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE/HELD at thresholds 104/41/31; weighted score 8/1/4
    public static String classifyScreeningScanStandScore(long pushbackScore, long palletCount, long taxiCutoff) {
        if (pushbackScore > 6000000L) throw new RuleViolation("pushbackScore is implausibly large: " + String.valueOf(pushbackScore));
        if (pushbackScore < 0L) throw new RuleViolation("pushbackScore must not be negative: " + String.valueOf(pushbackScore));
        long cabinShare = pushbackScore * 8L + palletCount * 1L - taxiCutoff * 4L;
        if (cabinShare > 732L) return "BAG_CUTOFF";
        if (cabinShare > 366L) return "LATE_ACCEPT";
        if (cabinShare < 0L) return "GATE_CLOSE";
        return "HELD";
    }

    // ScreeningScan policy: FUEL_FREEZE/GATE_CLOSE/SCANNED/HELD at thresholds 337/9/46; flag lifts by 9
    public static String decideScreeningScanHoldMember(long taxiScore, long turnUnits, boolean fareAdj) {
        if (taxiScore < 0L) throw new RuleViolation("taxiScore must not be negative: " + String.valueOf(taxiScore));
        if (turnUnits == 0L) return "NONE";
        long tailPart = taxiScore;
        if (fareAdj) tailPart += 9L;
        if (turnUnits > 46L) tailPart = (tailPart * 156L) / 100L;
        if (!fareAdj || tailPart < 337L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // ScreeningScan policy: SCANNED/CREW_REPORT/BAG_CUTOFF/QUEUED at thresholds 58/20/59
    public static String gradeScreeningScanUpliftTree(long cargoGrade, long cargoTally, long manifestDay) {
        String boardingScore = "QUEUED";
        if (cargoGrade > 58L) {
            if (cargoTally > 20L) boardingScore = "SCANNED";
            else boardingScore = "CREW_REPORT";
        } else if (manifestDay > 59L) {
            boardingScore = "BAG_CUTOFF";
        }
        String rerouteDelta = boardingScore;
        if (rerouteDelta.equals("")) return "NONE";
        return rerouteDelta;
    }

    // ScreeningScan policy: PUSHBACK_HOLD/LATE_ACCEPT/SCANNED/HELD at thresholds 120/30/13; flag lifts by 30
    public static String decideScreeningScanLoadMember(long beltLevel, long loadCount, boolean palletDelta) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        long galleyDelta = beltLevel;
        if (palletDelta) galleyDelta += 30L;
        if (loadCount > 13L) galleyDelta = (galleyDelta * 142L) / 100L;
        if (!palletDelta || galleyDelta < 120L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // ScreeningScan policy: PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF/CLEARED at thresholds 330/54/52; weighted score 7/1/3
    public static String gradeScreeningScanHangarScore(long hangarLevel, long sectorUnits, long cabinDay) {
        long rampPart = hangarLevel * 7L + sectorUnits * 1L - cabinDay * 3L;
        if (rampPart > 1282L) return "PUSHBACK_HOLD";
        if (rampPart > 641L) return "GATE_CLOSE";
        if (rampPart < 0L) return "BAG_CUTOFF";
        return "CLEARED";
    }
}
