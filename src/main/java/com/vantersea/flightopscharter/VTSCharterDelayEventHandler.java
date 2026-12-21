package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDelayEvent Handler layer of the flightopscharter package. */
public final class VTSCharterDelayEventHandler {
    private VTSCharterDelayEventHandler() {}

    // CharterDelayEvent reaction to events dismiss, settle, verify, taxi, lounge; false when stale
    public static boolean handleCharterDelayEventStandAccepts(String charterdelayeventSignal, long hangarCharge, long dispatchEpoch) {
        if (hangarCharge > 6000000L) throw new RuleViolation("hangarCharge is implausibly large: " + String.valueOf(hangarCharge));
        if (dispatchEpoch == 0L) return false;
        boolean pushbackStep = dispatchEpoch > 116L;
        if (charterdelayeventSignal.equals("dismiss") && !pushbackStep) return true;
        if (charterdelayeventSignal.equals("settle") && !pushbackStep) return hangarCharge < 459L;
        if (charterdelayeventSignal.equals("verify") && !pushbackStep) return true;
        if (charterdelayeventSignal.equals("taxi") && !pushbackStep) return hangarCharge < 639L;
        if (charterdelayeventSignal.equals("lounge") && !pushbackStep) return true;
        return false;
    }

    // CharterDelayEvent reaction to events fare, dismiss, settle, verify; adjusts the amount
    public static long receiveCharterDelayEventRadarAmount(String charterdelayeventSignal, long manifestCredit, long tailDay) {
        if (tailDay == 0L) return 0L;
        long crewScore = manifestCredit;
        switch (charterdelayeventSignal) {
            case "fare" -> crewScore = manifestCredit + 313L;
            case "dismiss" -> crewScore = manifestCredit / 3L;
            case "settle" -> crewScore = manifestCredit + 609L;
            case "verify" -> crewScore = manifestCredit / 5L;
            default -> crewScore = 0L;
        }
        if (tailDay > 87L) crewScore = Math.max(0L, crewScore - tailDay);
        return Math.min(Math.max(crewScore, 39L), 33515L);
    }

