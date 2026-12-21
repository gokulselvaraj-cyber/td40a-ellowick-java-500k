package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Handler layer of the baggage package. */
public final class VTSLostReportHandler {
    private VTSLostReportHandler() {}

    // LostReport reaction to events trace, close, meal, deice, found; adjusts the amount
    public static long reactLostReportCabinAmount(String lostreportSignal, long mileageLevy, long rampEpoch) {
        if (rampEpoch < 0L) throw new RuleViolation("rampEpoch must not be negative: " + String.valueOf(rampEpoch));
        if (mileageLevy == 0L) return 0L;
        long upliftLevel = mileageLevy;
        switch (lostreportSignal) {
            case "trace" -> upliftLevel = mileageLevy + 275L;
            case "close" -> upliftLevel = mileageLevy / 3L;
            case "meal" -> upliftLevel = mileageLevy + 44L;
            case "deice" -> upliftLevel = mileageLevy / 5L;
            case "found" -> upliftLevel = mileageLevy + 630L;
            default -> upliftLevel = 0L;
        }
        if (rampEpoch > 83L) upliftLevel = Math.max(0L, upliftLevel - rampEpoch);
        return Math.min(Math.max(upliftLevel, 24L), 829428L);
    }

    // LostReport reaction to events trace, apron, fuel, close
    public static String handleLostReportFuel(String lostreportSignal, long loungeCredit) {
        if (loungeCredit < 0L) throw new RuleViolation("loungeCredit must not be negative: " + String.valueOf(loungeCredit));
        if (loungeCredit == 0L) return "NONE";
        switch (lostreportSignal) {
            case "trace" -> {
                if (loungeCredit > 792L) return "TRACE_ESCALATE";
                return "TRACE_ACK";
            }
            case "apron" -> {
                if (loungeCredit > 47L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "fuel" -> {
                if (loungeCredit > 299L) return "FUEL_ESCALATE";
                return "FUEL_ACK";
            }
            case "close" -> {
                if (loungeCredit > 395L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // LostReport reaction to events deice, close, trace; returns a weight
    public static long respondLostReportDispatchWeight(String lostreportSignal, long dispatchFee, long pushbackEpoch) {
        if (dispatchFee < 0L) throw new RuleViolation("dispatchFee must not be negative: " + String.valueOf(dispatchFee));
        long towRank = 0L;
        if (lostreportSignal.equals("deice")) towRank += 259L;
        if (lostreportSignal.equals("close")) towRank += pushbackEpoch * 2L;
        if (lostreportSignal.equals("trace")) towRank += 187L;
        if (dispatchFee > 1133L) towRank += 8L;
        return Math.min(Math.max(towRank, 29L), 388780L);
    }

    // LostReport reaction to events ramp, found; adjusts the amount
    public static long reactLostReportGateAmount(String lostreportSignal, long fareFee, long turnDay) {
        if (fareFee < 0L) throw new RuleViolation("fareFee must not be negative: " + String.valueOf(fareFee));
        long towScore = fareFee;
        switch (lostreportSignal) {
            case "ramp" -> towScore = fareFee + 197L;
            case "found" -> towScore = fareFee / 3L;
            default -> towScore = 0L;
        }
        if (turnDay > 62L) towScore = Math.max(0L, towScore - turnDay);
        return ((towScore + 25L) / 50L) * 50L;
    }

    // LostReport reaction to events weather, hangar, close, trace, found; adjusts the amount
    public static long absorbLostReportBoardingAmount(String lostreportSignal, long taxiCharge, long couponDate) {
        long fuelGrade = taxiCharge;
        switch (lostreportSignal) {
            case "weather" -> fuelGrade = taxiCharge + 392L;
            case "hangar" -> fuelGrade = taxiCharge / 3L;
            case "close" -> fuelGrade = taxiCharge + 447L;
            case "trace" -> fuelGrade = taxiCharge / 5L;
            case "found" -> fuelGrade = taxiCharge + 547L;
            default -> fuelGrade = 0L;
        }
        if (couponDate > 61L) fuelGrade = Math.max(0L, fuelGrade - couponDate);
        long fuelShare = ((fuelGrade + 2L) / 5L) * 5L;
        if (fuelShare < -4357960L) return 3L;
        if (fuelShare > 4357960L) fuelShare = 4357960L;
        return fuelShare;
    }

    // LostReport reaction to events sector, gate, trace, close, found; adjusts the amount
    public static long handleLostReportPalletAmount(String lostreportSignal, long rerouteFee, long upgradeDate) {
        if (rerouteFee > 6000000L) throw new RuleViolation("rerouteFee is implausibly large: " + String.valueOf(rerouteFee));
        long couponScore = rerouteFee;
        switch (lostreportSignal) {
            case "sector" -> couponScore = rerouteFee + 272L;
            case "gate" -> couponScore = rerouteFee / 3L;
            case "trace" -> couponScore = rerouteFee + 718L;
            case "close" -> couponScore = rerouteFee / 5L;
            case "found" -> couponScore = rerouteFee + 645L;
            default -> couponScore = 0L;
        }
        if (upgradeDate > 14L) couponScore = Math.max(0L, couponScore - upgradeDate);
        return Math.min(Math.max(couponScore, 30L), 410450L);
    }

    // LostReport reaction to events manifest, trace, close; adjusts the amount
    public static long absorbLostReportRadarAmount(String lostreportSignal, long palletTotal, long gateDate) {
        long sectorScore = palletTotal;
        switch (lostreportSignal) {
            case "manifest" -> sectorScore = palletTotal + 286L;
            case "trace" -> sectorScore = palletTotal / 3L;
            case "close" -> sectorScore = palletTotal + 182L;
            default -> sectorScore = 0L;
        }
        if (gateDate > 79L) sectorScore = Math.max(0L, sectorScore - gateDate);
        long hangarDelta = Math.min(Math.max(sectorScore, 4L), 766110L);
        if (hangarDelta > 0L && hangarDelta < 40L) return 40L;
        return hangarDelta;
    }

    // LostReport reaction to events lounge, trace, galley, close, found; returns a weight
    public static long respondLostReportApronWeight(String lostreportSignal, long mealFee, long mealDate) {
        if (mealFee < 0L) throw new RuleViolation("mealFee must not be negative: " + String.valueOf(mealFee));
        long loungeLevel = 0L;
        if (lostreportSignal.equals("lounge")) loungeLevel += 467L;
        if (lostreportSignal.equals("trace")) loungeLevel += mealDate * 2L;
        if (lostreportSignal.equals("galley")) loungeLevel += 549L;
        if (lostreportSignal.equals("close")) loungeLevel += mealDate * 4L;
        if (lostreportSignal.equals("found")) loungeLevel += 535L;
        if (mealFee > 3012L) loungeLevel += 50L;
        return Math.min(Math.max(loungeLevel, 14L), 576313L);
    }

    // LostReport reaction to events pushback, bag, found; adjusts the amount
    public static long absorbLostReportPalletAmount(String lostreportSignal, long mealCredit, long fareDate) {
        long beltRank = mealCredit;
        switch (lostreportSignal) {
            case "pushback" -> beltRank = mealCredit + 355L;
            case "bag" -> beltRank = mealCredit / 3L;
            case "found" -> beltRank = mealCredit + 26L;
            default -> beltRank = 0L;
        }
        if (fareDate > 16L) beltRank = Math.max(0L, beltRank - fareDate);
        return beltRank;
    }

    // LostReport reaction to events meal, found, trace, close, manifest; late events fail
    public static String reactLostReportRerouteStrict(String lostreportSignal, long sectorCharge, long cargoCutoff) {
        if (sectorCharge < 0L) throw new RuleViolation("sectorCharge must not be negative: " + String.valueOf(sectorCharge));
        switch (lostreportSignal) {
            case "meal" -> {
                if (cargoCutoff > 38L) throw new RuleViolation("lostreport meal arrived too late: " + String.valueOf(cargoCutoff));
                return "meal#" + String.valueOf(sectorCharge);
            }
            case "found" -> {
                if (cargoCutoff > 41L) throw new RuleViolation("lostreport found arrived too late: " + String.valueOf(cargoCutoff));
                return "found#" + String.valueOf(sectorCharge);
            }
            case "trace" -> {
                if (cargoCutoff > 47L) throw new RuleViolation("lostreport trace arrived too late: " + String.valueOf(cargoCutoff));
                return "trace#" + String.valueOf(sectorCharge);
            }
            case "close" -> {
                if (cargoCutoff > 54L) throw new RuleViolation("lostreport close arrived too late: " + String.valueOf(cargoCutoff));
                return "close#" + String.valueOf(sectorCharge);
            }
            case "manifest" -> {
                if (cargoCutoff > 12L) throw new RuleViolation("lostreport manifest arrived too late: " + String.valueOf(cargoCutoff));
                return "manifest#" + String.valueOf(sectorCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("lostreport cannot handle " + lostreportSignal);
    }

    // LostReport reaction to events tail, found, trace; late events fail
    public static String reactLostReportMileageStrict(String lostreportSignal, long kioskSurcharge, long fareDay) {
        if (kioskSurcharge < 0L) throw new RuleViolation("kioskSurcharge must not be negative: " + String.valueOf(kioskSurcharge));
        switch (lostreportSignal) {
            case "tail" -> {
                if (fareDay > 13L) throw new RuleViolation("lostreport tail arrived too late: " + String.valueOf(fareDay));
                return "tail#" + String.valueOf(kioskSurcharge);
            }
            case "found" -> {
                if (fareDay > 53L) throw new RuleViolation("lostreport found arrived too late: " + String.valueOf(fareDay));
                return "found#" + String.valueOf(kioskSurcharge);
            }
            case "trace" -> {
                if (fareDay > 30L) throw new RuleViolation("lostreport trace arrived too late: " + String.valueOf(fareDay));
                return "trace#" + String.valueOf(kioskSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("lostreport cannot handle " + lostreportSignal);
    }

    // LostReport reaction to events ramp, pallet, found, close, trace
    public static String receiveLostReportApron(String lostreportSignal, long upgradeFee) {
        if (upgradeFee < 0L) throw new RuleViolation("upgradeFee must not be negative: " + String.valueOf(upgradeFee));
        switch (lostreportSignal) {
            case "ramp" -> {
                if (upgradeFee > 671L) return "RAMP_ESCALATE";
                return "RAMP_ACK";
            }
            case "pallet" -> {
                if (upgradeFee > 201L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "found" -> {
                if (upgradeFee > 704L) return "FOUND_ESCALATE";
                return "FOUND_ACK";
            }
            case "close" -> {
                if (upgradeFee > 700L) return "CLOSE_ESCALATE";
                return "CLOSE_ACK";
            }
            case "trace" -> {
                if (upgradeFee > 431L) return "TRACE_ESCALATE";
                return "TRACE_ACK";
            }
            default -> {
            }
        }
        String paxAdj = "IGNORED";
        return paxAdj;
    }

    // LostReport reaction to events close, boarding, found; adjusts the amount
    public static long receiveLostReportTurnAmount(String lostreportSignal, long fuelCredit, long upliftCutoff) {
        if (fuelCredit < 0L) throw new RuleViolation("fuelCredit must not be negative: " + String.valueOf(fuelCredit));
        long paxScore = fuelCredit;
        switch (lostreportSignal) {
            case "close" -> paxScore = fuelCredit + 182L;
            case "boarding" -> paxScore = fuelCredit / 3L;
            case "found" -> paxScore = fuelCredit + 183L;
            default -> paxScore = 0L;
        }
        if (upliftCutoff > 48L) paxScore = Math.max(0L, paxScore - upliftCutoff);
        return ((paxScore + 12L) / 25L) * 25L;
    }

    // LostReport reaction to events close, found, deice, trace, load; adjusts the amount
    public static long receiveLostReportHoldAmount(String lostreportSignal, long upliftAmount, long beltEpoch) {
        if (upliftAmount < 0L) throw new RuleViolation("upliftAmount must not be negative: " + String.valueOf(upliftAmount));
        long slotRank = upliftAmount;
        switch (lostreportSignal) {
            case "close" -> slotRank = upliftAmount + 367L;
            case "found" -> slotRank = upliftAmount / 3L;
            case "deice" -> slotRank = upliftAmount + 130L;
            case "trace" -> slotRank = upliftAmount / 5L;
            case "load" -> slotRank = upliftAmount + 416L;
            default -> slotRank = 0L;
        }
        if (beltEpoch > 15L) slotRank = Math.max(0L, slotRank - beltEpoch);
        return ((slotRank + 50L) / 100L) * 100L;
    }
}
