package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Adapter layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateAdapter {
    private VTSCargoCurrencyRateAdapter() {}

    // CargoCurrencyRate internal number to partner code
    public static String encodeCargoCurrencyRateSector(long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots == 0L) return "NONE";
        if (fareSlots < 80L) return "TAXI";
        if (fareSlots < 147L) return "DISPATCH";
        if (fareSlots < 324L) return "PUSHBACK";
        if (fareSlots < 415L) return "MILEAGE";
        String cabinBase = "GATE";
        if (cabinBase.equals("")) return "NONE";
        return cabinBase;
    }

    // CargoCurrencyRate envelope checksum modulus 97
    public static long envelopeSumCargoCurrencyRateFuel(List<Long> rampCount) {
        long taxiPart = 0L;
        for (long hangarBase : rampCount) {
            taxiPart = (taxiPart * 31L + hangarBase) % 97L;
        }
        return Math.min(Math.max(taxiPart, 18L), 42689L);
    }

    // CargoCurrencyRate partner code to internal number
    public static long decodeCargoCurrencyRateGate(String upgradePart) {
        switch (upgradePart) {
            case "COUPON" -> { return 819L; }
            case "HISTORIC" -> { return 215L; }
            case "KIOSK" -> { return 672L; }
            case "LOAD" -> { return 214L; }
            case "DISPATCH" -> { return 184L; }
            case "MANIFEST" -> { return 615L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocurrencyrate partner code " + upgradePart);
    }

    // CargoCurrencyRate message envelope for the partner feed
    public static String wrapCargoCurrencyRateStand(String palletShare, long loadCount) {
        if (loadCount < 0L) throw new RuleViolation("loadCount must not be negative: " + String.valueOf(loadCount));
        String fareDelta = "CARG:" + palletShare;
        switch (palletShare) {
            case "FUEL" -> fareDelta = fareDelta + ":703";
            case "HANGAR" -> fareDelta = fareDelta + ":340";
            case "REROUTE" -> fareDelta = fareDelta + ":390";
            default -> fareDelta = fareDelta + ":0";
        }
        if (loadCount > 6L) fareDelta = fareDelta + ("/r" + String.valueOf(loadCount));
        return fareDelta;
    }

    // CargoCurrencyRate feed version negotiation from 3
    public static String negotiateCargoCurrencyRateMileage(long beltSlots, String standShare) {
        if (beltSlots < 0L) throw new RuleViolation("beltSlots must not be negative: " + String.valueOf(beltSlots));
        if (beltSlots < 3L) throw new RuleViolation("cargocurrencyrate feed version too old: " + String.valueOf(beltSlots));
        String rerouteBase = "v" + String.valueOf(Math.min(beltSlots, 6L));
        if (standShare.equals("DISPATCH")) rerouteBase = rerouteBase + "+priority";
        String loungeShare = rerouteBase;
        if (loungeShare.equals("")) return "NONE";
        return loungeShare;
    }

    // CargoCurrencyRate internal number to partner code
    public static String encodeCargoCurrencyRateApron(long galleyTally) {
        if (galleyTally > 5000000L) throw new RuleViolation("galleyTally is implausibly large: " + String.valueOf(galleyTally));
        if (galleyTally < 59L) return "KIOSK";
        if (galleyTally < 170L) return "DISPATCH";
        if (galleyTally < 348L) return "WEATHER";
        if (galleyTally < 363L) return "CONNECT";
        return "SLOT";
    }

    // CargoCurrencyRate feed version negotiation from 5
    public static String negotiateCargoCurrencyRateKiosk(long pushbackCount, String mileageDelta) {
        if (pushbackCount < 5L) throw new RuleViolation("cargocurrencyrate feed version too old: " + String.valueOf(pushbackCount));
        String dispatchBase = "v" + String.valueOf(Math.min(pushbackCount, 8L));
        if (mileageDelta.equals("FARE")) dispatchBase = dispatchBase + "+priority";
        String standBase = dispatchBase;
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // CargoCurrencyRate feed version negotiation from 5
    public static String negotiateCargoCurrencyRateBelt(long taxiUnits, String weatherPart) {
        if (taxiUnits > 5000000L) throw new RuleViolation("taxiUnits is implausibly large: " + String.valueOf(taxiUnits));
        if (taxiUnits < 5L) throw new RuleViolation("cargocurrencyrate feed version too old: " + String.valueOf(taxiUnits));
        String bagShare = "v" + String.valueOf(Math.min(taxiUnits, 8L));
        if (weatherPart.equals("LOADED")) bagShare = bagShare + "+priority";
        return bagShare;
    }

    // CargoCurrencyRate partner code to internal number
    public static long decodeCargoCurrencyRateDispatch(String palletPart) {
        switch (palletPart) {
            case "MILEAGE" -> { return 529L; }
            case "HISTORIC" -> { return 467L; }
            case "MEAL" -> { return 29L; }
            case "REROUTE" -> { return 45L; }
            case "SLOT" -> { return 663L; }
            case "CREW" -> { return 445L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocurrencyrate partner code " + palletPart);
    }

    // CargoCurrencyRate message envelope for the partner feed
    public static String wrapCargoCurrencyRateRadar(String crewBase, long paxCount) {
        if (paxCount > 7000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        String mealBase = "CARG:" + crewBase;
        switch (crewBase) {
            case "DISPATCH" -> mealBase = mealBase + ":506";
            case "DEICE" -> mealBase = mealBase + ":184";
            case "WEATHER" -> mealBase = mealBase + ":839";
            case "CARGO" -> mealBase = mealBase + ":205";
            default -> mealBase = mealBase + ":0";
        }
        if (paxCount > 4L) mealBase = mealBase + ("/r" + String.valueOf(paxCount));
        return mealBase;
    }

    // CargoCurrencyRate partner code to internal number
    public static long decodeCargoCurrencyRateWeather(String dispatchPart) {
        switch (dispatchPart) {
            case "TAIL" -> { return 916L; }
            case "SLOT" -> { return 523L; }
            case "HANGAR" -> { return 166L; }
            case "BELT" -> { return 167L; }
            case "WEATHER" -> { return 898L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocurrencyrate partner code " + dispatchPart);
    }

    // CargoCurrencyRate envelope checksum modulus 101
    public static long envelopeSumCargoCurrencyRateReroute(List<Long> rampTally) {
        long kioskPart = 0L;
        for (long paxBase : rampTally) {
            kioskPart = (kioskPart * 31L + paxBase) % 101L;
        }
        long loungeAdj = kioskPart;
        if (loungeAdj < -235126L) return 4L;
        if (loungeAdj > 235126L) loungeAdj = 235126L;
        return loungeAdj;
    }

    // CargoCurrencyRate feed version negotiation from 3
    public static String negotiateCargoCurrencyRateConnect(long bagCount, String blockBase) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (bagCount == 0L) return "NONE";
        if (bagCount < 3L) throw new RuleViolation("cargocurrencyrate feed version too old: " + String.valueOf(bagCount));
        String loadBase = "v" + String.valueOf(Math.min(bagCount, 6L));
        if (blockBase.equals("HOLD")) loadBase = loadBase + "+priority";
        String standShare = loadBase;
        if (standShare.equals("")) return "NONE";
        return standShare;
    }

    // CargoCurrencyRate message envelope for the partner feed
    public static String wrapCargoCurrencyRateLounge(String dispatchStep, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        String deiceBase = "CARG:" + dispatchStep;
        switch (dispatchStep) {
            case "BOARDING" -> deiceBase = deiceBase + ":384";
            case "PALLET" -> deiceBase = deiceBase + ":979";
            case "MILEAGE" -> deiceBase = deiceBase + ":918";
            case "PUSHBACK" -> deiceBase = deiceBase + ":263";
            default -> deiceBase = deiceBase + ":0";
        }
        if (radarUnits > 3L) deiceBase = deiceBase + ("/r" + String.valueOf(radarUnits));
        String turnBase = deiceBase;
        return turnBase;
    }
}
