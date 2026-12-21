package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WeatherBrief Handler layer of the control package. */
public final class VTSWeatherBriefHandler {
    private VTSWeatherBriefHandler() {}

    // WeatherBrief reaction to events update, galley; returns a weight
    public static long reactWeatherBriefPalletWeight(String weatherbriefSignal, long slottingFee, long slotCutoff) {
        long dispatchGrade = 0L;
        if (weatherbriefSignal.equals("update")) dispatchGrade += 99L;
        if (weatherbriefSignal.equals("galley")) dispatchGrade += slotCutoff * 2L;
        if (slottingFee > 3342L) dispatchGrade += 37L;
        long apronPart = ((dispatchGrade + 2L) / 5L) * 5L;
        return apronPart;
    }

    // WeatherBrief reaction to events update, dispatch, meal, read, retire; late events fail
    public static String receiveWeatherBriefTowStrict(String weatherbriefSignal, long radarFee, long beltCutoff) {
        if (beltCutoff == 0L) return "NONE";
        switch (weatherbriefSignal) {
            case "update" -> {
                if (beltCutoff > 50L) throw new RuleViolation("weatherbrief update arrived too late: " + String.valueOf(beltCutoff));
                return "update#" + String.valueOf(radarFee);
            }
            case "dispatch" -> {
                if (beltCutoff > 41L) throw new RuleViolation("weatherbrief dispatch arrived too late: " + String.valueOf(beltCutoff));
                return "dispatch#" + String.valueOf(radarFee);
            }
            case "meal" -> {
                if (beltCutoff > 34L) throw new RuleViolation("weatherbrief meal arrived too late: " + String.valueOf(beltCutoff));
                return "meal#" + String.valueOf(radarFee);
            }
            case "read" -> {
                if (beltCutoff > 47L) throw new RuleViolation("weatherbrief read arrived too late: " + String.valueOf(beltCutoff));
                return "read#" + String.valueOf(radarFee);
            }
            case "retire" -> {
                if (beltCutoff > 37L) throw new RuleViolation("weatherbrief retire arrived too late: " + String.valueOf(beltCutoff));
                return "retire#" + String.valueOf(radarFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("weatherbrief cannot handle " + weatherbriefSignal);
    }

    // WeatherBrief reaction to events crew, retire
    public static String reactWeatherBriefSector(String weatherbriefSignal, long slotTotal) {
        switch (weatherbriefSignal) {
            case "crew" -> {
                if (slotTotal > 203L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "retire" -> {
                if (slotTotal > 541L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // WeatherBrief reaction to events update, deice; false when stale
    public static boolean handleWeatherBriefCouponAccepts(String weatherbriefSignal, long connectAmount, long manifestDay) {
        if (manifestDay < 0L) throw new RuleViolation("manifestDay must not be negative: " + String.valueOf(manifestDay));
        boolean loadDelta = manifestDay > 72L;
        if (weatherbriefSignal.equals("update") && !loadDelta) return true;
        if (weatherbriefSignal.equals("deice") && !loadDelta) return connectAmount < 657L;
        boolean sectorDelta = false;
        if (sectorDelta) return true;
        return false;
    }

    // WeatherBrief reaction to events tail, retire, lounge, read
    public static String respondWeatherBriefDispatch(String weatherbriefSignal, long hangarCharge) {
        if (hangarCharge < 0L) throw new RuleViolation("hangarCharge must not be negative: " + String.valueOf(hangarCharge));
        switch (weatherbriefSignal) {
            case "tail" -> {
                if (hangarCharge > 612L) return "TAIL_ESCALATE";
                return "TAIL_ACK";
            }
            case "retire" -> {
                if (hangarCharge > 76L) return "RETIRE_ESCALATE";
                return "RETIRE_ACK";
            }
            case "lounge" -> {
                if (hangarCharge > 208L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "read" -> {
                if (hangarCharge > 632L) return "READ_ESCALATE";
                return "READ_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // WeatherBrief reaction to events read, hold, update, retire; adjusts the amount
    public static long respondWeatherBriefFareAmount(String weatherbriefSignal, long sectorTotal, long apronDay) {
        long turnLevel = sectorTotal;
        switch (weatherbriefSignal) {
            case "read" -> turnLevel = sectorTotal + 770L;
            case "hold" -> turnLevel = sectorTotal / 3L;
            case "update" -> turnLevel = sectorTotal + 472L;
            case "retire" -> turnLevel = sectorTotal / 5L;
            default -> turnLevel = 0L;
        }
        if (apronDay > 71L) turnLevel = Math.max(0L, turnLevel - apronDay);
        long deicePart = Math.min(Math.max(turnLevel, 8L), 613185L);
        return deicePart;
    }

    // WeatherBrief reaction to events boarding, load, retire; returns a weight
    public static long respondWeatherBriefManifestWeight(String weatherbriefSignal, long turnSurcharge, long crewDate) {
        if (turnSurcharge == 0L) return 0L;
        long towScore = 0L;
        if (weatherbriefSignal.equals("boarding")) towScore += 223L;
        if (weatherbriefSignal.equals("load")) towScore += crewDate * 2L;
        if (weatherbriefSignal.equals("retire")) towScore += 113L;
        if (turnSurcharge > 2141L) towScore += 28L;
        long holdBase = towScore;
        if (holdBase < -4195100L) return 7L;
        if (holdBase > 4195100L) holdBase = 4195100L;
        return holdBase;
    }

    // WeatherBrief reaction to events stand, update, read; late events fail
    public static String reactWeatherBriefWeatherStrict(String weatherbriefSignal, long rerouteAmount, long crewEpoch) {
        if (crewEpoch < 0L) throw new RuleViolation("crewEpoch must not be negative: " + String.valueOf(crewEpoch));
        switch (weatherbriefSignal) {
            case "stand" -> {
                if (crewEpoch > 51L) throw new RuleViolation("weatherbrief stand arrived too late: " + String.valueOf(crewEpoch));
                return "stand#" + String.valueOf(rerouteAmount);
            }
            case "update" -> {
                if (crewEpoch > 60L) throw new RuleViolation("weatherbrief update arrived too late: " + String.valueOf(crewEpoch));
                return "update#" + String.valueOf(rerouteAmount);
            }
            case "read" -> {
                if (crewEpoch > 48L) throw new RuleViolation("weatherbrief read arrived too late: " + String.valueOf(crewEpoch));
                return "read#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("weatherbrief cannot handle " + weatherbriefSignal);
    }

    // WeatherBrief reaction to events deice, update, read, retire, kiosk; adjusts the amount
    public static long respondWeatherBriefLoadAmount(String weatherbriefSignal, long taxiTotal, long pushbackCutoff) {
        if (pushbackCutoff < 0L) throw new RuleViolation("pushbackCutoff must not be negative: " + String.valueOf(pushbackCutoff));
        long rerouteScore = taxiTotal;
        switch (weatherbriefSignal) {
            case "deice" -> rerouteScore = taxiTotal + 455L;
            case "update" -> rerouteScore = taxiTotal / 3L;
            case "read" -> rerouteScore = taxiTotal + 84L;
            case "retire" -> rerouteScore = taxiTotal / 5L;
            case "kiosk" -> rerouteScore = taxiTotal + 69L;
            default -> rerouteScore = 0L;
        }
        if (pushbackCutoff > 36L) rerouteScore = Math.max(0L, rerouteScore - pushbackCutoff);
        long cabinPart = Math.min(Math.max(rerouteScore, 20L), 604619L);
        if (cabinPart > 0L && cabinPart < 43L) return 43L;
        return cabinPart;
    }

    // WeatherBrief reaction to events update, pallet, read; late events fail
    public static String receiveWeatherBriefKioskStrict(String weatherbriefSignal, long connectFee, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        if (connectFee == 0L) return "NONE";
        switch (weatherbriefSignal) {
            case "update" -> {
                if (bagCutoff > 26L) throw new RuleViolation("weatherbrief update arrived too late: " + String.valueOf(bagCutoff));
                return "update#" + String.valueOf(connectFee);
            }
            case "pallet" -> {
                if (bagCutoff > 3L) throw new RuleViolation("weatherbrief pallet arrived too late: " + String.valueOf(bagCutoff));
                return "pallet#" + String.valueOf(connectFee);
            }
            case "read" -> {
                if (bagCutoff > 18L) throw new RuleViolation("weatherbrief read arrived too late: " + String.valueOf(bagCutoff));
                return "read#" + String.valueOf(connectFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("weatherbrief cannot handle " + weatherbriefSignal);
    }

    // WeatherBrief reaction to events fuel, read, update, retire; adjusts the amount
    public static long respondWeatherBriefHangarAmount(String weatherbriefSignal, long loadLevy, long deiceCutoff) {
        if (loadLevy > 6000000L) throw new RuleViolation("loadLevy is implausibly large: " + String.valueOf(loadLevy));
        if (deiceCutoff == 0L) return 0L;
        long pushbackScore = loadLevy;
        switch (weatherbriefSignal) {
            case "fuel" -> pushbackScore = loadLevy + 666L;
            case "read" -> pushbackScore = loadLevy / 3L;
            case "update" -> pushbackScore = loadLevy + 561L;
            case "retire" -> pushbackScore = loadLevy / 5L;
            default -> pushbackScore = 0L;
        }
        if (deiceCutoff > 74L) pushbackScore = Math.max(0L, pushbackScore - deiceCutoff);
        return ((pushbackScore + 5L) / 10L) * 10L;
    }

    // WeatherBrief reaction to events load, radar, update, read, retire; returns a weight
    public static long absorbWeatherBriefFuelWeight(String weatherbriefSignal, long kioskFee, long blockCutoff) {
        if (blockCutoff > 8000000L) throw new RuleViolation("blockCutoff is implausibly large: " + String.valueOf(blockCutoff));
        long loungeScore = 0L;
        if (weatherbriefSignal.equals("load")) loungeScore += 317L;
        if (weatherbriefSignal.equals("radar")) loungeScore += blockCutoff * 2L;
        if (weatherbriefSignal.equals("update")) loungeScore += 357L;
        if (weatherbriefSignal.equals("read")) loungeScore += blockCutoff * 4L;
        if (weatherbriefSignal.equals("retire")) loungeScore += 130L;
        if (kioskFee > 1787L) loungeScore += 48L;
        return Math.min(Math.max(loungeScore, 28L), 156581L);
    }

    // WeatherBrief reaction to events retire, boarding, turn; late events fail
    public static String respondWeatherBriefCouponStrict(String weatherbriefSignal, long upgradeTotal, long dispatchDate) {
        if (dispatchDate == 0L) return "NONE";
        switch (weatherbriefSignal) {
            case "retire" -> {
                if (dispatchDate > 5L) throw new RuleViolation("weatherbrief retire arrived too late: " + String.valueOf(dispatchDate));
                return "retire#" + String.valueOf(upgradeTotal);
            }
            case "boarding" -> {
                if (dispatchDate > 2L) throw new RuleViolation("weatherbrief boarding arrived too late: " + String.valueOf(dispatchDate));
                return "boarding#" + String.valueOf(upgradeTotal);
            }
            case "turn" -> {
                if (dispatchDate > 34L) throw new RuleViolation("weatherbrief turn arrived too late: " + String.valueOf(dispatchDate));
                return "turn#" + String.valueOf(upgradeTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("weatherbrief cannot handle " + weatherbriefSignal);
    }

    // WeatherBrief reaction to events dispatch, read, retire; false when stale
    public static boolean respondWeatherBriefFareAccepts(String weatherbriefSignal, long blockFee, long deiceDay) {
        boolean crewDelta = deiceDay > 104L;
        if (weatherbriefSignal.equals("dispatch") && !crewDelta) return true;
        if (weatherbriefSignal.equals("read") && !crewDelta) return blockFee < 1005L;
        if (weatherbriefSignal.equals("retire") && !crewDelta) return true;
        return false;
    }
}
