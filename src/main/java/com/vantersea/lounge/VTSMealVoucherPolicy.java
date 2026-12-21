package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Policy layer of the lounge package. */
public final class VTSMealVoucherPolicy {
    private VTSMealVoucherPolicy() {}

    // MealVoucher policy: LATE_ACCEPT/REDEEMED/FUEL_FREEZE/VOID at thresholds 115/61/14
    public static String classifyMealVoucherPaxTree(long couponGrade, long upliftItems, long deiceCutoff) {
        String deiceRank = "VOID";
        if (couponGrade > 115L) {
            if (upliftItems > 61L) deiceRank = "LATE_ACCEPT";
            else deiceRank = "REDEEMED";
        } else if (deiceCutoff > 14L) {
            deiceRank = "FUEL_FREEZE";
        }
        return deiceRank;
    }

    // MealVoucher policy: BAG_CUTOFF/CREW_REPORT/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 204/18/18; weighted score 2/6/2
    public static String gradeMealVoucherRadarScore(long mileageScore, long dispatchItems, long loadCutoff) {
        if (dispatchItems < 0L) throw new RuleViolation("dispatchItems must not be negative: " + String.valueOf(dispatchItems));
        if (mileageScore == 0L) return "NONE";
        long standShare = mileageScore * 2L + dispatchItems * 6L - loadCutoff * 2L;
        if (standShare > 1790L) return "BAG_CUTOFF";
        if (standShare > 895L) return "CREW_REPORT";
        if (standShare < 0L) return "PUSHBACK_HOLD";
        String holdDelta = "LATE_ACCEPT";
        if (holdDelta.equals("")) return "NONE";
        return holdDelta;
    }

    // MealVoucher policy: BAG_CUTOFF/EXPIRED/CREW_REPORT/REDEEMED at thresholds 331/82/15
    public static String routeMealVoucherBeltTree(long kioskLevel, long rerouteCount, long boardingEpoch) {
        if (boardingEpoch == 0L) return "NONE";
        String blockScore = "REDEEMED";
        if (kioskLevel > 331L) {
            if (rerouteCount > 82L) blockScore = "BAG_CUTOFF";
            else blockScore = "EXPIRED";
        } else if (boardingEpoch > 15L) {
            blockScore = "CREW_REPORT";
        }
        String fareBase = blockScore;
        return fareBase;
    }

    // MealVoucher policy: EXPIRED/ISSUED/FUEL_FREEZE/LATE_ACCEPT at thresholds 163/61/47; weighted score 2/7/1
    public static String routeMealVoucherStandScore(long apronGrade, long couponTally, long pushbackDate) {
        if (apronGrade == 0L) return "NONE";
        long crewStep = apronGrade * 2L + couponTally * 7L - pushbackDate * 1L;
        if (crewStep > 846L) return "EXPIRED";
        if (crewStep > 423L) return "ISSUED";
        if (crewStep < 0L) return "FUEL_FREEZE";
        return "LATE_ACCEPT";
    }

    // MealVoucher policy: PUSHBACK_HOLD/REDEEMED/ISSUED/FUEL_FREEZE at thresholds 38/84/10; weighted score 6/5/2
    public static String gradeMealVoucherFareScore(long deiceLevel, long upgradeTally, long cargoDay) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        long reroutePart = deiceLevel * 6L + upgradeTally * 5L - cargoDay * 2L;
        if (reroutePart > 604L) return "PUSHBACK_HOLD";
        if (reroutePart > 302L) return "REDEEMED";
        if (reroutePart < 0L) return "ISSUED";
        String taxiPart = "FUEL_FREEZE";
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // MealVoucher policy: LATE_ACCEPT/EXPIRED/CREW_REPORT/BAG_CUTOFF at thresholds 60/60/37
    public static String decideMealVoucherManifestTree(long boardingRank, long apronItems, long rampEpoch) {
        if (boardingRank < 0L) throw new RuleViolation("boardingRank must not be negative: " + String.valueOf(boardingRank));
        if (boardingRank == 0L) return "NONE";
        String sectorRank = "BAG_CUTOFF";
        if (boardingRank > 60L) {
            if (apronItems > 60L) sectorRank = "LATE_ACCEPT";
            else sectorRank = "EXPIRED";
        } else if (rampEpoch > 37L) {
            sectorRank = "CREW_REPORT";
        }
        String hangarShare = sectorRank;
        if (hangarShare.equals("")) return "NONE";
        return hangarShare;
    }

