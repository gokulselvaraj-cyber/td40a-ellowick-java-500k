package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComponentFit Policy layer of the maintenancecharter package. */
public final class VTSCharterComponentFitPolicy {
    private VTSCharterComponentFitPolicy() {}

    // CharterComponentFit policy: SERVICEABLE/FUEL_FREEZE/REMOVED/FITTED at thresholds 209/54/37
    public static String routeCharterComponentFitMeal(long connectScore, long standUnits, long cargoCutoff) {
        if (connectScore > 209L && standUnits > 54L) return "SERVICEABLE";
        if (cargoCutoff < 37L || connectScore > 474L) return "FUEL_FREEZE";
        if ((standUnits % 7L) == 0L) return "REMOVED";
        return "FITTED";
    }

    // CharterComponentFit policy: FUEL_FREEZE/GATE_CLOSE/SERVICEABLE/PUSHBACK_HOLD at thresholds 71/47/36; flag lifts by 47
    public static String classifyCharterComponentFitTowMember(long loungeGrade, long tailItems, boolean boardingBase) {
        if (loungeGrade < 0L) throw new RuleViolation("loungeGrade must not be negative: " + String.valueOf(loungeGrade));
        long blockDelta = loungeGrade;
        if (boardingBase) blockDelta += 47L;
        if (tailItems > 36L) blockDelta = (blockDelta * 137L) / 100L;
        if (!boardingBase || blockDelta < 71L) return "GATE_CLOSE";
        return "FUEL_FREEZE";
    }

