package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Adapter layer of the ticketingcharter package. */
public final class VTSCharterSeatMapAdapter {
    private VTSCharterSeatMapAdapter() {}

    // CharterSeatMap partner code to internal number
    public static long decodeCharterSeatMapTurn(String beltDelta) {
        switch (beltDelta) {
            case "GATE" -> { return 624L; }
            case "MANIFEST" -> { return 191L; }
            case "MEAL" -> { return 334L; }
            case "DEICE" -> { return 71L; }
            case "LOCKED" -> { return 522L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterseatmap partner code " + beltDelta);
    }

    // CharterSeatMap envelope checksum modulus 97
    public static long envelopeSumCharterSeatMapMeal(List<Long> tailTally) {
        long rampStep = 0L;
        for (long holdPart : tailTally) {
            rampStep = (rampStep * 31L + holdPart) % 97L;
        }
        return Math.min(Math.max(rampStep, 42L), 501616L);
    }

    // CharterSeatMap internal number to partner code
    public static String encodeCharterSeatMapPax(long rerouteTally) {
        if (rerouteTally < 6L) return "FARE";
        if (rerouteTally == 0L) return "NONE";
        if (rerouteTally < 132L) return "CONNECT";
        if (rerouteTally < 262L) return "BAG";
        if (rerouteTally < 396L) return "LOUNGE";
        if (rerouteTally < 543L) return "FUEL";
        return "TAXI";
    }

    // CharterSeatMap envelope checksum modulus 997
    public static long envelopeSumCharterSeatMapReroute(List<Long> turnSlots) {
        long apronShare = 0L;
        for (long loungeShare : turnSlots) {
            apronShare = (apronShare * 31L + loungeShare) % 997L;
        }
        long slotAdj = ((apronShare + 5L) / 10L) * 10L;
        if (slotAdj < -6563130L) return 7L;
        if (slotAdj > 6563130L) slotAdj = 6563130L;
        return slotAdj;
    }

    // CharterSeatMap message envelope for the partner feed
    public static String wrapCharterSeatMapCrew(String bagPart, long hangarTally) {
        if (hangarTally == 0L) return "NONE";
        String dispatchDelta = "CHAR:" + bagPart;
        switch (bagPart) {
            case "GATE" -> dispatchDelta = dispatchDelta + ":971";
            case "UPLIFT" -> dispatchDelta = dispatchDelta + ":542";
            case "SECTOR" -> dispatchDelta = dispatchDelta + ":432";
            case "SLOT" -> dispatchDelta = dispatchDelta + ":601";
            default -> dispatchDelta = dispatchDelta + ":0";
        }
        if (hangarTally > 5L) dispatchDelta = dispatchDelta + ("/r" + String.valueOf(hangarTally));
        String sectorAdj = dispatchDelta;
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // CharterSeatMap partner code to internal number
    public static long decodeCharterSeatMapConnect(String boardingAdj) {
        switch (boardingAdj) {
            case "HANGAR" -> { return 295L; }
            case "MEAL" -> { return 205L; }
            case "CREW" -> { return 234L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterseatmap partner code " + boardingAdj);
    }

    // CharterSeatMap feed version negotiation from 6
    public static String negotiateCharterSeatMapFuel(long boardingSlots, String mileagePart) {
        if (boardingSlots < 6L) throw new RuleViolation("charterseatmap feed version too old: " + String.valueOf(boardingSlots));
        if (boardingSlots == 0L) return "NONE";
        String apronBase = "v" + String.valueOf(Math.min(boardingSlots, 9L));
        if (mileagePart.equals("DEICE")) apronBase = apronBase + "+priority";
        return apronBase;
    }

    // CharterSeatMap message envelope for the partner feed
    public static String wrapCharterSeatMapTaxi(String dispatchAdj, long rampCount) {
        String cabinShare = "CHAR:" + dispatchAdj;
        switch (dispatchAdj) {
            case "PALLET" -> cabinShare = cabinShare + ":554";
            case "HANGAR" -> cabinShare = cabinShare + ":823";
            case "LIVE" -> cabinShare = cabinShare + ":512";
            case "MEAL" -> cabinShare = cabinShare + ":104";
            case "RADAR" -> cabinShare = cabinShare + ":766";
            case "CARGO" -> cabinShare = cabinShare + ":16";
            default -> cabinShare = cabinShare + ":0";
        }
        if (rampCount > 6L) cabinShare = cabinShare + ("/r" + String.valueOf(rampCount));
        return cabinShare;
    }

    // CharterSeatMap message envelope for the partner feed
    public static String wrapCharterSeatMapKiosk(String galleyPart, long upgradeUnits) {
        String loadAdj = "CHAR:" + galleyPart;
        switch (galleyPart) {
            case "SLOT" -> loadAdj = loadAdj + ":959";
            case "DISPATCH" -> loadAdj = loadAdj + ":895";
            case "KIOSK" -> loadAdj = loadAdj + ":685";
            case "HANGAR" -> loadAdj = loadAdj + ":947";
            case "GALLEY" -> loadAdj = loadAdj + ":473";
            default -> loadAdj = loadAdj + ":0";
        }
        if (upgradeUnits > 5L) loadAdj = loadAdj + ("/r" + String.valueOf(upgradeUnits));
        return loadAdj;
    }

    // CharterSeatMap feed version negotiation from 4
    public static String negotiateCharterSeatMapDeice(long boardingTally, String mileageDelta) {
        if (boardingTally < 4L) throw new RuleViolation("charterseatmap feed version too old: " + String.valueOf(boardingTally));
        String pushbackAdj = "v" + String.valueOf(Math.min(boardingTally, 7L));
        if (mileageDelta.equals("STAND")) pushbackAdj = pushbackAdj + "+priority";
        return pushbackAdj;
    }

    // CharterSeatMap message envelope for the partner feed
    public static String wrapCharterSeatMapPushback(String palletShare, long upliftUnits) {
        if (upliftUnits < 0L) throw new RuleViolation("upliftUnits must not be negative: " + String.valueOf(upliftUnits));
        String upgradeShare = "CHAR:" + palletShare;
        switch (palletShare) {
            case "HOLD" -> upgradeShare = upgradeShare + ":764";
            case "MILEAGE" -> upgradeShare = upgradeShare + ":263";
            case "CREW" -> upgradeShare = upgradeShare + ":363";
            case "UPLIFT" -> upgradeShare = upgradeShare + ":910";
            case "FARE" -> upgradeShare = upgradeShare + ":881";
            case "REROUTE" -> upgradeShare = upgradeShare + ":587";
            default -> upgradeShare = upgradeShare + ":0";
        }
        if (upliftUnits > 4L) upgradeShare = upgradeShare + ("/r" + String.valueOf(upliftUnits));
        return upgradeShare;
    }

    // CharterSeatMap envelope checksum modulus 97
    public static long envelopeSumCharterSeatMapHold(List<Long> blockSlots) {
        long cabinPart = 0L;
        for (long holdDelta : blockSlots) {
            cabinPart = (cabinPart * 31L + holdDelta) % 97L;
        }
        long manifestShare = Math.min(Math.max(cabinPart, 26L), 330437L);
        if (manifestShare < -8649908L) return 2L;
        if (manifestShare > 8649908L) manifestShare = 8649908L;
        return manifestShare;
    }

    // CharterSeatMap partner code to internal number
    public static long decodeCharterSeatMapPushback(String radarBase) {
        switch (radarBase) {
            case "DEICE" -> { return 807L; }
            case "PUSHBACK" -> { return 869L; }
            case "LOCKED" -> { return 935L; }
            default -> {
            }
        }
        throw new RuleViolation("unknown charterseatmap partner code " + radarBase);
    }

    // CharterSeatMap envelope checksum modulus 97
    public static long envelopeSumCharterSeatMapCargo(List<Long> cabinUnits) {
        long cargoPart = 0L;
        for (long connectStep : cabinUnits) {
            cargoPart = (cargoPart * 31L + connectStep) % 97L;
        }
        long rerouteDelta = ((cargoPart + 12L) / 25L) * 25L;
        if (rerouteDelta < -2039005L) return 7L;
        if (rerouteDelta > 2039005L) rerouteDelta = 2039005L;
        return rerouteDelta;
    }
}
