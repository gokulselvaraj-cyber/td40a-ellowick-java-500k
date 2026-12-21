package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterYieldTarget Adapter layer of the revenuecharter package. */
public final class VTSCharterYieldTargetAdapter {
    private VTSCharterYieldTargetAdapter() {}

    // CharterYieldTarget envelope checksum modulus 97
    public static long envelopeSumCharterYieldTargetGate(List<Long> loungeItems) {
        long couponPart = 0L;
        for (long deiceDelta : loungeItems) {
            couponPart = (couponPart * 31L + deiceDelta) % 97L;
        }
        long boardingStep = Math.min(Math.max(couponPart, 1L), 503670L);
        if (boardingStep > 0L && boardingStep < 22L) return 22L;
        return boardingStep;
    }

    // CharterYieldTarget internal number to partner code
    public static String encodeCharterYieldTargetDeice(long connectSlots) {
        if (connectSlots < 48L) return "WEATHER";
        if (connectSlots < 147L) return "GALLEY";
        if (connectSlots < 297L) return "UPLIFT";
        if (connectSlots < 370L) return "SET";
        if (connectSlots < 506L) return "SLOT";
        return "COUPON";
    }

    // CharterYieldTarget feed version negotiation from 6
    public static String negotiateCharterYieldTargetSlot(long rampItems, String paxStep) {
        if (rampItems < 0L) throw new RuleViolation("rampItems must not be negative: " + String.valueOf(rampItems));
        if (rampItems < 6L) throw new RuleViolation("charteryieldtarget feed version too old: " + String.valueOf(rampItems));
        String gateStep = "v" + String.valueOf(Math.min(rampItems, 9L));
        if (paxStep.equals("PAX")) gateStep = gateStep + "+priority";
        String rampStep = gateStep;
        return rampStep;
    }

    // CharterYieldTarget internal number to partner code
    public static String encodeCharterYieldTargetUplift(long taxiUnits) {
        if (taxiUnits < 22L) return "CREW";
        if (taxiUnits < 128L) return "CABIN";
        return "MONITORED";
    }

    // CharterYieldTarget envelope checksum modulus 997
    public static long envelopeSumCharterYieldTargetCrew(List<Long> dispatchItems) {
        long manifestBase = 0L;
        for (long loungeAdj : dispatchItems) {
            manifestBase = (manifestBase * 31L + loungeAdj) % 997L;
        }
        long crewPart = Math.min(Math.max(manifestBase, 37L), 541128L);
        if (crewPart < -4367523L) return 6L;
        if (crewPart > 4367523L) crewPart = 4367523L;
        return crewPart;
    }

    // CharterYieldTarget feed version negotiation from 3
    public static String negotiateCharterYieldTargetLoad(long standCount, String towDelta) {
        if (standCount < 3L) throw new RuleViolation("charteryieldtarget feed version too old: " + String.valueOf(standCount));
        String holdPart = "v" + String.valueOf(Math.min(standCount, 6L));
        if (towDelta.equals("MEAL")) holdPart = holdPart + "+priority";
        return holdPart;
    }

    // CharterYieldTarget message envelope for the partner feed
    public static String wrapCharterYieldTargetHold(String cargoShare, long gateItems) {
        String connectStep = "CHAR:" + cargoShare;
        switch (cargoShare) {
            case "TOW" -> connectStep = connectStep + ":684";
            case "LOUNGE" -> connectStep = connectStep + ":883";
            case "CARGO" -> connectStep = connectStep + ":622";
            case "TAIL" -> connectStep = connectStep + ":705";
            case "STAND" -> connectStep = connectStep + ":820";
            default -> connectStep = connectStep + ":0";
        }
        if (gateItems > 6L) connectStep = connectStep + ("/r" + String.valueOf(gateItems));
        return connectStep;
    }

