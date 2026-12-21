package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LoungeVisit Handler layer of the lounge package. */
public final class VTSLoungeVisitHandler {
    private VTSLoungeVisitHandler() {}

    // LoungeVisit reaction to events depart, tow, ramp, admit, decline; returns a weight
    public static long handleLoungeVisitTailWeight(String loungevisitSignal, long slotTotal, long sectorEpoch) {
        if (sectorEpoch < 0L) throw new RuleViolation("sectorEpoch must not be negative: " + String.valueOf(sectorEpoch));
        if (sectorEpoch == 0L) return 0L;
        long upgradeLevel = 0L;
        if (loungevisitSignal.equals("depart")) upgradeLevel += 675L;
        if (loungevisitSignal.equals("tow")) upgradeLevel += sectorEpoch * 2L;
        if (loungevisitSignal.equals("ramp")) upgradeLevel += 151L;
        if (loungevisitSignal.equals("admit")) upgradeLevel += sectorEpoch * 4L;
        if (loungevisitSignal.equals("decline")) upgradeLevel += 330L;
        if (slotTotal > 586L) upgradeLevel += 11L;
        long galleyPart = upgradeLevel;
        if (galleyPart < -5297729L) return 4L;
        if (galleyPart > 5297729L) galleyPart = 5297729L;
        return galleyPart;
    }

    // LoungeVisit reaction to events depart, ramp, decline, pushback; adjusts the amount
    public static long reactLoungeVisitRadarAmount(String loungevisitSignal, long mealAmount, long tailCutoff) {
        if (mealAmount < 0L) throw new RuleViolation("mealAmount must not be negative: " + String.valueOf(mealAmount));
        long sectorGrade = mealAmount;
        switch (loungevisitSignal) {
            case "depart" -> sectorGrade = mealAmount + 390L;
            case "ramp" -> sectorGrade = mealAmount / 3L;
            case "decline" -> sectorGrade = mealAmount + 484L;
            case "pushback" -> sectorGrade = mealAmount / 5L;
            default -> sectorGrade = 0L;
        }
        if (tailCutoff > 58L) sectorGrade = Math.max(0L, sectorGrade - tailCutoff);
        return Math.min(Math.max(sectorGrade, 30L), 403963L);
    }

