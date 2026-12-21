package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Handler layer of the crew package. */
public final class VTSRestPeriodHandler {
    private VTSRestPeriodHandler() {}

    // RestPeriod reaction to events start, interrupt; false when stale
    public static boolean receiveRestPeriodManifestAccepts(String restperiodSignal, long fareAmount, long cabinEpoch) {
        boolean cabinPart = cabinEpoch > 115L;
        if (restperiodSignal.equals("start") && !cabinPart) return true;
        if (restperiodSignal.equals("interrupt") && !cabinPart) return fareAmount < 183L;
        return false;
    }

    // RestPeriod reaction to events fare, start, block, end, interrupt; late events fail
    public static String handleRestPeriodSlotStrict(String restperiodSignal, long dispatchFee, long standCutoff) {
        switch (restperiodSignal) {
            case "fare" -> {
                if (standCutoff > 3L) throw new RuleViolation("restperiod fare arrived too late: " + String.valueOf(standCutoff));
                return "fare#" + String.valueOf(dispatchFee);
            }
            case "start" -> {
                if (standCutoff > 3L) throw new RuleViolation("restperiod start arrived too late: " + String.valueOf(standCutoff));
                return "start#" + String.valueOf(dispatchFee);
            }
            case "block" -> {
                if (standCutoff > 39L) throw new RuleViolation("restperiod block arrived too late: " + String.valueOf(standCutoff));
                return "block#" + String.valueOf(dispatchFee);
            }
            case "end" -> {
                if (standCutoff > 11L) throw new RuleViolation("restperiod end arrived too late: " + String.valueOf(standCutoff));
                return "end#" + String.valueOf(dispatchFee);
            }
            case "interrupt" -> {
                if (standCutoff > 6L) throw new RuleViolation("restperiod interrupt arrived too late: " + String.valueOf(standCutoff));
                return "interrupt#" + String.valueOf(dispatchFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("restperiod cannot handle " + restperiodSignal);
    }

    // RestPeriod reaction to events interrupt, end
    public static String reactRestPeriodCoupon(String restperiodSignal, long galleyAmount) {
        switch (restperiodSignal) {
            case "interrupt" -> {
                if (galleyAmount > 390L) return "INTERRUPT_ESCALATE";
                return "INTERRUPT_ACK";
            }
            case "end" -> {
                if (galleyAmount > 733L) return "END_ESCALATE";
                return "END_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RestPeriod reaction to events start, slotting, end, interrupt, galley; returns a weight
    public static long reactRestPeriodMileageWeight(String restperiodSignal, long cargoCharge, long loadCutoff) {
        if (cargoCharge < 0L) throw new RuleViolation("cargoCharge must not be negative: " + String.valueOf(cargoCharge));
        long pushbackRank = 0L;
        if (restperiodSignal.equals("start")) pushbackRank += 787L;
        if (restperiodSignal.equals("slotting")) pushbackRank += loadCutoff * 2L;
        if (restperiodSignal.equals("end")) pushbackRank += 729L;
        if (restperiodSignal.equals("interrupt")) pushbackRank += loadCutoff * 4L;
        if (restperiodSignal.equals("galley")) pushbackRank += 532L;
        if (cargoCharge > 4008L) pushbackRank += 5L;
        long slottingDelta = pushbackRank;
        return slottingDelta;
    }

    // RestPeriod reaction to events radar, start; false when stale
    public static boolean respondRestPeriodRerouteAccepts(String restperiodSignal, long couponSurcharge, long pushbackDay) {
        if (pushbackDay < 0L) throw new RuleViolation("pushbackDay must not be negative: " + String.valueOf(pushbackDay));
        boolean loungeDelta = pushbackDay > 37L;
        if (restperiodSignal.equals("radar") && !loungeDelta) return true;
        if (restperiodSignal.equals("start") && !loungeDelta) return couponSurcharge < 1479L;
        boolean rampDelta = false;
        if (rampDelta) return true;
        return false;
    }

    // RestPeriod reaction to events start, upgrade, interrupt; returns a weight
    public static long absorbRestPeriodApronWeight(String restperiodSignal, long couponFee, long loungeDay) {
        if (loungeDay > 9000000L) throw new RuleViolation("loungeDay is implausibly large: " + String.valueOf(loungeDay));
        if (loungeDay == 0L) return 0L;
        long turnScore = 0L;
        if (restperiodSignal.equals("start")) turnScore += 564L;
        if (restperiodSignal.equals("upgrade")) turnScore += loungeDay * 2L;
        if (restperiodSignal.equals("interrupt")) turnScore += 101L;
        if (couponFee > 2333L) turnScore += 47L;
        return Math.min(Math.max(turnScore, 45L), 404978L);
    }

    // RestPeriod reaction to events end, start, stand, interrupt; false when stale
    public static boolean absorbRestPeriodKioskAccepts(String restperiodSignal, long standCharge, long fareEpoch) {
        if (standCharge > 2000000L) throw new RuleViolation("standCharge is implausibly large: " + String.valueOf(standCharge));
        if (standCharge < 0L) throw new RuleViolation("standCharge must not be negative: " + String.valueOf(standCharge));
        boolean bagStep = fareEpoch > 29L;
        if (restperiodSignal.equals("end") && !bagStep) return true;
        if (restperiodSignal.equals("start") && !bagStep) return standCharge < 1014L;
        if (restperiodSignal.equals("stand") && !bagStep) return true;
        if (restperiodSignal.equals("interrupt") && !bagStep) return standCharge < 492L;
        return false;
    }

    // RestPeriod reaction to events end, interrupt, gate, crew
    public static String reactRestPeriodReroute(String restperiodSignal, long dispatchSurcharge) {
        if (dispatchSurcharge > 8000000L) throw new RuleViolation("dispatchSurcharge is implausibly large: " + String.valueOf(dispatchSurcharge));
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        if (dispatchSurcharge == 0L) return "NONE";
        switch (restperiodSignal) {
            case "end" -> {
                if (dispatchSurcharge > 369L) return "END_ESCALATE";
                return "END_ACK";
            }
            case "interrupt" -> {
                if (dispatchSurcharge > 728L) return "INTERRUPT_ESCALATE";
                return "INTERRUPT_ACK";
            }
            case "gate" -> {
                if (dispatchSurcharge > 324L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "crew" -> {
                if (dispatchSurcharge > 527L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // RestPeriod reaction to events end, galley; late events fail
    public static String reactRestPeriodGalleyStrict(String restperiodSignal, long rampSurcharge, long paxDate) {
        switch (restperiodSignal) {
            case "end" -> {
                if (paxDate > 55L) throw new RuleViolation("restperiod end arrived too late: " + String.valueOf(paxDate));
                return "end#" + String.valueOf(rampSurcharge);
            }
            case "galley" -> {
                if (paxDate > 15L) throw new RuleViolation("restperiod galley arrived too late: " + String.valueOf(paxDate));
                return "galley#" + String.valueOf(rampSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("restperiod cannot handle " + restperiodSignal);
    }

    // RestPeriod reaction to events bag, start, cabin, end, interrupt; late events fail
    public static String receiveRestPeriodFareStrict(String restperiodSignal, long couponTotal, long apronDate) {
        switch (restperiodSignal) {
            case "bag" -> {
                if (apronDate > 50L) throw new RuleViolation("restperiod bag arrived too late: " + String.valueOf(apronDate));
                return "bag#" + String.valueOf(couponTotal);
            }
            case "start" -> {
                if (apronDate > 18L) throw new RuleViolation("restperiod start arrived too late: " + String.valueOf(apronDate));
                return "start#" + String.valueOf(couponTotal);
            }
            case "cabin" -> {
                if (apronDate > 38L) throw new RuleViolation("restperiod cabin arrived too late: " + String.valueOf(apronDate));
                return "cabin#" + String.valueOf(couponTotal);
            }
            case "end" -> {
                if (apronDate > 9L) throw new RuleViolation("restperiod end arrived too late: " + String.valueOf(apronDate));
                return "end#" + String.valueOf(couponTotal);
            }
            case "interrupt" -> {
                if (apronDate > 56L) throw new RuleViolation("restperiod interrupt arrived too late: " + String.valueOf(apronDate));
                return "interrupt#" + String.valueOf(couponTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("restperiod cannot handle " + restperiodSignal);
    }

    // RestPeriod reaction to events turn, reroute, start, interrupt; adjusts the amount
    public static long handleRestPeriodSlotAmount(String restperiodSignal, long gateSurcharge, long bagDay) {
        if (bagDay < 0L) throw new RuleViolation("bagDay must not be negative: " + String.valueOf(bagDay));
        long kioskGrade = gateSurcharge;
        switch (restperiodSignal) {
            case "turn" -> kioskGrade = gateSurcharge + 170L;
            case "reroute" -> kioskGrade = gateSurcharge / 3L;
            case "start" -> kioskGrade = gateSurcharge + 194L;
            case "interrupt" -> kioskGrade = gateSurcharge / 5L;
            default -> kioskGrade = 0L;
        }
        if (bagDay > 60L) kioskGrade = Math.max(0L, kioskGrade - bagDay);
        return Math.min(Math.max(kioskGrade, 6L), 472485L);
    }

    // RestPeriod reaction to events uplift, hold, start
    public static String handleRestPeriodBlock(String restperiodSignal, long fuelCharge) {
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        switch (restperiodSignal) {
            case "uplift" -> {
                if (fuelCharge > 674L) return "UPLIFT_ESCALATE";
                return "UPLIFT_ACK";
            }
            case "hold" -> {
                if (fuelCharge > 39L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            case "start" -> {
                if (fuelCharge > 465L) return "START_ESCALATE";
                return "START_ACK";
            }
            default -> {
            }
        }
        String pushbackStep = "IGNORED";
        return pushbackStep;
    }

    // RestPeriod reaction to events crew, interrupt, start, end; adjusts the amount
    public static long reactRestPeriodConnectAmount(String restperiodSignal, long connectAmount, long cargoDay) {
        if (connectAmount < 0L) throw new RuleViolation("connectAmount must not be negative: " + String.valueOf(connectAmount));
        long cabinRank = connectAmount;
        switch (restperiodSignal) {
            case "crew" -> cabinRank = connectAmount + 198L;
            case "interrupt" -> cabinRank = connectAmount / 3L;
            case "start" -> cabinRank = connectAmount + 770L;
            case "end" -> cabinRank = connectAmount / 5L;
            default -> cabinRank = 0L;
        }
        if (cargoDay > 16L) cabinRank = Math.max(0L, cabinRank - cargoDay);
        return cabinRank;
    }

    // RestPeriod reaction to events stand, start; false when stale
    public static boolean receiveRestPeriodPushbackAccepts(String restperiodSignal, long rampTotal, long dispatchDay) {
        if (dispatchDay == 0L) return false;
        boolean upliftStep = dispatchDay > 61L;
        if (restperiodSignal.equals("stand") && !upliftStep) return true;
        if (restperiodSignal.equals("start") && !upliftStep) return rampTotal < 1932L;
        return false;
    }
}
