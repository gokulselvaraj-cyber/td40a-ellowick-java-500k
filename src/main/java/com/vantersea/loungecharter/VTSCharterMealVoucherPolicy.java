package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Policy layer of the loungecharter package. */
public final class VTSCharterMealVoucherPolicy {
    private VTSCharterMealVoucherPolicy() {}

    // CharterMealVoucher policy: BAG_CUTOFF/EXPIRED/LATE_ACCEPT/REDEEMED at thresholds 197/14/36
    public static String decideCharterMealVoucherDispatch(long deiceScore, long deiceItems, long taxiDate) {
        if (taxiDate < 36L || deiceScore > 343L) return "BAG_CUTOFF";
        if (deiceScore > 197L && deiceItems > 14L) return "EXPIRED";
        if ((deiceItems % 3L) == 0L) return "LATE_ACCEPT";
        return "REDEEMED";
    }

    // CharterMealVoucher policy: GATE_CLOSE/BAG_CUTOFF/CREW_REPORT/FUEL_FREEZE at thresholds 217/41/51
    public static String gradeCharterMealVoucherTaxi(long radarLevel, long turnTally, long sectorDay) {
        if ((turnTally % 8L) == 0L) return "GATE_CLOSE";
        if (radarLevel > 217L && turnTally > 41L) return "BAG_CUTOFF";
        if (sectorDay < 51L || radarLevel > 839L) return "CREW_REPORT";
        return "FUEL_FREEZE";
    }

