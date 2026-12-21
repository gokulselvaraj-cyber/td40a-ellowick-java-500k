package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRefundRequest Policy layer of the revenuecargo package. */
public final class VTSCargoRefundRequestPolicy {
    private VTSCargoRefundRequestPolicy() {}

    // CargoRefundRequest policy: FUEL_FREEZE/CREW_REPORT/APPROVED/REMITTED at thresholds 38/11/60; weighted score 2/3/1
    public static String judgeCargoRefundRequestDispatchScore(long galleyGrade, long cabinUnits, long upgradeEpoch) {
        long deiceBase = galleyGrade * 2L + cabinUnits * 3L - upgradeEpoch * 1L;
        if (deiceBase > 788L) return "FUEL_FREEZE";
        if (deiceBase > 394L) return "CREW_REPORT";
        if (deiceBase < 0L) return "APPROVED";
        return "REMITTED";
    }

    // CargoRefundRequest policy: FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF/REMITTED at thresholds 213/15/14
    public static String classifyCargoRefundRequestGate(long cabinLevel, long loungeUnits, long cabinDate) {
        if (cabinLevel > 213L && loungeUnits > 15L) return "FUEL_FREEZE";
        if ((loungeUnits % 9L) == 0L) return "LATE_ACCEPT";
        return "REMITTED";
    }

    // CargoRefundRequest policy: BAG_CUTOFF/LATE_ACCEPT/APPROVED/CREW_REPORT at thresholds 349/38/38
    public static String classifyCargoRefundRequestStandTree(long connectScore, long mileageTally, long sectorEpoch) {
        String beltGrade = "CREW_REPORT";
        if (connectScore > 349L) {
            if (mileageTally > 38L) beltGrade = "BAG_CUTOFF";
            else beltGrade = "LATE_ACCEPT";
        } else if (sectorEpoch > 38L) {
            beltGrade = "APPROVED";
        }
        return beltGrade;
    }

