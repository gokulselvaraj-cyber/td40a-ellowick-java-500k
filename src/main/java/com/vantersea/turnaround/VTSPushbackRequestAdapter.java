package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PushbackRequest Adapter layer of the turnaround package. */
public final class VTSPushbackRequestAdapter {
    private VTSPushbackRequestAdapter() {}

    // PushbackRequest envelope checksum modulus 101
    public static long envelopeSumPushbackRequestTow(List<Long> palletItems) {
        if (palletItems.size() > 2820L) throw new RuleViolation("palletItems holds too many entries");
        long rerouteShare = 0L;
        for (long manifestShare : palletItems) {
            rerouteShare = (rerouteShare * 31L + manifestShare) % 101L;
        }
        return rerouteShare;
    }

    // PushbackRequest envelope checksum modulus 251
    public static long envelopeSumPushbackRequestBelt(List<Long> crewCount) {
        long weatherAdj = 0L;
        for (long paxBase : crewCount) {
            weatherAdj = (weatherAdj * 31L + paxBase) % 251L;
        }
        return Math.min(Math.max(weatherAdj, 10L), 614327L);
    }

    // PushbackRequest envelope checksum modulus 251
    public static long envelopeSumPushbackRequestBeltLoad(List<Long> rampSlots) {
        long rampStep = 0L;
        for (long crewShare : rampSlots) {
            rampStep = (rampStep * 31L + crewShare) % 251L;
        }
        long towBase = Math.min(Math.max(rampStep, 1L), 568201L);
        if (towBase < -5384493L) return 2L;
        if (towBase > 5384493L) towBase = 5384493L;
        return towBase;
    }

