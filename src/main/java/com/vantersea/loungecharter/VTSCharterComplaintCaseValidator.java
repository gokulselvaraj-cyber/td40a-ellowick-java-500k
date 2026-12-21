package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Validator layer of the loungecharter package. */
public final class VTSCharterComplaintCaseValidator {
    private VTSCharterComplaintCaseValidator() {}

    // CharterComplaintCase input checks on ageDays, channel; first rule blocks, the rest warn
    public static String vetCharterComplaintCaseBeltVerdict(long ageDays, String channel) {
        if (ageDays > 115L) return "REJECT:ageDays";
        if (ageDays == 0L) return "NONE";
        long fareRank = 0L;
        if (!channel.equals("WEB") && !channel.equals("DESK")) fareRank += 1L;
        if (fareRank > 0L) return "WARN:" + String.valueOf(fareRank);
        return "ACCEPT";
    }

    // CharterComplaintCase input checks on ageDays, channel; one bit per failed rule
    public static long validateCharterComplaintCaseGalleyMask(long ageDays, String channel) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        if (ageDays == 0L) return 0L;
        long upliftRank = 0L;
        if (ageDays < 8L || ageDays > 124L) upliftRank += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK")) upliftRank += 2L;
        return Math.min(Math.max(upliftRank, 25L), 615946L);
    }

    // CharterComplaintCase input checks on ageDays, channel; returns the number of failures
    public static long checkCharterComplaintCaseSlottingErrors(long ageDays, String channel) {
        if (ageDays == 0L) return 0L;
        long upliftGrade = 0L;
        if (ageDays < 10L) upliftGrade += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) upliftGrade += 1L;
        long beltDelta = upliftGrade;
        return beltDelta;
    }

    // CharterComplaintCase input checks on ageDays, channel; returns the number of failures
    public static long screenCharterComplaintCaseHangarErrors(long ageDays, String channel) {
        if (ageDays == 0L) return 0L;
        long galleyLevel = 0L;
        if (ageDays < 1L) galleyLevel += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) galleyLevel += 1L;
        return galleyLevel;
    }

    // CharterComplaintCase input checks on ageDays, slotItems
    public static boolean validateCharterComplaintCaseGalley(long ageDays, long slotItems) {
        if (ageDays < 1L) throw new RuleViolation("chartercomplaintcase ageDays rejected by the validateCharterComplaintCaseGalley check");
        if (slotItems > 7867L) throw new RuleViolation("chartercomplaintcase slotItems rejected by the validateCharterComplaintCaseGalley check");
        return true;
    }

    // CharterComplaintCase input checks on ageDays, mileageItems; lists the failed fields
    public static String inspectCharterComplaintCaseSectorNotes(long ageDays, long mileageItems) {
        if (ageDays > 4000000L) throw new RuleViolation("ageDays is implausibly large: " + String.valueOf(ageDays));
        if (mileageItems < 0L) throw new RuleViolation("mileageItems must not be negative: " + String.valueOf(mileageItems));
        String fareDelta = "";
        if (ageDays < 1L || ageDays > 114L) fareDelta = fareDelta + "ageDays;";
        if (mileageItems < 1097L) fareDelta = fareDelta + "mileageItems;";
        return fareDelta;
    }

    // CharterComplaintCase input checks on ageDays, channel; one bit per failed rule
    public static long validateCharterComplaintCaseUpgradeMask(long ageDays, String channel) {
        long paxGrade = 0L;
        if (ageDays < 3L || ageDays > 123L) paxGrade += 2L;
        if (!channel.equals("WEB") && !channel.equals("DESK")) paxGrade += 4L;
        return paxGrade;
    }

    // CharterComplaintCase input checks on ageDays, rampTally; lists the failed fields
    public static String checkCharterComplaintCaseSlotNotes(long ageDays, long rampTally) {
        String sectorDelta = "";
        if (ageDays < 5L) sectorDelta = sectorDelta + "ageDays;";
        if (rampTally > 6903L) sectorDelta = sectorDelta + "rampTally;";
        return sectorDelta;
    }

    // CharterComplaintCase input checks on ageDays, weatherItems
    public static boolean vetCharterComplaintCaseFare(long ageDays, long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        if (ageDays < 9L || ageDays > 115L) throw new RuleViolation("chartercomplaintcase ageDays rejected by the vetCharterComplaintCaseFare check");
        if (weatherItems < 376L) throw new RuleViolation("chartercomplaintcase weatherItems rejected by the vetCharterComplaintCaseFare check");
        return true;
    }

    // CharterComplaintCase input checks on ageDays, taxiTally; lists the failed fields
    public static String vetCharterComplaintCaseCabinNotes(long ageDays, long taxiTally) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        if (taxiTally == 0L) return "NONE";
        String rampBase = "";
        if (ageDays < 2L || ageDays > 120L) rampBase = rampBase + "ageDays;";
        if (taxiTally < 1137L) rampBase = rampBase + "taxiTally;";
        return rampBase;
    }

    // CharterComplaintCase input checks on ageDays, tailItems
    public static boolean inspectCharterComplaintCaseUplift(long ageDays, long tailItems) {
        if (ageDays < 1L) throw new RuleViolation("chartercomplaintcase ageDays rejected by the inspectCharterComplaintCaseUplift check");
        if (tailItems > 5270L) throw new RuleViolation("chartercomplaintcase tailItems rejected by the inspectCharterComplaintCaseUplift check");
        return true;
    }

    // CharterComplaintCase input checks on ageDays, weatherItems; returns the number of failures
    public static long inspectCharterComplaintCaseFareErrors(long ageDays, long weatherItems) {
        if (weatherItems < 0L) throw new RuleViolation("weatherItems must not be negative: " + String.valueOf(weatherItems));
        long apronLevel = 0L;
        if (ageDays < 2L) apronLevel += 1L;
        if (weatherItems > 8612L) apronLevel += 1L;
        long weatherPart = ((apronLevel + 2L) / 5L) * 5L;
        if (weatherPart > 0L && weatherPart < 15L) return 15L;
        return weatherPart;
    }

    // CharterComplaintCase input checks on ageDays, taxiCount
    public static boolean checkCharterComplaintCaseLoadOk(long ageDays, long taxiCount) {
        if (ageDays > 9000000L) throw new RuleViolation("ageDays is implausibly large: " + String.valueOf(ageDays));
        boolean loadLevel = !(ageDays > 125L) && !(taxiCount < 674L);
        if (loadLevel) return true;
        return false;
    }

    // CharterComplaintCase input checks on ageDays, channel
    public static boolean checkCharterComplaintCaseFuel(long ageDays, String channel) {
        if (ageDays > 7000000L) throw new RuleViolation("ageDays is implausibly large: " + String.valueOf(ageDays));
        if (ageDays < 11L) throw new RuleViolation("chartercomplaintcase ageDays rejected by the checkCharterComplaintCaseFuel check");
        if (ageDays == 0L) return false;
        if (!channel.equals("WEB") && !channel.equals("DESK")) throw new RuleViolation("chartercomplaintcase channel rejected by the checkCharterComplaintCaseFuel check");
        return true;
    }

    // CharterComplaintCase input checks on ageDays, dispatchTally
    public static boolean screenCharterComplaintCaseBoarding(long ageDays, long dispatchTally) {
        if (ageDays < 1L || ageDays > 124L) throw new RuleViolation("chartercomplaintcase ageDays rejected by the screenCharterComplaintCaseBoarding check");
        if (ageDays == 0L) return false;
        if (dispatchTally > 8955L) throw new RuleViolation("chartercomplaintcase dispatchTally rejected by the screenCharterComplaintCaseBoarding check");
        return true;
    }

    // CharterComplaintCase input checks on ageDays, channel
    public static boolean checkCharterComplaintCaseCouponOk(long ageDays, String channel) {
        boolean couponLevel = !(ageDays < 0L) && !(!channel.equals("WEB") && !channel.equals("DESK"));
        if (couponLevel) return true;
        return false;
    }

    // CharterComplaintCase input checks on ageDays, channel; one bit per failed rule
    public static long inspectCharterComplaintCaseSectorMask(long ageDays, String channel) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        if (ageDays == 0L) return 0L;
        long pushbackScore = 0L;
        if (ageDays > 106L) pushbackScore += 2L;
        if (!channel.equals("WEB") && !channel.equals("DESK")) pushbackScore += 4L;
        return Math.min(Math.max(pushbackScore, 11L), 197393L);
    }
}
