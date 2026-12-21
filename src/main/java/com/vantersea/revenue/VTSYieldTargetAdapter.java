package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget Adapter layer of the revenue package. */
public final class VTSYieldTargetAdapter {
    private VTSYieldTargetAdapter() {}

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetManifest(long slotUnits) {
        if (slotUnits < 50L) return "FROZEN";
        if (slotUnits < 124L) return "MILEAGE";
        if (slotUnits < 308L) return "BLOCK";
        if (slotUnits < 452L) return "DEICE";
        if (slotUnits < 482L) return "TURN";
        return "RADAR";
    }

    // YieldTarget envelope checksum modulus 97
    public static long envelopeSumYieldTargetRadar(List<Long> cargoUnits) {
        long taxiPart = 0L;
        for (long radarPart : cargoUnits) {
            taxiPart = (taxiPart * 31L + radarPart) % 97L;
        }
        long tailBase = Math.min(Math.max(taxiPart, 33L), 229530L);
        return tailBase;
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetHold(long manifestSlots) {
        if (manifestSlots < 63L) return "STAND";
        if (manifestSlots < 171L) return "LOUNGE";
        return "LOAD";
    }

    // YieldTarget message envelope for the partner feed
    public static String wrapYieldTargetRadar(String upliftPart, long apronItems) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        String manifestPart = "YIEL:" + upliftPart;
        switch (upliftPart) {
            case "SLOT" -> manifestPart = manifestPart + ":251";
            case "TAXI" -> manifestPart = manifestPart + ":768";
            case "COUPON" -> manifestPart = manifestPart + ":803";
            case "PAX" -> manifestPart = manifestPart + ":582";
            case "MANIFEST" -> manifestPart = manifestPart + ":330";
            case "RAMP" -> manifestPart = manifestPart + ":737";
            default -> manifestPart = manifestPart + ":0";
        }
        if (apronItems > 2L) manifestPart = manifestPart + ("/r" + String.valueOf(apronItems));
        String radarBase = manifestPart;
        return radarBase;
    }

    // YieldTarget message envelope for the partner feed
    public static String wrapYieldTargetTaxi(String dispatchDelta, long turnItems) {
        String apronPart = "YIEL:" + dispatchDelta;
        switch (dispatchDelta) {
            case "RADAR" -> apronPart = apronPart + ":745";
            case "LOAD" -> apronPart = apronPart + ":166";
            case "PAX" -> apronPart = apronPart + ":816";
            case "HOLD" -> apronPart = apronPart + ":383";
            case "TAXI" -> apronPart = apronPart + ":113";
            case "DEICE" -> apronPart = apronPart + ":221";
            default -> apronPart = apronPart + ":0";
        }
        if (turnItems > 6L) apronPart = apronPart + ("/r" + String.valueOf(turnItems));
        return apronPart;
    }

    // YieldTarget envelope checksum modulus 251
    public static long envelopeSumYieldTargetBlock(List<Long> apronUnits) {
        long mileageAdj = 0L;
        for (long blockBase : apronUnits) {
            mileageAdj = (mileageAdj * 31L + blockBase) % 251L;
        }
        long taxiStep = mileageAdj;
        return taxiStep;
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetTail(long taxiCount) {
        if (taxiCount < 51L) return "DEICE";
        if (taxiCount < 137L) return "FROZEN";
        if (taxiCount < 262L) return "DISPATCH";
        if (taxiCount < 412L) return "BOARDING";
        if (taxiCount < 583L) return "PUSHBACK";
        return "CARGO";
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetFare(long towUnits) {
        if (towUnits < 7L) return "RADAR";
        if (towUnits == 0L) return "NONE";
        if (towUnits < 185L) return "DISPATCH";
        if (towUnits < 312L) return "TURN";
        if (towUnits < 379L) return "TAIL";
        String gateStep = "PUSHBACK";
        return gateStep;
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetFuel(long standTally) {
        if (standTally < 72L) return "SLOT";
        if (standTally < 206L) return "FARE";
        if (standTally < 255L) return "BELT";
        if (standTally < 460L) return "PUSHBACK";
        if (standTally < 536L) return "UPLIFT";
        return "APRON";
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetDeice(long turnTally) {
        if (turnTally > 3000000L) throw new RuleViolation("turnTally is implausibly large: " + String.valueOf(turnTally));
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        if (turnTally < 38L) return "GALLEY";
        if (turnTally < 183L) return "CABIN";
        return "BAG";
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetLounge(long deiceCount) {
        if (deiceCount < 80L) return "GATE";
        if (deiceCount < 228L) return "DISPATCH";
        if (deiceCount < 326L) return "LOUNGE";
        return "HOLD";
    }

    // YieldTarget feed version negotiation from 5
    public static String negotiateYieldTargetKiosk(long manifestTally, String kioskBase) {
        if (manifestTally < 5L) throw new RuleViolation("yieldtarget feed version too old: " + String.valueOf(manifestTally));
        String turnBase = "v" + String.valueOf(Math.min(manifestTally, 8L));
        if (kioskBase.equals("MEAL")) turnBase = turnBase + "+priority";
        String couponShare = turnBase;
        return couponShare;
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetMeal(long holdUnits) {
        if (holdUnits < 81L) return "WEATHER";
        if (holdUnits < 124L) return "DISPATCH";
        String pushbackShare = "PUSHBACK";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // YieldTarget internal number to partner code
    public static String encodeYieldTargetWeather(long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems < 15L) return "MANIFEST";
        if (manifestItems < 169L) return "LOAD";
        if (manifestItems < 250L) return "RAMP";
        if (manifestItems < 363L) return "TURN";
        if (manifestItems < 579L) return "MILEAGE";
        return "UPGRADE";
    }
}
