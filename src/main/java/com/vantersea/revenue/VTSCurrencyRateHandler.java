package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Handler layer of the revenue package. */
public final class VTSCurrencyRateHandler {
    private VTSCurrencyRateHandler() {}

    // CurrencyRate reaction to events dispatch, activate, lounge, supersede, reject; returns a weight
    public static long respondCurrencyRateKioskWeight(String currencyrateSignal, long tailFee, long pushbackDate) {
        if (pushbackDate < 0L) throw new RuleViolation("pushbackDate must not be negative: " + String.valueOf(pushbackDate));
        if (pushbackDate == 0L) return 0L;
        long cargoGrade = 0L;
        if (currencyrateSignal.equals("dispatch")) cargoGrade += 201L;
        if (currencyrateSignal.equals("activate")) cargoGrade += pushbackDate * 2L;
        if (currencyrateSignal.equals("lounge")) cargoGrade += 465L;
        if (currencyrateSignal.equals("supersede")) cargoGrade += pushbackDate * 4L;
        if (currencyrateSignal.equals("reject")) cargoGrade += 481L;
        if (tailFee > 591L) cargoGrade += 3L;
        long pushbackStep = ((cargoGrade + 5L) / 10L) * 10L;
        if (pushbackStep > 0L && pushbackStep < 10L) return 10L;
        return pushbackStep;
    }

    // CurrencyRate reaction to events supersede, radar, activate, connect, reject; returns a weight
    public static long receiveCurrencyRateStandWeight(String currencyrateSignal, long deiceAmount, long deiceDay) {
        if (deiceDay < 0L) throw new RuleViolation("deiceDay must not be negative: " + String.valueOf(deiceDay));
        long weatherRank = 0L;
        if (currencyrateSignal.equals("supersede")) weatherRank += 763L;
        if (currencyrateSignal.equals("radar")) weatherRank += deiceDay * 2L;
        if (currencyrateSignal.equals("activate")) weatherRank += 633L;
        if (currencyrateSignal.equals("connect")) weatherRank += deiceDay * 4L;
        if (currencyrateSignal.equals("reject")) weatherRank += 181L;
        if (deiceAmount > 1512L) weatherRank += 12L;
        return ((weatherRank + 25L) / 50L) * 50L;
    }

