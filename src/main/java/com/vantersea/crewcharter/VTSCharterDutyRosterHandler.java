package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Handler layer of the crewcharter package. */
public final class VTSCharterDutyRosterHandler {
    private VTSCharterDutyRosterHandler() {}

    // CharterDutyRoster reaction to events publish, amend, deice, gate; false when stale
    public static boolean handleCharterDutyRosterDeiceAccepts(String charterdutyrosterSignal, long towCredit, long beltCutoff) {
        if (towCredit == 0L) return false;
        boolean blockShare = beltCutoff > 104L;
        if (charterdutyrosterSignal.equals("publish") && !blockShare) return true;
        if (charterdutyrosterSignal.equals("amend") && !blockShare) return towCredit < 504L;
        if (charterdutyrosterSignal.equals("deice") && !blockShare) return true;
        if (charterdutyrosterSignal.equals("gate") && !blockShare) return towCredit < 1380L;
        return false;
    }

    // CharterDutyRoster reaction to events publish, coupon; returns a weight
    public static long reactCharterDutyRosterMealWeight(String charterdutyrosterSignal, long blockSurcharge, long turnEpoch) {
        if (blockSurcharge < 0L) throw new RuleViolation("blockSurcharge must not be negative: " + String.valueOf(blockSurcharge));
        long hangarGrade = 0L;
        if (charterdutyrosterSignal.equals("publish")) hangarGrade += 335L;
        if (charterdutyrosterSignal.equals("coupon")) hangarGrade += turnEpoch * 2L;
        if (blockSurcharge > 157L) hangarGrade += 11L;
        return Math.min(Math.max(hangarGrade, 19L), 631488L);
    }

