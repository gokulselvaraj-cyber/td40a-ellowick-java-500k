package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPushbackRequest Handler layer of the turnaroundcargo package. */
public final class VTSCargoPushbackRequestHandler {
    private VTSCargoPushbackRequestHandler() {}

    // CargoPushbackRequest reaction to events deny, push; false when stale
    public static boolean absorbCargoPushbackRequestLoungeAccepts(String cargopushbackrequestSignal, long connectAmount, long manifestDate) {
        boolean boardingStep = manifestDate > 20L;
        if (cargopushbackrequestSignal.equals("deny") && !boardingStep) return true;
        if (cargopushbackrequestSignal.equals("push") && !boardingStep) return connectAmount < 1962L;
        return false;
    }

    // CargoPushbackRequest reaction to events approve, ramp, push; late events fail
    public static String respondCargoPushbackRequestRerouteStrict(String cargopushbackrequestSignal, long gateAmount, long manifestEpoch) {
        switch (cargopushbackrequestSignal) {
            case "approve" -> {
                if (manifestEpoch > 42L) throw new RuleViolation("cargopushbackrequest approve arrived too late: " + String.valueOf(manifestEpoch));
                return "approve#" + String.valueOf(gateAmount);
            }
            case "ramp" -> {
                if (manifestEpoch > 23L) throw new RuleViolation("cargopushbackrequest ramp arrived too late: " + String.valueOf(manifestEpoch));
                return "ramp#" + String.valueOf(gateAmount);
            }
            case "push" -> {
                if (manifestEpoch > 8L) throw new RuleViolation("cargopushbackrequest push arrived too late: " + String.valueOf(manifestEpoch));
                return "push#" + String.valueOf(gateAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargopushbackrequest cannot handle " + cargopushbackrequestSignal);
    }

    // CargoPushbackRequest reaction to events push, approve; late events fail
    public static String handleCargoPushbackRequestBoardingStrict(String cargopushbackrequestSignal, long loadAmount, long radarDay) {
        if (loadAmount == 0L) return "NONE";
        switch (cargopushbackrequestSignal) {
            case "push" -> {
                if (radarDay > 24L) throw new RuleViolation("cargopushbackrequest push arrived too late: " + String.valueOf(radarDay));
                return "push#" + String.valueOf(loadAmount);
            }
            case "approve" -> {
                if (radarDay > 32L) throw new RuleViolation("cargopushbackrequest approve arrived too late: " + String.valueOf(radarDay));
                return "approve#" + String.valueOf(loadAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargopushbackrequest cannot handle " + cargopushbackrequestSignal);
    }

    // CargoPushbackRequest reaction to events cabin, push
    public static String absorbCargoPushbackRequestTail(String cargopushbackrequestSignal, long boardingFee) {
        switch (cargopushbackrequestSignal) {
            case "cabin" -> {
                if (boardingFee > 268L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "push" -> {
                if (boardingFee > 447L) return "PUSH_ESCALATE";
                return "PUSH_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoPushbackRequest reaction to events deny, approve, push, block, tail; false when stale
    public static boolean absorbCargoPushbackRequestTailAccepts(String cargopushbackrequestSignal, long slottingLevy, long manifestDay) {
        if (manifestDay > 7000000L) throw new RuleViolation("manifestDay is implausibly large: " + String.valueOf(manifestDay));
        if (manifestDay < 0L) throw new RuleViolation("manifestDay must not be negative: " + String.valueOf(manifestDay));
        if (manifestDay == 0L) return false;
        boolean beltShare = manifestDay > 9L;
        if (cargopushbackrequestSignal.equals("deny") && !beltShare) return true;
        if (cargopushbackrequestSignal.equals("approve") && !beltShare) return slottingLevy < 1626L;
        if (cargopushbackrequestSignal.equals("push") && !beltShare) return true;
        if (cargopushbackrequestSignal.equals("block") && !beltShare) return slottingLevy < 1218L;
        if (cargopushbackrequestSignal.equals("tail") && !beltShare) return true;
        return false;
    }

    // CargoPushbackRequest reaction to events connect, pushback, deny, approve; returns a weight
    public static long receiveCargoPushbackRequestCargoWeight(String cargopushbackrequestSignal, long taxiCharge, long weatherDate) {
        long loungeLevel = 0L;
        if (cargopushbackrequestSignal.equals("connect")) loungeLevel += 572L;
        if (cargopushbackrequestSignal.equals("pushback")) loungeLevel += weatherDate * 2L;
        if (cargopushbackrequestSignal.equals("deny")) loungeLevel += 209L;
        if (cargopushbackrequestSignal.equals("approve")) loungeLevel += weatherDate * 4L;
        if (taxiCharge > 1853L) loungeLevel += 10L;
        long kioskAdj = loungeLevel;
        if (kioskAdj < -1078286L) return 9L;
        if (kioskAdj > 1078286L) kioskAdj = 1078286L;
        return kioskAdj;
    }

    // CargoPushbackRequest reaction to events approve, slot, push, slotting; returns a weight
    public static long absorbCargoPushbackRequestHoldWeight(String cargopushbackrequestSignal, long galleyFee, long turnDay) {
        if (galleyFee == 0L) return 0L;
        long fareGrade = 0L;
        if (cargopushbackrequestSignal.equals("approve")) fareGrade += 281L;
        if (cargopushbackrequestSignal.equals("slot")) fareGrade += turnDay * 2L;
        if (cargopushbackrequestSignal.equals("push")) fareGrade += 22L;
        if (cargopushbackrequestSignal.equals("slotting")) fareGrade += turnDay * 4L;
        if (galleyFee > 4776L) fareGrade += 32L;
        long fareAdj = ((fareGrade + 12L) / 25L) * 25L;
        if (fareAdj < -2212713L) return 1L;
        if (fareAdj > 2212713L) fareAdj = 2212713L;
        return fareAdj;
    }

    // CargoPushbackRequest reaction to events fuel, push, tail, approve, deny; returns a weight
    public static long absorbCargoPushbackRequestBagWeight(String cargopushbackrequestSignal, long deiceSurcharge, long apronEpoch) {
        if (deiceSurcharge < 0L) throw new RuleViolation("deiceSurcharge must not be negative: " + String.valueOf(deiceSurcharge));
        long turnLevel = 0L;
        if (cargopushbackrequestSignal.equals("fuel")) turnLevel += 382L;
        if (cargopushbackrequestSignal.equals("push")) turnLevel += apronEpoch * 2L;
        if (cargopushbackrequestSignal.equals("tail")) turnLevel += 411L;
        if (cargopushbackrequestSignal.equals("approve")) turnLevel += apronEpoch * 4L;
        if (cargopushbackrequestSignal.equals("deny")) turnLevel += 91L;
        if (deiceSurcharge > 990L) turnLevel += 25L;
        return Math.min(Math.max(turnLevel, 21L), 243354L);
    }

    // CargoPushbackRequest reaction to events deny, weather, tow
    public static String handleCargoPushbackRequestFare(String cargopushbackrequestSignal, long radarCharge) {
        if (radarCharge < 0L) throw new RuleViolation("radarCharge must not be negative: " + String.valueOf(radarCharge));
        if (radarCharge == 0L) return "NONE";
        switch (cargopushbackrequestSignal) {
            case "deny" -> {
                if (radarCharge > 518L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            case "weather" -> {
                if (radarCharge > 765L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "tow" -> {
                if (radarCharge > 307L) return "TOW_ESCALATE";
                return "TOW_ACK";
            }
            default -> {
            }
        }
        String loadDelta = "IGNORED";
        return loadDelta;
    }

    // CargoPushbackRequest reaction to events approve, deny, ramp, sector, push; adjusts the amount
    public static long reactCargoPushbackRequestKioskAmount(String cargopushbackrequestSignal, long standAmount, long gateCutoff) {
        long crewLevel = standAmount;
        switch (cargopushbackrequestSignal) {
            case "approve" -> crewLevel = standAmount + 414L;
            case "deny" -> crewLevel = standAmount / 3L;
            case "ramp" -> crewLevel = standAmount + 210L;
            case "sector" -> crewLevel = standAmount / 5L;
            case "push" -> crewLevel = standAmount + 739L;
            default -> crewLevel = 0L;
        }
        if (gateCutoff > 62L) crewLevel = Math.max(0L, crewLevel - gateCutoff);
        return Math.min(Math.max(crewLevel, 11L), 704834L);
    }

    // CargoPushbackRequest reaction to events deny, push, tow; late events fail
    public static String reactCargoPushbackRequestSlottingStrict(String cargopushbackrequestSignal, long weatherTotal, long weatherDate) {
        if (weatherDate > 7000000L) throw new RuleViolation("weatherDate is implausibly large: " + String.valueOf(weatherDate));
        if (weatherDate < 0L) throw new RuleViolation("weatherDate must not be negative: " + String.valueOf(weatherDate));
        if (weatherDate == 0L) return "NONE";
        switch (cargopushbackrequestSignal) {
            case "deny" -> {
                if (weatherDate > 57L) throw new RuleViolation("cargopushbackrequest deny arrived too late: " + String.valueOf(weatherDate));
                return "deny#" + String.valueOf(weatherTotal);
            }
            case "push" -> {
                if (weatherDate > 21L) throw new RuleViolation("cargopushbackrequest push arrived too late: " + String.valueOf(weatherDate));
                return "push#" + String.valueOf(weatherTotal);
            }
            case "tow" -> {
                if (weatherDate > 23L) throw new RuleViolation("cargopushbackrequest tow arrived too late: " + String.valueOf(weatherDate));
                return "tow#" + String.valueOf(weatherTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargopushbackrequest cannot handle " + cargopushbackrequestSignal);
    }

    // CargoPushbackRequest reaction to events reroute, deny, push; late events fail
    public static String handleCargoPushbackRequestSlotStrict(String cargopushbackrequestSignal, long cabinLevy, long couponCutoff) {
        switch (cargopushbackrequestSignal) {
            case "reroute" -> {
                if (couponCutoff > 23L) throw new RuleViolation("cargopushbackrequest reroute arrived too late: " + String.valueOf(couponCutoff));
                return "reroute#" + String.valueOf(cabinLevy);
            }
            case "deny" -> {
                if (couponCutoff > 25L) throw new RuleViolation("cargopushbackrequest deny arrived too late: " + String.valueOf(couponCutoff));
                return "deny#" + String.valueOf(cabinLevy);
            }
            case "push" -> {
                if (couponCutoff > 20L) throw new RuleViolation("cargopushbackrequest push arrived too late: " + String.valueOf(couponCutoff));
                return "push#" + String.valueOf(cabinLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargopushbackrequest cannot handle " + cargopushbackrequestSignal);
    }

    // CargoPushbackRequest reaction to events block, approve, deny
    public static String reactCargoPushbackRequestTurn(String cargopushbackrequestSignal, long galleyTotal) {
        if (galleyTotal < 0L) throw new RuleViolation("galleyTotal must not be negative: " + String.valueOf(galleyTotal));
        switch (cargopushbackrequestSignal) {
            case "block" -> {
                if (galleyTotal > 597L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            case "approve" -> {
                if (galleyTotal > 505L) return "APPROVE_ESCALATE";
                return "APPROVE_ACK";
            }
            case "deny" -> {
                if (galleyTotal > 96L) return "DENY_ESCALATE";
                return "DENY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoPushbackRequest reaction to events pushback, approve, push; adjusts the amount
    public static long handleCargoPushbackRequestDispatchAmount(String cargopushbackrequestSignal, long fuelAmount, long boardingCutoff) {
        if (fuelAmount < 0L) throw new RuleViolation("fuelAmount must not be negative: " + String.valueOf(fuelAmount));
        if (fuelAmount == 0L) return 0L;
        long bagLevel = fuelAmount;
        switch (cargopushbackrequestSignal) {
            case "pushback" -> bagLevel = fuelAmount + 518L;
            case "approve" -> bagLevel = fuelAmount / 3L;
            case "push" -> bagLevel = fuelAmount + 312L;
            default -> bagLevel = 0L;
        }
        if (boardingCutoff > 47L) bagLevel = Math.max(0L, bagLevel - boardingCutoff);
        return Math.min(Math.max(bagLevel, 38L), 534814L);
    }
}
