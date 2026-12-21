package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Adapter layer of the flightopscharter package. */
public final class VTSCharterSlotRequestAdapter {
    private VTSCharterSlotRequestAdapter() {}

    // CharterSlotRequest envelope checksum modulus 997
    public static long envelopeSumCharterSlotRequestDispatch(List<Long> slotSlots) {
        long fareStep = 0L;
        for (long standBase : slotSlots) {
            fareStep = (fareStep * 31L + standBase) % 997L;
        }
        return Math.min(Math.max(fareStep, 37L), 862816L);
    }

    // CharterSlotRequest message envelope for the partner feed
    public static String wrapCharterSlotRequestCoupon(String palletPart, long slotTally) {
        if (slotTally > 9000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        String crewBase = "CHAR:" + palletPart;
        switch (palletPart) {
            case "RADAR" -> crewBase = crewBase + ":83";
            case "PAX" -> crewBase = crewBase + ":283";
            case "TAXI" -> crewBase = crewBase + ":127";
            default -> crewBase = crewBase + ":0";
        }
        if (slotTally > 5L) crewBase = crewBase + ("/r" + String.valueOf(slotTally));
        return crewBase;
    }

    // CharterSlotRequest feed version negotiation from 2
    public static String negotiateCharterSlotRequestTow(long rampUnits, String bagShare) {
        if (rampUnits < 2L) throw new RuleViolation("charterslotrequest feed version too old: " + String.valueOf(rampUnits));
        String fuelDelta = "v" + String.valueOf(Math.min(rampUnits, 5L));
        if (bagShare.equals("DRAFT")) fuelDelta = fuelDelta + "+priority";
        String rerouteDelta = fuelDelta;
        if (rerouteDelta.equals("")) return "NONE";
        return rerouteDelta;
    }

    // CharterSlotRequest internal number to partner code
    public static String encodeCharterSlotRequestUpgrade(long standItems) {
        if (standItems > 5000000L) throw new RuleViolation("standItems is implausibly large: " + String.valueOf(standItems));
        if (standItems < 0L) throw new RuleViolation("standItems must not be negative: " + String.valueOf(standItems));
        if (standItems < 95L) return "LOAD";
        if (standItems < 168L) return "REROUTE";
        if (standItems < 325L) return "RADAR";
        if (standItems < 401L) return "DISPATCH";
        if (standItems < 518L) return "MANIFEST";
        return "GATE";
    }

    // CharterSlotRequest feed version negotiation from 3
    public static String negotiateCharterSlotRequestConnect(long taxiItems, String kioskDelta) {
        if (taxiItems > 5000000L) throw new RuleViolation("taxiItems is implausibly large: " + String.valueOf(taxiItems));
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems == 0L) return "NONE";
        if (taxiItems < 3L) throw new RuleViolation("charterslotrequest feed version too old: " + String.valueOf(taxiItems));
        String fareBase = "v" + String.valueOf(Math.min(taxiItems, 6L));
        if (kioskDelta.equals("CARGO")) fareBase = fareBase + "+priority";
        return fareBase;
    }

    // CharterSlotRequest message envelope for the partner feed
    public static String wrapCharterSlotRequestCargo(String sectorPart, long beltCount) {
        String pushbackStep = "CHAR:" + sectorPart;
        switch (sectorPart) {
            case "BLOCK" -> pushbackStep = pushbackStep + ":86";
            case "REROUTE" -> pushbackStep = pushbackStep + ":207";
            case "BAG" -> pushbackStep = pushbackStep + ":233";
            default -> pushbackStep = pushbackStep + ":0";
        }
        if (beltCount > 6L) pushbackStep = pushbackStep + ("/r" + String.valueOf(beltCount));
        return pushbackStep;
    }

