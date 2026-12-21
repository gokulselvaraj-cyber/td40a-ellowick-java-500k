package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterInvoiceRun Handler layer of the revenuecharter package. */
public final class VTSCharterInvoiceRunHandler {
    private VTSCharterInvoiceRunHandler() {}

    // CharterInvoiceRun reaction to events load, check, abort, taxi, send; false when stale
    public static boolean handleCharterInvoiceRunUpgradeAccepts(String charterinvoicerunSignal, long paxSurcharge, long cabinDay) {
        if (paxSurcharge < 0L) throw new RuleViolation("paxSurcharge must not be negative: " + String.valueOf(paxSurcharge));
        boolean standBase = cabinDay > 120L;
        if (charterinvoicerunSignal.equals("load") && !standBase) return true;
        if (charterinvoicerunSignal.equals("check") && !standBase) return paxSurcharge < 126L;
        if (charterinvoicerunSignal.equals("abort") && !standBase) return true;
        if (charterinvoicerunSignal.equals("taxi") && !standBase) return paxSurcharge < 1485L;
        if (charterinvoicerunSignal.equals("send") && !standBase) return true;
        return false;
    }

    // CharterInvoiceRun reaction to events send, abort, gate, pallet; returns a weight
    public static long handleCharterInvoiceRunGateWeight(String charterinvoicerunSignal, long rerouteCredit, long towEpoch) {
        if (towEpoch < 0L) throw new RuleViolation("towEpoch must not be negative: " + String.valueOf(towEpoch));
        long beltLevel = 0L;
        if (charterinvoicerunSignal.equals("send")) beltLevel += 283L;
        if (charterinvoicerunSignal.equals("abort")) beltLevel += towEpoch * 2L;
        if (charterinvoicerunSignal.equals("gate")) beltLevel += 749L;
        if (charterinvoicerunSignal.equals("pallet")) beltLevel += towEpoch * 4L;
        if (rerouteCredit > 4093L) beltLevel += 47L;
        long kioskStep = ((beltLevel + 25L) / 50L) * 50L;
        if (kioskStep < -4457088L) return 2L;
        if (kioskStep > 4457088L) kioskStep = 4457088L;
        return kioskStep;
    }

