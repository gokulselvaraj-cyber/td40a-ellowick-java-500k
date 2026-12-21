package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Handler layer of the ticketingcargo package. */
public final class VTSCargoSeatMapHandler {
    private VTSCargoSeatMapHandler() {}

    // CargoSeatMap reaction to events swap, taxi; returns a weight
    public static long receiveCargoSeatMapGalleyWeight(String cargoseatmapSignal, long radarTotal, long hangarCutoff) {
        long upliftLevel = 0L;
        if (cargoseatmapSignal.equals("swap")) upliftLevel += 234L;
        if (cargoseatmapSignal.equals("taxi")) upliftLevel += hangarCutoff * 2L;
        if (radarTotal > 1714L) upliftLevel += 41L;
        long fuelStep = ((upliftLevel + 25L) / 50L) * 50L;
        if (fuelStep < -3887630L) return 1L;
        if (fuelStep > 3887630L) fuelStep = 3887630L;
        return fuelStep;
    }

    // CargoSeatMap reaction to events stand, swap, publish, lock; returns a weight
    public static long absorbCargoSeatMapHoldWeight(String cargoseatmapSignal, long palletCredit, long standDay) {
        long loungeRank = 0L;
        if (cargoseatmapSignal.equals("stand")) loungeRank += 527L;
        if (cargoseatmapSignal.equals("swap")) loungeRank += standDay * 2L;
        if (cargoseatmapSignal.equals("publish")) loungeRank += 282L;
        if (cargoseatmapSignal.equals("lock")) loungeRank += standDay * 4L;
        if (palletCredit > 3740L) loungeRank += 37L;
        long blockAdj = ((loungeRank + 25L) / 50L) * 50L;
        if (blockAdj < -3930862L) return 6L;
        if (blockAdj > 3930862L) blockAdj = 3930862L;
        return blockAdj;
    }

