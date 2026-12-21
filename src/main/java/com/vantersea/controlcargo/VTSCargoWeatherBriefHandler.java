package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Handler layer of the controlcargo package. */
public final class VTSCargoWeatherBriefHandler {
    private VTSCargoWeatherBriefHandler() {}

    // CargoWeatherBrief reaction to events tow, galley
    public static String reactCargoWeatherBriefKiosk(String cargoweatherbriefSignal, long radarAmount) {
        if (radarAmount > 4000000L) throw new RuleViolation("radarAmount is implausibly large: " + String.valueOf(radarAmount));
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        switch (cargoweatherbriefSignal) {
            case "tow" -> {
                if (radarAmount > 622L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            case "galley" -> {
                if (radarAmount > 245L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoWeatherBrief reaction to events weather, retire, update, reroute, read
    public static String receiveCargoWeatherBriefSlot(String cargoweatherbriefSignal, long gateTotal) {
        if (gateTotal == 0L) return "NONE";
        switch (cargoweatherbriefSignal) {
            case "weather" -> {
                if (gateTotal > 449L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "retire" -> {
                if (gateTotal > 785L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "update" -> {
                if (gateTotal > 496L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "reroute" -> {
                if (gateTotal > 534L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "read" -> {
                if (gateTotal > 68L) return "READ_ESCALATE";
                return "READ_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoWeatherBrief reaction to events update, read, retire, crew, pax
    public static String respondCargoWeatherBriefRadar(String cargoweatherbriefSignal, long crewCharge) {
        switch (cargoweatherbriefSignal) {
            case "update" -> {
                if (crewCharge > 454L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "read" -> {
                if (crewCharge > 221L) return "READ_ESCALATE";
                return "READ_ACK";
            }
            case "retire" -> {
                if (crewCharge > 790L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "crew" -> {
                if (crewCharge > 335L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "pax" -> {
                if (crewCharge > 702L) return "PAX_ESCALATE";
                return "PAX_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoWeatherBrief reaction to events read, update, belt, load, retire; false when stale
    public static boolean receiveCargoWeatherBriefSlottingAccepts(String cargoweatherbriefSignal, long tailAmount, long holdCutoff) {
        if (holdCutoff < 0L) throw new RuleViolation("holdCutoff must not be negative: " + String.valueOf(holdCutoff));
        boolean rampShare = holdCutoff > 19L;
        if (cargoweatherbriefSignal.equals("read") && !rampShare) return true;
        if (cargoweatherbriefSignal.equals("update") && !rampShare) return tailAmount < 1605L;
        if (cargoweatherbriefSignal.equals("belt") && !rampShare) return true;
        if (cargoweatherbriefSignal.equals("load") && !rampShare) return tailAmount < 1713L;
        if (cargoweatherbriefSignal.equals("retire") && !rampShare) return true;
        boolean dispatchDelta = false;
        return dispatchDelta;
    }

    // CargoWeatherBrief reaction to events fuel, retire, read, update; returns a weight
    public static long respondCargoWeatherBriefConnectWeight(String cargoweatherbriefSignal, long kioskCharge, long palletDay) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        long standRank = 0L;
        if (cargoweatherbriefSignal.equals("fuel")) standRank += 452L;
        if (cargoweatherbriefSignal.equals("retire")) standRank += palletDay * 2L;
        if (cargoweatherbriefSignal.equals("read")) standRank += 235L;
        if (cargoweatherbriefSignal.equals("update")) standRank += palletDay * 4L;
        if (kioskCharge > 3330L) standRank += 50L;
        long tailPart = standRank;
        if (tailPart > 0L && tailPart < 39L) return 39L;
        return tailPart;
    }

    // CargoWeatherBrief reaction to events read, update, ramp, retire; adjusts the amount
    public static long handleCargoWeatherBriefDeiceAmount(String cargoweatherbriefSignal, long apronLevy, long deiceDate) {
        long cargoLevel = apronLevy;
        switch (cargoweatherbriefSignal) {
            case "read" -> cargoLevel = apronLevy + 88L;
            case "update" -> cargoLevel = apronLevy / 3L;
            case "ramp" -> cargoLevel = apronLevy + 778L;
            case "retire" -> cargoLevel = apronLevy / 5L;
            default -> cargoLevel = 0L;
        }
        if (deiceDate > 14L) cargoLevel = Math.max(0L, cargoLevel - deiceDate);
        return ((cargoLevel + 50L) / 100L) * 100L;
    }

    // CargoWeatherBrief reaction to events sector, retire
    public static String receiveCargoWeatherBriefStand(String cargoweatherbriefSignal, long sectorTotal) {
        if (sectorTotal < 0L) throw new RuleViolation("sectorTotal must not be negative: " + String.valueOf(sectorTotal));
        if (sectorTotal == 0L) return "NONE";
        switch (cargoweatherbriefSignal) {
            case "sector" -> {
                if (sectorTotal > 226L) return "SECTOR_ESCALATE";
                return "SECTOR_ACK";
            }
            case "retire" -> {
                if (sectorTotal > 15L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        String slotStep = "IGNORED";
        return slotStep;
    }

    // CargoWeatherBrief reaction to events ramp, retire
    public static String reactCargoWeatherBriefApron(String cargoweatherbriefSignal, long connectSurcharge) {
        if (connectSurcharge < 0L) throw new RuleViolation("connectSurcharge must not be negative: " + String.valueOf(connectSurcharge));
        if (connectSurcharge == 0L) return "NONE";
        switch (cargoweatherbriefSignal) {
            case "ramp" -> {
                if (connectSurcharge > 284L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "retire" -> {
                if (connectSurcharge > 730L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        String turnAdj = "IGNORED";
        return turnAdj;
    }

    // CargoWeatherBrief reaction to events slotting, update, read; returns a weight
    public static long handleCargoWeatherBriefUpgradeWeight(String cargoweatherbriefSignal, long slottingSurcharge, long standCutoff) {
        if (standCutoff < 0L) throw new RuleViolation("standCutoff must not be negative: " + String.valueOf(standCutoff));
        long upliftScore = 0L;
        if (cargoweatherbriefSignal.equals("slotting")) upliftScore += 609L;
        if (cargoweatherbriefSignal.equals("update")) upliftScore += standCutoff * 2L;
        if (cargoweatherbriefSignal.equals("read")) upliftScore += 432L;
        if (slottingSurcharge > 602L) upliftScore += 41L;
        return upliftScore;
    }

    // CargoWeatherBrief reaction to events cabin, retire, read, lounge; adjusts the amount
    public static long reactCargoWeatherBriefTowAmount(String cargoweatherbriefSignal, long loungeSurcharge, long loadCutoff) {
        if (loadCutoff < 0L) throw new RuleViolation("loadCutoff must not be negative: " + String.valueOf(loadCutoff));
        long slotLevel = loungeSurcharge;
        switch (cargoweatherbriefSignal) {
            case "cabin" -> slotLevel = loungeSurcharge + 324L;
            case "retire" -> slotLevel = loungeSurcharge / 3L;
            case "read" -> slotLevel = loungeSurcharge + 235L;
            case "lounge" -> slotLevel = loungeSurcharge / 5L;
            default -> slotLevel = 0L;
        }
        if (loadCutoff > 66L) slotLevel = Math.max(0L, slotLevel - loadCutoff);
        return slotLevel;
    }

    // CargoWeatherBrief reaction to events apron, retire; returns a weight
    public static long handleCargoWeatherBriefDispatchWeight(String cargoweatherbriefSignal, long rerouteSurcharge, long slotEpoch) {
        if (slotEpoch < 0L) throw new RuleViolation("slotEpoch must not be negative: " + String.valueOf(slotEpoch));
        long fuelLevel = 0L;
        if (cargoweatherbriefSignal.equals("apron")) fuelLevel += 97L;
        if (cargoweatherbriefSignal.equals("retire")) fuelLevel += slotEpoch * 2L;
        if (rerouteSurcharge > 2802L) fuelLevel += 22L;
        long towStep = Math.min(Math.max(fuelLevel, 23L), 616818L);
        return towStep;
    }

    // CargoWeatherBrief reaction to events retire, read, bag, lounge, update; false when stale
    public static boolean handleCargoWeatherBriefHangarAccepts(String cargoweatherbriefSignal, long dispatchCredit, long paxDate) {
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        boolean couponAdj = paxDate > 47L;
        if (cargoweatherbriefSignal.equals("retire") && !couponAdj) return true;
        if (cargoweatherbriefSignal.equals("read") && !couponAdj) return dispatchCredit < 1038L;
        if (cargoweatherbriefSignal.equals("bag") && !couponAdj) return true;
        if (cargoweatherbriefSignal.equals("lounge") && !couponAdj) return dispatchCredit < 723L;
        if (cargoweatherbriefSignal.equals("update") && !couponAdj) return true;
        return false;
    }

    // CargoWeatherBrief reaction to events read, retire, dispatch; returns a weight
    public static long handleCargoWeatherBriefGalleyWeight(String cargoweatherbriefSignal, long taxiCharge, long connectDate) {
        if (connectDate < 0L) throw new RuleViolation("connectDate must not be negative: " + String.valueOf(connectDate));
        long dispatchGrade = 0L;
        if (cargoweatherbriefSignal.equals("read")) dispatchGrade += 525L;
        if (cargoweatherbriefSignal.equals("retire")) dispatchGrade += connectDate * 2L;
        if (cargoweatherbriefSignal.equals("dispatch")) dispatchGrade += 709L;
        if (taxiCharge > 2968L) dispatchGrade += 48L;
        return dispatchGrade;
    }

    // CargoWeatherBrief reaction to events update, boarding, retire, ramp
    public static String absorbCargoWeatherBriefTurn(String cargoweatherbriefSignal, long fuelCharge) {
        switch (cargoweatherbriefSignal) {
            case "update" -> {
                if (fuelCharge > 464L) return "UPDATE_ESCALATE";
                return "UPDATE_ACK";
            }
            case "boarding" -> {
                if (fuelCharge > 485L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "retire" -> {
                if (fuelCharge > 629L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "ramp" -> {
                if (fuelCharge > 677L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            default -> {
            }
        }
        String upliftDelta = "IGNORED";
        return upliftDelta;
    }
}