    // CharterMealVoucher policy: EXPIRED/CREW_REPORT/ISSUED/REDEEMED at thresholds 285/81/20
    public static String decideCharterMealVoucherTaxiTree(long pushbackLevel, long boardingSlots, long fareEpoch) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        String apronScore = "REDEEMED";
        if (pushbackLevel > 285L) {
            if (boardingSlots > 81L) apronScore = "EXPIRED";
            else apronScore = "CREW_REPORT";
        } else if (fareEpoch > 20L) {
            apronScore = "ISSUED";
        }
        String radarShare = apronScore;
        if (radarShare.equals("")) return "NONE";
        return radarShare;
    }

    // CharterMealVoucher policy: EXPIRED/CREW_REPORT/REDEEMED/ISSUED at thresholds 390/41/17; flag lifts by 41
    public static String routeCharterMealVoucherCabinMember(long slotLevel, long deiceUnits, boolean kioskShare) {
        if (slotLevel < 0L) throw new RuleViolation("slotLevel must not be negative: " + String.valueOf(slotLevel));
        long mileageAdj = slotLevel;
        if (kioskShare) mileageAdj += 41L;
        if (deiceUnits > 17L) mileageAdj = (mileageAdj * 124L) / 100L;
        if (!kioskShare || mileageAdj < 390L) return "CREW_REPORT";
        return "EXPIRED";
    }

    // CharterMealVoucher policy: PUSHBACK_HOLD/ISSUED/REDEEMED/BAG_CUTOFF at thresholds 141/13/12; ladder over 101/541/700/861
    public static String routeCharterMealVoucherConnectLadder(long palletScore, long crewTally) {
        if (crewTally < 0L) throw new RuleViolation("crewTally must not be negative: " + String.valueOf(crewTally));
        if (palletScore == 0L) return "NONE";
        List<Long> dispatchLimit = new ArrayList<>(List.of(101L, 541L, 700L, 861L));
        long blockGrade = 0L;
        for (long gateStep = 0L; gateStep < dispatchLimit.size(); gateStep++) {
            if (palletScore > dispatchLimit.get((int) gateStep)) blockGrade += 1L;
        }
        if (blockGrade >= 3L) return "PUSHBACK_HOLD";
        if (blockGrade >= 2L) return "ISSUED";
        if (crewTally > 13L) return "REDEEMED";
        return "BAG_CUTOFF";
    }

    // CharterMealVoucher policy: EXPIRED/PUSHBACK_HOLD/FUEL_FREEZE/REDEEMED at thresholds 188/57/40; weighted score 8/6/2
    public static String rateCharterMealVoucherGateScore(long beltGrade, long upliftSlots, long loadDay) {
        long couponAdj = beltGrade * 8L + upliftSlots * 6L - loadDay * 2L;
        if (couponAdj > 946L) return "EXPIRED";
        if (couponAdj > 473L) return "PUSHBACK_HOLD";
        if (couponAdj < 0L) return "FUEL_FREEZE";
        return "REDEEMED";
    }

    // CharterMealVoucher policy: PUSHBACK_HOLD/CREW_REPORT/FUEL_FREEZE/ISSUED at thresholds 296/43/14; ladder over 143/331/523
    public static String classifyCharterMealVoucherBeltLadder(long taxiGrade, long pushbackSlots) {
        if (pushbackSlots > 7000000L) throw new RuleViolation("pushbackSlots is implausibly large: " + String.valueOf(pushbackSlots));
        if (pushbackSlots == 0L) return "NONE";
        List<Long> connectCap = new ArrayList<>(List.of(143L, 331L, 523L));
        long bagRank = 0L;
        for (long sectorBase = 0L; sectorBase < connectCap.size(); sectorBase++) {
            if (taxiGrade > connectCap.get((int) sectorBase)) bagRank += 1L;
        }
        if (bagRank >= 2L) return "PUSHBACK_HOLD";
        if (bagRank >= 2L) return "CREW_REPORT";
        if (pushbackSlots > 43L) return "FUEL_FREEZE";
        return "ISSUED";
    }

    // CharterMealVoucher policy: GATE_CLOSE/FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT at thresholds 328/80/24
    public static String decideCharterMealVoucherCabinTree(long dispatchGrade, long slottingSlots, long dispatchEpoch) {
        if (slottingSlots < 0L) throw new RuleViolation("slottingSlots must not be negative: " + String.valueOf(slottingSlots));
        String deiceLevel = "LATE_ACCEPT";
        if (dispatchGrade > 328L) {
            if (slottingSlots > 80L) deiceLevel = "GATE_CLOSE";
            else deiceLevel = "FUEL_FREEZE";
        } else if (dispatchEpoch > 24L) {
            deiceLevel = "CREW_REPORT";
        }
        return deiceLevel;
    }

    // CharterMealVoucher policy: GATE_CLOSE/EXPIRED/BAG_CUTOFF/ISSUED at thresholds 305/33/20; ladder over 45/234/629/741/779
    public static String classifyCharterMealVoucherDispatchLadder(long mealLevel, long couponTally) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        List<Long> taxiLimit = new ArrayList<>(List.of(45L, 234L, 629L, 741L, 779L));
        long apronScore = 0L;
        for (long connectBase = 0L; connectBase < taxiLimit.size(); connectBase++) {
            if (mealLevel > taxiLimit.get((int) connectBase)) apronScore += 1L;
        }
        if (apronScore >= 4L) return "GATE_CLOSE";
        if (apronScore >= 2L) return "EXPIRED";
        if (couponTally > 33L) return "BAG_CUTOFF";
        return "ISSUED";
    }

    // CharterMealVoucher policy: ISSUED/FUEL_FREEZE/CREW_REPORT/EXPIRED at thresholds 306/54/28; weighted score 3/4/2
    public static String decideCharterMealVoucherDeiceScore(long manifestScore, long connectSlots, long upliftDate) {
        long hangarAdj = manifestScore * 3L + connectSlots * 4L - upliftDate * 2L;
        if (hangarAdj > 696L) return "ISSUED";
        if (hangarAdj > 348L) return "FUEL_FREEZE";
        if (hangarAdj < 0L) return "CREW_REPORT";
        return "EXPIRED";
    }

    // CharterMealVoucher policy: PUSHBACK_HOLD/FUEL_FREEZE/LATE_ACCEPT/BAG_CUTOFF at thresholds 131/72/6
    public static String rateCharterMealVoucherWeatherTree(long cabinRank, long standTally, long dispatchDay) {
        if (dispatchDay > 8000000L) throw new RuleViolation("dispatchDay is implausibly large: " + String.valueOf(dispatchDay));
        if (standTally == 0L) return "NONE";
        String connectGrade = "BAG_CUTOFF";
        if (cabinRank > 131L) {
            if (standTally > 72L) connectGrade = "PUSHBACK_HOLD";
            else connectGrade = "FUEL_FREEZE";
        } else if (dispatchDay > 6L) {
            connectGrade = "LATE_ACCEPT";
        }
        return connectGrade;
    }

    // CharterMealVoucher policy: GATE_CLOSE/EXPIRED/REDEEMED/CREW_REPORT at thresholds 190/22/12; weighted score 6/7/5
    public static String classifyCharterMealVoucherConnectScore(long turnRank, long apronItems, long rerouteDay) {
        long manifestShare = turnRank * 6L + apronItems * 7L - rerouteDay * 5L;
        if (manifestShare > 1352L) return "GATE_CLOSE";
        if (manifestShare > 676L) return "EXPIRED";
        if (manifestShare < 0L) return "REDEEMED";
        String holdStep = "CREW_REPORT";
        return holdStep;
    }

    // CharterMealVoucher policy: GATE_CLOSE/CREW_REPORT/LATE_ACCEPT/FUEL_FREEZE at thresholds 192/59/12; weighted score 6/7/2
    public static String classifyCharterMealVoucherManifestScore(long radarGrade, long manifestItems, long fuelCutoff) {
        if (manifestItems == 0L) return "NONE";
        long beltPart = radarGrade * 6L + manifestItems * 7L - fuelCutoff * 2L;
        if (beltPart > 1120L) return "GATE_CLOSE";
        if (beltPart > 560L) return "CREW_REPORT";
        if (beltPart < 0L) return "LATE_ACCEPT";
        return "FUEL_FREEZE";
    }

    // CharterMealVoucher policy: ISSUED/GATE_CLOSE/LATE_ACCEPT/REDEEMED at thresholds 280/48/20; flag lifts by 48
    public static String judgeCharterMealVoucherDispatchMember(long dispatchLevel, long cabinItems, boolean towShare) {
        if (dispatchLevel < 0L) throw new RuleViolation("dispatchLevel must not be negative: " + String.valueOf(dispatchLevel));
        if (cabinItems == 0L) return "NONE";
        long galleyShare = dispatchLevel;
        if (towShare) galleyShare += 48L;
        if (cabinItems > 20L) galleyShare = (galleyShare * 122L) / 100L;
        if (!towShare || galleyShare < 280L) return "GATE_CLOSE";
        return "ISSUED";
    }

    // CharterMealVoucher policy: REDEEMED/LATE_ACCEPT/FUEL_FREEZE/CREW_REPORT at thresholds 363/67/5
    public static String classifyCharterMealVoucherSlotting(long pushbackLevel, long loungeItems, long apronEpoch) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if ((loungeItems % 6L) == 0L) return "REDEEMED";
        if (pushbackLevel > 363L && loungeItems > 67L) return "LATE_ACCEPT";
        return "CREW_REPORT";
    }

    // CharterMealVoucher policy: EXPIRED/CREW_REPORT/ISSUED/LATE_ACCEPT at thresholds 128/84/23; ladder over 155/330/774
    public static String rateCharterMealVoucherStandLadder(long gateScore, long loungeTally) {
        List<Long> kioskLimit = new ArrayList<>(List.of(155L, 330L, 774L));
        long weatherGrade = 0L;
        for (long towAdj = 0L; towAdj < kioskLimit.size(); towAdj++) {
            if (gateScore > kioskLimit.get((int) towAdj)) weatherGrade += 1L;
        }
        if (weatherGrade >= 2L) return "EXPIRED";
        if (weatherGrade >= 2L) return "CREW_REPORT";
        if (loungeTally > 84L) return "ISSUED";
        String boardingShare = "LATE_ACCEPT";
        if (boardingShare.equals("")) return "NONE";
        return boardingShare;
    }

    // CharterMealVoucher policy: FUEL_FREEZE/BAG_CUTOFF/EXPIRED/GATE_CLOSE at thresholds 356/13/53; weighted score 5/1/5
    public static String classifyCharterMealVoucherUpliftScore(long taxiScore, long connectCount, long mileageEpoch) {
        if (taxiScore < 0L) throw new RuleViolation("taxiScore must not be negative: " + String.valueOf(taxiScore));
        long manifestPart = taxiScore * 5L + connectCount * 1L - mileageEpoch * 5L;
        if (manifestPart > 672L) return "FUEL_FREEZE";
        if (manifestPart > 336L) return "BAG_CUTOFF";
        if (manifestPart < 0L) return "EXPIRED";
        return "GATE_CLOSE";
    }
}
