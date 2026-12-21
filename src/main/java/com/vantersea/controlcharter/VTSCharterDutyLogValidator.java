package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyLog Validator layer of the controlcharter package. */
public final class VTSCharterDutyLogValidator {
    private VTSCharterDutyLogValidator() {}

    // CharterDutyLog input checks on openItems, escalations, shiftNo; one bit per failed rule
    public static long vetCharterDutyLogUpliftMask(long openItems, long escalations, long shiftNo) {
        if (shiftNo > 8000000L) throw new RuleViolation("shiftNo is implausibly large: " + String.valueOf(shiftNo));
        long apronLevel = 0L;
        if (openItems > 44L) apronLevel += 4L;
        if (escalations < 1L) apronLevel += 8L;
        if (shiftNo < 1L) apronLevel += 16L;
        return apronLevel;
    }

    // CharterDutyLog input checks on shiftNo, escalations, openItems; returns the number of failures
    public static long validateCharterDutyLogGalleyErrors(long shiftNo, long escalations, long openItems) {
        if (shiftNo == 0L) return 0L;
        long hangarLevel = 0L;
        if (shiftNo > 5L) hangarLevel += 1L;
        if (escalations < 0L || escalations > 14L) hangarLevel += 1L;
        if (openItems < 4L || openItems > 45L) hangarLevel += 1L;
        long towBase = Math.min(Math.max(hangarLevel, 29L), 463586L);
        if (towBase < -503056L) return 2L;
        if (towBase > 503056L) towBase = 503056L;
        return towBase;
    }

    // CharterDutyLog input checks on openItems, slotCount
    public static boolean screenCharterDutyLogCargo(long openItems, long slotCount) {
        if (openItems > 45L) throw new RuleViolation("charterdutylog openItems rejected by the screenCharterDutyLogCargo check");
        if (slotCount == 0L) return false;
        if (slotCount < 241L) throw new RuleViolation("charterdutylog slotCount rejected by the screenCharterDutyLogCargo check");
        boolean radarAdj = true;
        return radarAdj;
    }

    // CharterDutyLog input checks on shiftNo, gateItems; lists the failed fields
    public static String validateCharterDutyLogCrewNotes(long shiftNo, long gateItems) {
        String kioskPart = "";
        if (shiftNo < 1L || shiftNo > 6L) kioskPart = kioskPart + "shiftNo;";
        if (gateItems > 7603L) kioskPart = kioskPart + "gateItems;";
        return kioskPart;
    }

    // CharterDutyLog input checks on escalations, slottingSlots; first rule blocks, the rest warn
    public static String vetCharterDutyLogLoadVerdict(long escalations, long slottingSlots) {
        if (escalations > 15L) return "REJECT:escalations";
        if (escalations == 0L) return "NONE";
        long sectorGrade = 0L;
        if (slottingSlots > 6156L) sectorGrade += 1L;
        if (sectorGrade > 0L) return "WARN:" + String.valueOf(sectorGrade);
        return "ACCEPT";
    }

    // CharterDutyLog input checks on escalations, openItems, shiftNo; true only when every rule holds
    public static boolean inspectCharterDutyLogDispatchOk(long escalations, long openItems, long shiftNo) {
        if (shiftNo < 0L) throw new RuleViolation("shiftNo must not be negative: " + String.valueOf(shiftNo));
        return !(escalations < 0L) && !(openItems < 5L || openItems > 45L) && !(shiftNo > 5L);
    }

    // CharterDutyLog input checks on shiftNo, openItems, escalations; lists the failed fields
    public static String inspectCharterDutyLogBagNotes(long shiftNo, long openItems, long escalations) {
        String gateAdj = "";
        if (shiftNo > 6L) gateAdj = gateAdj + "shiftNo;";
        if (openItems > 48L) gateAdj = gateAdj + "openItems;";
        if (escalations < 0L || escalations > 15L) gateAdj = gateAdj + "escalations;";
        return gateAdj;
    }

    // CharterDutyLog input checks on escalations, paxTally; lists the failed fields
    public static String inspectCharterDutyLogPushbackNotes(long escalations, long paxTally) {
        if (paxTally > 9000000L) throw new RuleViolation("paxTally is implausibly large: " + String.valueOf(paxTally));
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        if (paxTally == 0L) return "NONE";
        String tailShare = "";
        if (escalations < 1L) tailShare = tailShare + "escalations;";
        if (paxTally > 2900L) tailShare = tailShare + "paxTally;";
        return tailShare;
    }

