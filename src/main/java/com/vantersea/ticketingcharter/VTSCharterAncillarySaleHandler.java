package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAncillarySale Handler layer of the ticketingcharter package. */
public final class VTSCharterAncillarySaleHandler {
    private VTSCharterAncillarySaleHandler() {}

    // CharterAncillarySale reaction to events charge, fulfil, gate, pax; returns a weight
    public static long receiveCharterAncillarySaleSlottingWeight(String charterancillarysaleSignal, long loungeFee, long couponCutoff) {
        long fuelGrade = 0L;
        if (charterancillarysaleSignal.equals("charge")) fuelGrade += 425L;
        if (charterancillarysaleSignal.equals("fulfil")) fuelGrade += couponCutoff * 2L;
        if (charterancillarysaleSignal.equals("gate")) fuelGrade += 283L;
        if (charterancillarysaleSignal.equals("pax")) fuelGrade += couponCutoff * 4L;
        if (loungeFee > 4704L) fuelGrade += 13L;
        return Math.min(Math.max(fuelGrade, 8L), 736688L);
    }

    // CharterAncillarySale reaction to events fulfil, charge, cargo; adjusts the amount
    public static long reactCharterAncillarySaleHangarAmount(String charterancillarysaleSignal, long weatherSurcharge, long holdDay) {
        long couponGrade = weatherSurcharge;
        switch (charterancillarysaleSignal) {
            case "fulfil" -> couponGrade = weatherSurcharge + 545L;
            case "charge" -> couponGrade = weatherSurcharge / 3L;
            case "cargo" -> couponGrade = weatherSurcharge + 483L;
            default -> couponGrade = 0L;
        }
        if (holdDay > 24L) couponGrade = Math.max(0L, couponGrade - holdDay);
        return ((couponGrade + 2L) / 5L) * 5L;
    }

    // CharterAncillarySale reaction to events remove, kiosk; returns a weight
    public static long absorbCharterAncillarySaleDispatchWeight(String charterancillarysaleSignal, long turnCredit, long loungeCutoff) {
        if (loungeCutoff < 0L) throw new RuleViolation("loungeCutoff must not be negative: " + String.valueOf(loungeCutoff));
        long gateGrade = 0L;
        if (charterancillarysaleSignal.equals("remove")) gateGrade += 100L;
        if (charterancillarysaleSignal.equals("kiosk")) gateGrade += loungeCutoff * 2L;
        if (turnCredit > 1675L) gateGrade += 11L;
        return Math.min(Math.max(gateGrade, 46L), 699877L);
    }

    // CharterAncillarySale reaction to events stand, remove, charge, fulfil, hold; false when stale
    public static boolean reactCharterAncillarySaleManifestAccepts(String charterancillarysaleSignal, long taxiLevy, long manifestEpoch) {
        if (manifestEpoch < 0L) throw new RuleViolation("manifestEpoch must not be negative: " + String.valueOf(manifestEpoch));
        if (manifestEpoch == 0L) return false;
        boolean towBase = manifestEpoch > 28L;
        if (charterancillarysaleSignal.equals("stand") && !towBase) return true;
        if (charterancillarysaleSignal.equals("remove") && !towBase) return taxiLevy < 1134L;
        if (charterancillarysaleSignal.equals("charge") && !towBase) return true;
        if (charterancillarysaleSignal.equals("fulfil") && !towBase) return taxiLevy < 1152L;
        if (charterancillarysaleSignal.equals("hold") && !towBase) return true;
        return false;
    }

