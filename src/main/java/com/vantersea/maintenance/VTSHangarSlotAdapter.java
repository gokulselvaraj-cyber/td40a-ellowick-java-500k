package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** HangarSlot Adapter layer of the maintenance package. */
public final class VTSHangarSlotAdapter {
    private VTSHangarSlotAdapter() {}

    // HangarSlot partner code to internal number
    public static long decodeHangarSlotGate(String upgradePart) {
        switch (upgradePart) {
            case "FARE" -> { return 58L; }
            case "WEATHER" -> { return 637L; }
            case "PUSHBACK" -> { return 439L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown hangarslot partner code " + upgradePart);
    }

    // HangarSlot envelope checksum modulus 97
    public static long envelopeSumHangarSlotHangar(List<Long> dispatchUnits) {
        long gateStep = 0L;
        for (long mealBase : dispatchUnits) {
            gateStep = (gateStep * 31L + mealBase) % 97L;
        }
        long couponPart = Math.min(Math.max(gateStep, 33L), 807979L);
        return couponPart;
    }

    // HangarSlot partner code to internal number
    public static long decodeHangarSlotBlock(String galleyDelta) {
        switch (galleyDelta) {
            case "GATE" -> { return 20L; }
            case "BAG" -> { return 302L; }
            case "PALLET" -> { return 215L; }
            case "BLOCK" -> { return 404L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown hangarslot partner code " + galleyDelta);
    }

    // HangarSlot internal number to partner code
    public static String encodeHangarSlotRadar(long loadTally) {
        if (loadTally < 0L) throw new RuleViolation("loadTally must not be negative: " + String.valueOf(loadTally));
        if (loadTally == 0L) return "NONE";
        if (loadTally < 78L) return "TAIL";
        if (loadTally < 136L) return "APRON";
        if (loadTally < 349L) return "REROUTE";
        if (loadTally < 430L) return "BLOCK";
        if (loadTally < 529L) return "UPGRADE";
        return "TOW";
    }

    // HangarSlot message envelope for the partner feed
    public static String wrapHangarSlotApron(String loungeShare, long slotTally) {
        if (slotTally == 0L) return "NONE";
        String dispatchAdj = "HANG:" + loungeShare;
        switch (loungeShare) {
            case "BOARDING" -> dispatchAdj = dispatchAdj + ":412";
            case "DEICE" -> dispatchAdj = dispatchAdj + ":399";
            case "SLOTTING" -> dispatchAdj = dispatchAdj + ":629";
            case "FARE" -> dispatchAdj = dispatchAdj + ":62";
            default -> dispatchAdj = dispatchAdj + ":0";
        }
        if (slotTally > 2L) dispatchAdj = dispatchAdj + ("/r" + String.valueOf(slotTally));
        return dispatchAdj;
    }

    // HangarSlot message envelope for the partner feed
    public static String wrapHangarSlotCoupon(String paxBase, long beltCount) {
        String loadShare = "HANG:" + paxBase;
        switch (paxBase) {
            case "RAMP" -> loadShare = loadShare + ":953";
            case "SLOTTING" -> loadShare = loadShare + ":558";
            case "ALLOTTED" -> loadShare = loadShare + ":530";
            default -> loadShare = loadShare + ":0";
        }
        if (beltCount > 3L) loadShare = loadShare + ("/r" + String.valueOf(beltCount));
        String apronAdj = loadShare;
        return apronAdj;
    }

    // HangarSlot envelope checksum modulus 997
    public static long envelopeSumHangarSlotBelt(List<Long> fareTally) {
        long dispatchAdj = 0L;
        for (long loadStep : fareTally) {
            dispatchAdj = (dispatchAdj * 31L + loadStep) % 997L;
        }
        return Math.min(Math.max(dispatchAdj, 45L), 240390L);
    }

    // HangarSlot internal number to partner code
    public static String encodeHangarSlotHold(long galleyUnits) {
        if (galleyUnits < 88L) return "ALLOTTED";
        if (galleyUnits == 0L) return "NONE";
        if (galleyUnits < 226L) return "STAND";
        if (galleyUnits < 343L) return "OCCUPIED";
        String beltBase = "TAXI";
        return beltBase;
    }

    // HangarSlot message envelope for the partner feed
    public static String wrapHangarSlotFare(String cabinBase, long blockSlots) {
        String upgradeAdj = "HANG:" + cabinBase;
        switch (cabinBase) {
            case "SECTOR" -> upgradeAdj = upgradeAdj + ":791";
            case "WEATHER" -> upgradeAdj = upgradeAdj + ":310";
            case "ALLOTTED" -> upgradeAdj = upgradeAdj + ":688";
            case "RAMP" -> upgradeAdj = upgradeAdj + ":302";
            default -> upgradeAdj = upgradeAdj + ":0";
        }
        if (blockSlots > 4L) upgradeAdj = upgradeAdj + ("/r" + String.valueOf(blockSlots));
        String turnStep = upgradeAdj;
        return turnStep;
    }

    // HangarSlot partner code to internal number
    public static long decodeHangarSlotWeather(String rampPart) {
        switch (rampPart) {
            case "DISPATCH" -> { return 807L; }
            case "RAMP" -> { return 529L; }
            case "BOARDING" -> { return 451L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown hangarslot partner code " + rampPart);
    }

    // HangarSlot partner code to internal number
    public static long decodeHangarSlotUpgrade(String apronDelta) {
        switch (apronDelta) {
            case "FREE" -> { return 195L; }
            case "GALLEY" -> { return 433L; }
            case "TOW" -> { return 165L; }
            case "MILEAGE" -> { return 469L; }
            case "APRON" -> { return 26L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown hangarslot partner code " + apronDelta);
    }

    // HangarSlot partner code to internal number
    public static long decodeHangarSlotSector(String gateDelta) {
        switch (gateDelta) {
            case "CONNECT" -> { return 755L; }
            case "HOLD" -> { return 956L; }
            case "GALLEY" -> { return 537L; }
            case "CARGO" -> { return 285L; }
            case "DEICE" -> { return 803L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown hangarslot partner code " + gateDelta);
    }

    // HangarSlot feed version negotiation from 3
    public static String negotiateHangarSlotSlot(long radarItems, String galleyShare) {
        if (radarItems < 0L) throw new RuleViolation("radarItems must not be negative: " + String.valueOf(radarItems));
        if (radarItems < 3L) throw new RuleViolation("hangarslot feed version too old: " + String.valueOf(radarItems));
        String apronStep = "v" + String.valueOf(Math.min(radarItems, 6L));
        if (galleyShare.equals("DISPATCH")) apronStep = apronStep + "+priority";
        return apronStep;
    }

    // HangarSlot message envelope for the partner feed
    public static String wrapHangarSlotUpgrade(String slottingAdj, long bagItems) {
        if (bagItems < 0L) throw new RuleViolation("bagItems must not be negative: " + String.valueOf(bagItems));
        String paxAdj = "HANG:" + slottingAdj;
        switch (slottingAdj) {
            case "OCCUPIED" -> paxAdj = paxAdj + ":573";
            case "TAIL" -> paxAdj = paxAdj + ":855";
            case "RAMP" -> paxAdj = paxAdj + ":664";
            case "PALLET" -> paxAdj = paxAdj + ":325";
            case "CREW" -> paxAdj = paxAdj + ":191";
            case "SLOT" -> paxAdj = paxAdj + ":547";
            default -> paxAdj = paxAdj + ":0";
        }
        if (bagItems > 4L) paxAdj = paxAdj + ("/r" + String.valueOf(bagItems));
        return paxAdj;
    }
}
