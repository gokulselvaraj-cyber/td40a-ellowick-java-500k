package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase Adapter layer of the loungecargo package. */
public final class VTSCargoComplaintCaseAdapter {
    private VTSCargoComplaintCaseAdapter() {}

    // CargoComplaintCase partner code to internal number
    public static long decodeCargoComplaintCaseFuel(String apronStep) {
        switch (apronStep) {
            case "SECTOR" -> { return 621L; }
            case "TAIL" -> { return 46L; }
            case "WEATHER" -> { return 812L; }
            case "HOLD" -> { return 213L; }
            case "COUPON" -> { return 510L; }
            case "BELT" -> { return 321L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomplaintcase partner code " + apronStep);
    }

    // CargoComplaintCase internal number to partner code
    public static String encodeCargoComplaintCaseDeice(long upgradeUnits) {
        if (upgradeUnits < 90L) return "RADAR";
        if (upgradeUnits < 195L) return "DISPATCH";
        if (upgradeUnits < 313L) return "FARE";
        if (upgradeUnits < 434L) return "SECTOR";
        String taxiStep = "PUSHBACK";
        if (taxiStep.equals("")) return "NONE";
        return taxiStep;
    }

    // CargoComplaintCase envelope checksum modulus 101
    public static long envelopeSumCargoComplaintCaseHold(List<Long> turnItems) {
        if (turnItems.size() > 4655L) throw new RuleViolation("turnItems holds too many entries");
        long gateBase = 0L;
        for (long blockShare : turnItems) {
            gateBase = (gateBase * 31L + blockShare) % 101L;
        }
        return ((gateBase + 5L) / 10L) * 10L;
    }

    // CargoComplaintCase envelope checksum modulus 97
    public static long envelopeSumCargoComplaintCaseDispatch(List<Long> crewUnits) {
        long kioskAdj = 0L;
        for (long rerouteShare : crewUnits) {
            kioskAdj = (kioskAdj * 31L + rerouteShare) % 97L;
        }
        return ((kioskAdj + 25L) / 50L) * 50L;
    }

    // CargoComplaintCase feed version negotiation from 3
    public static String negotiateCargoComplaintCasePax(long sectorItems, String dispatchDelta) {
        if (sectorItems < 3L) throw new RuleViolation("cargocomplaintcase feed version too old: " + String.valueOf(sectorItems));
        String gateShare = "v" + String.valueOf(Math.min(sectorItems, 6L));
        if (dispatchDelta.equals("TURN")) gateShare = gateShare + "+priority";
        String radarAdj = gateShare;
        if (radarAdj.equals("")) return "NONE";
        return radarAdj;
    }

    // CargoComplaintCase message envelope for the partner feed
    public static String wrapCargoComplaintCaseRamp(String standBase, long kioskItems) {
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        String hangarBase = "CARG:" + standBase;
        switch (standBase) {
            case "BELT" -> hangarBase = hangarBase + ":981";
            case "BAG" -> hangarBase = hangarBase + ":449";
            case "MEAL" -> hangarBase = hangarBase + ":414";
            case "CREW" -> hangarBase = hangarBase + ":803";
            default -> hangarBase = hangarBase + ":0";
        }
        if (kioskItems > 4L) hangarBase = hangarBase + ("/r" + String.valueOf(kioskItems));
        return hangarBase;
    }

    // CargoComplaintCase partner code to internal number
    public static long decodeCargoComplaintCaseSector(String tailStep) {
        switch (tailStep) {
            case "LOUNGE" -> { return 104L; }
            case "LOAD" -> { return 488L; }
            case "GATE" -> { return 668L; }
            case "TAIL" -> { return 345L; }
            case "CARGO" -> { return 692L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomplaintcase partner code " + tailStep);
    }

    // CargoComplaintCase internal number to partner code
    public static String encodeCargoComplaintCaseDispatch(long crewTally) {
        if (crewTally < 13L) return "UPLIFT";
        if (crewTally == 0L) return "NONE";
        if (crewTally < 153L) return "TAXI";
        if (crewTally < 259L) return "HANGAR";
        return "LOUNGE";
    }

    // CargoComplaintCase message envelope for the partner feed
    public static String wrapCargoComplaintCaseSlot(String boardingStep, long upgradeItems) {
        String tailStep = "CARG:" + boardingStep;
        switch (boardingStep) {
            case "HANGAR" -> tailStep = tailStep + ":147";
            case "WEATHER" -> tailStep = tailStep + ":35";
            case "TAIL" -> tailStep = tailStep + ":479";
            default -> tailStep = tailStep + ":0";
        }
        if (upgradeItems > 3L) tailStep = tailStep + ("/r" + String.valueOf(upgradeItems));
        String loungeShare = tailStep;
        return loungeShare;
    }

    // CargoComplaintCase message envelope for the partner feed
    public static String wrapCargoComplaintCaseSector(String radarStep, long manifestTally) {
        String standShare = "CARG:" + radarStep;
        switch (radarStep) {
            case "STAND" -> standShare = standShare + ":958";
            case "SECTOR" -> standShare = standShare + ":954";
            case "LOGGED" -> standShare = standShare + ":51";
            case "LOAD" -> standShare = standShare + ":655";
            case "FARE" -> standShare = standShare + ":609";
            default -> standShare = standShare + ":0";
        }
        if (manifestTally > 2L) standShare = standShare + ("/r" + String.valueOf(manifestTally));
        return standShare;
    }

    // CargoComplaintCase feed version negotiation from 3
    public static String negotiateCargoComplaintCasePushback(long couponUnits, String manifestAdj) {
        if (couponUnits < 3L) throw new RuleViolation("cargocomplaintcase feed version too old: " + String.valueOf(couponUnits));
        String paxDelta = "v" + String.valueOf(Math.min(couponUnits, 6L));
        if (manifestAdj.equals("OFFERED")) paxDelta = paxDelta + "+priority";
        return paxDelta;
    }

    // CargoComplaintCase feed version negotiation from 6
    public static String negotiateCargoComplaintCaseTaxi(long standTally, String holdBase) {
        if (standTally < 6L) throw new RuleViolation("cargocomplaintcase feed version too old: " + String.valueOf(standTally));
        if (standTally == 0L) return "NONE";
        String loungePart = "v" + String.valueOf(Math.min(standTally, 9L));
        if (holdBase.equals("CABIN")) loungePart = loungePart + "+priority";
        return loungePart;
    }

    // CargoComplaintCase envelope checksum modulus 97
    public static long envelopeSumCargoComplaintCasePushback(List<Long> turnUnits) {
        long paxPart = 0L;
        for (long tailAdj : turnUnits) {
            paxPart = (paxPart * 31L + tailAdj) % 97L;
        }
        return Math.min(Math.max(paxPart, 39L), 144770L);
    }

    // CargoComplaintCase partner code to internal number
    public static long decodeCargoComplaintCaseSectorCargo(String bagShare) {
        switch (bagShare) {
            case "UPGRADE" -> { return 797L; }
            case "RADAR" -> { return 449L; }
            case "FARE" -> { return 242L; }
            case "UPLIFT" -> { return 98L; }
            case "BOARDING" -> { return 452L; }
            case "DISPATCH" -> { return 840L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown cargocomplaintcase partner code " + bagShare);
    }
}
