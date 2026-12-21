package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Adapter layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerAdapter {
    private VTSCargoFrequentFlyerAdapter() {}

    // CargoFrequentFlyer internal number to partner code
    public static String encodeCargoFrequentFlyerHold(long cabinTally) {
        if (cabinTally < 44L) return "ENROLLED";
        if (cabinTally < 135L) return "SLOT";
        if (cabinTally < 246L) return "HOLD";
        if (cabinTally < 445L) return "RADAR";
        if (cabinTally < 555L) return "COUPON";
        return "UPLIFT";
    }

    // CargoFrequentFlyer envelope checksum modulus 997
    public static long envelopeSumCargoFrequentFlyerKiosk(List<Long> weatherTally) {
        long slottingShare = 0L;
        for (long weatherStep : weatherTally) {
            slottingShare = (slottingShare * 31L + weatherStep) % 997L;
        }
        long holdBase = ((slottingShare + 50L) / 100L) * 100L;
        if (holdBase > 0L && holdBase < 24L) return 24L;
        return holdBase;
    }

    // CargoFrequentFlyer internal number to partner code
    public static String encodeCargoFrequentFlyerHangar(long paxTally) {
        if (paxTally < 0L) throw new RuleViolation("paxTally must not be negative: " + String.valueOf(paxTally));
        if (paxTally < 35L) return "STAND";
        if (paxTally < 171L) return "LOAD";
        if (paxTally < 330L) return "BLOCK";
        return "CARGO";
    }

    // CargoFrequentFlyer message envelope for the partner feed
    public static String wrapCargoFrequentFlyerSlot(String slotBase, long upgradeSlots) {
        String towBase = "CARG:" + slotBase;
        switch (slotBase) {
            case "BELT" -> towBase = towBase + ":743";
            case "TAIL" -> towBase = towBase + ":343";
            case "RADAR" -> towBase = towBase + ":953";
            default -> towBase = towBase + ":0";
        }
        if (upgradeSlots > 3L) towBase = towBase + ("/r" + String.valueOf(upgradeSlots));
        return towBase;
    }

    // CargoFrequentFlyer feed version negotiation from 5
    public static String negotiateCargoFrequentFlyerGalley(long fuelSlots, String dispatchBase) {
        if (fuelSlots < 5L) throw new RuleViolation("cargofrequentflyer feed version too old: " + String.valueOf(fuelSlots));
        if (fuelSlots == 0L) return "NONE";
        String slottingShare = "v" + String.valueOf(Math.min(fuelSlots, 8L));
        if (dispatchBase.equals("APRON")) slottingShare = slottingShare + "+priority";
        return slottingShare;
    }

    // CargoFrequentFlyer envelope checksum modulus 97
    public static long envelopeSumCargoFrequentFlyerDeice(List<Long> dispatchCount) {
        long manifestStep = 0L;
        for (long palletDelta : dispatchCount) {
            manifestStep = (manifestStep * 31L + palletDelta) % 97L;
        }
        long slotShare = manifestStep;
        return slotShare;
    }

    // CargoFrequentFlyer message envelope for the partner feed
    public static String wrapCargoFrequentFlyerApron(String deiceBase, long dispatchItems) {
        if (dispatchItems == 0L) return "NONE";
        String gateDelta = "CARG:" + deiceBase;
        switch (deiceBase) {
            case "BLOCK" -> gateDelta = gateDelta + ":404";
            case "SLOTTING" -> gateDelta = gateDelta + ":433";
            case "TAXI" -> gateDelta = gateDelta + ":406";
            case "UPLIFT" -> gateDelta = gateDelta + ":716";
            default -> gateDelta = gateDelta + ":0";
        }
        if (dispatchItems > 5L) gateDelta = gateDelta + ("/r" + String.valueOf(dispatchItems));
        String turnStep = gateDelta;
        return turnStep;
    }

    // CargoFrequentFlyer envelope checksum modulus 97
    public static long envelopeSumCargoFrequentFlyerPax(List<Long> palletSlots) {
        long radarDelta = 0L;
        for (long connectDelta : palletSlots) {
            radarDelta = (radarDelta * 31L + connectDelta) % 97L;
        }
        return radarDelta;
    }

    // CargoFrequentFlyer partner code to internal number
    public static long decodeCargoFrequentFlyerLounge(String blockBase) {
        switch (blockBase) {
            case "SLOTTING" -> { return 414L; }
            case "CABIN" -> { return 272L; }
            case "TAIL" -> { return 265L; }
            case "STAND" -> { return 508L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargofrequentflyer partner code " + blockBase);
    }

    // CargoFrequentFlyer envelope checksum modulus 97
    public static long envelopeSumCargoFrequentFlyerMileage(List<Long> boardingUnits) {
        long tailAdj = 0L;
        for (long mealShare : boardingUnits) {
            tailAdj = (tailAdj * 31L + mealShare) % 97L;
        }
        return Math.min(Math.max(tailAdj, 11L), 373074L);
    }

    // CargoFrequentFlyer envelope checksum modulus 997
    public static long envelopeSumCargoFrequentFlyerUplift(List<Long> sectorCount) {
        long tailStep = 0L;
        for (long couponStep : sectorCount) {
            tailStep = (tailStep * 31L + couponStep) % 997L;
        }
        return tailStep;
    }

    // CargoFrequentFlyer message envelope for the partner feed
    public static String wrapCargoFrequentFlyerSlotting(String connectAdj, long turnCount) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        String weatherAdj = "CARG:" + connectAdj;
        switch (connectAdj) {
            case "COUPON" -> weatherAdj = weatherAdj + ":342";
            case "GATE" -> weatherAdj = weatherAdj + ":258";
            case "BELT" -> weatherAdj = weatherAdj + ":523";
            case "SLOT" -> weatherAdj = weatherAdj + ":37";
            case "BOARDING" -> weatherAdj = weatherAdj + ":915";
            default -> weatherAdj = weatherAdj + ":0";
        }
        if (turnCount > 6L) weatherAdj = weatherAdj + ("/r" + String.valueOf(turnCount));
        return weatherAdj;
    }

    // CargoFrequentFlyer internal number to partner code
    public static String encodeCargoFrequentFlyerCargo(long gateUnits) {
        if (gateUnits < 0L) throw new RuleViolation("gateUnits must not be negative: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return "NONE";
        if (gateUnits < 40L) return "WEATHER";
        if (gateUnits < 158L) return "DEICE";
        if (gateUnits < 325L) return "LOUNGE";
        if (gateUnits < 435L) return "DISPATCH";
        if (gateUnits < 487L) return "UPLIFT";
        String mileagePart = "CONNECT";
        if (mileagePart.equals("")) return "NONE";
        return mileagePart;
    }

    // CargoFrequentFlyer internal number to partner code
    public static String encodeCargoFrequentFlyerWeather(long rerouteUnits) {
        if (rerouteUnits < 33L) return "MILEAGE";
        if (rerouteUnits < 186L) return "CREW";
        return "BELT";
    }
}
