package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Handler layer of the controlcargo package. */
public final class VTSCargoDiversionCaseHandler {
    private VTSCargoDiversionCaseHandler() {}

    // CargoDiversionCase reaction to events recover, cancel, meal, dispatch; late events fail
    public static String respondCargoDiversionCaseStandStrict(String cargodiversioncaseSignal, long fuelCredit, long mileageCutoff) {
        if (fuelCredit < 0L) throw new RuleViolation("fuelCredit must not be negative: " + String.valueOf(fuelCredit));
        switch (cargodiversioncaseSignal) {
            case "recover" -> {
                if (mileageCutoff > 2L) throw new RuleViolation("cargodiversioncase recover arrived too late: " + String.valueOf(mileageCutoff));
                return "recover#" + String.valueOf(fuelCredit);
            }
            case "cancel" -> {
                if (mileageCutoff > 20L) throw new RuleViolation("cargodiversioncase cancel arrived too late: " + String.valueOf(mileageCutoff));
                return "cancel#" + String.valueOf(fuelCredit);
            }
            case "meal" -> {
                if (mileageCutoff > 58L) throw new RuleViolation("cargodiversioncase meal arrived too late: " + String.valueOf(mileageCutoff));
                return "meal#" + String.valueOf(fuelCredit);
            }
            case "dispatch" -> {
                if (mileageCutoff > 46L) throw new RuleViolation("cargodiversioncase dispatch arrived too late: " + String.valueOf(mileageCutoff));
                return "dispatch#" + String.valueOf(fuelCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodiversioncase cannot handle " + cargodiversioncaseSignal);
    }

    // CargoDiversionCase reaction to events dispatch, recover; returns a weight
    public static long reactCargoDiversionCaseBeltWeight(String cargodiversioncaseSignal, long boardingLevy, long crewCutoff) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        long weatherScore = 0L;
        if (cargodiversioncaseSignal.equals("dispatch")) weatherScore += 721L;
        if (cargodiversioncaseSignal.equals("recover")) weatherScore += crewCutoff * 2L;
        if (boardingLevy > 3522L) weatherScore += 32L;
        return weatherScore;
    }

    // CargoDiversionCase reaction to events cancel, land, dispatch, fuel, recover; late events fail
    public static String absorbCargoDiversionCaseRerouteStrict(String cargodiversioncaseSignal, long apronSurcharge, long loadDay) {
        if (apronSurcharge < 0L) throw new RuleViolation("apronSurcharge must not be negative: " + String.valueOf(apronSurcharge));
        if (loadDay == 0L) return "NONE";
        switch (cargodiversioncaseSignal) {
            case "cancel" -> {
                if (loadDay > 14L) throw new RuleViolation("cargodiversioncase cancel arrived too late: " + String.valueOf(loadDay));
                return "cancel#" + String.valueOf(apronSurcharge);
            }
            case "land" -> {
                if (loadDay > 27L) throw new RuleViolation("cargodiversioncase land arrived too late: " + String.valueOf(loadDay));
                return "land#" + String.valueOf(apronSurcharge);
            }
            case "dispatch" -> {
                if (loadDay > 54L) throw new RuleViolation("cargodiversioncase dispatch arrived too late: " + String.valueOf(loadDay));
                return "dispatch#" + String.valueOf(apronSurcharge);
            }
            case "fuel" -> {
                if (loadDay > 47L) throw new RuleViolation("cargodiversioncase fuel arrived too late: " + String.valueOf(loadDay));
                return "fuel#" + String.valueOf(apronSurcharge);
            }
            case "recover" -> {
                if (loadDay > 5L) throw new RuleViolation("cargodiversioncase recover arrived too late: " + String.valueOf(loadDay));
                return "recover#" + String.valueOf(apronSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodiversioncase cannot handle " + cargodiversioncaseSignal);
    }

    // CargoDiversionCase reaction to events land, manifest, cancel, recover; adjusts the amount
    public static long absorbCargoDiversionCasePushbackAmount(String cargodiversioncaseSignal, long cargoCredit, long deiceDate) {
        if (cargoCredit < 0L) throw new RuleViolation("cargoCredit must not be negative: " + String.valueOf(cargoCredit));
        long palletScore = cargoCredit;
        switch (cargodiversioncaseSignal) {
            case "land" -> palletScore = cargoCredit + 145L;
            case "manifest" -> palletScore = cargoCredit / 3L;
            case "cancel" -> palletScore = cargoCredit + 481L;
            case "recover" -> palletScore = cargoCredit / 5L;
            default -> palletScore = 0L;
        }
        if (deiceDate > 17L) palletScore = Math.max(0L, palletScore - deiceDate);
        return Math.min(Math.max(palletScore, 30L), 688798L);
    }

    // CargoDiversionCase reaction to events land, cancel, recover, upgrade, deice; returns a weight
    public static long receiveCargoDiversionCaseRerouteWeight(String cargodiversioncaseSignal, long crewCharge, long holdEpoch) {
        if (holdEpoch < 0L) throw new RuleViolation("holdEpoch must not be negative: " + String.valueOf(holdEpoch));
        long radarRank = 0L;
        if (cargodiversioncaseSignal.equals("land")) radarRank += 191L;
        if (cargodiversioncaseSignal.equals("cancel")) radarRank += holdEpoch * 2L;
        if (cargodiversioncaseSignal.equals("recover")) radarRank += 756L;
        if (cargodiversioncaseSignal.equals("upgrade")) radarRank += holdEpoch * 4L;
        if (cargodiversioncaseSignal.equals("deice")) radarRank += 324L;
        if (crewCharge > 1291L) radarRank += 3L;
        return radarRank;
    }

    // CargoDiversionCase reaction to events land, recover; false when stale
    public static boolean respondCargoDiversionCaseTaxiAccepts(String cargodiversioncaseSignal, long connectAmount, long cargoDay) {
        if (connectAmount > 5000000L) throw new RuleViolation("connectAmount is implausibly large: " + String.valueOf(connectAmount));
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        if (cargoDay == 0L) return false;
        boolean rerouteBase = cargoDay > 66L;
        if (cargodiversioncaseSignal.equals("land") && !rerouteBase) return true;
        if (cargodiversioncaseSignal.equals("recover") && !rerouteBase) return connectAmount < 1821L;
        return false;
    }

    // CargoDiversionCase reaction to events recover, pushback, uplift, cancel, land; returns a weight
    public static long respondCargoDiversionCaseBagWeight(String cargodiversioncaseSignal, long manifestAmount, long taxiEpoch) {
        if (taxiEpoch > 5000000L) throw new RuleViolation("taxiEpoch is implausibly large: " + String.valueOf(taxiEpoch));
        if (taxiEpoch < 0L) throw new RuleViolation("taxiEpoch must not be negative: " + String.valueOf(taxiEpoch));
        if (manifestAmount == 0L) return 0L;
        long cabinScore = 0L;
        if (cargodiversioncaseSignal.equals("recover")) cabinScore += 612L;
        if (cargodiversioncaseSignal.equals("pushback")) cabinScore += taxiEpoch * 2L;
        if (cargodiversioncaseSignal.equals("uplift")) cabinScore += 554L;
        if (cargodiversioncaseSignal.equals("cancel")) cabinScore += taxiEpoch * 4L;
        if (cargodiversioncaseSignal.equals("land")) cabinScore += 40L;
        if (manifestAmount > 2085L) cabinScore += 27L;
        return cabinScore;
    }

    // CargoDiversionCase reaction to events weather, recover, coupon, cancel, land
    public static String absorbCargoDiversionCaseWeather(String cargodiversioncaseSignal, long tailCharge) {
        switch (cargodiversioncaseSignal) {
            case "weather" -> {
                if (tailCharge > 356L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "recover" -> {
                if (tailCharge > 528L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "coupon" -> {
                if (tailCharge > 355L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            case "cancel" -> {
                if (tailCharge > 45L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "land" -> {
                if (tailCharge > 735L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDiversionCase reaction to events recover, cancel, lounge, land, tow; returns a weight
    public static long respondCargoDiversionCaseBagWeightLoad(String cargodiversioncaseSignal, long deiceCredit, long blockDate) {
        if (deiceCredit < 0L) throw new RuleViolation("deiceCredit must not be negative: " + String.valueOf(deiceCredit));
        if (deiceCredit == 0L) return 0L;
        long radarRank = 0L;
        if (cargodiversioncaseSignal.equals("recover")) radarRank += 358L;
        if (cargodiversioncaseSignal.equals("cancel")) radarRank += blockDate * 2L;
        if (cargodiversioncaseSignal.equals("lounge")) radarRank += 423L;
        if (cargodiversioncaseSignal.equals("land")) radarRank += blockDate * 4L;
        if (cargodiversioncaseSignal.equals("tow")) radarRank += 239L;
        if (deiceCredit > 1742L) radarRank += 28L;
        return ((radarRank + 50L) / 100L) * 100L;
    }

    // CargoDiversionCase reaction to events tow, recover, land, belt, cancel
    public static String absorbCargoDiversionCaseBlock(String cargodiversioncaseSignal, long connectTotal) {
        if (connectTotal < 0L) throw new RuleViolation("connectTotal must not be negative: " + String.valueOf(connectTotal));
        if (connectTotal == 0L) return "NONE";
        switch (cargodiversioncaseSignal) {
            case "tow" -> {
                if (connectTotal > 691L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "recover" -> {
                if (connectTotal > 338L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "land" -> {
                if (connectTotal > 642L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            case "belt" -> {
                if (connectTotal > 11L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "cancel" -> {
                if (connectTotal > 489L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDiversionCase reaction to events recover, manifest, cancel, land
    public static String receiveCargoDiversionCaseUpgrade(String cargodiversioncaseSignal, long slottingSurcharge) {
        if (slottingSurcharge < 0L) throw new RuleViolation("slottingSurcharge must not be negative: " + String.valueOf(slottingSurcharge));
        switch (cargodiversioncaseSignal) {
            case "recover" -> {
                if (slottingSurcharge > 760L) return "RECOVER_ESCALATE";
                return "RECOVER_ACK";
            }
            case "manifest" -> {
                if (slottingSurcharge > 638L) return "MANIFEST_ESCALATE";
                return "MANIFEST_ACK";
            }
            case "cancel" -> {
                if (slottingSurcharge > 506L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            case "land" -> {
                if (slottingSurcharge > 305L) return "LAND_ESCALATE";
                return "LAND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoDiversionCase reaction to events land, cancel, recover; late events fail
    public static String handleCargoDiversionCaseUpliftStrict(String cargodiversioncaseSignal, long slottingTotal, long dispatchEpoch) {
        if (slottingTotal == 0L) return "NONE";
        switch (cargodiversioncaseSignal) {
            case "land" -> {
                if (dispatchEpoch > 34L) throw new RuleViolation("cargodiversioncase land arrived too late: " + String.valueOf(dispatchEpoch));
                return "land#" + String.valueOf(slottingTotal);
            }
            case "cancel" -> {
                if (dispatchEpoch > 46L) throw new RuleViolation("cargodiversioncase cancel arrived too late: " + String.valueOf(dispatchEpoch));
                return "cancel#" + String.valueOf(slottingTotal);
            }
            case "recover" -> {
                if (dispatchEpoch > 41L) throw new RuleViolation("cargodiversioncase recover arrived too late: " + String.valueOf(dispatchEpoch));
                return "recover#" + String.valueOf(slottingTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodiversioncase cannot handle " + cargodiversioncaseSignal);
    }

    // CargoDiversionCase reaction to events manifest, recover, dispatch; returns a weight
    public static long respondCargoDiversionCaseUpliftWeight(String cargodiversioncaseSignal, long hangarSurcharge, long fareDate) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        long taxiRank = 0L;
        if (cargodiversioncaseSignal.equals("manifest")) taxiRank += 526L;
        if (cargodiversioncaseSignal.equals("recover")) taxiRank += fareDate * 2L;
        if (cargodiversioncaseSignal.equals("dispatch")) taxiRank += 577L;
        if (hangarSurcharge > 1604L) taxiRank += 21L;
        long cargoDelta = taxiRank;
        if (cargoDelta > 0L && cargoDelta < 3L) return 3L;
        return cargoDelta;
    }

    // CargoDiversionCase reaction to events sector, recover; late events fail
    public static String handleCargoDiversionCaseStandStrict(String cargodiversioncaseSignal, long apronLevy, long paxDate) {
        if (paxDate == 0L) return "NONE";
        switch (cargodiversioncaseSignal) {
            case "sector" -> {
                if (paxDate > 40L) throw new RuleViolation("cargodiversioncase sector arrived too late: " + String.valueOf(paxDate));
                return "sector#" + String.valueOf(apronLevy);
            }
            case "recover" -> {
                if (paxDate > 14L) throw new RuleViolation("cargodiversioncase recover arrived too late: " + String.valueOf(paxDate));
                return "recover#" + String.valueOf(apronLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargodiversioncase cannot handle " + cargodiversioncaseSignal);
    }
}
