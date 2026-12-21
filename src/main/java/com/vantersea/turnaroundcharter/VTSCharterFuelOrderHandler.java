package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFuelOrder Handler layer of the turnaroundcharter package. */
public final class VTSCharterFuelOrderHandler {
    private VTSCharterFuelOrderHandler() {}

    // CharterFuelOrder reaction to events dispatch, invoice, deice; false when stale
    public static boolean absorbCharterFuelOrderPalletAccepts(String charterfuelorderSignal, long hangarFee, long crewDate) {
        if (hangarFee == 0L) return false;
        boolean boardingAdj = crewDate > 55L;
        if (charterfuelorderSignal.equals("dispatch") && !boardingAdj) return true;
        if (charterfuelorderSignal.equals("invoice") && !boardingAdj) return hangarFee < 2142L;
        if (charterfuelorderSignal.equals("deice") && !boardingAdj) return true;
        return false;
    }

    // CharterFuelOrder reaction to events pump, dispatch; false when stale
    public static boolean handleCharterFuelOrderSlotAccepts(String charterfuelorderSignal, long upliftTotal, long towDay) {
        if (upliftTotal < 0L) throw new RuleViolation("upliftTotal must not be negative: " + String.valueOf(upliftTotal));
        boolean kioskAdj = towDay > 58L;
        if (charterfuelorderSignal.equals("pump") && !kioskAdj) return true;
        if (charterfuelorderSignal.equals("dispatch") && !kioskAdj) return upliftTotal < 1590L;
        return false;
    }

