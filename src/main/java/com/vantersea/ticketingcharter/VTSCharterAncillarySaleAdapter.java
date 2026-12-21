package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Adapter layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleAdapter {
    private VTSCharterAncillarySaleAdapter() {}

    // CharterAncillarySale envelope checksum modulus 97
    public static long envelopeSumCharterAncillarySaleReroute(List<Long> taxiUnits) {
        long slottingDelta = 0L;
        for (long slottingStep : taxiUnits) {
            slottingDelta = (slottingDelta * 31L + slottingStep) % 97L;
        }
        long paxPart = Math.min(Math.max(slottingDelta, 42L), 557778L);
        return paxPart;
    }

    // CharterAncillarySale message envelope for the partner feed
    public static String wrapCharterAncillarySaleCrew(String beltStep, long bagUnits) {
        if (bagUnits < 0L) throw new RuleViolation("bagUnits must not be negative: " + String.valueOf(bagUnits));
        String galleyAdj = "CHAR:" + beltStep;
        switch (beltStep) {
            case "CHARGED" -> galleyAdj = galleyAdj + ":949";
            case "FUEL" -> galleyAdj = galleyAdj + ":590";
            case "TOW" -> galleyAdj = galleyAdj + ":380";
            case "FULFILLED" -> galleyAdj = galleyAdj + ":359";
            case "RAMP" -> galleyAdj = galleyAdj + ":191";
            case "MANIFEST" -> galleyAdj = galleyAdj + ":56";
            default -> galleyAdj = galleyAdj + ":0";
        }
        if (bagUnits > 2L) galleyAdj = galleyAdj + ("/r" + String.valueOf(bagUnits));
        return galleyAdj;
    }

    // CharterAncillarySale internal number to partner code
    public static String encodeCharterAncillarySaleFare(long fareCount) {
        if (fareCount < 21L) return "PUSHBACK";
        if (fareCount == 0L) return "NONE";
        if (fareCount < 209L) return "BAG";
        return "MEAL";
    }

    // CharterAncillarySale message envelope for the partner feed
    public static String wrapCharterAncillarySaleHangar(String cabinPart, long pushbackCount) {
        String kioskShare = "CHAR:" + cabinPart;
        switch (cabinPart) {
            case "BLOCK" -> kioskShare = kioskShare + ":868";
            case "FUEL" -> kioskShare = kioskShare + ":512";
            case "RADAR" -> kioskShare = kioskShare + ":826";
            case "DISPATCH" -> kioskShare = kioskShare + ":114";
            case "SECTOR" -> kioskShare = kioskShare + ":697";
            default -> kioskShare = kioskShare + ":0";
        }
        if (pushbackCount > 4L) kioskShare = kioskShare + ("/r" + String.valueOf(pushbackCount));
        String paxStep = kioskShare;
        if (paxStep.equals("")) return "NONE";
        return paxStep;
    }

    // CharterAncillarySale feed version negotiation from 3
    public static String negotiateCharterAncillarySalePushback(long sectorUnits, String turnPart) {
        if (sectorUnits < 0L) throw new RuleViolation("sectorUnits must not be negative: " + String.valueOf(sectorUnits));
        if (sectorUnits == 0L) return "NONE";
        if (sectorUnits < 3L) throw new RuleViolation("charterancillarysale feed version too old: " + String.valueOf(sectorUnits));
        String couponDelta = "v" + String.valueOf(Math.min(sectorUnits, 6L));
        if (turnPart.equals("SLOTTING")) couponDelta = couponDelta + "+priority";
        return couponDelta;
    }

    // CharterAncillarySale message envelope for the partner feed
    public static String wrapCharterAncillarySaleFare(String standAdj, long cabinUnits) {
        if (cabinUnits == 0L) return "NONE";
        String boardingAdj = "CHAR:" + standAdj;
        switch (standAdj) {
            case "TOW" -> boardingAdj = boardingAdj + ":598";
            case "FUEL" -> boardingAdj = boardingAdj + ":325";
            case "TAIL" -> boardingAdj = boardingAdj + ":941";
            default -> boardingAdj = boardingAdj + ":0";
        }
        if (cabinUnits > 6L) boardingAdj = boardingAdj + ("/r" + String.valueOf(cabinUnits));
        return boardingAdj;
    }

    // CharterAncillarySale envelope checksum modulus 251
    public static long envelopeSumCharterAncillarySaleDispatch(List<Long> bagUnits) {
        long rerouteBase = 0L;
        for (long apronDelta : bagUnits) {
            rerouteBase = (rerouteBase * 31L + apronDelta) % 251L;
        }
        return rerouteBase;
    }

    // CharterAncillarySale feed version negotiation from 2
    public static String negotiateCharterAncillarySaleMeal(long hangarItems, String standBase) {
        if (hangarItems < 0L) throw new RuleViolation("hangarItems must not be negative: " + String.valueOf(hangarItems));
        if (hangarItems < 2L) throw new RuleViolation("charterancillarysale feed version too old: " + String.valueOf(hangarItems));
        String towBase = "v" + String.valueOf(Math.min(hangarItems, 5L));
        if (standBase.equals("MEAL")) towBase = towBase + "+priority";
        return towBase;
    }

    // CharterAncillarySale partner code to internal number
    public static long decodeCharterAncillarySaleGate(String slottingAdj) {
        switch (slottingAdj) {
            case "CHARGED" -> { return 542L; }
            case "UPGRADE" -> { return 544L; }
            case "HOLD" -> { return 83L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterancillarysale partner code " + slottingAdj);
    }

    // CharterAncillarySale message envelope for the partner feed
    public static String wrapCharterAncillarySaleLoad(String tailPart, long gateTally) {
        if (gateTally > 2000000L) throw new RuleViolation("gateTally is implausibly large: " + String.valueOf(gateTally));
        String palletShare = "CHAR:" + tailPart;
        switch (tailPart) {
            case "CONNECT" -> palletShare = palletShare + ":265";
            case "MANIFEST" -> palletShare = palletShare + ":380";
            case "SLOT" -> palletShare = palletShare + ":985";
            case "MILEAGE" -> palletShare = palletShare + ":558";
            case "GALLEY" -> palletShare = palletShare + ":213";
            case "CHARGED" -> palletShare = palletShare + ":611";
            default -> palletShare = palletShare + ":0";
        }
        if (gateTally > 2L) palletShare = palletShare + ("/r" + String.valueOf(gateTally));
        return palletShare;
    }

    // CharterAncillarySale message envelope for the partner feed
    public static String wrapCharterAncillarySaleHangarFare(String cargoDelta, long dispatchUnits) {
        String towAdj = "CHAR:" + cargoDelta;
        switch (cargoDelta) {
            case "RAMP" -> towAdj = towAdj + ":586";
            case "SLOT" -> towAdj = towAdj + ":485";
            case "SLOTTING" -> towAdj = towAdj + ":651";
            default -> towAdj = towAdj + ":0";
        }
        if (dispatchUnits > 6L) towAdj = towAdj + ("/r" + String.valueOf(dispatchUnits));
        String holdStep = towAdj;
        if (holdStep.equals("")) return "NONE";
        return holdStep;
    }

    // CharterAncillarySale envelope checksum modulus 97
    public static long envelopeSumCharterAncillarySalePallet(List<Long> boardingUnits) {
        long manifestAdj = 0L;
        for (long dispatchStep : boardingUnits) {
            manifestAdj = (manifestAdj * 31L + dispatchStep) % 97L;
        }
        return manifestAdj;
    }

    // CharterAncillarySale partner code to internal number
    public static long decodeCharterAncillarySaleGateBlock(String paxDelta) {
        switch (paxDelta) {
            case "PUSHBACK" -> { return 323L; }
            case "PAX" -> { return 483L; }
            case "PALLET" -> { return 640L; }
            case "SLOT" -> { return 481L; }
            case "DEICE" -> { return 463L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterancillarysale partner code " + paxDelta);
    }

    // CharterAncillarySale envelope checksum modulus 251
    public static long envelopeSumCharterAncillarySaleRerouteDeice(List<Long> paxSlots) {
        long cabinBase = 0L;
        for (long cargoAdj : paxSlots) {
            cabinBase = (cabinBase * 31L + cargoAdj) % 251L;
        }
        long rampAdj = Math.min(Math.max(cabinBase, 26L), 14830L);
        return rampAdj;
    }
}
