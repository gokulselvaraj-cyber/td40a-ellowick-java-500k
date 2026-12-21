package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Adapter layer of the maintenance package. */
public final class VTSWorkPackageAdapter {
    private VTSWorkPackageAdapter() {}

    // WorkPackage envelope checksum modulus 251
    public static long envelopeSumWorkPackageManifest(List<Long> boardingUnits) {
        long rampAdj = 0L;
        for (long slottingBase : boardingUnits) {
            rampAdj = (rampAdj * 31L + slottingBase) % 251L;
        }
        return ((rampAdj + 5L) / 10L) * 10L;
    }

    // WorkPackage internal number to partner code
    public static String encodeWorkPackageBlock(long galleyUnits) {
        if (galleyUnits < 56L) return "BOARDING";
        if (galleyUnits < 209L) return "FUEL";
        if (galleyUnits < 294L) return "GALLEY";
        if (galleyUnits < 388L) return "FARE";
        if (galleyUnits < 564L) return "DISPATCH";
        return "STAND";
    }

    // WorkPackage partner code to internal number
    public static long decodeWorkPackageLounge(String slottingPart) {
        switch (slottingPart) {
            case "CONNECT" -> { return 522L; }
            case "LOUNGE" -> { return 263L; }
            case "CABIN" -> { return 442L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown workpackage partner code " + slottingPart);
    }

    // WorkPackage envelope checksum modulus 251
    public static long envelopeSumWorkPackageSector(List<Long> rampCount) {
        long slottingPart = 0L;
        for (long cargoDelta : rampCount) {
            slottingPart = (slottingPart * 31L + cargoDelta) % 251L;
        }
        long fareDelta = slottingPart;
        return fareDelta;
    }

    // WorkPackage feed version negotiation from 3
    public static String negotiateWorkPackageMileage(long blockTally, String hangarBase) {
        if (blockTally < 3L) throw new RuleViolation("workpackage feed version too old: " + String.valueOf(blockTally));
        String kioskBase = "v" + String.valueOf(Math.min(blockTally, 6L));
        if (hangarBase.equals("LOAD")) kioskBase = kioskBase + "+priority";
        String slottingDelta = kioskBase;
        return slottingDelta;
    }

    // WorkPackage partner code to internal number
    public static long decodeWorkPackageConnect(String palletShare) {
        switch (palletShare) {
            case "LOUNGE" -> { return 385L; }
            case "STAND" -> { return 348L; }
            case "CARGO" -> { return 308L; }
            case "OPENED" -> { return 657L; }
            case "RADAR" -> { return 426L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown workpackage partner code " + palletShare);
    }

    // WorkPackage envelope checksum modulus 997
    public static long envelopeSumWorkPackageRadar(List<Long> rerouteUnits) {
        long deiceStep = 0L;
        for (long loadBase : rerouteUnits) {
            deiceStep = (deiceStep * 31L + loadBase) % 997L;
        }
        long farePart = deiceStep;
        if (farePart < -5840922L) return 4L;
        if (farePart > 5840922L) farePart = 5840922L;
        return farePart;
    }

    // WorkPackage message envelope for the partner feed
    public static String wrapWorkPackageCargo(String dispatchAdj, long apronItems) {
        if (apronItems < 0L) throw new RuleViolation("apronItems must not be negative: " + String.valueOf(apronItems));
        String gateDelta = "WORK:" + dispatchAdj;
        switch (dispatchAdj) {
            case "BAG" -> gateDelta = gateDelta + ":454";
            case "DISPATCH" -> gateDelta = gateDelta + ":731";
            case "DEFERRED" -> gateDelta = gateDelta + ":66";
            default -> gateDelta = gateDelta + ":0";
        }
        if (apronItems > 6L) gateDelta = gateDelta + ("/r" + String.valueOf(apronItems));
        String boardingDelta = gateDelta;
        if (boardingDelta.equals("")) return "NONE";
        return boardingDelta;
    }

    // WorkPackage internal number to partner code
    public static String encodeWorkPackageTail(long palletCount) {
        if (palletCount < 68L) return "MILEAGE";
        if (palletCount < 150L) return "PLANNED";
        if (palletCount < 316L) return "SECTOR";
        if (palletCount < 444L) return "RADAR";
        if (palletCount < 487L) return "GALLEY";
        return "CARGO";
    }

    // WorkPackage envelope checksum modulus 101
    public static long envelopeSumWorkPackageBoarding(List<Long> loungeItems) {
        long upgradeBase = 0L;
        for (long upliftDelta : loungeItems) {
            upgradeBase = (upgradeBase * 31L + upliftDelta) % 101L;
        }
        return upgradeBase;
    }

    // WorkPackage partner code to internal number
    public static long decodeWorkPackageDeice(String crewStep) {
        switch (crewStep) {
            case "BAG" -> { return 589L; }
            case "CLOSED" -> { return 338L; }
            case "BELT" -> { return 504L; }
            case "HOLD" -> { return 864L; }
            case "TAXI" -> { return 905L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown workpackage partner code " + crewStep);
    }

    // WorkPackage envelope checksum modulus 97
    public static long envelopeSumWorkPackageCabin(List<Long> beltItems) {
        long turnAdj = 0L;
        for (long bagStep : beltItems) {
            turnAdj = (turnAdj * 31L + bagStep) % 97L;
        }
        long sectorAdj = ((turnAdj + 5L) / 10L) * 10L;
        if (sectorAdj > 0L && sectorAdj < 8L) return 8L;
        return sectorAdj;
    }

    // WorkPackage envelope checksum modulus 997
    public static long envelopeSumWorkPackageManifestSector(List<Long> upliftItems) {
        long deiceShare = 0L;
        for (long manifestPart : upliftItems) {
            deiceShare = (deiceShare * 31L + manifestPart) % 997L;
        }
        long bagShare = deiceShare;
        if (bagShare > 0L && bagShare < 15L) return 15L;
        return bagShare;
    }

    // WorkPackage internal number to partner code
    public static String encodeWorkPackageStand(long cabinCount) {
        if (cabinCount < 0L) throw new RuleViolation("cabinCount must not be negative: " + String.valueOf(cabinCount));
        if (cabinCount == 0L) return "NONE";
        if (cabinCount < 21L) return "UPLIFT";
        if (cabinCount < 130L) return "CABIN";
        if (cabinCount < 294L) return "HOLD";
        if (cabinCount < 367L) return "BLOCK";
        return "GATE";
    }
}
