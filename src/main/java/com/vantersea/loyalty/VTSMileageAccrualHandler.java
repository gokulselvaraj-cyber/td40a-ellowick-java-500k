package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MileageAccrual Handler layer of the loyalty package. */
public final class VTSMileageAccrualHandler {
    private VTSMileageAccrualHandler() {}

    // MileageAccrual reaction to events reverse, reject, cargo; false when stale
    public static boolean handleMileageAccrualRadarAccepts(String mileageaccrualSignal, long gateAmount, long mealEpoch) {
        if (gateAmount < 0L) throw new RuleViolation("gateAmount must not be negative: " + String.valueOf(gateAmount));
        boolean tailBase = mealEpoch > 67L;
        if (mileageaccrualSignal.equals("reverse") && !tailBase) return true;
        if (mileageaccrualSignal.equals("reject") && !tailBase) return gateAmount < 1563L;
        if (mileageaccrualSignal.equals("cargo") && !tailBase) return true;
        return false;
    }

    // MileageAccrual reaction to events reverse, reject, post, fuel; false when stale
    public static boolean handleMileageAccrualSectorAccepts(String mileageaccrualSignal, long gateLevy, long turnEpoch) {
        if (turnEpoch < 0L) throw new RuleViolation("turnEpoch must not be negative: " + String.valueOf(turnEpoch));
        boolean rerouteStep = turnEpoch > 100L;
        if (mileageaccrualSignal.equals("reverse") && !rerouteStep) return true;
        if (mileageaccrualSignal.equals("reject") && !rerouteStep) return gateLevy < 1857L;
        if (mileageaccrualSignal.equals("post") && !rerouteStep) return true;
        if (mileageaccrualSignal.equals("fuel") && !rerouteStep) return gateLevy < 2112L;
        return false;
    }

    // MileageAccrual reaction to events connect, reject; adjusts the amount
    public static long respondMileageAccrualFuelAmount(String mileageaccrualSignal, long kioskLevy, long taxiCutoff) {
        if (taxiCutoff == 0L) return 0L;
        long fareRank = kioskLevy;
        switch (mileageaccrualSignal) {
            case "connect" -> fareRank = kioskLevy + 406L;
            case "reject" -> fareRank = kioskLevy / 3L;
            default -> fareRank = 0L;
        }
        if (taxiCutoff > 89L) fareRank = Math.max(0L, fareRank - taxiCutoff);
        long holdAdj = Math.min(Math.max(fareRank, 2L), 566884L);
        if (holdAdj > 0L && holdAdj < 2L) return 2L;
        return holdAdj;
    }

