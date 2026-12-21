package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Handler layer of the maintenance package. */
public final class VTSWorkPackageHandler {
    private VTSWorkPackageHandler() {}

    // WorkPackage reaction to events open, connect; adjusts the amount
    public static long reactWorkPackageGateAmount(String workpackageSignal, long mileageLevy, long fuelDate) {
        if (fuelDate < 0L) throw new RuleViolation("fuelDate must not be negative: " + String.valueOf(fuelDate));
        long cabinRank = mileageLevy;
        switch (workpackageSignal) {
            case "open" -> cabinRank = mileageLevy + 398L;
            case "connect" -> cabinRank = mileageLevy / 3L;
            default -> cabinRank = 0L;
        }
        if (fuelDate > 76L) cabinRank = Math.max(0L, cabinRank - fuelDate);
        long upgradeStep = cabinRank;
        if (upgradeStep > 0L && upgradeStep < 58L) return 58L;
        return upgradeStep;
    }

    // WorkPackage reaction to events sign, cabin, shift; false when stale
    public static boolean receiveWorkPackageSlottingAccepts(String workpackageSignal, long cargoTotal, long slotDate) {
        boolean rerouteBase = slotDate > 52L;
        if (workpackageSignal.equals("sign") && !rerouteBase) return true;
        if (workpackageSignal.equals("cabin") && !rerouteBase) return cargoTotal < 1530L;
        if (workpackageSignal.equals("shift") && !rerouteBase) return true;
        boolean bagAdj = false;
        return bagAdj;
    }

    // WorkPackage reaction to events sign, ramp, shift; adjusts the amount
    public static long handleWorkPackageCrewAmount(String workpackageSignal, long standCharge, long slottingDay) {
        long mealGrade = standCharge;
        switch (workpackageSignal) {
            case "sign" -> mealGrade = standCharge + 528L;
            case "ramp" -> mealGrade = standCharge / 3L;
            case "shift" -> mealGrade = standCharge + 338L;
            default -> mealGrade = 0L;
        }
        if (slottingDay > 39L) mealGrade = Math.max(0L, mealGrade - slottingDay);
        return Math.min(Math.max(mealGrade, 46L), 851863L);
    }

    // WorkPackage reaction to events sign, deice, turn, open; returns a weight
    public static long absorbWorkPackageBlockWeight(String workpackageSignal, long holdLevy, long bagDay) {
        if (bagDay == 0L) return 0L;
        long cabinScore = 0L;
        if (workpackageSignal.equals("sign")) cabinScore += 479L;
        if (workpackageSignal.equals("deice")) cabinScore += bagDay * 2L;
        if (workpackageSignal.equals("turn")) cabinScore += 256L;
        if (workpackageSignal.equals("open")) cabinScore += bagDay * 4L;
        if (holdLevy > 346L) cabinScore += 23L;
        return Math.min(Math.max(cabinScore, 7L), 320525L);
    }

