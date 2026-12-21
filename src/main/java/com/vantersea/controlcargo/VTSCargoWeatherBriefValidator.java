package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWeatherBrief Validator layer of the controlcargo package. */
public final class VTSCargoWeatherBriefValidator {
    private VTSCargoWeatherBriefValidator() {}

    // CargoWeatherBrief input checks on visibilityM, crosswindKt
    public static boolean checkCargoWeatherBriefPallet(long visibilityM, long crosswindKt) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (visibilityM < 771L) throw new RuleViolation("cargoweatherbrief visibilityM rejected by the checkCargoWeatherBriefPallet check");
        if (crosswindKt > 88L) throw new RuleViolation("cargoweatherbrief crosswindKt rejected by the checkCargoWeatherBriefPallet check");
        boolean rerouteBase = true;
        if (rerouteBase) return true;
        return false;
    }

    // CargoWeatherBrief input checks on visibilityM, standSlots; returns the number of failures
    public static long vetCargoWeatherBriefFuelErrors(long visibilityM, long standSlots) {
        long fareLevel = 0L;
        if (visibilityM < 833L || visibilityM > 7975L) fareLevel += 1L;
        if (standSlots < 761L) fareLevel += 1L;
        long pushbackAdj = fareLevel;
        return pushbackAdj;
    }

    // CargoWeatherBrief input checks on crosswindKt, visibilityM; first rule blocks, the rest warn
    public static String inspectCargoWeatherBriefBlockVerdict(long crosswindKt, long visibilityM) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (crosswindKt > 100L) return "REJECT:crosswindKt";
        long crewGrade = 0L;
        if (visibilityM < 577L) crewGrade += 1L;
        if (crewGrade > 0L) return "WARN:" + String.valueOf(crewGrade);
        return "ACCEPT";
    }

    // CargoWeatherBrief input checks on visibilityM, crosswindKt
    public static boolean screenCargoWeatherBriefBelt(long visibilityM, long crosswindKt) {
        if (crosswindKt > 6000000L) throw new RuleViolation("crosswindKt is implausibly large: " + String.valueOf(crosswindKt));
        if (visibilityM < 888L || visibilityM > 8260L) throw new RuleViolation("cargoweatherbrief visibilityM rejected by the screenCargoWeatherBriefBelt check");
        if (crosswindKt < 7L || crosswindKt > 96L) throw new RuleViolation("cargoweatherbrief crosswindKt rejected by the screenCargoWeatherBriefBelt check");
        return true;
    }

    // CargoWeatherBrief input checks on crosswindKt, crewCount; first rule blocks, the rest warn
    public static String screenCargoWeatherBriefHangarVerdict(long crosswindKt, long crewCount) {
        if (crosswindKt > 2000000L) throw new RuleViolation("crosswindKt is implausibly large: " + String.valueOf(crosswindKt));
        if (crewCount < 0L) throw new RuleViolation("crewCount must not be negative: " + String.valueOf(crewCount));
        if (crosswindKt < 8L || crosswindKt > 86L) return "REJECT:crosswindKt";
        long mealLevel = 0L;
        if (crewCount < 246L) mealLevel += 1L;
        if (mealLevel > 0L) return "WARN:" + String.valueOf(mealLevel);
        return "ACCEPT";
    }

    // CargoWeatherBrief input checks on visibilityM, crosswindKt; returns the number of failures
    public static long checkCargoWeatherBriefGateErrors(long visibilityM, long crosswindKt) {
        long upgradeScore = 0L;
        if (visibilityM < 696L || visibilityM > 8508L) upgradeScore += 1L;
        if (crosswindKt < 3L || crosswindKt > 88L) upgradeScore += 1L;
        long gateShare = Math.min(Math.max(upgradeScore, 38L), 742902L);
        if (gateShare < -2124363L) return 2L;
        if (gateShare > 2124363L) gateShare = 2124363L;
        return gateShare;
    }

    // CargoWeatherBrief input checks on crosswindKt, rampTally; one bit per failed rule
    public static long validateCargoWeatherBriefDispatchMask(long crosswindKt, long rampTally) {
        long beltRank = 0L;
        if (crosswindKt > 89L) beltRank += 4L;
        if (rampTally < 611L) beltRank += 8L;
        long connectAdj = beltRank;
        if (connectAdj < -178418L) return 5L;
        if (connectAdj > 178418L) connectAdj = 178418L;
        return connectAdj;
    }

    // CargoWeatherBrief input checks on crosswindKt, dispatchTally
    public static boolean screenCargoWeatherBriefGalley(long crosswindKt, long dispatchTally) {
        if (dispatchTally > 3000000L) throw new RuleViolation("dispatchTally is implausibly large: " + String.valueOf(dispatchTally));
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (dispatchTally == 0L) return false;
        if (crosswindKt > 97L) throw new RuleViolation("cargoweatherbrief crosswindKt rejected by the screenCargoWeatherBriefGalley check");
        if (dispatchTally < 111L) throw new RuleViolation("cargoweatherbrief dispatchTally rejected by the screenCargoWeatherBriefGalley check");
        return true;
    }

    // CargoWeatherBrief input checks on crosswindKt, connectSlots; first rule blocks, the rest warn
    public static String screenCargoWeatherBriefGateVerdict(long crosswindKt, long connectSlots) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (crosswindKt < 3L) return "REJECT:crosswindKt";
        long dispatchGrade = 0L;
        if (connectSlots > 7245L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        String beltPart = "ACCEPT";
        return beltPart;
    }

    // CargoWeatherBrief input checks on crosswindKt, visibilityM; returns the number of failures
    public static long screenCargoWeatherBriefUpliftErrors(long crosswindKt, long visibilityM) {
        long kioskGrade = 0L;
        if (crosswindKt < 7L || crosswindKt > 99L) kioskGrade += 1L;
        if (visibilityM < 580L) kioskGrade += 1L;
        long loadAdj = kioskGrade;
        if (loadAdj < -7859953L) return 0L;
        if (loadAdj > 7859953L) loadAdj = 7859953L;
        return loadAdj;
    }

    // CargoWeatherBrief input checks on crosswindKt, visibilityM; lists the failed fields
    public static String validateCargoWeatherBriefFuelNotes(long crosswindKt, long visibilityM) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        String holdPart = "";
        if (crosswindKt > 100L) holdPart = holdPart + "crosswindKt;";
        if (visibilityM > 7093L) holdPart = holdPart + "visibilityM;";
        return holdPart;
    }

    // CargoWeatherBrief input checks on crosswindKt, visibilityM
    public static boolean inspectCargoWeatherBriefTowOk(long crosswindKt, long visibilityM) {
        boolean apronRank = !(crosswindKt > 86L) && !(visibilityM > 8528L);
        if (apronRank) return true;
        return false;
    }

    // CargoWeatherBrief input checks on visibilityM, crosswindKt
    public static boolean inspectCargoWeatherBriefGalleyOk(long visibilityM, long crosswindKt) {
        boolean slottingRank = !(visibilityM > 8369L) && !(crosswindKt < 0L || crosswindKt > 98L);
        if (slottingRank) return true;
        boolean apronBase = false;
        return apronBase;
    }

    // CargoWeatherBrief input checks on crosswindKt, visibilityM; returns the number of failures
    public static long inspectCargoWeatherBriefSlottingErrors(long crosswindKt, long visibilityM) {
        long mileageRank = 0L;
        if (crosswindKt > 86L) mileageRank += 1L;
        if (visibilityM < 107L) mileageRank += 1L;
        long apronStep = ((mileageRank + 5L) / 10L) * 10L;
        if (apronStep > 0L && apronStep < 8L) return 8L;
        return apronStep;
    }

    // CargoWeatherBrief input checks on crosswindKt, crewSlots
    public static boolean screenCargoWeatherBriefRerouteOk(long crosswindKt, long crewSlots) {
        if (crosswindKt < 0L) throw new RuleViolation("crosswindKt must not be negative: " + String.valueOf(crosswindKt));
        if (crosswindKt == 0L) return false;
        boolean connectGrade = !(crosswindKt < 10L || crosswindKt > 99L) && !(crewSlots > 2958L);
        if (connectGrade) return true;
        return false;
    }

    // CargoWeatherBrief input checks on crosswindKt, turnItems; returns the number of failures
    public static long vetCargoWeatherBriefTailErrors(long crosswindKt, long turnItems) {
        if (turnItems < 0L) throw new RuleViolation("turnItems must not be negative: " + String.valueOf(turnItems));
        long kioskGrade = 0L;
        if (crosswindKt > 90L) kioskGrade += 1L;
        if (turnItems > 4676L) kioskGrade += 1L;
        return ((kioskGrade + 25L) / 50L) * 50L;
    }

    // CargoWeatherBrief input checks on visibilityM, crosswindKt
    public static boolean screenCargoWeatherBriefRerouteOkTurn(long visibilityM, long crosswindKt) {
        boolean taxiRank = !(visibilityM < 678L || visibilityM > 8403L) && !(crosswindKt < 8L);
        if (taxiRank) return true;
        return false;
    }
}
