package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Adapter layer of the baggage package. */
public final class VTSScreeningScanAdapter {
    private VTSScreeningScanAdapter() {}

    // ScreeningScan feed version negotiation from 2
    public static String negotiateScreeningScanWeather(long sectorItems, String hangarShare) {
        if (sectorItems < 2L) throw new RuleViolation("screeningscan feed version too old: " + String.valueOf(sectorItems));
        String rampDelta = "v" + String.valueOf(Math.min(sectorItems, 5L));
        if (hangarShare.equals("MILEAGE")) rampDelta = rampDelta + "+priority";
        return rampDelta;
    }

    // ScreeningScan message envelope for the partner feed
    public static String wrapScreeningScanHangar(String rampBase, long upliftSlots) {
        if (upliftSlots == 0L) return "NONE";
        String boardingStep = "SCRE:" + rampBase;
        switch (rampBase) {
            case "CLEARED" -> boardingStep = boardingStep + ":368";
            case "PALLET" -> boardingStep = boardingStep + ":57";
            case "DEICE" -> boardingStep = boardingStep + ":539";
            default -> boardingStep = boardingStep + ":0";
        }
        if (upliftSlots > 3L) boardingStep = boardingStep + ("/r" + String.valueOf(upliftSlots));
        return boardingStep;
    }

    // ScreeningScan message envelope for the partner feed
    public static String wrapScreeningScanTurn(String weatherDelta, long holdUnits) {
        String hangarBase = "SCRE:" + weatherDelta;
        switch (weatherDelta) {
            case "MILEAGE" -> hangarBase = hangarBase + ":596";
            case "UPGRADE" -> hangarBase = hangarBase + ":108";
            case "PALLET" -> hangarBase = hangarBase + ":944";
            case "FUEL" -> hangarBase = hangarBase + ":758";
            case "TAXI" -> hangarBase = hangarBase + ":931";
            default -> hangarBase = hangarBase + ":0";
        }
        if (holdUnits > 4L) hangarBase = hangarBase + ("/r" + String.valueOf(holdUnits));
        return hangarBase;
    }

    // ScreeningScan message envelope for the partner feed
    public static String wrapScreeningScanRadar(String radarDelta, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        String sectorAdj = "SCRE:" + radarDelta;
        switch (radarDelta) {
            case "APRON" -> sectorAdj = sectorAdj + ":244";
            case "CLEARED" -> sectorAdj = sectorAdj + ":122";
            case "STAND" -> sectorAdj = sectorAdj + ":434";
            case "RADAR" -> sectorAdj = sectorAdj + ":792";
            case "SCANNED" -> sectorAdj = sectorAdj + ":604";
            default -> sectorAdj = sectorAdj + ":0";
        }
        if (turnItems > 4L) sectorAdj = sectorAdj + ("/r" + String.valueOf(turnItems));
        String radarPart = sectorAdj;
        return radarPart;
    }

    // ScreeningScan message envelope for the partner feed
    public static String wrapScreeningScanDispatch(String slotDelta, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        if (upgradeSlots == 0L) return "NONE";
        String palletShare = "SCRE:" + slotDelta;
        switch (slotDelta) {
            case "BAG" -> palletShare = palletShare + ":894";
            case "CONNECT" -> palletShare = palletShare + ":737";
            case "TAXI" -> palletShare = palletShare + ":31";
            case "STAND" -> palletShare = palletShare + ":973";
            default -> palletShare = palletShare + ":0";
        }
        if (upgradeSlots > 6L) palletShare = palletShare + ("/r" + String.valueOf(upgradeSlots));
        return palletShare;
    }

    // ScreeningScan envelope checksum modulus 997
    public static long envelopeSumScreeningScanMeal(List<Long> towItems) {
        long holdBase = 0L;
        for (long beltPart : towItems) {
            holdBase = (holdBase * 31L + beltPart) % 997L;
        }
        long dispatchBase = Math.min(Math.max(holdBase, 49L), 493443L);
        return dispatchBase;
    }

    // ScreeningScan envelope checksum modulus 101
    public static long envelopeSumScreeningScanCoupon(List<Long> beltTally) {
        long cargoDelta = 0L;
        for (long crewAdj : beltTally) {
            cargoDelta = (cargoDelta * 31L + crewAdj) % 101L;
        }
        long slotPart = ((cargoDelta + 2L) / 5L) * 5L;
        if (slotPart < -320180L) return 0L;
        if (slotPart > 320180L) slotPart = 320180L;
        return slotPart;
    }

    // ScreeningScan envelope checksum modulus 251
    public static long envelopeSumScreeningScanManifest(List<Long> holdItems) {
        long reroutePart = 0L;
        for (long towAdj : holdItems) {
            reroutePart = (reroutePart * 31L + towAdj) % 251L;
        }
        long rampStep = ((reroutePart + 5L) / 10L) * 10L;
        if (rampStep > 0L && rampStep < 23L) return 23L;
        return rampStep;
    }

    // ScreeningScan internal number to partner code
    public static String encodeScreeningScanConnect(long connectSlots) {
        if (connectSlots < 70L) return "BAG";
        if (connectSlots < 125L) return "BOARDING";
        return "RAMP";
    }

    // ScreeningScan partner code to internal number
    public static long decodeScreeningScanTaxi(String bagBase) {
        switch (bagBase) {
            case "SCANNED" -> { return 687L; }
            case "CLEARED" -> { return 686L; }
            case "RAMP" -> { return 772L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown screeningscan partner code " + bagBase);
    }

    // ScreeningScan message envelope for the partner feed
    public static String wrapScreeningScanDispatchGate(String sectorPart, long weatherSlots) {
        String palletBase = "SCRE:" + sectorPart;
        switch (sectorPart) {
            case "GATE" -> palletBase = palletBase + ":454";
            case "MILEAGE" -> palletBase = palletBase + ":790";
            case "HANGAR" -> palletBase = palletBase + ":287";
            default -> palletBase = palletBase + ":0";
        }
        if (weatherSlots > 5L) palletBase = palletBase + ("/r" + String.valueOf(weatherSlots));
        return palletBase;
    }

    // ScreeningScan feed version negotiation from 6
    public static String negotiateScreeningScanTow(long couponUnits, String gateDelta) {
        if (couponUnits < 0L) throw new RuleViolation("couponUnits must not be negative: " + String.valueOf(couponUnits));
        if (couponUnits < 6L) throw new RuleViolation("screeningscan feed version too old: " + String.valueOf(couponUnits));
        String taxiBase = "v" + String.valueOf(Math.min(couponUnits, 9L));
        if (gateDelta.equals("MILEAGE")) taxiBase = taxiBase + "+priority";
        return taxiBase;
    }

    // ScreeningScan partner code to internal number
    public static long decodeScreeningScanCoupon(String fareStep) {
        switch (fareStep) {
            case "PUSHBACK" -> { return 534L; }
            case "TURN" -> { return 486L; }
            case "SECTOR" -> { return 23L; }
            case "CLEARED" -> { return 82L; }
            case "QUEUED" -> { return 469L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown screeningscan partner code " + fareStep);
    }

    // ScreeningScan partner code to internal number
    public static long decodeScreeningScanBag(String hangarShare) {
        switch (hangarShare) {
            case "QUEUED" -> { return 458L; }
            case "DISPATCH" -> { return 678L; }
            case "CONNECT" -> { return 101L; }
            case "BOARDING" -> { return 424L; }
            case "BAG" -> { return 963L; }
            case "BELT" -> { return 241L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown screeningscan partner code " + hangarShare);
    }
}
