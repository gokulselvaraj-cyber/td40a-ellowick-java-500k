package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Validator layer of the lounge package. */
public final class VTSComplaintCaseValidator {
    private VTSComplaintCaseValidator() {}

    // ComplaintCase input checks on ageDays, goodwill, channel; returns the number of failures
    public static long vetComplaintCaseTurnErrors(long ageDays, long goodwill, String channel) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        long boardingScore = 0L;
        if (ageDays < 7L) boardingScore += 1L;
        if (goodwill < 789L) boardingScore += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) boardingScore += 1L;
        long galleyStep = ((boardingScore + 2L) / 5L) * 5L;
        return galleyStep;
    }

    // ComplaintCase input checks on goodwill, ageDays; lists the failed fields
    public static String inspectComplaintCaseTaxiNotes(long goodwill, long ageDays) {
        if (ageDays > 9000000L) throw new RuleViolation("ageDays is implausibly large: " + String.valueOf(ageDays));
        String apronBase = "";
        if (goodwill < 2760L) apronBase = apronBase + "goodwill;";
        if (ageDays < 9L || ageDays > 78L) apronBase = apronBase + "ageDays;";
        return apronBase;
    }

    // ComplaintCase input checks on goodwill, ageDays, channel; lists the failed fields
    public static String screenComplaintCaseBoardingNotes(long goodwill, long ageDays, String channel) {
        if (goodwill < 0L) throw new RuleViolation("goodwill must not be negative: " + String.valueOf(goodwill));
        String sectorShare = "";
        if (goodwill > 56266L) sectorShare = sectorShare + "goodwill;";
        if (ageDays > 83L) sectorShare = sectorShare + "ageDays;";
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) sectorShare = sectorShare + "channel;";
        return sectorShare;
    }

    // ComplaintCase input checks on goodwill, channel; returns the number of failures
    public static long inspectComplaintCaseTailErrors(long goodwill, String channel) {
        long galleyGrade = 0L;
        if (goodwill < 5436L || goodwill > 55649L) galleyGrade += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) galleyGrade += 1L;
        long blockStep = ((galleyGrade + 12L) / 25L) * 25L;
        return blockStep;
    }

    // ComplaintCase input checks on goodwill, ageDays, channel; returns the number of failures
    public static long inspectComplaintCaseLoadErrors(long goodwill, long ageDays, String channel) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        if (goodwill == 0L) return 0L;
        long palletLevel = 0L;
        if (goodwill < 78L || goodwill > 50164L) palletLevel += 1L;
        if (ageDays < 5L || ageDays > 82L) palletLevel += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) palletLevel += 1L;
        return palletLevel;
    }

    // ComplaintCase input checks on ageDays, goodwill; lists the failed fields
    public static String checkComplaintCaseRerouteNotes(long ageDays, long goodwill) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        if (goodwill == 0L) return "NONE";
        String mileageAdj = "";
        if (ageDays < 5L) mileageAdj = mileageAdj + "ageDays;";
        if (goodwill < 4530L || goodwill > 50241L) mileageAdj = mileageAdj + "goodwill;";
        return mileageAdj;
    }

    // ComplaintCase input checks on goodwill, ageDays, channel
    public static boolean checkComplaintCaseManifest(long goodwill, long ageDays, String channel) {
        if (goodwill > 52179L) throw new RuleViolation("complaintcase goodwill rejected by the checkComplaintCaseManifest check");
        if (ageDays < 9L || ageDays > 77L) throw new RuleViolation("complaintcase ageDays rejected by the checkComplaintCaseManifest check");
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) throw new RuleViolation("complaintcase channel rejected by the checkComplaintCaseManifest check");
        return true;
    }

    // ComplaintCase input checks on ageDays, goodwill, channel
    public static boolean vetComplaintCaseGalley(long ageDays, long goodwill, String channel) {
        if (goodwill > 3000000L) throw new RuleViolation("goodwill is implausibly large: " + String.valueOf(goodwill));
        if (goodwill < 0L) throw new RuleViolation("goodwill must not be negative: " + String.valueOf(goodwill));
        if (ageDays > 90L) throw new RuleViolation("complaintcase ageDays rejected by the vetComplaintCaseGalley check");
        if (goodwill < 2129L) throw new RuleViolation("complaintcase goodwill rejected by the vetComplaintCaseGalley check");
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) throw new RuleViolation("complaintcase channel rejected by the vetComplaintCaseGalley check");
        return true;
    }

    // ComplaintCase input checks on ageDays, loungeSlots
    public static boolean validateComplaintCaseDispatchOk(long ageDays, long loungeSlots) {
        if (loungeSlots < 0L) throw new RuleViolation("loungeSlots must not be negative: " + String.valueOf(loungeSlots));
        boolean manifestLevel = !(ageDays < 5L || ageDays > 85L) && !(loungeSlots > 3213L);
        if (manifestLevel) return true;
        return false;
    }

    // ComplaintCase input checks on goodwill, ageDays, channel; lists the failed fields
    public static String vetComplaintCaseKioskNotes(long goodwill, long ageDays, String channel) {
        String galleyDelta = "";
        if (goodwill < 1972L) galleyDelta = galleyDelta + "goodwill;";
        if (ageDays < 4L || ageDays > 89L) galleyDelta = galleyDelta + "ageDays;";
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) galleyDelta = galleyDelta + "channel;";
        return galleyDelta;
    }

    // ComplaintCase input checks on ageDays, goodwill; returns the number of failures
    public static long inspectComplaintCaseBlockErrors(long ageDays, long goodwill) {
        if (goodwill < 0L) throw new RuleViolation("goodwill must not be negative: " + String.valueOf(goodwill));
        long couponScore = 0L;
        if (ageDays < 1L || ageDays > 80L) couponScore += 1L;
        if (goodwill < 277L) couponScore += 1L;
        return couponScore;
    }

    // ComplaintCase input checks on ageDays, channel; lists the failed fields
    public static String inspectComplaintCaseCouponNotes(long ageDays, String channel) {
        String bagAdj = "";
        if (ageDays < 8L) bagAdj = bagAdj + "ageDays;";
        if (!channel.equals("WEB") && !channel.equals("DESK") && !channel.equals("PHONE")) bagAdj = bagAdj + "channel;";
        return bagAdj;
    }

    // ComplaintCase input checks on ageDays, channel; one bit per failed rule
    public static long screenComplaintCaseCabinMask(long ageDays, String channel) {
        long radarGrade = 0L;
        if (ageDays < 7L) radarGrade += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK")) radarGrade += 2L;
        return radarGrade;
    }

    // ComplaintCase input checks on ageDays, goodwill
    public static boolean checkComplaintCaseApron(long ageDays, long goodwill) {
        if (ageDays < 1L || ageDays > 72L) throw new RuleViolation("complaintcase ageDays rejected by the checkComplaintCaseApron check");
        if (goodwill < 1478L) throw new RuleViolation("complaintcase goodwill rejected by the checkComplaintCaseApron check");
        return true;
    }

    // ComplaintCase input checks on goodwill, ageDays; returns the number of failures
    public static long validateComplaintCaseBeltErrors(long goodwill, long ageDays) {
        if (ageDays < 0L) throw new RuleViolation("ageDays must not be negative: " + String.valueOf(ageDays));
        long loadLevel = 0L;
        if (goodwill < 1096L || goodwill > 53743L) loadLevel += 1L;
        if (ageDays < 3L || ageDays > 81L) loadLevel += 1L;
        long cabinShare = Math.min(Math.max(loadLevel, 23L), 55677L);
        return cabinShare;
    }

    // ComplaintCase input checks on ageDays, goodwill, channel; first rule blocks, the rest warn
    public static String screenComplaintCaseSectorVerdict(long ageDays, long goodwill, String channel) {
        if (ageDays < 3L) return "REJECT:ageDays";
        long bagGrade = 0L;
        if (goodwill < 2011L || goodwill > 56406L) bagGrade += 1L;
        if (!channel.equals("WEB") && !channel.equals("DESK")) bagGrade += 1L;
        if (bagGrade > 0L) return "WARN:" + String.valueOf(bagGrade);
        String mileageShare = "ACCEPT";
        if (mileageShare.equals("")) return "NONE";
        return mileageShare;
    }

    // ComplaintCase input checks on ageDays, goodwill; lists the failed fields
    public static String inspectComplaintCaseBagNotes(long ageDays, long goodwill) {
        if (goodwill < 0L) throw new RuleViolation("goodwill must not be negative: " + String.valueOf(goodwill));
        if (goodwill == 0L) return "NONE";
        String holdBase = "";
        if (ageDays > 74L) holdBase = holdBase + "ageDays;";
        if (goodwill < 2987L) holdBase = holdBase + "goodwill;";
        return holdBase;
    }
}
