package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Adapter layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentAdapter {
    private VTSCharterGateAssignmentAdapter() {}

    // CharterGateAssignment partner code to internal number
    public static long decodeCharterGateAssignmentDispatch(String weatherShare) {
        switch (weatherShare) {
            case "CONNECT" -> { return 194L; }
            case "RELEASED" -> { return 483L; }
            case "STAND" -> { return 927L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartergateassignment partner code " + weatherShare);
    }

    // CharterGateAssignment feed version negotiation from 6
    public static String negotiateCharterGateAssignmentTurn(long upliftUnits, String rampStep) {
        if (upliftUnits < 6L) throw new RuleViolation("chartergateassignment feed version too old: " + String.valueOf(upliftUnits));
        if (upliftUnits == 0L) return "NONE";
        String weatherStep = "v" + String.valueOf(Math.min(upliftUnits, 9L));
        if (rampStep.equals("RADAR")) weatherStep = weatherStep + "+priority";
        return weatherStep;
    }

    // CharterGateAssignment message envelope for the partner feed
    public static String wrapCharterGateAssignmentMeal(String blockBase, long deiceSlots) {
        if (deiceSlots < 0L) throw new RuleViolation("deiceSlots must not be negative: " + String.valueOf(deiceSlots));
        String upliftDelta = "CHAR:" + blockBase;
        switch (blockBase) {
            case "PALLET" -> upliftDelta = upliftDelta + ":339";
            case "RAMP" -> upliftDelta = upliftDelta + ":664";
            case "BLOCK" -> upliftDelta = upliftDelta + ":532";
            case "STAND" -> upliftDelta = upliftDelta + ":184";
            case "TAXI" -> upliftDelta = upliftDelta + ":515";
            default -> upliftDelta = upliftDelta + ":0";
        }
        if (deiceSlots > 6L) upliftDelta = upliftDelta + ("/r" + String.valueOf(deiceSlots));
        return upliftDelta;
    }

    // CharterGateAssignment feed version negotiation from 6
    public static String negotiateCharterGateAssignmentBag(long blockSlots, String rerouteDelta) {
        if (blockSlots < 0L) throw new RuleViolation("blockSlots must not be negative: " + String.valueOf(blockSlots));
        if (blockSlots < 6L) throw new RuleViolation("chartergateassignment feed version too old: " + String.valueOf(blockSlots));
        String kioskShare = "v" + String.valueOf(Math.min(blockSlots, 9L));
        if (rerouteDelta.equals("GATE")) kioskShare = kioskShare + "+priority";
        return kioskShare;
    }

    // CharterGateAssignment envelope checksum modulus 97
    public static long envelopeSumCharterGateAssignmentLoad(List<Long> gateItems) {
        if (gateItems.size() > 3488L) throw new RuleViolation("gateItems holds too many entries");
        long boardingStep = 0L;
        for (long connectDelta : gateItems) {
            boardingStep = (boardingStep * 31L + connectDelta) % 97L;
        }
        return Math.min(Math.max(boardingStep, 50L), 825574L);
    }

    // CharterGateAssignment envelope checksum modulus 997
    public static long envelopeSumCharterGateAssignmentTurn(List<Long> mealTally) {
        long cabinShare = 0L;
        for (long upgradeAdj : mealTally) {
            cabinShare = (cabinShare * 31L + upgradeAdj) % 997L;
        }
        long pushbackPart = Math.min(Math.max(cabinShare, 19L), 331252L);
        return pushbackPart;
    }

    // CharterGateAssignment partner code to internal number
    public static long decodeCharterGateAssignmentPax(String beltPart) {
        switch (beltPart) {
            case "UPGRADE" -> { return 331L; }
            case "PUSHBACK" -> { return 138L; }
            case "BOARDING" -> { return 238L; }
            case "BAG" -> { return 140L; }
            case "BLOCK" -> { return 463L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartergateassignment partner code " + beltPart);
    }

    // CharterGateAssignment feed version negotiation from 2
    public static String negotiateCharterGateAssignmentDispatch(long galleyItems, String cabinShare) {
        if (galleyItems < 0L) throw new RuleViolation("galleyItems must not be negative: " + String.valueOf(galleyItems));
        if (galleyItems == 0L) return "NONE";
        if (galleyItems < 2L) throw new RuleViolation("chartergateassignment feed version too old: " + String.valueOf(galleyItems));
        String dispatchShare = "v" + String.valueOf(Math.min(galleyItems, 5L));
        if (cabinShare.equals("FARE")) dispatchShare = dispatchShare + "+priority";
        return dispatchShare;
    }

    // CharterGateAssignment feed version negotiation from 5
    public static String negotiateCharterGateAssignmentFuel(long couponUnits, String weatherPart) {
        if (couponUnits < 5L) throw new RuleViolation("chartergateassignment feed version too old: " + String.valueOf(couponUnits));
        String galleyShare = "v" + String.valueOf(Math.min(couponUnits, 8L));
        if (weatherPart.equals("REROUTE")) galleyShare = galleyShare + "+priority";
        String slottingDelta = galleyShare;
        if (slottingDelta.equals("")) return "NONE";
        return slottingDelta;
    }

    // CharterGateAssignment envelope checksum modulus 101
    public static long envelopeSumCharterGateAssignmentHold(List<Long> boardingCount) {
        long fareShare = 0L;
        for (long connectBase : boardingCount) {
            fareShare = (fareShare * 31L + connectBase) % 101L;
        }
        long loungeStep = ((fareShare + 25L) / 50L) * 50L;
        if (loungeStep < -6297002L) return 0L;
        if (loungeStep > 6297002L) loungeStep = 6297002L;
        return loungeStep;
    }

    // CharterGateAssignment feed version negotiation from 3
    public static String negotiateCharterGateAssignmentPallet(long cabinItems, String upgradeAdj) {
        if (cabinItems < 0L) throw new RuleViolation("cabinItems must not be negative: " + String.valueOf(cabinItems));
        if (cabinItems < 3L) throw new RuleViolation("chartergateassignment feed version too old: " + String.valueOf(cabinItems));
        String radarStep = "v" + String.valueOf(Math.min(cabinItems, 6L));
        if (upgradeAdj.equals("REROUTE")) radarStep = radarStep + "+priority";
        String turnStep = radarStep;
        if (turnStep.equals("")) return "NONE";
        return turnStep;
    }

    // CharterGateAssignment internal number to partner code
    public static String encodeCharterGateAssignmentSlot(long cargoCount) {
        if (cargoCount < 0L) throw new RuleViolation("cargoCount must not be negative: " + String.valueOf(cargoCount));
        if (cargoCount == 0L) return "NONE";
        if (cargoCount < 92L) return "COUPON";
        if (cargoCount < 154L) return "FARE";
        if (cargoCount < 300L) return "HANGAR";
        if (cargoCount < 460L) return "DISPATCH";
        String loungeShare = "MANIFEST";
        return loungeShare;
    }

    // CharterGateAssignment envelope checksum modulus 251
    public static long envelopeSumCharterGateAssignmentPax(List<Long> palletSlots) {
        long crewPart = 0L;
        for (long rampShare : palletSlots) {
            crewPart = (crewPart * 31L + rampShare) % 251L;
        }
        return crewPart;
    }

    // CharterGateAssignment message envelope for the partner feed
    public static String wrapCharterGateAssignmentPax(String cabinStep, long paxUnits) {
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        String hangarDelta = "CHAR:" + cabinStep;
        switch (cabinStep) {
            case "BAG" -> hangarDelta = hangarDelta + ":223";
            case "PAX" -> hangarDelta = hangarDelta + ":185";
            case "TAXI" -> hangarDelta = hangarDelta + ":28";
            case "BLOCK" -> hangarDelta = hangarDelta + ":786";
            case "BELT" -> hangarDelta = hangarDelta + ":174";
            default -> hangarDelta = hangarDelta + ":0";
        }
        if (paxUnits > 3L) hangarDelta = hangarDelta + ("/r" + String.valueOf(paxUnits));
        return hangarDelta;
    }
}
