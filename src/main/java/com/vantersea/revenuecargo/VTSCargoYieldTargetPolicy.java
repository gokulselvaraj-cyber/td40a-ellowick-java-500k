package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Policy layer of the revenuecargo package. */
public final class VTSCargoYieldTargetPolicy {
    private VTSCargoYieldTargetPolicy() {}

    // CargoYieldTarget policy: BAG_CUTOFF/MONITORED/FUEL_FREEZE/LATE_ACCEPT at thresholds 297/68/43; weighted score 7/6/2
    public static String classifyCargoYieldTargetRerouteScore(long turnLevel, long upliftTally, long fuelDay) {
        long paxAdj = turnLevel * 7L + upliftTally * 6L - fuelDay * 2L;
        if (paxAdj > 1580L) return "BAG_CUTOFF";
        if (paxAdj > 790L) return "MONITORED";
        if (paxAdj < 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoYieldTarget policy: BAG_CUTOFF/FUEL_FREEZE/MONITORED/PUSHBACK_HOLD at thresholds 200/79/44; weighted score 2/2/5
    public static String judgeCargoYieldTargetUpliftScore(long slotScore, long paxItems, long couponDay) {
        long deiceAdj = slotScore * 2L + paxItems * 2L - couponDay * 5L;
        if (deiceAdj > 1412L) return "BAG_CUTOFF";
        if (deiceAdj > 706L) return "FUEL_FREEZE";
        if (deiceAdj < 0L) return "MONITORED";
        String radarBase = "PUSHBACK_HOLD";
        if (radarBase.equals("")) return "NONE";
        return radarBase;
    }

    // CargoYieldTarget policy: MONITORED/GATE_CLOSE/CREW_REPORT/SET at thresholds 334/36/25
    public static String routeCargoYieldTargetPax(long connectGrade, long connectItems, long loungeCutoff) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (loungeCutoff < 25L || connectGrade > 664L) return "MONITORED";
        if (connectGrade > 334L && connectItems > 36L) return "GATE_CLOSE";
        if ((connectItems % 6L) == 0L) return "CREW_REPORT";
        return "SET";
    }

    // CargoYieldTarget policy: GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF/CREW_REPORT at thresholds 270/45/7; ladder over 81/491/744
    public static String routeCargoYieldTargetPaxLadder(long loungeRank, long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        List<Long> tailMargin = new ArrayList<>(List.of(81L, 491L, 744L));
        long blockRank = 0L;
        for (long crewAdj = 0L; crewAdj < tailMargin.size(); crewAdj++) {
            if (loungeRank > tailMargin.get((int) crewAdj)) blockRank += 1L;
        }
        if (blockRank >= 2L) return "GATE_CLOSE";
        if (blockRank >= 2L) return "LATE_ACCEPT";
        if (beltCount > 45L) return "BAG_CUTOFF";
        return "CREW_REPORT";
    }

    // CargoYieldTarget policy: MONITORED/SET/GATE_CLOSE/PUSHBACK_HOLD at thresholds 258/13/42
    public static String classifyCargoYieldTargetConnectTree(long slottingLevel, long holdTally, long loungeDay) {
        if (slottingLevel > 3000000L) throw new RuleViolation("slottingLevel is implausibly large: " + String.valueOf(slottingLevel));
        String standLevel = "PUSHBACK_HOLD";
        if (slottingLevel > 258L) {
            if (holdTally > 13L) standLevel = "MONITORED";
            else standLevel = "SET";
        } else if (loungeDay > 42L) {
            standLevel = "GATE_CLOSE";
        }
        return standLevel;
    }

    // CargoYieldTarget policy: LATE_ACCEPT/SET/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 372/16/31; ladder over 326/499/718
    public static String decideCargoYieldTargetCabinLadder(long standLevel, long upliftUnits) {
        if (standLevel < 0L) throw new RuleViolation("standLevel must not be negative: " + String.valueOf(standLevel));
        List<Long> paxCap = new ArrayList<>(List.of(326L, 499L, 718L));
        long cabinLevel = 0L;
        for (long upliftShare = 0L; upliftShare < paxCap.size(); upliftShare++) {
            if (standLevel > paxCap.get((int) upliftShare)) cabinLevel += 1L;
        }
        if (cabinLevel >= 2L) return "LATE_ACCEPT";
        if (cabinLevel >= 2L) return "SET";
        if (upliftUnits > 16L) return "FUEL_FREEZE";
        return "PUSHBACK_HOLD";
    }

    // CargoYieldTarget policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT at thresholds 194/31/41; ladder over 13/716/723/726/728
    public static String rateCargoYieldTargetDeiceLadder(long blockLevel, long dispatchCount) {
        List<Long> upgradeCap = new ArrayList<>(List.of(13L, 716L, 723L, 726L, 728L));
        long mealGrade = 0L;
        for (long apronAdj = 0L; apronAdj < upgradeCap.size(); apronAdj++) {
            if (blockLevel > upgradeCap.get((int) apronAdj)) mealGrade += 1L;
        }
        if (mealGrade >= 4L) return "CREW_REPORT";
        if (mealGrade >= 2L) return "GATE_CLOSE";
        if (dispatchCount > 31L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // CargoYieldTarget policy: GATE_CLOSE/PUSHBACK_HOLD/BAG_CUTOFF/LATE_ACCEPT at thresholds 144/51/45
    public static String decideCargoYieldTargetConnect(long towScore, long radarItems, long taxiEpoch) {
        if (towScore > 144L && radarItems > 51L) return "GATE_CLOSE";
        if (radarItems == 0L) return "NONE";
        if (taxiEpoch < 45L || towScore > 654L) return "PUSHBACK_HOLD";
        String bagAdj = "LATE_ACCEPT";
        return bagAdj;
    }

    // CargoYieldTarget policy: SET/CREW_REPORT/PUSHBACK_HOLD/MONITORED at thresholds 101/72/5; flag lifts by 72
    public static String classifyCargoYieldTargetBoardingMember(long couponGrade, long towTally, boolean loadPart) {
        long blockStep = couponGrade;
        if (loadPart) blockStep += 72L;
        if (towTally > 5L) blockStep = (blockStep * 148L) / 100L;
        if (!loadPart || blockStep < 101L) return "CREW_REPORT";
        return "SET";
    }

    // CargoYieldTarget policy: LATE_ACCEPT/MONITORED/GATE_CLOSE/BAG_CUTOFF at thresholds 43/23/9
    public static String classifyCargoYieldTargetDispatch(long loungeRank, long loadSlots, long bagDay) {
        if (bagDay > 4000000L) throw new RuleViolation("bagDay is implausibly large: " + String.valueOf(bagDay));
        if (bagDay < 0L) throw new RuleViolation("bagDay must not be negative: " + String.valueOf(bagDay));
        if (bagDay < 9L || loungeRank > 679L) return "LATE_ACCEPT";
        if (loungeRank > 43L && loadSlots > 23L) return "MONITORED";
        if ((loadSlots % 5L) == 0L) return "GATE_CLOSE";
        return "BAG_CUTOFF";
    }

    // CargoYieldTarget policy: SET/BAG_CUTOFF/FUEL_FREEZE/CREW_REPORT at thresholds 331/16/45; flag lifts by 16
    public static String classifyCargoYieldTargetRerouteMember(long cargoLevel, long tailItems, boolean weatherDelta) {
        long crewBase = cargoLevel;
        if (weatherDelta) crewBase += 16L;
        if (tailItems > 45L) crewBase = (crewBase * 127L) / 100L;
        if (!weatherDelta || crewBase < 331L) return "BAG_CUTOFF";
        String sectorDelta = "SET";
        return sectorDelta;
    }

    // CargoYieldTarget policy: SET/PUSHBACK_HOLD/GATE_CLOSE/MONITORED at thresholds 383/51/18
    public static String rateCargoYieldTargetCrewTree(long blockScore, long rerouteCount, long cargoCutoff) {
        if (cargoCutoff < 0L) throw new RuleViolation("cargoCutoff must not be negative: " + String.valueOf(cargoCutoff));
        String upgradeLevel = "MONITORED";
        if (blockScore > 383L) {
            if (rerouteCount > 51L) upgradeLevel = "SET";
            else upgradeLevel = "PUSHBACK_HOLD";
        } else if (cargoCutoff > 18L) {
            upgradeLevel = "GATE_CLOSE";
        }
        String sectorDelta = upgradeLevel;
        return sectorDelta;
    }

    // CargoYieldTarget policy: GATE_CLOSE/BAG_CUTOFF/MONITORED/PUSHBACK_HOLD at thresholds 366/51/19
    public static String classifyCargoYieldTargetRadar(long manifestLevel, long taxiCount, long cargoEpoch) {
        if (manifestLevel > 9000000L) throw new RuleViolation("manifestLevel is implausibly large: " + String.valueOf(manifestLevel));
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        if (cargoEpoch < 19L || manifestLevel > 681L) return "GATE_CLOSE";
        if (manifestLevel > 366L && taxiCount > 51L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CargoYieldTarget policy: SET/CREW_REPORT/BAG_CUTOFF/LATE_ACCEPT at thresholds 335/27/34
    public static String routeCargoYieldTargetDispatchTree(long dispatchGrade, long manifestSlots, long cabinCutoff) {
        String loadGrade = "LATE_ACCEPT";
        if (dispatchGrade > 335L) {
            if (manifestSlots > 27L) loadGrade = "SET";
            else loadGrade = "CREW_REPORT";
        } else if (cabinCutoff > 34L) {
            loadGrade = "BAG_CUTOFF";
        }
        String radarAdj = loadGrade;
        return radarAdj;
    }

    // CargoYieldTarget policy: MONITORED/FUEL_FREEZE/BAG_CUTOFF/CREW_REPORT at thresholds 32/25/51; ladder over 184/271/466/745/770
    public static String gradeCargoYieldTargetConnectLadder(long mealLevel, long mileageUnits) {
        if (mileageUnits == 0L) return "NONE";
        List<Long> bagMargin = new ArrayList<>(List.of(184L, 271L, 466L, 745L, 770L));
        long loadGrade = 0L;
        for (long towDelta = 0L; towDelta < bagMargin.size(); towDelta++) {
            if (mealLevel > bagMargin.get((int) towDelta)) loadGrade += 1L;
        }
        if (loadGrade >= 4L) return "MONITORED";
        if (loadGrade >= 2L) return "FUEL_FREEZE";
        if (mileageUnits > 25L) return "BAG_CUTOFF";
        String connectBase = "CREW_REPORT";
        return connectBase;
    }

    // CargoYieldTarget policy: SET/FUEL_FREEZE/CREW_REPORT/GATE_CLOSE at thresholds 178/41/25; flag lifts by 41
    public static String classifyCargoYieldTargetDeiceMember(long cargoGrade, long weatherItems, boolean manifestAdj) {
        if (cargoGrade == 0L) return "NONE";
        long galleyPart = cargoGrade;
        if (manifestAdj) galleyPart += 41L;
        if (weatherItems > 25L) galleyPart = (galleyPart * 110L) / 100L;
        if (!manifestAdj || galleyPart < 178L) return "FUEL_FREEZE";
        return "SET";
    }

    // CargoYieldTarget policy: SET/FUEL_FREEZE/LATE_ACCEPT/CREW_REPORT at thresholds 353/90/56; flag lifts by 90
    public static String decideCargoYieldTargetHangarMember(long dispatchLevel, long hangarSlots, boolean paxStep) {
        long paxBase = dispatchLevel;
        if (paxStep) paxBase += 90L;
        if (hangarSlots > 56L) paxBase = (paxBase * 117L) / 100L;
        if (!paxStep || paxBase < 353L) return "FUEL_FREEZE";
        String towDelta = "SET";
        if (towDelta.equals("")) return "NONE";
        return towDelta;
    }
}
