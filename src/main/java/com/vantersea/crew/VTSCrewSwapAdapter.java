package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap Adapter layer of the crew package. */
public final class VTSCrewSwapAdapter {
    private VTSCrewSwapAdapter() {}

    // CrewSwap partner code to internal number
    public static long decodeCrewSwapWeather(String holdStep) {
        switch (holdStep) {
            case "TAXI" -> { return 550L; }
            case "BAG" -> { return 422L; }
            case "MILEAGE" -> { return 714L; }
            case "APPROVED" -> { return 356L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewswap partner code " + holdStep);
    }

    // CrewSwap partner code to internal number
    public static long decodeCrewSwapDeice(String gateStep) {
        switch (gateStep) {
            case "DISPATCH" -> { return 973L; }
            case "CABIN" -> { return 828L; }
            case "SECTOR" -> { return 508L; }
            case "APRON" -> { return 303L; }
            case "AGREED" -> { return 139L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewswap partner code " + gateStep);
    }

    // CrewSwap partner code to internal number
    public static long decodeCrewSwapCargo(String connectDelta) {
        switch (connectDelta) {
            case "FARE" -> { return 276L; }
            case "BELT" -> { return 895L; }
            case "CARGO" -> { return 531L; }
            case "MEAL" -> { return 541L; }
            case "WITHDRAWN" -> { return 51L; }
            case "BAG" -> { return 318L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewswap partner code " + connectDelta);
    }

    // CrewSwap internal number to partner code
    public static String encodeCrewSwapLounge(long upgradeTally) {
        if (upgradeTally > 6000000L) throw new RuleViolation("upgradeTally is implausibly large: " + String.valueOf(upgradeTally));
        if (upgradeTally < 79L) return "STAND";
        if (upgradeTally < 215L) return "MILEAGE";
        if (upgradeTally < 317L) return "RADAR";
        if (upgradeTally < 383L) return "TAXI";
        return "KIOSK";
    }

    // CrewSwap message envelope for the partner feed
    public static String wrapCrewSwapTaxi(String dispatchShare, long pushbackTally) {
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        String holdStep = "CREW:" + dispatchShare;
        switch (dispatchShare) {
            case "PAX" -> holdStep = holdStep + ":67";
            case "LOAD" -> holdStep = holdStep + ":956";
            case "OFFERED" -> holdStep = holdStep + ":25";
            case "TAIL" -> holdStep = holdStep + ":625";
            default -> holdStep = holdStep + ":0";
        }
        if (pushbackTally > 2L) holdStep = holdStep + ("/r" + String.valueOf(pushbackTally));
        return holdStep;
    }

    // CrewSwap message envelope for the partner feed
    public static String wrapCrewSwapGalley(String gatePart, long sectorUnits) {
        String crewAdj = "CREW:" + gatePart;
        switch (gatePart) {
            case "BAG" -> crewAdj = crewAdj + ":630";
            case "AGREED" -> crewAdj = crewAdj + ":385";
            case "PUSHBACK" -> crewAdj = crewAdj + ":695";
            case "TAXI" -> crewAdj = crewAdj + ":216";
            case "OFFERED" -> crewAdj = crewAdj + ":813";
            case "BLOCK" -> crewAdj = crewAdj + ":292";
            default -> crewAdj = crewAdj + ":0";
        }
        if (sectorUnits > 4L) crewAdj = crewAdj + ("/r" + String.valueOf(sectorUnits));
        return crewAdj;
    }

    // CrewSwap message envelope for the partner feed
    public static String wrapCrewSwapSector(String gateBase, long rampTally) {
        String dispatchDelta = "CREW:" + gateBase;
        switch (gateBase) {
            case "REROUTE" -> dispatchDelta = dispatchDelta + ":44";
            case "MANIFEST" -> dispatchDelta = dispatchDelta + ":73";
            case "GALLEY" -> dispatchDelta = dispatchDelta + ":687";
            case "GATE" -> dispatchDelta = dispatchDelta + ":61";
            default -> dispatchDelta = dispatchDelta + ":0";
        }
        if (rampTally > 5L) dispatchDelta = dispatchDelta + ("/r" + String.valueOf(rampTally));
        return dispatchDelta;
    }

    // CrewSwap internal number to partner code
    public static String encodeCrewSwapManifest(long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        if (upliftCount < 85L) return "SECTOR";
        if (upliftCount < 202L) return "CABIN";
        if (upliftCount < 335L) return "GALLEY";
        if (upliftCount < 432L) return "SLOTTING";
        if (upliftCount < 558L) return "BAG";
        return "APRON";
    }

    // CrewSwap message envelope for the partner feed
    public static String wrapCrewSwapDeice(String boardingPart, long sectorItems) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        String sectorStep = "CREW:" + boardingPart;
        switch (boardingPart) {
            case "CABIN" -> sectorStep = sectorStep + ":500";
            case "LOAD" -> sectorStep = sectorStep + ":918";
            case "SECTOR" -> sectorStep = sectorStep + ":668";
            default -> sectorStep = sectorStep + ":0";
        }
        if (sectorItems > 2L) sectorStep = sectorStep + ("/r" + String.valueOf(sectorItems));
        return sectorStep;
    }

    // CrewSwap partner code to internal number
    public static long decodeCrewSwapRadar(String bagDelta) {
        switch (bagDelta) {
            case "GATE" -> { return 903L; }
            case "WEATHER" -> { return 524L; }
            case "SLOT" -> { return 457L; }
            case "CONNECT" -> { return 62L; }
            case "BAG" -> { return 550L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown crewswap partner code " + bagDelta);
    }

    // CrewSwap internal number to partner code
    public static String encodeCrewSwapPallet(long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        if (mileageItems < 100L) return "HOLD";
        if (mileageItems < 138L) return "WITHDRAWN";
        if (mileageItems < 344L) return "UPLIFT";
        if (mileageItems < 388L) return "FARE";
        String pushbackShare = "DEICE";
        if (pushbackShare.equals("")) return "NONE";
        return pushbackShare;
    }

    // CrewSwap feed version negotiation from 4
    public static String negotiateCrewSwapDispatch(long radarTally, String deiceAdj) {
        if (radarTally < 4L) throw new RuleViolation("crewswap feed version too old: " + String.valueOf(radarTally));
        String couponStep = "v" + String.valueOf(Math.min(radarTally, 7L));
        if (deiceAdj.equals("STAND")) couponStep = couponStep + "+priority";
        return couponStep;
    }

    // CrewSwap internal number to partner code
    public static String encodeCrewSwapReroute(long palletTally) {
        if (palletTally < 0L) throw new RuleViolation("palletTally must not be negative: " + String.valueOf(palletTally));
        if (palletTally < 24L) return "MANIFEST";
        if (palletTally < 122L) return "LOUNGE";
        if (palletTally < 267L) return "BELT";
        if (palletTally < 380L) return "COUPON";
        if (palletTally < 561L) return "TOW";
        return "FARE";
    }

    // CrewSwap message envelope for the partner feed
    public static String wrapCrewSwapStand(String loungeDelta, long gateSlots) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        String reroutePart = "CREW:" + loungeDelta;
        switch (loungeDelta) {
            case "RAMP" -> reroutePart = reroutePart + ":14";
            case "RADAR" -> reroutePart = reroutePart + ":159";
            case "COUPON" -> reroutePart = reroutePart + ":550";
            case "STAND" -> reroutePart = reroutePart + ":301";
            case "HOLD" -> reroutePart = reroutePart + ":51";
            default -> reroutePart = reroutePart + ":0";
        }
        if (gateSlots > 2L) reroutePart = reroutePart + ("/r" + String.valueOf(gateSlots));
        return reroutePart;
    }
}
