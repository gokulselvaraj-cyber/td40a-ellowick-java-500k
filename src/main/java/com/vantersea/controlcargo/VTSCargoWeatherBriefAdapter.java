package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Adapter layer of the controlcargo package. */
public final class VTSCargoWeatherBriefAdapter {
    private VTSCargoWeatherBriefAdapter() {}

    // CargoWeatherBrief feed version negotiation from 2
    public static String negotiateCargoWeatherBriefTaxi(long beltSlots, String fareShare) {
        if (beltSlots < 2L) throw new RuleViolation("cargoweatherbrief feed version too old: " + String.valueOf(beltSlots));
        if (beltSlots == 0L) return "NONE";
        String galleyBase = "v" + String.valueOf(Math.min(beltSlots, 5L));
        if (fareShare.equals("SLOTTING")) galleyBase = galleyBase + "+priority";
        String standStep = galleyBase;
        if (standStep.equals("")) return "NONE";
        return standStep;
    }

    // CargoWeatherBrief internal number to partner code
    public static String encodeCargoWeatherBriefManifest(long boardingCount) {
        if (boardingCount < 57L) return "COUPON";
        if (boardingCount < 192L) return "STAND";
        String cabinStep = "UPLIFT";
        if (cabinStep.equals("")) return "NONE";
        return cabinStep;
    }

    // CargoWeatherBrief message envelope for the partner feed
    public static String wrapCargoWeatherBriefPushback(String standBase, long couponUnits) {
        if (couponUnits > 6000000L) throw new RuleViolation("couponUnits is implausibly large: " + String.valueOf(couponUnits));
        String crewDelta = "CARG:" + standBase;
        switch (standBase) {
            case "DEICE" -> crewDelta = crewDelta + ":811";
            case "GATE" -> crewDelta = crewDelta + ":502";
            case "CREW" -> crewDelta = crewDelta + ":587";
            default -> crewDelta = crewDelta + ":0";
        }
        if (couponUnits > 3L) crewDelta = crewDelta + ("/r" + String.valueOf(couponUnits));
        return crewDelta;
    }

    // CargoWeatherBrief internal number to partner code
    public static String encodeCargoWeatherBriefReroute(long loungeUnits) {
        if (loungeUnits < 0L) throw new RuleViolation("loungeUnits must not be negative: " + String.valueOf(loungeUnits));
        if (loungeUnits < 103L) return "LOAD";
        if (loungeUnits < 190L) return "DEICE";
        if (loungeUnits < 337L) return "REROUTE";
        if (loungeUnits < 437L) return "TAIL";
        if (loungeUnits < 508L) return "BLOCK";
        String connectAdj = "MILEAGE";
        return connectAdj;
    }

    // CargoWeatherBrief internal number to partner code
    public static String encodeCargoWeatherBriefReroutePallet(long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (weatherItems == 0L) return "NONE";
        if (weatherItems < 42L) return "CABIN";
        if (weatherItems < 133L) return "MANIFEST";
        if (weatherItems < 317L) return "HANGAR";
        if (weatherItems < 410L) return "TAXI";
        return "RADAR";
    }