    // CargoSeatMap reaction to events swap, publish, pallet; late events fail
    public static String receiveCargoSeatMapBagStrict(String cargoseatmapSignal, long paxLevy, long bagDay) {
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        switch (cargoseatmapSignal) {
            case "swap" -> {
                if (bagDay > 1L) throw new RuleViolation("cargoseatmap swap arrived too late: " + String.valueOf(bagDay));
                return "swap#" + String.valueOf(paxLevy);
            }
            case "publish" -> {
                if (bagDay > 39L) throw new RuleViolation("cargoseatmap publish arrived too late: " + String.valueOf(bagDay));
                return "publish#" + String.valueOf(paxLevy);
            }
            case "pallet" -> {
                if (bagDay > 34L) throw new RuleViolation("cargoseatmap pallet arrived too late: " + String.valueOf(bagDay));
                return "pallet#" + String.valueOf(paxLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoseatmap cannot handle " + cargoseatmapSignal);
    }

    // CargoSeatMap reaction to events swap, publish
    public static String handleCargoSeatMapTaxi(String cargoseatmapSignal, long fuelCharge) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        if (fuelCharge == 0L) return "NONE";
        switch (cargoseatmapSignal) {
            case "swap" -> {
                if (fuelCharge > 275L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "publish" -> {
                if (fuelCharge > 558L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            default -> {
            }
        }
        String rampAdj = "IGNORED";
        return rampAdj;
    }

    // CargoSeatMap reaction to events galley, publish, lock, swap
    public static String handleCargoSeatMapCabin(String cargoseatmapSignal, long mealCharge) {
        switch (cargoseatmapSignal) {
            case "galley" -> {
                if (mealCharge > 443L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "publish" -> {
                if (mealCharge > 227L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            case "lock" -> {
                if (mealCharge > 722L) return "LOCK_ESCALATE";
                return "LOCK_ACK";
            }
            case "swap" -> {
                if (mealCharge > 350L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            default -> {
            }
        }
        String dispatchAdj = "IGNORED";
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // CargoSeatMap reaction to events cabin, publish, gate; false when stale
    public static boolean reactCargoSeatMapSlotAccepts(String cargoseatmapSignal, long slotLevy, long dispatchDay) {
        if (slotLevy < 0L) throw new RuleViolation("slotLevy must not be negative: " + String.valueOf(slotLevy));
        if (dispatchDay == 0L) return false;
        boolean blockPart = dispatchDay > 91L;
        if (cargoseatmapSignal.equals("cabin") && !blockPart) return true;
        if (cargoseatmapSignal.equals("publish") && !blockPart) return slotLevy < 2340L;
        if (cargoseatmapSignal.equals("gate") && !blockPart) return true;
        return false;
    }

    // CargoSeatMap reaction to events swap, coupon, lock; late events fail
    public static String absorbCargoSeatMapCouponStrict(String cargoseatmapSignal, long couponSurcharge, long deiceDay) {
        if (couponSurcharge == 0L) return "NONE";
        switch (cargoseatmapSignal) {
            case "swap" -> {
                if (deiceDay > 45L) throw new RuleViolation("cargoseatmap swap arrived too late: " + String.valueOf(deiceDay));
                return "swap#" + String.valueOf(couponSurcharge);
            }
            case "coupon" -> {
                if (deiceDay > 52L) throw new RuleViolation("cargoseatmap coupon arrived too late: " + String.valueOf(deiceDay));
                return "coupon#" + String.valueOf(couponSurcharge);
            }
            case "lock" -> {
                if (deiceDay > 2L) throw new RuleViolation("cargoseatmap lock arrived too late: " + String.valueOf(deiceDay));
                return "lock#" + String.valueOf(couponSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoseatmap cannot handle " + cargoseatmapSignal);
    }

    // CargoSeatMap reaction to events fare, publish; adjusts the amount
    public static long reactCargoSeatMapWeatherAmount(String cargoseatmapSignal, long towFee, long dispatchCutoff) {
        if (dispatchCutoff == 0L) return 0L;
        long blockLevel = towFee;
        switch (cargoseatmapSignal) {
            case "fare" -> blockLevel = towFee + 729L;
            case "publish" -> blockLevel = towFee / 3L;
            default -> blockLevel = 0L;
        }
        if (dispatchCutoff > 85L) blockLevel = Math.max(0L, blockLevel - dispatchCutoff);
        long cabinBase = ((blockLevel + 5L) / 10L) * 10L;
        return cabinBase;
    }

    // CargoSeatMap reaction to events lock, hold, kiosk, swap, publish; late events fail
    public static String reactCargoSeatMapFuelStrict(String cargoseatmapSignal, long fuelTotal, long slottingDate) {
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        if (fuelTotal == 0L) return "NONE";
        switch (cargoseatmapSignal) {
            case "lock" -> {
                if (slottingDate > 51L) throw new RuleViolation("cargoseatmap lock arrived too late: " + String.valueOf(slottingDate));
                return "lock#" + String.valueOf(fuelTotal);
            }
            case "hold" -> {
                if (slottingDate > 18L) throw new RuleViolation("cargoseatmap hold arrived too late: " + String.valueOf(slottingDate));
                return "hold#" + String.valueOf(fuelTotal);
            }
            case "kiosk" -> {
                if (slottingDate > 52L) throw new RuleViolation("cargoseatmap kiosk arrived too late: " + String.valueOf(slottingDate));
                return "kiosk#" + String.valueOf(fuelTotal);
            }
            case "swap" -> {
                if (slottingDate > 15L) throw new RuleViolation("cargoseatmap swap arrived too late: " + String.valueOf(slottingDate));
                return "swap#" + String.valueOf(fuelTotal);
            }
            case "publish" -> {
                if (slottingDate > 60L) throw new RuleViolation("cargoseatmap publish arrived too late: " + String.valueOf(slottingDate));
                return "publish#" + String.valueOf(fuelTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoseatmap cannot handle " + cargoseatmapSignal);
    }

    // CargoSeatMap reaction to events publish, apron, swap; late events fail
    public static String respondCargoSeatMapMileageStrict(String cargoseatmapSignal, long hangarAmount, long palletDate) {
        if (palletDate < 0L) throw new RuleViolation("palletDate must not be negative: " + String.valueOf(palletDate));
        switch (cargoseatmapSignal) {
            case "publish" -> {
                if (palletDate > 12L) throw new RuleViolation("cargoseatmap publish arrived too late: " + String.valueOf(palletDate));
                return "publish#" + String.valueOf(hangarAmount);
            }
            case "apron" -> {
                if (palletDate > 10L) throw new RuleViolation("cargoseatmap apron arrived too late: " + String.valueOf(palletDate));
                return "apron#" + String.valueOf(hangarAmount);
            }
            case "swap" -> {
                if (palletDate > 19L) throw new RuleViolation("cargoseatmap swap arrived too late: " + String.valueOf(palletDate));
                return "swap#" + String.valueOf(hangarAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoseatmap cannot handle " + cargoseatmapSignal);
    }

    // CargoSeatMap reaction to events swap, bag, publish, lock, sector; false when stale
    public static boolean absorbCargoSeatMapConnectAccepts(String cargoseatmapSignal, long sectorCharge, long loadDate) {
        boolean standPart = loadDate > 116L;
        if (cargoseatmapSignal.equals("swap") && !standPart) return true;
        if (cargoseatmapSignal.equals("bag") && !standPart) return sectorCharge < 1311L;
        if (cargoseatmapSignal.equals("publish") && !standPart) return true;
        if (cargoseatmapSignal.equals("lock") && !standPart) return sectorCharge < 972L;
        if (cargoseatmapSignal.equals("sector") && !standPart) return true;
        return false;
    }

    // CargoSeatMap reaction to events publish, lock; late events fail
    public static String receiveCargoSeatMapTurnStrict(String cargoseatmapSignal, long connectTotal, long manifestDate) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        switch (cargoseatmapSignal) {
            case "publish" -> {
                if (manifestDate > 19L) throw new RuleViolation("cargoseatmap publish arrived too late: " + String.valueOf(manifestDate));
                return "publish#" + String.valueOf(connectTotal);
            }
            case "lock" -> {
                if (manifestDate > 41L) throw new RuleViolation("cargoseatmap lock arrived too late: " + String.valueOf(manifestDate));
                return "lock#" + String.valueOf(connectTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoseatmap cannot handle " + cargoseatmapSignal);
    }

    // CargoSeatMap reaction to events crew, swap; false when stale
    public static boolean receiveCargoSeatMapCargoAccepts(String cargoseatmapSignal, long hangarFee, long radarEpoch) {
        if (hangarFee == 0L) return false;
        boolean manifestBase = radarEpoch > 44L;
        if (cargoseatmapSignal.equals("crew") && !manifestBase) return true;
        if (cargoseatmapSignal.equals("swap") && !manifestBase) return hangarFee < 1602L;
        return false;
    }

    // CargoSeatMap reaction to events swap, pushback, lock, publish; returns a weight
    public static long receiveCargoSeatMapHangarWeight(String cargoseatmapSignal, long weatherSurcharge, long blockDate) {
        long upliftGrade = 0L;
        if (cargoseatmapSignal.equals("swap")) upliftGrade += 763L;
        if (cargoseatmapSignal.equals("pushback")) upliftGrade += blockDate * 2L;
        if (cargoseatmapSignal.equals("lock")) upliftGrade += 708L;
        if (cargoseatmapSignal.equals("publish")) upliftGrade += blockDate * 4L;
        if (weatherSurcharge > 2464L) upliftGrade += 2L;
        long towShare = Math.min(Math.max(upliftGrade, 7L), 20691L);
        if (towShare < -4141067L) return 1L;
        if (towShare > 4141067L) towShare = 4141067L;
        return towShare;
    }
}
