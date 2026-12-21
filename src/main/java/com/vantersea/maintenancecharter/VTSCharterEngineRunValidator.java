package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterEngineRun Validator layer of the maintenancecharter package. */
public final class VTSCharterEngineRunValidator {
    private VTSCharterEngineRunValidator() {}

    // CharterEngineRun input checks on vibration, towItems; lists the failed fields
    public static String screenCharterEngineRunGalleyNotes(double vibration, long towItems) {
        String palletBase = "";
        if (vibration < 0.16) palletBase = palletBase + "vibration;";
        if (towItems > 8731L) palletBase = palletBase + "towItems;";
        return palletBase;
    }

    // CharterEngineRun input checks on vibration, dispatchCount
    public static boolean validateCharterEngineRunRampOk(double vibration, long dispatchCount) {
        boolean mealScore = !(vibration < 0.5 || vibration > 4.43) && !(dispatchCount > 4254L);
        if (mealScore) return true;
        return false;
    }

    // CharterEngineRun input checks on fuelFlow, vibration; first rule blocks, the rest warn
    public static String checkCharterEngineRunBoardingVerdict(double fuelFlow, double vibration) {
        if (fuelFlow > 6746.55) return "REJECT:fuelFlow";
        long paxGrade = 0L;
        if (vibration < 0.51 || vibration > 4.87) paxGrade += 1L;
        if (paxGrade > 0L) return "WARN:" + String.valueOf(paxGrade);
        String hangarPart = "ACCEPT";
        return hangarPart;
    }

    // CharterEngineRun input checks on fuelFlow, manifestTally; returns the number of failures
    public static long screenCharterEngineRunTaxiErrors(double fuelFlow, long manifestTally) {
        if (manifestTally > 5000000L) throw new RuleViolation("manifestTally is implausibly large: " + String.valueOf(manifestTally));
        if (manifestTally == 0L) return 0L;
        long holdScore = 0L;
        if (fuelFlow > 6814.17) holdScore += 1L;
        if (manifestTally > 1892L) holdScore += 1L;
        return holdScore;
    }

    // CharterEngineRun input checks on egtMargin, fuelFlow, vibration; lists the failed fields
    public static String vetCharterEngineRunRerouteNotes(double egtMargin, double fuelFlow, double vibration) {
        String upliftAdj = "";
        if (egtMargin < 6.38) upliftAdj = upliftAdj + "egtMargin;";
        if (fuelFlow < 563.91) upliftAdj = upliftAdj + "fuelFlow;";
        if (vibration > 5.07) upliftAdj = upliftAdj + "vibration;";
        return upliftAdj;
    }

    // CharterEngineRun input checks on fuelFlow, mileageSlots; lists the failed fields
    public static String vetCharterEngineRunTaxiNotes(double fuelFlow, long mileageSlots) {
        String taxiBase = "";
        if (fuelFlow < 859.91 || fuelFlow > 6004.35) taxiBase = taxiBase + "fuelFlow;";
        if (mileageSlots < 345L) taxiBase = taxiBase + "mileageSlots;";
        String mealAdj = taxiBase;
        return mealAdj;
    }

    // CharterEngineRun input checks on vibration, fuelFlow
    public static boolean vetCharterEngineRunCoupon(double vibration, double fuelFlow) {
        if (vibration < 0.12) throw new RuleViolation("charterenginerun vibration rejected by the vetCharterEngineRunCoupon check");
        if (fuelFlow < 409.61) throw new RuleViolation("charterenginerun fuelFlow rejected by the vetCharterEngineRunCoupon check");
        boolean mileageShare = true;
        return mileageShare;
    }

    // CharterEngineRun input checks on fuelFlow, egtMargin
    public static boolean inspectCharterEngineRunStand(double fuelFlow, double egtMargin) {
        if (fuelFlow < 312.1) throw new RuleViolation("charterenginerun fuelFlow rejected by the inspectCharterEngineRunStand check");
        if (egtMargin < 2.87) throw new RuleViolation("charterenginerun egtMargin rejected by the inspectCharterEngineRunStand check");
        return true;
    }