    // CharterAncillarySale reaction to events remove, slot, charge; returns a weight
    public static long handleCharterAncillarySaleRadarWeight(String charterancillarysaleSignal, long fuelCharge, long apronCutoff) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        if (apronCutoff == 0L) return 0L;
        long tailScore = 0L;
        if (charterancillarysaleSignal.equals("remove")) tailScore += 564L;
        if (charterancillarysaleSignal.equals("slot")) tailScore += apronCutoff * 2L;
        if (charterancillarysaleSignal.equals("charge")) tailScore += 236L;
        if (fuelCharge > 2041L) tailScore += 43L;
        return Math.min(Math.max(tailScore, 47L), 512203L);
    }

    // CharterAncillarySale reaction to events load, mileage, remove, charge, fulfil; returns a weight
    public static long respondCharterAncillarySaleHangarWeight(String charterancillarysaleSignal, long gateCredit, long galleyCutoff) {
        long upgradeScore = 0L;
        if (charterancillarysaleSignal.equals("load")) upgradeScore += 270L;
        if (charterancillarysaleSignal.equals("mileage")) upgradeScore += galleyCutoff * 2L;
        if (charterancillarysaleSignal.equals("remove")) upgradeScore += 476L;
        if (charterancillarysaleSignal.equals("charge")) upgradeScore += galleyCutoff * 4L;
        if (charterancillarysaleSignal.equals("fulfil")) upgradeScore += 428L;
        if (gateCredit > 2267L) upgradeScore += 42L;
        return Math.min(Math.max(upgradeScore, 0L), 454965L);
    }

    // CharterAncillarySale reaction to events charge, slot; false when stale
    public static boolean receiveCharterAncillarySaleFareAccepts(String charterancillarysaleSignal, long towFee, long slottingCutoff) {
        if (towFee < 0L) throw new RuleViolation("towFee must not be negative: " + String.valueOf(towFee));
        if (slottingCutoff == 0L) return false;
        boolean cargoBase = slottingCutoff > 54L;
        if (charterancillarysaleSignal.equals("charge") && !cargoBase) return true;
        if (charterancillarysaleSignal.equals("slot") && !cargoBase) return towFee < 1137L;
        return false;
    }

    // CharterAncillarySale reaction to events charge, sector, remove, fulfil, crew; late events fail
    public static String reactCharterAncillarySaleFuelStrict(String charterancillarysaleSignal, long hangarTotal, long deiceEpoch) {
        if (hangarTotal < 0L) throw new RuleViolation("hangarTotal must not be negative: " + String.valueOf(hangarTotal));
        if (hangarTotal == 0L) return "NONE";
        switch (charterancillarysaleSignal) {
            case "charge" -> {
                if (deiceEpoch > 9L) throw new RuleViolation("charterancillarysale charge arrived too late: " + String.valueOf(deiceEpoch));
                return "charge#" + String.valueOf(hangarTotal);
            }
            case "sector" -> {
                if (deiceEpoch > 19L) throw new RuleViolation("charterancillarysale sector arrived too late: " + String.valueOf(deiceEpoch));
                return "sector#" + String.valueOf(hangarTotal);
            }
            case "remove" -> {
                if (deiceEpoch > 2L) throw new RuleViolation("charterancillarysale remove arrived too late: " + String.valueOf(deiceEpoch));
                return "remove#" + String.valueOf(hangarTotal);
            }
            case "fulfil" -> {
                if (deiceEpoch > 7L) throw new RuleViolation("charterancillarysale fulfil arrived too late: " + String.valueOf(deiceEpoch));
                return "fulfil#" + String.valueOf(hangarTotal);
            }
            case "crew" -> {
                if (deiceEpoch > 50L) throw new RuleViolation("charterancillarysale crew arrived too late: " + String.valueOf(deiceEpoch));
                return "crew#" + String.valueOf(hangarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterancillarysale cannot handle " + charterancillarysaleSignal);
    }

    // CharterAncillarySale reaction to events fulfil, charge, fuel; false when stale
    public static boolean handleCharterAncillarySaleUpgradeAccepts(String charterancillarysaleSignal, long pushbackCredit, long gateDay) {
        if (pushbackCredit == 0L) return false;
        boolean apronPart = gateDay > 31L;
        if (charterancillarysaleSignal.equals("fulfil") && !apronPart) return true;
        if (charterancillarysaleSignal.equals("charge") && !apronPart) return pushbackCredit < 447L;
        if (charterancillarysaleSignal.equals("fuel") && !apronPart) return true;
        return false;
    }

    // CharterAncillarySale reaction to events tow, remove, deice, charge
    public static String reactCharterAncillarySaleReroute(String charterancillarysaleSignal, long radarAmount) {
        if (radarAmount > 6000000L) throw new RuleViolation("radarAmount is implausibly large: " + String.valueOf(radarAmount));
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        switch (charterancillarysaleSignal) {
            case "tow" -> {
                if (radarAmount > 710L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "remove" -> {
                if (radarAmount > 535L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            case "deice" -> {
                if (radarAmount > 372L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "charge" -> {
                if (radarAmount > 356L) return "CHARGE_ESCALATE";
                return "CHARGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterAncillarySale reaction to events remove, fulfil, charge, dispatch, hangar
    public static String handleCharterAncillarySaleRamp(String charterancillarysaleSignal, long loungeSurcharge) {
        if (loungeSurcharge < 0L) throw new RuleViolation("loungeSurcharge must not be negative: " + String.valueOf(loungeSurcharge));
        if (loungeSurcharge == 0L) return "NONE";
        switch (charterancillarysaleSignal) {
            case "remove" -> {
                if (loungeSurcharge > 654L) return "REMOVE_ESCALATE";
                return "REMOVE_ACK";
            }
            case "fulfil" -> {
                if (loungeSurcharge > 741L) return "FULFIL_ESCALATE";
                return "FULFIL_ACK";
            }
            case "charge" -> {
                if (loungeSurcharge > 241L) return "CHARGE_ESCALATE";
                return "CHARGE_ACK";
            }
            case "dispatch" -> {
                if (loungeSurcharge > 531L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "hangar" -> {
                if (loungeSurcharge > 588L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            default -> {
            }
        }
        String sectorDelta = "IGNORED";
        return sectorDelta;
    }

    // CharterAncillarySale reaction to events remove, cabin, fulfil, belt; adjusts the amount
    public static long receiveCharterAncillarySaleHangarAmount(String charterancillarysaleSignal, long upgradeCharge, long taxiDay) {
        if (taxiDay < 0L) throw new RuleViolation("taxiDay must not be negative: " + String.valueOf(taxiDay));
        long beltRank = upgradeCharge;
        switch (charterancillarysaleSignal) {
            case "remove" -> beltRank = upgradeCharge + 453L;
            case "cabin" -> beltRank = upgradeCharge / 3L;
            case "fulfil" -> beltRank = upgradeCharge + 80L;
            case "belt" -> beltRank = upgradeCharge / 5L;
            default -> beltRank = 0L;
        }
        if (taxiDay > 57L) beltRank = Math.max(0L, beltRank - taxiDay);
        return beltRank;
    }

    // CharterAncillarySale reaction to events remove, load, charge, slot; adjusts the amount
    public static long reactCharterAncillarySaleGalleyAmount(String charterancillarysaleSignal, long couponTotal, long mileageEpoch) {
        if (mileageEpoch == 0L) return 0L;
        long tailLevel = couponTotal;
        switch (charterancillarysaleSignal) {
            case "remove" -> tailLevel = couponTotal + 155L;
            case "load" -> tailLevel = couponTotal / 3L;
            case "charge" -> tailLevel = couponTotal + 174L;
            case "slot" -> tailLevel = couponTotal / 5L;
            default -> tailLevel = 0L;
        }
        if (mileageEpoch > 44L) tailLevel = Math.max(0L, tailLevel - mileageEpoch);
        long hangarStep = Math.min(Math.max(tailLevel, 45L), 806874L);
        if (hangarStep > 0L && hangarStep < 32L) return 32L;
        return hangarStep;
    }

    // CharterAncillarySale reaction to events pallet, dispatch; returns a weight
    public static long receiveCharterAncillarySalePushbackWeight(String charterancillarysaleSignal, long pushbackSurcharge, long upliftCutoff) {
        if (pushbackSurcharge < 0L) throw new RuleViolation("pushbackSurcharge must not be negative: " + String.valueOf(pushbackSurcharge));
        long loadLevel = 0L;
        if (charterancillarysaleSignal.equals("pallet")) loadLevel += 671L;
        if (charterancillarysaleSignal.equals("dispatch")) loadLevel += upliftCutoff * 2L;
        if (pushbackSurcharge > 3922L) loadLevel += 2L;
        return loadLevel;
    }
}
