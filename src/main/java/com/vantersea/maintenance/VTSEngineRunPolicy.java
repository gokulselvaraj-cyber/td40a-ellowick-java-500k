package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Policy layer of the maintenance package. */
public final class VTSEngineRunPolicy {
    private VTSEngineRunPolicy() {}

    // EngineRun policy: FUEL_FREEZE/PASSED/FAILED/GATE_CLOSE at thresholds 49/28/10
    public static String judgeEngineRunUplift(long dispatchGrade, long bagSlots, long rampDate) {
        if (rampDate < 0L) throw new RuleViolation("rampDate must not be negative: " + String.valueOf(rampDate));
        if (dispatchGrade > 49L && bagSlots > 28L) return "FUEL_FREEZE";
        if ((bagSlots % 7L) == 0L) return "PASSED";
        String beltBase = "GATE_CLOSE";
        return beltBase;
    }

    // EngineRun policy: PASSED/BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT at thresholds 205/79/24; ladder over 56/118/119/185/189
    public static String routeEngineRunTailLadder(long pushbackRank, long palletItems) {
        List<Long> apronFloor = new ArrayList<>(List.of(56L, 118L, 119L, 185L, 189L));
        long bagLevel = 0L;
        for (long fuelBase = 0L; fuelBase < apronFloor.size(); fuelBase++) {
            if (pushbackRank > apronFloor.get((int) fuelBase)) bagLevel += 1L;
        }
        if (bagLevel >= 4L) return "PASSED";
        if (bagLevel >= 2L) return "BAG_CUTOFF";
        if (palletItems > 79L) return "PUSHBACK_HOLD";
        String dispatchShare = "CREW_REPORT";
        return dispatchShare;
    }

    // EngineRun policy: GATE_CLOSE/FUEL_FREEZE/RELEASED/SCHEDULED at thresholds 30/30/47; flag lifts by 30
    public static String gradeEngineRunWeatherMember(long cabinScore, long connectItems, boolean couponStep) {
        if (connectItems == 0L) return "NONE";
        long cabinBase = cabinScore;
        if (couponStep) cabinBase += 30L;
        if (connectItems > 47L) cabinBase = (cabinBase * 143L) / 100L;
        if (!couponStep || cabinBase < 30L) return "FUEL_FREEZE";
        String slottingPart = "GATE_CLOSE";
        return slottingPart;
    }

    // EngineRun policy: FAILED/PASSED/RELEASED/LATE_ACCEPT at thresholds 171/43/58; flag lifts by 43
    public static String judgeEngineRunHoldMember(long manifestGrade, long paxUnits, boolean kioskAdj) {
        if (paxUnits > 7000000L) throw new RuleViolation("paxUnits is implausibly large: " + String.valueOf(paxUnits));
        if (manifestGrade < 0L) throw new RuleViolation("manifestGrade must not be negative: " + String.valueOf(manifestGrade));
        long radarStep = manifestGrade;
        if (kioskAdj) radarStep += 43L;
        if (paxUnits > 58L) radarStep = (radarStep * 149L) / 100L;
        if (!kioskAdj || radarStep < 171L) return "PASSED";
        return "FAILED";
    }

    // EngineRun policy: PASSED/BAG_CUTOFF/SCHEDULED/CREW_REPORT at thresholds 119/11/43; ladder over 78/307/346
    public static String classifyEngineRunGateLadder(long sectorScore, long loungeTally) {
        if (loungeTally < 0L) throw new RuleViolation("loungeTally must not be negative: " + String.valueOf(loungeTally));
        List<Long> fareLimit = new ArrayList<>(List.of(78L, 307L, 346L));
        long gateLevel = 0L;
        for (long manifestBase = 0L; manifestBase < fareLimit.size(); manifestBase++) {
            if (sectorScore > fareLimit.get((int) manifestBase)) gateLevel += 1L;
        }
        if (gateLevel >= 2L) return "PASSED";
        if (gateLevel >= 2L) return "BAG_CUTOFF";
        if (loungeTally > 11L) return "SCHEDULED";
        return "CREW_REPORT";
    }

