package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWeatherBrief Handler layer of the controlcharter package. */
public final class VTSCharterWeatherBriefHandler {
    private VTSCharterWeatherBriefHandler() {}

    // CharterWeatherBrief reaction to events update, read, retire, stand, coupon; late events fail
    public static String receiveCharterWeatherBriefDispatchStrict(String charterweatherbriefSignal, long cabinAmount, long standCutoff) {
        if (standCutoff > 8000000L) throw new RuleViolation("standCutoff is implausibly large: " + String.valueOf(standCutoff));
        switch (charterweatherbriefSignal) {
            case "update" -> {
                if (standCutoff > 37L) throw new RuleViolation("charterweatherbrief update arrived too late: " + String.valueOf(standCutoff));
                return "update#" + String.valueOf(cabinAmount);
            }
            case "read" -> {
                if (standCutoff > 9L) throw new RuleViolation("charterweatherbrief read arrived too late: " + String.valueOf(standCutoff));
                return "read#" + String.valueOf(cabinAmount);
            }
            case "retire" -> {
                if (standCutoff > 40L) throw new RuleViolation("charterweatherbrief retire arrived too late: " + String.valueOf(standCutoff));
                return "retire#" + String.valueOf(cabinAmount);
            }
            case "stand" -> {
                if (standCutoff > 7L) throw new RuleViolation("charterweatherbrief stand arrived too late: " + String.valueOf(standCutoff));
                return "stand#" + String.valueOf(cabinAmount);
            }
            case "coupon" -> {
                if (standCutoff > 33L) throw new RuleViolation("charterweatherbrief coupon arrived too late: " + String.valueOf(standCutoff));
                return "coupon#" + String.valueOf(cabinAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterweatherbrief cannot handle " + charterweatherbriefSignal);
    }

    // CharterWeatherBrief reaction to events read, update; returns a weight
    public static long respondCharterWeatherBriefDispatchWeight(String charterweatherbriefSignal, long deiceCredit, long radarDay) {
        long slottingRank = 0L;
        if (charterweatherbriefSignal.equals("read")) slottingRank += 551L;
        if (charterweatherbriefSignal.equals("update")) slottingRank += radarDay * 2L;
        if (deiceCredit > 2432L) slottingRank += 17L;
        long crewStep = Math.min(Math.max(slottingRank, 41L), 81533L);
        return crewStep;
    }

    // CharterWeatherBrief reaction to events retire, update, read; false when stale
    public static boolean handleCharterWeatherBriefStandAccepts(String charterweatherbriefSignal, long gateCharge, long mileageEpoch) {
        boolean crewAdj = mileageEpoch > 63L;
        if (charterweatherbriefSignal.equals("retire") && !crewAdj) return true;
        if (charterweatherbriefSignal.equals("update") && !crewAdj) return gateCharge < 732L;
        if (charterweatherbriefSignal.equals("read") && !crewAdj) return true;
        return false;
    }

    // CharterWeatherBrief reaction to events manifest, retire, update; returns a weight
    public static long reactCharterWeatherBriefCargoWeight(String charterweatherbriefSignal, long dispatchFee, long galleyCutoff) {
        long rerouteRank = 0L;
        if (charterweatherbriefSignal.equals("manifest")) rerouteRank += 679L;
        if (charterweatherbriefSignal.equals("retire")) rerouteRank += galleyCutoff * 2L;
        if (charterweatherbriefSignal.equals("update")) rerouteRank += 661L;
        if (dispatchFee > 3631L) rerouteRank += 1L;
        return rerouteRank;
    }

    // CharterWeatherBrief reaction to events fuel, read, retire, update, cargo
    public static String handleCharterWeatherBriefHangar(String charterweatherbriefSignal, long rampLevy) {
        if (rampLevy == 0L) return "NONE";
        switch (charterweatherbriefSignal) {
            case "fuel" -> {
                if (rampLevy > 241L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "read" -> {
                if (rampLevy > 437L) return "READ_ESCALATE";
                return "READ_ACK";
            }
            case "retire" -> {
                if (rampLevy > 435L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "update" -> {
                if (rampLevy > 582L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "cargo" -> {
                if (rampLevy > 242L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWeatherBrief reaction to events update, pushback, read, retire; late events fail
    public static String reactCharterWeatherBriefBeltStrict(String charterweatherbriefSignal, long boardingAmount, long mileageDay) {
        if (mileageDay > 4000000L) throw new RuleViolation("mileageDay is implausibly large: " + String.valueOf(mileageDay));
        if (mileageDay < 0L) throw new RuleViolation("mileageDay must not be negative: " + String.valueOf(mileageDay));
        switch (charterweatherbriefSignal) {
            case "update" -> {
                if (mileageDay > 52L) throw new RuleViolation("charterweatherbrief update arrived too late: " + String.valueOf(mileageDay));
                return "update#" + String.valueOf(boardingAmount);
            }
            case "pushback" -> {
                if (mileageDay > 16L) throw new RuleViolation("charterweatherbrief pushback arrived too late: " + String.valueOf(mileageDay));
                return "pushback#" + String.valueOf(boardingAmount);
            }
            case "read" -> {
                if (mileageDay > 29L) throw new RuleViolation("charterweatherbrief read arrived too late: " + String.valueOf(mileageDay));
                return "read#" + String.valueOf(boardingAmount);
            }
            case "retire" -> {
                if (mileageDay > 10L) throw new RuleViolation("charterweatherbrief retire arrived too late: " + String.valueOf(mileageDay));
                return "retire#" + String.valueOf(boardingAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterweatherbrief cannot handle " + charterweatherbriefSignal);
    }

    // CharterWeatherBrief reaction to events read, ramp, retire, dispatch; returns a weight
    public static long respondCharterWeatherBriefUpgradeWeight(String charterweatherbriefSignal, long cargoCredit, long mileageDay) {
        long boardingLevel = 0L;
        if (charterweatherbriefSignal.equals("read")) boardingLevel += 317L;
        if (charterweatherbriefSignal.equals("ramp")) boardingLevel += mileageDay * 2L;
        if (charterweatherbriefSignal.equals("retire")) boardingLevel += 102L;
        if (charterweatherbriefSignal.equals("dispatch")) boardingLevel += mileageDay * 4L;
        if (cargoCredit > 199L) boardingLevel += 16L;
        long pushbackStep = ((boardingLevel + 12L) / 25L) * 25L;
        if (pushbackStep < -1190462L) return 4L;
        if (pushbackStep > 1190462L) pushbackStep = 1190462L;
        return pushbackStep;
    }

    // CharterWeatherBrief reaction to events read, uplift, reroute, update, retire; late events fail
    public static String receiveCharterWeatherBriefMealStrict(String charterweatherbriefSignal, long dispatchSurcharge, long upliftDay) {
        if (upliftDay < 0L) throw new RuleViolation("upliftDay must not be negative: " + String.valueOf(upliftDay));
        switch (charterweatherbriefSignal) {
            case "read" -> {
                if (upliftDay > 57L) throw new RuleViolation("charterweatherbrief read arrived too late: " + String.valueOf(upliftDay));
                return "read#" + String.valueOf(dispatchSurcharge);
            }
            case "uplift" -> {
                if (upliftDay > 21L) throw new RuleViolation("charterweatherbrief uplift arrived too late: " + String.valueOf(upliftDay));
                return "uplift#" + String.valueOf(dispatchSurcharge);
            }
            case "reroute" -> {
                if (upliftDay > 2L) throw new RuleViolation("charterweatherbrief reroute arrived too late: " + String.valueOf(upliftDay));
                return "reroute#" + String.valueOf(dispatchSurcharge);
            }
            case "update" -> {
                if (upliftDay > 53L) throw new RuleViolation("charterweatherbrief update arrived too late: " + String.valueOf(upliftDay));
                return "update#" + String.valueOf(dispatchSurcharge);
            }
            case "retire" -> {
                if (upliftDay > 59L) throw new RuleViolation("charterweatherbrief retire arrived too late: " + String.valueOf(upliftDay));
                return "retire#" + String.valueOf(dispatchSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterweatherbrief cannot handle " + charterweatherbriefSignal);
    }

    // CharterWeatherBrief reaction to events belt, kiosk, update, retire
    public static String receiveCharterWeatherBriefRadar(String charterweatherbriefSignal, long palletLevy) {
        if (palletLevy > 4000000L) throw new RuleViolation("palletLevy is implausibly large: " + String.valueOf(palletLevy));
        if (palletLevy == 0L) return "NONE";
        switch (charterweatherbriefSignal) {
            case "belt" -> {
                if (palletLevy > 480L) return "BELT_ESCALATE";
                return "BELT_ACK";
            }
            case "kiosk" -> {
                if (palletLevy > 188L) return "KIOSK_ESCALATE";
                return "KIOSK_ACK";
            }
            case "update" -> {
                if (palletLevy > 720L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "retire" -> {
                if (palletLevy > 262L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWeatherBrief reaction to events retire, cargo, read, taxi, update; false when stale
    public static boolean reactCharterWeatherBriefRadarAccepts(String charterweatherbriefSignal, long mileageAmount, long pushbackDay) {
        boolean beltAdj = pushbackDay > 91L;
        if (charterweatherbriefSignal.equals("retire") && !beltAdj) return true;
        if (charterweatherbriefSignal.equals("cargo") && !beltAdj) return mileageAmount < 1881L;
        if (charterweatherbriefSignal.equals("read") && !beltAdj) return true;
        if (charterweatherbriefSignal.equals("taxi") && !beltAdj) return mileageAmount < 888L;
        if (charterweatherbriefSignal.equals("update") && !beltAdj) return true;
        return false;
    }

    // CharterWeatherBrief reaction to events stand, update, meal
    public static String absorbCharterWeatherBriefCargo(String charterweatherbriefSignal, long mileageSurcharge) {
        if (mileageSurcharge == 0L) return "NONE";
        switch (charterweatherbriefSignal) {
            case "stand" -> {
                if (mileageSurcharge > 480L) return "STAND_ESCALATE";
                return "STAND_ACK";
            }
            case "update" -> {
                if (mileageSurcharge > 175L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "meal" -> {
                if (mileageSurcharge > 59L) return "MEAL_ESCALATE";
                return "MEAL_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWeatherBrief reaction to events slot, update, retire
    public static String absorbCharterWeatherBriefCrew(String charterweatherbriefSignal, long dispatchLevy) {
        if (dispatchLevy < 0L) throw new RuleViolation("dispatchLevy must not be negative: " + String.valueOf(dispatchLevy));
        switch (charterweatherbriefSignal) {
            case "slot" -> {
                if (dispatchLevy > 42L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "update" -> {
                if (dispatchLevy > 638L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "retire" -> {
                if (dispatchLevy > 257L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterWeatherBrief reaction to events retire, manifest, stand, read; false when stale
    public static boolean reactCharterWeatherBriefDeiceAccepts(String charterweatherbriefSignal, long dispatchSurcharge, long turnDay) {
        boolean dispatchDelta = turnDay > 34L;
        if (charterweatherbriefSignal.equals("retire") && !dispatchDelta) return true;
        if (charterweatherbriefSignal.equals("manifest") && !dispatchDelta) return dispatchSurcharge < 54L;
        if (charterweatherbriefSignal.equals("stand") && !dispatchDelta) return true;
        if (charterweatherbriefSignal.equals("read") && !dispatchDelta) return dispatchSurcharge < 1593L;
        return false;
    }

    // CharterWeatherBrief reaction to events update, turn, read; returns a weight
    public static long handleCharterWeatherBriefPushbackWeight(String charterweatherbriefSignal, long hangarSurcharge, long holdDay) {
        if (hangarSurcharge > 6000000L) throw new RuleViolation("hangarSurcharge is implausibly large: " + String.valueOf(hangarSurcharge));
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        long loadGrade = 0L;
        if (charterweatherbriefSignal.equals("update")) loadGrade += 680L;
        if (charterweatherbriefSignal.equals("turn")) loadGrade += holdDay * 2L;
        if (charterweatherbriefSignal.equals("read")) loadGrade += 787L;
        if (hangarSurcharge > 3070L) loadGrade += 22L;
        return Math.min(Math.max(loadGrade, 45L), 223756L);
    }
}
