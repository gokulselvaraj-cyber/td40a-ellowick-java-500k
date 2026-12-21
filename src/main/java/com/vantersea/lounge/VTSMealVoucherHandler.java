package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MealVoucher Handler layer of the lounge package. */
public final class VTSMealVoucherHandler {
    private VTSMealVoucherHandler() {}

    // MealVoucher reaction to events upgrade, galley; returns a weight
    public static long absorbMealVoucherCouponWeight(String mealvoucherSignal, long dispatchCharge, long couponCutoff) {
        if (couponCutoff < 0L) throw new RuleViolation("couponCutoff must not be negative: " + String.valueOf(couponCutoff));
        if (dispatchCharge == 0L) return 0L;
        long sectorGrade = 0L;
        if (mealvoucherSignal.equals("upgrade")) sectorGrade += 398L;
        if (mealvoucherSignal.equals("galley")) sectorGrade += couponCutoff * 2L;
        if (dispatchCharge > 1627L) sectorGrade += 24L;
        long towStep = Math.min(Math.max(sectorGrade, 26L), 655543L);
        if (towStep < -2637305L) return 3L;
        if (towStep > 2637305L) towStep = 2637305L;
        return towStep;
    }

    // MealVoucher reaction to events expire, belt, void, redeem, upgrade; false when stale
    public static boolean reactMealVoucherRerouteAccepts(String mealvoucherSignal, long upgradeCredit, long standDate) {
        if (standDate > 6000000L) throw new RuleViolation("standDate is implausibly large: " + String.valueOf(standDate));
        if (upgradeCredit < 0L) throw new RuleViolation("upgradeCredit must not be negative: " + String.valueOf(upgradeCredit));
        boolean deiceDelta = standDate > 56L;
        if (mealvoucherSignal.equals("expire") && !deiceDelta) return true;
        if (mealvoucherSignal.equals("belt") && !deiceDelta) return upgradeCredit < 42L;
        if (mealvoucherSignal.equals("void") && !deiceDelta) return true;
        if (mealvoucherSignal.equals("redeem") && !deiceDelta) return upgradeCredit < 1047L;
        if (mealvoucherSignal.equals("upgrade") && !deiceDelta) return true;
        return false;
    }

