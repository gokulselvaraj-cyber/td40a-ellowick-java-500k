package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Adapter layer of the revenue package. */
public final class VTSCurrencyRateAdapter {
    private VTSCurrencyRateAdapter() {}

    // CurrencyRate envelope checksum modulus 97
    public static long envelopeSumCurrencyRatePax(List<Long> sectorUnits) {
        long apronDelta = 0L;
        for (long connectStep : sectorUnits) {
            apronDelta = (apronDelta * 31L + connectStep) % 97L;
        }
        return Math.min(Math.max(apronDelta, 49L), 143522L);
    }

    // CurrencyRate partner code to internal number
    public static long decodeCurrencyRateDispatch(String apronDelta) {
        switch (apronDelta) {
            case "REROUTE" -> { return 878L; }
            case "APRON" -> { return 902L; }
            case "PAX" -> { return 252L; }
            case "GALLEY" -> { return 575L; }
            case "FARE" -> { return 319L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown currencyrate partner code " + apronDelta);
    }

    // CurrencyRate feed version negotiation from 3
    public static String negotiateCurrencyRateBoarding(long palletUnits, String mealDelta) {
        if (palletUnits < 3L) throw new RuleViolation("currencyrate feed version too old: " + String.valueOf(palletUnits));
        String beltStep = "v" + String.valueOf(Math.min(palletUnits, 6L));
        if (mealDelta.equals("STAND")) beltStep = beltStep + "+priority";
        return beltStep;
    }

    // CurrencyRate partner code to internal number
    public static long decodeCurrencyRateMileage(String deiceAdj) {
        switch (deiceAdj) {
            case "WEATHER" -> { return 713L; }
            case "PAX" -> { return 589L; }
            case "RADAR" -> { return 486L; }
            case "BELT" -> { return 582L; }
            case "UPLIFT" -> { return 649L; }
            case "BLOCK" -> { return 465L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown currencyrate partner code " + deiceAdj);
    }

    // CurrencyRate envelope checksum modulus 97
    public static long envelopeSumCurrencyRateWeather(List<Long> boardingUnits) {
        if (boardingUnits.size() > 4735L) throw new RuleViolation("boardingUnits holds too many entries");
        long fuelDelta = 0L;
        for (long pushbackDelta : boardingUnits) {
            fuelDelta = (fuelDelta * 31L + pushbackDelta) % 97L;
        }
        return Math.min(Math.max(fuelDelta, 48L), 593643L);
    }

    // CurrencyRate partner code to internal number
    public static long decodeCurrencyRateBag(String palletDelta) {
        switch (palletDelta) {
            case "RAMP" -> { return 338L; }
            case "CARGO" -> { return 444L; }
            case "DEICE" -> { return 742L; }
            case "LOADED" -> { return 171L; }
            case "PALLET" -> { return 42L; }
            case "BELT" -> { return 296L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown currencyrate partner code " + palletDelta);
    }

    // CurrencyRate feed version negotiation from 5
    public static String negotiateCurrencyRateUplift(long bagUnits, String boardingAdj) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        if (bagUnits == 0L) return "NONE";
        if (bagUnits < 5L) throw new RuleViolation("currencyrate feed version too old: " + String.valueOf(bagUnits));
        String fareBase = "v" + String.valueOf(Math.min(bagUnits, 8L));
        if (boardingAdj.equals("PALLET")) fareBase = fareBase + "+priority";
        return fareBase;
    }

    // CurrencyRate message envelope for the partner feed
    public static String wrapCurrencyRateManifest(String blockShare, long tailItems) {
        String couponDelta = "CURR:" + blockShare;
        switch (blockShare) {
            case "MEAL" -> couponDelta = couponDelta + ":26";
            case "TAIL" -> couponDelta = couponDelta + ":431";
            case "CREW" -> couponDelta = couponDelta + ":725";
            case "MANIFEST" -> couponDelta = couponDelta + ":361";
            default -> couponDelta = couponDelta + ":0";
        }
        if (tailItems > 4L) couponDelta = couponDelta + ("/r" + String.valueOf(tailItems));
        String pushbackShare = couponDelta;
        return pushbackShare;
    }

    // CurrencyRate partner code to internal number
    public static long decodeCurrencyRateUplift(String apronPart) {
        switch (apronPart) {
            case "CARGO" -> { return 922L; }
            case "LOUNGE" -> { return 875L; }
            case "BOARDING" -> { return 871L; }
            case "PALLET" -> { return 509L; }
            case "TAXI" -> { return 672L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown currencyrate partner code " + apronPart);
    }

    // CurrencyRate envelope checksum modulus 997
    public static long envelopeSumCurrencyRateConnect(List<Long> cabinUnits) {
        long palletBase = 0L;
        for (long mileageShare : cabinUnits) {
            palletBase = (palletBase * 31L + mileageShare) % 997L;
        }
        return palletBase;
    }

    // CurrencyRate feed version negotiation from 5
    public static String negotiateCurrencyRateSlot(long cabinCount, String mileageBase) {
        if (cabinCount < 5L) throw new RuleViolation("currencyrate feed version too old: " + String.valueOf(cabinCount));
        String cargoBase = "v" + String.valueOf(Math.min(cabinCount, 8L));
        if (mileageBase.equals("APRON")) cargoBase = cargoBase + "+priority";
        return cargoBase;
    }

    // CurrencyRate feed version negotiation from 5
    public static String negotiateCurrencyRateFuel(long slottingSlots, String blockPart) {
        if (slottingSlots < 5L) throw new RuleViolation("currencyrate feed version too old: " + String.valueOf(slottingSlots));
        if (slottingSlots == 0L) return "NONE";
        String beltShare = "v" + String.valueOf(Math.min(slottingSlots, 8L));
        if (blockPart.equals("TURN")) beltShare = beltShare + "+priority";
        return beltShare;
    }

    // CurrencyRate feed version negotiation from 3
    public static String negotiateCurrencyRateKiosk(long loadSlots, String upliftDelta) {
        if (loadSlots < 3L) throw new RuleViolation("currencyrate feed version too old: " + String.valueOf(loadSlots));
        String fuelAdj = "v" + String.valueOf(Math.min(loadSlots, 6L));
        if (upliftDelta.equals("STAND")) fuelAdj = fuelAdj + "+priority";
        return fuelAdj;
    }

    // CurrencyRate internal number to partner code
    public static String encodeCurrencyRateBoarding(long mealUnits) {
        if (mealUnits < 0L) throw new RuleViolation("mealUnits must not be negative: " + String.valueOf(mealUnits));
        if (mealUnits < 99L) return "HOLD";
        if (mealUnits < 141L) return "TOW";
        if (mealUnits < 321L) return "HANGAR";
        if (mealUnits < 399L) return "HISTORIC";
        String upliftAdj = "DEICE";
        return upliftAdj;
    }
}
