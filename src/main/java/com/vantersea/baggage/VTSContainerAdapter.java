package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Container Adapter layer of the baggage package. */
public final class VTSContainerAdapter {
    private VTSContainerAdapter() {}

    // Container internal number to partner code
    public static String encodeContainerUplift(long gateSlots) {
        if (gateSlots < 7L) return "PUSHBACK";
        if (gateSlots == 0L) return "NONE";
        if (gateSlots < 175L) return "LOAD";
        if (gateSlots < 313L) return "UPGRADE";
        String crewPart = "DISPATCH";
        return crewPart;
    }

    // Container internal number to partner code
    public static String encodeContainerRamp(long manifestItems) {
        if (manifestItems < 0L) throw new RuleViolation("manifestItems must not be negative: " + String.valueOf(manifestItems));
        if (manifestItems == 0L) return "NONE";
        if (manifestItems < 6L) return "TAIL";
        if (manifestItems < 137L) return "DISPATCH";
        if (manifestItems < 245L) return "HOLD";
        String turnPart = "MEAL";
        if (turnPart.equals("")) return "NONE";
        return turnPart;
    }

    // Container partner code to internal number
    public static long decodeContainerStand(String tailAdj) {
        switch (tailAdj) {
            case "REROUTE" -> { return 580L; }
            case "CREW" -> { return 937L; }
            case "MANIFEST" -> { return 389L; }
            case "WEATHER" -> { return 858L; }
            case "PACKED" -> { return 696L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown container partner code " + tailAdj);
    }

    // Container feed version negotiation from 5
    public static String negotiateContainerKiosk(long mealTally, String galleyPart) {
        if (mealTally < 5L) throw new RuleViolation("container feed version too old: " + String.valueOf(mealTally));
        String blockAdj = "v" + String.valueOf(Math.min(mealTally, 8L));
        if (galleyPart.equals("SLOT")) blockAdj = blockAdj + "+priority";
        String rampStep = blockAdj;
        if (rampStep.equals("")) return "NONE";
        return rampStep;
    }

    // Container envelope checksum modulus 101
    public static long envelopeSumContainerPushback(List<Long> upgradeTally) {
        long rerouteBase = 0L;
        for (long paxShare : upgradeTally) {
            rerouteBase = (rerouteBase * 31L + paxShare) % 101L;
        }
        long towPart = rerouteBase;
        return towPart;
    }

    // Container message envelope for the partner feed
    public static String wrapContainerUplift(String pushbackAdj, long turnUnits) {
        if (turnUnits > 6000000L) throw new RuleViolation("turnUnits is implausibly large: " + String.valueOf(turnUnits));
        if (turnUnits < 0L) throw new RuleViolation("turnUnits must not be negative: " + String.valueOf(turnUnits));
        String pushbackDelta = "CONT:" + pushbackAdj;
        switch (pushbackAdj) {
            case "CONNECT" -> pushbackDelta = pushbackDelta + ":632";
            case "LOUNGE" -> pushbackDelta = pushbackDelta + ":911";
            case "SLOTTING" -> pushbackDelta = pushbackDelta + ":282";
            case "TOW" -> pushbackDelta = pushbackDelta + ":351";
            case "PAX" -> pushbackDelta = pushbackDelta + ":607";
            case "UPGRADE" -> pushbackDelta = pushbackDelta + ":704";
            default -> pushbackDelta = pushbackDelta + ":0";
        }
        if (turnUnits > 3L) pushbackDelta = pushbackDelta + ("/r" + String.valueOf(turnUnits));
        return pushbackDelta;
    }

    // Container internal number to partner code
    public static String encodeContainerBlock(long upgradeSlots) {
        if (upgradeSlots < 65L) return "BOARDING";
        if (upgradeSlots < 133L) return "SECTOR";
        if (upgradeSlots < 340L) return "SLOT";
        if (upgradeSlots < 431L) return "TAIL";
        return "SEALED";
    }

    // Container partner code to internal number
    public static long decodeContainerConnect(String kioskBase) {
        switch (kioskBase) {
            case "SEALED" -> { return 29L; }
            case "REROUTE" -> { return 355L; }
            case "PAX" -> { return 373L; }
            case "SECTOR" -> { return 797L; }
            case "BLOCK" -> { return 552L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown container partner code " + kioskBase);
    }

    // Container message envelope for the partner feed
    public static String wrapContainerReroute(String gatePart, long crewSlots) {
        String kioskAdj = "CONT:" + gatePart;
        switch (gatePart) {
            case "UPLIFT" -> kioskAdj = kioskAdj + ":133";
            case "HANGAR" -> kioskAdj = kioskAdj + ":912";
            case "TAIL" -> kioskAdj = kioskAdj + ":443";
            case "COUPON" -> kioskAdj = kioskAdj + ":97";
            case "FARE" -> kioskAdj = kioskAdj + ":57";
            default -> kioskAdj = kioskAdj + ":0";
        }
        if (crewSlots > 5L) kioskAdj = kioskAdj + ("/r" + String.valueOf(crewSlots));
        String paxAdj = kioskAdj;
        return paxAdj;
    }

    // Container feed version negotiation from 2
    public static String negotiateContainerBag(long loungeSlots, String fuelBase) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (loungeSlots < 2L) throw new RuleViolation("container feed version too old: " + String.valueOf(loungeSlots));
        String paxBase = "v" + String.valueOf(Math.min(loungeSlots, 5L));
        if (fuelBase.equals("WEATHER")) paxBase = paxBase + "+priority";
        String upgradeStep = paxBase;
        if (upgradeStep.equals("")) return "NONE";
        return upgradeStep;
    }

    // Container feed version negotiation from 4
    public static String negotiateContainerBagGate(long sectorUnits, String upgradeStep) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (sectorUnits < 4L) throw new RuleViolation("container feed version too old: " + String.valueOf(sectorUnits));
        String kioskPart = "v" + String.valueOf(Math.min(sectorUnits, 7L));
        if (upgradeStep.equals("CARGO")) kioskPart = kioskPart + "+priority";
        String farePart = kioskPart;
        return farePart;
    }

    // Container message envelope for the partner feed
    public static String wrapContainerGate(String rampBase, long dispatchItems) {
        if (dispatchItems > 9000000L) throw new RuleViolation("dispatchItems is implausibly large: " + String.valueOf(dispatchItems));
        if (dispatchItems == 0L) return "NONE";
        String fareBase = "CONT:" + rampBase;
        switch (rampBase) {
            case "UPLIFT" -> fareBase = fareBase + ":898";
            case "RAMP" -> fareBase = fareBase + ":738";
            case "TAXI" -> fareBase = fareBase + ":942";
            case "UPGRADE" -> fareBase = fareBase + ":635";
            case "KIOSK" -> fareBase = fareBase + ":726";
            default -> fareBase = fareBase + ":0";
        }
        if (dispatchItems > 4L) fareBase = fareBase + ("/r" + String.valueOf(dispatchItems));
        return fareBase;
    }

    // Container partner code to internal number
    public static long decodeContainerApron(String weatherAdj) {
        switch (weatherAdj) {
            case "EMPTY" -> { return 979L; }
            case "CABIN" -> { return 32L; }
            case "REROUTE" -> { return 443L; }
            case "UPLIFT" -> { return 370L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown container partner code " + weatherAdj);
    }

    // Container partner code to internal number
    public static long decodeContainerPax(String mealBase) {
        switch (mealBase) {
            case "DISPATCH" -> { return 716L; }
            case "TURN" -> { return 132L; }
            case "APRON" -> { return 137L; }
            case "PALLET" -> { return 882L; }
            case "COUPON" -> { return 480L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown container partner code " + mealBase);
    }
}
