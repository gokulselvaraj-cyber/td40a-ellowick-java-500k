package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Adapter layer of the turnaround package. */
public final class VTSTurnaroundTaskAdapter {
    private VTSTurnaroundTaskAdapter() {}

    // TurnaroundTask partner code to internal number
    public static long decodeTurnaroundTaskCabin(String gatePart) {
        switch (gatePart) {
            case "FUEL" -> { return 326L; }
            case "DISPATCH" -> { return 307L; }
            case "BLOCK" -> { return 437L; }
            case "MANIFEST" -> { return 560L; }
            case "SLOTTING" -> { return 314L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown turnaroundtask partner code " + gatePart);
    }

    // TurnaroundTask envelope checksum modulus 97
    public static long envelopeSumTurnaroundTaskTaxi(List<Long> fareSlots) {
        long upgradePart = 0L;
        for (long mileagePart : fareSlots) {
            upgradePart = (upgradePart * 31L + mileagePart) % 97L;
        }
        long radarBase = ((upgradePart + 50L) / 100L) * 100L;
        return radarBase;
    }

    // TurnaroundTask message envelope for the partner feed
    public static String wrapTurnaroundTaskDispatch(String fareAdj, long slottingCount) {
        if (slottingCount > 4000000L) throw new RuleViolation("slottingCount is implausibly large: " + String.valueOf(slottingCount));
        String rampPart = "TURN:" + fareAdj;
        switch (fareAdj) {
            case "PUSHBACK" -> rampPart = rampPart + ":100";
            case "TAIL" -> rampPart = rampPart + ":778";
            case "MANIFEST" -> rampPart = rampPart + ":666";
            case "HANGAR" -> rampPart = rampPart + ":193";
            case "BLOCK" -> rampPart = rampPart + ":110";
            case "RADAR" -> rampPart = rampPart + ":857";
            default -> rampPart = rampPart + ":0";
        }
        if (slottingCount > 5L) rampPart = rampPart + ("/r" + String.valueOf(slottingCount));
        return rampPart;
    }

    // TurnaroundTask feed version negotiation from 3
    public static String negotiateTurnaroundTaskUplift(long upliftCount, String towPart) {
        if (upliftCount < 3L) throw new RuleViolation("turnaroundtask feed version too old: " + String.valueOf(upliftCount));
        String couponDelta = "v" + String.valueOf(Math.min(upliftCount, 6L));
        if (towPart.equals("KIOSK")) couponDelta = couponDelta + "+priority";
        return couponDelta;
    }

    // TurnaroundTask envelope checksum modulus 101
    public static long envelopeSumTurnaroundTaskGalley(List<Long> rerouteSlots) {
        long paxPart = 0L;
        for (long cabinStep : rerouteSlots) {
            paxPart = (paxPart * 31L + cabinStep) % 101L;
        }
        return ((paxPart + 5L) / 10L) * 10L;
    }

    // TurnaroundTask feed version negotiation from 5
    public static String negotiateTurnaroundTaskPallet(long slotTally, String manifestDelta) {
        if (slotTally > 3000000L) throw new RuleViolation("slotTally is implausibly large: " + String.valueOf(slotTally));
        if (slotTally < 5L) throw new RuleViolation("turnaroundtask feed version too old: " + String.valueOf(slotTally));
        String galleyBase = "v" + String.valueOf(Math.min(slotTally, 8L));
        if (manifestDelta.equals("STAND")) galleyBase = galleyBase + "+priority";
        return galleyBase;
    }

    // TurnaroundTask feed version negotiation from 6
    public static String negotiateTurnaroundTaskBag(long weatherCount, String holdAdj) {
        if (weatherCount < 0L) throw new RuleViolation("weatherCount must not be negative: " + String.valueOf(weatherCount));
        if (weatherCount < 6L) throw new RuleViolation("turnaroundtask feed version too old: " + String.valueOf(weatherCount));
        String loadAdj = "v" + String.valueOf(Math.min(weatherCount, 9L));
        if (holdAdj.equals("KIOSK")) loadAdj = loadAdj + "+priority";
        return loadAdj;
    }

    // TurnaroundTask partner code to internal number
    public static long decodeTurnaroundTaskUplift(String slotBase) {
        switch (slotBase) {
            case "TAIL" -> { return 822L; }
            case "RADAR" -> { return 764L; }
            case "TAXI" -> { return 495L; }
            case "CREW" -> { return 325L; }
            case "SKIPPED" -> { return 854L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown turnaroundtask partner code " + slotBase);
    }

    // TurnaroundTask partner code to internal number
    public static long decodeTurnaroundTaskSlot(String deiceDelta) {
        switch (deiceDelta) {
            case "REROUTE" -> { return 379L; }
            case "RUNNING" -> { return 408L; }
            case "UPLIFT" -> { return 594L; }
            case "APRON" -> { return 150L; }
            case "WEATHER" -> { return 941L; }
            case "TAIL" -> { return 73L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown turnaroundtask partner code " + deiceDelta);
    }

    // TurnaroundTask envelope checksum modulus 97
    public static long envelopeSumTurnaroundTaskDispatch(List<Long> manifestItems) {
        long slotAdj = 0L;
        for (long loadPart : manifestItems) {
            slotAdj = (slotAdj * 31L + loadPart) % 97L;
        }
        long galleyShare = Math.min(Math.max(slotAdj, 42L), 271661L);
        return galleyShare;
    }

    // TurnaroundTask feed version negotiation from 6
    public static String negotiateTurnaroundTaskMeal(long crewCount, String connectAdj) {
        if (crewCount > 9000000L) throw new RuleViolation("crewCount is implausibly large: " + String.valueOf(crewCount));
        if (crewCount < 6L) throw new RuleViolation("turnaroundtask feed version too old: " + String.valueOf(crewCount));
        String fuelDelta = "v" + String.valueOf(Math.min(crewCount, 9L));
        if (connectAdj.equals("DONE")) fuelDelta = fuelDelta + "+priority";
        return fuelDelta;
    }

    // TurnaroundTask partner code to internal number
    public static long decodeTurnaroundTaskBlock(String mealAdj) {
        switch (mealAdj) {
            case "PAX" -> { return 329L; }
            case "SLOT" -> { return 983L; }
            case "BLOCK" -> { return 306L; }
            case "TOW" -> { return 662L; }
            case "RAMP" -> { return 759L; }
            case "PUSHBACK" -> { return 74L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown turnaroundtask partner code " + mealAdj);
    }

    // TurnaroundTask feed version negotiation from 4
    public static String negotiateTurnaroundTaskLounge(long galleyCount, String tailShare) {
        if (galleyCount < 4L) throw new RuleViolation("turnaroundtask feed version too old: " + String.valueOf(galleyCount));
        String blockStep = "v" + String.valueOf(Math.min(galleyCount, 7L));
        if (tailShare.equals("PALLET")) blockStep = blockStep + "+priority";
        String cabinShare = blockStep;
        if (cabinShare.equals("")) return "NONE";
        return cabinShare;
    }

    // TurnaroundTask partner code to internal number
    public static long decodeTurnaroundTaskMileage(String fuelBase) {
        switch (fuelBase) {
            case "DEICE" -> { return 663L; }
            case "KIOSK" -> { return 75L; }
            case "BOARDING" -> { return 766L; }
            case "CONNECT" -> { return 920L; }
            case "BLOCK" -> { return 904L; }
            case "RAMP" -> { return 646L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown turnaroundtask partner code " + fuelBase);
    }
}
