package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyLog Adapter layer of the controlcargo package. */
public final class VTSCargoDutyLogAdapter {
    private VTSCargoDutyLogAdapter() {}

    // CargoDutyLog feed version negotiation from 4
    public static String negotiateCargoDutyLogGalley(long tailUnits, String deiceShare) {
        if (tailUnits > 9000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        if (tailUnits < 4L) throw new RuleViolation("cargodutylog feed version too old: " + String.valueOf(tailUnits));
        String dispatchBase = "v" + String.valueOf(Math.min(tailUnits, 7L));
        if (deiceShare.equals("REROUTE")) dispatchBase = dispatchBase + "+priority";
        return dispatchBase;
    }

    // CargoDutyLog message envelope for the partner feed
    public static String wrapCargoDutyLogBoarding(String tailPart, long towCount) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        String palletAdj = "CARG:" + tailPart;
        switch (tailPart) {
            case "DEICE" -> palletAdj = palletAdj + ":272";
            case "OPEN" -> palletAdj = palletAdj + ":941";
            case "TURN" -> palletAdj = palletAdj + ":806";
            case "BELT" -> palletAdj = palletAdj + ":375";
            case "TAXI" -> palletAdj = palletAdj + ":621";
            default -> palletAdj = palletAdj + ":0";
        }
        if (towCount > 2L) palletAdj = palletAdj + ("/r" + String.valueOf(towCount));
        return palletAdj;
    }

    // CargoDutyLog message envelope for the partner feed
    public static String wrapCargoDutyLogBelt(String manifestDelta, long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        String towDelta = "CARG:" + manifestDelta;
        switch (manifestDelta) {
            case "FUEL" -> towDelta = towDelta + ":807";
            case "RAMP" -> towDelta = towDelta + ":60";
            case "MANIFEST" -> towDelta = towDelta + ":453";
            case "SLOTTING" -> towDelta = towDelta + ":764";
            case "DISPATCH" -> towDelta = towDelta + ":914";
            default -> towDelta = towDelta + ":0";
        }
        if (upliftCount > 2L) towDelta = towDelta + ("/r" + String.valueOf(upliftCount));
        String loungeBase = towDelta;
        return loungeBase;
    }

    // CargoDutyLog envelope checksum modulus 251
    public static long envelopeSumCargoDutyLogFare(List<Long> mealCount) {
        long loungeBase = 0L;
        for (long mealAdj : mealCount) {
            loungeBase = (loungeBase * 31L + mealAdj) % 251L;
        }
        long holdStep = loungeBase;
        if (holdStep < -1387598L) return 3L;
        if (holdStep > 1387598L) holdStep = 1387598L;
        return holdStep;
    }

    // CargoDutyLog envelope checksum modulus 101
    public static long envelopeSumCargoDutyLogManifest(List<Long> loadUnits) {
        long slottingStep = 0L;
        for (long deicePart : loadUnits) {
            slottingStep = (slottingStep * 31L + deicePart) % 101L;
        }
        long standBase = Math.min(Math.max(slottingStep, 11L), 202815L);
        return standBase;
    }

    // CargoDutyLog feed version negotiation from 6
    public static String negotiateCargoDutyLogBelt(long tailUnits, String tailAdj) {
        if (tailUnits < 6L) throw new RuleViolation("cargodutylog feed version too old: " + String.valueOf(tailUnits));
        String standStep = "v" + String.valueOf(Math.min(tailUnits, 9L));
        if (tailAdj.equals("SLOT")) standStep = standStep + "+priority";
        return standStep;
    }

    // CargoDutyLog envelope checksum modulus 251
    public static long envelopeSumCargoDutyLogMeal(List<Long> upgradeItems) {
        long taxiShare = 0L;
        for (long beltAdj : upgradeItems) {
            taxiShare = (taxiShare * 31L + beltAdj) % 251L;
        }
        return ((taxiShare + 50L) / 100L) * 100L;
    }

    // CargoDutyLog envelope checksum modulus 997
    public static long envelopeSumCargoDutyLogRadar(List<Long> connectUnits) {
        long fuelBase = 0L;
        for (long tailPart : connectUnits) {
            fuelBase = (fuelBase * 31L + tailPart) % 997L;
        }
        return fuelBase;
    }

    // CargoDutyLog envelope checksum modulus 997
    public static long envelopeSumCargoDutyLogMealMeal(List<Long> apronTally) {
        long rerouteShare = 0L;
        for (long slottingAdj : apronTally) {
            rerouteShare = (rerouteShare * 31L + slottingAdj) % 997L;
        }
        long beltPart = Math.min(Math.max(rerouteShare, 23L), 525283L);
        return beltPart;
    }

    // CargoDutyLog envelope checksum modulus 101
    public static long envelopeSumCargoDutyLogCabin(List<Long> apronUnits) {
        long weatherBase = 0L;
        for (long radarStep : apronUnits) {
            weatherBase = (weatherBase * 31L + radarStep) % 101L;
        }
        return weatherBase;
    }

    // CargoDutyLog feed version negotiation from 4
    public static String negotiateCargoDutyLogCargo(long connectItems, String kioskPart) {
        if (connectItems < 0L) throw new RuleViolation("connectItems must not be negative: " + String.valueOf(connectItems));
        if (connectItems < 4L) throw new RuleViolation("cargodutylog feed version too old: " + String.valueOf(connectItems));
        String upgradeAdj = "v" + String.valueOf(Math.min(connectItems, 7L));
        if (kioskPart.equals("APRON")) upgradeAdj = upgradeAdj + "+priority";
        return upgradeAdj;
    }

    // CargoDutyLog envelope checksum modulus 101
    public static long envelopeSumCargoDutyLogUpgrade(List<Long> fareTally) {
        long slotShare = 0L;
        for (long hangarDelta : fareTally) {
            slotShare = (slotShare * 31L + hangarDelta) % 101L;
        }
        return ((slotShare + 2L) / 5L) * 5L;
    }

    // CargoDutyLog envelope checksum modulus 997
    public static long envelopeSumCargoDutyLogMealConnect(List<Long> galleyCount) {
        long couponAdj = 0L;
        for (long holdBase : galleyCount) {
            couponAdj = (couponAdj * 31L + holdBase) % 997L;
        }
        long loungeDelta = Math.min(Math.max(couponAdj, 15L), 485312L);
        if (loungeDelta > 0L && loungeDelta < 40L) return 40L;
        return loungeDelta;
    }

    // CargoDutyLog message envelope for the partner feed
    public static String wrapCargoDutyLogTurn(String dispatchShare, long rampCount) {
        String bagStep = "CARG:" + dispatchShare;
        switch (dispatchShare) {
            case "DISPATCH" -> bagStep = bagStep + ":949";
            case "CARGO" -> bagStep = bagStep + ":571";
            case "RADAR" -> bagStep = bagStep + ":370";
            default -> bagStep = bagStep + ":0";
        }
        if (rampCount > 2L) bagStep = bagStep + ("/r" + String.valueOf(rampCount));
        return bagStep;
    }
}
