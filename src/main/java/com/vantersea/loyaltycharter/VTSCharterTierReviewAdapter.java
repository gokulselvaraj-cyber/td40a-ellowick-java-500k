package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTierReview Adapter layer of the loyaltycharter package. */
public final class VTSCharterTierReviewAdapter {
    private VTSCharterTierReviewAdapter() {}

    // CharterTierReview partner code to internal number
    public static long decodeCharterTierReviewReroute(String crewAdj) {
        switch (crewAdj) {
            case "PAX" -> { return 860L; }
            case "MANIFEST" -> { return 304L; }
            case "MILEAGE" -> { return 117L; }
            case "FARE" -> { return 915L; }
            case "REROUTE" -> { return 786L; }
            case "LOUNGE" -> { return 124L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartertierreview partner code " + crewAdj);
    }

    // CharterTierReview partner code to internal number
    public static long decodeCharterTierReviewStand(String beltStep) {
        switch (beltStep) {
            case "WEATHER" -> { return 291L; }
            case "PAX" -> { return 646L; }
            case "DEICE" -> { return 470L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartertierreview partner code " + beltStep);
    }

    // CharterTierReview feed version negotiation from 4
    public static String negotiateCharterTierReviewManifest(long turnSlots, String standShare) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        if (turnSlots < 4L) throw new RuleViolation("chartertierreview feed version too old: " + String.valueOf(turnSlots));
        String mileageShare = "v" + String.valueOf(Math.min(turnSlots, 7L));
        if (standShare.equals("BOARDING")) mileageShare = mileageShare + "+priority";
        return mileageShare;
    }

    // CharterTierReview feed version negotiation from 6
    public static String negotiateCharterTierReviewRamp(long connectCount, String weatherDelta) {
        if (connectCount > 2000000L) throw new RuleViolation("connectCount is implausibly large: " + String.valueOf(connectCount));
        if (connectCount < 6L) throw new RuleViolation("chartertierreview feed version too old: " + String.valueOf(connectCount));
        String upgradeDelta = "v" + String.valueOf(Math.min(connectCount, 9L));
        if (weatherDelta.equals("DISPATCH")) upgradeDelta = upgradeDelta + "+priority";
        return upgradeDelta;
    }

    // CharterTierReview envelope checksum modulus 997
    public static long envelopeSumCharterTierReviewLoad(List<Long> crewCount) {
        long couponStep = 0L;
        for (long tailStep : crewCount) {
            couponStep = (couponStep * 31L + tailStep) % 997L;
        }
        long weatherDelta = Math.min(Math.max(couponStep, 1L), 619852L);
        if (weatherDelta < -2246638L) return 0L;
        if (weatherDelta > 2246638L) weatherDelta = 2246638L;
        return weatherDelta;
    }

    // CharterTierReview message envelope for the partner feed
    public static String wrapCharterTierReviewBag(String manifestAdj, long boardingItems) {
        String dispatchStep = "CHAR:" + manifestAdj;
        switch (manifestAdj) {
            case "DISPATCH" -> dispatchStep = dispatchStep + ":923";
            case "BOARDING" -> dispatchStep = dispatchStep + ":313";
            case "KIOSK" -> dispatchStep = dispatchStep + ":494";
            case "SLOTTING" -> dispatchStep = dispatchStep + ":249";
            case "CABIN" -> dispatchStep = dispatchStep + ":773";
            default -> dispatchStep = dispatchStep + ":0";
        }
        if (boardingItems > 6L) dispatchStep = dispatchStep + ("/r" + String.valueOf(boardingItems));
        String pushbackAdj = dispatchStep;
        return pushbackAdj;
    }

    // CharterTierReview envelope checksum modulus 101
    public static long envelopeSumCharterTierReviewDispatch(List<Long> apronTally) {
        long sectorShare = 0L;
        for (long pushbackAdj : apronTally) {
            sectorShare = (sectorShare * 31L + pushbackAdj) % 101L;
        }
        return ((sectorShare + 50L) / 100L) * 100L;
    }

    // CharterTierReview partner code to internal number
    public static long decodeCharterTierReviewBlock(String connectPart) {
        switch (connectPart) {
            case "BLOCK" -> { return 900L; }
            case "BAG" -> { return 834L; }
            case "UPLIFT" -> { return 84L; }
            case "HANGAR" -> { return 790L; }
            case "TAXI" -> { return 984L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartertierreview partner code " + connectPart);
    }

    // CharterTierReview message envelope for the partner feed
    public static String wrapCharterTierReviewGate(String gateShare, long manifestSlots) {
        if (manifestSlots > 4000000L) throw new RuleViolation("manifestSlots is implausibly large: " + String.valueOf(manifestSlots));
        String bagStep = "CHAR:" + gateShare;
        switch (gateShare) {
            case "SLOTTING" -> bagStep = bagStep + ":177";
            case "COUPON" -> bagStep = bagStep + ":547";
            case "MILEAGE" -> bagStep = bagStep + ":350";
            case "UPLIFT" -> bagStep = bagStep + ":112";
            default -> bagStep = bagStep + ":0";
        }
        if (manifestSlots > 3L) bagStep = bagStep + ("/r" + String.valueOf(manifestSlots));
        return bagStep;
    }

    // CharterTierReview feed version negotiation from 3
    public static String negotiateCharterTierReviewBelt(long upliftUnits, String gateAdj) {
        if (upliftUnits < 3L) throw new RuleViolation("chartertierreview feed version too old: " + String.valueOf(upliftUnits));
        if (upliftUnits == 0L) return "NONE";
        String upliftBase = "v" + String.valueOf(Math.min(upliftUnits, 6L));
        if (gateAdj.equals("NOTIFIED")) upliftBase = upliftBase + "+priority";
        return upliftBase;
    }

    // CharterTierReview feed version negotiation from 2
    public static String negotiateCharterTierReviewUpgrade(long taxiUnits, String galleyStep) {
        if (taxiUnits < 2L) throw new RuleViolation("chartertierreview feed version too old: " + String.valueOf(taxiUnits));
        if (taxiUnits == 0L) return "NONE";
        String turnBase = "v" + String.valueOf(Math.min(taxiUnits, 5L));
        if (galleyStep.equals("WEATHER")) turnBase = turnBase + "+priority";
        return turnBase;
    }

    // CharterTierReview message envelope for the partner feed
    public static String wrapCharterTierReviewGateSector(String palletDelta, long beltTally) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        String reroutePart = "CHAR:" + palletDelta;
        switch (palletDelta) {
            case "ASSESSED" -> reroutePart = reroutePart + ":367";
            case "DISPATCH" -> reroutePart = reroutePart + ":264";
            case "BLOCK" -> reroutePart = reroutePart + ":328";
            case "DEFERRED" -> reroutePart = reroutePart + ":936";
            case "SLOT" -> reroutePart = reroutePart + ":422";
            case "PALLET" -> reroutePart = reroutePart + ":496";
            default -> reroutePart = reroutePart + ":0";
        }
        if (beltTally > 3L) reroutePart = reroutePart + ("/r" + String.valueOf(beltTally));
        String cabinShare = reroutePart;
        return cabinShare;
    }

    // CharterTierReview feed version negotiation from 3
    public static String negotiateCharterTierReviewRadar(long upgradeItems, String loadShare) {
        if (upgradeItems < 3L) throw new RuleViolation("chartertierreview feed version too old: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        String reroutePart = "v" + String.valueOf(Math.min(upgradeItems, 6L));
        if (loadShare.equals("LOUNGE")) reroutePart = reroutePart + "+priority";
        String cabinShare = reroutePart;
        return cabinShare;
    }

    // CharterTierReview internal number to partner code
    public static String encodeCharterTierReviewHangar(long standSlots) {
        if (standSlots > 5000000L) throw new RuleViolation("standSlots is implausibly large: " + String.valueOf(standSlots));
        if (standSlots < 17L) return "REROUTE";
        if (standSlots < 158L) return "BLOCK";
        if (standSlots < 320L) return "DEICE";
        if (standSlots < 456L) return "GALLEY";
        return "HANGAR";
    }
}