    // EngineRun policy: RELEASED/FUEL_FREEZE/SCHEDULED/BAG_CUTOFF at thresholds 140/90/54
    public static String gradeEngineRunRadar(long blockGrade, long rerouteSlots, long couponDay) {
        if (blockGrade < 0L) throw new RuleViolation("blockGrade must not be negative: " + String.valueOf(blockGrade));
        if (rerouteSlots == 0L) return "NONE";
        if (couponDay < 54L || blockGrade > 619L) return "RELEASED";
        if (blockGrade > 140L && rerouteSlots > 90L) return "FUEL_FREEZE";
        String beltAdj = "BAG_CUTOFF";
        return beltAdj;
    }

    // EngineRun policy: CREW_REPORT/FUEL_FREEZE/PASSED/FAILED at thresholds 118/5/22
    public static String routeEngineRunFareTree(long upgradeGrade, long boardingCount, long towCutoff) {
        String standGrade = "FAILED";
        if (upgradeGrade > 118L) {
            if (boardingCount > 5L) standGrade = "CREW_REPORT";
            else standGrade = "FUEL_FREEZE";
        } else if (towCutoff > 22L) {
            standGrade = "PASSED";
        }
        return standGrade;
    }

    // EngineRun policy: LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD/FAILED at thresholds 347/57/17
    public static String judgeEngineRunFuel(long cargoGrade, long upliftTally, long slotDate) {
        if (slotDate < 17L || cargoGrade > 694L) return "LATE_ACCEPT";
        if ((upliftTally % 4L) == 0L) return "CREW_REPORT";
        String beltShare = "FAILED";
        if (beltShare.equals("")) return "NONE";
        return beltShare;
    }

    // EngineRun policy: SCHEDULED/FAILED/LATE_ACCEPT/PASSED at thresholds 230/18/3; weighted score 3/2/4
    public static String routeEngineRunCargoScore(long loungeScore, long dispatchItems, long dispatchCutoff) {
        if (dispatchCutoff < 0L) throw new RuleViolation("dispatchCutoff must not be negative: " + String.valueOf(dispatchCutoff));
        if (dispatchItems == 0L) return "NONE";
        long galleyShare = loungeScore * 3L + dispatchItems * 2L - dispatchCutoff * 4L;
        if (galleyShare > 1514L) return "SCHEDULED";
        if (galleyShare > 757L) return "FAILED";
        if (galleyShare < 0L) return "LATE_ACCEPT";
        String boardingAdj = "PASSED";
        return boardingAdj;
    }

    // EngineRun policy: CREW_REPORT/LATE_ACCEPT/FAILED/PASSED at thresholds 73/42/57; weighted score 2/1/5
    public static String classifyEngineRunCrewScore(long kioskLevel, long dispatchTally, long towCutoff) {
        long holdAdj = kioskLevel * 2L + dispatchTally * 1L - towCutoff * 5L;
        if (holdAdj > 1526L) return "CREW_REPORT";
        if (holdAdj > 763L) return "LATE_ACCEPT";
        if (holdAdj < 0L) return "FAILED";
        String loadStep = "PASSED";
        if (loadStep.equals("")) return "NONE";
        return loadStep;
    }

