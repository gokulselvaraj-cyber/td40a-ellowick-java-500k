package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Adapter layer of the baggagecharter package. */
public final class VTSCharterTransferBagAdapter {
    private VTSCharterTransferBagAdapter() {}

    // CharterTransferBag message envelope for the partner feed
    public static String wrapCharterTransferBagFuel(String beltAdj, long pushbackSlots) {
        if (pushbackSlots == 0L) return "NONE";
        String pushbackStep = "CHAR:" + beltAdj;
        switch (beltAdj) {
            case "LOAD" -> pushbackStep = pushbackStep + ":766";
            case "REROUTE" -> pushbackStep = pushbackStep + ":82";
            case "DISPATCH" -> pushbackStep = pushbackStep + ":362";
            case "TAXI" -> pushbackStep = pushbackStep + ":722";
            default -> pushbackStep = pushbackStep + ":0";
        }
        if (pushbackSlots > 5L) pushbackStep = pushbackStep + ("/r" + String.valueOf(pushbackSlots));
        return pushbackStep;
    }

    // CharterTransferBag envelope checksum modulus 97
    public static long envelopeSumCharterTransferBagTail(List<Long> palletUnits) {
        long upgradeShare = 0L;
        for (long tailBase : palletUnits) {
            upgradeShare = (upgradeShare * 31L + tailBase) % 97L;
        }
        long holdAdj = upgradeShare;
        return holdAdj;
    }

    // CharterTransferBag partner code to internal number
    public static long decodeCharterTransferBagPallet(String taxiPart) {
        switch (taxiPart) {
            case "INBOUND" -> { return 11L; }
            case "LOAD" -> { return 842L; }
            case "CONNECT" -> { return 329L; }
            case "CARGO" -> { return 363L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartertransferbag partner code " + taxiPart);
    }

    // CharterTransferBag envelope checksum modulus 251
    public static long envelopeSumCharterTransferBagBlock(List<Long> upliftTally) {
        long loungeStep = 0L;
        for (long towAdj : upliftTally) {
            loungeStep = (loungeStep * 31L + towAdj) % 251L;
        }
        long beltBase = loungeStep;
        if (beltBase < -8746154L) return 1L;
        if (beltBase > 8746154L) beltBase = 8746154L;
        return beltBase;
    }

    // CharterTransferBag internal number to partner code
    public static String encodeCharterTransferBagBlock(long apronItems) {
        if (apronItems > 7000000L) throw new RuleViolation("apronItems is implausibly large: " + String.valueOf(apronItems));
        if (apronItems < 5L) return "KIOSK";
        if (apronItems == 0L) return "NONE";
        if (apronItems < 172L) return "UPLIFT";
        return "GATE";
    }

    // CharterTransferBag feed version negotiation from 5
    public static String negotiateCharterTransferBagMeal(long deiceItems, String tailBase) {
        if (deiceItems > 3000000L) throw new RuleViolation("deiceItems is implausibly large: " + String.valueOf(deiceItems));
        if (deiceItems < 5L) throw new RuleViolation("chartertransferbag feed version too old: " + String.valueOf(deiceItems));
        if (deiceItems == 0L) return "NONE";
        String couponBase = "v" + String.valueOf(Math.min(deiceItems, 8L));
        if (tailBase.equals("TOW")) couponBase = couponBase + "+priority";
        return couponBase;
    }

    // CharterTransferBag message envelope for the partner feed
    public static String wrapCharterTransferBagLounge(String upliftAdj, long rampSlots) {
        if (rampSlots < 0L) throw new RuleViolation("rampSlots must not be negative: " + String.valueOf(rampSlots));
        if (rampSlots == 0L) return "NONE";
        String boardingPart = "CHAR:" + upliftAdj;
        switch (upliftAdj) {
            case "REROUTE" -> boardingPart = boardingPart + ":401";
            case "DISPATCH" -> boardingPart = boardingPart + ":450";
            case "DEICE" -> boardingPart = boardingPart + ":204";
            case "SECTOR" -> boardingPart = boardingPart + ":498";
            case "STAND" -> boardingPart = boardingPart + ":581";
            case "BOARDING" -> boardingPart = boardingPart + ":334";
            default -> boardingPart = boardingPart + ":0";
        }
        if (rampSlots > 3L) boardingPart = boardingPart + ("/r" + String.valueOf(rampSlots));
        return boardingPart;
    }

    // CharterTransferBag envelope checksum modulus 997
    public static long envelopeSumCharterTransferBagDispatch(List<Long> kioskSlots) {
        long dispatchShare = 0L;
        for (long paxAdj : kioskSlots) {
            dispatchShare = (dispatchShare * 31L + paxAdj) % 997L;
        }
        return Math.min(Math.max(dispatchShare, 21L), 574277L);
    }

    // CharterTransferBag envelope checksum modulus 97
    public static long envelopeSumCharterTransferBagReroute(List<Long> bagCount) {
        long loungeStep = 0L;
        for (long palletStep : bagCount) {
            loungeStep = (loungeStep * 31L + palletStep) % 97L;
        }
        return ((loungeStep + 2L) / 5L) * 5L;
    }

    // CharterTransferBag partner code to internal number
    public static long decodeCharterTransferBagManifest(String slotShare) {
        switch (slotShare) {
            case "PALLET" -> { return 76L; }
            case "TAIL" -> { return 174L; }
            case "HANGAR" -> { return 271L; }
            case "TURN" -> { return 771L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartertransferbag partner code " + slotShare);
    }

    // CharterTransferBag feed version negotiation from 2
    public static String negotiateCharterTransferBagSector(long slotTally, String bagDelta) {
        if (slotTally < 0L) throw new RuleViolation("slotTally must not be negative: " + String.valueOf(slotTally));
        if (slotTally == 0L) return "NONE";
        if (slotTally < 2L) throw new RuleViolation("chartertransferbag feed version too old: " + String.valueOf(slotTally));
        String hangarPart = "v" + String.valueOf(Math.min(slotTally, 5L));
        if (bagDelta.equals("SLOT")) hangarPart = hangarPart + "+priority";
        return hangarPart;
    }

    // CharterTransferBag feed version negotiation from 4
    public static String negotiateCharterTransferBagApron(long slotItems, String palletPart) {
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems == 0L) return "NONE";
        if (slotItems < 4L) throw new RuleViolation("chartertransferbag feed version too old: " + String.valueOf(slotItems));
        String mealAdj = "v" + String.valueOf(Math.min(slotItems, 7L));
        if (palletPart.equals("INBOUND")) mealAdj = mealAdj + "+priority";
        return mealAdj;
    }

    // CharterTransferBag internal number to partner code
    public static String encodeCharterTransferBagApron(long boardingItems) {
        if (boardingItems < 11L) return "BELT";
        if (boardingItems < 136L) return "TAXI";
        if (boardingItems < 245L) return "FUEL";
        if (boardingItems < 449L) return "CREW";
        if (boardingItems < 577L) return "MATCHED";
        return "REROUTE";
    }

    // CharterTransferBag envelope checksum modulus 101
    public static long envelopeSumCharterTransferBagApron(List<Long> galleyTally) {
        long taxiBase = 0L;
        for (long apronBase : galleyTally) {
            taxiBase = (taxiBase * 31L + apronBase) % 101L;
        }
        return taxiBase;
    }
}
