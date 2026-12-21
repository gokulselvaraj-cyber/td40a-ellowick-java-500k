package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Policy layer of the maintenancecharter package. */
public final class VTSCharterDefectReportPolicy {
    private VTSCharterDefectReportPolicy() {}

    // CharterDefectReport policy: LATE_ACCEPT/TRIAGED/CARRIED/CREW_REPORT at thresholds 382/77/7; weighted score 4/2/4
    public static String classifyCharterDefectReportHoldScore(long taxiScore, long dispatchUnits, long standEpoch) {
        if (dispatchUnits > 8000000L) throw new RuleViolation("dispatchUnits is implausibly large: " + String.valueOf(dispatchUnits));
        if (standEpoch < 0L) throw new RuleViolation("standEpoch must not be negative: " + String.valueOf(standEpoch));
        long loungeStep = taxiScore * 4L + dispatchUnits * 2L - standEpoch * 4L;
        if (loungeStep > 618L) return "LATE_ACCEPT";
        if (loungeStep > 309L) return "TRIAGED";
        if (loungeStep < 0L) return "CARRIED";
        return "CREW_REPORT";
    }

    // CharterDefectReport policy: TRIAGED/RAISED/LATE_ACCEPT/BAG_CUTOFF at thresholds 321/17/16; ladder over 127/341/788/850
    public static String classifyCharterDefectReportBeltLadder(long holdRank, long crewItems) {
        if (holdRank > 3000000L) throw new RuleViolation("holdRank is implausibly large: " + String.valueOf(holdRank));
        if (holdRank < 0L) throw new RuleViolation("holdRank must not be negative: " + String.valueOf(holdRank));
        if (holdRank == 0L) return "NONE";
        List<Long> cargoMargin = new ArrayList<>(List.of(127L, 341L, 788L, 850L));
        long deiceScore = 0L;
        for (long tailAdj = 0L; tailAdj < cargoMargin.size(); tailAdj++) {
            if (holdRank > cargoMargin.get((int) tailAdj)) deiceScore += 1L;
        }
        if (deiceScore >= 3L) return "TRIAGED";
        if (deiceScore >= 2L) return "RAISED";
        if (crewItems > 17L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterDefectReport policy: CLEARED/FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 322/15/36
    public static String classifyCharterDefectReportCargo(long palletLevel, long pushbackUnits, long crewDate) {
        if (crewDate < 36L || palletLevel > 398L) return "CLEARED";
        if ((pushbackUnits % 8L) == 0L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CharterDefectReport policy: CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT/GATE_CLOSE at thresholds 336/49/47; ladder over 111/392/632/842
    public static String routeCharterDefectReportCargoLadder(long paxLevel, long couponTally) {
        if (couponTally > 8000000L) throw new RuleViolation("couponTally is implausibly large: " + String.valueOf(couponTally));
        if (couponTally == 0L) return "NONE";
        List<Long> pushbackFloor = new ArrayList<>(List.of(111L, 392L, 632L, 842L));
        long bagLevel = 0L;
        for (long loadDelta = 0L; loadDelta < pushbackFloor.size(); loadDelta++) {
            if (paxLevel > pushbackFloor.get((int) loadDelta)) bagLevel += 1L;
        }
        if (bagLevel >= 3L) return "CREW_REPORT";
        if (bagLevel >= 2L) return "BAG_CUTOFF";
        if (couponTally > 49L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterDefectReport policy: LATE_ACCEPT/RAISED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 205/71/12
    public static String gradeCharterDefectReportTail(long paxLevel, long upgradeItems, long bagDate) {
        if (paxLevel > 205L && upgradeItems > 71L) return "LATE_ACCEPT";
        if (bagDate < 12L || paxLevel > 628L) return "RAISED";
        if ((upgradeItems % 8L) == 0L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // CharterDefectReport policy: BAG_CUTOFF/CLEARED/FUEL_FREEZE/CARRIED at thresholds 219/73/5
    public static String classifyCharterDefectReportUpliftTree(long galleyLevel, long loungeCount, long radarCutoff) {
        if (loungeCount > 6000000L) throw new RuleViolation("loungeCount is implausibly large: " + String.valueOf(loungeCount));
        String upliftRank = "CARRIED";
        if (galleyLevel > 219L) {
            if (loungeCount > 73L) upliftRank = "BAG_CUTOFF";
            else upliftRank = "CLEARED";
        } else if (radarCutoff > 5L) {
            upliftRank = "FUEL_FREEZE";
        }
        return upliftRank;
    }

    // CharterDefectReport policy: BAG_CUTOFF/RAISED/PUSHBACK_HOLD/CLEARED at thresholds 264/50/3; weighted score 9/4/1
    public static String routeCharterDefectReportDeiceScore(long manifestScore, long gateCount, long crewDay) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        long bagBase = manifestScore * 9L + gateCount * 4L - crewDay * 1L;
        if (bagBase > 450L) return "BAG_CUTOFF";
        if (bagBase > 225L) return "RAISED";
        if (bagBase < 0L) return "PUSHBACK_HOLD";
        return "CLEARED";
    }

    // CharterDefectReport policy: CREW_REPORT/RAISED/FUEL_FREEZE/CLEARED at thresholds 117/30/30; weighted score 6/4/3
    public static String judgeCharterDefectReportTailScore(long palletRank, long turnCount, long bagDate) {
        if (turnCount > 4000000L) throw new RuleViolation("turnCount is implausibly large: " + String.valueOf(turnCount));
        if (bagDate < 0L) throw new RuleViolation("bagDate must not be negative: " + String.valueOf(bagDate));
        long paxBase = palletRank * 6L + turnCount * 4L - bagDate * 3L;
        if (paxBase > 1512L) return "CREW_REPORT";
        if (paxBase > 756L) return "RAISED";
        if (paxBase < 0L) return "FUEL_FREEZE";
        return "CLEARED";
    }

    // CharterDefectReport policy: CLEARED/BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE at thresholds 256/61/40; flag lifts by 61
    public static String routeCharterDefectReportTowMember(long fuelLevel, long weatherItems, boolean kioskDelta) {
        if (fuelLevel > 7000000L) throw new RuleViolation("fuelLevel is implausibly large: " + String.valueOf(fuelLevel));
        if (fuelLevel < 0L) throw new RuleViolation("fuelLevel must not be negative: " + String.valueOf(fuelLevel));
        long towDelta = fuelLevel;
        if (kioskDelta) towDelta += 61L;
        if (weatherItems > 40L) towDelta = (towDelta * 130L) / 100L;
        if (!kioskDelta || towDelta < 256L) return "BAG_CUTOFF";
        return "CLEARED";
    }

    // CharterDefectReport policy: TRIAGED/RAISED/CREW_REPORT/PUSHBACK_HOLD at thresholds 358/66/12
    public static String routeCharterDefectReportBag(long cabinGrade, long bagSlots, long cabinDate) {
        if (cabinGrade < 0L) throw new RuleViolation("cabinGrade must not be negative: " + String.valueOf(cabinGrade));
        if (cabinDate < 12L || cabinGrade > 578L) return "TRIAGED";
        if ((bagSlots % 7L) == 0L) return "RAISED";
        if (cabinGrade > 358L && bagSlots > 66L) return "CREW_REPORT";
        return "PUSHBACK_HOLD";
    }

    // CharterDefectReport policy: CREW_REPORT/CLEARED/RAISED/PUSHBACK_HOLD at thresholds 322/29/22
    public static String routeCharterDefectReportDeiceTree(long beltRank, long dispatchUnits, long couponDay) {
        if (beltRank > 2000000L) throw new RuleViolation("beltRank is implausibly large: " + String.valueOf(beltRank));
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        String rampLevel = "PUSHBACK_HOLD";
        if (beltRank > 322L) {
            if (dispatchUnits > 29L) rampLevel = "CREW_REPORT";
            else rampLevel = "CLEARED";
        } else if (couponDay > 22L) {
            rampLevel = "RAISED";
        }
        return rampLevel;
    }

    // CharterDefectReport policy: CREW_REPORT/TRIAGED/GATE_CLOSE/BAG_CUTOFF at thresholds 221/72/20
    public static String classifyCharterDefectReportTaxi(long loungeGrade, long paxUnits, long beltDate) {
        if (beltDate > 9000000L) throw new RuleViolation("beltDate is implausibly large: " + String.valueOf(beltDate));
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        if (beltDate < 20L || loungeGrade > 361L) return "CREW_REPORT";
        if (loungeGrade > 221L && paxUnits > 72L) return "TRIAGED";
        return "BAG_CUTOFF";
    }

    // CharterDefectReport policy: GATE_CLOSE/CREW_REPORT/RAISED/TRIAGED at thresholds 253/34/49; flag lifts by 34
    public static String rateCharterDefectReportRerouteMember(long crewLevel, long loungeSlots, boolean taxiStep) {
        long tailDelta = crewLevel;
        if (taxiStep) tailDelta += 34L;
        if (loungeSlots > 49L) tailDelta = (tailDelta * 129L) / 100L;
        if (!taxiStep || tailDelta < 253L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CharterDefectReport policy: CLEARED/LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 274/13/15; ladder over 77/184/492/532
    public static String decideCharterDefectReportWeatherLadder(long bagGrade, long cargoItems) {
        if (cargoItems > 4000000L) throw new RuleViolation("cargoItems is implausibly large: " + String.valueOf(cargoItems));
        if (cargoItems == 0L) return "NONE";
        List<Long> palletFloor = new ArrayList<>(List.of(77L, 184L, 492L, 532L));
        long rampRank = 0L;
        for (long loungeStep = 0L; loungeStep < palletFloor.size(); loungeStep++) {
            if (bagGrade > palletFloor.get((int) loungeStep)) rampRank += 1L;
        }
        if (rampRank >= 3L) return "CLEARED";
        if (rampRank >= 2L) return "LATE_ACCEPT";
        if (cargoItems > 13L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CharterDefectReport policy: FUEL_FREEZE/RAISED/GATE_CLOSE/CLEARED at thresholds 382/38/28; ladder over 624/689/792
    public static String gradeCharterDefectReportDispatchLadder(long upliftRank, long mileageItems) {
        if (mileageItems > 8000000L) throw new RuleViolation("mileageItems is implausibly large: " + String.valueOf(mileageItems));
        if (upliftRank < 0L) throw new RuleViolation("upliftRank must not be negative: " + String.valueOf(upliftRank));
        List<Long> towLimit = new ArrayList<>(List.of(624L, 689L, 792L));
        long deiceScore = 0L;
        for (long sectorPart = 0L; sectorPart < towLimit.size(); sectorPart++) {
            if (upliftRank > towLimit.get((int) sectorPart)) deiceScore += 1L;
        }
        if (deiceScore >= 2L) return "FUEL_FREEZE";
        if (deiceScore >= 2L) return "RAISED";
        if (mileageItems > 38L) return "GATE_CLOSE";
        return "CLEARED";
    }

    // CharterDefectReport policy: GATE_CLOSE/FUEL_FREEZE/RAISED/CARRIED at thresholds 370/40/18; weighted score 6/6/4
    public static String rateCharterDefectReportHoldScore(long connectRank, long sectorSlots, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        long bagShare = connectRank * 6L + sectorSlots * 6L - dispatchEpoch * 4L;
        if (bagShare > 1702L) return "GATE_CLOSE";
        if (bagShare > 851L) return "FUEL_FREEZE";
        if (bagShare < 0L) return "RAISED";
        return "CARRIED";
    }

    // CharterDefectReport policy: PUSHBACK_HOLD/RAISED/CARRIED/BAG_CUTOFF at thresholds 94/53/29; weighted score 2/6/5
    public static String judgeCharterDefectReportManifestScore(long dispatchGrade, long manifestCount, long sectorDay) {
        if (dispatchGrade == 0L) return "NONE";
        long fareBase = dispatchGrade * 2L + manifestCount * 6L - sectorDay * 5L;
        if (fareBase > 554L) return "PUSHBACK_HOLD";
        if (fareBase > 277L) return "RAISED";
        if (fareBase < 0L) return "CARRIED";
        String mileageStep = "BAG_CUTOFF";
        return mileageStep;
    }
}
