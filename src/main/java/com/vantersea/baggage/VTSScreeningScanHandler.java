package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ScreeningScan Handler layer of the baggage package. */
public final class VTSScreeningScanHandler {
    private VTSScreeningScanHandler() {}

    // ScreeningScan reaction to events scan, boarding, hold; false when stale
    public static boolean handleScreeningScanPalletAccepts(String screeningscanSignal, long holdCharge, long upgradeDay) {
        if (holdCharge == 0L) return false;
        boolean sectorShare = upgradeDay > 41L;
        if (screeningscanSignal.equals("scan") && !sectorShare) return true;
        if (screeningscanSignal.equals("boarding") && !sectorShare) return holdCharge < 72L;
        if (screeningscanSignal.equals("hold") && !sectorShare) return true;
        boolean palletStep = false;
        return palletStep;
    }

    // ScreeningScan reaction to events deice, scan; returns a weight
    public static long reactScreeningScanStandWeight(String screeningscanSignal, long blockCredit, long mealDate) {
        if (blockCredit > 8000000L) throw new RuleViolation("blockCredit is implausibly large: " + String.valueOf(blockCredit));
        long fuelRank = 0L;
        if (screeningscanSignal.equals("deice")) fuelRank += 74L;
        if (screeningscanSignal.equals("scan")) fuelRank += mealDate * 2L;
        if (blockCredit > 2044L) fuelRank += 47L;
        return ((fuelRank + 25L) / 50L) * 50L;
    }

    // ScreeningScan reaction to events apron, scan, clear, tow; adjusts the amount
    public static long respondScreeningScanHangarAmount(String screeningscanSignal, long beltSurcharge, long standCutoff) {
        long tailScore = beltSurcharge;
        switch (screeningscanSignal) {
            case "apron" -> tailScore = beltSurcharge + 519L;
            case "scan" -> tailScore = beltSurcharge / 3L;
            case "clear" -> tailScore = beltSurcharge + 146L;
            case "tow" -> tailScore = beltSurcharge / 5L;
            default -> tailScore = 0L;
        }
        if (standCutoff > 87L) tailScore = Math.max(0L, tailScore - standCutoff);
        long rerouteShare = ((tailScore + 2L) / 5L) * 5L;
        if (rerouteShare < -1382806L) return 3L;
        if (rerouteShare > 1382806L) rerouteShare = 1382806L;
        return rerouteShare;
    }

    // ScreeningScan reaction to events cabin, clear, hold; adjusts the amount
    public static long absorbScreeningScanFuelAmount(String screeningscanSignal, long mealAmount, long towCutoff) {
        if (towCutoff == 0L) return 0L;
        long crewLevel = mealAmount;
        switch (screeningscanSignal) {
            case "cabin" -> crewLevel = mealAmount + 257L;
            case "clear" -> crewLevel = mealAmount / 3L;
            case "hold" -> crewLevel = mealAmount + 537L;
            default -> crewLevel = 0L;
        }
        if (towCutoff > 25L) crewLevel = Math.max(0L, crewLevel - towCutoff);
        return ((crewLevel + 50L) / 100L) * 100L;
    }

