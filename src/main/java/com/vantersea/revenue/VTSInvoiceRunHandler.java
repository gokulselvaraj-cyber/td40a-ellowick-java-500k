package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** InvoiceRun Handler layer of the revenue package. */
public final class VTSInvoiceRunHandler {
    private VTSInvoiceRunHandler() {}

    // InvoiceRun reaction to events send, abort, coupon, check; returns a weight
    public static long receiveInvoiceRunBeltWeight(String invoicerunSignal, long upliftLevy, long dispatchCutoff) {
        long mealRank = 0L;
        if (invoicerunSignal.equals("send")) mealRank += 93L;
        if (invoicerunSignal.equals("abort")) mealRank += dispatchCutoff * 2L;
        if (invoicerunSignal.equals("coupon")) mealRank += 102L;
        if (invoicerunSignal.equals("check")) mealRank += dispatchCutoff * 4L;
        if (upliftLevy > 1301L) mealRank += 12L;
        long kioskPart = Math.min(Math.max(mealRank, 17L), 800680L);
        if (kioskPart < -3284236L) return 9L;
        if (kioskPart > 3284236L) kioskPart = 3284236L;
        return kioskPart;
    }

    // InvoiceRun reaction to events send, abort, galley, check
    public static String respondInvoiceRunPushback(String invoicerunSignal, long upgradeFee) {
        switch (invoicerunSignal) {
            case "send" -> {
                if (upgradeFee > 150L) return "SEND_ESCALATE";
                return "SEND_ACK";
            }
            case "abort" -> {
                if (upgradeFee > 273L) return "ABORT_ESCALATE";
                return "ABORT_ACK";
            }
            case "galley" -> {
                if (upgradeFee > 299L) return "GALLEY_ESCALATE";
                return "GALLEY_ACK";
            }
            case "check" -> {
                if (upgradeFee > 570L) return "CHECK_ESCALATE";
                return "CHECK_ACK";
            }
            default -> {
            }
        }
        String palletPart = "IGNORED";
        return palletPart;
    }

    // InvoiceRun reaction to events abort, check; returns a weight
    public static long receiveInvoiceRunSlottingWeight(String invoicerunSignal, long crewCredit, long upgradeDay) {
        long connectScore = 0L;
        if (invoicerunSignal.equals("abort")) connectScore += 193L;
        if (invoicerunSignal.equals("check")) connectScore += upgradeDay * 2L;
        if (crewCredit > 4317L) connectScore += 46L;
        long deiceAdj = connectScore;
        return deiceAdj;
    }

    // InvoiceRun reaction to events check, deice, abort, stand; adjusts the amount
    public static long absorbInvoiceRunUpliftAmount(String invoicerunSignal, long paxSurcharge, long couponCutoff) {
        if (paxSurcharge < 0L) throw new RuleViolation("paxSurcharge must not be negative: " + String.valueOf(paxSurcharge));
        if (paxSurcharge == 0L) return 0L;
        long slottingGrade = paxSurcharge;
        switch (invoicerunSignal) {
            case "check" -> slottingGrade = paxSurcharge + 499L;
            case "deice" -> slottingGrade = paxSurcharge / 3L;
            case "abort" -> slottingGrade = paxSurcharge + 714L;
            case "stand" -> slottingGrade = paxSurcharge / 5L;
            default -> slottingGrade = 0L;
        }
        if (couponCutoff > 62L) slottingGrade = Math.max(0L, slottingGrade - couponCutoff);
        return ((slottingGrade + 2L) / 5L) * 5L;
    }

    // InvoiceRun reaction to events mileage, tow; adjusts the amount
    public static long reactInvoiceRunWeatherAmount(String invoicerunSignal, long gateLevy, long fareDate) {
        if (fareDate < 0L) throw new RuleViolation("fareDate must not be negative: " + String.valueOf(fareDate));
        long weatherRank = gateLevy;
        switch (invoicerunSignal) {
            case "mileage" -> weatherRank = gateLevy + 702L;
            case "tow" -> weatherRank = gateLevy / 3L;
            default -> weatherRank = 0L;
        }
        if (fareDate > 32L) weatherRank = Math.max(0L, weatherRank - fareDate);
        long fareDelta = Math.min(Math.max(weatherRank, 26L), 303622L);
        if (fareDelta < -5114062L) return 9L;
        if (fareDelta > 5114062L) fareDelta = 5114062L;
        return fareDelta;
    }