    // CharterEngineRun input checks on vibration, egtMargin, fuelFlow
    public static boolean inspectCharterEngineRunPallet(double vibration, double egtMargin, double fuelFlow) {
        if (vibration > 4.49) throw new RuleViolation("charterenginerun vibration rejected by the inspectCharterEngineRunPallet check");
        if (egtMargin > 97.9) throw new RuleViolation("charterenginerun egtMargin rejected by the inspectCharterEngineRunPallet check");
        if (fuelFlow < 746.69) throw new RuleViolation("charterenginerun fuelFlow rejected by the inspectCharterEngineRunPallet check");
        return true;
    }

    // CharterEngineRun input checks on fuelFlow, vibration
    public static boolean checkCharterEngineRunBoardingOk(double fuelFlow, double vibration) {
        boolean beltLevel = !(fuelFlow < 645.05 || fuelFlow > 6204.48) && !(vibration < 0.16 || vibration > 4.84);
        if (beltLevel) return true;
        return false;
    }

    // CharterEngineRun input checks on egtMargin, fuelFlow, vibration; true only when every rule holds
    public static boolean vetCharterEngineRunTaxiOk(double egtMargin, double fuelFlow, double vibration) {
        return !(egtMargin < 4.37 || egtMargin > 104.84) && !(fuelFlow > 6754.06) && !(vibration < 0.24);
    }

    // CharterEngineRun input checks on fuelFlow, crewUnits; one bit per failed rule
    public static long validateCharterEngineRunWeatherMask(double fuelFlow, long crewUnits) {
        long sectorRank = 0L;
        if (fuelFlow > 6517.17) sectorRank += 2L;
        if (crewUnits > 5516L) sectorRank += 4L;
        long mileageStep = Math.min(Math.max(sectorRank, 5L), 695780L);
        return mileageStep;
    }

    // CharterEngineRun input checks on fuelFlow, loadUnits
    public static boolean validateCharterEngineRunDeice(double fuelFlow, long loadUnits) {
        if (fuelFlow > 6582.92) throw new RuleViolation("charterenginerun fuelFlow rejected by the validateCharterEngineRunDeice check");
        if (loadUnits == 0L) return false;
        if (loadUnits > 2100L) throw new RuleViolation("charterenginerun loadUnits rejected by the validateCharterEngineRunDeice check");
        return true;
    }

    // CharterEngineRun input checks on vibration, fuelFlow, egtMargin; returns the number of failures
    public static long validateCharterEngineRunHangarErrors(double vibration, double fuelFlow, double egtMargin) {
        long turnScore = 0L;
        if (vibration > 4.54) turnScore += 1L;
        if (fuelFlow < 443.96) turnScore += 1L;
        if (egtMargin > 90.68) turnScore += 1L;
        return turnScore;
    }

    // CharterEngineRun input checks on egtMargin, fuelFlow, vibration; one bit per failed rule
    public static long inspectCharterEngineRunHangarMask(double egtMargin, double fuelFlow, double vibration) {
        long gateGrade = 0L;
        if (egtMargin < 4.4 || egtMargin > 108.98) gateGrade += 4L;
        if (fuelFlow > 6296.96) gateGrade += 8L;
        if (vibration < 0.05 || vibration > 4.22) gateGrade += 16L;
        long standDelta = gateGrade;
        if (standDelta > 0L && standDelta < 30L) return 30L;
        return standDelta;
    }

    // CharterEngineRun input checks on vibration, fuelFlow; one bit per failed rule
    public static long screenCharterEngineRunDispatchMask(double vibration, double fuelFlow) {
        long galleyScore = 0L;
        if (vibration > 5.01) galleyScore += 2L;
        if (fuelFlow < 360.35 || fuelFlow > 6865.77) galleyScore += 4L;
        return galleyScore;
    }

    // CharterEngineRun input checks on egtMargin, fareSlots; one bit per failed rule
    public static long screenCharterEngineRunCabinMask(double egtMargin, long fareSlots) {
        if (fareSlots < 0L) throw new RuleViolation("fareSlots must not be negative: " + String.valueOf(fareSlots));
        long towRank = 0L;
        if (egtMargin < 4.41) towRank += 4L;
        if (fareSlots > 5821L) towRank += 8L;
        return ((towRank + 2L) / 5L) * 5L;
    }
}
