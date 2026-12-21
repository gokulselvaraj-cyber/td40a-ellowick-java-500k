package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroundVehicle Handler layer of the turnaround package. */
public final class VTSGroundVehicleHandler {
    private VTSGroundVehicleHandler() {}

    // GroundVehicle reaction to events block, weather, assign, repair, release; false when stale
    public static boolean handleGroundVehicleCabinAccepts(String groundvehicleSignal, long turnSurcharge, long loadDate) {
        if (loadDate > 4000000L) throw new RuleViolation("loadDate is implausibly large: " + String.valueOf(loadDate));
        if (turnSurcharge < 0L) throw new RuleViolation("turnSurcharge must not be negative: " + String.valueOf(turnSurcharge));
        if (loadDate == 0L) return false;
        boolean upgradePart = loadDate > 69L;
        if (groundvehicleSignal.equals("block") && !upgradePart) return true;
        if (groundvehicleSignal.equals("weather") && !upgradePart) return turnSurcharge < 507L;
        if (groundvehicleSignal.equals("assign") && !upgradePart) return true;
        if (groundvehicleSignal.equals("repair") && !upgradePart) return turnSurcharge < 1668L;
        if (groundvehicleSignal.equals("release") && !upgradePart) return true;
        return false;
    }

    // GroundVehicle reaction to events stand, release, assign, cabin
    public static String absorbGroundVehicleTaxi(String groundvehicleSignal, long upgradeAmount) {
        switch (groundvehicleSignal) {
            case "stand" -> {
                if (upgradeAmount > 757L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "release" -> {
                if (upgradeAmount > 155L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "assign" -> {
                if (upgradeAmount > 599L) return "ASSIGN_ESCALATE";
                return "ASSIGN_ACK";
            }
            case "cabin" -> {
                if (upgradeAmount > 747L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // GroundVehicle reaction to events assign, connect, repair; late events fail
    public static String reactGroundVehicleKioskStrict(String groundvehicleSignal, long boardingAmount, long galleyDate) {
        if (galleyDate > 5000000L) throw new RuleViolation("galleyDate is implausibly large: " + String.valueOf(galleyDate));
        switch (groundvehicleSignal) {
            case "assign" -> {
                if (galleyDate > 17L) throw new RuleViolation("groundvehicle assign arrived too late: " + String.valueOf(galleyDate));
                return "assign#" + String.valueOf(boardingAmount);
            }
            case "connect" -> {
                if (galleyDate > 13L) throw new RuleViolation("groundvehicle connect arrived too late: " + String.valueOf(galleyDate));
                return "connect#" + String.valueOf(boardingAmount);
            }
            case "repair" -> {
                if (galleyDate > 57L) throw new RuleViolation("groundvehicle repair arrived too late: " + String.valueOf(galleyDate));
                return "repair#" + String.valueOf(boardingAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("groundvehicle cannot handle " + groundvehicleSignal);
    }

    // GroundVehicle reaction to events connect, cargo, repair; late events fail
    public static String reactGroundVehicleTaxiStrict(String groundvehicleSignal, long slotAmount, long galleyDay) {
        if (galleyDay < 0L) throw new RuleViolation("galleyDay must not be negative: " + String.valueOf(galleyDay));
        switch (groundvehicleSignal) {
            case "connect" -> {
                if (galleyDay > 34L) throw new RuleViolation("groundvehicle connect arrived too late: " + String.valueOf(galleyDay));
                return "connect#" + String.valueOf(slotAmount);
            }
            case "cargo" -> {
                if (galleyDay > 27L) throw new RuleViolation("groundvehicle cargo arrived too late: " + String.valueOf(galleyDay));
                return "cargo#" + String.valueOf(slotAmount);
            }
            case "repair" -> {
                if (galleyDay > 8L) throw new RuleViolation("groundvehicle repair arrived too late: " + String.valueOf(galleyDay));
                return "repair#" + String.valueOf(slotAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("groundvehicle cannot handle " + groundvehicleSignal);
    }

    // GroundVehicle reaction to events repair, assign, pallet, meal, release; adjusts the amount
    public static long reactGroundVehicleGateAmount(String groundvehicleSignal, long fareAmount, long deiceDay) {
        if (fareAmount < 0L) throw new RuleViolation("fareAmount must not be negative: " + String.valueOf(fareAmount));
        long tailLevel = fareAmount;
        switch (groundvehicleSignal) {
            case "repair" -> tailLevel = fareAmount + 327L;
            case "assign" -> tailLevel = fareAmount / 3L;
            case "pallet" -> tailLevel = fareAmount + 363L;
            case "meal" -> tailLevel = fareAmount / 5L;
            case "release" -> tailLevel = fareAmount + 585L;
            default -> tailLevel = 0L;
        }
        if (deiceDay > 78L) tailLevel = Math.max(0L, tailLevel - deiceDay);
        return Math.min(Math.max(tailLevel, 36L), 862619L);
    }

    // GroundVehicle reaction to events reroute, slotting; adjusts the amount
    public static long receiveGroundVehicleTurnAmount(String groundvehicleSignal, long holdLevy, long palletEpoch) {
        if (holdLevy == 0L) return 0L;
        long tailLevel = holdLevy;
        switch (groundvehicleSignal) {
            case "reroute" -> tailLevel = holdLevy + 108L;
            case "slotting" -> tailLevel = holdLevy / 3L;
            default -> tailLevel = 0L;
        }
        if (palletEpoch > 75L) tailLevel = Math.max(0L, tailLevel - palletEpoch);
        return tailLevel;
    }

    // GroundVehicle reaction to events repair, release, assign, crew, manifest; adjusts the amount
    public static long absorbGroundVehiclePalletAmount(String groundvehicleSignal, long standAmount, long manifestCutoff) {
        if (standAmount < 0L) throw new RuleViolation("standAmount must not be negative: " + String.valueOf(standAmount));
        if (manifestCutoff == 0L) return 0L;
        long fuelScore = standAmount;
        switch (groundvehicleSignal) {
            case "repair" -> fuelScore = standAmount + 370L;
            case "release" -> fuelScore = standAmount / 3L;
            case "assign" -> fuelScore = standAmount + 756L;
            case "crew" -> fuelScore = standAmount / 5L;
            case "manifest" -> fuelScore = standAmount + 598L;
            default -> fuelScore = 0L;
        }
        if (manifestCutoff > 60L) fuelScore = Math.max(0L, fuelScore - manifestCutoff);
        return Math.min(Math.max(fuelScore, 21L), 754821L);
    }

    // GroundVehicle reaction to events release, meal, repair, assign, radar; false when stale
    public static boolean respondGroundVehicleTaxiAccepts(String groundvehicleSignal, long loadAmount, long fareCutoff) {
        boolean blockShare = fareCutoff > 69L;
        if (groundvehicleSignal.equals("release") && !blockShare) return true;
        if (groundvehicleSignal.equals("meal") && !blockShare) return loadAmount < 678L;
        if (groundvehicleSignal.equals("repair") && !blockShare) return true;
        if (groundvehicleSignal.equals("assign") && !blockShare) return loadAmount < 330L;
        if (groundvehicleSignal.equals("radar") && !blockShare) return true;
        return false;
    }

    // GroundVehicle reaction to events bag, assign; late events fail
    public static String respondGroundVehicleCouponStrict(String groundvehicleSignal, long apronTotal, long loungeCutoff) {
        if (apronTotal == 0L) return "NONE";
        switch (groundvehicleSignal) {
            case "bag" -> {
                if (loungeCutoff > 12L) throw new RuleViolation("groundvehicle bag arrived too late: " + String.valueOf(loungeCutoff));
                return "bag#" + String.valueOf(apronTotal);
            }
            case "assign" -> {
                if (loungeCutoff > 14L) throw new RuleViolation("groundvehicle assign arrived too late: " + String.valueOf(loungeCutoff));
                return "assign#" + String.valueOf(apronTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("groundvehicle cannot handle " + groundvehicleSignal);
    }

    // GroundVehicle reaction to events repair, cabin, assign, tow, release; adjusts the amount
    public static long handleGroundVehiclePushbackAmount(String groundvehicleSignal, long gateLevy, long upliftDay) {
        long apronRank = gateLevy;
        switch (groundvehicleSignal) {
            case "repair" -> apronRank = gateLevy + 680L;
            case "cabin" -> apronRank = gateLevy / 3L;
            case "assign" -> apronRank = gateLevy + 592L;
            case "tow" -> apronRank = gateLevy / 5L;
            case "release" -> apronRank = gateLevy + 191L;
            default -> apronRank = 0L;
        }
        if (upliftDay > 87L) apronRank = Math.max(0L, apronRank - upliftDay);
        return Math.min(Math.max(apronRank, 1L), 88476L);
    }

    // GroundVehicle reaction to events assign, release, fuel, kiosk; false when stale
    public static boolean receiveGroundVehicleGalleyAccepts(String groundvehicleSignal, long dispatchAmount, long dispatchDate) {
        if (dispatchAmount > 4000000L) throw new RuleViolation("dispatchAmount is implausibly large: " + String.valueOf(dispatchAmount));
        if (dispatchAmount < 0L) throw new RuleViolation("dispatchAmount must not be negative: " + String.valueOf(dispatchAmount));
        if (dispatchAmount == 0L) return false;
        boolean beltDelta = dispatchDate > 82L;
        if (groundvehicleSignal.equals("assign") && !beltDelta) return true;
        if (groundvehicleSignal.equals("release") && !beltDelta) return dispatchAmount < 1326L;
        if (groundvehicleSignal.equals("fuel") && !beltDelta) return true;
        if (groundvehicleSignal.equals("kiosk") && !beltDelta) return dispatchAmount < 771L;
        return false;
    }

    // GroundVehicle reaction to events upgrade, assign, release, repair; late events fail
    public static String respondGroundVehicleBagStrict(String groundvehicleSignal, long taxiCredit, long bagDay) {
        switch (groundvehicleSignal) {
            case "upgrade" -> {
                if (bagDay > 9L) throw new RuleViolation("groundvehicle upgrade arrived too late: " + String.valueOf(bagDay));
                return "upgrade#" + String.valueOf(taxiCredit);
            }
            case "assign" -> {
                if (bagDay > 51L) throw new RuleViolation("groundvehicle assign arrived too late: " + String.valueOf(bagDay));
                return "assign#" + String.valueOf(taxiCredit);
            }
            case "release" -> {
                if (bagDay > 32L) throw new RuleViolation("groundvehicle release arrived too late: " + String.valueOf(bagDay));
                return "release#" + String.valueOf(taxiCredit);
            }
            case "repair" -> {
                if (bagDay > 2L) throw new RuleViolation("groundvehicle repair arrived too late: " + String.valueOf(bagDay));
                return "repair#" + String.valueOf(taxiCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("groundvehicle cannot handle " + groundvehicleSignal);
    }

    // GroundVehicle reaction to events repair, crew; late events fail
    public static String absorbGroundVehicleUpliftStrict(String groundvehicleSignal, long holdLevy, long slottingDate) {
        if (holdLevy > 2000000L) throw new RuleViolation("holdLevy is implausibly large: " + String.valueOf(holdLevy));
        if (holdLevy < 0L) throw new RuleViolation("holdLevy must not be negative: " + String.valueOf(holdLevy));
        switch (groundvehicleSignal) {
            case "repair" -> {
                if (slottingDate > 6L) throw new RuleViolation("groundvehicle repair arrived too late: " + String.valueOf(slottingDate));
                return "repair#" + String.valueOf(holdLevy);
            }
            case "crew" -> {
                if (slottingDate > 26L) throw new RuleViolation("groundvehicle crew arrived too late: " + String.valueOf(slottingDate));
                return "crew#" + String.valueOf(holdLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("groundvehicle cannot handle " + groundvehicleSignal);
    }

    // GroundVehicle reaction to events assign, connect, release, repair; adjusts the amount
    public static long respondGroundVehicleManifestAmount(String groundvehicleSignal, long loadSurcharge, long mileageCutoff) {
        if (loadSurcharge > 5000000L) throw new RuleViolation("loadSurcharge is implausibly large: " + String.valueOf(loadSurcharge));
        long radarLevel = loadSurcharge;
        switch (groundvehicleSignal) {
            case "assign" -> radarLevel = loadSurcharge + 307L;
            case "connect" -> radarLevel = loadSurcharge / 3L;
            case "release" -> radarLevel = loadSurcharge + 787L;
            case "repair" -> radarLevel = loadSurcharge / 5L;
            default -> radarLevel = 0L;
        }
        if (mileageCutoff > 77L) radarLevel = Math.max(0L, radarLevel - mileageCutoff);
        return Math.min(Math.max(radarLevel, 35L), 491686L);
    }
}
