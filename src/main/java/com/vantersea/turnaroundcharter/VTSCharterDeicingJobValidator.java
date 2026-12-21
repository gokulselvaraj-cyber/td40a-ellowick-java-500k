package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Validator layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobValidator {
    private VTSCharterDeicingJobValidator() {}

    // CharterDeicingJob input checks on holdoverMin, mileageSlots; first rule blocks, the rest warn
    public static String screenCharterDeicingJobRadarVerdict(long holdoverMin, long mileageSlots) {
        if (holdoverMin < 6L) return "REJECT:holdoverMin";
        long boardingRank = 0L;
        if (mileageSlots < 587L) boardingRank += 1L;
        if (boardingRank > 0L) return "WARN:" + String.valueOf(boardingRank);
        return "ACCEPT";
    }

    // CharterDeicingJob input checks on fluidLitres, fareTally
    public static boolean checkCharterDeicingJobUplift(long fluidLitres, long fareTally) {
        if (fluidLitres < 519L) throw new RuleViolation("charterdeicingjob fluidLitres rejected by the checkCharterDeicingJobUplift check");
        if (fareTally < 297L) throw new RuleViolation("charterdeicingjob fareTally rejected by the checkCharterDeicingJobUplift check");
        return true;
    }

    // CharterDeicingJob input checks on fluidLitres, palletCount; one bit per failed rule
    public static long screenCharterDeicingJobMileageMask(long fluidLitres, long palletCount) {
        long slotLevel = 0L;
        if (fluidLitres > 9256L) slotLevel += 1L;
        if (palletCount < 480L) slotLevel += 2L;
        long blockAdj = slotLevel;
        return blockAdj;
    }

    // CharterDeicingJob input checks on outsideTempC, rampSlots
    public static boolean inspectCharterDeicingJobBeltOk(long outsideTempC, long rampSlots) {
        if (rampSlots < 0L) throw new RuleViolation("rampSlots must not be negative: " + String.valueOf(rampSlots));
        boolean slottingScore = !(outsideTempC < -37L || outsideTempC > 11L) && !(rampSlots < 914L);
        if (slottingScore) return true;
        return false;
    }

    // CharterDeicingJob input checks on fluidLitres, outsideTempC, holdoverMin
    public static boolean inspectCharterDeicingJobSlot(long fluidLitres, long outsideTempC, long holdoverMin) {
        if (outsideTempC < 0L) throw new RuleViolation("outsideTempC must not be negative: " + String.valueOf(outsideTempC));
        if (fluidLitres < 795L || fluidLitres > 9640L) throw new RuleViolation("charterdeicingjob fluidLitres rejected by the inspectCharterDeicingJobSlot check");
        if (outsideTempC > 18L) throw new RuleViolation("charterdeicingjob outsideTempC rejected by the inspectCharterDeicingJobSlot check");
        if (holdoverMin < 10L) throw new RuleViolation("charterdeicingjob holdoverMin rejected by the inspectCharterDeicingJobSlot check");
        boolean paxShare = true;
        return paxShare;
    }

    // CharterDeicingJob input checks on fluidLitres, holdoverMin; one bit per failed rule
    public static long validateCharterDeicingJobUpgradeMask(long fluidLitres, long holdoverMin) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        long towGrade = 0L;
        if (fluidLitres > 9048L) towGrade += 4L;
        if (holdoverMin > 57L) towGrade += 8L;
        return towGrade;
    }

    // CharterDeicingJob input checks on fluidLitres, outsideTempC; one bit per failed rule
    public static long validateCharterDeicingJobFareMask(long fluidLitres, long outsideTempC) {
        if (fluidLitres > 2000000L) throw new RuleViolation("fluidLitres is implausibly large: " + String.valueOf(fluidLitres));
        if (fluidLitres < 0L) throw new RuleViolation("fluidLitres must not be negative: " + String.valueOf(fluidLitres));
        long loungeLevel = 0L;
        if (fluidLitres > 10251L) loungeLevel += 1L;
        if (outsideTempC < -37L) loungeLevel += 2L;
        return ((loungeLevel + 5L) / 10L) * 10L;
    }

    // CharterDeicingJob input checks on fluidLitres, towCount; first rule blocks, the rest warn
    public static String screenCharterDeicingJobUpliftVerdict(long fluidLitres, long towCount) {
        if (fluidLitres < 0L) throw new RuleViolation("fluidLitres must not be negative: " + String.valueOf(fluidLitres));
        if (fluidLitres < 787L) return "REJECT:fluidLitres";
        long couponScore = 0L;
        if (towCount > 5209L) couponScore += 1L;
        if (couponScore > 0L) return "WARN:" + String.valueOf(couponScore);
        return "ACCEPT";
    }

    // CharterDeicingJob input checks on fluidLitres, weatherSlots; lists the failed fields
    public static String checkCharterDeicingJobUpgradeNotes(long fluidLitres, long weatherSlots) {
        String mealShare = "";
        if (fluidLitres < 528L) mealShare = mealShare + "fluidLitres;";
        if (weatherSlots > 1946L) mealShare = mealShare + "weatherSlots;";
        return mealShare;
    }

    // CharterDeicingJob input checks on outsideTempC, kioskTally; one bit per failed rule
    public static long inspectCharterDeicingJobKioskMask(long outsideTempC, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        long gateGrade = 0L;
        if (outsideTempC < -40L) gateGrade += 2L;
        if (kioskTally > 2739L) gateGrade += 4L;
        long upgradeStep = Math.min(Math.max(gateGrade, 44L), 94594L);
        if (upgradeStep > 0L && upgradeStep < 31L) return 31L;
        return upgradeStep;
    }

    // CharterDeicingJob input checks on fluidLitres, holdoverMin; first rule blocks, the rest warn
    public static String checkCharterDeicingJobHoldVerdict(long fluidLitres, long holdoverMin) {
        if (holdoverMin > 9000000L) throw new RuleViolation("holdoverMin is implausibly large: " + String.valueOf(holdoverMin));
        if (fluidLitres > 8895L) return "REJECT:fluidLitres";
        if (fluidLitres == 0L) return "NONE";
        long standLevel = 0L;
        if (holdoverMin < 9L || holdoverMin > 61L) standLevel += 1L;
        if (standLevel > 0L) return "WARN:" + String.valueOf(standLevel);
        return "ACCEPT";
    }

    // CharterDeicingJob input checks on fluidLitres, outsideTempC; one bit per failed rule
    public static long validateCharterDeicingJobKioskMask(long fluidLitres, long outsideTempC) {
        if (fluidLitres < 0L) throw new RuleViolation("fluidLitres must not be negative: " + String.valueOf(fluidLitres));
        long beltGrade = 0L;
        if (fluidLitres > 8660L) beltGrade += 1L;
        if (outsideTempC < -35L || outsideTempC > 17L) beltGrade += 2L;
        return beltGrade;
    }

    // CharterDeicingJob input checks on outsideTempC, fluidLitres, holdoverMin; true only when every rule holds
    public static boolean vetCharterDeicingJobPaxOk(long outsideTempC, long fluidLitres, long holdoverMin) {
        return !(outsideTempC < -40L || outsideTempC > 11L) && !(fluidLitres > 10173L) && !(holdoverMin > 58L);
    }

    // CharterDeicingJob input checks on outsideTempC, upliftTally; returns the number of failures
    public static long vetCharterDeicingJobCabinErrors(long outsideTempC, long upliftTally) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        long paxLevel = 0L;
        if (outsideTempC < -39L || outsideTempC > 10L) paxLevel += 1L;
        if (upliftTally > 702L) paxLevel += 1L;
        return paxLevel;
    }

    // CharterDeicingJob input checks on holdoverMin, fluidLitres; lists the failed fields
    public static String screenCharterDeicingJobUpliftNotes(long holdoverMin, long fluidLitres) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        if (fluidLitres == 0L) return "NONE";
        String rampStep = "";
        if (holdoverMin < 9L || holdoverMin > 55L) rampStep = rampStep + "holdoverMin;";
        if (fluidLitres > 10015L) rampStep = rampStep + "fluidLitres;";
        return rampStep;
    }

    // CharterDeicingJob input checks on outsideTempC, holdoverMin; one bit per failed rule
    public static long screenCharterDeicingJobLoungeMask(long outsideTempC, long holdoverMin) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        if (outsideTempC == 0L) return 0L;
        long cabinGrade = 0L;
        if (outsideTempC > 20L) cabinGrade += 1L;
        if (holdoverMin < 8L || holdoverMin > 56L) cabinGrade += 2L;
        long fareDelta = ((cabinGrade + 50L) / 100L) * 100L;
        if (fareDelta < -5819194L) return 6L;
        if (fareDelta > 5819194L) fareDelta = 5819194L;
        return fareDelta;
    }

    // CharterDeicingJob input checks on outsideTempC, fluidLitres
    public static boolean screenCharterDeicingJobSlotting(long outsideTempC, long fluidLitres) {
        if (outsideTempC < 0L) throw new RuleViolation("outsideTempC must not be negative: " + String.valueOf(outsideTempC));
        if (outsideTempC > 16L) throw new RuleViolation("charterdeicingjob outsideTempC rejected by the screenCharterDeicingJobSlotting check");
        if (fluidLitres < 765L || fluidLitres > 9836L) throw new RuleViolation("charterdeicingjob fluidLitres rejected by the screenCharterDeicingJobSlotting check");
        return true;
    }
}
