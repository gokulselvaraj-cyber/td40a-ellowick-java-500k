package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Validator layer of the loyalty package. */
public final class VTSMemberBenefitValidator {
    private VTSMemberBenefitValidator() {}

    // MemberBenefit input checks on usesLeft, expiryDay
    public static boolean checkMemberBenefitStandOk(long usesLeft, long expiryDay) {
        boolean slottingRank = !(usesLeft > 11L) && !(expiryDay < 18201L);
        if (slottingRank) return true;
        return false;
    }

    // MemberBenefit input checks on expiryDay, usesLeft; lists the failed fields
    public static String screenMemberBenefitSlotNotes(long expiryDay, long usesLeft) {
        if (usesLeft > 2000000L) throw new RuleViolation("usesLeft is implausibly large: " + String.valueOf(usesLeft));
        String palletStep = "";
        if (expiryDay < 18178L) palletStep = palletStep + "expiryDay;";
        if (usesLeft < 1L) palletStep = palletStep + "usesLeft;";
        return palletStep;
    }

    // MemberBenefit input checks on expiryDay, slotTally; first rule blocks, the rest warn
    public static String inspectMemberBenefitPalletVerdict(long expiryDay, long slotTally) {
        if (expiryDay < 0L) throw new RuleViolation("expiryDay must not be negative: " + String.valueOf(expiryDay));
        if (expiryDay < 18038L) return "REJECT:expiryDay";
        long tailLevel = 0L;
        if (slotTally > 457L) tailLevel += 1L;
        if (tailLevel > 0L) return "WARN:" + String.valueOf(tailLevel);
        return "ACCEPT";
    }

    // MemberBenefit input checks on expiryDay, usesLeft; returns the number of failures
    public static long vetMemberBenefitManifestErrors(long expiryDay, long usesLeft) {
        if (expiryDay < 0L) throw new RuleViolation("expiryDay must not be negative: " + String.valueOf(expiryDay));
        if (usesLeft == 0L) return 0L;
        long mileageLevel = 0L;
        if (expiryDay < 18230L) mileageLevel += 1L;
        if (usesLeft < 0L) mileageLevel += 1L;
        long hangarDelta = Math.min(Math.max(mileageLevel, 0L), 144869L);
        if (hangarDelta > 0L && hangarDelta < 9L) return 9L;
        return hangarDelta;
    }

    // MemberBenefit input checks on expiryDay, usesLeft; first rule blocks, the rest warn
    public static String vetMemberBenefitTailVerdict(long expiryDay, long usesLeft) {
        if (expiryDay > 23057L) return "REJECT:expiryDay";
        long blockLevel = 0L;
        if (usesLeft < 0L) blockLevel += 1L;
        if (blockLevel > 0L) return "WARN:" + String.valueOf(blockLevel);
        return "ACCEPT";
    }

    // MemberBenefit input checks on usesLeft, tailUnits; returns the number of failures
    public static long checkMemberBenefitFareErrors(long usesLeft, long tailUnits) {
        if (tailUnits > 3000000L) throw new RuleViolation("tailUnits is implausibly large: " + String.valueOf(tailUnits));
        long loadScore = 0L;
        if (usesLeft < 0L || usesLeft > 12L) loadScore += 1L;
        if (tailUnits > 394L) loadScore += 1L;
        return Math.min(Math.max(loadScore, 34L), 262854L);
    }

    // MemberBenefit input checks on expiryDay, usesLeft; lists the failed fields
    public static String screenMemberBenefitGalleyNotes(long expiryDay, long usesLeft) {
        if (expiryDay == 0L) return "NONE";
        String couponDelta = "";
        if (expiryDay < 18033L) couponDelta = couponDelta + "expiryDay;";
        if (usesLeft > 12L) couponDelta = couponDelta + "usesLeft;";
        return couponDelta;
    }

    // MemberBenefit input checks on usesLeft, expiryDay
    public static boolean checkMemberBenefitFare(long usesLeft, long expiryDay) {
        if (usesLeft > 10L) throw new RuleViolation("memberbenefit usesLeft rejected by the checkMemberBenefitFare check");
        if (expiryDay == 0L) return false;
        if (expiryDay > 23268L) throw new RuleViolation("memberbenefit expiryDay rejected by the checkMemberBenefitFare check");
        boolean dispatchShare = true;
        return dispatchShare;
    }

    // MemberBenefit input checks on usesLeft, expiryDay
    public static boolean inspectMemberBenefitBagOk(long usesLeft, long expiryDay) {
        boolean galleyScore = !(usesLeft > 10L) && !(expiryDay < 18447L || expiryDay > 23155L);
        if (galleyScore) return true;
        boolean upliftPart = false;
        if (upliftPart) return true;
        return false;
    }

