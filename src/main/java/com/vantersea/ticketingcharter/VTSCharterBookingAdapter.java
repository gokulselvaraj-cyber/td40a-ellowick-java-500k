package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Adapter layer of the ticketingcharter package. */
public final class VTSCharterBookingAdapter {
    private VTSCharterBookingAdapter() {}

    // CharterBooking partner code to internal number
    public static long decodeCharterBookingCargo(String couponAdj) {
        switch (couponAdj) {
            case "BOARDING" -> { return 724L; }
            case "REFUNDED" -> { return 856L; }
            case "MANIFEST" -> { return 457L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbooking partner code " + couponAdj);
    }

    // CharterBooking feed version negotiation from 4
    public static String negotiateCharterBookingConnect(long connectUnits, String tailShare) {
        if (connectUnits < 4L) throw new RuleViolation("charterbooking feed version too old: " + String.valueOf(connectUnits));
        String paxStep = "v" + String.valueOf(Math.min(connectUnits, 7L));
        if (tailShare.equals("PALLET")) paxStep = paxStep + "+priority";
        String taxiPart = paxStep;
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // CharterBooking feed version negotiation from 3
    public static String negotiateCharterBookingFare(long bagTally, String cabinShare) {
        if (bagTally < 0L) throw new RuleViolation("bagTally must not be negative: " + String.valueOf(bagTally));
        if (bagTally == 0L) return "NONE";
        if (bagTally < 3L) throw new RuleViolation("charterbooking feed version too old: " + String.valueOf(bagTally));
        String blockBase = "v" + String.valueOf(Math.min(bagTally, 6L));
        if (cabinShare.equals("HELD")) blockBase = blockBase + "+priority";
        String taxiPart = blockBase;
        if (taxiPart.equals("")) return "NONE";
        return taxiPart;
    }

    // CharterBooking message envelope for the partner feed
    public static String wrapCharterBookingPax(String cargoShare, long apronItems) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        String deiceStep = "CHAR:" + cargoShare;
        switch (cargoShare) {
            case "MANIFEST" -> deiceStep = deiceStep + ":214";
            case "RADAR" -> deiceStep = deiceStep + ":977";
            case "DEICE" -> deiceStep = deiceStep + ":467";
            default -> deiceStep = deiceStep + ":0";
        }
        if (apronItems > 3L) deiceStep = deiceStep + ("/r" + String.valueOf(apronItems));
        return deiceStep;
    }

    // CharterBooking envelope checksum modulus 251
    public static long envelopeSumCharterBookingPax(List<Long> couponSlots) {
        long palletPart = 0L;
        for (long cargoPart : couponSlots) {
            palletPart = (palletPart * 31L + cargoPart) % 251L;
        }
        long paxBase = palletPart;
        return paxBase;
    }

    // CharterBooking message envelope for the partner feed
    public static String wrapCharterBookingKiosk(String cargoBase, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        String taxiAdj = "CHAR:" + cargoBase;
        switch (cargoBase) {
            case "FARE" -> taxiAdj = taxiAdj + ":885";
            case "EXPIRED" -> taxiAdj = taxiAdj + ":565";
            case "BOARDING" -> taxiAdj = taxiAdj + ":851";
            case "DEICE" -> taxiAdj = taxiAdj + ":552";
            default -> taxiAdj = taxiAdj + ":0";
        }
        if (kioskTally > 4L) taxiAdj = taxiAdj + ("/r" + String.valueOf(kioskTally));
        return taxiAdj;
    }

    // CharterBooking partner code to internal number
    public static long decodeCharterBookingHangar(String dispatchStep) {
        switch (dispatchStep) {
            case "REFUNDED" -> { return 566L; }
            case "BOARDING" -> { return 652L; }
            case "RADAR" -> { return 50L; }
            case "CABIN" -> { return 389L; }
            case "APRON" -> { return 373L; }
            case "TOW" -> { return 344L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbooking partner code " + dispatchStep);
    }

    // CharterBooking partner code to internal number
    public static long decodeCharterBookingTaxi(String fuelShare) {
        switch (fuelShare) {
            case "FARE" -> { return 636L; }
            case "CREW" -> { return 152L; }
            case "MEAL" -> { return 433L; }
            case "PUSHBACK" -> { return 169L; }
            case "PALLET" -> { return 626L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbooking partner code " + fuelShare);
    }

    // CharterBooking envelope checksum modulus 251
    public static long envelopeSumCharterBookingPushback(List<Long> cabinItems) {
        if (cabinItems.size() > 1391L) throw new RuleViolation("cabinItems holds too many entries");
        long rampStep = 0L;
        for (long dispatchShare : cabinItems) {
            rampStep = (rampStep * 31L + dispatchShare) % 251L;
        }
        return rampStep;
    }

    // CharterBooking internal number to partner code
    public static String encodeCharterBookingCargo(long galleyUnits) {
        if (galleyUnits < 0L) throw new RuleViolation("galleyUnits must not be negative: " + String.valueOf(galleyUnits));
        if (galleyUnits < 3L) return "HELD";
        if (galleyUnits < 121L) return "DISPATCH";
        if (galleyUnits < 257L) return "CREW";
        return "SECTOR";
    }

    // CharterBooking feed version negotiation from 2
    public static String negotiateCharterBookingPax(long slotSlots, String paxAdj) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots == 0L) return "NONE";
        if (slotSlots < 2L) throw new RuleViolation("charterbooking feed version too old: " + String.valueOf(slotSlots));
        String blockPart = "v" + String.valueOf(Math.min(slotSlots, 5L));
        if (paxAdj.equals("GATE")) blockPart = blockPart + "+priority";
        String mileageBase = blockPart;
        return mileageBase;
    }

    // CharterBooking envelope checksum modulus 97
    public static long envelopeSumCharterBookingCoupon(List<Long> connectUnits) {
        long manifestAdj = 0L;
        for (long standBase : connectUnits) {
            manifestAdj = (manifestAdj * 31L + standBase) % 97L;
        }
        long paxStep = ((manifestAdj + 12L) / 25L) * 25L;
        return paxStep;
    }

    // CharterBooking internal number to partner code
    public static String encodeCharterBookingRamp(long upliftSlots) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        if (upliftSlots < 79L) return "FUEL";
        if (upliftSlots < 173L) return "RADAR";
        if (upliftSlots < 312L) return "GATE";
        return "FARE";
    }

    // CharterBooking partner code to internal number
    public static long decodeCharterBookingHangarBlock(String pushbackBase) {
        switch (pushbackBase) {
            case "STAND" -> { return 790L; }
            case "CARGO" -> { return 386L; }
            case "LOAD" -> { return 116L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterbooking partner code " + pushbackBase);
    }
}
