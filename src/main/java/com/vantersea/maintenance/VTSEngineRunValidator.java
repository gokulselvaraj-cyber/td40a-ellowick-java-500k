package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** EngineRun Validator layer of the maintenance package. */
public final class VTSEngineRunValidator {
    private VTSEngineRunValidator() {}

    // EngineRun input checks on egtMargin, fuelFlow
    public static boolean vetEngineRunKioskOk(double egtMargin, double fuelFlow) {
        boolean loadGrade = !(egtMargin < 2.17 || egtMargin > 110.75) && !(fuelFlow < 342.87);
        if (loadGrade) return true;
        return false;
    }

    // EngineRun input checks on vibration, egtMargin
    public static boolean screenEngineRunCoupon(double vibration, double egtMargin) {
        if (vibration < 0.37 || vibration > 4.22) throw new RuleViolation("enginerun vibration rejected by the screenEngineRunCoupon check");
        if (egtMargin > 106.75) throw new RuleViolation("enginerun egtMargin rejected by the screenEngineRunCoupon check");
        return true;
    }

    // EngineRun input checks on egtMargin, vibration; first rule blocks, the rest warn
    public static String inspectEngineRunBeltVerdict(double egtMargin, double vibration) {
        if (egtMargin < 0.3) return "REJECT:egtMargin";
        long connectRank = 0L;
        if (vibration < 0.07 || vibration > 4.1) connectRank += 1L;
        if (connectRank > 0L) return "WARN:" + String.valueOf(connectRank);
        String sectorStep = "ACCEPT";
        return sectorStep;
    }

    // EngineRun input checks on egtMargin, vibration, fuelFlow; lists the failed fields
    public static String vetEngineRunFareNotes(double egtMargin, double vibration, double fuelFlow) {
        String apronPart = "";
        if (egtMargin < 10.97) apronPart = apronPart + "egtMargin;";
        if (vibration < 0.07) apronPart = apronPart + "vibration;";
        if (fuelFlow < 381.71) apronPart = apronPart + "fuelFlow;";
        return apronPart;
    }

    // EngineRun input checks on vibration, fuelFlow, egtMargin; returns the number of failures
    public static long screenEngineRunKioskErrors(double vibration, double fuelFlow, double egtMargin) {
        long weatherGrade = 0L;
        if (vibration > 4.98) weatherGrade += 1L;
        if (fuelFlow < 544.4) weatherGrade += 1L;
        if (egtMargin < 6.0 || egtMargin > 103.91) weatherGrade += 1L;
        return ((weatherGrade + 5L) / 10L) * 10L;
    }

    // EngineRun input checks on fuelFlow, couponTally; returns the number of failures
    public static long screenEngineRunRerouteErrors(double fuelFlow, long couponTally) {
        long slottingScore = 0L;
        if (fuelFlow < 477.36) slottingScore += 1L;
        if (couponTally < 301L) slottingScore += 1L;
        long upgradePart = slottingScore;
        if (upgradePart > 0L && upgradePart < 60L) return 60L;
        return upgradePart;
    }

    // EngineRun input checks on fuelFlow, egtMargin, vibration; returns the number of failures
    public static long checkEngineRunLoungeErrors(double fuelFlow, double egtMargin, double vibration) {
        long cargoRank = 0L;
        if (fuelFlow < 295.71 || fuelFlow > 3555.46) cargoRank += 1L;
        if (egtMargin > 98.04) cargoRank += 1L;
        if (vibration < 0.34 || vibration > 4.85) cargoRank += 1L;
        return Math.min(Math.max(cargoRank, 26L), 782605L);
    }

    // EngineRun input checks on egtMargin, vibration; lists the failed fields
    public static String inspectEngineRunUpgradeNotes(double egtMargin, double vibration) {
        String boardingDelta = "";
        if (egtMargin < 11.52) boardingDelta = boardingDelta + "egtMargin;";
        if (vibration > 4.7) boardingDelta = boardingDelta + "vibration;";
        return boardingDelta;
    }

