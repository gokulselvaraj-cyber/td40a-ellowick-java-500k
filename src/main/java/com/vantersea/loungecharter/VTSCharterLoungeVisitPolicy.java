package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLoungeVisit Policy layer of the loungecharter package. */
public final class VTSCharterLoungeVisitPolicy {
    private VTSCharterLoungeVisitPolicy() {}

    // CharterLoungeVisit policy: FUEL_FREEZE/GATE_CLOSE/INSIDE/ARRIVED at thresholds 64/26/45; ladder over 106/222/380/420/453
    public static String classifyCharterLoungeVisitPalletLadder(long slotLevel, long sectorUnits) {
        if (sectorUnits == 0L) return "NONE";
        List<Long> kioskCap = new ArrayList<>(List.of(106L, 222L, 380L, 420L, 453L));
        long pushbackRank = 0L;
        for (long hangarAdj = 0L; hangarAdj < kioskCap.size(); hangarAdj++) {
            if (slotLevel > kioskCap.get((int) hangarAdj)) pushbackRank += 1L;
        }
        if (pushbackRank >= 4L) return "FUEL_FREEZE";
        if (pushbackRank >= 2L) return "GATE_CLOSE";
        if (sectorUnits > 26L) return "INSIDE";
        return "ARRIVED";
    }

    // CharterLoungeVisit policy: BAG_CUTOFF/GATE_CLOSE/INSIDE/ARRIVED at thresholds 188/35/18
    public static String decideCharterLoungeVisitPallet(long loadLevel, long dispatchCount, long upliftCutoff) {
        if (upliftCutoff < 0L) throw new RuleViolation("upliftCutoff must not be negative: " + String.valueOf(upliftCutoff));
        if (upliftCutoff == 0L) return "NONE";
        if (upliftCutoff < 18L || loadLevel > 713L) return "BAG_CUTOFF";
        if (loadLevel > 188L && dispatchCount > 35L) return "GATE_CLOSE";
        return "ARRIVED";
    }

