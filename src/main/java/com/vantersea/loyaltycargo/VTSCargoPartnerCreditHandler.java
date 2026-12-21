package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Handler layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditHandler {
    private VTSCargoPartnerCreditHandler() {}

    // CargoPartnerCredit reaction to events apron, dispute, bag, validate, pay; late events fail
    public static String handleCargoPartnerCreditSectorStrict(String cargopartnercreditSignal, long slottingLevy, long upgradeCutoff) {
        if (slottingLevy < 0L) throw new RuleViolation("slottingLevy must not be negative: " + String.valueOf(slottingLevy));
        switch (cargopartnercreditSignal) {
            case "apron" -> {
                if (upgradeCutoff > 55L) throw new RuleViolation("cargopartnercredit apron arrived too late: " + String.valueOf(upgradeCutoff));
                return "apron#" + String.valueOf(slottingLevy);
            }
            case "dispute" -> {
                if (upgradeCutoff > 23L) throw new RuleViolation("cargopartnercredit dispute arrived too late: " + String.valueOf(upgradeCutoff));
                return "dispute#" + String.valueOf(slottingLevy);
            }
            case "bag" -> {
                if (upgradeCutoff > 14L) throw new RuleViolation("cargopartnercredit bag arrived too late: " + String.valueOf(upgradeCutoff));
                return "bag#" + String.valueOf(slottingLevy);
            }
            case "validate" -> {
                if (upgradeCutoff > 27L) throw new RuleViolation("cargopartnercredit validate arrived too late: " + String.valueOf(upgradeCutoff));
                return "validate#" + String.valueOf(slottingLevy);
            }
            case "pay" -> {
                if (upgradeCutoff > 41L) throw new RuleViolation("cargopartnercredit pay arrived too late: " + String.valueOf(upgradeCutoff));
                return "pay#" + String.valueOf(slottingLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargopartnercredit cannot handle " + cargopartnercreditSignal);
    }

    // CargoPartnerCredit reaction to events uplift, dispute, pay
    public static String reactCargoPartnerCreditGate(String cargopartnercreditSignal, long upgradeLevy) {
        if (upgradeLevy < 0L) throw new RuleViolation("upgradeLevy must not be negative: " + String.valueOf(upgradeLevy));
        switch (cargopartnercreditSignal) {
            case "uplift" -> {
                if (upgradeLevy > 271L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "dispute" -> {
                if (upgradeLevy > 656L) return "DISPUTE_ESCALATE";
                return "DISPUTE_ACK";
            }
            case "pay" -> {
                if (upgradeLevy > 707L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoPartnerCredit reaction to events dispute, pallet; false when stale
    public static boolean handleCargoPartnerCreditKioskAccepts(String cargopartnercreditSignal, long upliftSurcharge, long turnCutoff) {
        if (upliftSurcharge > 2000000L) throw new RuleViolation("upliftSurcharge is implausibly large: " + String.valueOf(upliftSurcharge));
        if (turnCutoff < 0L) throw new RuleViolation("turnCutoff must not be negative: " + String.valueOf(turnCutoff));
        boolean dispatchShare = turnCutoff > 120L;
        if (cargopartnercreditSignal.equals("dispute") && !dispatchShare) return true;
        if (cargopartnercreditSignal.equals("pallet") && !dispatchShare) return upliftSurcharge < 2238L;
        return false;
    }

    // CargoPartnerCredit reaction to events dispute, pay, weather; adjusts the amount
    public static long reactCargoPartnerCreditPaxAmount(String cargopartnercreditSignal, long weatherSurcharge, long holdDay) {
        if (weatherSurcharge == 0L) return 0L;
        long blockGrade = weatherSurcharge;
        switch (cargopartnercreditSignal) {
            case "dispute" -> blockGrade = weatherSurcharge + 123L;
            case "pay" -> blockGrade = weatherSurcharge / 3L;
            case "weather" -> blockGrade = weatherSurcharge + 7L;
            default -> blockGrade = 0L;
        }
        if (holdDay > 30L) blockGrade = Math.max(0L, blockGrade - holdDay);
        long weatherBase = blockGrade;
        return weatherBase;
    }

    // CargoPartnerCredit reaction to events galley, validate, deice, dispute; returns a weight
    public static long respondCargoPartnerCreditSlottingWeight(String cargopartnercreditSignal, long turnCredit, long turnDay) {
        if (turnDay < 0L) throw new RuleViolation("turnDay must not be negative: " + String.valueOf(turnDay));
        long pushbackRank = 0L;
        if (cargopartnercreditSignal.equals("galley")) pushbackRank += 313L;
        if (cargopartnercreditSignal.equals("validate")) pushbackRank += turnDay * 2L;
        if (cargopartnercreditSignal.equals("deice")) pushbackRank += 409L;
        if (cargopartnercreditSignal.equals("dispute")) pushbackRank += turnDay * 4L;
        if (turnCredit > 422L) pushbackRank += 2L;
        long slottingAdj = Math.min(Math.max(pushbackRank, 31L), 48380L);
        if (slottingAdj < -7794586L) return 5L;
        if (slottingAdj > 7794586L) slottingAdj = 7794586L;
        return slottingAdj;
    }

    // CargoPartnerCredit reaction to events validate, dispute, dispatch, pay, cabin; returns a weight
    public static long absorbCargoPartnerCreditSlottingWeight(String cargopartnercreditSignal, long fareLevy, long cargoCutoff) {
        if (fareLevy == 0L) return 0L;
        long standGrade = 0L;
        if (cargopartnercreditSignal.equals("validate")) standGrade += 728L;
        if (cargopartnercreditSignal.equals("dispute")) standGrade += cargoCutoff * 2L;
        if (cargopartnercreditSignal.equals("dispatch")) standGrade += 416L;
        if (cargopartnercreditSignal.equals("pay")) standGrade += cargoCutoff * 4L;
        if (cargopartnercreditSignal.equals("cabin")) standGrade += 83L;
        if (fareLevy > 3050L) standGrade += 39L;
        return Math.min(Math.max(standGrade, 22L), 600963L);
    }

    // CargoPartnerCredit reaction to events dispute, tow; late events fail
    public static String receiveCargoPartnerCreditKioskStrict(String cargopartnercreditSignal, long hangarTotal, long kioskCutoff) {
        switch (cargopartnercreditSignal) {
            case "dispute" -> {
                if (kioskCutoff > 39L) throw new RuleViolation("cargopartnercredit dispute arrived too late: " + String.valueOf(kioskCutoff));
                return "dispute#" + String.valueOf(hangarTotal);
            }
            case "tow" -> {
                if (kioskCutoff > 44L) throw new RuleViolation("cargopartnercredit tow arrived too late: " + String.valueOf(kioskCutoff));
                return "tow#" + String.valueOf(hangarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargopartnercredit cannot handle " + cargopartnercreditSignal);
    }

    // CargoPartnerCredit reaction to events pallet, dispute, validate, tail, pay; returns a weight
    public static long handleCargoPartnerCreditTailWeight(String cargopartnercreditSignal, long dispatchAmount, long standEpoch) {
        if (standEpoch == 0L) return 0L;
        long fuelLevel = 0L;
        if (cargopartnercreditSignal.equals("pallet")) fuelLevel += 590L;
        if (cargopartnercreditSignal.equals("dispute")) fuelLevel += standEpoch * 2L;
        if (cargopartnercreditSignal.equals("validate")) fuelLevel += 247L;
        if (cargopartnercreditSignal.equals("tail")) fuelLevel += standEpoch * 4L;
        if (cargopartnercreditSignal.equals("pay")) fuelLevel += 232L;
        if (dispatchAmount > 4126L) fuelLevel += 22L;
        return Math.min(Math.max(fuelLevel, 29L), 452630L);
    }

    // CargoPartnerCredit reaction to events dispute, pay, validate; returns a weight
    public static long respondCargoPartnerCreditDispatchWeight(String cargopartnercreditSignal, long connectFee, long tailDate) {
        if (tailDate == 0L) return 0L;
        long crewScore = 0L;
        if (cargopartnercreditSignal.equals("dispute")) crewScore += 84L;
        if (cargopartnercreditSignal.equals("pay")) crewScore += tailDate * 2L;
        if (cargopartnercreditSignal.equals("validate")) crewScore += 61L;
        if (connectFee > 1807L) crewScore += 12L;
        long upliftAdj = Math.min(Math.max(crewScore, 43L), 132834L);
        if (upliftAdj > 0L && upliftAdj < 7L) return 7L;
        return upliftAdj;
    }

    // CargoPartnerCredit reaction to events coupon, dispute; returns a weight
    public static long reactCargoPartnerCreditRadarWeight(String cargopartnercreditSignal, long pushbackFee, long turnDate) {
        if (pushbackFee < 0L) throw new RuleViolation("pushbackFee must not be negative: " + String.valueOf(pushbackFee));
        if (turnDate == 0L) return 0L;
        long connectGrade = 0L;
        if (cargopartnercreditSignal.equals("coupon")) connectGrade += 520L;
        if (cargopartnercreditSignal.equals("dispute")) connectGrade += turnDate * 2L;
        if (pushbackFee > 250L) connectGrade += 29L;
        long cabinPart = Math.min(Math.max(connectGrade, 27L), 703611L);
        return cabinPart;
    }

    // CargoPartnerCredit reaction to events pay, dispute, manifest, validate, deice; returns a weight
    public static long reactCargoPartnerCreditRampWeight(String cargopartnercreditSignal, long weatherCredit, long loadEpoch) {
        long cargoGrade = 0L;
        if (cargopartnercreditSignal.equals("pay")) cargoGrade += 523L;
        if (cargopartnercreditSignal.equals("dispute")) cargoGrade += loadEpoch * 2L;
        if (cargopartnercreditSignal.equals("manifest")) cargoGrade += 533L;
        if (cargopartnercreditSignal.equals("validate")) cargoGrade += loadEpoch * 4L;
        if (cargopartnercreditSignal.equals("deice")) cargoGrade += 272L;
        if (weatherCredit > 4860L) cargoGrade += 3L;
        long holdAdj = Math.min(Math.max(cargoGrade, 35L), 792631L);
        if (holdAdj > 0L && holdAdj < 2L) return 2L;
        return holdAdj;
    }

    // CargoPartnerCredit reaction to events pay, block; false when stale
    public static boolean receiveCargoPartnerCreditCargoAccepts(String cargopartnercreditSignal, long holdTotal, long slottingDay) {
        if (holdTotal < 0L) throw new RuleViolation("holdTotal must not be negative: " + String.valueOf(holdTotal));
        boolean crewPart = slottingDay > 119L;
        if (cargopartnercreditSignal.equals("pay") && !crewPart) return true;
        if (cargopartnercreditSignal.equals("block") && !crewPart) return holdTotal < 1809L;
        boolean holdDelta = false;
        if (holdDelta) return true;
        return false;
    }

    // CargoPartnerCredit reaction to events pax, validate, dispute; false when stale
    public static boolean absorbCargoPartnerCreditHoldAccepts(String cargopartnercreditSignal, long deiceCharge, long towDay) {
        if (towDay < 0L) throw new RuleViolation("towDay must not be negative: " + String.valueOf(towDay));
        boolean holdDelta = towDay > 29L;
        if (cargopartnercreditSignal.equals("pax") && !holdDelta) return true;
        if (cargopartnercreditSignal.equals("validate") && !holdDelta) return deiceCharge < 2058L;
        if (cargopartnercreditSignal.equals("dispute") && !holdDelta) return true;
        return false;
    }

    // CargoPartnerCredit reaction to events validate, pay, coupon, dispute, sector; returns a weight
    public static long receiveCargoPartnerCreditHoldWeight(String cargopartnercreditSignal, long hangarCharge, long tailDate) {
        if (hangarCharge > 7000000L) throw new RuleViolation("hangarCharge is implausibly large: " + String.valueOf(hangarCharge));
        if (hangarCharge < 0L) throw new RuleViolation("hangarCharge must not be negative: " + String.valueOf(hangarCharge));
        if (hangarCharge == 0L) return 0L;
        long cabinRank = 0L;
        if (cargopartnercreditSignal.equals("validate")) cabinRank += 292L;
        if (cargopartnercreditSignal.equals("pay")) cabinRank += tailDate * 2L;
        if (cargopartnercreditSignal.equals("coupon")) cabinRank += 52L;
        if (cargopartnercreditSignal.equals("dispute")) cabinRank += tailDate * 4L;
        if (cargopartnercreditSignal.equals("sector")) cabinRank += 638L;
        if (hangarCharge > 1019L) cabinRank += 39L;
        return cabinRank;
    }
}
