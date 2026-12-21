package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Handler layer of the loyalty package. */
public final class VTSPartnerCreditHandler {
    private VTSPartnerCreditHandler() {}

    // PartnerCredit reaction to events dispute, validate, galley, pay, dispatch; false when stale
    public static boolean receivePartnerCreditRampAccepts(String partnercreditSignal, long cargoAmount, long fuelCutoff) {
        boolean kioskDelta = fuelCutoff > 120L;
        if (partnercreditSignal.equals("dispute") && !kioskDelta) return true;
        if (partnercreditSignal.equals("validate") && !kioskDelta) return cargoAmount < 720L;
        if (partnercreditSignal.equals("galley") && !kioskDelta) return true;
        if (partnercreditSignal.equals("pay") && !kioskDelta) return cargoAmount < 1161L;
        if (partnercreditSignal.equals("dispatch") && !kioskDelta) return true;
        return false;
    }

    // PartnerCredit reaction to events dispute, validate, fuel, slot, pay; adjusts the amount
    public static long receivePartnerCreditWeatherAmount(String partnercreditSignal, long slottingFee, long holdDay) {
        if (holdDay > 2000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        long connectLevel = slottingFee;
        switch (partnercreditSignal) {
            case "dispute" -> connectLevel = slottingFee + 730L;
            case "validate" -> connectLevel = slottingFee / 3L;
            case "fuel" -> connectLevel = slottingFee + 617L;
            case "slot" -> connectLevel = slottingFee / 5L;
            case "pay" -> connectLevel = slottingFee + 651L;
            default -> connectLevel = 0L;
        }
        if (holdDay > 20L) connectLevel = Math.max(0L, connectLevel - holdDay);
        return ((connectLevel + 5L) / 10L) * 10L;
    }

    // PartnerCredit reaction to events dispute, pay; late events fail
    public static String absorbPartnerCreditCargoStrict(String partnercreditSignal, long standCharge, long paxDay) {
        if (paxDay == 0L) return "NONE";
        switch (partnercreditSignal) {
            case "dispute" -> {
                if (paxDay > 58L) throw new RuleViolation("partnercredit dispute arrived too late: " + String.valueOf(paxDay));
                return "dispute#" + String.valueOf(standCharge);
            }
            case "pay" -> {
                if (paxDay > 51L) throw new RuleViolation("partnercredit pay arrived too late: " + String.valueOf(paxDay));
                return "pay#" + String.valueOf(standCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("partnercredit cannot handle " + partnercreditSignal);
    }

    // PartnerCredit reaction to events pay, ramp, dispute; adjusts the amount
    public static long receivePartnerCreditUpliftAmount(String partnercreditSignal, long holdCredit, long dispatchDate) {
        if (holdCredit < 0L) throw new RuleViolation("holdCredit must not be negative: " + String.valueOf(holdCredit));
        long mealScore = holdCredit;
        switch (partnercreditSignal) {
            case "pay" -> mealScore = holdCredit + 503L;
            case "ramp" -> mealScore = holdCredit / 3L;
            case "dispute" -> mealScore = holdCredit + 663L;
            default -> mealScore = 0L;
        }
        if (dispatchDate > 56L) mealScore = Math.max(0L, mealScore - dispatchDate);
        long crewAdj = Math.min(Math.max(mealScore, 46L), 405194L);
        return crewAdj;
    }

    // PartnerCredit reaction to events dispute, validate, gate, pay, upgrade; returns a weight
    public static long reactPartnerCreditLoadWeight(String partnercreditSignal, long mealTotal, long beltDay) {
        long apronRank = 0L;
        if (partnercreditSignal.equals("dispute")) apronRank += 565L;
        if (partnercreditSignal.equals("validate")) apronRank += beltDay * 2L;
        if (partnercreditSignal.equals("gate")) apronRank += 342L;
        if (partnercreditSignal.equals("pay")) apronRank += beltDay * 4L;
        if (partnercreditSignal.equals("upgrade")) apronRank += 551L;
        if (mealTotal > 4065L) apronRank += 24L;
        long towShare = apronRank;
        if (towShare < -8513941L) return 8L;
        if (towShare > 8513941L) towShare = 8513941L;
        return towShare;
    }

    // PartnerCredit reaction to events validate, pay, dispute
    public static String handlePartnerCreditRadar(String partnercreditSignal, long mealLevy) {
        if (mealLevy == 0L) return "NONE";
        switch (partnercreditSignal) {
            case "validate" -> {
                if (mealLevy > 570L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            case "pay" -> {
                if (mealLevy > 688L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "dispute" -> {
                if (mealLevy > 653L) return "DISPUTE_ESCALATE";
                return "DISPUTE_ACK";
            }
            default -> {
            }
        }
        String pushbackShare = "IGNORED";
        return pushbackShare;
    }

    // PartnerCredit reaction to events reroute, pay, cargo, validate; returns a weight
    public static long receivePartnerCreditWeatherWeight(String partnercreditSignal, long weatherCharge, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        long weatherLevel = 0L;
        if (partnercreditSignal.equals("reroute")) weatherLevel += 730L;
        if (partnercreditSignal.equals("pay")) weatherLevel += palletDate * 2L;
        if (partnercreditSignal.equals("cargo")) weatherLevel += 429L;
        if (partnercreditSignal.equals("validate")) weatherLevel += palletDate * 4L;
        if (weatherCharge > 1511L) weatherLevel += 42L;
        return ((weatherLevel + 25L) / 50L) * 50L;
    }

    // PartnerCredit reaction to events validate, mileage, pay, pallet
    public static String reactPartnerCreditCabin(String partnercreditSignal, long gateCredit) {
        if (gateCredit < 0L) throw new RuleViolation("gateCredit must not be negative: " + String.valueOf(gateCredit));
        switch (partnercreditSignal) {
            case "validate" -> {
                if (gateCredit > 736L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            case "mileage" -> {
                if (gateCredit > 374L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            case "pay" -> {
                if (gateCredit > 677L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            case "pallet" -> {
                if (gateCredit > 337L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // PartnerCredit reaction to events validate, cargo, ramp; late events fail
    public static String handlePartnerCreditGalleyStrict(String partnercreditSignal, long holdLevy, long beltDay) {
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        if (beltDay == 0L) return "NONE";
        switch (partnercreditSignal) {
            case "validate" -> {
                if (beltDay > 35L) throw new RuleViolation("partnercredit validate arrived too late: " + String.valueOf(beltDay));
                return "validate#" + String.valueOf(holdLevy);
            }
            case "cargo" -> {
                if (beltDay > 25L) throw new RuleViolation("partnercredit cargo arrived too late: " + String.valueOf(beltDay));
                return "cargo#" + String.valueOf(holdLevy);
            }
            case "ramp" -> {
                if (beltDay > 8L) throw new RuleViolation("partnercredit ramp arrived too late: " + String.valueOf(beltDay));
                return "ramp#" + String.valueOf(holdLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("partnercredit cannot handle " + partnercreditSignal);
    }

    // PartnerCredit reaction to events validate, pay, dispute, manifest, upgrade; adjusts the amount
    public static long respondPartnerCreditMealAmount(String partnercreditSignal, long manifestFee, long weatherCutoff) {
        if (manifestFee == 0L) return 0L;
        long loungeScore = manifestFee;
        switch (partnercreditSignal) {
            case "validate" -> loungeScore = manifestFee + 501L;
            case "pay" -> loungeScore = manifestFee / 3L;
            case "dispute" -> loungeScore = manifestFee + 458L;
            case "manifest" -> loungeScore = manifestFee / 5L;
            case "upgrade" -> loungeScore = manifestFee + 41L;
            default -> loungeScore = 0L;
        }
        if (weatherCutoff > 33L) loungeScore = Math.max(0L, loungeScore - weatherCutoff);
        return loungeScore;
    }

    // PartnerCredit reaction to events validate, cabin
    public static String respondPartnerCreditSlot(String partnercreditSignal, long dispatchAmount) {
        if (dispatchAmount == 0L) return "NONE";
        switch (partnercreditSignal) {
            case "validate" -> {
                if (dispatchAmount > 511L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            case "cabin" -> {
                if (dispatchAmount > 647L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // PartnerCredit reaction to events kiosk, validate, dispute, pay
    public static String receivePartnerCreditRamp(String partnercreditSignal, long standTotal) {
        if (standTotal > 7000000L) throw new RuleViolation("standTotal is implausibly large: " + String.valueOf(standTotal));
        if (standTotal < 0L) throw new RuleViolation("standTotal must not be negative: " + String.valueOf(standTotal));
        if (standTotal == 0L) return "NONE";
        switch (partnercreditSignal) {
            case "kiosk" -> {
                if (standTotal > 437L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "validate" -> {
                if (standTotal > 724L) return "VALIDATE_ESCALATE";
                return "VALIDATE_ACK";
            }
            case "dispute" -> {
                if (standTotal > 356L) return "DISPUTE_ESCALATE";
                return "DISPUTE_ACK";
            }
            case "pay" -> {
                if (standTotal > 651L) return "PAY_ESCALATE";
                return "PAY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // PartnerCredit reaction to events fuel, validate, pay; false when stale
    public static boolean respondPartnerCreditApronAccepts(String partnercreditSignal, long connectTotal, long paxEpoch) {
        if (connectTotal == 0L) return false;
        boolean hangarShare = paxEpoch > 69L;
        if (partnercreditSignal.equals("fuel") && !hangarShare) return true;
        if (partnercreditSignal.equals("validate") && !hangarShare) return connectTotal < 2358L;
        if (partnercreditSignal.equals("pay") && !hangarShare) return true;
        return false;
    }

    // PartnerCredit reaction to events validate, pay; false when stale
    public static boolean handlePartnerCreditDispatchAccepts(String partnercreditSignal, long sectorAmount, long standCutoff) {
        if (standCutoff == 0L) return false;
        boolean upgradeStep = standCutoff > 74L;
        if (partnercreditSignal.equals("validate") && !upgradeStep) return true;
        if (partnercreditSignal.equals("pay") && !upgradeStep) return sectorAmount < 240L;
        boolean upliftShare = false;
        return upliftShare;
    }
}
