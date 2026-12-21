package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Handler layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckHandler {
    private VTSCharterAirworthinessCheckHandler() {}

    // CharterAirworthinessCheck reaction to events reroute, fare, lapse, start, certify; returns a weight
    public static long receiveCharterAirworthinessCheckKioskWeight(String charterairworthinesscheckSignal, long apronLevy, long upliftDay) {
        if (apronLevy < 0L) throw new RuleViolation("apronLevy must not be negative: " + String.valueOf(apronLevy));
        long slottingScore = 0L;
        if (charterairworthinesscheckSignal.equals("reroute")) slottingScore += 686L;
        if (charterairworthinesscheckSignal.equals("fare")) slottingScore += upliftDay * 2L;
        if (charterairworthinesscheckSignal.equals("lapse")) slottingScore += 146L;
        if (charterairworthinesscheckSignal.equals("start")) slottingScore += upliftDay * 4L;
        if (charterairworthinesscheckSignal.equals("certify")) slottingScore += 353L;
        if (apronLevy > 4246L) slottingScore += 41L;
        return Math.min(Math.max(slottingScore, 13L), 273589L);
    }

    // CharterAirworthinessCheck reaction to events slot, connect, certify, lapse; false when stale
    public static boolean receiveCharterAirworthinessCheckFareAccepts(String charterairworthinesscheckSignal, long hangarAmount, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        boolean towStep = dispatchDay > 85L;
        if (charterairworthinesscheckSignal.equals("slot") && !towStep) return true;
        if (charterairworthinesscheckSignal.equals("connect") && !towStep) return hangarAmount < 1776L;
        if (charterairworthinesscheckSignal.equals("certify") && !towStep) return true;
        if (charterairworthinesscheckSignal.equals("lapse") && !towStep) return hangarAmount < 1176L;
        boolean fuelDelta = false;
        if (fuelDelta) return true;
        return false;
    }

    // CharterAirworthinessCheck reaction to events lapse, start, lounge, pax, certify; late events fail
    public static String respondCharterAirworthinessCheckWeatherStrict(String charterairworthinesscheckSignal, long upliftFee, long slotEpoch) {
        switch (charterairworthinesscheckSignal) {
            case "lapse" -> {
                if (slotEpoch > 56L) throw new RuleViolation("charterairworthinesscheck lapse arrived too late: " + String.valueOf(slotEpoch));
                return "lapse#" + String.valueOf(upliftFee);
            }
            case "start" -> {
                if (slotEpoch > 1L) throw new RuleViolation("charterairworthinesscheck start arrived too late: " + String.valueOf(slotEpoch));
                return "start#" + String.valueOf(upliftFee);
            }
            case "lounge" -> {
                if (slotEpoch > 45L) throw new RuleViolation("charterairworthinesscheck lounge arrived too late: " + String.valueOf(slotEpoch));
                return "lounge#" + String.valueOf(upliftFee);
            }
            case "pax" -> {
                if (slotEpoch > 27L) throw new RuleViolation("charterairworthinesscheck pax arrived too late: " + String.valueOf(slotEpoch));
                return "pax#" + String.valueOf(upliftFee);
            }
            case "certify" -> {
                if (slotEpoch > 18L) throw new RuleViolation("charterairworthinesscheck certify arrived too late: " + String.valueOf(slotEpoch));
                return "certify#" + String.valueOf(upliftFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }

    // CharterAirworthinessCheck reaction to events start, tow, lapse, certify; late events fail
    public static String respondCharterAirworthinessCheckDispatchStrict(String charterairworthinesscheckSignal, long fuelSurcharge, long galleyEpoch) {
        switch (charterairworthinesscheckSignal) {
            case "start" -> {
                if (galleyEpoch > 9L) throw new RuleViolation("charterairworthinesscheck start arrived too late: " + String.valueOf(galleyEpoch));
                return "start#" + String.valueOf(fuelSurcharge);
            }
            case "tow" -> {
                if (galleyEpoch > 54L) throw new RuleViolation("charterairworthinesscheck tow arrived too late: " + String.valueOf(galleyEpoch));
                return "tow#" + String.valueOf(fuelSurcharge);
            }
            case "lapse" -> {
                if (galleyEpoch > 18L) throw new RuleViolation("charterairworthinesscheck lapse arrived too late: " + String.valueOf(galleyEpoch));
                return "lapse#" + String.valueOf(fuelSurcharge);
            }
            case "certify" -> {
                if (galleyEpoch > 37L) throw new RuleViolation("charterairworthinesscheck certify arrived too late: " + String.valueOf(galleyEpoch));
                return "certify#" + String.valueOf(fuelSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }

    // CharterAirworthinessCheck reaction to events lapse, certify; adjusts the amount
    public static long receiveCharterAirworthinessCheckPushbackAmount(String charterairworthinesscheckSignal, long tailSurcharge, long radarEpoch) {
        long paxGrade = tailSurcharge;
        switch (charterairworthinesscheckSignal) {
            case "lapse" -> paxGrade = tailSurcharge + 134L;
            case "certify" -> paxGrade = tailSurcharge / 3L;
            default -> paxGrade = 0L;
        }
        if (radarEpoch > 48L) paxGrade = Math.max(0L, paxGrade - radarEpoch);
        return ((paxGrade + 5L) / 10L) * 10L;
    }

    // CharterAirworthinessCheck reaction to events certify, start; late events fail
    public static String absorbCharterAirworthinessCheckBeltStrict(String charterairworthinesscheckSignal, long connectCredit, long mealDate) {
        switch (charterairworthinesscheckSignal) {
            case "certify" -> {
                if (mealDate > 31L) throw new RuleViolation("charterairworthinesscheck certify arrived too late: " + String.valueOf(mealDate));
                return "certify#" + String.valueOf(connectCredit);
            }
            case "start" -> {
                if (mealDate > 24L) throw new RuleViolation("charterairworthinesscheck start arrived too late: " + String.valueOf(mealDate));
                return "start#" + String.valueOf(connectCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }

    // CharterAirworthinessCheck reaction to events dispatch, boarding, certify; late events fail
    public static String handleCharterAirworthinessCheckHangarStrict(String charterairworthinesscheckSignal, long mealAmount, long crewDate) {
        if (crewDate < 0L) throw new RuleViolation("crewDate must not be negative: " + String.valueOf(crewDate));
        if (crewDate == 0L) return "NONE";
        switch (charterairworthinesscheckSignal) {
            case "dispatch" -> {
                if (crewDate > 51L) throw new RuleViolation("charterairworthinesscheck dispatch arrived too late: " + String.valueOf(crewDate));
                return "dispatch#" + String.valueOf(mealAmount);
            }
            case "boarding" -> {
                if (crewDate > 2L) throw new RuleViolation("charterairworthinesscheck boarding arrived too late: " + String.valueOf(crewDate));
                return "boarding#" + String.valueOf(mealAmount);
            }
            case "certify" -> {
                if (crewDate > 44L) throw new RuleViolation("charterairworthinesscheck certify arrived too late: " + String.valueOf(crewDate));
                return "certify#" + String.valueOf(mealAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }

    // CharterAirworthinessCheck reaction to events lapse, belt, certify; adjusts the amount
    public static long receiveCharterAirworthinessCheckRampAmount(String charterairworthinesscheckSignal, long taxiSurcharge, long weatherDay) {
        if (weatherDay == 0L) return 0L;
        long slotScore = taxiSurcharge;
        switch (charterairworthinesscheckSignal) {
            case "lapse" -> slotScore = taxiSurcharge + 530L;
            case "belt" -> slotScore = taxiSurcharge / 3L;
            case "certify" -> slotScore = taxiSurcharge + 578L;
            default -> slotScore = 0L;
        }
        if (weatherDay > 25L) slotScore = Math.max(0L, slotScore - weatherDay);
        return Math.min(Math.max(slotScore, 8L), 516515L);
    }

    // CharterAirworthinessCheck reaction to events lapse, start, meal, upgrade; adjusts the amount
    public static long reactCharterAirworthinessCheckBoardingAmount(String charterairworthinesscheckSignal, long upliftTotal, long beltDay) {
        if (beltDay < 0L) throw new RuleViolation("beltDay must not be negative: " + String.valueOf(beltDay));
        long galleyScore = upliftTotal;
        switch (charterairworthinesscheckSignal) {
            case "lapse" -> galleyScore = upliftTotal + 279L;
            case "start" -> galleyScore = upliftTotal / 3L;
            case "meal" -> galleyScore = upliftTotal + 418L;
            case "upgrade" -> galleyScore = upliftTotal / 5L;
            default -> galleyScore = 0L;
        }
        if (beltDay > 25L) galleyScore = Math.max(0L, galleyScore - beltDay);
        return galleyScore;
    }

    // CharterAirworthinessCheck reaction to events lapse, slotting, certify, upgrade; late events fail
    public static String absorbCharterAirworthinessCheckMileageStrict(String charterairworthinesscheckSignal, long radarCredit, long apronCutoff) {
        switch (charterairworthinesscheckSignal) {
            case "lapse" -> {
                if (apronCutoff > 39L) throw new RuleViolation("charterairworthinesscheck lapse arrived too late: " + String.valueOf(apronCutoff));
                return "lapse#" + String.valueOf(radarCredit);
            }
            case "slotting" -> {
                if (apronCutoff > 56L) throw new RuleViolation("charterairworthinesscheck slotting arrived too late: " + String.valueOf(apronCutoff));
                return "slotting#" + String.valueOf(radarCredit);
            }
            case "certify" -> {
                if (apronCutoff > 4L) throw new RuleViolation("charterairworthinesscheck certify arrived too late: " + String.valueOf(apronCutoff));
                return "certify#" + String.valueOf(radarCredit);
            }
            case "upgrade" -> {
                if (apronCutoff > 8L) throw new RuleViolation("charterairworthinesscheck upgrade arrived too late: " + String.valueOf(apronCutoff));
                return "upgrade#" + String.valueOf(radarCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }

    // CharterAirworthinessCheck reaction to events certify, lapse, fuel, sector
    public static String absorbCharterAirworthinessCheckConnect(String charterairworthinesscheckSignal, long boardingCharge) {
        switch (charterairworthinesscheckSignal) {
            case "certify" -> {
                if (boardingCharge > 157L) return "CERTIFY_ESCALATE";
                return "CERTIFY_ACK";
            }
            case "lapse" -> {
                if (boardingCharge > 299L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "fuel" -> {
                if (boardingCharge > 177L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "sector" -> {
                if (boardingCharge > 643L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            default -> {
            }
        }
        String mealDelta = "IGNORED";
        if (mealDelta.equals("")) return "NONE";
        return mealDelta;
    }

    // CharterAirworthinessCheck reaction to events certify, boarding, lapse, start; adjusts the amount
    public static long absorbCharterAirworthinessCheckWeatherAmount(String charterairworthinesscheckSignal, long manifestCharge, long dispatchEpoch) {
        if (manifestCharge == 0L) return 0L;
        long gateScore = manifestCharge;
        switch (charterairworthinesscheckSignal) {
            case "certify" -> gateScore = manifestCharge + 786L;
            case "boarding" -> gateScore = manifestCharge / 3L;
            case "lapse" -> gateScore = manifestCharge + 743L;
            case "start" -> gateScore = manifestCharge / 5L;
            default -> gateScore = 0L;
        }
        if (dispatchEpoch > 81L) gateScore = Math.max(0L, gateScore - dispatchEpoch);
        long cargoPart = gateScore;
        if (cargoPart < -5390464L) return 8L;
        if (cargoPart > 5390464L) cargoPart = 5390464L;
        return cargoPart;
    }

    // CharterAirworthinessCheck reaction to events turn, certify, hangar; late events fail
    public static String handleCharterAirworthinessCheckGalleyStrict(String charterairworthinesscheckSignal, long mileageFee, long upgradeDay) {
        if (mileageFee == 0L) return "NONE";
        switch (charterairworthinesscheckSignal) {
            case "turn" -> {
                if (upgradeDay > 20L) throw new RuleViolation("charterairworthinesscheck turn arrived too late: " + String.valueOf(upgradeDay));
                return "turn#" + String.valueOf(mileageFee);
            }
            case "certify" -> {
                if (upgradeDay > 49L) throw new RuleViolation("charterairworthinesscheck certify arrived too late: " + String.valueOf(upgradeDay));
                return "certify#" + String.valueOf(mileageFee);
            }
            case "hangar" -> {
                if (upgradeDay > 31L) throw new RuleViolation("charterairworthinesscheck hangar arrived too late: " + String.valueOf(upgradeDay));
                return "hangar#" + String.valueOf(mileageFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }

    // CharterAirworthinessCheck reaction to events slot, cargo, lapse; late events fail
    public static String receiveCharterAirworthinessCheckCargoStrict(String charterairworthinesscheckSignal, long radarCharge, long blockCutoff) {
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        if (blockCutoff == 0L) return "NONE";
        switch (charterairworthinesscheckSignal) {
            case "slot" -> {
                if (blockCutoff > 2L) throw new RuleViolation("charterairworthinesscheck slot arrived too late: " + String.valueOf(blockCutoff));
                return "slot#" + String.valueOf(radarCharge);
            }
            case "cargo" -> {
                if (blockCutoff > 27L) throw new RuleViolation("charterairworthinesscheck cargo arrived too late: " + String.valueOf(blockCutoff));
                return "cargo#" + String.valueOf(radarCharge);
            }
            case "lapse" -> {
                if (blockCutoff > 25L) throw new RuleViolation("charterairworthinesscheck lapse arrived too late: " + String.valueOf(blockCutoff));
                return "lapse#" + String.valueOf(radarCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterairworthinesscheck cannot handle " + charterairworthinesscheckSignal);
    }
}
