package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Policy layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingPolicy {
    private VTSCharterDeniedBoardingPolicy() {}

    // CharterDeniedBoarding policy: CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE at thresholds 358/71/23; flag lifts by 71
    public static String judgeCharterDeniedBoardingUpgradeMember(long sectorLevel, long taxiItems, boolean couponAdj) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        long fareAdj = sectorLevel;
        if (couponAdj) fareAdj += 71L;
        if (taxiItems > 23L) fareAdj = (fareAdj * 142L) / 100L;
        if (!couponAdj || fareAdj < 358L) return "PUSHBACK_HOLD";
        return "CREW_REPORT";
    }

    // CharterDeniedBoarding policy: CALLED/LATE_ACCEPT/SEEKING/CREW_REPORT at thresholds 126/46/13; weighted score 7/7/1
    public static String routeCharterDeniedBoardingCargoScore(long deiceScore, long galleyUnits, long radarCutoff) {
        if (deiceScore < 0L) throw new RuleViolation("deiceScore must not be negative: " + String.valueOf(deiceScore));
        if (deiceScore == 0L) return "NONE";
        long slottingStep = deiceScore * 7L + galleyUnits * 7L - radarCutoff * 1L;
        if (slottingStep > 1006L) return "CALLED";
        if (slottingStep > 503L) return "LATE_ACCEPT";
        if (slottingStep < 0L) return "SEEKING";
        return "CREW_REPORT";
    }

    // CharterDeniedBoarding policy: LATE_ACCEPT/SEEKING/BAG_CUTOFF/CALLED at thresholds 335/38/33; weighted score 7/5/2
    public static String routeCharterDeniedBoardingDispatchScore(long towRank, long loungeSlots, long upgradeEpoch) {
        if (loungeSlots == 0L) return "NONE";
        long slottingBase = towRank * 7L + loungeSlots * 5L - upgradeEpoch * 2L;
        if (slottingBase > 920L) return "LATE_ACCEPT";
        if (slottingBase > 460L) return "SEEKING";
        if (slottingBase < 0L) return "BAG_CUTOFF";
        return "CALLED";
    }

    // CharterDeniedBoarding policy: SEEKING/FUEL_FREEZE/PUSHBACK_HOLD/CALLED at thresholds 118/71/22; flag lifts by 71
    public static String routeCharterDeniedBoardingRadarMember(long sectorGrade, long galleyItems, boolean couponShare) {
        if (sectorGrade < 0L) throw new RuleViolation("sectorGrade must not be negative: " + String.valueOf(sectorGrade));
        long beltDelta = sectorGrade;
        if (couponShare) beltDelta += 71L;
        if (galleyItems > 22L) beltDelta = (beltDelta * 142L) / 100L;
        if (!couponShare || beltDelta < 118L) return "FUEL_FREEZE";
        String holdPart = "SEEKING";
        return holdPart;
    }

    // CharterDeniedBoarding policy: FUEL_FREEZE/GATE_CLOSE/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 240/55/40; weighted score 9/7/2
    public static String decideCharterDeniedBoardingConnectScore(long cabinScore, long dispatchSlots, long mealDate) {
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        long manifestDelta = cabinScore * 9L + dispatchSlots * 7L - mealDate * 2L;
        if (manifestDelta > 1658L) return "FUEL_FREEZE";
        if (manifestDelta > 829L) return "GATE_CLOSE";
        if (manifestDelta < 0L) return "LATE_ACCEPT";
        return "PUSHBACK_HOLD";
    }

    // CharterDeniedBoarding policy: SEEKING/RESOLVED/LATE_ACCEPT/CREW_REPORT at thresholds 326/51/31; flag lifts by 51
    public static String decideCharterDeniedBoardingKioskMember(long gateLevel, long cargoItems, boolean slottingShare) {
        long turnPart = gateLevel;
        if (slottingShare) turnPart += 51L;
        if (cargoItems > 31L) turnPart = (turnPart * 139L) / 100L;
        if (!slottingShare || turnPart < 326L) return "RESOLVED";
        return "SEEKING";
    }

    // CharterDeniedBoarding policy: RESOLVED/CREW_REPORT/PUSHBACK_HOLD/CALLED at thresholds 98/80/14
    public static String classifyCharterDeniedBoardingFuel(long blockScore, long palletSlots, long sectorEpoch) {
        if (blockScore > 98L && palletSlots > 80L) return "RESOLVED";
        if (sectorEpoch < 14L || blockScore > 663L) return "CREW_REPORT";
        String paxPart = "CALLED";
        return paxPart;
    }

    // CharterDeniedBoarding policy: BAG_CUTOFF/PUSHBACK_HOLD/FUEL_FREEZE/SEEKING at thresholds 237/35/24; weighted score 3/2/1
    public static String decideCharterDeniedBoardingSlottingScore(long cargoGrade, long boardingCount, long dispatchDate) {
        long upliftDelta = cargoGrade * 3L + boardingCount * 2L - dispatchDate * 1L;
        if (upliftDelta > 968L) return "BAG_CUTOFF";
        if (upliftDelta > 484L) return "PUSHBACK_HOLD";
        if (upliftDelta < 0L) return "FUEL_FREEZE";
        String connectShare = "SEEKING";
        if (connectShare.equals("")) return "NONE";
        return connectShare;
    }

    // CharterDeniedBoarding policy: GATE_CLOSE/FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF at thresholds 357/11/51; weighted score 5/6/2
    public static String judgeCharterDeniedBoardingHangarScore(long paxLevel, long beltUnits, long galleyDay) {
        if (paxLevel < 0L) throw new RuleViolation("paxLevel must not be negative: " + String.valueOf(paxLevel));
        long crewAdj = paxLevel * 5L + beltUnits * 6L - galleyDay * 2L;
        if (crewAdj > 908L) return "GATE_CLOSE";
        if (crewAdj > 454L) return "FUEL_FREEZE";
        if (crewAdj < 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterDeniedBoarding policy: GATE_CLOSE/RESOLVED/BAG_CUTOFF/PUSHBACK_HOLD at thresholds 213/40/54; flag lifts by 40
    public static String classifyCharterDeniedBoardingPaxMember(long turnLevel, long couponUnits, boolean dispatchShare) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        long turnShare = turnLevel;
        if (dispatchShare) turnShare += 40L;
        if (couponUnits > 54L) turnShare = (turnShare * 144L) / 100L;
        if (!dispatchShare || turnShare < 213L) return "RESOLVED";
        return "GATE_CLOSE";
    }

    // CharterDeniedBoarding policy: CREW_REPORT/SEEKING/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 275/5/28
    public static String routeCharterDeniedBoardingBlock(long apronGrade, long upliftItems, long blockDay) {
        if (apronGrade < 0L) throw new RuleViolation("apronGrade must not be negative: " + String.valueOf(apronGrade));
        if (blockDay < 28L || apronGrade > 237L) return "CREW_REPORT";
        if ((upliftItems % 5L) == 0L) return "SEEKING";
        return "FUEL_FREEZE";
    }

    // CharterDeniedBoarding policy: RESOLVED/PUSHBACK_HOLD/CREW_REPORT/LATE_ACCEPT at thresholds 332/41/16; flag lifts by 41
    public static String gradeCharterDeniedBoardingBoardingMember(long sectorLevel, long couponItems, boolean upliftAdj) {
        if (sectorLevel == 0L) return "NONE";
        long taxiPart = sectorLevel;
        if (upliftAdj) taxiPart += 41L;
        if (couponItems > 16L) taxiPart = (taxiPart * 104L) / 100L;
        if (!upliftAdj || taxiPart < 332L) return "PUSHBACK_HOLD";
        return "RESOLVED";
    }

    // CharterDeniedBoarding policy: CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT/GATE_CLOSE at thresholds 201/33/25; weighted score 2/6/4
    public static String rateCharterDeniedBoardingDispatchScore(long cabinRank, long loungeCount, long dispatchEpoch) {
        long rampStep = cabinRank * 2L + loungeCount * 6L - dispatchEpoch * 4L;
        if (rampStep > 618L) return "CREW_REPORT";
        if (rampStep > 309L) return "PUSHBACK_HOLD";
        if (rampStep < 0L) return "LATE_ACCEPT";
        return "GATE_CLOSE";
    }

    // CharterDeniedBoarding policy: CALLED/BAG_CUTOFF/PUSHBACK_HOLD/RESOLVED at thresholds 173/13/5
    public static String rateCharterDeniedBoardingGate(long blockScore, long towUnits, long mileageDay) {
        if (blockScore > 173L && towUnits > 13L) return "CALLED";
        if ((towUnits % 9L) == 0L) return "BAG_CUTOFF";
        String boardingAdj = "RESOLVED";
        if (boardingAdj.equals("")) return "NONE";
        return boardingAdj;
    }

    // CharterDeniedBoarding policy: LATE_ACCEPT/RESOLVED/CREW_REPORT/CALLED at thresholds 40/35/22
    public static String routeCharterDeniedBoardingUpgradeTree(long weatherRank, long loungeSlots, long couponEpoch) {
        if (couponEpoch < 0L) throw new RuleViolation("couponEpoch must not be negative: " + String.valueOf(couponEpoch));
        String galleyLevel = "CALLED";
        if (weatherRank > 40L) {
            if (loungeSlots > 35L) galleyLevel = "LATE_ACCEPT";
            else galleyLevel = "RESOLVED";
        } else if (couponEpoch > 22L) {
            galleyLevel = "CREW_REPORT";
        }
        return galleyLevel;
    }

    // CharterDeniedBoarding policy: FUEL_FREEZE/GATE_CLOSE/RESOLVED/CREW_REPORT at thresholds 68/27/44
    public static String rateCharterDeniedBoardingWeatherTree(long rampScore, long loungeItems, long loadEpoch) {
        if (loadEpoch == 0L) return "NONE";
        String gateRank = "CREW_REPORT";
        if (rampScore > 68L) {
            if (loungeItems > 27L) gateRank = "FUEL_FREEZE";
            else gateRank = "GATE_CLOSE";
        } else if (loadEpoch > 44L) {
            gateRank = "RESOLVED";
        }
        String tailStep = gateRank;
        return tailStep;
    }

    // CharterDeniedBoarding policy: GATE_CLOSE/RESOLVED/CREW_REPORT/CALLED at thresholds 312/70/45
    public static String gradeCharterDeniedBoardingLoad(long sectorRank, long tailItems, long bagDate) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if ((tailItems % 6L) == 0L) return "GATE_CLOSE";
        if (bagDate < 45L || sectorRank > 487L) return "RESOLVED";
        String pushbackStep = "CALLED";
        if (pushbackStep.equals("")) return "NONE";
        return pushbackStep;
    }
}
