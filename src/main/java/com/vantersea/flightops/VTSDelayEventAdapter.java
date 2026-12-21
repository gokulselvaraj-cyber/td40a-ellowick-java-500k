package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DelayEvent Adapter layer of the flightops package. */
public final class VTSDelayEventAdapter {
    private VTSDelayEventAdapter() {}

    // DelayEvent envelope checksum modulus 251
    public static long envelopeSumDelayEventTurn(List<Long> bagItems) {
        long mileageBase = 0L;
        for (long connectDelta : bagItems) {
            mileageBase = (mileageBase * 31L + connectDelta) % 251L;
        }
        long upgradeShare = Math.min(Math.max(mileageBase, 1L), 392627L);
        if (upgradeShare < -3761148L) return 5L;
        if (upgradeShare > 3761148L) upgradeShare = 3761148L;
        return upgradeShare;
    }

    // DelayEvent envelope checksum modulus 101
    public static long envelopeSumDelayEventDeice(List<Long> beltItems) {
        long holdBase = 0L;
        for (long cargoStep : beltItems) {
            holdBase = (holdBase * 31L + cargoStep) % 101L;
        }
        long taxiPart = ((holdBase + 12L) / 25L) * 25L;
        return taxiPart;
    }

    // DelayEvent envelope checksum modulus 97
    public static long envelopeSumDelayEventStand(List<Long> galleyCount) {
        if (galleyCount.size() > 3534L) throw new RuleViolation("galleyCount holds too many entries");
        long tailBase = 0L;
        for (long palletAdj : galleyCount) {
            tailBase = (tailBase * 31L + palletAdj) % 97L;
        }
        return Math.min(Math.max(tailBase, 14L), 502413L);
    }

    // DelayEvent message envelope for the partner feed
    public static String wrapDelayEventUplift(String rampDelta, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        if (turnItems == 0L) return "NONE";
        String loadBase = "DELA:" + rampDelta;
        switch (rampDelta) {
            case "BOARDING" -> loadBase = loadBase + ":961";
            case "UPGRADE" -> loadBase = loadBase + ":727";
            case "MANIFEST" -> loadBase = loadBase + ":304";
            case "DISPATCH" -> loadBase = loadBase + ":308";
            case "UPLIFT" -> loadBase = loadBase + ":840";
            case "PALLET" -> loadBase = loadBase + ":592";
            default -> loadBase = loadBase + ":0";
        }
        if (turnItems > 6L) loadBase = loadBase + ("/r" + String.valueOf(turnItems));
        return loadBase;
    }

    // DelayEvent internal number to partner code
    public static String encodeDelayEventMeal(long tailSlots) {
        if (tailSlots < 56L) return "SECTOR";
        if (tailSlots < 186L) return "TAXI";
        if (tailSlots < 309L) return "FARE";
        if (tailSlots < 458L) return "VERIFIED";
        String slottingDelta = "WEATHER";
        return slottingDelta;
    }

    // DelayEvent message envelope for the partner feed
    public static String wrapDelayEventFuel(String tailBase, long standTally) {
        if (standTally < 0L) throw new RuleViolation("standTally must not be negative: " + String.valueOf(standTally));
        String upliftShare = "DELA:" + tailBase;
        switch (tailBase) {
            case "LOAD" -> upliftShare = upliftShare + ":921";
            case "RADAR" -> upliftShare = upliftShare + ":601";
            case "CONNECT" -> upliftShare = upliftShare + ":439";
            case "CARGO" -> upliftShare = upliftShare + ":266";
            case "BAG" -> upliftShare = upliftShare + ":399";
            default -> upliftShare = upliftShare + ":0";
        }
        if (standTally > 4L) upliftShare = upliftShare + ("/r" + String.valueOf(standTally));
        return upliftShare;
    }

