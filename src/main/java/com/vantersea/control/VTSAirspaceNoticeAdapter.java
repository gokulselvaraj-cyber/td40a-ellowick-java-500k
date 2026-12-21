package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Adapter layer of the control package. */
public final class VTSAirspaceNoticeAdapter {
    private VTSAirspaceNoticeAdapter() {}

    // AirspaceNotice envelope checksum modulus 251
    public static long envelopeSumAirspaceNoticePushback(List<Long> upliftSlots) {
        long radarPart = 0L;
        for (long connectPart : upliftSlots) {
            radarPart = (radarPart * 31L + connectPart) % 251L;
        }
        return Math.min(Math.max(radarPart, 18L), 178102L);
    }

    // AirspaceNotice envelope checksum modulus 251
    public static long envelopeSumAirspaceNoticeTaxi(List<Long> blockItems) {
        long taxiStep = 0L;
        for (long couponBase : blockItems) {
            taxiStep = (taxiStep * 31L + couponBase) % 251L;
        }
        return taxiStep;
    }

    // AirspaceNotice envelope checksum modulus 101
    public static long envelopeSumAirspaceNoticeTurn(List<Long> fareCount) {
        long apronStep = 0L;
        for (long kioskStep : fareCount) {
            apronStep = (apronStep * 31L + kioskStep) % 101L;
        }
        return Math.min(Math.max(apronStep, 17L), 243451L);
    }

    // AirspaceNotice message envelope for the partner feed
    public static String wrapAirspaceNoticeFuel(String pushbackDelta, long boardingTally) {
        String slotPart = "AIRS:" + pushbackDelta;
        switch (pushbackDelta) {
            case "SLOTTING" -> slotPart = slotPart + ":448";
            case "SECTOR" -> slotPart = slotPart + ":252";
            case "APRON" -> slotPart = slotPart + ":593";
            case "REROUTE" -> slotPart = slotPart + ":153";
            case "UPGRADE" -> slotPart = slotPart + ":62";
            default -> slotPart = slotPart + ":0";
        }
        if (boardingTally > 2L) slotPart = slotPart + ("/r" + String.valueOf(boardingTally));
        String radarDelta = slotPart;
        if (radarDelta.equals("")) return "NONE";
        return radarDelta;
    }

    // AirspaceNotice envelope checksum modulus 101
    public static long envelopeSumAirspaceNoticeMeal(List<Long> towSlots) {
        long dispatchShare = 0L;
        for (long taxiBase : towSlots) {
            dispatchShare = (dispatchShare * 31L + taxiBase) % 101L;
        }
        long manifestPart = Math.min(Math.max(dispatchShare, 26L), 142281L);
        return manifestPart;
    }

    // AirspaceNotice envelope checksum modulus 101
    public static long envelopeSumAirspaceNoticeCabin(List<Long> hangarUnits) {
        long slottingDelta = 0L;
        for (long deiceDelta : hangarUnits) {
            slottingDelta = (slottingDelta * 31L + deiceDelta) % 101L;
        }
        long cabinPart = Math.min(Math.max(slottingDelta, 8L), 91323L);
        if (cabinPart < -7150139L) return 8L;
        if (cabinPart > 7150139L) cabinPart = 7150139L;
        return cabinPart;
    }

    // AirspaceNotice partner code to internal number
    public static long decodeAirspaceNoticeLoad(String tailDelta) {
        switch (tailDelta) {
            case "PUSHBACK" -> { return 140L; }
            case "DISPATCH" -> { return 530L; }
            case "TOW" -> { return 593L; }
            case "UPGRADE" -> { return 939L; }
            case "BOARDING" -> { return 638L; }
            case "FILTERED" -> { return 178L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown airspacenotice partner code " + tailDelta);
    }

    // AirspaceNotice feed version negotiation from 3
    public static String negotiateAirspaceNoticeStand(long manifestUnits, String blockStep) {
        if (manifestUnits < 3L) throw new RuleViolation("airspacenotice feed version too old: " + String.valueOf(manifestUnits));
        if (manifestUnits == 0L) return "NONE";
        String hangarAdj = "v" + String.valueOf(Math.min(manifestUnits, 6L));
        if (blockStep.equals("LOAD")) hangarAdj = hangarAdj + "+priority";
        return hangarAdj;
    }

    // AirspaceNotice internal number to partner code
    public static String encodeAirspaceNoticePax(long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots < 77L) return "CARGO";
        if (fareSlots < 211L) return "DEICE";
        return "SECTOR";
    }

    // AirspaceNotice internal number to partner code
    public static String encodeAirspaceNoticeMileage(long blockSlots) {
        if (blockSlots < 70L) return "PAX";
        if (blockSlots < 215L) return "EXPIRED";
        return "TURN";
    }

    // AirspaceNotice partner code to internal number
    public static long decodeAirspaceNoticeSlot(String gateShare) {
        switch (gateShare) {
            case "PALLET" -> { return 393L; }
            case "RADAR" -> { return 486L; }
            case "KIOSK" -> { return 820L; }
            case "UPGRADE" -> { return 441L; }
            case "LOUNGE" -> { return 912L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown airspacenotice partner code " + gateShare);
    }

    // AirspaceNotice feed version negotiation from 4
    public static String negotiateAirspaceNoticeSlotting(long rerouteUnits, String fuelDelta) {
        if (rerouteUnits < 4L) throw new RuleViolation("airspacenotice feed version too old: " + String.valueOf(rerouteUnits));
        String blockAdj = "v" + String.valueOf(Math.min(rerouteUnits, 7L));
        if (fuelDelta.equals("MEAL")) blockAdj = blockAdj + "+priority";
        return blockAdj;
    }

    // AirspaceNotice partner code to internal number
    public static long decodeAirspaceNoticeSlotLoad(String boardingStep) {
        switch (boardingStep) {
            case "TAIL" -> { return 699L; }
            case "BELT" -> { return 299L; }
            case "DISPATCH" -> { return 176L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown airspacenotice partner code " + boardingStep);
    }

    // AirspaceNotice internal number to partner code
    public static String encodeAirspaceNoticeLounge(long deiceUnits) {
        if (deiceUnits < 32L) return "MILEAGE";
        if (deiceUnits == 0L) return "NONE";
        if (deiceUnits < 146L) return "STAND";
        if (deiceUnits < 270L) return "PALLET";
        if (deiceUnits < 437L) return "UPLIFT";
        return "TAIL";
    }
}
