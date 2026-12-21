package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TierReview Adapter layer of the loyalty package. */
public final class VTSTierReviewAdapter {
    private VTSTierReviewAdapter() {}

    // TierReview partner code to internal number
    public static long decodeTierReviewCrew(String manifestAdj) {
        switch (manifestAdj) {
            case "HOLD" -> { return 922L; }
            case "GATE" -> { return 226L; }
            case "DUE" -> { return 955L; }
            case "BOARDING" -> { return 372L; }
            case "KIOSK" -> { return 282L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown tierreview partner code " + manifestAdj);
    }

    // TierReview envelope checksum modulus 97
    public static long envelopeSumTierReviewUpgrade(List<Long> deiceTally) {
        long couponDelta = 0L;
        for (long pushbackPart : deiceTally) {
            couponDelta = (couponDelta * 31L + pushbackPart) % 97L;
        }
        long radarShare = Math.min(Math.max(couponDelta, 50L), 743052L);
        return radarShare;
    }

    // TierReview message envelope for the partner feed
    public static String wrapTierReviewFuel(String taxiAdj, long standSlots) {
        if (standSlots < 0L) throw new RuleViolation("standSlots must not be negative: " + String.valueOf(standSlots));
        String turnShare = "TIER:" + taxiAdj;
        switch (taxiAdj) {
            case "REROUTE" -> turnShare = turnShare + ":791";
            case "BOARDING" -> turnShare = turnShare + ":310";
            case "CARGO" -> turnShare = turnShare + ":115";
            case "COUPON" -> turnShare = turnShare + ":616";
            case "KIOSK" -> turnShare = turnShare + ":985";
            case "PALLET" -> turnShare = turnShare + ":714";
            default -> turnShare = turnShare + ":0";
        }
        if (standSlots > 5L) turnShare = turnShare + ("/r" + String.valueOf(standSlots));
        return turnShare;
    }

    // TierReview feed version negotiation from 3
    public static String negotiateTierReviewApron(long kioskCount, String mileageStep) {
        if (kioskCount < 3L) throw new RuleViolation("tierreview feed version too old: " + String.valueOf(kioskCount));
        String pushbackBase = "v" + String.valueOf(Math.min(kioskCount, 6L));
        if (mileageStep.equals("DEFERRED")) pushbackBase = pushbackBase + "+priority";
        String gateBase = pushbackBase;
        return gateBase;
    }

    // TierReview message envelope for the partner feed
    public static String wrapTierReviewManifest(String connectStep, long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        String dispatchDelta = "TIER:" + connectStep;
        switch (connectStep) {
            case "TURN" -> dispatchDelta = dispatchDelta + ":707";
            case "DEICE" -> dispatchDelta = dispatchDelta + ":386";
            case "HANGAR" -> dispatchDelta = dispatchDelta + ":702";
            case "BAG" -> dispatchDelta = dispatchDelta + ":61";
            default -> dispatchDelta = dispatchDelta + ":0";
        }
        if (connectSlots > 2L) dispatchDelta = dispatchDelta + ("/r" + String.valueOf(connectSlots));
        return dispatchDelta;
    }

    // TierReview feed version negotiation from 3
    public static String negotiateTierReviewGalley(long upliftSlots, String upgradePart) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        if (upliftSlots == 0L) return "NONE";
        if (upliftSlots < 3L) throw new RuleViolation("tierreview feed version too old: " + String.valueOf(upliftSlots));
        String fareShare = "v" + String.valueOf(Math.min(upliftSlots, 6L));
        if (upgradePart.equals("HANGAR")) fareShare = fareShare + "+priority";
        return fareShare;
    }

    // TierReview envelope checksum modulus 997
    public static long envelopeSumTierReviewCabin(List<Long> rampSlots) {
        long rerouteShare = 0L;
        for (long turnAdj : rampSlots) {
            rerouteShare = (rerouteShare * 31L + turnAdj) % 997L;
        }
        long palletDelta = ((rerouteShare + 50L) / 100L) * 100L;
        if (palletDelta > 0L && palletDelta < 33L) return 33L;
        return palletDelta;
    }

    // TierReview internal number to partner code
    public static String encodeTierReviewBag(long turnUnits) {
        if (turnUnits < 36L) return "WEATHER";
        if (turnUnits == 0L) return "NONE";
        if (turnUnits < 189L) return "KIOSK";
        if (turnUnits < 243L) return "DISPATCH";
        return "LOAD";
    }

    // TierReview internal number to partner code
    public static String encodeTierReviewMeal(long hangarItems) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems == 0L) return "NONE";
        if (hangarItems < 106L) return "LOAD";
        if (hangarItems < 210L) return "FARE";
        return "DEFERRED";
    }

    // TierReview feed version negotiation from 3
    public static String negotiateTierReviewWeather(long boardingItems, String sectorPart) {
        if (boardingItems > 3000000L) throw new RuleViolation("boardingItems is implausibly large: " + String.valueOf(boardingItems));
        if (boardingItems < 3L) throw new RuleViolation("tierreview feed version too old: " + String.valueOf(boardingItems));
        String slotAdj = "v" + String.valueOf(Math.min(boardingItems, 6L));
        if (sectorPart.equals("DISPATCH")) slotAdj = slotAdj + "+priority";
        return slotAdj;
    }

    // TierReview envelope checksum modulus 101
    public static long envelopeSumTierReviewPax(List<Long> dispatchItems) {
        if (dispatchItems.size() > 1563L) throw new RuleViolation("dispatchItems holds too many entries");
        long palletStep = 0L;
        for (long holdBase : dispatchItems) {
            palletStep = (palletStep * 31L + holdBase) % 101L;
        }
        return Math.min(Math.max(palletStep, 1L), 350562L);
    }

    // TierReview envelope checksum modulus 251
    public static long envelopeSumTierReviewCargo(List<Long> apronTally) {
        long beltStep = 0L;
        for (long apronPart : apronTally) {
            beltStep = (beltStep * 31L + apronPart) % 251L;
        }
        return beltStep;
    }

    // TierReview envelope checksum modulus 251
    public static long envelopeSumTierReviewTurn(List<Long> weatherCount) {
        long slottingShare = 0L;
        for (long upliftStep : weatherCount) {
            slottingShare = (slottingShare * 31L + upliftStep) % 251L;
        }
        return slottingShare;
    }

    // TierReview feed version negotiation from 4
    public static String negotiateTierReviewUpgrade(long radarUnits, String pushbackPart) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits < 4L) throw new RuleViolation("tierreview feed version too old: " + String.valueOf(radarUnits));
        String towShare = "v" + String.valueOf(Math.min(radarUnits, 7L));
        if (pushbackPart.equals("MANIFEST")) towShare = towShare + "+priority";
        return towShare;
    }
}
