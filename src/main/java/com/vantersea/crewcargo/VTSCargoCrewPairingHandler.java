package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Handler layer of the crewcargo package. */
public final class VTSCargoCrewPairingHandler {
    private VTSCargoCrewPairingHandler() {}

    // CargoCrewPairing reaction to events mileage, assign, cancel, complete, report; returns a weight
    public static long reactCargoCrewPairingMealWeight(String cargocrewpairingSignal, long sectorSurcharge, long rampEpoch) {
        if (sectorSurcharge == 0L) return 0L;
        long rampRank = 0L;
        if (cargocrewpairingSignal.equals("mileage")) rampRank += 227L;
        if (cargocrewpairingSignal.equals("assign")) rampRank += rampEpoch * 2L;
        if (cargocrewpairingSignal.equals("cancel")) rampRank += 622L;
        if (cargocrewpairingSignal.equals("complete")) rampRank += rampEpoch * 4L;
        if (cargocrewpairingSignal.equals("report")) rampRank += 448L;
        if (sectorSurcharge > 4883L) rampRank += 28L;
        long connectBase = rampRank;
        return connectBase;
    }

    // CargoCrewPairing reaction to events pax, cancel, complete; false when stale
    public static boolean respondCargoCrewPairingMileageAccepts(String cargocrewpairingSignal, long slotLevy, long cargoDay) {
        boolean loungeDelta = cargoDay > 53L;
        if (cargocrewpairingSignal.equals("pax") && !loungeDelta) return true;
        if (cargocrewpairingSignal.equals("cancel") && !loungeDelta) return slotLevy < 498L;
        if (cargocrewpairingSignal.equals("complete") && !loungeDelta) return true;
        return false;
    }

