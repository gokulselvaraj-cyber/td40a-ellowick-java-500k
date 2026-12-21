package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Handler layer of the flightopscargo package. */
public final class VTSCargoRotationHandler {
    private VTSCargoRotationHandler() {}

    // CargoRotation reaction to events uplift, release, fly; false when stale
    public static boolean absorbCargoRotationStandAccepts(String cargorotationSignal, long dispatchFee, long boardingDay) {
        if (boardingDay < 0L) throw new RuleViolation("boardingDay must not be negative: " + String.valueOf(boardingDay));
        if (dispatchFee == 0L) return false;
        boolean paxStep = boardingDay > 104L;
        if (cargorotationSignal.equals("uplift") && !paxStep) return true;
        if (cargorotationSignal.equals("release") && !paxStep) return dispatchFee < 2400L;
        if (cargorotationSignal.equals("fly") && !paxStep) return true;
        boolean gatePart = false;
        return gatePart;
    }

    // CargoRotation reaction to events release, fly, pallet; returns a weight
    public static long respondCargoRotationTurnWeight(String cargorotationSignal, long cargoFee, long palletEpoch) {
        long holdScore = 0L;
        if (cargorotationSignal.equals("release")) holdScore += 694L;
        if (cargorotationSignal.equals("fly")) holdScore += palletEpoch * 2L;
        if (cargorotationSignal.equals("pallet")) holdScore += 516L;
        if (cargoFee > 419L) holdScore += 32L;
        return holdScore;
    }

