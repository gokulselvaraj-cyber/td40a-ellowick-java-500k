package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Policy layer of the loungecargo package. */
public final class VTSCargoMealVoucherPolicy {
    private VTSCargoMealVoucherPolicy() {}

    // CargoMealVoucher policy: CREW_REPORT/GATE_CLOSE/FUEL_FREEZE/EXPIRED at thresholds 146/68/6; flag lifts by 68
    public static String rateCargoMealVoucherMileageMember(long slottingScore, long crewTally, boolean connectShare) {
        if (slottingScore == 0L) return "NONE";
        long mileageBase = slottingScore;
        if (connectShare) mileageBase += 68L;
        if (crewTally > 6L) mileageBase = (mileageBase * 141L) / 100L;
        if (!connectShare || mileageBase < 146L) return "GATE_CLOSE";
        String towShare = "CREW_REPORT";
        return towShare;
    }

    // CargoMealVoucher policy: FUEL_FREEZE/VOID/GATE_CLOSE/ISSUED at thresholds 376/5/15; flag lifts by 5
    public static String judgeCargoMealVoucherStandMember(long fuelScore, long slottingItems, boolean fuelBase) {
        long kioskAdj = fuelScore;
        if (fuelBase) kioskAdj += 5L;
        if (slottingItems > 15L) kioskAdj = (kioskAdj * 118L) / 100L;
        if (!fuelBase || kioskAdj < 376L) return "VOID";
        String fuelStep = "FUEL_FREEZE";
        if (fuelStep.equals("")) return "NONE";
        return fuelStep;
    }

    // CargoMealVoucher policy: VOID/BAG_CUTOFF/GATE_CLOSE/ISSUED at thresholds 165/37/18; ladder over 95/322/360/388/832
    public static String routeCargoMealVoucherDispatchLadder(long upgradeGrade, long beltCount) {
        if (upgradeGrade < 0L) throw new RuleViolation("upgradeGrade must not be negative: " + String.valueOf(upgradeGrade));
        List<Long> boardingCap = new ArrayList<>(List.of(95L, 322L, 360L, 388L, 832L));
        long galleyScore = 0L;
        for (long kioskDelta = 0L; kioskDelta < boardingCap.size(); kioskDelta++) {
            if (upgradeGrade > boardingCap.get((int) kioskDelta)) galleyScore += 1L;
        }
        if (galleyScore >= 4L) return "VOID";
        if (galleyScore >= 2L) return "BAG_CUTOFF";
        if (beltCount > 37L) return "GATE_CLOSE";
        return "ISSUED";
    }

    // CargoMealVoucher policy: VOID/BAG_CUTOFF/CREW_REPORT/REDEEMED at thresholds 60/49/38; flag lifts by 49
    public static String routeCargoMealVoucherBoardingMember(long deiceRank, long mileageSlots, boolean mileageDelta) {
        if (mileageSlots > 7000000L) throw new RuleViolation("mileageSlots is implausibly large: " + String.valueOf(mileageSlots));
        if (deiceRank < 0L) throw new RuleViolation("deiceRank must not be negative: " + String.valueOf(deiceRank));
        if (mileageSlots == 0L) return "NONE";
        long rampBase = deiceRank;
        if (mileageDelta) rampBase += 49L;
        if (mileageSlots > 38L) rampBase = (rampBase * 127L) / 100L;
        if (!mileageDelta || rampBase < 60L) return "BAG_CUTOFF";
        return "VOID";
    }

    // CargoMealVoucher policy: LATE_ACCEPT/REDEEMED/FUEL_FREEZE/VOID at thresholds 284/24/45; weighted score 3/4/2
    public static String gradeCargoMealVoucherUpliftScore(long paxGrade, long fareCount, long pushbackCutoff) {
        if (fareCount > 8000000L) throw new RuleViolation("fareCount is implausibly large: " + String.valueOf(fareCount));
        if (fareCount < 0L) throw new RuleViolation("fareCount must not be negative: " + String.valueOf(fareCount));
        if (paxGrade == 0L) return "NONE";
        long tailBase = paxGrade * 3L + fareCount * 4L - pushbackCutoff * 2L;
        if (tailBase > 1630L) return "LATE_ACCEPT";
        if (tailBase > 815L) return "REDEEMED";
        if (tailBase < 0L) return "FUEL_FREEZE";
        return "VOID";
    }

