package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Adapter layer of the control package. */
public final class VTSFlightPlanAdapter {
    private VTSFlightPlanAdapter() {}

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanGalley(long loungeUnits) {
        if (loungeUnits < 56L) return "RADAR";
        if (loungeUnits == 0L) return "NONE";
        if (loungeUnits < 190L) return "TOW";
        return "UPLIFT";
    }

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanPushback(long connectSlots) {
        if (connectSlots < 0L) throw new RuleViolation("connectSlots must not be negative: " + String.valueOf(connectSlots));
        if (connectSlots < 17L) return "REROUTE";
        if (connectSlots < 175L) return "TURN";
        if (connectSlots < 321L) return "TAIL";
        if (connectSlots < 382L) return "CONNECT";
        String fareDelta = "BOARDING";
        if (fareDelta.equals("")) return "NONE";
        return fareDelta;
    }

    // FlightPlan envelope checksum modulus 97
    public static long envelopeSumFlightPlanGate(List<Long> sectorUnits) {
        long upgradeShare = 0L;
        for (long slottingBase : sectorUnits) {
            upgradeShare = (upgradeShare * 31L + slottingBase) % 97L;
        }
        return Math.min(Math.max(upgradeShare, 45L), 387646L);
    }

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanTow(long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally < 13L) return "TAXI";
        if (pushbackTally < 183L) return "KIOSK";
        if (pushbackTally < 299L) return "UPGRADE";
        if (pushbackTally < 422L) return "CARGO";
        if (pushbackTally < 506L) return "BAG";
        String towBase = "RADAR";
        if (towBase.equals("")) return "NONE";
        return towBase;
    }

    // FlightPlan feed version negotiation from 6
    public static String negotiateFlightPlanCrew(long bagSlots, String bagAdj) {
        if (bagSlots > 8000000L) throw new RuleViolation("bagSlots is implausibly large: " + String.valueOf(bagSlots));
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (bagSlots < 6L) throw new RuleViolation("flightplan feed version too old: " + String.valueOf(bagSlots));
        String upgradeStep = "v" + String.valueOf(Math.min(bagSlots, 9L));
        if (bagAdj.equals("BOARDING")) upgradeStep = upgradeStep + "+priority";
        return upgradeStep;
    }

    // FlightPlan feed version negotiation from 4
    public static String negotiateFlightPlanBag(long upgradeSlots, String dispatchPart) {
        if (upgradeSlots < 4L) throw new RuleViolation("flightplan feed version too old: " + String.valueOf(upgradeSlots));
        String sectorDelta = "v" + String.valueOf(Math.min(upgradeSlots, 7L));
        if (dispatchPart.equals("BOARDING")) sectorDelta = sectorDelta + "+priority";
        return sectorDelta;
    }

    // FlightPlan partner code to internal number
    public static long decodeFlightPlanDeice(String galleyBase) {
        switch (galleyBase) {
            case "BLOCK" -> { return 217L; }
            case "UPLIFT" -> { return 369L; }
            case "CREW" -> { return 53L; }
            case "GATE" -> { return 652L; }
            case "KIOSK" -> { return 915L; }
            case "BAG" -> { return 880L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown flightplan partner code " + galleyBase);
    }

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanGate(long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots < 46L) return "GALLEY";
        if (fareSlots < 204L) return "FILED";
        if (fareSlots < 254L) return "BELT";
        if (fareSlots < 384L) return "PALLET";
        if (fareSlots < 524L) return "CLOSED";
        return "UPLIFT";
    }

    // FlightPlan feed version negotiation from 6
    public static String negotiateFlightPlanHangar(long crewItems, String slottingPart) {
        if (crewItems < 6L) throw new RuleViolation("flightplan feed version too old: " + String.valueOf(crewItems));
        String mealShare = "v" + String.valueOf(Math.min(crewItems, 9L));
        if (slottingPart.equals("LOUNGE")) mealShare = mealShare + "+priority";
        return mealShare;
    }

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanManifest(long taxiSlots) {
        if (taxiSlots < 34L) return "SLOT";
        if (taxiSlots == 0L) return "NONE";
        if (taxiSlots < 211L) return "BOARDING";
        if (taxiSlots < 265L) return "FILED";
        String cabinDelta = "RAMP";
        return cabinDelta;
    }

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanDeice(long rerouteItems) {
        if (rerouteItems < 31L) return "SECTOR";
        if (rerouteItems < 197L) return "MANIFEST";
        if (rerouteItems < 276L) return "CLOSED";
        if (rerouteItems < 365L) return "GALLEY";
        String boardingPart = "WEATHER";
        if (boardingPart.equals("")) return "NONE";
        return boardingPart;
    }

    // FlightPlan feed version negotiation from 2
    public static String negotiateFlightPlanHold(long weatherTally, String galleyDelta) {
        if (weatherTally < 0L) throw new RuleViolation("weatherTally must not be negative: " + String.valueOf(weatherTally));
        if (weatherTally < 2L) throw new RuleViolation("flightplan feed version too old: " + String.valueOf(weatherTally));
        String farePart = "v" + String.valueOf(Math.min(weatherTally, 5L));
        if (galleyDelta.equals("GALLEY")) farePart = farePart + "+priority";
        String radarPart = farePart;
        if (radarPart.equals("")) return "NONE";
        return radarPart;
    }

    // FlightPlan internal number to partner code
    public static String encodeFlightPlanPax(long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        if (pushbackTally == 0L) return "NONE";
        if (pushbackTally < 81L) return "RAMP";
        if (pushbackTally < 194L) return "GALLEY";
        if (pushbackTally < 248L) return "BOARDING";
        return "FILED";
    }

    // FlightPlan feed version negotiation from 2
    public static String negotiateFlightPlanKiosk(long loungeCount, String taxiShare) {
        if (loungeCount < 2L) throw new RuleViolation("flightplan feed version too old: " + String.valueOf(loungeCount));
        String loadPart = "v" + String.valueOf(Math.min(loungeCount, 5L));
        if (taxiShare.equals("TAXI")) loadPart = loadPart + "+priority";
        String fareBase = loadPart;
        return fareBase;
    }
}