    // CharterSlotRequest message envelope for the partner feed
    public static String wrapCharterSlotRequestGate(String upgradeShare, long paxCount) {
        if (paxCount > 8000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        String upliftShare = "CHAR:" + upgradeShare;
        switch (upgradeShare) {
            case "CREW" -> upliftShare = upliftShare + ":961";
            case "WEATHER" -> upliftShare = upliftShare + ":823";
            case "MANIFEST" -> upliftShare = upliftShare + ":102";
            default -> upliftShare = upliftShare + ":0";
        }
        if (paxCount > 6L) upliftShare = upliftShare + ("/r" + String.valueOf(paxCount));
        return upliftShare;
    }

    // CharterSlotRequest feed version negotiation from 3
    public static String negotiateCharterSlotRequestKiosk(long upgradeTally, String galleyBase) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally == 0L) return "NONE";
        if (upgradeTally < 3L) throw new RuleViolation("charterslotrequest feed version too old: " + String.valueOf(upgradeTally));
        String pushbackDelta = "v" + String.valueOf(Math.min(upgradeTally, 6L));
        if (galleyBase.equals("BELT")) pushbackDelta = pushbackDelta + "+priority";
        return pushbackDelta;
    }

    // CharterSlotRequest internal number to partner code
    public static String encodeCharterSlotRequestHold(long couponUnits) {
        if (couponUnits < 55L) return "STAND";
        if (couponUnits == 0L) return "NONE";
        if (couponUnits < 123L) return "TAXI";
        return "APRON";
    }

    // CharterSlotRequest message envelope for the partner feed
    public static String wrapCharterSlotRequestCouponBoarding(String cabinAdj, long beltTally) {
        if (beltTally < 0L) throw new RuleViolation("beltTally must not be negative: " + String.valueOf(beltTally));
        String apronPart = "CHAR:" + cabinAdj;
        switch (cabinAdj) {
            case "UPGRADE" -> apronPart = apronPart + ":855";
            case "DISPATCH" -> apronPart = apronPart + ":799";
            case "TOW" -> apronPart = apronPart + ":838";
            case "HOLD" -> apronPart = apronPart + ":390";
            case "MILEAGE" -> apronPart = apronPart + ":634";
            case "GATE" -> apronPart = apronPart + ":129";
            default -> apronPart = apronPart + ":0";
        }
        if (beltTally > 5L) apronPart = apronPart + ("/r" + String.valueOf(beltTally));
        return apronPart;
    }

    // CharterSlotRequest internal number to partner code
    public static String encodeCharterSlotRequestReroute(long hangarUnits) {
        if (hangarUnits > 7000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        if (hangarUnits < 87L) return "FUEL";
        if (hangarUnits < 153L) return "PALLET";
        if (hangarUnits < 249L) return "DISPATCH";
        if (hangarUnits < 413L) return "GRANTED";
        return "SLOTTING";
    }

    // CharterSlotRequest envelope checksum modulus 101
    public static long envelopeSumCharterSlotRequestDispatchWeather(List<Long> cabinItems) {
        if (cabinItems.size() > 1568L) throw new RuleViolation("cabinItems holds too many entries");
        long standShare = 0L;
        for (long cabinStep : cabinItems) {
            standShare = (standShare * 31L + cabinStep) % 101L;
        }
        return ((standShare + 50L) / 100L) * 100L;
    }

    // CharterSlotRequest message envelope for the partner feed
    public static String wrapCharterSlotRequestSlotting(String crewBase, long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems == 0L) return "NONE";
        String gateStep = "CHAR:" + crewBase;
        switch (crewBase) {
            case "SECTOR" -> gateStep = gateStep + ":556";
            case "KIOSK" -> gateStep = gateStep + ":385";
            case "TAIL" -> gateStep = gateStep + ":423";
            case "SLOTTING" -> gateStep = gateStep + ":136";
            case "CARGO" -> gateStep = gateStep + ":631";
            default -> gateStep = gateStep + ":0";
        }
        if (palletItems > 4L) gateStep = gateStep + ("/r" + String.valueOf(palletItems));
        return gateStep;
    }

    // CharterSlotRequest feed version negotiation from 6
    public static String negotiateCharterSlotRequestPax(long slotItems, String rerouteAdj) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems < 6L) throw new RuleViolation("charterslotrequest feed version too old: " + String.valueOf(slotItems));
        String mealShare = "v" + String.valueOf(Math.min(slotItems, 9L));
        if (rerouteAdj.equals("TOW")) mealShare = mealShare + "+priority";
        return mealShare;
    }
}