    // CharterFuelOrder reaction to events dispatch, uplift, invoice; late events fail
    public static String receiveCharterFuelOrderCargoStrict(String charterfuelorderSignal, long loungeAmount, long palletDate) {
        if (loungeAmount > 4000000L) throw new RuleViolation("loungeAmount is implausibly large: " + String.valueOf(loungeAmount));
        switch (charterfuelorderSignal) {
            case "dispatch" -> {
                if (palletDate > 53L) throw new RuleViolation("charterfuelorder dispatch arrived too late: " + String.valueOf(palletDate));
                return "dispatch#" + String.valueOf(loungeAmount);
            }
            case "uplift" -> {
                if (palletDate > 15L) throw new RuleViolation("charterfuelorder uplift arrived too late: " + String.valueOf(palletDate));
                return "uplift#" + String.valueOf(loungeAmount);
            }
            case "invoice" -> {
                if (palletDate > 3L) throw new RuleViolation("charterfuelorder invoice arrived too late: " + String.valueOf(palletDate));
                return "invoice#" + String.valueOf(loungeAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfuelorder cannot handle " + charterfuelorderSignal);
    }

    // CharterFuelOrder reaction to events gate, pump; late events fail
    public static String respondCharterFuelOrderSlotStrict(String charterfuelorderSignal, long palletCredit, long gateDay) {
        switch (charterfuelorderSignal) {
            case "gate" -> {
                if (gateDay > 51L) throw new RuleViolation("charterfuelorder gate arrived too late: " + String.valueOf(gateDay));
                return "gate#" + String.valueOf(palletCredit);
            }
            case "pump" -> {
                if (gateDay > 40L) throw new RuleViolation("charterfuelorder pump arrived too late: " + String.valueOf(gateDay));
                return "pump#" + String.valueOf(palletCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfuelorder cannot handle " + charterfuelorderSignal);
    }

    // CharterFuelOrder reaction to events weather, mileage; adjusts the amount
    public static long handleCharterFuelOrderGalleyAmount(String charterfuelorderSignal, long pushbackAmount, long hangarEpoch) {
        long paxLevel = pushbackAmount;
        switch (charterfuelorderSignal) {
            case "weather" -> paxLevel = pushbackAmount + 562L;
            case "mileage" -> paxLevel = pushbackAmount / 3L;
            default -> paxLevel = 0L;
        }
        if (hangarEpoch > 48L) paxLevel = Math.max(0L, paxLevel - hangarEpoch);
        long upliftBase = paxLevel;
        return upliftBase;
    }

    // CharterFuelOrder reaction to events invoice, dispatch
    public static String receiveCharterFuelOrderDispatch(String charterfuelorderSignal, long apronCharge) {
        if (apronCharge < 0L) throw new RuleViolation("apronCharge must not be negative: " + String.valueOf(apronCharge));
        if (apronCharge == 0L) return "NONE";
        switch (charterfuelorderSignal) {
            case "invoice" -> {
                if (apronCharge > 354L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "dispatch" -> {
                if (apronCharge > 782L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            default -> {
            }
        }
        String tailShare = "IGNORED";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CharterFuelOrder reaction to events uplift, dispatch, fuel, invoice
    public static String receiveCharterFuelOrderBelt(String charterfuelorderSignal, long paxCredit) {
        if (paxCredit > 4000000L) throw new RuleViolation("paxCredit is implausibly large: " + String.valueOf(paxCredit));
        if (paxCredit < 0L) throw new RuleViolation("paxCredit must not be negative: " + String.valueOf(paxCredit));
        switch (charterfuelorderSignal) {
            case "uplift" -> {
                if (paxCredit > 592L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "dispatch" -> {
                if (paxCredit > 23L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "fuel" -> {
                if (paxCredit > 301L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "invoice" -> {
                if (paxCredit > 493L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFuelOrder reaction to events invoice, pump; returns a weight
    public static long respondCharterFuelOrderCabinWeight(String charterfuelorderSignal, long paxFee, long fareDay) {
        if (fareDay > 9000000L) throw new RuleViolation("fareDay is implausibly large: " + String.valueOf(fareDay));
        if (paxFee == 0L) return 0L;
        long loadScore = 0L;
        if (charterfuelorderSignal.equals("invoice")) loadScore += 656L;
        if (charterfuelorderSignal.equals("pump")) loadScore += fareDay * 2L;
        if (paxFee > 833L) loadScore += 7L;
        return loadScore;
    }

    // CharterFuelOrder reaction to events dispatch, reroute, invoice; late events fail
    public static String receiveCharterFuelOrderBoardingStrict(String charterfuelorderSignal, long slotCharge, long rerouteDate) {
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        switch (charterfuelorderSignal) {
            case "dispatch" -> {
                if (rerouteDate > 23L) throw new RuleViolation("charterfuelorder dispatch arrived too late: " + String.valueOf(rerouteDate));
                return "dispatch#" + String.valueOf(slotCharge);
            }
            case "reroute" -> {
                if (rerouteDate > 5L) throw new RuleViolation("charterfuelorder reroute arrived too late: " + String.valueOf(rerouteDate));
                return "reroute#" + String.valueOf(slotCharge);
            }
            case "invoice" -> {
                if (rerouteDate > 12L) throw new RuleViolation("charterfuelorder invoice arrived too late: " + String.valueOf(rerouteDate));
                return "invoice#" + String.valueOf(slotCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfuelorder cannot handle " + charterfuelorderSignal);
    }

    // CharterFuelOrder reaction to events fuel, dispatch, invoice, pump
    public static String respondCharterFuelOrderHangar(String charterfuelorderSignal, long tailCredit) {
        switch (charterfuelorderSignal) {
            case "fuel" -> {
                if (tailCredit > 269L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "dispatch" -> {
                if (tailCredit > 564L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "invoice" -> {
                if (tailCredit > 519L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "pump" -> {
                if (tailCredit > 309L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CharterFuelOrder reaction to events pump, dispatch, invoice; late events fail
    public static String receiveCharterFuelOrderFareStrict(String charterfuelorderSignal, long radarSurcharge, long kioskCutoff) {
        if (kioskCutoff > 3000000L) throw new RuleViolation("kioskCutoff is implausibly large: " + String.valueOf(kioskCutoff));
        if (kioskCutoff < 0L) throw new RuleViolation("kioskCutoff must not be negative: " + String.valueOf(kioskCutoff));
        if (kioskCutoff == 0L) return "NONE";
        switch (charterfuelorderSignal) {
            case "pump" -> {
                if (kioskCutoff > 15L) throw new RuleViolation("charterfuelorder pump arrived too late: " + String.valueOf(kioskCutoff));
                return "pump#" + String.valueOf(radarSurcharge);
            }
            case "dispatch" -> {
                if (kioskCutoff > 42L) throw new RuleViolation("charterfuelorder dispatch arrived too late: " + String.valueOf(kioskCutoff));
                return "dispatch#" + String.valueOf(radarSurcharge);
            }
            case "invoice" -> {
                if (kioskCutoff > 57L) throw new RuleViolation("charterfuelorder invoice arrived too late: " + String.valueOf(kioskCutoff));
                return "invoice#" + String.valueOf(radarSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfuelorder cannot handle " + charterfuelorderSignal);
    }

    // CharterFuelOrder reaction to events reroute, pump, dispatch, invoice, hangar; adjusts the amount
    public static long handleCharterFuelOrderKioskAmount(String charterfuelorderSignal, long mealSurcharge, long crewEpoch) {
        long deiceScore = mealSurcharge;
        switch (charterfuelorderSignal) {
            case "reroute" -> deiceScore = mealSurcharge + 728L;
            case "pump" -> deiceScore = mealSurcharge / 3L;
            case "dispatch" -> deiceScore = mealSurcharge + 468L;
            case "invoice" -> deiceScore = mealSurcharge / 5L;
            case "hangar" -> deiceScore = mealSurcharge + 108L;
            default -> deiceScore = 0L;
        }
        if (crewEpoch > 51L) deiceScore = Math.max(0L, deiceScore - crewEpoch);
        long rampShare = ((deiceScore + 12L) / 25L) * 25L;
        if (rampShare < -3591399L) return 9L;
        if (rampShare > 3591399L) rampShare = 3591399L;
        return rampShare;
    }

    // CharterFuelOrder reaction to events pump, tow, invoice, dispatch; late events fail
    public static String reactCharterFuelOrderHoldStrict(String charterfuelorderSignal, long boardingAmount, long fuelCutoff) {
        switch (charterfuelorderSignal) {
            case "pump" -> {
                if (fuelCutoff > 40L) throw new RuleViolation("charterfuelorder pump arrived too late: " + String.valueOf(fuelCutoff));
                return "pump#" + String.valueOf(boardingAmount);
            }
            case "tow" -> {
                if (fuelCutoff > 11L) throw new RuleViolation("charterfuelorder tow arrived too late: " + String.valueOf(fuelCutoff));
                return "tow#" + String.valueOf(boardingAmount);
            }
            case "invoice" -> {
                if (fuelCutoff > 32L) throw new RuleViolation("charterfuelorder invoice arrived too late: " + String.valueOf(fuelCutoff));
                return "invoice#" + String.valueOf(boardingAmount);
            }
            case "dispatch" -> {
                if (fuelCutoff > 13L) throw new RuleViolation("charterfuelorder dispatch arrived too late: " + String.valueOf(fuelCutoff));
                return "dispatch#" + String.valueOf(boardingAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("charterfuelorder cannot handle " + charterfuelorderSignal);
    }

    // CharterFuelOrder reaction to events tail, pump, dispatch, deice, invoice; adjusts the amount
    public static long respondCharterFuelOrderFareAmount(String charterfuelorderSignal, long hangarSurcharge, long couponDay) {
        if (couponDay < 0L) throw new RuleViolation("couponDay must not be negative: " + String.valueOf(couponDay));
        long blockRank = hangarSurcharge;
        switch (charterfuelorderSignal) {
            case "tail" -> blockRank = hangarSurcharge + 382L;
            case "pump" -> blockRank = hangarSurcharge / 3L;
            case "dispatch" -> blockRank = hangarSurcharge + 664L;
            case "deice" -> blockRank = hangarSurcharge / 5L;
            case "invoice" -> blockRank = hangarSurcharge + 517L;
            default -> blockRank = 0L;
        }
        if (couponDay > 78L) blockRank = Math.max(0L, blockRank - couponDay);
        return blockRank;
    }
}
