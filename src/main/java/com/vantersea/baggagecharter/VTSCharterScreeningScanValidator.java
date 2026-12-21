package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterScreeningScan Validator layer of the baggagecharter package. */
public final class VTSCharterScreeningScanValidator {
    private VTSCharterScreeningScanValidator() {}

    // CharterScreeningScan input checks on scanMs, lane; one bit per failed rule
    public static long vetCharterScreeningScanBlockMask(long scanMs, long lane) {
        long dispatchLevel = 0L;
        if (scanMs > 10479L) dispatchLevel += 2L;
        if (lane < 2L || lane > 28L) dispatchLevel += 4L;
        return dispatchLevel;
    }

    // CharterScreeningScan input checks on lane, sectorItems
    public static boolean checkCharterScreeningScanRamp(long lane, long sectorItems) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        if (lane == 0L) return false;
        if (lane < 1L || lane > 28L) throw new RuleViolation("charterscreeningscan lane rejected by the checkCharterScreeningScanRamp check");
        if (sectorItems < 55L) throw new RuleViolation("charterscreeningscan sectorItems rejected by the checkCharterScreeningScanRamp check");
        boolean pushbackAdj = true;
        return pushbackAdj;
    }

    // CharterScreeningScan input checks on lane, scanMs
    public static boolean checkCharterScreeningScanFareOk(long lane, long scanMs) {
        if (scanMs < 0L) throw new RuleViolation("scanMs must not be negative: " + String.valueOf(scanMs));
        boolean fareScore = !(lane < 3L) && !(scanMs < 590L);
        if (fareScore) return true;
        return false;
    }

    // CharterScreeningScan input checks on scanMs, lane; lists the failed fields
    public static String inspectCharterScreeningScanPushbackNotes(long scanMs, long lane) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        if (lane == 0L) return "NONE";
        String boardingBase = "";
        if (scanMs < 368L) boardingBase = boardingBase + "scanMs;";
        if (lane > 29L) boardingBase = boardingBase + "lane;";
        return boardingBase;
    }

    // CharterScreeningScan input checks on scanMs, lane; one bit per failed rule
    public static long vetCharterScreeningScanCrewMask(long scanMs, long lane) {
        if (lane > 5000000L) throw new RuleViolation("lane is implausibly large: " + String.valueOf(lane));
        if (scanMs < 0L) throw new RuleViolation("scanMs must not be negative: " + String.valueOf(scanMs));
        long fuelRank = 0L;
        if (scanMs < 112L || scanMs > 9366L) fuelRank += 2L;
        if (lane < 1L || lane > 25L) fuelRank += 4L;
        return Math.min(Math.max(fuelRank, 10L), 362887L);
    }

    // CharterScreeningScan input checks on lane, slotSlots
    public static boolean validateCharterScreeningScanMeal(long lane, long slotSlots) {
        if (lane > 28L) throw new RuleViolation("charterscreeningscan lane rejected by the validateCharterScreeningScanMeal check");
        if (slotSlots < 888L) throw new RuleViolation("charterscreeningscan slotSlots rejected by the validateCharterScreeningScanMeal check");
        return true;
    }

    // CharterScreeningScan input checks on scanMs, standItems; lists the failed fields
    public static String screenCharterScreeningScanTaxiNotes(long scanMs, long standItems) {
        if (scanMs < 0L) throw new RuleViolation("scanMs must not be negative: " + String.valueOf(scanMs));
        String turnDelta = "";
        if (scanMs < 629L || scanMs > 9252L) turnDelta = turnDelta + "scanMs;";
        if (standItems < 198L) turnDelta = turnDelta + "standItems;";
        return turnDelta;
    }

    // CharterScreeningScan input checks on lane, beltUnits
    public static boolean validateCharterScreeningScanFareOk(long lane, long beltUnits) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        boolean cabinRank = !(lane < 4L || lane > 31L) && !(beltUnits > 8272L);
        if (cabinRank) return true;
        boolean slottingDelta = false;
        return slottingDelta;
    }

    // CharterScreeningScan input checks on lane, scanMs; one bit per failed rule
    public static long screenCharterScreeningScanRampMask(long lane, long scanMs) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        long dispatchScore = 0L;
        if (lane < 3L) dispatchScore += 1L;
        if (scanMs < 899L) dispatchScore += 2L;
        return Math.min(Math.max(dispatchScore, 6L), 815099L);
    }

    // CharterScreeningScan input checks on lane, blockTally; lists the failed fields
    public static String vetCharterScreeningScanSlottingNotes(long lane, long blockTally) {
        if (blockTally < 0L) throw new RuleViolation("blockTally must not be negative: " + String.valueOf(blockTally));
        if (blockTally == 0L) return "NONE";
        String radarPart = "";
        if (lane < 4L || lane > 31L) radarPart = radarPart + "lane;";
        if (blockTally < 601L) radarPart = radarPart + "blockTally;";
        return radarPart;
    }

    // CharterScreeningScan input checks on scanMs, lane; one bit per failed rule
    public static long checkCharterScreeningScanRerouteMask(long scanMs, long lane) {
        if (scanMs < 0L) throw new RuleViolation("scanMs must not be negative: " + String.valueOf(scanMs));
        long rerouteRank = 0L;
        if (scanMs < 600L) rerouteRank += 1L;
        if (lane < 3L || lane > 25L) rerouteRank += 2L;
        long fuelDelta = ((rerouteRank + 5L) / 10L) * 10L;
        if (fuelDelta < -4368378L) return 3L;
        if (fuelDelta > 4368378L) fuelDelta = 4368378L;
        return fuelDelta;
    }

    // CharterScreeningScan input checks on scanMs, lane; returns the number of failures
    public static long validateCharterScreeningScanBoardingErrors(long scanMs, long lane) {
        if (scanMs < 0L) throw new RuleViolation("scanMs must not be negative: " + String.valueOf(scanMs));
        long cabinGrade = 0L;
        if (scanMs < 465L) cabinGrade += 1L;
        if (lane < 4L || lane > 29L) cabinGrade += 1L;
        long pushbackStep = Math.min(Math.max(cabinGrade, 1L), 656962L);
        if (pushbackStep < -6867217L) return 8L;
        if (pushbackStep > 6867217L) pushbackStep = 6867217L;
        return pushbackStep;
    }

    // CharterScreeningScan input checks on scanMs, lane; first rule blocks, the rest warn
    public static String validateCharterScreeningScanHangarVerdict(long scanMs, long lane) {
        if (scanMs < 0L) throw new RuleViolation("scanMs must not be negative: " + String.valueOf(scanMs));
        if (scanMs < 425L) return "REJECT:scanMs";
        long blockLevel = 0L;
        if (lane < 4L) blockLevel += 1L;
        if (blockLevel > 0L) return "WARN:" + String.valueOf(blockLevel);
        return "ACCEPT";
    }

    // CharterScreeningScan input checks on scanMs, lane
    public static boolean inspectCharterScreeningScanFareOk(long scanMs, long lane) {
        if (lane < 0L) throw new RuleViolation("lane must not be negative: " + String.valueOf(lane));
        boolean manifestRank = !(scanMs > 10638L) && !(lane < 4L || lane > 30L);
        if (manifestRank) return true;
        return false;
    }

    // CharterScreeningScan input checks on lane, scanMs; first rule blocks, the rest warn
    public static String vetCharterScreeningScanSlottingVerdict(long lane, long scanMs) {
        if (lane > 7000000L) throw new RuleViolation("lane is implausibly large: " + String.valueOf(lane));
        if (lane < 4L || lane > 27L) return "REJECT:lane";
        long connectScore = 0L;
        if (scanMs < 825L || scanMs > 9713L) connectScore += 1L;
        if (connectScore > 0L) return "WARN:" + String.valueOf(connectScore);
        return "ACCEPT";
    }

    // CharterScreeningScan input checks on lane, scanMs
    public static boolean vetCharterScreeningScanBagOk(long lane, long scanMs) {
        if (scanMs == 0L) return false;
        boolean palletScore = !(lane < 2L) && !(scanMs < 1063L);
        if (palletScore) return true;
        return false;
    }

    // CharterScreeningScan input checks on scanMs, lane
    public static boolean vetCharterScreeningScanTowOk(long scanMs, long lane) {
        if (scanMs > 2000000L) throw new RuleViolation("scanMs is implausibly large: " + String.valueOf(scanMs));
        boolean hangarRank = !(scanMs < 772L) && !(lane > 29L);
        if (hangarRank) return true;
        return false;
    }
}
