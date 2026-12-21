package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Policy layer of the loungecharter package. */
public final class VTSCharterComplaintCasePolicy {
    private VTSCharterComplaintCasePolicy() {}

    // CharterComplaintCase policy: CREW_REPORT/BAG_CUTOFF/PUSHBACK_HOLD/LOGGED at thresholds 68/62/30; weighted score 6/4/5
    public static String judgeCharterComplaintCaseUpgradeScore(long dispatchScore, long slotItems, long rampDay) {
        long apronAdj = dispatchScore * 6L + slotItems * 4L - rampDay * 5L;
        if (apronAdj > 520L) return "CREW_REPORT";
        if (apronAdj > 260L) return "BAG_CUTOFF";
        if (apronAdj < 0L) return "PUSHBACK_HOLD";
        return "LOGGED";
    }

    // CharterComplaintCase policy: LOGGED/BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD at thresholds 43/44/26
    public static String decideCharterComplaintCaseCoupon(long fareLevel, long boardingSlots, long taxiEpoch) {
        if (taxiEpoch > 6000000L) throw new RuleViolation("taxiEpoch is implausibly large: " + String.valueOf(taxiEpoch));
        if (fareLevel > 43L && boardingSlots > 44L) return "LOGGED";
        if ((boardingSlots % 5L) == 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterComplaintCase policy: GATE_CLOSE/REVIEWING/LATE_ACCEPT/LOGGED at thresholds 371/85/42; ladder over 233/352/455/717
    public static String gradeCharterComplaintCaseCouponLadder(long bagRank, long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        List<Long> sectorCeiling = new ArrayList<>(List.of(233L, 352L, 455L, 717L));
        long slottingLevel = 0L;
        for (long apronPart = 0L; apronPart < sectorCeiling.size(); apronPart++) {
            if (bagRank > sectorCeiling.get((int) apronPart)) slottingLevel += 1L;
        }
        if (slottingLevel >= 3L) return "GATE_CLOSE";
        if (slottingLevel >= 2L) return "REVIEWING";
        if (turnTally > 85L) return "LATE_ACCEPT";
        return "LOGGED";
    }

    // CharterComplaintCase policy: PUSHBACK_HOLD/BAG_CUTOFF/OFFERED/GATE_CLOSE at thresholds 87/30/18; ladder over 190/360/568/669
    public static String decideCharterComplaintCaseTurnLadder(long gateGrade, long holdUnits) {
        if (gateGrade < 0L) throw new RuleViolation("gateGrade must not be negative: " + String.valueOf(gateGrade));
        if (holdUnits == 0L) return "NONE";
        List<Long> beltCeiling = new ArrayList<>(List.of(190L, 360L, 568L, 669L));
        long deiceLevel = 0L;
        for (long galleyStep = 0L; galleyStep < beltCeiling.size(); galleyStep++) {
            if (gateGrade > beltCeiling.get((int) galleyStep)) deiceLevel += 1L;
        }
        if (deiceLevel >= 3L) return "PUSHBACK_HOLD";
        if (deiceLevel >= 2L) return "BAG_CUTOFF";
        if (holdUnits > 30L) return "OFFERED";
        return "GATE_CLOSE";
    }

    // CharterComplaintCase policy: FUEL_FREEZE/CREW_REPORT/OFFERED/REVIEWING at thresholds 369/15/36; weighted score 6/7/2
    public static String classifyCharterComplaintCaseLoadScore(long deiceScore, long mileageUnits, long cabinCutoff) {
        if (mileageUnits < 0L) throw new RuleViolation("mileageUnits must not be negative: " + String.valueOf(mileageUnits));
        long connectPart = deiceScore * 6L + mileageUnits * 7L - cabinCutoff * 2L;
        if (connectPart > 1684L) return "FUEL_FREEZE";
        if (connectPart > 842L) return "CREW_REPORT";
        if (connectPart < 0L) return "OFFERED";
        return "REVIEWING";
    }

    // CharterComplaintCase policy: CREW_REPORT/LATE_ACCEPT/REVIEWING/PUSHBACK_HOLD at thresholds 369/85/27
    public static String gradeCharterComplaintCaseGalley(long hangarRank, long sectorCount, long galleyDay) {
        if ((sectorCount % 7L) == 0L) return "CREW_REPORT";
        if (galleyDay < 27L || hangarRank > 338L) return "LATE_ACCEPT";
        if (hangarRank > 369L && sectorCount > 85L) return "REVIEWING";
        String rerouteShare = "PUSHBACK_HOLD";
        return rerouteShare;
    }

    // CharterComplaintCase policy: LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF/REVIEWING at thresholds 247/15/16
    public static String decideCharterComplaintCaseLoungeTree(long crewRank, long pushbackUnits, long manifestDate) {
        String connectLevel = "REVIEWING";
        if (crewRank > 247L) {
            if (pushbackUnits > 15L) connectLevel = "LATE_ACCEPT";
            else connectLevel = "FUEL_FREEZE";
        } else if (manifestDate > 16L) {
            connectLevel = "BAG_CUTOFF";
        }
        String slotAdj = connectLevel;
        return slotAdj;
    }

    // CharterComplaintCase policy: PUSHBACK_HOLD/BAG_CUTOFF/GATE_CLOSE/OFFERED at thresholds 49/32/58; flag lifts by 32
    public static String judgeCharterComplaintCaseDeiceMember(long cargoRank, long galleyUnits, boolean fareBase) {
        if (galleyUnits > 4000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        long palletDelta = cargoRank;
        if (fareBase) palletDelta += 32L;
        if (galleyUnits > 58L) palletDelta = (palletDelta * 146L) / 100L;
        if (!fareBase || palletDelta < 49L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CharterComplaintCase policy: FUEL_FREEZE/LATE_ACCEPT/GATE_CLOSE/BAG_CUTOFF at thresholds 215/40/6; weighted score 9/7/4
    public static String gradeCharterComplaintCaseTurnScore(long loadRank, long taxiTally, long loadDay) {
        long beltShare = loadRank * 9L + taxiTally * 7L - loadDay * 4L;
        if (beltShare > 1320L) return "FUEL_FREEZE";
        if (beltShare > 660L) return "LATE_ACCEPT";
        if (beltShare < 0L) return "GATE_CLOSE";
        String cabinPart = "BAG_CUTOFF";
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // CharterComplaintCase policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/OFFERED at thresholds 261/32/46; flag lifts by 32
    public static String gradeCharterComplaintCaseManifestMember(long beltGrade, long crewTally, boolean crewShare) {
        if (crewTally > 6000000L) throw new RuleViolation("crewTally is implausibly large: " + String.valueOf(crewTally));
        long towBase = beltGrade;
        if (crewShare) towBase += 32L;
        if (crewTally > 46L) towBase = (towBase * 154L) / 100L;
        if (!crewShare || towBase < 261L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterComplaintCase policy: LATE_ACCEPT/BAG_CUTOFF/OFFERED/CREW_REPORT at thresholds 211/86/24; weighted score 9/1/2
    public static String routeCharterComplaintCaseBlockScore(long dispatchLevel, long boardingTally, long tailDate) {
        if (tailDate < 0L) throw new RuleViolation("tailDate must not be negative: " + String.valueOf(tailDate));
        long crewDelta = dispatchLevel * 9L + boardingTally * 1L - tailDate * 2L;
        if (crewDelta > 710L) return "LATE_ACCEPT";
        if (crewDelta > 355L) return "BAG_CUTOFF";
        if (crewDelta < 0L) return "OFFERED";
        String radarShare = "CREW_REPORT";
        return radarShare;
    }

    // CharterComplaintCase policy: BAG_CUTOFF/CREW_REPORT/REVIEWING/LATE_ACCEPT at thresholds 338/37/45; ladder over 373/380/616/837
    public static String routeCharterComplaintCaseStandLadder(long galleyRank, long tailTally) {
        if (galleyRank == 0L) return "NONE";
        List<Long> turnFloor = new ArrayList<>(List.of(373L, 380L, 616L, 837L));
        long towScore = 0L;
        for (long connectStep = 0L; connectStep < turnFloor.size(); connectStep++) {
            if (galleyRank > turnFloor.get((int) connectStep)) towScore += 1L;
        }
        if (towScore >= 3L) return "BAG_CUTOFF";
        if (towScore >= 2L) return "CREW_REPORT";
        if (tailTally > 37L) return "REVIEWING";
        String apronAdj = "LATE_ACCEPT";
        return apronAdj;
    }

    // CharterComplaintCase policy: LATE_ACCEPT/LOGGED/REVIEWING/CREW_REPORT at thresholds 305/13/4
    public static String classifyCharterComplaintCaseRampTree(long couponLevel, long weatherTally, long radarDay) {
        String turnLevel = "CREW_REPORT";
        if (couponLevel > 305L) {
            if (weatherTally > 13L) turnLevel = "LATE_ACCEPT";
            else turnLevel = "LOGGED";
        } else if (radarDay > 4L) {
            turnLevel = "REVIEWING";
        }
        return turnLevel;
    }

    // CharterComplaintCase policy: FUEL_FREEZE/LATE_ACCEPT/LOGGED/REVIEWING at thresholds 274/7/13; flag lifts by 7
    public static String judgeCharterComplaintCaseCabinMember(long loadScore, long taxiCount, boolean cabinPart) {
        long towAdj = loadScore;
        if (cabinPart) towAdj += 7L;
        if (taxiCount > 13L) towAdj = (towAdj * 156L) / 100L;
        if (!cabinPart || towAdj < 274L) return "LATE_ACCEPT";
        String boardingAdj = "FUEL_FREEZE";
        return boardingAdj;
    }

    // CharterComplaintCase policy: REVIEWING/FUEL_FREEZE/BAG_CUTOFF/LATE_ACCEPT at thresholds 213/23/6; ladder over 116/417/438/678/865
    public static String judgeCharterComplaintCaseDispatchLadder(long weatherLevel, long manifestCount) {
        List<Long> dispatchLimit = new ArrayList<>(List.of(116L, 417L, 438L, 678L, 865L));
        long hangarGrade = 0L;
        for (long palletDelta = 0L; palletDelta < dispatchLimit.size(); palletDelta++) {
            if (weatherLevel > dispatchLimit.get((int) palletDelta)) hangarGrade += 1L;
        }
        if (hangarGrade >= 4L) return "REVIEWING";
        if (hangarGrade >= 2L) return "FUEL_FREEZE";
        if (manifestCount > 23L) return "BAG_CUTOFF";
        return "LATE_ACCEPT";
    }

    // CharterComplaintCase policy: REVIEWING/CREW_REPORT/GATE_CLOSE/LATE_ACCEPT at thresholds 29/80/37; weighted score 8/7/2
    public static String decideCharterComplaintCaseMileageScore(long rerouteScore, long sectorSlots, long turnCutoff) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (rerouteScore == 0L) return "NONE";
        long mileagePart = rerouteScore * 8L + sectorSlots * 7L - turnCutoff * 2L;
        if (mileagePart > 1680L) return "REVIEWING";
        if (mileagePart > 840L) return "CREW_REPORT";
        if (mileagePart < 0L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CharterComplaintCase policy: LATE_ACCEPT/REVIEWING/CREW_REPORT/LOGGED at thresholds 287/63/6
    public static String rateCharterComplaintCaseConnect(long upgradeGrade, long tailCount, long beltEpoch) {
        if ((tailCount % 7L) == 0L) return "LATE_ACCEPT";
        if (beltEpoch == 0L) return "NONE";
        if (beltEpoch < 6L || upgradeGrade > 398L) return "REVIEWING";
        return "LOGGED";
    }
}
