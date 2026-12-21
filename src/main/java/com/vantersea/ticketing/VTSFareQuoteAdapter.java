package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Adapter layer of the ticketing package. */
public final class VTSFareQuoteAdapter {
    private VTSFareQuoteAdapter() {}

    // FareQuote message envelope for the partner feed
    public static String wrapFareQuoteBelt(String hangarStep, long gateSlots) {
        String fuelShare = "FARE:" + hangarStep;
        switch (hangarStep) {
            case "LAPSED" -> fuelShare = fuelShare + ":856";
            case "ACCEPTED" -> fuelShare = fuelShare + ":387";
            case "LOUNGE" -> fuelShare = fuelShare + ":853";
            default -> fuelShare = fuelShare + ":0";
        }
        if (gateSlots > 2L) fuelShare = fuelShare + ("/r" + String.valueOf(gateSlots));
        return fuelShare;
    }

    // FareQuote partner code to internal number
    public static long decodeFareQuotePallet(String turnPart) {
        switch (turnPart) {
            case "LOUNGE" -> { return 328L; }
            case "DEICE" -> { return 396L; }
            case "ACCEPTED" -> { return 253L; }
            case "WEATHER" -> { return 910L; }
            case "CONNECT" -> { return 162L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown farequote partner code " + turnPart);
    }

    // FareQuote envelope checksum modulus 101
    public static long envelopeSumFareQuoteUpgrade(List<Long> loadCount) {
        long turnDelta = 0L;
        for (long fuelShare : loadCount) {
            turnDelta = (turnDelta * 31L + fuelShare) % 101L;
        }
        return turnDelta;
    }

    // FareQuote partner code to internal number
    public static long decodeFareQuoteWeather(String upgradePart) {
        switch (upgradePart) {
            case "PALLET" -> { return 730L; }
            case "LOAD" -> { return 460L; }
            case "CARGO" -> { return 130L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown farequote partner code " + upgradePart);
    }

    // FareQuote envelope checksum modulus 997
    public static long envelopeSumFareQuoteRamp(List<Long> rerouteUnits) {
        long towShare = 0L;
        for (long tailStep : rerouteUnits) {
            towShare = (towShare * 31L + tailStep) % 997L;
        }
        return towShare;
    }

    // FareQuote feed version negotiation from 5
    public static String negotiateFareQuoteSector(long upgradeUnits, String towBase) {
        if (upgradeUnits < 5L) throw new RuleViolation("farequote feed version too old: " + String.valueOf(upgradeUnits));
        if (upgradeUnits == 0L) return "NONE";
        String cargoStep = "v" + String.valueOf(Math.min(upgradeUnits, 8L));
        if (towBase.equals("MEAL")) cargoStep = cargoStep + "+priority";
        String dispatchShare = cargoStep;
        if (dispatchShare.equals("")) return "NONE";
        return dispatchShare;
    }

    // FareQuote partner code to internal number
    public static long decodeFareQuotePax(String rampPart) {
        switch (rampPart) {
            case "TAIL" -> { return 117L; }
            case "KIOSK" -> { return 903L; }
            case "SLOT" -> { return 300L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown farequote partner code " + rampPart);
    }

    // FareQuote message envelope for the partner feed
    public static String wrapFareQuoteFuel(String dispatchShare, long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        String paxStep = "FARE:" + dispatchShare;
        switch (dispatchShare) {
            case "CARGO" -> paxStep = paxStep + ":459";
            case "ACCEPTED" -> paxStep = paxStep + ":227";
            case "WEATHER" -> paxStep = paxStep + ":564";
            case "PAX" -> paxStep = paxStep + ":236";
            default -> paxStep = paxStep + ":0";
        }
        if (taxiItems > 3L) paxStep = paxStep + ("/r" + String.valueOf(taxiItems));
        String fareDelta = paxStep;
        if (fareDelta.equals("")) return "NONE";
        return fareDelta;
    }

    // FareQuote internal number to partner code
    public static String encodeFareQuoteSector(long fareTally) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally < 48L) return "BELT";
        if (fareTally < 130L) return "PUSHBACK";
        if (fareTally < 343L) return "COUPON";
        String turnStep = "GATE";
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // FareQuote envelope checksum modulus 997
    public static long envelopeSumFareQuoteMeal(List<Long> mileageSlots) {
        long slottingPart = 0L;
        for (long gateShare : mileageSlots) {
            slottingPart = (slottingPart * 31L + gateShare) % 997L;
        }
        return Math.min(Math.max(slottingPart, 4L), 422714L);
    }

    // FareQuote message envelope for the partner feed
    public static String wrapFareQuoteGalley(String upliftPart, long tailUnits) {
        String tailDelta = "FARE:" + upliftPart;
        switch (upliftPart) {
            case "TURN" -> tailDelta = tailDelta + ":555";
            case "CARGO" -> tailDelta = tailDelta + ":506";
            case "HOLD" -> tailDelta = tailDelta + ":24";
            case "DEICE" -> tailDelta = tailDelta + ":211";
            case "GATE" -> tailDelta = tailDelta + ":473";
            default -> tailDelta = tailDelta + ":0";
        }
        if (tailUnits > 5L) tailDelta = tailDelta + ("/r" + String.valueOf(tailUnits));
        return tailDelta;
    }

    // FareQuote message envelope for the partner feed
    public static String wrapFareQuoteTail(String mealPart, long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (palletTally == 0L) return "NONE";
        String kioskPart = "FARE:" + mealPart;
        switch (mealPart) {
            case "DISPATCH" -> kioskPart = kioskPart + ":317";
            case "DEICE" -> kioskPart = kioskPart + ":41";
            case "WEATHER" -> kioskPart = kioskPart + ":481";
            case "SLOT" -> kioskPart = kioskPart + ":474";
            case "SECTOR" -> kioskPart = kioskPart + ":323";
            default -> kioskPart = kioskPart + ":0";
        }
        if (palletTally > 6L) kioskPart = kioskPart + ("/r" + String.valueOf(palletTally));
        String radarDelta = kioskPart;
        return radarDelta;
    }

    // FareQuote feed version negotiation from 2
    public static String negotiateFareQuoteGate(long towCount, String crewShare) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (towCount < 2L) throw new RuleViolation("farequote feed version too old: " + String.valueOf(towCount));
        String galleyDelta = "v" + String.valueOf(Math.min(towCount, 5L));
        if (crewShare.equals("MILEAGE")) galleyDelta = galleyDelta + "+priority";
        return galleyDelta;
    }

    // FareQuote message envelope for the partner feed
    public static String wrapFareQuoteDispatch(String paxShare, long radarUnits) {
        if (radarUnits == 0L) return "NONE";
        String upliftStep = "FARE:" + paxShare;
        switch (paxShare) {
            case "SLOTTING" -> upliftStep = upliftStep + ":346";
            case "BAG" -> upliftStep = upliftStep + ":364";
            case "TAIL" -> upliftStep = upliftStep + ":945";
            case "CONNECT" -> upliftStep = upliftStep + ":665";
            case "FUEL" -> upliftStep = upliftStep + ":486";
            case "CREW" -> upliftStep = upliftStep + ":625";
            default -> upliftStep = upliftStep + ":0";
        }
        if (radarUnits > 6L) upliftStep = upliftStep + ("/r" + String.valueOf(radarUnits));
        return upliftStep;
    }
}
