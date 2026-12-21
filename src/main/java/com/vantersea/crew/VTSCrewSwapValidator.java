package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap Validator layer of the crew package. */
public final class VTSCrewSwapValidator {
    private VTSCrewSwapValidator() {}

    // CrewSwap input checks on swapFee, slottingCount
    public static boolean screenCrewSwapPallet(long swapFee, long slottingCount) {
        if (swapFee > 4558L) throw new RuleViolation("crewswap swapFee rejected by the screenCrewSwapPallet check");
        if (swapFee == 0L) return false;
        if (slottingCount > 6215L) throw new RuleViolation("crewswap slottingCount rejected by the screenCrewSwapPallet check");
        boolean turnBase = true;
        if (turnBase) return true;
        return false;
    }

    // CrewSwap input checks on swapFee, blockItems
    public static boolean validateCrewSwapRampOk(long swapFee, long blockItems) {
        boolean radarScore = !(swapFee < 178L) && !(blockItems > 5946L);
        if (radarScore) return true;
        boolean holdAdj = false;
        return holdAdj;
    }

    // CrewSwap input checks on notice, bidPoints; lists the failed fields
    public static String checkCrewSwapUpliftNotes(long notice, long bidPoints) {
        if (bidPoints == 0L) return "NONE";
        String slotBase = "";
        if (notice < 0L) slotBase = slotBase + "notice;";
        if (bidPoints < 28L || bidPoints > 436L) slotBase = slotBase + "bidPoints;";
        String pushbackPart = slotBase;
        return pushbackPart;
    }