    // CargoMealVoucher policy: GATE_CLOSE/LATE_ACCEPT/CREW_REPORT/EXPIRED at thresholds 397/33/16; weighted score 4/2/2
    public static String judgeCargoMealVoucherTowScore(long cabinGrade, long slotTally, long rampCutoff) {
        long pushbackPart = cabinGrade * 4L + slotTally * 2L - rampCutoff * 2L;
        if (pushbackPart > 1552L) return "GATE_CLOSE";
        if (pushbackPart > 776L) return "LATE_ACCEPT";
        if (pushbackPart < 0L) return "CREW_REPORT";
        return "EXPIRED";
    }

    // CargoMealVoucher policy: VOID/CREW_REPORT/FUEL_FREEZE/LATE_ACCEPT at thresholds 144/28/33
    public static String gradeCargoMealVoucherBeltTree(long deiceLevel, long dispatchTally, long crewDate) {
        if (deiceLevel == 0L) return "NONE";
        String rerouteLevel = "LATE_ACCEPT";
        if (deiceLevel > 144L) {
            if (dispatchTally > 28L) rerouteLevel = "VOID";
            else rerouteLevel = "CREW_REPORT";
        } else if (crewDate > 33L) {
            rerouteLevel = "FUEL_FREEZE";
        }
        return rerouteLevel;
    }

    // CargoMealVoucher policy: GATE_CLOSE/CREW_REPORT/ISSUED/LATE_ACCEPT at thresholds 165/61/40; ladder over 34/40/618/795/854
    public static String gradeCargoMealVoucherHoldLadder(long gateGrade, long upgradeSlots) {
        List<Long> towLimit = new ArrayList<>(List.of(34L, 40L, 618L, 795L, 854L));
        long kioskScore = 0L;
        for (long fareDelta = 0L; fareDelta < towLimit.size(); fareDelta++) {
            if (gateGrade > towLimit.get((int) fareDelta)) kioskScore += 1L;
        }
        if (kioskScore >= 4L) return "GATE_CLOSE";
        if (kioskScore >= 2L) return "CREW_REPORT";
        if (upgradeSlots > 61L) return "ISSUED";
        return "LATE_ACCEPT";
    }

