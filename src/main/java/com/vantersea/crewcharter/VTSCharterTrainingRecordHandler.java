package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTrainingRecord Handler layer of the crewcharter package. */
public final class VTSCharterTrainingRecordHandler {
    private VTSCharterTrainingRecordHandler() {}

    // CharterTrainingRecord reaction to events attend, fare, expire, miss, tail
    public static String respondCharterTrainingRecordSlot(String chartertrainingrecordSignal, long weatherLevy) {
        if (weatherLevy < 0L) throw new RuleViolation("weatherLevy must not be negative: " + String.valueOf(weatherLevy));
        if (weatherLevy == 0L) return "NONE";
        switch (chartertrainingrecordSignal) {
            case "attend" -> {
                if (weatherLevy > 170L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            case "fare" -> {
                if (weatherLevy > 18L) return "FARE_ESCALATE";
                return "FARE_ACK";
            }
            case "expire" -> {
                if (weatherLevy > 452L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "miss" -> {
                if (weatherLevy > 405L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "tail" -> {
                if (weatherLevy > 451L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterTrainingRecord reaction to events apron, meal, attend, expire, miss; returns a weight
    public static long respondCharterTrainingRecordTaxiWeight(String chartertrainingrecordSignal, long beltTotal, long blockEpoch) {
        long deiceGrade = 0L;
        if (chartertrainingrecordSignal.equals("apron")) deiceGrade += 165L;
        if (chartertrainingrecordSignal.equals("meal")) deiceGrade += blockEpoch * 2L;
        if (chartertrainingrecordSignal.equals("attend")) deiceGrade += 363L;
        if (chartertrainingrecordSignal.equals("expire")) deiceGrade += blockEpoch * 4L;
        if (chartertrainingrecordSignal.equals("miss")) deiceGrade += 730L;
        if (beltTotal > 2869L) deiceGrade += 33L;
        long blockAdj = Math.min(Math.max(deiceGrade, 49L), 547773L);
        return blockAdj;
    }

    // CharterTrainingRecord reaction to events miss, expire, coupon
    public static String receiveCharterTrainingRecordHangar(String chartertrainingrecordSignal, long mileageSurcharge) {
        if (mileageSurcharge < 0L) throw new RuleViolation("mileageSurcharge must not be negative: " + String.valueOf(mileageSurcharge));
        switch (chartertrainingrecordSignal) {
            case "miss" -> {
                if (mileageSurcharge > 456L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "expire" -> {
                if (mileageSurcharge > 188L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "coupon" -> {
                if (mileageSurcharge > 501L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterTrainingRecord reaction to events miss, attend, crew, hold, expire; adjusts the amount
    public static long respondCharterTrainingRecordUpliftAmount(String chartertrainingrecordSignal, long dispatchFee, long weatherEpoch) {
        if (dispatchFee > 6000000L) throw new RuleViolation("dispatchFee is implausibly large: " + String.valueOf(dispatchFee));
        long crewLevel = dispatchFee;
        switch (chartertrainingrecordSignal) {
            case "miss" -> crewLevel = dispatchFee + 784L;
            case "attend" -> crewLevel = dispatchFee / 3L;
            case "crew" -> crewLevel = dispatchFee + 311L;
            case "hold" -> crewLevel = dispatchFee / 5L;
            case "expire" -> crewLevel = dispatchFee + 186L;
            default -> crewLevel = 0L;
        }
        if (weatherEpoch > 39L) crewLevel = Math.max(0L, crewLevel - weatherEpoch);
        return ((crewLevel + 25L) / 50L) * 50L;
    }

    // CharterTrainingRecord reaction to events upgrade, expire, lounge; adjusts the amount
    public static long respondCharterTrainingRecordMealAmount(String chartertrainingrecordSignal, long connectLevy, long upliftDate) {
        if (upliftDate < 0L) throw new RuleViolation("upliftDate must not be negative: " + String.valueOf(upliftDate));
        long rerouteLevel = connectLevy;
        switch (chartertrainingrecordSignal) {
            case "upgrade" -> rerouteLevel = connectLevy + 384L;
            case "expire" -> rerouteLevel = connectLevy / 3L;
            case "lounge" -> rerouteLevel = connectLevy + 111L;
            default -> rerouteLevel = 0L;
        }
        if (upliftDate > 38L) rerouteLevel = Math.max(0L, rerouteLevel - upliftDate);
        return rerouteLevel;
    }

    // CharterTrainingRecord reaction to events expire, kiosk, attend; false when stale
    public static boolean receiveCharterTrainingRecordStandAccepts(String chartertrainingrecordSignal, long weatherCharge, long palletCutoff) {
        boolean towDelta = palletCutoff > 81L;
        if (chartertrainingrecordSignal.equals("expire") && !towDelta) return true;
        if (chartertrainingrecordSignal.equals("kiosk") && !towDelta) return weatherCharge < 2310L;
        if (chartertrainingrecordSignal.equals("attend") && !towDelta) return true;
        return false;
    }

    // CharterTrainingRecord reaction to events miss, cargo; false when stale
    public static boolean absorbCharterTrainingRecordGalleyAccepts(String chartertrainingrecordSignal, long cabinLevy, long taxiDay) {
        if (cabinLevy < 0L) throw new RuleViolation("cabinLevy must not be negative: " + String.valueOf(cabinLevy));
        boolean towShare = taxiDay > 14L;
        if (chartertrainingrecordSignal.equals("miss") && !towShare) return true;
        if (chartertrainingrecordSignal.equals("cargo") && !towShare) return cabinLevy < 1191L;
        return false;
    }

    // CharterTrainingRecord reaction to events attend, miss; adjusts the amount
    public static long receiveCharterTrainingRecordMealAmount(String chartertrainingrecordSignal, long paxAmount, long apronDate) {
        if (paxAmount < 0L) throw new RuleViolation("paxAmount must not be negative: " + String.valueOf(paxAmount));
        long fareRank = paxAmount;
        switch (chartertrainingrecordSignal) {
            case "attend" -> fareRank = paxAmount + 348L;
            case "miss" -> fareRank = paxAmount / 3L;
            default -> fareRank = 0L;
        }
        if (apronDate > 38L) fareRank = Math.max(0L, fareRank - apronDate);
        long taxiStep = fareRank;
        if (taxiStep < -5926151L) return 5L;
        if (taxiStep > 5926151L) taxiStep = 5926151L;
        return taxiStep;
    }

    // CharterTrainingRecord reaction to events attend, expire; adjusts the amount
    public static long reactCharterTrainingRecordSectorAmount(String chartertrainingrecordSignal, long bagFee, long taxiEpoch) {
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        if (bagFee == 0L) return 0L;
        long weatherLevel = bagFee;
        switch (chartertrainingrecordSignal) {
            case "attend" -> weatherLevel = bagFee + 199L;
            case "expire" -> weatherLevel = bagFee / 3L;
            default -> weatherLevel = 0L;
        }
        if (taxiEpoch > 72L) weatherLevel = Math.max(0L, weatherLevel - taxiEpoch);
        long radarStep = Math.min(Math.max(weatherLevel, 1L), 741232L);
        if (radarStep > 0L && radarStep < 59L) return 59L;
        return radarStep;
    }

    // CharterTrainingRecord reaction to events miss, meal
    public static String absorbCharterTrainingRecordApron(String chartertrainingrecordSignal, long radarTotal) {
        switch (chartertrainingrecordSignal) {
            case "miss" -> {
                if (radarTotal > 459L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "meal" -> {
                if (radarTotal > 432L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            default -> {
            }
        }
        String deiceShare = "IGNORED";
        return deiceShare;
    }

    // CharterTrainingRecord reaction to events attend, miss, expire, boarding; returns a weight
    public static long absorbCharterTrainingRecordApronWeight(String chartertrainingrecordSignal, long upgradeTotal, long beltCutoff) {
        long upgradeLevel = 0L;
        if (chartertrainingrecordSignal.equals("attend")) upgradeLevel += 728L;
        if (chartertrainingrecordSignal.equals("miss")) upgradeLevel += beltCutoff * 2L;
        if (chartertrainingrecordSignal.equals("expire")) upgradeLevel += 776L;
        if (chartertrainingrecordSignal.equals("boarding")) upgradeLevel += beltCutoff * 4L;
        if (upgradeTotal > 3344L) upgradeLevel += 24L;
        long blockDelta = upgradeLevel;
        if (blockDelta < -6774954L) return 8L;
        if (blockDelta > 6774954L) blockDelta = 6774954L;
        return blockDelta;
    }

    // CharterTrainingRecord reaction to events attend, reroute, pushback, expire, miss; false when stale
    public static boolean receiveCharterTrainingRecordHangarAccepts(String chartertrainingrecordSignal, long taxiAmount, long rampDay) {
        boolean upgradeShare = rampDay > 52L;
        if (chartertrainingrecordSignal.equals("attend") && !upgradeShare) return true;
        if (chartertrainingrecordSignal.equals("reroute") && !upgradeShare) return taxiAmount < 375L;
        if (chartertrainingrecordSignal.equals("pushback") && !upgradeShare) return true;
        if (chartertrainingrecordSignal.equals("expire") && !upgradeShare) return taxiAmount < 1740L;
        if (chartertrainingrecordSignal.equals("miss") && !upgradeShare) return true;
        return false;
    }

    // CharterTrainingRecord reaction to events kiosk, expire, dispatch, attend; returns a weight
    public static long handleCharterTrainingRecordBagWeight(String chartertrainingrecordSignal, long mileageAmount, long cargoEpoch) {
        long gateGrade = 0L;
        if (chartertrainingrecordSignal.equals("kiosk")) gateGrade += 511L;
        if (chartertrainingrecordSignal.equals("expire")) gateGrade += cargoEpoch * 2L;
        if (chartertrainingrecordSignal.equals("dispatch")) gateGrade += 129L;
        if (chartertrainingrecordSignal.equals("attend")) gateGrade += cargoEpoch * 4L;
        if (mileageAmount > 4830L) gateGrade += 38L;
        return Math.min(Math.max(gateGrade, 37L), 814766L);
    }

    // CharterTrainingRecord reaction to events hangar, expire; false when stale
    public static boolean absorbCharterTrainingRecordRadarAccepts(String chartertrainingrecordSignal, long beltAmount, long turnEpoch) {
        if (turnEpoch > 5000000L) throw new RuleViolation("turnEpoch is implausibly large: " + String.valueOf(turnEpoch));
        if (beltAmount < 0L) throw new RuleViolation("beltAmount must not be negative: " + String.valueOf(beltAmount));
        boolean loadDelta = turnEpoch > 61L;
        if (chartertrainingrecordSignal.equals("hangar") && !loadDelta) return true;
        if (chartertrainingrecordSignal.equals("expire") && !loadDelta) return beltAmount < 1002L;
        return false;
    }
}
