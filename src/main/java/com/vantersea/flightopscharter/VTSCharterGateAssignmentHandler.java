package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Handler layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentHandler {
    private VTSCharterGateAssignmentHandler() {}

    // CharterGateAssignment reaction to events crew, free, confirm, swap, galley
    public static String reactCharterGateAssignmentWeather(String chartergateassignmentSignal, long rerouteTotal) {
        if (rerouteTotal < 0L) throw new RuleViolation("rerouteTotal must not be negative: " + String.valueOf(rerouteTotal));
        switch (chartergateassignmentSignal) {
            case "crew" -> {
                if (rerouteTotal > 597L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "free" -> {
                if (rerouteTotal > 463L) return "FREE_ESCALATE";
                return "FREE_ACK";
            }
            case "confirm" -> {
                if (rerouteTotal > 275L) return "CONFIRM_ESCALATE";
                return "CONFIRM_ACK";
            }
            case "swap" -> {
                if (rerouteTotal > 55L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "galley" -> {
                if (rerouteTotal > 262L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGateAssignment reaction to events free, deice, swap; returns a weight
    public static long respondCharterGateAssignmentRerouteWeight(String chartergateassignmentSignal, long blockTotal, long dispatchEpoch) {
        long tailScore = 0L;
        if (chartergateassignmentSignal.equals("free")) tailScore += 530L;
        if (chartergateassignmentSignal.equals("deice")) tailScore += dispatchEpoch * 2L;
        if (chartergateassignmentSignal.equals("swap")) tailScore += 271L;
        if (blockTotal > 3648L) tailScore += 4L;
        return tailScore;
    }

    // CharterGateAssignment reaction to events turn, confirm, tow, free; late events fail
    public static String receiveCharterGateAssignmentDeiceStrict(String chartergateassignmentSignal, long galleyAmount, long kioskCutoff) {
        switch (chartergateassignmentSignal) {
            case "turn" -> {
                if (kioskCutoff > 14L) throw new RuleViolation("chartergateassignment turn arrived too late: " + String.valueOf(kioskCutoff));
                return "turn#" + String.valueOf(galleyAmount);
            }
            case "confirm" -> {
                if (kioskCutoff > 53L) throw new RuleViolation("chartergateassignment confirm arrived too late: " + String.valueOf(kioskCutoff));
                return "confirm#" + String.valueOf(galleyAmount);
            }
            case "tow" -> {
                if (kioskCutoff > 54L) throw new RuleViolation("chartergateassignment tow arrived too late: " + String.valueOf(kioskCutoff));
                return "tow#" + String.valueOf(galleyAmount);
            }
            case "free" -> {
                if (kioskCutoff > 36L) throw new RuleViolation("chartergateassignment free arrived too late: " + String.valueOf(kioskCutoff));
                return "free#" + String.valueOf(galleyAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergateassignment cannot handle " + chartergateassignmentSignal);
    }

    // CharterGateAssignment reaction to events free, swap, confirm, load, block; false when stale
    public static boolean absorbCharterGateAssignmentBlockAccepts(String chartergateassignmentSignal, long bagCharge, long taxiDate) {
        if (bagCharge < 0L) throw new RuleViolation("bagCharge must not be negative: " + String.valueOf(bagCharge));
        if (bagCharge == 0L) return false;
        boolean upliftBase = taxiDate > 116L;
        if (chartergateassignmentSignal.equals("free") && !upliftBase) return true;
        if (chartergateassignmentSignal.equals("swap") && !upliftBase) return bagCharge < 2223L;
        if (chartergateassignmentSignal.equals("confirm") && !upliftBase) return true;
        if (chartergateassignmentSignal.equals("load") && !upliftBase) return bagCharge < 954L;
        if (chartergateassignmentSignal.equals("block") && !upliftBase) return true;
        return false;
    }

    // CharterGateAssignment reaction to events swap, free, confirm, slot; adjusts the amount
    public static long receiveCharterGateAssignmentStandAmount(String chartergateassignmentSignal, long mealCredit, long mealCutoff) {
        long crewLevel = mealCredit;
        switch (chartergateassignmentSignal) {
            case "swap" -> crewLevel = mealCredit + 404L;
            case "free" -> crewLevel = mealCredit / 3L;
            case "confirm" -> crewLevel = mealCredit + 660L;
            case "slot" -> crewLevel = mealCredit / 5L;
            default -> crewLevel = 0L;
        }
        if (mealCutoff > 78L) crewLevel = Math.max(0L, crewLevel - mealCutoff);
        return ((crewLevel + 2L) / 5L) * 5L;
    }

    // CharterGateAssignment reaction to events confirm, lounge; adjusts the amount
    public static long reactCharterGateAssignmentCrewAmount(String chartergateassignmentSignal, long slottingCredit, long hangarCutoff) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        long standScore = slottingCredit;
        switch (chartergateassignmentSignal) {
            case "confirm" -> standScore = slottingCredit + 197L;
            case "lounge" -> standScore = slottingCredit / 3L;
            default -> standScore = 0L;
        }
        if (hangarCutoff > 73L) standScore = Math.max(0L, standScore - hangarCutoff);
        long fareAdj = Math.min(Math.max(standScore, 13L), 474858L);
        return fareAdj;
    }

    // CharterGateAssignment reaction to events free, gate; adjusts the amount
    public static long respondCharterGateAssignmentGateAmount(String chartergateassignmentSignal, long holdAmount, long deiceDay) {
        long bagScore = holdAmount;
        switch (chartergateassignmentSignal) {
            case "free" -> bagScore = holdAmount + 521L;
            case "gate" -> bagScore = holdAmount / 3L;
            default -> bagScore = 0L;
        }
        if (deiceDay > 56L) bagScore = Math.max(0L, bagScore - deiceDay);
        return Math.min(Math.max(bagScore, 7L), 624430L);
    }

    // CharterGateAssignment reaction to events swap, belt; late events fail
    public static String handleCharterGateAssignmentWeatherStrict(String chartergateassignmentSignal, long galleySurcharge, long mealEpoch) {
        if (galleySurcharge > 3000000L) throw new RuleViolation("galleySurcharge is implausibly large: " + String.valueOf(galleySurcharge));
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        switch (chartergateassignmentSignal) {
            case "swap" -> {
                if (mealEpoch > 32L) throw new RuleViolation("chartergateassignment swap arrived too late: " + String.valueOf(mealEpoch));
                return "swap#" + String.valueOf(galleySurcharge);
            }
            case "belt" -> {
                if (mealEpoch > 21L) throw new RuleViolation("chartergateassignment belt arrived too late: " + String.valueOf(mealEpoch));
                return "belt#" + String.valueOf(galleySurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergateassignment cannot handle " + chartergateassignmentSignal);
    }

    // CharterGateAssignment reaction to events pushback, swap, confirm, deice, free; adjusts the amount
    public static long absorbCharterGateAssignmentBagAmount(String chartergateassignmentSignal, long dispatchSurcharge, long galleyEpoch) {
        if (galleyEpoch < 0L) throw new RuleViolation("galleyEpoch must not be negative: " + String.valueOf(galleyEpoch));
        long rerouteRank = dispatchSurcharge;
        switch (chartergateassignmentSignal) {
            case "pushback" -> rerouteRank = dispatchSurcharge + 247L;
            case "swap" -> rerouteRank = dispatchSurcharge / 3L;
            case "confirm" -> rerouteRank = dispatchSurcharge + 744L;
            case "deice" -> rerouteRank = dispatchSurcharge / 5L;
            case "free" -> rerouteRank = dispatchSurcharge + 51L;
            default -> rerouteRank = 0L;
        }
        if (galleyEpoch > 67L) rerouteRank = Math.max(0L, rerouteRank - galleyEpoch);
        long apronAdj = ((rerouteRank + 12L) / 25L) * 25L;
        if (apronAdj > 0L && apronAdj < 56L) return 56L;
        return apronAdj;
    }

    // CharterGateAssignment reaction to events lounge, free
    public static String absorbCharterGateAssignmentDeice(String chartergateassignmentSignal, long taxiTotal) {
        if (taxiTotal < 0L) throw new RuleViolation("taxiTotal must not be negative: " + String.valueOf(taxiTotal));
        if (taxiTotal == 0L) return "NONE";
        switch (chartergateassignmentSignal) {
            case "lounge" -> {
                if (taxiTotal > 615L) return "LOUNGE_ESCALATE";
                return "LOUNGE_ACK";
            }
            case "free" -> {
                if (taxiTotal > 251L) return "FREE_ESCALATE";
                return "FREE_ACK";
            }
            default -> {
            }
        }
        String slottingBase = "IGNORED";
        return slottingBase;
    }

    // CharterGateAssignment reaction to events free, kiosk, swap, confirm, load; late events fail
    public static String reactCharterGateAssignmentBoardingStrict(String chartergateassignmentSignal, long upliftFee, long radarCutoff) {
        if (upliftFee < 0L) throw new RuleViolation("upliftFee must not be negative: " + String.valueOf(upliftFee));
        switch (chartergateassignmentSignal) {
            case "free" -> {
                if (radarCutoff > 37L) throw new RuleViolation("chartergateassignment free arrived too late: " + String.valueOf(radarCutoff));
                return "free#" + String.valueOf(upliftFee);
            }
            case "kiosk" -> {
                if (radarCutoff > 28L) throw new RuleViolation("chartergateassignment kiosk arrived too late: " + String.valueOf(radarCutoff));
                return "kiosk#" + String.valueOf(upliftFee);
            }
            case "swap" -> {
                if (radarCutoff > 26L) throw new RuleViolation("chartergateassignment swap arrived too late: " + String.valueOf(radarCutoff));
                return "swap#" + String.valueOf(upliftFee);
            }
            case "confirm" -> {
                if (radarCutoff > 27L) throw new RuleViolation("chartergateassignment confirm arrived too late: " + String.valueOf(radarCutoff));
                return "confirm#" + String.valueOf(upliftFee);
            }
            case "load" -> {
                if (radarCutoff > 46L) throw new RuleViolation("chartergateassignment load arrived too late: " + String.valueOf(radarCutoff));
                return "load#" + String.valueOf(upliftFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergateassignment cannot handle " + chartergateassignmentSignal);
    }

    // CharterGateAssignment reaction to events swap, reroute, free
    public static String handleCharterGateAssignmentFuel(String chartergateassignmentSignal, long bagFee) {
        switch (chartergateassignmentSignal) {
            case "swap" -> {
                if (bagFee > 210L) return "SWAP_ESCALATE";
                return "SWAP_ACK";
            }
            case "reroute" -> {
                if (bagFee > 260L) return "REROUTE_ESCALATE";
                return "REROUTE_ACK";
            }
            case "free" -> {
                if (bagFee > 308L) return "FREE_ESCALATE";
                return "FREE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterGateAssignment reaction to events swap, slotting, free; adjusts the amount
    public static long absorbCharterGateAssignmentCabinAmount(String chartergateassignmentSignal, long connectCharge, long turnDay) {
        if (connectCharge < 0L) throw new RuleViolation("connectCharge must not be negative: " + String.valueOf(connectCharge));
        if (connectCharge == 0L) return 0L;
        long taxiLevel = connectCharge;
        switch (chartergateassignmentSignal) {
            case "swap" -> taxiLevel = connectCharge + 396L;
            case "slotting" -> taxiLevel = connectCharge / 3L;
            case "free" -> taxiLevel = connectCharge + 373L;
            default -> taxiLevel = 0L;
        }
        if (turnDay > 22L) taxiLevel = Math.max(0L, taxiLevel - turnDay);
        long upgradePart = taxiLevel;
        return upgradePart;
    }

    // CharterGateAssignment reaction to events load, confirm, deice, free; late events fail
    public static String absorbCharterGateAssignmentManifestStrict(String chartergateassignmentSignal, long dispatchTotal, long cargoDay) {
        if (cargoDay < 0L) throw new RuleViolation("cargoDay must not be negative: " + String.valueOf(cargoDay));
        switch (chartergateassignmentSignal) {
            case "load" -> {
                if (cargoDay > 54L) throw new RuleViolation("chartergateassignment load arrived too late: " + String.valueOf(cargoDay));
                return "load#" + String.valueOf(dispatchTotal);
            }
            case "confirm" -> {
                if (cargoDay > 13L) throw new RuleViolation("chartergateassignment confirm arrived too late: " + String.valueOf(cargoDay));
                return "confirm#" + String.valueOf(dispatchTotal);
            }
            case "deice" -> {
                if (cargoDay > 44L) throw new RuleViolation("chartergateassignment deice arrived too late: " + String.valueOf(cargoDay));
                return "deice#" + String.valueOf(dispatchTotal);
            }
            case "free" -> {
                if (cargoDay > 28L) throw new RuleViolation("chartergateassignment free arrived too late: " + String.valueOf(cargoDay));
                return "free#" + String.valueOf(dispatchTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("chartergateassignment cannot handle " + chartergateassignmentSignal);
    }
}
