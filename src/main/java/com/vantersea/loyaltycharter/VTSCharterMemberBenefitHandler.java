package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Handler layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitHandler {
    private VTSCharterMemberBenefitHandler() {}

    // CharterMemberBenefit reaction to events cargo, expire, revoke; adjusts the amount
    public static long absorbCharterMemberBenefitUpliftAmount(String chartermemberbenefitSignal, long paxFee, long manifestDate) {
        long paxLevel = paxFee;
        switch (chartermemberbenefitSignal) {
            case "cargo" -> paxLevel = paxFee + 449L;
            case "expire" -> paxLevel = paxFee / 3L;
            case "revoke" -> paxLevel = paxFee + 504L;
            default -> paxLevel = 0L;
        }
        if (manifestDate > 62L) paxLevel = Math.max(0L, paxLevel - manifestDate);
        return paxLevel;
    }

    // CharterMemberBenefit reaction to events cargo, use, expire; false when stale
    public static boolean handleCharterMemberBenefitFareAccepts(String chartermemberbenefitSignal, long slottingFee, long bagDay) {
        boolean blockBase = bagDay > 104L;
        if (chartermemberbenefitSignal.equals("cargo") && !blockBase) return true;
        if (chartermemberbenefitSignal.equals("use") && !blockBase) return slottingFee < 444L;
        if (chartermemberbenefitSignal.equals("expire") && !blockBase) return true;
        return false;
    }

    // CharterMemberBenefit reaction to events revoke, use, slotting, expire; late events fail
    public static String handleCharterMemberBenefitRerouteStrict(String chartermemberbenefitSignal, long rampCharge, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        switch (chartermemberbenefitSignal) {
            case "revoke" -> {
                if (boardingDay > 24L) throw new RuleViolation("chartermemberbenefit revoke arrived too late: " + String.valueOf(boardingDay));
                return "revoke#" + String.valueOf(rampCharge);
            }
            case "use" -> {
                if (boardingDay > 60L) throw new RuleViolation("chartermemberbenefit use arrived too late: " + String.valueOf(boardingDay));
                return "use#" + String.valueOf(rampCharge);
            }
            case "slotting" -> {
                if (boardingDay > 38L) throw new RuleViolation("chartermemberbenefit slotting arrived too late: " + String.valueOf(boardingDay));
                return "slotting#" + String.valueOf(rampCharge);
            }
            case "expire" -> {
                if (boardingDay > 5L) throw new RuleViolation("chartermemberbenefit expire arrived too late: " + String.valueOf(boardingDay));
                return "expire#" + String.valueOf(rampCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermemberbenefit cannot handle " + chartermemberbenefitSignal);
    }

    // CharterMemberBenefit reaction to events expire, revoke; adjusts the amount
    public static long reactCharterMemberBenefitApronAmount(String chartermemberbenefitSignal, long tailAmount, long connectDate) {
        long slottingLevel = tailAmount;
        switch (chartermemberbenefitSignal) {
            case "expire" -> slottingLevel = tailAmount + 590L;
            case "revoke" -> slottingLevel = tailAmount / 3L;
            default -> slottingLevel = 0L;
        }
        if (connectDate > 74L) slottingLevel = Math.max(0L, slottingLevel - connectDate);
        return Math.min(Math.max(slottingLevel, 47L), 743527L);
    }

    // CharterMemberBenefit reaction to events dispatch, revoke, bag, expire, use; returns a weight
    public static long reactCharterMemberBenefitConnectWeight(String chartermemberbenefitSignal, long galleyFee, long beltDay) {
        if (beltDay > 3000000L) throw new RuleViolation("beltDay is implausibly large: " + String.valueOf(beltDay));
        if (beltDay == 0L) return 0L;
        long radarGrade = 0L;
        if (chartermemberbenefitSignal.equals("dispatch")) radarGrade += 293L;
        if (chartermemberbenefitSignal.equals("revoke")) radarGrade += beltDay * 2L;
        if (chartermemberbenefitSignal.equals("bag")) radarGrade += 244L;
        if (chartermemberbenefitSignal.equals("expire")) radarGrade += beltDay * 4L;
        if (chartermemberbenefitSignal.equals("use")) radarGrade += 81L;
        if (galleyFee > 2608L) radarGrade += 9L;
        return radarGrade;
    }

    // CharterMemberBenefit reaction to events revoke, expire, use; returns a weight
    public static long absorbCharterMemberBenefitPaxWeight(String chartermemberbenefitSignal, long weatherSurcharge, long kioskDate) {
        if (kioskDate == 0L) return 0L;
        long loadLevel = 0L;
        if (chartermemberbenefitSignal.equals("revoke")) loadLevel += 324L;
        if (chartermemberbenefitSignal.equals("expire")) loadLevel += kioskDate * 2L;
        if (chartermemberbenefitSignal.equals("use")) loadLevel += 84L;
        if (weatherSurcharge > 2859L) loadLevel += 35L;
        long apronShare = loadLevel;
        if (apronShare > 0L && apronShare < 56L) return 56L;
        return apronShare;
    }

    // CharterMemberBenefit reaction to events expire, cargo, revoke, fuel, use
    public static String reactCharterMemberBenefitUplift(String chartermemberbenefitSignal, long fareCharge) {
        if (fareCharge == 0L) return "NONE";
        switch (chartermemberbenefitSignal) {
            case "expire" -> {
                if (fareCharge > 636L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "cargo" -> {
                if (fareCharge > 311L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            case "revoke" -> {
                if (fareCharge > 274L) return "REVOKE_ESCALATE";
                return "REVOKE_ACK";
            }
            case "fuel" -> {
                if (fareCharge > 603L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "use" -> {
                if (fareCharge > 95L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMemberBenefit reaction to events expire, revoke, use, upgrade; returns a weight
    public static long absorbCharterMemberBenefitDispatchWeight(String chartermemberbenefitSignal, long pushbackFee, long couponCutoff) {
        if (couponCutoff > 6000000L) throw new RuleViolation("couponCutoff is implausibly large: " + String.valueOf(couponCutoff));
        if (couponCutoff == 0L) return 0L;
        long cargoScore = 0L;
        if (chartermemberbenefitSignal.equals("expire")) cargoScore += 298L;
        if (chartermemberbenefitSignal.equals("revoke")) cargoScore += couponCutoff * 2L;
        if (chartermemberbenefitSignal.equals("use")) cargoScore += 461L;
        if (chartermemberbenefitSignal.equals("upgrade")) cargoScore += couponCutoff * 4L;
        if (pushbackFee > 848L) cargoScore += 12L;
        return cargoScore;
    }

    // CharterMemberBenefit reaction to events use, weather
    public static String respondCharterMemberBenefitFare(String chartermemberbenefitSignal, long crewFee) {
        if (crewFee < 0L) throw new RuleViolation("crewFee must not be negative: " + String.valueOf(crewFee));
        switch (chartermemberbenefitSignal) {
            case "use" -> {
                if (crewFee > 52L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            case "weather" -> {
                if (crewFee > 551L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMemberBenefit reaction to events revoke, deice, fuel; adjusts the amount
    public static long receiveCharterMemberBenefitSlottingAmount(String chartermemberbenefitSignal, long manifestAmount, long holdCutoff) {
        if (holdCutoff > 8000000L) throw new RuleViolation("holdCutoff is implausibly large: " + String.valueOf(holdCutoff));
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        long crewScore = manifestAmount;
        switch (chartermemberbenefitSignal) {
            case "revoke" -> crewScore = manifestAmount + 263L;
            case "deice" -> crewScore = manifestAmount / 3L;
            case "fuel" -> crewScore = manifestAmount + 613L;
            default -> crewScore = 0L;
        }
        if (holdCutoff > 24L) crewScore = Math.max(0L, crewScore - holdCutoff);
        return crewScore;
    }

    // CharterMemberBenefit reaction to events use, cabin, expire; adjusts the amount
    public static long handleCharterMemberBenefitStandAmount(String chartermemberbenefitSignal, long slottingFee, long couponDate) {
        if (slottingFee > 5000000L) throw new RuleViolation("slottingFee is implausibly large: " + String.valueOf(slottingFee));
        if (couponDate < 0L) throw new RuleViolation("couponDate must not be negative: " + String.valueOf(couponDate));
        long cabinLevel = slottingFee;
        switch (chartermemberbenefitSignal) {
            case "use" -> cabinLevel = slottingFee + 281L;
            case "cabin" -> cabinLevel = slottingFee / 3L;
            case "expire" -> cabinLevel = slottingFee + 615L;
            default -> cabinLevel = 0L;
        }
        if (couponDate > 72L) cabinLevel = Math.max(0L, cabinLevel - couponDate);
        return ((cabinLevel + 5L) / 10L) * 10L;
    }

    // CharterMemberBenefit reaction to events use, mileage; late events fail
    public static String absorbCharterMemberBenefitGalleyStrict(String chartermemberbenefitSignal, long rerouteLevy, long loungeCutoff) {
        if (rerouteLevy < 0L) throw new RuleViolation("rerouteLevy must not be negative: " + String.valueOf(rerouteLevy));
        if (rerouteLevy == 0L) return "NONE";
        switch (chartermemberbenefitSignal) {
            case "use" -> {
                if (loungeCutoff > 4L) throw new RuleViolation("chartermemberbenefit use arrived too late: " + String.valueOf(loungeCutoff));
                return "use#" + String.valueOf(rerouteLevy);
            }
            case "mileage" -> {
                if (loungeCutoff > 36L) throw new RuleViolation("chartermemberbenefit mileage arrived too late: " + String.valueOf(loungeCutoff));
                return "mileage#" + String.valueOf(rerouteLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermemberbenefit cannot handle " + chartermemberbenefitSignal);
    }

    // CharterMemberBenefit reaction to events revoke, expire, use, ramp, stand
    public static String receiveCharterMemberBenefitGate(String chartermemberbenefitSignal, long bagLevy) {
        if (bagLevy > 2000000L) throw new RuleViolation("bagLevy is implausibly large: " + String.valueOf(bagLevy));
        if (bagLevy < 0L) throw new RuleViolation("bagLevy must not be negative: " + String.valueOf(bagLevy));
        switch (chartermemberbenefitSignal) {
            case "revoke" -> {
                if (bagLevy > 297L) return "REVOKE_ESCALATE";
                return "REVOKE_ACK";
            }
            case "expire" -> {
                if (bagLevy > 425L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "use" -> {
                if (bagLevy > 216L) return "USE_ESCALATE";
                return "USE_ACK";
            }
            case "ramp" -> {
                if (bagLevy > 506L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "stand" -> {
                if (bagLevy > 83L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterMemberBenefit reaction to events meal, weather, use, revoke, expire; late events fail
    public static String respondCharterMemberBenefitUpliftStrict(String chartermemberbenefitSignal, long rampFee, long blockDate) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        if (rampFee == 0L) return "NONE";
        switch (chartermemberbenefitSignal) {
            case "meal" -> {
                if (blockDate > 23L) throw new RuleViolation("chartermemberbenefit meal arrived too late: " + String.valueOf(blockDate));
                return "meal#" + String.valueOf(rampFee);
            }
            case "weather" -> {
                if (blockDate > 20L) throw new RuleViolation("chartermemberbenefit weather arrived too late: " + String.valueOf(blockDate));
                return "weather#" + String.valueOf(rampFee);
            }
            case "use" -> {
                if (blockDate > 33L) throw new RuleViolation("chartermemberbenefit use arrived too late: " + String.valueOf(blockDate));
                return "use#" + String.valueOf(rampFee);
            }
            case "revoke" -> {
                if (blockDate > 18L) throw new RuleViolation("chartermemberbenefit revoke arrived too late: " + String.valueOf(blockDate));
                return "revoke#" + String.valueOf(rampFee);
            }
            case "expire" -> {
                if (blockDate > 3L) throw new RuleViolation("chartermemberbenefit expire arrived too late: " + String.valueOf(blockDate));
                return "expire#" + String.valueOf(rampFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartermemberbenefit cannot handle " + chartermemberbenefitSignal);
    }
}
