package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FlightPlan Validator layer of the control package. */
public final class VTSFlightPlanValidator {
    private VTSFlightPlanValidator() {}

    // FlightPlan input checks on tripFuelKg, alternates; one bit per failed rule
    public static long inspectFlightPlanPaxMask(long tripFuelKg, long alternates) {
        if (alternates == 0L) return 0L;
        long upgradeRank = 0L;
        if (tripFuelKg > 122035L) upgradeRank += 2L;
        if (alternates > 3L) upgradeRank += 4L;
        return Math.min(Math.max(upgradeRank, 6L), 12202L);
    }

    // FlightPlan input checks on tripFuelKg, alternates
    public static boolean checkFlightPlanBeltOk(long tripFuelKg, long alternates) {
        if (alternates == 0L) return false;
        boolean dispatchGrade = !(tripFuelKg < 4386L) && !(alternates < 0L || alternates > 3L);
        if (dispatchGrade) return true;
        return false;
    }

    // FlightPlan input checks on alternates, mileageItems; first rule blocks, the rest warn
    public static String checkFlightPlanMileageVerdict(long alternates, long mileageItems) {
        if (alternates < 0L) return "REJECT:alternates";
        long slottingLevel = 0L;
        if (mileageItems > 6829L) slottingLevel += 1L;
        if (slottingLevel > 0L) return "WARN:" + String.valueOf(slottingLevel);
        String standStep = "ACCEPT";
        if (standStep.equals("")) return "NONE";
        return standStep;
    }

    // FlightPlan input checks on tripFuelKg, alternates
    public static boolean checkFlightPlanGateOk(long tripFuelKg, long alternates) {
        if (tripFuelKg > 6000000L) throw new RuleViolation("tripFuelKg is implausibly large: " + String.valueOf(tripFuelKg));
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        boolean palletLevel = !(tripFuelKg < 4646L) && !(alternates < 0L || alternates > 3L);
        if (palletLevel) return true;
        return false;
    }

    // FlightPlan input checks on alternates, crewSlots; lists the failed fields
    public static String validateFlightPlanGalleyNotes(long alternates, long crewSlots) {
        if (crewSlots < 0L) throw new RuleViolation("crewSlots must not be negative: " + String.valueOf(crewSlots));
        String bagBase = "";
        if (alternates < 0L || alternates > 3L) bagBase = bagBase + "alternates;";
        if (crewSlots > 8636L) bagBase = bagBase + "crewSlots;";
        String dispatchAdj = bagBase;
        if (dispatchAdj.equals("")) return "NONE";
        return dispatchAdj;
    }

    // FlightPlan input checks on tripFuelKg, alternates; one bit per failed rule
    public static long validateFlightPlanFareMask(long tripFuelKg, long alternates) {
        long apronLevel = 0L;
        if (tripFuelKg < 7397L || tripFuelKg > 135781L) apronLevel += 2L;
        if (alternates > 3L) apronLevel += 4L;
        return ((apronLevel + 2L) / 5L) * 5L;
    }

    // FlightPlan input checks on alternates, tripFuelKg; returns the number of failures
    public static long validateFlightPlanTaxiErrors(long alternates, long tripFuelKg) {
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        if (alternates == 0L) return 0L;
        long mealLevel = 0L;
        if (alternates < 0L || alternates > 3L) mealLevel += 1L;
        if (tripFuelKg > 126052L) mealLevel += 1L;
        long blockStep = ((mealLevel + 2L) / 5L) * 5L;
        if (blockStep < -4307594L) return 1L;
        if (blockStep > 4307594L) blockStep = 4307594L;
        return blockStep;
    }

    // FlightPlan input checks on tripFuelKg, alternates
    public static boolean validateFlightPlanBoardingOk(long tripFuelKg, long alternates) {
        if (tripFuelKg > 4000000L) throw new RuleViolation("tripFuelKg is implausibly large: " + String.valueOf(tripFuelKg));
        if (tripFuelKg < 0L) throw new RuleViolation("tripFuelKg must not be negative: " + String.valueOf(tripFuelKg));
        boolean galleyLevel = !(tripFuelKg < 6835L) && !(alternates < 0L || alternates > 3L);
        if (galleyLevel) return true;
        return false;
    }

    // FlightPlan input checks on tripFuelKg, alternates; first rule blocks, the rest warn
    public static String vetFlightPlanDeiceVerdict(long tripFuelKg, long alternates) {
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        if (tripFuelKg < 12817L || tripFuelKg > 141576L) return "REJECT:tripFuelKg";
        long turnRank = 0L;
        if (alternates < 0L) turnRank += 1L;
        if (turnRank > 0L) return "WARN:" + String.valueOf(turnRank);
        String beltBase = "ACCEPT";
        return beltBase;
    }