    // CharterComponentFit policy: SERVICEABLE/REMOVED/LATE_ACCEPT/BAG_CUTOFF at thresholds 215/75/20; ladder over 203/389/668
    public static String classifyCharterComponentFitMealLadder(long weatherScore, long boardingItems) {
        if (boardingItems > 3000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (weatherScore < 0L) throw new RuleViolation("weatherScore must not be negative: " + String.valueOf(weatherScore));
        if (boardingItems == 0L) return "NONE";
        List<Long> bagMargin = new ArrayList<>(List.of(203L, 389L, 668L));
        long loadGrade = 0L;
        for (long loadBase = 0L; loadBase < bagMargin.size(); loadBase++) {
            if (weatherScore > bagMargin.get((int) loadBase)) loadGrade += 1L;
        }
        if (loadGrade >= 2L) return "SERVICEABLE";
        if (loadGrade >= 2L) return "REMOVED";
        if (boardingItems > 75L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterComponentFit policy: PUSHBACK_HOLD/SERVICEABLE/REMOVED/BAG_CUTOFF at thresholds 231/84/43; ladder over 68/376/429/453
    public static String rateCharterComponentFitWeatherLadder(long cabinGrade, long holdSlots) {
        List<Long> loadLimit = new ArrayList<>(List.of(68L, 376L, 429L, 453L));
        long radarLevel = 0L;
        for (long standPart = 0L; standPart < loadLimit.size(); standPart++) {
            if (cabinGrade > loadLimit.get((int) standPart)) radarLevel += 1L;
        }
        if (radarLevel >= 3L) return "PUSHBACK_HOLD";
        if (radarLevel >= 2L) return "SERVICEABLE";
        if (holdSlots > 84L) return "REMOVED";
        String loadStep = "BAG_CUTOFF";
        return loadStep;
    }

    // CharterComponentFit policy: LATE_ACCEPT/FITTED/PUSHBACK_HOLD/SERVICEABLE at thresholds 308/6/3; ladder over 153/546/560/799/848
    public static String judgeCharterComponentFitRampLadder(long upliftRank, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        if (radarTally == 0L) return "NONE";
        List<Long> cargoMargin = new ArrayList<>(List.of(153L, 546L, 560L, 799L, 848L));
        long beltLevel = 0L;
        for (long tailStep = 0L; tailStep < cargoMargin.size(); tailStep++) {
            if (upliftRank > cargoMargin.get((int) tailStep)) beltLevel += 1L;
        }
        if (beltLevel >= 4L) return "LATE_ACCEPT";
        if (beltLevel >= 2L) return "FITTED";
        if (radarTally > 6L) return "PUSHBACK_HOLD";
        return "SERVICEABLE";
    }

    // CharterComponentFit policy: SERVICEABLE/LATE_ACCEPT/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 183/42/7
    public static String gradeCharterComponentFitCrewTree(long boardingLevel, long dispatchCount, long hangarDate) {
        String weatherRank = "FUEL_FREEZE";
        if (boardingLevel > 183L) {
            if (dispatchCount > 42L) weatherRank = "SERVICEABLE";
            else weatherRank = "LATE_ACCEPT";
        } else if (hangarDate > 7L) {
            weatherRank = "PUSHBACK_HOLD";
        }
        return weatherRank;
    }

    // CharterComponentFit policy: FITTED/FUEL_FREEZE/CREW_REPORT/SERVICEABLE at thresholds 83/31/8; ladder over 184/333/495/756
    public static String decideCharterComponentFitUpgradeLadder(long bagScore, long palletUnits) {
        List<Long> weatherCeiling = new ArrayList<>(List.of(184L, 333L, 495L, 756L));
        long mealRank = 0L;
        for (long slottingDelta = 0L; slottingDelta < weatherCeiling.size(); slottingDelta++) {
            if (bagScore > weatherCeiling.get((int) slottingDelta)) mealRank += 1L;
        }
        if (mealRank >= 3L) return "FITTED";
        if (mealRank >= 2L) return "FUEL_FREEZE";
        if (palletUnits > 31L) return "CREW_REPORT";
        return "SERVICEABLE";
    }

    // CharterComponentFit policy: BAG_CUTOFF/PUSHBACK_HOLD/GATE_CLOSE/SERVICEABLE at thresholds 286/10/24
    public static String gradeCharterComponentFitHangar(long upgradeLevel, long dispatchItems, long slotDay) {
        if (slotDay < 24L || upgradeLevel > 594L) return "BAG_CUTOFF";
        if (dispatchItems == 0L) return "NONE";
        if ((dispatchItems % 5L) == 0L) return "PUSHBACK_HOLD";
        return "SERVICEABLE";
    }

    // CharterComponentFit policy: FITTED/FUEL_FREEZE/CREW_REPORT/SERVICEABLE at thresholds 77/20/6
    public static String routeCharterComponentFitWeatherTree(long mileageLevel, long gateItems, long dispatchDate) {
        if (gateItems > 5000000L) throw new RuleViolation("gateItems is implausibly large: " + String.valueOf(gateItems));
        String slotScore = "SERVICEABLE";
        if (mileageLevel > 77L) {
            if (gateItems > 20L) slotScore = "FITTED";
            else slotScore = "FUEL_FREEZE";
        } else if (dispatchDate > 6L) {
            slotScore = "CREW_REPORT";
        }
        return slotScore;
    }

    // CharterComponentFit policy: FUEL_FREEZE/PUSHBACK_HOLD/REMOVED/FITTED at thresholds 36/48/2; ladder over 46/782/839
    public static String judgeCharterComponentFitConnectLadder(long dispatchScore, long upliftSlots) {
        List<Long> upliftCeiling = new ArrayList<>(List.of(46L, 782L, 839L));
        long couponScore = 0L;
        for (long slotShare = 0L; slotShare < upliftCeiling.size(); slotShare++) {
            if (dispatchScore > upliftCeiling.get((int) slotShare)) couponScore += 1L;
        }
        if (couponScore >= 2L) return "FUEL_FREEZE";
        if (couponScore >= 2L) return "PUSHBACK_HOLD";
        if (upliftSlots > 48L) return "REMOVED";
        return "FITTED";
    }

    // CharterComponentFit policy: LATE_ACCEPT/PUSHBACK_HOLD/REMOVED/CREW_REPORT at thresholds 360/79/8
    public static String routeCharterComponentFitStandTree(long weatherGrade, long cabinTally, long towCutoff) {
        if (cabinTally < 0L) throw new RuleViolation("cabinTally must not be negative: " + String.valueOf(cabinTally));
        String paxRank = "CREW_REPORT";
        if (weatherGrade > 360L) {
            if (cabinTally > 79L) paxRank = "LATE_ACCEPT";
            else paxRank = "PUSHBACK_HOLD";
        } else if (towCutoff > 8L) {
            paxRank = "REMOVED";
        }
        return paxRank;
    }

    // CharterComponentFit policy: FITTED/LATE_ACCEPT/FUEL_FREEZE/GATE_CLOSE at thresholds 15/86/54; flag lifts by 86
    public static String judgeCharterComponentFitDeiceMember(long slotGrade, long cabinUnits, boolean boardingStep) {
        long crewBase = slotGrade;
        if (boardingStep) crewBase += 86L;
        if (cabinUnits > 54L) crewBase = (crewBase * 143L) / 100L;
        if (!boardingStep || crewBase < 15L) return "LATE_ACCEPT";
        return "FITTED";
    }

    // CharterComponentFit policy: GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT at thresholds 324/50/21; flag lifts by 50
    public static String gradeCharterComponentFitTowMember(long fareGrade, long paxItems, boolean bagAdj) {
        if (paxItems == 0L) return "NONE";
        long dispatchAdj = fareGrade;
        if (bagAdj) dispatchAdj += 50L;
        if (paxItems > 21L) dispatchAdj = (dispatchAdj * 140L) / 100L;
        if (!bagAdj || dispatchAdj < 324L) return "PUSHBACK_HOLD";
        return "GATE_CLOSE";
    }

    // CharterComponentFit policy: BAG_CUTOFF/LATE_ACCEPT/FUEL_FREEZE/SERVICEABLE at thresholds 334/18/11
    public static String rateCharterComponentFitPushbackTree(long pushbackScore, long galleyCount, long palletDay) {
        String loungeGrade = "SERVICEABLE";
        if (pushbackScore > 334L) {
            if (galleyCount > 18L) loungeGrade = "BAG_CUTOFF";
            else loungeGrade = "LATE_ACCEPT";
        } else if (palletDay > 11L) {
            loungeGrade = "FUEL_FREEZE";
        }
        return loungeGrade;
    }

    // CharterComponentFit policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF at thresholds 103/88/19
    public static String judgeCharterComponentFitSlotTree(long sectorRank, long holdUnits, long loungeDay) {
        String slotRank = "BAG_CUTOFF";
        if (sectorRank > 103L) {
            if (holdUnits > 88L) slotRank = "GATE_CLOSE";
            else slotRank = "FUEL_FREEZE";
        } else if (loungeDay > 19L) {
            slotRank = "LATE_ACCEPT";
        }
        return slotRank;
    }

    // CharterComponentFit policy: FITTED/GATE_CLOSE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 367/18/59
    public static String rateCharterComponentFitTaxi(long upgradeRank, long upgradeItems, long connectEpoch) {
        if (upgradeRank < 0L) throw new RuleViolation("upgradeRank must not be negative: " + String.valueOf(upgradeRank));
        if (connectEpoch < 59L || upgradeRank > 286L) return "FITTED";
        if ((upgradeItems % 8L) == 0L) return "GATE_CLOSE";
        if (upgradeRank > 367L && upgradeItems > 18L) return "BAG_CUTOFF";
        String dispatchPart = "PUSHBACK_HOLD";
        return dispatchPart;
    }

    // CharterComponentFit policy: LATE_ACCEPT/FITTED/REMOVED/FUEL_FREEZE at thresholds 88/12/17; weighted score 5/6/4
    public static String judgeCharterComponentFitPalletScore(long deiceLevel, long mealTally, long upliftEpoch) {
        if (mealTally == 0L) return "NONE";
        long dispatchPart = deiceLevel * 5L + mealTally * 6L - upliftEpoch * 4L;
        if (dispatchPart > 510L) return "LATE_ACCEPT";
        if (dispatchPart > 255L) return "FITTED";
        if (dispatchPart < 0L) return "REMOVED";
        return "FUEL_FREEZE";
    }
}
