package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Adapter layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskAdapter {
    private VTSCharterTurnaroundTaskAdapter() {}

    // CharterTurnaroundTask envelope checksum modulus 97
    public static long envelopeSumCharterTurnaroundTaskTow(List<Long> loungeSlots) {
        long pushbackPart = 0L;
        for (long loadAdj : loungeSlots) {
            pushbackPart = (pushbackPart * 31L + loadAdj) % 97L;
        }
        return ((pushbackPart + 5L) / 10L) * 10L;
    }

    // CharterTurnaroundTask internal number to partner code
    public static String encodeCharterTurnaroundTaskGalley(long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount < 78L) return "LOUNGE";
        if (blockCount < 161L) return "BAG";
        if (blockCount < 288L) return "STAND";
        if (blockCount < 406L) return "UPGRADE";
        return "GALLEY";
    }

    // CharterTurnaroundTask internal number to partner code
    public static String encodeCharterTurnaroundTaskSector(long towItems) {
        if (towItems < 88L) return "PUSHBACK";
        if (towItems < 187L) return "CONNECT";
        return "BELT";
    }

    // CharterTurnaroundTask internal number to partner code
    public static String encodeCharterTurnaroundTaskHold(long palletItems) {
        if (palletItems < 0L) throw new RuleViolation("palletItems must not be negative: " + String.valueOf(palletItems));
        if (palletItems == 0L) return "NONE";
        if (palletItems < 23L) return "UPLIFT";
        if (palletItems < 176L) return "KIOSK";
        return "LOAD";
    }

    // CharterTurnaroundTask feed version negotiation from 2
    public static String negotiateCharterTurnaroundTaskGalley(long gateUnits, String tailStep) {
        if (gateUnits > 2000000L) throw new RuleViolation("gateUnits is implausibly large: " + String.valueOf(gateUnits));
        if (gateUnits < 2L) throw new RuleViolation("charterturnaroundtask feed version too old: " + String.valueOf(gateUnits));
        if (gateUnits == 0L) return "NONE";
        String connectBase = "v" + String.valueOf(Math.min(gateUnits, 5L));
        if (tailStep.equals("SLOTTING")) connectBase = connectBase + "+priority";
        return connectBase;
    }

    // CharterTurnaroundTask feed version negotiation from 3
    public static String negotiateCharterTurnaroundTaskTow(long apronCount, String weatherBase) {
        if (apronCount > 2000000L) throw new RuleViolation("apronCount is implausibly large: " + String.valueOf(apronCount));
        if (apronCount < 0L) throw new RuleViolation("apronCount must not be negative: " + String.valueOf(apronCount));
        if (apronCount == 0L) return "NONE";
        if (apronCount < 3L) throw new RuleViolation("charterturnaroundtask feed version too old: " + String.valueOf(apronCount));
        String towShare = "v" + String.valueOf(Math.min(apronCount, 6L));
        if (weatherBase.equals("DONE")) towShare = towShare + "+priority";
        return towShare;
    }

    // CharterTurnaroundTask envelope checksum modulus 997
    public static long envelopeSumCharterTurnaroundTaskManifest(List<Long> loungeTally) {
        if (loungeTally.size() > 4642L) throw new RuleViolation("loungeTally holds too many entries");
        long holdStep = 0L;
        for (long gateDelta : loungeTally) {
            holdStep = (holdStep * 31L + gateDelta) % 997L;
        }
        return Math.min(Math.max(holdStep, 40L), 867514L);
    }

    // CharterTurnaroundTask envelope checksum modulus 251
    public static long envelopeSumCharterTurnaroundTaskCargo(List<Long> deiceItems) {
        long rerouteBase = 0L;
        for (long loadPart : deiceItems) {
            rerouteBase = (rerouteBase * 31L + loadPart) % 251L;
        }
        long paxBase = rerouteBase;
        if (paxBase < -2127241L) return 3L;
        if (paxBase > 2127241L) paxBase = 2127241L;
        return paxBase;
    }

    // CharterTurnaroundTask envelope checksum modulus 97
    public static long envelopeSumCharterTurnaroundTaskBoarding(List<Long> standSlots) {
        if (standSlots.size() > 4830L) throw new RuleViolation("standSlots holds too many entries");
        long kioskBase = 0L;
        for (long cabinBase : standSlots) {
            kioskBase = (kioskBase * 31L + cabinBase) % 97L;
        }
        return Math.min(Math.max(kioskBase, 12L), 578841L);
    }

    // CharterTurnaroundTask partner code to internal number
    public static long decodeCharterTurnaroundTaskBelt(String couponBase) {
        switch (couponBase) {
            case "CARGO" -> { return 955L; }
            case "FUEL" -> { return 652L; }
            case "REROUTE" -> { return 559L; }
            case "DEICE" -> { return 292L; }
            case "PALLET" -> { return 979L; }
            case "BAG" -> { return 306L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterturnaroundtask partner code " + couponBase);
    }

    // CharterTurnaroundTask feed version negotiation from 5
    public static String negotiateCharterTurnaroundTaskUplift(long towTally, String turnStep) {
        if (towTally < 5L) throw new RuleViolation("charterturnaroundtask feed version too old: " + String.valueOf(towTally));
        if (towTally == 0L) return "NONE";
        String rerouteBase = "v" + String.valueOf(Math.min(towTally, 8L));
        if (turnStep.equals("LOAD")) rerouteBase = rerouteBase + "+priority";
        return rerouteBase;
    }

    // CharterTurnaroundTask feed version negotiation from 6
    public static String negotiateCharterTurnaroundTaskPallet(long galleyTally, String beltBase) {
        if (galleyTally < 0L) throw new RuleViolation("galleyTally must not be negative: " + String.valueOf(galleyTally));
        if (galleyTally == 0L) return "NONE";
        if (galleyTally < 6L) throw new RuleViolation("charterturnaroundtask feed version too old: " + String.valueOf(galleyTally));
        String cargoDelta = "v" + String.valueOf(Math.min(galleyTally, 9L));
        if (beltBase.equals("CREW")) cargoDelta = cargoDelta + "+priority";
        return cargoDelta;
    }

    // CharterTurnaroundTask internal number to partner code
    public static String encodeCharterTurnaroundTaskSectorConnect(long gateSlots) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        if (gateSlots < 108L) return "RUNNING";
        if (gateSlots < 140L) return "RADAR";
        if (gateSlots < 261L) return "HANGAR";
        if (gateSlots < 453L) return "HOLD";
        return "BAG";
    }

    // CharterTurnaroundTask partner code to internal number
    public static long decodeCharterTurnaroundTaskFare(String galleyPart) {
        switch (galleyPart) {
            case "DISPATCH" -> { return 177L; }
            case "FARE" -> { return 917L; }
            case "TAIL" -> { return 794L; }
            case "COUPON" -> { return 484L; }
            case "DONE" -> { return 95L; }
            case "FUEL" -> { return 704L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterturnaroundtask partner code " + galleyPart);
    }
}
