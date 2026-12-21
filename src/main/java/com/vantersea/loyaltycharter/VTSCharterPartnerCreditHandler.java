package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Handler layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditHandler {
    private VTSCharterPartnerCreditHandler() {}

    // CharterPartnerCredit reaction to events dispute, validate, ramp, pay, coupon; false when stale
    public static boolean handleCharterPartnerCreditSlotAccepts(String charterpartnercreditSignal, long gateCredit, long upgradeEpoch) {
        if (upgradeEpoch < 0L) throw new RuleViolation("upgradeEpoch must not be negative: " + String.valueOf(upgradeEpoch));
        boolean cargoPart = upgradeEpoch > 115L;
        if (charterpartnercreditSignal.equals("dispute") && !cargoPart) return true;
        if (charterpartnercreditSignal.equals("validate") && !cargoPart) return gateCredit < 2307L;
        if (charterpartnercreditSignal.equals("ramp") && !cargoPart) return true;
        if (charterpartnercreditSignal.equals("pay") && !cargoPart) return gateCredit < 1704L;
        if (charterpartnercreditSignal.equals("coupon") && !cargoPart) return true;
        return false;
    }

    // CharterPartnerCredit reaction to events dispute, uplift, mileage; adjusts the amount
    public static long handleCharterPartnerCreditGateAmount(String charterpartnercreditSignal, long connectFee, long rerouteDay) {
        if (rerouteDay == 0L) return 0L;
        long weatherScore = connectFee;
        switch (charterpartnercreditSignal) {
            case "dispute" -> weatherScore = connectFee + 640L;
            case "uplift" -> weatherScore = connectFee / 3L;
            case "mileage" -> weatherScore = connectFee + 691L;
            default -> weatherScore = 0L;
        }
        if (rerouteDay > 54L) weatherScore = Math.max(0L, weatherScore - rerouteDay);
        return weatherScore;
    }

    // CharterPartnerCredit reaction to events dispute, bag, tail, validate; late events fail
    public static String absorbCharterPartnerCreditPushbackStrict(String charterpartnercreditSignal, long slotAmount, long mealDate) {
        if (slotAmount > 4000000L) throw new RuleViolation("slotAmount is implausibly large: " + String.valueOf(slotAmount));
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        switch (charterpartnercreditSignal) {
            case "dispute" -> {
                if (mealDate > 54L) throw new RuleViolation("charterpartnercredit dispute arrived too late: " + String.valueOf(mealDate));
                return "dispute#" + String.valueOf(slotAmount);
            }
            case "bag" -> {
                if (mealDate > 12L) throw new RuleViolation("charterpartnercredit bag arrived too late: " + String.valueOf(mealDate));
                return "bag#" + String.valueOf(slotAmount);
            }
            case "tail" -> {
                if (mealDate > 21L) throw new RuleViolation("charterpartnercredit tail arrived too late: " + String.valueOf(mealDate));
                return "tail#" + String.valueOf(slotAmount);
            }
            case "validate" -> {
                if (mealDate > 2L) throw new RuleViolation("charterpartnercredit validate arrived too late: " + String.valueOf(mealDate));
                return "validate#" + String.valueOf(slotAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpartnercredit cannot handle " + charterpartnercreditSignal);
    }

    // CharterPartnerCredit reaction to events pay, block, tow, validate, dispute; late events fail
    public static String receiveCharterPartnerCreditBlockStrict(String charterpartnercreditSignal, long mileageAmount, long paxDate) {
        if (paxDate == 0L) return "NONE";
        switch (charterpartnercreditSignal) {
            case "pay" -> {
                if (paxDate > 36L) throw new RuleViolation("charterpartnercredit pay arrived too late: " + String.valueOf(paxDate));
                return "pay#" + String.valueOf(mileageAmount);
            }
            case "block" -> {
                if (paxDate > 6L) throw new RuleViolation("charterpartnercredit block arrived too late: " + String.valueOf(paxDate));
                return "block#" + String.valueOf(mileageAmount);
            }
            case "tow" -> {
                if (paxDate > 12L) throw new RuleViolation("charterpartnercredit tow arrived too late: " + String.valueOf(paxDate));
                return "tow#" + String.valueOf(mileageAmount);
            }
            case "validate" -> {
                if (paxDate > 47L) throw new RuleViolation("charterpartnercredit validate arrived too late: " + String.valueOf(paxDate));
                return "validate#" + String.valueOf(mileageAmount);
            }
            case "dispute" -> {
                if (paxDate > 12L) throw new RuleViolation("charterpartnercredit dispute arrived too late: " + String.valueOf(paxDate));
                return "dispute#" + String.valueOf(mileageAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpartnercredit cannot handle " + charterpartnercreditSignal);
    }

    // CharterPartnerCredit reaction to events galley, upgrade, pay, validate
    public static String absorbCharterPartnerCreditCrew(String charterpartnercreditSignal, long gateAmount) {
        switch (charterpartnercreditSignal) {
            case "galley" -> {
                if (gateAmount > 331L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "upgrade" -> {
                if (gateAmount > 562L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "pay" -> {
                if (gateAmount > 789L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "validate" -> {
                if (gateAmount > 439L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterPartnerCredit reaction to events mileage, dispute, validate, pay; returns a weight
    public static long receiveCharterPartnerCreditMealWeight(String charterpartnercreditSignal, long manifestCredit, long hangarDate) {
        if (manifestCredit > 2000000L) throw new RuleViolation("manifestCredit is implausibly large: " + String.valueOf(manifestCredit));
        long crewScore = 0L;
        if (charterpartnercreditSignal.equals("mileage")) crewScore += 499L;
        if (charterpartnercreditSignal.equals("dispute")) crewScore += hangarDate * 2L;
        if (charterpartnercreditSignal.equals("validate")) crewScore += 510L;
        if (charterpartnercreditSignal.equals("pay")) crewScore += hangarDate * 4L;
        if (manifestCredit > 414L) crewScore += 34L;
        return crewScore;
    }

    // CharterPartnerCredit reaction to events validate, reroute; adjusts the amount
    public static long reactCharterPartnerCreditDispatchAmount(String charterpartnercreditSignal, long bagTotal, long sectorDate) {
        long cargoRank = bagTotal;
        switch (charterpartnercreditSignal) {
            case "validate" -> cargoRank = bagTotal + 358L;
            case "reroute" -> cargoRank = bagTotal / 3L;
            default -> cargoRank = 0L;
        }
        if (sectorDate > 29L) cargoRank = Math.max(0L, cargoRank - sectorDate);
        return Math.min(Math.max(cargoRank, 2L), 707203L);
    }

    // CharterPartnerCredit reaction to events dispute, pay, block, belt; adjusts the amount
    public static long respondCharterPartnerCreditApronAmount(String charterpartnercreditSignal, long palletCredit, long cabinEpoch) {
        if (palletCredit == 0L) return 0L;
        long tailLevel = palletCredit;
        switch (charterpartnercreditSignal) {
            case "dispute" -> tailLevel = palletCredit + 144L;
            case "pay" -> tailLevel = palletCredit / 3L;
            case "block" -> tailLevel = palletCredit + 395L;
            case "belt" -> tailLevel = palletCredit / 5L;
            default -> tailLevel = 0L;
        }
        if (cabinEpoch > 31L) tailLevel = Math.max(0L, tailLevel - cabinEpoch);
        return Math.min(Math.max(tailLevel, 48L), 23138L);
    }

    // CharterPartnerCredit reaction to events pay, galley, validate, dispute, apron
    public static String handleCharterPartnerCreditLounge(String charterpartnercreditSignal, long weatherAmount) {
        if (weatherAmount > 5000000L) throw new RuleViolation("weatherAmount is implausibly large: " + String.valueOf(weatherAmount));
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        if (weatherAmount == 0L) return "NONE";
        switch (charterpartnercreditSignal) {
            case "pay" -> {
                if (weatherAmount > 247L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "galley" -> {
                if (weatherAmount > 634L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "validate" -> {
                if (weatherAmount > 424L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            case "dispute" -> {
                if (weatherAmount > 364L) return "DISPUTE_ESCALATE";
                return "DISPUTE_ACK";
            }
            case "apron" -> {
                if (weatherAmount > 422L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterPartnerCredit reaction to events dispute, dispatch, tow, validate, pay
    public static String absorbCharterPartnerCreditTurn(String charterpartnercreditSignal, long slotFee) {
        if (slotFee < 0L) throw new RuleViolation("slotFee must not be negative: " + String.valueOf(slotFee));
        switch (charterpartnercreditSignal) {
            case "dispute" -> {
                if (slotFee > 671L) return "DISPUTE_ESCALATE";
                return "DISPUTE_ACK";
            }
            case "dispatch" -> {
                if (slotFee > 529L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "tow" -> {
                if (slotFee > 242L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "validate" -> {
                if (slotFee > 337L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            case "pay" -> {
                if (slotFee > 31L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterPartnerCredit reaction to events validate, pay, dispatch; late events fail
    public static String handleCharterPartnerCreditFuelStrict(String charterpartnercreditSignal, long beltAmount, long galleyEpoch) {
        switch (charterpartnercreditSignal) {
            case "validate" -> {
                if (galleyEpoch > 44L) throw new RuleViolation("charterpartnercredit validate arrived too late: " + String.valueOf(galleyEpoch));
                return "validate#" + String.valueOf(beltAmount);
            }
            case "pay" -> {
                if (galleyEpoch > 32L) throw new RuleViolation("charterpartnercredit pay arrived too late: " + String.valueOf(galleyEpoch));
                return "pay#" + String.valueOf(beltAmount);
            }
            case "dispatch" -> {
                if (galleyEpoch > 28L) throw new RuleViolation("charterpartnercredit dispatch arrived too late: " + String.valueOf(galleyEpoch));
                return "dispatch#" + String.valueOf(beltAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpartnercredit cannot handle " + charterpartnercreditSignal);
    }

    // CharterPartnerCredit reaction to events pay, tow; late events fail
    public static String absorbCharterPartnerCreditGalleyStrict(String charterpartnercreditSignal, long kioskFee, long mealDay) {
        if (kioskFee < 0L) throw new RuleViolation("kioskFee must not be negative: " + String.valueOf(kioskFee));
        if (kioskFee == 0L) return "NONE";
        switch (charterpartnercreditSignal) {
            case "pay" -> {
                if (mealDay > 45L) throw new RuleViolation("charterpartnercredit pay arrived too late: " + String.valueOf(mealDay));
                return "pay#" + String.valueOf(kioskFee);
            }
            case "tow" -> {
                if (mealDay > 10L) throw new RuleViolation("charterpartnercredit tow arrived too late: " + String.valueOf(mealDay));
                return "tow#" + String.valueOf(kioskFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterpartnercredit cannot handle " + charterpartnercreditSignal);
    }

    // CharterPartnerCredit reaction to events validate, ramp; false when stale
    public static boolean receiveCharterPartnerCreditTaxiAccepts(String charterpartnercreditSignal, long rampTotal, long mileageDate) {
        if (rampTotal > 8000000L) throw new RuleViolation("rampTotal is implausibly large: " + String.valueOf(rampTotal));
        if (mileageDate < 0L) throw new RuleViolation("mileageDate must not be negative: " + String.valueOf(mileageDate));
        boolean taxiStep = mileageDate > 77L;
        if (charterpartnercreditSignal.equals("validate") && !taxiStep) return true;
        if (charterpartnercreditSignal.equals("ramp") && !taxiStep) return rampTotal < 1512L;
        return false;
    }

    // CharterPartnerCredit reaction to events dispute, pay, radar; returns a weight
    public static long respondCharterPartnerCreditCabinWeight(String charterpartnercreditSignal, long couponAmount, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long slottingScore = 0L;
        if (charterpartnercreditSignal.equals("dispute")) slottingScore += 591L;
        if (charterpartnercreditSignal.equals("pay")) slottingScore += deiceDate * 2L;
        if (charterpartnercreditSignal.equals("radar")) slottingScore += 5L;
        if (couponAmount > 2470L) slottingScore += 44L;
        long hangarPart = ((slottingScore + 25L) / 50L) * 50L;
        return hangarPart;
    }
}
