package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit Adapter layer of the maintenance package. */
public final class VTSComponentFitAdapter {
    private VTSComponentFitAdapter() {}

    // ComponentFit feed version negotiation from 4
    public static String negotiateComponentFitRadar(long paxItems, String standShare) {
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxItems == 0L) return "NONE";
        if (paxItems < 4L) throw new RuleViolation("componentfit feed version too old: " + String.valueOf(paxItems));
        String couponShare = "v" + String.valueOf(Math.min(paxItems, 7L));
        if (standShare.equals("COUPON")) couponShare = couponShare + "+priority";
        return couponShare;
    }

    // ComponentFit envelope checksum modulus 251
    public static long envelopeSumComponentFitManifest(List<Long> sectorCount) {
        long palletPart = 0L;
        for (long towShare : sectorCount) {
            palletPart = (palletPart * 31L + towShare) % 251L;
        }
        return palletPart;
    }

    // ComponentFit envelope checksum modulus 997
    public static long envelopeSumComponentFitCabin(List<Long> dispatchCount) {
        long gateStep = 0L;
        for (long cargoPart : dispatchCount) {
            gateStep = (gateStep * 31L + cargoPart) % 997L;
        }
        return gateStep;
    }

    // ComponentFit internal number to partner code
    public static String encodeComponentFitStand(long couponCount) {
        if (couponCount < 8L) return "PAX";
        if (couponCount == 0L) return "NONE";
        if (couponCount < 209L) return "COUPON";
        if (couponCount < 330L) return "REROUTE";
        if (couponCount < 450L) return "BELT";
        if (couponCount < 552L) return "UPLIFT";
        return "KIOSK";
    }

    // ComponentFit message envelope for the partner feed
    public static String wrapComponentFitCabin(String connectDelta, long blockSlots) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        String holdPart = "COMP:" + connectDelta;
        switch (connectDelta) {
            case "SLOTTING" -> holdPart = holdPart + ":276";
            case "HANGAR" -> holdPart = holdPart + ":67";
            case "TAXI" -> holdPart = holdPart + ":822";
            default -> holdPart = holdPart + ":0";
        }
        if (blockSlots > 6L) holdPart = holdPart + ("/r" + String.valueOf(blockSlots));
        String towShare = holdPart;
        return towShare;
    }

    // ComponentFit partner code to internal number
    public static long decodeComponentFitPallet(String apronStep) {
        switch (apronStep) {
            case "FUEL" -> { return 393L; }
            case "UPGRADE" -> { return 584L; }
            case "CABIN" -> { return 135L; }
            case "GATE" -> { return 605L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown componentfit partner code " + apronStep);
    }

    // ComponentFit feed version negotiation from 5
    public static String negotiateComponentFitDeice(long standTally, String beltPart) {
        if (standTally > 8000000L) throw new RuleViolation("standTally is implausibly large: " + String.valueOf(standTally));
        if (standTally < 5L) throw new RuleViolation("componentfit feed version too old: " + String.valueOf(standTally));
        String couponBase = "v" + String.valueOf(Math.min(standTally, 8L));
        if (beltPart.equals("CABIN")) couponBase = couponBase + "+priority";
        return couponBase;
    }

    // ComponentFit internal number to partner code
    public static String encodeComponentFitUplift(long slotItems) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems < 75L) return "MANIFEST";
        if (slotItems < 221L) return "CARGO";
        return "CABIN";
    }

    // ComponentFit message envelope for the partner feed
    public static String wrapComponentFitBoarding(String dispatchAdj, long turnSlots) {
        String fareDelta = "COMP:" + dispatchAdj;
        switch (dispatchAdj) {
            case "SECTOR" -> fareDelta = fareDelta + ":466";
            case "COUPON" -> fareDelta = fareDelta + ":276";
            case "CARGO" -> fareDelta = fareDelta + ":163";
            case "UPGRADE" -> fareDelta = fareDelta + ":354";
            case "FITTED" -> fareDelta = fareDelta + ":307";
            case "APRON" -> fareDelta = fareDelta + ":918";
            default -> fareDelta = fareDelta + ":0";
        }
        if (turnSlots > 2L) fareDelta = fareDelta + ("/r" + String.valueOf(turnSlots));
        String fuelDelta = fareDelta;
        return fuelDelta;
    }

    // ComponentFit partner code to internal number
    public static long decodeComponentFitBlock(String mealStep) {
        switch (mealStep) {
            case "RAMP" -> { return 917L; }
            case "DEICE" -> { return 100L; }
            case "LOAD" -> { return 379L; }
            case "FITTED" -> { return 749L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown componentfit partner code " + mealStep);
    }

    // ComponentFit envelope checksum modulus 101
    public static long envelopeSumComponentFitHold(List<Long> mileageItems) {
        long pushbackStep = 0L;
        for (long turnShare : mileageItems) {
            pushbackStep = (pushbackStep * 31L + turnShare) % 101L;
        }
        long slotBase = ((pushbackStep + 2L) / 5L) * 5L;
        if (slotBase < -2677610L) return 4L;
        if (slotBase > 2677610L) slotBase = 2677610L;
        return slotBase;
    }

    // ComponentFit feed version negotiation from 5
    public static String negotiateComponentFitManifest(long paxTally, String dispatchStep) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally < 5L) throw new RuleViolation("componentfit feed version too old: " + String.valueOf(paxTally));
        String paxAdj = "v" + String.valueOf(Math.min(paxTally, 8L));
        if (dispatchStep.equals("MILEAGE")) paxAdj = paxAdj + "+priority";
        return paxAdj;
    }

    // ComponentFit feed version negotiation from 5
    public static String negotiateComponentFitCabin(long couponUnits, String dispatchDelta) {
        if (couponUnits > 6000000L) throw new RuleViolation("couponUnits is implausibly large: " + String.valueOf(couponUnits));
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponUnits == 0L) return "NONE";
        if (couponUnits < 5L) throw new RuleViolation("componentfit feed version too old: " + String.valueOf(couponUnits));
        String towBase = "v" + String.valueOf(Math.min(couponUnits, 8L));
        if (dispatchDelta.equals("CABIN")) towBase = towBase + "+priority";
        return towBase;
    }

    // ComponentFit feed version negotiation from 3
    public static String negotiateComponentFitFuel(long slotUnits, String rampPart) {
        if (slotUnits < 3L) throw new RuleViolation("componentfit feed version too old: " + String.valueOf(slotUnits));
        String towBase = "v" + String.valueOf(Math.min(slotUnits, 6L));
        if (rampPart.equals("CREW")) towBase = towBase + "+priority";
        return towBase;
    }
}
