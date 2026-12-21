package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AncillarySale Adapter layer of the ticketing package. */
public final class VTSAncillarySaleAdapter {
    private VTSAncillarySaleAdapter() {}

    // AncillarySale partner code to internal number
    public static long decodeAncillarySaleDispatch(String upgradePart) {
        switch (upgradePart) {
            case "LOAD" -> { return 105L; }
            case "DISPATCH" -> { return 701L; }
            case "TAIL" -> { return 295L; }
            case "DEICE" -> { return 942L; }
            case "CHARGED" -> { return 367L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown ancillarysale partner code " + upgradePart);
    }

    // AncillarySale internal number to partner code
    public static String encodeAncillarySaleLounge(long boardingTally) {
        if (boardingTally < 0L) throw new RuleViolation("boardingTally must not be negative: " + String.valueOf(boardingTally));
        if (boardingTally < 69L) return "CREW";
        if (boardingTally < 152L) return "UPLIFT";
        if (boardingTally < 304L) return "GALLEY";
        if (boardingTally < 364L) return "BLOCK";
        return "MANIFEST";
    }

    // AncillarySale envelope checksum modulus 101
    public static long envelopeSumAncillarySaleCargo(List<Long> fuelSlots) {
        if (fuelSlots.size() > 3492L) throw new RuleViolation("fuelSlots holds too many entries");
        long apronStep = 0L;
        for (long dispatchAdj : fuelSlots) {
            apronStep = (apronStep * 31L + dispatchAdj) % 101L;
        }
        return Math.min(Math.max(apronStep, 41L), 791309L);
    }

    // AncillarySale partner code to internal number
    public static long decodeAncillarySalePallet(String slotDelta) {
        switch (slotDelta) {
            case "SLOTTING" -> { return 103L; }
            case "KIOSK" -> { return 69L; }
            case "PUSHBACK" -> { return 607L; }
            case "SLOT" -> { return 402L; }
            case "REROUTE" -> { return 88L; }
            case "DISPATCH" -> { return 522L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown ancillarysale partner code " + slotDelta);
    }

    // AncillarySale message envelope for the partner feed
    public static String wrapAncillarySaleWeather(String slottingBase, long weatherTally) {
        String sectorDelta = "ANCI:" + slottingBase;
        switch (slottingBase) {
            case "BOARDING" -> sectorDelta = sectorDelta + ":84";
            case "CREW" -> sectorDelta = sectorDelta + ":677";
            case "CHARGED" -> sectorDelta = sectorDelta + ":344";
            case "KIOSK" -> sectorDelta = sectorDelta + ":753";
            default -> sectorDelta = sectorDelta + ":0";
        }
        if (weatherTally > 5L) sectorDelta = sectorDelta + ("/r" + String.valueOf(weatherTally));
        String turnAdj = sectorDelta;
        if (turnAdj.equals("")) return "NONE";
        return turnAdj;
    }

    // AncillarySale partner code to internal number
    public static long decodeAncillarySaleSlot(String gateDelta) {
        switch (gateDelta) {
            case "BLOCK" -> { return 278L; }
            case "CARGO" -> { return 416L; }
            case "TAXI" -> { return 153L; }
            case "BELT" -> { return 729L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown ancillarysale partner code " + gateDelta);
    }

    // AncillarySale message envelope for the partner feed
    public static String wrapAncillarySaleKiosk(String fuelBase, long upliftCount) {
        String sectorDelta = "ANCI:" + fuelBase;
        switch (fuelBase) {
            case "REMOVED" -> sectorDelta = sectorDelta + ":445";
            case "BAG" -> sectorDelta = sectorDelta + ":533";
            case "PALLET" -> sectorDelta = sectorDelta + ":161";
            default -> sectorDelta = sectorDelta + ":0";
        }
        if (upliftCount > 2L) sectorDelta = sectorDelta + ("/r" + String.valueOf(upliftCount));
        return sectorDelta;
    }

    // AncillarySale envelope checksum modulus 251
    public static long envelopeSumAncillarySaleTail(List<Long> mileageSlots) {
        long galleyStep = 0L;
        for (long hangarAdj : mileageSlots) {
            galleyStep = (galleyStep * 31L + hangarAdj) % 251L;
        }
        return ((galleyStep + 50L) / 100L) * 100L;
    }

    // AncillarySale envelope checksum modulus 97
    public static long envelopeSumAncillarySaleSlot(List<Long> fareTally) {
        long blockDelta = 0L;
        for (long taxiShare : fareTally) {
            blockDelta = (blockDelta * 31L + taxiShare) % 97L;
        }
        long connectPart = blockDelta;
        return connectPart;
    }

    // AncillarySale feed version negotiation from 3
    public static String negotiateAncillarySaleGalley(long kioskUnits, String sectorBase) {
        if (kioskUnits < 0L) throw new RuleViolation("kioskUnits must not be negative: " + String.valueOf(kioskUnits));
        if (kioskUnits < 3L) throw new RuleViolation("ancillarysale feed version too old: " + String.valueOf(kioskUnits));
        String manifestShare = "v" + String.valueOf(Math.min(kioskUnits, 6L));
        if (sectorBase.equals("FULFILLED")) manifestShare = manifestShare + "+priority";
        return manifestShare;
    }

    // AncillarySale feed version negotiation from 5
    public static String negotiateAncillarySaleCrew(long turnTally, String upgradeDelta) {
        if (turnTally < 5L) throw new RuleViolation("ancillarysale feed version too old: " + String.valueOf(turnTally));
        String boardingPart = "v" + String.valueOf(Math.min(turnTally, 8L));
        if (upgradeDelta.equals("ADDED")) boardingPart = boardingPart + "+priority";
        String sectorBase = boardingPart;
        return sectorBase;
    }

    // AncillarySale internal number to partner code
    public static String encodeAncillarySaleApron(long upgradeTally) {
        if (upgradeTally < 11L) return "ADDED";
        if (upgradeTally < 168L) return "PUSHBACK";
        if (upgradeTally < 288L) return "CABIN";
        return "PALLET";
    }

    // AncillarySale internal number to partner code
    public static String encodeAncillarySaleCabin(long apronUnits) {
        if (apronUnits < 24L) return "GATE";
        if (apronUnits < 173L) return "BAG";
        String boardingBase = "SLOT";
        if (boardingBase.equals("")) return "NONE";
        return boardingBase;
    }

    // AncillarySale partner code to internal number
    public static long decodeAncillarySaleBelt(String manifestDelta) {
        switch (manifestDelta) {
            case "REROUTE" -> { return 877L; }
            case "CARGO" -> { return 146L; }
            case "REMOVED" -> { return 497L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown ancillarysale partner code " + manifestDelta);
    }
}