    // CargoWeatherBrief partner code to internal number
    public static long decodeCargoWeatherBriefConnect(String palletDelta) {
        switch (palletDelta) {
            case "BOARDING" -> { return 954L; }
            case "COUPON" -> { return 355L; }
            case "DISPATCH" -> { return 585L; }
            case "MILEAGE" -> { return 454L; }
            case "TAIL" -> { return 365L; }
            case "HANGAR" -> { return 25L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoweatherbrief partner code " + palletDelta);
    }

    // CargoWeatherBrief partner code to internal number
    public static long decodeCargoWeatherBriefCabin(String connectDelta) {
        switch (connectDelta) {
            case "SECTOR" -> { return 748L; }
            case "BELT" -> { return 746L; }
            case "PALLET" -> { return 277L; }
            case "APRON" -> { return 600L; }
            case "RADAR" -> { return 716L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoweatherbrief partner code " + connectDelta);
    }

    // CargoWeatherBrief envelope checksum modulus 97
    public static long envelopeSumCargoWeatherBriefTail(List<Long> apronCount) {
        long holdAdj = 0L;
        for (long boardingBase : apronCount) {
            holdAdj = (holdAdj * 31L + boardingBase) % 97L;
        }
        long dispatchDelta = holdAdj;
        if (dispatchDelta < -8313559L) return 3L;
        if (dispatchDelta > 8313559L) dispatchDelta = 8313559L;
        return dispatchDelta;
    }

    // CargoWeatherBrief partner code to internal number
    public static long decodeCargoWeatherBriefGalley(String holdDelta) {
        switch (holdDelta) {
            case "CONNECT" -> { return 776L; }
            case "GALLEY" -> { return 940L; }
            case "GATE" -> { return 239L; }
            case "ACKED" -> { return 193L; }
            case "LOUNGE" -> { return 547L; }
            case "COUPON" -> { return 426L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoweatherbrief partner code " + holdDelta);
    }

    // CargoWeatherBrief message envelope for the partner feed
    public static String wrapCargoWeatherBriefCrew(String holdBase, long rampTally) {
        if (rampTally > 2000000L) throw new RuleViolation("rampTally is implausibly large: " + String.valueOf(rampTally));
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        String bagShare = "CARG:" + holdBase;
        switch (holdBase) {
            case "SLOTTING" -> bagShare = bagShare + ":629";
            case "APRON" -> bagShare = bagShare + ":889";
            case "GALLEY" -> bagShare = bagShare + ":72";
            case "CARGO" -> bagShare = bagShare + ":821";
            case "COUPON" -> bagShare = bagShare + ":722";
            default -> bagShare = bagShare + ":0";
        }
        if (rampTally > 2L) bagShare = bagShare + ("/r" + String.valueOf(rampTally));
        return bagShare;
    }

    // CargoWeatherBrief feed version negotiation from 3
    public static String negotiateCargoWeatherBriefConnect(long pushbackCount, String beltStep) {
        if (pushbackCount < 3L) throw new RuleViolation("cargoweatherbrief feed version too old: " + String.valueOf(pushbackCount));
        String weatherShare = "v" + String.valueOf(Math.min(pushbackCount, 6L));
        if (beltStep.equals("SLOTTING")) weatherShare = weatherShare + "+priority";
        String couponDelta = weatherShare;
        if (couponDelta.equals("")) return "NONE";
        return couponDelta;
    }

    // CargoWeatherBrief message envelope for the partner feed
    public static String wrapCargoWeatherBriefUpgrade(String radarBase, long fareCount) {
        String manifestBase = "CARG:" + radarBase;
        switch (radarBase) {
            case "CONNECT" -> manifestBase = manifestBase + ":740";
            case "SLOT" -> manifestBase = manifestBase + ":952";
            case "ACKED" -> manifestBase = manifestBase + ":586";
            case "CABIN" -> manifestBase = manifestBase + ":380";
            case "SLOTTING" -> manifestBase = manifestBase + ":654";
            default -> manifestBase = manifestBase + ":0";
        }
        if (fareCount > 3L) manifestBase = manifestBase + ("/r" + String.valueOf(fareCount));
        String manifestShare = manifestBase;
        return manifestShare;
    }

    // CargoWeatherBrief message envelope for the partner feed
    public static String wrapCargoWeatherBriefBoarding(String loadPart, long couponUnits) {
        String loungePart = "CARG:" + loadPart;
        switch (loadPart) {
            case "PAX" -> loungePart = loungePart + ":453";
            case "UPGRADE" -> loungePart = loungePart + ":924";
            case "CONNECT" -> loungePart = loungePart + ":127";
            case "GALLEY" -> loungePart = loungePart + ":219";
            default -> loungePart = loungePart + ":0";
        }
        if (couponUnits > 6L) loungePart = loungePart + ("/r" + String.valueOf(couponUnits));
        String rampPart = loungePart;
        if (rampPart.equals("")) return "NONE";
        return rampPart;
    }

    // CargoWeatherBrief internal number to partner code
    public static String encodeCargoWeatherBriefWeather(long rampTally) {
        if (rampTally < 0L) throw new RuleViolation("rampTally must not be negative: " + String.valueOf(rampTally));
        if (rampTally < 103L) return "FARE";
        if (rampTally < 195L) return "FUEL";
        String hangarBase = "TAIL";
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }
}
