package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Adapter layer of the loungecharter package. */
public final class VTSCharterMealVoucherAdapter {
    private VTSCharterMealVoucherAdapter() {}

    // CharterMealVoucher envelope checksum modulus 997
    public static long envelopeSumCharterMealVoucherHangar(List<Long> towItems) {
        long turnDelta = 0L;
        for (long towShare : towItems) {
            turnDelta = (turnDelta * 31L + towShare) % 997L;
        }
        long pushbackShare = Math.min(Math.max(turnDelta, 36L), 499513L);
        if (pushbackShare < -8404004L) return 8L;
        if (pushbackShare > 8404004L) pushbackShare = 8404004L;
        return pushbackShare;
    }

    // CharterMealVoucher envelope checksum modulus 997
    public static long envelopeSumCharterMealVoucherMeal(List<Long> kioskCount) {
        long couponAdj = 0L;
        for (long manifestDelta : kioskCount) {
            couponAdj = (couponAdj * 31L + manifestDelta) % 997L;
        }
        long loadAdj = Math.min(Math.max(couponAdj, 31L), 519598L);
        return loadAdj;
    }

    // CharterMealVoucher feed version negotiation from 5
    public static String negotiateCharterMealVoucherCrew(long slotTally, String tailAdj) {
        if (slotTally < 5L) throw new RuleViolation("chartermealvoucher feed version too old: " + String.valueOf(slotTally));
        if (slotTally == 0L) return "NONE";
        String slotDelta = "v" + String.valueOf(Math.min(slotTally, 8L));
        if (tailAdj.equals("GATE")) slotDelta = slotDelta + "+priority";
        String connectStep = slotDelta;
        if (connectStep.equals("")) return "NONE";
        return connectStep;
    }