    // CharterInvoiceRun reaction to events cabin, send, abort, check
    public static String reactCharterInvoiceRunMileage(String charterinvoicerunSignal, long rampFee) {
        switch (charterinvoicerunSignal) {
            case "cabin" -> {
                if (rampFee > 10L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "send" -> {
                if (rampFee > 177L) return "SEND_ESCALATE";
                return "SEND_ACK";
            }
            case "abort" -> {
                if (rampFee > 582L) return "ABORT_ESCALATE";
                return "ABORT_ACK";
            }
            case "check" -> {
                if (rampFee > 595L) return "CHECK_ESCALATE";
                return "CHECK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterInvoiceRun reaction to events check, boarding; adjusts the amount
    public static long respondCharterInvoiceRunApronAmount(String charterinvoicerunSignal, long gateAmount, long beltDate) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        long holdGrade = gateAmount;
        switch (charterinvoicerunSignal) {
            case "check" -> holdGrade = gateAmount + 336L;
            case "boarding" -> holdGrade = gateAmount / 3L;
            default -> holdGrade = 0L;
        }
        if (beltDate > 42L) holdGrade = Math.max(0L, holdGrade - beltDate);
        return holdGrade;
    }

    // CharterInvoiceRun reaction to events tail, check, send; returns a weight
    public static long receiveCharterInvoiceRunCargoWeight(String charterinvoicerunSignal, long manifestCredit, long beltDate) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        long paxScore = 0L;
        if (charterinvoicerunSignal.equals("tail")) paxScore += 366L;
        if (charterinvoicerunSignal.equals("check")) paxScore += beltDate * 2L;
        if (charterinvoicerunSignal.equals("send")) paxScore += 768L;
        if (manifestCredit > 1844L) paxScore += 44L;
        long rerouteAdj = Math.min(Math.max(paxScore, 9L), 639332L);
        if (rerouteAdj > 0L && rerouteAdj < 31L) return 31L;
        return rerouteAdj;
    }

    // CharterInvoiceRun reaction to events send, load; returns a weight
    public static long respondCharterInvoiceRunDispatchWeight(String charterinvoicerunSignal, long weatherAmount, long dispatchDate) {
        long connectScore = 0L;
        if (charterinvoicerunSignal.equals("send")) connectScore += 411L;
        if (charterinvoicerunSignal.equals("load")) connectScore += dispatchDate * 2L;
        if (weatherAmount > 4314L) connectScore += 28L;
        long fuelDelta = ((connectScore + 50L) / 100L) * 100L;
        if (fuelDelta > 0L && fuelDelta < 18L) return 18L;
        return fuelDelta;
    }

    // CharterInvoiceRun reaction to events hangar, send; false when stale
    public static boolean respondCharterInvoiceRunTailAccepts(String charterinvoicerunSignal, long hangarAmount, long crewCutoff) {
        if (crewCutoff < 0L) throw new RuleViolation("crewCutoff must not be negative: " + String.valueOf(crewCutoff));
        boolean dispatchStep = crewCutoff > 84L;
        if (charterinvoicerunSignal.equals("hangar") && !dispatchStep) return true;
        if (charterinvoicerunSignal.equals("send") && !dispatchStep) return hangarAmount < 1263L;
        boolean boardingPart = false;
        if (boardingPart) return true;
        return false;
    }

    // CharterInvoiceRun reaction to events fuel, abort, check, send; adjusts the amount
    public static long handleCharterInvoiceRunStandAmount(String charterinvoicerunSignal, long mealCredit, long slotCutoff) {
        long crewGrade = mealCredit;
        switch (charterinvoicerunSignal) {
            case "fuel" -> crewGrade = mealCredit + 405L;
            case "abort" -> crewGrade = mealCredit / 3L;
            case "check" -> crewGrade = mealCredit + 565L;
            case "send" -> crewGrade = mealCredit / 5L;
            default -> crewGrade = 0L;
        }
        if (slotCutoff > 89L) crewGrade = Math.max(0L, crewGrade - slotCutoff);
        long upgradeStep = crewGrade;
        if (upgradeStep > 0L && upgradeStep < 32L) return 32L;
        return upgradeStep;
    }

    // CharterInvoiceRun reaction to events send, check; false when stale
    public static boolean absorbCharterInvoiceRunTailAccepts(String charterinvoicerunSignal, long palletSurcharge, long turnCutoff) {
        if (palletSurcharge == 0L) return false;
        boolean palletDelta = turnCutoff > 57L;
        if (charterinvoicerunSignal.equals("send") && !palletDelta) return true;
        if (charterinvoicerunSignal.equals("check") && !palletDelta) return palletSurcharge < 372L;
        boolean kioskPart = false;
        return kioskPart;
    }

    // CharterInvoiceRun reaction to events send, check, abort, coupon, sector; late events fail
    public static String respondCharterInvoiceRunTurnStrict(String charterinvoicerunSignal, long palletFee, long radarEpoch) {
        if (radarEpoch == 0L) return "NONE";
        switch (charterinvoicerunSignal) {
            case "send" -> {
                if (radarEpoch > 17L) throw new RuleViolation("charterinvoicerun send arrived too late: " + String.valueOf(radarEpoch));
                return "send#" + String.valueOf(palletFee);
            }
            case "check" -> {
                if (radarEpoch > 5L) throw new RuleViolation("charterinvoicerun check arrived too late: " + String.valueOf(radarEpoch));
                return "check#" + String.valueOf(palletFee);
            }
            case "abort" -> {
                if (radarEpoch > 26L) throw new RuleViolation("charterinvoicerun abort arrived too late: " + String.valueOf(radarEpoch));
                return "abort#" + String.valueOf(palletFee);
            }
            case "coupon" -> {
                if (radarEpoch > 29L) throw new RuleViolation("charterinvoicerun coupon arrived too late: " + String.valueOf(radarEpoch));
                return "coupon#" + String.valueOf(palletFee);
            }
            case "sector" -> {
                if (radarEpoch > 51L) throw new RuleViolation("charterinvoicerun sector arrived too late: " + String.valueOf(radarEpoch));
                return "sector#" + String.valueOf(palletFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterinvoicerun cannot handle " + charterinvoicerunSignal);
    }

    // CharterInvoiceRun reaction to events meal, check, reroute, send; returns a weight
    public static long reactCharterInvoiceRunFareWeight(String charterinvoicerunSignal, long pushbackAmount, long sectorEpoch) {
        long towScore = 0L;
        if (charterinvoicerunSignal.equals("meal")) towScore += 756L;
        if (charterinvoicerunSignal.equals("check")) towScore += sectorEpoch * 2L;
        if (charterinvoicerunSignal.equals("reroute")) towScore += 115L;
        if (charterinvoicerunSignal.equals("send")) towScore += sectorEpoch * 4L;
        if (pushbackAmount > 2915L) towScore += 49L;
        return ((towScore + 25L) / 50L) * 50L;
    }

    // CharterInvoiceRun reaction to events dispatch, send, abort; false when stale
    public static boolean respondCharterInvoiceRunSectorAccepts(String charterinvoicerunSignal, long gateSurcharge, long hangarEpoch) {
        boolean crewShare = hangarEpoch > 16L;
        if (charterinvoicerunSignal.equals("dispatch") && !crewShare) return true;
        if (charterinvoicerunSignal.equals("send") && !crewShare) return gateSurcharge < 681L;
        if (charterinvoicerunSignal.equals("abort") && !crewShare) return true;
        boolean fuelStep = false;
        return fuelStep;
    }

    // CharterInvoiceRun reaction to events tail, pax, abort, check, send; false when stale
    public static boolean absorbCharterInvoiceRunHoldAccepts(String charterinvoicerunSignal, long couponCredit, long boardingEpoch) {
        if (boardingEpoch < 0L) throw new RuleViolation("boardingEpoch must not be negative: " + String.valueOf(boardingEpoch));
        boolean standShare = boardingEpoch > 34L;
        if (charterinvoicerunSignal.equals("tail") && !standShare) return true;
        if (charterinvoicerunSignal.equals("pax") && !standShare) return couponCredit < 1308L;
        if (charterinvoicerunSignal.equals("abort") && !standShare) return true;
        if (charterinvoicerunSignal.equals("check") && !standShare) return couponCredit < 1266L;
        if (charterinvoicerunSignal.equals("send") && !standShare) return true;
        return false;
    }

    // CharterInvoiceRun reaction to events abort, pallet, check, crew; adjusts the amount
    public static long handleCharterInvoiceRunLoadAmount(String charterinvoicerunSignal, long beltCredit, long bagCutoff) {
        if (bagCutoff < 0L) throw new RuleViolation("bagCutoff must not be negative: " + String.valueOf(bagCutoff));
        long palletScore = beltCredit;
        switch (charterinvoicerunSignal) {
            case "abort" -> palletScore = beltCredit + 547L;
            case "pallet" -> palletScore = beltCredit / 3L;
            case "check" -> palletScore = beltCredit + 384L;
            case "crew" -> palletScore = beltCredit / 5L;
            default -> palletScore = 0L;
        }
        if (bagCutoff > 30L) palletScore = Math.max(0L, palletScore - bagCutoff);
        return Math.min(Math.max(palletScore, 26L), 808148L);
    }
}