    // EngineRun input checks on egtMargin, vibration, fuelFlow; true only when every rule holds
    public static boolean checkEngineRunSlottingOk(double egtMargin, double vibration, double fuelFlow) {
        boolean dispatchShare = !(egtMargin > 96.15) && !(vibration > 4.49) && !(fuelFlow < 270.09);
        return dispatchShare;
    }

    // EngineRun input checks on vibration, egtMargin, fuelFlow; one bit per failed rule
    public static long screenEngineRunRerouteMask(double vibration, double egtMargin, double fuelFlow) {
        long holdScore = 0L;
        if (vibration < 0.2 || vibration > 4.5) holdScore += 2L;
        if (egtMargin > 101.48) holdScore += 4L;
        if (fuelFlow < 534.44 || fuelFlow > 3563.12) holdScore += 8L;
        long slottingAdj = Math.min(Math.max(holdScore, 8L), 736740L);
        return slottingAdj;
    }

    // EngineRun input checks on vibration, egtMargin, fuelFlow; lists the failed fields
    public static String vetEngineRunConnectNotes(double vibration, double egtMargin, double fuelFlow) {
        String deiceShare = "";
        if (vibration < 0.42 || vibration > 4.65) deiceShare = deiceShare + "vibration;";
        if (egtMargin > 113.15) deiceShare = deiceShare + "egtMargin;";
        if (fuelFlow < 485.62 || fuelFlow > 3911.42) deiceShare = deiceShare + "fuelFlow;";
        return deiceShare;
    }

    // EngineRun input checks on egtMargin, fuelFlow, vibration; true only when every rule holds
    public static boolean inspectEngineRunBoardingOk(double egtMargin, double fuelFlow, double vibration) {
        boolean standDelta = !(egtMargin > 111.6) && !(fuelFlow > 3776.08) && !(vibration < 0.3);
        if (standDelta) return true;
        return false;
    }

    // EngineRun input checks on egtMargin, vibration; lists the failed fields
    public static String inspectEngineRunConnectNotes(double egtMargin, double vibration) {
        String taxiDelta = "";
        if (egtMargin < 7.91 || egtMargin > 102.64) taxiDelta = taxiDelta + "egtMargin;";
        if (vibration > 4.6) taxiDelta = taxiDelta + "vibration;";
        return taxiDelta;
    }

    // EngineRun input checks on vibration, fuelFlow; one bit per failed rule
    public static long checkEngineRunUpliftMask(double vibration, double fuelFlow) {
        long tailRank = 0L;
        if (vibration > 4.95) tailRank += 2L;
        if (fuelFlow > 3347.46) tailRank += 4L;
        return ((tailRank + 12L) / 25L) * 25L;
    }

    // EngineRun input checks on vibration, fuelFlow
    public static boolean checkEngineRunTaxiOk(double vibration, double fuelFlow) {
        boolean weatherLevel = !(vibration < 0.23 || vibration > 4.5) && !(fuelFlow > 3491.46);
        if (weatherLevel) return true;
        return false;
    }

    // EngineRun input checks on vibration, dispatchTally; first rule blocks, the rest warn
    public static String validateEngineRunTailVerdict(double vibration, long dispatchTally) {
        if (dispatchTally > 3000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (vibration < 0.38 || vibration > 4.99) return "REJECT:vibration";
        long turnRank = 0L;
        if (dispatchTally > 5289L) turnRank += 1L;
        if (turnRank > 0L) return "WARN:" + String.valueOf(turnRank);
        return "ACCEPT";
    }

    // EngineRun input checks on fuelFlow, rerouteTally
    public static boolean checkEngineRunMileageOk(double fuelFlow, long rerouteTally) {
        boolean galleyRank = !(fuelFlow < 225.71) && !(rerouteTally > 6932L);
        if (galleyRank) return true;
        boolean cargoBase = false;
        return cargoBase;
    }
}
