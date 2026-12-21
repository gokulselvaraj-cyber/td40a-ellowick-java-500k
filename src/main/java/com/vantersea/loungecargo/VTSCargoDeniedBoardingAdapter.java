package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeniedBoarding Adapter layer of the loungecargo package. */
public final class VTSCargoDeniedBoardingAdapter {
    private VTSCargoDeniedBoardingAdapter() {}

    // CargoDeniedBoarding message envelope for the partner feed
    public static String wrapCargoDeniedBoardingUpgrade(String fareAdj, long sectorTally) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally == 0L) return "NONE";
        String holdDelta = "CARG:" + fareAdj;
        switch (fareAdj) {
            case "TOW" -> holdDelta = holdDelta + ":635";
            case "PUSHBACK" -> holdDelta = holdDelta + ":460";
            case "MILEAGE" -> holdDelta = holdDelta + ":474";
            case "RADAR" -> holdDelta = holdDelta + ":622";
            case "WEATHER" -> holdDelta = holdDelta + ":955";
            case "FORCED" -> holdDelta = holdDelta + ":786";
            default -> holdDelta = holdDelta + ":0";
        }
        if (sectorTally > 4L) holdDelta = holdDelta + ("/r" + String.valueOf(sectorTally));
        return holdDelta;
    }

    // CargoDeniedBoarding feed version negotiation from 6
    public static String negotiateCargoDeniedBoardingPax(long standItems, String holdAdj) {
        if (standItems > 4000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems < 6L) throw new RuleViolation("cargodeniedboarding feed version too old: " + String.valueOf(standItems));
        String pushbackStep = "v" + String.valueOf(Math.min(standItems, 9L));
        if (holdAdj.equals("TURN")) pushbackStep = pushbackStep + "+priority";
        return pushbackStep;
    }

    // CargoDeniedBoarding envelope checksum modulus 101
    public static long envelopeSumCargoDeniedBoardingLounge(List<Long> rampCount) {
        long loungeAdj = 0L;
        for (long slotShare : rampCount) {
            loungeAdj = (loungeAdj * 31L + slotShare) % 101L;
        }
        long dispatchStep = loungeAdj;
        return dispatchStep;
    }

    // CargoDeniedBoarding feed version negotiation from 5
    public static String negotiateCargoDeniedBoardingSector(long loadTally, String towDelta) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally == 0L) return "NONE";
        if (loadTally < 5L) throw new RuleViolation("cargodeniedboarding feed version too old: " + String.valueOf(loadTally));
        String fuelStep = "v" + String.valueOf(Math.min(loadTally, 8L));
        if (towDelta.equals("COUPON")) fuelStep = fuelStep + "+priority";
        return fuelStep;
    }

    // CargoDeniedBoarding internal number to partner code
    public static String encodeCargoDeniedBoardingDispatch(long dispatchItems) {
        if (dispatchItems < 5L) return "TAXI";
        if (dispatchItems < 128L) return "APRON";
        if (dispatchItems < 310L) return "WEATHER";
        if (dispatchItems < 382L) return "PUSHBACK";
        if (dispatchItems < 501L) return "STAND";
        return "REROUTE";
    }

    // CargoDeniedBoarding envelope checksum modulus 997
    public static long envelopeSumCargoDeniedBoardingTow(List<Long> rampItems) {
        long rampShare = 0L;
        for (long slotShare : rampItems) {
            rampShare = (rampShare * 31L + slotShare) % 997L;
        }
        long upliftStep = rampShare;
        if (upliftStep > 0L && upliftStep < 23L) return 23L;
        return upliftStep;
    }

    // CargoDeniedBoarding feed version negotiation from 6
    public static String negotiateCargoDeniedBoardingDispatch(long fuelUnits, String manifestAdj) {
        if (fuelUnits < 6L) throw new RuleViolation("cargodeniedboarding feed version too old: " + String.valueOf(fuelUnits));
        String slotPart = "v" + String.valueOf(Math.min(fuelUnits, 9L));
        if (manifestAdj.equals("SLOT")) slotPart = slotPart + "+priority";
        return slotPart;
    }

    // CargoDeniedBoarding feed version negotiation from 4
    public static String negotiateCargoDeniedBoardingRadar(long kioskTally, String bagStep) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        if (kioskTally == 0L) return "NONE";
        if (kioskTally < 4L) throw new RuleViolation("cargodeniedboarding feed version too old: " + String.valueOf(kioskTally));
        String tailAdj = "v" + String.valueOf(Math.min(kioskTally, 7L));
        if (bagStep.equals("PUSHBACK")) tailAdj = tailAdj + "+priority";
        return tailAdj;
    }

    // CargoDeniedBoarding feed version negotiation from 5
    public static String negotiateCargoDeniedBoardingFare(long loungeUnits, String taxiShare) {
        if (loungeUnits < 5L) throw new RuleViolation("cargodeniedboarding feed version too old: " + String.valueOf(loungeUnits));
        String blockShare = "v" + String.valueOf(Math.min(loungeUnits, 8L));
        if (taxiShare.equals("DISPATCH")) blockShare = blockShare + "+priority";
        String deiceStep = blockShare;
        return deiceStep;
    }

    // CargoDeniedBoarding message envelope for the partner feed
    public static String wrapCargoDeniedBoardingBag(String loungeAdj, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        String standShare = "CARG:" + loungeAdj;
        switch (loungeAdj) {
            case "APRON" -> standShare = standShare + ":494";
            case "CREW" -> standShare = standShare + ":592";
            case "TURN" -> standShare = standShare + ":713";
            case "STAND" -> standShare = standShare + ":448";
            default -> standShare = standShare + ":0";
        }
        if (deiceItems > 3L) standShare = standShare + ("/r" + String.valueOf(deiceItems));
        return standShare;
    }

    // CargoDeniedBoarding internal number to partner code
    public static String encodeCargoDeniedBoardingDispatchReroute(long slotCount) {
        if (slotCount < 85L) return "RADAR";
        if (slotCount < 211L) return "BELT";
        if (slotCount < 337L) return "CARGO";
        if (slotCount < 417L) return "GATE";
        return "DISPATCH";
    }

    // CargoDeniedBoarding message envelope for the partner feed
    public static String wrapCargoDeniedBoardingSlotting(String paxShare, long fuelUnits) {
        String reroutePart = "CARG:" + paxShare;
        switch (paxShare) {
            case "PUSHBACK" -> reroutePart = reroutePart + ":892";
            case "DISPATCH" -> reroutePart = reroutePart + ":17";
            case "MILEAGE" -> reroutePart = reroutePart + ":437";
            default -> reroutePart = reroutePart + ":0";
        }
        if (fuelUnits > 2L) reroutePart = reroutePart + ("/r" + String.valueOf(fuelUnits));
        return reroutePart;
    }

    // CargoDeniedBoarding partner code to internal number
    public static long decodeCargoDeniedBoardingBag(String weatherBase) {
        switch (weatherBase) {
            case "MEAL" -> { return 382L; }
            case "TURN" -> { return 697L; }
            case "CALLED" -> { return 982L; }
            case "FARE" -> { return 630L; }
            case "HANGAR" -> { return 853L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargodeniedboarding partner code " + weatherBase);
    }

    // CargoDeniedBoarding internal number to partner code
    public static String encodeCargoDeniedBoardingDispatchPushback(long rerouteTally) {
        if (rerouteTally < 82L) return "RAMP";
        if (rerouteTally == 0L) return "NONE";
        if (rerouteTally < 181L) return "UPGRADE";
        if (rerouteTally < 275L) return "COUPON";
        return "PAX";
    }
}
