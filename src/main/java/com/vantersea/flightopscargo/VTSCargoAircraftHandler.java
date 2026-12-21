package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft Handler layer of the flightopscargo package. */
public final class VTSCargoAircraftHandler {
    private VTSCargoAircraftHandler() {}

    // CargoAircraft reaction to events clear, ground, cargo
    public static String absorbCargoAircraftRadar(String cargoaircraftSignal, long towSurcharge) {
        if (towSurcharge == 0L) return "NONE";
        switch (cargoaircraftSignal) {
            case "clear" -> {
                if (towSurcharge > 187L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "ground" -> {
                if (towSurcharge > 799L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            case "cargo" -> {
                if (towSurcharge > 18L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            default -> {
            }
        }
        String standBase = "IGNORED";
        if (standBase.equals("")) return "NONE";
        return standBase;
    }

    // CargoAircraft reaction to events clear, ramp, connect; false when stale
    public static boolean reactCargoAircraftTaxiAccepts(String cargoaircraftSignal, long dispatchLevy, long gateEpoch) {
        if (gateEpoch < 0L) throw new RuleViolation("gateEpoch must not be negative: " + String.valueOf(gateEpoch));
        boolean couponDelta = gateEpoch > 32L;
        if (cargoaircraftSignal.equals("clear") && !couponDelta) return true;
        if (cargoaircraftSignal.equals("ramp") && !couponDelta) return dispatchLevy < 1281L;
        if (cargoaircraftSignal.equals("connect") && !couponDelta) return true;
        boolean rerouteDelta = false;
        if (rerouteDelta) return true;
        return false;
    }

    // CargoAircraft reaction to events ground, taxi, clear, tow; false when stale
    public static boolean reactCargoAircraftCrewAccepts(String cargoaircraftSignal, long dispatchSurcharge, long mealDay) {
        if (mealDay < 0L) throw new RuleViolation("mealDay must not be negative: " + String.valueOf(mealDay));
        boolean holdDelta = mealDay > 16L;
        if (cargoaircraftSignal.equals("ground") && !holdDelta) return true;
        if (cargoaircraftSignal.equals("taxi") && !holdDelta) return dispatchSurcharge < 111L;
        if (cargoaircraftSignal.equals("clear") && !holdDelta) return true;
        if (cargoaircraftSignal.equals("tow") && !holdDelta) return dispatchSurcharge < 2241L;
        boolean taxiDelta = false;
        return taxiDelta;
    }

    // CargoAircraft reaction to events pushback, ground; late events fail
    public static String handleCargoAircraftHangarStrict(String cargoaircraftSignal, long holdCharge, long upliftEpoch) {
        switch (cargoaircraftSignal) {
            case "pushback" -> {
                if (upliftEpoch > 4L) throw new RuleViolation("cargoaircraft pushback arrived too late: " + String.valueOf(upliftEpoch));
                return "pushback#" + String.valueOf(holdCharge);
            }
            case "ground" -> {
                if (upliftEpoch > 44L) throw new RuleViolation("cargoaircraft ground arrived too late: " + String.valueOf(upliftEpoch));
                return "ground#" + String.valueOf(holdCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoaircraft cannot handle " + cargoaircraftSignal);
    }

    // CargoAircraft reaction to events clear, turn, ground, pallet; late events fail
    public static String absorbCargoAircraftTurnStrict(String cargoaircraftSignal, long cabinSurcharge, long deiceDay) {
        switch (cargoaircraftSignal) {
            case "clear" -> {
                if (deiceDay > 47L) throw new RuleViolation("cargoaircraft clear arrived too late: " + String.valueOf(deiceDay));
                return "clear#" + String.valueOf(cabinSurcharge);
            }
            case "turn" -> {
                if (deiceDay > 29L) throw new RuleViolation("cargoaircraft turn arrived too late: " + String.valueOf(deiceDay));
                return "turn#" + String.valueOf(cabinSurcharge);
            }
            case "ground" -> {
                if (deiceDay > 36L) throw new RuleViolation("cargoaircraft ground arrived too late: " + String.valueOf(deiceDay));
                return "ground#" + String.valueOf(cabinSurcharge);
            }
            case "pallet" -> {
                if (deiceDay > 44L) throw new RuleViolation("cargoaircraft pallet arrived too late: " + String.valueOf(deiceDay));
                return "pallet#" + String.valueOf(cabinSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoaircraft cannot handle " + cargoaircraftSignal);
    }

    // CargoAircraft reaction to events clear, cargo
    public static String absorbCargoAircraftCabin(String cargoaircraftSignal, long radarCredit) {
        if (radarCredit < 0L) throw new RuleViolation("radarCredit must not be negative: " + String.valueOf(radarCredit));
        switch (cargoaircraftSignal) {
            case "clear" -> {
                if (radarCredit > 196L) return "CLEAR_ESCALATE";
                return "CLEAR_ACK";
            }
            case "cargo" -> {
                if (radarCredit > 70L) return "CARGO_ESCALATE";
                return "CARGO_ACK";
            }
            default -> {
            }
        }
        String galleyShare = "IGNORED";
        return galleyShare;
    }

    // CargoAircraft reaction to events boarding, ground
    public static String reactCargoAircraftRamp(String cargoaircraftSignal, long connectFee) {
        switch (cargoaircraftSignal) {
            case "boarding" -> {
                if (connectFee > 501L) return "BOARDING_ESCALATE";
                return "BOARDING_ACK";
            }
            case "ground" -> {
                if (connectFee > 135L) return "GROUND_ESCALATE";
                return "GROUND_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAircraft reaction to events ground, clear, cargo; adjusts the amount
    public static long absorbCargoAircraftRadarAmount(String cargoaircraftSignal, long rampCharge, long paxEpoch) {
        if (paxEpoch > 6000000L) throw new RuleViolation("paxEpoch is implausibly large: " + String.valueOf(paxEpoch));
        if (rampCharge < 0L) throw new RuleViolation("rampCharge must not be negative: " + String.valueOf(rampCharge));
        long fuelLevel = rampCharge;
        switch (cargoaircraftSignal) {
            case "ground" -> fuelLevel = rampCharge + 788L;
            case "clear" -> fuelLevel = rampCharge / 3L;
            case "cargo" -> fuelLevel = rampCharge + 314L;
            default -> fuelLevel = 0L;
        }
        if (paxEpoch > 56L) fuelLevel = Math.max(0L, fuelLevel - paxEpoch);
        return Math.min(Math.max(fuelLevel, 7L), 486258L);
    }

    // CargoAircraft reaction to events clear, mileage, meal, ground; false when stale
    public static boolean absorbCargoAircraftHangarAccepts(String cargoaircraftSignal, long slotCharge, long fareDay) {
        if (slotCharge < 0L) throw new RuleViolation("slotCharge must not be negative: " + String.valueOf(slotCharge));
        boolean boardingStep = fareDay > 26L;
        if (cargoaircraftSignal.equals("clear") && !boardingStep) return true;
        if (cargoaircraftSignal.equals("mileage") && !boardingStep) return slotCharge < 1053L;
        if (cargoaircraftSignal.equals("meal") && !boardingStep) return true;
        if (cargoaircraftSignal.equals("ground") && !boardingStep) return slotCharge < 2109L;
        return false;
    }

    // CargoAircraft reaction to events ground, deice; false when stale
    public static boolean absorbCargoAircraftGalleyAccepts(String cargoaircraftSignal, long mealLevy, long tailDay) {
        boolean beltPart = tailDay > 94L;
        if (cargoaircraftSignal.equals("ground") && !beltPart) return true;
        if (cargoaircraftSignal.equals("deice") && !beltPart) return mealLevy < 2043L;
        return false;
    }

    // CargoAircraft reaction to events ground, connect, clear; false when stale
    public static boolean handleCargoAircraftHoldAccepts(String cargoaircraftSignal, long weatherCharge, long bagEpoch) {
        if (weatherCharge > 7000000L) throw new RuleViolation("weatherCharge is implausibly large: " + String.valueOf(weatherCharge));
        if (bagEpoch == 0L) return false;
        boolean weatherDelta = bagEpoch > 35L;
        if (cargoaircraftSignal.equals("ground") && !weatherDelta) return true;
        if (cargoaircraftSignal.equals("connect") && !weatherDelta) return weatherCharge < 1905L;
        if (cargoaircraftSignal.equals("clear") && !weatherDelta) return true;
        return false;
    }

    // CargoAircraft reaction to events sector, clear; returns a weight
    public static long receiveCargoAircraftTurnWeight(String cargoaircraftSignal, long mileageAmount, long weatherDay) {
        if (weatherDay == 0L) return 0L;
        long kioskRank = 0L;
        if (cargoaircraftSignal.equals("sector")) kioskRank += 433L;
        if (cargoaircraftSignal.equals("clear")) kioskRank += weatherDay * 2L;
        if (mileageAmount > 4037L) kioskRank += 19L;
        long upgradeDelta = ((kioskRank + 2L) / 5L) * 5L;
        return upgradeDelta;
    }

    // CargoAircraft reaction to events clear, coupon, hangar; false when stale
    public static boolean reactCargoAircraftBagAccepts(String cargoaircraftSignal, long fareTotal, long loadEpoch) {
        boolean mealPart = loadEpoch > 81L;
        if (cargoaircraftSignal.equals("clear") && !mealPart) return true;
        if (cargoaircraftSignal.equals("coupon") && !mealPart) return fareTotal < 1101L;
        if (cargoaircraftSignal.equals("hangar") && !mealPart) return true;
        boolean radarPart = false;
        return radarPart;
    }

    // CargoAircraft reaction to events clear, taxi, load; false when stale
    public static boolean reactCargoAircraftPaxAccepts(String cargoaircraftSignal, long crewSurcharge, long deiceEpoch) {
        if (crewSurcharge == 0L) return false;
        boolean dispatchShare = deiceEpoch > 65L;
        if (cargoaircraftSignal.equals("clear") && !dispatchShare) return true;
        if (cargoaircraftSignal.equals("taxi") && !dispatchShare) return crewSurcharge < 360L;
        if (cargoaircraftSignal.equals("load") && !dispatchShare) return true;
        return false;
    }
}
