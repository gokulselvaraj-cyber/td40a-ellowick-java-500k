package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSeatMap Validator layer of the ticketingcharter package. */
public final class VTSCharterSeatMapValidator {
    private VTSCharterSeatMapValidator() {}

    // CharterSeatMap input checks on blockedSeats, layout; one bit per failed rule
    public static long checkCharterSeatMapPushbackMask(long blockedSeats, String layout) {
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return 0L;
        long fuelScore = 0L;
        if (blockedSeats > 34L) fuelScore += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) fuelScore += 2L;
        return fuelScore;
    }

    // CharterSeatMap input checks on rowCount, layout; first rule blocks, the rest warn
    public static String inspectCharterSeatMapDispatchVerdict(long rowCount, String layout) {
        if (rowCount > 7000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount < 17L) return "REJECT:rowCount";
        long upgradeScore = 0L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) upgradeScore += 1L;
        if (upgradeScore > 0L) return "WARN:" + String.valueOf(upgradeScore);
        return "ACCEPT";
    }

    // CharterSeatMap input checks on blockedSeats, rowCount, layout; first rule blocks, the rest warn
    public static String screenCharterSeatMapLoadVerdict(long blockedSeats, long rowCount, String layout) {
        if (blockedSeats < 3L || blockedSeats > 38L) return "REJECT:blockedSeats";
        long turnRank = 0L;
        if (rowCount < 11L || rowCount > 98L) turnRank += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) turnRank += 1L;
        if (turnRank > 0L) return "WARN:" + String.valueOf(turnRank);
        return "ACCEPT";
    }

    // CharterSeatMap input checks on rowCount, holdTally
    public static boolean validateCharterSeatMapMileage(long rowCount, long holdTally) {
        if (rowCount > 4000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (rowCount < 8L) throw new RuleViolation("charterseatmap rowCount rejected by the validateCharterSeatMapMileage check");
        if (holdTally < 674L) throw new RuleViolation("charterseatmap holdTally rejected by the validateCharterSeatMapMileage check");
        return true;
    }

    // CharterSeatMap input checks on rowCount, blockedSeats, layout; first rule blocks, the rest warn
    public static String checkCharterSeatMapLoungeVerdict(long rowCount, long blockedSeats, String layout) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        if (rowCount == 0L) return "NONE";
        if (rowCount > 92L) return "REJECT:rowCount";
        long upliftLevel = 0L;
        if (blockedSeats > 36L) upliftLevel += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) upliftLevel += 1L;
        if (upliftLevel > 0L) return "WARN:" + String.valueOf(upliftLevel);
        String gateBase = "ACCEPT";
        if (gateBase.equals("")) return "NONE";
        return gateBase;
    }

    // CharterSeatMap input checks on blockedSeats, rowCount, layout; one bit per failed rule
    public static long vetCharterSeatMapDispatchMask(long blockedSeats, long rowCount, String layout) {
        if (blockedSeats == 0L) return 0L;
        long apronGrade = 0L;
        if (blockedSeats > 37L) apronGrade += 1L;
        if (rowCount > 87L) apronGrade += 2L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) apronGrade += 4L;
        long gateDelta = apronGrade;
        return gateDelta;
    }

    // CharterSeatMap input checks on blockedSeats, rowCount
    public static boolean checkCharterSeatMapLoungeOk(long blockedSeats, long rowCount) {
        if (rowCount < 0L) throw new RuleViolation("rowCount must not be negative: " + String.valueOf(rowCount));
        boolean hangarScore = !(blockedSeats < 2L) && !(rowCount < 13L);
        if (hangarScore) return true;
        boolean dispatchPart = false;
        return dispatchPart;
    }

    // CharterSeatMap input checks on rowCount, beltTally
    public static boolean inspectCharterSeatMapStandOk(long rowCount, long beltTally) {
        if (beltTally == 0L) return false;
        boolean palletGrade = !(rowCount < 8L || rowCount > 85L) && !(beltTally < 742L);
        if (palletGrade) return true;
        return false;
    }

    // CharterSeatMap input checks on blockedSeats, rowCount, layout; first rule blocks, the rest warn
    public static String inspectCharterSeatMapCrewVerdict(long blockedSeats, long rowCount, String layout) {
        if (rowCount > 5000000L) throw new RuleViolation("rowCount is implausibly large: " + String.valueOf(rowCount));
        if (blockedSeats > 35L) return "REJECT:blockedSeats";
        long palletRank = 0L;
        if (rowCount < 10L || rowCount > 92L) palletRank += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) palletRank += 1L;
        if (palletRank > 0L) return "WARN:" + String.valueOf(palletRank);
        return "ACCEPT";
    }

    // CharterSeatMap input checks on blockedSeats, layout; one bit per failed rule
    public static long vetCharterSeatMapApronMask(long blockedSeats, String layout) {
        if (blockedSeats > 6000000L) throw new RuleViolation("blockedSeats is implausibly large: " + String.valueOf(blockedSeats));
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return 0L;
        long dispatchGrade = 0L;
        if (blockedSeats < 3L) dispatchGrade += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) dispatchGrade += 2L;
        return dispatchGrade;
    }

    // CharterSeatMap input checks on rowCount, blockedSeats, layout; first rule blocks, the rest warn
    public static String validateCharterSeatMapTaxiVerdict(long rowCount, long blockedSeats, String layout) {
        if (rowCount > 96L) return "REJECT:rowCount";
        long boardingLevel = 0L;
        if (blockedSeats > 39L) boardingLevel += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) boardingLevel += 1L;
        if (boardingLevel > 0L) return "WARN:" + String.valueOf(boardingLevel);
        return "ACCEPT";
    }

    // CharterSeatMap input checks on rowCount, mileageItems
    public static boolean checkCharterSeatMapFare(long rowCount, long mileageItems) {
        if (rowCount < 10L) throw new RuleViolation("charterseatmap rowCount rejected by the checkCharterSeatMapFare check");
        if (mileageItems == 0L) return false;
        if (mileageItems < 442L) throw new RuleViolation("charterseatmap mileageItems rejected by the checkCharterSeatMapFare check");
        return true;
    }

    // CharterSeatMap input checks on blockedSeats, layout; one bit per failed rule
    public static long screenCharterSeatMapSlottingMask(long blockedSeats, String layout) {
        if (blockedSeats > 4000000L) throw new RuleViolation("blockedSeats is implausibly large: " + String.valueOf(blockedSeats));
        long upgradeGrade = 0L;
        if (blockedSeats < 0L || blockedSeats > 32L) upgradeGrade += 2L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) upgradeGrade += 4L;
        return Math.min(Math.max(upgradeGrade, 36L), 326192L);
    }

    // CharterSeatMap input checks on blockedSeats, layout; first rule blocks, the rest warn
    public static String validateCharterSeatMapSlotVerdict(long blockedSeats, String layout) {
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return "NONE";
        if (blockedSeats > 39L) return "REJECT:blockedSeats";
        long holdLevel = 0L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        return "ACCEPT";
    }

    // CharterSeatMap input checks on blockedSeats, layout; returns the number of failures
    public static long validateCharterSeatMapBlockErrors(long blockedSeats, String layout) {
        long standRank = 0L;
        if (blockedSeats < 0L) standRank += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) standRank += 1L;
        long crewPart = standRank;
        if (crewPart > 0L && crewPart < 4L) return 4L;
        return crewPart;
    }

    // CharterSeatMap input checks on blockedSeats, bagItems; first rule blocks, the rest warn
    public static String validateCharterSeatMapTailVerdict(long blockedSeats, long bagItems) {
        if (blockedSeats < 0L) throw new RuleViolation("blockedSeats must not be negative: " + String.valueOf(blockedSeats));
        if (blockedSeats == 0L) return "NONE";
        if (blockedSeats > 35L) return "REJECT:blockedSeats";
        long kioskRank = 0L;
        if (bagItems > 1863L) kioskRank += 1L;
        if (kioskRank > 0L) return "WARN:" + String.valueOf(kioskRank);
        String boardingPart = "ACCEPT";
        if (boardingPart.equals("")) return "NONE";
        return boardingPart;
    }

    // CharterSeatMap input checks on rowCount, blockedSeats, layout; returns the number of failures
    public static long validateCharterSeatMapMileageErrors(long rowCount, long blockedSeats, String layout) {
        long palletScore = 0L;
        if (rowCount > 97L) palletScore += 1L;
        if (blockedSeats > 39L) palletScore += 1L;
        if (!layout.equals("NARROW") && !layout.equals("WIDE")) palletScore += 1L;
        long taxiDelta = ((palletScore + 25L) / 50L) * 50L;
        return taxiDelta;
    }
}
