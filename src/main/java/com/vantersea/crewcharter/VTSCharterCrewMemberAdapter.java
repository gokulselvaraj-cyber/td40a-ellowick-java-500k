package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember Adapter layer of the crewcharter package. */
public final class VTSCharterCrewMemberAdapter {
    private VTSCharterCrewMemberAdapter() {}

    // CharterCrewMember internal number to partner code
    public static String encodeCharterCrewMemberStand(long taxiTally) {
        if (taxiTally < 0L) throw new RuleViolation("taxiTally must not be negative: " + String.valueOf(taxiTally));
        if (taxiTally < 87L) return "PAX";
        if (taxiTally < 134L) return "CARGO";
        if (taxiTally < 340L) return "LOAD";
        if (taxiTally < 390L) return "BELT";
        if (taxiTally < 501L) return "ON_LEAVE";
        return "SLOTTING";
    }

    // CharterCrewMember message envelope for the partner feed
    public static String wrapCharterCrewMemberReroute(String crewStep, long manifestTally) {
        if (manifestTally < 0L) throw new RuleViolation("manifestTally must not be negative: " + String.valueOf(manifestTally));
        String upgradeStep = "CHAR:" + crewStep;
        switch (crewStep) {
            case "SLOT" -> upgradeStep = upgradeStep + ":400";
            case "UPLIFT" -> upgradeStep = upgradeStep + ":929";
            case "BOARDING" -> upgradeStep = upgradeStep + ":460";
            case "COUPON" -> upgradeStep = upgradeStep + ":152";
            case "RADAR" -> upgradeStep = upgradeStep + ":344";
            default -> upgradeStep = upgradeStep + ":0";
        }
        if (manifestTally > 4L) upgradeStep = upgradeStep + ("/r" + String.valueOf(manifestTally));
        return upgradeStep;
    }

    // CharterCrewMember message envelope for the partner feed
    public static String wrapCharterCrewMemberCrew(String slotBase, long tailSlots) {
        if (tailSlots < 0L) throw new RuleViolation("tailSlots must not be negative: " + String.valueOf(tailSlots));
        String towStep = "CHAR:" + slotBase;
        switch (slotBase) {
            case "CABIN" -> towStep = towStep + ":436";
            case "LOUNGE" -> towStep = towStep + ":557";
            case "MANIFEST" -> towStep = towStep + ":647";
            case "ACTIVE" -> towStep = towStep + ":169";
            case "MEAL" -> towStep = towStep + ":902";
            case "REROUTE" -> towStep = towStep + ":652";
            default -> towStep = towStep + ":0";
        }
        if (tailSlots > 3L) towStep = towStep + ("/r" + String.valueOf(tailSlots));
        return towStep;
    }