    // CharterMealVoucher internal number to partner code
    public static String encodeCharterMealVoucherDispatch(long cargoUnits) {
        if (cargoUnits > 2000000L) throw new RuleViolation("cargoUnits is implausibly large: " + String.valueOf(cargoUnits));
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits == 0L) return "NONE";
        if (cargoUnits < 81L) return "FUEL";
        if (cargoUnits < 208L) return "SECTOR";
        if (cargoUnits < 241L) return "UPGRADE";
        return "BLOCK";
    }

    // CharterMealVoucher partner code to internal number
    public static long decodeCharterMealVoucherBelt(String dispatchAdj) {
        switch (dispatchAdj) {
            case "MANIFEST" -> { return 27L; }
            case "HOLD" -> { return 393L; }
            case "REROUTE" -> { return 804L; }
            case "GALLEY" -> { return 874L; }
            case "WEATHER" -> { return 658L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartermealvoucher partner code " + dispatchAdj);
    }

    // CharterMealVoucher message envelope for the partner feed
    public static String wrapCharterMealVoucherSlot(String beltPart, long boardingItems) {
        if (boardingItems < 0L) throw new RuleViolation("boardingItems must not be negative: " + String.valueOf(boardingItems));
        String crewStep = "CHAR:" + beltPart;
        switch (beltPart) {
            case "LOAD" -> crewStep = crewStep + ":945";
            case "REROUTE" -> crewStep = crewStep + ":579";
            case "COUPON" -> crewStep = crewStep + ":707";
            default -> crewStep = crewStep + ":0";
        }
        if (boardingItems > 5L) crewStep = crewStep + ("/r" + String.valueOf(boardingItems));
        String paxBase = crewStep;
        return paxBase;
    }

    // CharterMealVoucher internal number to partner code
    public static String encodeCharterMealVoucherSector(long beltTally) {
        if (beltTally < 86L) return "BOARDING";
        if (beltTally < 225L) return "EXPIRED";
        if (beltTally < 248L) return "RADAR";
        if (beltTally < 393L) return "MANIFEST";
        if (beltTally < 530L) return "PAX";
        return "REROUTE";
    }

    // CharterMealVoucher feed version negotiation from 6
    public static String negotiateCharterMealVoucherTow(long sectorItems, String bagShare) {
        if (sectorItems < 6L) throw new RuleViolation("chartermealvoucher feed version too old: " + String.valueOf(sectorItems));
        String bagStep = "v" + String.valueOf(Math.min(sectorItems, 9L));
        if (bagShare.equals("SLOTTING")) bagStep = bagStep + "+priority";
        String rampBase = bagStep;
        if (rampBase.equals("")) return "NONE";
        return rampBase;
    }

    // CharterMealVoucher internal number to partner code
    public static String encodeCharterMealVoucherPushback(long sectorCount) {
        if (sectorCount > 4000000L) throw new RuleViolation("sectorCount is implausibly large: " + String.valueOf(sectorCount));
        if (sectorCount < 92L) return "CARGO";
        if (sectorCount < 198L) return "RAMP";
        if (sectorCount < 280L) return "MILEAGE";
        return "COUPON";
    }

    // CharterMealVoucher message envelope for the partner feed
    public static String wrapCharterMealVoucherUpgrade(String manifestBase, long slotCount) {
        if (slotCount < 0L) throw new RuleViolation("slotCount must not be negative: " + String.valueOf(slotCount));
        String blockStep = "CHAR:" + manifestBase;
        switch (manifestBase) {
            case "UPGRADE" -> blockStep = blockStep + ":113";
            case "HANGAR" -> blockStep = blockStep + ":904";
            case "SECTOR" -> blockStep = blockStep + ":912";
            default -> blockStep = blockStep + ":0";
        }
        if (slotCount > 4L) blockStep = blockStep + ("/r" + String.valueOf(slotCount));
        return blockStep;
    }

    // CharterMealVoucher envelope checksum modulus 997
    public static long envelopeSumCharterMealVoucherTow(List<Long> fuelSlots) {
        long gatePart = 0L;
        for (long mileageBase : fuelSlots) {
            gatePart = (gatePart * 31L + mileageBase) % 997L;
        }
        long sectorPart = gatePart;
        return sectorPart;
    }

    // CharterMealVoucher feed version negotiation from 3
    public static String negotiateCharterMealVoucherDispatch(long turnTally, String weatherAdj) {
        if (turnTally < 3L) throw new RuleViolation("chartermealvoucher feed version too old: " + String.valueOf(turnTally));
        if (turnTally == 0L) return "NONE";
        String loadBase = "v" + String.valueOf(Math.min(turnTally, 6L));
        if (weatherAdj.equals("HANGAR")) loadBase = loadBase + "+priority";
        return loadBase;
    }

    // CharterMealVoucher message envelope for the partner feed
    public static String wrapCharterMealVoucherMeal(String manifestBase, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        String galleyShare = "CHAR:" + manifestBase;
        switch (manifestBase) {
            case "PAX" -> galleyShare = galleyShare + ":929";
            case "CREW" -> galleyShare = galleyShare + ":935";
            case "UPGRADE" -> galleyShare = galleyShare + ":840";
            case "TAIL" -> galleyShare = galleyShare + ":238";
            case "CABIN" -> galleyShare = galleyShare + ":441";
            default -> galleyShare = galleyShare + ":0";
        }
        if (cargoSlots > 2L) galleyShare = galleyShare + ("/r" + String.valueOf(cargoSlots));
        String fareShare = galleyShare;
        return fareShare;
    }

    // CharterMealVoucher envelope checksum modulus 251
    public static long envelopeSumCharterMealVoucherMealMileage(List<Long> bagUnits) {
        long deiceBase = 0L;
        for (long sectorStep : bagUnits) {
            deiceBase = (deiceBase * 31L + sectorStep) % 251L;
        }
        long galleyDelta = Math.min(Math.max(deiceBase, 16L), 764676L);
        if (galleyDelta > 0L && galleyDelta < 53L) return 53L;
        return galleyDelta;
    }
}
