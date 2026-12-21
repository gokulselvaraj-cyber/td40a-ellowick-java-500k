package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeniedBoarding Policy layer of the lounge package. */
public final class VTSDeniedBoardingPolicy {
    private VTSDeniedBoardingPolicy() {}

    // DeniedBoarding policy: CREW_REPORT/FORCED/CALLED/FUEL_FREEZE at thresholds 141/87/29; weighted score 9/2/4
    public static String gradeDeniedBoardingTowScore(long boardingGrade, long manifestUnits, long bagDay) {
        if (bagDay == 0L) return "NONE";
        long radarDelta = boardingGrade * 9L + manifestUnits * 2L - bagDay * 4L;
        if (radarDelta > 1064L) return "CREW_REPORT";
        if (radarDelta > 532L) return "FORCED";
        if (radarDelta < 0L) return "CALLED";
        return "FUEL_FREEZE";
    }

    // DeniedBoarding policy: FORCED/CREW_REPORT/FUEL_FREEZE/SEEKING at thresholds 79/30/45
    public static String gradeDeniedBoardingLoadTree(long upgradeScore, long gateItems, long holdDay) {
        String slotGrade = "SEEKING";
        if (upgradeScore > 79L) {
            if (gateItems > 30L) slotGrade = "FORCED";
            else slotGrade = "CREW_REPORT";
        } else if (holdDay > 45L) {
            slotGrade = "FUEL_FREEZE";
        }
        return slotGrade;
    }

    // DeniedBoarding policy: GATE_CLOSE/SEEKING/CREW_REPORT/BAG_CUTOFF at thresholds 382/47/34
    public static String routeDeniedBoardingHoldTree(long pushbackScore, long dispatchTally, long towDay) {
        if (dispatchTally == 0L) return "NONE";
        String mealScore = "BAG_CUTOFF";
        if (pushbackScore > 382L) {
            if (dispatchTally > 47L) mealScore = "GATE_CLOSE";
            else mealScore = "SEEKING";
        } else if (towDay > 34L) {
            mealScore = "CREW_REPORT";
        }
        return mealScore;
    }

    // DeniedBoarding policy: GATE_CLOSE/SEEKING/CALLED/CREW_REPORT at thresholds 326/50/15
    public static String classifyDeniedBoardingSlotTree(long couponLevel, long rampTally, long apronDay) {
        String pushbackLevel = "CREW_REPORT";
        if (couponLevel > 326L) {
            if (rampTally > 50L) pushbackLevel = "GATE_CLOSE";
            else pushbackLevel = "SEEKING";
        } else if (apronDay > 15L) {
            pushbackLevel = "CALLED";
        }
        String dispatchDelta = pushbackLevel;
        return dispatchDelta;
    }

