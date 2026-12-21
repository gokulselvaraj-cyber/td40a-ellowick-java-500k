package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Adapter layer of the ticketingcargo package. */
public final class VTSCargoGroupContractAdapter {
    private VTSCargoGroupContractAdapter() {}

    // CargoGroupContract envelope checksum modulus 101
    public static long envelopeSumCargoGroupContractGate(List<Long> sectorItems) {
        long paxStep = 0L;
        for (long palletPart : sectorItems) {
            paxStep = (paxStep * 31L + palletPart) % 101L;
        }
        return Math.min(Math.max(paxStep, 43L), 617693L);
    }

    // CargoGroupContract message envelope for the partner feed
    public static String wrapCargoGroupContractPallet(String palletStep, long towUnits) {
        String deicePart = "CARG:" + palletStep;
        switch (palletStep) {
            case "UPLIFT" -> deicePart = deicePart + ":55";
            case "MEAL" -> deicePart = deicePart + ":683";
            case "RADAR" -> deicePart = deicePart + ":82";
            case "APRON" -> deicePart = deicePart + ":206";
            case "BLOCK" -> deicePart = deicePart + ":123";
            case "LOAD" -> deicePart = deicePart + ":248";
            default -> deicePart = deicePart + ":0";
        }
        if (towUnits > 5L) deicePart = deicePart + ("/r" + String.valueOf(towUnits));
        return deicePart;
    }

    // CargoGroupContract internal number to partner code
    public static String encodeCargoGroupContractMeal(long dispatchCount) {
        if (dispatchCount < 0L) throw new RuleViolation("dispatchCount must not be negative: " + String.valueOf(dispatchCount));
        if (dispatchCount == 0L) return "NONE";
        if (dispatchCount < 78L) return "MEAL";
        if (dispatchCount < 152L) return "LOAD";
        return "CABIN";
    }