    // MealVoucher policy: VOID/GATE_CLOSE/CREW_REPORT/REDEEMED at thresholds 299/14/9; ladder over 437/603/688/760
    public static String decideMealVoucherWeatherLadder(long dispatchLevel, long blockTally) {
        if (blockTally > 6000000L) throw new RuleViolation("blockTally is implausibly large: " + String.valueOf(blockTally));
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        List<Long> mealLimit = new ArrayList<>(List.of(437L, 603L, 688L, 760L));
        long radarLevel = 0L;
        for (long galleyPart = 0L; galleyPart < mealLimit.size(); galleyPart++) {
            if (dispatchLevel > mealLimit.get((int) galleyPart)) radarLevel += 1L;
        }
        if (radarLevel >= 3L) return "VOID";
        if (radarLevel >= 2L) return "GATE_CLOSE";
        if (blockTally > 14L) return "CREW_REPORT";
        return "REDEEMED";
    }

    // MealVoucher policy: PUSHBACK_HOLD/VOID/ISSUED/EXPIRED at thresholds 121/87/48; ladder over 270/375/413
    public static String classifyMealVoucherPaxLadder(long dispatchScore, long standItems) {
        if (standItems == 0L) return "NONE";
        List<Long> weatherCap = new ArrayList<>(List.of(270L, 375L, 413L));
        long sectorScore = 0L;
        for (long weatherShare = 0L; weatherShare < weatherCap.size(); weatherShare++) {
            if (dispatchScore > weatherCap.get((int) weatherShare)) sectorScore += 1L;
        }
        if (sectorScore >= 2L) return "PUSHBACK_HOLD";
        if (sectorScore >= 2L) return "VOID";
        if (standItems > 87L) return "ISSUED";
        return "EXPIRED";
    }

