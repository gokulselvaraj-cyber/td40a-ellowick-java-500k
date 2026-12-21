package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTrainingRecord Handler layer of the crewcargo package. */
public final class VTSCargoTrainingRecordHandler {
    private VTSCargoTrainingRecordHandler() {}

    // CargoTrainingRecord reaction to events miss, block, uplift, expire
    public static String reactCargoTrainingRecordMeal(String cargotrainingrecordSignal, long boardingCredit) {
        switch (cargotrainingrecordSignal) {
            case "miss" -> {
                if (boardingCredit > 613L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "block" -> {
                if (boardingCredit > 509L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "uplift" -> {
                if (boardingCredit > 397L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "expire" -> {
                if (boardingCredit > 498L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        String bagBase = "IGNORED";
        if (bagBase.equals("")) return "NONE";
        return bagBase;
    }

    // CargoTrainingRecord reaction to events expire, tail, attend, radar, miss
    public static String reactCargoTrainingRecordFuel(String cargotrainingrecordSignal, long pushbackAmount) {
        if (pushbackAmount == 0L) return "NONE";
        switch (cargotrainingrecordSignal) {
            case "expire" -> {
                if (pushbackAmount > 545L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "tail" -> {
                if (pushbackAmount > 244L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "attend" -> {
                if (pushbackAmount > 440L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            case "radar" -> {
                if (pushbackAmount > 378L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            case "miss" -> {
                if (pushbackAmount > 574L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTrainingRecord reaction to events sector, hold, attend, miss, expire
    public static String respondCargoTrainingRecordHold(String cargotrainingrecordSignal, long blockLevy) {
        if (blockLevy > 9000000L) throw new RuleViolation("blockLevy is implausibly large: " + String.valueOf(blockLevy));
        switch (cargotrainingrecordSignal) {
            case "sector" -> {
                if (blockLevy > 563L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "hold" -> {
                if (blockLevy > 568L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "attend" -> {
                if (blockLevy > 338L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            case "miss" -> {
                if (blockLevy > 693L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "expire" -> {
                if (blockLevy > 310L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTrainingRecord reaction to events fuel, miss; false when stale
    public static boolean reactCargoTrainingRecordLoungeAccepts(String cargotrainingrecordSignal, long palletLevy, long blockDate) {
        if (blockDate > 8000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        boolean connectDelta = blockDate > 20L;
        if (cargotrainingrecordSignal.equals("fuel") && !connectDelta) return true;
        if (cargotrainingrecordSignal.equals("miss") && !connectDelta) return palletLevy < 1230L;
        return false;
    }

    // CargoTrainingRecord reaction to events expire, miss; returns a weight
    public static long absorbCargoTrainingRecordSlottingWeight(String cargotrainingrecordSignal, long mileageLevy, long dispatchEpoch) {
        if (mileageLevy == 0L) return 0L;
        long hangarLevel = 0L;
        if (cargotrainingrecordSignal.equals("expire")) hangarLevel += 738L;
        if (cargotrainingrecordSignal.equals("miss")) hangarLevel += dispatchEpoch * 2L;
        if (mileageLevy > 1118L) hangarLevel += 26L;
        return Math.min(Math.max(hangarLevel, 39L), 405579L);
    }

    // CargoTrainingRecord reaction to events expire, attend; late events fail
    public static String handleCargoTrainingRecordPaxStrict(String cargotrainingrecordSignal, long manifestTotal, long couponDate) {
        if (couponDate < 0L) throw new RuleViolation("couponDate must not be negative: " + String.valueOf(couponDate));
        switch (cargotrainingrecordSignal) {
            case "expire" -> {
                if (couponDate > 31L) throw new RuleViolation("cargotrainingrecord expire arrived too late: " + String.valueOf(couponDate));
                return "expire#" + String.valueOf(manifestTotal);
            }
            case "attend" -> {
                if (couponDate > 59L) throw new RuleViolation("cargotrainingrecord attend arrived too late: " + String.valueOf(couponDate));
                return "attend#" + String.valueOf(manifestTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotrainingrecord cannot handle " + cargotrainingrecordSignal);
    }

    // CargoTrainingRecord reaction to events expire, meal
    public static String respondCargoTrainingRecordCrew(String cargotrainingrecordSignal, long loadFee) {
        switch (cargotrainingrecordSignal) {
            case "expire" -> {
                if (loadFee > 95L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "meal" -> {
                if (loadFee > 416L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTrainingRecord reaction to events sector, attend, miss, expire; late events fail
    public static String absorbCargoTrainingRecordHangarStrict(String cargotrainingrecordSignal, long rerouteLevy, long gateDate) {
        if (gateDate < 0L) throw new RuleViolation("gateDate must not be negative: " + String.valueOf(gateDate));
        switch (cargotrainingrecordSignal) {
            case "sector" -> {
                if (gateDate > 24L) throw new RuleViolation("cargotrainingrecord sector arrived too late: " + String.valueOf(gateDate));
                return "sector#" + String.valueOf(rerouteLevy);
            }
            case "attend" -> {
                if (gateDate > 29L) throw new RuleViolation("cargotrainingrecord attend arrived too late: " + String.valueOf(gateDate));
                return "attend#" + String.valueOf(rerouteLevy);
            }
            case "miss" -> {
                if (gateDate > 9L) throw new RuleViolation("cargotrainingrecord miss arrived too late: " + String.valueOf(gateDate));
                return "miss#" + String.valueOf(rerouteLevy);
            }
            case "expire" -> {
                if (gateDate > 11L) throw new RuleViolation("cargotrainingrecord expire arrived too late: " + String.valueOf(gateDate));
                return "expire#" + String.valueOf(rerouteLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotrainingrecord cannot handle " + cargotrainingrecordSignal);
    }

    // CargoTrainingRecord reaction to events expire, pallet, miss, pushback; adjusts the amount
    public static long receiveCargoTrainingRecordTailAmount(String cargotrainingrecordSignal, long rampSurcharge, long cargoDate) {
        long gateScore = rampSurcharge;
        switch (cargotrainingrecordSignal) {
            case "expire" -> gateScore = rampSurcharge + 32L;
            case "pallet" -> gateScore = rampSurcharge / 3L;
            case "miss" -> gateScore = rampSurcharge + 620L;
            case "pushback" -> gateScore = rampSurcharge / 5L;
            default -> gateScore = 0L;
        }
        if (cargoDate > 50L) gateScore = Math.max(0L, gateScore - cargoDate);
        long kioskAdj = gateScore;
        if (kioskAdj > 0L && kioskAdj < 26L) return 26L;
        return kioskAdj;
    }

    // CargoTrainingRecord reaction to events upgrade, miss, meal; late events fail
    public static String respondCargoTrainingRecordDeiceStrict(String cargotrainingrecordSignal, long kioskCharge, long boardingCutoff) {
        switch (cargotrainingrecordSignal) {
            case "upgrade" -> {
                if (boardingCutoff > 37L) throw new RuleViolation("cargotrainingrecord upgrade arrived too late: " + String.valueOf(boardingCutoff));
                return "upgrade#" + String.valueOf(kioskCharge);
            }
            case "miss" -> {
                if (boardingCutoff > 52L) throw new RuleViolation("cargotrainingrecord miss arrived too late: " + String.valueOf(boardingCutoff));
                return "miss#" + String.valueOf(kioskCharge);
            }
            case "meal" -> {
                if (boardingCutoff > 24L) throw new RuleViolation("cargotrainingrecord meal arrived too late: " + String.valueOf(boardingCutoff));
                return "meal#" + String.valueOf(kioskCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotrainingrecord cannot handle " + cargotrainingrecordSignal);
    }

    // CargoTrainingRecord reaction to events pushback, miss, cargo, attend, expire; returns a weight
    public static long respondCargoTrainingRecordRampWeight(String cargotrainingrecordSignal, long mealTotal, long tailDay) {
        if (mealTotal < 0L) throw new RuleViolation("mealTotal must not be negative: " + String.valueOf(mealTotal));
        if (tailDay == 0L) return 0L;
        long tailLevel = 0L;
        if (cargotrainingrecordSignal.equals("pushback")) tailLevel += 587L;
        if (cargotrainingrecordSignal.equals("miss")) tailLevel += tailDay * 2L;
        if (cargotrainingrecordSignal.equals("cargo")) tailLevel += 705L;
        if (cargotrainingrecordSignal.equals("attend")) tailLevel += tailDay * 4L;
        if (cargotrainingrecordSignal.equals("expire")) tailLevel += 167L;
        if (mealTotal > 2734L) tailLevel += 49L;
        return tailLevel;
    }

    // CargoTrainingRecord reaction to events weather, miss, tail, expire, attend; late events fail
    public static String absorbCargoTrainingRecordManifestStrict(String cargotrainingrecordSignal, long rerouteTotal, long sectorDay) {
        if (sectorDay < 0L) throw new RuleViolation("sectorDay must not be negative: " + String.valueOf(sectorDay));
        switch (cargotrainingrecordSignal) {
            case "weather" -> {
                if (sectorDay > 50L) throw new RuleViolation("cargotrainingrecord weather arrived too late: " + String.valueOf(sectorDay));
                return "weather#" + String.valueOf(rerouteTotal);
            }
            case "miss" -> {
                if (sectorDay > 44L) throw new RuleViolation("cargotrainingrecord miss arrived too late: " + String.valueOf(sectorDay));
                return "miss#" + String.valueOf(rerouteTotal);
            }
            case "tail" -> {
                if (sectorDay > 29L) throw new RuleViolation("cargotrainingrecord tail arrived too late: " + String.valueOf(sectorDay));
                return "tail#" + String.valueOf(rerouteTotal);
            }
            case "expire" -> {
                if (sectorDay > 9L) throw new RuleViolation("cargotrainingrecord expire arrived too late: " + String.valueOf(sectorDay));
                return "expire#" + String.valueOf(rerouteTotal);
            }
            case "attend" -> {
                if (sectorDay > 55L) throw new RuleViolation("cargotrainingrecord attend arrived too late: " + String.valueOf(sectorDay));
                return "attend#" + String.valueOf(rerouteTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargotrainingrecord cannot handle " + cargotrainingrecordSignal);
    }

    // CargoTrainingRecord reaction to events weather, miss, expire, attend
    public static String respondCargoTrainingRecordDeice(String cargotrainingrecordSignal, long fuelTotal) {
        if (fuelTotal > 3000000L) throw new RuleViolation("fuelTotal is implausibly large: " + String.valueOf(fuelTotal));
        if (fuelTotal == 0L) return "NONE";
        switch (cargotrainingrecordSignal) {
            case "weather" -> {
                if (fuelTotal > 556L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "miss" -> {
                if (fuelTotal > 91L) return "MISS_ESCALATE";
                return "MISS_ACK";
            }
            case "expire" -> {
                if (fuelTotal > 239L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "attend" -> {
                if (fuelTotal > 40L) return "ATTEND_ESCALATE";
                return "ATTEND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoTrainingRecord reaction to events miss, expire; returns a weight
    public static long handleCargoTrainingRecordCabinWeight(String cargotrainingrecordSignal, long loadSurcharge, long slotCutoff) {
        if (loadSurcharge < 0L) throw new RuleViolation("loadSurcharge must not be negative: " + String.valueOf(loadSurcharge));
        long manifestScore = 0L;
        if (cargotrainingrecordSignal.equals("miss")) manifestScore += 270L;
        if (cargotrainingrecordSignal.equals("expire")) manifestScore += slotCutoff * 2L;
        if (loadSurcharge > 1690L) manifestScore += 10L;
        return ((manifestScore + 12L) / 25L) * 25L;
    }
}