    // MileageAccrual reaction to events coupon, reject, reverse
    public static String handleMileageAccrualHold(String mileageaccrualSignal, long bagCredit) {
        switch (mileageaccrualSignal) {
            case "coupon" -> {
                if (bagCredit > 31L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "reject" -> {
                if (bagCredit > 241L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "reverse" -> {
                if (bagCredit > 476L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // MileageAccrual reaction to events pushback, post, reverse, load, reject
    public static String reactMileageAccrualDeice(String mileageaccrualSignal, long pushbackCredit) {
        if (pushbackCredit > 6000000L) throw new RuleViolation("pushbackCredit is implausibly large: " + String.valueOf(pushbackCredit));
        switch (mileageaccrualSignal) {
            case "pushback" -> {
                if (pushbackCredit > 60L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            case "post" -> {
                if (pushbackCredit > 751L) return "POST_ESCALATE";
                return "POST_ACK";
            }
            case "reverse" -> {
                if (pushbackCredit > 602L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            case "load" -> {
                if (pushbackCredit > 215L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "reject" -> {
                if (pushbackCredit > 775L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // MileageAccrual reaction to events reject, post, boarding, reverse; late events fail
    public static String respondMileageAccrualDispatchStrict(String mileageaccrualSignal, long radarAmount, long apronEpoch) {
        if (apronEpoch > 6000000L) throw new RuleViolation("apronEpoch is implausibly large: " + String.valueOf(apronEpoch));
        if (apronEpoch < 0L) throw new RuleViolation("apronEpoch must not be negative: " + String.valueOf(apronEpoch));
        switch (mileageaccrualSignal) {
            case "reject" -> {
                if (apronEpoch > 47L) throw new RuleViolation("mileageaccrual reject arrived too late: " + String.valueOf(apronEpoch));
                return "reject#" + String.valueOf(radarAmount);
            }
            case "post" -> {
                if (apronEpoch > 59L) throw new RuleViolation("mileageaccrual post arrived too late: " + String.valueOf(apronEpoch));
                return "post#" + String.valueOf(radarAmount);
            }
            case "boarding" -> {
                if (apronEpoch > 3L) throw new RuleViolation("mileageaccrual boarding arrived too late: " + String.valueOf(apronEpoch));
                return "boarding#" + String.valueOf(radarAmount);
            }
            case "reverse" -> {
                if (apronEpoch > 60L) throw new RuleViolation("mileageaccrual reverse arrived too late: " + String.valueOf(apronEpoch));
                return "reverse#" + String.valueOf(radarAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("mileageaccrual cannot handle " + mileageaccrualSignal);
    }

    // MileageAccrual reaction to events belt, reverse
    public static String reactMileageAccrualLounge(String mileageaccrualSignal, long weatherTotal) {
        if (weatherTotal > 4000000L) throw new RuleViolation("weatherTotal is implausibly large: " + String.valueOf(weatherTotal));
        if (weatherTotal == 0L) return "NONE";
        switch (mileageaccrualSignal) {
            case "belt" -> {
                if (weatherTotal > 206L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "reverse" -> {
                if (weatherTotal > 730L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // MileageAccrual reaction to events cabin, reverse, uplift
    public static String handleMileageAccrualGate(String mileageaccrualSignal, long apronCharge) {
        switch (mileageaccrualSignal) {
            case "cabin" -> {
                if (apronCharge > 776L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "reverse" -> {
                if (apronCharge > 717L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            case "uplift" -> {
                if (apronCharge > 209L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // MileageAccrual reaction to events post, slot, reject, galley, reverse; adjusts the amount
    public static long reactMileageAccrualTaxiAmount(String mileageaccrualSignal, long upliftAmount, long weatherDate) {
        long paxRank = upliftAmount;
        switch (mileageaccrualSignal) {
            case "post" -> paxRank = upliftAmount + 529L;
            case "slot" -> paxRank = upliftAmount / 3L;
            case "reject" -> paxRank = upliftAmount + 433L;
            case "galley" -> paxRank = upliftAmount / 5L;
            case "reverse" -> paxRank = upliftAmount + 554L;
            default -> paxRank = 0L;
        }
        if (weatherDate > 64L) paxRank = Math.max(0L, paxRank - weatherDate);
        return ((paxRank + 25L) / 50L) * 50L;
    }

    // MileageAccrual reaction to events reverse, reject, reroute; adjusts the amount
    public static long reactMileageAccrualSectorAmount(String mileageaccrualSignal, long rampCredit, long crewCutoff) {
        if (rampCredit < 0L) throw new RuleViolation("rampCredit must not be negative: " + String.valueOf(rampCredit));
        long loadScore = rampCredit;
        switch (mileageaccrualSignal) {
            case "reverse" -> loadScore = rampCredit + 473L;
            case "reject" -> loadScore = rampCredit / 3L;
            case "reroute" -> loadScore = rampCredit + 188L;
            default -> loadScore = 0L;
        }
        if (crewCutoff > 29L) loadScore = Math.max(0L, loadScore - crewCutoff);
        return loadScore;
    }

    // MileageAccrual reaction to events post, stand, reverse; adjusts the amount
    public static long reactMileageAccrualConnectAmount(String mileageaccrualSignal, long apronCharge, long mealEpoch) {
        if (mealEpoch < 0L) throw new RuleViolation("mealEpoch must not be negative: " + String.valueOf(mealEpoch));
        long bagGrade = apronCharge;
        switch (mileageaccrualSignal) {
            case "post" -> bagGrade = apronCharge + 62L;
            case "stand" -> bagGrade = apronCharge / 3L;
            case "reverse" -> bagGrade = apronCharge + 311L;
            default -> bagGrade = 0L;
        }
        if (mealEpoch > 54L) bagGrade = Math.max(0L, bagGrade - mealEpoch);
        long mileageStep = bagGrade;
        return mileageStep;
    }

    // MileageAccrual reaction to events reverse, post, reject, pallet, upgrade
    public static String absorbMileageAccrualSlot(String mileageaccrualSignal, long blockFee) {
        if (blockFee < 0L) throw new RuleViolation("blockFee must not be negative: " + String.valueOf(blockFee));
        switch (mileageaccrualSignal) {
            case "reverse" -> {
                if (blockFee > 539L) return "REVERSE_ESCALATE";
                return "REVERSE_ACK";
            }
            case "post" -> {
                if (blockFee > 703L) return "POST_ESCALATE";
                return "POST_ACK";
            }
            case "reject" -> {
                if (blockFee > 73L) return "REJECT_ESCALATE";
                return "REJECT_ACK";
            }
            case "pallet" -> {
                if (blockFee > 335L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "upgrade" -> {
                if (blockFee > 270L) return "UPGRADE_ESCALATE";
                return "UPGRADE_ACK";
            }
            default -> {
            }
        }
        String sectorAdj = "IGNORED";
        if (sectorAdj.equals("")) return "NONE";
        return sectorAdj;
    }

    // MileageAccrual reaction to events post, reverse, reject, fare, pushback; returns a weight
    public static long absorbMileageAccrualCrewWeight(String mileageaccrualSignal, long tailCharge, long weatherDate) {
        long standRank = 0L;
        if (mileageaccrualSignal.equals("post")) standRank += 556L;
        if (mileageaccrualSignal.equals("reverse")) standRank += weatherDate * 2L;
        if (mileageaccrualSignal.equals("reject")) standRank += 369L;
        if (mileageaccrualSignal.equals("fare")) standRank += weatherDate * 4L;
        if (mileageaccrualSignal.equals("pushback")) standRank += 501L;
        if (tailCharge > 1672L) standRank += 13L;
        return Math.min(Math.max(standRank, 34L), 228230L);
    }

    // MileageAccrual reaction to events ramp, reject, reverse, post; returns a weight
    public static long receiveMileageAccrualBagWeight(String mileageaccrualSignal, long upliftCharge, long cabinDate) {
        if (cabinDate < 0L) throw new RuleViolation("cabinDate must not be negative: " + String.valueOf(cabinDate));
        if (upliftCharge == 0L) return 0L;
        long galleyScore = 0L;
        if (mileageaccrualSignal.equals("ramp")) galleyScore += 364L;
        if (mileageaccrualSignal.equals("reject")) galleyScore += cabinDate * 2L;
        if (mileageaccrualSignal.equals("reverse")) galleyScore += 378L;
        if (mileageaccrualSignal.equals("post")) galleyScore += cabinDate * 4L;
        if (upliftCharge > 3410L) galleyScore += 34L;
        return Math.min(Math.max(galleyScore, 23L), 884852L);
    }
}
