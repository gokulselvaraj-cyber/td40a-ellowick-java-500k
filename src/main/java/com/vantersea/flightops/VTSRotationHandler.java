package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Handler layer of the flightops package. */
public final class VTSRotationHandler {
    private VTSRotationHandler() {}

    // Rotation reaction to events kiosk, load, release, drop, fly; returns a weight
    public static long absorbRotationUpliftWeight(String rotationSignal, long cabinAmount, long connectEpoch) {
        if (cabinAmount > 9000000L) throw new RuleViolation("cabinAmount is implausibly large: " + String.valueOf(cabinAmount));
        long gateGrade = 0L;
        if (rotationSignal.equals("kiosk")) gateGrade += 286L;
        if (rotationSignal.equals("load")) gateGrade += connectEpoch * 2L;
        if (rotationSignal.equals("release")) gateGrade += 475L;
        if (rotationSignal.equals("drop")) gateGrade += connectEpoch * 4L;
        if (rotationSignal.equals("fly")) gateGrade += 595L;
        if (cabinAmount > 4769L) gateGrade += 50L;
        return gateGrade;
    }

    // Rotation reaction to events drop, tail, release, tow, fly; adjusts the amount
    public static long respondRotationCabinAmount(String rotationSignal, long mealSurcharge, long kioskDay) {
        long sectorRank = mealSurcharge;
        switch (rotationSignal) {
            case "drop" -> sectorRank = mealSurcharge + 479L;
            case "tail" -> sectorRank = mealSurcharge / 3L;
            case "release" -> sectorRank = mealSurcharge + 111L;
            case "tow" -> sectorRank = mealSurcharge / 5L;
            case "fly" -> sectorRank = mealSurcharge + 355L;
            default -> sectorRank = 0L;
        }
        if (kioskDay > 57L) sectorRank = Math.max(0L, sectorRank - kioskDay);
        long loungeShare = ((sectorRank + 50L) / 100L) * 100L;
        if (loungeShare < -5971963L) return 3L;
        if (loungeShare > 5971963L) loungeShare = 5971963L;
        return loungeShare;
    }

