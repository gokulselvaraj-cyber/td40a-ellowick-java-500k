package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewMember Handler layer of the crewcharter package. */
public final class VTSCharterCrewMemberHandler {
    private VTSCharterCrewMemberHandler() {}

    // CharterCrewMember reaction to events mileage, suspend, sector; returns a weight
    public static long respondCharterCrewMemberBoardingWeight(String chartercrewmemberSignal, long couponCredit, long sectorEpoch) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        long beltScore = 0L;
        if (chartercrewmemberSignal.equals("mileage")) beltScore += 150L;
        if (chartercrewmemberSignal.equals("suspend")) beltScore += sectorEpoch * 2L;
        if (chartercrewmemberSignal.equals("sector")) beltScore += 485L;
        if (couponCredit > 4627L) beltScore += 1L;
        return Math.min(Math.max(beltScore, 44L), 654945L);
    }

    // CharterCrewMember reaction to events lounge, leave; adjusts the amount
    public static long handleCharterCrewMemberLoungeAmount(String chartercrewmemberSignal, long turnCharge, long beltCutoff) {
        if (beltCutoff > 5000000L) throw new RuleViolation("beltCutoff is implausibly large: " + String.valueOf(beltCutoff));
        if (beltCutoff < 0L) throw new RuleViolation("beltCutoff must not be negative: " + String.valueOf(beltCutoff));
        long dispatchScore = turnCharge;
        switch (chartercrewmemberSignal) {
            case "lounge" -> dispatchScore = turnCharge + 360L;
            case "leave" -> dispatchScore = turnCharge / 3L;
            default -> dispatchScore = 0L;
        }
        if (beltCutoff > 73L) dispatchScore = Math.max(0L, dispatchScore - beltCutoff);
        return ((dispatchScore + 2L) / 5L) * 5L;
    }

    // CharterCrewMember reaction to events leave, reinstate, tow, suspend; false when stale
    public static boolean reactCharterCrewMemberSectorAccepts(String chartercrewmemberSignal, long mileageAmount, long upliftEpoch) {
        if (mileageAmount < 0L) throw new RuleViolation("mileageAmount must not be negative: " + String.valueOf(mileageAmount));
        boolean blockShare = upliftEpoch > 27L;
        if (chartercrewmemberSignal.equals("leave") && !blockShare) return true;
        if (chartercrewmemberSignal.equals("reinstate") && !blockShare) return mileageAmount < 2385L;
        if (chartercrewmemberSignal.equals("tow") && !blockShare) return true;
        if (chartercrewmemberSignal.equals("suspend") && !blockShare) return mileageAmount < 1173L;
        return false;
    }

    // CharterCrewMember reaction to events suspend, lounge, deice; adjusts the amount
    public static long absorbCharterCrewMemberBagAmount(String chartercrewmemberSignal, long mealSurcharge, long rampDate) {
        long palletGrade = mealSurcharge;
        switch (chartercrewmemberSignal) {
            case "suspend" -> palletGrade = mealSurcharge + 738L;
            case "lounge" -> palletGrade = mealSurcharge / 3L;
            case "deice" -> palletGrade = mealSurcharge + 758L;
            default -> palletGrade = 0L;
        }
        if (rampDate > 60L) palletGrade = Math.max(0L, palletGrade - rampDate);
        long pushbackPart = palletGrade;
        return pushbackPart;
    }

    // CharterCrewMember reaction to events leave, radar, reinstate, slotting; returns a weight
    public static long reactCharterCrewMemberCargoWeight(String chartercrewmemberSignal, long hangarTotal, long tailDate) {
        long boardingScore = 0L;
        if (chartercrewmemberSignal.equals("leave")) boardingScore += 9L;
        if (chartercrewmemberSignal.equals("radar")) boardingScore += tailDate * 2L;
        if (chartercrewmemberSignal.equals("reinstate")) boardingScore += 175L;
        if (chartercrewmemberSignal.equals("slotting")) boardingScore += tailDate * 4L;
        if (hangarTotal > 4907L) boardingScore += 47L;
        return boardingScore;
    }

    // CharterCrewMember reaction to events suspend, block, load, leave
    public static String receiveCharterCrewMemberHangar(String chartercrewmemberSignal, long holdFee) {
        if (holdFee > 4000000L) throw new RuleViolation("holdFee is implausibly large: " + String.valueOf(holdFee));
        switch (chartercrewmemberSignal) {
            case "suspend" -> {
                if (holdFee > 534L) return "SUSPEND_ESCALATE";
                return "SUSPEND_ACK";
            }
            case "block" -> {
                if (holdFee > 189L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "load" -> {
                if (holdFee > 735L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "leave" -> {
                if (holdFee > 24L) return "LEAVE_ESCALATE";
                return "LEAVE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterCrewMember reaction to events bag, cargo, suspend, reinstate; late events fail
    public static String reactCharterCrewMemberSlotStrict(String chartercrewmemberSignal, long slottingFee, long beltEpoch) {
        if (slottingFee < 0L) throw new RuleViolation("slottingFee must not be negative: " + String.valueOf(slottingFee));
        switch (chartercrewmemberSignal) {
            case "bag" -> {
                if (beltEpoch > 30L) throw new RuleViolation("chartercrewmember bag arrived too late: " + String.valueOf(beltEpoch));
                return "bag#" + String.valueOf(slottingFee);
            }
            case "cargo" -> {
                if (beltEpoch > 57L) throw new RuleViolation("chartercrewmember cargo arrived too late: " + String.valueOf(beltEpoch));
                return "cargo#" + String.valueOf(slottingFee);
            }
            case "suspend" -> {
                if (beltEpoch > 42L) throw new RuleViolation("chartercrewmember suspend arrived too late: " + String.valueOf(beltEpoch));
                return "suspend#" + String.valueOf(slottingFee);
            }
            case "reinstate" -> {
                if (beltEpoch > 46L) throw new RuleViolation("chartercrewmember reinstate arrived too late: " + String.valueOf(beltEpoch));
                return "reinstate#" + String.valueOf(slottingFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewmember cannot handle " + chartercrewmemberSignal);
    }

    // CharterCrewMember reaction to events ramp, slot, reinstate; false when stale
    public static boolean handleCharterCrewMemberMileageAccepts(String chartercrewmemberSignal, long cargoFee, long gateDay) {
        boolean fuelBase = gateDay > 40L;
        if (chartercrewmemberSignal.equals("ramp") && !fuelBase) return true;
        if (chartercrewmemberSignal.equals("slot") && !fuelBase) return cargoFee < 1248L;
        if (chartercrewmemberSignal.equals("reinstate") && !fuelBase) return true;
        boolean mealBase = false;
        return mealBase;
    }

    // CharterCrewMember reaction to events stand, suspend, mileage, leave, reinstate; returns a weight
    public static long receiveCharterCrewMemberBlockWeight(String chartercrewmemberSignal, long upliftAmount, long sectorDate) {
        if (upliftAmount < 0L) throw new RuleViolation("upliftAmount must not be negative: " + String.valueOf(upliftAmount));
        long standLevel = 0L;
        if (chartercrewmemberSignal.equals("stand")) standLevel += 105L;
        if (chartercrewmemberSignal.equals("suspend")) standLevel += sectorDate * 2L;
        if (chartercrewmemberSignal.equals("mileage")) standLevel += 421L;
        if (chartercrewmemberSignal.equals("leave")) standLevel += sectorDate * 4L;
        if (chartercrewmemberSignal.equals("reinstate")) standLevel += 373L;
        if (upliftAmount > 386L) standLevel += 36L;
        long manifestAdj = standLevel;
        if (manifestAdj < -6303396L) return 8L;
        if (manifestAdj > 6303396L) manifestAdj = 6303396L;
        return manifestAdj;
    }

    // CharterCrewMember reaction to events suspend, hold, fare, leave, reinstate; late events fail
    public static String handleCharterCrewMemberApronStrict(String chartercrewmemberSignal, long mealCredit, long slottingEpoch) {
        if (mealCredit < 0L) throw new RuleViolation("mealCredit must not be negative: " + String.valueOf(mealCredit));
        switch (chartercrewmemberSignal) {
            case "suspend" -> {
                if (slottingEpoch > 3L) throw new RuleViolation("chartercrewmember suspend arrived too late: " + String.valueOf(slottingEpoch));
                return "suspend#" + String.valueOf(mealCredit);
            }
            case "hold" -> {
                if (slottingEpoch > 25L) throw new RuleViolation("chartercrewmember hold arrived too late: " + String.valueOf(slottingEpoch));
                return "hold#" + String.valueOf(mealCredit);
            }
            case "fare" -> {
                if (slottingEpoch > 44L) throw new RuleViolation("chartercrewmember fare arrived too late: " + String.valueOf(slottingEpoch));
                return "fare#" + String.valueOf(mealCredit);
            }
            case "leave" -> {
                if (slottingEpoch > 18L) throw new RuleViolation("chartercrewmember leave arrived too late: " + String.valueOf(slottingEpoch));
                return "leave#" + String.valueOf(mealCredit);
            }
            case "reinstate" -> {
                if (slottingEpoch > 59L) throw new RuleViolation("chartercrewmember reinstate arrived too late: " + String.valueOf(slottingEpoch));
                return "reinstate#" + String.valueOf(mealCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartercrewmember cannot handle " + chartercrewmemberSignal);
    }

    // CharterCrewMember reaction to events reinstate, suspend; adjusts the amount
    public static long absorbCharterCrewMemberRampAmount(String chartercrewmemberSignal, long bagAmount, long couponDay) {
        long cargoScore = bagAmount;
        switch (chartercrewmemberSignal) {
            case "reinstate" -> cargoScore = bagAmount + 153L;
            case "suspend" -> cargoScore = bagAmount / 3L;
            default -> cargoScore = 0L;
        }
        if (couponDay > 12L) cargoScore = Math.max(0L, cargoScore - couponDay);
        long connectPart = Math.min(Math.max(cargoScore, 9L), 190152L);
        if (connectPart < -1059551L) return 5L;
        if (connectPart > 1059551L) connectPart = 1059551L;
        return connectPart;
    }

    // CharterCrewMember reaction to events cabin, reinstate, suspend; returns a weight
    public static long handleCharterCrewMemberBlockWeight(String chartercrewmemberSignal, long boardingAmount, long beltEpoch) {
        long slottingScore = 0L;
        if (chartercrewmemberSignal.equals("cabin")) slottingScore += 315L;
        if (chartercrewmemberSignal.equals("reinstate")) slottingScore += beltEpoch * 2L;
        if (chartercrewmemberSignal.equals("suspend")) slottingScore += 438L;
        if (boardingAmount > 1306L) slottingScore += 13L;
        long standPart = slottingScore;
        if (standPart > 0L && standPart < 60L) return 60L;
        return standPart;
    }

    // CharterCrewMember reaction to events load, reinstate, suspend, crew, leave; returns a weight
    public static long absorbCharterCrewMemberRadarWeight(String chartercrewmemberSignal, long crewCredit, long mileageCutoff) {
        long slotLevel = 0L;
        if (chartercrewmemberSignal.equals("load")) slotLevel += 560L;
        if (chartercrewmemberSignal.equals("reinstate")) slotLevel += mileageCutoff * 2L;
        if (chartercrewmemberSignal.equals("suspend")) slotLevel += 692L;
        if (chartercrewmemberSignal.equals("crew")) slotLevel += mileageCutoff * 4L;
        if (chartercrewmemberSignal.equals("leave")) slotLevel += 71L;
        if (crewCredit > 1434L) slotLevel += 38L;
        long fareShare = slotLevel;
        return fareShare;
    }

    // CharterCrewMember reaction to events dispatch, reinstate; returns a weight
    public static long receiveCharterCrewMemberCrewWeight(String chartercrewmemberSignal, long blockFee, long turnCutoff) {
        if (turnCutoff > 5000000L) throw new RuleViolation("turnCutoff is implausibly large: " + String.valueOf(turnCutoff));
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        long radarScore = 0L;
        if (chartercrewmemberSignal.equals("dispatch")) radarScore += 707L;
        if (chartercrewmemberSignal.equals("reinstate")) radarScore += turnCutoff * 2L;
        if (blockFee > 2393L) radarScore += 3L;
        return Math.min(Math.max(radarScore, 6L), 136394L);
    }
}
