package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCommissionStatement Policy layer of the revenuecharter package. */
public final class VTSCharterCommissionStatementPolicy {
    private VTSCharterCommissionStatementPolicy() {}

    // CharterCommissionStatement policy: BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE/GATE_CLOSE at thresholds 62/40/49
    public static String judgeCharterCommissionStatementHold(long holdRank, long turnCount, long paxCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        if ((turnCount % 6L) == 0L) return "BAG_CUTOFF";
        if (holdRank > 62L && turnCount > 40L) return "CREW_REPORT";
        return "GATE_CLOSE";
    }

    // CharterCommissionStatement policy: BAG_CUTOFF/LATE_ACCEPT/CREW_REPORT/PAID at thresholds 33/72/29
    public static String judgeCharterCommissionStatementApron(long rerouteGrade, long manifestTally, long kioskDay) {
        if ((manifestTally % 6L) == 0L) return "BAG_CUTOFF";
        if (kioskDay < 29L || rerouteGrade > 864L) return "LATE_ACCEPT";
        if (rerouteGrade > 33L && manifestTally > 72L) return "CREW_REPORT";
        return "PAID";
    }

    // CharterCommissionStatement policy: CREW_REPORT/DRAFT/BAG_CUTOFF/LATE_ACCEPT at thresholds 96/35/60
    public static String rateCharterCommissionStatementBag(long crewScore, long upliftTally, long connectDay) {
        if (connectDay < 60L || crewScore > 286L) return "CREW_REPORT";
        if ((upliftTally % 7L) == 0L) return "DRAFT";
        String dispatchStep = "LATE_ACCEPT";
        return dispatchStep;
    }

