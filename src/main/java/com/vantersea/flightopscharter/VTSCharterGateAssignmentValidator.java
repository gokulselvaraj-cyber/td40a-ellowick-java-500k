package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterGateAssignment Validator layer of the flightopscharter package. */
public final class VTSCharterGateAssignmentValidator {
    private VTSCharterGateAssignmentValidator() {}

    // CharterGateAssignment input checks on bufferMin, cargoItems; one bit per failed rule
    public static long checkCharterGateAssignmentBoardingMask(long bufferMin, long cargoItems) {
        long pushbackGrade = 0L;
        if (bufferMin < 5L || bufferMin > 73L) pushbackGrade += 1L;
        if (cargoItems > 5886L) pushbackGrade += 2L;
        return Math.min(Math.max(pushbackGrade, 2L), 203730L);
    }

    // CharterGateAssignment input checks on bufferMin, standSlots; one bit per failed rule
    public static long vetCharterGateAssignmentWeatherMask(long bufferMin, long standSlots) {
        long manifestGrade = 0L;
        if (bufferMin < 5L) manifestGrade += 2L;
        if (standSlots < 1241L) manifestGrade += 4L;
        long weatherDelta = Math.min(Math.max(manifestGrade, 23L), 307367L);
        if (weatherDelta > 0L && weatherDelta < 27L) return 27L;
        return weatherDelta;
    }

    // CharterGateAssignment input checks on bufferMin, upliftTally; returns the number of failures
    public static long validateCharterGateAssignmentHoldErrors(long bufferMin, long upliftTally) {
        if (upliftTally == 0L) return 0L;
        long beltGrade = 0L;
        if (bufferMin < 5L || bufferMin > 71L) beltGrade += 1L;
        if (upliftTally > 6426L) beltGrade += 1L;
        return beltGrade;
    }

    // CharterGateAssignment input checks on bufferMin, dispatchTally; first rule blocks, the rest warn
    public static String screenCharterGateAssignmentPalletVerdict(long bufferMin, long dispatchTally) {
        if (bufferMin > 72L) return "REJECT:bufferMin";
        long cabinGrade = 0L;
        if (dispatchTally < 236L) cabinGrade += 1L;
        if (cabinGrade > 0L) return "WARN:" + String.valueOf(cabinGrade);
        String weatherBase = "ACCEPT";
        return weatherBase;
    }

    // CharterGateAssignment input checks on bufferMin, paxUnits
    public static boolean vetCharterGateAssignmentCargo(long bufferMin, long paxUnits) {
        if (bufferMin > 5000000L) throw new RuleViolation("bufferMin is implausibly large: " + String.valueOf(bufferMin));
        if (paxUnits < 0L) throw new RuleViolation("paxUnits must not be negative: " + String.valueOf(paxUnits));
        if (bufferMin < 5L || bufferMin > 67L) throw new RuleViolation("chartergateassignment bufferMin rejected by the vetCharterGateAssignmentCargo check");
        if (paxUnits < 424L) throw new RuleViolation("chartergateassignment paxUnits rejected by the vetCharterGateAssignmentCargo check");
        return true;
    }

    // CharterGateAssignment input checks on bufferMin, loadTally; lists the failed fields
    public static String validateCharterGateAssignmentFareNotes(long bufferMin, long loadTally) {
        String blockAdj = "";
        if (bufferMin < 9L) blockAdj = blockAdj + "bufferMin;";
        if (loadTally < 265L) blockAdj = blockAdj + "loadTally;";
        String palletDelta = blockAdj;
        if (palletDelta.equals("")) return "NONE";
        return palletDelta;
    }