    // CargoRefundRequest policy: REMITTED/APPROVED/CREW_REPORT/BAG_CUTOFF at thresholds 192/56/41
    public static String classifyCargoRefundRequestGateManifest(long standGrade, long taxiSlots, long connectDay) {
        if (standGrade > 192L && taxiSlots > 56L) return "REMITTED";
        if (connectDay < 41L || standGrade > 567L) return "APPROVED";
        if ((taxiSlots % 4L) == 0L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CargoRefundRequest policy: APPROVED/BAG_CUTOFF/DENIED/GATE_CLOSE at thresholds 67/42/9; weighted score 2/7/1
    public static String decideCargoRefundRequestTaxiScore(long cabinGrade, long rerouteUnits, long loadDate) {
        long deicePart = cabinGrade * 2L + rerouteUnits * 7L - loadDate * 1L;
        if (deicePart > 920L) return "APPROVED";
        if (deicePart > 460L) return "BAG_CUTOFF";
        if (deicePart < 0L) return "DENIED";
        return "GATE_CLOSE";
    }

    // CargoRefundRequest policy: GATE_CLOSE/BAG_CUTOFF/FILED/REMITTED at thresholds 192/39/32; weighted score 6/1/5
    public static String judgeCargoRefundRequestBagScore(long pushbackRank, long mileageTally, long upliftDate) {
        long dispatchDelta = pushbackRank * 6L + mileageTally * 1L - upliftDate * 5L;
        if (dispatchDelta > 492L) return "GATE_CLOSE";
        if (dispatchDelta > 246L) return "BAG_CUTOFF";
        if (dispatchDelta < 0L) return "FILED";
        String loadDelta = "REMITTED";
        if (loadDelta.equals("")) return "NONE";
        return loadDelta;
    }

    // CargoRefundRequest policy: FUEL_FREEZE/APPROVED/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 48/89/59
    public static String judgeCargoRefundRequestHangar(long towScore, long loungeSlots, long taxiEpoch) {
        if (taxiEpoch < 59L || towScore > 414L) return "FUEL_FREEZE";
        if (taxiEpoch == 0L) return "NONE";
        if (towScore > 48L && loungeSlots > 89L) return "APPROVED";
        return "BAG_CUTOFF";
    }

    // CargoRefundRequest policy: GATE_CLOSE/FILED/APPROVED/DENIED at thresholds 308/57/39
    public static String decideCargoRefundRequestLoadTree(long dispatchGrade, long fuelUnits, long loungeEpoch) {
        if (dispatchGrade < 0L) throw new RuleViolation("dispatchGrade must not be negative: " + String.valueOf(dispatchGrade));
        String taxiGrade = "DENIED";
        if (dispatchGrade > 308L) {
            if (fuelUnits > 57L) taxiGrade = "GATE_CLOSE";
            else taxiGrade = "FILED";
        } else if (loungeEpoch > 39L) {
            taxiGrade = "APPROVED";
        }
        return taxiGrade;
    }

    // CargoRefundRequest policy: DENIED/PUSHBACK_HOLD/LATE_ACCEPT/BAG_CUTOFF at thresholds 352/58/7
    public static String classifyCargoRefundRequestTurn(long manifestScore, long weatherUnits, long slottingDay) {
        if (manifestScore > 352L && weatherUnits > 58L) return "DENIED";
        if (manifestScore == 0L) return "NONE";
        if (slottingDay < 7L || manifestScore > 840L) return "PUSHBACK_HOLD";
        if ((weatherUnits % 4L) == 0L) return "LATE_ACCEPT";
        String slotPart = "BAG_CUTOFF";
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // CargoRefundRequest policy: FUEL_FREEZE/BAG_CUTOFF/APPROVED/DENIED at thresholds 167/85/32; ladder over 385/653/679
    public static String rateCargoRefundRequestLoungeLadder(long turnScore, long apronUnits) {
        List<Long> rampMargin = new ArrayList<>(List.of(385L, 653L, 679L));
        long beltLevel = 0L;
        for (long radarShare = 0L; radarShare < rampMargin.size(); radarShare++) {
            if (turnScore > rampMargin.get((int) radarShare)) beltLevel += 1L;
        }
        if (beltLevel >= 2L) return "FUEL_FREEZE";
        if (beltLevel >= 2L) return "BAG_CUTOFF";
        if (apronUnits > 85L) return "APPROVED";
        return "DENIED";
    }

    // CargoRefundRequest policy: FILED/CREW_REPORT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 125/79/32; flag lifts by 79
    public static String gradeCargoRefundRequestGateMember(long blockLevel, long gateSlots, boolean holdStep) {
        long tailDelta = blockLevel;
        if (holdStep) tailDelta += 79L;
        if (gateSlots > 32L) tailDelta = (tailDelta * 138L) / 100L;
        if (!holdStep || tailDelta < 125L) return "CREW_REPORT";
        return "FILED";
    }

    // CargoRefundRequest policy: GATE_CLOSE/BAG_CUTOFF/FUEL_FREEZE/FILED at thresholds 57/64/26
    public static String gradeCargoRefundRequestHold(long paxScore, long towItems, long crewDay) {
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        if (crewDay == 0L) return "NONE";
        if (paxScore > 57L && towItems > 64L) return "GATE_CLOSE";
        if (crewDay < 26L || paxScore > 796L) return "BAG_CUTOFF";
        return "FILED";
    }

    // CargoRefundRequest policy: FUEL_FREEZE/PUSHBACK_HOLD/CREW_REPORT/GATE_CLOSE at thresholds 381/83/41
    public static String decideCargoRefundRequestConnect(long radarRank, long paxSlots, long palletCutoff) {
        if (paxSlots < 0L) throw new RuleViolation("paxSlots must not be negative: " + String.valueOf(paxSlots));
        if ((paxSlots % 6L) == 0L) return "FUEL_FREEZE";
        if (palletCutoff < 41L || radarRank > 856L) return "PUSHBACK_HOLD";
        if (radarRank > 381L && paxSlots > 83L) return "CREW_REPORT";
        String beltDelta = "GATE_CLOSE";
        return beltDelta;
    }

    // CargoRefundRequest policy: LATE_ACCEPT/CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 357/50/19
    public static String rateCargoRefundRequestCrewTree(long mileageGrade, long upliftSlots, long holdEpoch) {
        if (holdEpoch == 0L) return "NONE";
        String fareLevel = "PUSHBACK_HOLD";
        if (mileageGrade > 357L) {
            if (upliftSlots > 50L) fareLevel = "LATE_ACCEPT";
            else fareLevel = "CREW_REPORT";
        } else if (holdEpoch > 19L) {
            fareLevel = "BAG_CUTOFF";
        }
        return fareLevel;
    }

    // CargoRefundRequest policy: FUEL_FREEZE/GATE_CLOSE/FILED/LATE_ACCEPT at thresholds 200/53/28; weighted score 9/4/3
    public static String decideCargoRefundRequestCrewScore(long paxLevel, long taxiUnits, long gateDate) {
        if (gateDate == 0L) return "NONE";
        long mileageStep = paxLevel * 9L + taxiUnits * 4L - gateDate * 3L;
        if (mileageStep > 676L) return "FUEL_FREEZE";
        if (mileageStep > 338L) return "GATE_CLOSE";
        if (mileageStep < 0L) return "FILED";
        return "LATE_ACCEPT";
    }

    // CargoRefundRequest policy: APPROVED/BAG_CUTOFF/FUEL_FREEZE/GATE_CLOSE at thresholds 293/25/58; ladder over 413/470/671/859
    public static String classifyCargoRefundRequestRadarLadder(long crewLevel, long weatherUnits) {
        if (weatherUnits < 0L) throw new RuleViolation("weatherUnits must not be negative: " + String.valueOf(weatherUnits));
        List<Long> holdLimit = new ArrayList<>(List.of(413L, 470L, 671L, 859L));
        long taxiScore = 0L;
        for (long taxiAdj = 0L; taxiAdj < holdLimit.size(); taxiAdj++) {
            if (crewLevel > holdLimit.get((int) taxiAdj)) taxiScore += 1L;
        }
        if (taxiScore >= 3L) return "APPROVED";
        if (taxiScore >= 2L) return "BAG_CUTOFF";
        if (weatherUnits > 25L) return "FUEL_FREEZE";
        return "GATE_CLOSE";
    }

    // CargoRefundRequest policy: FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT/APPROVED at thresholds 225/29/35
    public static String rateCargoRefundRequestDispatch(long cabinRank, long apronCount, long fuelEpoch) {
        if (fuelEpoch < 35L || cabinRank > 200L) return "FUEL_FREEZE";
        if ((apronCount % 3L) == 0L) return "CREW_REPORT";
        return "APPROVED";
    }
}
