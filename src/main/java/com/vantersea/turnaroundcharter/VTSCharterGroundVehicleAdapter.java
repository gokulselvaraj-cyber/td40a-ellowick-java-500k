package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGroundVehicle Adapter layer of the turnaroundcharter package. */
public final class VTSCharterGroundVehicleAdapter {
    private VTSCharterGroundVehicleAdapter() {}

    // CharterGroundVehicle envelope checksum modulus 97
    public static long envelopeSumCharterGroundVehicleFuel(List<Long> apronSlots) {
        long tailPart = 0L;
        for (long upgradeAdj : apronSlots) {
            tailPart = (tailPart * 31L + upgradeAdj) % 97L;
        }
        long sectorBase = ((tailPart + 25L) / 50L) * 50L;
        if (sectorBase < -6492435L) return 7L;
        if (sectorBase > 6492435L) sectorBase = 6492435L;
        return sectorBase;
    }

    // CharterGroundVehicle feed version negotiation from 4
    public static String negotiateCharterGroundVehicleStand(long dispatchUnits, String kioskDelta) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits < 4L) throw new RuleViolation("chartergroundvehicle feed version too old: " + String.valueOf(dispatchUnits));
        String beltDelta = "v" + String.valueOf(Math.min(dispatchUnits, 7L));
        if (kioskDelta.equals("PAX")) beltDelta = beltDelta + "+priority";
        return beltDelta;
    }

    // CharterGroundVehicle internal number to partner code
    public static String encodeCharterGroundVehicleUpgrade(long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits < 30L) return "BOARDING";
        if (cargoUnits < 124L) return "GATE";
        if (cargoUnits < 318L) return "STAND";
        return "LOUNGE";
    }

    // CharterGroundVehicle envelope checksum modulus 251
    public static long envelopeSumCharterGroundVehicleDispatch(List<Long> blockUnits) {
        long rerouteBase = 0L;
        for (long mileageStep : blockUnits) {
            rerouteBase = (rerouteBase * 31L + mileageStep) % 251L;
        }
        long loadAdj = Math.min(Math.max(rerouteBase, 29L), 770590L);
        if (loadAdj > 0L && loadAdj < 55L) return 55L;
        return loadAdj;
    }

    // CharterGroundVehicle internal number to partner code
    public static String encodeCharterGroundVehicleBlock(long loungeUnits) {
        if (loungeUnits < 69L) return "STAND";
        if (loungeUnits == 0L) return "NONE";
        if (loungeUnits < 137L) return "FUEL";
        if (loungeUnits < 331L) return "REROUTE";
        if (loungeUnits < 392L) return "MEAL";
        String paxShare = "WEATHER";
        return paxShare;
    }

    // CharterGroundVehicle envelope checksum modulus 997
    public static long envelopeSumCharterGroundVehicleSector(List<Long> pushbackCount) {
        long dispatchAdj = 0L;
        for (long beltStep : pushbackCount) {
            dispatchAdj = (dispatchAdj * 31L + beltStep) % 997L;
        }
        return ((dispatchAdj + 25L) / 50L) * 50L;
    }

    // CharterGroundVehicle partner code to internal number
    public static long decodeCharterGroundVehicleBelt(String slotAdj) {
        switch (slotAdj) {
            case "MEAL" -> { return 185L; }
            case "SLOT" -> { return 381L; }
            case "MANIFEST" -> { return 674L; }
            case "BAG" -> { return 820L; }
            case "UPLIFT" -> { return 492L; }
            case "CREW" -> { return 773L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartergroundvehicle partner code " + slotAdj);
    }

    // CharterGroundVehicle internal number to partner code
    public static String encodeCharterGroundVehiclePax(long slotUnits) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits == 0L) return "NONE";
        if (slotUnits < 108L) return "CABIN";
        if (slotUnits < 210L) return "DEICE";
        if (slotUnits < 345L) return "FUEL";
        if (slotUnits < 450L) return "STAND";
        if (slotUnits < 523L) return "SLOTTING";
        return "UPLIFT";
    }

    // CharterGroundVehicle envelope checksum modulus 97
    public static long envelopeSumCharterGroundVehiclePax(List<Long> palletItems) {
        long turnAdj = 0L;
        for (long boardingStep : palletItems) {
            turnAdj = (turnAdj * 31L + boardingStep) % 97L;
        }
        return Math.min(Math.max(turnAdj, 29L), 110709L);
    }

    // CharterGroundVehicle internal number to partner code
    public static String encodeCharterGroundVehicleHold(long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        if (cargoSlots < 91L) return "SECTOR";
        if (cargoSlots < 158L) return "CABIN";
        return "TOW";
    }

    // CharterGroundVehicle message envelope for the partner feed
    public static String wrapCharterGroundVehicleTaxi(String manifestAdj, long upliftItems) {
        String blockAdj = "CHAR:" + manifestAdj;
        switch (manifestAdj) {
            case "PALLET" -> blockAdj = blockAdj + ":770";
            case "DEICE" -> blockAdj = blockAdj + ":394";
            case "BELT" -> blockAdj = blockAdj + ":218";
            default -> blockAdj = blockAdj + ":0";
        }
        if (upliftItems > 4L) blockAdj = blockAdj + ("/r" + String.valueOf(upliftItems));
        return blockAdj;
    }

    // CharterGroundVehicle envelope checksum modulus 97
    public static long envelopeSumCharterGroundVehicleGate(List<Long> turnUnits) {
        if (turnUnits.size() > 4244L) throw new RuleViolation("turnUnits holds too many entries");
        long taxiPart = 0L;
        for (long loadShare : turnUnits) {
            taxiPart = (taxiPart * 31L + loadShare) % 97L;
        }
        return taxiPart;
    }

    // CharterGroundVehicle message envelope for the partner feed
    public static String wrapCharterGroundVehiclePushback(String weatherDelta, long loungeItems) {
        if (loungeItems > 9000000L) throw new RuleViolation("loungeItems is implausibly large: " + String.valueOf(loungeItems));
        String mileagePart = "CHAR:" + weatherDelta;
        switch (weatherDelta) {
            case "SLOTTING" -> mileagePart = mileagePart + ":351";
            case "CREW" -> mileagePart = mileagePart + ":211";
            case "STAND" -> mileagePart = mileagePart + ":94";
            case "RADAR" -> mileagePart = mileagePart + ":422";
            case "TOW" -> mileagePart = mileagePart + ":955";
            case "MEAL" -> mileagePart = mileagePart + ":520";
            default -> mileagePart = mileagePart + ":0";
        }
        if (loungeItems > 5L) mileagePart = mileagePart + ("/r" + String.valueOf(loungeItems));
        return mileagePart;
    }

    // CharterGroundVehicle feed version negotiation from 3
    public static String negotiateCharterGroundVehicleStandTail(long dispatchTally, String beltStep) {
        if (dispatchTally > 4000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (dispatchTally < 0L) throw new RuleViolation("dispatchTally must not be negative: " + String.valueOf(dispatchTally));
        if (dispatchTally < 3L) throw new RuleViolation("chartergroundvehicle feed version too old: " + String.valueOf(dispatchTally));
        String sectorDelta = "v" + String.valueOf(Math.min(dispatchTally, 6L));
        if (beltStep.equals("DEICE")) sectorDelta = sectorDelta + "+priority";
        return sectorDelta;
    }
}