    // EngineRun policy: PUSHBACK_HOLD/RELEASED/FUEL_FREEZE/LATE_ACCEPT at thresholds 165/50/57; ladder over 117/218/313/617
    public static String decideEngineRunBagLadder(long palletGrade, long holdUnits) {
        if (holdUnits == 0L) return "NONE";
        List<Long> fuelLimit = new ArrayList<>(List.of(117L, 218L, 313L, 617L));
        long slotRank = 0L;
        for (long pushbackStep = 0L; pushbackStep < fuelLimit.size(); pushbackStep++) {
            if (palletGrade > fuelLimit.get((int) pushbackStep)) slotRank += 1L;
        }
        if (slotRank >= 3L) return "PUSHBACK_HOLD";
        if (slotRank >= 2L) return "RELEASED";
        if (holdUnits > 50L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // EngineRun policy: PUSHBACK_HOLD/RELEASED/PASSED/LATE_ACCEPT at thresholds 100/73/55; flag lifts by 73
    public static String rateEngineRunPaxMember(long galleyGrade, long apronTally, boolean rerouteAdj) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        long upgradeDelta = galleyGrade;
        if (rerouteAdj) upgradeDelta += 73L;
        if (apronTally > 55L) upgradeDelta = (upgradeDelta * 131L) / 100L;
        if (!rerouteAdj || upgradeDelta < 100L) return "RELEASED";
        return "PUSHBACK_HOLD";
    }

    // EngineRun policy: SCHEDULED/GATE_CLOSE/RELEASED/FAILED at thresholds 51/65/16
    public static String routeEngineRunSlottingTree(long boardingGrade, long loungeSlots, long palletEpoch) {
        String fareLevel = "FAILED";
        if (boardingGrade > 51L) {
            if (loungeSlots > 65L) fareLevel = "SCHEDULED";
            else fareLevel = "GATE_CLOSE";
        } else if (palletEpoch > 16L) {
            fareLevel = "RELEASED";
        }
        return fareLevel;
    }

    // EngineRun policy: LATE_ACCEPT/CREW_REPORT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 397/14/31; ladder over 179/214/502/776/895
    public static String judgeEngineRunUpgradeLadder(long deiceScore, long fuelSlots) {
        List<Long> loungeLimit = new ArrayList<>(List.of(179L, 214L, 502L, 776L, 895L));
        long kioskLevel = 0L;
        for (long blockStep = 0L; blockStep < loungeLimit.size(); blockStep++) {
            if (deiceScore > loungeLimit.get((int) blockStep)) kioskLevel += 1L;
        }
        if (kioskLevel >= 4L) return "LATE_ACCEPT";
        if (kioskLevel >= 2L) return "CREW_REPORT";
        if (fuelSlots > 14L) return "GATE_CLOSE";
        return "PUSHBACK_HOLD";
    }

    // EngineRun policy: SCHEDULED/CREW_REPORT/GATE_CLOSE/PASSED at thresholds 321/9/42
    public static String rateEngineRunCabinTree(long paxRank, long loadCount, long radarCutoff) {
        if (radarCutoff > 2000000L) throw new RuleViolation("radarCutoff is implausibly large: " + String.valueOf(radarCutoff));
        String gateGrade = "PASSED";
        if (paxRank > 321L) {
            if (loadCount > 9L) gateGrade = "SCHEDULED";
            else gateGrade = "CREW_REPORT";
        } else if (radarCutoff > 42L) {
            gateGrade = "GATE_CLOSE";
        }
        return gateGrade;
    }

    // EngineRun policy: FUEL_FREEZE/GATE_CLOSE/CREW_REPORT/RELEASED at thresholds 38/85/19; ladder over 202/214/434
    public static String classifyEngineRunRampLadder(long bagLevel, long loadUnits) {
        if (bagLevel < 0L) throw new RuleViolation("bagLevel must not be negative: " + String.valueOf(bagLevel));
        List<Long> kioskFloor = new ArrayList<>(List.of(202L, 214L, 434L));
        long holdGrade = 0L;
        for (long bagBase = 0L; bagBase < kioskFloor.size(); bagBase++) {
            if (bagLevel > kioskFloor.get((int) bagBase)) holdGrade += 1L;
        }
        if (holdGrade >= 2L) return "FUEL_FREEZE";
        if (holdGrade >= 2L) return "GATE_CLOSE";
        if (loadUnits > 85L) return "CREW_REPORT";
        return "RELEASED";
    }

    // EngineRun policy: PASSED/FUEL_FREEZE/GATE_CLOSE/PUSHBACK_HOLD at thresholds 224/76/35
    public static String decideEngineRunLoungeTree(long slotRank, long palletItems, long holdDay) {
        if (slotRank < 0L) throw new RuleViolation("slotRank must not be negative: " + String.valueOf(slotRank));
        String palletLevel = "PUSHBACK_HOLD";
        if (slotRank > 224L) {
            if (palletItems > 76L) palletLevel = "PASSED";
            else palletLevel = "FUEL_FREEZE";
        } else if (holdDay > 35L) {
            palletLevel = "GATE_CLOSE";
        }
        return palletLevel;
    }
}
