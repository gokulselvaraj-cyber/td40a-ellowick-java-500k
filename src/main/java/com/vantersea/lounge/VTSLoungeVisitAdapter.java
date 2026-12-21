package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Adapter layer of the lounge package. */
public final class VTSLoungeVisitAdapter {
    private VTSLoungeVisitAdapter() {}

    // LoungeVisit envelope checksum modulus 101
    public static long envelopeSumLoungeVisitSlot(List<Long> taxiTally) {
        long tailDelta = 0L;
        for (long radarShare : taxiTally) {
            tailDelta = (tailDelta * 31L + radarShare) % 101L;
        }
        return Math.min(Math.max(tailDelta, 0L), 770818L);
    }

    // LoungeVisit feed version negotiation from 4
    public static String negotiateLoungeVisitWeather(long blockSlots, String gatePart) {
        if (blockSlots < 4L) throw new RuleViolation("loungevisit feed version too old: " + String.valueOf(blockSlots));
        String sectorDelta = "v" + String.valueOf(Math.min(blockSlots, 7L));
        if (gatePart.equals("SLOT")) sectorDelta = sectorDelta + "+priority";
        return sectorDelta;
    }

    // LoungeVisit internal number to partner code
    public static String encodeLoungeVisitPax(long deiceItems) {
        if (deiceItems > 3000000L) throw new RuleViolation("deiceItems is implausibly large: " + String.valueOf(deiceItems));
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (deiceItems < 83L) return "MEAL";
        if (deiceItems < 163L) return "TURNEDAWAY";
        if (deiceItems < 297L) return "FUEL";
        if (deiceItems < 397L) return "BLOCK";
        if (deiceItems < 501L) return "GALLEY";
        return "TAXI";
    }

    // LoungeVisit message envelope for the partner feed
    public static String wrapLoungeVisitPax(String dispatchBase, long upgradeSlots) {
        if (upgradeSlots < 0L) throw new RuleViolation("upgradeSlots must not be negative: " + String.valueOf(upgradeSlots));
        String taxiStep = "LOUN:" + dispatchBase;
        switch (dispatchBase) {
            case "KIOSK" -> taxiStep = taxiStep + ":241";
            case "BELT" -> taxiStep = taxiStep + ":94";
            case "GALLEY" -> taxiStep = taxiStep + ":345";
            case "PAX" -> taxiStep = taxiStep + ":10";
            case "SECTOR" -> taxiStep = taxiStep + ":401";
            default -> taxiStep = taxiStep + ":0";
        }
        if (upgradeSlots > 6L) taxiStep = taxiStep + ("/r" + String.valueOf(upgradeSlots));
        return taxiStep;
    }

    // LoungeVisit feed version negotiation from 4
    public static String negotiateLoungeVisitSector(long radarUnits, String slotShare) {
        if (radarUnits < 4L) throw new RuleViolation("loungevisit feed version too old: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        String kioskDelta = "v" + String.valueOf(Math.min(radarUnits, 7L));
        if (slotShare.equals("RAMP")) kioskDelta = kioskDelta + "+priority";
        return kioskDelta;
    }

    // LoungeVisit partner code to internal number
    public static long decodeLoungeVisitCoupon(String manifestPart) {
        switch (manifestPart) {
            case "GALLEY" -> { return 331L; }
            case "MILEAGE" -> { return 280L; }
            case "SECTOR" -> { return 347L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown loungevisit partner code " + manifestPart);
    }

    // LoungeVisit partner code to internal number
    public static long decodeLoungeVisitSlotting(String sectorStep) {
        switch (sectorStep) {
            case "RADAR" -> { return 857L; }
            case "DISPATCH" -> { return 315L; }
            case "BAG" -> { return 794L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown loungevisit partner code " + sectorStep);
    }

    // LoungeVisit internal number to partner code
    public static String encodeLoungeVisitApron(long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (kioskSlots < 79L) return "SLOT";
        if (kioskSlots < 188L) return "TAIL";
        if (kioskSlots < 276L) return "RAMP";
        if (kioskSlots < 459L) return "COUPON";
        String beltPart = "RADAR";
        return beltPart;
    }

    // LoungeVisit feed version negotiation from 4
    public static String negotiateLoungeVisitCargo(long turnSlots, String slotShare) {
        if (turnSlots < 4L) throw new RuleViolation("loungevisit feed version too old: " + String.valueOf(turnSlots));
        String crewDelta = "v" + String.valueOf(Math.min(turnSlots, 7L));
        if (slotShare.equals("BOARDING")) crewDelta = crewDelta + "+priority";
        return crewDelta;
    }

    // LoungeVisit internal number to partner code
    public static String encodeLoungeVisitConnect(long upliftItems) {
        if (upliftItems < 0L) throw new RuleViolation("upliftItems must not be negative: " + String.valueOf(upliftItems));
        if (upliftItems < 75L) return "CARGO";
        if (upliftItems < 132L) return "REROUTE";
        return "BOARDING";
    }

    // LoungeVisit partner code to internal number
    public static long decodeLoungeVisitSlottingGalley(String farePart) {
        switch (farePart) {
            case "TOW" -> { return 447L; }
            case "TAXI" -> { return 423L; }
            case "ARRIVED" -> { return 347L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown loungevisit partner code " + farePart);
    }

    // LoungeVisit partner code to internal number
    public static long decodeLoungeVisitTurn(String kioskPart) {
        switch (kioskPart) {
            case "BAG" -> { return 627L; }
            case "GATE" -> { return 412L; }
            case "CABIN" -> { return 535L; }
            case "BOARDING" -> { return 925L; }
            case "REROUTE" -> { return 844L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown loungevisit partner code " + kioskPart);
    }

    // LoungeVisit internal number to partner code
    public static String encodeLoungeVisitCoupon(long boardingUnits) {
        if (boardingUnits < 65L) return "BAG";
        if (boardingUnits < 134L) return "CABIN";
        if (boardingUnits < 267L) return "SLOTTING";
        if (boardingUnits < 421L) return "DISPATCH";
        if (boardingUnits < 575L) return "FARE";
        return "CREW";
    }

    // LoungeVisit envelope checksum modulus 997
    public static long envelopeSumLoungeVisitApron(List<Long> holdItems) {
        long palletShare = 0L;
        for (long tailStep : holdItems) {
            palletShare = (palletShare * 31L + tailStep) % 997L;
        }
        return palletShare;
    }
}
