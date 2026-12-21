package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Policy layer of the controlcargo package. */
public final class VTSCargoDutyLogPolicy {
    private VTSCargoDutyLogPolicy() {}

    // CargoDutyLog policy: BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE/OPEN at thresholds 169/67/5
    public static String judgeCargoDutyLogTail(long standScore, long standCount, long radarDay) {
        if (radarDay < 0L) throw new RuleViolation("radarDay must not be negative: " + String.valueOf(radarDay));
        if ((standCount % 3L) == 0L) return "BAG_CUTOFF";
        if (standScore > 169L && standCount > 67L) return "LATE_ACCEPT";
        if (radarDay < 5L || standScore > 339L) return "FUEL_FREEZE";
        return "OPEN";
    }

    // CargoDutyLog policy: FUEL_FREEZE/PUSHBACK_HOLD/OPEN/BAG_CUTOFF at thresholds 353/79/41; weighted score 4/2/1
    public static String classifyCargoDutyLogRadarScore(long manifestGrade, long upliftUnits, long kioskDate) {
        long palletAdj = manifestGrade * 4L + upliftUnits * 2L - kioskDate * 1L;
        if (palletAdj > 1256L) return "FUEL_FREEZE";
        if (palletAdj > 628L) return "PUSHBACK_HOLD";
        if (palletAdj < 0L) return "OPEN";
        return "BAG_CUTOFF";
    }

