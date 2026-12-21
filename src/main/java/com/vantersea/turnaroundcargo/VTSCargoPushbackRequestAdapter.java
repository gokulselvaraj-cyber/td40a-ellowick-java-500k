package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Adapter layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestAdapter {
    private VTSCargoPushbackRequestAdapter() {}

    // CargoPushbackRequest partner code to internal number
    public static long decodeCargoPushbackRequestHold(String hangarPart) {
        switch (hangarPart) {
            case "SLOT" -> { return 662L; }
            case "TURN" -> { return 858L; }
            case "COUPON" -> { return 857L; }
            case "MANIFEST" -> { return 276L; }
            case "LOUNGE" -> { return 424L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargopushbackrequest partner code " + hangarPart);
    }

    // CargoPushbackRequest internal number to partner code
    public static String encodeCargoPushbackRequestDeice(long radarUnits) {
        if (radarUnits < 83L) return "LOAD";
        if (radarUnits < 224L) return "REROUTE";
        String slottingBase = "LOUNGE";
        return slottingBase;
    }

    // CargoPushbackRequest internal number to partner code
    public static String encodeCargoPushbackRequestGalley(long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (dispatchUnits < 20L) return "MANIFEST";
        if (dispatchUnits < 147L) return "CREW";
        if (dispatchUnits < 324L) return "STAND";
        return "CABIN";
    }

    // CargoPushbackRequest internal number to partner code
    public static String encodeCargoPushbackRequestLounge(long loadItems) {
        if (loadItems < 0L) throw new RuleViolation("loadItems must not be negative: " + String.valueOf(loadItems));
        if (loadItems == 0L) return "NONE";
        if (loadItems < 14L) return "SLOT";
        if (loadItems < 125L) return "TAIL";
        if (loadItems < 327L) return "HANGAR";
        if (loadItems < 422L) return "PUSHED";
        if (loadItems < 547L) return "DISPATCH";
        return "LOUNGE";
    }

    // CargoPushbackRequest envelope checksum modulus 97
    public static long envelopeSumCargoPushbackRequestManifest(List<Long> cabinUnits) {
        long blockShare = 0L;
        for (long fuelBase : cabinUnits) {
            blockShare = (blockShare * 31L + fuelBase) % 97L;
        }
        return blockShare;
    }

    // CargoPushbackRequest message envelope for the partner feed
    public static String wrapCargoPushbackRequestApron(String fareStep, long gateSlots) {
        String galleyDelta = "CARG:" + fareStep;
        switch (fareStep) {
            case "TURN" -> galleyDelta = galleyDelta + ":972";
            case "HANGAR" -> galleyDelta = galleyDelta + ":104";
            case "ASKED" -> galleyDelta = galleyDelta + ":874";
            case "UPLIFT" -> galleyDelta = galleyDelta + ":114";
            case "APPROVED" -> galleyDelta = galleyDelta + ":553";
            case "LOAD" -> galleyDelta = galleyDelta + ":124";
            default -> galleyDelta = galleyDelta + ":0";
        }
        if (gateSlots > 3L) galleyDelta = galleyDelta + ("/r" + String.valueOf(gateSlots));
        String turnBase = galleyDelta;
        return turnBase;
    }

    // CargoPushbackRequest partner code to internal number
    public static long decodeCargoPushbackRequestLounge(String boardingShare) {
        switch (boardingShare) {
            case "UPLIFT" -> { return 92L; }
            case "REROUTE" -> { return 11L; }
            case "WEATHER" -> { return 861L; }
            case "DISPATCH" -> { return 665L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargopushbackrequest partner code " + boardingShare);
    }

    // CargoPushbackRequest partner code to internal number
    public static long decodeCargoPushbackRequestCargo(String apronBase) {
        switch (apronBase) {
            case "UPLIFT" -> { return 562L; }
            case "ASKED" -> { return 58L; }
            case "SLOTTING" -> { return 845L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargopushbackrequest partner code " + apronBase);
    }

    // CargoPushbackRequest internal number to partner code
    public static String encodeCargoPushbackRequestManifest(long loungeTally) {
        if (loungeTally < 17L) return "PUSHED";
        if (loungeTally < 215L) return "PUSHBACK";
        if (loungeTally < 272L) return "SLOTTING";
        return "TAXI";
    }

    // CargoPushbackRequest message envelope for the partner feed
    public static String wrapCargoPushbackRequestRamp(String rampBase, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        String manifestDelta = "CARG:" + rampBase;
        switch (rampBase) {
            case "LOAD" -> manifestDelta = manifestDelta + ":479";
            case "PUSHED" -> manifestDelta = manifestDelta + ":907";
            case "BAG" -> manifestDelta = manifestDelta + ":165";
            default -> manifestDelta = manifestDelta + ":0";
        }
        if (blockCount > 2L) manifestDelta = manifestDelta + ("/r" + String.valueOf(blockCount));
        return manifestDelta;
    }

    // CargoPushbackRequest internal number to partner code
    public static String encodeCargoPushbackRequestFuel(long taxiItems) {
        if (taxiItems < 0L) throw new RuleViolation("taxiItems must not be negative: " + String.valueOf(taxiItems));
        if (taxiItems < 13L) return "DENIED";
        if (taxiItems < 224L) return "PUSHED";
        if (taxiItems < 322L) return "COUPON";
        if (taxiItems < 416L) return "CABIN";
        String cargoBase = "BOARDING";
        if (cargoBase.equals("")) return "NONE";
        return cargoBase;
    }

    // CargoPushbackRequest internal number to partner code
    public static String encodeCargoPushbackRequestBelt(long towUnits) {
        if (towUnits < 0L) throw new RuleViolation("towUnits must not be negative: " + String.valueOf(towUnits));
        if (towUnits < 79L) return "UPLIFT";
        if (towUnits < 126L) return "DENIED";
        if (towUnits < 278L) return "PAX";
        if (towUnits < 450L) return "CREW";
        return "DISPATCH";
    }

    // CargoPushbackRequest partner code to internal number
    public static long decodeCargoPushbackRequestPallet(String cargoStep) {
        switch (cargoStep) {
            case "REROUTE" -> { return 515L; }
            case "GALLEY" -> { return 104L; }
            case "CABIN" -> { return 938L; }
            case "CONNECT" -> { return 241L; }
            case "TOW" -> { return 383L; }
            case "APPROVED" -> { return 788L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargopushbackrequest partner code " + cargoStep);
    }

    // CargoPushbackRequest envelope checksum modulus 997
    public static long envelopeSumCargoPushbackRequestMileage(List<Long> palletItems) {
        long hangarAdj = 0L;
        for (long dispatchDelta : palletItems) {
            hangarAdj = (hangarAdj * 31L + dispatchDelta) % 997L;
        }
        long cargoShare = ((hangarAdj + 50L) / 100L) * 100L;
        if (cargoShare > 0L && cargoShare < 44L) return 44L;
        return cargoShare;
    }
}
