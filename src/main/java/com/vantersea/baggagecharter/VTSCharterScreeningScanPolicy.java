package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Policy layer of the baggagecharter package. */
public final class VTSCharterScreeningScanPolicy {
    private VTSCharterScreeningScanPolicy() {}

    // CharterScreeningScan policy: GATE_CLOSE/QUEUED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 301/90/43
    public static String routeCharterScreeningScanApron(long apronLevel, long manifestSlots, long upliftDay) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        if (upliftDay < 43L || apronLevel > 739L) return "GATE_CLOSE";
        if (apronLevel > 301L && manifestSlots > 90L) return "QUEUED";
        String boardingShare = "PUSHBACK_HOLD";
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // CharterScreeningScan policy: CREW_REPORT/QUEUED/SCANNED/BAG_CUTOFF at thresholds 231/46/19
    public static String routeCharterScreeningScanApronTree(long cabinScore, long paxTally, long bagEpoch) {
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        String upliftScore = "BAG_CUTOFF";
        if (cabinScore > 231L) {
            if (paxTally > 46L) upliftScore = "CREW_REPORT";
            else upliftScore = "QUEUED";
        } else if (bagEpoch > 19L) {
            upliftScore = "SCANNED";
        }
        return upliftScore;
    }

    // CharterScreeningScan policy: SCANNED/HELD/CLEARED/CREW_REPORT at thresholds 261/16/51; ladder over 16/136/610/702
    public static String routeCharterScreeningScanTailLadder(long mealLevel, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        List<Long> upliftCap = new ArrayList<>(List.of(16L, 136L, 610L, 702L));
        long weatherScore = 0L;
        for (long taxiShare = 0L; taxiShare < upliftCap.size(); taxiShare++) {
            if (mealLevel > upliftCap.get((int) taxiShare)) weatherScore += 1L;
        }
        if (weatherScore >= 3L) return "SCANNED";
        if (weatherScore >= 2L) return "HELD";
        if (upgradeSlots > 16L) return "CLEARED";
        return "CREW_REPORT";
    }

    // CharterScreeningScan policy: PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE/FUEL_FREEZE at thresholds 160/8/34; flag lifts by 8
    public static String routeCharterScreeningScanLoungeMember(long connectScore, long slotTally, boolean sectorBase) {
        if (connectScore < 0L) throw new RuleViolation("connectScore must not be negative: " + String.valueOf(connectScore));
        if (slotTally == 0L) return "NONE";
        long deicePart = connectScore;
        if (sectorBase) deicePart += 8L;
        if (slotTally > 34L) deicePart = (deicePart * 147L) / 100L;
        if (!sectorBase || deicePart < 160L) return "LATE_ACCEPT";
        String dispatchStep = "PUSHBACK_HOLD";
        return dispatchStep;
    }