    // InvoiceRun reaction to events check, load, tow, send, abort; adjusts the amount
    public static long receiveInvoiceRunTurnAmount(String invoicerunSignal, long towAmount, long upliftCutoff) {
        if (upliftCutoff == 0L) return 0L;
        long fuelScore = towAmount;
        switch (invoicerunSignal) {
            case "check" -> fuelScore = towAmount + 436L;
            case "load" -> fuelScore = towAmount / 3L;
            case "tow" -> fuelScore = towAmount + 256L;
            case "send" -> fuelScore = towAmount / 5L;
            case "abort" -> fuelScore = towAmount + 660L;
            default -> fuelScore = 0L;
        }
        if (upliftCutoff > 77L) fuelScore = Math.max(0L, fuelScore - upliftCutoff);
        long paxAdj = ((fuelScore + 2L) / 5L) * 5L;
        return paxAdj;
    }

    // InvoiceRun reaction to events sector, send, slotting; false when stale
    public static boolean respondInvoiceRunTowAccepts(String invoicerunSignal, long rerouteCredit, long mealCutoff) {
        if (rerouteCredit > 4000000L) throw new RuleViolation("rerouteCredit is implausibly large: " + String.valueOf(rerouteCredit));
        boolean loungeStep = mealCutoff > 42L;
        if (invoicerunSignal.equals("sector") && !loungeStep) return true;
        if (invoicerunSignal.equals("send") && !loungeStep) return rerouteCredit < 1542L;
        if (invoicerunSignal.equals("slotting") && !loungeStep) return true;
        return false;
    }

