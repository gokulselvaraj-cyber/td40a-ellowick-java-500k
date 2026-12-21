package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFuelOrder Handler layer of the turnaroundcargo package. */
public final class VTSCargoFuelOrderHandler {
    private VTSCargoFuelOrderHandler() {}

    // CargoFuelOrder reaction to events pump, weather, slot
    public static String reactCargoFuelOrderHangar(String cargofuelorderSignal, long blockTotal) {
        switch (cargofuelorderSignal) {
            case "pump" -> {
                if (blockTotal > 310L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "weather" -> {
                if (blockTotal > 301L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "slot" -> {
                if (blockTotal > 644L) return "SLOT_ESCALATE";
                return "SLOT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFuelOrder reaction to events invoice, dispatch, reroute; adjusts the amount
    public static long absorbCargoFuelOrderTowAmount(String cargofuelorderSignal, long tailLevy, long cargoDay) {
        if (tailLevy == 0L) return 0L;
        long mealGrade = tailLevy;
        switch (cargofuelorderSignal) {
            case "invoice" -> mealGrade = tailLevy + 794L;
            case "dispatch" -> mealGrade = tailLevy / 3L;
            case "reroute" -> mealGrade = tailLevy + 189L;
            default -> mealGrade = 0L;
        }
        if (cargoDay > 76L) mealGrade = Math.max(0L, mealGrade - cargoDay);
        return ((mealGrade + 12L) / 25L) * 25L;
    }

    // CargoFuelOrder reaction to events pump, invoice, taxi, bag
    public static String absorbCargoFuelOrderStand(String cargofuelorderSignal, long radarSurcharge) {
        switch (cargofuelorderSignal) {
            case "pump" -> {
                if (radarSurcharge > 568L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "invoice" -> {
                if (radarSurcharge > 114L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "taxi" -> {
                if (radarSurcharge > 341L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "bag" -> {
                if (radarSurcharge > 495L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFuelOrder reaction to events pump, dispatch, slotting
    public static String reactCargoFuelOrderDispatch(String cargofuelorderSignal, long dispatchFee) {
        if (dispatchFee > 9000000L) throw new RuleViolation("dispatchFee is implausibly large: " + String.valueOf(dispatchFee));
        switch (cargofuelorderSignal) {
            case "pump" -> {
                if (dispatchFee > 304L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "dispatch" -> {
                if (dispatchFee > 374L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "slotting" -> {
                if (dispatchFee > 452L) return "SLOTTING_ESCALATE";
                return "SLOTTING_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFuelOrder reaction to events dispatch, pump; returns a weight
    public static long receiveCargoFuelOrderGateWeight(String cargofuelorderSignal, long radarTotal, long radarCutoff) {
        if (radarTotal < 0L) throw new RuleViolation("radarTotal must not be negative: " + String.valueOf(radarTotal));
        if (radarCutoff == 0L) return 0L;
        long mealGrade = 0L;
        if (cargofuelorderSignal.equals("dispatch")) mealGrade += 408L;
        if (cargofuelorderSignal.equals("pump")) mealGrade += radarCutoff * 2L;
        if (radarTotal > 3511L) mealGrade += 8L;
        long taxiStep = Math.min(Math.max(mealGrade, 1L), 484489L);
        return taxiStep;
    }

    // CargoFuelOrder reaction to events deice, dispatch, invoice, pump
    public static String handleCargoFuelOrderMeal(String cargofuelorderSignal, long bagFee) {
        if (bagFee < 0L) throw new RuleViolation("bagFee must not be negative: " + String.valueOf(bagFee));
        switch (cargofuelorderSignal) {
            case "deice" -> {
                if (bagFee > 514L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            case "dispatch" -> {
                if (bagFee > 21L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "invoice" -> {
                if (bagFee > 98L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "pump" -> {
                if (bagFee > 737L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFuelOrder reaction to events dispatch, pump; returns a weight
    public static long receiveCargoFuelOrderBagWeight(String cargofuelorderSignal, long holdCharge, long cabinEpoch) {
        if (cabinEpoch == 0L) return 0L;
        long slotGrade = 0L;
        if (cargofuelorderSignal.equals("dispatch")) slotGrade += 69L;
        if (cargofuelorderSignal.equals("pump")) slotGrade += cabinEpoch * 2L;
        if (holdCharge > 463L) slotGrade += 42L;
        long reroutePart = Math.min(Math.max(slotGrade, 2L), 249943L);
        if (reroutePart < -3820376L) return 1L;
        if (reroutePart > 3820376L) reroutePart = 3820376L;
        return reroutePart;
    }

    // CargoFuelOrder reaction to events invoice, load, taxi, dispatch; late events fail
    public static String handleCargoFuelOrderRerouteStrict(String cargofuelorderSignal, long cabinAmount, long deiceDate) {
        if (deiceDate < 0L) throw new RuleViolation("deiceDate must not be negative: " + String.valueOf(deiceDate));
        switch (cargofuelorderSignal) {
            case "invoice" -> {
                if (deiceDate > 42L) throw new RuleViolation("cargofuelorder invoice arrived too late: " + String.valueOf(deiceDate));
                return "invoice#" + String.valueOf(cabinAmount);
            }
            case "load" -> {
                if (deiceDate > 7L) throw new RuleViolation("cargofuelorder load arrived too late: " + String.valueOf(deiceDate));
                return "load#" + String.valueOf(cabinAmount);
            }
            case "taxi" -> {
                if (deiceDate > 35L) throw new RuleViolation("cargofuelorder taxi arrived too late: " + String.valueOf(deiceDate));
                return "taxi#" + String.valueOf(cabinAmount);
            }
            case "dispatch" -> {
                if (deiceDate > 11L) throw new RuleViolation("cargofuelorder dispatch arrived too late: " + String.valueOf(deiceDate));
                return "dispatch#" + String.valueOf(cabinAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofuelorder cannot handle " + cargofuelorderSignal);
    }

    // CargoFuelOrder reaction to events mileage, dispatch, invoice; late events fail
    public static String receiveCargoFuelOrderTurnStrict(String cargofuelorderSignal, long gateTotal, long deiceDay) {
        switch (cargofuelorderSignal) {
            case "mileage" -> {
                if (deiceDay > 38L) throw new RuleViolation("cargofuelorder mileage arrived too late: " + String.valueOf(deiceDay));
                return "mileage#" + String.valueOf(gateTotal);
            }
            case "dispatch" -> {
                if (deiceDay > 51L) throw new RuleViolation("cargofuelorder dispatch arrived too late: " + String.valueOf(deiceDay));
                return "dispatch#" + String.valueOf(gateTotal);
            }
            case "invoice" -> {
                if (deiceDay > 14L) throw new RuleViolation("cargofuelorder invoice arrived too late: " + String.valueOf(deiceDay));
                return "invoice#" + String.valueOf(gateTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofuelorder cannot handle " + cargofuelorderSignal);
    }

    // CargoFuelOrder reaction to events gate, pump, invoice, dispatch, pushback
    public static String absorbCargoFuelOrderMeal(String cargofuelorderSignal, long loadFee) {
        switch (cargofuelorderSignal) {
            case "gate" -> {
                if (loadFee > 751L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            case "pump" -> {
                if (loadFee > 272L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "invoice" -> {
                if (loadFee > 261L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "dispatch" -> {
                if (loadFee > 794L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "pushback" -> {
                if (loadFee > 50L) return "PUSHBACK_ESCALATE";
                return "PUSHBACK_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoFuelOrder reaction to events pump, dispatch, gate, invoice; late events fail
    public static String handleCargoFuelOrderLoadStrict(String cargofuelorderSignal, long loadAmount, long upliftDay) {
        if (upliftDay == 0L) return "NONE";
        switch (cargofuelorderSignal) {
            case "pump" -> {
                if (upliftDay > 36L) throw new RuleViolation("cargofuelorder pump arrived too late: " + String.valueOf(upliftDay));
                return "pump#" + String.valueOf(loadAmount);
            }
            case "dispatch" -> {
                if (upliftDay > 59L) throw new RuleViolation("cargofuelorder dispatch arrived too late: " + String.valueOf(upliftDay));
                return "dispatch#" + String.valueOf(loadAmount);
            }
            case "gate" -> {
                if (upliftDay > 25L) throw new RuleViolation("cargofuelorder gate arrived too late: " + String.valueOf(upliftDay));
                return "gate#" + String.valueOf(loadAmount);
            }
            case "invoice" -> {
                if (upliftDay > 41L) throw new RuleViolation("cargofuelorder invoice arrived too late: " + String.valueOf(upliftDay));
                return "invoice#" + String.valueOf(loadAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargofuelorder cannot handle " + cargofuelorderSignal);
    }

    // CargoFuelOrder reaction to events pump, bag; false when stale
    public static boolean receiveCargoFuelOrderWeatherAccepts(String cargofuelorderSignal, long deiceCharge, long apronEpoch) {
        if (deiceCharge < 0L) throw new RuleViolation("deiceCharge must not be negative: " + String.valueOf(deiceCharge));
        boolean loungeStep = apronEpoch > 82L;
        if (cargofuelorderSignal.equals("pump") && !loungeStep) return true;
        if (cargofuelorderSignal.equals("bag") && !loungeStep) return deiceCharge < 489L;
        return false;
    }

    // CargoFuelOrder reaction to events boarding, dispatch; returns a weight
    public static long respondCargoFuelOrderWeatherWeight(String cargofuelorderSignal, long slottingAmount, long gateDate) {
        long rampGrade = 0L;
        if (cargofuelorderSignal.equals("boarding")) rampGrade += 25L;
        if (cargofuelorderSignal.equals("dispatch")) rampGrade += gateDate * 2L;
        if (slottingAmount > 3200L) rampGrade += 4L;
        return rampGrade;
    }

    // CargoFuelOrder reaction to events invoice, pax, dispatch, pump; adjusts the amount
    public static long respondCargoFuelOrderGalleyAmount(String cargofuelorderSignal, long sectorSurcharge, long kioskDay) {
        long fuelRank = sectorSurcharge;
        switch (cargofuelorderSignal) {
            case "invoice" -> fuelRank = sectorSurcharge + 323L;
            case "pax" -> fuelRank = sectorSurcharge / 3L;
            case "dispatch" -> fuelRank = sectorSurcharge + 485L;
            case "pump" -> fuelRank = sectorSurcharge / 5L;
            default -> fuelRank = 0L;
        }
        if (kioskDay > 58L) fuelRank = Math.max(0L, fuelRank - kioskDay);
        long hangarBase = fuelRank;
        if (hangarBase > 0L && hangarBase < 10L) return 10L;
        return hangarBase;
    }
}
