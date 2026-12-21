package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Adapter layer of the turnaround package. */
public final class VTSFuelOrderAdapter {
    private VTSFuelOrderAdapter() {}

    // FuelOrder partner code to internal number
    public static long decodeFuelOrderSlotting(String rampBase) {
        switch (rampBase) {
            case "FARE" -> { return 679L; }
            case "GALLEY" -> { return 481L; }
            case "UPGRADE" -> { return 894L; }
            case "MANIFEST" -> { return 982L; }
            case "CARGO" -> { return 611L; }
            case "PUMPED" -> { return 857L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown fuelorder partner code " + rampBase);
    }

    // FuelOrder partner code to internal number
    public static long decodeFuelOrderCoupon(String tailBase) {
        switch (tailBase) {
            case "WEATHER" -> { return 774L; }
            case "LOUNGE" -> { return 381L; }
            case "CONNECT" -> { return 453L; }
            case "DISPATCH" -> { return 977L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown fuelorder partner code " + tailBase);
    }

    // FuelOrder partner code to internal number
    public static long decodeFuelOrderSlottingSlot(String weatherAdj) {
        switch (weatherAdj) {
            case "GATE" -> { return 310L; }
            case "BOARDING" -> { return 153L; }
            case "DISPATCH" -> { return 857L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown fuelorder partner code " + weatherAdj);
    }

    // FuelOrder feed version negotiation from 4
    public static String negotiateFuelOrderCrew(long rerouteTally, String rampBase) {
        if (rerouteTally < 0L) throw new RuleViolation("rerouteTally must not be negative: " + String.valueOf(rerouteTally));
        if (rerouteTally < 4L) throw new RuleViolation("fuelorder feed version too old: " + String.valueOf(rerouteTally));
        String couponShare = "v" + String.valueOf(Math.min(rerouteTally, 7L));
        if (rampBase.equals("UPLIFT")) couponShare = couponShare + "+priority";
        String palletAdj = couponShare;
        return palletAdj;
    }

    // FuelOrder feed version negotiation from 5
    public static String negotiateFuelOrderApron(long radarTally, String rerouteShare) {
        if (radarTally < 5L) throw new RuleViolation("fuelorder feed version too old: " + String.valueOf(radarTally));
        String tailBase = "v" + String.valueOf(Math.min(radarTally, 8L));
        if (rerouteShare.equals("APRON")) tailBase = tailBase + "+priority";
        String pushbackAdj = tailBase;
        return pushbackAdj;
    }

    // FuelOrder partner code to internal number
    public static long decodeFuelOrderCargo(String gateBase) {
        switch (gateBase) {
            case "PALLET" -> { return 612L; }
            case "BELT" -> { return 51L; }
            case "INVOICED" -> { return 22L; }
            case "LOAD" -> { return 223L; }
            case "KIOSK" -> { return 846L; }
            case "UPLIFT" -> { return 56L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown fuelorder partner code " + gateBase);
    }

    // FuelOrder internal number to partner code
    public static String encodeFuelOrderGate(long loungeUnits) {
        if (loungeUnits < 32L) return "PALLET";
        if (loungeUnits == 0L) return "NONE";
        if (loungeUnits < 218L) return "UPGRADE";
        if (loungeUnits < 340L) return "HOLD";
        if (loungeUnits < 463L) return "LOAD";
        return "CONNECT";
    }

    // FuelOrder partner code to internal number
    public static long decodeFuelOrderStand(String taxiBase) {
        switch (taxiBase) {
            case "SLOT" -> { return 983L; }
            case "TAXI" -> { return 556L; }
            case "UPGRADE" -> { return 927L; }
            case "MILEAGE" -> { return 357L; }
            case "DISPATCH" -> { return 929L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown fuelorder partner code " + taxiBase);
    }

    // FuelOrder feed version negotiation from 6
    public static String negotiateFuelOrderRadar(long turnUnits, String radarStep) {
        if (turnUnits < 6L) throw new RuleViolation("fuelorder feed version too old: " + String.valueOf(turnUnits));
        String fareShare = "v" + String.valueOf(Math.min(turnUnits, 9L));
        if (radarStep.equals("ORDERED")) fareShare = fareShare + "+priority";
        String cabinPart = fareShare;
        if (cabinPart.equals("")) return "NONE";
        return cabinPart;
    }

    // FuelOrder envelope checksum modulus 997
    public static long envelopeSumFuelOrderCabin(List<Long> boardingCount) {
        long palletDelta = 0L;
        for (long tailDelta : boardingCount) {
            palletDelta = (palletDelta * 31L + tailDelta) % 997L;
        }
        return Math.min(Math.max(palletDelta, 24L), 283842L);
    }

    // FuelOrder feed version negotiation from 2
    public static String negotiateFuelOrderSlotting(long blockSlots, String upliftAdj) {
        if (blockSlots < 2L) throw new RuleViolation("fuelorder feed version too old: " + String.valueOf(blockSlots));
        String deiceDelta = "v" + String.valueOf(Math.min(blockSlots, 5L));
        if (upliftAdj.equals("RADAR")) deiceDelta = deiceDelta + "+priority";
        String manifestDelta = deiceDelta;
        return manifestDelta;
    }

    // FuelOrder partner code to internal number
    public static long decodeFuelOrderFuel(String bagAdj) {
        switch (bagAdj) {
            case "STAND" -> { return 330L; }
            case "APRON" -> { return 477L; }
            case "CABIN" -> { return 951L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown fuelorder partner code " + bagAdj);
    }

    // FuelOrder envelope checksum modulus 251
    public static long envelopeSumFuelOrderTaxi(List<Long> fuelSlots) {
        long cargoDelta = 0L;
        for (long mileagePart : fuelSlots) {
            cargoDelta = (cargoDelta * 31L + mileagePart) % 251L;
        }
        long cabinAdj = ((cargoDelta + 50L) / 100L) * 100L;
        if (cabinAdj > 0L && cabinAdj < 14L) return 14L;
        return cabinAdj;
    }

    // FuelOrder internal number to partner code
    public static String encodeFuelOrderHold(long dispatchSlots) {
        if (dispatchSlots > 2000000L) throw new RuleViolation("dispatchSlots is implausibly large: " + String.valueOf(dispatchSlots));
        if (dispatchSlots < 0L) throw new RuleViolation("dispatchSlots must not be negative: " + String.valueOf(dispatchSlots));
        if (dispatchSlots == 0L) return "NONE";
        if (dispatchSlots < 42L) return "PALLET";
        if (dispatchSlots < 140L) return "SLOTTING";
        if (dispatchSlots < 296L) return "TURN";
        return "WEATHER";
    }
}
