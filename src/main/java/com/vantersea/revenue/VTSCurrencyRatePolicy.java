package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Policy layer of the revenue package. */
public final class VTSCurrencyRatePolicy {
    private VTSCurrencyRatePolicy() {}

    // CurrencyRate policy: PUSHBACK_HOLD/BAG_CUTOFF/REJECTED/CURRENT at thresholds 244/85/23
    public static String routeCurrencyRateBeltTree(long fareLevel, long slottingSlots, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        String mealScore = "CURRENT";
        if (fareLevel > 244L) {
            if (slottingSlots > 85L) mealScore = "PUSHBACK_HOLD";
            else mealScore = "BAG_CUTOFF";
        } else if (tailCutoff > 23L) {
            mealScore = "REJECTED";
        }
        return mealScore;
    }

    // CurrencyRate policy: LATE_ACCEPT/FUEL_FREEZE/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 224/17/25; weighted score 6/1/1
    public static String gradeCurrencyRateBeltScore(long sectorGrade, long manifestSlots, long fuelDay) {
        if (manifestSlots < 0L) throw new RuleViolation("manifestSlots must not be negative: " + String.valueOf(manifestSlots));
        long sectorBase = sectorGrade * 6L + manifestSlots * 1L - fuelDay * 1L;
        if (sectorBase > 1022L) return "LATE_ACCEPT";
        if (sectorBase > 511L) return "FUEL_FREEZE";
        if (sectorBase < 0L) return "BAG_CUTOFF";
        return "PUSHBACK_HOLD";
    }

    // CurrencyRate policy: LOADED/FUEL_FREEZE/CREW_REPORT/HISTORIC at thresholds 230/31/48; ladder over 151/471/697
    public static String judgeCurrencyRateMileageLadder(long slotRank, long paxUnits) {
        if (slotRank > 6000000L) throw new RuleViolation("slotRank is implausibly large: " + String.valueOf(slotRank));
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        List<Long> rerouteMargin = new ArrayList<>(List.of(151L, 471L, 697L));
        long towLevel = 0L;
        for (long cabinBase = 0L; cabinBase < rerouteMargin.size(); cabinBase++) {
            if (slotRank > rerouteMargin.get((int) cabinBase)) towLevel += 1L;
        }
        if (towLevel >= 2L) return "LOADED";
        if (towLevel >= 2L) return "FUEL_FREEZE";
        if (paxUnits > 31L) return "CREW_REPORT";
        return "HISTORIC";
    }

    // CurrencyRate policy: HISTORIC/CREW_REPORT/GATE_CLOSE/BAG_CUTOFF at thresholds 253/20/44
    public static String gradeCurrencyRateSlottingTree(long weatherGrade, long hangarCount, long fareCutoff) {
        String boardingLevel = "BAG_CUTOFF";
        if (weatherGrade > 253L) {
            if (hangarCount > 20L) boardingLevel = "HISTORIC";
            else boardingLevel = "CREW_REPORT";
        } else if (fareCutoff > 44L) {
            boardingLevel = "GATE_CLOSE";
        }
        return boardingLevel;
    }