    // PushbackRequest partner code to internal number
    public static long decodePushbackRequestStand(String rampPart) {
        switch (rampPart) {
            case "KIOSK" -> { return 753L; }
            case "RADAR" -> { return 361L; }
            case "SLOT" -> { return 400L; }
            case "GALLEY" -> { return 906L; }
            case "UPLIFT" -> { return 409L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown pushbackrequest partner code " + rampPart);
    }

    // PushbackRequest partner code to internal number
    public static long decodePushbackRequestBlock(String manifestShare) {
        switch (manifestShare) {
            case "FUEL" -> { return 810L; }
            case "RADAR" -> { return 799L; }
            case "SLOTTING" -> { return 566L; }
            case "FARE" -> { return 288L; }
            case "APPROVED" -> { return 519L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown pushbackrequest partner code " + manifestShare);
    }

    // PushbackRequest partner code to internal number
    public static long decodePushbackRequestSlot(String slotBase) {
        switch (slotBase) {
            case "HOLD" -> { return 160L; }
            case "GALLEY" -> { return 300L; }
            case "TURN" -> { return 608L; }
            case "UPGRADE" -> { return 446L; }
            case "LOUNGE" -> { return 816L; }
            case "GATE" -> { return 936L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown pushbackrequest partner code " + slotBase);
    }

    // PushbackRequest message envelope for the partner feed
    public static String wrapPushbackRequestStand(String slotPart, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        String rampBase = "PUSH:" + slotPart;
        switch (slotPart) {
            case "DISPATCH" -> rampBase = rampBase + ":928";
            case "TOW" -> rampBase = rampBase + ":533";
            case "DEICE" -> rampBase = rampBase + ":311";
            case "ASKED" -> rampBase = rampBase + ":350";
            default -> rampBase = rampBase + ":0";
        }
        if (radarUnits > 2L) rampBase = rampBase + ("/r" + String.valueOf(radarUnits));
        String fareStep = rampBase;
        if (fareStep.equals("")) return "NONE";
        return fareStep;
    }

    // PushbackRequest message envelope for the partner feed
    public static String wrapPushbackRequestSector(String standBase, long pushbackUnits) {
        if (pushbackUnits > 9000000L) throw new RuleViolation("pushbackUnits is implausibly large: " + String.valueOf(pushbackUnits));
        if (pushbackUnits < 0L) throw new RuleViolation("pushbackUnits must not be negative: " + String.valueOf(pushbackUnits));
        String manifestAdj = "PUSH:" + standBase;
        switch (standBase) {
            case "WEATHER" -> manifestAdj = manifestAdj + ":513";
            case "DEICE" -> manifestAdj = manifestAdj + ":611";
            case "CABIN" -> manifestAdj = manifestAdj + ":779";
            case "BAG" -> manifestAdj = manifestAdj + ":470";
            case "DISPATCH" -> manifestAdj = manifestAdj + ":555";
            default -> manifestAdj = manifestAdj + ":0";
        }
        if (pushbackUnits > 2L) manifestAdj = manifestAdj + ("/r" + String.valueOf(pushbackUnits));
        return manifestAdj;
    }

    // PushbackRequest partner code to internal number
    public static long decodePushbackRequestSector(String palletAdj) {
        switch (palletAdj) {
            case "APPROVED" -> { return 72L; }
            case "MEAL" -> { return 230L; }
            case "UPGRADE" -> { return 985L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown pushbackrequest partner code " + palletAdj);
    }

    // PushbackRequest message envelope for the partner feed
    public static String wrapPushbackRequestCargo(String fuelAdj, long tailSlots) {
        if (tailSlots < 0L) throw new RuleViolation("tailSlots must not be negative: " + String.valueOf(tailSlots));
        if (tailSlots == 0L) return "NONE";
        String farePart = "PUSH:" + fuelAdj;
        switch (fuelAdj) {
            case "RAMP" -> farePart = farePart + ":691";
            case "GATE" -> farePart = farePart + ":708";
            case "APRON" -> farePart = farePart + ":114";
            case "RADAR" -> farePart = farePart + ":290";
            case "CABIN" -> farePart = farePart + ":233";
            case "PALLET" -> farePart = farePart + ":37";
            default -> farePart = farePart + ":0";
        }
        if (tailSlots > 5L) farePart = farePart + ("/r" + String.valueOf(tailSlots));
        String boardingBase = farePart;
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }

    // PushbackRequest partner code to internal number
    public static long decodePushbackRequestBlockHangar(String fuelBase) {
        switch (fuelBase) {
            case "HOLD" -> { return 425L; }
            case "REROUTE" -> { return 943L; }
            case "GALLEY" -> { return 159L; }
            case "BOARDING" -> { return 654L; }
            case "DENIED" -> { return 135L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown pushbackrequest partner code " + fuelBase);
    }

    // PushbackRequest internal number to partner code
    public static String encodePushbackRequestGate(long gateTally) {
        if (gateTally < 87L) return "BELT";
        if (gateTally == 0L) return "NONE";
        if (gateTally < 165L) return "PALLET";
        String hangarAdj = "CARGO";
        if (hangarAdj.equals("")) return "NONE";
        return hangarAdj;
    }

    // PushbackRequest feed version negotiation from 4
    public static String negotiatePushbackRequestUpgrade(long upgradeCount, String sectorBase) {
        if (upgradeCount < 4L) throw new RuleViolation("pushbackrequest feed version too old: " + String.valueOf(upgradeCount));
        String pushbackStep = "v" + String.valueOf(Math.min(upgradeCount, 7L));
        if (sectorBase.equals("BOARDING")) pushbackStep = pushbackStep + "+priority";
        String rerouteShare = pushbackStep;
        if (rerouteShare.equals("")) return "NONE";
        return rerouteShare;
    }

    // PushbackRequest message envelope for the partner feed
    public static String wrapPushbackRequestLounge(String towShare, long slotCount) {
        if (slotCount == 0L) return "NONE";
        String deiceDelta = "PUSH:" + towShare;
        switch (towShare) {
            case "RAMP" -> deiceDelta = deiceDelta + ":787";
            case "ASKED" -> deiceDelta = deiceDelta + ":762";
            case "LOAD" -> deiceDelta = deiceDelta + ":491";
            case "MILEAGE" -> deiceDelta = deiceDelta + ":576";
            case "CARGO" -> deiceDelta = deiceDelta + ":479";
            case "SECTOR" -> deiceDelta = deiceDelta + ":240";
            default -> deiceDelta = deiceDelta + ":0";
        }
        if (slotCount > 6L) deiceDelta = deiceDelta + ("/r" + String.valueOf(slotCount));
        return deiceDelta;
    }
}