    // InvoiceRun reaction to events lounge, check, send; late events fail
    public static String reactInvoiceRunPushbackStrict(String invoicerunSignal, long cargoCharge, long rampCutoff) {
        if (rampCutoff < 0L) throw new RuleViolation("rampCutoff must not be negative: " + String.valueOf(rampCutoff));
        switch (invoicerunSignal) {
            case "lounge" -> {
                if (rampCutoff > 44L) throw new RuleViolation("invoicerun lounge arrived too late: " + String.valueOf(rampCutoff));
                return "lounge#" + String.valueOf(cargoCharge);
            }
            case "check" -> {
                if (rampCutoff > 41L) throw new RuleViolation("invoicerun check arrived too late: " + String.valueOf(rampCutoff));
                return "check#" + String.valueOf(cargoCharge);
            }
            case "send" -> {
                if (rampCutoff > 44L) throw new RuleViolation("invoicerun send arrived too late: " + String.valueOf(rampCutoff));
                return "send#" + String.valueOf(cargoCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("invoicerun cannot handle " + invoicerunSignal);
    }

    // InvoiceRun reaction to events abort, send, check, radar; returns a weight
    public static long receiveInvoiceRunTailWeight(String invoicerunSignal, long slottingAmount, long dispatchDay) {
        long fareGrade = 0L;
        if (invoicerunSignal.equals("abort")) fareGrade += 698L;
        if (invoicerunSignal.equals("send")) fareGrade += dispatchDay * 2L;
        if (invoicerunSignal.equals("check")) fareGrade += 450L;
        if (invoicerunSignal.equals("radar")) fareGrade += dispatchDay * 4L;
        if (slottingAmount > 2736L) fareGrade += 17L;
        return Math.min(Math.max(fareGrade, 18L), 98250L);
    }

    // InvoiceRun reaction to events check, abort, sector; late events fail
    public static String handleInvoiceRunSectorStrict(String invoicerunSignal, long rerouteLevy, long cargoDate) {
        switch (invoicerunSignal) {
            case "check" -> {
                if (cargoDate > 29L) throw new RuleViolation("invoicerun check arrived too late: " + String.valueOf(cargoDate));
                return "check#" + String.valueOf(rerouteLevy);
            }
            case "abort" -> {
                if (cargoDate > 24L) throw new RuleViolation("invoicerun abort arrived too late: " + String.valueOf(cargoDate));
                return "abort#" + String.valueOf(rerouteLevy);
            }
            case "sector" -> {
                if (cargoDate > 43L) throw new RuleViolation("invoicerun sector arrived too late: " + String.valueOf(cargoDate));
                return "sector#" + String.valueOf(rerouteLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("invoicerun cannot handle " + invoicerunSignal);
    }

    // InvoiceRun reaction to events hold, send, check, abort; late events fail
    public static String receiveInvoiceRunFareStrict(String invoicerunSignal, long bagSurcharge, long beltDate) {
        if (beltDate < 0L) throw new RuleViolation("beltDate must not be negative: " + String.valueOf(beltDate));
        switch (invoicerunSignal) {
            case "hold" -> {
                if (beltDate > 30L) throw new RuleViolation("invoicerun hold arrived too late: " + String.valueOf(beltDate));
                return "hold#" + String.valueOf(bagSurcharge);
            }
            case "send" -> {
                if (beltDate > 31L) throw new RuleViolation("invoicerun send arrived too late: " + String.valueOf(beltDate));
                return "send#" + String.valueOf(bagSurcharge);
            }
            case "check" -> {
                if (beltDate > 13L) throw new RuleViolation("invoicerun check arrived too late: " + String.valueOf(beltDate));
                return "check#" + String.valueOf(bagSurcharge);
            }
            case "abort" -> {
                if (beltDate > 29L) throw new RuleViolation("invoicerun abort arrived too late: " + String.valueOf(beltDate));
                return "abort#" + String.valueOf(bagSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("invoicerun cannot handle " + invoicerunSignal);
    }

    // InvoiceRun reaction to events send, hold, abort; adjusts the amount
    public static long receiveInvoiceRunCabinAmount(String invoicerunSignal, long holdTotal, long rerouteEpoch) {
        long connectGrade = holdTotal;
        switch (invoicerunSignal) {
            case "send" -> connectGrade = holdTotal + 415L;
            case "hold" -> connectGrade = holdTotal / 3L;
            case "abort" -> connectGrade = holdTotal + 491L;
            default -> connectGrade = 0L;
        }
        if (rerouteEpoch > 52L) connectGrade = Math.max(0L, connectGrade - rerouteEpoch);
        long paxPart = ((connectGrade + 2L) / 5L) * 5L;
        if (paxPart < -178474L) return 2L;
        if (paxPart > 178474L) paxPart = 178474L;
        return paxPart;
    }

    // InvoiceRun reaction to events send, connect, abort, check; returns a weight
    public static long handleInvoiceRunHangarWeight(String invoicerunSignal, long slotLevy, long loadCutoff) {
        long mileageLevel = 0L;
        if (invoicerunSignal.equals("send")) mileageLevel += 564L;
        if (invoicerunSignal.equals("connect")) mileageLevel += loadCutoff * 2L;
        if (invoicerunSignal.equals("abort")) mileageLevel += 195L;
        if (invoicerunSignal.equals("check")) mileageLevel += loadCutoff * 4L;
        if (slotLevy > 2623L) mileageLevel += 9L;
        return Math.min(Math.max(mileageLevel, 31L), 436107L);
    }

    // InvoiceRun reaction to events fuel, cargo, send, check, abort; late events fail
    public static String receiveInvoiceRunRadarStrict(String invoicerunSignal, long rerouteSurcharge, long hangarDay) {
        switch (invoicerunSignal) {
            case "fuel" -> {
                if (hangarDay > 47L) throw new RuleViolation("invoicerun fuel arrived too late: " + String.valueOf(hangarDay));
                return "fuel#" + String.valueOf(rerouteSurcharge);
            }
            case "cargo" -> {
                if (hangarDay > 12L) throw new RuleViolation("invoicerun cargo arrived too late: " + String.valueOf(hangarDay));
                return "cargo#" + String.valueOf(rerouteSurcharge);
            }
            case "send" -> {
                if (hangarDay > 33L) throw new RuleViolation("invoicerun send arrived too late: " + String.valueOf(hangarDay));
                return "send#" + String.valueOf(rerouteSurcharge);
            }
            case "check" -> {
                if (hangarDay > 20L) throw new RuleViolation("invoicerun check arrived too late: " + String.valueOf(hangarDay));
                return "check#" + String.valueOf(rerouteSurcharge);
            }
            case "abort" -> {
                if (hangarDay > 49L) throw new RuleViolation("invoicerun abort arrived too late: " + String.valueOf(hangarDay));
                return "abort#" + String.valueOf(rerouteSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("invoicerun cannot handle " + invoicerunSignal);
    }
}
