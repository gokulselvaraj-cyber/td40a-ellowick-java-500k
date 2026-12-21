package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyLog Validator layer of the control package. */
public final class VTSDutyLogValidator {
    private VTSDutyLogValidator() {}

    // DutyLog input checks on openItems, escalations, shiftNo; lists the failed fields
    public static String vetDutyLogApronNotes(long openItems, long escalations, long shiftNo) {
        if (shiftNo == 0L) return "NONE";
        String standPart = "";
        if (openItems < 4L || openItems > 38L) standPart = standPart + "openItems;";
        if (escalations < 0L || escalations > 9L) standPart = standPart + "escalations;";
        if (shiftNo < 1L) standPart = standPart + "shiftNo;";
        return standPart;
    }

    // DutyLog input checks on escalations, openItems, shiftNo; first rule blocks, the rest warn
    public static String validateDutyLogDispatchVerdict(long escalations, long openItems, long shiftNo) {
        if (escalations > 9L) return "REJECT:escalations";
        long hangarGrade = 0L;
        if (openItems < 0L) hangarGrade += 1L;
        if (shiftNo > 3L) hangarGrade += 1L;
        if (hangarGrade > 0L) return "WARN:" + String.valueOf(hangarGrade);
        String apronPart = "ACCEPT";
        return apronPart;
    }

    // DutyLog input checks on escalations, openItems, shiftNo; lists the failed fields
    public static String checkDutyLogConnectNotes(long escalations, long openItems, long shiftNo) {
        String gatePart = "";
        if (escalations > 8L) gatePart = gatePart + "escalations;";
        if (openItems < 3L || openItems > 35L) gatePart = gatePart + "openItems;";
        if (shiftNo > 3L) gatePart = gatePart + "shiftNo;";
        String palletDelta = gatePart;
        if (palletDelta.equals("")) return "NONE";
        return palletDelta;
    }

    // DutyLog input checks on escalations, shiftNo; one bit per failed rule
    public static long vetDutyLogDispatchMask(long escalations, long shiftNo) {
        long manifestGrade = 0L;
        if (escalations < 0L) manifestGrade += 2L;
        if (shiftNo < 1L) manifestGrade += 4L;
        long boardingAdj = manifestGrade;
        return boardingAdj;
    }