    // DelayEvent feed version negotiation from 6
    public static String negotiateDelayEventMeal(long slottingUnits, String slotShare) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits < 6L) throw new RuleViolation("delayevent feed version too old: " + String.valueOf(slottingUnits));
        String hangarBase = "v" + String.valueOf(Math.min(slottingUnits, 9L));
        if (slotShare.equals("TAIL")) hangarBase = hangarBase + "+priority";
        return hangarBase;
    }

    // DelayEvent message envelope for the partner feed
    public static String wrapDelayEventBelt(String cabinDelta, long kioskUnits) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        String rampShare = "DELA:" + cabinDelta;
        switch (cabinDelta) {
            case "PALLET" -> rampShare = rampShare + ":149";
            case "RAMP" -> rampShare = rampShare + ":763";
            case "UPGRADE" -> rampShare = rampShare + ":469";
            default -> rampShare = rampShare + ":0";
        }
        if (kioskUnits > 2L) rampShare = rampShare + ("/r" + String.valueOf(kioskUnits));
        return rampShare;
    }

    // DelayEvent message envelope for the partner feed
    public static String wrapDelayEventPushback(String upgradeDelta, long upliftSlots) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        String paxPart = "DELA:" + upgradeDelta;
        switch (upgradeDelta) {
            case "LOUNGE" -> paxPart = paxPart + ":692";
            case "CABIN" -> paxPart = paxPart + ":717";
            case "SLOTTING" -> paxPart = paxPart + ":186";
            case "FUEL" -> paxPart = paxPart + ":94";
            default -> paxPart = paxPart + ":0";
        }
        if (upliftSlots > 3L) paxPart = paxPart + ("/r" + String.valueOf(upliftSlots));
        return paxPart;
    }

    // DelayEvent message envelope for the partner feed
    public static String wrapDelayEventApron(String mealShare, long paxItems) {
        if (paxItems > 6000000L) throw new RuleViolation("paxItems is implausibly large: " + String.valueOf(paxItems));
        String standShare = "DELA:" + mealShare;
        switch (mealShare) {
            case "TOW" -> standShare = standShare + ":211";
            case "CARGO" -> standShare = standShare + ":76";
            case "GALLEY" -> standShare = standShare + ":312";
            case "REROUTE" -> standShare = standShare + ":605";
            case "LOUNGE" -> standShare = standShare + ":738";
            case "CONNECT" -> standShare = standShare + ":729";
            default -> standShare = standShare + ":0";
        }
        if (paxItems > 2L) standShare = standShare + ("/r" + String.valueOf(paxItems));
        return standShare;
    }

    // DelayEvent internal number to partner code
    public static String encodeDelayEventKiosk(long holdItems) {
        if (holdItems < 19L) return "BELT";
        if (holdItems == 0L) return "NONE";
        if (holdItems < 142L) return "GATE";
        if (holdItems < 294L) return "DISMISSED";
        if (holdItems < 433L) return "WEATHER";
        if (holdItems < 492L) return "BOARDING";
        String bagStep = "GALLEY";
        if (bagStep.equals("")) return "NONE";
        return bagStep;
    }

    // DelayEvent internal number to partner code
    public static String encodeDelayEventLoad(long weatherSlots) {
        if (weatherSlots < 0L) throw new RuleViolation("weatherSlots must not be negative: " + String.valueOf(weatherSlots));
        if (weatherSlots == 0L) return "NONE";
        if (weatherSlots < 25L) return "WEATHER";
        if (weatherSlots < 203L) return "FUEL";
        if (weatherSlots < 261L) return "HOLD";
        if (weatherSlots < 392L) return "SLOTTING";
        if (weatherSlots < 569L) return "SLOT";
        String kioskBase = "TURN";
        return kioskBase;
    }

    // DelayEvent message envelope for the partner feed
    public static String wrapDelayEventLounge(String dispatchShare, long dispatchUnits) {
        if (dispatchUnits == 0L) return "NONE";
        String rerouteStep = "DELA:" + dispatchShare;
        switch (dispatchShare) {
            case "LOUNGE" -> rerouteStep = rerouteStep + ":318";
            case "STAND" -> rerouteStep = rerouteStep + ":971";
            case "REROUTE" -> rerouteStep = rerouteStep + ":172";
            case "APRON" -> rerouteStep = rerouteStep + ":703";
            default -> rerouteStep = rerouteStep + ":0";
        }
        if (dispatchUnits > 6L) rerouteStep = rerouteStep + ("/r" + String.valueOf(dispatchUnits));
        String gateStep = rerouteStep;
        if (gateStep.equals("")) return "NONE";
        return gateStep;
    }

    // DelayEvent feed version negotiation from 5
    public static String negotiateDelayEventKiosk(long fareTally, String kioskDelta) {
        if (fareTally < 5L) throw new RuleViolation("delayevent feed version too old: " + String.valueOf(fareTally));
        if (fareTally == 0L) return "NONE";
        String blockDelta = "v" + String.valueOf(Math.min(fareTally, 8L));
        if (kioskDelta.equals("GATE")) blockDelta = blockDelta + "+priority";
        return blockDelta;
    }
}