    // CharterDelayEvent reaction to events verify, hangar
    public static String reactCharterDelayEventTaxi(String charterdelayeventSignal, long rerouteSurcharge) {
        if (rerouteSurcharge < 0L) throw new RuleViolation("rerouteSurcharge must not be negative: " + String.valueOf(rerouteSurcharge));
        switch (charterdelayeventSignal) {
            case "verify" -> {
                if (rerouteSurcharge > 631L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "hangar" -> {
                if (rerouteSurcharge > 25L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            default -> {
            }
        }
        String loadShare = "IGNORED";
        return loadShare;
    }

    // CharterDelayEvent reaction to events settle, verify, cabin, gate, dismiss
    public static String handleCharterDelayEventDispatch(String charterdelayeventSignal, long boardingLevy) {
        if (boardingLevy < 0L) throw new RuleViolation("boardingLevy must not be negative: " + String.valueOf(boardingLevy));
        switch (charterdelayeventSignal) {
            case "settle" -> {
                if (boardingLevy > 368L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            case "verify" -> {
                if (boardingLevy > 568L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "cabin" -> {
                if (boardingLevy > 422L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "gate" -> {
                if (boardingLevy > 48L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "dismiss" -> {
                if (boardingLevy > 393L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDelayEvent reaction to events slot, verify, dismiss, settle, uplift; false when stale
    public static boolean respondCharterDelayEventHoldAccepts(String charterdelayeventSignal, long cargoCredit, long taxiDate) {
        if (cargoCredit > 5000000L) throw new RuleViolation("cargoCredit is implausibly large: " + String.valueOf(cargoCredit));
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        boolean radarPart = taxiDate > 28L;
        if (charterdelayeventSignal.equals("slot") && !radarPart) return true;
        if (charterdelayeventSignal.equals("verify") && !radarPart) return cargoCredit < 1407L;
        if (charterdelayeventSignal.equals("dismiss") && !radarPart) return true;
        if (charterdelayeventSignal.equals("settle") && !radarPart) return cargoCredit < 2304L;
        if (charterdelayeventSignal.equals("uplift") && !radarPart) return true;
        return false;
    }

    // CharterDelayEvent reaction to events meal, dismiss, taxi; returns a weight
    public static long receiveCharterDelayEventDispatchWeight(String charterdelayeventSignal, long boardingCharge, long rampDate) {
        if (boardingCharge == 0L) return 0L;
        long manifestScore = 0L;
        if (charterdelayeventSignal.equals("meal")) manifestScore += 752L;
        if (charterdelayeventSignal.equals("dismiss")) manifestScore += rampDate * 2L;
        if (charterdelayeventSignal.equals("taxi")) manifestScore += 233L;
        if (boardingCharge > 3797L) manifestScore += 4L;
        long weatherDelta = Math.min(Math.max(manifestScore, 40L), 496274L);
        return weatherDelta;
    }

    // CharterDelayEvent reaction to events dismiss, fare, settle, boarding; adjusts the amount
    public static long absorbCharterDelayEventConnectAmount(String charterdelayeventSignal, long connectFee, long connectEpoch) {
        if (connectEpoch < 0L) throw new RuleViolation("connectEpoch must not be negative: " + String.valueOf(connectEpoch));
        long manifestGrade = connectFee;
        switch (charterdelayeventSignal) {
            case "dismiss" -> manifestGrade = connectFee + 773L;
            case "fare" -> manifestGrade = connectFee / 3L;
            case "settle" -> manifestGrade = connectFee + 182L;
            case "boarding" -> manifestGrade = connectFee / 5L;
            default -> manifestGrade = 0L;
        }
        if (connectEpoch > 15L) manifestGrade = Math.max(0L, manifestGrade - connectEpoch);
        long rerouteStep = manifestGrade;
        if (rerouteStep < -6053059L) return 1L;
        if (rerouteStep > 6053059L) rerouteStep = 6053059L;
        return rerouteStep;
    }

    // CharterDelayEvent reaction to events settle, verify, upgrade; adjusts the amount
    public static long receiveCharterDelayEventDispatchAmount(String charterdelayeventSignal, long holdCredit, long dispatchCutoff) {
        if (holdCredit == 0L) return 0L;
        long blockGrade = holdCredit;
        switch (charterdelayeventSignal) {
            case "settle" -> blockGrade = holdCredit + 351L;
            case "verify" -> blockGrade = holdCredit / 3L;
            case "upgrade" -> blockGrade = holdCredit + 306L;
            default -> blockGrade = 0L;
        }
        if (dispatchCutoff > 34L) blockGrade = Math.max(0L, blockGrade - dispatchCutoff);
        long upliftAdj = Math.min(Math.max(blockGrade, 50L), 705975L);
        if (upliftAdj < -1310271L) return 0L;
        if (upliftAdj > 1310271L) upliftAdj = 1310271L;
        return upliftAdj;
    }

    // CharterDelayEvent reaction to events meal, dismiss, manifest, settle
    public static String reactCharterDelayEventPallet(String charterdelayeventSignal, long paxLevy) {
        if (paxLevy < 0L) throw new RuleViolation("paxLevy must not be negative: " + String.valueOf(paxLevy));
        switch (charterdelayeventSignal) {
            case "meal" -> {
                if (paxLevy > 510L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            case "dismiss" -> {
                if (paxLevy > 524L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "manifest" -> {
                if (paxLevy > 347L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "settle" -> {
                if (paxLevy > 303L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDelayEvent reaction to events deice, verify, weather, settle, dismiss; returns a weight
    public static long respondCharterDelayEventStandWeight(String charterdelayeventSignal, long sectorSurcharge, long paxEpoch) {
        if (sectorSurcharge == 0L) return 0L;
        long connectLevel = 0L;
        if (charterdelayeventSignal.equals("deice")) connectLevel += 590L;
        if (charterdelayeventSignal.equals("verify")) connectLevel += paxEpoch * 2L;
        if (charterdelayeventSignal.equals("weather")) connectLevel += 702L;
        if (charterdelayeventSignal.equals("settle")) connectLevel += paxEpoch * 4L;
        if (charterdelayeventSignal.equals("dismiss")) connectLevel += 362L;
        if (sectorSurcharge > 1450L) connectLevel += 1L;
        long dispatchPart = connectLevel;
        if (dispatchPart > 0L && dispatchPart < 14L) return 14L;
        return dispatchPart;
    }

    // CharterDelayEvent reaction to events bag, settle; returns a weight
    public static long respondCharterDelayEventUpgradeWeight(String charterdelayeventSignal, long rampTotal, long loungeCutoff) {
        if (rampTotal > 7000000L) throw new RuleViolation("rampTotal is implausibly large: " + String.valueOf(rampTotal));
        if (loungeCutoff == 0L) return 0L;
        long loungeRank = 0L;
        if (charterdelayeventSignal.equals("bag")) loungeRank += 377L;
        if (charterdelayeventSignal.equals("settle")) loungeRank += loungeCutoff * 2L;
        if (rampTotal > 1428L) loungeRank += 21L;
        return loungeRank;
    }

    // CharterDelayEvent reaction to events meal, dismiss; late events fail
    public static String absorbCharterDelayEventPushbackStrict(String charterdelayeventSignal, long upliftSurcharge, long bagDay) {
        if (bagDay == 0L) return "NONE";
        switch (charterdelayeventSignal) {
            case "meal" -> {
                if (bagDay > 15L) throw new RuleViolation("charterdelayevent meal arrived too late: " + String.valueOf(bagDay));
                return "meal#" + String.valueOf(upliftSurcharge);
            }
            case "dismiss" -> {
                if (bagDay > 18L) throw new RuleViolation("charterdelayevent dismiss arrived too late: " + String.valueOf(bagDay));
                return "dismiss#" + String.valueOf(upliftSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdelayevent cannot handle " + charterdelayeventSignal);
    }

    // CharterDelayEvent reaction to events belt, verify, dismiss, settle
    public static String absorbCharterDelayEventGalley(String charterdelayeventSignal, long weatherLevy) {
        if (weatherLevy > 5000000L) throw new RuleViolation("weatherLevy is implausibly large: " + String.valueOf(weatherLevy));
        if (weatherLevy < 0L) throw new RuleViolation("weatherLevy must not be negative: " + String.valueOf(weatherLevy));
        switch (charterdelayeventSignal) {
            case "belt" -> {
                if (weatherLevy > 15L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "verify" -> {
                if (weatherLevy > 312L) return "VERIFY_ESCALATE";
                return "VERIFY_ACK";
            }
            case "dismiss" -> {
                if (weatherLevy > 314L) return "DISMISS_ESCALATE";
                return "DISMISS_ACK";
            }
            case "settle" -> {
                if (weatherLevy > 119L) return "SETTLE_ESCALATE";
                return "SETTLE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDelayEvent reaction to events coupon, cabin; adjusts the amount
    public static long absorbCharterDelayEventBoardingAmount(String charterdelayeventSignal, long cargoCredit, long mileageCutoff) {
        if (cargoCredit == 0L) return 0L;
        long upliftScore = cargoCredit;
        switch (charterdelayeventSignal) {
            case "coupon" -> upliftScore = cargoCredit + 639L;
            case "cabin" -> upliftScore = cargoCredit / 3L;
            default -> upliftScore = 0L;
        }
        if (mileageCutoff > 84L) upliftScore = Math.max(0L, upliftScore - mileageCutoff);
        return upliftScore;
    }
}