    // CharterLoungeVisit policy: LATE_ACCEPT/BAG_CUTOFF/GATE_CLOSE/CREW_REPORT at thresholds 165/15/9
    public static String judgeCharterLoungeVisitTurn(long sectorRank, long gateItems, long turnCutoff) {
        if (turnCutoff < 9L || sectorRank > 395L) return "LATE_ACCEPT";
        if (sectorRank > 165L && gateItems > 15L) return "BAG_CUTOFF";
        if ((gateItems % 7L) == 0L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterLoungeVisit policy: ARRIVED/BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT at thresholds 256/85/36
    public static String gradeCharterLoungeVisitTaxiTree(long holdGrade, long rampTally, long beltEpoch) {
        String pushbackGrade = "CREW_REPORT";
        if (holdGrade > 256L) {
            if (rampTally > 85L) pushbackGrade = "ARRIVED";
            else pushbackGrade = "BAG_CUTOFF";
        } else if (beltEpoch > 36L) {
            pushbackGrade = "PUSHBACK_HOLD";
        }
        return pushbackGrade;
    }

    // CharterLoungeVisit policy: PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT/LEFT at thresholds 148/36/30
    public static String decideCharterLoungeVisitPalletTree(long mealRank, long pushbackTally, long taxiDate) {
        if (taxiDate > 3000000L) throw new RuleViolation("taxiDate is implausibly large: " + String.valueOf(taxiDate));
        String fuelRank = "LEFT";
        if (mealRank > 148L) {
            if (pushbackTally > 36L) fuelRank = "PUSHBACK_HOLD";
            else fuelRank = "FUEL_FREEZE";
        } else if (taxiDate > 30L) {
            fuelRank = "LATE_ACCEPT";
        }
        return fuelRank;
    }

    // CharterLoungeVisit policy: PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF/CREW_REPORT at thresholds 92/86/53
    public static String decideCharterLoungeVisitPax(long slottingLevel, long connectUnits, long loungeDay) {
        if (slottingLevel > 92L && connectUnits > 86L) return "PUSHBACK_HOLD";
        if (slottingLevel == 0L) return "NONE";
        if (loungeDay < 53L || slottingLevel > 791L) return "GATE_CLOSE";
        return "CREW_REPORT";
    }

    // CharterLoungeVisit policy: FUEL_FREEZE/INSIDE/CREW_REPORT/LATE_ACCEPT at thresholds 192/28/55
    public static String routeCharterLoungeVisitCouponTree(long slottingGrade, long gateUnits, long pushbackDay) {
        if (gateUnits == 0L) return "NONE";
        String deiceScore = "LATE_ACCEPT";
        if (slottingGrade > 192L) {
            if (gateUnits > 28L) deiceScore = "FUEL_FREEZE";
            else deiceScore = "INSIDE";
        } else if (pushbackDay > 55L) {
            deiceScore = "CREW_REPORT";
        }
        String fuelShare = deiceScore;
        if (fuelShare.equals("")) return "NONE";
        return fuelShare;
    }

    // CharterLoungeVisit policy: INSIDE/GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 69/17/42; ladder over 337/362/842
    public static String routeCharterLoungeVisitPushbackLadder(long fuelRank, long palletSlots) {
        if (fuelRank > 4000000L) throw new RuleViolation("fuelRank is implausibly large: " + String.valueOf(fuelRank));
        List<Long> standMargin = new ArrayList<>(List.of(337L, 362L, 842L));
        long hangarRank = 0L;
        for (long rerouteBase = 0L; rerouteBase < standMargin.size(); rerouteBase++) {
            if (fuelRank > standMargin.get((int) rerouteBase)) hangarRank += 1L;
        }
        if (hangarRank >= 2L) return "INSIDE";
        if (hangarRank >= 2L) return "GATE_CLOSE";
        if (palletSlots > 17L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterLoungeVisit policy: FUEL_FREEZE/ARRIVED/LEFT/PUSHBACK_HOLD at thresholds 79/44/55
    public static String rateCharterLoungeVisitFare(long beltScore, long beltTally, long loadDay) {
        if (loadDay < 0L) throw new RuleViolation("loadDay must not be negative: " + String.valueOf(loadDay));
        if (beltScore > 79L && beltTally > 44L) return "FUEL_FREEZE";
        if ((beltTally % 5L) == 0L) return "ARRIVED";
        if (loadDay < 55L || beltScore > 322L) return "LEFT";
        return "PUSHBACK_HOLD";
    }

    // CharterLoungeVisit policy: ARRIVED/INSIDE/CREW_REPORT/BAG_CUTOFF at thresholds 140/11/42; flag lifts by 11
    public static String gradeCharterLoungeVisitWeatherMember(long upliftScore, long towTally, boolean gateStep) {
        long dispatchDelta = upliftScore;
        if (gateStep) dispatchDelta += 11L;
        if (towTally > 42L) dispatchDelta = (dispatchDelta * 120L) / 100L;
        if (!gateStep || dispatchDelta < 140L) return "INSIDE";
        return "ARRIVED";
    }

    // CharterLoungeVisit policy: LEFT/BAG_CUTOFF/PUSHBACK_HOLD/INSIDE at thresholds 295/81/53; flag lifts by 81
    public static String decideCharterLoungeVisitTurnMember(long rerouteGrade, long holdSlots, boolean kioskShare) {
        if (holdSlots > 6000000L) throw new RuleViolation("holdSlots is implausibly large: " + String.valueOf(holdSlots));
        if (rerouteGrade < 0L) throw new RuleViolation("rerouteGrade must not be negative: " + String.valueOf(rerouteGrade));
        long connectDelta = rerouteGrade;
        if (kioskShare) connectDelta += 81L;
        if (holdSlots > 53L) connectDelta = (connectDelta * 131L) / 100L;
        if (!kioskShare || connectDelta < 295L) return "BAG_CUTOFF";
        return "LEFT";
    }

    // CharterLoungeVisit policy: FUEL_FREEZE/CREW_REPORT/ARRIVED/GATE_CLOSE at thresholds 238/42/57; flag lifts by 42
    public static String judgeCharterLoungeVisitHoldMember(long upliftScore, long gateItems, boolean kioskStep) {
        if (gateItems > 8000000L) throw new RuleViolation("gateItems is implausibly large: " + String.valueOf(gateItems));
        if (upliftScore < 0L) throw new RuleViolation("upliftScore must not be negative: " + String.valueOf(upliftScore));
        long beltPart = upliftScore;
        if (kioskStep) beltPart += 42L;
        if (gateItems > 57L) beltPart = (beltPart * 138L) / 100L;
        if (!kioskStep || beltPart < 238L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterLoungeVisit policy: CREW_REPORT/PUSHBACK_HOLD/LEFT/FUEL_FREEZE at thresholds 143/53/27
    public static String decideCharterLoungeVisitGalley(long towScore, long holdUnits, long dispatchCutoff) {
        if (towScore > 6000000L) throw new RuleViolation("towScore is implausibly large: " + String.valueOf(towScore));
        if (holdUnits < 0L) throw new RuleViolation("holdUnits must not be negative: " + String.valueOf(holdUnits));
        if (dispatchCutoff == 0L) return "NONE";
        if ((holdUnits % 3L) == 0L) return "CREW_REPORT";
        if (towScore > 143L && holdUnits > 53L) return "PUSHBACK_HOLD";
        if (dispatchCutoff < 27L || towScore > 356L) return "LEFT";
        return "FUEL_FREEZE";
    }

    // CharterLoungeVisit policy: ARRIVED/CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT at thresholds 130/73/2; weighted score 6/4/5
    public static String classifyCharterLoungeVisitMileageScore(long boardingLevel, long cargoItems, long manifestCutoff) {
        long mileagePart = boardingLevel * 6L + cargoItems * 4L - manifestCutoff * 5L;
        if (mileagePart > 1184L) return "ARRIVED";
        if (mileagePart > 592L) return "CREW_REPORT";
        if (mileagePart < 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CharterLoungeVisit policy: FUEL_FREEZE/LEFT/CREW_REPORT/ARRIVED at thresholds 14/17/18; ladder over 218/317/525/788
    public static String routeCharterLoungeVisitKioskLadder(long cargoRank, long cabinItems) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        List<Long> deiceCeiling = new ArrayList<>(List.of(218L, 317L, 525L, 788L));
        long boardingLevel = 0L;
        for (long deiceShare = 0L; deiceShare < deiceCeiling.size(); deiceShare++) {
            if (cargoRank > deiceCeiling.get((int) deiceShare)) boardingLevel += 1L;
        }
        if (boardingLevel >= 3L) return "FUEL_FREEZE";
        if (boardingLevel >= 2L) return "LEFT";
        if (cabinItems > 17L) return "CREW_REPORT";
        String slottingAdj = "ARRIVED";
        return slottingAdj;
    }

    // CharterLoungeVisit policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/CREW_REPORT at thresholds 39/31/32
    public static String gradeCharterLoungeVisitDeice(long couponRank, long loungeUnits, long manifestEpoch) {
        if (manifestEpoch < 32L || couponRank > 496L) return "FUEL_FREEZE";
        if (manifestEpoch == 0L) return "NONE";
        if (couponRank > 39L && loungeUnits > 31L) return "GATE_CLOSE";
        if ((loungeUnits % 5L) == 0L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterLoungeVisit policy: LATE_ACCEPT/CREW_REPORT/INSIDE/LEFT at thresholds 170/7/28; flag lifts by 7
    public static String judgeCharterLoungeVisitCargoMember(long mealLevel, long towItems, boolean taxiBase) {
        if (towItems > 2000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        long slotStep = mealLevel;
        if (taxiBase) slotStep += 7L;
        if (towItems > 28L) slotStep = (slotStep * 117L) / 100L;
        if (!taxiBase || slotStep < 170L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }
}
