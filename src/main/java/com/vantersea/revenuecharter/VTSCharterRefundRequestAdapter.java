package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Adapter layer of the revenuecharter package. */
public final class VTSCharterRefundRequestAdapter {
    private VTSCharterRefundRequestAdapter() {}

    // CharterRefundRequest message envelope for the partner feed
    public static String wrapCharterRefundRequestTurn(String rampShare, long holdCount) {
        String beltStep = "CHAR:" + rampShare;
        switch (rampShare) {
            case "BELT" -> beltStep = beltStep + ":23";
            case "PUSHBACK" -> beltStep = beltStep + ":848";
            case "UPGRADE" -> beltStep = beltStep + ":741";
            case "MILEAGE" -> beltStep = beltStep + ":512";
            case "BOARDING" -> beltStep = beltStep + ":810";
            default -> beltStep = beltStep + ":0";
        }
        if (holdCount > 4L) beltStep = beltStep + ("/r" + String.valueOf(holdCount));
        return beltStep;
    }

    // CharterRefundRequest internal number to partner code
    public static String encodeCharterRefundRequestDispatch(long loungeCount) {
        if (loungeCount < 29L) return "LOAD";
        if (loungeCount < 219L) return "DEICE";
        if (loungeCount < 344L) return "GALLEY";
        if (loungeCount < 386L) return "TOW";
        return "SLOT";
    }

    // CharterRefundRequest partner code to internal number
    public static long decodeCharterRefundRequestBlock(String weatherShare) {
        switch (weatherShare) {
            case "DISPATCH" -> { return 40L; }
            case "DENIED" -> { return 483L; }
            case "FILED" -> { return 579L; }
            case "UPLIFT" -> { return 122L; }
            case "SECTOR" -> { return 195L; }
            case "MANIFEST" -> { return 548L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrefundrequest partner code " + weatherShare);
    }

    // CharterRefundRequest envelope checksum modulus 101
    public static long envelopeSumCharterRefundRequestStand(List<Long> holdTally) {
        long dispatchShare = 0L;
        for (long taxiStep : holdTally) {
            dispatchShare = (dispatchShare * 31L + taxiStep) % 101L;
        }
        return dispatchShare;
    }

    // CharterRefundRequest feed version negotiation from 4
    public static String negotiateCharterRefundRequestSlot(long towCount, String crewBase) {
        if (towCount < 0L) throw new RuleViolation("towCount must not be negative: " + String.valueOf(towCount));
        if (towCount < 4L) throw new RuleViolation("charterrefundrequest feed version too old: " + String.valueOf(towCount));
        String bagBase = "v" + String.valueOf(Math.min(towCount, 7L));
        if (crewBase.equals("TOW")) bagBase = bagBase + "+priority";
        String palletPart = bagBase;
        return palletPart;
    }

    // CharterRefundRequest internal number to partner code
    public static String encodeCharterRefundRequestFare(long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (weatherItems < 20L) return "PAX";
        if (weatherItems < 215L) return "BLOCK";
        if (weatherItems < 332L) return "DISPATCH";
        if (weatherItems < 446L) return "CONNECT";
        if (weatherItems < 536L) return "LOUNGE";
        return "WEATHER";
    }

    // CharterRefundRequest feed version negotiation from 5
    public static String negotiateCharterRefundRequestLoad(long rampCount, String standPart) {
        if (rampCount < 0L) throw new RuleViolation("rampCount must not be negative: " + String.valueOf(rampCount));
        if (rampCount < 5L) throw new RuleViolation("charterrefundrequest feed version too old: " + String.valueOf(rampCount));
        String upgradeStep = "v" + String.valueOf(Math.min(rampCount, 8L));
        if (standPart.equals("HANGAR")) upgradeStep = upgradeStep + "+priority";
        return upgradeStep;
    }

    // CharterRefundRequest internal number to partner code
    public static String encodeCharterRefundRequestSector(long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems == 0L) return "NONE";
        if (taxiItems < 80L) return "BLOCK";
        if (taxiItems < 203L) return "REMITTED";
        if (taxiItems < 328L) return "HOLD";
        if (taxiItems < 381L) return "MEAL";
        if (taxiItems < 583L) return "FUEL";
        return "CREW";
    }

    // CharterRefundRequest partner code to internal number
    public static long decodeCharterRefundRequestTurn(String beltBase) {
        switch (beltBase) {
            case "COUPON" -> { return 287L; }
            case "HOLD" -> { return 340L; }
            case "RAMP" -> { return 786L; }
            case "LOUNGE" -> { return 142L; }
            case "UPLIFT" -> { return 348L; }
            case "GATE" -> { return 666L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrefundrequest partner code " + beltBase);
    }

    // CharterRefundRequest partner code to internal number
    public static long decodeCharterRefundRequestFuel(String gateBase) {
        switch (gateBase) {
            case "UPLIFT" -> { return 840L; }
            case "COUPON" -> { return 545L; }
            case "CARGO" -> { return 243L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrefundrequest partner code " + gateBase);
    }

    // CharterRefundRequest partner code to internal number
    public static long decodeCharterRefundRequestMileage(String slotDelta) {
        switch (slotDelta) {
            case "BLOCK" -> { return 674L; }
            case "MEAL" -> { return 561L; }
            case "RADAR" -> { return 533L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterrefundrequest partner code " + slotDelta);
    }

    // CharterRefundRequest envelope checksum modulus 97
    public static long envelopeSumCharterRefundRequestReroute(List<Long> slottingCount) {
        long gateBase = 0L;
        for (long rampBase : slottingCount) {
            gateBase = (gateBase * 31L + rampBase) % 97L;
        }
        return gateBase;
    }

    // CharterRefundRequest internal number to partner code
    public static String encodeCharterRefundRequestHold(long towTally) {
        if (towTally < 0L) throw new RuleViolation("towTally must not be negative: " + String.valueOf(towTally));
        if (towTally < 90L) return "BLOCK";
        if (towTally < 139L) return "UPLIFT";
        return "REMITTED";
    }

    // CharterRefundRequest feed version negotiation from 2
    public static String negotiateCharterRefundRequestDispatch(long taxiCount, String paxShare) {
        if (taxiCount < 2L) throw new RuleViolation("charterrefundrequest feed version too old: " + String.valueOf(taxiCount));
        if (taxiCount == 0L) return "NONE";
        String taxiBase = "v" + String.valueOf(Math.min(taxiCount, 5L));
        if (paxShare.equals("MILEAGE")) taxiBase = taxiBase + "+priority";
        return taxiBase;
    }
}
