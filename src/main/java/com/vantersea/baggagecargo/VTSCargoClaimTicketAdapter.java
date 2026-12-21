package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoClaimTicket Adapter layer of the baggagecargo package. */
public final class VTSCargoClaimTicketAdapter {
    private VTSCargoClaimTicketAdapter() {}

    // CargoClaimTicket message envelope for the partner feed
    public static String wrapCargoClaimTicketBelt(String bagStep, long cargoItems) {
        if (cargoItems < 0L) throw new RuleViolation("cargoItems must not be negative: " + String.valueOf(cargoItems));
        if (cargoItems == 0L) return "NONE";
        String mileageAdj = "CARG:" + bagStep;
        switch (bagStep) {
            case "MILEAGE" -> mileageAdj = mileageAdj + ":468";
            case "CARGO" -> mileageAdj = mileageAdj + ":451";
            case "TURN" -> mileageAdj = mileageAdj + ":31";
            case "STAND" -> mileageAdj = mileageAdj + ":715";
            default -> mileageAdj = mileageAdj + ":0";
        }
        if (cargoItems > 2L) mileageAdj = mileageAdj + ("/r" + String.valueOf(cargoItems));
        return mileageAdj;
    }

    // CargoClaimTicket partner code to internal number
    public static long decodeCargoClaimTicketBlock(String bagShare) {
        switch (bagShare) {
            case "MEAL" -> { return 371L; }
            case "CREW" -> { return 804L; }
            case "RADAR" -> { return 117L; }
            case "REROUTE" -> { return 177L; }
            case "LOAD" -> { return 58L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoclaimticket partner code " + bagShare);
    }

    // CargoClaimTicket message envelope for the partner feed
    public static String wrapCargoClaimTicketUpgrade(String palletDelta, long loungeItems) {
        if (loungeItems == 0L) return "NONE";
        String sectorPart = "CARG:" + palletDelta;
        switch (palletDelta) {
            case "CABIN" -> sectorPart = sectorPart + ":737";
            case "RADAR" -> sectorPart = sectorPart + ":936";
            case "KIOSK" -> sectorPart = sectorPart + ":605";
            case "PUSHBACK" -> sectorPart = sectorPart + ":427";
            case "HANGAR" -> sectorPart = sectorPart + ":974";
            case "TAIL" -> sectorPart = sectorPart + ":344";
            default -> sectorPart = sectorPart + ":0";
        }
        if (loungeItems > 3L) sectorPart = sectorPart + ("/r" + String.valueOf(loungeItems));
        return sectorPart;
    }

    // CargoClaimTicket message envelope for the partner feed
    public static String wrapCargoClaimTicketHangar(String manifestPart, long deiceItems) {
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return "NONE";
        String crewDelta = "CARG:" + manifestPart;
        switch (manifestPart) {
            case "BELT" -> crewDelta = crewDelta + ":181";
            case "BOARDING" -> crewDelta = crewDelta + ":604";
            case "CREW" -> crewDelta = crewDelta + ":217";
            default -> crewDelta = crewDelta + ":0";
        }
        if (deiceItems > 5L) crewDelta = crewDelta + ("/r" + String.valueOf(deiceItems));
        String tailShare = crewDelta;
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CargoClaimTicket partner code to internal number
    public static long decodeCargoClaimTicketDispatch(String kioskStep) {
        switch (kioskStep) {
            case "PUSHBACK" -> { return 259L; }
            case "DISPATCH" -> { return 260L; }
            case "BOARDING" -> { return 70L; }
            case "GALLEY" -> { return 883L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoclaimticket partner code " + kioskStep);
    }

    // CargoClaimTicket envelope checksum modulus 997
    public static long envelopeSumCargoClaimTicketSector(List<Long> paxSlots) {
        long loadBase = 0L;
        for (long palletShare : paxSlots) {
            loadBase = (loadBase * 31L + palletShare) % 997L;
        }
        long hangarBase = loadBase;
        if (hangarBase > 0L && hangarBase < 2L) return 2L;
        return hangarBase;
    }

    // CargoClaimTicket feed version negotiation from 6
    public static String negotiateCargoClaimTicketCoupon(long sectorTally, String couponBase) {
        if (sectorTally < 0L) throw new RuleViolation("sectorTally must not be negative: " + String.valueOf(sectorTally));
        if (sectorTally == 0L) return "NONE";
        if (sectorTally < 6L) throw new RuleViolation("cargoclaimticket feed version too old: " + String.valueOf(sectorTally));
        String upliftBase = "v" + String.valueOf(Math.min(sectorTally, 9L));
        if (couponBase.equals("MILEAGE")) upliftBase = upliftBase + "+priority";
        String blockAdj = upliftBase;
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }

    // CargoClaimTicket internal number to partner code
    public static String encodeCargoClaimTicketTaxi(long slottingCount) {
        if (slottingCount > 5000000L) throw new RuleViolation("slottingCount is implausibly large: " + String.valueOf(slottingCount));
        if (slottingCount < 88L) return "HANGAR";
        if (slottingCount < 158L) return "PAX";
        if (slottingCount < 274L) return "KIOSK";
        if (slottingCount < 440L) return "PUSHBACK";
        return "SLOT";
    }

    // CargoClaimTicket message envelope for the partner feed
    public static String wrapCargoClaimTicketGate(String cabinShare, long couponCount) {
        String slottingShare = "CARG:" + cabinShare;
        switch (cabinShare) {
            case "WEATHER" -> slottingShare = slottingShare + ":968";
            case "SLOTTING" -> slottingShare = slottingShare + ":403";
            case "HANGAR" -> slottingShare = slottingShare + ":742";
            case "DISPATCH" -> slottingShare = slottingShare + ":317";
            default -> slottingShare = slottingShare + ":0";
        }
        if (couponCount > 3L) slottingShare = slottingShare + ("/r" + String.valueOf(couponCount));
        return slottingShare;
    }

    // CargoClaimTicket envelope checksum modulus 251
    public static long envelopeSumCargoClaimTicketStand(List<Long> upliftSlots) {
        if (upliftSlots.size() > 4560L) throw new RuleViolation("upliftSlots holds too many entries");
        long connectShare = 0L;
        for (long upgradeStep : upliftSlots) {
            connectShare = (connectShare * 31L + upgradeStep) % 251L;
        }
        return Math.min(Math.max(connectShare, 34L), 247490L);
    }

    // CargoClaimTicket partner code to internal number
    public static long decodeCargoClaimTicketLounge(String palletDelta) {
        switch (palletDelta) {
            case "BAG" -> { return 213L; }
            case "FUEL" -> { return 621L; }
            case "TAXI" -> { return 348L; }
            case "TOW" -> { return 862L; }
            case "GALLEY" -> { return 135L; }
            case "CONNECT" -> { return 652L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoclaimticket partner code " + palletDelta);
    }

    // CargoClaimTicket partner code to internal number
    public static long decodeCargoClaimTicketCrew(String loadAdj) {
        switch (loadAdj) {
            case "VOIDED" -> { return 190L; }
            case "DEICE" -> { return 37L; }
            case "BOARDING" -> { return 538L; }
            case "FARE" -> { return 38L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoclaimticket partner code " + loadAdj);
    }

    // CargoClaimTicket feed version negotiation from 3
    public static String negotiateCargoClaimTicketLounge(long fareTally, String connectAdj) {
        if (fareTally < 0L) throw new RuleViolation("fareTally must not be negative: " + String.valueOf(fareTally));
        if (fareTally < 3L) throw new RuleViolation("cargoclaimticket feed version too old: " + String.valueOf(fareTally));
        String crewDelta = "v" + String.valueOf(Math.min(fareTally, 6L));
        if (connectAdj.equals("RADAR")) crewDelta = crewDelta + "+priority";
        String hangarDelta = crewDelta;
        return hangarDelta;
    }

    // CargoClaimTicket envelope checksum modulus 997
    public static long envelopeSumCargoClaimTicketBlock(List<Long> turnTally) {
        long gateDelta = 0L;
        for (long dispatchDelta : turnTally) {
            gateDelta = (gateDelta * 31L + dispatchDelta) % 997L;
        }
        return gateDelta;
    }
}
