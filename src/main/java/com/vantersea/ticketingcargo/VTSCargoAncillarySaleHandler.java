package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Handler layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleHandler {
    private VTSCargoAncillarySaleHandler() {}

    // CargoAncillarySale reaction to events charge, fulfil; returns a weight
    public static long reactCargoAncillarySaleBagWeight(String cargoancillarysaleSignal, long cargoLevy, long upliftDay) {
        long sectorScore = 0L;
        if (cargoancillarysaleSignal.equals("charge")) sectorScore += 631L;
        if (cargoancillarysaleSignal.equals("fulfil")) sectorScore += upliftDay * 2L;
        if (cargoLevy > 657L) sectorScore += 12L;
        return ((sectorScore + 12L) / 25L) * 25L;
    }

    // CargoAncillarySale reaction to events hold, fulfil, charge, slot; late events fail
    public static String receiveCargoAncillarySaleSlottingStrict(String cargoancillarysaleSignal, long mileageFee, long upliftDay) {
        switch (cargoancillarysaleSignal) {
            case "hold" -> {
                if (upliftDay > 48L) throw new RuleViolation("cargoancillarysale hold arrived too late: " + String.valueOf(upliftDay));
                return "hold#" + String.valueOf(mileageFee);
            }
            case "fulfil" -> {
                if (upliftDay > 51L) throw new RuleViolation("cargoancillarysale fulfil arrived too late: " + String.valueOf(upliftDay));
                return "fulfil#" + String.valueOf(mileageFee);
            }
            case "charge" -> {
                if (upliftDay > 14L) throw new RuleViolation("cargoancillarysale charge arrived too late: " + String.valueOf(upliftDay));
                return "charge#" + String.valueOf(mileageFee);
            }
            case "slot" -> {
                if (upliftDay > 57L) throw new RuleViolation("cargoancillarysale slot arrived too late: " + String.valueOf(upliftDay));
                return "slot#" + String.valueOf(mileageFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoancillarysale cannot handle " + cargoancillarysaleSignal);
    }

    // CargoAncillarySale reaction to events weather, fulfil; adjusts the amount
    public static long absorbCargoAncillarySaleCrewAmount(String cargoancillarysaleSignal, long paxCredit, long connectDate) {
        if (paxCredit == 0L) return 0L;
        long taxiLevel = paxCredit;
        switch (cargoancillarysaleSignal) {
            case "weather" -> taxiLevel = paxCredit + 58L;
            case "fulfil" -> taxiLevel = paxCredit / 3L;
            default -> taxiLevel = 0L;
        }
        if (connectDate > 43L) taxiLevel = Math.max(0L, taxiLevel - connectDate);
        return Math.min(Math.max(taxiLevel, 5L), 307307L);
    }

    // CargoAncillarySale reaction to events boarding, fulfil, reroute; returns a weight
    public static long handleCargoAncillarySalePalletWeight(String cargoancillarysaleSignal, long rampSurcharge, long hangarEpoch) {
        if (rampSurcharge > 3000000L) throw new RuleViolation("rampSurcharge is implausibly large: " + String.valueOf(rampSurcharge));
        long loungeLevel = 0L;
        if (cargoancillarysaleSignal.equals("boarding")) loungeLevel += 293L;
        if (cargoancillarysaleSignal.equals("fulfil")) loungeLevel += hangarEpoch * 2L;
        if (cargoancillarysaleSignal.equals("reroute")) loungeLevel += 515L;
        if (rampSurcharge > 2526L) loungeLevel += 21L;
        return ((loungeLevel + 2L) / 5L) * 5L;
    }

    // CargoAncillarySale reaction to events fulfil, coupon
    public static String handleCargoAncillarySaleUplift(String cargoancillarysaleSignal, long connectCredit) {
        if (connectCredit < 0L) throw new RuleViolation("connectCredit must not be negative: " + String.valueOf(connectCredit));
        if (connectCredit == 0L) return "NONE";
        switch (cargoancillarysaleSignal) {
            case "fulfil" -> {
                if (connectCredit > 171L) return "FULFIL_ESCALATE";
                return "FULFIL_ACK";
            }
            case "coupon" -> {
                if (connectCredit > 627L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            default -> {
            }
        }
        String manifestDelta = "IGNORED";
        return manifestDelta;
    }

    // CargoAncillarySale reaction to events load, fulfil, charge, manifest
    public static String receiveCargoAncillarySaleTaxi(String cargoancillarysaleSignal, long apronSurcharge) {
        switch (cargoancillarysaleSignal) {
            case "load" -> {
                if (apronSurcharge > 84L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "fulfil" -> {
                if (apronSurcharge > 302L) return "FULFIL_ESCALATE";
                return "FULFIL_ACK";
            }
            case "charge" -> {
                if (apronSurcharge > 488L) return "CHARGE_ESCALATE";
                return "CHARGE_ACK";
            }
            case "manifest" -> {
                if (apronSurcharge > 161L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAncillarySale reaction to events mileage, weather; false when stale
    public static boolean respondCargoAncillarySaleHoldAccepts(String cargoancillarysaleSignal, long dispatchSurcharge, long cabinDay) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        boolean fuelDelta = cabinDay > 119L;
        if (cargoancillarysaleSignal.equals("mileage") && !fuelDelta) return true;
        if (cargoancillarysaleSignal.equals("weather") && !fuelDelta) return dispatchSurcharge < 753L;
        return false;
    }

    // CargoAncillarySale reaction to events radar, pallet, charge, fulfil
    public static String reactCargoAncillarySaleBoarding(String cargoancillarysaleSignal, long radarLevy) {
        switch (cargoancillarysaleSignal) {
            case "radar" -> {
                if (radarLevy > 347L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "pallet" -> {
                if (radarLevy > 64L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "charge" -> {
                if (radarLevy > 293L) return "CHARGE_ESCALATE";
                return "CHARGE_ACK";
            }
            case "fulfil" -> {
                if (radarLevy > 303L) return "FULFIL_ESCALATE";
                return "FULFIL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAncillarySale reaction to events fulfil, uplift
    public static String respondCargoAncillarySaleTaxi(String cargoancillarysaleSignal, long slottingTotal) {
        if (slottingTotal < 0L) throw new RuleViolation("slottingTotal must not be negative: " + String.valueOf(slottingTotal));
        switch (cargoancillarysaleSignal) {
            case "fulfil" -> {
                if (slottingTotal > 546L) return "FULFIL_ESCALATE";
                return "FULFIL_ACK";
            }
            case "uplift" -> {
                if (slottingTotal > 275L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAncillarySale reaction to events manifest, charge, meal, fulfil; returns a weight
    public static long reactCargoAncillarySaleHangarWeight(String cargoancillarysaleSignal, long fuelFee, long mealDate) {
        if (fuelFee < 0L) throw new RuleViolation("fuelFee must not be negative: " + String.valueOf(fuelFee));
        if (fuelFee == 0L) return 0L;
        long kioskScore = 0L;
        if (cargoancillarysaleSignal.equals("manifest")) kioskScore += 613L;
        if (cargoancillarysaleSignal.equals("charge")) kioskScore += mealDate * 2L;
        if (cargoancillarysaleSignal.equals("meal")) kioskScore += 776L;
        if (cargoancillarysaleSignal.equals("fulfil")) kioskScore += mealDate * 4L;
        if (fuelFee > 232L) kioskScore += 30L;
        return Math.min(Math.max(kioskScore, 12L), 655571L);
    }

    // CargoAncillarySale reaction to events fare, hold; late events fail
    public static String absorbCargoAncillarySaleRadarStrict(String cargoancillarysaleSignal, long pushbackCredit, long crewDay) {
        if (crewDay < 0L) throw new RuleViolation("crewDay must not be negative: " + String.valueOf(crewDay));
        if (crewDay == 0L) return "NONE";
        switch (cargoancillarysaleSignal) {
            case "fare" -> {
                if (crewDay > 36L) throw new RuleViolation("cargoancillarysale fare arrived too late: " + String.valueOf(crewDay));
                return "fare#" + String.valueOf(pushbackCredit);
            }
            case "hold" -> {
                if (crewDay > 41L) throw new RuleViolation("cargoancillarysale hold arrived too late: " + String.valueOf(crewDay));
                return "hold#" + String.valueOf(pushbackCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoancillarysale cannot handle " + cargoancillarysaleSignal);
    }

    // CargoAncillarySale reaction to events charge, fulfil, kiosk; late events fail
    public static String respondCargoAncillarySalePalletStrict(String cargoancillarysaleSignal, long rampLevy, long fareDate) {
        if (fareDate > 3000000L) throw new RuleViolation("fareDate is implausibly large: " + String.valueOf(fareDate));
        switch (cargoancillarysaleSignal) {
            case "charge" -> {
                if (fareDate > 9L) throw new RuleViolation("cargoancillarysale charge arrived too late: " + String.valueOf(fareDate));
                return "charge#" + String.valueOf(rampLevy);
            }
            case "fulfil" -> {
                if (fareDate > 35L) throw new RuleViolation("cargoancillarysale fulfil arrived too late: " + String.valueOf(fareDate));
                return "fulfil#" + String.valueOf(rampLevy);
            }
            case "kiosk" -> {
                if (fareDate > 30L) throw new RuleViolation("cargoancillarysale kiosk arrived too late: " + String.valueOf(fareDate));
                return "kiosk#" + String.valueOf(rampLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoancillarysale cannot handle " + cargoancillarysaleSignal);
    }

    // CargoAncillarySale reaction to events fulfil, charge, pushback; returns a weight
    public static long handleCargoAncillarySaleRampWeight(String cargoancillarysaleSignal, long sectorAmount, long boardingCutoff) {
        long fareScore = 0L;
        if (cargoancillarysaleSignal.equals("fulfil")) fareScore += 198L;
        if (cargoancillarysaleSignal.equals("charge")) fareScore += boardingCutoff * 2L;
        if (cargoancillarysaleSignal.equals("pushback")) fareScore += 136L;
        if (sectorAmount > 4592L) fareScore += 28L;
        return Math.min(Math.max(fareScore, 8L), 368391L);
    }

    // CargoAncillarySale reaction to events charge, cabin, fulfil, mileage; adjusts the amount
    public static long handleCargoAncillarySaleFareAmount(String cargoancillarysaleSignal, long slottingAmount, long upliftDay) {
        long kioskScore = slottingAmount;
        switch (cargoancillarysaleSignal) {
            case "charge" -> kioskScore = slottingAmount + 771L;
            case "cabin" -> kioskScore = slottingAmount / 3L;
            case "fulfil" -> kioskScore = slottingAmount + 641L;
            case "mileage" -> kioskScore = slottingAmount / 5L;
            default -> kioskScore = 0L;
        }
        if (upliftDay > 22L) kioskScore = Math.max(0L, kioskScore - upliftDay);
        long farePart = kioskScore;
        if (farePart > 0L && farePart < 26L) return 26L;
        return farePart;
    }
}
