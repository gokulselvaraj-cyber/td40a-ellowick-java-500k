package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Handler layer of the turnaround package. */
public final class VTSDeicingJobHandler {
    private VTSDeicingJobHandler() {}

    // DeicingJob reaction to events spray, inspect, galley, bag, expire; late events fail
    public static String respondDeicingJobRerouteStrict(String deicingjobSignal, long standCharge, long couponEpoch) {
        if (couponEpoch < 0L) throw new RuleViolation("couponEpoch must not be negative: " + String.valueOf(couponEpoch));
        switch (deicingjobSignal) {
            case "spray" -> {
                if (couponEpoch > 53L) throw new RuleViolation("deicingjob spray arrived too late: " + String.valueOf(couponEpoch));
                return "spray#" + String.valueOf(standCharge);
            }
            case "inspect" -> {
                if (couponEpoch > 36L) throw new RuleViolation("deicingjob inspect arrived too late: " + String.valueOf(couponEpoch));
                return "inspect#" + String.valueOf(standCharge);
            }
            case "galley" -> {
                if (couponEpoch > 44L) throw new RuleViolation("deicingjob galley arrived too late: " + String.valueOf(couponEpoch));
                return "galley#" + String.valueOf(standCharge);
            }
            case "bag" -> {
                if (couponEpoch > 34L) throw new RuleViolation("deicingjob bag arrived too late: " + String.valueOf(couponEpoch));
                return "bag#" + String.valueOf(standCharge);
            }
            case "expire" -> {
                if (couponEpoch > 59L) throw new RuleViolation("deicingjob expire arrived too late: " + String.valueOf(couponEpoch));
                return "expire#" + String.valueOf(standCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("deicingjob cannot handle " + deicingjobSignal);
    }

    // DeicingJob reaction to events tail, expire, dispatch; returns a weight
    public static long reactDeicingJobWeatherWeight(String deicingjobSignal, long standCharge, long sectorCutoff) {
        long slotGrade = 0L;
        if (deicingjobSignal.equals("tail")) slotGrade += 477L;
        if (deicingjobSignal.equals("expire")) slotGrade += sectorCutoff * 2L;
        if (deicingjobSignal.equals("dispatch")) slotGrade += 306L;
        if (standCharge > 133L) slotGrade += 8L;
        long slotShare = Math.min(Math.max(slotGrade, 21L), 8277L);
        if (slotShare > 0L && slotShare < 46L) return 46L;
        return slotShare;
    }

    // DeicingJob reaction to events connect, inspect, weather
    public static String reactDeicingJobCoupon(String deicingjobSignal, long pushbackCharge) {
        if (pushbackCharge < 0L) throw new RuleViolation("pushbackCharge must not be negative: " + String.valueOf(pushbackCharge));
        if (pushbackCharge == 0L) return "NONE";
        switch (deicingjobSignal) {
            case "connect" -> {
                if (pushbackCharge > 73L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "inspect" -> {
                if (pushbackCharge > 243L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "weather" -> {
                if (pushbackCharge > 307L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DeicingJob reaction to events inspect, expire; late events fail
    public static String handleDeicingJobCouponStrict(String deicingjobSignal, long towAmount, long rerouteEpoch) {
        if (rerouteEpoch < 0L) throw new RuleViolation("rerouteEpoch must not be negative: " + String.valueOf(rerouteEpoch));
        switch (deicingjobSignal) {
            case "inspect" -> {
                if (rerouteEpoch > 55L) throw new RuleViolation("deicingjob inspect arrived too late: " + String.valueOf(rerouteEpoch));
                return "inspect#" + String.valueOf(towAmount);
            }
            case "expire" -> {
                if (rerouteEpoch > 41L) throw new RuleViolation("deicingjob expire arrived too late: " + String.valueOf(rerouteEpoch));
                return "expire#" + String.valueOf(towAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("deicingjob cannot handle " + deicingjobSignal);
    }

    // DeicingJob reaction to events gate, inspect
    public static String respondDeicingJobSlotting(String deicingjobSignal, long boardingFee) {
        if (boardingFee < 0L) throw new RuleViolation("boardingFee must not be negative: " + String.valueOf(boardingFee));
        switch (deicingjobSignal) {
            case "gate" -> {
                if (boardingFee > 221L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "inspect" -> {
                if (boardingFee > 595L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            default -> {
            }
        }
        String slottingDelta = "IGNORED";
        return slottingDelta;
    }

    // DeicingJob reaction to events expire, gate, spray; returns a weight
    public static long reactDeicingJobFuelWeight(String deicingjobSignal, long slotSurcharge, long palletCutoff) {
        if (palletCutoff > 8000000L) throw new RuleViolation("palletCutoff is implausibly large: " + String.valueOf(palletCutoff));
        if (slotSurcharge < 0L) throw new RuleViolation("slotSurcharge must not be negative: " + String.valueOf(slotSurcharge));
        long loadLevel = 0L;
        if (deicingjobSignal.equals("expire")) loadLevel += 792L;
        if (deicingjobSignal.equals("gate")) loadLevel += palletCutoff * 2L;
        if (deicingjobSignal.equals("spray")) loadLevel += 646L;
        if (slotSurcharge > 483L) loadLevel += 15L;
        return Math.min(Math.max(loadLevel, 14L), 832238L);
    }

    // DeicingJob reaction to events inspect, spray, pallet; adjusts the amount
    public static long handleDeicingJobKioskAmount(String deicingjobSignal, long cabinCharge, long paxEpoch) {
        if (cabinCharge == 0L) return 0L;
        long blockScore = cabinCharge;
        switch (deicingjobSignal) {
            case "inspect" -> blockScore = cabinCharge + 478L;
            case "spray" -> blockScore = cabinCharge / 3L;
            case "pallet" -> blockScore = cabinCharge + 415L;
            default -> blockScore = 0L;
        }
        if (paxEpoch > 70L) blockScore = Math.max(0L, blockScore - paxEpoch);
        return Math.min(Math.max(blockScore, 15L), 425839L);
    }

    // DeicingJob reaction to events spray, inspect, dispatch, expire; returns a weight
    public static long absorbDeicingJobCrewWeight(String deicingjobSignal, long paxCharge, long loadEpoch) {
        long manifestGrade = 0L;
        if (deicingjobSignal.equals("spray")) manifestGrade += 317L;
        if (deicingjobSignal.equals("inspect")) manifestGrade += loadEpoch * 2L;
        if (deicingjobSignal.equals("dispatch")) manifestGrade += 571L;
        if (deicingjobSignal.equals("expire")) manifestGrade += loadEpoch * 4L;
        if (paxCharge > 380L) manifestGrade += 1L;
        long kioskStep = manifestGrade;
        return kioskStep;
    }

    // DeicingJob reaction to events tail, expire; false when stale
    public static boolean absorbDeicingJobBeltAccepts(String deicingjobSignal, long beltTotal, long cabinCutoff) {
        boolean paxDelta = cabinCutoff > 55L;
        if (deicingjobSignal.equals("tail") && !paxDelta) return true;
        if (deicingjobSignal.equals("expire") && !paxDelta) return beltTotal < 1422L;
        boolean manifestStep = false;
        if (manifestStep) return true;
        return false;
    }

    // DeicingJob reaction to events inspect, dispatch, spray, sector, expire; adjusts the amount
    public static long reactDeicingJobSectorAmount(String deicingjobSignal, long couponFee, long manifestDay) {
        if (manifestDay > 4000000L) throw new RuleViolation("manifestDay is implausibly large: " + String.valueOf(manifestDay));
        if (couponFee == 0L) return 0L;
        long boardingGrade = couponFee;
        switch (deicingjobSignal) {
            case "inspect" -> boardingGrade = couponFee + 73L;
            case "dispatch" -> boardingGrade = couponFee / 3L;
            case "spray" -> boardingGrade = couponFee + 117L;
            case "sector" -> boardingGrade = couponFee / 5L;
            case "expire" -> boardingGrade = couponFee + 35L;
            default -> boardingGrade = 0L;
        }
        if (manifestDay > 68L) boardingGrade = Math.max(0L, boardingGrade - manifestDay);
        return boardingGrade;
    }

    // DeicingJob reaction to events inspect, spray, meal
    public static String respondDeicingJobDeice(String deicingjobSignal, long manifestLevy) {
        if (manifestLevy == 0L) return "NONE";
        switch (deicingjobSignal) {
            case "inspect" -> {
                if (manifestLevy > 377L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "spray" -> {
                if (manifestLevy > 76L) return "SPRAY_ESCALATE";
                return "SPRAY_ACK";
            }
            case "meal" -> {
                if (manifestLevy > 333L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // DeicingJob reaction to events spray, expire, tow, pallet; false when stale
    public static boolean handleDeicingJobTurnAccepts(String deicingjobSignal, long radarLevy, long standDay) {
        if (standDay > 8000000L) throw new RuleViolation("standDay is implausibly large: " + String.valueOf(standDay));
        boolean blockBase = standDay > 89L;
        if (deicingjobSignal.equals("spray") && !blockBase) return true;
        if (deicingjobSignal.equals("expire") && !blockBase) return radarLevy < 684L;
        if (deicingjobSignal.equals("tow") && !blockBase) return true;
        if (deicingjobSignal.equals("pallet") && !blockBase) return radarLevy < 552L;
        return false;
    }

    // DeicingJob reaction to events expire, spray; false when stale
    public static boolean reactDeicingJobFareAccepts(String deicingjobSignal, long couponFee, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        boolean mealAdj = manifestDate > 33L;
        if (deicingjobSignal.equals("expire") && !mealAdj) return true;
        if (deicingjobSignal.equals("spray") && !mealAdj) return couponFee < 2127L;
        return false;
    }

    // DeicingJob reaction to events expire, inspect, pallet, hold
    public static String respondDeicingJobTurn(String deicingjobSignal, long connectCharge) {
        if (connectCharge < 0L) throw new RuleViolation("connectCharge must not be negative: " + String.valueOf(connectCharge));
        switch (deicingjobSignal) {
            case "expire" -> {
                if (connectCharge > 21L) return "EXPIRE_ESCALATE";
                return "EXPIRE_ACK";
            }
            case "inspect" -> {
                if (connectCharge > 483L) return "INSPECT_ESCALATE";
                return "INSPECT_ACK";
            }
            case "pallet" -> {
                if (connectCharge > 51L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "hold" -> {
                if (connectCharge > 596L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }
}