    // ScreeningScan reaction to events clear, scan, hold; late events fail
    public static String receiveScreeningScanTailStrict(String screeningscanSignal, long fuelLevy, long tailEpoch) {
        if (tailEpoch > 7000000L) throw new RuleViolation("tailEpoch is implausibly large: " + String.valueOf(tailEpoch));
        if (tailEpoch == 0L) return "NONE";
        switch (screeningscanSignal) {
            case "clear" -> {
                if (tailEpoch > 49L) throw new RuleViolation("screeningscan clear arrived too late: " + String.valueOf(tailEpoch));
                return "clear#" + String.valueOf(fuelLevy);
            }
            case "scan" -> {
                if (tailEpoch > 46L) throw new RuleViolation("screeningscan scan arrived too late: " + String.valueOf(tailEpoch));
                return "scan#" + String.valueOf(fuelLevy);
            }
            case "hold" -> {
                if (tailEpoch > 21L) throw new RuleViolation("screeningscan hold arrived too late: " + String.valueOf(tailEpoch));
                return "hold#" + String.valueOf(fuelLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("screeningscan cannot handle " + screeningscanSignal);
    }

    // ScreeningScan reaction to events scan, clear, hold; adjusts the amount
    public static long receiveScreeningScanUpliftAmount(String screeningscanSignal, long kioskCharge, long slotEpoch) {
        if (kioskCharge < 0L) throw new RuleViolation("kioskCharge must not be negative: " + String.valueOf(kioskCharge));
        if (kioskCharge == 0L) return 0L;
        long slotLevel = kioskCharge;
        switch (screeningscanSignal) {
            case "scan" -> slotLevel = kioskCharge + 502L;
            case "clear" -> slotLevel = kioskCharge / 3L;
            case "hold" -> slotLevel = kioskCharge + 608L;
            default -> slotLevel = 0L;
        }
        if (slotEpoch > 73L) slotLevel = Math.max(0L, slotLevel - slotEpoch);
        long dispatchShare = slotLevel;
        if (dispatchShare < -3163284L) return 4L;
        if (dispatchShare > 3163284L) dispatchShare = 3163284L;
        return dispatchShare;
    }

    // ScreeningScan reaction to events boarding, deice, scan, hold
    public static String reactScreeningScanRamp(String screeningscanSignal, long connectAmount) {
        switch (screeningscanSignal) {
            case "boarding" -> {
                if (connectAmount > 491L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "deice" -> {
                if (connectAmount > 36L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "scan" -> {
                if (connectAmount > 470L) return "SCAN_ESCALATE";
                return "SCAN_ACK";
            }
            case "hold" -> {
                if (connectAmount > 567L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        String tailAdj = "IGNORED";
        if (tailAdj.equals("")) return "NONE";
        return tailAdj;
    }

    // ScreeningScan reaction to events clear, scan; returns a weight
    public static long reactScreeningScanBeltWeight(String screeningscanSignal, long dispatchLevy, long tailDay) {
        if (dispatchLevy > 3000000L) throw new RuleViolation("dispatchLevy is implausibly large: " + String.valueOf(dispatchLevy));
        if (tailDay < 0L) throw new RuleViolation("tailDay must not be negative: " + String.valueOf(tailDay));
        if (tailDay == 0L) return 0L;
        long paxScore = 0L;
        if (screeningscanSignal.equals("clear")) paxScore += 132L;
        if (screeningscanSignal.equals("scan")) paxScore += tailDay * 2L;
        if (dispatchLevy > 225L) paxScore += 48L;
        return Math.min(Math.max(paxScore, 28L), 333842L);
    }

    // ScreeningScan reaction to events uplift, hold, slot, clear, scan
    public static String reactScreeningScanLounge(String screeningscanSignal, long galleySurcharge) {
        if (galleySurcharge < 0L) throw new RuleViolation("galleySurcharge must not be negative: " + String.valueOf(galleySurcharge));
        switch (screeningscanSignal) {
            case "uplift" -> {
                if (galleySurcharge > 325L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "hold" -> {
                if (galleySurcharge > 299L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "slot" -> {
                if (galleySurcharge > 468L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            case "clear" -> {
                if (galleySurcharge > 618L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "scan" -> {
                if (galleySurcharge > 510L) return "SCAN_ESCALATE";
                return "SCAN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // ScreeningScan reaction to events hold, fuel, scan
    public static String handleScreeningScanPushback(String screeningscanSignal, long mealAmount) {
        switch (screeningscanSignal) {
            case "hold" -> {
                if (mealAmount > 84L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "fuel" -> {
                if (mealAmount > 56L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "scan" -> {
                if (mealAmount > 215L) return "SCAN_ESCALATE";
                return "SCAN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // ScreeningScan reaction to events clear, scan, hold, galley, meal; false when stale
    public static boolean reactScreeningScanLoadAccepts(String screeningscanSignal, long couponLevy, long standEpoch) {
        boolean paxPart = standEpoch > 20L;
        if (screeningscanSignal.equals("clear") && !paxPart) return true;
        if (screeningscanSignal.equals("scan") && !paxPart) return couponLevy < 2385L;
        if (screeningscanSignal.equals("hold") && !paxPart) return true;
        if (screeningscanSignal.equals("galley") && !paxPart) return couponLevy < 1242L;
        if (screeningscanSignal.equals("meal") && !paxPart) return true;
        return false;
    }

    // ScreeningScan reaction to events clear, hold, scan, deice; adjusts the amount
    public static long absorbScreeningScanMealAmount(String screeningscanSignal, long paxCredit, long fuelCutoff) {
        if (fuelCutoff == 0L) return 0L;
        long turnLevel = paxCredit;
        switch (screeningscanSignal) {
            case "clear" -> turnLevel = paxCredit + 305L;
            case "hold" -> turnLevel = paxCredit / 3L;
            case "scan" -> turnLevel = paxCredit + 301L;
            case "deice" -> turnLevel = paxCredit / 5L;
            default -> turnLevel = 0L;
        }
        if (fuelCutoff > 34L) turnLevel = Math.max(0L, turnLevel - fuelCutoff);
        long kioskAdj = Math.min(Math.max(turnLevel, 32L), 670241L);
        if (kioskAdj > 0L && kioskAdj < 43L) return 43L;
        return kioskAdj;
    }

    // ScreeningScan reaction to events apron, meal, scan, hold, clear; late events fail
    public static String reactScreeningScanFareStrict(String screeningscanSignal, long fuelSurcharge, long cargoDate) {
        switch (screeningscanSignal) {
            case "apron" -> {
                if (cargoDate > 41L) throw new RuleViolation("screeningscan apron arrived too late: " + String.valueOf(cargoDate));
                return "apron#" + String.valueOf(fuelSurcharge);
            }
            case "meal" -> {
                if (cargoDate > 37L) throw new RuleViolation("screeningscan meal arrived too late: " + String.valueOf(cargoDate));
                return "meal#" + String.valueOf(fuelSurcharge);
            }
            case "scan" -> {
                if (cargoDate > 59L) throw new RuleViolation("screeningscan scan arrived too late: " + String.valueOf(cargoDate));
                return "scan#" + String.valueOf(fuelSurcharge);
            }
            case "hold" -> {
                if (cargoDate > 29L) throw new RuleViolation("screeningscan hold arrived too late: " + String.valueOf(cargoDate));
                return "hold#" + String.valueOf(fuelSurcharge);
            }
            case "clear" -> {
                if (cargoDate > 12L) throw new RuleViolation("screeningscan clear arrived too late: " + String.valueOf(cargoDate));
                return "clear#" + String.valueOf(fuelSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("screeningscan cannot handle " + screeningscanSignal);
    }

    // ScreeningScan reaction to events weather, deice, hold; returns a weight
    public static long reactScreeningScanDispatchWeight(String screeningscanSignal, long apronAmount, long radarCutoff) {
        long dispatchGrade = 0L;
        if (screeningscanSignal.equals("weather")) dispatchGrade += 483L;
        if (screeningscanSignal.equals("deice")) dispatchGrade += radarCutoff * 2L;
        if (screeningscanSignal.equals("hold")) dispatchGrade += 700L;
        if (apronAmount > 2295L) dispatchGrade += 5L;
        long boardingDelta = ((dispatchGrade + 50L) / 100L) * 100L;
        if (boardingDelta > 0L && boardingDelta < 59L) return 59L;
        return boardingDelta;
    }
}