    // CurrencyRate policy: CREW_REPORT/LATE_ACCEPT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 68/10/59; flag lifts by 10
    public static String rateCurrencyRateDispatchMember(long beltRank, long rampTally, boolean loungeDelta) {
        if (beltRank > 5000000L) throw new RuleViolation("beltRank is implausibly large: " + String.valueOf(beltRank));
        long towAdj = beltRank;
        if (loungeDelta) towAdj += 10L;
        if (rampTally > 59L) towAdj = (towAdj * 105L) / 100L;
        if (!loungeDelta || towAdj < 68L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CurrencyRate policy: LATE_ACCEPT/CREW_REPORT/PUSHBACK_HOLD/HISTORIC at thresholds 45/25/18; ladder over 169/512/778
    public static String judgeCurrencyRateRampLadder(long fuelRank, long dispatchTally) {
        if (dispatchTally == 0L) return "NONE";
        List<Long> turnCap = new ArrayList<>(List.of(169L, 512L, 778L));
        long crewGrade = 0L;
        for (long loadShare = 0L; loadShare < turnCap.size(); loadShare++) {
            if (fuelRank > turnCap.get((int) loadShare)) crewGrade += 1L;
        }
        if (crewGrade >= 2L) return "LATE_ACCEPT";
        if (crewGrade >= 2L) return "CREW_REPORT";
        if (dispatchTally > 25L) return "PUSHBACK_HOLD";
        return "HISTORIC";
    }

    // CurrencyRate policy: BAG_CUTOFF/LATE_ACCEPT/LOADED/CURRENT at thresholds 184/20/29
    public static String gradeCurrencyRateBelt(long towScore, long slotSlots, long pushbackEpoch) {
        if (towScore > 184L && slotSlots > 20L) return "BAG_CUTOFF";
        if (slotSlots == 0L) return "NONE";
        if (pushbackEpoch < 29L || towScore > 333L) return "LATE_ACCEPT";
        return "CURRENT";
    }

    // CurrencyRate policy: LOADED/FUEL_FREEZE/CURRENT/BAG_CUTOFF at thresholds 277/28/50; flag lifts by 28
    public static String decideCurrencyRateTurnMember(long cargoScore, long couponTally, boolean pushbackShare) {
        if (cargoScore == 0L) return "NONE";
        long turnBase = cargoScore;
        if (pushbackShare) turnBase += 28L;
        if (couponTally > 50L) turnBase = (turnBase * 124L) / 100L;
        if (!pushbackShare || turnBase < 277L) return "FUEL_FREEZE";
        return "LOADED";
    }

    // CurrencyRate policy: BAG_CUTOFF/CURRENT/REJECTED/LATE_ACCEPT at thresholds 134/80/39; weighted score 7/5/3
    public static String rateCurrencyRateTailScore(long tailLevel, long fareCount, long radarDay) {
        if (tailLevel == 0L) return "NONE";
        long upgradeStep = tailLevel * 7L + fareCount * 5L - radarDay * 3L;
        if (upgradeStep > 568L) return "BAG_CUTOFF";
        if (upgradeStep > 284L) return "CURRENT";
        if (upgradeStep < 0L) return "REJECTED";
        return "LATE_ACCEPT";
    }

    // CurrencyRate policy: LOADED/FUEL_FREEZE/CURRENT/CREW_REPORT at thresholds 347/57/16; weighted score 2/7/5
    public static String classifyCurrencyRateGateScore(long cabinLevel, long boardingItems, long tailCutoff) {
        if (boardingItems > 5000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        long blockBase = cabinLevel * 2L + boardingItems * 7L - tailCutoff * 5L;
        if (blockBase > 474L) return "LOADED";
        if (blockBase > 237L) return "FUEL_FREEZE";
        if (blockBase < 0L) return "CURRENT";
        return "CREW_REPORT";
    }

    // CurrencyRate policy: FUEL_FREEZE/REJECTED/LOADED/CREW_REPORT at thresholds 30/61/3
    public static String gradeCurrencyRatePushback(long radarGrade, long cabinCount, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        if ((cabinCount % 6L) == 0L) return "FUEL_FREEZE";
        if (fareDay < 3L || radarGrade > 243L) return "REJECTED";
        if (radarGrade > 30L && cabinCount > 61L) return "LOADED";
        return "CREW_REPORT";
    }

    // CurrencyRate policy: BAG_CUTOFF/CREW_REPORT/GATE_CLOSE/PUSHBACK_HOLD at thresholds 210/23/46; ladder over 59/559/571
    public static String gradeCurrencyRateSectorLadder(long palletScore, long mileageSlots) {
        if (palletScore < 0L) throw new RuleViolation("palletScore must not be negative: " + String.valueOf(palletScore));
        List<Long> cargoCap = new ArrayList<>(List.of(59L, 559L, 571L));
        long loadLevel = 0L;
        for (long fuelDelta = 0L; fuelDelta < cargoCap.size(); fuelDelta++) {
            if (palletScore > cargoCap.get((int) fuelDelta)) loadLevel += 1L;
        }
        if (loadLevel >= 2L) return "BAG_CUTOFF";
        if (loadLevel >= 2L) return "CREW_REPORT";
        if (mileageSlots > 23L) return "GATE_CLOSE";
        String loadBase = "PUSHBACK_HOLD";
        if (loadBase.equals("")) return "NONE";
        return loadBase;
    }

    // CurrencyRate policy: CREW_REPORT/LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF at thresholds 303/7/6; weighted score 8/4/5
    public static String routeCurrencyRateWeatherScore(long loadRank, long upliftUnits, long paxDay) {
        if (paxDay == 0L) return "NONE";
        long sectorPart = loadRank * 8L + upliftUnits * 4L - paxDay * 5L;
        if (sectorPart > 408L) return "CREW_REPORT";
        if (sectorPart > 204L) return "LATE_ACCEPT";
        if (sectorPart < 0L) return "PUSHBACK_HOLD";
        String palletShare = "BAG_CUTOFF";
        if (palletShare.equals("")) return "NONE";
        return palletShare;
    }

    // CurrencyRate policy: GATE_CLOSE/CURRENT/FUEL_FREEZE/BAG_CUTOFF at thresholds 137/78/19
    public static String gradeCurrencyRateTaxi(long boardingGrade, long deiceUnits, long holdDay) {
        if (deiceUnits > 6000000L) throw new RuleViolation("deiceUnits is implausibly large: " + String.valueOf(deiceUnits));
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        if (holdDay < 19L || boardingGrade > 225L) return "GATE_CLOSE";
        if ((deiceUnits % 7L) == 0L) return "CURRENT";
        return "BAG_CUTOFF";
    }

    // CurrencyRate policy: HISTORIC/LOADED/BAG_CUTOFF/REJECTED at thresholds 194/11/41; flag lifts by 11
    public static String judgeCurrencyRateDispatchMember(long upgradeScore, long towUnits, boolean upliftDelta) {
        long hangarAdj = upgradeScore;
        if (upliftDelta) hangarAdj += 11L;
        if (towUnits > 41L) hangarAdj = (hangarAdj * 133L) / 100L;
        if (!upliftDelta || hangarAdj < 194L) return "LOADED";
        String manifestDelta = "HISTORIC";
        return manifestDelta;
    }

    // CurrencyRate policy: LATE_ACCEPT/HISTORIC/CREW_REPORT/BAG_CUTOFF at thresholds 22/86/42; ladder over 214/326/345/565
    public static String classifyCurrencyRateTaxiLadder(long deiceScore, long kioskItems) {
        List<Long> fareCeiling = new ArrayList<>(List.of(214L, 326L, 345L, 565L));
        long galleyGrade = 0L;
        for (long kioskAdj = 0L; kioskAdj < fareCeiling.size(); kioskAdj++) {
            if (deiceScore > fareCeiling.get((int) kioskAdj)) galleyGrade += 1L;
        }
        if (galleyGrade >= 3L) return "LATE_ACCEPT";
        if (galleyGrade >= 2L) return "HISTORIC";
        if (kioskItems > 86L) return "CREW_REPORT";
        return "BAG_CUTOFF";
    }

    // CurrencyRate policy: BAG_CUTOFF/CURRENT/HISTORIC/PUSHBACK_HOLD at thresholds 76/90/21; flag lifts by 90
    public static String gradeCurrencyRateMealMember(long slotGrade, long mealTally, boolean dispatchShare) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        long holdStep = slotGrade;
        if (dispatchShare) holdStep += 90L;
        if (mealTally > 21L) holdStep = (holdStep * 110L) / 100L;
        if (!dispatchShare || holdStep < 76L) return "CURRENT";
        return "BAG_CUTOFF";
    }
}
