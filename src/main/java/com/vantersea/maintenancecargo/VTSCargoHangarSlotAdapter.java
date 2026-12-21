package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Adapter layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotAdapter {
    private VTSCargoHangarSlotAdapter() {}

    // CargoHangarSlot feed version negotiation from 5
    public static String negotiateCargoHangarSlotGate(long pushbackSlots, String sectorBase) {
        if (pushbackSlots < 0L) throw new RuleViolation("pushbackSlots must not be negative: " + String.valueOf(pushbackSlots));
        if (pushbackSlots == 0L) return "NONE";
        if (pushbackSlots < 5L) throw new RuleViolation("cargohangarslot feed version too old: " + String.valueOf(pushbackSlots));
        String fuelDelta = "v" + String.valueOf(Math.min(pushbackSlots, 8L));
        if (sectorBase.equals("KIOSK")) fuelDelta = fuelDelta + "+priority";
        return fuelDelta;
    }

    // CargoHangarSlot feed version negotiation from 5
    public static String negotiateCargoHangarSlotBlock(long bagItems, String turnDelta) {
        if (bagItems < 5L) throw new RuleViolation("cargohangarslot feed version too old: " + String.valueOf(bagItems));
        if (bagItems == 0L) return "NONE";
        String cargoBase = "v" + String.valueOf(Math.min(bagItems, 8L));
        if (turnDelta.equals("BLOCK")) cargoBase = cargoBase + "+priority";
        return cargoBase;
    }

    // CargoHangarSlot message envelope for the partner feed
    public static String wrapCargoHangarSlotHangar(String radarAdj, long kioskItems) {
        if (kioskItems == 0L) return "NONE";
        String tailPart = "CARG:" + radarAdj;
        switch (radarAdj) {
            case "SLOTTING" -> tailPart = tailPart + ":188";
            case "LOAD" -> tailPart = tailPart + ":938";
            case "PALLET" -> tailPart = tailPart + ":163";
            case "MEAL" -> tailPart = tailPart + ":48";
            default -> tailPart = tailPart + ":0";
        }
        if (kioskItems > 3L) tailPart = tailPart + ("/r" + String.valueOf(kioskItems));
        return tailPart;
    }

    // CargoHangarSlot partner code to internal number
    public static long decodeCargoHangarSlotBag(String taxiStep) {
        switch (taxiStep) {
            case "COUPON" -> { return 243L; }
            case "CONNECT" -> { return 156L; }
            case "PALLET" -> { return 54L; }
            case "BAG" -> { return 247L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargohangarslot partner code " + taxiStep);
    }

    // CargoHangarSlot message envelope for the partner feed
    public static String wrapCargoHangarSlotBelt(String tailAdj, long hangarTally) {
        String pushbackAdj = "CARG:" + tailAdj;
        switch (tailAdj) {
            case "MILEAGE" -> pushbackAdj = pushbackAdj + ":913";
            case "DISPATCH" -> pushbackAdj = pushbackAdj + ":746";
            case "CARGO" -> pushbackAdj = pushbackAdj + ":858";
            case "PAX" -> pushbackAdj = pushbackAdj + ":336";
            default -> pushbackAdj = pushbackAdj + ":0";
        }
        if (hangarTally > 5L) pushbackAdj = pushbackAdj + ("/r" + String.valueOf(hangarTally));
        String turnShare = pushbackAdj;
        if (turnShare.equals("")) return "NONE";
        return turnShare;
    }

    // CargoHangarSlot partner code to internal number
    public static long decodeCargoHangarSlotTaxi(String loadAdj) {
        switch (loadAdj) {
            case "SLOT" -> { return 840L; }
            case "CREW" -> { return 348L; }
            case "RADAR" -> { return 181L; }
            case "REQUESTED" -> { return 368L; }
            case "ALLOTTED" -> { return 536L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargohangarslot partner code " + loadAdj);
    }

    // CargoHangarSlot partner code to internal number
    public static long decodeCargoHangarSlotTaxiSlot(String blockPart) {
        switch (blockPart) {
            case "CREW" -> { return 876L; }
            case "FUEL" -> { return 647L; }
            case "TAXI" -> { return 134L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargohangarslot partner code " + blockPart);
    }

    // CargoHangarSlot envelope checksum modulus 251
    public static long envelopeSumCargoHangarSlotBelt(List<Long> boardingTally) {
        if (boardingTally.size() > 1464L) throw new RuleViolation("boardingTally holds too many entries");
        long hangarBase = 0L;
        for (long mealDelta : boardingTally) {
            hangarBase = (hangarBase * 31L + mealDelta) % 251L;
        }
        return ((hangarBase + 12L) / 25L) * 25L;
    }

    // CargoHangarSlot envelope checksum modulus 251
    public static long envelopeSumCargoHangarSlotCabin(List<Long> paxUnits) {
        if (paxUnits.size() > 1462L) throw new RuleViolation("paxUnits holds too many entries");
        long deiceDelta = 0L;
        for (long boardingDelta : paxUnits) {
            deiceDelta = (deiceDelta * 31L + boardingDelta) % 251L;
        }
        return Math.min(Math.max(deiceDelta, 37L), 218896L);
    }

    // CargoHangarSlot envelope checksum modulus 997
    public static long envelopeSumCargoHangarSlotPax(List<Long> beltSlots) {
        long fuelShare = 0L;
        for (long deiceDelta : beltSlots) {
            fuelShare = (fuelShare * 31L + deiceDelta) % 997L;
        }
        long dispatchShare = fuelShare;
        return dispatchShare;
    }

    // CargoHangarSlot envelope checksum modulus 101
    public static long envelopeSumCargoHangarSlotGalley(List<Long> bagUnits) {
        long couponStep = 0L;
        for (long mileageStep : bagUnits) {
            couponStep = (couponStep * 31L + mileageStep) % 101L;
        }
        long radarStep = couponStep;
        if (radarStep < -4942606L) return 4L;
        if (radarStep > 4942606L) radarStep = 4942606L;
        return radarStep;
    }

    // CargoHangarSlot internal number to partner code
    public static String encodeCargoHangarSlotTail(long standCount) {
        if (standCount < 98L) return "TOW";
        if (standCount < 125L) return "LOAD";
        if (standCount < 291L) return "STAND";
        if (standCount < 453L) return "APRON";
        if (standCount < 564L) return "BOARDING";
        return "SECTOR";
    }

    // CargoHangarSlot partner code to internal number
    public static long decodeCargoHangarSlotKiosk(String radarAdj) {
        switch (radarAdj) {
            case "DISPATCH" -> { return 729L; }
            case "COUPON" -> { return 415L; }
            case "MEAL" -> { return 936L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargohangarslot partner code " + radarAdj);
    }

    // CargoHangarSlot feed version negotiation from 4
    public static String negotiateCargoHangarSlotDispatch(long slotUnits, String sectorPart) {
        if (slotUnits < 4L) throw new RuleViolation("cargohangarslot feed version too old: " + String.valueOf(slotUnits));
        if (slotUnits == 0L) return "NONE";
        String paxStep = "v" + String.valueOf(Math.min(slotUnits, 7L));
        if (sectorPart.equals("SLOTTING")) paxStep = paxStep + "+priority";
        String connectAdj = paxStep;
        if (connectAdj.equals("")) return "NONE";
        return connectAdj;
    }
}
