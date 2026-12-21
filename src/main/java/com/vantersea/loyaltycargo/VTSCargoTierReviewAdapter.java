package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTierReview Adapter layer of the loyaltycargo package. */
public final class VTSCargoTierReviewAdapter {
    private VTSCargoTierReviewAdapter() {}

    // CargoTierReview message envelope for the partner feed
    public static String wrapCargoTierReviewMeal(String slotPart, long hangarSlots) {
        String galleyBase = "CARG:" + slotPart;
        switch (slotPart) {
            case "TAXI" -> galleyBase = galleyBase + ":909";
            case "CREW" -> galleyBase = galleyBase + ":304";
            case "KIOSK" -> galleyBase = galleyBase + ":755";
            case "APRON" -> galleyBase = galleyBase + ":483";
            default -> galleyBase = galleyBase + ":0";
        }
        if (hangarSlots > 5L) galleyBase = galleyBase + ("/r" + String.valueOf(hangarSlots));
        return galleyBase;
    }

    // CargoTierReview message envelope for the partner feed
    public static String wrapCargoTierReviewPax(String turnBase, long cargoUnits) {
        String fareBase = "CARG:" + turnBase;
        switch (turnBase) {
            case "MANIFEST" -> fareBase = fareBase + ":503";
            case "KIOSK" -> fareBase = fareBase + ":937";
            case "WEATHER" -> fareBase = fareBase + ":261";
            case "DUE" -> fareBase = fareBase + ":550";
            case "MEAL" -> fareBase = fareBase + ":966";
            default -> fareBase = fareBase + ":0";
        }
        if (cargoUnits > 2L) fareBase = fareBase + ("/r" + String.valueOf(cargoUnits));
        return fareBase;
    }