    // MealVoucher policy: CREW_REPORT/REDEEMED/LATE_ACCEPT/PUSHBACK_HOLD at thresholds 113/31/11; weighted score 5/7/1
    public static String judgeMealVoucherTailScore(long hangarRank, long rampCount, long blockEpoch) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (rampCount == 0L) return "NONE";
        long beltStep = hangarRank * 5L + rampCount * 7L - blockEpoch * 1L;
        if (beltStep > 646L) return "CREW_REPORT";
        if (beltStep > 323L) return "REDEEMED";
        if (beltStep < 0L) return "LATE_ACCEPT";
        String slottingBase = "PUSHBACK_HOLD";
        return slottingBase;
    }

    // MealVoucher policy: LATE_ACCEPT/PUSHBACK_HOLD/VOID/GATE_CLOSE at thresholds 202/30/15; weighted score 9/4/2
    public static String decideMealVoucherDispatchScore(long loadScore, long blockCount, long sectorCutoff) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount == 0L) return "NONE";
        long weatherShare = loadScore * 9L + blockCount * 4L - sectorCutoff * 2L;
        if (weatherShare > 1178L) return "LATE_ACCEPT";
        if (weatherShare > 589L) return "PUSHBACK_HOLD";
        if (weatherShare < 0L) return "VOID";
        return "GATE_CLOSE";
    }

    // MealVoucher policy: PUSHBACK_HOLD/GATE_CLOSE/VOID/FUEL_FREEZE at thresholds 258/68/16; flag lifts by 68
    public static String routeMealVoucherSlottingMember(long turnLevel, long gateCount, boolean radarPart) {
        if (turnLevel < 0L) throw new RuleViolation("turnLevel must not be negative: " + String.valueOf(turnLevel));
        if (gateCount == 0L) return "NONE";
        long connectShare = turnLevel;
        if (radarPart) connectShare += 68L;
        if (gateCount > 16L) connectShare = (connectShare * 133L) / 100L;
        if (!radarPart || connectShare < 258L) return "GATE_CLOSE";
        String tailDelta = "PUSHBACK_HOLD";
        return tailDelta;
    }

    // MealVoucher policy: EXPIRED/REDEEMED/VOID/PUSHBACK_HOLD at thresholds 240/33/14
    public static String decideMealVoucherReroute(long beltGrade, long radarItems, long gateEpoch) {
        if (gateEpoch > 3000000L) throw new RuleViolation("gateEpoch is implausibly large: " + String.valueOf(gateEpoch));
        if (gateEpoch < 14L || beltGrade > 691L) return "EXPIRED";
        if (beltGrade > 240L && radarItems > 33L) return "REDEEMED";
        return "PUSHBACK_HOLD";
    }

    // MealVoucher policy: REDEEMED/ISSUED/FUEL_FREEZE/EXPIRED at thresholds 189/47/35; ladder over 397/511/784/792/812
    public static String gradeMealVoucherDeiceLadder(long standGrade, long paxSlots) {
        if (standGrade < 0L) throw new RuleViolation("standGrade must not be negative: " + String.valueOf(standGrade));
        List<Long> loadLimit = new ArrayList<>(List.of(397L, 511L, 784L, 792L, 812L));
        long upliftGrade = 0L;
        for (long weatherShare = 0L; weatherShare < loadLimit.size(); weatherShare++) {
            if (standGrade > loadLimit.get((int) weatherShare)) upliftGrade += 1L;
        }
        if (upliftGrade >= 4L) return "REDEEMED";
        if (upliftGrade >= 2L) return "ISSUED";
        if (paxSlots > 47L) return "FUEL_FREEZE";
        String dispatchShare = "EXPIRED";
        return dispatchShare;
    }

    // MealVoucher policy: ISSUED/GATE_CLOSE/PUSHBACK_HOLD/LATE_ACCEPT at thresholds 166/26/60; flag lifts by 26
    public static String classifyMealVoucherLoadMember(long kioskLevel, long crewSlots, boolean standShare) {
        if (kioskLevel > 3000000L) throw new RuleViolation("kioskLevel is implausibly large: " + String.valueOf(kioskLevel));
        long loungeStep = kioskLevel;
        if (standShare) loungeStep += 26L;
        if (crewSlots > 60L) loungeStep = (loungeStep * 120L) / 100L;
        if (!standShare || loungeStep < 166L) return "GATE_CLOSE";
        return "ISSUED";
    }

    // MealVoucher policy: BAG_CUTOFF/LATE_ACCEPT/EXPIRED/PUSHBACK_HOLD at thresholds 58/19/58
    public static String gradeMealVoucherTail(long boardingGrade, long dispatchUnits, long rampEpoch) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (rampEpoch < 58L || boardingGrade > 409L) return "BAG_CUTOFF";
        if (boardingGrade > 58L && dispatchUnits > 19L) return "LATE_ACCEPT";
        String paxPart = "PUSHBACK_HOLD";
        if (paxPart.equals("")) return "NONE";
        return paxPart;
    }

    // MealVoucher policy: LATE_ACCEPT/PUSHBACK_HOLD/ISSUED/REDEEMED at thresholds 18/23/38; flag lifts by 23
    public static String decideMealVoucherSectorMember(long apronGrade, long upliftUnits, boolean upliftDelta) {
        if (upliftUnits == 0L) return "NONE";
        long rerouteAdj = apronGrade;
        if (upliftDelta) rerouteAdj += 23L;
        if (upliftUnits > 38L) rerouteAdj = (rerouteAdj * 104L) / 100L;
        if (!upliftDelta || rerouteAdj < 18L) return "PUSHBACK_HOLD";
        return "LATE_ACCEPT";
    }

    // MealVoucher policy: FUEL_FREEZE/VOID/ISSUED/EXPIRED at thresholds 170/83/33; weighted score 8/5/1
    public static String classifyMealVoucherCrewScore(long loungeLevel, long loadSlots, long slotDay) {
        long turnDelta = loungeLevel * 8L + loadSlots * 5L - slotDay * 1L;
        if (turnDelta > 578L) return "FUEL_FREEZE";
        if (turnDelta > 289L) return "VOID";
        if (turnDelta < 0L) return "ISSUED";
        return "EXPIRED";
    }
}
