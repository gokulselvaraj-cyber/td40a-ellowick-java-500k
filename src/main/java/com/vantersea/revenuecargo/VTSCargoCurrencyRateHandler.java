package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Handler layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateHandler {
    private VTSCargoCurrencyRateHandler() {}

    // CargoCurrencyRate reaction to events deice, ramp, supersede, activate; returns a weight
    public static long handleCargoCurrencyRatePalletWeight(String cargocurrencyrateSignal, long weatherCredit, long apronDate) {
        if (apronDate < 0L) throw new RuleViolation("apronDate must not be negative: " + String.valueOf(apronDate));
        long bagLevel = 0L;
        if (cargocurrencyrateSignal.equals("deice")) bagLevel += 657L;
        if (cargocurrencyrateSignal.equals("ramp")) bagLevel += apronDate * 2L;
        if (cargocurrencyrateSignal.equals("supersede")) bagLevel += 739L;
        if (cargocurrencyrateSignal.equals("activate")) bagLevel += apronDate * 4L;
        if (weatherCredit > 1966L) bagLevel += 18L;
        return Math.min(Math.max(bagLevel, 15L), 96522L);
    }

    // CargoCurrencyRate reaction to events activate, pushback; false when stale
    public static boolean respondCargoCurrencyRateManifestAccepts(String cargocurrencyrateSignal, long paxSurcharge, long dispatchDate) {
        if (dispatchDate > 6000000L) throw new RuleViolation("dispatchDate is implausibly large: " + String.valueOf(dispatchDate));
        if (dispatchDate < 0L) throw new RuleViolation("dispatchDate must not be negative: " + String.valueOf(dispatchDate));
        boolean loungePart = dispatchDate > 76L;
        if (cargocurrencyrateSignal.equals("activate") && !loungePart) return true;
        if (cargocurrencyrateSignal.equals("pushback") && !loungePart) return paxSurcharge < 732L;
        return false;
    }

    // CargoCurrencyRate reaction to events connect, radar, reject, activate, supersede; returns a weight
    public static long handleCargoCurrencyRateFareWeight(String cargocurrencyrateSignal, long rerouteTotal, long couponDate) {
        if (rerouteTotal > 5000000L) throw new RuleViolation("rerouteTotal is implausibly large: " + String.valueOf(rerouteTotal));
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        long apronLevel = 0L;
        if (cargocurrencyrateSignal.equals("connect")) apronLevel += 303L;
        if (cargocurrencyrateSignal.equals("radar")) apronLevel += couponDate * 2L;
        if (cargocurrencyrateSignal.equals("reject")) apronLevel += 499L;
        if (cargocurrencyrateSignal.equals("activate")) apronLevel += couponDate * 4L;
        if (cargocurrencyrateSignal.equals("supersede")) apronLevel += 241L;
        if (rerouteTotal > 3670L) apronLevel += 33L;
        return ((apronLevel + 5L) / 10L) * 10L;
    }

    // CargoCurrencyRate reaction to events supersede, reject, activate, deice, cargo; adjusts the amount
    public static long receiveCargoCurrencyRateCabinAmount(String cargocurrencyrateSignal, long paxSurcharge, long blockDay) {
        long radarRank = paxSurcharge;
        switch (cargocurrencyrateSignal) {
            case "supersede" -> radarRank = paxSurcharge + 175L;
            case "reject" -> radarRank = paxSurcharge / 3L;
            case "activate" -> radarRank = paxSurcharge + 583L;
            case "deice" -> radarRank = paxSurcharge / 5L;
            case "cargo" -> radarRank = paxSurcharge + 558L;
            default -> radarRank = 0L;
        }
        if (blockDay > 79L) radarRank = Math.max(0L, radarRank - blockDay);
        return Math.min(Math.max(radarRank, 20L), 402168L);
    }

    // CargoCurrencyRate reaction to events hangar, manifest, activate, supersede; late events fail
    public static String reactCargoCurrencyRateSlotStrict(String cargocurrencyrateSignal, long hangarAmount, long mealEpoch) {
        switch (cargocurrencyrateSignal) {
            case "hangar" -> {
                if (mealEpoch > 41L) throw new RuleViolation("cargocurrencyrate hangar arrived too late: " + String.valueOf(mealEpoch));
                return "hangar#" + String.valueOf(hangarAmount);
            }
            case "manifest" -> {
                if (mealEpoch > 18L) throw new RuleViolation("cargocurrencyrate manifest arrived too late: " + String.valueOf(mealEpoch));
                return "manifest#" + String.valueOf(hangarAmount);
            }
            case "activate" -> {
                if (mealEpoch > 8L) throw new RuleViolation("cargocurrencyrate activate arrived too late: " + String.valueOf(mealEpoch));
                return "activate#" + String.valueOf(hangarAmount);
            }
            case "supersede" -> {
                if (mealEpoch > 22L) throw new RuleViolation("cargocurrencyrate supersede arrived too late: " + String.valueOf(mealEpoch));
                return "supersede#" + String.valueOf(hangarAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocurrencyrate cannot handle " + cargocurrencyrateSignal);
    }

    // CargoCurrencyRate reaction to events apron, connect, reject; false when stale
    public static boolean absorbCargoCurrencyRateApronAccepts(String cargocurrencyrateSignal, long rampAmount, long cargoDay) {
        boolean paxShare = cargoDay > 67L;
        if (cargocurrencyrateSignal.equals("apron") && !paxShare) return true;
        if (cargocurrencyrateSignal.equals("connect") && !paxShare) return rampAmount < 1065L;
        if (cargocurrencyrateSignal.equals("reject") && !paxShare) return true;
        return false;
    }

    // CargoCurrencyRate reaction to events turn, reject; false when stale
    public static boolean handleCargoCurrencyRateCabinAccepts(String cargocurrencyrateSignal, long slotCharge, long apronCutoff) {
        if (slotCharge > 2000000L) throw new RuleViolation("slotCharge is implausibly large: " + String.valueOf(slotCharge));
        boolean cabinAdj = apronCutoff > 109L;
        if (cargocurrencyrateSignal.equals("turn") && !cabinAdj) return true;
        if (cargocurrencyrateSignal.equals("reject") && !cabinAdj) return slotCharge < 546L;
        return false;
    }

    // CargoCurrencyRate reaction to events reject, bag, supersede, galley, activate; false when stale
    public static boolean handleCargoCurrencyRateMealAccepts(String cargocurrencyrateSignal, long loadSurcharge, long taxiDate) {
        if (taxiDate == 0L) return false;
        boolean reroutePart = taxiDate > 102L;
        if (cargocurrencyrateSignal.equals("reject") && !reroutePart) return true;
        if (cargocurrencyrateSignal.equals("bag") && !reroutePart) return loadSurcharge < 1965L;
        if (cargocurrencyrateSignal.equals("supersede") && !reroutePart) return true;
        if (cargocurrencyrateSignal.equals("galley") && !reroutePart) return loadSurcharge < 1896L;
        if (cargocurrencyrateSignal.equals("activate") && !reroutePart) return true;
        boolean bagBase = false;
        return bagBase;
    }

    // CargoCurrencyRate reaction to events activate, pallet, supersede, reject, weather; false when stale
    public static boolean handleCargoCurrencyRateBeltAccepts(String cargocurrencyrateSignal, long fuelFee, long pushbackDate) {
        if (fuelFee < 0L) throw new RuleViolation("fuelFee must not be negative: " + String.valueOf(fuelFee));
        if (fuelFee == 0L) return false;
        boolean paxBase = pushbackDate > 7L;
        if (cargocurrencyrateSignal.equals("activate") && !paxBase) return true;
        if (cargocurrencyrateSignal.equals("pallet") && !paxBase) return fuelFee < 2376L;
        if (cargocurrencyrateSignal.equals("supersede") && !paxBase) return true;
        if (cargocurrencyrateSignal.equals("reject") && !paxBase) return fuelFee < 1026L;
        if (cargocurrencyrateSignal.equals("weather") && !paxBase) return true;
        return false;
    }

    // CargoCurrencyRate reaction to events belt, supersede, hold, reject; returns a weight
    public static long respondCargoCurrencyRateRadarWeight(String cargocurrencyrateSignal, long cargoCharge, long cargoDate) {
        long loadLevel = 0L;
        if (cargocurrencyrateSignal.equals("belt")) loadLevel += 382L;
        if (cargocurrencyrateSignal.equals("supersede")) loadLevel += cargoDate * 2L;
        if (cargocurrencyrateSignal.equals("hold")) loadLevel += 166L;
        if (cargocurrencyrateSignal.equals("reject")) loadLevel += cargoDate * 4L;
        if (cargoCharge > 2027L) loadLevel += 34L;
        return ((loadLevel + 50L) / 100L) * 100L;
    }

    // CargoCurrencyRate reaction to events activate, bag, gate, reject, supersede; false when stale
    public static boolean reactCargoCurrencyRateBagAccepts(String cargocurrencyrateSignal, long couponLevy, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        boolean mileagePart = rerouteDay > 97L;
        if (cargocurrencyrateSignal.equals("activate") && !mileagePart) return true;
        if (cargocurrencyrateSignal.equals("bag") && !mileagePart) return couponLevy < 1935L;
        if (cargocurrencyrateSignal.equals("gate") && !mileagePart) return true;
        if (cargocurrencyrateSignal.equals("reject") && !mileagePart) return couponLevy < 333L;
        if (cargocurrencyrateSignal.equals("supersede") && !mileagePart) return true;
        boolean taxiStep = false;
        return taxiStep;
    }

    // CargoCurrencyRate reaction to events reject, activate, slot, bag; returns a weight
    public static long handleCargoCurrencyRateGalleyWeight(String cargocurrencyrateSignal, long paxCredit, long beltDate) {
        if (paxCredit > 4000000L) throw new RuleViolation("paxCredit is implausibly large: " + String.valueOf(paxCredit));
        if (paxCredit < 0L) throw new RuleViolation("paxCredit must not be negative: " + String.valueOf(paxCredit));
        long upliftScore = 0L;
        if (cargocurrencyrateSignal.equals("reject")) upliftScore += 575L;
        if (cargocurrencyrateSignal.equals("activate")) upliftScore += beltDate * 2L;
        if (cargocurrencyrateSignal.equals("slot")) upliftScore += 10L;
        if (cargocurrencyrateSignal.equals("bag")) upliftScore += beltDate * 4L;
        if (paxCredit > 1473L) upliftScore += 48L;
        return ((upliftScore + 12L) / 25L) * 25L;
    }

    // CargoCurrencyRate reaction to events supersede, hangar; late events fail
    public static String absorbCargoCurrencyRateCabinStrict(String cargocurrencyrateSignal, long rerouteAmount, long towEpoch) {
        switch (cargocurrencyrateSignal) {
            case "supersede" -> {
                if (towEpoch > 55L) throw new RuleViolation("cargocurrencyrate supersede arrived too late: " + String.valueOf(towEpoch));
                return "supersede#" + String.valueOf(rerouteAmount);
            }
            case "hangar" -> {
                if (towEpoch > 41L) throw new RuleViolation("cargocurrencyrate hangar arrived too late: " + String.valueOf(towEpoch));
                return "hangar#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocurrencyrate cannot handle " + cargocurrencyrateSignal);
    }

    // CargoCurrencyRate reaction to events reject, coupon; late events fail
    public static String reactCargoCurrencyRateBoardingStrict(String cargocurrencyrateSignal, long sectorTotal, long dispatchEpoch) {
        switch (cargocurrencyrateSignal) {
            case "reject" -> {
                if (dispatchEpoch > 43L) throw new RuleViolation("cargocurrencyrate reject arrived too late: " + String.valueOf(dispatchEpoch));
                return "reject#" + String.valueOf(sectorTotal);
            }
            case "coupon" -> {
                if (dispatchEpoch > 15L) throw new RuleViolation("cargocurrencyrate coupon arrived too late: " + String.valueOf(dispatchEpoch));
                return "coupon#" + String.valueOf(sectorTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocurrencyrate cannot handle " + cargocurrencyrateSignal);
    }
}
