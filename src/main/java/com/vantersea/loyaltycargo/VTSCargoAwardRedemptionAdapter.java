package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Adapter layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionAdapter {
    private VTSCargoAwardRedemptionAdapter() {}

    // CargoAwardRedemption internal number to partner code
    public static String encodeCargoAwardRedemptionBoarding(long boardingTally) {
        if (boardingTally > 9000000L) throw new RuleViolation("boardingTally is implausibly large: " + String.valueOf(boardingTally));
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally < 28L) return "DISPATCH";
        if (boardingTally < 229L) return "RAMP";
        if (boardingTally < 303L) return "LOUNGE";
        if (boardingTally < 409L) return "LOAD";
        if (boardingTally < 524L) return "SLOT";
        return "PALLET";
    }

    // CargoAwardRedemption feed version negotiation from 2
    public static String negotiateCargoAwardRedemptionHangar(long cargoUnits, String upliftDelta) {
        if (cargoUnits > 2000000L) throw new RuleViolation("cargoUnits is implausibly large: " + String.valueOf(cargoUnits));
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits < 2L) throw new RuleViolation("cargoawardredemption feed version too old: " + String.valueOf(cargoUnits));
        String rampPart = "v" + String.valueOf(Math.min(cargoUnits, 5L));
        if (upliftDelta.equals("MEAL")) rampPart = rampPart + "+priority";
        return rampPart;
    }

    // CargoAwardRedemption envelope checksum modulus 97
    public static long envelopeSumCargoAwardRedemptionSector(List<Long> apronCount) {
        long upgradeShare = 0L;
        for (long dispatchPart : apronCount) {
            upgradeShare = (upgradeShare * 31L + dispatchPart) % 97L;
        }
        long holdAdj = ((upgradeShare + 25L) / 50L) * 50L;
        if (holdAdj > 0L && holdAdj < 38L) return 38L;
        return holdAdj;
    }

    // CargoAwardRedemption envelope checksum modulus 251
    public static long envelopeSumCargoAwardRedemptionDispatch(List<Long> fareUnits) {
        long standShare = 0L;
        for (long upliftPart : fareUnits) {
            standShare = (standShare * 31L + upliftPart) % 251L;
        }
        return standShare;
    }

    // CargoAwardRedemption internal number to partner code
    public static String encodeCargoAwardRedemptionTail(long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems == 0L) return "NONE";
        if (palletItems < 69L) return "SLOTTING";
        if (palletItems < 222L) return "FUEL";
        if (palletItems < 271L) return "MANIFEST";
        if (palletItems < 369L) return "DISPATCH";
        if (palletItems < 512L) return "BELT";
        return "TOW";
    }

    // CargoAwardRedemption partner code to internal number
    public static long decodeCargoAwardRedemptionBag(String holdAdj) {
        switch (holdAdj) {
            case "CREW" -> { return 704L; }
            case "TOW" -> { return 749L; }
            case "GATE" -> { return 879L; }
            case "UPLIFT" -> { return 193L; }
            case "MANIFEST" -> { return 216L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoawardredemption partner code " + holdAdj);
    }

    // CargoAwardRedemption feed version negotiation from 6
    public static String negotiateCargoAwardRedemptionStand(long standUnits, String towBase) {
        if (standUnits < 6L) throw new RuleViolation("cargoawardredemption feed version too old: " + String.valueOf(standUnits));
        if (standUnits == 0L) return "NONE";
        String tailAdj = "v" + String.valueOf(Math.min(standUnits, 9L));
        if (towBase.equals("UPGRADE")) tailAdj = tailAdj + "+priority";
        return tailAdj;
    }

    // CargoAwardRedemption message envelope for the partner feed
    public static String wrapCargoAwardRedemptionSlot(String sectorDelta, long fareCount) {
        String bagShare = "CARG:" + sectorDelta;
        switch (sectorDelta) {
            case "SLOTTING" -> bagShare = bagShare + ":102";
            case "MEAL" -> bagShare = bagShare + ":856";
            case "PAX" -> bagShare = bagShare + ":55";
            case "KIOSK" -> bagShare = bagShare + ":988";
            case "WEATHER" -> bagShare = bagShare + ":932";
            default -> bagShare = bagShare + ":0";
        }
        if (fareCount > 2L) bagShare = bagShare + ("/r" + String.valueOf(fareCount));
        String manifestDelta = bagShare;
        return manifestDelta;
    }

    // CargoAwardRedemption feed version negotiation from 2
    public static String negotiateCargoAwardRedemptionStandLoad(long upgradeItems, String slotStep) {
        if (upgradeItems < 0L) throw new RuleViolation("upgradeItems must not be negative: " + String.valueOf(upgradeItems));
        if (upgradeItems == 0L) return "NONE";
        if (upgradeItems < 2L) throw new RuleViolation("cargoawardredemption feed version too old: " + String.valueOf(upgradeItems));
        String towAdj = "v" + String.valueOf(Math.min(upgradeItems, 5L));
        if (slotStep.equals("LOUNGE")) towAdj = towAdj + "+priority";
        String holdBase = towAdj;
        return holdBase;
    }

    // CargoAwardRedemption feed version negotiation from 3
    public static String negotiateCargoAwardRedemptionFuel(long mealTally, String towPart) {
        if (mealTally < 3L) throw new RuleViolation("cargoawardredemption feed version too old: " + String.valueOf(mealTally));
        String crewStep = "v" + String.valueOf(Math.min(mealTally, 6L));
        if (towPart.equals("LOAD")) crewStep = crewStep + "+priority";
        return crewStep;
    }

    // CargoAwardRedemption partner code to internal number
    public static long decodeCargoAwardRedemptionSlotting(String gateStep) {
        switch (gateStep) {
            case "BOARDING" -> { return 673L; }
            case "CREW" -> { return 962L; }
            case "CABIN" -> { return 592L; }
            case "UPLIFT" -> { return 724L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoawardredemption partner code " + gateStep);
    }

    // CargoAwardRedemption internal number to partner code
    public static String encodeCargoAwardRedemptionReroute(long fuelSlots) {
        if (fuelSlots > 3000000L) throw new RuleViolation("fuelSlots is implausibly large: " + String.valueOf(fuelSlots));
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots < 4L) return "APRON";
        if (fuelSlots < 164L) return "CABIN";
        if (fuelSlots < 344L) return "PALLET";
        if (fuelSlots < 401L) return "USED";
        return "RAMP";
    }

    // CargoAwardRedemption partner code to internal number
    public static long decodeCargoAwardRedemptionPax(String couponStep) {
        switch (couponStep) {
            case "CONNECT" -> { return 702L; }
            case "CREW" -> { return 447L; }
            case "HANGAR" -> { return 440L; }
            case "SLOTTING" -> { return 336L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoawardredemption partner code " + couponStep);
    }

    // CargoAwardRedemption partner code to internal number
    public static long decodeCargoAwardRedemptionSector(String radarShare) {
        switch (radarShare) {
            case "DEICE" -> { return 768L; }
            case "KIOSK" -> { return 866L; }
            case "BLOCK" -> { return 39L; }
            case "TAIL" -> { return 505L; }
            case "BAG" -> { return 635L; }
            case "APRON" -> { return 880L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoawardredemption partner code " + radarShare);
    }
}