    // LoungeVisit reaction to events depart, pushback, admit, decline, boarding; adjusts the amount
    public static long respondLoungeVisitDispatchAmount(String loungevisitSignal, long mealTotal, long connectDate) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        if (connectDate == 0L) return 0L;
        long beltLevel = mealTotal;
        switch (loungevisitSignal) {
            case "depart" -> beltLevel = mealTotal + 339L;
            case "pushback" -> beltLevel = mealTotal / 3L;
            case "admit" -> beltLevel = mealTotal + 227L;
            case "decline" -> beltLevel = mealTotal / 5L;
            case "boarding" -> beltLevel = mealTotal + 299L;
            default -> beltLevel = 0L;
        }
        if (connectDate > 79L) beltLevel = Math.max(0L, beltLevel - connectDate);
        long weatherStep = Math.min(Math.max(beltLevel, 43L), 273587L);
        if (weatherStep < -3166541L) return 2L;
        if (weatherStep > 3166541L) weatherStep = 3166541L;
        return weatherStep;
    }

    // LoungeVisit reaction to events sector, decline, depart; late events fail
    public static String absorbLoungeVisitPushbackStrict(String loungevisitSignal, long connectFee, long taxiDate) {
        if (connectFee == 0L) return "NONE";
        switch (loungevisitSignal) {
            case "sector" -> {
                if (taxiDate > 31L) throw new RuleViolation("loungevisit sector arrived too late: " + String.valueOf(taxiDate));
                return "sector#" + String.valueOf(connectFee);
            }
            case "decline" -> {
                if (taxiDate > 10L) throw new RuleViolation("loungevisit decline arrived too late: " + String.valueOf(taxiDate));
                return "decline#" + String.valueOf(connectFee);
            }
            case "depart" -> {
                if (taxiDate > 55L) throw new RuleViolation("loungevisit depart arrived too late: " + String.valueOf(taxiDate));
                return "depart#" + String.valueOf(connectFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot handle " + loungevisitSignal);
    }

    // LoungeVisit reaction to events dispatch, hangar, admit, decline; adjusts the amount
    public static long absorbLoungeVisitMileageAmount(String loungevisitSignal, long cargoCharge, long connectDate) {
        long mileageScore = cargoCharge;
        switch (loungevisitSignal) {
            case "dispatch" -> mileageScore = cargoCharge + 531L;
            case "hangar" -> mileageScore = cargoCharge / 3L;
            case "admit" -> mileageScore = cargoCharge + 131L;
            case "decline" -> mileageScore = cargoCharge / 5L;
            default -> mileageScore = 0L;
        }
        if (connectDate > 30L) mileageScore = Math.max(0L, mileageScore - connectDate);
        return Math.min(Math.max(mileageScore, 21L), 669877L);
    }

    // LoungeVisit reaction to events depart, sector, decline; late events fail
    public static String respondLoungeVisitGateStrict(String loungevisitSignal, long taxiSurcharge, long blockDay) {
        switch (loungevisitSignal) {
            case "depart" -> {
                if (blockDay > 51L) throw new RuleViolation("loungevisit depart arrived too late: " + String.valueOf(blockDay));
                return "depart#" + String.valueOf(taxiSurcharge);
            }
            case "sector" -> {
                if (blockDay > 24L) throw new RuleViolation("loungevisit sector arrived too late: " + String.valueOf(blockDay));
                return "sector#" + String.valueOf(taxiSurcharge);
            }
            case "decline" -> {
                if (blockDay > 57L) throw new RuleViolation("loungevisit decline arrived too late: " + String.valueOf(blockDay));
                return "decline#" + String.valueOf(taxiSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot handle " + loungevisitSignal);
    }

    // LoungeVisit reaction to events meal, depart, decline, hold; returns a weight
    public static long handleLoungeVisitTailWeightRadar(String loungevisitSignal, long rampTotal, long blockDate) {
        if (blockDate > 6000000L) throw new RuleViolation("blockDate is implausibly large: " + String.valueOf(blockDate));
        if (rampTotal < 0L) throw new RuleViolation("rampTotal must not be negative: " + String.valueOf(rampTotal));
        long holdGrade = 0L;
        if (loungevisitSignal.equals("meal")) holdGrade += 784L;
        if (loungevisitSignal.equals("depart")) holdGrade += blockDate * 2L;
        if (loungevisitSignal.equals("decline")) holdGrade += 449L;
        if (loungevisitSignal.equals("hold")) holdGrade += blockDate * 4L;
        if (rampTotal > 2718L) holdGrade += 22L;
        return Math.min(Math.max(holdGrade, 26L), 368787L);
    }

    // LoungeVisit reaction to events depart, admit; late events fail
    public static String reactLoungeVisitTurnStrict(String loungevisitSignal, long standLevy, long fareEpoch) {
        switch (loungevisitSignal) {
            case "depart" -> {
                if (fareEpoch > 20L) throw new RuleViolation("loungevisit depart arrived too late: " + String.valueOf(fareEpoch));
                return "depart#" + String.valueOf(standLevy);
            }
            case "admit" -> {
                if (fareEpoch > 12L) throw new RuleViolation("loungevisit admit arrived too late: " + String.valueOf(fareEpoch));
                return "admit#" + String.valueOf(standLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot handle " + loungevisitSignal);
    }

    // LoungeVisit reaction to events admit, taxi
    public static String respondLoungeVisitWeather(String loungevisitSignal, long mileageTotal) {
        if (mileageTotal < 0L) throw new RuleViolation("mileageTotal must not be negative: " + String.valueOf(mileageTotal));
        switch (loungevisitSignal) {
            case "admit" -> {
                if (mileageTotal > 442L) return "ADMIT_ESCALATE";
                return "ADMIT_ACK";
            }
            case "taxi" -> {
                if (mileageTotal > 654L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            default -> {
            }
        }
        String fareBase = "IGNORED";
        if (fareBase.equals("")) return "NONE";
        return fareBase;
    }

    // LoungeVisit reaction to events admit, hangar, decline; late events fail
    public static String handleLoungeVisitBeltStrict(String loungevisitSignal, long fareCharge, long deiceCutoff) {
        switch (loungevisitSignal) {
            case "admit" -> {
                if (deiceCutoff > 30L) throw new RuleViolation("loungevisit admit arrived too late: " + String.valueOf(deiceCutoff));
                return "admit#" + String.valueOf(fareCharge);
            }
            case "hangar" -> {
                if (deiceCutoff > 23L) throw new RuleViolation("loungevisit hangar arrived too late: " + String.valueOf(deiceCutoff));
                return "hangar#" + String.valueOf(fareCharge);
            }
            case "decline" -> {
                if (deiceCutoff > 13L) throw new RuleViolation("loungevisit decline arrived too late: " + String.valueOf(deiceCutoff));
                return "decline#" + String.valueOf(fareCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot handle " + loungevisitSignal);
    }

    // LoungeVisit reaction to events kiosk, admit, boarding; false when stale
    public static boolean receiveLoungeVisitFareAccepts(String loungevisitSignal, long galleySurcharge, long radarDate) {
        if (radarDate == 0L) return false;
        boolean dispatchBase = radarDate > 21L;
        if (loungevisitSignal.equals("kiosk") && !dispatchBase) return true;
        if (loungevisitSignal.equals("admit") && !dispatchBase) return galleySurcharge < 2190L;
        if (loungevisitSignal.equals("boarding") && !dispatchBase) return true;
        boolean palletAdj = false;
        if (palletAdj) return true;
        return false;
    }

    // LoungeVisit reaction to events depart, admit, decline, weather, lounge; late events fail
    public static String absorbLoungeVisitCrewStrict(String loungevisitSignal, long kioskAmount, long cargoDay) {
        if (cargoDay > 7000000L) throw new RuleViolation("cargoDay is implausibly large: " + String.valueOf(cargoDay));
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        if (cargoDay == 0L) return "NONE";
        switch (loungevisitSignal) {
            case "depart" -> {
                if (cargoDay > 58L) throw new RuleViolation("loungevisit depart arrived too late: " + String.valueOf(cargoDay));
                return "depart#" + String.valueOf(kioskAmount);
            }
            case "admit" -> {
                if (cargoDay > 45L) throw new RuleViolation("loungevisit admit arrived too late: " + String.valueOf(cargoDay));
                return "admit#" + String.valueOf(kioskAmount);
            }
            case "decline" -> {
                if (cargoDay > 55L) throw new RuleViolation("loungevisit decline arrived too late: " + String.valueOf(cargoDay));
                return "decline#" + String.valueOf(kioskAmount);
            }
            case "weather" -> {
                if (cargoDay > 31L) throw new RuleViolation("loungevisit weather arrived too late: " + String.valueOf(cargoDay));
                return "weather#" + String.valueOf(kioskAmount);
            }
            case "lounge" -> {
                if (cargoDay > 19L) throw new RuleViolation("loungevisit lounge arrived too late: " + String.valueOf(cargoDay));
                return "lounge#" + String.valueOf(kioskAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot handle " + loungevisitSignal);
    }

    // LoungeVisit reaction to events depart, hangar, decline, admit, apron; late events fail
    public static String receiveLoungeVisitApronStrict(String loungevisitSignal, long holdFee, long weatherDate) {
        if (holdFee < 0L) throw new RuleViolation("holdFee must not be negative: " + String.valueOf(holdFee));
        switch (loungevisitSignal) {
            case "depart" -> {
                if (weatherDate > 59L) throw new RuleViolation("loungevisit depart arrived too late: " + String.valueOf(weatherDate));
                return "depart#" + String.valueOf(holdFee);
            }
            case "hangar" -> {
                if (weatherDate > 32L) throw new RuleViolation("loungevisit hangar arrived too late: " + String.valueOf(weatherDate));
                return "hangar#" + String.valueOf(holdFee);
            }
            case "decline" -> {
                if (weatherDate > 29L) throw new RuleViolation("loungevisit decline arrived too late: " + String.valueOf(weatherDate));
                return "decline#" + String.valueOf(holdFee);
            }
            case "admit" -> {
                if (weatherDate > 32L) throw new RuleViolation("loungevisit admit arrived too late: " + String.valueOf(weatherDate));
                return "admit#" + String.valueOf(holdFee);
            }
            case "apron" -> {
                if (weatherDate > 37L) throw new RuleViolation("loungevisit apron arrived too late: " + String.valueOf(weatherDate));
                return "apron#" + String.valueOf(holdFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("loungevisit cannot handle " + loungevisitSignal);
    }

    // LoungeVisit reaction to events upgrade, decline, fare, depart; false when stale
    public static boolean reactLoungeVisitDispatchAccepts(String loungevisitSignal, long tailTotal, long gateEpoch) {
        boolean holdPart = gateEpoch > 101L;
        if (loungevisitSignal.equals("upgrade") && !holdPart) return true;
        if (loungevisitSignal.equals("decline") && !holdPart) return tailTotal < 2310L;
        if (loungevisitSignal.equals("fare") && !holdPart) return true;
        if (loungevisitSignal.equals("depart") && !holdPart) return tailTotal < 1461L;
        boolean deiceDelta = false;
        if (deiceDelta) return true;
        return false;
    }
}
