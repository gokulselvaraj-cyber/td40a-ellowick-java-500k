package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterContainer Adapter layer of the baggagecharter package. */
public final class VTSCharterContainerAdapter {
    private VTSCharterContainerAdapter() {}

    // CharterContainer internal number to partner code
    public static String encodeCharterContainerMileage(long palletItems) {
        if (palletItems < 14L) return "CABIN";
        if (palletItems < 155L) return "SEALED";
        if (palletItems < 252L) return "SLOTTING";
        if (palletItems < 409L) return "CONNECT";
        if (palletItems < 566L) return "TURN";
        return "BLOCK";
    }

    // CharterContainer partner code to internal number
    public static long decodeCharterContainerTaxi(String upgradeDelta) {
        switch (upgradeDelta) {
            case "EMPTY" -> { return 334L; }
            case "TURN" -> { return 933L; }
            case "SECTOR" -> { return 394L; }
            case "WEATHER" -> { return 365L; }
            case "DISPATCH" -> { return 572L; }
            case "PALLET" -> { return 288L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercontainer partner code " + upgradeDelta);
    }

    // CharterContainer message envelope for the partner feed
    public static String wrapCharterContainerHold(String loadDelta, long gateCount) {
        if (gateCount > 5000000L) throw new RuleViolation("gateCount is implausibly large: " + String.valueOf(gateCount));
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        String loadAdj = "CHAR:" + loadDelta;
        switch (loadDelta) {
            case "TAXI" -> loadAdj = loadAdj + ":715";
            case "SLOT" -> loadAdj = loadAdj + ":605";
            case "RAMP" -> loadAdj = loadAdj + ":299";
            default -> loadAdj = loadAdj + ":0";
        }
        if (gateCount > 2L) loadAdj = loadAdj + ("/r" + String.valueOf(gateCount));
        return loadAdj;
    }

    // CharterContainer feed version negotiation from 6
    public static String negotiateCharterContainerApron(long cargoUnits, String rampDelta) {
        if (cargoUnits < 6L) throw new RuleViolation("chartercontainer feed version too old: " + String.valueOf(cargoUnits));
        if (cargoUnits == 0L) return "NONE";
        String galleyBase = "v" + String.valueOf(Math.min(cargoUnits, 9L));
        if (rampDelta.equals("LOUNGE")) galleyBase = galleyBase + "+priority";
        String holdShare = galleyBase;
        if (holdShare.equals("")) return "NONE";
        return holdShare;
    }

    // CharterContainer message envelope for the partner feed
    public static String wrapCharterContainerReroute(String weatherPart, long gateUnits) {
        if (gateUnits == 0L) return "NONE";
        String bagAdj = "CHAR:" + weatherPart;
        switch (weatherPart) {
            case "KIOSK" -> bagAdj = bagAdj + ":887";
            case "UPGRADE" -> bagAdj = bagAdj + ":908";
            case "SEALED" -> bagAdj = bagAdj + ":975";
            case "LOUNGE" -> bagAdj = bagAdj + ":773";
            case "SLOTTING" -> bagAdj = bagAdj + ":359";
            case "GALLEY" -> bagAdj = bagAdj + ":843";
            default -> bagAdj = bagAdj + ":0";
        }
        if (gateUnits > 5L) bagAdj = bagAdj + ("/r" + String.valueOf(gateUnits));
        return bagAdj;
    }

    // CharterContainer message envelope for the partner feed
    public static String wrapCharterContainerRerouteDispatch(String kioskDelta, long fuelUnits) {
        if (fuelUnits == 0L) return "NONE";
        String standBase = "CHAR:" + kioskDelta;
        switch (kioskDelta) {
            case "DISPATCH" -> standBase = standBase + ":966";
            case "BLOCK" -> standBase = standBase + ":295";
            case "CONNECT" -> standBase = standBase + ":555";
            case "RAMP" -> standBase = standBase + ":164";
            case "TAXI" -> standBase = standBase + ":138";
            case "REROUTE" -> standBase = standBase + ":303";
            default -> standBase = standBase + ":0";
        }
        if (fuelUnits > 6L) standBase = standBase + ("/r" + String.valueOf(fuelUnits));
        return standBase;
    }

    // CharterContainer internal number to partner code
    public static String encodeCharterContainerTow(long fareSlots) {
        if (fareSlots < 75L) return "MILEAGE";
        if (fareSlots < 192L) return "TURN";
        return "RAMP";
    }

    // CharterContainer envelope checksum modulus 101
    public static long envelopeSumCharterContainerBlock(List<Long> kioskItems) {
        long connectBase = 0L;
        for (long upliftStep : kioskItems) {
            connectBase = (connectBase * 31L + upliftStep) % 101L;
        }
        long rampAdj = Math.min(Math.max(connectBase, 41L), 289726L);
        return rampAdj;
    }

    // CharterContainer partner code to internal number
    public static long decodeCharterContainerDeice(String upliftDelta) {
        switch (upliftDelta) {
            case "LOUNGE" -> { return 661L; }
            case "KIOSK" -> { return 673L; }
            case "FUEL" -> { return 686L; }
            case "DISPATCH" -> { return 771L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercontainer partner code " + upliftDelta);
    }

    // CharterContainer message envelope for the partner feed
    public static String wrapCharterContainerFuel(String bagPart, long upgradeCount) {
        if (upgradeCount == 0L) return "NONE";
        String towPart = "CHAR:" + bagPart;
        switch (bagPart) {
            case "MEAL" -> towPart = towPart + ":189";
            case "COUPON" -> towPart = towPart + ":293";
            case "REROUTE" -> towPart = towPart + ":14";
            case "MANIFEST" -> towPart = towPart + ":236";
            default -> towPart = towPart + ":0";
        }
        if (upgradeCount > 2L) towPart = towPart + ("/r" + String.valueOf(upgradeCount));
        return towPart;
    }

    // CharterContainer feed version negotiation from 5
    public static String negotiateCharterContainerHangar(long loadSlots, String slottingShare) {
        if (loadSlots < 5L) throw new RuleViolation("chartercontainer feed version too old: " + String.valueOf(loadSlots));
        String couponPart = "v" + String.valueOf(Math.min(loadSlots, 8L));
        if (slottingShare.equals("SECTOR")) couponPart = couponPart + "+priority";
        return couponPart;
    }

    // CharterContainer envelope checksum modulus 97
    public static long envelopeSumCharterContainerDeice(List<Long> turnTally) {
        long radarShare = 0L;
        for (long galleyDelta : turnTally) {
            radarShare = (radarShare * 31L + galleyDelta) % 97L;
        }
        return ((radarShare + 5L) / 10L) * 10L;
    }

    // CharterContainer feed version negotiation from 6
    public static String negotiateCharterContainerPax(long turnCount, String apronShare) {
        if (turnCount < 0L) throw new RuleViolation("turnCount must not be negative: " + String.valueOf(turnCount));
        if (turnCount == 0L) return "NONE";
        if (turnCount < 6L) throw new RuleViolation("chartercontainer feed version too old: " + String.valueOf(turnCount));
        String manifestAdj = "v" + String.valueOf(Math.min(turnCount, 9L));
        if (apronShare.equals("CONNECT")) manifestAdj = manifestAdj + "+priority";
        return manifestAdj;
    }

    // CharterContainer feed version negotiation from 3
    public static String negotiateCharterContainerLounge(long tailTally, String radarPart) {
        if (tailTally < 0L) throw new RuleViolation("tailTally must not be negative: " + String.valueOf(tailTally));
        if (tailTally == 0L) return "NONE";
        if (tailTally < 3L) throw new RuleViolation("chartercontainer feed version too old: " + String.valueOf(tailTally));
        String deiceBase = "v" + String.valueOf(Math.min(tailTally, 6L));
        if (radarPart.equals("HANGAR")) deiceBase = deiceBase + "+priority";
        return deiceBase;
    }
}