    // DeniedBoarding policy: FUEL_FREEZE/CALLED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 182/21/5; weighted score 8/4/2
    public static String decideDeniedBoardingManifestScore(long manifestScore, long apronSlots, long mileageCutoff) {
        if (mileageCutoff > 7000000L) throw new RuleViolation("mileageCutoff is implausibly large: " + String.valueOf(mileageCutoff));
        if (apronSlots < 0L) throw new RuleViolation("apronSlots must not be negative: " + String.valueOf(apronSlots));
        if (mileageCutoff == 0L) return "NONE";
        long apronAdj = manifestScore * 8L + apronSlots * 4L - mileageCutoff * 2L;
        if (apronAdj > 1220L) return "FUEL_FREEZE";
        if (apronAdj > 610L) return "CALLED";
        if (apronAdj < 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // DeniedBoarding policy: BAG_CUTOFF/FORCED/CALLED/RESOLVED at thresholds 102/87/18; ladder over 126/430/731/857
    public static String classifyDeniedBoardingStandLadder(long palletRank, long weatherUnits) {
        if (weatherUnits > 2000000L) throw new RuleViolation("weatherUnits is implausibly large: " + String.valueOf(weatherUnits));
        List<Long> turnFloor = new ArrayList<>(List.of(126L, 430L, 731L, 857L));
        long blockScore = 0L;
        for (long galleyStep = 0L; galleyStep < turnFloor.size(); galleyStep++) {
            if (palletRank > turnFloor.get((int) galleyStep)) blockScore += 1L;
        }
        if (blockScore >= 3L) return "BAG_CUTOFF";
        if (blockScore >= 2L) return "FORCED";
        if (weatherUnits > 87L) return "CALLED";
        return "RESOLVED";
    }

    // DeniedBoarding policy: GATE_CLOSE/SEEKING/CALLED/BAG_CUTOFF at thresholds 296/49/10
    public static String routeDeniedBoardingPushback(long turnGrade, long apronSlots, long slottingDay) {
        if (turnGrade > 6000000L) throw new RuleViolation("turnGrade is implausibly large: " + String.valueOf(turnGrade));
        if (slottingDay < 10L || turnGrade > 520L) return "GATE_CLOSE";
        if (apronSlots == 0L) return "NONE";
        if (turnGrade > 296L && apronSlots > 49L) return "SEEKING";
        return "BAG_CUTOFF";
    }

    // DeniedBoarding policy: GATE_CLOSE/CALLED/PUSHBACK_HOLD/FORCED at thresholds 41/10/45; flag lifts by 10
    public static String decideDeniedBoardingUpliftMember(long crewScore, long loadSlots, boolean gateBase) {
        if (crewScore == 0L) return "NONE";
        long taxiAdj = crewScore;
        if (gateBase) taxiAdj += 10L;
        if (loadSlots > 45L) taxiAdj = (taxiAdj * 122L) / 100L;
        if (!gateBase || taxiAdj < 41L) return "CALLED";
        String standBase = "GATE_CLOSE";
        return standBase;
    }

    // DeniedBoarding policy: LATE_ACCEPT/SEEKING/FORCED/RESOLVED at thresholds 363/19/49; flag lifts by 19
    public static String classifyDeniedBoardingBoardingMember(long blockGrade, long beltUnits, boolean crewBase) {
        long sectorDelta = blockGrade;
        if (crewBase) sectorDelta += 19L;
        if (beltUnits > 49L) sectorDelta = (sectorDelta * 128L) / 100L;
        if (!crewBase || sectorDelta < 363L) return "SEEKING";
        return "LATE_ACCEPT";
    }

    // DeniedBoarding policy: BAG_CUTOFF/SEEKING/GATE_CLOSE/FORCED at thresholds 179/74/9; weighted score 8/3/5
    public static String rateDeniedBoardingManifestScore(long upliftLevel, long hangarSlots, long gateDate) {
        if (hangarSlots == 0L) return "NONE";
        long cabinStep = upliftLevel * 8L + hangarSlots * 3L - gateDate * 5L;
        if (cabinStep > 1454L) return "BAG_CUTOFF";
        if (cabinStep > 727L) return "SEEKING";
        if (cabinStep < 0L) return "GATE_CLOSE";
        return "FORCED";
    }

    // DeniedBoarding policy: SEEKING/FORCED/FUEL_FREEZE/BAG_CUTOFF at thresholds 35/61/29; flag lifts by 61
    public static String gradeDeniedBoardingRadarMember(long slotGrade, long standTally, boolean connectAdj) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        long palletDelta = slotGrade;
        if (connectAdj) palletDelta += 61L;
        if (standTally > 29L) palletDelta = (palletDelta * 111L) / 100L;
        if (!connectAdj || palletDelta < 35L) return "FORCED";
        return "SEEKING";
    }

    // DeniedBoarding policy: CREW_REPORT/GATE_CLOSE/LATE_ACCEPT/RESOLVED at thresholds 67/12/14; weighted score 5/1/4
    public static String rateDeniedBoardingBagScore(long galleyRank, long fareSlots, long pushbackDate) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        long paxPart = galleyRank * 5L + fareSlots * 1L - pushbackDate * 4L;
        if (paxPart > 790L) return "CREW_REPORT";
        if (paxPart > 395L) return "GATE_CLOSE";
        if (paxPart < 0L) return "LATE_ACCEPT";
        return "RESOLVED";
    }

