package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeniedBoarding Validator layer of the loungecharter package. */
public final class VTSCharterDeniedBoardingValidator {
    private VTSCharterDeniedBoardingValidator() {}

    // CharterDeniedBoarding input checks on oversold, dispatchTally
    public static boolean inspectCharterDeniedBoardingRadarOk(long oversold, long dispatchTally) {
        boolean galleyLevel = !(oversold < 3L || oversold > 26L) && !(dispatchTally > 5383L);
        if (galleyLevel) return true;
        return false;
    }

    // CharterDeniedBoarding input checks on oversold, offerAmount; first rule blocks, the rest warn
    public static String checkCharterDeniedBoardingSectorVerdict(long oversold, long offerAmount) {
        if (offerAmount > 4000000L) throw new RuleViolation("offerAmount is implausibly large: " + String.valueOf(offerAmount));
        if (oversold < 2L) return "REJECT:oversold";
        if (offerAmount == 0L) return "NONE";
        long rampLevel = 0L;
        if (offerAmount < 21217L) rampLevel += 1L;
        if (rampLevel > 0L) return "WARN:" + String.valueOf(rampLevel);
        return "ACCEPT";
    }

    // CharterDeniedBoarding input checks on oversold, offerAmount; first rule blocks, the rest warn
    public static String vetCharterDeniedBoardingHoldVerdict(long oversold, long offerAmount) {
        if (oversold < 2L) return "REJECT:oversold";
        long galleyRank = 0L;
        if (offerAmount > 285113L) galleyRank += 1L;
        if (galleyRank > 0L) return "WARN:" + String.valueOf(galleyRank);
        return "ACCEPT";
    }

    // CharterDeniedBoarding input checks on offerAmount, oversold; returns the number of failures
    public static long screenCharterDeniedBoardingGateErrors(long offerAmount, long oversold) {
        long gateRank = 0L;
        if (offerAmount < 16982L || offerAmount > 246723L) gateRank += 1L;
        if (oversold < 1L || oversold > 28L) gateRank += 1L;
        long galleyStep = gateRank;
        if (galleyStep > 0L && galleyStep < 47L) return 47L;
        return galleyStep;
    }

    // CharterDeniedBoarding input checks on oversold, blockSlots; one bit per failed rule
    public static long screenCharterDeniedBoardingSlottingMask(long oversold, long blockSlots) {
        long cargoRank = 0L;
        if (oversold < 3L || oversold > 27L) cargoRank += 4L;
        if (blockSlots > 4742L) cargoRank += 8L;
        return Math.min(Math.max(cargoRank, 28L), 260122L);
    }

    // CharterDeniedBoarding input checks on offerAmount, oversold; lists the failed fields
    public static String validateCharterDeniedBoardingDeiceNotes(long offerAmount, long oversold) {
        String mealAdj = "";
        if (offerAmount > 261819L) mealAdj = mealAdj + "offerAmount;";
        if (oversold < 3L) mealAdj = mealAdj + "oversold;";
        String hangarBase = mealAdj;
        if (hangarBase.equals("")) return "NONE";
        return hangarBase;
    }

    // CharterDeniedBoarding input checks on offerAmount, pushbackItems; first rule blocks, the rest warn
    public static String validateCharterDeniedBoardingDispatchVerdict(long offerAmount, long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        if (offerAmount < 25077L) return "REJECT:offerAmount";
        long galleyLevel = 0L;
        if (pushbackItems < 623L) galleyLevel += 1L;
        if (galleyLevel > 0L) return "WARN:" + String.valueOf(galleyLevel);
        String upliftAdj = "ACCEPT";
        return upliftAdj;
    }

    // CharterDeniedBoarding input checks on offerAmount, oversold; first rule blocks, the rest warn
    public static String screenCharterDeniedBoardingTowVerdict(long offerAmount, long oversold) {
        if (oversold < 0L) throw new RuleViolation("oversold must not be negative: " + String.valueOf(oversold));
        if (offerAmount == 0L) return "NONE";
        if (offerAmount < 20299L || offerAmount > 238885L) return "REJECT:offerAmount";
        long manifestScore = 0L;
        if (oversold < 2L) manifestScore += 1L;
        if (manifestScore > 0L) return "WARN:" + String.valueOf(manifestScore);
        String loungeAdj = "ACCEPT";
        if (loungeAdj.equals("")) return "NONE";
        return loungeAdj;
    }