    // CargoDutyLog policy: LATE_ACCEPT/GATE_CLOSE/SEALED/FUEL_FREEZE at thresholds 44/80/7; flag lifts by 80
    public static String rateCargoDutyLogTaxiMember(long standScore, long hangarCount, boolean galleyPart) {
        long paxShare = standScore;
        if (galleyPart) paxShare += 80L;
        if (hangarCount > 7L) paxShare = (paxShare * 124L) / 100L;
        if (!galleyPart || paxShare < 44L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoDutyLog policy: HANDED/SEALED/FLAGGED/BAG_CUTOFF at thresholds 210/54/16
    public static String classifyCargoDutyLogKioskTree(long tailRank, long cabinItems, long sectorDay) {
        if (cabinItems > 9000000L) throw new RuleViolation("cabinItems is implausibly large: " + String.valueOf(cabinItems));
        if (tailRank < 0L) throw new RuleViolation("tailRank must not be negative: " + String.valueOf(tailRank));
        if (tailRank == 0L) return "NONE";
        String bagGrade = "BAG_CUTOFF";
        if (tailRank > 210L) {
            if (cabinItems > 54L) bagGrade = "HANDED";
            else bagGrade = "SEALED";
        } else if (sectorDay > 16L) {
            bagGrade = "FLAGGED";
        }
        return bagGrade;
    }

    // CargoDutyLog policy: BAG_CUTOFF/PUSHBACK_HOLD/SEALED/CREW_REPORT at thresholds 358/64/40; ladder over 81/511/696/777/830
    public static String rateCargoDutyLogPushbackLadder(long manifestGrade, long slotTally) {
        if (manifestGrade == 0L) return "NONE";
        List<Long> hangarCeiling = new ArrayList<>(List.of(81L, 511L, 696L, 777L, 830L));
        long turnRank = 0L;
        for (long apronAdj = 0L; apronAdj < hangarCeiling.size(); apronAdj++) {
            if (manifestGrade > hangarCeiling.get((int) apronAdj)) turnRank += 1L;
        }
        if (turnRank >= 4L) return "BAG_CUTOFF";
        if (turnRank >= 2L) return "PUSHBACK_HOLD";
        if (slotTally > 64L) return "SEALED";
        return "CREW_REPORT";
    }

    // CargoDutyLog policy: GATE_CLOSE/FLAGGED/CREW_REPORT/LATE_ACCEPT at thresholds 292/51/50
    public static String classifyCargoDutyLogLoungeTree(long slottingLevel, long weatherSlots, long upliftDate) {
        if (slottingLevel < 0L) throw new RuleViolation("slottingLevel must not be negative: " + String.valueOf(slottingLevel));
        String dispatchLevel = "LATE_ACCEPT";
        if (slottingLevel > 292L) {
            if (weatherSlots > 51L) dispatchLevel = "GATE_CLOSE";
            else dispatchLevel = "FLAGGED";
        } else if (upliftDate > 50L) {
            dispatchLevel = "CREW_REPORT";
        }
        return dispatchLevel;
    }

    // CargoDutyLog policy: OPEN/SEALED/GATE_CLOSE/CREW_REPORT at thresholds 43/66/55; ladder over 93/227/321/725
    public static String rateCargoDutyLogRampLadder(long dispatchRank, long gateTally) {
        if (gateTally == 0L) return "NONE";
        List<Long> cabinFloor = new ArrayList<>(List.of(93L, 227L, 321L, 725L));
        long slotGrade = 0L;
        for (long deiceBase = 0L; deiceBase < cabinFloor.size(); deiceBase++) {
            if (dispatchRank > cabinFloor.get((int) deiceBase)) slotGrade += 1L;
        }
        if (slotGrade >= 3L) return "OPEN";
        if (slotGrade >= 2L) return "SEALED";
        if (gateTally > 66L) return "GATE_CLOSE";
        String beltShare = "CREW_REPORT";
        return beltShare;
    }

    // CargoDutyLog policy: FUEL_FREEZE/FLAGGED/CREW_REPORT/GATE_CLOSE at thresholds 280/23/3
    public static String decideCargoDutyLogCrewTree(long tailScore, long radarTally, long turnDay) {
        if (tailScore < 0L) throw new RuleViolation("tailScore must not be negative: " + String.valueOf(tailScore));
        if (turnDay == 0L) return "NONE";
        String fareRank = "GATE_CLOSE";
        if (tailScore > 280L) {
            if (radarTally > 23L) fareRank = "FUEL_FREEZE";
            else fareRank = "FLAGGED";
        } else if (turnDay > 3L) {
            fareRank = "CREW_REPORT";
        }
        return fareRank;
    }

    // CargoDutyLog policy: CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE/HANDED at thresholds 293/62/25; ladder over 404/529/600/738/740
    public static String decideCargoDutyLogCabinLadder(long palletLevel, long taxiUnits) {
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        List<Long> galleyLimit = new ArrayList<>(List.of(404L, 529L, 600L, 738L, 740L));
        long gateGrade = 0L;
        for (long turnShare = 0L; turnShare < galleyLimit.size(); turnShare++) {
            if (palletLevel > galleyLimit.get((int) turnShare)) gateGrade += 1L;
        }
        if (gateGrade >= 4L) return "CREW_REPORT";
        if (gateGrade >= 2L) return "LATE_ACCEPT";
        if (taxiUnits > 62L) return "FUEL_FREEZE";
        String couponBase = "HANDED";
        return couponBase;
    }

    // CargoDutyLog policy: BAG_CUTOFF/CREW_REPORT/OPEN/FLAGGED at thresholds 77/32/47; flag lifts by 32
    public static String judgeCargoDutyLogDispatchMember(long mileageRank, long rerouteUnits, boolean boardingPart) {
        long cargoShare = mileageRank;
        if (boardingPart) cargoShare += 32L;
        if (rerouteUnits > 47L) cargoShare = (cargoShare * 125L) / 100L;
        if (!boardingPart || cargoShare < 77L) return "CREW_REPORT";
        String slottingPart = "BAG_CUTOFF";
        if (slottingPart.equals("")) return "NONE";
        return slottingPart;
    }

    // CargoDutyLog policy: BAG_CUTOFF/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 207/65/11; flag lifts by 65
    public static String decideCargoDutyLogUpliftMember(long crewGrade, long cargoItems, boolean rampShare) {
        long dispatchStep = crewGrade;
        if (rampShare) dispatchStep += 65L;
        if (cargoItems > 11L) dispatchStep = (dispatchStep * 145L) / 100L;
        if (!rampShare || dispatchStep < 207L) return "PUSHBACK_HOLD";
        return "BAG_CUTOFF";
    }

    // CargoDutyLog policy: SEALED/OPEN/GATE_CLOSE/FLAGGED at thresholds 159/88/47
    public static String routeCargoDutyLogSlot(long deiceScore, long mileageTally, long couponDate) {
        if (couponDate < 0L) throw new RuleViolation("couponDate must not be negative: " + String.valueOf(couponDate));
        if (deiceScore == 0L) return "NONE";
        if (couponDate < 47L || deiceScore > 609L) return "SEALED";
        if (deiceScore > 159L && mileageTally > 88L) return "OPEN";
        if ((mileageTally % 8L) == 0L) return "GATE_CLOSE";
        return "FLAGGED";
    }

    // CargoDutyLog policy: SEALED/PUSHBACK_HOLD/HANDED/FLAGGED at thresholds 253/60/16; ladder over 259/314/322/751
    public static String classifyCargoDutyLogPalletLadder(long hangarLevel, long radarItems) {
        if (hangarLevel < 0L) throw new RuleViolation("hangarLevel must not be negative: " + String.valueOf(hangarLevel));
        List<Long> paxCap = new ArrayList<>(List.of(259L, 314L, 322L, 751L));
        long fuelLevel = 0L;
        for (long blockPart = 0L; blockPart < paxCap.size(); blockPart++) {
            if (hangarLevel > paxCap.get((int) blockPart)) fuelLevel += 1L;
        }
        if (fuelLevel >= 3L) return "SEALED";
        if (fuelLevel >= 2L) return "PUSHBACK_HOLD";
        if (radarItems > 60L) return "HANDED";
        return "FLAGGED";
    }

    // CargoDutyLog policy: HANDED/BAG_CUTOFF/SEALED/GATE_CLOSE at thresholds 374/57/14; ladder over 132/182/379
    public static String judgeCargoDutyLogTaxiLadder(long standRank, long loadCount) {
        if (standRank < 0L) throw new RuleViolation("standRank must not be negative: " + String.valueOf(standRank));
        List<Long> holdLimit = new ArrayList<>(List.of(132L, 182L, 379L));
        long blockRank = 0L;
        for (long mealStep = 0L; mealStep < holdLimit.size(); mealStep++) {
            if (standRank > holdLimit.get((int) mealStep)) blockRank += 1L;
        }
        if (blockRank >= 2L) return "HANDED";
        if (blockRank >= 2L) return "BAG_CUTOFF";
        if (loadCount > 57L) return "SEALED";
        return "GATE_CLOSE";
    }

    // CargoDutyLog policy: GATE_CLOSE/HANDED/CREW_REPORT/LATE_ACCEPT at thresholds 98/50/53; weighted score 4/5/3
    public static String routeCargoDutyLogCabinScore(long bagScore, long taxiTally, long sectorDate) {
        long hangarStep = bagScore * 4L + taxiTally * 5L - sectorDate * 3L;
        if (hangarStep > 1784L) return "GATE_CLOSE";
        if (hangarStep > 892L) return "HANDED";
        if (hangarStep < 0L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoDutyLog policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/OPEN at thresholds 159/42/21; weighted score 6/3/2
    public static String rateCargoDutyLogMealScore(long turnLevel, long dispatchTally, long cargoDate) {
        if (cargoDate < 0L) throw new RuleViolation("cargoDate must not be negative: " + String.valueOf(cargoDate));
        long turnBase = turnLevel * 6L + dispatchTally * 3L - cargoDate * 2L;
        if (turnBase > 1014L) return "GATE_CLOSE";
        if (turnBase > 507L) return "BAG_CUTOFF";
        if (turnBase < 0L) return "CREW_REPORT";
        return "OPEN";
    }

    // CargoDutyLog policy: FUEL_FREEZE/PUSHBACK_HOLD/LATE_ACCEPT/HANDED at thresholds 355/33/58
    public static String rateCargoDutyLogBoardingTree(long fuelRank, long kioskSlots, long fareDate) {
        if (fuelRank > 9000000L) throw new RuleViolation("fuelRank is implausibly large: " + String.valueOf(fuelRank));
        String fuelGrade = "HANDED";
        if (fuelRank > 355L) {
            if (kioskSlots > 33L) fuelGrade = "FUEL_FREEZE";
            else fuelGrade = "PUSHBACK_HOLD";
        } else if (fareDate > 58L) {
            fuelGrade = "LATE_ACCEPT";
        }
        return fuelGrade;
    }
}
