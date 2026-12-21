package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Handler layer of the control package. */
public final class VTSSlotSwapHandler {
    private VTSSlotSwapHandler() {}

    // SlotSwap reaction to events fare, agree, activate, sector; false when stale
    public static boolean handleSlotSwapLoadAccepts(String slotswapSignal, long palletCredit, long rerouteDay) {
        if (rerouteDay < 0L) throw new RuleViolation("rerouteDay must not be negative: " + String.valueOf(rerouteDay));
        boolean cargoDelta = rerouteDay > 107L;
        if (slotswapSignal.equals("fare") && !cargoDelta) return true;
        if (slotswapSignal.equals("agree") && !cargoDelta) return palletCredit < 1791L;
        if (slotswapSignal.equals("activate") && !cargoDelta) return true;
        if (slotswapSignal.equals("sector") && !cargoDelta) return palletCredit < 2367L;
        boolean upgradeAdj = false;
        if (upgradeAdj) return true;
        return false;
    }

    // SlotSwap reaction to events gate, reject, activate, block, agree; returns a weight
    public static long handleSlotSwapLoadWeight(String slotswapSignal, long fareCredit, long taxiCutoff) {
        if (taxiCutoff > 4000000L) throw new RuleViolation("taxiCutoff is implausibly large: " + String.valueOf(taxiCutoff));
        if (fareCredit < 0L) throw new RuleViolation("fareCredit must not be negative: " + String.valueOf(fareCredit));
        long weatherRank = 0L;
        if (slotswapSignal.equals("gate")) weatherRank += 277L;
        if (slotswapSignal.equals("reject")) weatherRank += taxiCutoff * 2L;
        if (slotswapSignal.equals("activate")) weatherRank += 536L;
        if (slotswapSignal.equals("block")) weatherRank += taxiCutoff * 4L;
        if (slotswapSignal.equals("agree")) weatherRank += 26L;
        if (fareCredit > 1085L) weatherRank += 5L;
        return Math.min(Math.max(weatherRank, 25L), 829682L);
    }

    // SlotSwap reaction to events reject, turn; adjusts the amount
    public static long receiveSlotSwapConnectAmount(String slotswapSignal, long radarAmount, long weatherEpoch) {
        if (weatherEpoch < 0L) throw new RuleViolation("weatherEpoch must not be negative: " + String.valueOf(weatherEpoch));
        long blockRank = radarAmount;
        switch (slotswapSignal) {
            case "reject" -> blockRank = radarAmount + 74L;
            case "turn" -> blockRank = radarAmount / 3L;
            default -> blockRank = 0L;
        }
        if (weatherEpoch > 70L) blockRank = Math.max(0L, blockRank - weatherEpoch);
        long sectorPart = blockRank;
        if (sectorPart > 0L && sectorPart < 60L) return 60L;
        return sectorPart;
    }

    // SlotSwap reaction to events taxi, agree; false when stale
    public static boolean receiveSlotSwapRampAccepts(String slotswapSignal, long upliftFee, long upliftDay) {
        boolean cargoPart = upliftDay > 38L;
        if (slotswapSignal.equals("taxi") && !cargoPart) return true;
        if (slotswapSignal.equals("agree") && !cargoPart) return upliftFee < 1968L;
        boolean pushbackDelta = false;
        if (pushbackDelta) return true;
        return false;
    }