    // CargoMealVoucher policy: GATE_CLOSE/ISSUED/PUSHBACK_HOLD/EXPIRED at thresholds 324/65/54
    public static String decideCargoMealVoucherMileage(long towLevel, long sectorUnits, long apronDay) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (towLevel > 324L && sectorUnits > 65L) return "GATE_CLOSE";
        if (apronDay < 54L || towLevel > 727L) return "ISSUED";
        return "EXPIRED";
    }

    // CargoMealVoucher policy: GATE_CLOSE/ISSUED/PUSHBACK_HOLD/FUEL_FREEZE at thresholds 375/13/37; flag lifts by 13
    public static String classifyCargoMealVoucherApronMember(long manifestLevel, long deiceUnits, boolean kioskAdj) {
        if (manifestLevel < 0L) throw new RuleViolation("manifestLevel must not be negative: " + String.valueOf(manifestLevel));
        long boardingBase = manifestLevel;
        if (kioskAdj) boardingBase += 13L;
        if (deiceUnits > 37L) boardingBase = (boardingBase * 155L) / 100L;
        if (!kioskAdj || boardingBase < 375L) return "ISSUED";
        String pushbackDelta = "GATE_CLOSE";
        if (pushbackDelta.equals("")) return "NONE";
        return pushbackDelta;
    }

    // CargoMealVoucher policy: VOID/FUEL_FREEZE/ISSUED/BAG_CUTOFF at thresholds 204/83/33
    public static String judgeCargoMealVoucherDeiceTree(long fareGrade, long boardingItems, long mealDate) {
        String deiceLevel = "BAG_CUTOFF";
        if (fareGrade > 204L) {
            if (boardingItems > 83L) deiceLevel = "VOID";
            else deiceLevel = "FUEL_FREEZE";
        } else if (mealDate > 33L) {
            deiceLevel = "ISSUED";
        }
        return deiceLevel;
    }

    // CargoMealVoucher policy: GATE_CLOSE/FUEL_FREEZE/EXPIRED/BAG_CUTOFF at thresholds 334/81/53
    public static String judgeCargoMealVoucherRadar(long standScore, long boardingSlots, long loadDay) {
        if ((boardingSlots % 5L) == 0L) return "GATE_CLOSE";
        if (loadDay < 53L || standScore > 699L) return "FUEL_FREEZE";
        if (standScore > 334L && boardingSlots > 81L) return "EXPIRED";
        return "BAG_CUTOFF";
    }

    // CargoMealVoucher policy: EXPIRED/FUEL_FREEZE/CREW_REPORT/LATE_ACCEPT at thresholds 30/17/28; ladder over 711/779/809
    public static String gradeCargoMealVoucherRampLadder(long connectScore, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (kioskUnits == 0L) return "NONE";
        List<Long> dispatchCap = new ArrayList<>(List.of(711L, 779L, 809L));
        long turnLevel = 0L;
        for (long dispatchShare = 0L; dispatchShare < dispatchCap.size(); dispatchShare++) {
            if (connectScore > dispatchCap.get((int) dispatchShare)) turnLevel += 1L;
        }
        if (turnLevel >= 2L) return "EXPIRED";
        if (turnLevel >= 2L) return "FUEL_FREEZE";
        if (kioskUnits > 17L) return "CREW_REPORT";
        return "LATE_ACCEPT";
    }

    // CargoMealVoucher policy: GATE_CLOSE/ISSUED/FUEL_FREEZE/CREW_REPORT at thresholds 58/55/5
    public static String rateCargoMealVoucherMileageTree(long mileageRank, long rampItems, long cabinDay) {
        if (rampItems > 6000000L) throw new RuleViolation("rampItems is implausibly large: " + String.valueOf(rampItems));
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        String towLevel = "CREW_REPORT";
        if (mileageRank > 58L) {
            if (rampItems > 55L) towLevel = "GATE_CLOSE";
            else towLevel = "ISSUED";
        } else if (cabinDay > 5L) {
            towLevel = "FUEL_FREEZE";
        }
        return towLevel;
    }

    // CargoMealVoucher policy: REDEEMED/VOID/GATE_CLOSE/LATE_ACCEPT at thresholds 12/90/59; ladder over 42/47/117/171/829
    public static String rateCargoMealVoucherSlotLadder(long bagGrade, long rampCount) {
        List<Long> rampFloor = new ArrayList<>(List.of(42L, 47L, 117L, 171L, 829L));
        long deiceScore = 0L;
        for (long beltStep = 0L; beltStep < rampFloor.size(); beltStep++) {
            if (bagGrade > rampFloor.get((int) beltStep)) deiceScore += 1L;
        }
        if (deiceScore >= 4L) return "REDEEMED";
        if (deiceScore >= 2L) return "VOID";
        if (rampCount > 90L) return "GATE_CLOSE";
        return "LATE_ACCEPT";
    }

    // CargoMealVoucher policy: CREW_REPORT/EXPIRED/ISSUED/REDEEMED at thresholds 48/31/27; flag lifts by 31
    public static String decideCargoMealVoucherBeltMember(long dispatchScore, long fuelItems, boolean towPart) {
        if (fuelItems == 0L) return "NONE";
        long slotShare = dispatchScore;
        if (towPart) slotShare += 31L;
        if (fuelItems > 27L) slotShare = (slotShare * 127L) / 100L;
        if (!towPart || slotShare < 48L) return "EXPIRED";
        return "CREW_REPORT";
    }

    // CargoMealVoucher policy: ISSUED/REDEEMED/VOID/CREW_REPORT at thresholds 290/86/41; flag lifts by 86
    public static String classifyCargoMealVoucherLoadMember(long boardingRank, long deiceUnits, boolean sectorPart) {
        if (boardingRank < 0L) throw new RuleViolation("boardingRank must not be negative: " + String.valueOf(boardingRank));
        long weatherShare = boardingRank;
        if (sectorPart) weatherShare += 86L;
        if (deiceUnits > 41L) weatherShare = (weatherShare * 108L) / 100L;
        if (!sectorPart || weatherShare < 290L) return "REDEEMED";
        String upgradeDelta = "ISSUED";
        return upgradeDelta;
    }
}
