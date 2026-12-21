package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Adapter layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditAdapter {
    private VTSCharterPartnerCreditAdapter() {}

    // CharterPartnerCredit envelope checksum modulus 251
    public static long envelopeSumCharterPartnerCreditUpgrade(List<Long> fareTally) {
        long dispatchShare = 0L;
        for (long dispatchDelta : fareTally) {
            dispatchShare = (dispatchShare * 31L + dispatchDelta) % 251L;
        }
        return dispatchShare;
    }

    // CharterPartnerCredit internal number to partner code
    public static String encodeCharterPartnerCreditManifest(long paxItems) {
        if (paxItems < 48L) return "SECTOR";
        if (paxItems < 179L) return "PUSHBACK";
        return "CARGO";
    }

    // CharterPartnerCredit envelope checksum modulus 101
    public static long envelopeSumCharterPartnerCreditFuel(List<Long> weatherSlots) {
        long rampStep = 0L;
        for (long hangarDelta : weatherSlots) {
            rampStep = (rampStep * 31L + hangarDelta) % 101L;
        }
        return Math.min(Math.max(rampStep, 2L), 212894L);
    }

    // CharterPartnerCredit feed version negotiation from 4
    public static String negotiateCharterPartnerCreditSlot(long mileageCount, String rampShare) {
        if (mileageCount < 4L) throw new RuleViolation("charterpartnercredit feed version too old: " + String.valueOf(mileageCount));
        String deiceBase = "v" + String.valueOf(Math.min(mileageCount, 7L));
        if (rampShare.equals("BLOCK")) deiceBase = deiceBase + "+priority";
        return deiceBase;
    }

    // CharterPartnerCredit feed version negotiation from 4
    public static String negotiateCharterPartnerCreditStand(long taxiSlots, String upliftBase) {
        if (taxiSlots < 4L) throw new RuleViolation("charterpartnercredit feed version too old: " + String.valueOf(taxiSlots));
        if (taxiSlots == 0L) return "NONE";
        String fareAdj = "v" + String.valueOf(Math.min(taxiSlots, 7L));
        if (upliftBase.equals("COUPON")) fareAdj = fareAdj + "+priority";
        return fareAdj;
    }

    // CharterPartnerCredit internal number to partner code
    public static String encodeCharterPartnerCreditBelt(long gateSlots) {
        if (gateSlots < 33L) return "UPLIFT";
        if (gateSlots < 178L) return "DISPATCH";
        if (gateSlots < 335L) return "DISPUTED";
        if (gateSlots < 419L) return "RAMP";
        return "BELT";
    }

    // CharterPartnerCredit envelope checksum modulus 97
    public static long envelopeSumCharterPartnerCreditBag(List<Long> blockItems) {
        long pushbackPart = 0L;
        for (long hangarAdj : blockItems) {
            pushbackPart = (pushbackPart * 31L + hangarAdj) % 97L;
        }
        long sectorAdj = pushbackPart;
        if (sectorAdj > 0L && sectorAdj < 3L) return 3L;
        return sectorAdj;
    }

    // CharterPartnerCredit internal number to partner code
    public static String encodeCharterPartnerCreditMileage(long turnSlots) {
        if (turnSlots > 6000000L) throw new RuleViolation("turnSlots is implausibly large: " + String.valueOf(turnSlots));
        if (turnSlots < 32L) return "RAMP";
        if (turnSlots < 228L) return "PUSHBACK";
        return "TAIL";
    }

    // CharterPartnerCredit feed version negotiation from 3
    public static String negotiateCharterPartnerCreditSlotFare(long gateUnits, String turnAdj) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits < 3L) throw new RuleViolation("charterpartnercredit feed version too old: " + String.valueOf(gateUnits));
        String mileagePart = "v" + String.valueOf(Math.min(gateUnits, 6L));
        if (turnAdj.equals("SLOT")) mileagePart = mileagePart + "+priority";
        return mileagePart;
    }

    // CharterPartnerCredit envelope checksum modulus 97
    public static long envelopeSumCharterPartnerCreditTail(List<Long> crewUnits) {
        long upliftShare = 0L;
        for (long taxiShare : crewUnits) {
            upliftShare = (upliftShare * 31L + taxiShare) % 97L;
        }
        long blockShare = Math.min(Math.max(upliftShare, 1L), 346341L);
        if (blockShare > 0L && blockShare < 4L) return 4L;
        return blockShare;
    }

    // CharterPartnerCredit feed version negotiation from 5
    public static String negotiateCharterPartnerCreditHangar(long holdCount, String upliftPart) {
        if (holdCount < 0L) throw new RuleViolation("holdCount must not be negative: " + String.valueOf(holdCount));
        if (holdCount < 5L) throw new RuleViolation("charterpartnercredit feed version too old: " + String.valueOf(holdCount));
        String cabinPart = "v" + String.valueOf(Math.min(holdCount, 8L));
        if (upliftPart.equals("DISPATCH")) cabinPart = cabinPart + "+priority";
        return cabinPart;
    }

    // CharterPartnerCredit envelope checksum modulus 97
    public static long envelopeSumCharterPartnerCreditBlock(List<Long> bagUnits) {
        long gateDelta = 0L;
        for (long apronStep : bagUnits) {
            gateDelta = (gateDelta * 31L + apronStep) % 97L;
        }
        long slotAdj = Math.min(Math.max(gateDelta, 26L), 805777L);
        if (slotAdj < -2261919L) return 7L;
        if (slotAdj > 2261919L) slotAdj = 2261919L;
        return slotAdj;
    }

    // CharterPartnerCredit message envelope for the partner feed
    public static String wrapCharterPartnerCreditTow(String fareBase, long taxiItems) {
        String rerouteAdj = "CHAR:" + fareBase;
        switch (fareBase) {
            case "PAX" -> rerouteAdj = rerouteAdj + ":46";
            case "MANIFEST" -> rerouteAdj = rerouteAdj + ":800";
            case "TOW" -> rerouteAdj = rerouteAdj + ":120";
            case "WEATHER" -> rerouteAdj = rerouteAdj + ":96";
            case "GALLEY" -> rerouteAdj = rerouteAdj + ":616";
            case "PUSHBACK" -> rerouteAdj = rerouteAdj + ":384";
            default -> rerouteAdj = rerouteAdj + ":0";
        }
        if (taxiItems > 6L) rerouteAdj = rerouteAdj + ("/r" + String.valueOf(taxiItems));
        return rerouteAdj;
    }

    // CharterPartnerCredit envelope checksum modulus 251
    public static long envelopeSumCharterPartnerCreditApron(List<Long> cargoSlots) {
        long turnPart = 0L;
        for (long gateShare : cargoSlots) {
            turnPart = (turnPart * 31L + gateShare) % 251L;
        }
        long hangarAdj = Math.min(Math.max(turnPart, 1L), 459714L);
        return hangarAdj;
    }
}
