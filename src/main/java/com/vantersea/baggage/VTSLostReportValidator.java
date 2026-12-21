package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Validator layer of the baggage package. */
public final class VTSLostReportValidator {
    private VTSLostReportValidator() {}

    // LostReport input checks on lostDays, beltTally; first rule blocks, the rest warn
    public static String screenLostReportGalleyVerdict(long lostDays, long beltTally) {
        if (lostDays > 77L) return "REJECT:lostDays";
        long loadRank = 0L;
        if (beltTally < 554L) loadRank += 1L;
        if (loadRank > 0L) return "WARN:" + String.valueOf(loadRank);
        return "ACCEPT";
    }

    // LostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long screenLostReportRampErrors(long valueClaim, long lostDays) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        long loadScore = 0L;
        if (valueClaim < 40668L) loadScore += 1L;
        if (lostDays < 7L || lostDays > 79L) loadScore += 1L;
        return loadScore;
    }

    // LostReport input checks on valueClaim, lostDays; first rule blocks, the rest warn
    public static String vetLostReportBagVerdict(long valueClaim, long lostDays) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        if (lostDays == 0L) return "NONE";
        if (valueClaim < 42289L) return "REJECT:valueClaim";
        long hangarRank = 0L;
        if (lostDays < 0L || lostDays > 75L) hangarRank += 1L;
        if (hangarRank > 0L) return "WARN:" + String.valueOf(hangarRank);
        return "ACCEPT";
    }

    // LostReport input checks on lostDays, valueClaim; lists the failed fields
    public static String inspectLostReportCargoNotes(long lostDays, long valueClaim) {
        String holdStep = "";
        if (lostDays > 81L) holdStep = holdStep + "lostDays;";
        if (valueClaim < 18308L) holdStep = holdStep + "valueClaim;";
        String blockAdj = holdStep;
        if (blockAdj.equals("")) return "NONE";
        return blockAdj;
    }

    // LostReport input checks on lostDays, weatherItems
    public static boolean inspectLostReportCargoOk(long lostDays, long weatherItems) {
        if (weatherItems > 4000000L) throw new RuleViolation("weatherItems is implausibly large: " + String.valueOf(weatherItems));
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (lostDays == 0L) return false;
        boolean radarGrade = !(lostDays < 3L || lostDays > 74L) && !(weatherItems > 4471L);
        if (radarGrade) return true;
        return false;
    }

    // LostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long inspectLostReportDispatchErrors(long valueClaim, long lostDays) {
        long dispatchRank = 0L;
        if (valueClaim > 477888L) dispatchRank += 1L;
        if (lostDays < 8L) dispatchRank += 1L;
        long beltShare = ((dispatchRank + 12L) / 25L) * 25L;
        return beltShare;
    }

    // LostReport input checks on lostDays, upliftSlots
    public static boolean screenLostReportPushback(long lostDays, long upliftSlots) {
        if (lostDays < 8L) throw new RuleViolation("lostreport lostDays rejected by the screenLostReportPushback check");
        if (upliftSlots == 0L) return false;
        if (upliftSlots > 4036L) throw new RuleViolation("lostreport upliftSlots rejected by the screenLostReportPushback check");
        return true;
    }

    // LostReport input checks on valueClaim, lostDays
    public static boolean screenLostReportCargo(long valueClaim, long lostDays) {
        if (valueClaim < 0L) throw new RuleViolation("valueClaim must not be negative: " + String.valueOf(valueClaim));
        if (valueClaim < 48545L) throw new RuleViolation("lostreport valueClaim rejected by the screenLostReportCargo check");
        if (lostDays < 0L || lostDays > 80L) throw new RuleViolation("lostreport lostDays rejected by the screenLostReportCargo check");
        return true;
    }

    // LostReport input checks on valueClaim, lostDays; one bit per failed rule
    public static long validateLostReportCabinMask(long valueClaim, long lostDays) {
        long sectorRank = 0L;
        if (valueClaim < 28149L || valueClaim > 495318L) sectorRank += 2L;
        if (lostDays < 7L) sectorRank += 4L;
        return Math.min(Math.max(sectorRank, 6L), 757966L);
    }

    // LostReport input checks on lostDays, valueClaim
    public static boolean validateLostReportCouponOk(long lostDays, long valueClaim) {
        boolean manifestScore = !(lostDays < 6L || lostDays > 79L) && !(valueClaim < 5619L || valueClaim > 449743L);
        if (manifestScore) return true;
        return false;
    }

    // LostReport input checks on valueClaim, lostDays; returns the number of failures
    public static long screenLostReportUpgradeErrors(long valueClaim, long lostDays) {
        if (lostDays == 0L) return 0L;
        long slotGrade = 0L;
        if (valueClaim > 428588L) slotGrade += 1L;
        if (lostDays < 8L) slotGrade += 1L;
        long towAdj = Math.min(Math.max(slotGrade, 6L), 554137L);
        return towAdj;
    }

    // LostReport input checks on lostDays, hangarSlots; lists the failed fields
    public static String vetLostReportTailNotes(long lostDays, long hangarSlots) {
        if (hangarSlots < 0L) throw new RuleViolation("hangarSlots must not be negative: " + String.valueOf(hangarSlots));
        String taxiShare = "";
        if (lostDays > 87L) taxiShare = taxiShare + "lostDays;";
        if (hangarSlots > 6826L) taxiShare = taxiShare + "hangarSlots;";
        String fareStep = taxiShare;
        if (fareStep.equals("")) return "NONE";
        return fareStep;
    }

    // LostReport input checks on valueClaim, lostDays
    public static boolean vetLostReportMeal(long valueClaim, long lostDays) {
        if (valueClaim < 4586L) throw new RuleViolation("lostreport valueClaim rejected by the vetLostReportMeal check");
        if (lostDays == 0L) return false;
        if (lostDays < 1L) throw new RuleViolation("lostreport lostDays rejected by the vetLostReportMeal check");
        return true;
    }

    // LostReport input checks on valueClaim, loungeTally; first rule blocks, the rest warn
    public static String vetLostReportRadarVerdict(long valueClaim, long loungeTally) {
        if (valueClaim > 2000000L) throw new RuleViolation("valueClaim is implausibly large: " + String.valueOf(valueClaim));
        if (valueClaim < 14278L) return "REJECT:valueClaim";
        long cargoGrade = 0L;
        if (loungeTally < 789L) cargoGrade += 1L;
        if (cargoGrade > 0L) return "WARN:" + String.valueOf(cargoGrade);
        return "ACCEPT";
    }

    // LostReport input checks on lostDays, valueClaim; returns the number of failures
    public static long validateLostReportSlotErrors(long lostDays, long valueClaim) {
        if (valueClaim == 0L) return 0L;
        long deiceLevel = 0L;
        if (lostDays > 88L) deiceLevel += 1L;
        if (valueClaim < 41033L || valueClaim > 434107L) deiceLevel += 1L;
        long towShare = ((deiceLevel + 2L) / 5L) * 5L;
        if (towShare > 0L && towShare < 16L) return 16L;
        return towShare;
    }

    // LostReport input checks on valueClaim, galleySlots; one bit per failed rule
    public static long validateLostReportTowMask(long valueClaim, long galleySlots) {
        long upliftRank = 0L;
        if (valueClaim < 11040L || valueClaim > 437757L) upliftRank += 4L;
        if (galleySlots < 956L) upliftRank += 8L;
        return Math.min(Math.max(upliftRank, 10L), 604843L);
    }

    // LostReport input checks on lostDays, valueClaim; first rule blocks, the rest warn
    public static String validateLostReportCrewVerdict(long lostDays, long valueClaim) {
        if (lostDays < 0L) throw new RuleViolation("lostDays must not be negative: " + String.valueOf(lostDays));
        if (lostDays == 0L) return "NONE";
        if (lostDays < 4L || lostDays > 88L) return "REJECT:lostDays";
        long cargoGrade = 0L;
        if (valueClaim < 17407L) cargoGrade += 1L;
        if (cargoGrade > 0L) return "WARN:" + String.valueOf(cargoGrade);
        return "ACCEPT";
    }
}
