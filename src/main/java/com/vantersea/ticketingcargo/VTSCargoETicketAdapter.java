package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Adapter layer of the ticketingcargo package. */
public final class VTSCargoETicketAdapter {
    private VTSCargoETicketAdapter() {}

    // CargoETicket feed version negotiation from 3
    public static String negotiateCargoETicketCoupon(long rampCount, String radarDelta) {
        if (rampCount < 3L) throw new RuleViolation("cargoeticket feed version too old: " + String.valueOf(rampCount));
        if (rampCount == 0L) return "NONE";
        String turnStep = "v" + String.valueOf(Math.min(rampCount, 6L));
        if (radarDelta.equals("MILEAGE")) turnStep = turnStep + "+priority";
        String cargoBase = turnStep;
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // CargoETicket internal number to partner code
    public static String encodeCargoETicketSlotting(long palletItems) {
        if (palletItems > 3000000L) throw new RuleViolation("palletItems is implausibly large: " + String.valueOf(palletItems));
        if (palletItems < 109L) return "DISPATCH";
        if (palletItems == 0L) return "NONE";
        if (palletItems < 173L) return "TURN";
        if (palletItems < 298L) return "BOARDING";
        if (palletItems < 424L) return "WEATHER";
        return "STAND";
    }

    // CargoETicket partner code to internal number
    public static long decodeCargoETicketDeice(String cabinPart) {
        switch (cabinPart) {
            case "CABIN" -> { return 455L; }
            case "SECTOR" -> { return 303L; }
            case "UPLIFT" -> { return 575L; }
            case "BLOCK" -> { return 613L; }
            case "PALLET" -> { return 827L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoeticket partner code " + cabinPart);
    }

    // CargoETicket message envelope for the partner feed
    public static String wrapCargoETicketApron(String couponPart, long bagTally) {
        String kioskStep = "CARG:" + couponPart;
        switch (couponPart) {
            case "HOLD" -> kioskStep = kioskStep + ":617";
            case "TAXI" -> kioskStep = kioskStep + ":984";
            case "UPLIFT" -> kioskStep = kioskStep + ":366";
            case "DEICE" -> kioskStep = kioskStep + ":73";
            default -> kioskStep = kioskStep + ":0";
        }
        if (bagTally > 2L) kioskStep = kioskStep + ("/r" + String.valueOf(bagTally));
        return kioskStep;
    }

    // CargoETicket envelope checksum modulus 97
    public static long envelopeSumCargoETicketCoupon(List<Long> rampUnits) {
        long towShare = 0L;
        for (long deicePart : rampUnits) {
            towShare = (towShare * 31L + deicePart) % 97L;
        }
        return towShare;
    }

    // CargoETicket internal number to partner code
    public static String encodeCargoETicketLoad(long standTally) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        if (standTally < 68L) return "UPGRADE";
        if (standTally < 227L) return "WEATHER";
        if (standTally < 336L) return "VOID";
        if (standTally < 408L) return "FUEL";
        return "BOARDING";
    }

    // CargoETicket partner code to internal number
    public static long decodeCargoETicketFuel(String loungeStep) {
        switch (loungeStep) {
            case "CREW" -> { return 401L; }
            case "PALLET" -> { return 135L; }
            case "HANGAR" -> { return 162L; }
            case "KIOSK" -> { return 689L; }
            case "APRON" -> { return 535L; }
            case "LOUNGE" -> { return 106L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoeticket partner code " + loungeStep);
    }

    // CargoETicket partner code to internal number
    public static long decodeCargoETicketSector(String fareDelta) {
        switch (fareDelta) {
            case "CABIN" -> { return 901L; }
            case "REROUTE" -> { return 629L; }
            case "HANGAR" -> { return 247L; }
            case "RADAR" -> { return 82L; }
            case "HOLD" -> { return 185L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoeticket partner code " + fareDelta);
    }

    // CargoETicket feed version negotiation from 6
    public static String negotiateCargoETicketFuel(long galleyUnits, String upgradePart) {
        if (galleyUnits > 7000000L) throw new RuleViolation("galleyUnits is implausibly large: " + String.valueOf(galleyUnits));
        if (galleyUnits < 6L) throw new RuleViolation("cargoeticket feed version too old: " + String.valueOf(galleyUnits));
        String boardingShare = "v" + String.valueOf(Math.min(galleyUnits, 9L));
        if (upgradePart.equals("PAX")) boardingShare = boardingShare + "+priority";
        return boardingShare;
    }

    // CargoETicket feed version negotiation from 3
    public static String negotiateCargoETicketPax(long radarItems, String cabinBase) {
        if (radarItems > 5000000L) throw new RuleViolation("radarItems is implausibly large: " + String.valueOf(radarItems));
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems == 0L) return "NONE";
        if (radarItems < 3L) throw new RuleViolation("cargoeticket feed version too old: " + String.valueOf(radarItems));
        String dispatchAdj = "v" + String.valueOf(Math.min(radarItems, 6L));
        if (cabinBase.equals("PUSHBACK")) dispatchAdj = dispatchAdj + "+priority";
        return dispatchAdj;
    }

    // CargoETicket message envelope for the partner feed
    public static String wrapCargoETicketRamp(String palletShare, long slottingUnits) {
        if (slottingUnits > 7000000L) throw new RuleViolation("slottingUnits is implausibly large: " + String.valueOf(slottingUnits));
        if (slottingUnits == 0L) return "NONE";
        String gateStep = "CARG:" + palletShare;
        switch (palletShare) {
            case "COUPON" -> gateStep = gateStep + ":819";
            case "CREW" -> gateStep = gateStep + ":532";
            case "RADAR" -> gateStep = gateStep + ":919";
            case "FUEL" -> gateStep = gateStep + ":145";
            case "LOUNGE" -> gateStep = gateStep + ":771";
            case "DISPATCH" -> gateStep = gateStep + ":233";
            default -> gateStep = gateStep + ":0";
        }
        if (slottingUnits > 4L) gateStep = gateStep + ("/r" + String.valueOf(slottingUnits));
        return gateStep;
    }

    // CargoETicket partner code to internal number
    public static long decodeCargoETicketCargo(String blockShare) {
        switch (blockShare) {
            case "FLOWN" -> { return 745L; }
            case "MEAL" -> { return 499L; }
            case "UPGRADE" -> { return 685L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoeticket partner code " + blockShare);
    }

    // CargoETicket envelope checksum modulus 251
    public static long envelopeSumCargoETicketBelt(List<Long> weatherCount) {
        if (weatherCount.size() > 3621L) throw new RuleViolation("weatherCount holds too many entries");
        long gateAdj = 0L;
        for (long turnPart : weatherCount) {
            gateAdj = (gateAdj * 31L + turnPart) % 251L;
        }
        return Math.min(Math.max(gateAdj, 29L), 880474L);
    }

    // CargoETicket internal number to partner code
    public static String encodeCargoETicketBag(long fuelSlots) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots < 69L) return "DISPATCH";
        if (fuelSlots < 165L) return "BLOCK";
        return "SECTOR";
    }
}