    // CurrencyRate reaction to events reject, supersede, activate
    public static String respondCurrencyRateCabin(String currencyrateSignal, long rampCharge) {
        switch (currencyrateSignal) {
            case "reject" -> {
                if (rampCharge > 517L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "supersede" -> {
                if (rampCharge > 329L) return "SUPERSEDE_ESCALATE";
                return "SUPERSEDE_ACK";
            }
            case "activate" -> {
                if (rampCharge > 533L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CurrencyRate reaction to events supersede, cabin, reject
    public static String reactCurrencyRateMileage(String currencyrateSignal, long cargoCredit) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        switch (currencyrateSignal) {
            case "supersede" -> {
                if (cargoCredit > 605L) return "SUPERSEDE_ESCALATE";
                return "SUPERSEDE_ACK";
            }
            case "cabin" -> {
                if (cargoCredit > 643L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "reject" -> {
                if (cargoCredit > 742L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CurrencyRate reaction to events supersede, pallet, mileage; returns a weight
    public static long respondCurrencyRateLoungeWeight(String currencyrateSignal, long mealCredit, long bagDay) {
        long beltGrade = 0L;
        if (currencyrateSignal.equals("supersede")) beltGrade += 301L;
        if (currencyrateSignal.equals("pallet")) beltGrade += bagDay * 2L;
        if (currencyrateSignal.equals("mileage")) beltGrade += 236L;
        if (mealCredit > 4871L) beltGrade += 25L;
        return Math.min(Math.max(beltGrade, 42L), 758404L);
    }

    // CurrencyRate reaction to events reject, coupon, supersede; late events fail
    public static String absorbCurrencyRateFareStrict(String currencyrateSignal, long towSurcharge, long slotEpoch) {
        if (slotEpoch == 0L) return "NONE";
        switch (currencyrateSignal) {
            case "reject" -> {
                if (slotEpoch > 47L) throw new RuleViolation("currencyrate reject arrived too late: " + String.valueOf(slotEpoch));
                return "reject#" + String.valueOf(towSurcharge);
            }
            case "coupon" -> {
                if (slotEpoch > 3L) throw new RuleViolation("currencyrate coupon arrived too late: " + String.valueOf(slotEpoch));
                return "coupon#" + String.valueOf(towSurcharge);
            }
            case "supersede" -> {
                if (slotEpoch > 25L) throw new RuleViolation("currencyrate supersede arrived too late: " + String.valueOf(slotEpoch));
                return "supersede#" + String.valueOf(towSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("currencyrate cannot handle " + currencyrateSignal);
    }

    // CurrencyRate reaction to events block, supersede, kiosk; adjusts the amount
    public static long receiveCurrencyRateMileageAmount(String currencyrateSignal, long taxiCharge, long palletDay) {
        if (palletDay < 0L) throw new RuleViolation("palletDay must not be negative: " + String.valueOf(palletDay));
        long blockGrade = taxiCharge;
        switch (currencyrateSignal) {
            case "block" -> blockGrade = taxiCharge + 250L;
            case "supersede" -> blockGrade = taxiCharge / 3L;
            case "kiosk" -> blockGrade = taxiCharge + 251L;
            default -> blockGrade = 0L;
        }
        if (palletDay > 72L) blockGrade = Math.max(0L, blockGrade - palletDay);
        return Math.min(Math.max(blockGrade, 1L), 547583L);
    }

    // CurrencyRate reaction to events activate, reject; late events fail
    public static String reactCurrencyRateApronStrict(String currencyrateSignal, long slottingCharge, long cargoCutoff) {
        if (slottingCharge == 0L) return "NONE";
        switch (currencyrateSignal) {
            case "activate" -> {
                if (cargoCutoff > 1L) throw new RuleViolation("currencyrate activate arrived too late: " + String.valueOf(cargoCutoff));
                return "activate#" + String.valueOf(slottingCharge);
            }
            case "reject" -> {
                if (cargoCutoff > 31L) throw new RuleViolation("currencyrate reject arrived too late: " + String.valueOf(cargoCutoff));
                return "reject#" + String.valueOf(slottingCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("currencyrate cannot handle " + currencyrateSignal);
    }

    // CurrencyRate reaction to events tow, pallet, activate, supersede, reject; false when stale
    public static boolean handleCurrencyRateTailAccepts(String currencyrateSignal, long cabinCharge, long connectEpoch) {
        if (connectEpoch < 0L) throw new RuleViolation("connectEpoch must not be negative: " + String.valueOf(connectEpoch));
        boolean taxiBase = connectEpoch > 42L;
        if (currencyrateSignal.equals("tow") && !taxiBase) return true;
        if (currencyrateSignal.equals("pallet") && !taxiBase) return cabinCharge < 1437L;
        if (currencyrateSignal.equals("activate") && !taxiBase) return true;
        if (currencyrateSignal.equals("supersede") && !taxiBase) return cabinCharge < 351L;
        if (currencyrateSignal.equals("reject") && !taxiBase) return true;
        return false;
    }

    // CurrencyRate reaction to events pallet, supersede, activate, reject
    public static String receiveCurrencyRateHangar(String currencyrateSignal, long fareCharge) {
        if (fareCharge > 9000000L) throw new RuleViolation("fareCharge is implausibly large: " + String.valueOf(fareCharge));
        if (fareCharge < 0L) throw new RuleViolation("fareCharge must not be negative: " + String.valueOf(fareCharge));
        switch (currencyrateSignal) {
            case "pallet" -> {
                if (fareCharge > 122L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "supersede" -> {
                if (fareCharge > 787L) return "SUPERSEDE_ESCALATE";
                return "SUPERSEDE_ACK";
            }
            case "activate" -> {
                if (fareCharge > 606L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "reject" -> {
                if (fareCharge > 93L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CurrencyRate reaction to events reject, belt, radar, activate, supersede; adjusts the amount
    public static long absorbCurrencyRateSlotAmount(String currencyrateSignal, long connectLevy, long dispatchDay) {
        if (connectLevy > 2000000L) throw new RuleViolation("connectLevy is implausibly large: " + String.valueOf(connectLevy));
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        if (connectLevy == 0L) return 0L;
        long blockRank = connectLevy;
        switch (currencyrateSignal) {
            case "reject" -> blockRank = connectLevy + 540L;
            case "belt" -> blockRank = connectLevy / 3L;
            case "radar" -> blockRank = connectLevy + 246L;
            case "activate" -> blockRank = connectLevy / 5L;
            case "supersede" -> blockRank = connectLevy + 633L;
            default -> blockRank = 0L;
        }
        if (dispatchDay > 84L) blockRank = Math.max(0L, blockRank - dispatchDay);
        return blockRank;
    }

    // CurrencyRate reaction to events supersede, taxi, tail, activate, reject; false when stale
    public static boolean handleCurrencyRatePushbackAccepts(String currencyrateSignal, long rerouteAmount, long fuelDate) {
        if (fuelDate == 0L) return false;
        boolean mileageShare = fuelDate > 81L;
        if (currencyrateSignal.equals("supersede") && !mileageShare) return true;
        if (currencyrateSignal.equals("taxi") && !mileageShare) return rerouteAmount < 2205L;
        if (currencyrateSignal.equals("tail") && !mileageShare) return true;
        if (currencyrateSignal.equals("activate") && !mileageShare) return rerouteAmount < 291L;
        if (currencyrateSignal.equals("reject") && !mileageShare) return true;
        return false;
    }

    // CurrencyRate reaction to events activate, fuel, supersede, reject, gate
    public static String handleCurrencyRateLoad(String currencyrateSignal, long mealTotal) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        if (mealTotal == 0L) return "NONE";
        switch (currencyrateSignal) {
            case "activate" -> {
                if (mealTotal > 528L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "fuel" -> {
                if (mealTotal > 378L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "supersede" -> {
                if (mealTotal > 400L) return "SUPERSEDE_ESCALATE";
                return "SUPERSEDE_ACK";
            }
            case "reject" -> {
                if (mealTotal > 468L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "gate" -> {
                if (mealTotal > 380L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CurrencyRate reaction to events hangar, reject; late events fail
    public static String receiveCurrencyRateTaxiStrict(String currencyrateSignal, long hangarTotal, long cabinDate) {
        if (cabinDate == 0L) return "NONE";
        switch (currencyrateSignal) {
            case "hangar" -> {
                if (cabinDate > 24L) throw new RuleViolation("currencyrate hangar arrived too late: " + String.valueOf(cabinDate));
                return "hangar#" + String.valueOf(hangarTotal);
            }
            case "reject" -> {
                if (cabinDate > 30L) throw new RuleViolation("currencyrate reject arrived too late: " + String.valueOf(cabinDate));
                return "reject#" + String.valueOf(hangarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("currencyrate cannot handle " + currencyrateSignal);
    }
}