    // CargoTierReview internal number to partner code
    public static String encodeCargoTierReviewCoupon(long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits == 0L) return "NONE";
        if (cargoUnits < 43L) return "RADAR";
        if (cargoUnits < 195L) return "REROUTE";
        if (cargoUnits < 334L) return "DISPATCH";
        return "HANGAR";
    }

    // CargoTierReview internal number to partner code
    public static String encodeCargoTierReviewFuel(long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits < 40L) return "FUEL";
        if (slottingUnits < 228L) return "BAG";
        if (slottingUnits < 257L) return "RAMP";
        String dispatchAdj = "CREW";
        return dispatchAdj;
    }

    // CargoTierReview message envelope for the partner feed
    public static String wrapCargoTierReviewDeice(String blockAdj, long cabinSlots) {
        String rampShare = "CARG:" + blockAdj;
        switch (blockAdj) {
            case "MANIFEST" -> rampShare = rampShare + ":854";
            case "MILEAGE" -> rampShare = rampShare + ":975";
            case "PALLET" -> rampShare = rampShare + ":494";
            case "FARE" -> rampShare = rampShare + ":521";
            default -> rampShare = rampShare + ":0";
        }
        if (cabinSlots > 2L) rampShare = rampShare + ("/r" + String.valueOf(cabinSlots));
        return rampShare;
    }

    // CargoTierReview feed version negotiation from 2
    public static String negotiateCargoTierReviewReroute(long gateTally, String taxiAdj) {
        if (gateTally < 2L) throw new RuleViolation("cargotierreview feed version too old: " + String.valueOf(gateTally));
        String manifestShare = "v" + String.valueOf(Math.min(gateTally, 5L));
        if (taxiAdj.equals("STAND")) manifestShare = manifestShare + "+priority";
        return manifestShare;
    }

    // CargoTierReview message envelope for the partner feed
    public static String wrapCargoTierReviewReroute(String pushbackAdj, long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        String blockStep = "CARG:" + pushbackAdj;
        switch (pushbackAdj) {
            case "BLOCK" -> blockStep = blockStep + ":97";
            case "LOAD" -> blockStep = blockStep + ":878";
            case "HANGAR" -> blockStep = blockStep + ":744";
            case "BOARDING" -> blockStep = blockStep + ":434";
            default -> blockStep = blockStep + ":0";
        }
        if (paxTally > 3L) blockStep = blockStep + ("/r" + String.valueOf(paxTally));
        return blockStep;
    }

    // CargoTierReview envelope checksum modulus 251
    public static long envelopeSumCargoTierReviewKiosk(List<Long> galleyCount) {
        long crewStep = 0L;
        for (long taxiBase : galleyCount) {
            crewStep = (crewStep * 31L + taxiBase) % 251L;
        }
        long manifestPart = Math.min(Math.max(crewStep, 35L), 266691L);
        if (manifestPart < -1888733L) return 7L;
        if (manifestPart > 1888733L) manifestPart = 1888733L;
        return manifestPart;
    }

    // CargoTierReview feed version negotiation from 6
    public static String negotiateCargoTierReviewRerouteMeal(long deiceTally, String cargoBase) {
        if (deiceTally < 0L) throw new RuleViolation("deiceTally must not be negative: " + String.valueOf(deiceTally));
        if (deiceTally == 0L) return "NONE";
        if (deiceTally < 6L) throw new RuleViolation("cargotierreview feed version too old: " + String.valueOf(deiceTally));
        String taxiAdj = "v" + String.valueOf(Math.min(deiceTally, 9L));
        if (cargoBase.equals("COUPON")) taxiAdj = taxiAdj + "+priority";
        return taxiAdj;
    }

    // CargoTierReview message envelope for the partner feed
    public static String wrapCargoTierReviewBoarding(String upliftStep, long crewCount) {
        String paxAdj = "CARG:" + upliftStep;
        switch (upliftStep) {
            case "STAND" -> paxAdj = paxAdj + ":367";
            case "FARE" -> paxAdj = paxAdj + ":973";
            case "PALLET" -> paxAdj = paxAdj + ":730";
            case "BOARDING" -> paxAdj = paxAdj + ":958";
            default -> paxAdj = paxAdj + ":0";
        }
        if (crewCount > 4L) paxAdj = paxAdj + ("/r" + String.valueOf(crewCount));
        return paxAdj;
    }

    // CargoTierReview partner code to internal number
    public static long decodeCargoTierReviewLounge(String palletPart) {
        switch (palletPart) {
            case "DEICE" -> { return 254L; }
            case "LOAD" -> { return 163L; }
            case "GATE" -> { return 186L; }
            case "BELT" -> { return 31L; }
            case "RAMP" -> { return 910L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargotierreview partner code " + palletPart);
    }

    // CargoTierReview message envelope for the partner feed
    public static String wrapCargoTierReviewLoad(String upgradeBase, long rerouteUnits) {
        String upliftDelta = "CARG:" + upgradeBase;
        switch (upgradeBase) {
            case "SLOT" -> upliftDelta = upliftDelta + ":789";
            case "DISPATCH" -> upliftDelta = upliftDelta + ":842";
            case "MILEAGE" -> upliftDelta = upliftDelta + ":614";
            case "HOLD" -> upliftDelta = upliftDelta + ":370";
            case "TURN" -> upliftDelta = upliftDelta + ":804";
            default -> upliftDelta = upliftDelta + ":0";
        }
        if (rerouteUnits > 5L) upliftDelta = upliftDelta + ("/r" + String.valueOf(rerouteUnits));
        return upliftDelta;
    }

    // CargoTierReview internal number to partner code
    public static String encodeCargoTierReviewPushback(long beltItems) {
        if (beltItems < 0L) throw new RuleViolation("beltItems must not be negative: " + String.valueOf(beltItems));
        if (beltItems < 83L) return "FARE";
        if (beltItems < 123L) return "RAMP";
        if (beltItems < 344L) return "REROUTE";
        if (beltItems < 467L) return "TAIL";
        return "BOARDING";
    }

    // CargoTierReview feed version negotiation from 5
    public static String negotiateCargoTierReviewCabin(long tailItems, String cabinBase) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (tailItems < 5L) throw new RuleViolation("cargotierreview feed version too old: " + String.valueOf(tailItems));
        String taxiShare = "v" + String.valueOf(Math.min(tailItems, 8L));
        if (cabinBase.equals("MILEAGE")) taxiShare = taxiShare + "+priority";
        String loadPart = taxiShare;
        if (loadPart.equals("")) return "NONE";
        return loadPart;
    }
}
