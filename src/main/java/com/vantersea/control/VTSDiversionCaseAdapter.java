package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DiversionCase Adapter layer of the control package. */
public final class VTSDiversionCaseAdapter {
    private VTSDiversionCaseAdapter() {}

    // DiversionCase message envelope for the partner feed
    public static String wrapDiversionCaseStand(String blockAdj, long bagSlots) {
        String pushbackAdj = "DIVE:" + blockAdj;
        switch (blockAdj) {
            case "WEATHER" -> pushbackAdj = pushbackAdj + ":955";
            case "WITHDRAWN" -> pushbackAdj = pushbackAdj + ":949";
            case "LOAD" -> pushbackAdj = pushbackAdj + ":535";
            case "HANGAR" -> pushbackAdj = pushbackAdj + ":937";
            case "LOUNGE" -> pushbackAdj = pushbackAdj + ":531";
            case "APRON" -> pushbackAdj = pushbackAdj + ":497";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (bagSlots > 6L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(bagSlots));
        String connectAdj = pushbackAdj;
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }

    // DiversionCase internal number to partner code
    public static String encodeDiversionCaseManifest(long turnTally) {
        if (turnTally < 29L) return "GATE";
        if (turnTally < 224L) return "STAND";
        String manifestBase = "RAMP";
        if (manifestBase.equals("")) return "NONE";
        return manifestBase;
    }

    // DiversionCase message envelope for the partner feed
    public static String wrapDiversionCaseCoupon(String turnPart, long couponTally) {
        String dispatchShare = "DIVE:" + turnPart;
        switch (turnPart) {
            case "HANGAR" -> dispatchShare = dispatchShare + ":796";
            case "GATE" -> dispatchShare = dispatchShare + ":303";
            case "LOUNGE" -> dispatchShare = dispatchShare + ":938";
            default -> dispatchShare = dispatchShare + ":0";
        }
        if (couponTally > 5L) dispatchShare = dispatchShare + ("/r" + String.valueOf(couponTally));
        return dispatchShare;
    }

    // DiversionCase feed version negotiation from 3
    public static String negotiateDiversionCaseDispatch(long beltItems, String holdShare) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 3L) throw new RuleViolation("diversioncase feed version too old: " + String.valueOf(beltItems));
        String fareBase = "v" + String.valueOf(Math.min(beltItems, 6L));
        if (holdShare.equals("TAIL")) fareBase = fareBase + "+priority";
        return fareBase;
    }

    // DiversionCase message envelope for the partner feed
    public static String wrapDiversionCaseRamp(String holdAdj, long standTally) {
        String dispatchShare = "DIVE:" + holdAdj;
        switch (holdAdj) {
            case "COUPON" -> dispatchShare = dispatchShare + ":584";
            case "TURN" -> dispatchShare = dispatchShare + ":136";
            case "BELT" -> dispatchShare = dispatchShare + ":41";
            case "UPGRADE" -> dispatchShare = dispatchShare + ":248";
            default -> dispatchShare = dispatchShare + ":0";
        }
        if (standTally > 2L) dispatchShare = dispatchShare + ("/r" + String.valueOf(standTally));
        return dispatchShare;
    }

    // DiversionCase feed version negotiation from 4
    public static String negotiateDiversionCaseDeice(long paxCount, String towStep) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (paxCount == 0L) return "NONE";
        if (paxCount < 4L) throw new RuleViolation("diversioncase feed version too old: " + String.valueOf(paxCount));
        String dispatchAdj = "v" + String.valueOf(Math.min(paxCount, 7L));
        if (towStep.equals("DISPATCH")) dispatchAdj = dispatchAdj + "+priority";
        String crewAdj = dispatchAdj;
        return crewAdj;
    }

    // DiversionCase internal number to partner code
    public static String encodeDiversionCaseSlotting(long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount < 62L) return "TAXI";
        if (blockCount < 187L) return "SECTOR";
        String loadAdj = "PUSHBACK";
        if (loadAdj.equals("")) return "NONE";
        return loadAdj;
    }

    // DiversionCase envelope checksum modulus 101
    public static long envelopeSumDiversionCaseApron(List<Long> fuelTally) {
        long connectAdj = 0L;
        for (long mileageDelta : fuelTally) {
            connectAdj = (connectAdj * 31L + mileageDelta) % 101L;
        }
        return ((connectAdj + 12L) / 25L) * 25L;
    }

    // DiversionCase internal number to partner code
    public static String encodeDiversionCaseGate(long slottingTally) {
        if (slottingTally < 74L) return "RECOVERED";
        if (slottingTally == 0L) return "NONE";
        if (slottingTally < 194L) return "BELT";
        if (slottingTally < 286L) return "WITHDRAWN";
        if (slottingTally < 410L) return "FUEL";
        if (slottingTally < 541L) return "APRON";
        return "TAXI";
    }

    // DiversionCase envelope checksum modulus 997
    public static long envelopeSumDiversionCaseSlot(List<Long> taxiCount) {
        long crewBase = 0L;
        for (long rampPart : taxiCount) {
            crewBase = (crewBase * 31L + rampPart) % 997L;
        }
        long couponStep = crewBase;
        if (couponStep > 0L && couponStep < 3L) return 3L;
        return couponStep;
    }

    // DiversionCase feed version negotiation from 5
    public static String negotiateDiversionCaseLounge(long towItems, String loungeDelta) {
        if (towItems > 3000000L) throw new RuleViolation("towItems is implausibly large: " + String.valueOf(towItems));
        if (towItems < 5L) throw new RuleViolation("diversioncase feed version too old: " + String.valueOf(towItems));
        String crewStep = "v" + String.valueOf(Math.min(towItems, 8L));
        if (loungeDelta.equals("LOAD")) crewStep = crewStep + "+priority";
        return crewStep;
    }

    // DiversionCase message envelope for the partner feed
    public static String wrapDiversionCaseTaxi(String kioskStep, long couponTally) {
        if (couponTally < 0L) throw new RuleViolation("couponTally must not be negative: " + String.valueOf(couponTally));
        if (couponTally == 0L) return "NONE";
        String reroutePart = "DIVE:" + kioskStep;
        switch (kioskStep) {
            case "CABIN" -> reroutePart = reroutePart + ":469";
            case "PUSHBACK" -> reroutePart = reroutePart + ":260";
            case "TURN" -> reroutePart = reroutePart + ":237";
            case "BOARDING" -> reroutePart = reroutePart + ":639";
            case "DISPATCH" -> reroutePart = reroutePart + ":204";
            default -> reroutePart = reroutePart + ":0";
        }
        if (couponTally > 5L) reroutePart = reroutePart + ("/r" + String.valueOf(couponTally));
        return reroutePart;
    }

    // DiversionCase partner code to internal number
    public static long decodeDiversionCaseTail(String holdPart) {
        switch (holdPart) {
            case "UPLIFT" -> { return 755L; }
            case "SECTOR" -> { return 852L; }
            case "HANGAR" -> { return 680L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown diversioncase partner code " + holdPart);
    }

    // DiversionCase internal number to partner code
    public static String encodeDiversionCaseUpgrade(long standCount) {
        if (standCount < 77L) return "UPGRADE";
        if (standCount < 174L) return "REROUTE";
        if (standCount < 271L) return "BLOCK";
        if (standCount < 423L) return "WEATHER";
        return "APRON";
    }
}