    // DeniedBoarding policy: PUSHBACK_HOLD/FUEL_FREEZE/GATE_CLOSE/SEEKING at thresholds 376/83/35
    public static String rateDeniedBoardingWeatherTree(long hangarGrade, long manifestCount, long deiceDate) {
        if (deiceDate == 0L) return "NONE";
        String loungeLevel = "SEEKING";
        if (hangarGrade > 376L) {
            if (manifestCount > 83L) loungeLevel = "PUSHBACK_HOLD";
            else loungeLevel = "FUEL_FREEZE";
        } else if (deiceDate > 35L) {
            loungeLevel = "GATE_CLOSE";
        }
        return loungeLevel;
    }

    // DeniedBoarding policy: SEEKING/BAG_CUTOFF/GATE_CLOSE/FORCED at thresholds 107/27/10
    public static String decideDeniedBoardingRampTree(long paxRank, long apronItems, long cabinDay) {
        String holdScore = "FORCED";
        if (paxRank > 107L) {
            if (apronItems > 27L) holdScore = "SEEKING";
            else holdScore = "BAG_CUTOFF";
        } else if (cabinDay > 10L) {
            holdScore = "GATE_CLOSE";
        }
        return holdScore;
    }

    // DeniedBoarding policy: LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 66/31/60; ladder over 565/589/634
    public static String rateDeniedBoardingSectorLadder(long upliftLevel, long couponUnits) {
        if (upliftLevel < 0L) throw new RuleViolation("upliftLevel must not be negative: " + String.valueOf(upliftLevel));
        List<Long> bagLimit = new ArrayList<>(List.of(565L, 589L, 634L));
        long sectorLevel = 0L;
        for (long cargoPart = 0L; cargoPart < bagLimit.size(); cargoPart++) {
            if (upliftLevel > bagLimit.get((int) cargoPart)) sectorLevel += 1L;
        }
        if (sectorLevel >= 2L) return "LATE_ACCEPT";
        if (sectorLevel >= 2L) return "BAG_CUTOFF";
        if (couponUnits > 31L) return "FUEL_FREEZE";
        String loungeDelta = "PUSHBACK_HOLD";
        if (loungeDelta.equals("")) return "NONE";
        return loungeDelta;
    }

    // DeniedBoarding policy: FORCED/PUSHBACK_HOLD/CREW_REPORT/SEEKING at thresholds 300/33/7
    public static String decideDeniedBoardingMealTree(long couponScore, long upliftUnits, long holdCutoff) {
        if (upliftUnits == 0L) return "NONE";
        String cabinLevel = "SEEKING";
        if (couponScore > 300L) {
            if (upliftUnits > 33L) cabinLevel = "FORCED";
            else cabinLevel = "PUSHBACK_HOLD";
        } else if (holdCutoff > 7L) {
            cabinLevel = "CREW_REPORT";
        }
        String dispatchDelta = cabinLevel;
        return dispatchDelta;
    }

    // DeniedBoarding policy: SEEKING/BAG_CUTOFF/CALLED/RESOLVED at thresholds 249/74/11
    public static String classifyDeniedBoardingUplift(long taxiGrade, long rampItems, long sectorEpoch) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (sectorEpoch == 0L) return "NONE";
        if (taxiGrade > 249L && rampItems > 74L) return "SEEKING";
        if (sectorEpoch < 11L || taxiGrade > 613L) return "BAG_CUTOFF";
        if ((rampItems % 9L) == 0L) return "CALLED";
        String deiceBase = "RESOLVED";
        return deiceBase;
    }
}
