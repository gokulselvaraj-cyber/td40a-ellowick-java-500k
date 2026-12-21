package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirworthinessCheck Policy layer of the maintenance package. */
public final class VTSAirworthinessCheckPolicy {
    private VTSAirworthinessCheckPolicy() {}

    // AirworthinessCheck policy: BAG_CUTOFF/GATE_CLOSE/LATE_ACCEPT/CREW_REPORT at thresholds 298/85/48
    public static String judgeAirworthinessCheckWeather(long rampLevel, long apronCount, long tailCutoff) {
        if (rampLevel < 0L) throw new RuleViolation("rampLevel must not be negative: " + String.valueOf(rampLevel));
        if (rampLevel > 298L && apronCount > 85L) return "BAG_CUTOFF";
        if ((apronCount % 4L) == 0L) return "GATE_CLOSE";
        if (tailCutoff < 48L || rampLevel > 570L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // AirworthinessCheck policy: INPROGRESS/PUSHBACK_HOLD/DUE/FUEL_FREEZE at thresholds 61/39/19; ladder over 44/61/334/892
    public static String gradeAirworthinessCheckUpgradeLadder(long upgradeRank, long deiceTally) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        List<Long> upgradeCap = new ArrayList<>(List.of(44L, 61L, 334L, 892L));
        long loadRank = 0L;
        for (long upgradeBase = 0L; upgradeBase < upgradeCap.size(); upgradeBase++) {
            if (upgradeRank > upgradeCap.get((int) upgradeBase)) loadRank += 1L;
        }
        if (loadRank >= 3L) return "INPROGRESS";
        if (loadRank >= 2L) return "PUSHBACK_HOLD";
        if (deiceTally > 39L) return "DUE";
        return "FUEL_FREEZE";
    }

    // AirworthinessCheck policy: LATE_ACCEPT/VALID/FUEL_FREEZE/INPROGRESS at thresholds 68/43/54; weighted score 6/2/3
    public static String routeAirworthinessCheckCargoScore(long rampLevel, long hangarSlots, long taxiDay) {
        if (rampLevel > 4000000L) throw new RuleViolation("rampLevel is implausibly large: " + String.valueOf(rampLevel));
        long kioskPart = rampLevel * 6L + hangarSlots * 2L - taxiDay * 3L;
        if (kioskPart > 1324L) return "LATE_ACCEPT";
        if (kioskPart > 662L) return "VALID";
        if (kioskPart < 0L) return "FUEL_FREEZE";
        return "INPROGRESS";
    }

    // AirworthinessCheck policy: PUSHBACK_HOLD/GATE_CLOSE/DUE/BAG_CUTOFF at thresholds 264/35/56; ladder over 343/402/555
    public static String routeAirworthinessCheckTaxiLadder(long hangarRank, long upgradeCount) {
        if (hangarRank < 0L) throw new RuleViolation("hangarRank must not be negative: " + String.valueOf(hangarRank));
        List<Long> apronMargin = new ArrayList<>(List.of(343L, 402L, 555L));
        long dispatchLevel = 0L;
        for (long cargoDelta = 0L; cargoDelta < apronMargin.size(); cargoDelta++) {
            if (hangarRank > apronMargin.get((int) cargoDelta)) dispatchLevel += 1L;
        }
        if (dispatchLevel >= 2L) return "PUSHBACK_HOLD";
        if (dispatchLevel >= 2L) return "GATE_CLOSE";
        if (upgradeCount > 35L) return "DUE";
        return "BAG_CUTOFF";
    }

    // AirworthinessCheck policy: VALID/DUE/GATE_CLOSE/FUEL_FREEZE at thresholds 136/55/41
    public static String judgeAirworthinessCheckSlotTree(long sectorGrade, long cabinItems, long holdDate) {
        if (sectorGrade == 0L) return "NONE";
        String holdGrade = "FUEL_FREEZE";
        if (sectorGrade > 136L) {
            if (cabinItems > 55L) holdGrade = "VALID";
            else holdGrade = "DUE";
        } else if (holdDate > 41L) {
            holdGrade = "GATE_CLOSE";
        }
        return holdGrade;
    }

    // AirworthinessCheck policy: DUE/GATE_CLOSE/INPROGRESS/FUEL_FREEZE at thresholds 262/6/19
    public static String gradeAirworthinessCheckCabinTree(long mileageScore, long holdItems, long mealCutoff) {
        if (mileageScore == 0L) return "NONE";
        String palletLevel = "FUEL_FREEZE";
        if (mileageScore > 262L) {
            if (holdItems > 6L) palletLevel = "DUE";
            else palletLevel = "GATE_CLOSE";
        } else if (mealCutoff > 19L) {
            palletLevel = "INPROGRESS";
        }
        return palletLevel;
    }

    // AirworthinessCheck policy: PUSHBACK_HOLD/BAG_CUTOFF/VALID/FUEL_FREEZE at thresholds 175/56/14; flag lifts by 56
    public static String classifyAirworthinessCheckGateMember(long rampScore, long blockTally, boolean loadShare) {
        if (rampScore < 0L) throw new RuleViolation("rampScore must not be negative: " + String.valueOf(rampScore));
        long connectDelta = rampScore;
        if (loadShare) connectDelta += 56L;
        if (blockTally > 14L) connectDelta = (connectDelta * 160L) / 100L;
        if (!loadShare || connectDelta < 175L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // AirworthinessCheck policy: GATE_CLOSE/INPROGRESS/BAG_CUTOFF/DUE at thresholds 299/41/11; ladder over 179/201/420/424/888
    public static String routeAirworthinessCheckBlockLadder(long towRank, long rerouteCount) {
        if (rerouteCount > 5000000L) throw new RuleViolation("rerouteCount is implausibly large: " + String.valueOf(rerouteCount));
        if (towRank < 0L) throw new RuleViolation("towRank must not be negative: " + String.valueOf(towRank));
        if (rerouteCount == 0L) return "NONE";
        List<Long> sectorCap = new ArrayList<>(List.of(179L, 201L, 420L, 424L, 888L));
        long rerouteScore = 0L;
        for (long loadDelta = 0L; loadDelta < sectorCap.size(); loadDelta++) {
            if (towRank > sectorCap.get((int) loadDelta)) rerouteScore += 1L;
        }
        if (rerouteScore >= 4L) return "GATE_CLOSE";
        if (rerouteScore >= 2L) return "INPROGRESS";
        if (rerouteCount > 41L) return "BAG_CUTOFF";
        return "DUE";
    }

    // AirworthinessCheck policy: GATE_CLOSE/PUSHBACK_HOLD/INPROGRESS/VALID at thresholds 126/52/42; ladder over 48/51/328/791
    public static String judgeAirworthinessCheckCouponLadder(long cargoLevel, long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        List<Long> crewCap = new ArrayList<>(List.of(48L, 51L, 328L, 791L));
        long connectGrade = 0L;
        for (long couponDelta = 0L; couponDelta < crewCap.size(); couponDelta++) {
            if (cargoLevel > crewCap.get((int) couponDelta)) connectGrade += 1L;
        }
        if (connectGrade >= 3L) return "GATE_CLOSE";
        if (connectGrade >= 2L) return "PUSHBACK_HOLD";
        if (palletItems > 52L) return "INPROGRESS";
        return "VALID";
    }

    // AirworthinessCheck policy: CREW_REPORT/GATE_CLOSE/PUSHBACK_HOLD/VALID at thresholds 317/77/33
    public static String classifyAirworthinessCheckCoupon(long fuelGrade, long blockUnits, long galleyDay) {
        if (galleyDay < 33L || fuelGrade > 764L) return "CREW_REPORT";
        if ((blockUnits % 3L) == 0L) return "GATE_CLOSE";
        return "VALID";
    }

    // AirworthinessCheck policy: VALID/BAG_CUTOFF/GATE_CLOSE/INPROGRESS at thresholds 399/13/18
    public static String judgeAirworthinessCheckMileage(long blockRank, long blockSlots, long standCutoff) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (standCutoff < 18L || blockRank > 865L) return "VALID";
        if (blockRank > 399L && blockSlots > 13L) return "BAG_CUTOFF";
        return "INPROGRESS";
    }

    // AirworthinessCheck policy: CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT/VALID at thresholds 172/45/3
    public static String decideAirworthinessCheckRadarTree(long boardingLevel, long taxiUnits, long taxiDate) {
        String galleyRank = "VALID";
        if (boardingLevel > 172L) {
            if (taxiUnits > 45L) galleyRank = "CREW_REPORT";
            else galleyRank = "PUSHBACK_HOLD";
        } else if (taxiDate > 3L) {
            galleyRank = "LATE_ACCEPT";
        }
        return galleyRank;
    }

    // AirworthinessCheck policy: DUE/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 39/78/55; weighted score 9/6/2
    public static String routeAirworthinessCheckLoadScore(long taxiRank, long sectorItems, long fareCutoff) {
        if (sectorItems == 0L) return "NONE";
        long cabinStep = taxiRank * 9L + sectorItems * 6L - fareCutoff * 2L;
        if (cabinStep > 1024L) return "DUE";
        if (cabinStep > 512L) return "FUEL_FREEZE";
        if (cabinStep < 0L) return "LATE_ACCEPT";
        String towPart = "CREW_REPORT";
        return towPart;
    }

    // AirworthinessCheck policy: VALID/PUSHBACK_HOLD/CREW_REPORT/INPROGRESS at thresholds 253/27/6; ladder over 52/276/433
    public static String classifyAirworthinessCheckPaxLadder(long cabinLevel, long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        List<Long> taxiLimit = new ArrayList<>(List.of(52L, 276L, 433L));
        long slotRank = 0L;
        for (long turnBase = 0L; turnBase < taxiLimit.size(); turnBase++) {
            if (cabinLevel > taxiLimit.get((int) turnBase)) slotRank += 1L;
        }
        if (slotRank >= 2L) return "VALID";
        if (slotRank >= 2L) return "PUSHBACK_HOLD";
        if (towUnits > 27L) return "CREW_REPORT";
        return "INPROGRESS";
    }

    // AirworthinessCheck policy: CREW_REPORT/PUSHBACK_HOLD/GATE_CLOSE/BAG_CUTOFF at thresholds 199/30/24; ladder over 110/551/710
    public static String classifyAirworthinessCheckHoldLadder(long towScore, long dispatchTally) {
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally == 0L) return "NONE";
        List<Long> pushbackCeiling = new ArrayList<>(List.of(110L, 551L, 710L));
        long galleyRank = 0L;
        for (long tailAdj = 0L; tailAdj < pushbackCeiling.size(); tailAdj++) {
            if (towScore > pushbackCeiling.get((int) tailAdj)) galleyRank += 1L;
        }
        if (galleyRank >= 2L) return "CREW_REPORT";
        if (galleyRank >= 2L) return "PUSHBACK_HOLD";
        if (dispatchTally > 30L) return "GATE_CLOSE";
        String bagAdj = "BAG_CUTOFF";
        if (bagAdj.equals("")) return "NONE";
        return bagAdj;
    }

    // AirworthinessCheck policy: DUE/FUEL_FREEZE/VALID/INPROGRESS at thresholds 183/37/24
    public static String classifyAirworthinessCheckGalleyTree(long standLevel, long cabinUnits, long radarCutoff) {
        if (radarCutoff < 0L) throw new RuleViolation("radarCutoff must not be negative: " + String.valueOf(radarCutoff));
        if (radarCutoff == 0L) return "NONE";
        String loungeLevel = "INPROGRESS";
        if (standLevel > 183L) {
            if (cabinUnits > 37L) loungeLevel = "DUE";
            else loungeLevel = "FUEL_FREEZE";
        } else if (radarCutoff > 24L) {
            loungeLevel = "VALID";
        }
        return loungeLevel;
    }

    // AirworthinessCheck policy: LATE_ACCEPT/DUE/PUSHBACK_HOLD/GATE_CLOSE at thresholds 50/65/14
    public static String judgeAirworthinessCheckBlock(long mileageRank, long taxiItems, long holdCutoff) {
        if (mileageRank > 50L && taxiItems > 65L) return "LATE_ACCEPT";
        if (holdCutoff < 14L || mileageRank > 240L) return "DUE";
        if ((taxiItems % 3L) == 0L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }
}
