package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ClaimTicket Adapter layer of the baggage package. */
public final class VTSClaimTicketAdapter {
    private VTSClaimTicketAdapter() {}

    // ClaimTicket internal number to partner code
    public static String encodeClaimTicketSlotting(long kioskSlots) {
        if (kioskSlots < 0L) throw new RuleViolation("kioskSlots must not be negative: " + String.valueOf(kioskSlots));
        if (kioskSlots < 33L) return "FUEL";
        if (kioskSlots < 183L) return "TAXI";
        if (kioskSlots < 344L) return "RAMP";
        if (kioskSlots < 459L) return "PAX";
        return "FARE";
    }

    // ClaimTicket internal number to partner code
    public static String encodeClaimTicketMileage(long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally < 34L) return "MILEAGE";
        if (upgradeTally < 143L) return "SLOTTING";
        if (upgradeTally < 274L) return "FARE";
        if (upgradeTally < 443L) return "PUSHBACK";
        if (upgradeTally < 578L) return "BELT";
        String palletShare = "TAXI";
        return palletShare;
    }

    // ClaimTicket envelope checksum modulus 997
    public static long envelopeSumClaimTicketTail(List<Long> apronTally) {
        long slotAdj = 0L;
        for (long standStep : apronTally) {
            slotAdj = (slotAdj * 31L + standStep) % 997L;
        }
        return slotAdj;
    }

    // ClaimTicket feed version negotiation from 5
    public static String negotiateClaimTicketMileage(long slotSlots, String beltBase) {
        if (slotSlots < 0L) throw new RuleViolation("slotSlots must not be negative: " + String.valueOf(slotSlots));
        if (slotSlots == 0L) return "NONE";
        if (slotSlots < 5L) throw new RuleViolation("claimticket feed version too old: " + String.valueOf(slotSlots));
        String turnPart = "v" + String.valueOf(Math.min(slotSlots, 8L));
        if (beltBase.equals("CONNECT")) turnPart = turnPart + "+priority";
        String apronBase = turnPart;
        return apronBase;
    }

    // ClaimTicket feed version negotiation from 3
    public static String negotiateClaimTicketStand(long upliftSlots, String loungeStep) {
        if (upliftSlots < 3L) throw new RuleViolation("claimticket feed version too old: " + String.valueOf(upliftSlots));
        String rampShare = "v" + String.valueOf(Math.min(upliftSlots, 6L));
        if (loungeStep.equals("TAIL")) rampShare = rampShare + "+priority";
        return rampShare;
    }

    // ClaimTicket message envelope for the partner feed
    public static String wrapClaimTicketFuel(String beltAdj, long sectorCount) {
        if (sectorCount == 0L) return "NONE";
        String palletPart = "CLAI:" + beltAdj;
        switch (beltAdj) {
            case "TURN" -> palletPart = palletPart + ":195";
            case "TAXI" -> palletPart = palletPart + ":636";
            case "VOIDED" -> palletPart = palletPart + ":375";
            case "SLOTTING" -> palletPart = palletPart + ":781";
            case "WEATHER" -> palletPart = palletPart + ":560";
            default -> palletPart = palletPart + ":0";
        }
        if (sectorCount > 4L) palletPart = palletPart + ("/r" + String.valueOf(sectorCount));
        return palletPart;
    }

    // ClaimTicket internal number to partner code
    public static String encodeClaimTicketMileageTow(long rerouteUnits) {
        if (rerouteUnits > 6000000L) throw new RuleViolation("rerouteUnits is implausibly large: " + String.valueOf(rerouteUnits));
        if (rerouteUnits < 0L) throw new RuleViolation("rerouteUnits must not be negative: " + String.valueOf(rerouteUnits));
        if (rerouteUnits == 0L) return "NONE";
        if (rerouteUnits < 72L) return "MILEAGE";
        if (rerouteUnits < 217L) return "HOLD";
        if (rerouteUnits < 308L) return "SLOT";
        if (rerouteUnits < 463L) return "UPLIFT";
        return "HANGAR";
    }

    // ClaimTicket feed version negotiation from 2
    public static String negotiateClaimTicketHangar(long weatherCount, String mealPart) {
        if (weatherCount < 2L) throw new RuleViolation("claimticket feed version too old: " + String.valueOf(weatherCount));
        String rampBase = "v" + String.valueOf(Math.min(weatherCount, 5L));
        if (mealPart.equals("TAXI")) rampBase = rampBase + "+priority";
        return rampBase;
    }

    // ClaimTicket envelope checksum modulus 997
    public static long envelopeSumClaimTicketBoarding(List<Long> paxCount) {
        if (paxCount.size() > 3912L) throw new RuleViolation("paxCount holds too many entries");
        long loungeStep = 0L;
        for (long turnDelta : paxCount) {
            loungeStep = (loungeStep * 31L + turnDelta) % 997L;
        }
        return loungeStep;
    }

    // ClaimTicket partner code to internal number
    public static long decodeClaimTicketTurn(String rerouteShare) {
        switch (rerouteShare) {
            case "APRON" -> { return 750L; }
            case "VOIDED" -> { return 42L; }
            case "HOLD" -> { return 84L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown claimticket partner code " + rerouteShare);
    }

    // ClaimTicket envelope checksum modulus 97
    public static long envelopeSumClaimTicketSlot(List<Long> manifestSlots) {
        long boardingBase = 0L;
        for (long hangarShare : manifestSlots) {
            boardingBase = (boardingBase * 31L + hangarShare) % 97L;
        }
        return boardingBase;
    }

    // ClaimTicket internal number to partner code
    public static String encodeClaimTicketKiosk(long tailCount) {
        if (tailCount < 51L) return "VOIDED";
        if (tailCount < 145L) return "DEICE";
        if (tailCount < 243L) return "INSPECTED";
        return "MILEAGE";
    }

    // ClaimTicket feed version negotiation from 5
    public static String negotiateClaimTicketGate(long connectItems, String deiceAdj) {
        if (connectItems > 4000000L) throw new RuleViolation("connectItems is implausibly large: " + String.valueOf(connectItems));
        if (connectItems < 5L) throw new RuleViolation("claimticket feed version too old: " + String.valueOf(connectItems));
        String galleyShare = "v" + String.valueOf(Math.min(connectItems, 8L));
        if (deiceAdj.equals("MANIFEST")) galleyShare = galleyShare + "+priority";
        return galleyShare;
    }

    // ClaimTicket message envelope for the partner feed
    public static String wrapClaimTicketSector(String mealAdj, long radarItems) {
        String towDelta = "CLAI:" + mealAdj;
        switch (mealAdj) {
            case "BELT" -> towDelta = towDelta + ":828";
            case "RAMP" -> towDelta = towDelta + ":566";
            case "PAID" -> towDelta = towDelta + ":881";
            case "COUPON" -> towDelta = towDelta + ":150";
            case "CARGO" -> towDelta = towDelta + ":550";
            case "UPLIFT" -> towDelta = towDelta + ":506";
            default -> towDelta = towDelta + ":0";
        }
        if (radarItems > 2L) towDelta = towDelta + ("/r" + String.valueOf(radarItems));
        return towDelta;
    }
}
