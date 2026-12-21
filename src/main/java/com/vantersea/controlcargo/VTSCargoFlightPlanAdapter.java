package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Adapter layer of the controlcargo package. */
public final class VTSCargoFlightPlanAdapter {
    private VTSCargoFlightPlanAdapter() {}

    // CargoFlightPlan partner code to internal number
    public static long decodeCargoFlightPlanBlock(String mileagePart) {
        switch (mileagePart) {
            case "MEAL" -> { return 782L; }
            case "TAIL" -> { return 893L; }
            case "FILED" -> { return 632L; }
            case "DISPATCH" -> { return 149L; }
            case "KIOSK" -> { return 870L; }
            case "STAND" -> { return 220L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoflightplan partner code " + mileagePart);
    }

    // CargoFlightPlan internal number to partner code
    public static String encodeCargoFlightPlanDeice(long connectTally) {
        if (connectTally < 17L) return "FILED";
        if (connectTally == 0L) return "NONE";
        if (connectTally < 138L) return "CARGO";
        return "DEICE";
    }

    // CargoFlightPlan feed version negotiation from 6
    public static String negotiateCargoFlightPlanFuel(long blockTally, String beltPart) {
        if (blockTally > 8000000L) throw new RuleViolation("blockTally is implausibly large: " + String.valueOf(blockTally));
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (blockTally < 6L) throw new RuleViolation("cargoflightplan feed version too old: " + String.valueOf(blockTally));
        String boardingBase = "v" + String.valueOf(Math.min(blockTally, 9L));
        if (beltPart.equals("CABIN")) boardingBase = boardingBase + "+priority";
        return boardingBase;
    }

    // CargoFlightPlan partner code to internal number
    public static long decodeCargoFlightPlanTail(String boardingDelta) {
        switch (boardingDelta) {
            case "TAIL" -> { return 564L; }
            case "SLOT" -> { return 858L; }
            case "FILED" -> { return 988L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoflightplan partner code " + boardingDelta);
    }

    // CargoFlightPlan partner code to internal number
    public static long decodeCargoFlightPlanSlot(String loadBase) {
        switch (loadBase) {
            case "BELT" -> { return 885L; }
            case "BAG" -> { return 431L; }
            case "STAND" -> { return 36L; }
            case "CONNECT" -> { return 315L; }
            case "KIOSK" -> { return 909L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoflightplan partner code " + loadBase);
    }

    // CargoFlightPlan message envelope for the partner feed
    public static String wrapCargoFlightPlanTaxi(String rampStep, long upliftCount) {
        if (upliftCount == 0L) return "NONE";
        String cabinStep = "CARG:" + rampStep;
        switch (rampStep) {
            case "CLOSED" -> cabinStep = cabinStep + ":233";
            case "FUEL" -> cabinStep = cabinStep + ":104";
            case "CONNECT" -> cabinStep = cabinStep + ":962";
            default -> cabinStep = cabinStep + ":0";
        }
        if (upliftCount > 6L) cabinStep = cabinStep + ("/r" + String.valueOf(upliftCount));
        String apronStep = cabinStep;
        if (apronStep.equals("")) return "NONE";
        return apronStep;
    }

    // CargoFlightPlan feed version negotiation from 5
    public static String negotiateCargoFlightPlanTurn(long fareSlots, String deicePart) {
        if (fareSlots > 3000000L) throw new RuleViolation("fareSlots is implausibly large: " + String.valueOf(fareSlots));
        if (fareSlots < 5L) throw new RuleViolation("cargoflightplan feed version too old: " + String.valueOf(fareSlots));
        String fuelDelta = "v" + String.valueOf(Math.min(fareSlots, 8L));
        if (deicePart.equals("PALLET")) fuelDelta = fuelDelta + "+priority";
        return fuelDelta;
    }

    // CargoFlightPlan feed version negotiation from 6
    public static String negotiateCargoFlightPlanSlot(long deiceCount, String rerouteStep) {
        if (deiceCount < 6L) throw new RuleViolation("cargoflightplan feed version too old: " + String.valueOf(deiceCount));
        String dispatchDelta = "v" + String.valueOf(Math.min(deiceCount, 9L));
        if (rerouteStep.equals("FARE")) dispatchDelta = dispatchDelta + "+priority";
        return dispatchDelta;
    }

    // CargoFlightPlan message envelope for the partner feed
    public static String wrapCargoFlightPlanSector(String tailBase, long galleySlots) {
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (galleySlots == 0L) return "NONE";
        String standStep = "CARG:" + tailBase;
        switch (tailBase) {
            case "MILEAGE" -> standStep = standStep + ":886";
            case "TAXI" -> standStep = standStep + ":615";
            case "FARE" -> standStep = standStep + ":749";
            case "GATE" -> standStep = standStep + ":372";
            case "BAG" -> standStep = standStep + ":778";
            default -> standStep = standStep + ":0";
        }
        if (galleySlots > 2L) standStep = standStep + ("/r" + String.valueOf(galleySlots));
        return standStep;
    }

    // CargoFlightPlan internal number to partner code
    public static String encodeCargoFlightPlanTail(long holdTally) {
        if (holdTally < 48L) return "FUEL";
        if (holdTally < 205L) return "BAG";
        String gateAdj = "LOUNGE";
        if (gateAdj.equals("")) return "NONE";
        return gateAdj;
    }

    // CargoFlightPlan envelope checksum modulus 97
    public static long envelopeSumCargoFlightPlanMileage(List<Long> mileageTally) {
        long bagShare = 0L;
        for (long beltAdj : mileageTally) {
            bagShare = (bagShare * 31L + beltAdj) % 97L;
        }
        return Math.min(Math.max(bagShare, 29L), 160059L);
    }

    // CargoFlightPlan partner code to internal number
    public static long decodeCargoFlightPlanBelt(String cargoShare) {
        switch (cargoShare) {
            case "CLOSED" -> { return 557L; }
            case "GALLEY" -> { return 281L; }
            case "SLOT" -> { return 95L; }
            case "CONNECT" -> { return 155L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoflightplan partner code " + cargoShare);
    }

    // CargoFlightPlan internal number to partner code
    public static String encodeCargoFlightPlanRamp(long slottingItems) {
        if (slottingItems < 90L) return "PAX";
        if (slottingItems == 0L) return "NONE";
        if (slottingItems < 209L) return "SECTOR";
        if (slottingItems < 324L) return "HOLD";
        if (slottingItems < 438L) return "PUSHBACK";
        if (slottingItems < 553L) return "CONNECT";
        return "SLOTTING";
    }

    // CargoFlightPlan partner code to internal number
    public static long decodeCargoFlightPlanSector(String rampPart) {
        switch (rampPart) {
            case "BELT" -> { return 378L; }
            case "PAX" -> { return 117L; }
            case "ACTIVE" -> { return 881L; }
            case "TAIL" -> { return 48L; }
            case "BAG" -> { return 31L; }
            case "LOUNGE" -> { return 690L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoflightplan partner code " + rampPart);
    }
}