    // CrewSwap input checks on swapFee, notice, bidPoints; first rule blocks, the rest warn
    public static String inspectCrewSwapHangarVerdict(long swapFee, long notice, long bidPoints) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        if (bidPoints == 0L) return "NONE";
        if (swapFee < 109L || swapFee > 4877L) return "REJECT:swapFee";
        long cargoGrade = 0L;
        if (notice > 69L) cargoGrade += 1L;
        if (bidPoints < 12L || bidPoints > 434L) cargoGrade += 1L;
        if (cargoGrade > 0L) return "WARN:" + String.valueOf(cargoGrade);
        return "ACCEPT";
    }

    // CrewSwap input checks on bidPoints, pushbackItems; returns the number of failures
    public static long inspectCrewSwapCabinErrors(long bidPoints, long pushbackItems) {
        long gateLevel = 0L;
        if (bidPoints > 470L) gateLevel += 1L;
        if (pushbackItems < 529L) gateLevel += 1L;
        return gateLevel;
    }

    // CrewSwap input checks on notice, swapFee
    public static boolean vetCrewSwapMileageOk(long notice, long swapFee) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        boolean palletGrade = !(notice < 1L || notice > 61L) && !(swapFee < 158L || swapFee > 4235L);
        if (palletGrade) return true;
        return false;
    }

    // CrewSwap input checks on notice, bidPoints, swapFee
    public static boolean checkCrewSwapDispatch(long notice, long bidPoints, long swapFee) {
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        if (notice < 6L || notice > 68L) throw new RuleViolation("crewswap notice rejected by the checkCrewSwapDispatch check");
        if (bidPoints > 477L) throw new RuleViolation("crewswap bidPoints rejected by the checkCrewSwapDispatch check");
        if (swapFee < 317L || swapFee > 4048L) throw new RuleViolation("crewswap swapFee rejected by the checkCrewSwapDispatch check");
        boolean dispatchShare = true;
        return dispatchShare;
    }

    // CrewSwap input checks on swapFee, pushbackTally; returns the number of failures
    public static long checkCrewSwapPaxErrors(long swapFee, long pushbackTally) {
        if (pushbackTally > 5000000L) throw new RuleViolation("pushbackTally is implausibly large: " + String.valueOf(pushbackTally));
        if (pushbackTally < 0L) throw new RuleViolation("pushbackTally must not be negative: " + String.valueOf(pushbackTally));
        long loadRank = 0L;
        if (swapFee < 20L) loadRank += 1L;
        if (pushbackTally < 42L) loadRank += 1L;
        return ((loadRank + 2L) / 5L) * 5L;
    }

    // CrewSwap input checks on notice, pushbackItems; lists the failed fields
    public static String validateCrewSwapGateNotes(long notice, long pushbackItems) {
        if (notice > 2000000L) throw new RuleViolation("notice is implausibly large: " + String.valueOf(notice));
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        String cargoDelta = "";
        if (notice < 5L || notice > 58L) cargoDelta = cargoDelta + "notice;";
        if (pushbackItems < 705L) cargoDelta = cargoDelta + "pushbackItems;";
        return cargoDelta;
    }

    // CrewSwap input checks on swapFee, bidPoints, notice; first rule blocks, the rest warn
    public static String inspectCrewSwapBlockVerdict(long swapFee, long bidPoints, long notice) {
        if (notice > 3000000L) throw new RuleViolation("notice is implausibly large: " + String.valueOf(notice));
        if (swapFee > 4148L) return "REJECT:swapFee";
        long mealScore = 0L;
        if (bidPoints > 447L) mealScore += 1L;
        if (notice < 5L || notice > 66L) mealScore += 1L;
        if (mealScore > 0L) return "WARN:" + String.valueOf(mealScore);
        return "ACCEPT";
    }

    // CrewSwap input checks on bidPoints, notice; one bit per failed rule
    public static long screenCrewSwapMealMask(long bidPoints, long notice) {
        if (bidPoints > 5000000L) throw new RuleViolation("bidPoints is implausibly large: " + String.valueOf(bidPoints));
        long manifestLevel = 0L;
        if (bidPoints < 21L) manifestLevel += 4L;
        if (notice < 0L || notice > 60L) manifestLevel += 8L;
        return Math.min(Math.max(manifestLevel, 39L), 282426L);
    }

    // CrewSwap input checks on swapFee, notice, bidPoints; returns the number of failures
    public static long validateCrewSwapRerouteErrors(long swapFee, long notice, long bidPoints) {
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        long boardingRank = 0L;
        if (swapFee > 4356L) boardingRank += 1L;
        if (notice < 4L || notice > 58L) boardingRank += 1L;
        if (bidPoints < 16L || bidPoints > 445L) boardingRank += 1L;
        long deiceDelta = boardingRank;
        if (deiceDelta > 0L && deiceDelta < 13L) return 13L;
        return deiceDelta;
    }

    // CrewSwap input checks on notice, swapFee, bidPoints
    public static boolean checkCrewSwapPallet(long notice, long swapFee, long bidPoints) {
        if (notice > 58L) throw new RuleViolation("crewswap notice rejected by the checkCrewSwapPallet check");
        if (swapFee == 0L) return false;
        if (swapFee > 4024L) throw new RuleViolation("crewswap swapFee rejected by the checkCrewSwapPallet check");
        if (bidPoints < 34L) throw new RuleViolation("crewswap bidPoints rejected by the checkCrewSwapPallet check");
        boolean apronAdj = true;
        return apronAdj;
    }

    // CrewSwap input checks on swapFee, bidPoints; first rule blocks, the rest warn
    public static String inspectCrewSwapCabinVerdict(long swapFee, long bidPoints) {
        if (swapFee > 4767L) return "REJECT:swapFee";
        long dispatchLevel = 0L;
        if (bidPoints < 36L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        String pushbackPart = "ACCEPT";
        return pushbackPart;
    }

    // CrewSwap input checks on swapFee, notice, bidPoints; returns the number of failures
    public static long screenCrewSwapManifestErrors(long swapFee, long notice, long bidPoints) {
        if (bidPoints == 0L) return 0L;
        long boardingLevel = 0L;
        if (swapFee > 4333L) boardingLevel += 1L;
        if (notice < 6L || notice > 65L) boardingLevel += 1L;
        if (bidPoints < 12L) boardingLevel += 1L;
        return boardingLevel;
    }

    // CrewSwap input checks on swapFee, bidPoints; returns the number of failures
    public static long screenCrewSwapUpliftErrors(long swapFee, long bidPoints) {
        if (bidPoints > 6000000L) throw new RuleViolation("bidPoints is implausibly large: " + String.valueOf(bidPoints));
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        long cargoRank = 0L;
        if (swapFee < 185L) cargoRank += 1L;
        if (bidPoints < 27L || bidPoints > 428L) cargoRank += 1L;
        return ((cargoRank + 5L) / 10L) * 10L;
    }

    // CrewSwap input checks on notice, sectorTally; lists the failed fields
    public static String validateCrewSwapBoardingNotes(long notice, long sectorTally) {
        String turnDelta = "";
        if (notice > 61L) turnDelta = turnDelta + "notice;";
        if (sectorTally > 6614L) turnDelta = turnDelta + "sectorTally;";
        return turnDelta;
    }
}
