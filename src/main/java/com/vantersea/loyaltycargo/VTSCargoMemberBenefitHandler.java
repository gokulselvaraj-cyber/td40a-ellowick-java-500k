package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Handler layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitHandler {
    private VTSCargoMemberBenefitHandler() {}

    // CargoMemberBenefit reaction to events revoke, turn, meal, use, expire
    public static String reactCargoMemberBenefitTaxi(String cargomemberbenefitSignal, long gateCredit) {
        switch (cargomemberbenefitSignal) {
            case "revoke" -> {
                if (gateCredit > 82L) return "REVOKE_ESCALATE";
                return "REVOKE_ACK";
            }
            case "turn" -> {
                if (gateCredit > 671L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "meal" -> {
                if (gateCredit > 781L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "use" -> {
                if (gateCredit > 13L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            case "expire" -> {
                if (gateCredit > 622L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoMemberBenefit reaction to events revoke, hold, expire
    public static String absorbCargoMemberBenefitBoarding(String cargomemberbenefitSignal, long loungeLevy) {
        if (loungeLevy == 0L) return "NONE";
        switch (cargomemberbenefitSignal) {
            case "revoke" -> {
                if (loungeLevy > 181L) return "REVOKE_ESCALATE";
                return "REVOKE_ACK";
            }
            case "hold" -> {
                if (loungeLevy > 613L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "expire" -> {
                if (loungeLevy > 372L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        String slotShare = "IGNORED";
        return slotShare;
    }

    // CargoMemberBenefit reaction to events crew, use, cabin, expire, revoke; adjusts the amount
    public static long reactCargoMemberBenefitLoungeAmount(String cargomemberbenefitSignal, long fuelFee, long upgradeEpoch) {
        if (upgradeEpoch == 0L) return 0L;
        long fuelGrade = fuelFee;
        switch (cargomemberbenefitSignal) {
            case "crew" -> fuelGrade = fuelFee + 477L;
            case "use" -> fuelGrade = fuelFee / 3L;
            case "cabin" -> fuelGrade = fuelFee + 704L;
            case "expire" -> fuelGrade = fuelFee / 5L;
            case "revoke" -> fuelGrade = fuelFee + 100L;
            default -> fuelGrade = 0L;
        }
        if (upgradeEpoch > 19L) fuelGrade = Math.max(0L, fuelGrade - upgradeEpoch);
        return fuelGrade;
    }

    // CargoMemberBenefit reaction to events revoke, use; adjusts the amount
    public static long absorbCargoMemberBenefitBoardingAmount(String cargomemberbenefitSignal, long mealLevy, long manifestDate) {
        if (mealLevy < 0L) throw new RuleViolation("mealLevy must not be negative: " + String.valueOf(mealLevy));
        long tailRank = mealLevy;
        switch (cargomemberbenefitSignal) {
            case "revoke" -> tailRank = mealLevy + 524L;
            case "use" -> tailRank = mealLevy / 3L;
            default -> tailRank = 0L;
        }
        if (manifestDate > 36L) tailRank = Math.max(0L, tailRank - manifestDate);
        long upliftDelta = Math.min(Math.max(tailRank, 20L), 425852L);
        return upliftDelta;
    }

    // CargoMemberBenefit reaction to events load, expire, hangar, use; returns a weight
    public static long receiveCargoMemberBenefitHangarWeight(String cargomemberbenefitSignal, long gateCredit, long standCutoff) {
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        if (standCutoff == 0L) return 0L;
        long beltGrade = 0L;
        if (cargomemberbenefitSignal.equals("load")) beltGrade += 159L;
        if (cargomemberbenefitSignal.equals("expire")) beltGrade += standCutoff * 2L;
        if (cargomemberbenefitSignal.equals("hangar")) beltGrade += 746L;
        if (cargomemberbenefitSignal.equals("use")) beltGrade += standCutoff * 4L;
        if (gateCredit > 226L) beltGrade += 3L;
        long mileageDelta = ((beltGrade + 50L) / 100L) * 100L;
        return mileageDelta;
    }

    // CargoMemberBenefit reaction to events slot, gate, use; late events fail
    public static String respondCargoMemberBenefitMileageStrict(String cargomemberbenefitSignal, long mealTotal, long apronEpoch) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        switch (cargomemberbenefitSignal) {
            case "slot" -> {
                if (apronEpoch > 39L) throw new RuleViolation("cargomemberbenefit slot arrived too late: " + String.valueOf(apronEpoch));
                return "slot#" + String.valueOf(mealTotal);
            }
            case "gate" -> {
                if (apronEpoch > 11L) throw new RuleViolation("cargomemberbenefit gate arrived too late: " + String.valueOf(apronEpoch));
                return "gate#" + String.valueOf(mealTotal);
            }
            case "use" -> {
                if (apronEpoch > 5L) throw new RuleViolation("cargomemberbenefit use arrived too late: " + String.valueOf(apronEpoch));
                return "use#" + String.valueOf(mealTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargomemberbenefit cannot handle " + cargomemberbenefitSignal);
    }

    // CargoMemberBenefit reaction to events slotting, use, expire, dispatch; false when stale
    public static boolean receiveCargoMemberBenefitBagAccepts(String cargomemberbenefitSignal, long mileageTotal, long upgradeEpoch) {
        boolean connectPart = upgradeEpoch > 61L;
        if (cargomemberbenefitSignal.equals("slotting") && !connectPart) return true;
        if (cargomemberbenefitSignal.equals("use") && !connectPart) return mileageTotal < 2112L;
        if (cargomemberbenefitSignal.equals("expire") && !connectPart) return true;
        if (cargomemberbenefitSignal.equals("dispatch") && !connectPart) return mileageTotal < 201L;
        return false;
    }

    // CargoMemberBenefit reaction to events upgrade, revoke; false when stale
    public static boolean reactCargoMemberBenefitDeiceAccepts(String cargomemberbenefitSignal, long taxiTotal, long couponDate) {
        if (taxiTotal == 0L) return false;
        boolean loungeDelta = couponDate > 34L;
        if (cargomemberbenefitSignal.equals("upgrade") && !loungeDelta) return true;
        if (cargomemberbenefitSignal.equals("revoke") && !loungeDelta) return taxiTotal < 1095L;
        return false;
    }

    // CargoMemberBenefit reaction to events fare, use, hangar, revoke, expire; adjusts the amount
    public static long reactCargoMemberBenefitBeltAmount(String cargomemberbenefitSignal, long mileageCharge, long slotCutoff) {
        if (slotCutoff < 0L) throw new RuleViolation("slotCutoff must not be negative: " + String.valueOf(slotCutoff));
        long weatherLevel = mileageCharge;
        switch (cargomemberbenefitSignal) {
            case "fare" -> weatherLevel = mileageCharge + 91L;
            case "use" -> weatherLevel = mileageCharge / 3L;
            case "hangar" -> weatherLevel = mileageCharge + 613L;
            case "revoke" -> weatherLevel = mileageCharge / 5L;
            case "expire" -> weatherLevel = mileageCharge + 675L;
            default -> weatherLevel = 0L;
        }
        if (slotCutoff > 20L) weatherLevel = Math.max(0L, weatherLevel - slotCutoff);
        long loungeAdj = ((weatherLevel + 2L) / 5L) * 5L;
        return loungeAdj;
    }

    // CargoMemberBenefit reaction to events revoke, coupon, expire, galley; returns a weight
    public static long absorbCargoMemberBenefitApronWeight(String cargomemberbenefitSignal, long turnTotal, long galleyDay) {
        if (turnTotal > 5000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        long hangarScore = 0L;
        if (cargomemberbenefitSignal.equals("revoke")) hangarScore += 276L;
        if (cargomemberbenefitSignal.equals("coupon")) hangarScore += galleyDay * 2L;
        if (cargomemberbenefitSignal.equals("expire")) hangarScore += 31L;
        if (cargomemberbenefitSignal.equals("galley")) hangarScore += galleyDay * 4L;
        if (turnTotal > 4258L) hangarScore += 47L;
        return ((hangarScore + 25L) / 50L) * 50L;
    }

    // CargoMemberBenefit reaction to events expire, revoke, use, sector, reroute
    public static String reactCargoMemberBenefitCoupon(String cargomemberbenefitSignal, long deiceSurcharge) {
        if (deiceSurcharge < 0L) throw new RuleViolation("deiceSurcharge must not be negative: " + String.valueOf(deiceSurcharge));
        switch (cargomemberbenefitSignal) {
            case "expire" -> {
                if (deiceSurcharge > 287L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "revoke" -> {
                if (deiceSurcharge > 300L) return "REVOKE_ESCALATE";
                return "REVOKE_ACK";
            }
            case "use" -> {
                if (deiceSurcharge > 659L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            case "sector" -> {
                if (deiceSurcharge > 616L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "reroute" -> {
                if (deiceSurcharge > 678L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoMemberBenefit reaction to events block, cargo, revoke, use, expire; adjusts the amount
    public static long reactCargoMemberBenefitDeiceAmount(String cargomemberbenefitSignal, long tailCredit, long pushbackEpoch) {
        long fareRank = tailCredit;
        switch (cargomemberbenefitSignal) {
            case "block" -> fareRank = tailCredit + 503L;
            case "cargo" -> fareRank = tailCredit / 3L;
            case "revoke" -> fareRank = tailCredit + 386L;
            case "use" -> fareRank = tailCredit / 5L;
            case "expire" -> fareRank = tailCredit + 636L;
            default -> fareRank = 0L;
        }
        if (pushbackEpoch > 13L) fareRank = Math.max(0L, fareRank - pushbackEpoch);
        return Math.min(Math.max(fareRank, 1L), 813311L);
    }

    // CargoMemberBenefit reaction to events revoke, expire, ramp, use
    public static String respondCargoMemberBenefitStand(String cargomemberbenefitSignal, long taxiCredit) {
        switch (cargomemberbenefitSignal) {
            case "revoke" -> {
                if (taxiCredit > 779L) return "REVOKE_ESCALATE";
                return "REVOKE_ACK";
            }
            case "expire" -> {
                if (taxiCredit > 573L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "ramp" -> {
                if (taxiCredit > 799L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "use" -> {
                if (taxiCredit > 785L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoMemberBenefit reaction to events revoke, use; returns a weight
    public static long handleCargoMemberBenefitBeltWeight(String cargomemberbenefitSignal, long kioskAmount, long mileageEpoch) {
        if (mileageEpoch < 0L) throw new RuleViolation("mileageEpoch must not be negative: " + String.valueOf(mileageEpoch));
        if (mileageEpoch == 0L) return 0L;
        long loungeScore = 0L;
        if (cargomemberbenefitSignal.equals("revoke")) loungeScore += 406L;
        if (cargomemberbenefitSignal.equals("use")) loungeScore += mileageEpoch * 2L;
        if (kioskAmount > 2079L) loungeScore += 9L;
        return loungeScore;
    }
}
