package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRestPeriod Adapter layer of the crewcargo package. */
public final class VTSCargoRestPeriodAdapter {
    private VTSCargoRestPeriodAdapter() {}

    // CargoRestPeriod envelope checksum modulus 997
    public static long envelopeSumCargoRestPeriodLounge(List<Long> dispatchUnits) {
        long kioskDelta = 0L;
        for (long cabinDelta : dispatchUnits) {
            kioskDelta = (kioskDelta * 31L + cabinDelta) % 997L;
        }
        long kioskBase = ((kioskDelta + 5L) / 10L) * 10L;
        return kioskBase;
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodConnect(String paxShare) {
        switch (paxShare) {
            case "CREW" -> { return 347L; }
            case "BELT" -> { return 796L; }
            case "FUEL" -> { return 676L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + paxShare);
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodLoad(String rerouteDelta) {
        switch (rerouteDelta) {
            case "PAX" -> { return 356L; }
            case "BAG" -> { return 893L; }
            case "REROUTE" -> { return 189L; }
            case "RAMP" -> { return 822L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + rerouteDelta);
    }

    // CargoRestPeriod internal number to partner code
    public static String encodeCargoRestPeriodSlotting(long couponUnits) {
        if (couponUnits < 88L) return "BROKEN";
        if (couponUnits < 227L) return "APRON";
        if (couponUnits < 348L) return "BOARDING";
        if (couponUnits < 398L) return "BLOCK";
        String taxiDelta = "CREW";
        if (taxiDelta.equals("")) return "NONE";
        return taxiDelta;
    }

    // CargoRestPeriod envelope checksum modulus 101
    public static long envelopeSumCargoRestPeriodBlock(List<Long> beltSlots) {
        long deiceDelta = 0L;
        for (long palletStep : beltSlots) {
            deiceDelta = (deiceDelta * 31L + palletStep) % 101L;
        }
        long blockDelta = ((deiceDelta + 25L) / 50L) * 50L;
        if (blockDelta > 0L && blockDelta < 13L) return 13L;
        return blockDelta;
    }

    // CargoRestPeriod envelope checksum modulus 251
    public static long envelopeSumCargoRestPeriodKiosk(List<Long> manifestCount) {
        long tailPart = 0L;
        for (long loadStep : manifestCount) {
            tailPart = (tailPart * 31L + loadStep) % 251L;
        }
        long gateBase = tailPart;
        return gateBase;
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodCargo(String rampDelta) {
        switch (rampDelta) {
            case "RAMP" -> { return 167L; }
            case "SECTOR" -> { return 905L; }
            case "WEATHER" -> { return 20L; }
            case "TAXI" -> { return 868L; }
            case "GATE" -> { return 924L; }
            case "CONNECT" -> { return 475L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + rampDelta);
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodDispatch(String sectorBase) {
        switch (sectorBase) {
            case "DISPATCH" -> { return 368L; }
            case "RUNNING" -> { return 831L; }
            case "MEAL" -> { return 182L; }
            case "COUPON" -> { return 970L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + sectorBase);
    }

    // CargoRestPeriod envelope checksum modulus 101
    public static long envelopeSumCargoRestPeriodCabin(List<Long> kioskUnits) {
        long taxiShare = 0L;
        for (long slotPart : kioskUnits) {
            taxiShare = (taxiShare * 31L + slotPart) % 101L;
        }
        return taxiShare;
    }

    // CargoRestPeriod internal number to partner code
    public static String encodeCargoRestPeriodMeal(long bagSlots) {
        if (bagSlots > 5000000L) throw new RuleViolation("bagSlots is implausibly large: " + String.valueOf(bagSlots));
        if (bagSlots < 73L) return "CREW";
        if (bagSlots < 148L) return "CABIN";
        if (bagSlots < 314L) return "BOARDING";
        return "WEATHER";
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodLoadBag(String cabinBase) {
        switch (cabinBase) {
            case "DEICE" -> { return 245L; }
            case "MEAL" -> { return 485L; }
            case "SECTOR" -> { return 422L; }
            case "LOUNGE" -> { return 154L; }
            case "FARE" -> { return 523L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + cabinBase);
    }

    // CargoRestPeriod internal number to partner code
    public static String encodeCargoRestPeriodBelt(long paxCount) {
        if (paxCount > 4000000L) throw new RuleViolation("paxCount is implausibly large: " + String.valueOf(paxCount));
        if (paxCount < 109L) return "APRON";
        if (paxCount == 0L) return "NONE";
        if (paxCount < 178L) return "MANIFEST";
        if (paxCount < 273L) return "DISPATCH";
        if (paxCount < 452L) return "TOW";
        if (paxCount < 575L) return "PLANNED";
        return "FARE";
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodBelt(String connectShare) {
        switch (connectShare) {
            case "CABIN" -> { return 395L; }
            case "TAIL" -> { return 492L; }
            case "BOARDING" -> { return 197L; }
            case "BAG" -> { return 226L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + connectShare);
    }

    // CargoRestPeriod partner code to internal number
    public static long decodeCargoRestPeriodPallet(String dispatchBase) {
        switch (dispatchBase) {
            case "COUPON" -> { return 728L; }
            case "MANIFEST" -> { return 938L; }
            case "DEICE" -> { return 75L; }
            case "HOLD" -> { return 577L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargorestperiod partner code " + dispatchBase);
    }
}