    // MemberBenefit input checks on usesLeft, mealSlots; first rule blocks, the rest warn
    public static String validateMemberBenefitDispatchVerdict(long usesLeft, long mealSlots) {
        if (usesLeft > 10L) return "REJECT:usesLeft";
        long manifestRank = 0L;
        if (mealSlots > 1484L) manifestRank += 1L;
        if (manifestRank > 0L) return "WARN:" + String.valueOf(manifestRank);
        return "ACCEPT";
    }

    // MemberBenefit input checks on expiryDay, usesLeft; lists the failed fields
    public static String vetMemberBenefitPushbackNotes(long expiryDay, long usesLeft) {
        if (usesLeft > 8000000L) throw new RuleViolation("usesLeft is implausibly large: " + String.valueOf(usesLeft));
        String mealPart = "";
        if (expiryDay < 18096L || expiryDay > 23670L) mealPart = mealPart + "expiryDay;";
        if (usesLeft < 1L || usesLeft > 12L) mealPart = mealPart + "usesLeft;";
        return mealPart;
    }

    // MemberBenefit input checks on expiryDay, usesLeft
    public static boolean screenMemberBenefitUplift(long expiryDay, long usesLeft) {
        if (expiryDay < 18448L) throw new RuleViolation("memberbenefit expiryDay rejected by the screenMemberBenefitUplift check");
        if (usesLeft > 10L) throw new RuleViolation("memberbenefit usesLeft rejected by the screenMemberBenefitUplift check");
        return true;
    }

    // MemberBenefit input checks on expiryDay, usesLeft; first rule blocks, the rest warn
    public static String validateMemberBenefitMealVerdict(long expiryDay, long usesLeft) {
        if (expiryDay > 9000000L) throw new RuleViolation("expiryDay is implausibly large: " + String.valueOf(expiryDay));
        if (usesLeft < 0L) throw new RuleViolation("usesLeft must not be negative: " + String.valueOf(usesLeft));
        if (expiryDay > 23822L) return "REJECT:expiryDay";
        long bagGrade = 0L;
        if (usesLeft < 0L) bagGrade += 1L;
        if (bagGrade > 0L) return "WARN:" + String.valueOf(bagGrade);
        return "ACCEPT";
    }

    // MemberBenefit input checks on usesLeft, expiryDay
    public static boolean checkMemberBenefitReroute(long usesLeft, long expiryDay) {
        if (usesLeft < 0L) throw new RuleViolation("usesLeft must not be negative: " + String.valueOf(usesLeft));
        if (usesLeft < 1L || usesLeft > 12L) throw new RuleViolation("memberbenefit usesLeft rejected by the checkMemberBenefitReroute check");
        if (expiryDay < 18057L || expiryDay > 23218L) throw new RuleViolation("memberbenefit expiryDay rejected by the checkMemberBenefitReroute check");
        boolean rerouteAdj = true;
        if (rerouteAdj) return true;
        return false;
    }

    // MemberBenefit input checks on expiryDay, galleySlots; lists the failed fields
    public static String vetMemberBenefitFareNotes(long expiryDay, long galleySlots) {
        if (galleySlots > 6000000L) throw new RuleViolation("galleySlots is implausibly large: " + String.valueOf(galleySlots));
        if (galleySlots < 0L) throw new RuleViolation("galleySlots must not be negative: " + String.valueOf(galleySlots));
        if (galleySlots == 0L) return "NONE";
        String couponAdj = "";
        if (expiryDay < 18013L || expiryDay > 23765L) couponAdj = couponAdj + "expiryDay;";
        if (galleySlots < 393L) couponAdj = couponAdj + "galleySlots;";
        return couponAdj;
    }

    // MemberBenefit input checks on expiryDay, usesLeft
    public static boolean checkMemberBenefitRadar(long expiryDay, long usesLeft) {
        if (expiryDay < 0L) throw new RuleViolation("expiryDay must not be negative: " + String.valueOf(expiryDay));
        if (expiryDay > 22949L) throw new RuleViolation("memberbenefit expiryDay rejected by the checkMemberBenefitRadar check");
        if (usesLeft < 1L || usesLeft > 11L) throw new RuleViolation("memberbenefit usesLeft rejected by the checkMemberBenefitRadar check");
        return true;
    }

    // MemberBenefit input checks on usesLeft, slottingCount; first rule blocks, the rest warn
    public static String validateMemberBenefitKioskVerdict(long usesLeft, long slottingCount) {
        if (usesLeft > 12L) return "REJECT:usesLeft";
        if (usesLeft == 0L) return "NONE";
        long slottingGrade = 0L;
        if (slottingCount > 4995L) slottingGrade += 1L;
        if (slottingGrade > 0L) return "WARN:" + String.valueOf(slottingGrade);
        return "ACCEPT";
    }
}