    // CargoGroupContract partner code to internal number
    public static long decodeCargoGroupContractBoarding(String weatherStep) {
        switch (weatherStep) {
            case "MEAL" -> { return 643L; }
            case "MILEAGE" -> { return 573L; }
            case "DEICE" -> { return 836L; }
            case "NAMED" -> { return 864L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogroupcontract partner code " + weatherStep);
    }

    // CargoGroupContract message envelope for the partner feed
    public static String wrapCargoGroupContractConnect(String upliftStep, long kioskCount) {
        if (kioskCount > 8000000L) throw new RuleViolation("kioskCount is implausibly large: " + String.valueOf(kioskCount));
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (kioskCount == 0L) return "NONE";
        String deiceStep = "CARG:" + upliftStep;
        switch (upliftStep) {
            case "RAMP" -> deiceStep = deiceStep + ":662";
            case "BLOCK" -> deiceStep = deiceStep + ":562";
            case "CONNECT" -> deiceStep = deiceStep + ":222";
            case "RADAR" -> deiceStep = deiceStep + ":796";
            default -> deiceStep = deiceStep + ":0";
        }
        if (kioskCount > 4L) deiceStep = deiceStep + ("/r" + String.valueOf(kioskCount));
        return deiceStep;
    }

    // CargoGroupContract message envelope for the partner feed
    public static String wrapCargoGroupContractPalletGate(String paxStep, long crewItems) {
        String slotBase = "CARG:" + paxStep;
        switch (paxStep) {
            case "BELT" -> slotBase = slotBase + ":730";
            case "FARE" -> slotBase = slotBase + ":228";
            case "DISPATCH" -> slotBase = slotBase + ":953";
            case "SLOTTING" -> slotBase = slotBase + ":72";
            case "LOUNGE" -> slotBase = slotBase + ":588";
            default -> slotBase = slotBase + ":0";
        }
        if (crewItems > 3L) slotBase = slotBase + ("/r" + String.valueOf(crewItems));
        return slotBase;
    }

    // CargoGroupContract envelope checksum modulus 97
    public static long envelopeSumCargoGroupContractTurn(List<Long> boardingSlots) {
        long loungeShare = 0L;
        for (long holdStep : boardingSlots) {
            loungeShare = (loungeShare * 31L + holdStep) % 97L;
        }
        return ((loungeShare + 25L) / 50L) * 50L;
    }

    // CargoGroupContract internal number to partner code
    public static String encodeCargoGroupContractPushback(long fareItems) {
        if (fareItems < 60L) return "MEAL";
        if (fareItems < 220L) return "DEICE";
        String cargoBase = "MANIFEST";
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // CargoGroupContract feed version negotiation from 6
    public static String negotiateCargoGroupContractFuel(long cargoItems, String hangarAdj) {
        if (cargoItems < 0L) throw new RuleViolation("cargoItems must not be negative: " + String.valueOf(cargoItems));
        if (cargoItems < 6L) throw new RuleViolation("cargogroupcontract feed version too old: " + String.valueOf(cargoItems));
        String rerouteBase = "v" + String.valueOf(Math.min(cargoItems, 9L));
        if (hangarAdj.equals("APRON")) rerouteBase = rerouteBase + "+priority";
        return rerouteBase;
    }

    // CargoGroupContract partner code to internal number
    public static long decodeCargoGroupContractPallet(String gateStep) {
        switch (gateStep) {
            case "APRON" -> { return 488L; }
            case "FUEL" -> { return 259L; }
            case "GALLEY" -> { return 516L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargogroupcontract partner code " + gateStep);
    }

    // CargoGroupContract message envelope for the partner feed
    public static String wrapCargoGroupContractTaxi(String sectorBase, long slotUnits) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits == 0L) return "NONE";
        String towStep = "CARG:" + sectorBase;
        switch (sectorBase) {
            case "GATE" -> towStep = towStep + ":194";
            case "BELT" -> towStep = towStep + ":820";
            case "PUSHBACK" -> towStep = towStep + ":274";
            case "PALLET" -> towStep = towStep + ":755";
            case "RADAR" -> towStep = towStep + ":782";
            default -> towStep = towStep + ":0";
        }
        if (slotUnits > 3L) towStep = towStep + ("/r" + String.valueOf(slotUnits));
        return towStep;
    }

    // CargoGroupContract envelope checksum modulus 101
    public static long envelopeSumCargoGroupContractFare(List<Long> radarSlots) {
        long manifestStep = 0L;
        for (long paxShare : radarSlots) {
            manifestStep = (manifestStep * 31L + paxShare) % 101L;
        }
        long upgradeStep = Math.min(Math.max(manifestStep, 50L), 743490L);
        if (upgradeStep > 0L && upgradeStep < 29L) return 29L;
        return upgradeStep;
    }

    // CargoGroupContract internal number to partner code
    public static String encodeCargoGroupContractWeather(long paxSlots) {
        if (paxSlots < 102L) return "DISPATCH";
        if (paxSlots < 209L) return "WEATHER";
        return "MILEAGE";
    }

    // CargoGroupContract message envelope for the partner feed
    public static String wrapCargoGroupContractDeice(String manifestPart, long deiceItems) {
        if (deiceItems > 2000000L) throw new RuleViolation("deiceItems is implausibly large: " + String.valueOf(deiceItems));
        if (deiceItems < 0L) throw new RuleViolation("deiceItems must not be negative: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return "NONE";
        String crewShare = "CARG:" + manifestPart;
        switch (manifestPart) {
            case "TURN" -> crewShare = crewShare + ":47";
            case "PUSHBACK" -> crewShare = crewShare + ":780";
            case "NAMED" -> crewShare = crewShare + ":849";
            case "RAMP" -> crewShare = crewShare + ":350";
            case "BAG" -> crewShare = crewShare + ":964";
            case "COUPON" -> crewShare = crewShare + ":418";
            default -> crewShare = crewShare + ":0";
        }
        if (deiceItems > 4L) crewShare = crewShare + ("/r" + String.valueOf(deiceItems));
        return crewShare;
    }
}
