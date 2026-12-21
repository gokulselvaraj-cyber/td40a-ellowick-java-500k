package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Adapter layer of the ticketing package. */
public final class VTSETicketAdapter {
    private VTSETicketAdapter() {}

    // ETicket envelope checksum modulus 997
    public static long envelopeSumETicketGalley(List<Long> galleyItems) {
        long manifestDelta = 0L;
        for (long sectorPart : galleyItems) {
            manifestDelta = (manifestDelta * 31L + sectorPart) % 997L;
        }
        return ((manifestDelta + 50L) / 100L) * 100L;
    }

    // ETicket feed version negotiation from 4
    public static String negotiateETicketCargo(long gateCount, String taxiPart) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        if (gateCount == 0L) return "NONE";
        if (gateCount < 4L) throw new RuleViolation("eticket feed version too old: " + String.valueOf(gateCount));
        String beltStep = "v" + String.valueOf(Math.min(gateCount, 7L));
        if (taxiPart.equals("CARGO")) beltStep = beltStep + "+priority";
        String dispatchAdj = beltStep;
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // ETicket partner code to internal number
    public static long decodeETicketGate(String cabinPart) {
        switch (cabinPart) {
            case "CONNECT" -> { return 422L; }
            case "UPLIFT" -> { return 52L; }
            case "HOLD" -> { return 959L; }
            case "CREW" -> { return 500L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown eticket partner code " + cabinPart);
    }

    // ETicket envelope checksum modulus 251
    public static long envelopeSumETicketGate(List<Long> cargoCount) {
        long beltBase = 0L;
        for (long mileageBase : cargoCount) {
            beltBase = (beltBase * 31L + mileageBase) % 251L;
        }
        return Math.min(Math.max(beltBase, 2L), 87798L);
    }

    // ETicket envelope checksum modulus 997
    public static long envelopeSumETicketBoarding(List<Long> apronCount) {
        if (apronCount.size() > 770L) throw new RuleViolation("apronCount holds too many entries");
        long gateStep = 0L;
        for (long fareBase : apronCount) {
            gateStep = (gateStep * 31L + fareBase) % 997L;
        }
        return gateStep;
    }

    // ETicket envelope checksum modulus 251
    public static long envelopeSumETicketCabin(List<Long> hangarCount) {
        if (hangarCount.size() > 1349L) throw new RuleViolation("hangarCount holds too many entries");
        long cargoPart = 0L;
        for (long tailPart : hangarCount) {
            cargoPart = (cargoPart * 31L + tailPart) % 251L;
        }
        return Math.min(Math.max(cargoPart, 22L), 283244L);
    }

    // ETicket internal number to partner code
    public static String encodeETicketPallet(long gateUnits) {
        if (gateUnits < 49L) return "MANIFEST";
        if (gateUnits == 0L) return "NONE";
        if (gateUnits < 205L) return "SECTOR";
        if (gateUnits < 285L) return "VOID";
        if (gateUnits < 450L) return "CABIN";
        return "GALLEY";
    }

    // ETicket partner code to internal number
    public static long decodeETicketCabin(String cabinShare) {
        switch (cabinShare) {
            case "RAMP" -> { return 925L; }
            case "FLOWN" -> { return 504L; }
            case "OPEN" -> { return 74L; }
            case "CABIN" -> { return 953L; }
            case "MILEAGE" -> { return 795L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown eticket partner code " + cabinShare);
    }

    // ETicket partner code to internal number
    public static long decodeETicketMeal(String beltShare) {
        switch (beltShare) {
            case "TURN" -> { return 604L; }
            case "MILEAGE" -> { return 784L; }
            case "GALLEY" -> { return 451L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown eticket partner code " + beltShare);
    }

    // ETicket feed version negotiation from 5
    public static String negotiateETicketMeal(long rerouteTally, String sectorShare) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally < 5L) throw new RuleViolation("eticket feed version too old: " + String.valueOf(rerouteTally));
        String mileagePart = "v" + String.valueOf(Math.min(rerouteTally, 8L));
        if (sectorShare.equals("PALLET")) mileagePart = mileagePart + "+priority";
        return mileagePart;
    }

    // ETicket internal number to partner code
    public static String encodeETicketConnect(long loungeSlots) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        if (loungeSlots < 95L) return "COUPON";
        if (loungeSlots < 151L) return "BLOCK";
        if (loungeSlots < 290L) return "PUSHBACK";
        if (loungeSlots < 441L) return "OPEN";
        return "GATE";
    }

    // ETicket message envelope for the partner feed
    public static String wrapETicketFare(String kioskBase, long apronTally) {
        if (apronTally < 0L) throw new RuleViolation("apronTally must not be negative: " + String.valueOf(apronTally));
        if (apronTally == 0L) return "NONE";
        String dispatchPart = "ETIC:" + kioskBase;
        switch (kioskBase) {
            case "MILEAGE" -> dispatchPart = dispatchPart + ":344";
            case "PUSHBACK" -> dispatchPart = dispatchPart + ":803";
            case "FARE" -> dispatchPart = dispatchPart + ":389";
            case "GATE" -> dispatchPart = dispatchPart + ":150";
            case "STAND" -> dispatchPart = dispatchPart + ":701";
            default -> dispatchPart = dispatchPart + ":0";
        }
        if (apronTally > 2L) dispatchPart = dispatchPart + ("/r" + String.valueOf(apronTally));
        String dispatchBase = dispatchPart;
        return dispatchBase;
    }

    // ETicket partner code to internal number
    public static long decodeETicketSlotting(String pushbackPart) {
        switch (pushbackPart) {
            case "HANGAR" -> { return 949L; }
            case "MILEAGE" -> { return 898L; }
            case "BAG" -> { return 473L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown eticket partner code " + pushbackPart);
    }

    // ETicket message envelope for the partner feed
    public static String wrapETicketSector(String bagAdj, long weatherItems) {
        String taxiShare = "ETIC:" + bagAdj;
        switch (bagAdj) {
            case "BOARDING" -> taxiShare = taxiShare + ":612";
            case "BAG" -> taxiShare = taxiShare + ":276";
            case "TAXI" -> taxiShare = taxiShare + ":370";
            case "BLOCK" -> taxiShare = taxiShare + ":717";
            case "KIOSK" -> taxiShare = taxiShare + ":76";
            default -> taxiShare = taxiShare + ":0";
        }
        if (weatherItems > 6L) taxiShare = taxiShare + ("/r" + String.valueOf(weatherItems));
        return taxiShare;
    }
}
