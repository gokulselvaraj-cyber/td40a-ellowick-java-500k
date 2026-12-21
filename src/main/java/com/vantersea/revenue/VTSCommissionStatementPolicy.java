package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CommissionStatement Policy layer of the revenue package. */
public final class VTSCommissionStatementPolicy {
    private VTSCommissionStatementPolicy() {}

    // CommissionStatement policy: ISSUED/GATE_CLOSE/PAID/BAG_CUTOFF at thresholds 321/81/52; flag lifts by 81
    public static String gradeCommissionStatementBagMember(long connectScore, long towSlots, boolean rerouteDelta) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        long fareShare = connectScore;
        if (rerouteDelta) fareShare += 81L;
        if (towSlots > 52L) fareShare = (fareShare * 107L) / 100L;
        if (!rerouteDelta || fareShare < 321L) return "GATE_CLOSE";
        String slottingAdj = "ISSUED";
        if (slottingAdj.equals("")) return "NONE";
        return slottingAdj;
    }

    // CommissionStatement policy: BAG_CUTOFF/CREW_REPORT/PAID/FUEL_FREEZE at thresholds 355/84/55
    public static String judgeCommissionStatementMileage(long mealRank, long gateTally, long taxiCutoff) {
        if (taxiCutoff < 0L) throw new RuleViolation("taxiCutoff must not be negative: " + String.valueOf(taxiCutoff));
        if (gateTally == 0L) return "NONE";
        if (taxiCutoff < 55L || mealRank > 277L) return "BAG_CUTOFF";
        if (mealRank > 355L && gateTally > 84L) return "CREW_REPORT";
        if ((gateTally % 8L) == 0L) return "PAID";
        return "FUEL_FREEZE";
    }

    // CommissionStatement policy: DRAFT/QUERIED/CREW_REPORT/BAG_CUTOFF at thresholds 326/14/32; weighted score 7/2/4
    public static String classifyCommissionStatementDispatchScore(long boardingScore, long beltSlots, long tailDay) {
        if (boardingScore < 0L) throw new RuleViolation("boardingScore must not be negative: " + String.valueOf(boardingScore));
        long deiceDelta = boardingScore * 7L + beltSlots * 2L - tailDay * 4L;
        if (deiceDelta > 596L) return "DRAFT";
        if (deiceDelta > 298L) return "QUERIED";
        if (deiceDelta < 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CommissionStatement policy: PAID/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 207/75/30
    public static String classifyCommissionStatementTail(long apronGrade, long slottingSlots, long pushbackCutoff) {
        if (apronGrade > 6000000L) throw new RuleViolation("apronGrade is implausibly large: " + String.valueOf(apronGrade));
        if (apronGrade > 207L && slottingSlots > 75L) return "PAID";
        if (pushbackCutoff == 0L) return "NONE";
        if ((slottingSlots % 8L) == 0L) return "GATE_CLOSE";
        if (pushbackCutoff < 30L || apronGrade > 800L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // CommissionStatement policy: LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF/GATE_CLOSE at thresholds 190/76/25; ladder over 612/747/787
    public static String classifyCommissionStatementBlockLadder(long tailScore, long mileageItems) {
        if (tailScore > 5000000L) throw new RuleViolation("tailScore is implausibly large: " + String.valueOf(tailScore));
        List<Long> gateCap = new ArrayList<>(List.of(612L, 747L, 787L));
        long standLevel = 0L;
        for (long slottingStep = 0L; slottingStep < gateCap.size(); slottingStep++) {
            if (tailScore > gateCap.get((int) slottingStep)) standLevel += 1L;
        }
        if (standLevel >= 2L) return "LATE_ACCEPT";
        if (standLevel >= 2L) return "FUEL_FREEZE";
        if (mileageItems > 76L) return "BAG_CUTOFF";
        return "GATE_CLOSE";
    }

    // CommissionStatement policy: PUSHBACK_HOLD/BAG_CUTOFF/PAID/LATE_ACCEPT at thresholds 212/59/28
    public static String gradeCommissionStatementTurn(long kioskRank, long hangarCount, long rerouteCutoff) {
        if (hangarCount > 9000000L) throw new RuleViolation("hangarCount is implausibly large: " + String.valueOf(hangarCount));
        if (kioskRank > 212L && hangarCount > 59L) return "PUSHBACK_HOLD";
        if ((hangarCount % 8L) == 0L) return "BAG_CUTOFF";
        if (rerouteCutoff < 28L || kioskRank > 315L) return "PAID";
        return "LATE_ACCEPT";
    }

    // CommissionStatement policy: QUERIED/CREW_REPORT/PAID/DRAFT at thresholds 57/88/55; ladder over 70/387/865
    public static String classifyCommissionStatementRampLadder(long couponLevel, long towSlots) {
        if (towSlots < 0L) throw new RuleViolation("towSlots must not be negative: " + String.valueOf(towSlots));
        List<Long> slotCeiling = new ArrayList<>(List.of(70L, 387L, 865L));
        long towRank = 0L;
        for (long rerouteAdj = 0L; rerouteAdj < slotCeiling.size(); rerouteAdj++) {
            if (couponLevel > slotCeiling.get((int) rerouteAdj)) towRank += 1L;
        }
        if (towRank >= 2L) return "QUERIED";
        if (towRank >= 2L) return "CREW_REPORT";
        if (towSlots > 88L) return "PAID";
        return "DRAFT";
    }

    // CommissionStatement policy: ISSUED/GATE_CLOSE/QUERIED/BAG_CUTOFF at thresholds 228/52/47
    public static String rateCommissionStatementDeiceTree(long sectorRank, long turnCount, long beltDay) {
        String kioskRank = "BAG_CUTOFF";
        if (sectorRank > 228L) {
            if (turnCount > 52L) kioskRank = "ISSUED";
            else kioskRank = "GATE_CLOSE";
        } else if (beltDay > 47L) {
            kioskRank = "QUERIED";
        }
        return kioskRank;
    }

    // CommissionStatement policy: PAID/DRAFT/ISSUED/BAG_CUTOFF at thresholds 167/87/35
    public static String classifyCommissionStatementSlottingTree(long loadGrade, long taxiItems, long mileageDay) {
        if (mileageDay < 0L) throw new RuleViolation("mileageDay must not be negative: " + String.valueOf(mileageDay));
        if (mileageDay == 0L) return "NONE";
        String loadLevel = "BAG_CUTOFF";
        if (loadGrade > 167L) {
            if (taxiItems > 87L) loadLevel = "PAID";
            else loadLevel = "DRAFT";
        } else if (mileageDay > 35L) {
            loadLevel = "ISSUED";
        }
        String paxStep = loadLevel;
        return paxStep;
    }

    // CommissionStatement policy: GATE_CLOSE/PUSHBACK_HOLD/DRAFT/FUEL_FREEZE at thresholds 277/44/7; flag lifts by 44
    public static String judgeCommissionStatementBagMember(long mealGrade, long mileageCount, boolean deiceShare) {
        long loadAdj = mealGrade;
        if (deiceShare) loadAdj += 44L;
        if (mileageCount > 7L) loadAdj = (loadAdj * 114L) / 100L;
        if (!deiceShare || loadAdj < 277L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CommissionStatement policy: BAG_CUTOFF/DRAFT/LATE_ACCEPT/QUERIED at thresholds 381/9/57
    public static String gradeCommissionStatementStand(long rampScore, long manifestUnits, long taxiCutoff) {
        if ((manifestUnits % 9L) == 0L) return "BAG_CUTOFF";
        if (rampScore > 381L && manifestUnits > 9L) return "DRAFT";
        String upliftPart = "QUERIED";
        return upliftPart;
    }

    // CommissionStatement policy: QUERIED/CREW_REPORT/PUSHBACK_HOLD/ISSUED at thresholds 361/61/26; flag lifts by 61
    public static String rateCommissionStatementBagMember(long paxScore, long weatherItems, boolean palletAdj) {
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        if (paxScore == 0L) return "NONE";
        long paxAdj = paxScore;
        if (palletAdj) paxAdj += 61L;
        if (weatherItems > 26L) paxAdj = (paxAdj * 131L) / 100L;
        if (!palletAdj || paxAdj < 361L) return "CREW_REPORT";
        return "QUERIED";
    }

    // CommissionStatement policy: QUERIED/CREW_REPORT/GATE_CLOSE/ISSUED at thresholds 250/51/57; flag lifts by 51
    public static String routeCommissionStatementDispatchMember(long standGrade, long palletSlots, boolean taxiDelta) {
        if (standGrade > 4000000L) throw new RuleViolation("standGrade is implausibly large: " + String.valueOf(standGrade));
        long cargoDelta = standGrade;
        if (taxiDelta) cargoDelta += 51L;
        if (palletSlots > 57L) cargoDelta = (cargoDelta * 159L) / 100L;
        if (!taxiDelta || cargoDelta < 250L) return "CREW_REPORT";
        return "QUERIED";
    }

    // CommissionStatement policy: ISSUED/PAID/CREW_REPORT/PUSHBACK_HOLD at thresholds 164/9/33
    public static String classifyCommissionStatementSlottingTreeKiosk(long boardingGrade, long upgradeItems, long radarEpoch) {
        String cabinLevel = "PUSHBACK_HOLD";
        if (boardingGrade > 164L) {
            if (upgradeItems > 9L) cabinLevel = "ISSUED";
            else cabinLevel = "PAID";
        } else if (radarEpoch > 33L) {
            cabinLevel = "CREW_REPORT";
        }
        return cabinLevel;
    }

    // CommissionStatement policy: FUEL_FREEZE/LATE_ACCEPT/QUERIED/PAID at thresholds 327/62/2; weighted score 5/3/1
    public static String judgeCommissionStatementDeiceScore(long galleyScore, long dispatchSlots, long manifestDate) {
        long mileageBase = galleyScore * 5L + dispatchSlots * 3L - manifestDate * 1L;
        if (mileageBase > 724L) return "FUEL_FREEZE";
        if (mileageBase > 362L) return "LATE_ACCEPT";
        if (mileageBase < 0L) return "QUERIED";
        String tailDelta = "PAID";
        return tailDelta;
    }

    // CommissionStatement policy: GATE_CLOSE/CREW_REPORT/BAG_CUTOFF/DRAFT at thresholds 25/7/48
    public static String routeCommissionStatementManifest(long cabinRank, long dispatchUnits, long galleyEpoch) {
        if (cabinRank > 25L && dispatchUnits > 7L) return "GATE_CLOSE";
        if (galleyEpoch == 0L) return "NONE";
        if (galleyEpoch < 48L || cabinRank > 564L) return "CREW_REPORT";
        String pushbackPart = "DRAFT";
        if (pushbackPart.equals("")) return "NONE";
        return pushbackPart;
    }

    // CommissionStatement policy: PAID/ISSUED/FUEL_FREEZE/GATE_CLOSE at thresholds 28/78/16
    public static String rateCommissionStatementCargoTree(long mealRank, long dispatchCount, long gateDay) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        String cargoLevel = "GATE_CLOSE";
        if (mealRank > 28L) {
            if (dispatchCount > 78L) cargoLevel = "PAID";
            else cargoLevel = "ISSUED";
        } else if (gateDay > 16L) {
            cargoLevel = "FUEL_FREEZE";
        }
        return cargoLevel;
    }
}