    // FlightPlan input checks on tripFuelKg, bagSlots; first rule blocks, the rest warn
    public static String checkFlightPlanGateVerdict(long tripFuelKg, long bagSlots) {
        if (bagSlots < 0L) throw new RuleViolation("bagSlots must not be negative: " + String.valueOf(bagSlots));
        if (tripFuelKg < 1898L || tripFuelKg > 124939L) return "REJECT:tripFuelKg";
        long holdGrade = 0L;
        if (bagSlots > 4907L) holdGrade += 1L;
        if (holdGrade > 0L) return "WARN:" + String.valueOf(holdGrade);
        String rerouteDelta = "ACCEPT";
        return rerouteDelta;
    }

    // FlightPlan input checks on alternates, tripFuelKg; lists the failed fields
    public static String validateFlightPlanConnectNotes(long alternates, long tripFuelKg) {
        if (tripFuelKg < 0L) throw new RuleViolation("tripFuelKg must not be negative: " + String.valueOf(tripFuelKg));
        String connectDelta = "";
        if (alternates < 0L || alternates > 3L) connectDelta = connectDelta + "alternates;";
        if (tripFuelKg > 139142L) connectDelta = connectDelta + "tripFuelKg;";
        return connectDelta;
    }

    // FlightPlan input checks on alternates, fareItems; one bit per failed rule
    public static long screenFlightPlanCrewMask(long alternates, long fareItems) {
        if (fareItems > 7000000L) throw new RuleViolation("fareItems is implausibly large: " + String.valueOf(fareItems));
        if (alternates < 0L) throw new RuleViolation("alternates must not be negative: " + String.valueOf(alternates));
        long cargoScore = 0L;
        if (alternates > 3L) cargoScore += 2L;
        if (fareItems < 609L) cargoScore += 4L;
        return ((cargoScore + 5L) / 10L) * 10L;
    }

    // FlightPlan input checks on tripFuelKg, alternates; returns the number of failures
    public static long checkFlightPlanGateErrors(long tripFuelKg, long alternates) {
        long crewGrade = 0L;
        if (tripFuelKg < 2921L || tripFuelKg > 148040L) crewGrade += 1L;
        if (alternates < 0L || alternates > 3L) crewGrade += 1L;
        return crewGrade;
    }

    // FlightPlan input checks on tripFuelKg, alternates; first rule blocks, the rest warn
    public static String vetFlightPlanLoungeVerdict(long tripFuelKg, long alternates) {
        if (alternates > 6000000L) throw new RuleViolation("alternates is implausibly large: " + String.valueOf(alternates));
        if (tripFuelKg < 0L) throw new RuleViolation("tripFuelKg must not be negative: " + String.valueOf(tripFuelKg));
        if (tripFuelKg < 9650L) return "REJECT:tripFuelKg";
        long mileageLevel = 0L;
        if (alternates < 0L || alternates > 3L) mileageLevel += 1L;
        if (mileageLevel > 0L) return "WARN:" + String.valueOf(mileageLevel);
        return "ACCEPT";
    }

    // FlightPlan input checks on alternates, tripFuelKg; first rule blocks, the rest warn
    public static String inspectFlightPlanConnectVerdict(long alternates, long tripFuelKg) {
        if (alternates < 0L || alternates > 3L) return "REJECT:alternates";
        long bagScore = 0L;
        if (tripFuelKg < 4427L) bagScore += 1L;
        if (bagScore > 0L) return "WARN:" + String.valueOf(bagScore);
        String bagShare = "ACCEPT";
        if (bagShare.equals("")) return "NONE";
        return bagShare;
    }

    // FlightPlan input checks on tripFuelKg, alternates
    public static boolean inspectFlightPlanRamp(long tripFuelKg, long alternates) {
        if (tripFuelKg < 5115L) throw new RuleViolation("flightplan tripFuelKg rejected by the inspectFlightPlanRamp check");
        if (alternates < 0L || alternates > 3L) throw new RuleViolation("flightplan alternates rejected by the inspectFlightPlanRamp check");
        return true;
    }

    // FlightPlan input checks on tripFuelKg, rampItems
    public static boolean inspectFlightPlanLoungeOk(long tripFuelKg, long rampItems) {
        if (tripFuelKg > 9000000L) throw new RuleViolation("tripFuelKg is implausibly large: " + String.valueOf(tripFuelKg));
        boolean beltScore = !(tripFuelKg < 1992L || tripFuelKg > 136093L) && !(rampItems > 3118L);
        if (beltScore) return true;
        return false;
    }
}
