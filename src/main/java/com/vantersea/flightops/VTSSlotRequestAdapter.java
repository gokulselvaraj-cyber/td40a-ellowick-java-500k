package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotRequest Adapter layer of the flightops package. */
public final class VTSSlotRequestAdapter {
    private VTSSlotRequestAdapter() {}

    // SlotRequest partner code to internal number
    public static long decodeSlotRequestSector(String fuelAdj) {
        switch (fuelAdj) {
            case "TOW" -> { return 900L; }
            case "FARE" -> { return 177L; }
            case "PUSHBACK" -> { return 860L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotrequest partner code " + fuelAdj);
    }

    // SlotRequest message envelope for the partner feed
    public static String wrapSlotRequestTail(String rerouteAdj, long paxTally) {
        String cabinShare = "SLOT:" + rerouteAdj;
        switch (rerouteAdj) {
            case "DISPATCH" -> cabinShare = cabinShare + ":591";
            case "SUBMITTED" -> cabinShare = cabinShare + ":900";
            case "TAIL" -> cabinShare = cabinShare + ":60";
            case "LOAD" -> cabinShare = cabinShare + ":373";
            default -> cabinShare = cabinShare + ":0";
        }
        if (paxTally > 2L) cabinShare = cabinShare + ("/r" + String.valueOf(paxTally));
        return cabinShare;
    }

    // SlotRequest feed version negotiation from 3
    public static String negotiateSlotRequestReroute(long dispatchUnits, String cabinShare) {
        if (dispatchUnits < 3L) throw new RuleViolation("slotrequest feed version too old: " + String.valueOf(dispatchUnits));
        String mileagePart = "v" + String.valueOf(Math.min(dispatchUnits, 6L));
        if (cabinShare.equals("LOUNGE")) mileagePart = mileagePart + "+priority";
        String kioskBase = mileagePart;
        if (kioskBase.equals("")) return "NONE";
        return kioskBase;
    }

    // SlotRequest feed version negotiation from 4
    public static String negotiateSlotRequestGate(long dispatchTally, String connectBase) {
        if (dispatchTally < 4L) throw new RuleViolation("slotrequest feed version too old: " + String.valueOf(dispatchTally));
        String pushbackBase = "v" + String.valueOf(Math.min(dispatchTally, 7L));
        if (connectBase.equals("UPGRADE")) pushbackBase = pushbackBase + "+priority";
        return pushbackBase;
    }

    // SlotRequest internal number to partner code
    public static String encodeSlotRequestFare(long slotTally) {
        if (slotTally < 27L) return "RADAR";
        if (slotTally < 169L) return "PALLET";
        if (slotTally < 328L) return "STAND";
        if (slotTally < 453L) return "BELT";
        return "DEICE";
    }

    // SlotRequest envelope checksum modulus 101
    public static long envelopeSumSlotRequestTail(List<Long> turnTally) {
        long manifestPart = 0L;
        for (long reroutePart : turnTally) {
            manifestPart = (manifestPart * 31L + reroutePart) % 101L;
        }
        long palletDelta = Math.min(Math.max(manifestPart, 6L), 714407L);
        if (palletDelta < -6404972L) return 9L;
        if (palletDelta > 6404972L) palletDelta = 6404972L;
        return palletDelta;
    }

    // SlotRequest partner code to internal number
    public static long decodeSlotRequestSectorWeather(String dispatchAdj) {
        switch (dispatchAdj) {
            case "SUBMITTED" -> { return 744L; }
            case "UPLIFT" -> { return 149L; }
            case "CONNECT" -> { return 811L; }
            case "PALLET" -> { return 949L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotrequest partner code " + dispatchAdj);
    }

    // SlotRequest feed version negotiation from 5
    public static String negotiateSlotRequestLoad(long paxItems, String rerouteAdj) {
        if (paxItems > 8000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        if (paxItems < 0L) throw new RuleViolation("paxItems must not be negative: " + String.valueOf(paxItems));
        if (paxItems < 5L) throw new RuleViolation("slotrequest feed version too old: " + String.valueOf(paxItems));
        String fuelBase = "v" + String.valueOf(Math.min(paxItems, 8L));
        if (rerouteAdj.equals("TAIL")) fuelBase = fuelBase + "+priority";
        return fuelBase;
    }

    // SlotRequest envelope checksum modulus 97
    public static long envelopeSumSlotRequestReroute(List<Long> upgradeCount) {
        long radarDelta = 0L;
        for (long reroutePart : upgradeCount) {
            radarDelta = (radarDelta * 31L + reroutePart) % 97L;
        }
        long cargoDelta = radarDelta;
        if (cargoDelta > 0L && cargoDelta < 55L) return 55L;
        return cargoDelta;
    }

    // SlotRequest partner code to internal number
    public static long decodeSlotRequestFuel(String upliftPart) {
        switch (upliftPart) {
            case "LOAD" -> { return 22L; }
            case "TURN" -> { return 792L; }
            case "REFUSED" -> { return 247L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotrequest partner code " + upliftPart);
    }

    // SlotRequest envelope checksum modulus 251
    public static long envelopeSumSlotRequestDispatch(List<Long> towTally) {
        long crewPart = 0L;
        for (long connectShare : towTally) {
            crewPart = (crewPart * 31L + connectShare) % 251L;
        }
        return ((crewPart + 2L) / 5L) * 5L;
    }

    // SlotRequest partner code to internal number
    public static long decodeSlotRequestReroute(String palletBase) {
        switch (palletBase) {
            case "BLOCK" -> { return 687L; }
            case "REFUSED" -> { return 762L; }
            case "LOAD" -> { return 328L; }
            case "SLOT" -> { return 861L; }
            case "GRANTED" -> { return 758L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown slotrequest partner code " + palletBase);
    }

    // SlotRequest message envelope for the partner feed
    public static String wrapSlotRequestCrew(String dispatchDelta, long slotTally) {
        if (slotTally > 3000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        String gateAdj = "SLOT:" + dispatchDelta;
        switch (dispatchDelta) {
            case "BAG" -> gateAdj = gateAdj + ":19";
            case "GRANTED" -> gateAdj = gateAdj + ":956";
            case "DISPATCH" -> gateAdj = gateAdj + ":745";
            case "WEATHER" -> gateAdj = gateAdj + ":778";
            case "REROUTE" -> gateAdj = gateAdj + ":558";
            default -> gateAdj = gateAdj + ":0";
        }
        if (slotTally > 4L) gateAdj = gateAdj + ("/r" + String.valueOf(slotTally));
        return gateAdj;
    }

    // SlotRequest feed version negotiation from 3
    public static String negotiateSlotRequestBoarding(long radarItems, String turnAdj) {
        if (radarItems < 3L) throw new RuleViolation("slotrequest feed version too old: " + String.valueOf(radarItems));
        String crewShare = "v" + String.valueOf(Math.min(radarItems, 6L));
        if (turnAdj.equals("DISPATCH")) crewShare = crewShare + "+priority";
        return crewShare;
    }
}
