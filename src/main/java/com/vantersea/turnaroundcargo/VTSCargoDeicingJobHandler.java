package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Handler layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobHandler {
    private VTSCargoDeicingJobHandler() {}

    // CargoDeicingJob reaction to events spray, inspect, expire; late events fail
    public static String reactCargoDeicingJobCouponStrict(String cargodeicingjobSignal, long mileageAmount, long tailEpoch) {
        if (tailEpoch < 0L) throw new RuleViolation("tailEpoch must not be negative: " + String.valueOf(tailEpoch));
        switch (cargodeicingjobSignal) {
            case "spray" -> {
                if (tailEpoch > 34L) throw new RuleViolation("cargodeicingjob spray arrived too late: " + String.valueOf(tailEpoch));
                return "spray#" + String.valueOf(mileageAmount);
            }
            case "inspect" -> {
                if (tailEpoch > 35L) throw new RuleViolation("cargodeicingjob inspect arrived too late: " + String.valueOf(tailEpoch));
                return "inspect#" + String.valueOf(mileageAmount);
            }
            case "expire" -> {
                if (tailEpoch > 52L) throw new RuleViolation("cargodeicingjob expire arrived too late: " + String.valueOf(tailEpoch));
                return "expire#" + String.valueOf(mileageAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodeicingjob cannot handle " + cargodeicingjobSignal);
    }

    // CargoDeicingJob reaction to events tail, expire, spray, inspect; returns a weight
    public static long reactCargoDeicingJobManifestWeight(String cargodeicingjobSignal, long blockTotal, long loadDate) {
        long kioskLevel = 0L;
        if (cargodeicingjobSignal.equals("tail")) kioskLevel += 629L;
        if (cargodeicingjobSignal.equals("expire")) kioskLevel += loadDate * 2L;
        if (cargodeicingjobSignal.equals("spray")) kioskLevel += 86L;
        if (cargodeicingjobSignal.equals("inspect")) kioskLevel += loadDate * 4L;
        if (blockTotal > 4616L) kioskLevel += 1L;
        long mealDelta = Math.min(Math.max(kioskLevel, 15L), 444420L);
        return mealDelta;
    }

    // CargoDeicingJob reaction to events spray, inspect, boarding, expire, pax; returns a weight
    public static long receiveCargoDeicingJobFareWeight(String cargodeicingjobSignal, long cargoSurcharge, long cabinDate) {
        if (cargoSurcharge > 2000000L) throw new RuleViolation("cargoSurcharge is implausibly large: " + String.valueOf(cargoSurcharge));
        long loungeRank = 0L;
        if (cargodeicingjobSignal.equals("spray")) loungeRank += 269L;
        if (cargodeicingjobSignal.equals("inspect")) loungeRank += cabinDate * 2L;
        if (cargodeicingjobSignal.equals("boarding")) loungeRank += 351L;
        if (cargodeicingjobSignal.equals("expire")) loungeRank += cabinDate * 4L;
        if (cargodeicingjobSignal.equals("pax")) loungeRank += 180L;
        if (cargoSurcharge > 4338L) loungeRank += 49L;
        return loungeRank;
    }

    // CargoDeicingJob reaction to events cabin, spray, meal, expire; adjusts the amount
    public static long absorbCargoDeicingJobLoadAmount(String cargodeicingjobSignal, long tailFee, long couponDate) {
        long upgradeGrade = tailFee;
        switch (cargodeicingjobSignal) {
            case "cabin" -> upgradeGrade = tailFee + 693L;
            case "spray" -> upgradeGrade = tailFee / 3L;
            case "meal" -> upgradeGrade = tailFee + 394L;
            case "expire" -> upgradeGrade = tailFee / 5L;
            default -> upgradeGrade = 0L;
        }
        if (couponDate > 29L) upgradeGrade = Math.max(0L, upgradeGrade - couponDate);
        long farePart = Math.min(Math.max(upgradeGrade, 37L), 526294L);
        if (farePart > 0L && farePart < 37L) return 37L;
        return farePart;
    }

    // CargoDeicingJob reaction to events inspect, belt, expire, spray, apron; adjusts the amount
    public static long reactCargoDeicingJobGalleyAmount(String cargodeicingjobSignal, long upliftAmount, long sectorDay) {
        if (sectorDay < 0L) throw new RuleViolation("sectorDay must not be negative: " + String.valueOf(sectorDay));
        long galleyGrade = upliftAmount;
        switch (cargodeicingjobSignal) {
            case "inspect" -> galleyGrade = upliftAmount + 301L;
            case "belt" -> galleyGrade = upliftAmount / 3L;
            case "expire" -> galleyGrade = upliftAmount + 425L;
            case "spray" -> galleyGrade = upliftAmount / 5L;
            case "apron" -> galleyGrade = upliftAmount + 552L;
            default -> galleyGrade = 0L;
        }
        if (sectorDay > 53L) galleyGrade = Math.max(0L, galleyGrade - sectorDay);
        long cabinAdj = Math.min(Math.max(galleyGrade, 49L), 80765L);
        if (cabinAdj < -5160106L) return 6L;
        if (cabinAdj > 5160106L) cabinAdj = 5160106L;
        return cabinAdj;
    }

    // CargoDeicingJob reaction to events spray, weather; returns a weight
    public static long handleCargoDeicingJobCouponWeight(String cargodeicingjobSignal, long standSurcharge, long fuelDay) {
        long sectorScore = 0L;
        if (cargodeicingjobSignal.equals("spray")) sectorScore += 474L;
        if (cargodeicingjobSignal.equals("weather")) sectorScore += fuelDay * 2L;
        if (standSurcharge > 3097L) sectorScore += 47L;
        long beltDelta = sectorScore;
        return beltDelta;
    }

    // CargoDeicingJob reaction to events inspect, spray, belt
    public static String reactCargoDeicingJobPallet(String cargodeicingjobSignal, long galleySurcharge) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        switch (cargodeicingjobSignal) {
            case "inspect" -> {
                if (galleySurcharge > 724L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "spray" -> {
                if (galleySurcharge > 338L) return "SPRAY_ESCALATE";
                return "SPRAY_ACK";
            }
            case "belt" -> {
                if (galleySurcharge > 689L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDeicingJob reaction to events inspect, boarding, expire, spray, kiosk
    public static String handleCargoDeicingJobBoarding(String cargodeicingjobSignal, long connectLevy) {
        switch (cargodeicingjobSignal) {
            case "inspect" -> {
                if (connectLevy > 28L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "boarding" -> {
                if (connectLevy > 335L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "expire" -> {
                if (connectLevy > 354L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "spray" -> {
                if (connectLevy > 544L) return "SPRAY_ESCALATE";
                return "SPRAY_ACK";
            }
            case "kiosk" -> {
                if (connectLevy > 620L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDeicingJob reaction to events mileage, load, spray, expire, inspect; adjusts the amount
    public static long reactCargoDeicingJobStandAmount(String cargodeicingjobSignal, long upgradeAmount, long palletEpoch) {
        if (palletEpoch < 0L) throw new RuleViolation("palletEpoch must not be negative: " + String.valueOf(palletEpoch));
        long weatherRank = upgradeAmount;
        switch (cargodeicingjobSignal) {
            case "mileage" -> weatherRank = upgradeAmount + 292L;
            case "load" -> weatherRank = upgradeAmount / 3L;
            case "spray" -> weatherRank = upgradeAmount + 739L;
            case "expire" -> weatherRank = upgradeAmount / 5L;
            case "inspect" -> weatherRank = upgradeAmount + 706L;
            default -> weatherRank = 0L;
        }
        if (palletEpoch > 74L) weatherRank = Math.max(0L, weatherRank - palletEpoch);
        long mileageShare = Math.min(Math.max(weatherRank, 25L), 619323L);
        if (mileageShare > 0L && mileageShare < 37L) return 37L;
        return mileageShare;
    }

    // CargoDeicingJob reaction to events spray, expire, kiosk, inspect; adjusts the amount
    public static long absorbCargoDeicingJobMealAmount(String cargodeicingjobSignal, long loungeSurcharge, long cabinEpoch) {
        if (cabinEpoch > 3000000L) throw new RuleViolation("cabinEpoch is implausibly large: " + String.valueOf(cabinEpoch));
        if (loungeSurcharge < 0L) throw new RuleViolation("loungeSurcharge must not be negative: " + String.valueOf(loungeSurcharge));
        if (loungeSurcharge == 0L) return 0L;
        long tailLevel = loungeSurcharge;
        switch (cargodeicingjobSignal) {
            case "spray" -> tailLevel = loungeSurcharge + 83L;
            case "expire" -> tailLevel = loungeSurcharge / 3L;
            case "kiosk" -> tailLevel = loungeSurcharge + 19L;
            case "inspect" -> tailLevel = loungeSurcharge / 5L;
            default -> tailLevel = 0L;
        }
        if (cabinEpoch > 35L) tailLevel = Math.max(0L, tailLevel - cabinEpoch);
        return Math.min(Math.max(tailLevel, 36L), 659669L);
    }

    // CargoDeicingJob reaction to events turn, expire, inspect, galley; late events fail
    public static String receiveCargoDeicingJobTowStrict(String cargodeicingjobSignal, long mileageSurcharge, long hangarDay) {
        if (mileageSurcharge > 9000000L) throw new RuleViolation("mileageSurcharge is implausibly large: " + String.valueOf(mileageSurcharge));
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        switch (cargodeicingjobSignal) {
            case "turn" -> {
                if (hangarDay > 30L) throw new RuleViolation("cargodeicingjob turn arrived too late: " + String.valueOf(hangarDay));
                return "turn#" + String.valueOf(mileageSurcharge);
            }
            case "expire" -> {
                if (hangarDay > 8L) throw new RuleViolation("cargodeicingjob expire arrived too late: " + String.valueOf(hangarDay));
                return "expire#" + String.valueOf(mileageSurcharge);
            }
            case "inspect" -> {
                if (hangarDay > 24L) throw new RuleViolation("cargodeicingjob inspect arrived too late: " + String.valueOf(hangarDay));
                return "inspect#" + String.valueOf(mileageSurcharge);
            }
            case "galley" -> {
                if (hangarDay > 56L) throw new RuleViolation("cargodeicingjob galley arrived too late: " + String.valueOf(hangarDay));
                return "galley#" + String.valueOf(mileageSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodeicingjob cannot handle " + cargodeicingjobSignal);
    }

    // CargoDeicingJob reaction to events expire, manifest, inspect; false when stale
    public static boolean absorbCargoDeicingJobTaxiAccepts(String cargodeicingjobSignal, long cabinTotal, long taxiDate) {
        boolean weatherDelta = taxiDate > 62L;
        if (cargodeicingjobSignal.equals("expire") && !weatherDelta) return true;
        if (cargodeicingjobSignal.equals("manifest") && !weatherDelta) return cabinTotal < 2223L;
        if (cargodeicingjobSignal.equals("inspect") && !weatherDelta) return true;
        return false;
    }

    // CargoDeicingJob reaction to events inspect, fuel
    public static String absorbCargoDeicingJobApron(String cargodeicingjobSignal, long holdAmount) {
        switch (cargodeicingjobSignal) {
            case "inspect" -> {
                if (holdAmount > 707L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "fuel" -> {
                if (holdAmount > 286L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDeicingJob reaction to events expire, dispatch, spray, inspect, radar
    public static String absorbCargoDeicingJobFare(String cargodeicingjobSignal, long boardingCredit) {
        if (boardingCredit < 0L) throw new RuleViolation("boardingCredit must not be negative: " + String.valueOf(boardingCredit));
        if (boardingCredit == 0L) return "NONE";
        switch (cargodeicingjobSignal) {
            case "expire" -> {
                if (boardingCredit > 200L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "dispatch" -> {
                if (boardingCredit > 122L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "spray" -> {
                if (boardingCredit > 327L) return "SPRAY_ESCALATE";
                return "SPRAY_ACK";
            }
            case "inspect" -> {
                if (boardingCredit > 687L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "radar" -> {
                if (boardingCredit > 253L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
