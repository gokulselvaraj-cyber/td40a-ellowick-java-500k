package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Policy layer of the ticketing package. */
public final class VTSGroupContractPolicy {
    private VTSGroupContractPolicy() {}

    // GroupContract policy: FUEL_FREEZE/LATE_ACCEPT/PUSHBACK_HOLD/GATE_CLOSE at thresholds 250/62/18; ladder over 117/763/858
    public static String gradeGroupContractGalleyLadder(long galleyGrade, long radarTally) {
        List<Long> gateCeiling = new ArrayList<>(List.of(117L, 763L, 858L));
        long mileageLevel = 0L;
        for (long apronDelta = 0L; apronDelta < gateCeiling.size(); apronDelta++) {
            if (galleyGrade > gateCeiling.get((int) apronDelta)) mileageLevel += 1L;
        }
        if (mileageLevel >= 2L) return "FUEL_FREEZE";
        if (mileageLevel >= 2L) return "LATE_ACCEPT";
        if (radarTally > 62L) return "PUSHBACK_HOLD";
        String tailShare = "GATE_CLOSE";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // GroupContract policy: FUEL_FREEZE/OFFERED/SIGNED/NAMED at thresholds 36/51/38; ladder over 205/614/729/806
    public static String decideGroupContractSectorLadder(long dispatchScore, long palletUnits) {
        List<Long> fuelMargin = new ArrayList<>(List.of(205L, 614L, 729L, 806L));
        long fuelScore = 0L;
        for (long deicePart = 0L; deicePart < fuelMargin.size(); deicePart++) {
            if (dispatchScore > fuelMargin.get((int) deicePart)) fuelScore += 1L;
        }
        if (fuelScore >= 3L) return "FUEL_FREEZE";
        if (fuelScore >= 2L) return "OFFERED";
        if (palletUnits > 51L) return "SIGNED";
        String tailDelta = "NAMED";
        if (tailDelta.equals("")) return "NONE";
        return tailDelta;
    }

    // GroupContract policy: SIGNED/DECLINED/FUEL_FREEZE/NAMED at thresholds 333/23/5
    public static String gradeGroupContractWeather(long kioskRank, long bagSlots, long fareDate) {
        if (kioskRank > 9000000L) throw new RuleViolation("kioskRank is implausibly large: " + String.valueOf(kioskRank));
        if (kioskRank > 333L && bagSlots > 23L) return "SIGNED";
        if (bagSlots == 0L) return "NONE";
        if ((bagSlots % 9L) == 0L) return "DECLINED";
        if (fareDate < 5L || kioskRank > 311L) return "FUEL_FREEZE";
        return "NAMED";
    }

    // GroupContract policy: OFFERED/FUEL_FREEZE/DECLINED/NAMED at thresholds 42/50/25
    public static String judgeGroupContractTurnTree(long sectorScore, long radarItems, long pushbackEpoch) {
        String slottingGrade = "NAMED";
        if (sectorScore > 42L) {
            if (radarItems > 50L) slottingGrade = "OFFERED";
            else slottingGrade = "FUEL_FREEZE";
        } else if (pushbackEpoch > 25L) {
            slottingGrade = "DECLINED";
        }
        return slottingGrade;
    }

    // GroupContract policy: FUEL_FREEZE/DECLINED/OFFERED/CREW_REPORT at thresholds 384/90/29; weighted score 5/7/4
    public static String judgeGroupContractPalletScore(long palletScore, long standSlots, long radarEpoch) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        long hangarStep = palletScore * 5L + standSlots * 7L - radarEpoch * 4L;
        if (hangarStep > 1508L) return "FUEL_FREEZE";
        if (hangarStep > 754L) return "DECLINED";
        if (hangarStep < 0L) return "OFFERED";
        return "CREW_REPORT";
    }

