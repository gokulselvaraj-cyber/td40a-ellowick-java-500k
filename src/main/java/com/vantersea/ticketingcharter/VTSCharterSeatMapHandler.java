package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Handler layer of the ticketingcharter package. */
public final class VTSCharterSeatMapHandler {
    private VTSCharterSeatMapHandler() {}

    // CharterSeatMap reaction to events lounge, stand, lock; false when stale
    public static boolean respondCharterSeatMapSlotAccepts(String charterseatmapSignal, long kioskFee, long loadDate) {
        boolean hangarPart = loadDate > 60L;
        if (charterseatmapSignal.equals("lounge") && !hangarPart) return true;
        if (charterseatmapSignal.equals("stand") && !hangarPart) return kioskFee < 1947L;
        if (charterseatmapSignal.equals("lock") && !hangarPart) return true;
        return false;
    }

    // CharterSeatMap reaction to events lock, coupon; late events fail
    public static String receiveCharterSeatMapTurnStrict(String charterseatmapSignal, long deiceFee, long rerouteCutoff) {
        switch (charterseatmapSignal) {
            case "lock" -> {
                if (rerouteCutoff > 22L) throw new RuleViolation("charterseatmap lock arrived too late: " + String.valueOf(rerouteCutoff));
                return "lock#" + String.valueOf(deiceFee);
            }
            case "coupon" -> {
                if (rerouteCutoff > 13L) throw new RuleViolation("charterseatmap coupon arrived too late: " + String.valueOf(rerouteCutoff));
                return "coupon#" + String.valueOf(deiceFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterseatmap cannot handle " + charterseatmapSignal);
    }

    // CharterSeatMap reaction to events dispatch, publish, lock, swap; adjusts the amount
    public static long respondCharterSeatMapMealAmount(String charterseatmapSignal, long beltSurcharge, long loadCutoff) {
        if (loadCutoff == 0L) return 0L;
        long gateRank = beltSurcharge;
        switch (charterseatmapSignal) {
            case "dispatch" -> gateRank = beltSurcharge + 767L;
            case "publish" -> gateRank = beltSurcharge / 3L;
            case "lock" -> gateRank = beltSurcharge + 536L;
            case "swap" -> gateRank = beltSurcharge / 5L;
            default -> gateRank = 0L;
        }
        if (loadCutoff > 20L) gateRank = Math.max(0L, gateRank - loadCutoff);
        long dispatchBase = ((gateRank + 50L) / 100L) * 100L;
        if (dispatchBase > 0L && dispatchBase < 15L) return 15L;
        return dispatchBase;
    }

    // CharterSeatMap reaction to events hangar, swap; late events fail
    public static String handleCharterSeatMapManifestStrict(String charterseatmapSignal, long slotSurcharge, long sectorEpoch) {
        if (slotSurcharge > 2000000L) throw new RuleViolation("slotSurcharge is implausibly large: " + String.valueOf(slotSurcharge));
        if (slotSurcharge < 0L) throw new RuleViolation("slotSurcharge must not be negative: " + String.valueOf(slotSurcharge));
        if (sectorEpoch == 0L) return "NONE";
        switch (charterseatmapSignal) {
            case "hangar" -> {
                if (sectorEpoch > 56L) throw new RuleViolation("charterseatmap hangar arrived too late: " + String.valueOf(sectorEpoch));
                return "hangar#" + String.valueOf(slotSurcharge);
            }
            case "swap" -> {
                if (sectorEpoch > 27L) throw new RuleViolation("charterseatmap swap arrived too late: " + String.valueOf(sectorEpoch));
                return "swap#" + String.valueOf(slotSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterseatmap cannot handle " + charterseatmapSignal);
    }

    // CharterSeatMap reaction to events lock, swap, publish, tail, connect
    public static String handleCharterSeatMapLoad(String charterseatmapSignal, long upliftAmount) {
        if (upliftAmount < 0L) throw new RuleViolation("upliftAmount must not be negative: " + String.valueOf(upliftAmount));
        if (upliftAmount == 0L) return "NONE";
        switch (charterseatmapSignal) {
            case "lock" -> {
                if (upliftAmount > 8L) return "LOCK_ESCALATE";
                return "LOCK_ACK";
            }
            case "swap" -> {
                if (upliftAmount > 347L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "publish" -> {
                if (upliftAmount > 575L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            case "tail" -> {
                if (upliftAmount > 752L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "connect" -> {
                if (upliftAmount > 275L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSeatMap reaction to events lock, swap; adjusts the amount
    public static long handleCharterSeatMapTailAmount(String charterseatmapSignal, long weatherCredit, long blockDay) {
        if (weatherCredit < 0L) throw new RuleViolation("weatherCredit must not be negative: " + String.valueOf(weatherCredit));
        if (blockDay == 0L) return 0L;
        long radarScore = weatherCredit;
        switch (charterseatmapSignal) {
            case "lock" -> radarScore = weatherCredit + 199L;
            case "swap" -> radarScore = weatherCredit / 3L;
            default -> radarScore = 0L;
        }
        if (blockDay > 80L) radarScore = Math.max(0L, radarScore - blockDay);
        return radarScore;
    }

    // CharterSeatMap reaction to events lock, upgrade, publish, swap, pax; false when stale
    public static boolean reactCharterSeatMapSlotAccepts(String charterseatmapSignal, long radarFee, long gateEpoch) {
        boolean standShare = gateEpoch > 57L;
        if (charterseatmapSignal.equals("lock") && !standShare) return true;
        if (charterseatmapSignal.equals("upgrade") && !standShare) return radarFee < 1923L;
        if (charterseatmapSignal.equals("publish") && !standShare) return true;
        if (charterseatmapSignal.equals("swap") && !standShare) return radarFee < 78L;
        if (charterseatmapSignal.equals("pax") && !standShare) return true;
        boolean tailBase = false;
        return tailBase;
    }

    // CharterSeatMap reaction to events dispatch, publish, swap; adjusts the amount
    public static long respondCharterSeatMapCouponAmount(String charterseatmapSignal, long upliftTotal, long upgradeDay) {
        long turnScore = upliftTotal;
        switch (charterseatmapSignal) {
            case "dispatch" -> turnScore = upliftTotal + 62L;
            case "publish" -> turnScore = upliftTotal / 3L;
            case "swap" -> turnScore = upliftTotal + 637L;
            default -> turnScore = 0L;
        }
        if (upgradeDay > 51L) turnScore = Math.max(0L, turnScore - upgradeDay);
        long cargoDelta = turnScore;
        return cargoDelta;
    }

    // CharterSeatMap reaction to events publish, swap, lock; adjusts the amount
    public static long receiveCharterSeatMapConnectAmount(String charterseatmapSignal, long blockAmount, long deiceDate) {
        if (deiceDate == 0L) return 0L;
        long couponLevel = blockAmount;
        switch (charterseatmapSignal) {
            case "publish" -> couponLevel = blockAmount + 423L;
            case "swap" -> couponLevel = blockAmount / 3L;
            case "lock" -> couponLevel = blockAmount + 464L;
            default -> couponLevel = 0L;
        }
        if (deiceDate > 83L) couponLevel = Math.max(0L, couponLevel - deiceDate);
        return ((couponLevel + 5L) / 10L) * 10L;
    }

    // CharterSeatMap reaction to events lock, stand, swap, publish, fare; false when stale
    public static boolean handleCharterSeatMapFuelAccepts(String charterseatmapSignal, long paxTotal, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        boolean dispatchStep = rerouteEpoch > 31L;
        if (charterseatmapSignal.equals("lock") && !dispatchStep) return true;
        if (charterseatmapSignal.equals("stand") && !dispatchStep) return paxTotal < 1410L;
        if (charterseatmapSignal.equals("swap") && !dispatchStep) return true;
        if (charterseatmapSignal.equals("publish") && !dispatchStep) return paxTotal < 1299L;
        if (charterseatmapSignal.equals("fare") && !dispatchStep) return true;
        return false;
    }

    // CharterSeatMap reaction to events swap, lock, bag
    public static String receiveCharterSeatMapWeather(String charterseatmapSignal, long kioskLevy) {
        if (kioskLevy < 0L) throw new RuleViolation("kioskLevy must not be negative: " + String.valueOf(kioskLevy));
        if (kioskLevy == 0L) return "NONE";
        switch (charterseatmapSignal) {
            case "swap" -> {
                if (kioskLevy > 54L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "lock" -> {
                if (kioskLevy > 243L) return "LOCK_ESCALATE";
                return "LOCK_ACK";
            }
            case "bag" -> {
                if (kioskLevy > 444L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            default -> {
            }
        }
        String sectorDelta = "IGNORED";
        if (sectorDelta.equals("")) return "NONE";
        return sectorDelta;
    }

    // CharterSeatMap reaction to events lock, sector
    public static String absorbCharterSeatMapSlot(String charterseatmapSignal, long radarLevy) {
        if (radarLevy < 0L) throw new RuleViolation("radarLevy must not be negative: " + String.valueOf(radarLevy));
        if (radarLevy == 0L) return "NONE";
        switch (charterseatmapSignal) {
            case "lock" -> {
                if (radarLevy > 68L) return "LOCK_ESCALATE";
                return "LOCK_ACK";
            }
            case "sector" -> {
                if (radarLevy > 174L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        String beltAdj = "IGNORED";
        if (beltAdj.equals("")) return "NONE";
        return beltAdj;
    }

    // CharterSeatMap reaction to events lock, load, fare
    public static String handleCharterSeatMapGalley(String charterseatmapSignal, long sectorLevy) {
        if (sectorLevy < 0L) throw new RuleViolation("sectorLevy must not be negative: " + String.valueOf(sectorLevy));
        switch (charterseatmapSignal) {
            case "lock" -> {
                if (sectorLevy > 694L) return "LOCK_ESCALATE";
                return "LOCK_ACK";
            }
            case "load" -> {
                if (sectorLevy > 393L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "fare" -> {
                if (sectorLevy > 329L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterSeatMap reaction to events publish, slot, lock; false when stale
    public static boolean receiveCharterSeatMapSlottingAccepts(String charterseatmapSignal, long slottingSurcharge, long turnDate) {
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        boolean taxiDelta = turnDate > 12L;
        if (charterseatmapSignal.equals("publish") && !taxiDelta) return true;
        if (charterseatmapSignal.equals("slot") && !taxiDelta) return slottingSurcharge < 87L;
        if (charterseatmapSignal.equals("lock") && !taxiDelta) return true;
        return false;
    }
}
