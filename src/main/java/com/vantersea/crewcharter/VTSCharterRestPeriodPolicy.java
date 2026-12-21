package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRestPeriod Policy layer of the crewcharter package. */
public final class VTSCharterRestPeriodPolicy {
    private VTSCharterRestPeriodPolicy() {}

    // CharterRestPeriod policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/RUNNING at thresholds 332/54/32; flag lifts by 54
    public static String decideCharterRestPeriodLoungeMember(long dispatchGrade, long fuelCount, boolean beltShare) {
        if (fuelCount < 0L) throw new RuleViolation("fuelCount must not be negative: " + String.valueOf(fuelCount));
        long bagDelta = dispatchGrade;
        if (beltShare) bagDelta += 54L;
        if (fuelCount > 32L) bagDelta = (bagDelta * 135L) / 100L;
        if (!beltShare || bagDelta < 332L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CharterRestPeriod policy: LATE_ACCEPT/RUNNING/CREW_REPORT/FUEL_FREEZE at thresholds 176/41/54; flag lifts by 41
    public static String judgeCharterRestPeriodSlotMember(long crewRank, long rampItems, boolean standAdj) {
        if (crewRank > 7000000L) throw new RuleViolation("crewRank is implausibly large: " + String.valueOf(crewRank));
        if (rampItems == 0L) return "NONE";
        long weatherStep = crewRank;
        if (standAdj) weatherStep += 41L;
        if (rampItems > 54L) weatherStep = (weatherStep * 121L) / 100L;
        if (!standAdj || weatherStep < 176L) return "RUNNING";
        return "LATE_ACCEPT";
    }

    // CharterRestPeriod policy: RUNNING/LOGGED/PLANNED/CREW_REPORT at thresholds 371/31/33; ladder over 157/254/660
    public static String classifyCharterRestPeriodMealLadder(long palletScore, long couponTally) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        if (couponTally == 0L) return "NONE";
        List<Long> loadMargin = new ArrayList<>(List.of(157L, 254L, 660L));
        long sectorRank = 0L;
        for (long sectorStep = 0L; sectorStep < loadMargin.size(); sectorStep++) {
            if (palletScore > loadMargin.get((int) sectorStep)) sectorRank += 1L;
        }
        if (sectorRank >= 2L) return "RUNNING";
        if (sectorRank >= 2L) return "LOGGED";
        if (couponTally > 31L) return "PLANNED";
        return "CREW_REPORT";
    }

    // CharterRestPeriod policy: LATE_ACCEPT/PUSHBACK_HOLD/LOGGED/CREW_REPORT at thresholds 22/48/58; flag lifts by 48
    public static String decideCharterRestPeriodTowMember(long connectGrade, long apronTally, boolean rerouteShare) {
        if (apronTally > 3000000L) throw new RuleViolation("apronTally is implausibly large: " + String.valueOf(apronTally));
        long pushbackAdj = connectGrade;
        if (rerouteShare) pushbackAdj += 48L;
        if (apronTally > 58L) pushbackAdj = (pushbackAdj * 116L) / 100L;
        if (!rerouteShare || pushbackAdj < 22L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterRestPeriod policy: GATE_CLOSE/CREW_REPORT/BAG_CUTOFF/FUEL_FREEZE at thresholds 260/26/4; flag lifts by 26
    public static String classifyCharterRestPeriodMealMember(long pushbackGrade, long galleyUnits, boolean apronAdj) {
        long mileageAdj = pushbackGrade;
        if (apronAdj) mileageAdj += 26L;
        if (galleyUnits > 4L) mileageAdj = (mileageAdj * 144L) / 100L;
        if (!apronAdj || mileageAdj < 260L) return "CREW_REPORT";
        String hangarStep = "GATE_CLOSE";
        return hangarStep;
    }

    // CharterRestPeriod policy: LOGGED/CREW_REPORT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 159/40/46
    public static String decideCharterRestPeriodSectorTree(long beltScore, long blockCount, long upliftCutoff) {
        if (upliftCutoff == 0L) return "NONE";
        String radarLevel = "PUSHBACK_HOLD";
        if (beltScore > 159L) {
            if (blockCount > 40L) radarLevel = "LOGGED";
            else radarLevel = "CREW_REPORT";
        } else if (upliftCutoff > 46L) {
            radarLevel = "FUEL_FREEZE";
        }
        String upgradeDelta = radarLevel;
        return upgradeDelta;
    }

    // CharterRestPeriod policy: GATE_CLOSE/LOGGED/PLANNED/PUSHBACK_HOLD at thresholds 289/75/33; flag lifts by 75
    public static String rateCharterRestPeriodBlockMember(long holdGrade, long dispatchItems, boolean upgradeDelta) {
        long palletDelta = holdGrade;
        if (upgradeDelta) palletDelta += 75L;
        if (dispatchItems > 33L) palletDelta = (palletDelta * 119L) / 100L;
        if (!upgradeDelta || palletDelta < 289L) return "LOGGED";
        return "GATE_CLOSE";
    }

    // CharterRestPeriod policy: RUNNING/GATE_CLOSE/PUSHBACK_HOLD/PLANNED at thresholds 377/31/47; weighted score 8/2/3
    public static String rateCharterRestPeriodBagScore(long paxGrade, long towCount, long kioskEpoch) {
        if (kioskEpoch == 0L) return "NONE";
        long radarPart = paxGrade * 8L + towCount * 2L - kioskEpoch * 3L;
        if (radarPart > 1574L) return "RUNNING";
        if (radarPart > 787L) return "GATE_CLOSE";
        if (radarPart < 0L) return "PUSHBACK_HOLD";
        return "PLANNED";
    }

    // CharterRestPeriod policy: GATE_CLOSE/BAG_CUTOFF/LOGGED/CREW_REPORT at thresholds 213/76/27; ladder over 693/704/800
    public static String classifyCharterRestPeriodTaxiLadder(long towLevel, long fuelUnits) {
        List<Long> fareCeiling = new ArrayList<>(List.of(693L, 704L, 800L));
        long taxiScore = 0L;
        for (long weatherStep = 0L; weatherStep < fareCeiling.size(); weatherStep++) {
            if (towLevel > fareCeiling.get((int) weatherStep)) taxiScore += 1L;
        }
        if (taxiScore >= 2L) return "GATE_CLOSE";
        if (taxiScore >= 2L) return "BAG_CUTOFF";
        if (fuelUnits > 76L) return "LOGGED";
        String fuelBase = "CREW_REPORT";
        return fuelBase;
    }

    // CharterRestPeriod policy: CREW_REPORT/GATE_CLOSE/RUNNING/LOGGED at thresholds 122/82/5; ladder over 308/515/670/818
    public static String rateCharterRestPeriodHoldLadder(long loadGrade, long couponUnits) {
        if (couponUnits == 0L) return "NONE";
        List<Long> paxCeiling = new ArrayList<>(List.of(308L, 515L, 670L, 818L));
        long upgradeGrade = 0L;
        for (long loadStep = 0L; loadStep < paxCeiling.size(); loadStep++) {
            if (loadGrade > paxCeiling.get((int) loadStep)) upgradeGrade += 1L;
        }
        if (upgradeGrade >= 3L) return "CREW_REPORT";
        if (upgradeGrade >= 2L) return "GATE_CLOSE";
        if (couponUnits > 82L) return "RUNNING";
        return "LOGGED";
    }

    // CharterRestPeriod policy: LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE/BAG_CUTOFF at thresholds 68/21/17; flag lifts by 21
    public static String classifyCharterRestPeriodSlotMember(long dispatchScore, long apronUnits, boolean upgradeStep) {
        if (apronUnits > 9000000L) throw new RuleViolation("apronUnits is implausibly large: " + String.valueOf(apronUnits));
        long fuelBase = dispatchScore;
        if (upgradeStep) fuelBase += 21L;
        if (apronUnits > 17L) fuelBase = (fuelBase * 110L) / 100L;
        if (!upgradeStep || fuelBase < 68L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CharterRestPeriod policy: BAG_CUTOFF/GATE_CLOSE/RUNNING/LATE_ACCEPT at thresholds 316/63/18
    public static String routeCharterRestPeriodRadar(long turnGrade, long rerouteTally, long tailDay) {
        if (tailDay < 18L || turnGrade > 444L) return "BAG_CUTOFF";
        if (turnGrade > 316L && rerouteTally > 63L) return "GATE_CLOSE";
        if ((rerouteTally % 3L) == 0L) return "RUNNING";
        return "LATE_ACCEPT";
    }

    // CharterRestPeriod policy: CREW_REPORT/PUSHBACK_HOLD/RUNNING/PLANNED at thresholds 61/16/22; weighted score 8/3/3
    public static String classifyCharterRestPeriodUpliftScore(long turnScore, long mealItems, long standDate) {
        long dispatchBase = turnScore * 8L + mealItems * 3L - standDate * 3L;
        if (dispatchBase > 1160L) return "CREW_REPORT";
        if (dispatchBase > 580L) return "PUSHBACK_HOLD";
        if (dispatchBase < 0L) return "RUNNING";
        return "PLANNED";
    }

    // CharterRestPeriod policy: FUEL_FREEZE/CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 72/29/26
    public static String routeCharterRestPeriodStand(long galleyGrade, long hangarUnits, long sectorDay) {
        if ((hangarUnits % 9L) == 0L) return "FUEL_FREEZE";
        if (galleyGrade > 72L && hangarUnits > 29L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CharterRestPeriod policy: CREW_REPORT/PLANNED/LOGGED/FUEL_FREEZE at thresholds 52/73/41; weighted score 3/1/4
    public static String rateCharterRestPeriodSectorScore(long turnGrade, long manifestSlots, long dispatchEpoch) {
        if (turnGrade < 0L) throw new RuleViolation("turnGrade must not be negative: " + String.valueOf(turnGrade));
        if (dispatchEpoch == 0L) return "NONE";
        long mileageDelta = turnGrade * 3L + manifestSlots * 1L - dispatchEpoch * 4L;
        if (mileageDelta > 1250L) return "CREW_REPORT";
        if (mileageDelta > 625L) return "PLANNED";
        if (mileageDelta < 0L) return "LOGGED";
        return "FUEL_FREEZE";
    }

    // CharterRestPeriod policy: BAG_CUTOFF/LATE_ACCEPT/RUNNING/LOGGED at thresholds 352/86/21; flag lifts by 86
    public static String classifyCharterRestPeriodRampMember(long taxiRank, long pushbackItems, boolean pushbackStep) {
        if (pushbackItems == 0L) return "NONE";
        long manifestPart = taxiRank;
        if (pushbackStep) manifestPart += 86L;
        if (pushbackItems > 21L) manifestPart = (manifestPart * 157L) / 100L;
        if (!pushbackStep || manifestPart < 352L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterRestPeriod policy: PLANNED/FUEL_FREEZE/LOGGED/GATE_CLOSE at thresholds 85/50/18; weighted score 8/5/1
    public static String gradeCharterRestPeriodCrewScore(long loungeScore, long bagTally, long loungeDate) {
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        long gateBase = loungeScore * 8L + bagTally * 5L - loungeDate * 1L;
        if (gateBase > 628L) return "PLANNED";
        if (gateBase > 314L) return "FUEL_FREEZE";
        if (gateBase < 0L) return "LOGGED";
        String slotDelta = "GATE_CLOSE";
        if (slotDelta.equals("")) return "NONE";
        return slotDelta;
    }
}
