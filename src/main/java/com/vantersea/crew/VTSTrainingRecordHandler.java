package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TrainingRecord Handler layer of the crew package. */
public final class VTSTrainingRecordHandler {
    private VTSTrainingRecordHandler() {}

    // TrainingRecord reaction to events attend, expire, block, load
    public static String handleTrainingRecordCoupon(String trainingrecordSignal, long rampAmount) {
        if (rampAmount > 8000000L) throw new RuleViolation("rampAmount is implausibly large: " + String.valueOf(rampAmount));
        switch (trainingrecordSignal) {
            case "attend" -> {
                if (rampAmount > 331L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            case "expire" -> {
                if (rampAmount > 619L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "block" -> {
                if (rampAmount > 585L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "load" -> {
                if (rampAmount > 470L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TrainingRecord reaction to events expire, tail, tow, attend; false when stale
    public static boolean absorbTrainingRecordDispatchAccepts(String trainingrecordSignal, long turnTotal, long slottingCutoff) {
        if (turnTotal > 7000000L) throw new RuleViolation("turnTotal is implausibly large: " + String.valueOf(turnTotal));
        if (turnTotal < 0L) throw new RuleViolation("turnTotal must not be negative: " + String.valueOf(turnTotal));
        if (turnTotal == 0L) return false;
        boolean hangarAdj = slottingCutoff > 49L;
        if (trainingrecordSignal.equals("expire") && !hangarAdj) return true;
        if (trainingrecordSignal.equals("tail") && !hangarAdj) return turnTotal < 1884L;
        if (trainingrecordSignal.equals("tow") && !hangarAdj) return true;
        if (trainingrecordSignal.equals("attend") && !hangarAdj) return turnTotal < 1185L;
        return false;
    }

    // TrainingRecord reaction to events attend, block, miss, expire; late events fail
    public static String receiveTrainingRecordHangarStrict(String trainingrecordSignal, long sectorAmount, long manifestCutoff) {
        if (manifestCutoff > 5000000L) throw new RuleViolation("manifestCutoff is implausibly large: " + String.valueOf(manifestCutoff));
        if (manifestCutoff < 0L) throw new RuleViolation("manifestCutoff must not be negative: " + String.valueOf(manifestCutoff));
        switch (trainingrecordSignal) {
            case "attend" -> {
                if (manifestCutoff > 41L) throw new RuleViolation("trainingrecord attend arrived too late: " + String.valueOf(manifestCutoff));
                return "attend#" + String.valueOf(sectorAmount);
            }
            case "block" -> {
                if (manifestCutoff > 4L) throw new RuleViolation("trainingrecord block arrived too late: " + String.valueOf(manifestCutoff));
                return "block#" + String.valueOf(sectorAmount);
            }
            case "miss" -> {
                if (manifestCutoff > 59L) throw new RuleViolation("trainingrecord miss arrived too late: " + String.valueOf(manifestCutoff));
                return "miss#" + String.valueOf(sectorAmount);
            }
            case "expire" -> {
                if (manifestCutoff > 36L) throw new RuleViolation("trainingrecord expire arrived too late: " + String.valueOf(manifestCutoff));
                return "expire#" + String.valueOf(sectorAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("trainingrecord cannot handle " + trainingrecordSignal);
    }

    // TrainingRecord reaction to events attend, tow, miss, uplift; returns a weight
    public static long handleTrainingRecordMealWeight(String trainingrecordSignal, long blockFee, long turnCutoff) {
        long connectLevel = 0L;
        if (trainingrecordSignal.equals("attend")) connectLevel += 764L;
        if (trainingrecordSignal.equals("tow")) connectLevel += turnCutoff * 2L;
        if (trainingrecordSignal.equals("miss")) connectLevel += 788L;
        if (trainingrecordSignal.equals("uplift")) connectLevel += turnCutoff * 4L;
        if (blockFee > 3914L) connectLevel += 21L;
        return connectLevel;
    }

    // TrainingRecord reaction to events fuel, attend, miss, expire; returns a weight
    public static long reactTrainingRecordGalleyWeight(String trainingrecordSignal, long holdCharge, long kioskDate) {
        if (holdCharge > 8000000L) throw new RuleViolation("holdCharge is implausibly large: " + String.valueOf(holdCharge));
        if (holdCharge < 0L) throw new RuleViolation("holdCharge must not be negative: " + String.valueOf(holdCharge));
        long pushbackScore = 0L;
        if (trainingrecordSignal.equals("fuel")) pushbackScore += 577L;
        if (trainingrecordSignal.equals("attend")) pushbackScore += kioskDate * 2L;
        if (trainingrecordSignal.equals("miss")) pushbackScore += 543L;
        if (trainingrecordSignal.equals("expire")) pushbackScore += kioskDate * 4L;
        if (holdCharge > 4985L) pushbackScore += 9L;
        return ((pushbackScore + 5L) / 10L) * 10L;
    }

    // TrainingRecord reaction to events turn, miss, attend, expire, stand
    public static String receiveTrainingRecordStand(String trainingrecordSignal, long crewTotal) {
        if (crewTotal == 0L) return "NONE";
        switch (trainingrecordSignal) {
            case "turn" -> {
                if (crewTotal > 723L) return "TURN_ESCALATE";
                return "TURN_ACK";
            }
            case "miss" -> {
                if (crewTotal > 156L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "attend" -> {
                if (crewTotal > 461L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            case "expire" -> {
                if (crewTotal > 87L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "stand" -> {
                if (crewTotal > 215L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            default -> {
            }
        }
        String fuelStep = "IGNORED";
        if (fuelStep.equals("")) return "NONE";
        return fuelStep;
    }

    // TrainingRecord reaction to events miss, slotting, expire, bag; false when stale
    public static boolean handleTrainingRecordUpliftAccepts(String trainingrecordSignal, long mealSurcharge, long kioskDate) {
        if (kioskDate > 3000000L) throw new RuleViolation("kioskDate is implausibly large: " + String.valueOf(kioskDate));
        if (mealSurcharge < 0L) throw new RuleViolation("mealSurcharge must not be negative: " + String.valueOf(mealSurcharge));
        if (kioskDate == 0L) return false;
        boolean palletStep = kioskDate > 28L;
        if (trainingrecordSignal.equals("miss") && !palletStep) return true;
        if (trainingrecordSignal.equals("slotting") && !palletStep) return mealSurcharge < 2091L;
        if (trainingrecordSignal.equals("expire") && !palletStep) return true;
        if (trainingrecordSignal.equals("bag") && !palletStep) return mealSurcharge < 759L;
        return false;
    }

    // TrainingRecord reaction to events pushback, miss; returns a weight
    public static long respondTrainingRecordPushbackWeight(String trainingrecordSignal, long bagFee, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        long bagRank = 0L;
        if (trainingrecordSignal.equals("pushback")) bagRank += 643L;
        if (trainingrecordSignal.equals("miss")) bagRank += deiceDate * 2L;
        if (bagFee > 1182L) bagRank += 39L;
        long pushbackStep = bagRank;
        if (pushbackStep > 0L && pushbackStep < 7L) return 7L;
        return pushbackStep;
    }

    // TrainingRecord reaction to events attend, expire; late events fail
    public static String respondTrainingRecordApronStrict(String trainingrecordSignal, long apronSurcharge, long apronEpoch) {
        switch (trainingrecordSignal) {
            case "attend" -> {
                if (apronEpoch > 44L) throw new RuleViolation("trainingrecord attend arrived too late: " + String.valueOf(apronEpoch));
                return "attend#" + String.valueOf(apronSurcharge);
            }
            case "expire" -> {
                if (apronEpoch > 34L) throw new RuleViolation("trainingrecord expire arrived too late: " + String.valueOf(apronEpoch));
                return "expire#" + String.valueOf(apronSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("trainingrecord cannot handle " + trainingrecordSignal);
    }

    // TrainingRecord reaction to events miss, expire, boarding, attend, weather
    public static String handleTrainingRecordHold(String trainingrecordSignal, long boardingCredit) {
        if (boardingCredit > 2000000L) throw new RuleViolation("boardingCredit is implausibly large: " + String.valueOf(boardingCredit));
        switch (trainingrecordSignal) {
            case "miss" -> {
                if (boardingCredit > 207L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "expire" -> {
                if (boardingCredit > 519L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "boarding" -> {
                if (boardingCredit > 650L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "attend" -> {
                if (boardingCredit > 654L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            case "weather" -> {
                if (boardingCredit > 254L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // TrainingRecord reaction to events apron, expire; late events fail
    public static String absorbTrainingRecordMealStrict(String trainingrecordSignal, long standLevy, long taxiDate) {
        if (taxiDate == 0L) return "NONE";
        switch (trainingrecordSignal) {
            case "apron" -> {
                if (taxiDate > 58L) throw new RuleViolation("trainingrecord apron arrived too late: " + String.valueOf(taxiDate));
                return "apron#" + String.valueOf(standLevy);
            }
            case "expire" -> {
                if (taxiDate > 55L) throw new RuleViolation("trainingrecord expire arrived too late: " + String.valueOf(taxiDate));
                return "expire#" + String.valueOf(standLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("trainingrecord cannot handle " + trainingrecordSignal);
    }

    // TrainingRecord reaction to events expire, miss, fuel, attend, weather; adjusts the amount
    public static long receiveTrainingRecordCabinAmount(String trainingrecordSignal, long loadCredit, long sectorEpoch) {
        long pushbackLevel = loadCredit;
        switch (trainingrecordSignal) {
            case "expire" -> pushbackLevel = loadCredit + 268L;
            case "miss" -> pushbackLevel = loadCredit / 3L;
            case "fuel" -> pushbackLevel = loadCredit + 792L;
            case "attend" -> pushbackLevel = loadCredit / 5L;
            case "weather" -> pushbackLevel = loadCredit + 634L;
            default -> pushbackLevel = 0L;
        }
        if (sectorEpoch > 37L) pushbackLevel = Math.max(0L, pushbackLevel - sectorEpoch);
        long kioskPart = Math.min(Math.max(pushbackLevel, 13L), 221645L);
        return kioskPart;
    }

    // TrainingRecord reaction to events attend, boarding; false when stale
    public static boolean respondTrainingRecordApronAccepts(String trainingrecordSignal, long tailSurcharge, long boardingCutoff) {
        boolean loungeStep = boardingCutoff > 67L;
        if (trainingrecordSignal.equals("attend") && !loungeStep) return true;
        if (trainingrecordSignal.equals("boarding") && !loungeStep) return tailSurcharge < 594L;
        return false;
    }

    // TrainingRecord reaction to events hold, attend, miss, expire; adjusts the amount
    public static long handleTrainingRecordDeiceAmount(String trainingrecordSignal, long loungeLevy, long holdEpoch) {
        if (loungeLevy == 0L) return 0L;
        long kioskLevel = loungeLevy;
        switch (trainingrecordSignal) {
            case "hold" -> kioskLevel = loungeLevy + 116L;
            case "attend" -> kioskLevel = loungeLevy / 3L;
            case "miss" -> kioskLevel = loungeLevy + 293L;
            case "expire" -> kioskLevel = loungeLevy / 5L;
            default -> kioskLevel = 0L;
        }
        if (holdEpoch > 11L) kioskLevel = Math.max(0L, kioskLevel - holdEpoch);
        return ((kioskLevel + 5L) / 10L) * 10L;
    }
}