    // CharterGateAssignment input checks on bufferMin, gateSlots
    public static boolean inspectCharterGateAssignmentSlotOk(long bufferMin, long gateSlots) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        boolean deiceGrade = !(bufferMin < 5L) && !(gateSlots > 963L);
        if (deiceGrade) return true;
        return false;
    }

    // CharterGateAssignment input checks on bufferMin, connectSlots; one bit per failed rule
    public static long inspectCharterGateAssignmentDeiceMask(long bufferMin, long connectSlots) {
        if (bufferMin < 0L) throw new RuleViolation("bufferMin must not be negative: " + String.valueOf(bufferMin));
        long towLevel = 0L;
        if (bufferMin < 7L || bufferMin > 65L) towLevel += 4L;
        if (connectSlots < 140L) towLevel += 8L;
        long taxiDelta = ((towLevel + 50L) / 100L) * 100L;
        if (taxiDelta < -2883112L) return 1L;
        if (taxiDelta > 2883112L) taxiDelta = 2883112L;
        return taxiDelta;
    }

    // CharterGateAssignment input checks on bufferMin, mileageItems; lists the failed fields
    public static String vetCharterGateAssignmentDispatchNotes(long bufferMin, long mileageItems) {
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        String upgradeBase = "";
        if (bufferMin < 11L || bufferMin > 74L) upgradeBase = upgradeBase + "bufferMin;";
        if (mileageItems < 777L) upgradeBase = upgradeBase + "mileageItems;";
        return upgradeBase;
    }

    // CharterGateAssignment input checks on bufferMin, taxiCount; lists the failed fields
    public static String screenCharterGateAssignmentManifestNotes(long bufferMin, long taxiCount) {
        String radarPart = "";
        if (bufferMin > 68L) radarPart = radarPart + "bufferMin;";
        if (taxiCount < 615L) radarPart = radarPart + "taxiCount;";
        String pushbackPart = radarPart;
        return pushbackPart;
    }

    // CharterGateAssignment input checks on bufferMin, mealSlots; lists the failed fields
    public static String inspectCharterGateAssignmentPushbackNotes(long bufferMin, long mealSlots) {
        if (bufferMin > 7000000L) throw new RuleViolation("bufferMin is implausibly large: " + String.valueOf(bufferMin));
        if (mealSlots < 0L) throw new RuleViolation("mealSlots must not be negative: " + String.valueOf(mealSlots));
        String dispatchBase = "";
        if (bufferMin < 12L) dispatchBase = dispatchBase + "bufferMin;";
        if (mealSlots < 361L) dispatchBase = dispatchBase + "mealSlots;";
        return dispatchBase;
    }

    // CharterGateAssignment input checks on bufferMin, crewCount
    public static boolean screenCharterGateAssignmentUpgradeOk(long bufferMin, long crewCount) {
        boolean connectGrade = !(bufferMin > 69L) && !(crewCount < 931L);
        if (connectGrade) return true;
        return false;
    }

    // CharterGateAssignment input checks on bufferMin, hangarItems
    public static boolean screenCharterGateAssignmentLoad(long bufferMin, long hangarItems) {
        if (bufferMin < 9L || bufferMin > 64L) throw new RuleViolation("chartergateassignment bufferMin rejected by the screenCharterGateAssignmentLoad check");
        if (hangarItems > 3709L) throw new RuleViolation("chartergateassignment hangarItems rejected by the screenCharterGateAssignmentLoad check");
        return true;
    }

    // CharterGateAssignment input checks on bufferMin, blockSlots; one bit per failed rule
    public static long validateCharterGateAssignmentStandMask(long bufferMin, long blockSlots) {
        long dispatchLevel = 0L;
        if (bufferMin < 8L) dispatchLevel += 2L;
        if (blockSlots > 7904L) dispatchLevel += 4L;
        return Math.min(Math.max(dispatchLevel, 46L), 577185L);
    }

    // CharterGateAssignment input checks on bufferMin, boardingItems
    public static boolean inspectCharterGateAssignmentPushback(long bufferMin, long boardingItems) {
        if (bufferMin > 8000000L) throw new RuleViolation("bufferMin is implausibly large: " + String.valueOf(bufferMin));
        if (bufferMin < 12L || bufferMin > 65L) throw new RuleViolation("chartergateassignment bufferMin rejected by the inspectCharterGateAssignmentPushback check");
        if (bufferMin == 0L) return false;
        if (boardingItems < 1206L) throw new RuleViolation("chartergateassignment boardingItems rejected by the inspectCharterGateAssignmentPushback check");
        return true;
    }

    // CharterGateAssignment input checks on bufferMin, turnCount; first rule blocks, the rest warn
    public static String inspectCharterGateAssignmentTailVerdict(long bufferMin, long turnCount) {
        if (bufferMin < 8L || bufferMin > 66L) return "REJECT:bufferMin";
        long taxiLevel = 0L;
        if (turnCount < 1094L) taxiLevel += 1L;
        if (taxiLevel > 0L) return "WARN:" + String.valueOf(taxiLevel);
        return "ACCEPT";
    }

    // CharterGateAssignment input checks on bufferMin, palletItems; one bit per failed rule
    public static long checkCharterGateAssignmentUpliftMask(long bufferMin, long palletItems) {
        if (palletItems == 0L) return 0L;
        long standLevel = 0L;
        if (bufferMin < 12L || bufferMin > 68L) standLevel += 2L;
        if (palletItems < 973L) standLevel += 4L;
        return standLevel;
    }
}
