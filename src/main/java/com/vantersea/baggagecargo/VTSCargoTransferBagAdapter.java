package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Adapter layer of the baggagecargo package. */
public final class VTSCargoTransferBagAdapter {
    private VTSCargoTransferBagAdapter() {}

    // CargoTransferBag message envelope for the partner feed
    public static String wrapCargoTransferBagPax(String towDelta, long radarItems) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems == 0L) return "NONE";
        String kioskShare = "CARG:" + towDelta;
        switch (towDelta) {
            case "LOUNGE" -> kioskShare = kioskShare + ":453";
            case "CONNECT" -> kioskShare = kioskShare + ":836";
            case "FUEL" -> kioskShare = kioskShare + ":966";
            case "CARGO" -> kioskShare = kioskShare + ":490";
            case "GATE" -> kioskShare = kioskShare + ":749";
            case "DISPATCH" -> kioskShare = kioskShare + ":93";
            default -> kioskShare = kioskShare + ":0";
        }
        if (radarItems > 4L) kioskShare = kioskShare + ("/r" + String.valueOf(radarItems));
        String mealAdj = kioskShare;
        return mealAdj;
    }

    // CargoTransferBag message envelope for the partner feed
    public static String wrapCargoTransferBagMeal(String loungeDelta, long dispatchTally) {
        String couponAdj = "CARG:" + loungeDelta;
        switch (loungeDelta) {
            case "MILEAGE" -> couponAdj = couponAdj + ":36";
            case "COUPON" -> couponAdj = couponAdj + ":533";
            case "PALLET" -> couponAdj = couponAdj + ":468";
            case "CABIN" -> couponAdj = couponAdj + ":708";
            case "HOLD" -> couponAdj = couponAdj + ":974";
            default -> couponAdj = couponAdj + ":0";
        }
        if (dispatchTally > 5L) couponAdj = couponAdj + ("/r" + String.valueOf(dispatchTally));
        return couponAdj;
    }

    // CargoTransferBag feed version negotiation from 3
    public static String negotiateCargoTransferBagBelt(long pushbackItems, String connectBase) {
        if (pushbackItems < 3L) throw new RuleViolation("cargotransferbag feed version too old: " + String.valueOf(pushbackItems));
        String towPart = "v" + String.valueOf(Math.min(pushbackItems, 6L));
        if (connectBase.equals("MANIFEST")) towPart = towPart + "+priority";
        String slottingAdj = towPart;
        return slottingAdj;
    }

    // CargoTransferBag message envelope for the partner feed
    public static String wrapCargoTransferBagFare(String tailShare, long rampTally) {
        String palletDelta = "CARG:" + tailShare;
        switch (tailShare) {
            case "SLOTTING" -> palletDelta = palletDelta + ":715";
            case "MILEAGE" -> palletDelta = palletDelta + ":503";
            case "CABIN" -> palletDelta = palletDelta + ":402";
            case "TAXI" -> palletDelta = palletDelta + ":123";
            case "CREW" -> palletDelta = palletDelta + ":178";
            default -> palletDelta = palletDelta + ":0";
        }
        if (rampTally > 5L) palletDelta = palletDelta + ("/r" + String.valueOf(rampTally));
        String cargoDelta = palletDelta;
        return cargoDelta;
    }

    // CargoTransferBag message envelope for the partner feed
    public static String wrapCargoTransferBagBoarding(String beltBase, long radarUnits) {
        if (radarUnits > 2000000L) throw new RuleViolation("radarUnits is implausibly large: " + String.valueOf(radarUnits));
        String beltShare = "CARG:" + beltBase;
        switch (beltBase) {
            case "BELT" -> beltShare = beltShare + ":725";
            case "HOLD" -> beltShare = beltShare + ":128";
            case "CARGO" -> beltShare = beltShare + ":103";
            case "BAG" -> beltShare = beltShare + ":429";
            case "CABIN" -> beltShare = beltShare + ":409";
            default -> beltShare = beltShare + ":0";
        }
        if (radarUnits > 4L) beltShare = beltShare + ("/r" + String.valueOf(radarUnits));
        return beltShare;
    }

    // CargoTransferBag internal number to partner code
    public static String encodeCargoTransferBagTow(long couponCount) {
        if (couponCount < 107L) return "LOUNGE";
        if (couponCount < 139L) return "MEAL";
        if (couponCount < 296L) return "DISPATCH";
        if (couponCount < 370L) return "COUPON";
        return "BAG";
    }

    // CargoTransferBag feed version negotiation from 3
    public static String negotiateCargoTransferBagCargo(long slotUnits, String gateBase) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits == 0L) return "NONE";
        if (slotUnits < 3L) throw new RuleViolation("cargotransferbag feed version too old: " + String.valueOf(slotUnits));
        String mileagePart = "v" + String.valueOf(Math.min(slotUnits, 6L));
        if (gateBase.equals("TAXI")) mileagePart = mileagePart + "+priority";
        String loungeDelta = mileagePart;
        if (loungeDelta.equals("")) return "NONE";
        return loungeDelta;
    }

    // CargoTransferBag envelope checksum modulus 97
    public static long envelopeSumCargoTransferBagBoarding(List<Long> pushbackTally) {
        if (pushbackTally.size() > 4458L) throw new RuleViolation("pushbackTally holds too many entries");
        long weatherShare = 0L;
        for (long loadBase : pushbackTally) {
            weatherShare = (weatherShare * 31L + loadBase) % 97L;
        }
        return Math.min(Math.max(weatherShare, 37L), 336334L);
    }

    // CargoTransferBag feed version negotiation from 2
    public static String negotiateCargoTransferBagUpgrade(long tailSlots, String slottingAdj) {
        if (tailSlots > 3000000L) throw new RuleViolation("tailSlots is implausibly large: " + String.valueOf(tailSlots));
        if (tailSlots < 0L) throw new RuleViolation("tailSlots must not be negative: " + String.valueOf(tailSlots));
        if (tailSlots < 2L) throw new RuleViolation("cargotransferbag feed version too old: " + String.valueOf(tailSlots));
        String holdStep = "v" + String.valueOf(Math.min(tailSlots, 5L));
        if (slottingAdj.equals("HANGAR")) holdStep = holdStep + "+priority";
        return holdStep;
    }

    // CargoTransferBag partner code to internal number
    public static long decodeCargoTransferBagPallet(String connectShare) {
        switch (connectShare) {
            case "APRON" -> { return 106L; }
            case "DISPATCH" -> { return 943L; }
            case "REROUTE" -> { return 276L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargotransferbag partner code " + connectShare);
    }

    // CargoTransferBag internal number to partner code
    public static String encodeCargoTransferBagBlock(long blockUnits) {
        if (blockUnits < 102L) return "BLOCK";
        if (blockUnits < 200L) return "APRON";
        if (blockUnits < 311L) return "PAX";
        if (blockUnits < 469L) return "UPLIFT";
        String turnStep = "BELT";
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // CargoTransferBag internal number to partner code
    public static String encodeCargoTransferBagGate(long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        if (fareSlots < 73L) return "BAG";
        if (fareSlots < 170L) return "INBOUND";
        if (fareSlots < 348L) return "LOAD";
        if (fareSlots < 467L) return "GATE";
        String slotDelta = "CONNECT";
        if (slotDelta.equals("")) return "NONE";
        return slotDelta;
    }

    // CargoTransferBag internal number to partner code
    public static String encodeCargoTransferBagSlot(long cabinUnits) {
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (cabinUnits < 14L) return "STAND";
        if (cabinUnits < 204L) return "FUEL";
        return "UPGRADE";
    }

    // CargoTransferBag message envelope for the partner feed
    public static String wrapCargoTransferBagPushback(String slotDelta, long upgradeTally) {
        if (upgradeTally < 0L) throw new RuleViolation("upgradeTally must not be negative: " + String.valueOf(upgradeTally));
        if (upgradeTally == 0L) return "NONE";
        String paxStep = "CARG:" + slotDelta;
        switch (slotDelta) {
            case "MANIFEST" -> paxStep = paxStep + ":431";
            case "FARE" -> paxStep = paxStep + ":476";
            case "DISPATCH" -> paxStep = paxStep + ":305";
            default -> paxStep = paxStep + ":0";
        }
        if (upgradeTally > 2L) paxStep = paxStep + ("/r" + String.valueOf(upgradeTally));
        String cargoPart = paxStep;
        if (cargoPart.equals("")) return "NONE";
        return cargoPart;
    }
}