    // CharterScreeningScan policy: BAG_CUTOFF/SCANNED/LATE_ACCEPT/GATE_CLOSE at thresholds 184/14/50; weighted score 6/7/1
    public static String decideCharterScreeningScanMileageScore(long mealLevel, long standSlots, long cargoDay) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        long bagBase = mealLevel * 6L + standSlots * 7L - cargoDay * 1L;
        if (bagBase > 1770L) return "BAG_CUTOFF";
        if (bagBase > 885L) return "SCANNED";
        if (bagBase < 0L) return "LATE_ACCEPT";
        String connectPart = "GATE_CLOSE";
        return connectPart;
    }

    // CharterScreeningScan policy: FUEL_FREEZE/SCANNED/CREW_REPORT/CLEARED at thresholds 198/16/7
    public static String routeCharterScreeningScanHangar(long bagScore, long palletUnits, long slottingCutoff) {
        if ((palletUnits % 6L) == 0L) return "FUEL_FREEZE";
        if (bagScore == 0L) return "NONE";
        if (slottingCutoff < 7L || bagScore > 821L) return "SCANNED";
        return "CLEARED";
    }

    // CharterScreeningScan policy: QUEUED/GATE_CLOSE/CREW_REPORT/SCANNED at thresholds 368/82/25; weighted score 8/2/3
    public static String classifyCharterScreeningScanGateScore(long connectRank, long weatherCount, long palletCutoff) {
        if (connectRank < 0L) throw new RuleViolation("connectRank must not be negative: " + String.valueOf(connectRank));
        long boardingShare = connectRank * 8L + weatherCount * 2L - palletCutoff * 3L;
        if (boardingShare > 1794L) return "QUEUED";
        if (boardingShare > 897L) return "GATE_CLOSE";
        if (boardingShare < 0L) return "CREW_REPORT";
        return "SCANNED";
    }

    // CharterScreeningScan policy: GATE_CLOSE/CLEARED/HELD/LATE_ACCEPT at thresholds 79/52/35; flag lifts by 52
    public static String routeCharterScreeningScanDispatchMember(long loadGrade, long mileageUnits, boolean rampBase) {
        if (loadGrade < 0L) throw new RuleViolation("loadGrade must not be negative: " + String.valueOf(loadGrade));
        long slottingShare = loadGrade;
        if (rampBase) slottingShare += 52L;
        if (mileageUnits > 35L) slottingShare = (slottingShare * 151L) / 100L;
        if (!rampBase || slottingShare < 79L) return "CLEARED";
        return "GATE_CLOSE";
    }

    // CharterScreeningScan policy: CREW_REPORT/HELD/PUSHBACK_HOLD/QUEUED at thresholds 366/85/37; ladder over 503/788/876
    public static String judgeCharterScreeningScanConnectLadder(long holdLevel, long gateSlots) {
        if (holdLevel > 3000000L) throw new RuleViolation("holdLevel is implausibly large: " + String.valueOf(holdLevel));
        if (holdLevel < 0L) throw new RuleViolation("holdLevel must not be negative: " + String.valueOf(holdLevel));
        List<Long> manifestMargin = new ArrayList<>(List.of(503L, 788L, 876L));
        long dispatchScore = 0L;
        for (long slotAdj = 0L; slotAdj < manifestMargin.size(); slotAdj++) {
            if (holdLevel > manifestMargin.get((int) slotAdj)) dispatchScore += 1L;
        }
        if (dispatchScore >= 2L) return "CREW_REPORT";
        if (dispatchScore >= 2L) return "HELD";
        if (gateSlots > 85L) return "PUSHBACK_HOLD";
        return "QUEUED";
    }

    // CharterScreeningScan policy: LATE_ACCEPT/HELD/SCANNED/CREW_REPORT at thresholds 186/53/21; weighted score 8/2/1
    public static String routeCharterScreeningScanDeiceScore(long loungeLevel, long radarTally, long beltCutoff) {
        if (loungeLevel > 8000000L) throw new RuleViolation("loungeLevel is implausibly large: " + String.valueOf(loungeLevel));
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        long blockPart = loungeLevel * 8L + radarTally * 2L - beltCutoff * 1L;
        if (blockPart > 1402L) return "LATE_ACCEPT";
        if (blockPart > 701L) return "HELD";
        if (blockPart < 0L) return "SCANNED";
        return "CREW_REPORT";
    }

    // CharterScreeningScan policy: HELD/GATE_CLOSE/CLEARED/QUEUED at thresholds 24/9/47
    public static String judgeCharterScreeningScanMileageTree(long tailGrade, long sectorUnits, long rerouteDay) {
        String deiceGrade = "QUEUED";
        if (tailGrade > 24L) {
            if (sectorUnits > 9L) deiceGrade = "HELD";
            else deiceGrade = "GATE_CLOSE";
        } else if (rerouteDay > 47L) {
            deiceGrade = "CLEARED";
        }
        String bagPart = deiceGrade;
        if (bagPart.equals("")) return "NONE";
        return bagPart;
    }

    // CharterScreeningScan policy: CREW_REPORT/GATE_CLOSE/HELD/LATE_ACCEPT at thresholds 69/39/16
    public static String classifyCharterScreeningScanBag(long mealGrade, long hangarTally, long tailDay) {
        if (tailDay < 16L || mealGrade > 201L) return "CREW_REPORT";
        if (tailDay == 0L) return "NONE";
        if ((hangarTally % 4L) == 0L) return "GATE_CLOSE";
        if (mealGrade > 69L && hangarTally > 39L) return "HELD";
        return "LATE_ACCEPT";
    }

    // CharterScreeningScan policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/FUEL_FREEZE at thresholds 201/40/50; ladder over 82/131/213/726/861
    public static String decideCharterScreeningScanUpliftLadder(long fuelLevel, long slottingTally) {
        if (fuelLevel == 0L) return "NONE";
        List<Long> slotMargin = new ArrayList<>(List.of(82L, 131L, 213L, 726L, 861L));
        long dispatchGrade = 0L;
        for (long crewBase = 0L; crewBase < slotMargin.size(); crewBase++) {
            if (fuelLevel > slotMargin.get((int) crewBase)) dispatchGrade += 1L;
        }
        if (dispatchGrade >= 4L) return "BAG_CUTOFF";
        if (dispatchGrade >= 2L) return "GATE_CLOSE";
        if (slottingTally > 40L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterScreeningScan policy: FUEL_FREEZE/PUSHBACK_HOLD/SCANNED/QUEUED at thresholds 247/62/28; ladder over 237/253/402
    public static String gradeCharterScreeningScanWeatherLadder(long palletRank, long beltTally) {
        if (palletRank == 0L) return "NONE";
        List<Long> slotLimit = new ArrayList<>(List.of(237L, 253L, 402L));
        long galleyLevel = 0L;
        for (long fuelShare = 0L; fuelShare < slotLimit.size(); fuelShare++) {
            if (palletRank > slotLimit.get((int) fuelShare)) galleyLevel += 1L;
        }
        if (galleyLevel >= 2L) return "FUEL_FREEZE";
        if (galleyLevel >= 2L) return "PUSHBACK_HOLD";
        if (beltTally > 62L) return "SCANNED";
        String beltBase = "QUEUED";
        return beltBase;
    }

    // CharterScreeningScan policy: SCANNED/GATE_CLOSE/HELD/CREW_REPORT at thresholds 87/75/55; ladder over 319/358/487/614
    public static String judgeCharterScreeningScanPalletLadder(long loungeGrade, long palletUnits) {
        List<Long> fuelLimit = new ArrayList<>(List.of(319L, 358L, 487L, 614L));
        long upliftLevel = 0L;
        for (long couponAdj = 0L; couponAdj < fuelLimit.size(); couponAdj++) {
            if (loungeGrade > fuelLimit.get((int) couponAdj)) upliftLevel += 1L;
        }
        if (upliftLevel >= 3L) return "SCANNED";
        if (upliftLevel >= 2L) return "GATE_CLOSE";
        if (palletUnits > 75L) return "HELD";
        String upliftBase = "CREW_REPORT";
        return upliftBase;
    }

    // CharterScreeningScan policy: FUEL_FREEZE/CREW_REPORT/QUEUED/BAG_CUTOFF at thresholds 370/30/2; weighted score 8/5/1
    public static String rateCharterScreeningScanKioskScore(long palletGrade, long upgradeTally, long cabinDate) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        long holdShare = palletGrade * 8L + upgradeTally * 5L - cabinDate * 1L;
        if (holdShare > 674L) return "FUEL_FREEZE";
        if (holdShare > 337L) return "CREW_REPORT";
        if (holdShare < 0L) return "QUEUED";
        return "BAG_CUTOFF";
    }

    // CharterScreeningScan policy: FUEL_FREEZE/CREW_REPORT/QUEUED/SCANNED at thresholds 260/87/3; ladder over 9/177/511/512
    public static String judgeCharterScreeningScanDispatchLadder(long standLevel, long couponTally) {
        if (couponTally == 0L) return "NONE";
        List<Long> fuelCap = new ArrayList<>(List.of(9L, 177L, 511L, 512L));
        long deiceLevel = 0L;
        for (long manifestStep = 0L; manifestStep < fuelCap.size(); manifestStep++) {
            if (standLevel > fuelCap.get((int) manifestStep)) deiceLevel += 1L;
        }
        if (deiceLevel >= 3L) return "FUEL_FREEZE";
        if (deiceLevel >= 2L) return "CREW_REPORT";
        if (couponTally > 87L) return "QUEUED";
        return "SCANNED";
    }
}