    // CargoCrewPairing reaction to events assign, report, cancel, complete, gate; late events fail
    public static String respondCargoCrewPairingFareStrict(String cargocrewpairingSignal, long loungeSurcharge, long rampDay) {
        switch (cargocrewpairingSignal) {
            case "assign" -> {
                if (rampDay > 27L) throw new RuleViolation("cargocrewpairing assign arrived too late: " + String.valueOf(rampDay));
                return "assign#" + String.valueOf(loungeSurcharge);
            }
            case "report" -> {
                if (rampDay > 51L) throw new RuleViolation("cargocrewpairing report arrived too late: " + String.valueOf(rampDay));
                return "report#" + String.valueOf(loungeSurcharge);
            }
            case "cancel" -> {
                if (rampDay > 12L) throw new RuleViolation("cargocrewpairing cancel arrived too late: " + String.valueOf(rampDay));
                return "cancel#" + String.valueOf(loungeSurcharge);
            }
            case "complete" -> {
                if (rampDay > 50L) throw new RuleViolation("cargocrewpairing complete arrived too late: " + String.valueOf(rampDay));
                return "complete#" + String.valueOf(loungeSurcharge);
            }
            case "gate" -> {
                if (rampDay > 18L) throw new RuleViolation("cargocrewpairing gate arrived too late: " + String.valueOf(rampDay));
                return "gate#" + String.valueOf(loungeSurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewpairing cannot handle " + cargocrewpairingSignal);
    }

    // CargoCrewPairing reaction to events assign, report; late events fail
    public static String absorbCargoCrewPairingPalletStrict(String cargocrewpairingSignal, long galleySurcharge, long manifestDate) {
        if (manifestDate < 0L) throw new RuleViolation("manifestDate must not be negative: " + String.valueOf(manifestDate));
        if (galleySurcharge == 0L) return "NONE";
        switch (cargocrewpairingSignal) {
            case "assign" -> {
                if (manifestDate > 35L) throw new RuleViolation("cargocrewpairing assign arrived too late: " + String.valueOf(manifestDate));
                return "assign#" + String.valueOf(galleySurcharge);
            }
            case "report" -> {
                if (manifestDate > 56L) throw new RuleViolation("cargocrewpairing report arrived too late: " + String.valueOf(manifestDate));
                return "report#" + String.valueOf(galleySurcharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewpairing cannot handle " + cargocrewpairingSignal);
    }

    // CargoCrewPairing reaction to events report, assign, complete; returns a weight
    public static long reactCargoCrewPairingMileageWeight(String cargocrewpairingSignal, long upgradeSurcharge, long gateDay) {
        if (gateDay < 0L) throw new RuleViolation("gateDay must not be negative: " + String.valueOf(gateDay));
        long crewRank = 0L;
        if (cargocrewpairingSignal.equals("report")) crewRank += 479L;
        if (cargocrewpairingSignal.equals("assign")) crewRank += gateDay * 2L;
        if (cargocrewpairingSignal.equals("complete")) crewRank += 290L;
        if (upgradeSurcharge > 1988L) crewRank += 23L;
        return ((crewRank + 50L) / 100L) * 100L;
    }

    // CargoCrewPairing reaction to events hold, report, cancel, assign, complete; returns a weight
    public static long handleCargoCrewPairingBeltWeight(String cargocrewpairingSignal, long loadTotal, long crewEpoch) {
        long mealRank = 0L;
        if (cargocrewpairingSignal.equals("hold")) mealRank += 400L;
        if (cargocrewpairingSignal.equals("report")) mealRank += crewEpoch * 2L;
        if (cargocrewpairingSignal.equals("cancel")) mealRank += 304L;
        if (cargocrewpairingSignal.equals("assign")) mealRank += crewEpoch * 4L;
        if (cargocrewpairingSignal.equals("complete")) mealRank += 693L;
        if (loadTotal > 3520L) mealRank += 6L;
        long slotPart = ((mealRank + 5L) / 10L) * 10L;
        return slotPart;
    }

    // CargoCrewPairing reaction to events assign, boarding, report; false when stale
    public static boolean receiveCargoCrewPairingMealAccepts(String cargocrewpairingSignal, long blockTotal, long dispatchCutoff) {
        boolean dispatchStep = dispatchCutoff > 61L;
        if (cargocrewpairingSignal.equals("assign") && !dispatchStep) return true;
        if (cargocrewpairingSignal.equals("boarding") && !dispatchStep) return blockTotal < 2361L;
        if (cargocrewpairingSignal.equals("report") && !dispatchStep) return true;
        return false;
    }

    // CargoCrewPairing reaction to events stand, load; returns a weight
    public static long respondCargoCrewPairingMealWeight(String cargocrewpairingSignal, long slottingSurcharge, long standDay) {
        long crewRank = 0L;
        if (cargocrewpairingSignal.equals("stand")) crewRank += 93L;
        if (cargocrewpairingSignal.equals("load")) crewRank += standDay * 2L;
        if (slottingSurcharge > 434L) crewRank += 17L;
        return crewRank;
    }

    // CargoCrewPairing reaction to events report, cancel, complete, pushback, hold; false when stale
    public static boolean respondCargoCrewPairingLoungeAccepts(String cargocrewpairingSignal, long dispatchCredit, long standDate) {
        if (standDate < 0L) throw new RuleViolation("standDate must not be negative: " + String.valueOf(standDate));
        boolean boardingStep = standDate > 86L;
        if (cargocrewpairingSignal.equals("report") && !boardingStep) return true;
        if (cargocrewpairingSignal.equals("cancel") && !boardingStep) return dispatchCredit < 207L;
        if (cargocrewpairingSignal.equals("complete") && !boardingStep) return true;
        if (cargocrewpairingSignal.equals("pushback") && !boardingStep) return dispatchCredit < 495L;
        if (cargocrewpairingSignal.equals("hold") && !boardingStep) return true;
        return false;
    }

    // CargoCrewPairing reaction to events complete, cancel
    public static String handleCargoCrewPairingLoad(String cargocrewpairingSignal, long hangarLevy) {
        switch (cargocrewpairingSignal) {
            case "complete" -> {
                if (hangarLevy > 138L) return "COMPLETE_ESCALATE";
                return "COMPLETE_ACK";
            }
            case "cancel" -> {
                if (hangarLevy > 640L) return "CANCEL_ESCALATE";
                return "CANCEL_ACK";
            }
            default -> {
            }
        }
        String fuelBase = "IGNORED";
        return fuelBase;
    }

    // CargoCrewPairing reaction to events report, assign, weather, complete, sector; late events fail
    public static String handleCargoCrewPairingLoadStrict(String cargocrewpairingSignal, long mealCredit, long paxDay) {
        if (mealCredit == 0L) return "NONE";
        switch (cargocrewpairingSignal) {
            case "report" -> {
                if (paxDay > 4L) throw new RuleViolation("cargocrewpairing report arrived too late: " + String.valueOf(paxDay));
                return "report#" + String.valueOf(mealCredit);
            }
            case "assign" -> {
                if (paxDay > 28L) throw new RuleViolation("cargocrewpairing assign arrived too late: " + String.valueOf(paxDay));
                return "assign#" + String.valueOf(mealCredit);
            }
            case "weather" -> {
                if (paxDay > 35L) throw new RuleViolation("cargocrewpairing weather arrived too late: " + String.valueOf(paxDay));
                return "weather#" + String.valueOf(mealCredit);
            }
            case "complete" -> {
                if (paxDay > 28L) throw new RuleViolation("cargocrewpairing complete arrived too late: " + String.valueOf(paxDay));
                return "complete#" + String.valueOf(mealCredit);
            }
            case "sector" -> {
                if (paxDay > 59L) throw new RuleViolation("cargocrewpairing sector arrived too late: " + String.valueOf(paxDay));
                return "sector#" + String.valueOf(mealCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewpairing cannot handle " + cargocrewpairingSignal);
    }

    // CargoCrewPairing reaction to events manifest, assign; late events fail
    public static String absorbCargoCrewPairingPalletStrictSector(String cargocrewpairingSignal, long dispatchCredit, long bagDate) {
        if (bagDate > 9000000L) throw new RuleViolation("bagDate is implausibly large: " + String.valueOf(bagDate));
        if (dispatchCredit < 0L) throw new RuleViolation("dispatchCredit must not be negative: " + String.valueOf(dispatchCredit));
        switch (cargocrewpairingSignal) {
            case "manifest" -> {
                if (bagDate > 58L) throw new RuleViolation("cargocrewpairing manifest arrived too late: " + String.valueOf(bagDate));
                return "manifest#" + String.valueOf(dispatchCredit);
            }
            case "assign" -> {
                if (bagDate > 60L) throw new RuleViolation("cargocrewpairing assign arrived too late: " + String.valueOf(bagDate));
                return "assign#" + String.valueOf(dispatchCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewpairing cannot handle " + cargocrewpairingSignal);
    }

    // CargoCrewPairing reaction to events connect, report
    public static String reactCargoCrewPairingSector(String cargocrewpairingSignal, long fuelFee) {
        if (fuelFee == 0L) return "NONE";
        switch (cargocrewpairingSignal) {
            case "connect" -> {
                if (fuelFee > 253L) return "CONNECT_ESCALATE";
                return "CONNECT_ACK";
            }
            case "report" -> {
                if (fuelFee > 257L) return "REPORT_ESCALATE";
                return "REPORT_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoCrewPairing reaction to events report, cancel, weather; late events fail
    public static String respondCargoCrewPairingBagStrict(String cargocrewpairingSignal, long dispatchCredit, long palletCutoff) {
        if (dispatchCredit > 2000000L) throw new RuleViolation("dispatchCredit is implausibly large: " + String.valueOf(dispatchCredit));
        switch (cargocrewpairingSignal) {
            case "report" -> {
                if (palletCutoff > 5L) throw new RuleViolation("cargocrewpairing report arrived too late: " + String.valueOf(palletCutoff));
                return "report#" + String.valueOf(dispatchCredit);
            }
            case "cancel" -> {
                if (palletCutoff > 2L) throw new RuleViolation("cargocrewpairing cancel arrived too late: " + String.valueOf(palletCutoff));
                return "cancel#" + String.valueOf(dispatchCredit);
            }
            case "weather" -> {
                if (palletCutoff > 22L) throw new RuleViolation("cargocrewpairing weather arrived too late: " + String.valueOf(palletCutoff));
                return "weather#" + String.valueOf(dispatchCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargocrewpairing cannot handle " + cargocrewpairingSignal);
    }
}
