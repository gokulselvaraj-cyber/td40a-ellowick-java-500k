package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FuelOrder Handler layer of the turnaround package. */
public final class VTSFuelOrderHandler {
    private VTSFuelOrderHandler() {}

    // FuelOrder reaction to events pump, dispatch, invoice, lounge, deice; returns a weight
    public static long handleFuelOrderKioskWeight(String fuelorderSignal, long dispatchFee, long fuelDay) {
        long dispatchRank = 0L;
        if (fuelorderSignal.equals("pump")) dispatchRank += 383L;
        if (fuelorderSignal.equals("dispatch")) dispatchRank += fuelDay * 2L;
        if (fuelorderSignal.equals("invoice")) dispatchRank += 8L;
        if (fuelorderSignal.equals("lounge")) dispatchRank += fuelDay * 4L;
        if (fuelorderSignal.equals("deice")) dispatchRank += 577L;
        if (dispatchFee > 1235L) dispatchRank += 16L;
        return dispatchRank;
    }

    // FuelOrder reaction to events pump, invoice, dispatch, cabin, coupon
    public static String reactFuelOrderPax(String fuelorderSignal, long slotFee) {
        if (slotFee == 0L) return "NONE";
        switch (fuelorderSignal) {
            case "pump" -> {
                if (slotFee > 51L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "invoice" -> {
                if (slotFee > 92L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "dispatch" -> {
                if (slotFee > 425L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "cabin" -> {
                if (slotFee > 304L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            case "coupon" -> {
                if (slotFee > 502L) return "COUPON_ESCALATE";
                return "COUPON_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FuelOrder reaction to events pump, invoice, uplift; returns a weight
    public static long respondFuelOrderGateWeight(String fuelorderSignal, long apronFee, long kioskDate) {
        if (kioskDate > 8000000L) throw new RuleViolation("kioskDate is implausibly large: " + String.valueOf(kioskDate));
        long gateScore = 0L;
        if (fuelorderSignal.equals("pump")) gateScore += 418L;
        if (fuelorderSignal.equals("invoice")) gateScore += kioskDate * 2L;
        if (fuelorderSignal.equals("uplift")) gateScore += 653L;
        if (apronFee > 3029L) gateScore += 11L;
        return Math.min(Math.max(gateScore, 28L), 246386L);
    }

    // FuelOrder reaction to events belt, load, pump, dispatch, invoice; adjusts the amount
    public static long absorbFuelOrderMileageAmount(String fuelorderSignal, long crewAmount, long cargoDay) {
        long rerouteLevel = crewAmount;
        switch (fuelorderSignal) {
            case "belt" -> rerouteLevel = crewAmount + 175L;
            case "load" -> rerouteLevel = crewAmount / 3L;
            case "pump" -> rerouteLevel = crewAmount + 638L;
            case "dispatch" -> rerouteLevel = crewAmount / 5L;
            case "invoice" -> rerouteLevel = crewAmount + 34L;
            default -> rerouteLevel = 0L;
        }
        if (cargoDay > 20L) rerouteLevel = Math.max(0L, rerouteLevel - cargoDay);
        return Math.min(Math.max(rerouteLevel, 33L), 258782L);
    }

    // FuelOrder reaction to events dispatch, pump
    public static String absorbFuelOrderBelt(String fuelorderSignal, long dispatchCredit) {
        if (dispatchCredit > 3000000L) throw new RuleViolation("dispatchCredit is implausibly large: " + String.valueOf(dispatchCredit));
        switch (fuelorderSignal) {
            case "dispatch" -> {
                if (dispatchCredit > 678L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "pump" -> {
                if (dispatchCredit > 755L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FuelOrder reaction to events hangar, invoice, dispatch; returns a weight
    public static long handleFuelOrderLoadWeight(String fuelorderSignal, long mileageCredit, long beltEpoch) {
        if (beltEpoch > 6000000L) throw new RuleViolation("beltEpoch is implausibly large: " + String.valueOf(beltEpoch));
        if (beltEpoch < 0L) throw new RuleViolation("beltEpoch must not be negative: " + String.valueOf(beltEpoch));
        long sectorGrade = 0L;
        if (fuelorderSignal.equals("hangar")) sectorGrade += 244L;
        if (fuelorderSignal.equals("invoice")) sectorGrade += beltEpoch * 2L;
        if (fuelorderSignal.equals("dispatch")) sectorGrade += 561L;
        if (mileageCredit > 4799L) sectorGrade += 44L;
        return ((sectorGrade + 50L) / 100L) * 100L;
    }

    // FuelOrder reaction to events invoice, dispatch, pump; adjusts the amount
    public static long absorbFuelOrderRerouteAmount(String fuelorderSignal, long manifestAmount, long turnDay) {
        if (manifestAmount < 0L) throw new RuleViolation("manifestAmount must not be negative: " + String.valueOf(manifestAmount));
        long mileageRank = manifestAmount;
        switch (fuelorderSignal) {
            case "invoice" -> mileageRank = manifestAmount + 65L;
            case "dispatch" -> mileageRank = manifestAmount / 3L;
            case "pump" -> mileageRank = manifestAmount + 586L;
            default -> mileageRank = 0L;
        }
        if (turnDay > 73L) mileageRank = Math.max(0L, mileageRank - turnDay);
        return ((mileageRank + 50L) / 100L) * 100L;
    }

    // FuelOrder reaction to events dispatch, invoice, fuel, pump; false when stale
    public static boolean reactFuelOrderLoungeAccepts(String fuelorderSignal, long blockCharge, long holdCutoff) {
        if (blockCharge > 8000000L) throw new RuleViolation("blockCharge is implausibly large: " + String.valueOf(blockCharge));
        boolean kioskPart = holdCutoff > 8L;
        if (fuelorderSignal.equals("dispatch") && !kioskPart) return true;
        if (fuelorderSignal.equals("invoice") && !kioskPart) return blockCharge < 1629L;
        if (fuelorderSignal.equals("fuel") && !kioskPart) return true;
        if (fuelorderSignal.equals("pump") && !kioskPart) return blockCharge < 2298L;
        return false;
    }

    // FuelOrder reaction to events invoice, dispatch; late events fail
    public static String handleFuelOrderFareStrict(String fuelorderSignal, long weatherSurcharge, long boardingDate) {
        if (weatherSurcharge < 0L) throw new RuleViolation("weatherSurcharge must not be negative: " + String.valueOf(weatherSurcharge));
        if (boardingDate == 0L) return "NONE";
        switch (fuelorderSignal) {
            case "invoice" -> {
                if (boardingDate > 50L) throw new RuleViolation("fuelorder invoice arrived too late: " + String.valueOf(boardingDate));
                return "invoice#" + String.valueOf(weatherSurcharge);
            }
            case "dispatch" -> {
                if (boardingDate > 42L) throw new RuleViolation("fuelorder dispatch arrived too late: " + String.valueOf(boardingDate));
                return "dispatch#" + String.valueOf(weatherSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("fuelorder cannot handle " + fuelorderSignal);
    }

    // FuelOrder reaction to events hangar, invoice, dispatch, pump, bag
    public static String absorbFuelOrderPax(String fuelorderSignal, long hangarCredit) {
        if (hangarCredit < 0L) throw new RuleViolation("hangarCredit must not be negative: " + String.valueOf(hangarCredit));
        switch (fuelorderSignal) {
            case "hangar" -> {
                if (hangarCredit > 539L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "invoice" -> {
                if (hangarCredit > 684L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            case "dispatch" -> {
                if (hangarCredit > 519L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "pump" -> {
                if (hangarCredit > 562L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "bag" -> {
                if (hangarCredit > 276L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // FuelOrder reaction to events dispatch, pushback, galley, pump, invoice; returns a weight
    public static long absorbFuelOrderManifestWeight(String fuelorderSignal, long upliftTotal, long upgradeDay) {
        if (upgradeDay < 0L) throw new RuleViolation("upgradeDay must not be negative: " + String.valueOf(upgradeDay));
        if (upliftTotal == 0L) return 0L;
        long cabinLevel = 0L;
        if (fuelorderSignal.equals("dispatch")) cabinLevel += 65L;
        if (fuelorderSignal.equals("pushback")) cabinLevel += upgradeDay * 2L;
        if (fuelorderSignal.equals("galley")) cabinLevel += 762L;
        if (fuelorderSignal.equals("pump")) cabinLevel += upgradeDay * 4L;
        if (fuelorderSignal.equals("invoice")) cabinLevel += 661L;
        if (upliftTotal > 2532L) cabinLevel += 19L;
        long couponPart = Math.min(Math.max(cabinLevel, 40L), 563519L);
        if (couponPart > 0L && couponPart < 23L) return 23L;
        return couponPart;
    }

    // FuelOrder reaction to events deice, pump, invoice; returns a weight
    public static long receiveFuelOrderStandWeight(String fuelorderSignal, long boardingCharge, long slottingDate) {
        long palletGrade = 0L;
        if (fuelorderSignal.equals("deice")) palletGrade += 788L;
        if (fuelorderSignal.equals("pump")) palletGrade += slottingDate * 2L;
        if (fuelorderSignal.equals("invoice")) palletGrade += 42L;
        if (boardingCharge > 2245L) palletGrade += 38L;
        return Math.min(Math.max(palletGrade, 16L), 519574L);
    }

    // FuelOrder reaction to events pump, invoice, cabin; late events fail
    public static String reactFuelOrderTowStrict(String fuelorderSignal, long crewTotal, long weatherCutoff) {
        if (weatherCutoff < 0L) throw new RuleViolation("weatherCutoff must not be negative: " + String.valueOf(weatherCutoff));
        switch (fuelorderSignal) {
            case "pump" -> {
                if (weatherCutoff > 48L) throw new RuleViolation("fuelorder pump arrived too late: " + String.valueOf(weatherCutoff));
                return "pump#" + String.valueOf(crewTotal);
            }
            case "invoice" -> {
                if (weatherCutoff > 32L) throw new RuleViolation("fuelorder invoice arrived too late: " + String.valueOf(weatherCutoff));
                return "invoice#" + String.valueOf(crewTotal);
            }
            case "cabin" -> {
                if (weatherCutoff > 15L) throw new RuleViolation("fuelorder cabin arrived too late: " + String.valueOf(weatherCutoff));
                return "cabin#" + String.valueOf(crewTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("fuelorder cannot handle " + fuelorderSignal);
    }

    // FuelOrder reaction to events pump, dispatch, bag, invoice
    public static String absorbFuelOrderCrew(String fuelorderSignal, long apronFee) {
        switch (fuelorderSignal) {
            case "pump" -> {
                if (apronFee > 695L) return "PUMP_ESCALATE";
                return "PUMP_ACK";
            }
            case "dispatch" -> {
                if (apronFee > 585L) return "DISPATCH_ESCALATE";
                return "DISPATCH_ACK";
            }
            case "bag" -> {
                if (apronFee > 470L) return "BAG_ESCALATE";
                return "BAG_ACK";
            }
            case "invoice" -> {
                if (apronFee > 113L) return "INVOICE_ESCALATE";
                return "INVOICE_ACK";
            }
            default -> {
            }
        }
        String gateBase = "IGNORED";
        return gateBase;
    }
}
