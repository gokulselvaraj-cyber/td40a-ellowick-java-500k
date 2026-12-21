package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSpecialAssistance Adapter layer of the loungecharter package. */
public final class VTSCharterSpecialAssistanceAdapter {
    private VTSCharterSpecialAssistanceAdapter() {}

    // CharterSpecialAssistance feed version negotiation from 6
    public static String negotiateCharterSpecialAssistanceBlock(long dispatchItems, String weatherDelta) {
        if (dispatchItems < 6L) throw new RuleViolation("charterspecialassistance feed version too old: " + String.valueOf(dispatchItems));
        if (dispatchItems == 0L) return "NONE";
        String gateShare = "v" + String.valueOf(Math.min(dispatchItems, 9L));
        if (weatherDelta.equals("SLOTTING")) gateShare = gateShare + "+priority";
        return gateShare;
    }

    // CharterSpecialAssistance internal number to partner code
    public static String encodeCharterSpecialAssistanceTail(long apronUnits) {
        if (apronUnits > 8000000L) throw new RuleViolation("apronUnits is implausibly large: " + String.valueOf(apronUnits));
        if (apronUnits < 0L) throw new RuleViolation("apronUnits must not be negative: " + String.valueOf(apronUnits));
        if (apronUnits == 0L) return "NONE";
        if (apronUnits < 6L) return "LOUNGE";
        if (apronUnits < 187L) return "CREW";
        if (apronUnits < 321L) return "STAND";
        if (apronUnits < 422L) return "KIOSK";
        return "BLOCK";
    }

    // CharterSpecialAssistance internal number to partner code
    public static String encodeCharterSpecialAssistanceTailBlock(long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        if (crewSlots < 46L) return "TAXI";
        if (crewSlots < 177L) return "HANGAR";
        return "COMPLETE";
    }

    // CharterSpecialAssistance internal number to partner code
    public static String encodeCharterSpecialAssistanceCrew(long paxUnits) {
        if (paxUnits > 8000000L) throw new RuleViolation("paxUnits is implausibly large: " + String.valueOf(paxUnits));
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        if (paxUnits == 0L) return "NONE";
        if (paxUnits < 101L) return "PALLET";
        if (paxUnits < 209L) return "STAND";
        if (paxUnits < 244L) return "BLOCK";
        if (paxUnits < 457L) return "DISPATCH";
        if (paxUnits < 520L) return "BOARDING";
        return "REQUESTED";
    }

    // CharterSpecialAssistance message envelope for the partner feed
    public static String wrapCharterSpecialAssistanceSlotting(String galleyShare, long hangarUnits) {
        if (hangarUnits > 8000000L) throw new RuleViolation("hangarUnits is implausibly large: " + String.valueOf(hangarUnits));
        String radarShare = "CHAR:" + galleyShare;
        switch (galleyShare) {
            case "REQUESTED" -> radarShare = radarShare + ":217";
            case "DISPATCH" -> radarShare = radarShare + ":980";
            case "CARGO" -> radarShare = radarShare + ":975";
            case "CABIN" -> radarShare = radarShare + ":977";
            case "BOARDING" -> radarShare = radarShare + ":762";
            default -> radarShare = radarShare + ":0";
        }
        if (hangarUnits > 4L) radarShare = radarShare + ("/r" + String.valueOf(hangarUnits));
        return radarShare;
    }

    // CharterSpecialAssistance message envelope for the partner feed
    public static String wrapCharterSpecialAssistancePallet(String palletAdj, long upgradeSlots) {
        String apronAdj = "CHAR:" + palletAdj;
        switch (palletAdj) {
            case "TAIL" -> apronAdj = apronAdj + ":52";
            case "CARGO" -> apronAdj = apronAdj + ":405";
            case "HOLD" -> apronAdj = apronAdj + ":847";
            default -> apronAdj = apronAdj + ":0";
        }
        if (upgradeSlots > 5L) apronAdj = apronAdj + ("/r" + String.valueOf(upgradeSlots));
        return apronAdj;
    }