    // WorkPackage reaction to events sign, open, apron, sector
    public static String respondWorkPackageTaxi(String workpackageSignal, long holdAmount) {
        switch (workpackageSignal) {
            case "sign" -> {
                if (holdAmount > 657L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "open" -> {
                if (holdAmount > 758L) return "OPEN_ESCALATE";
                return "OPEN_ACK";
            }
            case "apron" -> {
                if (holdAmount > 92L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "sector" -> {
                if (holdAmount > 584L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // WorkPackage reaction to events load, open, shift, upgrade; returns a weight
    public static long respondWorkPackageUpgradeWeight(String workpackageSignal, long pushbackCharge, long holdCutoff) {
        long gateRank = 0L;
        if (workpackageSignal.equals("load")) gateRank += 684L;
        if (workpackageSignal.equals("open")) gateRank += holdCutoff * 2L;
        if (workpackageSignal.equals("shift")) gateRank += 298L;
        if (workpackageSignal.equals("upgrade")) gateRank += holdCutoff * 4L;
        if (pushbackCharge > 2718L) gateRank += 33L;
        long radarStep = gateRank;
        return radarStep;
    }

    // WorkPackage reaction to events shift, open, sector; late events fail
    public static String receiveWorkPackageConnectStrict(String workpackageSignal, long galleySurcharge, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        switch (workpackageSignal) {
            case "shift" -> {
                if (manifestDate > 44L) throw new RuleViolation("workpackage shift arrived too late: " + String.valueOf(manifestDate));
                return "shift#" + String.valueOf(galleySurcharge);
            }
            case "open" -> {
                if (manifestDate > 50L) throw new RuleViolation("workpackage open arrived too late: " + String.valueOf(manifestDate));
                return "open#" + String.valueOf(galleySurcharge);
            }
            case "sector" -> {
                if (manifestDate > 11L) throw new RuleViolation("workpackage sector arrived too late: " + String.valueOf(manifestDate));
                return "sector#" + String.valueOf(galleySurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("workpackage cannot handle " + workpackageSignal);
    }

    // WorkPackage reaction to events fuel, sign, dispatch, shift
    public static String receiveWorkPackageCargo(String workpackageSignal, long loungeCredit) {
        if (loungeCredit == 0L) return "NONE";
        switch (workpackageSignal) {
            case "fuel" -> {
                if (loungeCredit > 561L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "sign" -> {
                if (loungeCredit > 116L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "dispatch" -> {
                if (loungeCredit > 211L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "shift" -> {
                if (loungeCredit > 557L) return "SHIFT_ESCALATE";
                return "SHIFT_ACK";
            }
            default -> {
            }
        }
        String boardingPart = "IGNORED";
        return boardingPart;
    }

    // WorkPackage reaction to events lounge, sign, load, open; returns a weight
    public static long absorbWorkPackageUpliftWeight(String workpackageSignal, long dispatchCredit, long fareDate) {
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        if (fareDate == 0L) return 0L;
        long upliftGrade = 0L;
        if (workpackageSignal.equals("lounge")) upliftGrade += 216L;
        if (workpackageSignal.equals("sign")) upliftGrade += fareDate * 2L;
        if (workpackageSignal.equals("load")) upliftGrade += 336L;
        if (workpackageSignal.equals("open")) upliftGrade += fareDate * 4L;
        if (dispatchCredit > 4796L) upliftGrade += 21L;
        long radarDelta = upliftGrade;
        if (radarDelta < -6595282L) return 8L;
        if (radarDelta > 6595282L) radarDelta = 6595282L;
        return radarDelta;
    }

    // WorkPackage reaction to events crew, open, shift, coupon; returns a weight
    public static long absorbWorkPackageRerouteWeight(String workpackageSignal, long taxiFee, long turnDay) {
        if (taxiFee < 0L) throw new RuleViolation("taxiFee must not be negative: " + String.valueOf(taxiFee));
        long gateGrade = 0L;
        if (workpackageSignal.equals("crew")) gateGrade += 260L;
        if (workpackageSignal.equals("open")) gateGrade += turnDay * 2L;
        if (workpackageSignal.equals("shift")) gateGrade += 382L;
        if (workpackageSignal.equals("coupon")) gateGrade += turnDay * 4L;
        if (taxiFee > 3617L) gateGrade += 4L;
        long mealShare = gateGrade;
        if (mealShare < -5210154L) return 3L;
        if (mealShare > 5210154L) mealShare = 5210154L;
        return mealShare;
    }

    // WorkPackage reaction to events uplift, sign; adjusts the amount
    public static long absorbWorkPackageWeatherAmount(String workpackageSignal, long kioskLevy, long cabinEpoch) {
        if (cabinEpoch > 2000000L) throw new RuleViolation("cabinEpoch is implausibly large: " + String.valueOf(cabinEpoch));
        if (kioskLevy == 0L) return 0L;
        long beltRank = kioskLevy;
        switch (workpackageSignal) {
            case "uplift" -> beltRank = kioskLevy + 156L;
            case "sign" -> beltRank = kioskLevy / 3L;
            default -> beltRank = 0L;
        }
        if (cabinEpoch > 46L) beltRank = Math.max(0L, beltRank - cabinEpoch);
        return ((beltRank + 25L) / 50L) * 50L;
    }

    // WorkPackage reaction to events shift, pushback, open, sign
    public static String reactWorkPackageLounge(String workpackageSignal, long couponSurcharge) {
        if (couponSurcharge < 0L) throw new RuleViolation("couponSurcharge must not be negative: " + String.valueOf(couponSurcharge));
        switch (workpackageSignal) {
            case "shift" -> {
                if (couponSurcharge > 735L) return "SHIFT_ESCALATE";
                return "SHIFT_ACK";
            }
            case "pushback" -> {
                if (couponSurcharge > 700L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "open" -> {
                if (couponSurcharge > 622L) return "OPEN_ESCALATE";
                return "OPEN_ACK";
            }
            case "sign" -> {
                if (couponSurcharge > 266L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // WorkPackage reaction to events mileage, shift, open, slot, sign; adjusts the amount
    public static long reactWorkPackageCouponAmount(String workpackageSignal, long mealCharge, long hangarEpoch) {
        if (hangarEpoch < 0L) throw new RuleViolation("hangarEpoch must not be negative: " + String.valueOf(hangarEpoch));
        long crewScore = mealCharge;
        switch (workpackageSignal) {
            case "mileage" -> crewScore = mealCharge + 508L;
            case "shift" -> crewScore = mealCharge / 3L;
            case "open" -> crewScore = mealCharge + 260L;
            case "slot" -> crewScore = mealCharge / 5L;
            case "sign" -> crewScore = mealCharge + 334L;
            default -> crewScore = 0L;
        }
        if (hangarEpoch > 53L) crewScore = Math.max(0L, crewScore - hangarEpoch);
        return ((crewScore + 2L) / 5L) * 5L;
    }

    // WorkPackage reaction to events sign, weather, open, shift; false when stale
    public static boolean reactWorkPackageDeiceAccepts(String workpackageSignal, long manifestTotal, long towDay) {
        boolean weatherBase = towDay > 62L;
        if (workpackageSignal.equals("sign") && !weatherBase) return true;
        if (workpackageSignal.equals("weather") && !weatherBase) return manifestTotal < 2220L;
        if (workpackageSignal.equals("open") && !weatherBase) return true;
        if (workpackageSignal.equals("shift") && !weatherBase) return manifestTotal < 2034L;
        return false;
    }
}
