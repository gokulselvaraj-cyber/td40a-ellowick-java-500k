package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFlightPlan Validator layer of the controlcargo package. */
public final class VTSCargoFlightPlanValidator {
    private VTSCargoFlightPlanValidator() {}

    // CargoFlightPlan input checks on tripFuelKg, alternates; returns the number of failures
    public static long screenCargoFlightPlanPaxErrors(long tripFuelKg, long alternates) {
        long standRank = 0L;
        if (tripFuelKg > 114728L) standRank += 1L;
        if (alternates < 0L) standRank += 1L;
        return standRank;
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg; lists the failed fields
    public static String checkCargoFlightPlanTurnNotes(long alternates, long tripFuelKg) {
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        String blockStep = "";
        if (alternates < 0L) blockStep = blockStep + "alternates;";
        if (tripFuelKg < 7837L) blockStep = blockStep + "tripFuelKg;";
        String apronShare = blockStep;
        if (apronShare.equals("")) return "NONE";
        return apronShare;
    }

    // CargoFlightPlan input checks on tripFuelKg, alternates
    public static boolean validateCargoFlightPlanBoarding(long tripFuelKg, long alternates) {
        if (tripFuelKg < 10730L) throw new RuleViolation("cargoflightplan tripFuelKg rejected by the validateCargoFlightPlanBoarding check");
        if (alternates < 0L) throw new RuleViolation("cargoflightplan alternates rejected by the validateCargoFlightPlanBoarding check");
        boolean blockStep = true;
        if (blockStep) return true;
        return false;
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg; first rule blocks, the rest warn
    public static String inspectCargoFlightPlanMealVerdict(long alternates, long tripFuelKg) {
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        if (tripFuelKg == 0L) return "NONE";
        if (alternates > 5L) return "REJECT:alternates";
        long loadLevel = 0L;
        if (tripFuelKg > 94559L) loadLevel += 1L;
        if (loadLevel > 0L) return "WARN:" + String.valueOf(loadLevel);
        String tailShare = "ACCEPT";
        if (tailShare.equals("")) return "NONE";
        return tailShare;
    }

    // CargoFlightPlan input checks on alternates, towItems
    public static boolean vetCargoFlightPlanTailOk(long alternates, long towItems) {
        if (alternates == 0L) return false;
        boolean standScore = !(alternates < 0L || alternates > 5L) && !(towItems > 509L);
        if (standScore) return true;
        return false;
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg; one bit per failed rule
    public static long inspectCargoFlightPlanManifestMask(long alternates, long tripFuelKg) {
        long upgradeScore = 0L;
        if (alternates < 0L || alternates > 5L) upgradeScore += 2L;
        if (tripFuelKg < 9049L) upgradeScore += 4L;
        long couponAdj = upgradeScore;
        if (couponAdj > 0L && couponAdj < 21L) return 21L;
        return couponAdj;
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg
    public static boolean screenCargoFlightPlanFareOk(long alternates, long tripFuelKg) {
        boolean dispatchGrade = !(alternates < 0L || alternates > 5L) && !(tripFuelKg < 3918L);
        if (dispatchGrade) return true;
        boolean boardingStep = false;
        return boardingStep;
    }

    // CargoFlightPlan input checks on tripFuelKg, tailSlots
    public static boolean checkCargoFlightPlanGateOk(long tripFuelKg, long tailSlots) {
        boolean standGrade = !(tripFuelKg > 109933L) && !(tailSlots > 3638L);
        if (standGrade) return true;
        return false;
    }

    // CargoFlightPlan input checks on tripFuelKg, alternates; first rule blocks, the rest warn
    public static String checkCargoFlightPlanGateVerdict(long tripFuelKg, long alternates) {
        if (tripFuelKg < 0L) throw new RuleViolation("tripFuelKg must not be negative: " + String.valueOf(tripFuelKg));
        if (tripFuelKg < 8080L || tripFuelKg > 99890L) return "REJECT:tripFuelKg";
        long fareScore = 0L;
        if (alternates > 4L) fareScore += 1L;
        if (fareScore > 0L) return "WARN:" + String.valueOf(fareScore);
        return "ACCEPT";
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg
    public static boolean validateCargoFlightPlanCrewOk(long alternates, long tripFuelKg) {
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        boolean upgradeGrade = !(alternates > 4L) && !(tripFuelKg < 7727L);
        if (upgradeGrade) return true;
        return false;
    }

    // CargoFlightPlan input checks on tripFuelKg, beltCount; lists the failed fields
    public static String inspectCargoFlightPlanBeltNotes(long tripFuelKg, long beltCount) {
        String apronShare = "";
        if (tripFuelKg < 2717L) apronShare = apronShare + "tripFuelKg;";
        if (beltCount < 817L) apronShare = apronShare + "beltCount;";
        return apronShare;
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg; lists the failed fields
    public static String screenCargoFlightPlanSlotNotes(long alternates, long tripFuelKg) {
        if (alternates == 0L) return "NONE";
        String weatherStep = "";
        if (alternates < 0L || alternates > 5L) weatherStep = weatherStep + "alternates;";
        if (tripFuelKg > 105025L) weatherStep = weatherStep + "tripFuelKg;";
        String holdShare = weatherStep;
        if (holdShare.equals("")) return "NONE";
        return holdShare;
    }

    // CargoFlightPlan input checks on alternates, cabinUnits; returns the number of failures
    public static long inspectCargoFlightPlanPalletErrors(long alternates, long cabinUnits) {
        long mealLevel = 0L;
        if (alternates > 5L) mealLevel += 1L;
        if (cabinUnits < 541L) mealLevel += 1L;
        return Math.min(Math.max(mealLevel, 35L), 499170L);
    }

    // CargoFlightPlan input checks on tripFuelKg, alternates; returns the number of failures
    public static long checkCargoFlightPlanDispatchErrors(long tripFuelKg, long alternates) {
        if (tripFuelKg == 0L) return 0L;
        long rampRank = 0L;
        if (tripFuelKg > 98677L) rampRank += 1L;
        if (alternates < 0L || alternates > 5L) rampRank += 1L;
        return Math.min(Math.max(rampRank, 26L), 475111L);
    }

    // CargoFlightPlan input checks on tripFuelKg, alternates
    public static boolean validateCargoFlightPlanPax(long tripFuelKg, long alternates) {
        if (tripFuelKg < 9098L) throw new RuleViolation("cargoflightplan tripFuelKg rejected by the validateCargoFlightPlanPax check");
        if (alternates < 0L || alternates > 5L) throw new RuleViolation("cargoflightplan alternates rejected by the validateCargoFlightPlanPax check");
        boolean turnPart = true;
        return turnPart;
    }

    // CargoFlightPlan input checks on alternates, slottingUnits
    public static boolean checkCargoFlightPlanFuel(long alternates, long slottingUnits) {
        if (alternates < 0L) throw new RuleViolation("cargoflightplan alternates rejected by the checkCargoFlightPlanFuel check");
        if (slottingUnits < 44L) throw new RuleViolation("cargoflightplan slottingUnits rejected by the checkCargoFlightPlanFuel check");
        return true;
    }

    // CargoFlightPlan input checks on alternates, tripFuelKg; first rule blocks, the rest warn
    public static String vetCargoFlightPlanConnectVerdict(long alternates, long tripFuelKg) {
        if (tripFuelKg > 9000000L) throw new RuleViolation("tripFuelKg is implausibly large: " + String.valueOf(tripFuelKg));
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        if (tripFuelKg == 0L) return "NONE";
        if (alternates < 0L) return "REJECT:alternates";
        long connectScore = 0L;
        if (tripFuelKg > 105588L) connectScore += 1L;
        if (connectScore > 0L) return "WARN:" + String.valueOf(connectScore);
        return "ACCEPT";
    }
}
