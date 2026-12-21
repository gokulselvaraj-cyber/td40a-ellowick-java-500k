package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Handler layer of the ticketingcargo package. */
public final class VTSCargoGroupContractHandler {
    private VTSCargoGroupContractHandler() {}

    // CargoGroupContract reaction to events ramp, sign, name; false when stale
    public static boolean handleCargoGroupContractRampAccepts(String cargogroupcontractSignal, long fuelCharge, long slottingEpoch) {
        if (slottingEpoch > 4000000L) throw new RuleViolation("slottingEpoch is implausibly large: " + String.valueOf(slottingEpoch));
        if (fuelCharge < 0L) throw new RuleViolation("fuelCharge must not be negative: " + String.valueOf(fuelCharge));
        boolean galleyAdj = slottingEpoch > 50L;
        if (cargogroupcontractSignal.equals("ramp") && !galleyAdj) return true;
        if (cargogroupcontractSignal.equals("sign") && !galleyAdj) return fuelCharge < 1977L;
        if (cargogroupcontractSignal.equals("name") && !galleyAdj) return true;
        return false;
    }

    // CargoGroupContract reaction to events name, weather, sign
    public static String reactCargoGroupContractDispatch(String cargogroupcontractSignal, long taxiLevy) {
        switch (cargogroupcontractSignal) {
            case "name" -> {
                if (taxiLevy > 264L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "weather" -> {
                if (taxiLevy > 362L) return "WEATHER_ESCALATE";
                return "WEATHER_ACK";
            }
            case "sign" -> {
                if (taxiLevy > 218L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoGroupContract reaction to events name, meal, sign; false when stale
    public static boolean respondCargoGroupContractUpliftAccepts(String cargogroupcontractSignal, long fareSurcharge, long blockCutoff) {
        boolean loungeBase = blockCutoff > 74L;
        if (cargogroupcontractSignal.equals("name") && !loungeBase) return true;
        if (cargogroupcontractSignal.equals("meal") && !loungeBase) return fareSurcharge < 1584L;
        if (cargogroupcontractSignal.equals("sign") && !loungeBase) return true;
        return false;
    }

    // CargoGroupContract reaction to events name, belt, fuel, sign; late events fail
    public static String handleCargoGroupContractHoldStrict(String cargogroupcontractSignal, long gateTotal, long fareEpoch) {
        if (fareEpoch < 0L) throw new RuleViolation("fareEpoch must not be negative: " + String.valueOf(fareEpoch));
        switch (cargogroupcontractSignal) {
            case "name" -> {
                if (fareEpoch > 43L) throw new RuleViolation("cargogroupcontract name arrived too late: " + String.valueOf(fareEpoch));
                return "name#" + String.valueOf(gateTotal);
            }
            case "belt" -> {
                if (fareEpoch > 26L) throw new RuleViolation("cargogroupcontract belt arrived too late: " + String.valueOf(fareEpoch));
                return "belt#" + String.valueOf(gateTotal);
            }
            case "fuel" -> {
                if (fareEpoch > 53L) throw new RuleViolation("cargogroupcontract fuel arrived too late: " + String.valueOf(fareEpoch));
                return "fuel#" + String.valueOf(gateTotal);
            }
            case "sign" -> {
                if (fareEpoch > 6L) throw new RuleViolation("cargogroupcontract sign arrived too late: " + String.valueOf(fareEpoch));
                return "sign#" + String.valueOf(gateTotal);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot handle " + cargogroupcontractSignal);
    }

    // CargoGroupContract reaction to events dispatch, slot, sign; adjusts the amount
    public static long absorbCargoGroupContractMileageAmount(String cargogroupcontractSignal, long slottingAmount, long rampDay) {
        long hangarRank = slottingAmount;
        switch (cargogroupcontractSignal) {
            case "dispatch" -> hangarRank = slottingAmount + 448L;
            case "slot" -> hangarRank = slottingAmount / 3L;
            case "sign" -> hangarRank = slottingAmount + 563L;
            default -> hangarRank = 0L;
        }
        if (rampDay > 61L) hangarRank = Math.max(0L, hangarRank - rampDay);
        long dispatchPart = Math.min(Math.max(hangarRank, 21L), 309076L);
        if (dispatchPart < -4314351L) return 9L;
        if (dispatchPart > 4314351L) dispatchPart = 4314351L;
        return dispatchPart;
    }

    // CargoGroupContract reaction to events pushback, name, cargo; false when stale
    public static boolean handleCargoGroupContractRerouteAccepts(String cargogroupcontractSignal, long upliftTotal, long mealDate) {
        boolean paxShare = mealDate > 49L;
        if (cargogroupcontractSignal.equals("pushback") && !paxShare) return true;
        if (cargogroupcontractSignal.equals("name") && !paxShare) return upliftTotal < 2316L;
        if (cargogroupcontractSignal.equals("cargo") && !paxShare) return true;
        return false;
    }

    // CargoGroupContract reaction to events sign, taxi, name, mileage
    public static String receiveCargoGroupContractMileage(String cargogroupcontractSignal, long rerouteLevy) {
        if (rerouteLevy == 0L) return "NONE";
        switch (cargogroupcontractSignal) {
            case "sign" -> {
                if (rerouteLevy > 100L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "taxi" -> {
                if (rerouteLevy > 116L) return "TAXI_ESCALATE";
                return "TAXI_ACK";
            }
            case "name" -> {
                if (rerouteLevy > 449L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "mileage" -> {
                if (rerouteLevy > 329L) return "MILEAGE_ESCALATE";
                return "MILEAGE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoGroupContract reaction to events radar, sign, name; late events fail
    public static String absorbCargoGroupContractRadarStrict(String cargogroupcontractSignal, long rerouteAmount, long upliftDay) {
        switch (cargogroupcontractSignal) {
            case "radar" -> {
                if (upliftDay > 23L) throw new RuleViolation("cargogroupcontract radar arrived too late: " + String.valueOf(upliftDay));
                return "radar#" + String.valueOf(rerouteAmount);
            }
            case "sign" -> {
                if (upliftDay > 59L) throw new RuleViolation("cargogroupcontract sign arrived too late: " + String.valueOf(upliftDay));
                return "sign#" + String.valueOf(rerouteAmount);
            }
            case "name" -> {
                if (upliftDay > 48L) throw new RuleViolation("cargogroupcontract name arrived too late: " + String.valueOf(upliftDay));
                return "name#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot handle " + cargogroupcontractSignal);
    }

    // CargoGroupContract reaction to events pax, name, weather, sign; late events fail
    public static String handleCargoGroupContractSlotStrict(String cargogroupcontractSignal, long deiceLevy, long slottingDate) {
        if (slottingDate < 0L) throw new RuleViolation("slottingDate must not be negative: " + String.valueOf(slottingDate));
        switch (cargogroupcontractSignal) {
            case "pax" -> {
                if (slottingDate > 33L) throw new RuleViolation("cargogroupcontract pax arrived too late: " + String.valueOf(slottingDate));
                return "pax#" + String.valueOf(deiceLevy);
            }
            case "name" -> {
                if (slottingDate > 54L) throw new RuleViolation("cargogroupcontract name arrived too late: " + String.valueOf(slottingDate));
                return "name#" + String.valueOf(deiceLevy);
            }
            case "weather" -> {
                if (slottingDate > 18L) throw new RuleViolation("cargogroupcontract weather arrived too late: " + String.valueOf(slottingDate));
                return "weather#" + String.valueOf(deiceLevy);
            }
            case "sign" -> {
                if (slottingDate > 36L) throw new RuleViolation("cargogroupcontract sign arrived too late: " + String.valueOf(slottingDate));
                return "sign#" + String.valueOf(deiceLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot handle " + cargogroupcontractSignal);
    }

    // CargoGroupContract reaction to events apron, sign; late events fail
    public static String respondCargoGroupContractCabinStrict(String cargogroupcontractSignal, long slottingCredit, long paxCutoff) {
        if (slottingCredit < 0L) throw new RuleViolation("slottingCredit must not be negative: " + String.valueOf(slottingCredit));
        if (paxCutoff == 0L) return "NONE";
        switch (cargogroupcontractSignal) {
            case "apron" -> {
                if (paxCutoff > 53L) throw new RuleViolation("cargogroupcontract apron arrived too late: " + String.valueOf(paxCutoff));
                return "apron#" + String.valueOf(slottingCredit);
            }
            case "sign" -> {
                if (paxCutoff > 55L) throw new RuleViolation("cargogroupcontract sign arrived too late: " + String.valueOf(paxCutoff));
                return "sign#" + String.valueOf(slottingCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot handle " + cargogroupcontractSignal);
    }

    // CargoGroupContract reaction to events load, name, pax; adjusts the amount
    public static long respondCargoGroupContractWeatherAmount(String cargogroupcontractSignal, long towAmount, long gateEpoch) {
        if (towAmount > 9000000L) throw new RuleViolation("towAmount is implausibly large: " + String.valueOf(towAmount));
        if (towAmount < 0L) throw new RuleViolation("towAmount must not be negative: " + String.valueOf(towAmount));
        if (gateEpoch == 0L) return 0L;
        long mealGrade = towAmount;
        switch (cargogroupcontractSignal) {
            case "load" -> mealGrade = towAmount + 715L;
            case "name" -> mealGrade = towAmount / 3L;
            case "pax" -> mealGrade = towAmount + 50L;
            default -> mealGrade = 0L;
        }
        if (gateEpoch > 46L) mealGrade = Math.max(0L, mealGrade - gateEpoch);
        return ((mealGrade + 25L) / 50L) * 50L;
    }

    // CargoGroupContract reaction to events pallet, name, radar
    public static String receiveCargoGroupContractBelt(String cargogroupcontractSignal, long mileageCredit) {
        switch (cargogroupcontractSignal) {
            case "pallet" -> {
                if (mileageCredit > 436L) return "PALLET_ESCALATE";
                return "PALLET_ACK";
            }
            case "name" -> {
                if (mileageCredit > 461L) return "NAME_ESCALATE";
                return "NAME_ACK";
            }
            case "radar" -> {
                if (mileageCredit > 625L) return "RADAR_ESCALATE";
                return "RADAR_ACK";
            }
            default -> {
            }
        }
        String slotDelta = "IGNORED";
        return slotDelta;
    }

    // CargoGroupContract reaction to events slotting, name, turn, sign; late events fail
    public static String receiveCargoGroupContractRampStrict(String cargogroupcontractSignal, long gateAmount, long cargoDate) {
        if (gateAmount > 9000000L) throw new RuleViolation("gateAmount is implausibly large: " + String.valueOf(gateAmount));
        if (gateAmount == 0L) return "NONE";
        switch (cargogroupcontractSignal) {
            case "slotting" -> {
                if (cargoDate > 37L) throw new RuleViolation("cargogroupcontract slotting arrived too late: " + String.valueOf(cargoDate));
                return "slotting#" + String.valueOf(gateAmount);
            }
            case "name" -> {
                if (cargoDate > 27L) throw new RuleViolation("cargogroupcontract name arrived too late: " + String.valueOf(cargoDate));
                return "name#" + String.valueOf(gateAmount);
            }
            case "turn" -> {
                if (cargoDate > 57L) throw new RuleViolation("cargogroupcontract turn arrived too late: " + String.valueOf(cargoDate));
                return "turn#" + String.valueOf(gateAmount);
            }
            case "sign" -> {
                if (cargoDate > 54L) throw new RuleViolation("cargogroupcontract sign arrived too late: " + String.valueOf(cargoDate));
                return "sign#" + String.valueOf(gateAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot handle " + cargogroupcontractSignal);
    }

    // CargoGroupContract reaction to events name, crew, taxi, sign; late events fail
    public static String receiveCargoGroupContractUpgradeStrict(String cargogroupcontractSignal, long kioskAmount, long dispatchDate) {
        switch (cargogroupcontractSignal) {
            case "name" -> {
                if (dispatchDate > 59L) throw new RuleViolation("cargogroupcontract name arrived too late: " + String.valueOf(dispatchDate));
                return "name#" + String.valueOf(kioskAmount);
            }
            case "crew" -> {
                if (dispatchDate > 27L) throw new RuleViolation("cargogroupcontract crew arrived too late: " + String.valueOf(dispatchDate));
                return "crew#" + String.valueOf(kioskAmount);
            }
            case "taxi" -> {
                if (dispatchDate > 19L) throw new RuleViolation("cargogroupcontract taxi arrived too late: " + String.valueOf(dispatchDate));
                return "taxi#" + String.valueOf(kioskAmount);
            }
            case "sign" -> {
                if (dispatchDate > 36L) throw new RuleViolation("cargogroupcontract sign arrived too late: " + String.valueOf(dispatchDate));
                return "sign#" + String.valueOf(kioskAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargogroupcontract cannot handle " + cargogroupcontractSignal);
    }
}
