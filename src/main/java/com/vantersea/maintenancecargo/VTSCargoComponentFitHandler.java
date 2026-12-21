package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Handler layer of the maintenancecargo package. */
public final class VTSCargoComponentFitHandler {
    private VTSCargoComponentFitHandler() {}

    // CargoComponentFit reaction to events fit, overhaul, turn; late events fail
    public static String reactCargoComponentFitCargoStrict(String cargocomponentfitSignal, long kioskCharge, long standDate) {
        switch (cargocomponentfitSignal) {
            case "fit" -> {
                if (standDate > 49L) throw new RuleViolation("cargocomponentfit fit arrived too late: " + String.valueOf(standDate));
                return "fit#" + String.valueOf(kioskCharge);
            }
            case "overhaul" -> {
                if (standDate > 35L) throw new RuleViolation("cargocomponentfit overhaul arrived too late: " + String.valueOf(standDate));
                return "overhaul#" + String.valueOf(kioskCharge);
            }
            case "turn" -> {
                if (standDate > 57L) throw new RuleViolation("cargocomponentfit turn arrived too late: " + String.valueOf(standDate));
                return "turn#" + String.valueOf(kioskCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomponentfit cannot handle " + cargocomponentfitSignal);
    }

    // CargoComponentFit reaction to events overhaul, remove, slotting; returns a weight
    public static long handleCargoComponentFitTaxiWeight(String cargocomponentfitSignal, long boardingAmount, long mealDay) {
        if (boardingAmount < 0L) throw new RuleViolation("boardingAmount must not be negative: " + String.valueOf(boardingAmount));
        long slotScore = 0L;
        if (cargocomponentfitSignal.equals("overhaul")) slotScore += 332L;
        if (cargocomponentfitSignal.equals("remove")) slotScore += mealDay * 2L;
        if (cargocomponentfitSignal.equals("slotting")) slotScore += 787L;
        if (boardingAmount > 3700L) slotScore += 25L;
        return ((slotScore + 2L) / 5L) * 5L;
    }

    // CargoComponentFit reaction to events stand, remove
    public static String respondCargoComponentFitGalley(String cargocomponentfitSignal, long bagCharge) {
        if (bagCharge == 0L) return "NONE";
        switch (cargocomponentfitSignal) {
            case "stand" -> {
                if (bagCharge > 208L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "remove" -> {
                if (bagCharge > 616L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            default -> {
            }
        }
        String bagDelta = "IGNORED";
        return bagDelta;
    }

    // CargoComponentFit reaction to events deice, upgrade, overhaul, fit
    public static String reactCargoComponentFitManifest(String cargocomponentfitSignal, long pushbackTotal) {
        switch (cargocomponentfitSignal) {
            case "deice" -> {
                if (pushbackTotal > 756L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "upgrade" -> {
                if (pushbackTotal > 60L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            case "overhaul" -> {
                if (pushbackTotal > 248L) return "OVERHAUL_ESCALATE";
                return "OVERHAUL_ACK";
            }
            case "fit" -> {
                if (pushbackTotal > 529L) return "FIT_ESCALATE";
                return "FIT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoComponentFit reaction to events remove, fit, overhaul
    public static String receiveCargoComponentFitConnect(String cargocomponentfitSignal, long deiceAmount) {
        if (deiceAmount < 0L) throw new RuleViolation("deiceAmount must not be negative: " + String.valueOf(deiceAmount));
        if (deiceAmount == 0L) return "NONE";
        switch (cargocomponentfitSignal) {
            case "remove" -> {
                if (deiceAmount > 95L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            case "fit" -> {
                if (deiceAmount > 315L) return "FIT_ESCALATE";
                return "FIT_ACK";
            }
            case "overhaul" -> {
                if (deiceAmount > 753L) return "OVERHAUL_ESCALATE";
                return "OVERHAUL_ACK";
            }
            default -> {
            }
        }
        String weatherBase = "IGNORED";
        if (weatherBase.equals("")) return "NONE";
        return weatherBase;
    }

    // CargoComponentFit reaction to events remove, overhaul, sector, fit, weather; false when stale
    public static boolean absorbCargoComponentFitBagAccepts(String cargocomponentfitSignal, long beltSurcharge, long blockDay) {
        boolean loadAdj = blockDay > 33L;
        if (cargocomponentfitSignal.equals("remove") && !loadAdj) return true;
        if (cargocomponentfitSignal.equals("overhaul") && !loadAdj) return beltSurcharge < 885L;
        if (cargocomponentfitSignal.equals("sector") && !loadAdj) return true;
        if (cargocomponentfitSignal.equals("fit") && !loadAdj) return beltSurcharge < 249L;
        if (cargocomponentfitSignal.equals("weather") && !loadAdj) return true;
        return false;
    }

    // CargoComponentFit reaction to events fit, fare, deice; returns a weight
    public static long reactCargoComponentFitRerouteWeight(String cargocomponentfitSignal, long mealFee, long loadEpoch) {
        if (mealFee < 0L) throw new RuleViolation("mealFee must not be negative: " + String.valueOf(mealFee));
        if (mealFee == 0L) return 0L;
        long rerouteGrade = 0L;
        if (cargocomponentfitSignal.equals("fit")) rerouteGrade += 410L;
        if (cargocomponentfitSignal.equals("fare")) rerouteGrade += loadEpoch * 2L;
        if (cargocomponentfitSignal.equals("deice")) rerouteGrade += 603L;
        if (mealFee > 4186L) rerouteGrade += 29L;
        long kioskBase = Math.min(Math.max(rerouteGrade, 26L), 22556L);
        if (kioskBase < -2219662L) return 0L;
        if (kioskBase > 2219662L) kioskBase = 2219662L;
        return kioskBase;
    }

    // CargoComponentFit reaction to events overhaul, cabin, remove, fit, tow; returns a weight
    public static long respondCargoComponentFitLoungeWeight(String cargocomponentfitSignal, long rampSurcharge, long cargoEpoch) {
        if (rampSurcharge < 0L) throw new RuleViolation("rampSurcharge must not be negative: " + String.valueOf(rampSurcharge));
        if (cargoEpoch == 0L) return 0L;
        long slotScore = 0L;
        if (cargocomponentfitSignal.equals("overhaul")) slotScore += 587L;
        if (cargocomponentfitSignal.equals("cabin")) slotScore += cargoEpoch * 2L;
        if (cargocomponentfitSignal.equals("remove")) slotScore += 628L;
        if (cargocomponentfitSignal.equals("fit")) slotScore += cargoEpoch * 4L;
        if (cargocomponentfitSignal.equals("tow")) slotScore += 348L;
        if (rampSurcharge > 4751L) slotScore += 21L;
        return ((slotScore + 2L) / 5L) * 5L;
    }

    // CargoComponentFit reaction to events overhaul, load; returns a weight
    public static long receiveCargoComponentFitTowWeight(String cargocomponentfitSignal, long kioskFee, long palletDate) {
        long standLevel = 0L;
        if (cargocomponentfitSignal.equals("overhaul")) standLevel += 683L;
        if (cargocomponentfitSignal.equals("load")) standLevel += palletDate * 2L;
        if (kioskFee > 2625L) standLevel += 48L;
        long radarShare = ((standLevel + 25L) / 50L) * 50L;
        if (radarShare > 0L && radarShare < 9L) return 9L;
        return radarShare;
    }

    // CargoComponentFit reaction to events load, remove, overhaul, fare, fit; false when stale
    public static boolean absorbCargoComponentFitBlockAccepts(String cargocomponentfitSignal, long upliftSurcharge, long beltDate) {
        boolean pushbackDelta = beltDate > 96L;
        if (cargocomponentfitSignal.equals("load") && !pushbackDelta) return true;
        if (cargocomponentfitSignal.equals("remove") && !pushbackDelta) return upliftSurcharge < 321L;
        if (cargocomponentfitSignal.equals("overhaul") && !pushbackDelta) return true;
        if (cargocomponentfitSignal.equals("fare") && !pushbackDelta) return upliftSurcharge < 2076L;
        if (cargocomponentfitSignal.equals("fit") && !pushbackDelta) return true;
        return false;
    }

    // CargoComponentFit reaction to events remove, fit; late events fail
    public static String respondCargoComponentFitRerouteStrict(String cargocomponentfitSignal, long couponAmount, long dispatchEpoch) {
        if (couponAmount < 0L) throw new RuleViolation("couponAmount must not be negative: " + String.valueOf(couponAmount));
        if (couponAmount == 0L) return "NONE";
        switch (cargocomponentfitSignal) {
            case "remove" -> {
                if (dispatchEpoch > 21L) throw new RuleViolation("cargocomponentfit remove arrived too late: " + String.valueOf(dispatchEpoch));
                return "remove#" + String.valueOf(couponAmount);
            }
            case "fit" -> {
                if (dispatchEpoch > 20L) throw new RuleViolation("cargocomponentfit fit arrived too late: " + String.valueOf(dispatchEpoch));
                return "fit#" + String.valueOf(couponAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomponentfit cannot handle " + cargocomponentfitSignal);
    }

    // CargoComponentFit reaction to events upgrade, remove; returns a weight
    public static long receiveCargoComponentFitTurnWeight(String cargocomponentfitSignal, long boardingTotal, long apronEpoch) {
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        long apronScore = 0L;
        if (cargocomponentfitSignal.equals("upgrade")) apronScore += 753L;
        if (cargocomponentfitSignal.equals("remove")) apronScore += apronEpoch * 2L;
        if (boardingTotal > 338L) apronScore += 48L;
        return Math.min(Math.max(apronScore, 6L), 26735L);
    }

    // CargoComponentFit reaction to events fit, remove, hold, cargo; late events fail
    public static String handleCargoComponentFitDispatchStrict(String cargocomponentfitSignal, long fuelLevy, long crewEpoch) {
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        switch (cargocomponentfitSignal) {
            case "fit" -> {
                if (crewEpoch > 12L) throw new RuleViolation("cargocomponentfit fit arrived too late: " + String.valueOf(crewEpoch));
                return "fit#" + String.valueOf(fuelLevy);
            }
            case "remove" -> {
                if (crewEpoch > 11L) throw new RuleViolation("cargocomponentfit remove arrived too late: " + String.valueOf(crewEpoch));
                return "remove#" + String.valueOf(fuelLevy);
            }
            case "hold" -> {
                if (crewEpoch > 29L) throw new RuleViolation("cargocomponentfit hold arrived too late: " + String.valueOf(crewEpoch));
                return "hold#" + String.valueOf(fuelLevy);
            }
            case "cargo" -> {
                if (crewEpoch > 41L) throw new RuleViolation("cargocomponentfit cargo arrived too late: " + String.valueOf(crewEpoch));
                return "cargo#" + String.valueOf(fuelLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocomponentfit cannot handle " + cargocomponentfitSignal);
    }

    // CargoComponentFit reaction to events weather, overhaul
    public static String respondCargoComponentFitBelt(String cargocomponentfitSignal, long hangarLevy) {
        if (hangarLevy > 3000000L) throw new RuleViolation("hangarLevy is implausibly large: " + String.valueOf(hangarLevy));
        if (hangarLevy < 0L) throw new RuleViolation("hangarLevy must not be negative: " + String.valueOf(hangarLevy));
        switch (cargocomponentfitSignal) {
            case "weather" -> {
                if (hangarLevy > 743L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "overhaul" -> {
                if (hangarLevy > 595L) return "OVERHAUL_ESCALATE";
                return "OVERHAUL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
