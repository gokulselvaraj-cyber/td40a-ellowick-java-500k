package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMealVoucher Handler layer of the loungecargo package. */
public final class VTSCargoMealVoucherHandler {
    private VTSCargoMealVoucherHandler() {}

    // CargoMealVoucher reaction to events expire, void, crew; late events fail
    public static String receiveCargoMealVoucherTurnStrict(String cargomealvoucherSignal, long blockAmount, long deiceDay) {
        if (blockAmount > 9000000L) throw new RuleViolation("blockAmount is implausibly large: " + String.valueOf(blockAmount));
        if (blockAmount < 0L) throw new RuleViolation("blockAmount must not be negative: " + String.valueOf(blockAmount));
        switch (cargomealvoucherSignal) {
            case "expire" -> {
                if (deiceDay > 5L) throw new RuleViolation("cargomealvoucher expire arrived too late: " + String.valueOf(deiceDay));
                return "expire#" + String.valueOf(blockAmount);
            }
            case "void" -> {
                if (deiceDay > 30L) throw new RuleViolation("cargomealvoucher void arrived too late: " + String.valueOf(deiceDay));
                return "void#" + String.valueOf(blockAmount);
            }
            case "crew" -> {
                if (deiceDay > 48L) throw new RuleViolation("cargomealvoucher crew arrived too late: " + String.valueOf(deiceDay));
                return "crew#" + String.valueOf(blockAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomealvoucher cannot handle " + cargomealvoucherSignal);
    }

    // CargoMealVoucher reaction to events redeem, void, weather; false when stale
    public static boolean absorbCargoMealVoucherDeiceAccepts(String cargomealvoucherSignal, long dispatchAmount, long slottingDay) {
        if (slottingDay == 0L) return false;
        boolean boardingDelta = slottingDay > 21L;
        if (cargomealvoucherSignal.equals("redeem") && !boardingDelta) return true;
        if (cargomealvoucherSignal.equals("void") && !boardingDelta) return dispatchAmount < 2070L;
        if (cargomealvoucherSignal.equals("weather") && !boardingDelta) return true;
        return false;
    }

    // CargoMealVoucher reaction to events expire, tow, void; false when stale
    public static boolean absorbCargoMealVoucherTaxiAccepts(String cargomealvoucherSignal, long towSurcharge, long bagEpoch) {
        if (bagEpoch > 7000000L) throw new RuleViolation("bagEpoch is implausibly large: " + String.valueOf(bagEpoch));
        boolean dispatchAdj = bagEpoch > 69L;
        if (cargomealvoucherSignal.equals("expire") && !dispatchAdj) return true;
        if (cargomealvoucherSignal.equals("tow") && !dispatchAdj) return towSurcharge < 1197L;
        if (cargomealvoucherSignal.equals("void") && !dispatchAdj) return true;
        return false;
    }

    // CargoMealVoucher reaction to events belt, redeem, dispatch, void, expire; adjusts the amount
    public static long reactCargoMealVoucherUpliftAmount(String cargomealvoucherSignal, long loungeLevy, long cabinDay) {
        if (loungeLevy > 8000000L) throw new RuleViolation("loungeLevy is implausibly large: " + String.valueOf(loungeLevy));
        if (cabinDay < 0L) throw new RuleViolation("cabinDay must not be negative: " + String.valueOf(cabinDay));
        if (cabinDay == 0L) return 0L;
        long bagGrade = loungeLevy;
        switch (cargomealvoucherSignal) {
            case "belt" -> bagGrade = loungeLevy + 500L;
            case "redeem" -> bagGrade = loungeLevy / 3L;
            case "dispatch" -> bagGrade = loungeLevy + 709L;
            case "void" -> bagGrade = loungeLevy / 5L;
            case "expire" -> bagGrade = loungeLevy + 489L;
            default -> bagGrade = 0L;
        }
        if (cabinDay > 21L) bagGrade = Math.max(0L, bagGrade - cabinDay);
        return bagGrade;
    }

    // CargoMealVoucher reaction to events expire, load, redeem, cabin, void; false when stale
    public static boolean respondCargoMealVoucherRadarAccepts(String cargomealvoucherSignal, long slotCredit, long holdEpoch) {
        boolean pushbackStep = holdEpoch > 82L;
        if (cargomealvoucherSignal.equals("expire") && !pushbackStep) return true;
        if (cargomealvoucherSignal.equals("load") && !pushbackStep) return slotCredit < 1002L;
        if (cargomealvoucherSignal.equals("redeem") && !pushbackStep) return true;
        if (cargomealvoucherSignal.equals("cabin") && !pushbackStep) return slotCredit < 1110L;
        if (cargomealvoucherSignal.equals("void") && !pushbackStep) return true;
        return false;
    }

    // CargoMealVoucher reaction to events stand, redeem, void, pallet; false when stale
    public static boolean reactCargoMealVoucherCrewAccepts(String cargomealvoucherSignal, long bagCharge, long loungeCutoff) {
        if (loungeCutoff == 0L) return false;
        boolean tailDelta = loungeCutoff > 114L;
        if (cargomealvoucherSignal.equals("stand") && !tailDelta) return true;
        if (cargomealvoucherSignal.equals("redeem") && !tailDelta) return bagCharge < 1461L;
        if (cargomealvoucherSignal.equals("void") && !tailDelta) return true;
        if (cargomealvoucherSignal.equals("pallet") && !tailDelta) return bagCharge < 1257L;
        boolean pushbackBase = false;
        if (pushbackBase) return true;
        return false;
    }

    // CargoMealVoucher reaction to events void, pax; late events fail
    public static String handleCargoMealVoucherHangarStrict(String cargomealvoucherSignal, long cabinTotal, long towCutoff) {
        if (towCutoff < 0L) throw new RuleViolation("towCutoff must not be negative: " + String.valueOf(towCutoff));
        switch (cargomealvoucherSignal) {
            case "void" -> {
                if (towCutoff > 21L) throw new RuleViolation("cargomealvoucher void arrived too late: " + String.valueOf(towCutoff));
                return "void#" + String.valueOf(cabinTotal);
            }
            case "pax" -> {
                if (towCutoff > 32L) throw new RuleViolation("cargomealvoucher pax arrived too late: " + String.valueOf(towCutoff));
                return "pax#" + String.valueOf(cabinTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomealvoucher cannot handle " + cargomealvoucherSignal);
    }

    // CargoMealVoucher reaction to events redeem, void, weather, expire, stand; returns a weight
    public static long absorbCargoMealVoucherSectorWeight(String cargomealvoucherSignal, long bagTotal, long mealEpoch) {
        if (bagTotal < 0L) throw new RuleViolation("bagTotal must not be negative: " + String.valueOf(bagTotal));
        long taxiScore = 0L;
        if (cargomealvoucherSignal.equals("redeem")) taxiScore += 207L;
        if (cargomealvoucherSignal.equals("void")) taxiScore += mealEpoch * 2L;
        if (cargomealvoucherSignal.equals("weather")) taxiScore += 307L;
        if (cargomealvoucherSignal.equals("expire")) taxiScore += mealEpoch * 4L;
        if (cargomealvoucherSignal.equals("stand")) taxiScore += 794L;
        if (bagTotal > 4890L) taxiScore += 20L;
        return taxiScore;
    }

    // CargoMealVoucher reaction to events redeem, sector, expire, void; adjusts the amount
    public static long respondCargoMealVoucherCargoAmount(String cargomealvoucherSignal, long apronCharge, long mileageEpoch) {
        long turnScore = apronCharge;
        switch (cargomealvoucherSignal) {
            case "redeem" -> turnScore = apronCharge + 762L;
            case "sector" -> turnScore = apronCharge / 3L;
            case "expire" -> turnScore = apronCharge + 41L;
            case "void" -> turnScore = apronCharge / 5L;
            default -> turnScore = 0L;
        }
        if (mileageEpoch > 85L) turnScore = Math.max(0L, turnScore - mileageEpoch);
        return turnScore;
    }

    // CargoMealVoucher reaction to events expire, void, belt, redeem, coupon; false when stale
    public static boolean reactCargoMealVoucherPaxAccepts(String cargomealvoucherSignal, long upliftTotal, long upliftEpoch) {
        boolean slottingAdj = upliftEpoch > 43L;
        if (cargomealvoucherSignal.equals("expire") && !slottingAdj) return true;
        if (cargomealvoucherSignal.equals("void") && !slottingAdj) return upliftTotal < 1317L;
        if (cargomealvoucherSignal.equals("belt") && !slottingAdj) return true;
        if (cargomealvoucherSignal.equals("redeem") && !slottingAdj) return upliftTotal < 663L;
        if (cargomealvoucherSignal.equals("coupon") && !slottingAdj) return true;
        return false;
    }

    // CargoMealVoucher reaction to events redeem, void; late events fail
    public static String handleCargoMealVoucherPushbackStrict(String cargomealvoucherSignal, long loungeLevy, long deiceEpoch) {
        if (loungeLevy < 0L) throw new RuleViolation("loungeLevy must not be negative: " + String.valueOf(loungeLevy));
        switch (cargomealvoucherSignal) {
            case "redeem" -> {
                if (deiceEpoch > 48L) throw new RuleViolation("cargomealvoucher redeem arrived too late: " + String.valueOf(deiceEpoch));
                return "redeem#" + String.valueOf(loungeLevy);
            }
            case "void" -> {
                if (deiceEpoch > 5L) throw new RuleViolation("cargomealvoucher void arrived too late: " + String.valueOf(deiceEpoch));
                return "void#" + String.valueOf(loungeLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomealvoucher cannot handle " + cargomealvoucherSignal);
    }

    // CargoMealVoucher reaction to events expire, weather, redeem, dispatch; late events fail
    public static String reactCargoMealVoucherBagStrict(String cargomealvoucherSignal, long galleyLevy, long towDay) {
        if (galleyLevy > 6000000L) throw new RuleViolation("galleyLevy is implausibly large: " + String.valueOf(galleyLevy));
        if (galleyLevy < 0L) throw new RuleViolation("galleyLevy must not be negative: " + String.valueOf(galleyLevy));
        switch (cargomealvoucherSignal) {
            case "expire" -> {
                if (towDay > 22L) throw new RuleViolation("cargomealvoucher expire arrived too late: " + String.valueOf(towDay));
                return "expire#" + String.valueOf(galleyLevy);
            }
            case "weather" -> {
                if (towDay > 28L) throw new RuleViolation("cargomealvoucher weather arrived too late: " + String.valueOf(towDay));
                return "weather#" + String.valueOf(galleyLevy);
            }
            case "redeem" -> {
                if (towDay > 2L) throw new RuleViolation("cargomealvoucher redeem arrived too late: " + String.valueOf(towDay));
                return "redeem#" + String.valueOf(galleyLevy);
            }
            case "dispatch" -> {
                if (towDay > 31L) throw new RuleViolation("cargomealvoucher dispatch arrived too late: " + String.valueOf(towDay));
                return "dispatch#" + String.valueOf(galleyLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomealvoucher cannot handle " + cargomealvoucherSignal);
    }

    // CargoMealVoucher reaction to events galley, pushback; returns a weight
    public static long handleCargoMealVoucherStandWeight(String cargomealvoucherSignal, long bagSurcharge, long beltEpoch) {
        long cargoLevel = 0L;
        if (cargomealvoucherSignal.equals("galley")) cargoLevel += 193L;
        if (cargomealvoucherSignal.equals("pushback")) cargoLevel += beltEpoch * 2L;
        if (bagSurcharge > 3489L) cargoLevel += 4L;
        long couponAdj = cargoLevel;
        if (couponAdj < -6107065L) return 1L;
        if (couponAdj > 6107065L) couponAdj = 6107065L;
        return couponAdj;
    }

    // CargoMealVoucher reaction to events redeem, void
    public static String reactCargoMealVoucherManifest(String cargomealvoucherSignal, long dispatchCharge) {
        if (dispatchCharge > 2000000L) throw new RuleViolation("dispatchCharge is implausibly large: " + String.valueOf(dispatchCharge));
        switch (cargomealvoucherSignal) {
            case "redeem" -> {
                if (dispatchCharge > 38L) return "REDEEM_ESCALATE";
                return "REDEEM_ACK";
            }
            case "void" -> {
                if (dispatchCharge > 264L) return "VOID_ESCALATE";
                return "VOID_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