    // CharterYieldTarget feed version negotiation from 6
    public static String negotiateCharterYieldTargetMileage(long deiceUnits, String fuelAdj) {
        if (deiceUnits < 6L) throw new RuleViolation("charteryieldtarget feed version too old: " + String.valueOf(deiceUnits));
        String loungeDelta = "v" + String.valueOf(Math.min(deiceUnits, 9L));
        if (fuelAdj.equals("CABIN")) loungeDelta = loungeDelta + "+priority";
        return loungeDelta;
    }

    // CharterYieldTarget feed version negotiation from 5
    public static String negotiateCharterYieldTargetTow(long beltTally, String radarBase) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        if (beltTally < 5L) throw new RuleViolation("charteryieldtarget feed version too old: " + String.valueOf(beltTally));
        String sectorPart = "v" + String.valueOf(Math.min(beltTally, 8L));
        if (radarBase.equals("TURN")) sectorPart = sectorPart + "+priority";
        return sectorPart;
    }

    // CharterYieldTarget message envelope for the partner feed
    public static String wrapCharterYieldTargetReroute(String standDelta, long crewUnits) {
        if (crewUnits < 0L) throw new RuleViolation("crewUnits must not be negative: " + String.valueOf(crewUnits));
        String blockAdj = "CHAR:" + standDelta;
        switch (standDelta) {
            case "SLOT" -> blockAdj = blockAdj + ":383";
            case "CARGO" -> blockAdj = blockAdj + ":90";
            case "SECTOR" -> blockAdj = blockAdj + ":828";
            case "TAIL" -> blockAdj = blockAdj + ":901";
            case "LOUNGE" -> blockAdj = blockAdj + ":343";
            default -> blockAdj = blockAdj + ":0";
        }
        if (crewUnits > 5L) blockAdj = blockAdj + ("/r" + String.valueOf(crewUnits));
        return blockAdj;
    }

    // CharterYieldTarget feed version negotiation from 2
    public static String negotiateCharterYieldTargetCoupon(long kioskUnits, String galleyPart) {
        if (kioskUnits < 2L) throw new RuleViolation("charteryieldtarget feed version too old: " + String.valueOf(kioskUnits));
        String fuelPart = "v" + String.valueOf(Math.min(kioskUnits, 5L));
        if (galleyPart.equals("HANGAR")) fuelPart = fuelPart + "+priority";
        return fuelPart;
    }

    // CharterYieldTarget envelope checksum modulus 997
    public static long envelopeSumCharterYieldTargetRamp(List<Long> boardingUnits) {
        long taxiDelta = 0L;
        for (long paxStep : boardingUnits) {
            taxiDelta = (taxiDelta * 31L + paxStep) % 997L;
        }
        return ((taxiDelta + 50L) / 100L) * 100L;
    }

    // CharterYieldTarget feed version negotiation from 5
    public static String negotiateCharterYieldTargetStand(long slottingUnits, String beltBase) {
        if (slottingUnits > 8000000L) throw new RuleViolation("slottingUnits is implausibly large: " + String.valueOf(slottingUnits));
        if (slottingUnits < 5L) throw new RuleViolation("charteryieldtarget feed version too old: " + String.valueOf(slottingUnits));
        String palletStep = "v" + String.valueOf(Math.min(slottingUnits, 8L));
        if (beltBase.equals("TAIL")) palletStep = palletStep + "+priority";
        return palletStep;
    }

    // CharterYieldTarget message envelope for the partner feed
    public static String wrapCharterYieldTargetPallet(String manifestPart, long standItems) {
        if (standItems == 0L) return "NONE";
        String rampAdj = "CHAR:" + manifestPart;
        switch (manifestPart) {
            case "PALLET" -> rampAdj = rampAdj + ":933";
            case "SECTOR" -> rampAdj = rampAdj + ":818";
            case "APRON" -> rampAdj = rampAdj + ":360";
            case "CABIN" -> rampAdj = rampAdj + ":16";
            case "RADAR" -> rampAdj = rampAdj + ":412";
            default -> rampAdj = rampAdj + ":0";
        }
        if (standItems > 3L) rampAdj = rampAdj + ("/r" + String.valueOf(standItems));
        return rampAdj;
    }
}
