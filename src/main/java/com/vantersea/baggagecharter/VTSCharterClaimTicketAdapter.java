package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Adapter layer of the baggagecharter package. */
public final class VTSCharterClaimTicketAdapter {
    private VTSCharterClaimTicketAdapter() {}

    // CharterClaimTicket partner code to internal number
    public static long decodeCharterClaimTicketFuel(String tailDelta) {
        switch (tailDelta) {
            case "RAMP" -> { return 134L; }
            case "GATE" -> { return 158L; }
            case "BAG" -> { return 722L; }
            case "CREW" -> { return 809L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterclaimticket partner code " + tailDelta);
    }

    // CharterClaimTicket envelope checksum modulus 97
    public static long envelopeSumCharterClaimTicketGalley(List<Long> manifestSlots) {
        long weatherBase = 0L;
        for (long kioskStep : manifestSlots) {
            weatherBase = (weatherBase * 31L + kioskStep) % 97L;
        }
        long dispatchAdj = weatherBase;
        if (dispatchAdj > 0L && dispatchAdj < 3L) return 3L;
        return dispatchAdj;
    }

    // CharterClaimTicket message envelope for the partner feed
    public static String wrapCharterClaimTicketCoupon(String cargoDelta, long mileageItems) {
        if (mileageItems == 0L) return "NONE";
        String pushbackBase = "CHAR:" + cargoDelta;
        switch (cargoDelta) {
            case "LOAD" -> pushbackBase = pushbackBase + ":278";
            case "SLOT" -> pushbackBase = pushbackBase + ":525";
            case "HOLD" -> pushbackBase = pushbackBase + ":809";
            case "DEICE" -> pushbackBase = pushbackBase + ":984";
            case "GALLEY" -> pushbackBase = pushbackBase + ":911";
            case "COUPON" -> pushbackBase = pushbackBase + ":171";
            default -> pushbackBase = pushbackBase + ":0";
        }
        if (mileageItems > 2L) pushbackBase = pushbackBase + ("/r" + String.valueOf(mileageItems));
        String connectPart = pushbackBase;
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CharterClaimTicket partner code to internal number
    public static long decodeCharterClaimTicketSlotting(String slottingPart) {
        switch (slottingPart) {
            case "GATE" -> { return 658L; }
            case "DISPATCH" -> { return 459L; }
            case "GALLEY" -> { return 833L; }
            case "SECTOR" -> { return 938L; }
            case "UPLIFT" -> { return 898L; }
            case "RAMP" -> { return 555L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterclaimticket partner code " + slottingPart);
    }

    // CharterClaimTicket feed version negotiation from 4
    public static String negotiateCharterClaimTicketBlock(long upgradeItems, String dispatchStep) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        if (upgradeItems < 4L) throw new RuleViolation("charterclaimticket feed version too old: " + String.valueOf(upgradeItems));
        String hangarPart = "v" + String.valueOf(Math.min(upgradeItems, 7L));
        if (dispatchStep.equals("TOW")) hangarPart = hangarPart + "+priority";
        return hangarPart;
    }

    // CharterClaimTicket partner code to internal number
    public static long decodeCharterClaimTicketSector(String cargoBase) {
        switch (cargoBase) {
            case "HOLD" -> { return 390L; }
            case "VOIDED" -> { return 434L; }
            case "REROUTE" -> { return 49L; }
            case "RAMP" -> { return 133L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterclaimticket partner code " + cargoBase);
    }

    // CharterClaimTicket partner code to internal number
    public static long decodeCharterClaimTicketReroute(String palletStep) {
        switch (palletStep) {
            case "CREW" -> { return 26L; }
            case "BAG" -> { return 369L; }
            case "TURN" -> { return 485L; }
            case "DISPATCH" -> { return 758L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterclaimticket partner code " + palletStep);
    }

    // CharterClaimTicket envelope checksum modulus 97
    public static long envelopeSumCharterClaimTicketApron(List<Long> turnUnits) {
        if (turnUnits.size() > 3255L) throw new RuleViolation("turnUnits holds too many entries");
        long fuelStep = 0L;
        for (long galleyStep : turnUnits) {
            fuelStep = (fuelStep * 31L + galleyStep) % 97L;
        }
        return fuelStep;
    }

    // CharterClaimTicket message envelope for the partner feed
    public static String wrapCharterClaimTicketSlotting(String cargoPart, long slotCount) {
        String loungeAdj = "CHAR:" + cargoPart;
        switch (cargoPart) {
            case "VOIDED" -> loungeAdj = loungeAdj + ":170";
            case "FARE" -> loungeAdj = loungeAdj + ":952";
            case "KIOSK" -> loungeAdj = loungeAdj + ":666";
            case "SLOT" -> loungeAdj = loungeAdj + ":128";
            default -> loungeAdj = loungeAdj + ":0";
        }
        if (slotCount > 4L) loungeAdj = loungeAdj + ("/r" + String.valueOf(slotCount));
        String mealShare = loungeAdj;
        if (mealShare.equals("")) return "NONE";
        return mealShare;
    }

    // CharterClaimTicket partner code to internal number
    public static long decodeCharterClaimTicketHold(String deiceBase) {
        switch (deiceBase) {
            case "FARE" -> { return 364L; }
            case "HANGAR" -> { return 783L; }
            case "PALLET" -> { return 359L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterclaimticket partner code " + deiceBase);
    }

    // CharterClaimTicket internal number to partner code
    public static String encodeCharterClaimTicketPushback(long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (beltCount < 84L) return "BAG";
        if (beltCount < 137L) return "TURN";
        if (beltCount < 290L) return "CABIN";
        return "MILEAGE";
    }

    // CharterClaimTicket envelope checksum modulus 97
    public static long envelopeSumCharterClaimTicketManifest(List<Long> couponSlots) {
        long manifestStep = 0L;
        for (long slotDelta : couponSlots) {
            manifestStep = (manifestStep * 31L + slotDelta) % 97L;
        }
        long slottingShare = manifestStep;
        return slottingShare;
    }

    // CharterClaimTicket feed version negotiation from 6
    public static String negotiateCharterClaimTicketSlot(long loadItems, String sectorDelta) {
        if (loadItems > 2000000L) throw new RuleViolation("loadItems is implausibly large: " + String.valueOf(loadItems));
        if (loadItems < 6L) throw new RuleViolation("charterclaimticket feed version too old: " + String.valueOf(loadItems));
        String slotStep = "v" + String.valueOf(Math.min(loadItems, 9L));
        if (sectorDelta.equals("PALLET")) slotStep = slotStep + "+priority";
        return slotStep;
    }

    // CharterClaimTicket internal number to partner code
    public static String encodeCharterClaimTicketRamp(long dispatchSlots) {
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots < 109L) return "CONNECT";
        if (dispatchSlots < 130L) return "TAXI";
        if (dispatchSlots < 340L) return "MILEAGE";
        if (dispatchSlots < 381L) return "PALLET";
        return "OPENED";
    }
}