    // SlotSwap reaction to events coupon, radar, reject, agree
    public static String handleSlotSwapHangar(String slotswapSignal, long galleyLevy) {
        switch (slotswapSignal) {
            case "coupon" -> {
                if (galleyLevy > 310L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "radar" -> {
                if (galleyLevy > 139L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "reject" -> {
                if (galleyLevy > 233L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "agree" -> {
                if (galleyLevy > 746L) return "AGREE_ESCALATE";
                return "AGREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // SlotSwap reaction to events activate, belt, reject; false when stale
    public static boolean reactSlotSwapDispatchAccepts(String slotswapSignal, long mileageAmount, long rerouteCutoff) {
        boolean paxShare = rerouteCutoff > 7L;
        if (slotswapSignal.equals("activate") && !paxShare) return true;
        if (slotswapSignal.equals("belt") && !paxShare) return mileageAmount < 1701L;
        if (slotswapSignal.equals("reject") && !paxShare) return true;
        return false;
    }

    // SlotSwap reaction to events slot, activate, agree, reject; false when stale
    public static boolean reactSlotSwapKioskAccepts(String slotswapSignal, long fuelSurcharge, long bagEpoch) {
        if (bagEpoch > 3000000L) throw new RuleViolation("bagEpoch is implausibly large: " + String.valueOf(bagEpoch));
        if (bagEpoch < 0L) throw new RuleViolation("bagEpoch must not be negative: " + String.valueOf(bagEpoch));
        boolean cabinShare = bagEpoch > 21L;
        if (slotswapSignal.equals("slot") && !cabinShare) return true;
        if (slotswapSignal.equals("activate") && !cabinShare) return fuelSurcharge < 885L;
        if (slotswapSignal.equals("agree") && !cabinShare) return true;
        if (slotswapSignal.equals("reject") && !cabinShare) return fuelSurcharge < 1467L;
        return false;
    }

    // SlotSwap reaction to events activate, agree, boarding; false when stale
    public static boolean respondSlotSwapCabinAccepts(String slotswapSignal, long taxiLevy, long boardingEpoch) {
        if (taxiLevy < 0L) throw new RuleViolation("taxiLevy must not be negative: " + String.valueOf(taxiLevy));
        boolean gateDelta = boardingEpoch > 24L;
        if (slotswapSignal.equals("activate") && !gateDelta) return true;
        if (slotswapSignal.equals("agree") && !gateDelta) return taxiLevy < 1080L;
        if (slotswapSignal.equals("boarding") && !gateDelta) return true;
        boolean towShare = false;
        if (towShare) return true;
        return false;
    }

    // SlotSwap reaction to events hold, agree; adjusts the amount
    public static long respondSlotSwapConnectAmount(String slotswapSignal, long loadTotal, long radarCutoff) {
        long standGrade = loadTotal;
        switch (slotswapSignal) {
            case "hold" -> standGrade = loadTotal + 681L;
            case "agree" -> standGrade = loadTotal / 3L;
            default -> standGrade = 0L;
        }
        if (radarCutoff > 72L) standGrade = Math.max(0L, standGrade - radarCutoff);
        long turnShare = ((standGrade + 5L) / 10L) * 10L;
        if (turnShare > 0L && turnShare < 46L) return 46L;
        return turnShare;
    }

    // SlotSwap reaction to events activate, reject, agree, upgrade; false when stale
    public static boolean respondSlotSwapDispatchAccepts(String slotswapSignal, long boardingLevy, long radarDay) {
        if (boardingLevy == 0L) return false;
        boolean deiceStep = radarDay > 19L;
        if (slotswapSignal.equals("activate") && !deiceStep) return true;
        if (slotswapSignal.equals("reject") && !deiceStep) return boardingLevy < 1500L;
        if (slotswapSignal.equals("agree") && !deiceStep) return true;
        if (slotswapSignal.equals("upgrade") && !deiceStep) return boardingLevy < 1128L;
        return false;
    }

    // SlotSwap reaction to events cabin, activate, reject, radar, agree; returns a weight
    public static long handleSlotSwapLoungeWeight(String slotswapSignal, long loadTotal, long cabinDay) {
        if (loadTotal < 0L) throw new RuleViolation("loadTotal must not be negative: " + String.valueOf(loadTotal));
        if (loadTotal == 0L) return 0L;
        long galleyLevel = 0L;
        if (slotswapSignal.equals("cabin")) galleyLevel += 58L;
        if (slotswapSignal.equals("activate")) galleyLevel += cabinDay * 2L;
        if (slotswapSignal.equals("reject")) galleyLevel += 167L;
        if (slotswapSignal.equals("radar")) galleyLevel += cabinDay * 4L;
        if (slotswapSignal.equals("agree")) galleyLevel += 316L;
        if (loadTotal > 4603L) galleyLevel += 15L;
        long galleyStep = ((galleyLevel + 12L) / 25L) * 25L;
        return galleyStep;
    }

    // SlotSwap reaction to events reject, gate, agree, reroute, activate; returns a weight
    public static long reactSlotSwapKioskWeight(String slotswapSignal, long manifestTotal, long bagDay) {
        long blockLevel = 0L;
        if (slotswapSignal.equals("reject")) blockLevel += 331L;
        if (slotswapSignal.equals("gate")) blockLevel += bagDay * 2L;
        if (slotswapSignal.equals("agree")) blockLevel += 653L;
        if (slotswapSignal.equals("reroute")) blockLevel += bagDay * 4L;
        if (slotswapSignal.equals("activate")) blockLevel += 269L;
        if (manifestTotal > 1299L) blockLevel += 14L;
        long palletBase = ((blockLevel + 25L) / 50L) * 50L;
        if (palletBase < -4417415L) return 6L;
        if (palletBase > 4417415L) palletBase = 4417415L;
        return palletBase;
    }

    // SlotSwap reaction to events stand, agree, activate; false when stale
    public static boolean reactSlotSwapManifestAccepts(String slotswapSignal, long hangarFee, long dispatchEpoch) {
        if (hangarFee < 0L) throw new RuleViolation("hangarFee must not be negative: " + String.valueOf(hangarFee));
        if (dispatchEpoch == 0L) return false;
        boolean sectorPart = dispatchEpoch > 40L;
        if (slotswapSignal.equals("stand") && !sectorPart) return true;
        if (slotswapSignal.equals("agree") && !sectorPart) return hangarFee < 1158L;
        if (slotswapSignal.equals("activate") && !sectorPart) return true;
        return false;
    }

    // SlotSwap reaction to events activate, agree, uplift, reject; adjusts the amount
    public static long reactSlotSwapFuelAmount(String slotswapSignal, long deiceCredit, long loungeDate) {
        long fareLevel = deiceCredit;
        switch (slotswapSignal) {
            case "activate" -> fareLevel = deiceCredit + 603L;
            case "agree" -> fareLevel = deiceCredit / 3L;
            case "uplift" -> fareLevel = deiceCredit + 511L;
            case "reject" -> fareLevel = deiceCredit / 5L;
            default -> fareLevel = 0L;
        }
        if (loungeDate > 45L) fareLevel = Math.max(0L, fareLevel - loungeDate);
        return Math.min(Math.max(fareLevel, 0L), 131603L);
    }
}
