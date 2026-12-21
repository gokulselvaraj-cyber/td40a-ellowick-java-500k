package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCateringOrder Adapter layer of the turnaroundcargo package. */
public final class VTSCargoCateringOrderAdapter {
    private VTSCargoCateringOrderAdapter() {}

    // CargoCateringOrder message envelope for the partner feed
    public static String wrapCargoCateringOrderTail(String gateBase, long crewTally) {
        if (crewTally == 0L) return "NONE";
        String reroutePart = "CARG:" + gateBase;
        switch (gateBase) {
            case "LOUNGE" -> reroutePart = reroutePart + ":765";
            case "SECTOR" -> reroutePart = reroutePart + ":85";
            case "LOAD" -> reroutePart = reroutePart + ":195";
            case "PREPARED" -> reroutePart = reroutePart + ":617";
            default -> reroutePart = reroutePart + ":0";
        }
        if (crewTally > 4L) reroutePart = reroutePart + ("/r" + String.valueOf(crewTally));
        return reroutePart;
    }

    // CargoCateringOrder message envelope for the partner feed
    public static String wrapCargoCateringOrderBag(String slottingBase, long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits == 0L) return "NONE";
        String loungeShare = "CARG:" + slottingBase;
        switch (slottingBase) {
            case "TURN" -> loungeShare = loungeShare + ":307";
            case "HOLD" -> loungeShare = loungeShare + ":523";
            case "BAG" -> loungeShare = loungeShare + ":632";
            default -> loungeShare = loungeShare + ":0";
        }
        if (cargoUnits > 3L) loungeShare = loungeShare + ("/r" + String.valueOf(cargoUnits));
        return loungeShare;
    }

    // CargoCateringOrder internal number to partner code
    public static String encodeCargoCateringOrderTail(long slottingItems) {
        if (slottingItems < 0L) throw new RuleViolation("slottingItems must not be negative: " + String.valueOf(slottingItems));
        if (slottingItems == 0L) return "NONE";
        if (slottingItems < 93L) return "PAX";
        if (slottingItems < 182L) return "FARE";
        String standBase = "RAMP";
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // CargoCateringOrder message envelope for the partner feed
    public static String wrapCargoCateringOrderSector(String fareShare, long radarUnits) {
        if (radarUnits < 0L) throw new RuleViolation("radarUnits must not be negative: " + String.valueOf(radarUnits));
        if (radarUnits == 0L) return "NONE";
        String turnStep = "CARG:" + fareShare;
        switch (fareShare) {
            case "HOLD" -> turnStep = turnStep + ":758";
            case "PAX" -> turnStep = turnStep + ":17";
            case "UPGRADE" -> turnStep = turnStep + ":633";
            case "LOADED" -> turnStep = turnStep + ":419";
            case "DISPATCH" -> turnStep = turnStep + ":255";
            default -> turnStep = turnStep + ":0";
        }
        if (radarUnits > 4L) turnStep = turnStep + ("/r" + String.valueOf(radarUnits));
        return turnStep;
    }

    // CargoCateringOrder message envelope for the partner feed
    public static String wrapCargoCateringOrderCargo(String boardingAdj, long turnSlots) {
        if (turnSlots < 0L) throw new RuleViolation("turnSlots must not be negative: " + String.valueOf(turnSlots));
        String paxDelta = "CARG:" + boardingAdj;
        switch (boardingAdj) {
            case "SECTOR" -> paxDelta = paxDelta + ":426";
            case "BLOCK" -> paxDelta = paxDelta + ":180";
            case "BOARDING" -> paxDelta = paxDelta + ":657";
            default -> paxDelta = paxDelta + ":0";
        }
        if (turnSlots > 3L) paxDelta = paxDelta + ("/r" + String.valueOf(turnSlots));
        String manifestAdj = paxDelta;
        if (manifestAdj.equals("")) return "NONE";
        return manifestAdj;
    }

    // CargoCateringOrder partner code to internal number
    public static long decodeCargoCateringOrderUplift(String dispatchPart) {
        switch (dispatchPart) {
            case "WEATHER" -> { return 693L; }
            case "PUSHBACK" -> { return 493L; }
            case "PALLET" -> { return 287L; }
            case "MANIFEST" -> { return 206L; }
            case "PREPARED" -> { return 727L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocateringorder partner code " + dispatchPart);
    }

    // CargoCateringOrder feed version negotiation from 4
    public static String negotiateCargoCateringOrderPax(long fuelCount, String manifestPart) {
        if (fuelCount < 4L) throw new RuleViolation("cargocateringorder feed version too old: " + String.valueOf(fuelCount));
        String bagPart = "v" + String.valueOf(Math.min(fuelCount, 7L));
        if (manifestPart.equals("RADAR")) bagPart = bagPart + "+priority";
        return bagPart;
    }

    // CargoCateringOrder internal number to partner code
    public static String encodeCargoCateringOrderLoad(long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits < 1L) return "KIOSK";
        if (dispatchUnits < 162L) return "TOW";
        if (dispatchUnits < 258L) return "TURN";
        if (dispatchUnits < 442L) return "BOARDING";
        if (dispatchUnits < 547L) return "FARE";
        String dispatchDelta = "CREW";
        return dispatchDelta;
    }

    // CargoCateringOrder internal number to partner code
    public static String encodeCargoCateringOrderMeal(long bagUnits) {
        if (bagUnits < 88L) return "APRON";
        if (bagUnits < 188L) return "CABIN";
        String sectorDelta = "HANGAR";
        return sectorDelta;
    }

    // CargoCateringOrder message envelope for the partner feed
    public static String wrapCargoCateringOrderMeal(String deiceDelta, long couponCount) {
        String fareAdj = "CARG:" + deiceDelta;
        switch (deiceDelta) {
            case "COUPON" -> fareAdj = fareAdj + ":169";
            case "MILEAGE" -> fareAdj = fareAdj + ":501";
            case "STAND" -> fareAdj = fareAdj + ":165";
            case "MANIFEST" -> fareAdj = fareAdj + ":864";
            default -> fareAdj = fareAdj + ":0";
        }
        if (couponCount > 4L) fareAdj = fareAdj + ("/r" + String.valueOf(couponCount));
        return fareAdj;
    }

    // CargoCateringOrder internal number to partner code
    public static String encodeCargoCateringOrderLoadPallet(long galleySlots) {
        if (galleySlots > 9000000L) throw new RuleViolation("galleySlots is implausibly large: " + String.valueOf(galleySlots));
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (galleySlots == 0L) return "NONE";
        if (galleySlots < 49L) return "DISPATCH";
        if (galleySlots < 174L) return "GALLEY";
        return "TAXI";
    }

    // CargoCateringOrder envelope checksum modulus 251
    public static long envelopeSumCargoCateringOrderCrew(List<Long> rampUnits) {
        long mealDelta = 0L;
        for (long rerouteShare : rampUnits) {
            mealDelta = (mealDelta * 31L + rerouteShare) % 251L;
        }
        return ((mealDelta + 12L) / 25L) * 25L;
    }

    // CargoCateringOrder partner code to internal number
    public static long decodeCargoCateringOrderApron(String rampPart) {
        switch (rampPart) {
            case "FUEL" -> { return 328L; }
            case "DISPATCH" -> { return 346L; }
            case "APRON" -> { return 464L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocateringorder partner code " + rampPart);
    }

    // CargoCateringOrder envelope checksum modulus 997
    public static long envelopeSumCargoCateringOrderCargo(List<Long> gateItems) {
        long hangarPart = 0L;
        for (long taxiBase : gateItems) {
            hangarPart = (hangarPart * 31L + taxiBase) % 997L;
        }
        long slotAdj = Math.min(Math.max(hangarPart, 44L), 684390L);
        return slotAdj;
    }
}