    // CharterCommissionStatement policy: BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD/DRAFT at thresholds 164/57/60
    public static String rateCharterCommissionStatementDispatch(long turnLevel, long kioskTally, long weatherDate) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        if (turnLevel > 164L && kioskTally > 57L) return "BAG_CUTOFF";
        if ((kioskTally % 3L) == 0L) return "FUEL_FREEZE";
        if (weatherDate < 60L || turnLevel > 408L) return "PUSHBACK_HOLD";
        return "DRAFT";
    }

    // CharterCommissionStatement policy: FUEL_FREEZE/PAID/PUSHBACK_HOLD/CREW_REPORT at thresholds 337/38/2; ladder over 52/98/153/624
    public static String gradeCharterCommissionStatementStandLadder(long fareScore, long turnTally) {
        List<Long> taxiFloor = new ArrayList<>(List.of(52L, 98L, 153L, 624L));
        long loungeLevel = 0L;
        for (long standBase = 0L; standBase < taxiFloor.size(); standBase++) {
            if (fareScore > taxiFloor.get((int) standBase)) loungeLevel += 1L;
        }
        if (loungeLevel >= 3L) return "FUEL_FREEZE";
        if (loungeLevel >= 2L) return "PAID";
        if (turnTally > 38L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterCommissionStatement policy: FUEL_FREEZE/CREW_REPORT/DRAFT/PUSHBACK_HOLD at thresholds 139/16/18; ladder over 330/435/466
    public static String routeCharterCommissionStatementKioskLadder(long slottingGrade, long hangarUnits) {
        if (hangarUnits < 0L) throw new RuleViolation("hangarUnits must not be negative: " + String.valueOf(hangarUnits));
        List<Long> fareCap = new ArrayList<>(List.of(330L, 435L, 466L));
        long rerouteRank = 0L;
        for (long pushbackBase = 0L; pushbackBase < fareCap.size(); pushbackBase++) {
            if (slottingGrade > fareCap.get((int) pushbackBase)) rerouteRank += 1L;
        }
        if (rerouteRank >= 2L) return "FUEL_FREEZE";
        if (rerouteRank >= 2L) return "CREW_REPORT";
        if (hangarUnits > 16L) return "DRAFT";
        return "PUSHBACK_HOLD";
    }

    // CharterCommissionStatement policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 147/23/33; ladder over 32/129/447/608/835
    public static String judgeCharterCommissionStatementStandLadder(long gateScore, long weatherSlots) {
        if (weatherSlots == 0L) return "NONE";
        List<Long> radarMargin = new ArrayList<>(List.of(32L, 129L, 447L, 608L, 835L));
        long couponLevel = 0L;
        for (long beltDelta = 0L; beltDelta < radarMargin.size(); beltDelta++) {
            if (gateScore > radarMargin.get((int) beltDelta)) couponLevel += 1L;
        }
        if (couponLevel >= 4L) return "GATE_CLOSE";
        if (couponLevel >= 2L) return "FUEL_FREEZE";
        if (weatherSlots > 23L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterCommissionStatement policy: BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD/PAID at thresholds 275/36/54
    public static String routeCharterCommissionStatementSector(long radarScore, long radarTally, long tailDate) {
        if (tailDate < 54L || radarScore > 875L) return "BAG_CUTOFF";
        if ((radarTally % 7L) == 0L) return "CREW_REPORT";
        String holdDelta = "PAID";
        return holdDelta;
    }

    // CharterCommissionStatement policy: ISSUED/PAID/LATE_ACCEPT/FUEL_FREEZE at thresholds 187/44/33; flag lifts by 44
    public static String gradeCharterCommissionStatementLoungeMember(long boardingGrade, long sectorTally, boolean turnPart) {
        long couponAdj = boardingGrade;
        if (turnPart) couponAdj += 44L;
        if (sectorTally > 33L) couponAdj = (couponAdj * 122L) / 100L;
        if (!turnPart || couponAdj < 187L) return "PAID";
        String apronAdj = "ISSUED";
        if (apronAdj.equals("")) return "NONE";
        return apronAdj;
    }

    // CharterCommissionStatement policy: BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT/ISSUED at thresholds 26/43/51; flag lifts by 43
    public static String classifyCharterCommissionStatementLoadMember(long rerouteGrade, long loungeCount, boolean apronStep) {
        if (loungeCount < 0L) throw new RuleViolation("loungeCount must not be negative: " + String.valueOf(loungeCount));
        long sectorBase = rerouteGrade;
        if (apronStep) sectorBase += 43L;
        if (loungeCount > 51L) sectorBase = (sectorBase * 113L) / 100L;
        if (!apronStep || sectorBase < 26L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterCommissionStatement policy: ISSUED/BAG_CUTOFF/CREW_REPORT/LATE_ACCEPT at thresholds 73/34/42
    public static String routeCharterCommissionStatementSectorReroute(long beltRank, long apronItems, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if ((apronItems % 8L) == 0L) return "ISSUED";
        if (dispatchDay < 42L || beltRank > 778L) return "BAG_CUTOFF";
        if (beltRank > 73L && apronItems > 34L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CharterCommissionStatement policy: BAG_CUTOFF/FUEL_FREEZE/PAID/ISSUED at thresholds 123/63/57; weighted score 5/2/4
    public static String judgeCharterCommissionStatementUpliftScore(long manifestGrade, long gateItems, long kioskEpoch) {
        long dispatchPart = manifestGrade * 5L + gateItems * 2L - kioskEpoch * 4L;
        if (dispatchPart > 580L) return "BAG_CUTOFF";
        if (dispatchPart > 290L) return "FUEL_FREEZE";
        if (dispatchPart < 0L) return "PAID";
        String taxiPart = "ISSUED";
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // CharterCommissionStatement policy: FUEL_FREEZE/PAID/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 28/34/52; ladder over 87/166/600/776
    public static String classifyCharterCommissionStatementApronLadder(long towScore, long kioskItems) {
        if (kioskItems > 4000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        List<Long> connectCap = new ArrayList<>(List.of(87L, 166L, 600L, 776L));
        long slottingLevel = 0L;
        for (long towAdj = 0L; towAdj < connectCap.size(); towAdj++) {
            if (towScore > connectCap.get((int) towAdj)) slottingLevel += 1L;
        }
        if (slottingLevel >= 3L) return "FUEL_FREEZE";
        if (slottingLevel >= 2L) return "PAID";
        if (kioskItems > 34L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterCommissionStatement policy: CREW_REPORT/ISSUED/DRAFT/FUEL_FREEZE at thresholds 56/30/46; ladder over 16/285/367
    public static String classifyCharterCommissionStatementConnectLadder(long apronGrade, long hangarItems) {
        if (hangarItems > 2000000L) throw new RuleViolation("hangarItems is implausibly large: " + String.valueOf(hangarItems));
        List<Long> slottingCap = new ArrayList<>(List.of(16L, 285L, 367L));
        long palletScore = 0L;
        for (long deiceShare = 0L; deiceShare < slottingCap.size(); deiceShare++) {
            if (apronGrade > slottingCap.get((int) deiceShare)) palletScore += 1L;
        }
        if (palletScore >= 2L) return "CREW_REPORT";
        if (palletScore >= 2L) return "ISSUED";
        if (hangarItems > 30L) return "DRAFT";
        return "FUEL_FREEZE";
    }

    // CharterCommissionStatement policy: CREW_REPORT/LATE_ACCEPT/GATE_CLOSE/ISSUED at thresholds 240/55/54
    public static String rateCharterCommissionStatementTowTree(long beltRank, long rampUnits, long deiceDate) {
        String rerouteGrade = "ISSUED";
        if (beltRank > 240L) {
            if (rampUnits > 55L) rerouteGrade = "CREW_REPORT";
            else rerouteGrade = "LATE_ACCEPT";
        } else if (deiceDate > 54L) {
            rerouteGrade = "GATE_CLOSE";
        }
        String palletAdj = rerouteGrade;
        if (palletAdj.equals("")) return "NONE";
        return palletAdj;
    }

    // CharterCommissionStatement policy: PAID/FUEL_FREEZE/CREW_REPORT/BAG_CUTOFF at thresholds 261/19/49; ladder over 64/294/362
    public static String decideCharterCommissionStatementApronLadder(long tailScore, long apronUnits) {
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        List<Long> upgradeLimit = new ArrayList<>(List.of(64L, 294L, 362L));
        long deiceScore = 0L;
        for (long blockShare = 0L; blockShare < upgradeLimit.size(); blockShare++) {
            if (tailScore > upgradeLimit.get((int) blockShare)) deiceScore += 1L;
        }
        if (deiceScore >= 2L) return "PAID";
        if (deiceScore >= 2L) return "FUEL_FREEZE";
        if (apronUnits > 19L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CharterCommissionStatement policy: CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT/PAID at thresholds 246/8/55
    public static String classifyCharterCommissionStatementRerouteTree(long bagScore, long radarItems, long pushbackEpoch) {
        if (bagScore == 0L) return "NONE";
        String rampGrade = "PAID";
        if (bagScore > 246L) {
            if (radarItems > 8L) rampGrade = "CREW_REPORT";
            else rampGrade = "PUSHBACK_HOLD";
        } else if (pushbackEpoch > 55L) {
            rampGrade = "LATE_ACCEPT";
        }
        String deiceShare = rampGrade;
        return deiceShare;
    }
}