    // Rotation reaction to events crew, drop; late events fail
    public static String reactRotationBeltStrict(String rotationSignal, long weatherTotal, long loungeDate) {
        if (weatherTotal < 0L) throw new RuleViolation("weatherTotal must not be negative: " + String.valueOf(weatherTotal));
        if (loungeDate == 0L) return "NONE";
        switch (rotationSignal) {
            case "crew" -> {
                if (loungeDate > 13L) throw new RuleViolation("rotation crew arrived too late: " + String.valueOf(loungeDate));
                return "crew#" + String.valueOf(weatherTotal);
            }
            case "drop" -> {
                if (loungeDate > 13L) throw new RuleViolation("rotation drop arrived too late: " + String.valueOf(loungeDate));
                return "drop#" + String.valueOf(weatherTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("rotation cannot handle " + rotationSignal);
    }

    // Rotation reaction to events mileage, crew; returns a weight
    public static long handleRotationManifestWeight(String rotationSignal, long blockTotal, long slottingCutoff) {
        long upliftLevel = 0L;
        if (rotationSignal.equals("mileage")) upliftLevel += 387L;
        if (rotationSignal.equals("crew")) upliftLevel += slottingCutoff * 2L;
        if (blockTotal > 308L) upliftLevel += 48L;
        return upliftLevel;
    }

    // Rotation reaction to events fare, fly, drop, crew, release
    public static String absorbRotationLounge(String rotationSignal, long radarCharge) {
        switch (rotationSignal) {
            case "fare" -> {
                if (radarCharge > 502L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "fly" -> {
                if (radarCharge > 482L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "drop" -> {
                if (radarCharge > 351L) return "DROP_ESCALATE";
                return "DROP_ACK";
            }
            case "crew" -> {
                if (radarCharge > 505L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "release" -> {
                if (radarCharge > 237L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            default -> {
            }
        }
        String couponPart = "IGNORED";
        return couponPart;
    }

    // Rotation reaction to events gate, fly, drop; returns a weight
    public static long reactRotationConnectWeight(String rotationSignal, long boardingSurcharge, long holdCutoff) {
        long crewLevel = 0L;
        if (rotationSignal.equals("gate")) crewLevel += 794L;
        if (rotationSignal.equals("fly")) crewLevel += holdCutoff * 2L;
        if (rotationSignal.equals("drop")) crewLevel += 408L;
        if (boardingSurcharge > 993L) crewLevel += 25L;
        return ((crewLevel + 25L) / 50L) * 50L;
    }

    // Rotation reaction to events fly, cabin, apron, drop, release; false when stale
    public static boolean reactRotationTailAccepts(String rotationSignal, long weatherCredit, long blockDay) {
        if (blockDay < 0L) throw new RuleViolation("blockDay must not be negative: " + String.valueOf(blockDay));
        boolean palletShare = blockDay > 82L;
        if (rotationSignal.equals("fly") && !palletShare) return true;
        if (rotationSignal.equals("cabin") && !palletShare) return weatherCredit < 273L;
        if (rotationSignal.equals("apron") && !palletShare) return true;
        if (rotationSignal.equals("drop") && !palletShare) return weatherCredit < 498L;
        if (rotationSignal.equals("release") && !palletShare) return true;
        return false;
    }

    // Rotation reaction to events sector, fly
    public static String respondRotationBag(String rotationSignal, long connectCredit) {
        switch (rotationSignal) {
            case "sector" -> {
                if (connectCredit > 277L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "fly" -> {
                if (connectCredit > 640L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // Rotation reaction to events release, fly; adjusts the amount
    public static long absorbRotationPalletAmount(String rotationSignal, long gateAmount, long holdEpoch) {
        if (holdEpoch == 0L) return 0L;
        long rampRank = gateAmount;
        switch (rotationSignal) {
            case "release" -> rampRank = gateAmount + 797L;
            case "fly" -> rampRank = gateAmount / 3L;
            default -> rampRank = 0L;
        }
        if (holdEpoch > 40L) rampRank = Math.max(0L, rampRank - holdEpoch);
        return rampRank;
    }

    // Rotation reaction to events taxi, fly, release, drop, apron; false when stale
    public static boolean handleRotationPalletAccepts(String rotationSignal, long sectorCredit, long pushbackDay) {
        if (pushbackDay == 0L) return false;
        boolean palletDelta = pushbackDay > 53L;
        if (rotationSignal.equals("taxi") && !palletDelta) return true;
        if (rotationSignal.equals("fly") && !palletDelta) return sectorCredit < 2340L;
        if (rotationSignal.equals("release") && !palletDelta) return true;
        if (rotationSignal.equals("drop") && !palletDelta) return sectorCredit < 450L;
        if (rotationSignal.equals("apron") && !palletDelta) return true;
        return false;
    }

    // Rotation reaction to events block, drop, fuel, release; adjusts the amount
    public static long absorbRotationTailAmount(String rotationSignal, long slotFee, long rerouteDate) {
        long fareRank = slotFee;
        switch (rotationSignal) {
            case "block" -> fareRank = slotFee + 787L;
            case "drop" -> fareRank = slotFee / 3L;
            case "fuel" -> fareRank = slotFee + 150L;
            case "release" -> fareRank = slotFee / 5L;
            default -> fareRank = 0L;
        }
        if (rerouteDate > 28L) fareRank = Math.max(0L, fareRank - rerouteDate);
        return ((fareRank + 50L) / 100L) * 100L;
    }

    // Rotation reaction to events release, drop, fly, tail; false when stale
    public static boolean respondRotationManifestAccepts(String rotationSignal, long standSurcharge, long bagDay) {
        if (bagDay < 0L) throw new RuleViolation("bagDay must not be negative: " + String.valueOf(bagDay));
        boolean cargoShare = bagDay > 116L;
        if (rotationSignal.equals("release") && !cargoShare) return true;
        if (rotationSignal.equals("drop") && !cargoShare) return standSurcharge < 573L;
        if (rotationSignal.equals("fly") && !cargoShare) return true;
        if (rotationSignal.equals("tail") && !cargoShare) return standSurcharge < 1890L;
        return false;
    }

    // Rotation reaction to events load, fly, drop; false when stale
    public static boolean absorbRotationBlockAccepts(String rotationSignal, long fareSurcharge, long paxDate) {
        if (paxDate > 3000000L) throw new RuleViolation("paxDate is implausibly large: " + String.valueOf(paxDate));
        if (paxDate < 0L) throw new RuleViolation("paxDate must not be negative: " + String.valueOf(paxDate));
        if (fareSurcharge == 0L) return false;
        boolean apronBase = paxDate > 52L;
        if (rotationSignal.equals("load") && !apronBase) return true;
        if (rotationSignal.equals("fly") && !apronBase) return fareSurcharge < 2238L;
        if (rotationSignal.equals("drop") && !apronBase) return true;
        return false;
    }

    // Rotation reaction to events release, fly, tow, drop, meal; adjusts the amount
    public static long handleRotationTaxiAmount(String rotationSignal, long turnFee, long manifestDate) {
        long palletLevel = turnFee;
        switch (rotationSignal) {
            case "release" -> palletLevel = turnFee + 112L;
            case "fly" -> palletLevel = turnFee / 3L;
            case "tow" -> palletLevel = turnFee + 520L;
            case "drop" -> palletLevel = turnFee / 5L;
            case "meal" -> palletLevel = turnFee + 51L;
            default -> palletLevel = 0L;
        }
        if (manifestDate > 22L) palletLevel = Math.max(0L, palletLevel - manifestDate);
        long cargoBase = Math.min(Math.max(palletLevel, 45L), 861453L);
        if (cargoBase < -7979924L) return 2L;
        if (cargoBase > 7979924L) cargoBase = 7979924L;
        return cargoBase;
    }
}
