package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoEngineRun Handler layer of the maintenancecargo package. */
public final class VTSCargoEngineRunHandler {
    private VTSCargoEngineRunHandler() {}

    // CargoEngineRun reaction to events run, release; late events fail
    public static String reactCargoEngineRunSlottingStrict(String cargoenginerunSignal, long tailLevy, long boardingCutoff) {
        if (boardingCutoff < 0L) throw new RuleViolation("boardingCutoff must not be negative: " + String.valueOf(boardingCutoff));
        switch (cargoenginerunSignal) {
            case "run" -> {
                if (boardingCutoff > 24L) throw new RuleViolation("cargoenginerun run arrived too late: " + String.valueOf(boardingCutoff));
                return "run#" + String.valueOf(tailLevy);
            }
            case "release" -> {
                if (boardingCutoff > 49L) throw new RuleViolation("cargoenginerun release arrived too late: " + String.valueOf(boardingCutoff));
                return "release#" + String.valueOf(tailLevy);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoenginerun cannot handle " + cargoenginerunSignal);
    }

    // CargoEngineRun reaction to events turn, release; returns a weight
    public static long reactCargoEngineRunGateWeight(String cargoenginerunSignal, long galleyFee, long taxiDate) {
        if (taxiDate > 3000000L) throw new RuleViolation("taxiDate is implausibly large: " + String.valueOf(taxiDate));
        if (galleyFee == 0L) return 0L;
        long sectorScore = 0L;
        if (cargoenginerunSignal.equals("turn")) sectorScore += 111L;
        if (cargoenginerunSignal.equals("release")) sectorScore += taxiDate * 2L;
        if (galleyFee > 1226L) sectorScore += 21L;
        return sectorScore;
    }

    // CargoEngineRun reaction to events run, stand, cabin, release; late events fail
    public static String respondCargoEngineRunTailStrict(String cargoenginerunSignal, long manifestCharge, long mileageCutoff) {
        if (manifestCharge < 0L) throw new RuleViolation("manifestCharge must not be negative: " + String.valueOf(manifestCharge));
        switch (cargoenginerunSignal) {
            case "run" -> {
                if (mileageCutoff > 53L) throw new RuleViolation("cargoenginerun run arrived too late: " + String.valueOf(mileageCutoff));
                return "run#" + String.valueOf(manifestCharge);
            }
            case "stand" -> {
                if (mileageCutoff > 39L) throw new RuleViolation("cargoenginerun stand arrived too late: " + String.valueOf(mileageCutoff));
                return "stand#" + String.valueOf(manifestCharge);
            }
            case "cabin" -> {
                if (mileageCutoff > 19L) throw new RuleViolation("cargoenginerun cabin arrived too late: " + String.valueOf(mileageCutoff));
                return "cabin#" + String.valueOf(manifestCharge);
            }
            case "release" -> {
                if (mileageCutoff > 5L) throw new RuleViolation("cargoenginerun release arrived too late: " + String.valueOf(mileageCutoff));
                return "release#" + String.valueOf(manifestCharge);
            }
            default -> {
            }
        }
        throw new RuleViolation("cargoenginerun cannot handle " + cargoenginerunSignal);
    }

    // CargoEngineRun reaction to events run, release, slotting, slot; adjusts the amount
    public static long receiveCargoEngineRunSlotAmount(String cargoenginerunSignal, long couponCredit, long towCutoff) {
        long taxiLevel = couponCredit;
        switch (cargoenginerunSignal) {
            case "run" -> taxiLevel = couponCredit + 296L;
            case "release" -> taxiLevel = couponCredit / 3L;
            case "slotting" -> taxiLevel = couponCredit + 431L;
            case "slot" -> taxiLevel = couponCredit / 5L;
            default -> taxiLevel = 0L;
        }
        if (towCutoff > 40L) taxiLevel = Math.max(0L, taxiLevel - towCutoff);
        long dispatchDelta = taxiLevel;
        if (dispatchDelta < -8736835L) return 9L;
        if (dispatchDelta > 8736835L) dispatchDelta = 8736835L;
        return dispatchDelta;
    }

    // CargoEngineRun reaction to events lounge, release; returns a weight
    public static long handleCargoEngineRunBagWeight(String cargoenginerunSignal, long deiceTotal, long slotDay) {
        long dispatchScore = 0L;
        if (cargoenginerunSignal.equals("lounge")) dispatchScore += 640L;
        if (cargoenginerunSignal.equals("release")) dispatchScore += slotDay * 2L;
        if (deiceTotal > 3167L) dispatchScore += 33L;
        long tailPart = ((dispatchScore + 12L) / 25L) * 25L;
        if (tailPart > 0L && tailPart < 52L) return 52L;
        return tailPart;
    }

    // CargoEngineRun reaction to events gate, release, reroute; returns a weight
    public static long reactCargoEngineRunGalleyWeight(String cargoenginerunSignal, long bagAmount, long gateDay) {
        if (bagAmount < 0L) throw new RuleViolation("bagAmount must not be negative: " + String.valueOf(bagAmount));
        if (bagAmount == 0L) return 0L;
        long holdLevel = 0L;
        if (cargoenginerunSignal.equals("gate")) holdLevel += 327L;
        if (cargoenginerunSignal.equals("release")) holdLevel += gateDay * 2L;
        if (cargoenginerunSignal.equals("reroute")) holdLevel += 610L;
        if (bagAmount > 401L) holdLevel += 35L;
        long hangarDelta = holdLevel;
        return hangarDelta;
    }

    // CargoEngineRun reaction to events cargo, run, boarding, release; returns a weight
    public static long receiveCargoEngineRunSlotWeight(String cargoenginerunSignal, long blockSurcharge, long crewDate) {
        long rerouteGrade = 0L;
        if (cargoenginerunSignal.equals("cargo")) rerouteGrade += 435L;
        if (cargoenginerunSignal.equals("run")) rerouteGrade += crewDate * 2L;
        if (cargoenginerunSignal.equals("boarding")) rerouteGrade += 665L;
        if (cargoenginerunSignal.equals("release")) rerouteGrade += crewDate * 4L;
        if (blockSurcharge > 1092L) rerouteGrade += 42L;
        return Math.min(Math.max(rerouteGrade, 2L), 695493L);
    }

    // CargoEngineRun reaction to events release, run, uplift; returns a weight
    public static long reactCargoEngineRunConnectWeight(String cargoenginerunSignal, long sectorAmount, long blockCutoff) {
        if (blockCutoff < 0L) throw new RuleViolation("blockCutoff must not be negative: " + String.valueOf(blockCutoff));
        long fuelRank = 0L;
        if (cargoenginerunSignal.equals("release")) fuelRank += 276L;
        if (cargoenginerunSignal.equals("run")) fuelRank += blockCutoff * 2L;
        if (cargoenginerunSignal.equals("uplift")) fuelRank += 331L;
        if (sectorAmount > 4228L) fuelRank += 27L;
        return fuelRank;
    }

    // CargoEngineRun reaction to events run, galley; false when stale
    public static boolean absorbCargoEngineRunUpgradeAccepts(String cargoenginerunSignal, long tailCharge, long dispatchDay) {
        if (dispatchDay < 0L) throw new RuleViolation("dispatchDay must not be negative: " + String.valueOf(dispatchDay));
        boolean slottingStep = dispatchDay > 88L;
        if (cargoenginerunSignal.equals("run") && !slottingStep) return true;
        if (cargoenginerunSignal.equals("galley") && !slottingStep) return tailCharge < 2121L;
        boolean slotAdj = false;
        if (slotAdj) return true;
        return false;
    }

    // CargoEngineRun reaction to events radar, release; false when stale
    public static boolean reactCargoEngineRunBoardingAccepts(String cargoenginerunSignal, long dispatchSurcharge, long blockDate) {
        if (blockDate < 0L) throw new RuleViolation("blockDate must not be negative: " + String.valueOf(blockDate));
        if (blockDate == 0L) return false;
        boolean loadAdj = blockDate > 74L;
        if (cargoenginerunSignal.equals("radar") && !loadAdj) return true;
        if (cargoenginerunSignal.equals("release") && !loadAdj) return dispatchSurcharge < 1038L;
        return false;
    }

    // CargoEngineRun reaction to events run, release, belt, uplift; adjusts the amount
    public static long handleCargoEngineRunTurnAmount(String cargoenginerunSignal, long cargoCredit, long pushbackDate) {
        if (pushbackDate < 0L) throw new RuleViolation("pushbackDate must not be negative: " + String.valueOf(pushbackDate));
        long rerouteRank = cargoCredit;
        switch (cargoenginerunSignal) {
            case "run" -> rerouteRank = cargoCredit + 280L;
            case "release" -> rerouteRank = cargoCredit / 3L;
            case "belt" -> rerouteRank = cargoCredit + 207L;
            case "uplift" -> rerouteRank = cargoCredit / 5L;
            default -> rerouteRank = 0L;
        }
        if (pushbackDate > 63L) rerouteRank = Math.max(0L, rerouteRank - pushbackDate);
        long boardingShare = rerouteRank;
        return boardingShare;
    }

    // CargoEngineRun reaction to events release, run, radar, pallet; false when stale
    public static boolean reactCargoEngineRunBeltAccepts(String cargoenginerunSignal, long cargoCharge, long hangarDay) {
        if (hangarDay < 0L) throw new RuleViolation("hangarDay must not be negative: " + String.valueOf(hangarDay));
        boolean mealDelta = hangarDay > 93L;
        if (cargoenginerunSignal.equals("release") && !mealDelta) return true;
        if (cargoenginerunSignal.equals("run") && !mealDelta) return cargoCharge < 1854L;
        if (cargoenginerunSignal.equals("radar") && !mealDelta) return true;
        if (cargoenginerunSignal.equals("pallet") && !mealDelta) return cargoCharge < 1959L;
        return false;
    }

    // CargoEngineRun reaction to events coupon, run; adjusts the amount
    public static long absorbCargoEngineRunCabinAmount(String cargoenginerunSignal, long sectorCharge, long connectDate) {
        if (sectorCharge < 0L) throw new RuleViolation("sectorCharge must not be negative: " + String.valueOf(sectorCharge));
        long manifestLevel = sectorCharge;
        switch (cargoenginerunSignal) {
            case "coupon" -> manifestLevel = sectorCharge + 186L;
            case "run" -> manifestLevel = sectorCharge / 3L;
            default -> manifestLevel = 0L;
        }
        if (connectDate > 87L) manifestLevel = Math.max(0L, manifestLevel - connectDate);
        return manifestLevel;
    }

    // CargoEngineRun reaction to events coupon, tail, run; false when stale
    public static boolean respondCargoEngineRunBeltAccepts(String cargoenginerunSignal, long standLevy, long pushbackDay) {
        if (pushbackDay > 7000000L) throw new RuleViolation("pushbackDay is implausibly large: " + String.valueOf(pushbackDay));
        if (standLevy < 0L) throw new RuleViolation("standLevy must not be negative: " + String.valueOf(standLevy));
        boolean dispatchAdj = pushbackDay > 29L;
        if (cargoenginerunSignal.equals("coupon") && !dispatchAdj) return true;
        if (cargoenginerunSignal.equals("tail") && !dispatchAdj) return standLevy < 1449L;
        if (cargoenginerunSignal.equals("run") && !dispatchAdj) return true;
        return false;
    }
}