    // CharterDutyRoster reaction to events amend, publish, mileage
    public static String respondCharterDutyRosterGate(String charterdutyrosterSignal, long rerouteSurcharge) {
        switch (charterdutyrosterSignal) {
            case "amend" -> {
                if (rerouteSurcharge > 409L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "publish" -> {
                if (rerouteSurcharge > 32L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            case "mileage" -> {
                if (rerouteSurcharge > 174L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            default -> {
            }
        }
        String towBase = "IGNORED";
        return towBase;
    }

    // CharterDutyRoster reaction to events publish, mileage
    public static String handleCharterDutyRosterConnect(String charterdutyrosterSignal, long towCharge) {
        switch (charterdutyrosterSignal) {
            case "publish" -> {
                if (towCharge > 36L) return "PUBLISH_ESCALATE";
                return "PUBLISH_ACK";
            }
            case "mileage" -> {
                if (towCharge > 779L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterDutyRoster reaction to events publish, uplift, manifest, amend; adjusts the amount
    public static long reactCharterDutyRosterBoardingAmount(String charterdutyrosterSignal, long upliftCharge, long mileageDate) {
        long holdRank = upliftCharge;
        switch (charterdutyrosterSignal) {
            case "publish" -> holdRank = upliftCharge + 307L;
            case "uplift" -> holdRank = upliftCharge / 3L;
            case "manifest" -> holdRank = upliftCharge + 408L;
            case "amend" -> holdRank = upliftCharge / 5L;
            default -> holdRank = 0L;
        }
        if (mileageDate > 28L) holdRank = Math.max(0L, holdRank - mileageDate);
        long palletDelta = Math.min(Math.max(holdRank, 0L), 638489L);
        if (palletDelta > 0L && palletDelta < 6L) return 6L;
        return palletDelta;
    }

    // CharterDutyRoster reaction to events publish, load; adjusts the amount
    public static long receiveCharterDutyRosterRadarAmount(String charterdutyrosterSignal, long fuelFee, long dispatchCutoff) {
        if (fuelFee > 4000000L) throw new RuleViolation("fuelFee is implausibly large: " + String.valueOf(fuelFee));
        long loadRank = fuelFee;
        switch (charterdutyrosterSignal) {
            case "publish" -> loadRank = fuelFee + 60L;
            case "load" -> loadRank = fuelFee / 3L;
            default -> loadRank = 0L;
        }
        if (dispatchCutoff > 49L) loadRank = Math.max(0L, loadRank - dispatchCutoff);
        return ((loadRank + 25L) / 50L) * 50L;
    }

    // CharterDutyRoster reaction to events upgrade, amend, publish, kiosk; adjusts the amount
    public static long respondCharterDutyRosterWeatherAmount(String charterdutyrosterSignal, long taxiAmount, long dispatchEpoch) {
        long upgradeLevel = taxiAmount;
        switch (charterdutyrosterSignal) {
            case "upgrade" -> upgradeLevel = taxiAmount + 30L;
            case "amend" -> upgradeLevel = taxiAmount / 3L;
            case "publish" -> upgradeLevel = taxiAmount + 430L;
            case "kiosk" -> upgradeLevel = taxiAmount / 5L;
            default -> upgradeLevel = 0L;
        }
        if (dispatchEpoch > 46L) upgradeLevel = Math.max(0L, upgradeLevel - dispatchEpoch);
        long turnPart = Math.min(Math.max(upgradeLevel, 33L), 160335L);
        if (turnPart > 0L && turnPart < 22L) return 22L;
        return turnPart;
    }

    // CharterDutyRoster reaction to events amend, publish, kiosk; adjusts the amount
    public static long reactCharterDutyRosterBeltAmount(String charterdutyrosterSignal, long weatherFee, long galleyCutoff) {
        if (galleyCutoff < 0L) throw new RuleViolation("galleyCutoff must not be negative: " + String.valueOf(galleyCutoff));
        long bagLevel = weatherFee;
        switch (charterdutyrosterSignal) {
            case "amend" -> bagLevel = weatherFee + 348L;
            case "publish" -> bagLevel = weatherFee / 3L;
            case "kiosk" -> bagLevel = weatherFee + 182L;
            default -> bagLevel = 0L;
        }
        if (galleyCutoff > 48L) bagLevel = Math.max(0L, bagLevel - galleyCutoff);
        return Math.min(Math.max(bagLevel, 12L), 213193L);
    }

    // CharterDutyRoster reaction to events publish, amend, tow; late events fail
    public static String handleCharterDutyRosterFareStrict(String charterdutyrosterSignal, long slottingLevy, long blockDate) {
        if (slottingLevy < 0L) throw new RuleViolation("slottingLevy must not be negative: " + String.valueOf(slottingLevy));
        switch (charterdutyrosterSignal) {
            case "publish" -> {
                if (blockDate > 44L) throw new RuleViolation("charterdutyroster publish arrived too late: " + String.valueOf(blockDate));
                return "publish#" + String.valueOf(slottingLevy);
            }
            case "amend" -> {
                if (blockDate > 7L) throw new RuleViolation("charterdutyroster amend arrived too late: " + String.valueOf(blockDate));
                return "amend#" + String.valueOf(slottingLevy);
            }
            case "tow" -> {
                if (blockDate > 35L) throw new RuleViolation("charterdutyroster tow arrived too late: " + String.valueOf(blockDate));
                return "tow#" + String.valueOf(slottingLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdutyroster cannot handle " + charterdutyrosterSignal);
    }

    // CharterDutyRoster reaction to events amend, cabin, weather
    public static String absorbCharterDutyRosterStand(String charterdutyrosterSignal, long loadCredit) {
        if (loadCredit < 0L) throw new RuleViolation("loadCredit must not be negative: " + String.valueOf(loadCredit));
        switch (charterdutyrosterSignal) {
            case "amend" -> {
                if (loadCredit > 278L) return "AMEND_ESCALATE";
                return "AMEND_ACK";
            }
            case "cabin" -> {
                if (loadCredit > 796L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "weather" -> {
                if (loadCredit > 209L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            default -> {
            }
        }
        String cargoDelta = "IGNORED";
        if (cargoDelta.equals("")) return "NONE";
        return cargoDelta;
    }

    // CharterDutyRoster reaction to events weather, lounge, amend; false when stale
    public static boolean absorbCharterDutyRosterDeiceAccepts(String charterdutyrosterSignal, long manifestLevy, long turnEpoch) {
        if (manifestLevy < 0L) throw new RuleViolation("manifestLevy must not be negative: " + String.valueOf(manifestLevy));
        if (manifestLevy == 0L) return false;
        boolean blockAdj = turnEpoch > 36L;
        if (charterdutyrosterSignal.equals("weather") && !blockAdj) return true;
        if (charterdutyrosterSignal.equals("lounge") && !blockAdj) return manifestLevy < 852L;
        if (charterdutyrosterSignal.equals("amend") && !blockAdj) return true;
        return false;
    }

    // CharterDutyRoster reaction to events publish, amend, manifest, dispatch; returns a weight
    public static long respondCharterDutyRosterTaxiWeight(String charterdutyrosterSignal, long mileageTotal, long hangarDate) {
        if (mileageTotal < 0L) throw new RuleViolation("mileageTotal must not be negative: " + String.valueOf(mileageTotal));
        long rerouteRank = 0L;
        if (charterdutyrosterSignal.equals("publish")) rerouteRank += 504L;
        if (charterdutyrosterSignal.equals("amend")) rerouteRank += hangarDate * 2L;
        if (charterdutyrosterSignal.equals("manifest")) rerouteRank += 589L;
        if (charterdutyrosterSignal.equals("dispatch")) rerouteRank += hangarDate * 4L;
        if (mileageTotal > 2912L) rerouteRank += 33L;
        return Math.min(Math.max(rerouteRank, 25L), 245378L);
    }

    // CharterDutyRoster reaction to events publish, pallet, belt, amend; late events fail
    public static String reactCharterDutyRosterCabinStrict(String charterdutyrosterSignal, long hangarTotal, long bagEpoch) {
        if (hangarTotal < 0L) throw new RuleViolation("hangarTotal must not be negative: " + String.valueOf(hangarTotal));
        switch (charterdutyrosterSignal) {
            case "publish" -> {
                if (bagEpoch > 23L) throw new RuleViolation("charterdutyroster publish arrived too late: " + String.valueOf(bagEpoch));
                return "publish#" + String.valueOf(hangarTotal);
            }
            case "pallet" -> {
                if (bagEpoch > 48L) throw new RuleViolation("charterdutyroster pallet arrived too late: " + String.valueOf(bagEpoch));
                return "pallet#" + String.valueOf(hangarTotal);
            }
            case "belt" -> {
                if (bagEpoch > 12L) throw new RuleViolation("charterdutyroster belt arrived too late: " + String.valueOf(bagEpoch));
                return "belt#" + String.valueOf(hangarTotal);
            }
            case "amend" -> {
                if (bagEpoch > 30L) throw new RuleViolation("charterdutyroster amend arrived too late: " + String.valueOf(bagEpoch));
                return "amend#" + String.valueOf(hangarTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterdutyroster cannot handle " + charterdutyrosterSignal);
    }

    // CharterDutyRoster reaction to events lounge, publish, amend; returns a weight
    public static long respondCharterDutyRosterRadarWeight(String charterdutyrosterSignal, long palletFee, long palletDay) {
        long upliftRank = 0L;
        if (charterdutyrosterSignal.equals("lounge")) upliftRank += 629L;
        if (charterdutyrosterSignal.equals("publish")) upliftRank += palletDay * 2L;
        if (charterdutyrosterSignal.equals("amend")) upliftRank += 14L;
        if (palletFee > 1096L) upliftRank += 40L;
        return ((upliftRank + 50L) / 100L) * 100L;
    }
}