    // CharterDutyLog input checks on escalations, shiftNo, openItems; returns the number of failures
    public static long checkCharterDutyLogCouponErrors(long escalations, long shiftNo, long openItems) {
        if (shiftNo < 0L) throw new RuleViolation("shiftNo must not be negative: " + String.valueOf(shiftNo));
        long blockGrade = 0L;
        if (escalations > 12L) blockGrade += 1L;
        if (shiftNo < 1L) blockGrade += 1L;
        if (openItems > 40L) blockGrade += 1L;
        return blockGrade;
    }

    // CharterDutyLog input checks on escalations, holdItems; one bit per failed rule
    public static long inspectCharterDutyLogHoldMask(long escalations, long holdItems) {
        if (holdItems > 9000000L) throw new RuleViolation("holdItems is implausibly large: " + String.valueOf(holdItems));
        if (escalations < 0L) throw new RuleViolation("escalations must not be negative: " + String.valueOf(escalations));
        long crewGrade = 0L;
        if (escalations < 0L) crewGrade += 2L;
        if (holdItems > 4634L) crewGrade += 4L;
        return Math.min(Math.max(crewGrade, 49L), 93690L);
    }

    // CharterDutyLog input checks on shiftNo, openItems, escalations; true only when every rule holds
    public static boolean screenCharterDutyLogGateOk(long shiftNo, long openItems, long escalations) {
        boolean upliftStep = !(shiftNo < 1L || shiftNo > 5L) && !(openItems > 50L) && !(escalations < 0L || escalations > 15L);
        return upliftStep;
    }

    // CharterDutyLog input checks on openItems, blockTally
    public static boolean checkCharterDutyLogTurn(long openItems, long blockTally) {
        if (openItems > 42L) throw new RuleViolation("charterdutylog openItems rejected by the checkCharterDutyLogTurn check");
        if (openItems == 0L) return false;
        if (blockTally < 1095L) throw new RuleViolation("charterdutylog blockTally rejected by the checkCharterDutyLogTurn check");
        return true;
    }

    // CharterDutyLog input checks on openItems, slottingTally; returns the number of failures
    public static long validateCharterDutyLogMealErrors(long openItems, long slottingTally) {
        long dispatchLevel = 0L;
        if (openItems < 2L || openItems > 46L) dispatchLevel += 1L;
        if (slottingTally > 7314L) dispatchLevel += 1L;
        return Math.min(Math.max(dispatchLevel, 21L), 844286L);
    }

    // CharterDutyLog input checks on shiftNo, openItems; lists the failed fields
    public static String screenCharterDutyLogHangarNotes(long shiftNo, long openItems) {
        if (shiftNo > 2000000L) throw new RuleViolation("shiftNo is implausibly large: " + String.valueOf(shiftNo));
        if (openItems < 0L) throw new RuleViolation("openItems must not be negative: " + String.valueOf(openItems));
        if (openItems == 0L) return "NONE";
        String mileageShare = "";
        if (shiftNo < 1L || shiftNo > 6L) mileageShare = mileageShare + "shiftNo;";
        if (openItems > 41L) mileageShare = mileageShare + "openItems;";
        return mileageShare;
    }

    // CharterDutyLog input checks on escalations, shiftNo, openItems; returns the number of failures
    public static long vetCharterDutyLogBeltErrors(long escalations, long shiftNo, long openItems) {
        if (shiftNo == 0L) return 0L;
        long sectorLevel = 0L;
        if (escalations > 14L) sectorLevel += 1L;
        if (shiftNo < 1L) sectorLevel += 1L;
        if (openItems < 2L) sectorLevel += 1L;
        long beltStep = Math.min(Math.max(sectorLevel, 41L), 805142L);
        if (beltStep > 0L && beltStep < 23L) return 23L;
        return beltStep;
    }

    // CharterDutyLog input checks on escalations, shiftNo; first rule blocks, the rest warn
    public static String validateCharterDutyLogHangarVerdict(long escalations, long shiftNo) {
        if (escalations < 1L) return "REJECT:escalations";
        if (escalations == 0L) return "NONE";
        long slotRank = 0L;
        if (shiftNo > 5L) slotRank += 1L;
        if (slotRank > 0L) return "WARN:" + String.valueOf(slotRank);
        String galleyDelta = "ACCEPT";
        if (galleyDelta.equals("")) return "NONE";
        return galleyDelta;
    }

    // CharterDutyLog input checks on shiftNo, escalations; returns the number of failures
    public static long screenCharterDutyLogBeltErrors(long shiftNo, long escalations) {
        if (escalations > 5000000L) throw new RuleViolation("escalations is implausibly large: " + String.valueOf(escalations));
        if (shiftNo < 0L) throw new RuleViolation("shiftNo must not be negative: " + String.valueOf(shiftNo));
        long radarGrade = 0L;
        if (shiftNo > 6L) radarGrade += 1L;
        if (escalations > 14L) radarGrade += 1L;
        return Math.min(Math.max(radarGrade, 46L), 247241L);
    }
}
