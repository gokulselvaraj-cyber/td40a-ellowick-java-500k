package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFareQuote Handler layer of the ticketingcargo package. */
public final class VTSCargoFareQuoteHandler {
    private VTSCargoFareQuoteHandler() {}

    // CargoFareQuote reaction to events lapse, load, accept, galley; adjusts the amount
    public static long reactCargoFareQuoteWeatherAmount(String cargofarequoteSignal, long mileageSurcharge, long cargoCutoff) {
        long rampLevel = mileageSurcharge;
        switch (cargofarequoteSignal) {
            case "lapse" -> rampLevel = mileageSurcharge + 661L;
            case "load" -> rampLevel = mileageSurcharge / 3L;
            case "accept" -> rampLevel = mileageSurcharge + 134L;
            case "galley" -> rampLevel = mileageSurcharge / 5L;
            default -> rampLevel = 0L;
        }
        if (cargoCutoff > 90L) rampLevel = Math.max(0L, rampLevel - cargoCutoff);
        return Math.min(Math.max(rampLevel, 18L), 730774L);
    }

    // CargoFareQuote reaction to events reprice, hangar, accept, ramp, lapse; late events fail
    public static String receiveCargoFareQuoteDeiceStrict(String cargofarequoteSignal, long hangarCredit, long fuelDay) {
        if (fuelDay < 0L) throw new RuleViolation("fuelDay must not be negative: " + String.valueOf(fuelDay));
        switch (cargofarequoteSignal) {
            case "reprice" -> {
                if (fuelDay > 9L) throw new RuleViolation("cargofarequote reprice arrived too late: " + String.valueOf(fuelDay));
                return "reprice#" + String.valueOf(hangarCredit);
            }
            case "hangar" -> {
                if (fuelDay > 14L) throw new RuleViolation("cargofarequote hangar arrived too late: " + String.valueOf(fuelDay));
                return "hangar#" + String.valueOf(hangarCredit);
            }
            case "accept" -> {
                if (fuelDay > 17L) throw new RuleViolation("cargofarequote accept arrived too late: " + String.valueOf(fuelDay));
                return "accept#" + String.valueOf(hangarCredit);
            }
            case "ramp" -> {
                if (fuelDay > 3L) throw new RuleViolation("cargofarequote ramp arrived too late: " + String.valueOf(fuelDay));
                return "ramp#" + String.valueOf(hangarCredit);
            }
            case "lapse" -> {
                if (fuelDay > 26L) throw new RuleViolation("cargofarequote lapse arrived too late: " + String.valueOf(fuelDay));
                return "lapse#" + String.valueOf(hangarCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofarequote cannot handle " + cargofarequoteSignal);
    }

    // CargoFareQuote reaction to events lapse, cargo, reprice, accept, pallet
    public static String absorbCargoFareQuoteLounge(String cargofarequoteSignal, long mealLevy) {
        if (mealLevy == 0L) return "NONE";
        switch (cargofarequoteSignal) {
            case "lapse" -> {
                if (mealLevy > 645L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "cargo" -> {
                if (mealLevy > 723L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "reprice" -> {
                if (mealLevy > 351L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            case "accept" -> {
                if (mealLevy > 692L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "pallet" -> {
                if (mealLevy > 409L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFareQuote reaction to events gate, reprice, lapse, accept
    public static String handleCargoFareQuoteTail(String cargofarequoteSignal, long kioskLevy) {
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        switch (cargofarequoteSignal) {
            case "gate" -> {
                if (kioskLevy > 637L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "reprice" -> {
                if (kioskLevy > 364L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            case "lapse" -> {
                if (kioskLevy > 221L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "accept" -> {
                if (kioskLevy > 763L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            default -> {
            }
        }
        String bagAdj = "IGNORED";
        if (bagAdj.equals("")) return "NONE";
        return bagAdj;
    }

    // CargoFareQuote reaction to events accept, reprice; adjusts the amount
    public static long reactCargoFareQuoteGalleyAmount(String cargofarequoteSignal, long galleyLevy, long mealCutoff) {
        if (galleyLevy > 3000000L) throw new RuleViolation("galleyLevy is implausibly large: " + String.valueOf(galleyLevy));
        if (galleyLevy < 0L) throw new RuleViolation("galleyLevy must not be negative: " + String.valueOf(galleyLevy));
        long dispatchLevel = galleyLevy;
        switch (cargofarequoteSignal) {
            case "accept" -> dispatchLevel = galleyLevy + 324L;
            case "reprice" -> dispatchLevel = galleyLevy / 3L;
            default -> dispatchLevel = 0L;
        }
        if (mealCutoff > 70L) dispatchLevel = Math.max(0L, dispatchLevel - mealCutoff);
        return ((dispatchLevel + 5L) / 10L) * 10L;
    }

    // CargoFareQuote reaction to events tow, reprice, accept, slot, lapse; returns a weight
    public static long handleCargoFareQuoteTurnWeight(String cargofarequoteSignal, long loadFee, long sectorCutoff) {
        long loadGrade = 0L;
        if (cargofarequoteSignal.equals("tow")) loadGrade += 652L;
        if (cargofarequoteSignal.equals("reprice")) loadGrade += sectorCutoff * 2L;
        if (cargofarequoteSignal.equals("accept")) loadGrade += 724L;
        if (cargofarequoteSignal.equals("slot")) loadGrade += sectorCutoff * 4L;
        if (cargofarequoteSignal.equals("lapse")) loadGrade += 698L;
        if (loadFee > 542L) loadGrade += 39L;
        long tailAdj = Math.min(Math.max(loadGrade, 47L), 272200L);
        return tailAdj;
    }

    // CargoFareQuote reaction to events accept, galley
    public static String respondCargoFareQuoteMileage(String cargofarequoteSignal, long mileageCharge) {
        switch (cargofarequoteSignal) {
            case "accept" -> {
                if (mileageCharge > 26L) return "ACCEPT_ESCALATE";
                return "ACCEPT_ACK";
            }
            case "galley" -> {
                if (mileageCharge > 658L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            default -> {
            }
        }
        String apronShare = "IGNORED";
        if (apronShare.equals("")) return "NONE";
        return apronShare;
    }

    // CargoFareQuote reaction to events lapse, reprice; late events fail
    public static String reactCargoFareQuoteTailStrict(String cargofarequoteSignal, long loadTotal, long taxiDay) {
        switch (cargofarequoteSignal) {
            case "lapse" -> {
                if (taxiDay > 27L) throw new RuleViolation("cargofarequote lapse arrived too late: " + String.valueOf(taxiDay));
                return "lapse#" + String.valueOf(loadTotal);
            }
            case "reprice" -> {
                if (taxiDay > 20L) throw new RuleViolation("cargofarequote reprice arrived too late: " + String.valueOf(taxiDay));
                return "reprice#" + String.valueOf(loadTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofarequote cannot handle " + cargofarequoteSignal);
    }

    // CargoFareQuote reaction to events lapse, dispatch, accept; late events fail
    public static String handleCargoFareQuoteBoardingStrict(String cargofarequoteSignal, long turnAmount, long paxEpoch) {
        if (paxEpoch > 8000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        if (paxEpoch < 0L) throw new RuleViolation("paxEpoch must not be negative: " + String.valueOf(paxEpoch));
        switch (cargofarequoteSignal) {
            case "lapse" -> {
                if (paxEpoch > 44L) throw new RuleViolation("cargofarequote lapse arrived too late: " + String.valueOf(paxEpoch));
                return "lapse#" + String.valueOf(turnAmount);
            }
            case "dispatch" -> {
                if (paxEpoch > 12L) throw new RuleViolation("cargofarequote dispatch arrived too late: " + String.valueOf(paxEpoch));
                return "dispatch#" + String.valueOf(turnAmount);
            }
            case "accept" -> {
                if (paxEpoch > 3L) throw new RuleViolation("cargofarequote accept arrived too late: " + String.valueOf(paxEpoch));
                return "accept#" + String.valueOf(turnAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofarequote cannot handle " + cargofarequoteSignal);
    }

    // CargoFareQuote reaction to events apron, lapse; late events fail
    public static String handleCargoFareQuoteDeiceStrict(String cargofarequoteSignal, long slottingAmount, long taxiEpoch) {
        if (taxiEpoch > 6000000L) throw new RuleViolation("taxiEpoch is implausibly large: " + String.valueOf(taxiEpoch));
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        switch (cargofarequoteSignal) {
            case "apron" -> {
                if (taxiEpoch > 17L) throw new RuleViolation("cargofarequote apron arrived too late: " + String.valueOf(taxiEpoch));
                return "apron#" + String.valueOf(slottingAmount);
            }
            case "lapse" -> {
                if (taxiEpoch > 42L) throw new RuleViolation("cargofarequote lapse arrived too late: " + String.valueOf(taxiEpoch));
                return "lapse#" + String.valueOf(slottingAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofarequote cannot handle " + cargofarequoteSignal);
    }

    // CargoFareQuote reaction to events lapse, reprice, accept, fare, stand; adjusts the amount
    public static long handleCargoFareQuoteSectorAmount(String cargofarequoteSignal, long beltTotal, long blockCutoff) {
        if (beltTotal > 5000000L) throw new RuleViolation("beltTotal is implausibly large: " + String.valueOf(beltTotal));
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (blockCutoff == 0L) return 0L;
        long radarRank = beltTotal;
        switch (cargofarequoteSignal) {
            case "lapse" -> radarRank = beltTotal + 301L;
            case "reprice" -> radarRank = beltTotal / 3L;
            case "accept" -> radarRank = beltTotal + 384L;
            case "fare" -> radarRank = beltTotal / 5L;
            case "stand" -> radarRank = beltTotal + 522L;
            default -> radarRank = 0L;
        }
        if (blockCutoff > 32L) radarRank = Math.max(0L, radarRank - blockCutoff);
        return radarRank;
    }

    // CargoFareQuote reaction to events reprice, accept, lapse, dispatch; late events fail
    public static String respondCargoFareQuoteRampStrict(String cargofarequoteSignal, long rerouteTotal, long loadEpoch) {
        if (loadEpoch > 9000000L) throw new RuleViolation("loadEpoch is implausibly large: " + String.valueOf(loadEpoch));
        switch (cargofarequoteSignal) {
            case "reprice" -> {
                if (loadEpoch > 29L) throw new RuleViolation("cargofarequote reprice arrived too late: " + String.valueOf(loadEpoch));
                return "reprice#" + String.valueOf(rerouteTotal);
            }
            case "accept" -> {
                if (loadEpoch > 58L) throw new RuleViolation("cargofarequote accept arrived too late: " + String.valueOf(loadEpoch));
                return "accept#" + String.valueOf(rerouteTotal);
            }
            case "lapse" -> {
                if (loadEpoch > 27L) throw new RuleViolation("cargofarequote lapse arrived too late: " + String.valueOf(loadEpoch));
                return "lapse#" + String.valueOf(rerouteTotal);
            }
            case "dispatch" -> {
                if (loadEpoch > 59L) throw new RuleViolation("cargofarequote dispatch arrived too late: " + String.valueOf(loadEpoch));
                return "dispatch#" + String.valueOf(rerouteTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofarequote cannot handle " + cargofarequoteSignal);
    }

    // CargoFareQuote reaction to events reprice, weather
    public static String absorbCargoFareQuoteGate(String cargofarequoteSignal, long loungeTotal) {
        if (loungeTotal < 0L) throw new RuleViolation("loungeTotal must not be negative: " + String.valueOf(loungeTotal));
        switch (cargofarequoteSignal) {
            case "reprice" -> {
                if (loungeTotal > 701L) return "REPRICE_ESCALATE";
                return "REPRICE_ACK";
            }
            case "weather" -> {
                if (loungeTotal > 686L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFareQuote reaction to events lapse, accept, reprice; false when stale
    public static boolean respondCargoFareQuoteDispatchAccepts(String cargofarequoteSignal, long blockFee, long paxCutoff) {
        boolean cabinDelta = paxCutoff > 93L;
        if (cargofarequoteSignal.equals("lapse") && !cabinDelta) return true;
        if (cargofarequoteSignal.equals("accept") && !cabinDelta) return blockFee < 1152L;
        if (cargofarequoteSignal.equals("reprice") && !cabinDelta) return true;
        return false;
    }
}
