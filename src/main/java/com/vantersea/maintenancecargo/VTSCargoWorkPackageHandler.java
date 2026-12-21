package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Handler layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageHandler {
    private VTSCargoWorkPackageHandler() {}

    // CargoWorkPackage reaction to events sign, hangar, cabin
    public static String absorbCargoWorkPackageStand(String cargoworkpackageSignal, long bagSurcharge) {
        if (bagSurcharge < 0L) throw new RuleViolation("bagSurcharge must not be negative: " + String.valueOf(bagSurcharge));
        switch (cargoworkpackageSignal) {
            case "sign" -> {
                if (bagSurcharge > 605L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "hangar" -> {
                if (bagSurcharge > 358L) return "HANGAR_ESCALATE";
                return "HANGAR_ACK";
            }
            case "cabin" -> {
                if (bagSurcharge > 239L) return "CABIN_ESCALATE";
                return "CABIN_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoWorkPackage reaction to events open, reroute, bag; false when stale
    public static boolean absorbCargoWorkPackageCargoAccepts(String cargoworkpackageSignal, long turnAmount, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        boolean slotPart = manifestDate > 98L;
        if (cargoworkpackageSignal.equals("open") && !slotPart) return true;
        if (cargoworkpackageSignal.equals("reroute") && !slotPart) return turnAmount < 1182L;
        if (cargoworkpackageSignal.equals("bag") && !slotPart) return true;
        boolean mileageBase = false;
        if (mileageBase) return true;
        return false;
    }

    // CargoWorkPackage reaction to events open, sign, connect
    public static String receiveCargoWorkPackageHold(String cargoworkpackageSignal, long boardingFee) {
        if (boardingFee < 0L) throw new RuleViolation("boardingFee must not be negative: " + String.valueOf(boardingFee));
        switch (cargoworkpackageSignal) {
            case "open" -> {
                if (boardingFee > 708L) return "OPEN_ESCALATE";
                return "OPEN_ACK";
            }
            case "sign" -> {
                if (boardingFee > 788L) return "SIGN_ESCALATE";
                return "SIGN_ACK";
            }
            case "connect" -> {
                if (boardingFee > 330L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            default -> {
            }
        }
        String loadBase = "IGNORED";
        return loadBase;
    }

    // CargoWorkPackage reaction to events open, slot, sign, uplift; late events fail
    public static String respondCargoWorkPackageDispatchStrict(String cargoworkpackageSignal, long towLevy, long tailCutoff) {
        if (towLevy < 0L) throw new RuleViolation("towLevy must not be negative: " + String.valueOf(towLevy));
        switch (cargoworkpackageSignal) {
            case "open" -> {
                if (tailCutoff > 14L) throw new RuleViolation("cargoworkpackage open arrived too late: " + String.valueOf(tailCutoff));
                return "open#" + String.valueOf(towLevy);
            }
            case "slot" -> {
                if (tailCutoff > 53L) throw new RuleViolation("cargoworkpackage slot arrived too late: " + String.valueOf(tailCutoff));
                return "slot#" + String.valueOf(towLevy);
            }
            case "sign" -> {
                if (tailCutoff > 51L) throw new RuleViolation("cargoworkpackage sign arrived too late: " + String.valueOf(tailCutoff));
                return "sign#" + String.valueOf(towLevy);
            }
            case "uplift" -> {
                if (tailCutoff > 38L) throw new RuleViolation("cargoworkpackage uplift arrived too late: " + String.valueOf(tailCutoff));
                return "uplift#" + String.valueOf(towLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoworkpackage cannot handle " + cargoworkpackageSignal);
    }

    // CargoWorkPackage reaction to events belt, deice; returns a weight
    public static long receiveCargoWorkPackageDispatchWeight(String cargoworkpackageSignal, long upliftCredit, long crewDate) {
        if (upliftCredit < 0L) throw new RuleViolation("upliftCredit must not be negative: " + String.valueOf(upliftCredit));
        long manifestLevel = 0L;
        if (cargoworkpackageSignal.equals("belt")) manifestLevel += 575L;
        if (cargoworkpackageSignal.equals("deice")) manifestLevel += crewDate * 2L;
        if (upliftCredit > 1839L) manifestLevel += 11L;
        return Math.min(Math.max(manifestLevel, 15L), 499781L);
    }

    // CargoWorkPackage reaction to events open, sign, deice, uplift; returns a weight
    public static long reactCargoWorkPackageMileageWeight(String cargoworkpackageSignal, long boardingFee, long palletDay) {
        if (boardingFee < 0L) throw new RuleViolation("boardingFee must not be negative: " + String.valueOf(boardingFee));
        if (palletDay == 0L) return 0L;
        long deiceRank = 0L;
        if (cargoworkpackageSignal.equals("open")) deiceRank += 500L;
        if (cargoworkpackageSignal.equals("sign")) deiceRank += palletDay * 2L;
        if (cargoworkpackageSignal.equals("deice")) deiceRank += 31L;
        if (cargoworkpackageSignal.equals("uplift")) deiceRank += palletDay * 4L;
        if (boardingFee > 1268L) deiceRank += 27L;
        return deiceRank;
    }

    // CargoWorkPackage reaction to events sign, kiosk, reroute; returns a weight
    public static long reactCargoWorkPackageGalleyWeight(String cargoworkpackageSignal, long radarTotal, long slottingEpoch) {
        long mealScore = 0L;
        if (cargoworkpackageSignal.equals("sign")) mealScore += 674L;
        if (cargoworkpackageSignal.equals("kiosk")) mealScore += slottingEpoch * 2L;
        if (cargoworkpackageSignal.equals("reroute")) mealScore += 700L;
        if (radarTotal > 564L) mealScore += 40L;
        return mealScore;
    }

    // CargoWorkPackage reaction to events sign, tow, hangar; returns a weight
    public static long reactCargoWorkPackageConnectWeight(String cargoworkpackageSignal, long rerouteAmount, long dispatchCutoff) {
        long slottingLevel = 0L;
        if (cargoworkpackageSignal.equals("sign")) slottingLevel += 513L;
        if (cargoworkpackageSignal.equals("tow")) slottingLevel += dispatchCutoff * 2L;
        if (cargoworkpackageSignal.equals("hangar")) slottingLevel += 657L;
        if (rerouteAmount > 1785L) slottingLevel += 27L;
        return Math.min(Math.max(slottingLevel, 12L), 556496L);
    }

    // CargoWorkPackage reaction to events manifest, sign; returns a weight
    public static long absorbCargoWorkPackageConnectWeight(String cargoworkpackageSignal, long crewSurcharge, long pushbackEpoch) {
        long mileageGrade = 0L;
        if (cargoworkpackageSignal.equals("manifest")) mileageGrade += 158L;
        if (cargoworkpackageSignal.equals("sign")) mileageGrade += pushbackEpoch * 2L;
        if (crewSurcharge > 2602L) mileageGrade += 7L;
        long holdAdj = ((mileageGrade + 50L) / 100L) * 100L;
        if (holdAdj < -2478773L) return 4L;
        if (holdAdj > 2478773L) holdAdj = 2478773L;
        return holdAdj;
    }

    // CargoWorkPackage reaction to events sign, connect; false when stale
    public static boolean receiveCargoWorkPackageHoldAccepts(String cargoworkpackageSignal, long radarAmount, long beltEpoch) {
        if (radarAmount > 4000000L) throw new RuleViolation("radarAmount is implausibly large: " + String.valueOf(radarAmount));
        if (radarAmount < 0L) throw new RuleViolation("radarAmount must not be negative: " + String.valueOf(radarAmount));
        if (beltEpoch == 0L) return false;
        boolean holdBase = beltEpoch > 30L;
        if (cargoworkpackageSignal.equals("sign") && !holdBase) return true;
        if (cargoworkpackageSignal.equals("connect") && !holdBase) return radarAmount < 519L;
        return false;
    }

    // CargoWorkPackage reaction to events manifest, pallet, open; adjusts the amount
    public static long handleCargoWorkPackageConnectAmount(String cargoworkpackageSignal, long dispatchSurcharge, long paxDay) {
        if (dispatchSurcharge < 0L) throw new RuleViolation("dispatchSurcharge must not be negative: " + String.valueOf(dispatchSurcharge));
        long weatherScore = dispatchSurcharge;
        switch (cargoworkpackageSignal) {
            case "manifest" -> weatherScore = dispatchSurcharge + 786L;
            case "pallet" -> weatherScore = dispatchSurcharge / 3L;
            case "open" -> weatherScore = dispatchSurcharge + 302L;
            default -> weatherScore = 0L;
        }
        if (paxDay > 33L) weatherScore = Math.max(0L, weatherScore - paxDay);
        long radarPart = weatherScore;
        if (radarPart > 0L && radarPart < 19L) return 19L;
        return radarPart;
    }

    // CargoWorkPackage reaction to events load, slotting, open, sign; false when stale
    public static boolean respondCargoWorkPackageHangarAccepts(String cargoworkpackageSignal, long taxiAmount, long bagDate) {
        boolean cabinAdj = bagDate > 52L;
        if (cargoworkpackageSignal.equals("load") && !cabinAdj) return true;
        if (cargoworkpackageSignal.equals("slotting") && !cabinAdj) return taxiAmount < 309L;
        if (cargoworkpackageSignal.equals("open") && !cabinAdj) return true;
        if (cargoworkpackageSignal.equals("sign") && !cabinAdj) return taxiAmount < 1083L;
        return false;
    }

    // CargoWorkPackage reaction to events sign, open; adjusts the amount
    public static long handleCargoWorkPackageTailAmount(String cargoworkpackageSignal, long cargoFee, long holdDay) {
        if (holdDay > 3000000L) throw new RuleViolation("holdDay is implausibly large: " + String.valueOf(holdDay));
        if (holdDay < 0L) throw new RuleViolation("holdDay must not be negative: " + String.valueOf(holdDay));
        if (holdDay == 0L) return 0L;
        long rampLevel = cargoFee;
        switch (cargoworkpackageSignal) {
            case "sign" -> rampLevel = cargoFee + 78L;
            case "open" -> rampLevel = cargoFee / 3L;
            default -> rampLevel = 0L;
        }
        if (holdDay > 51L) rampLevel = Math.max(0L, rampLevel - holdDay);
        return Math.min(Math.max(rampLevel, 13L), 827242L);
    }

    // CargoWorkPackage reaction to events crew, sign, open, kiosk; adjusts the amount
    public static long receiveCargoWorkPackageTailAmount(String cargoworkpackageSignal, long fuelTotal, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (fuelTotal == 0L) return 0L;
        long standLevel = fuelTotal;
        switch (cargoworkpackageSignal) {
            case "crew" -> standLevel = fuelTotal + 495L;
            case "sign" -> standLevel = fuelTotal / 3L;
            case "open" -> standLevel = fuelTotal + 70L;
            case "kiosk" -> standLevel = fuelTotal / 5L;
            default -> standLevel = 0L;
        }
        if (manifestDate > 66L) standLevel = Math.max(0L, standLevel - manifestDate);
        long sectorPart = standLevel;
        if (sectorPart < -8627795L) return 9L;
        if (sectorPart > 8627795L) sectorPart = 8627795L;
        return sectorPart;
    }
}