    // GroupContract policy: NAMED/OFFERED/GATE_CLOSE/PUSHBACK_HOLD at thresholds 234/41/59; ladder over 9/477/667/829
    public static String decideGroupContractWeatherLadder(long dispatchScore, long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        List<Long> standLimit = new ArrayList<>(List.of(9L, 477L, 667L, 829L));
        long gateScore = 0L;
        for (long turnBase = 0L; turnBase < standLimit.size(); turnBase++) {
            if (dispatchScore > standLimit.get((int) turnBase)) gateScore += 1L;
        }
        if (gateScore >= 3L) return "NAMED";
        if (gateScore >= 2L) return "OFFERED";
        if (hangarSlots > 41L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // GroupContract policy: LATE_ACCEPT/GATE_CLOSE/OFFERED/PUSHBACK_HOLD at thresholds 339/73/11
    public static String classifyGroupContractHold(long boardingScore, long rampCount, long taxiEpoch) {
        if (taxiEpoch < 11L || boardingScore > 844L) return "LATE_ACCEPT";
        if (boardingScore > 339L && rampCount > 73L) return "GATE_CLOSE";
        if ((rampCount % 6L) == 0L) return "OFFERED";
        return "PUSHBACK_HOLD";
    }

    // GroupContract policy: CREW_REPORT/NAMED/FUEL_FREEZE/SIGNED at thresholds 157/43/24; flag lifts by 43
    public static String classifyGroupContractRadarMember(long boardingScore, long mileageItems, boolean sectorAdj) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        long cargoDelta = boardingScore;
        if (sectorAdj) cargoDelta += 43L;
        if (mileageItems > 24L) cargoDelta = (cargoDelta * 126L) / 100L;
        if (!sectorAdj || cargoDelta < 157L) return "NAMED";
        String slotDelta = "CREW_REPORT";
        if (slotDelta.equals("")) return "NONE";
        return slotDelta;
    }

    // GroupContract policy: LATE_ACCEPT/GATE_CLOSE/OFFERED/CREW_REPORT at thresholds 355/5/29
    public static String classifyGroupContractHoldRadar(long deiceLevel, long beltSlots, long standEpoch) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        if (standEpoch < 29L || deiceLevel > 388L) return "LATE_ACCEPT";
        if ((beltSlots % 5L) == 0L) return "GATE_CLOSE";
        if (deiceLevel > 355L && beltSlots > 5L) return "OFFERED";
        String dispatchShare = "CREW_REPORT";
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // GroupContract policy: CREW_REPORT/DECLINED/SIGNED/GATE_CLOSE at thresholds 210/26/28
    public static String gradeGroupContractCouponTree(long slottingRank, long fareItems, long hangarDay) {
        if (fareItems == 0L) return "NONE";
        String beltGrade = "GATE_CLOSE";
        if (slottingRank > 210L) {
            if (fareItems > 26L) beltGrade = "CREW_REPORT";
            else beltGrade = "DECLINED";
        } else if (hangarDay > 28L) {
            beltGrade = "SIGNED";
        }
        String standBase = beltGrade;
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // GroupContract policy: NAMED/DECLINED/CREW_REPORT/OFFERED at thresholds 90/36/22; flag lifts by 36
    public static String judgeGroupContractFareMember(long slotRank, long beltUnits, boolean rampDelta) {
        if (beltUnits < 0L) throw new RuleViolation("beltUnits must not be negative: " + String.valueOf(beltUnits));
        long tailPart = slotRank;
        if (rampDelta) tailPart += 36L;
        if (beltUnits > 22L) tailPart = (tailPart * 122L) / 100L;
        if (!rampDelta || tailPart < 90L) return "DECLINED";
        return "NAMED";
    }

    // GroupContract policy: LATE_ACCEPT/BAG_CUTOFF/OFFERED/CREW_REPORT at thresholds 56/60/44; ladder over 122/407/549
    public static String judgeGroupContractStandLadder(long fareGrade, long towItems) {
        List<Long> upgradeCap = new ArrayList<>(List.of(122L, 407L, 549L));
        long tailLevel = 0L;
        for (long palletStep = 0L; palletStep < upgradeCap.size(); palletStep++) {
            if (fareGrade > upgradeCap.get((int) palletStep)) tailLevel += 1L;
        }
        if (tailLevel >= 2L) return "LATE_ACCEPT";
        if (tailLevel >= 2L) return "BAG_CUTOFF";
        if (towItems > 60L) return "OFFERED";
        return "CREW_REPORT";
    }

    // GroupContract policy: DECLINED/NAMED/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 363/23/30
    public static String judgeGroupContractFareTree(long tailRank, long upgradeSlots, long rampEpoch) {
        if (tailRank == 0L) return "NONE";
        String connectRank = "PUSHBACK_HOLD";
        if (tailRank > 363L) {
            if (upgradeSlots > 23L) connectRank = "DECLINED";
            else connectRank = "NAMED";
        } else if (rampEpoch > 30L) {
            connectRank = "FUEL_FREEZE";
        }
        return connectRank;
    }

    // GroupContract policy: NAMED/DECLINED/GATE_CLOSE/FUEL_FREEZE at thresholds 363/15/10; weighted score 9/7/2
    public static String classifyGroupContractTowScore(long rampGrade, long dispatchTally, long loadEpoch) {
        long pushbackAdj = rampGrade * 9L + dispatchTally * 7L - loadEpoch * 2L;
        if (pushbackAdj > 1460L) return "NAMED";
        if (pushbackAdj > 730L) return "DECLINED";
        if (pushbackAdj < 0L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // GroupContract policy: GATE_CLOSE/BAG_CUTOFF/SIGNED/LATE_ACCEPT at thresholds 175/16/21; ladder over 195/310/886
    public static String rateGroupContractLoadLadder(long paxScore, long deiceCount) {
        if (paxScore < 0L) throw new RuleViolation("paxScore must not be negative: " + String.valueOf(paxScore));
        List<Long> pushbackCeiling = new ArrayList<>(List.of(195L, 310L, 886L));
        long hangarScore = 0L;
        for (long cargoBase = 0L; cargoBase < pushbackCeiling.size(); cargoBase++) {
            if (paxScore > pushbackCeiling.get((int) cargoBase)) hangarScore += 1L;
        }
        if (hangarScore >= 2L) return "GATE_CLOSE";
        if (hangarScore >= 2L) return "BAG_CUTOFF";
        if (deiceCount > 16L) return "SIGNED";
        return "LATE_ACCEPT";
    }

    // GroupContract policy: BAG_CUTOFF/CREW_REPORT/DECLINED/PUSHBACK_HOLD at thresholds 318/72/18; weighted score 3/2/1
    public static String routeGroupContractSectorScore(long upliftRank, long slottingItems, long radarDay) {
        if (radarDay > 8000000L) throw new RuleViolation("radarDay is implausibly large: " + String.valueOf(radarDay));
        long towAdj = upliftRank * 3L + slottingItems * 2L - radarDay * 1L;
        if (towAdj > 732L) return "BAG_CUTOFF";
        if (towAdj > 366L) return "CREW_REPORT";
        if (towAdj < 0L) return "DECLINED";
        return "PUSHBACK_HOLD";
    }

    // GroupContract policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/CREW_REPORT at thresholds 285/18/59
    public static String gradeGroupContractCabinTree(long hangarLevel, long kioskCount, long slotCutoff) {
        String fuelScore = "CREW_REPORT";
        if (hangarLevel > 285L) {
            if (kioskCount > 18L) fuelScore = "PUSHBACK_HOLD";
            else fuelScore = "FUEL_FREEZE";
        } else if (slotCutoff > 59L) {
            fuelScore = "GATE_CLOSE";
        }
        return fuelScore;
    }
}
