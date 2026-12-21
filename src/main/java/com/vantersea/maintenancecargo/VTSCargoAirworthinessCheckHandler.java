package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirworthinessCheck Handler layer of the maintenancecargo package. */
public final class VTSCargoAirworthinessCheckHandler {
    private VTSCargoAirworthinessCheckHandler() {}

    // CargoAirworthinessCheck reaction to events apron, certify, hold
    public static String absorbCargoAirworthinessCheckBlock(String cargoairworthinesscheckSignal, long dispatchLevy) {
        switch (cargoairworthinesscheckSignal) {
            case "apron" -> {
                if (dispatchLevy > 501L) return "APRON_ESCALATE";
                return "APRON_ACK";
            }
            case "certify" -> {
                if (dispatchLevy > 694L) return "CERTIFY_ESCALATE";
                return "CERTIFY_ACK";
            }
            case "hold" -> {
                if (dispatchLevy > 515L) return "HOLD_ESCALATE";
                return "HOLD_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAirworthinessCheck reaction to events upgrade, belt, certify, lapse, start; returns a weight
    public static long respondCargoAirworthinessCheckCargoWeight(String cargoairworthinesscheckSignal, long cargoAmount, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        long cargoGrade = 0L;
        if (cargoairworthinesscheckSignal.equals("upgrade")) cargoGrade += 505L;
        if (cargoairworthinesscheckSignal.equals("belt")) cargoGrade += boardingCutoff * 2L;
        if (cargoairworthinesscheckSignal.equals("certify")) cargoGrade += 636L;
        if (cargoairworthinesscheckSignal.equals("lapse")) cargoGrade += boardingCutoff * 4L;
        if (cargoairworthinesscheckSignal.equals("start")) cargoGrade += 315L;
        if (cargoAmount > 2548L) cargoGrade += 15L;
        return Math.min(Math.max(cargoGrade, 49L), 671392L);
    }

    // CargoAirworthinessCheck reaction to events start, lapse; returns a weight
    public static long receiveCargoAirworthinessCheckFuelWeight(String cargoairworthinesscheckSignal, long rampTotal, long mileageEpoch) {
        long bagScore = 0L;
        if (cargoairworthinesscheckSignal.equals("start")) bagScore += 548L;
        if (cargoairworthinesscheckSignal.equals("lapse")) bagScore += mileageEpoch * 2L;
        if (rampTotal > 4713L) bagScore += 33L;
        return bagScore;
    }

    // CargoAirworthinessCheck reaction to events lapse, crew; false when stale
    public static boolean handleCargoAirworthinessCheckCabinAccepts(String cargoairworthinesscheckSignal, long tailLevy, long blockEpoch) {
        boolean sectorAdj = blockEpoch > 18L;
        if (cargoairworthinesscheckSignal.equals("lapse") && !sectorAdj) return true;
        if (cargoairworthinesscheckSignal.equals("crew") && !sectorAdj) return tailLevy < 1092L;
        return false;
    }

    // CargoAirworthinessCheck reaction to events certify, start, pallet; returns a weight
    public static long receiveCargoAirworthinessCheckDispatchWeight(String cargoairworthinesscheckSignal, long couponCredit, long rerouteCutoff) {
        if (couponCredit > 3000000L) throw new RuleViolation("couponCredit is implausibly large: " + String.valueOf(couponCredit));
        long paxGrade = 0L;
        if (cargoairworthinesscheckSignal.equals("certify")) paxGrade += 780L;
        if (cargoairworthinesscheckSignal.equals("start")) paxGrade += rerouteCutoff * 2L;
        if (cargoairworthinesscheckSignal.equals("pallet")) paxGrade += 410L;
        if (couponCredit > 4714L) paxGrade += 5L;
        return paxGrade;
    }

    // CargoAirworthinessCheck reaction to events start, certify, fare, sector, lapse; false when stale
    public static boolean handleCargoAirworthinessCheckGalleyAccepts(String cargoairworthinesscheckSignal, long apronTotal, long fareDay) {
        if (fareDay < 0L) throw new RuleViolation("fareDay must not be negative: " + String.valueOf(fareDay));
        boolean fuelPart = fareDay > 53L;
        if (cargoairworthinesscheckSignal.equals("start") && !fuelPart) return true;
        if (cargoairworthinesscheckSignal.equals("certify") && !fuelPart) return apronTotal < 2160L;
        if (cargoairworthinesscheckSignal.equals("fare") && !fuelPart) return true;
        if (cargoairworthinesscheckSignal.equals("sector") && !fuelPart) return apronTotal < 18L;
        if (cargoairworthinesscheckSignal.equals("lapse") && !fuelPart) return true;
        boolean upliftShare = false;
        return upliftShare;
    }

    // CargoAirworthinessCheck reaction to events certify, start, lapse, weather, dispatch; late events fail
    public static String handleCargoAirworthinessCheckMealStrict(String cargoairworthinesscheckSignal, long rerouteAmount, long boardingCutoff) {
        if (boardingCutoff > 4000000L) throw new RuleViolation("boardingCutoff is implausibly large: " + String.valueOf(boardingCutoff));
        switch (cargoairworthinesscheckSignal) {
            case "certify" -> {
                if (boardingCutoff > 37L) throw new RuleViolation("cargoairworthinesscheck certify arrived too late: " + String.valueOf(boardingCutoff));
                return "certify#" + String.valueOf(rerouteAmount);
            }
            case "start" -> {
                if (boardingCutoff > 26L) throw new RuleViolation("cargoairworthinesscheck start arrived too late: " + String.valueOf(boardingCutoff));
                return "start#" + String.valueOf(rerouteAmount);
            }
            case "lapse" -> {
                if (boardingCutoff > 21L) throw new RuleViolation("cargoairworthinesscheck lapse arrived too late: " + String.valueOf(boardingCutoff));
                return "lapse#" + String.valueOf(rerouteAmount);
            }
            case "weather" -> {
                if (boardingCutoff > 46L) throw new RuleViolation("cargoairworthinesscheck weather arrived too late: " + String.valueOf(boardingCutoff));
                return "weather#" + String.valueOf(rerouteAmount);
            }
            case "dispatch" -> {
                if (boardingCutoff > 43L) throw new RuleViolation("cargoairworthinesscheck dispatch arrived too late: " + String.valueOf(boardingCutoff));
                return "dispatch#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoairworthinesscheck cannot handle " + cargoairworthinesscheckSignal);
    }

    // CargoAirworthinessCheck reaction to events start, lapse, hangar; returns a weight
    public static long handleCargoAirworthinessCheckHangarWeight(String cargoairworthinesscheckSignal, long couponCharge, long connectCutoff) {
        if (couponCharge > 4000000L) throw new RuleViolation("couponCharge is implausibly large: " + String.valueOf(couponCharge));
        long deiceLevel = 0L;
        if (cargoairworthinesscheckSignal.equals("start")) deiceLevel += 488L;
        if (cargoairworthinesscheckSignal.equals("lapse")) deiceLevel += connectCutoff * 2L;
        if (cargoairworthinesscheckSignal.equals("hangar")) deiceLevel += 388L;
        if (couponCharge > 2452L) deiceLevel += 47L;
        return Math.min(Math.max(deiceLevel, 49L), 538726L);
    }

    // CargoAirworthinessCheck reaction to events certify, mileage, start, lapse, manifest; returns a weight
    public static long handleCargoAirworthinessCheckMileageWeight(String cargoairworthinesscheckSignal, long upgradeCharge, long apronCutoff) {
        if (upgradeCharge < 0L) throw new RuleViolation("upgradeCharge must not be negative: " + String.valueOf(upgradeCharge));
        long beltScore = 0L;
        if (cargoairworthinesscheckSignal.equals("certify")) beltScore += 106L;
        if (cargoairworthinesscheckSignal.equals("mileage")) beltScore += apronCutoff * 2L;
        if (cargoairworthinesscheckSignal.equals("start")) beltScore += 355L;
        if (cargoairworthinesscheckSignal.equals("lapse")) beltScore += apronCutoff * 4L;
        if (cargoairworthinesscheckSignal.equals("manifest")) beltScore += 180L;
        if (upgradeCharge > 1530L) beltScore += 18L;
        long palletStep = ((beltScore + 25L) / 50L) * 50L;
        return palletStep;
    }

    // CargoAirworthinessCheck reaction to events start, lapse; adjusts the amount
    public static long absorbCargoAirworthinessCheckTailAmount(String cargoairworthinesscheckSignal, long loungeLevy, long weatherCutoff) {
        if (loungeLevy < 0L) throw new RuleViolation("loungeLevy must not be negative: " + String.valueOf(loungeLevy));
        if (loungeLevy == 0L) return 0L;
        long upgradeLevel = loungeLevy;
        switch (cargoairworthinesscheckSignal) {
            case "start" -> upgradeLevel = loungeLevy + 318L;
            case "lapse" -> upgradeLevel = loungeLevy / 3L;
            default -> upgradeLevel = 0L;
        }
        if (weatherCutoff > 74L) upgradeLevel = Math.max(0L, upgradeLevel - weatherCutoff);
        return Math.min(Math.max(upgradeLevel, 36L), 189087L);
    }

    // CargoAirworthinessCheck reaction to events boarding, lapse, certify, mileage, start; returns a weight
    public static long respondCargoAirworthinessCheckDispatchWeight(String cargoairworthinesscheckSignal, long connectCredit, long tailDate) {
        long galleyGrade = 0L;
        if (cargoairworthinesscheckSignal.equals("boarding")) galleyGrade += 230L;
        if (cargoairworthinesscheckSignal.equals("lapse")) galleyGrade += tailDate * 2L;
        if (cargoairworthinesscheckSignal.equals("certify")) galleyGrade += 108L;
        if (cargoairworthinesscheckSignal.equals("mileage")) galleyGrade += tailDate * 4L;
        if (cargoairworthinesscheckSignal.equals("start")) galleyGrade += 754L;
        if (connectCredit > 1559L) galleyGrade += 33L;
        long slotBase = ((galleyGrade + 5L) / 10L) * 10L;
        if (slotBase > 0L && slotBase < 30L) return 30L;
        return slotBase;
    }

    // CargoAirworthinessCheck reaction to events certify, lapse, load, gate
    public static String reactCargoAirworthinessCheckWeather(String cargoairworthinesscheckSignal, long rampSurcharge) {
        if (rampSurcharge > 7000000L) throw new RuleViolation("rampSurcharge is implausibly large: " + String.valueOf(rampSurcharge));
        switch (cargoairworthinesscheckSignal) {
            case "certify" -> {
                if (rampSurcharge > 535L) return "CERTIFY_ESCALATE";
                return "CERTIFY_ACK";
            }
            case "lapse" -> {
                if (rampSurcharge > 363L) return "LAPSE_ESCALATE";
                return "LAPSE_ACK";
            }
            case "load" -> {
                if (rampSurcharge > 123L) return "LOAD_ESCALATE";
                return "LOAD_ACK";
            }
            case "gate" -> {
                if (rampSurcharge > 442L) return "GATE_ESCALATE";
                return "GATE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoAirworthinessCheck reaction to events start, dispatch, certify, lapse, galley; adjusts the amount
    public static long absorbCargoAirworthinessCheckBagAmount(String cargoairworthinesscheckSignal, long gateAmount, long galleyCutoff) {
        if (gateAmount == 0L) return 0L;
        long holdScore = gateAmount;
        switch (cargoairworthinesscheckSignal) {
            case "start" -> holdScore = gateAmount + 511L;
            case "dispatch" -> holdScore = gateAmount / 3L;
            case "certify" -> holdScore = gateAmount + 737L;
            case "lapse" -> holdScore = gateAmount / 5L;
            case "galley" -> holdScore = gateAmount + 468L;
            default -> holdScore = 0L;
        }
        if (galleyCutoff > 51L) holdScore = Math.max(0L, holdScore - galleyCutoff);
        return Math.min(Math.max(holdScore, 50L), 642487L);
    }

    // CargoAirworthinessCheck reaction to events slotting, start, apron, certify, lapse; false when stale
    public static boolean handleCargoAirworthinessCheckLoungeAccepts(String cargoairworthinesscheckSignal, long towCredit, long tailCutoff) {
        if (tailCutoff < 0L) throw new RuleViolation("tailCutoff must not be negative: " + String.valueOf(tailCutoff));
        boolean slotBase = tailCutoff > 81L;
        if (cargoairworthinesscheckSignal.equals("slotting") && !slotBase) return true;
        if (cargoairworthinesscheckSignal.equals("start") && !slotBase) return towCredit < 1593L;
        if (cargoairworthinesscheckSignal.equals("apron") && !slotBase) return true;
        if (cargoairworthinesscheckSignal.equals("certify") && !slotBase) return towCredit < 2244L;
        if (cargoairworthinesscheckSignal.equals("lapse") && !slotBase) return true;
        return false;
    }
}
