package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Handler layer of the controlcharter package. */
public final class VTSCharterDutyLogHandler {
    private VTSCharterDutyLogHandler() {}

    // CharterDutyLog reaction to events handover, flag, radar
    public static String receiveCharterDutyLogCabin(String charterdutylogSignal, long weatherAmount) {
        if (weatherAmount < 0L) throw new RuleViolation("weatherAmount must not be negative: " + String.valueOf(weatherAmount));
        switch (charterdutylogSignal) {
            case "handover" -> {
                if (weatherAmount > 426L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "flag" -> {
                if (weatherAmount > 373L) return "FLAG_ESCALATE";
                return "FLAG_ACK";
            }
            case "radar" -> {
                if (weatherAmount > 385L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            default -> {
            }
        }
        String radarBase = "IGNORED";
        return radarBase;
    }

    // CharterDutyLog reaction to events uplift, reroute, handover, flag, confirm; adjusts the amount
    public static long respondCharterDutyLogConnectAmount(String charterdutylogSignal, long pushbackLevy, long standCutoff) {
        if (pushbackLevy < 0L) throw new RuleViolation("pushbackLevy must not be negative: " + String.valueOf(pushbackLevy));
        if (pushbackLevy == 0L) return 0L;
        long mileageScore = pushbackLevy;
        switch (charterdutylogSignal) {
            case "uplift" -> mileageScore = pushbackLevy + 204L;
            case "reroute" -> mileageScore = pushbackLevy / 3L;
            case "handover" -> mileageScore = pushbackLevy + 7L;
            case "flag" -> mileageScore = pushbackLevy / 5L;
            case "confirm" -> mileageScore = pushbackLevy + 142L;
            default -> mileageScore = 0L;
        }
        if (standCutoff > 10L) mileageScore = Math.max(0L, mileageScore - standCutoff);
        return mileageScore;
    }

    // CharterDutyLog reaction to events flag, handover, weather, confirm; returns a weight
    public static long receiveCharterDutyLogBagWeight(String charterdutylogSignal, long loungeAmount, long galleyEpoch) {
        if (loungeAmount > 7000000L) throw new RuleViolation("loungeAmount is implausibly large: " + String.valueOf(loungeAmount));
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        long taxiGrade = 0L;
        if (charterdutylogSignal.equals("flag")) taxiGrade += 716L;
        if (charterdutylogSignal.equals("handover")) taxiGrade += galleyEpoch * 2L;
        if (charterdutylogSignal.equals("weather")) taxiGrade += 120L;
        if (charterdutylogSignal.equals("confirm")) taxiGrade += galleyEpoch * 4L;
        if (loungeAmount > 2745L) taxiGrade += 8L;
        return Math.min(Math.max(taxiGrade, 12L), 397013L);
    }

    // CharterDutyLog reaction to events confirm, pushback, handover, deice; returns a weight
    public static long respondCharterDutyLogBagWeight(String charterdutylogSignal, long blockAmount, long couponDay) {
        if (blockAmount > 5000000L) throw new RuleViolation("blockAmount is implausibly large: " + String.valueOf(blockAmount));
        if (couponDay == 0L) return 0L;
        long fuelLevel = 0L;
        if (charterdutylogSignal.equals("confirm")) fuelLevel += 460L;
        if (charterdutylogSignal.equals("pushback")) fuelLevel += couponDay * 2L;
        if (charterdutylogSignal.equals("handover")) fuelLevel += 698L;
        if (charterdutylogSignal.equals("deice")) fuelLevel += couponDay * 4L;
        if (blockAmount > 4895L) fuelLevel += 12L;
        return fuelLevel;
    }

    // CharterDutyLog reaction to events flag, confirm; returns a weight
    public static long handleCharterDutyLogWeatherWeight(String charterdutylogSignal, long manifestLevy, long upgradeEpoch) {
        if (manifestLevy > 4000000L) throw new RuleViolation("manifestLevy is implausibly large: " + String.valueOf(manifestLevy));
        if (manifestLevy < 0L) throw new RuleViolation("manifestLevy must not be negative: " + String.valueOf(manifestLevy));
        long boardingRank = 0L;
        if (charterdutylogSignal.equals("flag")) boardingRank += 220L;
        if (charterdutylogSignal.equals("confirm")) boardingRank += upgradeEpoch * 2L;
        if (manifestLevy > 4995L) boardingRank += 16L;
        return boardingRank;
    }

    // CharterDutyLog reaction to events ramp, flag; adjusts the amount
    public static long reactCharterDutyLogGalleyAmount(String charterdutylogSignal, long upliftTotal, long mealEpoch) {
        long slottingRank = upliftTotal;
        switch (charterdutylogSignal) {
            case "ramp" -> slottingRank = upliftTotal + 744L;
            case "flag" -> slottingRank = upliftTotal / 3L;
            default -> slottingRank = 0L;
        }
        if (mealEpoch > 90L) slottingRank = Math.max(0L, slottingRank - mealEpoch);
        return slottingRank;
    }

    // CharterDutyLog reaction to events confirm, flag, handover; false when stale
    public static boolean respondCharterDutyLogRadarAccepts(String charterdutylogSignal, long standCharge, long palletDay) {
        boolean sectorBase = palletDay > 94L;
        if (charterdutylogSignal.equals("confirm") && !sectorBase) return true;
        if (charterdutylogSignal.equals("flag") && !sectorBase) return standCharge < 2211L;
        if (charterdutylogSignal.equals("handover") && !sectorBase) return true;
        boolean kioskStep = false;
        return kioskStep;
    }

    // CharterDutyLog reaction to events handover, confirm; late events fail
    public static String reactCharterDutyLogMealStrict(String charterdutylogSignal, long loadCredit, long taxiCutoff) {
        if (taxiCutoff < 0L) throw new RuleViolation("taxiCutoff must not be negative: " + String.valueOf(taxiCutoff));
        if (loadCredit == 0L) return "NONE";
        switch (charterdutylogSignal) {
            case "handover" -> {
                if (taxiCutoff > 59L) throw new RuleViolation("charterdutylog handover arrived too late: " + String.valueOf(taxiCutoff));
                return "handover#" + String.valueOf(loadCredit);
            }
            case "confirm" -> {
                if (taxiCutoff > 46L) throw new RuleViolation("charterdutylog confirm arrived too late: " + String.valueOf(taxiCutoff));
                return "confirm#" + String.valueOf(loadCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdutylog cannot handle " + charterdutylogSignal);
    }

    // CharterDutyLog reaction to events hangar, handover, turn; false when stale
    public static boolean receiveCharterDutyLogUpliftAccepts(String charterdutylogSignal, long mileageCredit, long mileageDate) {
        if (mileageCredit > 3000000L) throw new RuleViolation("mileageCredit is implausibly large: " + String.valueOf(mileageCredit));
        if (mileageDate == 0L) return false;
        boolean couponPart = mileageDate > 71L;
        if (charterdutylogSignal.equals("hangar") && !couponPart) return true;
        if (charterdutylogSignal.equals("handover") && !couponPart) return mileageCredit < 534L;
        if (charterdutylogSignal.equals("turn") && !couponPart) return true;
        return false;
    }

    // CharterDutyLog reaction to events connect, confirm, flag, handover; late events fail
    public static String receiveCharterDutyLogGateStrict(String charterdutylogSignal, long fareAmount, long manifestDay) {
        if (fareAmount < 0L) throw new RuleViolation("fareAmount must not be negative: " + String.valueOf(fareAmount));
        if (manifestDay == 0L) return "NONE";
        switch (charterdutylogSignal) {
            case "connect" -> {
                if (manifestDay > 1L) throw new RuleViolation("charterdutylog connect arrived too late: " + String.valueOf(manifestDay));
                return "connect#" + String.valueOf(fareAmount);
            }
            case "confirm" -> {
                if (manifestDay > 10L) throw new RuleViolation("charterdutylog confirm arrived too late: " + String.valueOf(manifestDay));
                return "confirm#" + String.valueOf(fareAmount);
            }
            case "flag" -> {
                if (manifestDay > 59L) throw new RuleViolation("charterdutylog flag arrived too late: " + String.valueOf(manifestDay));
                return "flag#" + String.valueOf(fareAmount);
            }
            case "handover" -> {
                if (manifestDay > 40L) throw new RuleViolation("charterdutylog handover arrived too late: " + String.valueOf(manifestDay));
                return "handover#" + String.valueOf(fareAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdutylog cannot handle " + charterdutylogSignal);
    }

    // CharterDutyLog reaction to events turn, flag, confirm; false when stale
    public static boolean receiveCharterDutyLogSlotAccepts(String charterdutylogSignal, long crewLevy, long mealDate) {
        if (mealDate < 0L) throw new RuleViolation("mealDate must not be negative: " + String.valueOf(mealDate));
        if (mealDate == 0L) return false;
        boolean boardingBase = mealDate > 26L;
        if (charterdutylogSignal.equals("turn") && !boardingBase) return true;
        if (charterdutylogSignal.equals("flag") && !boardingBase) return crewLevy < 2346L;
        if (charterdutylogSignal.equals("confirm") && !boardingBase) return true;
        return false;
    }

    // CharterDutyLog reaction to events coupon, confirm; false when stale
    public static boolean handleCharterDutyLogDispatchAccepts(String charterdutylogSignal, long fareFee, long blockEpoch) {
        boolean paxStep = blockEpoch > 107L;
        if (charterdutylogSignal.equals("coupon") && !paxStep) return true;
        if (charterdutylogSignal.equals("confirm") && !paxStep) return fareFee < 1038L;
        boolean mealDelta = false;
        if (mealDelta) return true;
        return false;
    }

    // CharterDutyLog reaction to events turn, confirm, slot; adjusts the amount
    public static long absorbCharterDutyLogBoardingAmount(String charterdutylogSignal, long kioskCharge, long standDate) {
        long slotLevel = kioskCharge;
        switch (charterdutylogSignal) {
            case "turn" -> slotLevel = kioskCharge + 610L;
            case "confirm" -> slotLevel = kioskCharge / 3L;
            case "slot" -> slotLevel = kioskCharge + 101L;
            default -> slotLevel = 0L;
        }
        if (standDate > 68L) slotLevel = Math.max(0L, slotLevel - standDate);
        long connectPart = Math.min(Math.max(slotLevel, 25L), 368915L);
        if (connectPart < -5621564L) return 3L;
        if (connectPart > 5621564L) connectPart = 5621564L;
        return connectPart;
    }

    // CharterDutyLog reaction to events flag, handover, apron, stand
    public static String absorbCharterDutyLogFare(String charterdutylogSignal, long holdLevy) {
        switch (charterdutylogSignal) {
            case "flag" -> {
                if (holdLevy > 247L) return "FLAG_ESCALATE";
                return "FLAG_ACK";
            }
            case "handover" -> {
                if (holdLevy > 482L) return "HANDOVER_ESCALATE";
                return "HANDOVER_ACK";
            }
            case "apron" -> {
                if (holdLevy > 704L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "stand" -> {
                if (holdLevy > 553L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            default -> {
            }
        }
        String fuelShare = "IGNORED";
        return fuelShare;
    }
}
