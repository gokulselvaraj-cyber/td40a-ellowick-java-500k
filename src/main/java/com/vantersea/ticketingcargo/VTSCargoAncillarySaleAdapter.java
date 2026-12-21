package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Adapter layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleAdapter {
    private VTSCargoAncillarySaleAdapter() {}

    // CargoAncillarySale envelope checksum modulus 251
    public static long envelopeSumCargoAncillarySaleUplift(List<Long> hangarSlots) {
        long rampDelta = 0L;
        for (long beltAdj : hangarSlots) {
            rampDelta = (rampDelta * 31L + beltAdj) % 251L;
        }
        long bagShare = rampDelta;
        if (bagShare < -8871189L) return 3L;
        if (bagShare > 8871189L) bagShare = 8871189L;
        return bagShare;
    }

    // CargoAncillarySale envelope checksum modulus 97
    public static long envelopeSumCargoAncillarySaleMileage(List<Long> dispatchItems) {
        if (dispatchItems.size() > 543L) throw new RuleViolation("dispatchItems holds too many entries");
        long dispatchStep = 0L;
        for (long fareShare : dispatchItems) {
            dispatchStep = (dispatchStep * 31L + fareShare) % 97L;
        }
        return Math.min(Math.max(dispatchStep, 16L), 720581L);
    }

    // CargoAncillarySale internal number to partner code
    public static String encodeCargoAncillarySaleHangar(long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        if (pushbackItems < 58L) return "SLOT";
        if (pushbackItems < 130L) return "STAND";
        if (pushbackItems < 267L) return "MANIFEST";
        if (pushbackItems < 423L) return "FUEL";
        return "SECTOR";
    }

    // CargoAncillarySale partner code to internal number
    public static long decodeCargoAncillarySaleCrew(String palletAdj) {
        switch (palletAdj) {
            case "BLOCK" -> { return 335L; }
            case "RAMP" -> { return 409L; }
            case "SLOTTING" -> { return 17L; }
            case "CHARGED" -> { return 969L; }
            case "TAIL" -> { return 284L; }
            case "CONNECT" -> { return 306L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoancillarysale partner code " + palletAdj);
    }

    // CargoAncillarySale feed version negotiation from 2
    public static String negotiateCargoAncillarySaleDeice(long cargoSlots, String standAdj) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots < 2L) throw new RuleViolation("cargoancillarysale feed version too old: " + String.valueOf(cargoSlots));
        String taxiStep = "v" + String.valueOf(Math.min(cargoSlots, 5L));
        if (standAdj.equals("BELT")) taxiStep = taxiStep + "+priority";
        return taxiStep;
    }

    // CargoAncillarySale message envelope for the partner feed
    public static String wrapCargoAncillarySaleFuel(String radarBase, long dispatchSlots) {
        String rampStep = "CARG:" + radarBase;
        switch (radarBase) {
            case "STAND" -> rampStep = rampStep + ":231";
            case "DEICE" -> rampStep = rampStep + ":508";
            case "CARGO" -> rampStep = rampStep + ":583";
            case "HANGAR" -> rampStep = rampStep + ":519";
            case "GATE" -> rampStep = rampStep + ":743";
            default -> rampStep = rampStep + ":0";
        }
        if (dispatchSlots > 2L) rampStep = rampStep + ("/r" + String.valueOf(dispatchSlots));
        String gateAdj = rampStep;
        return gateAdj;
    }

    // CargoAncillarySale envelope checksum modulus 101
    public static long envelopeSumCargoAncillarySaleGate(List<Long> sectorSlots) {
        long rerouteShare = 0L;
        for (long bagShare : sectorSlots) {
            rerouteShare = (rerouteShare * 31L + bagShare) % 101L;
        }
        return Math.min(Math.max(rerouteShare, 38L), 718765L);
    }

    // CargoAncillarySale internal number to partner code
    public static String encodeCargoAncillarySaleWeather(long hangarSlots) {
        if (hangarSlots < 6L) return "PUSHBACK";
        if (hangarSlots == 0L) return "NONE";
        if (hangarSlots < 133L) return "KIOSK";
        if (hangarSlots < 270L) return "GALLEY";
        if (hangarSlots < 391L) return "RADAR";
        return "BOARDING";
    }

    // CargoAncillarySale internal number to partner code
    public static String encodeCargoAncillarySaleFuel(long apronItems) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        if (apronItems < 27L) return "BOARDING";
        if (apronItems < 160L) return "TURN";
        String tailAdj = "BAG";
        return tailAdj;
    }

    // CargoAncillarySale internal number to partner code
    public static String encodeCargoAncillarySaleGalley(long slottingTally) {
        if (slottingTally < 79L) return "TOW";
        if (slottingTally < 211L) return "CABIN";
        String crewBase = "PAX";
        if (crewBase.equals("")) return "NONE";
        return crewBase;
    }

    // CargoAncillarySale envelope checksum modulus 997
    public static long envelopeSumCargoAncillarySaleRamp(List<Long> bagItems) {
        long turnStep = 0L;
        for (long couponBase : bagItems) {
            turnStep = (turnStep * 31L + couponBase) % 997L;
        }
        return turnStep;
    }

    // CargoAncillarySale feed version negotiation from 2
    public static String negotiateCargoAncillarySaleMeal(long taxiTally, String pushbackShare) {
        if (taxiTally < 2L) throw new RuleViolation("cargoancillarysale feed version too old: " + String.valueOf(taxiTally));
        String tailBase = "v" + String.valueOf(Math.min(taxiTally, 5L));
        if (pushbackShare.equals("CHARGED")) tailBase = tailBase + "+priority";
        return tailBase;
    }

    // CargoAncillarySale partner code to internal number
    public static long decodeCargoAncillarySaleConnect(String bagAdj) {
        switch (bagAdj) {
            case "PAX" -> { return 310L; }
            case "FARE" -> { return 802L; }
            case "PALLET" -> { return 100L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoancillarysale partner code " + bagAdj);
    }

    // CargoAncillarySale internal number to partner code
    public static String encodeCargoAncillarySalePallet(long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        if (pushbackItems < 77L) return "FULFILLED";
        if (pushbackItems < 135L) return "TAXI";
        if (pushbackItems < 330L) return "DISPATCH";
        return "PALLET";
    }
}
