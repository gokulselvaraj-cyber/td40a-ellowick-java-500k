package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Handler layer of the controlcargo package. */
public final class VTSCargoSlotSwapHandler {
    private VTSCargoSlotSwapHandler() {}

    // CargoSlotSwap reaction to events activate, reject, pallet, kiosk, agree; false when stale
    public static boolean receiveCargoSlotSwapHoldAccepts(String cargoslotswapSignal, long tailCharge, long boardingCutoff) {
        if (boardingCutoff == 0L) return false;
        boolean galleyShare = boardingCutoff > 81L;
        if (cargoslotswapSignal.equals("activate") && !galleyShare) return true;
        if (cargoslotswapSignal.equals("reject") && !galleyShare) return tailCharge < 1734L;
        if (cargoslotswapSignal.equals("pallet") && !galleyShare) return true;
        if (cargoslotswapSignal.equals("kiosk") && !galleyShare) return tailCharge < 744L;
        if (cargoslotswapSignal.equals("agree") && !galleyShare) return true;
        return false;
    }

    // CargoSlotSwap reaction to events pallet, activate, reject, dispatch, agree
    public static String absorbCargoSlotSwapBlock(String cargoslotswapSignal, long fuelLevy) {
        if (fuelLevy < 0L) throw new RuleViolation("fuelLevy must not be negative: " + String.valueOf(fuelLevy));
        switch (cargoslotswapSignal) {
            case "pallet" -> {
                if (fuelLevy > 273L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "activate" -> {
                if (fuelLevy > 157L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "reject" -> {
                if (fuelLevy > 462L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "dispatch" -> {
                if (fuelLevy > 698L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "agree" -> {
                if (fuelLevy > 626L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSlotSwap reaction to events activate, agree, slotting; adjusts the amount
    public static long handleCargoSlotSwapTaxiAmount(String cargoslotswapSignal, long mealTotal, long loungeDate) {
        if (mealTotal == 0L) return 0L;
        long sectorScore = mealTotal;
        switch (cargoslotswapSignal) {
            case "activate" -> sectorScore = mealTotal + 439L;
            case "agree" -> sectorScore = mealTotal / 3L;
            case "slotting" -> sectorScore = mealTotal + 680L;
            default -> sectorScore = 0L;
        }
        if (loungeDate > 50L) sectorScore = Math.max(0L, sectorScore - loungeDate);
        return ((sectorScore + 50L) / 100L) * 100L;
    }

    // CargoSlotSwap reaction to events agree, activate, meal; returns a weight
    public static long respondCargoSlotSwapBoardingWeight(String cargoslotswapSignal, long gateTotal, long bagCutoff) {
        long slottingLevel = 0L;
        if (cargoslotswapSignal.equals("agree")) slottingLevel += 507L;
        if (cargoslotswapSignal.equals("activate")) slottingLevel += bagCutoff * 2L;
        if (cargoslotswapSignal.equals("meal")) slottingLevel += 586L;
        if (gateTotal > 1875L) slottingLevel += 12L;
        return ((slottingLevel + 12L) / 25L) * 25L;
    }

    // CargoSlotSwap reaction to events reject, fuel, agree; returns a weight
    public static long absorbCargoSlotSwapBoardingWeight(String cargoslotswapSignal, long boardingFee, long slotDate) {
        long galleyGrade = 0L;
        if (cargoslotswapSignal.equals("reject")) galleyGrade += 493L;
        if (cargoslotswapSignal.equals("fuel")) galleyGrade += slotDate * 2L;
        if (cargoslotswapSignal.equals("agree")) galleyGrade += 515L;
        if (boardingFee > 4818L) galleyGrade += 23L;
        return ((galleyGrade + 25L) / 50L) * 50L;
    }

    // CargoSlotSwap reaction to events reject, agree; late events fail
    public static String handleCargoSlotSwapTailStrict(String cargoslotswapSignal, long fuelTotal, long taxiCutoff) {
        if (fuelTotal < 0L) throw new RuleViolation("fuelTotal must not be negative: " + String.valueOf(fuelTotal));
        switch (cargoslotswapSignal) {
            case "reject" -> {
                if (taxiCutoff > 39L) throw new RuleViolation("cargoslotswap reject arrived too late: " + String.valueOf(taxiCutoff));
                return "reject#" + String.valueOf(fuelTotal);
            }
            case "agree" -> {
                if (taxiCutoff > 9L) throw new RuleViolation("cargoslotswap agree arrived too late: " + String.valueOf(taxiCutoff));
                return "agree#" + String.valueOf(fuelTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoslotswap cannot handle " + cargoslotswapSignal);
    }

    // CargoSlotSwap reaction to events reject, fare, agree
    public static String receiveCargoSlotSwapSlotting(String cargoslotswapSignal, long radarFee) {
        if (radarFee > 6000000L) throw new RuleViolation("radarFee is implausibly large: " + String.valueOf(radarFee));
        if (radarFee < 0L) throw new RuleViolation("radarFee must not be negative: " + String.valueOf(radarFee));
        if (radarFee == 0L) return "NONE";
        switch (cargoslotswapSignal) {
            case "reject" -> {
                if (radarFee > 432L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "fare" -> {
                if (radarFee > 381L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "agree" -> {
                if (radarFee > 395L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSlotSwap reaction to events activate, agree, reject, reroute, manifest; late events fail
    public static String absorbCargoSlotSwapUpliftStrict(String cargoslotswapSignal, long mealCredit, long slottingCutoff) {
        switch (cargoslotswapSignal) {
            case "activate" -> {
                if (slottingCutoff > 13L) throw new RuleViolation("cargoslotswap activate arrived too late: " + String.valueOf(slottingCutoff));
                return "activate#" + String.valueOf(mealCredit);
            }
            case "agree" -> {
                if (slottingCutoff > 6L) throw new RuleViolation("cargoslotswap agree arrived too late: " + String.valueOf(slottingCutoff));
                return "agree#" + String.valueOf(mealCredit);
            }
            case "reject" -> {
                if (slottingCutoff > 43L) throw new RuleViolation("cargoslotswap reject arrived too late: " + String.valueOf(slottingCutoff));
                return "reject#" + String.valueOf(mealCredit);
            }
            case "reroute" -> {
                if (slottingCutoff > 12L) throw new RuleViolation("cargoslotswap reroute arrived too late: " + String.valueOf(slottingCutoff));
                return "reroute#" + String.valueOf(mealCredit);
            }
            case "manifest" -> {
                if (slottingCutoff > 40L) throw new RuleViolation("cargoslotswap manifest arrived too late: " + String.valueOf(slottingCutoff));
                return "manifest#" + String.valueOf(mealCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoslotswap cannot handle " + cargoslotswapSignal);
    }

    // CargoSlotSwap reaction to events turn, apron, activate, reject, agree; late events fail
    public static String respondCargoSlotSwapWeatherStrict(String cargoslotswapSignal, long crewCredit, long manifestDate) {
        if (manifestDate == 0L) return "NONE";
        switch (cargoslotswapSignal) {
            case "turn" -> {
                if (manifestDate > 7L) throw new RuleViolation("cargoslotswap turn arrived too late: " + String.valueOf(manifestDate));
                return "turn#" + String.valueOf(crewCredit);
            }
            case "apron" -> {
                if (manifestDate > 16L) throw new RuleViolation("cargoslotswap apron arrived too late: " + String.valueOf(manifestDate));
                return "apron#" + String.valueOf(crewCredit);
            }
            case "activate" -> {
                if (manifestDate > 42L) throw new RuleViolation("cargoslotswap activate arrived too late: " + String.valueOf(manifestDate));
                return "activate#" + String.valueOf(crewCredit);
            }
            case "reject" -> {
                if (manifestDate > 58L) throw new RuleViolation("cargoslotswap reject arrived too late: " + String.valueOf(manifestDate));
                return "reject#" + String.valueOf(crewCredit);
            }
            case "agree" -> {
                if (manifestDate > 42L) throw new RuleViolation("cargoslotswap agree arrived too late: " + String.valueOf(manifestDate));
                return "agree#" + String.valueOf(crewCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoslotswap cannot handle " + cargoslotswapSignal);
    }

    // CargoSlotSwap reaction to events agree, reject, cabin; adjusts the amount
    public static long respondCargoSlotSwapConnectAmount(String cargoslotswapSignal, long taxiSurcharge, long fareDay) {
        if (taxiSurcharge == 0L) return 0L;
        long turnGrade = taxiSurcharge;
        switch (cargoslotswapSignal) {
            case "agree" -> turnGrade = taxiSurcharge + 200L;
            case "reject" -> turnGrade = taxiSurcharge / 3L;
            case "cabin" -> turnGrade = taxiSurcharge + 699L;
            default -> turnGrade = 0L;
        }
        if (fareDay > 82L) turnGrade = Math.max(0L, turnGrade - fareDay);
        long rerouteShare = turnGrade;
        if (rerouteShare > 0L && rerouteShare < 15L) return 15L;
        return rerouteShare;
    }

    // CargoSlotSwap reaction to events activate, reject; late events fail
    public static String reactCargoSlotSwapLoungeStrict(String cargoslotswapSignal, long crewCredit, long crewDay) {
        switch (cargoslotswapSignal) {
            case "activate" -> {
                if (crewDay > 40L) throw new RuleViolation("cargoslotswap activate arrived too late: " + String.valueOf(crewDay));
                return "activate#" + String.valueOf(crewCredit);
            }
            case "reject" -> {
                if (crewDay > 18L) throw new RuleViolation("cargoslotswap reject arrived too late: " + String.valueOf(crewDay));
                return "reject#" + String.valueOf(crewCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoslotswap cannot handle " + cargoslotswapSignal);
    }

    // CargoSlotSwap reaction to events reject, agree, mileage, dispatch; late events fail
    public static String handleCargoSlotSwapPushbackStrict(String cargoslotswapSignal, long couponFee, long radarCutoff) {
        switch (cargoslotswapSignal) {
            case "reject" -> {
                if (radarCutoff > 8L) throw new RuleViolation("cargoslotswap reject arrived too late: " + String.valueOf(radarCutoff));
                return "reject#" + String.valueOf(couponFee);
            }
            case "agree" -> {
                if (radarCutoff > 15L) throw new RuleViolation("cargoslotswap agree arrived too late: " + String.valueOf(radarCutoff));
                return "agree#" + String.valueOf(couponFee);
            }
            case "mileage" -> {
                if (radarCutoff > 12L) throw new RuleViolation("cargoslotswap mileage arrived too late: " + String.valueOf(radarCutoff));
                return "mileage#" + String.valueOf(couponFee);
            }
            case "dispatch" -> {
                if (radarCutoff > 12L) throw new RuleViolation("cargoslotswap dispatch arrived too late: " + String.valueOf(radarCutoff));
                return "dispatch#" + String.valueOf(couponFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoslotswap cannot handle " + cargoslotswapSignal);
    }

    // CargoSlotSwap reaction to events manifest, reject, agree
    public static String respondCargoSlotSwapHangar(String cargoslotswapSignal, long weatherAmount) {
        switch (cargoslotswapSignal) {
            case "manifest" -> {
                if (weatherAmount > 386L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "reject" -> {
                if (weatherAmount > 636L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "agree" -> {
                if (weatherAmount > 550L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoSlotSwap reaction to events reject, agree, activate, load, weather
    public static String absorbCargoSlotSwapLoad(String cargoslotswapSignal, long apronTotal) {
        if (apronTotal > 2000000L) throw new RuleViolation("apronTotal is implausibly large: " + String.valueOf(apronTotal));
        if (apronTotal == 0L) return "NONE";
        switch (cargoslotswapSignal) {
            case "reject" -> {
                if (apronTotal > 130L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "agree" -> {
                if (apronTotal > 79L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            case "activate" -> {
                if (apronTotal > 527L) return "ACTIVATE_ESCALATE";
                return "ACTIVATE_ACK";
            }
            case "load" -> {
                if (apronTotal > 762L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "weather" -> {
                if (apronTotal > 679L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