    // CargoRotation reaction to events release, coupon, fly, cargo; late events fail
    public static String reactCargoRotationFuelStrict(String cargorotationSignal, long towCredit, long loungeDate) {
        switch (cargorotationSignal) {
            case "release" -> {
                if (loungeDate > 32L) throw new RuleViolation("cargorotation release arrived too late: " + String.valueOf(loungeDate));
                return "release#" + String.valueOf(towCredit);
            }
            case "coupon" -> {
                if (loungeDate > 16L) throw new RuleViolation("cargorotation coupon arrived too late: " + String.valueOf(loungeDate));
                return "coupon#" + String.valueOf(towCredit);
            }
            case "fly" -> {
                if (loungeDate > 7L) throw new RuleViolation("cargorotation fly arrived too late: " + String.valueOf(loungeDate));
                return "fly#" + String.valueOf(towCredit);
            }
            case "cargo" -> {
                if (loungeDate > 55L) throw new RuleViolation("cargorotation cargo arrived too late: " + String.valueOf(loungeDate));
                return "cargo#" + String.valueOf(towCredit);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorotation cannot handle " + cargorotationSignal);
    }

    // CargoRotation reaction to events crew, release
    public static String reactCargoRotationTaxi(String cargorotationSignal, long deiceLevy) {
        if (deiceLevy == 0L) return "NONE";
        switch (cargorotationSignal) {
            case "crew" -> {
                if (deiceLevy > 786L) return "CREW_ESCALATE";
                return "CREW_ACK";
            }
            case "release" -> {
                if (deiceLevy > 625L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            default -> {
            }
        }
        String mileageShare = "IGNORED";
        if (mileageShare.equals("")) return "NONE";
        return mileageShare;
    }

    // CargoRotation reaction to events release, fly; late events fail
    public static String absorbCargoRotationManifestStrict(String cargorotationSignal, long rerouteAmount, long slottingEpoch) {
        switch (cargorotationSignal) {
            case "release" -> {
                if (slottingEpoch > 52L) throw new RuleViolation("cargorotation release arrived too late: " + String.valueOf(slottingEpoch));
                return "release#" + String.valueOf(rerouteAmount);
            }
            case "fly" -> {
                if (slottingEpoch > 28L) throw new RuleViolation("cargorotation fly arrived too late: " + String.valueOf(slottingEpoch));
                return "fly#" + String.valueOf(rerouteAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorotation cannot handle " + cargorotationSignal);
    }

    // CargoRotation reaction to events release, hold, belt; returns a weight
    public static long absorbCargoRotationDeiceWeight(String cargorotationSignal, long gateLevy, long towEpoch) {
        if (gateLevy < 0L) throw new RuleViolation("gateLevy must not be negative: " + String.valueOf(gateLevy));
        if (towEpoch == 0L) return 0L;
        long boardingRank = 0L;
        if (cargorotationSignal.equals("release")) boardingRank += 474L;
        if (cargorotationSignal.equals("hold")) boardingRank += towEpoch * 2L;
        if (cargorotationSignal.equals("belt")) boardingRank += 188L;
        if (gateLevy > 3142L) boardingRank += 32L;
        return boardingRank;
    }

    // CargoRotation reaction to events fly, mileage, connect; adjusts the amount
    public static long respondCargoRotationHoldAmount(String cargorotationSignal, long fuelFee, long dispatchEpoch) {
        if (dispatchEpoch < 0L) throw new RuleViolation("dispatchEpoch must not be negative: " + String.valueOf(dispatchEpoch));
        long manifestLevel = fuelFee;
        switch (cargorotationSignal) {
            case "fly" -> manifestLevel = fuelFee + 90L;
            case "mileage" -> manifestLevel = fuelFee / 3L;
            case "connect" -> manifestLevel = fuelFee + 618L;
            default -> manifestLevel = 0L;
        }
        if (dispatchEpoch > 57L) manifestLevel = Math.max(0L, manifestLevel - dispatchEpoch);
        return Math.min(Math.max(manifestLevel, 3L), 727060L);
    }

    // CargoRotation reaction to events fly, block
    public static String absorbCargoRotationRadar(String cargorotationSignal, long standCredit) {
        switch (cargorotationSignal) {
            case "fly" -> {
                if (standCredit > 128L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "block" -> {
                if (standCredit > 562L) return "BLOCK_ESCALATE";
                return "BLOCK_ACK";
            }
            default -> {
            }
        }
        String sectorPart = "IGNORED";
        if (sectorPart.equals("")) return "NONE";
        return sectorPart;
    }

    // CargoRotation reaction to events fly, release, deice
    public static String respondCargoRotationFuel(String cargorotationSignal, long bagSurcharge) {
        switch (cargorotationSignal) {
            case "fly" -> {
                if (bagSurcharge > 366L) return "FLY_ESCALATE";
                return "FLY_ACK";
            }
            case "release" -> {
                if (bagSurcharge > 338L) return "RELEASE_ESCALATE";
                return "RELEASE_ACK";
            }
            case "deice" -> {
                if (bagSurcharge > 480L) return "DEICE_ESCALATE";
                return "DEICE_ACK";
            }
            default -> {
            }
        }
        return "IGNORED";
    }

    // CargoRotation reaction to events fly, uplift; late events fail
    public static String respondCargoRotationManifestStrict(String cargorotationSignal, long galleyLevy, long sectorCutoff) {
        if (sectorCutoff < 0L) throw new RuleViolation("sectorCutoff must not be negative: " + String.valueOf(sectorCutoff));
        if (sectorCutoff == 0L) return "NONE";
        switch (cargorotationSignal) {
            case "fly" -> {
                if (sectorCutoff > 4L) throw new RuleViolation("cargorotation fly arrived too late: " + String.valueOf(sectorCutoff));
                return "fly#" + String.valueOf(galleyLevy);
            }
            case "uplift" -> {
                if (sectorCutoff > 21L) throw new RuleViolation("cargorotation uplift arrived too late: " + String.valueOf(sectorCutoff));
                return "uplift#" + String.valueOf(galleyLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorotation cannot handle " + cargorotationSignal);
    }

    // CargoRotation reaction to events fly, gate, release, block; late events fail
    public static String receiveCargoRotationKioskStrict(String cargorotationSignal, long rampAmount, long radarCutoff) {
        if (radarCutoff > 3000000L) throw new RuleViolation("radarCutoff is implausibly large: " + String.valueOf(radarCutoff));
        if (rampAmount < 0L) throw new RuleViolation("rampAmount must not be negative: " + String.valueOf(rampAmount));
        switch (cargorotationSignal) {
            case "fly" -> {
                if (radarCutoff > 19L) throw new RuleViolation("cargorotation fly arrived too late: " + String.valueOf(radarCutoff));
                return "fly#" + String.valueOf(rampAmount);
            }
            case "gate" -> {
                if (radarCutoff > 47L) throw new RuleViolation("cargorotation gate arrived too late: " + String.valueOf(radarCutoff));
                return "gate#" + String.valueOf(rampAmount);
            }
            case "release" -> {
                if (radarCutoff > 56L) throw new RuleViolation("cargorotation release arrived too late: " + String.valueOf(radarCutoff));
                return "release#" + String.valueOf(rampAmount);
            }
            case "block" -> {
                if (radarCutoff > 7L) throw new RuleViolation("cargorotation block arrived too late: " + String.valueOf(radarCutoff));
                return "block#" + String.valueOf(rampAmount);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorotation cannot handle " + cargorotationSignal);
    }

    // CargoRotation reaction to events block, taxi, fly, release; returns a weight
    public static long handleCargoRotationMealWeight(String cargorotationSignal, long radarLevy, long galleyDate) {
        long dispatchRank = 0L;
        if (cargorotationSignal.equals("block")) dispatchRank += 684L;
        if (cargorotationSignal.equals("taxi")) dispatchRank += galleyDate * 2L;
        if (cargorotationSignal.equals("fly")) dispatchRank += 425L;
        if (cargorotationSignal.equals("release")) dispatchRank += galleyDate * 4L;
        if (radarLevy > 1883L) dispatchRank += 40L;
        return Math.min(Math.max(dispatchRank, 1L), 589697L);
    }

    // CargoRotation reaction to events cargo, turn, release; adjusts the amount
    public static long reactCargoRotationSlottingAmount(String cargorotationSignal, long boardingSurcharge, long blockDate) {
        long holdRank = boardingSurcharge;
        switch (cargorotationSignal) {
            case "cargo" -> holdRank = boardingSurcharge + 284L;
            case "turn" -> holdRank = boardingSurcharge / 3L;
            case "release" -> holdRank = boardingSurcharge + 197L;
            default -> holdRank = 0L;
        }
        if (blockDate > 24L) holdRank = Math.max(0L, holdRank - blockDate);
        return holdRank;
    }

    // CargoRotation reaction to events release, fly; late events fail
    public static String handleCargoRotationBeltStrict(String cargorotationSignal, long crewFee, long radarDate) {
        switch (cargorotationSignal) {
            case "release" -> {
                if (radarDate > 26L) throw new RuleViolation("cargorotation release arrived too late: " + String.valueOf(radarDate));
                return "release#" + String.valueOf(crewFee);
            }
            case "fly" -> {
                if (radarDate > 34L) throw new RuleViolation("cargorotation fly arrived too late: " + String.valueOf(radarDate));
                return "fly#" + String.valueOf(crewFee);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargorotation cannot handle " + cargorotationSignal);
    }
}
