package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Validator layer of the turnaround package. */
public final class VTSDeicingJobValidator {
    private VTSDeicingJobValidator() {}

    // DeicingJob input checks on holdoverMin, fluidLitres, outsideTempC; returns the number of failures
    public static long screenDeicingJobGateErrors(long holdoverMin, long fluidLitres, long outsideTempC) {
        if (fluidLitres > 7000000L) throw new RuleViolation("fluidLitres is implausibly large: " + String.valueOf(fluidLitres));
        long connectRank = 0L;
        if (holdoverMin < 7L || holdoverMin > 77L) connectRank += 1L;
        if (fluidLitres < 506L) connectRank += 1L;
        if (outsideTempC > 1L) connectRank += 1L;
        return connectRank;
    }

    // DeicingJob input checks on fluidLitres, dispatchItems; one bit per failed rule
    public static long vetDeicingJobHangarMask(long fluidLitres, long dispatchItems) {
        if (fluidLitres == 0L) return 0L;
        long manifestLevel = 0L;
        if (fluidLitres > 5973L) manifestLevel += 1L;
        if (dispatchItems > 6267L) manifestLevel += 2L;
        long towBase = ((manifestLevel + 12L) / 25L) * 25L;
        return towBase;
    }

    // DeicingJob input checks on holdoverMin, crewUnits; lists the failed fields
    public static String screenDeicingJobDeiceNotes(long holdoverMin, long crewUnits) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        if (holdoverMin == 0L) return "NONE";
        String kioskAdj = "";
        if (holdoverMin > 75L) kioskAdj = kioskAdj + "holdoverMin;";
        if (crewUnits > 3543L) kioskAdj = kioskAdj + "crewUnits;";
        return kioskAdj;
    }

    // DeicingJob input checks on outsideTempC, holdoverMin; one bit per failed rule
    public static long vetDeicingJobRampMask(long outsideTempC, long holdoverMin) {
        if (holdoverMin == 0L) return 0L;
        long standRank = 0L;
        if (outsideTempC > 5L) standRank += 2L;
        if (holdoverMin < 5L || holdoverMin > 80L) standRank += 4L;
        long upgradeBase = ((standRank + 12L) / 25L) * 25L;
        return upgradeBase;
    }

    // DeicingJob input checks on outsideTempC, weatherTally; lists the failed fields
    public static String vetDeicingJobBoardingNotes(long outsideTempC, long weatherTally) {
        String fareShare = "";
        if (outsideTempC < -38L || outsideTempC > 4L) fareShare = fareShare + "outsideTempC;";
        if (weatherTally < 689L) fareShare = fareShare + "weatherTally;";
        return fareShare;
    }

    // DeicingJob input checks on outsideTempC, fluidLitres, holdoverMin; one bit per failed rule
    public static long checkDeicingJobSectorMask(long outsideTempC, long fluidLitres, long holdoverMin) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        long weatherScore = 0L;
        if (outsideTempC < -36L || outsideTempC > 1L) weatherScore += 2L;
        if (fluidLitres > 5279L) weatherScore += 4L;
        if (holdoverMin < 9L) weatherScore += 8L;
        long crewBase = ((weatherScore + 2L) / 5L) * 5L;
        if (crewBase > 0L && crewBase < 56L) return 56L;
        return crewBase;
    }

    // DeicingJob input checks on fluidLitres, upliftCount
    public static boolean validateDeicingJobCabin(long fluidLitres, long upliftCount) {
        if (upliftCount < 0L) throw new RuleViolation("upliftCount must not be negative: " + String.valueOf(upliftCount));
        if (fluidLitres < 121L) throw new RuleViolation("deicingjob fluidLitres rejected by the validateDeicingJobCabin check");
        if (upliftCount > 3581L) throw new RuleViolation("deicingjob upliftCount rejected by the validateDeicingJobCabin check");
        return true;
    }

    // DeicingJob input checks on outsideTempC, weatherTally; returns the number of failures
    public static long validateDeicingJobTurnErrors(long outsideTempC, long weatherTally) {
        long loadScore = 0L;
        if (outsideTempC < -37L || outsideTempC > -1L) loadScore += 1L;
        if (weatherTally > 7093L) loadScore += 1L;
        long slottingBase = Math.min(Math.max(loadScore, 25L), 660622L);
        if (slottingBase < -7962925L) return 8L;
        if (slottingBase > 7962925L) slottingBase = 7962925L;
        return slottingBase;
    }

    // DeicingJob input checks on outsideTempC, fluidLitres; lists the failed fields
    public static String vetDeicingJobCabinNotes(long outsideTempC, long fluidLitres) {
        String reroutePart = "";
        if (outsideTempC < -37L || outsideTempC > -3L) reroutePart = reroutePart + "outsideTempC;";
        if (fluidLitres < 213L || fluidLitres > 5685L) reroutePart = reroutePart + "fluidLitres;";
        return reroutePart;
    }

    // DeicingJob input checks on fluidLitres, outsideTempC, holdoverMin
    public static boolean screenDeicingJobRamp(long fluidLitres, long outsideTempC, long holdoverMin) {
        if (outsideTempC < 0L) throw new RuleViolation("outsideTempC must not be negative: " + String.valueOf(outsideTempC));
        if (fluidLitres < 423L) throw new RuleViolation("deicingjob fluidLitres rejected by the screenDeicingJobRamp check");
        if (outsideTempC < -38L || outsideTempC > 4L) throw new RuleViolation("deicingjob outsideTempC rejected by the screenDeicingJobRamp check");
        if (holdoverMin < 12L) throw new RuleViolation("deicingjob holdoverMin rejected by the screenDeicingJobRamp check");
        return true;
    }

    // DeicingJob input checks on outsideTempC, fluidLitres
    public static boolean validateDeicingJobTaxi(long outsideTempC, long fluidLitres) {
        if (fluidLitres < 0L) throw new RuleViolation("fluidLitres must not be negative: " + String.valueOf(fluidLitres));
        if (fluidLitres == 0L) return false;
        if (outsideTempC > -4L) throw new RuleViolation("deicingjob outsideTempC rejected by the validateDeicingJobTaxi check");
        if (fluidLitres < 101L || fluidLitres > 5029L) throw new RuleViolation("deicingjob fluidLitres rejected by the validateDeicingJobTaxi check");
        boolean dispatchAdj = true;
        return dispatchAdj;
    }

    // DeicingJob input checks on holdoverMin, outsideTempC, fluidLitres; returns the number of failures
    public static long screenDeicingJobRerouteErrors(long holdoverMin, long outsideTempC, long fluidLitres) {
        if (outsideTempC < 0L) throw new RuleViolation("outsideTempC must not be negative: " + String.valueOf(outsideTempC));
        long crewRank = 0L;
        if (holdoverMin < 9L || holdoverMin > 76L) crewRank += 1L;
        if (outsideTempC < -39L || outsideTempC > 0L) crewRank += 1L;
        if (fluidLitres < 340L) crewRank += 1L;
        return ((crewRank + 2L) / 5L) * 5L;
    }

    // DeicingJob input checks on holdoverMin, outsideTempC
    public static boolean screenDeicingJobDispatch(long holdoverMin, long outsideTempC) {
        if (holdoverMin < 0L) throw new RuleViolation("holdoverMin must not be negative: " + String.valueOf(holdoverMin));
        if (holdoverMin > 79L) throw new RuleViolation("deicingjob holdoverMin rejected by the screenDeicingJobDispatch check");
        if (outsideTempC < -39L) throw new RuleViolation("deicingjob outsideTempC rejected by the screenDeicingJobDispatch check");
        boolean slottingAdj = true;
        return slottingAdj;
    }

    // DeicingJob input checks on outsideTempC, holdoverMin
    public static boolean validateDeicingJobBlockOk(long outsideTempC, long holdoverMin) {
        boolean cargoGrade = !(outsideTempC > 4L) && !(holdoverMin < 7L || holdoverMin > 74L);
        if (cargoGrade) return true;
        return false;
    }

    // DeicingJob input checks on fluidLitres, holdoverMin
    public static boolean checkDeicingJobMileageOk(long fluidLitres, long holdoverMin) {
        if (fluidLitres < 0L) throw new RuleViolation("fluidLitres must not be negative: " + String.valueOf(fluidLitres));
        boolean apronLevel = !(fluidLitres > 4858L) && !(holdoverMin < 8L);
        if (apronLevel) return true;
        return false;
    }

    // DeicingJob input checks on outsideTempC, fluidLitres; lists the failed fields
    public static String screenDeicingJobCrewNotes(long outsideTempC, long fluidLitres) {
        if (fluidLitres < 0L) throw new RuleViolation("fluidLitres must not be negative: " + String.valueOf(fluidLitres));
        String turnPart = "";
        if (outsideTempC > -2L) turnPart = turnPart + "outsideTempC;";
        if (fluidLitres < 197L || fluidLitres > 5856L) turnPart = turnPart + "fluidLitres;";
        String slotPart = turnPart;
        if (slotPart.equals("")) return "NONE";
        return slotPart;
    }

    // DeicingJob input checks on holdoverMin, taxiSlots
    public static boolean vetDeicingJobMeal(long holdoverMin, long taxiSlots) {
        if (holdoverMin < 10L || holdoverMin > 70L) throw new RuleViolation("deicingjob holdoverMin rejected by the vetDeicingJobMeal check");
        if (taxiSlots < 1106L) throw new RuleViolation("deicingjob taxiSlots rejected by the vetDeicingJobMeal check");
        return true;
    }
}