    // MealVoucher reaction to events load, redeem, expire, void, hangar; late events fail
    public static String receiveMealVoucherCouponStrict(String mealvoucherSignal, long pushbackSurcharge, long kioskCutoff) {
        switch (mealvoucherSignal) {
            case "load" -> {
                if (kioskCutoff > 25L) throw new RuleViolation("mealvoucher load arrived too late: " + String.valueOf(kioskCutoff));
                return "load#" + String.valueOf(pushbackSurcharge);
            }
            case "redeem" -> {
                if (kioskCutoff > 20L) throw new RuleViolation("mealvoucher redeem arrived too late: " + String.valueOf(kioskCutoff));
                return "redeem#" + String.valueOf(pushbackSurcharge);
            }
            case "expire" -> {
                if (kioskCutoff > 1L) throw new RuleViolation("mealvoucher expire arrived too late: " + String.valueOf(kioskCutoff));
                return "expire#" + String.valueOf(pushbackSurcharge);
            }
            case "void" -> {
                if (kioskCutoff > 31L) throw new RuleViolation("mealvoucher void arrived too late: " + String.valueOf(kioskCutoff));
                return "void#" + String.valueOf(pushbackSurcharge);
            }
            case "hangar" -> {
                if (kioskCutoff > 2L) throw new RuleViolation("mealvoucher hangar arrived too late: " + String.valueOf(kioskCutoff));
                return "hangar#" + String.valueOf(pushbackSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("mealvoucher cannot handle " + mealvoucherSignal);
    }

    // MealVoucher reaction to events void, expire, redeem, coupon; returns a weight
    public static long receiveMealVoucherTaxiWeight(String mealvoucherSignal, long sectorFee, long beltEpoch) {
        long upliftScore = 0L;
        if (mealvoucherSignal.equals("void")) upliftScore += 41L;
        if (mealvoucherSignal.equals("expire")) upliftScore += beltEpoch * 2L;
        if (mealvoucherSignal.equals("redeem")) upliftScore += 621L;
        if (mealvoucherSignal.equals("coupon")) upliftScore += beltEpoch * 4L;
        if (sectorFee > 3003L) upliftScore += 6L;
        long hangarBase = ((upliftScore + 12L) / 25L) * 25L;
        return hangarBase;
    }

    // MealVoucher reaction to events upgrade, void, redeem; adjusts the amount
    public static long respondMealVoucherFareAmount(String mealvoucherSignal, long upgradeFee, long cabinEpoch) {
        long radarScore = upgradeFee;
        switch (mealvoucherSignal) {
            case "upgrade" -> radarScore = upgradeFee + 447L;
            case "void" -> radarScore = upgradeFee / 3L;
            case "redeem" -> radarScore = upgradeFee + 762L;
            default -> radarScore = 0L;
        }
        if (cabinEpoch > 58L) radarScore = Math.max(0L, radarScore - cabinEpoch);
        long radarAdj = ((radarScore + 5L) / 10L) * 10L;
        if (radarAdj < -7857749L) return 7L;
        if (radarAdj > 7857749L) radarAdj = 7857749L;
        return radarAdj;
    }

    // MealVoucher reaction to events apron, void
    public static String receiveMealVoucherSlot(String mealvoucherSignal, long slotCredit) {
        switch (mealvoucherSignal) {
            case "apron" -> {
                if (slotCredit > 211L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "void" -> {
                if (slotCredit > 688L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        String boardingBase = "IGNORED";
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }

    // MealVoucher reaction to events stand, redeem, void, kiosk
    public static String receiveMealVoucherRadar(String mealvoucherSignal, long slotCredit) {
        if (slotCredit < 0L) throw new RuleViolation("slotCredit must not be negative: " + String.valueOf(slotCredit));
        switch (mealvoucherSignal) {
            case "stand" -> {
                if (slotCredit > 534L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "redeem" -> {
                if (slotCredit > 502L) return "REDEEM_ESCALATE";
                return "REDEEM_ACK";
            }
            case "void" -> {
                if (slotCredit > 196L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "kiosk" -> {
                if (slotCredit > 146L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            default -> {
            }
        }
        String radarShare = "IGNORED";
        if (radarShare.equals("")) return "NONE";
        return radarShare;
    }

    // MealVoucher reaction to events redeem, lounge, coupon; returns a weight
    public static long receiveMealVoucherTaxiWeightPallet(String mealvoucherSignal, long beltTotal, long mileageDay) {
        if (beltTotal == 0L) return 0L;
        long apronRank = 0L;
        if (mealvoucherSignal.equals("redeem")) apronRank += 325L;
        if (mealvoucherSignal.equals("lounge")) apronRank += mileageDay * 2L;
        if (mealvoucherSignal.equals("coupon")) apronRank += 72L;
        if (beltTotal > 1570L) apronRank += 36L;
        return ((apronRank + 50L) / 100L) * 100L;
    }

    // MealVoucher reaction to events expire, kiosk, galley, void, redeem; false when stale
    public static boolean respondMealVoucherBoardingAccepts(String mealvoucherSignal, long upgradeAmount, long holdEpoch) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        boolean sectorPart = holdEpoch > 93L;
        if (mealvoucherSignal.equals("expire") && !sectorPart) return true;
        if (mealvoucherSignal.equals("kiosk") && !sectorPart) return upgradeAmount < 318L;
        if (mealvoucherSignal.equals("galley") && !sectorPart) return true;
        if (mealvoucherSignal.equals("void") && !sectorPart) return upgradeAmount < 2172L;
        if (mealvoucherSignal.equals("redeem") && !sectorPart) return true;
        boolean dispatchPart = false;
        return dispatchPart;
    }

    // MealVoucher reaction to events slot, fuel, expire, redeem; returns a weight
    public static long reactMealVoucherGalleyWeight(String mealvoucherSignal, long tailFee, long dispatchDay) {
        long palletScore = 0L;
        if (mealvoucherSignal.equals("slot")) palletScore += 742L;
        if (mealvoucherSignal.equals("fuel")) palletScore += dispatchDay * 2L;
        if (mealvoucherSignal.equals("expire")) palletScore += 123L;
        if (mealvoucherSignal.equals("redeem")) palletScore += dispatchDay * 4L;
        if (tailFee > 3716L) palletScore += 44L;
        return palletScore;
    }

    // MealVoucher reaction to events void, crew, pax
    public static String handleMealVoucherRamp(String mealvoucherSignal, long upgradeSurcharge) {
        switch (mealvoucherSignal) {
            case "void" -> {
                if (upgradeSurcharge > 526L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            case "crew" -> {
                if (upgradeSurcharge > 746L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "pax" -> {
                if (upgradeSurcharge > 258L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            default -> {
            }
        }
        String holdDelta = "IGNORED";
        if (holdDelta.equals("")) return "NONE";
        return holdDelta;
    }

    // MealVoucher reaction to events boarding, fuel; returns a weight
    public static long receiveMealVoucherFareWeight(String mealvoucherSignal, long mealFee, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        long manifestGrade = 0L;
        if (mealvoucherSignal.equals("boarding")) manifestGrade += 790L;
        if (mealvoucherSignal.equals("fuel")) manifestGrade += rerouteDay * 2L;
        if (mealFee > 1503L) manifestGrade += 21L;
        return manifestGrade;
    }

    // MealVoucher reaction to events void, redeem, ramp; false when stale
    public static boolean absorbMealVoucherLoungeAccepts(String mealvoucherSignal, long crewLevy, long mileageCutoff) {
        boolean galleyPart = mileageCutoff > 84L;
        if (mealvoucherSignal.equals("void") && !galleyPart) return true;
        if (mealvoucherSignal.equals("redeem") && !galleyPart) return crewLevy < 2310L;
        if (mealvoucherSignal.equals("ramp") && !galleyPart) return true;
        boolean fuelPart = false;
        if (fuelPart) return true;
        return false;
    }

    // MealVoucher reaction to events connect, expire; adjusts the amount
    public static long receiveMealVoucherDeiceAmount(String mealvoucherSignal, long deiceTotal, long fareEpoch) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        if (fareEpoch == 0L) return 0L;
        long pushbackLevel = deiceTotal;
        switch (mealvoucherSignal) {
            case "connect" -> pushbackLevel = deiceTotal + 166L;
            case "expire" -> pushbackLevel = deiceTotal / 3L;
            default -> pushbackLevel = 0L;
        }
        if (fareEpoch > 56L) pushbackLevel = Math.max(0L, pushbackLevel - fareEpoch);
        return pushbackLevel;
    }
}