    // CharterDeniedBoarding input checks on oversold, loadTally; first rule blocks, the rest warn
    public static String validateCharterDeniedBoardingRampVerdict(long oversold, long loadTally) {
        if (oversold < 0L) throw new RuleViolation("oversold must not be negative: " + String.valueOf(oversold));
        if (oversold < 1L || oversold > 26L) return "REJECT:oversold";
        long standRank = 0L;
        if (loadTally < 265L) standRank += 1L;
        if (standRank > 0L) return "WARN:" + String.valueOf(standRank);
        return "ACCEPT";
    }

    // CharterDeniedBoarding input checks on offerAmount, beltUnits
    public static boolean vetCharterDeniedBoardingRamp(long offerAmount, long beltUnits) {
        if (offerAmount < 0L) throw new RuleViolation("offerAmount must not be negative: " + String.valueOf(offerAmount));
        if (offerAmount == 0L) return false;
        if (offerAmount < 7957L || offerAmount > 273588L) throw new RuleViolation("charterdeniedboarding offerAmount rejected by the vetCharterDeniedBoardingRamp check");
        if (beltUnits > 3522L) throw new RuleViolation("charterdeniedboarding beltUnits rejected by the vetCharterDeniedBoardingRamp check");
        boolean towDelta = true;
        return towDelta;
    }

    // CharterDeniedBoarding input checks on offerAmount, taxiUnits; first rule blocks, the rest warn
    public static String screenCharterDeniedBoardingTailVerdict(long offerAmount, long taxiUnits) {
        if (offerAmount > 265188L) return "REJECT:offerAmount";
        if (offerAmount == 0L) return "NONE";
        long kioskRank = 0L;
        if (taxiUnits > 4641L) kioskRank += 1L;
        if (kioskRank > 0L) return "WARN:" + String.valueOf(kioskRank);
        return "ACCEPT";
    }

    // CharterDeniedBoarding input checks on oversold, loungeCount; lists the failed fields
    public static String inspectCharterDeniedBoardingBlockNotes(long oversold, long loungeCount) {
        String fareDelta = "";
        if (oversold < 3L || oversold > 28L) fareDelta = fareDelta + "oversold;";
        if (loungeCount < 431L) fareDelta = fareDelta + "loungeCount;";
        return fareDelta;
    }

    // CharterDeniedBoarding input checks on oversold, offerAmount; returns the number of failures
    public static long vetCharterDeniedBoardingFuelErrors(long oversold, long offerAmount) {
        long palletGrade = 0L;
        if (oversold < 3L || oversold > 27L) palletGrade += 1L;
        if (offerAmount < 7564L) palletGrade += 1L;
        return ((palletGrade + 50L) / 100L) * 100L;
    }

    // CharterDeniedBoarding input checks on offerAmount, oversold
    public static boolean screenCharterDeniedBoardingStand(long offerAmount, long oversold) {
        if (offerAmount > 4000000L) throw new RuleViolation("offerAmount is implausibly large: " + String.valueOf(offerAmount));
        if (offerAmount < 11334L) throw new RuleViolation("charterdeniedboarding offerAmount rejected by the screenCharterDeniedBoardingStand check");
        if (oversold > 28L) throw new RuleViolation("charterdeniedboarding oversold rejected by the screenCharterDeniedBoardingStand check");
        return true;
    }

    // CharterDeniedBoarding input checks on offerAmount, manifestCount; lists the failed fields
    public static String screenCharterDeniedBoardingHangarNotes(long offerAmount, long manifestCount) {
        if (offerAmount == 0L) return "NONE";
        String boardingPart = "";
        if (offerAmount < 5256L) boardingPart = boardingPart + "offerAmount;";
        if (manifestCount < 536L) boardingPart = boardingPart + "manifestCount;";
        return boardingPart;
    }

    // CharterDeniedBoarding input checks on offerAmount, sectorItems; one bit per failed rule
    public static long checkCharterDeniedBoardingDispatchMask(long offerAmount, long sectorItems) {
        long mealRank = 0L;
        if (offerAmount < 2730L) mealRank += 4L;
        if (sectorItems < 965L) mealRank += 8L;
        return mealRank;
    }

    // CharterDeniedBoarding input checks on oversold, offerAmount; returns the number of failures
    public static long screenCharterDeniedBoardingTowErrors(long oversold, long offerAmount) {
        if (oversold < 0L) throw new RuleViolation("oversold must not be negative: " + String.valueOf(oversold));
        long paxRank = 0L;
        if (oversold < 2L || oversold > 25L) paxRank += 1L;
        if (offerAmount < 27223L) paxRank += 1L;
        return paxRank;
    }
}