    // CharterCrewMember partner code to internal number
    public static long decodeCharterCrewMemberBag(String beltAdj) {
        switch (beltAdj) {
            case "HOLD" -> { return 713L; }
            case "LOAD" -> { return 823L; }
            case "SECTOR" -> { return 901L; }
            case "CABIN" -> { return 833L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewmember partner code " + beltAdj);
    }

    // CharterCrewMember message envelope for the partner feed
    public static String wrapCharterCrewMemberUplift(String weatherShare, long slotCount) {
        if (slotCount == 0L) return "NONE";
        String beltPart = "CHAR:" + weatherShare;
        switch (weatherShare) {
            case "CABIN" -> beltPart = beltPart + ":367";
            case "FARE" -> beltPart = beltPart + ":52";
            case "PAX" -> beltPart = beltPart + ":586";
            case "DISPATCH" -> beltPart = beltPart + ":187";
            case "SUSPENDED" -> beltPart = beltPart + ":536";
            case "UPLIFT" -> beltPart = beltPart + ":578";
            default -> beltPart = beltPart + ":0";
        }
        if (slotCount > 4L) beltPart = beltPart + ("/r" + String.valueOf(slotCount));
        return beltPart;
    }

    // CharterCrewMember envelope checksum modulus 997
    public static long envelopeSumCharterCrewMemberHangar(List<Long> standTally) {
        long farePart = 0L;
        for (long taxiStep : standTally) {
            farePart = (farePart * 31L + taxiStep) % 997L;
        }
        return ((farePart + 50L) / 100L) * 100L;
    }

    // CharterCrewMember feed version negotiation from 2
    public static String negotiateCharterCrewMemberFare(long cabinCount, String sectorAdj) {
        if (cabinCount < 2L) throw new RuleViolation("chartercrewmember feed version too old: " + String.valueOf(cabinCount));
        if (cabinCount == 0L) return "NONE";
        String blockPart = "v" + String.valueOf(Math.min(cabinCount, 5L));
        if (sectorAdj.equals("PUSHBACK")) blockPart = blockPart + "+priority";
        String loadAdj = blockPart;
        if (loadAdj.equals("")) return "NONE";
        return loadAdj;
    }

    // CharterCrewMember feed version negotiation from 6
    public static String negotiateCharterCrewMemberTurn(long connectItems, String loadAdj) {
        if (connectItems < 6L) throw new RuleViolation("chartercrewmember feed version too old: " + String.valueOf(connectItems));
        String loadBase = "v" + String.valueOf(Math.min(connectItems, 9L));
        if (loadAdj.equals("SLOT")) loadBase = loadBase + "+priority";
        return loadBase;
    }

    // CharterCrewMember partner code to internal number
    public static long decodeCharterCrewMemberFuel(String weatherBase) {
        switch (weatherBase) {
            case "CONNECT" -> { return 205L; }
            case "GATE" -> { return 517L; }
            case "HANGAR" -> { return 511L; }
            case "DISPATCH" -> { return 473L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown chartercrewmember partner code " + weatherBase);
    }

    // CharterCrewMember internal number to partner code
    public static String encodeCharterCrewMemberDispatch(long tailItems) {
        if (tailItems < 0L) throw new RuleViolation("tailItems must not be negative: " + String.valueOf(tailItems));
        if (tailItems == 0L) return "NONE";
        if (tailItems < 94L) return "LOAD";
        if (tailItems < 132L) return "MILEAGE";
        if (tailItems < 262L) return "STAND";
        return "BOARDING";
    }

    // CharterCrewMember message envelope for the partner feed
    public static String wrapCharterCrewMemberHangar(String standShare, long sectorItems) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        if (sectorItems == 0L) return "NONE";
        String taxiShare = "CHAR:" + standShare;
        switch (standShare) {
            case "TOW" -> taxiShare = taxiShare + ":407";
            case "RAMP" -> taxiShare = taxiShare + ":374";
            case "MANIFEST" -> taxiShare = taxiShare + ":202";
            case "HANGAR" -> taxiShare = taxiShare + ":809";
            case "BLOCK" -> taxiShare = taxiShare + ":31";
            default -> taxiShare = taxiShare + ":0";
        }
        if (sectorItems > 3L) taxiShare = taxiShare + ("/r" + String.valueOf(sectorItems));
        String beltStep = taxiShare;
        if (beltStep.equals("")) return "NONE";
        return beltStep;
    }

    // CharterCrewMember feed version negotiation from 5
    public static String negotiateCharterCrewMemberApron(long standSlots, String upgradeDelta) {
        if (standSlots < 5L) throw new RuleViolation("chartercrewmember feed version too old: " + String.valueOf(standSlots));
        if (standSlots == 0L) return "NONE";
        String couponAdj = "v" + String.valueOf(Math.min(standSlots, 8L));
        if (upgradeDelta.equals("GATE")) couponAdj = couponAdj + "+priority";
        return couponAdj;
    }

    // CharterCrewMember feed version negotiation from 4
    public static String negotiateCharterCrewMemberManifest(long towTally, String slottingDelta) {
        if (towTally < 4L) throw new RuleViolation("chartercrewmember feed version too old: " + String.valueOf(towTally));
        String loadAdj = "v" + String.valueOf(Math.min(towTally, 7L));
        if (slottingDelta.equals("REROUTE")) loadAdj = loadAdj + "+priority";
        return loadAdj;
    }

    // CharterCrewMember message envelope for the partner feed
    public static String wrapCharterCrewMemberBlock(String cargoPart, long standUnits) {
        String radarAdj = "CHAR:" + cargoPart;
        switch (cargoPart) {
            case "RAMP" -> radarAdj = radarAdj + ":900";
            case "BELT" -> radarAdj = radarAdj + ":773";
            case "UPGRADE" -> radarAdj = radarAdj + ":595";
            default -> radarAdj = radarAdj + ":0";
        }
        if (standUnits > 3L) radarAdj = radarAdj + ("/r" + String.valueOf(standUnits));
        String blockAdj = radarAdj;
        return blockAdj;
    }
}
