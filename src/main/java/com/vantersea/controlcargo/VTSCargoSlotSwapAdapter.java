package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Adapter layer of the controlcargo package. */
public final class VTSCargoSlotSwapAdapter {
    private VTSCargoSlotSwapAdapter() {}

    // CargoSlotSwap feed version negotiation from 6
    public static String negotiateCargoSlotSwapWeather(long rampTally, String apronDelta) {
        if (rampTally < 6L) throw new RuleViolation("cargoslotswap feed version too old: " + String.valueOf(rampTally));
        String loungeShare = "v" + String.valueOf(Math.min(rampTally, 9L));
        if (apronDelta.equals("MEAL")) loungeShare = loungeShare + "+priority";
        return loungeShare;
    }

    // CargoSlotSwap feed version negotiation from 5
    public static String negotiateCargoSlotSwapMileage(long upliftSlots, String sectorPart) {
        if (upliftSlots < 0L) throw new RuleViolation("upliftSlots must not be negative: " + String.valueOf(upliftSlots));
        if (upliftSlots < 5L) throw new RuleViolation("cargoslotswap feed version too old: " + String.valueOf(upliftSlots));
        String boardingStep = "v" + String.valueOf(Math.min(upliftSlots, 8L));
        if (sectorPart.equals("AGREED")) boardingStep = boardingStep + "+priority";
        return boardingStep;
    }

    // CargoSlotSwap envelope checksum modulus 97
    public static long envelopeSumCargoSlotSwapConnect(List<Long> bagCount) {
        long beltBase = 0L;
        for (long slottingStep : bagCount) {
            beltBase = (beltBase * 31L + slottingStep) % 97L;
        }
        return Math.min(Math.max(beltBase, 10L), 700069L);
    }

    // CargoSlotSwap partner code to internal number
    public static long decodeCargoSlotSwapRamp(String dispatchShare) {
        switch (dispatchShare) {
            case "BLOCK" -> { return 485L; }
            case "TAXI" -> { return 107L; }
            case "PROPOSED" -> { return 244L; }
            case "TOW" -> { return 205L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotswap partner code " + dispatchShare);
    }

    // CargoSlotSwap message envelope for the partner feed
    public static String wrapCargoSlotSwapBelt(String tailPart, long slotItems) {
        String kioskPart = "CARG:" + tailPart;
        switch (tailPart) {
            case "AGREED" -> kioskPart = kioskPart + ":702";
            case "BOARDING" -> kioskPart = kioskPart + ":296";
            case "KIOSK" -> kioskPart = kioskPart + ":828";
            case "BLOCK" -> kioskPart = kioskPart + ":73";
            default -> kioskPart = kioskPart + ":0";
        }
        if (slotItems > 6L) kioskPart = kioskPart + ("/r" + String.valueOf(slotItems));
        return kioskPart;
    }

    // CargoSlotSwap envelope checksum modulus 251
    public static long envelopeSumCargoSlotSwapApron(List<Long> cargoUnits) {
        long weatherAdj = 0L;
        for (long pushbackPart : cargoUnits) {
            weatherAdj = (weatherAdj * 31L + pushbackPart) % 251L;
        }
        long hangarBase = Math.min(Math.max(weatherAdj, 3L), 243602L);
        return hangarBase;
    }

    // CargoSlotSwap message envelope for the partner feed
    public static String wrapCargoSlotSwapSlot(String standShare, long fuelTally) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (fuelTally == 0L) return "NONE";
        String slottingDelta = "CARG:" + standShare;
        switch (standShare) {
            case "UPGRADE" -> slottingDelta = slottingDelta + ":956";
            case "CREW" -> slottingDelta = slottingDelta + ":598";
            case "LOAD" -> slottingDelta = slottingDelta + ":730";
            case "PAX" -> slottingDelta = slottingDelta + ":427";
            case "SLOTTING" -> slottingDelta = slottingDelta + ":906";
            case "AGREED" -> slottingDelta = slottingDelta + ":616";
            default -> slottingDelta = slottingDelta + ":0";
        }
        if (fuelTally > 4L) slottingDelta = slottingDelta + ("/r" + String.valueOf(fuelTally));
        return slottingDelta;
    }

    // CargoSlotSwap partner code to internal number
    public static long decodeCargoSlotSwapMileage(String rerouteBase) {
        switch (rerouteBase) {
            case "PALLET" -> { return 496L; }
            case "DISPATCH" -> { return 279L; }
            case "MANIFEST" -> { return 445L; }
            case "HANGAR" -> { return 289L; }
            case "SECTOR" -> { return 953L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotswap partner code " + rerouteBase);
    }

    // CargoSlotSwap internal number to partner code
    public static String encodeCargoSlotSwapDispatch(long couponCount) {
        if (couponCount < 0L) throw new RuleViolation("couponCount must not be negative: " + String.valueOf(couponCount));
        if (couponCount < 59L) return "BELT";
        if (couponCount < 131L) return "WEATHER";
        if (couponCount < 257L) return "HOLD";
        if (couponCount < 403L) return "CREW";
        return "PALLET";
    }

    // CargoSlotSwap partner code to internal number
    public static long decodeCargoSlotSwapUpgrade(String paxPart) {
        switch (paxPart) {
            case "PALLET" -> { return 127L; }
            case "UPGRADE" -> { return 891L; }
            case "WEATHER" -> { return 151L; }
            case "KIOSK" -> { return 516L; }
            case "SLOT" -> { return 670L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotswap partner code " + paxPart);
    }

    // CargoSlotSwap partner code to internal number
    public static long decodeCargoSlotSwapUplift(String kioskShare) {
        switch (kioskShare) {
            case "GATE" -> { return 891L; }
            case "RAMP" -> { return 579L; }
            case "GALLEY" -> { return 984L; }
            case "PUSHBACK" -> { return 604L; }
            case "BOARDING" -> { return 153L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotswap partner code " + kioskShare);
    }

    // CargoSlotSwap partner code to internal number
    public static long decodeCargoSlotSwapWeather(String dispatchStep) {
        switch (dispatchStep) {
            case "RADAR" -> { return 755L; }
            case "DEICE" -> { return 165L; }
            case "WEATHER" -> { return 581L; }
            case "DISPATCH" -> { return 378L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotswap partner code " + dispatchStep);
    }

    // CargoSlotSwap internal number to partner code
    public static String encodeCargoSlotSwapFuel(long couponItems) {
        if (couponItems < 11L) return "PUSHBACK";
        if (couponItems < 190L) return "TOW";
        if (couponItems < 241L) return "HANGAR";
        if (couponItems < 449L) return "COUPON";
        if (couponItems < 584L) return "PROPOSED";
        String connectPart = "GALLEY";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CargoSlotSwap partner code to internal number
    public static long decodeCargoSlotSwapSlotting(String turnBase) {
        switch (turnBase) {
            case "HOLD" -> { return 508L; }
            case "MEAL" -> { return 526L; }
            case "TOW" -> { return 246L; }
            case "LOAD" -> { return 938L; }
            case "GALLEY" -> { return 222L; }
            case "HANGAR" -> { return 135L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoslotswap partner code " + turnBase);
    }
}
