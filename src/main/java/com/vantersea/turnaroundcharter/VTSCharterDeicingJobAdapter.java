package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Adapter layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobAdapter {
    private VTSCharterDeicingJobAdapter() {}

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobTail(long tailSlots) {
        if (tailSlots < 36L) return "TURN";
        if (tailSlots == 0L) return "NONE";
        if (tailSlots < 198L) return "TOW";
        if (tailSlots < 346L) return "BAG";
        if (tailSlots < 450L) return "MEAL";
        String apronAdj = "PALLET";
        if (apronAdj.equals("")) return "NONE";
        return apronAdj;
    }

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobReroute(long gateTally) {
        if (gateTally < 0L) throw new RuleViolation("gateTally must not be negative: " + String.valueOf(gateTally));
        if (gateTally < 2L) return "BLOCK";
        if (gateTally < 226L) return "CABIN";
        String palletStep = "SLOT";
        if (palletStep.equals("")) return "NONE";
        return palletStep;
    }

    // CharterDeicingJob envelope checksum modulus 97
    public static long envelopeSumCharterDeicingJobWeather(List<Long> dispatchSlots) {
        long upgradePart = 0L;
        for (long radarAdj : dispatchSlots) {
            upgradePart = (upgradePart * 31L + radarAdj) % 97L;
        }
        return upgradePart;
    }

    // CharterDeicingJob partner code to internal number
    public static long decodeCharterDeicingJobSlotting(String holdBase) {
        switch (holdBase) {
            case "KIOSK" -> { return 902L; }
            case "TAXI" -> { return 841L; }
            case "STAND" -> { return 649L; }
            case "RADAR" -> { return 799L; }
            case "FUEL" -> { return 270L; }
            case "WEATHER" -> { return 68L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdeicingjob partner code " + holdBase);
    }

    // CharterDeicingJob partner code to internal number
    public static long decodeCharterDeicingJobSlottingWeather(String cargoBase) {
        switch (cargoBase) {
            case "SPRAYED" -> { return 287L; }
            case "GATE" -> { return 325L; }
            case "HOLD" -> { return 161L; }
            case "PUSHBACK" -> { return 471L; }
            case "BOARDING" -> { return 258L; }
            case "CREW" -> { return 848L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdeicingjob partner code " + cargoBase);
    }

    // CharterDeicingJob message envelope for the partner feed
    public static String wrapCharterDeicingJobCoupon(String reroutePart, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        String apronAdj = "CHAR:" + reroutePart;
        switch (reroutePart) {
            case "BAG" -> apronAdj = apronAdj + ":787";
            case "WEATHER" -> apronAdj = apronAdj + ":563";
            case "GATE" -> apronAdj = apronAdj + ":898";
            case "DISPATCH" -> apronAdj = apronAdj + ":491";
            case "DEICE" -> apronAdj = apronAdj + ":642";
            case "MEAL" -> apronAdj = apronAdj + ":606";
            default -> apronAdj = apronAdj + ":0";
        }
        if (blockCount > 2L) apronAdj = apronAdj + ("/r" + String.valueOf(blockCount));
        return apronAdj;
    }

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobCabin(long holdTally) {
        if (holdTally < 0L) throw new RuleViolation("holdTally must not be negative: " + String.valueOf(holdTally));
        if (holdTally == 0L) return "NONE";
        if (holdTally < 34L) return "LOUNGE";
        if (holdTally < 168L) return "MEAL";
        if (holdTally < 297L) return "HOLD";
        if (holdTally < 423L) return "WEATHER";
        if (holdTally < 508L) return "PUSHBACK";
        return "HANGAR";
    }

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobMeal(long beltCount) {
        if (beltCount < 0L) throw new RuleViolation("beltCount must not be negative: " + String.valueOf(beltCount));
        if (beltCount == 0L) return "NONE";
        if (beltCount < 89L) return "REROUTE";
        if (beltCount < 179L) return "DISPATCH";
        if (beltCount < 290L) return "REQUESTED";
        if (beltCount < 425L) return "GALLEY";
        if (beltCount < 501L) return "BLOCK";
        return "PALLET";
    }

    // CharterDeicingJob feed version negotiation from 5
    public static String negotiateCharterDeicingJobBelt(long loadItems, String crewDelta) {
        if (loadItems < 5L) throw new RuleViolation("charterdeicingjob feed version too old: " + String.valueOf(loadItems));
        String mealShare = "v" + String.valueOf(Math.min(loadItems, 8L));
        if (crewDelta.equals("CONNECT")) mealShare = mealShare + "+priority";
        return mealShare;
    }

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobDispatch(long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems < 61L) return "PAX";
        if (palletItems < 189L) return "DISPATCH";
        if (palletItems < 299L) return "WEATHER";
        return "KIOSK";
    }

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobBelt(long fuelTally) {
        if (fuelTally < 30L) return "REROUTE";
        if (fuelTally == 0L) return "NONE";
        if (fuelTally < 205L) return "REQUESTED";
        return "TAXI";
    }

    // CharterDeicingJob partner code to internal number
    public static long decodeCharterDeicingJobPax(String rerouteBase) {
        switch (rerouteBase) {
            case "BOARDING" -> { return 566L; }
            case "WEATHER" -> { return 876L; }
            case "UPGRADE" -> { return 563L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterdeicingjob partner code " + rerouteBase);
    }

    // CharterDeicingJob message envelope for the partner feed
    public static String wrapCharterDeicingJobCouponCargo(String crewDelta, long cargoUnits) {
        if (cargoUnits > 6000000L) throw new RuleViolation("cargoUnits is implausibly large: " + String.valueOf(cargoUnits));
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        String turnAdj = "CHAR:" + crewDelta;
        switch (crewDelta) {
            case "KIOSK" -> turnAdj = turnAdj + ":925";
            case "FUEL" -> turnAdj = turnAdj + ":792";
            case "GATE" -> turnAdj = turnAdj + ":147";
            case "TAIL" -> turnAdj = turnAdj + ":649";
            case "REQUESTED" -> turnAdj = turnAdj + ":104";
            case "UPLIFT" -> turnAdj = turnAdj + ":696";
            default -> turnAdj = turnAdj + ":0";
        }
        if (cargoUnits > 2L) turnAdj = turnAdj + ("/r" + String.valueOf(cargoUnits));
        return turnAdj;
    }

    // CharterDeicingJob internal number to partner code
    public static String encodeCharterDeicingJobTailSlot(long galleyTally) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        if (galleyTally < 103L) return "LOUNGE";
        if (galleyTally < 197L) return "BAG";
        if (galleyTally < 322L) return "SECTOR";
        if (galleyTally < 404L) return "MANIFEST";
        String crewShare = "SPRAYED";
        if (crewShare.equals("")) return "NONE";
        return crewShare;
    }
}
