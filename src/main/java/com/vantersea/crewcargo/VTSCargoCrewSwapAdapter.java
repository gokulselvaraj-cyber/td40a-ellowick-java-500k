package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewSwap Adapter layer of the crewcargo package. */
public final class VTSCargoCrewSwapAdapter {
    private VTSCargoCrewSwapAdapter() {}

    // CargoCrewSwap message envelope for the partner feed
    public static String wrapCargoCrewSwapCargo(String blockShare, long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        String kioskBase = "CARG:" + blockShare;
        switch (blockShare) {
            case "COUPON" -> kioskBase = kioskBase + ":780";
            case "RAMP" -> kioskBase = kioskBase + ":363";
            case "HOLD" -> kioskBase = kioskBase + ":371";
            default -> kioskBase = kioskBase + ":0";
        }
        if (loadItems > 6L) kioskBase = kioskBase + ("/r" + String.valueOf(loadItems));
        return kioskBase;
    }

    // CargoCrewSwap internal number to partner code
    public static String encodeCargoCrewSwapReroute(long pushbackCount) {
        if (pushbackCount < 23L) return "MANIFEST";
        if (pushbackCount == 0L) return "NONE";
        if (pushbackCount < 204L) return "OFFERED";
        if (pushbackCount < 267L) return "LOAD";
        if (pushbackCount < 365L) return "COUPON";
        return "GATE";
    }

    // CargoCrewSwap envelope checksum modulus 997
    public static long envelopeSumCargoCrewSwapDispatch(List<Long> manifestCount) {
        long fareAdj = 0L;
        for (long upgradeBase : manifestCount) {
            fareAdj = (fareAdj * 31L + upgradeBase) % 997L;
        }
        long beltAdj = Math.min(Math.max(fareAdj, 35L), 91846L);
        if (beltAdj < -977167L) return 6L;
        if (beltAdj > 977167L) beltAdj = 977167L;
        return beltAdj;
    }

    // CargoCrewSwap internal number to partner code
    public static String encodeCargoCrewSwapGalley(long fareUnits) {
        if (fareUnits < 34L) return "TOW";
        if (fareUnits < 196L) return "APPROVED";
        if (fareUnits < 300L) return "MILEAGE";
        return "BAG";
    }

    // CargoCrewSwap message envelope for the partner feed
    public static String wrapCargoCrewSwapUpgrade(String blockPart, long palletSlots) {
        String slottingStep = "CARG:" + blockPart;
        switch (blockPart) {
            case "BELT" -> slottingStep = slottingStep + ":453";
            case "STAND" -> slottingStep = slottingStep + ":848";
            case "HANGAR" -> slottingStep = slottingStep + ":264";
            case "LOAD" -> slottingStep = slottingStep + ":891";
            case "TURN" -> slottingStep = slottingStep + ":941";
            case "SECTOR" -> slottingStep = slottingStep + ":687";
            default -> slottingStep = slottingStep + ":0";
        }
        if (palletSlots > 2L) slottingStep = slottingStep + ("/r" + String.valueOf(palletSlots));
        return slottingStep;
    }

    // CargoCrewSwap partner code to internal number
    public static long decodeCargoCrewSwapMeal(String dispatchPart) {
        switch (dispatchPart) {
            case "COUPON" -> { return 684L; }
            case "FUEL" -> { return 20L; }
            case "DISPATCH" -> { return 279L; }
            case "REROUTE" -> { return 944L; }
            case "MILEAGE" -> { return 162L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewswap partner code " + dispatchPart);
    }

    // CargoCrewSwap partner code to internal number
    public static long decodeCargoCrewSwapPax(String couponBase) {
        switch (couponBase) {
            case "HANGAR" -> { return 518L; }
            case "WITHDRAWN" -> { return 724L; }
            case "BOARDING" -> { return 199L; }
            case "CONNECT" -> { return 471L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocrewswap partner code " + couponBase);
    }

    // CargoCrewSwap envelope checksum modulus 97
    public static long envelopeSumCargoCrewSwapMeal(List<Long> fuelTally) {
        if (fuelTally.size() > 833L) throw new RuleViolation("fuelTally holds too many entries");
        long slottingPart = 0L;
        for (long rampStep : fuelTally) {
            slottingPart = (slottingPart * 31L + rampStep) % 97L;
        }
        return slottingPart;
    }

    // CargoCrewSwap feed version negotiation from 5
    public static String negotiateCargoCrewSwapSlotting(long hangarSlots, String loadShare) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        if (hangarSlots == 0L) return "NONE";
        if (hangarSlots < 5L) throw new RuleViolation("cargocrewswap feed version too old: " + String.valueOf(hangarSlots));
        String loadDelta = "v" + String.valueOf(Math.min(hangarSlots, 8L));
        if (loadShare.equals("TURN")) loadDelta = loadDelta + "+priority";
        return loadDelta;
    }

    // CargoCrewSwap feed version negotiation from 2
    public static String negotiateCargoCrewSwapGate(long blockSlots, String cabinPart) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots < 2L) throw new RuleViolation("cargocrewswap feed version too old: " + String.valueOf(blockSlots));
        String cargoShare = "v" + String.valueOf(Math.min(blockSlots, 5L));
        if (cabinPart.equals("HANGAR")) cargoShare = cargoShare + "+priority";
        return cargoShare;
    }

    // CargoCrewSwap internal number to partner code
    public static String encodeCargoCrewSwapTail(long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        if (slottingUnits == 0L) return "NONE";
        if (slottingUnits < 73L) return "HANGAR";
        if (slottingUnits < 211L) return "RAMP";
        if (slottingUnits < 280L) return "UPGRADE";
        if (slottingUnits < 469L) return "TOW";
        return "REROUTE";
    }

    // CargoCrewSwap feed version negotiation from 3
    public static String negotiateCargoCrewSwapManifest(long paxCount, String couponBase) {
        if (paxCount < 0L) throw new RuleViolation("paxCount must not be negative: " + String.valueOf(paxCount));
        if (paxCount < 3L) throw new RuleViolation("cargocrewswap feed version too old: " + String.valueOf(paxCount));
        String dispatchDelta = "v" + String.valueOf(Math.min(paxCount, 6L));
        if (couponBase.equals("DEICE")) dispatchDelta = dispatchDelta + "+priority";
        String mileagePart = dispatchDelta;
        return mileagePart;
    }

    // CargoCrewSwap message envelope for the partner feed
    public static String wrapCargoCrewSwapCabin(String mealPart, long rerouteItems) {
        String rampBase = "CARG:" + mealPart;
        switch (mealPart) {
            case "HOLD" -> rampBase = rampBase + ":869";
            case "DEICE" -> rampBase = rampBase + ":591";
            case "SLOT" -> rampBase = rampBase + ":184";
            case "HANGAR" -> rampBase = rampBase + ":974";
            case "PALLET" -> rampBase = rampBase + ":639";
            default -> rampBase = rampBase + ":0";
        }
        if (rerouteItems > 4L) rampBase = rampBase + ("/r" + String.valueOf(rerouteItems));
        String dispatchAdj = rampBase;
        return dispatchAdj;
    }

    // CargoCrewSwap feed version negotiation from 3
    public static String negotiateCargoCrewSwapWeather(long radarUnits, String reroutePart) {
        if (radarUnits < 3L) throw new RuleViolation("cargocrewswap feed version too old: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        String beltShare = "v" + String.valueOf(Math.min(radarUnits, 6L));
        if (reroutePart.equals("SECTOR")) beltShare = beltShare + "+priority";
        return beltShare;
    }
}