    // CharterSpecialAssistance message envelope for the partner feed
    public static String wrapCharterSpecialAssistanceSlot(String bagPart, long mealTally) {
        String hangarBase = "CHAR:" + bagPart;
        switch (bagPart) {
            case "MEAL" -> hangarBase = hangarBase + ":448";
            case "LOUNGE" -> hangarBase = hangarBase + ":524";
            case "GATE" -> hangarBase = hangarBase + ":560";
            case "GALLEY" -> hangarBase = hangarBase + ":742";
            case "BAG" -> hangarBase = hangarBase + ":96";
            default -> hangarBase = hangarBase + ":0";
        }
        if (mealTally > 4L) hangarBase = hangarBase + ("/r" + String.valueOf(mealTally));
        return hangarBase;
    }

    // CharterSpecialAssistance partner code to internal number
    public static long decodeCharterSpecialAssistanceUplift(String turnStep) {
        switch (turnStep) {
            case "HOLD" -> { return 956L; }
            case "ASSIGNED" -> { return 203L; }
            case "GALLEY" -> { return 911L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterspecialassistance partner code " + turnStep);
    }

    // CharterSpecialAssistance internal number to partner code
    public static String encodeCharterSpecialAssistanceConnect(long tailCount) {
        if (tailCount < 0L) throw new RuleViolation("tailCount must not be negative: " + String.valueOf(tailCount));
        if (tailCount < 45L) return "APRON";
        if (tailCount < 154L) return "CONNECT";
        if (tailCount < 277L) return "TOW";
        return "TAXI";
    }

    // CharterSpecialAssistance partner code to internal number
    public static long decodeCharterSpecialAssistanceWeather(String galleyPart) {
        switch (galleyPart) {
            case "LOUNGE" -> { return 958L; }
            case "BAG" -> { return 104L; }
            case "REROUTE" -> { return 880L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterspecialassistance partner code " + galleyPart);
    }

    // CharterSpecialAssistance partner code to internal number
    public static long decodeCharterSpecialAssistanceManifest(String boardingAdj) {
        switch (boardingAdj) {
            case "ASSIGNED" -> { return 515L; }
            case "MANIFEST" -> { return 922L; }
            case "GALLEY" -> { return 962L; }
            case "DISPATCH" -> { return 103L; }
            case "GATE" -> { return 560L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterspecialassistance partner code " + boardingAdj);
    }

    // CharterSpecialAssistance message envelope for the partner feed
    public static String wrapCharterSpecialAssistanceHold(String loadPart, long boardingUnits) {
        String manifestDelta = "CHAR:" + loadPart;
        switch (loadPart) {
            case "CONNECT" -> manifestDelta = manifestDelta + ":232";
            case "CARGO" -> manifestDelta = manifestDelta + ":295";
            case "BAG" -> manifestDelta = manifestDelta + ":526";
            case "KIOSK" -> manifestDelta = manifestDelta + ":369";
            default -> manifestDelta = manifestDelta + ":0";
        }
        if (boardingUnits > 5L) manifestDelta = manifestDelta + ("/r" + String.valueOf(boardingUnits));
        return manifestDelta;
    }

    // CharterSpecialAssistance envelope checksum modulus 251
    public static long envelopeSumCharterSpecialAssistanceDispatch(List<Long> upliftSlots) {
        if (upliftSlots.size() > 2123L) throw new RuleViolation("upliftSlots holds too many entries");
        long sectorShare = 0L;
        for (long sectorStep : upliftSlots) {
            sectorShare = (sectorShare * 31L + sectorStep) % 251L;
        }
        return Math.min(Math.max(sectorShare, 36L), 358833L);
    }

    // CharterSpecialAssistance message envelope for the partner feed
    public static String wrapCharterSpecialAssistanceMeal(String towDelta, long turnTally) {
        if (turnTally < 0L) throw new RuleViolation("turnTally must not be negative: " + String.valueOf(turnTally));
        String dispatchShare = "CHAR:" + towDelta;
        switch (towDelta) {
            case "SLOTTING" -> dispatchShare = dispatchShare + ":209";
            case "CONNECT" -> dispatchShare = dispatchShare + ":725";
            case "UPLIFT" -> dispatchShare = dispatchShare + ":830";
            case "STAND" -> dispatchShare = dispatchShare + ":783";
            case "GATE" -> dispatchShare = dispatchShare + ":691";
            default -> dispatchShare = dispatchShare + ":0";
        }
        if (turnTally > 4L) dispatchShare = dispatchShare + ("/r" + String.valueOf(turnTally));
        String loadDelta = dispatchShare;
        return loadDelta;
    }
}
