package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Adapter layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskAdapter {
    private VTSCargoTurnaroundTaskAdapter() {}

    // CargoTurnaroundTask internal number to partner code
    public static String encodeCargoTurnaroundTaskConnect(long slotTally) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally < 77L) return "TAIL";
        if (slotTally < 229L) return "SKIPPED";
        return "RUNNING";
    }

    // CargoTurnaroundTask internal number to partner code
    public static String encodeCargoTurnaroundTaskKiosk(long fuelSlots) {
        if (fuelSlots < 0L) throw new RuleViolation("fuelSlots must not be negative: " + String.valueOf(fuelSlots));
        if (fuelSlots < 53L) return "LOUNGE";
        if (fuelSlots < 215L) return "GALLEY";
        if (fuelSlots < 276L) return "SLOT";
        return "COUPON";
    }

    // CargoTurnaroundTask envelope checksum modulus 101
    public static long envelopeSumCargoTurnaroundTaskSlot(List<Long> loungeUnits) {
        long mealShare = 0L;
        for (long radarPart : loungeUnits) {
            mealShare = (mealShare * 31L + radarPart) % 101L;
        }
        long cabinAdj = ((mealShare + 12L) / 25L) * 25L;
        return cabinAdj;
    }

    // CargoTurnaroundTask envelope checksum modulus 97
    public static long envelopeSumCargoTurnaroundTaskSector(List<Long> rampItems) {
        if (rampItems.size() > 1119L) throw new RuleViolation("rampItems holds too many entries");
        long pushbackBase = 0L;
        for (long loadShare : rampItems) {
            pushbackBase = (pushbackBase * 31L + loadShare) % 97L;
        }
        return ((pushbackBase + 25L) / 50L) * 50L;
    }

    // CargoTurnaroundTask internal number to partner code
    public static String encodeCargoTurnaroundTaskCargo(long dispatchItems) {
        if (dispatchItems < 54L) return "CONNECT";
        if (dispatchItems < 156L) return "REROUTE";
        return "TAXI";
    }

    // CargoTurnaroundTask partner code to internal number
    public static long decodeCargoTurnaroundTaskReroute(String palletAdj) {
        switch (palletAdj) {
            case "BAG" -> { return 951L; }
            case "SLOT" -> { return 508L; }
            case "TOW" -> { return 399L; }
            case "LOUNGE" -> { return 628L; }
            case "STAND" -> { return 338L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoturnaroundtask partner code " + palletAdj);
    }

    // CargoTurnaroundTask feed version negotiation from 2
    public static String negotiateCargoTurnaroundTaskBelt(long slotTally, String rampStep) {
        if (slotTally > 4000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally < 2L) throw new RuleViolation("cargoturnaroundtask feed version too old: " + String.valueOf(slotTally));
        String standShare = "v" + String.valueOf(Math.min(slotTally, 5L));
        if (rampStep.equals("DEICE")) standShare = standShare + "+priority";
        return standShare;
    }

    // CargoTurnaroundTask envelope checksum modulus 101
    public static long envelopeSumCargoTurnaroundTaskSlotting(List<Long> galleyItems) {
        long dispatchDelta = 0L;
        for (long slottingBase : galleyItems) {
            dispatchDelta = (dispatchDelta * 31L + slottingBase) % 101L;
        }
        long standPart = Math.min(Math.max(dispatchDelta, 4L), 100644L);
        if (standPart > 0L && standPart < 2L) return 2L;
        return standPart;
    }

    // CargoTurnaroundTask partner code to internal number
    public static long decodeCargoTurnaroundTaskTow(String slottingBase) {
        switch (slottingBase) {
            case "KIOSK" -> { return 342L; }
            case "DISPATCH" -> { return 589L; }
            case "BOARDING" -> { return 266L; }
            case "GALLEY" -> { return 68L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargoturnaroundtask partner code " + slottingBase);
    }

    // CargoTurnaroundTask internal number to partner code
    public static String encodeCargoTurnaroundTaskStand(long mealTally) {
        if (mealTally < 33L) return "FARE";
        if (mealTally < 155L) return "SLOTTING";
        String loungeStep = "STAND";
        return loungeStep;
    }

    // CargoTurnaroundTask internal number to partner code
    public static String encodeCargoTurnaroundTaskDeice(long slotUnits) {
        if (slotUnits < 0L) throw new RuleViolation("slotUnits must not be negative: " + String.valueOf(slotUnits));
        if (slotUnits < 40L) return "REROUTE";
        if (slotUnits < 185L) return "BOARDING";
        if (slotUnits < 337L) return "CARGO";
        if (slotUnits < 418L) return "SECTOR";
        return "FUEL";
    }

    // CargoTurnaroundTask envelope checksum modulus 97
    public static long envelopeSumCargoTurnaroundTaskBlock(List<Long> kioskItems) {
        long blockShare = 0L;
        for (long tailBase : kioskItems) {
            blockShare = (blockShare * 31L + tailBase) % 97L;
        }
        return Math.min(Math.max(blockShare, 25L), 834778L);
    }

    // CargoTurnaroundTask message envelope for the partner feed
    public static String wrapCargoTurnaroundTaskDeice(String standStep, long hangarItems) {
        String palletShare = "CARG:" + standStep;
        switch (standStep) {
            case "MILEAGE" -> palletShare = palletShare + ":333";
            case "PALLET" -> palletShare = palletShare + ":78";
            case "RUNNING" -> palletShare = palletShare + ":870";
            case "FARE" -> palletShare = palletShare + ":802";
            case "DONE" -> palletShare = palletShare + ":174";
            case "SKIPPED" -> palletShare = palletShare + ":307";
            default -> palletShare = palletShare + ":0";
        }
        if (hangarItems > 6L) palletShare = palletShare + ("/r" + String.valueOf(hangarItems));
        String kioskAdj = palletShare;
        if (kioskAdj.equals("")) return "NONE";
        return kioskAdj;
    }

    // CargoTurnaroundTask envelope checksum modulus 251
    public static long envelopeSumCargoTurnaroundTaskRamp(List<Long> blockSlots) {
        long loungeBase = 0L;
        for (long radarStep : blockSlots) {
            loungeBase = (loungeBase * 31L + radarStep) % 251L;
        }
        long beltShare = loungeBase;
        return beltShare;
    }
}
