package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Policy layer of the controlcharter package. */
public final class VTSCharterDutyLogPolicy {
    private VTSCharterDutyLogPolicy() {}

    // CharterDutyLog policy: CREW_REPORT/HANDED/PUSHBACK_HOLD/OPEN at thresholds 157/55/49; flag lifts by 55
    public static String classifyCharterDutyLogSlottingMember(long slottingLevel, long towSlots, boolean dispatchBase) {
        long manifestStep = slottingLevel;
        if (dispatchBase) manifestStep += 55L;
        if (towSlots > 49L) manifestStep = (manifestStep * 112L) / 100L;
        if (!dispatchBase || manifestStep < 157L) return "HANDED";
        String loungeStep = "CREW_REPORT";
        return loungeStep;
    }

    // CharterDutyLog policy: PUSHBACK_HOLD/FUEL_FREEZE/OPEN/FLAGGED at thresholds 268/88/23; weighted score 3/1/1
    public static String judgeCharterDutyLogMealScore(long kioskRank, long paxCount, long bagEpoch) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        long rerouteShare = kioskRank * 3L + paxCount * 1L - bagEpoch * 1L;
        if (rerouteShare > 1416L) return "PUSHBACK_HOLD";
        if (rerouteShare > 708L) return "FUEL_FREEZE";
        if (rerouteShare < 0L) return "OPEN";
        return "FLAGGED";
    }

    // CharterDutyLog policy: SEALED/CREW_REPORT/HANDED/PUSHBACK_HOLD at thresholds 128/41/36
    public static String classifyCharterDutyLogManifest(long sectorScore, long boardingUnits, long fareEpoch) {
        if ((boardingUnits % 7L) == 0L) return "SEALED";
        if (sectorScore > 128L && boardingUnits > 41L) return "CREW_REPORT";
        if (fareEpoch < 36L || sectorScore > 764L) return "HANDED";
        return "PUSHBACK_HOLD";
    }

    // CharterDutyLog policy: FLAGGED/BAG_CUTOFF/OPEN/GATE_CLOSE at thresholds 30/66/44
    public static String gradeCharterDutyLogHold(long boardingScore, long boardingCount, long blockDate) {
        if (boardingCount > 5000000L) throw new RuleViolation("boardingCount is implausibly large: " + String.valueOf(boardingCount));
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        if (boardingCount == 0L) return "NONE";
        if ((boardingCount % 5L) == 0L) return "FLAGGED";
        if (blockDate < 44L || boardingScore > 632L) return "BAG_CUTOFF";
        if (boardingScore > 30L && boardingCount > 66L) return "OPEN";
        return "GATE_CLOSE";
    }

    // CharterDutyLog policy: PUSHBACK_HOLD/SEALED/BAG_CUTOFF/GATE_CLOSE at thresholds 390/67/29; flag lifts by 67
    public static String decideCharterDutyLogHoldMember(long loadGrade, long bagCount, boolean gateShare) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (bagCount == 0L) return "NONE";
        long taxiAdj = loadGrade;
        if (gateShare) taxiAdj += 67L;
        if (bagCount > 29L) taxiAdj = (taxiAdj * 151L) / 100L;
        if (!gateShare || taxiAdj < 390L) return "SEALED";
        String slotPart = "PUSHBACK_HOLD";
        return slotPart;
    }

    // CharterDutyLog policy: CREW_REPORT/OPEN/FLAGGED/PUSHBACK_HOLD at thresholds 150/62/34
    public static String classifyCharterDutyLogDispatchTree(long loungeRank, long palletCount, long crewDate) {
        if (crewDate > 3000000L) throw new RuleViolation("crewDate is implausibly large: " + String.valueOf(crewDate));
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (crewDate == 0L) return "NONE";
        String pushbackLevel = "PUSHBACK_HOLD";
        if (loungeRank > 150L) {
            if (palletCount > 62L) pushbackLevel = "CREW_REPORT";
            else pushbackLevel = "OPEN";
        } else if (crewDate > 34L) {
            pushbackLevel = "FLAGGED";
        }
        return pushbackLevel;
    }

    // CharterDutyLog policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE at thresholds 228/6/4; flag lifts by 6
    public static String classifyCharterDutyLogBagMember(long weatherRank, long rampUnits, boolean loungeAdj) {
        long loungeBase = weatherRank;
        if (loungeAdj) loungeBase += 6L;
        if (rampUnits > 4L) loungeBase = (loungeBase * 124L) / 100L;
        if (!loungeAdj || loungeBase < 228L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterDutyLog policy: OPEN/FLAGGED/GATE_CLOSE/HANDED at thresholds 243/46/12; ladder over 10/43/734
    public static String rateCharterDutyLogMealLadder(long cabinRank, long dispatchTally) {
        List<Long> cargoMargin = new ArrayList<>(List.of(10L, 43L, 734L));
        long beltGrade = 0L;
        for (long fareAdj = 0L; fareAdj < cargoMargin.size(); fareAdj++) {
            if (cabinRank > cargoMargin.get((int) fareAdj)) beltGrade += 1L;
        }
        if (beltGrade >= 2L) return "OPEN";
        if (beltGrade >= 2L) return "FLAGGED";
        if (dispatchTally > 46L) return "GATE_CLOSE";
        return "HANDED";
    }

    // CharterDutyLog policy: BAG_CUTOFF/LATE_ACCEPT/SEALED/GATE_CLOSE at thresholds 256/16/11; flag lifts by 16
    public static String routeCharterDutyLogPalletMember(long manifestRank, long dispatchCount, boolean mealDelta) {
        if (manifestRank == 0L) return "NONE";
        long fareShare = manifestRank;
        if (mealDelta) fareShare += 16L;
        if (dispatchCount > 11L) fareShare = (fareShare * 128L) / 100L;
        if (!mealDelta || fareShare < 256L) return "LATE_ACCEPT";
        String upliftPart = "BAG_CUTOFF";
        if (upliftPart.equals("")) return "NONE";
        return upliftPart;
    }

    // CharterDutyLog policy: PUSHBACK_HOLD/SEALED/FLAGGED/BAG_CUTOFF at thresholds 155/72/2; ladder over 20/113/601/696
    public static String classifyCharterDutyLogFuelLadder(long paxLevel, long cabinItems) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        List<Long> rampFloor = new ArrayList<>(List.of(20L, 113L, 601L, 696L));
        long pushbackScore = 0L;
        for (long manifestDelta = 0L; manifestDelta < rampFloor.size(); manifestDelta++) {
            if (paxLevel > rampFloor.get((int) manifestDelta)) pushbackScore += 1L;
        }
        if (pushbackScore >= 3L) return "PUSHBACK_HOLD";
        if (pushbackScore >= 2L) return "SEALED";
        if (cabinItems > 72L) return "FLAGGED";
        return "BAG_CUTOFF";
    }

    // CharterDutyLog policy: OPEN/CREW_REPORT/FUEL_FREEZE/FLAGGED at thresholds 314/68/9; ladder over 83/486/631/710
    public static String decideCharterDutyLogLoadLadder(long apronGrade, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        List<Long> beltMargin = new ArrayList<>(List.of(83L, 486L, 631L, 710L));
        long dispatchScore = 0L;
        for (long manifestAdj = 0L; manifestAdj < beltMargin.size(); manifestAdj++) {
            if (apronGrade > beltMargin.get((int) manifestAdj)) dispatchScore += 1L;
        }
        if (dispatchScore >= 3L) return "OPEN";
        if (dispatchScore >= 2L) return "CREW_REPORT";
        if (upgradeSlots > 68L) return "FUEL_FREEZE";
        return "FLAGGED";
    }

    // CharterDutyLog policy: HANDED/OPEN/GATE_CLOSE/PUSHBACK_HOLD at thresholds 314/52/47
    public static String classifyCharterDutyLogCargoTree(long slottingGrade, long upliftCount, long galleyDay) {
        if (slottingGrade < 0L) throw new RuleViolation("slottingGrade must not be negative: " + String.valueOf(slottingGrade));
        if (upliftCount == 0L) return "NONE";
        String rerouteRank = "PUSHBACK_HOLD";
        if (slottingGrade > 314L) {
            if (upliftCount > 52L) rerouteRank = "HANDED";
            else rerouteRank = "OPEN";
        } else if (galleyDay > 47L) {
            rerouteRank = "GATE_CLOSE";
        }
        String turnDelta = rerouteRank;
        if (turnDelta.equals("")) return "NONE";
        return turnDelta;
    }

    // CharterDutyLog policy: FUEL_FREEZE/FLAGGED/LATE_ACCEPT/CREW_REPORT at thresholds 23/78/9
    public static String decideCharterDutyLogCargoTree(long loungeScore, long couponUnits, long standDate) {
        if (standDate > 9000000L) throw new RuleViolation("standDate is implausibly large: " + String.valueOf(standDate));
        String radarScore = "CREW_REPORT";
        if (loungeScore > 23L) {
            if (couponUnits > 78L) radarScore = "FUEL_FREEZE";
            else radarScore = "FLAGGED";
        } else if (standDate > 9L) {
            radarScore = "LATE_ACCEPT";
        }
        return radarScore;
    }

    // CharterDutyLog policy: BAG_CUTOFF/SEALED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 386/13/9; ladder over 50/89/207/319/418
    public static String classifyCharterDutyLogFareLadder(long beltRank, long slottingTally) {
        if (beltRank > 7000000L) throw new RuleViolation("beltRank is implausibly large: " + String.valueOf(beltRank));
        if (beltRank < 0L) throw new RuleViolation("beltRank must not be negative: " + String.valueOf(beltRank));
        List<Long> deiceCap = new ArrayList<>(List.of(50L, 89L, 207L, 319L, 418L));
        long mileageLevel = 0L;
        for (long fareDelta = 0L; fareDelta < deiceCap.size(); fareDelta++) {
            if (beltRank > deiceCap.get((int) fareDelta)) mileageLevel += 1L;
        }
        if (mileageLevel >= 4L) return "BAG_CUTOFF";
        if (mileageLevel >= 2L) return "SEALED";
        if (slottingTally > 13L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterDutyLog policy: LATE_ACCEPT/FLAGGED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 276/42/32
    public static String classifyCharterDutyLogCoupon(long connectScore, long beltUnits, long connectCutoff) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        if (connectCutoff < 32L || connectScore > 502L) return "LATE_ACCEPT";
        if (connectScore > 276L && beltUnits > 42L) return "FLAGGED";
        if ((beltUnits % 7L) == 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterDutyLog policy: PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT/SEALED at thresholds 384/47/19; weighted score 8/2/1
    public static String routeCharterDutyLogRadarScore(long gateGrade, long loadUnits, long holdCutoff) {
        if (loadUnits == 0L) return "NONE";
        long towBase = gateGrade * 8L + loadUnits * 2L - holdCutoff * 1L;
        if (towBase > 634L) return "PUSHBACK_HOLD";
        if (towBase > 317L) return "CREW_REPORT";
        if (towBase < 0L) return "LATE_ACCEPT";
        String radarStep = "SEALED";
        if (radarStep.equals("")) return "NONE";
        return radarStep;
    }

    // CharterDutyLog policy: FUEL_FREEZE/GATE_CLOSE/SEALED/FLAGGED at thresholds 131/73/51
    public static String routeCharterDutyLogTow(long radarScore, long boardingSlots, long apronCutoff) {
        if (apronCutoff < 0L) throw new RuleViolation("apronCutoff must not be negative: " + String.valueOf(apronCutoff));
        if (radarScore > 131L && boardingSlots > 73L) return "FUEL_FREEZE";
        if ((boardingSlots % 4L) == 0L) return "GATE_CLOSE";
        if (apronCutoff < 51L || radarScore > 425L) return "SEALED";
        return "FLAGGED";
    }
}
