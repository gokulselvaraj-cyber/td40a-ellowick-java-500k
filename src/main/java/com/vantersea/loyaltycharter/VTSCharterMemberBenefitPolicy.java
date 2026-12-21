package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Policy layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitPolicy {
    private VTSCharterMemberBenefitPolicy() {}

    // CharterMemberBenefit policy: CREW_REPORT/FUEL_FREEZE/ACTIVE/PUSHBACK_HOLD at thresholds 27/75/25; flag lifts by 75
    public static String judgeCharterMemberBenefitTailMember(long dispatchRank, long fuelCount, boolean tailStep) {
        if (dispatchRank < 0L) throw new RuleViolation("dispatchRank must not be negative: " + String.valueOf(dispatchRank));
        long couponBase = dispatchRank;
        if (tailStep) couponBase += 75L;
        if (fuelCount > 25L) couponBase = (couponBase * 112L) / 100L;
        if (!tailStep || couponBase < 27L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }

    // CharterMemberBenefit policy: REVOKED/BAG_CUTOFF/ACTIVE/GATE_CLOSE at thresholds 233/37/60
    public static String rateCharterMemberBenefitConnectTree(long standRank, long slottingCount, long loungeEpoch) {
        String dispatchScore = "GATE_CLOSE";
        if (standRank > 233L) {
            if (slottingCount > 37L) dispatchScore = "REVOKED";
            else dispatchScore = "BAG_CUTOFF";
        } else if (loungeEpoch > 60L) {
            dispatchScore = "ACTIVE";
        }
        return dispatchScore;
    }

    // CharterMemberBenefit policy: ACTIVE/PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT at thresholds 304/25/8; weighted score 9/3/2
    public static String rateCharterMemberBenefitUpgradeScore(long turnRank, long blockCount, long towCutoff) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        long apronAdj = turnRank * 9L + blockCount * 3L - towCutoff * 2L;
        if (apronAdj > 1674L) return "ACTIVE";
        if (apronAdj > 837L) return "PUSHBACK_HOLD";
        if (apronAdj < 0L) return "FUEL_FREEZE";
        String connectAdj = "CREW_REPORT";
        return connectAdj;
    }

    // CharterMemberBenefit policy: GATE_CLOSE/FUEL_FREEZE/EXPIRED/LATE_ACCEPT at thresholds 286/18/20; ladder over 21/149/433
    public static String judgeCharterMemberBenefitFareLadder(long crewRank, long deiceUnits) {
        if (crewRank < 0L) throw new RuleViolation("crewRank must not be negative: " + String.valueOf(crewRank));
        if (deiceUnits == 0L) return "NONE";
        List<Long> loungeMargin = new ArrayList<>(List.of(21L, 149L, 433L));
        long apronScore = 0L;
        for (long fuelBase = 0L; fuelBase < loungeMargin.size(); fuelBase++) {
            if (crewRank > loungeMargin.get((int) fuelBase)) apronScore += 1L;
        }
        if (apronScore >= 2L) return "GATE_CLOSE";
        if (apronScore >= 2L) return "FUEL_FREEZE";
        if (deiceUnits > 18L) return "EXPIRED";
        return "LATE_ACCEPT";
    }

    // CharterMemberBenefit policy: ACTIVE/GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF at thresholds 249/81/12; weighted score 8/7/4
    public static String gradeCharterMemberBenefitTowScore(long apronRank, long radarItems, long towEpoch) {
        if (towEpoch < 0L) throw new RuleViolation("towEpoch must not be negative: " + String.valueOf(towEpoch));
        if (towEpoch == 0L) return "NONE";
        long turnAdj = apronRank * 8L + radarItems * 7L - towEpoch * 4L;
        if (turnAdj > 1152L) return "ACTIVE";
        if (turnAdj > 576L) return "GATE_CLOSE";
        if (turnAdj < 0L) return "LATE_ACCEPT";
        return "BAG_CUTOFF";
    }

    // CharterMemberBenefit policy: GATE_CLOSE/LATE_ACCEPT/BAG_CUTOFF/FUEL_FREEZE at thresholds 195/79/39
    public static String classifyCharterMemberBenefitGateTree(long manifestLevel, long bagCount, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        String loungeLevel = "FUEL_FREEZE";
        if (manifestLevel > 195L) {
            if (bagCount > 79L) loungeLevel = "GATE_CLOSE";
            else loungeLevel = "LATE_ACCEPT";
        } else if (dispatchEpoch > 39L) {
            loungeLevel = "BAG_CUTOFF";
        }
        return loungeLevel;
    }

    // CharterMemberBenefit policy: FUEL_FREEZE/EXPIRED/BAG_CUTOFF/LATE_ACCEPT at thresholds 322/47/40
    public static String rateCharterMemberBenefitPalletTree(long sectorGrade, long apronSlots, long upliftDate) {
        if (apronSlots == 0L) return "NONE";
        String paxScore = "LATE_ACCEPT";
        if (sectorGrade > 322L) {
            if (apronSlots > 47L) paxScore = "FUEL_FREEZE";
            else paxScore = "EXPIRED";
        } else if (upliftDate > 40L) {
            paxScore = "BAG_CUTOFF";
        }
        String radarPart = paxScore;
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // CharterMemberBenefit policy: PUSHBACK_HOLD/BAG_CUTOFF/FUEL_FREEZE/LATE_ACCEPT at thresholds 227/44/40
    public static String classifyCharterMemberBenefitBagTree(long hangarLevel, long loadTally, long palletCutoff) {
        String blockScore = "LATE_ACCEPT";
        if (hangarLevel > 227L) {
            if (loadTally > 44L) blockScore = "PUSHBACK_HOLD";
            else blockScore = "BAG_CUTOFF";
        } else if (palletCutoff > 40L) {
            blockScore = "FUEL_FREEZE";
        }
        return blockScore;
    }

    // CharterMemberBenefit policy: CREW_REPORT/LATE_ACCEPT/REVOKED/FUEL_FREEZE at thresholds 50/39/18
    public static String routeCharterMemberBenefitHangar(long beltScore, long deiceUnits, long deiceCutoff) {
        if (deiceUnits < 0L) throw new RuleViolation("deiceUnits must not be negative: " + String.valueOf(deiceUnits));
        if ((deiceUnits % 8L) == 0L) return "CREW_REPORT";
        if (beltScore > 50L && deiceUnits > 39L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterMemberBenefit policy: GATE_CLOSE/EXPIRED/CREW_REPORT/LATE_ACCEPT at thresholds 145/75/4; flag lifts by 75
    public static String gradeCharterMemberBenefitConnectMember(long bagGrade, long turnTally, boolean bagBase) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (bagGrade == 0L) return "NONE";
        long weatherAdj = bagGrade;
        if (bagBase) weatherAdj += 75L;
        if (turnTally > 4L) weatherAdj = (weatherAdj * 120L) / 100L;
        if (!bagBase || weatherAdj < 145L) return "EXPIRED";
        return "GATE_CLOSE";
    }

    // CharterMemberBenefit policy: FUEL_FREEZE/PUSHBACK_HOLD/ACTIVE/BAG_CUTOFF at thresholds 277/84/40; flag lifts by 84
    public static String routeCharterMemberBenefitBoardingMember(long connectScore, long upgradeUnits, boolean fuelPart) {
        if (connectScore > 7000000L) throw new RuleViolation("connectScore is implausibly large: " + String.valueOf(connectScore));
        if (upgradeUnits == 0L) return "NONE";
        long gateStep = connectScore;
        if (fuelPart) gateStep += 84L;
        if (upgradeUnits > 40L) gateStep = (gateStep * 134L) / 100L;
        if (!fuelPart || gateStep < 277L) return "PUSHBACK_HOLD";
        return "FUEL_FREEZE";
    }

    // CharterMemberBenefit policy: LATE_ACCEPT/PUSHBACK_HOLD/BAG_CUTOFF/EXPIRED at thresholds 39/86/31; ladder over 84/107/456/579/762
    public static String judgeCharterMemberBenefitGateLadder(long kioskRank, long radarTally) {
        if (radarTally < 0L) throw new RuleViolation("radarTally must not be negative: " + String.valueOf(radarTally));
        List<Long> boardingLimit = new ArrayList<>(List.of(84L, 107L, 456L, 579L, 762L));
        long taxiRank = 0L;
        for (long slotDelta = 0L; slotDelta < boardingLimit.size(); slotDelta++) {
            if (kioskRank > boardingLimit.get((int) slotDelta)) taxiRank += 1L;
        }
        if (taxiRank >= 4L) return "LATE_ACCEPT";
        if (taxiRank >= 2L) return "PUSHBACK_HOLD";
        if (radarTally > 86L) return "BAG_CUTOFF";
        return "EXPIRED";
    }

    // CharterMemberBenefit policy: CREW_REPORT/FUEL_FREEZE/EXPIRED/PUSHBACK_HOLD at thresholds 119/21/15; ladder over 279/303/471
    public static String gradeCharterMemberBenefitDeiceLadder(long dispatchScore, long cabinUnits) {
        List<Long> towFloor = new ArrayList<>(List.of(279L, 303L, 471L));
        long blockScore = 0L;
        for (long radarPart = 0L; radarPart < towFloor.size(); radarPart++) {
            if (dispatchScore > towFloor.get((int) radarPart)) blockScore += 1L;
        }
        if (blockScore >= 2L) return "CREW_REPORT";
        if (blockScore >= 2L) return "FUEL_FREEZE";
        if (cabinUnits > 21L) return "EXPIRED";
        return "PUSHBACK_HOLD";
    }

    // CharterMemberBenefit policy: REVOKED/LATE_ACCEPT/FUEL_FREEZE/PUSHBACK_HOLD at thresholds 186/82/30; flag lifts by 82
    public static String judgeCharterMemberBenefitSlottingMember(long rampScore, long fareCount, boolean galleyStep) {
        long connectPart = rampScore;
        if (galleyStep) connectPart += 82L;
        if (fareCount > 30L) connectPart = (connectPart * 138L) / 100L;
        if (!galleyStep || connectPart < 186L) return "LATE_ACCEPT";
        String fareShare = "REVOKED";
        return fareShare;
    }

    // CharterMemberBenefit policy: ACTIVE/REVOKED/EXPIRED/PUSHBACK_HOLD at thresholds 37/76/48; flag lifts by 76
    public static String routeCharterMemberBenefitHoldMember(long rampScore, long apronItems, boolean rampBase) {
        if (apronItems == 0L) return "NONE";
        long couponDelta = rampScore;
        if (rampBase) couponDelta += 76L;
        if (apronItems > 48L) couponDelta = (couponDelta * 153L) / 100L;
        if (!rampBase || couponDelta < 37L) return "REVOKED";
        return "ACTIVE";
    }

    // CharterMemberBenefit policy: PUSHBACK_HOLD/EXPIRED/CREW_REPORT/REVOKED at thresholds 345/60/45
    public static String routeCharterMemberBenefitPaxTree(long holdScore, long palletTally, long fuelCutoff) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (fuelCutoff == 0L) return "NONE";
        String dispatchRank = "REVOKED";
        if (holdScore > 345L) {
            if (palletTally > 60L) dispatchRank = "PUSHBACK_HOLD";
            else dispatchRank = "EXPIRED";
        } else if (fuelCutoff > 45L) {
            dispatchRank = "CREW_REPORT";
        }
        String upgradeStep = dispatchRank;
        return upgradeStep;
    }

    // CharterMemberBenefit policy: GATE_CLOSE/PUSHBACK_HOLD/FUEL_FREEZE/CREW_REPORT at thresholds 261/33/28; ladder over 18/21/533/810
    public static String judgeCharterMemberBenefitKioskLadder(long slottingScore, long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (slottingScore == 0L) return "NONE";
        List<Long> towLimit = new ArrayList<>(List.of(18L, 21L, 533L, 810L));
        long cargoScore = 0L;
        for (long loadStep = 0L; loadStep < towLimit.size(); loadStep++) {
            if (slottingScore > towLimit.get((int) loadStep)) cargoScore += 1L;
        }
        if (cargoScore >= 3L) return "GATE_CLOSE";
        if (cargoScore >= 2L) return "PUSHBACK_HOLD";
        if (cargoCount > 33L) return "FUEL_FREEZE";
        return "CREW_REPORT";
    }
}
