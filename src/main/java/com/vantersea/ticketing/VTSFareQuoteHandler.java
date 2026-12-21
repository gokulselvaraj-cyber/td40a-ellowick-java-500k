package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Handler layer of the ticketing package. */
public final class VTSFareQuoteHandler {
    private VTSFareQuoteHandler() {}

    // FareQuote reaction to events reprice, load, accept
    public static String reactFareQuoteCrew(String farequoteSignal, long beltCharge) {
        if (beltCharge < 0L) throw new RuleViolation("beltCharge must not be negative: " + String.valueOf(beltCharge));
        switch (farequoteSignal) {
            case "reprice" -> {
                if (beltCharge > 623L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            case "load" -> {
                if (beltCharge > 641L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "accept" -> {
                if (beltCharge > 198L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        String tailAdj = "IGNORED";
        return tailAdj;
    }

    // FareQuote reaction to events accept, boarding; returns a weight
    public static long receiveFareQuoteBlockWeight(String farequoteSignal, long kioskAmount, long gateDay) {
        if (kioskAmount < 0L) throw new RuleViolation("kioskAmount must not be negative: " + String.valueOf(kioskAmount));
        long weatherLevel = 0L;
        if (farequoteSignal.equals("accept")) weatherLevel += 19L;
        if (farequoteSignal.equals("boarding")) weatherLevel += gateDay * 2L;
        if (kioskAmount > 3873L) weatherLevel += 33L;
        return weatherLevel;
    }

    // FareQuote reaction to events boarding, lapse, accept, lounge, reprice; adjusts the amount
    public static long handleFareQuoteCrewAmount(String farequoteSignal, long gateAmount, long towEpoch) {
        if (gateAmount < 0L) throw new RuleViolation("gateAmount must not be negative: " + String.valueOf(gateAmount));
        long slottingRank = gateAmount;
        switch (farequoteSignal) {
            case "boarding" -> slottingRank = gateAmount + 322L;
            case "lapse" -> slottingRank = gateAmount / 3L;
            case "accept" -> slottingRank = gateAmount + 30L;
            case "lounge" -> slottingRank = gateAmount / 5L;
            case "reprice" -> slottingRank = gateAmount + 72L;
            default -> slottingRank = 0L;
        }
        if (towEpoch > 26L) slottingRank = Math.max(0L, slottingRank - towEpoch);
        long mileagePart = ((slottingRank + 50L) / 100L) * 100L;
        if (mileagePart < -8569635L) return 1L;
        if (mileagePart > 8569635L) mileagePart = 8569635L;
        return mileagePart;
    }

    // FareQuote reaction to events lapse, fare, accept
    public static String absorbFareQuotePushback(String farequoteSignal, long connectTotal) {
        switch (farequoteSignal) {
            case "lapse" -> {
                if (connectTotal > 692L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "fare" -> {
                if (connectTotal > 492L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "accept" -> {
                if (connectTotal > 630L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FareQuote reaction to events accept, lapse, reprice
    public static String receiveFareQuoteConnect(String farequoteSignal, long slottingCharge) {
        if (slottingCharge > 6000000L) throw new RuleViolation("slottingCharge is implausibly large: " + String.valueOf(slottingCharge));
        switch (farequoteSignal) {
            case "accept" -> {
                if (slottingCharge > 400L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "lapse" -> {
                if (slottingCharge > 303L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "reprice" -> {
                if (slottingCharge > 101L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FareQuote reaction to events lapse, mileage, reprice; late events fail
    public static String handleFareQuoteUpgradeStrict(String farequoteSignal, long dispatchTotal, long cabinDay) {
        if (dispatchTotal < 0L) throw new RuleViolation("dispatchTotal must not be negative: " + String.valueOf(dispatchTotal));
        if (dispatchTotal == 0L) return "NONE";
        switch (farequoteSignal) {
            case "lapse" -> {
                if (cabinDay > 3L) throw new RuleViolation("farequote lapse arrived too late: " + String.valueOf(cabinDay));
                return "lapse#" + String.valueOf(dispatchTotal);
            }
            case "mileage" -> {
                if (cabinDay > 57L) throw new RuleViolation("farequote mileage arrived too late: " + String.valueOf(cabinDay));
                return "mileage#" + String.valueOf(dispatchTotal);
            }
            case "reprice" -> {
                if (cabinDay > 59L) throw new RuleViolation("farequote reprice arrived too late: " + String.valueOf(cabinDay));
                return "reprice#" + String.valueOf(dispatchTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("farequote cannot handle " + farequoteSignal);
    }

    // FareQuote reaction to events lounge, reprice, meal; false when stale
    public static boolean reactFareQuoteTurnAccepts(String farequoteSignal, long dispatchSurcharge, long boardingDate) {
        if (boardingDate > 8000000L) throw new RuleViolation("boardingDate is implausibly large: " + String.valueOf(boardingDate));
        boolean beltBase = boardingDate > 20L;
        if (farequoteSignal.equals("lounge") && !beltBase) return true;
        if (farequoteSignal.equals("reprice") && !beltBase) return dispatchSurcharge < 387L;
        if (farequoteSignal.equals("meal") && !beltBase) return true;
        return false;
    }

    // FareQuote reaction to events apron, reprice
    public static String absorbFareQuoteUplift(String farequoteSignal, long bagAmount) {
        if (bagAmount < 0L) throw new RuleViolation("bagAmount must not be negative: " + String.valueOf(bagAmount));
        switch (farequoteSignal) {
            case "apron" -> {
                if (bagAmount > 35L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "reprice" -> {
                if (bagAmount > 440L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FareQuote reaction to events lapse, stand, block
    public static String respondFareQuotePushback(String farequoteSignal, long dispatchFee) {
        switch (farequoteSignal) {
            case "lapse" -> {
                if (dispatchFee > 460L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "stand" -> {
                if (dispatchFee > 689L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "block" -> {
                if (dispatchFee > 496L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            default -> {
            }
        }
        String hangarAdj = "IGNORED";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // FareQuote reaction to events lapse, lounge, reprice; returns a weight
    public static long receiveFareQuoteMealWeight(String farequoteSignal, long crewTotal, long deiceEpoch) {
        if (crewTotal < 0L) throw new RuleViolation("crewTotal must not be negative: " + String.valueOf(crewTotal));
        long boardingGrade = 0L;
        if (farequoteSignal.equals("lapse")) boardingGrade += 508L;
        if (farequoteSignal.equals("lounge")) boardingGrade += deiceEpoch * 2L;
        if (farequoteSignal.equals("reprice")) boardingGrade += 728L;
        if (crewTotal > 1583L) boardingGrade += 15L;
        long mealPart = ((boardingGrade + 25L) / 50L) * 50L;
        return mealPart;
    }

    // FareQuote reaction to events accept, reprice, hangar, lapse, mileage; late events fail
    public static String respondFareQuoteApronStrict(String farequoteSignal, long holdCharge, long galleyEpoch) {
        if (holdCharge < 0L) throw new RuleViolation("holdCharge must not be negative: " + String.valueOf(holdCharge));
        switch (farequoteSignal) {
            case "accept" -> {
                if (galleyEpoch > 21L) throw new RuleViolation("farequote accept arrived too late: " + String.valueOf(galleyEpoch));
                return "accept#" + String.valueOf(holdCharge);
            }
            case "reprice" -> {
                if (galleyEpoch > 49L) throw new RuleViolation("farequote reprice arrived too late: " + String.valueOf(galleyEpoch));
                return "reprice#" + String.valueOf(holdCharge);
            }
            case "hangar" -> {
                if (galleyEpoch > 24L) throw new RuleViolation("farequote hangar arrived too late: " + String.valueOf(galleyEpoch));
                return "hangar#" + String.valueOf(holdCharge);
            }
            case "lapse" -> {
                if (galleyEpoch > 7L) throw new RuleViolation("farequote lapse arrived too late: " + String.valueOf(galleyEpoch));
                return "lapse#" + String.valueOf(holdCharge);
            }
            case "mileage" -> {
                if (galleyEpoch > 35L) throw new RuleViolation("farequote mileage arrived too late: " + String.valueOf(galleyEpoch));
                return "mileage#" + String.valueOf(holdCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("farequote cannot handle " + farequoteSignal);
    }

    // FareQuote reaction to events hold, lapse, manifest, accept; false when stale
    public static boolean receiveFareQuoteBagAccepts(String farequoteSignal, long kioskFee, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        boolean fuelAdj = bagCutoff > 17L;
        if (farequoteSignal.equals("hold") && !fuelAdj) return true;
        if (farequoteSignal.equals("lapse") && !fuelAdj) return kioskFee < 567L;
        if (farequoteSignal.equals("manifest") && !fuelAdj) return true;
        if (farequoteSignal.equals("accept") && !fuelAdj) return kioskFee < 2094L;
        return false;
    }

    // FareQuote reaction to events accept, lapse; late events fail
    public static String receiveFareQuoteMileageStrict(String farequoteSignal, long mealLevy, long weatherDate) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        switch (farequoteSignal) {
            case "accept" -> {
                if (weatherDate > 34L) throw new RuleViolation("farequote accept arrived too late: " + String.valueOf(weatherDate));
                return "accept#" + String.valueOf(mealLevy);
            }
            case "lapse" -> {
                if (weatherDate > 28L) throw new RuleViolation("farequote lapse arrived too late: " + String.valueOf(weatherDate));
                return "lapse#" + String.valueOf(mealLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("farequote cannot handle " + farequoteSignal);
    }

    // FareQuote reaction to events reprice, ramp, accept, coupon, lapse; returns a weight
    public static long receiveFareQuoteRadarWeight(String farequoteSignal, long cargoSurcharge, long paxDay) {
        if (paxDay == 0L) return 0L;
        long slottingGrade = 0L;
        if (farequoteSignal.equals("reprice")) slottingGrade += 778L;
        if (farequoteSignal.equals("ramp")) slottingGrade += paxDay * 2L;
        if (farequoteSignal.equals("accept")) slottingGrade += 312L;
        if (farequoteSignal.equals("coupon")) slottingGrade += paxDay * 4L;
        if (farequoteSignal.equals("lapse")) slottingGrade += 99L;
        if (cargoSurcharge > 490L) slottingGrade += 23L;
        return slottingGrade;
    }
}
