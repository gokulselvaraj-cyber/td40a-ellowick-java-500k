package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Handler layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteHandler {
    private VTSCharterFareQuoteHandler() {}

    // CharterFareQuote reaction to events accept, meal, lapse, reprice, cabin
    public static String reactCharterFareQuoteWeather(String charterfarequoteSignal, long mealTotal) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        if (mealTotal == 0L) return "NONE";
        switch (charterfarequoteSignal) {
            case "accept" -> {
                if (mealTotal > 648L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "meal" -> {
                if (mealTotal > 320L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "lapse" -> {
                if (mealTotal > 38L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "reprice" -> {
                if (mealTotal > 609L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            case "cabin" -> {
                if (mealTotal > 309L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFareQuote reaction to events accept, lapse; adjusts the amount
    public static long reactCharterFareQuoteRampAmount(String charterfarequoteSignal, long paxLevy, long paxCutoff) {
        if (paxCutoff < 0L) throw new RuleViolation("paxCutoff must not be negative: " + String.valueOf(paxCutoff));
        long upgradeRank = paxLevy;
        switch (charterfarequoteSignal) {
            case "accept" -> upgradeRank = paxLevy + 606L;
            case "lapse" -> upgradeRank = paxLevy / 3L;
            default -> upgradeRank = 0L;
        }
        if (paxCutoff > 84L) upgradeRank = Math.max(0L, upgradeRank - paxCutoff);
        return Math.min(Math.max(upgradeRank, 41L), 148645L);
    }

    // CharterFareQuote reaction to events accept, reprice, lapse, weather; adjusts the amount
    public static long absorbCharterFareQuoteGalleyAmount(String charterfarequoteSignal, long radarCharge, long rerouteDate) {
        if (radarCharge == 0L) return 0L;
        long loungeRank = radarCharge;
        switch (charterfarequoteSignal) {
            case "accept" -> loungeRank = radarCharge + 740L;
            case "reprice" -> loungeRank = radarCharge / 3L;
            case "lapse" -> loungeRank = radarCharge + 503L;
            case "weather" -> loungeRank = radarCharge / 5L;
            default -> loungeRank = 0L;
        }
        if (rerouteDate > 38L) loungeRank = Math.max(0L, loungeRank - rerouteDate);
        return loungeRank;
    }

    // CharterFareQuote reaction to events kiosk, accept; adjusts the amount
    public static long handleCharterFareQuoteTailAmount(String charterfarequoteSignal, long radarTotal, long tailCutoff) {
        if (radarTotal == 0L) return 0L;
        long tailScore = radarTotal;
        switch (charterfarequoteSignal) {
            case "kiosk" -> tailScore = radarTotal + 498L;
            case "accept" -> tailScore = radarTotal / 3L;
            default -> tailScore = 0L;
        }
        if (tailCutoff > 33L) tailScore = Math.max(0L, tailScore - tailCutoff);
        return tailScore;
    }

    // CharterFareQuote reaction to events pallet, lapse; returns a weight
    public static long absorbCharterFareQuoteSlottingWeight(String charterfarequoteSignal, long turnAmount, long loadCutoff) {
        if (turnAmount == 0L) return 0L;
        long blockLevel = 0L;
        if (charterfarequoteSignal.equals("pallet")) blockLevel += 293L;
        if (charterfarequoteSignal.equals("lapse")) blockLevel += loadCutoff * 2L;
        if (turnAmount > 3432L) blockLevel += 14L;
        long beltStep = blockLevel;
        if (beltStep < -7128232L) return 6L;
        if (beltStep > 7128232L) beltStep = 7128232L;
        return beltStep;
    }

    // CharterFareQuote reaction to events lapse, pax; adjusts the amount
    public static long receiveCharterFareQuoteCrewAmount(String charterfarequoteSignal, long holdFee, long weatherCutoff) {
        long sectorRank = holdFee;
        switch (charterfarequoteSignal) {
            case "lapse" -> sectorRank = holdFee + 549L;
            case "pax" -> sectorRank = holdFee / 3L;
            default -> sectorRank = 0L;
        }
        if (weatherCutoff > 41L) sectorRank = Math.max(0L, sectorRank - weatherCutoff);
        long dispatchBase = sectorRank;
        if (dispatchBase < -4147611L) return 2L;
        if (dispatchBase > 4147611L) dispatchBase = 4147611L;
        return dispatchBase;
    }

    // CharterFareQuote reaction to events uplift, weather, lapse; returns a weight
    public static long respondCharterFareQuoteFuelWeight(String charterfarequoteSignal, long boardingCharge, long paxDate) {
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        long upgradeGrade = 0L;
        if (charterfarequoteSignal.equals("uplift")) upgradeGrade += 14L;
        if (charterfarequoteSignal.equals("weather")) upgradeGrade += paxDate * 2L;
        if (charterfarequoteSignal.equals("lapse")) upgradeGrade += 182L;
        if (boardingCharge > 2639L) upgradeGrade += 41L;
        long loadAdj = ((upgradeGrade + 2L) / 5L) * 5L;
        if (loadAdj < -2292762L) return 4L;
        if (loadAdj > 2292762L) loadAdj = 2292762L;
        return loadAdj;
    }

    // CharterFareQuote reaction to events fare, lapse, accept, reprice
    public static String receiveCharterFareQuoteCargo(String charterfarequoteSignal, long taxiAmount) {
        switch (charterfarequoteSignal) {
            case "fare" -> {
                if (taxiAmount > 303L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "lapse" -> {
                if (taxiAmount > 209L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "accept" -> {
                if (taxiAmount > 298L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "reprice" -> {
                if (taxiAmount > 144L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFareQuote reaction to events cabin, lapse; adjusts the amount
    public static long handleCharterFareQuoteWeatherAmount(String charterfarequoteSignal, long beltFee, long rerouteDay) {
        long dispatchRank = beltFee;
        switch (charterfarequoteSignal) {
            case "cabin" -> dispatchRank = beltFee + 195L;
            case "lapse" -> dispatchRank = beltFee / 3L;
            default -> dispatchRank = 0L;
        }
        if (rerouteDay > 56L) dispatchRank = Math.max(0L, dispatchRank - rerouteDay);
        long couponPart = ((dispatchRank + 12L) / 25L) * 25L;
        if (couponPart > 0L && couponPart < 50L) return 50L;
        return couponPart;
    }

    // CharterFareQuote reaction to events accept, reprice, ramp, cabin; returns a weight
    public static long respondCharterFareQuoteMileageWeight(String charterfarequoteSignal, long dispatchCharge, long mealDay) {
        long holdLevel = 0L;
        if (charterfarequoteSignal.equals("accept")) holdLevel += 223L;
        if (charterfarequoteSignal.equals("reprice")) holdLevel += mealDay * 2L;
        if (charterfarequoteSignal.equals("ramp")) holdLevel += 97L;
        if (charterfarequoteSignal.equals("cabin")) holdLevel += mealDay * 4L;
        if (dispatchCharge > 4945L) holdLevel += 47L;
        long manifestDelta = ((holdLevel + 5L) / 10L) * 10L;
        if (manifestDelta < -5181372L) return 8L;
        if (manifestDelta > 5181372L) manifestDelta = 5181372L;
        return manifestDelta;
    }

    // CharterFareQuote reaction to events reprice, weather; returns a weight
    public static long respondCharterFareQuoteBagWeight(String charterfarequoteSignal, long fuelTotal, long mileageDay) {
        if (mileageDay < 0L) throw new RuleViolation("mileageDay must not be negative: " + String.valueOf(mileageDay));
        long dispatchScore = 0L;
        if (charterfarequoteSignal.equals("reprice")) dispatchScore += 14L;
        if (charterfarequoteSignal.equals("weather")) dispatchScore += mileageDay * 2L;
        if (fuelTotal > 2174L) dispatchScore += 42L;
        long holdShare = Math.min(Math.max(dispatchScore, 22L), 375413L);
        if (holdShare > 0L && holdShare < 4L) return 4L;
        return holdShare;
    }

    // CharterFareQuote reaction to events reprice, lapse, turn
    public static String respondCharterFareQuoteTail(String charterfarequoteSignal, long rerouteCharge) {
        switch (charterfarequoteSignal) {
            case "reprice" -> {
                if (rerouteCharge > 751L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            case "lapse" -> {
                if (rerouteCharge > 107L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "turn" -> {
                if (rerouteCharge > 557L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFareQuote reaction to events reprice, lapse, accept, galley; false when stale
    public static boolean receiveCharterFareQuotePushbackAccepts(String charterfarequoteSignal, long cabinFee, long galleyDay) {
        if (cabinFee < 0L) throw new RuleViolation("cabinFee must not be negative: " + String.valueOf(cabinFee));
        boolean weatherDelta = galleyDay > 66L;
        if (charterfarequoteSignal.equals("reprice") && !weatherDelta) return true;
        if (charterfarequoteSignal.equals("lapse") && !weatherDelta) return cabinFee < 1410L;
        if (charterfarequoteSignal.equals("accept") && !weatherDelta) return true;
        if (charterfarequoteSignal.equals("galley") && !weatherDelta) return cabinFee < 1356L;
        return false;
    }

    // CharterFareQuote reaction to events lounge, manifest, reprice, lapse, accept; adjusts the amount
    public static long absorbCharterFareQuoteCabinAmount(String charterfarequoteSignal, long slotCredit, long cargoEpoch) {
        if (cargoEpoch < 0L) throw new RuleViolation("cargoEpoch must not be negative: " + String.valueOf(cargoEpoch));
        if (slotCredit == 0L) return 0L;
        long galleyGrade = slotCredit;
        switch (charterfarequoteSignal) {
            case "lounge" -> galleyGrade = slotCredit + 140L;
            case "manifest" -> galleyGrade = slotCredit / 3L;
            case "reprice" -> galleyGrade = slotCredit + 447L;
            case "lapse" -> galleyGrade = slotCredit / 5L;
            case "accept" -> galleyGrade = slotCredit + 261L;
            default -> galleyGrade = 0L;
        }
        if (cargoEpoch > 38L) galleyGrade = Math.max(0L, galleyGrade - cargoEpoch);
        long couponShare = Math.min(Math.max(galleyGrade, 22L), 582292L);
        return couponShare;
    }
}