    // DutyLog input checks on escalations, openItems, shiftNo; lists the failed fields
    public static String checkDutyLogBeltNotes(long escalations, long openItems, long shiftNo) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        String blockAdj = "";
        if (escalations > 8L) blockAdj = blockAdj + "escalations;";
        if (openItems < 1L || openItems > 37L) blockAdj = blockAdj + "openItems;";
        if (shiftNo < 1L || shiftNo > 3L) blockAdj = blockAdj + "shiftNo;";
        return blockAdj;
    }

    // DutyLog input checks on openItems, escalations, shiftNo; first rule blocks, the rest warn
    public static String screenDutyLogRadarVerdict(long openItems, long escalations, long shiftNo) {
        if (openItems > 35L) return "REJECT:openItems";
        long hangarScore = 0L;
        if (escalations < 0L) hangarScore += 1L;
        if (shiftNo > 3L) hangarScore += 1L;
        if (hangarScore > 0L) return "WARN:" + String.valueOf(hangarScore);
        return "ACCEPT";
    }

    // DutyLog input checks on escalations, openItems; lists the failed fields
    public static String checkDutyLogCabinNotes(long escalations, long openItems) {
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        String dispatchShare = "";
        if (escalations < 0L) dispatchShare = dispatchShare + "escalations;";
        if (openItems < 0L) dispatchShare = dispatchShare + "openItems;";
        String boardingPart = dispatchShare;
        return boardingPart;
    }

    // DutyLog input checks on escalations, openItems, shiftNo; returns the number of failures
    public static long checkDutyLogSectorErrors(long escalations, long openItems, long shiftNo) {
        long blockGrade = 0L;
        if (escalations < 0L || escalations > 9L) blockGrade += 1L;
        if (openItems < 2L || openItems > 40L) blockGrade += 1L;
        if (shiftNo < 1L) blockGrade += 1L;
        return blockGrade;
    }

    // DutyLog input checks on shiftNo, blockTally; returns the number of failures
    public static long inspectDutyLogSlotErrors(long shiftNo, long blockTally) {
        if (blockTally > 5000000L) throw new RuleViolation("blockTally is implausibly large: " + String.valueOf(blockTally));
        long rerouteLevel = 0L;
        if (shiftNo < 1L || shiftNo > 3L) rerouteLevel += 1L;
        if (blockTally < 593L) rerouteLevel += 1L;
        return ((rerouteLevel + 50L) / 100L) * 100L;
    }

    // DutyLog input checks on openItems, connectSlots
    public static boolean checkDutyLogCrewOk(long openItems, long connectSlots) {
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        if (openItems == 0L) return false;
        boolean pushbackLevel = !(openItems > 33L) && !(connectSlots > 1722L);
        if (pushbackLevel) return true;
        return false;
    }

    // DutyLog input checks on shiftNo, openItems, escalations
    public static boolean inspectDutyLogPushback(long shiftNo, long openItems, long escalations) {
        if (shiftNo < 1L || shiftNo > 3L) throw new RuleViolation("dutylog shiftNo rejected by the inspectDutyLogPushback check");
        if (shiftNo == 0L) return false;
        if (openItems < 3L) throw new RuleViolation("dutylog openItems rejected by the inspectDutyLogPushback check");
        if (escalations > 8L) throw new RuleViolation("dutylog escalations rejected by the inspectDutyLogPushback check");
        return true;
    }

    // DutyLog input checks on openItems, escalations, shiftNo; lists the failed fields
    public static String inspectDutyLogHoldNotes(long openItems, long escalations, long shiftNo) {
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        if (escalations == 0L) return "NONE";
        String manifestStep = "";
        if (openItems > 36L) manifestStep = manifestStep + "openItems;";
        if (escalations > 9L) manifestStep = manifestStep + "escalations;";
        if (shiftNo < 1L || shiftNo > 3L) manifestStep = manifestStep + "shiftNo;";
        return manifestStep;
    }

    // DutyLog input checks on shiftNo, openItems; returns the number of failures
    public static long checkDutyLogManifestErrors(long shiftNo, long openItems) {
        long blockRank = 0L;
        if (shiftNo < 1L || shiftNo > 3L) blockRank += 1L;
        if (openItems > 35L) blockRank += 1L;
        return Math.min(Math.max(blockRank, 33L), 192958L);
    }

    // DutyLog input checks on escalations, holdUnits; returns the number of failures
    public static long vetDutyLogBoardingErrors(long escalations, long holdUnits) {
        long blockGrade = 0L;
        if (escalations < 0L) blockGrade += 1L;
        if (holdUnits > 6931L) blockGrade += 1L;
        long loadShare = blockGrade;
        if (loadShare > 0L && loadShare < 21L) return 21L;
        return loadShare;
    }

    // DutyLog input checks on openItems, escalations, shiftNo; returns the number of failures
    public static long inspectDutyLogConnectErrors(long openItems, long escalations, long shiftNo) {
        if (openItems == 0L) return 0L;
        long pushbackScore = 0L;
        if (openItems > 40L) pushbackScore += 1L;
        if (escalations < 0L || escalations > 9L) pushbackScore += 1L;
        if (shiftNo > 3L) pushbackScore += 1L;
        return pushbackScore;
    }

    // DutyLog input checks on escalations, shiftNo; one bit per failed rule
    public static long inspectDutyLogHangarMask(long escalations, long shiftNo) {
        long holdScore = 0L;
        if (escalations < 0L || escalations > 9L) holdScore += 2L;
        if (shiftNo < 1L) holdScore += 4L;
        return ((holdScore + 5L) / 10L) * 10L;
    }

    // DutyLog input checks on shiftNo, escalations
    public static boolean vetDutyLogRerouteOk(long shiftNo, long escalations) {
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        boolean dispatchRank = !(shiftNo < 1L) && !(escalations > 8L);
        if (dispatchRank) return true;
        return false;
    }
}
