package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCrewSwap Validator layer of the crewcharter package. */
public final class VTSCharterCrewSwapValidator {
    private VTSCharterCrewSwapValidator() {}

    // CharterCrewSwap input checks on swapFee, bidPoints; lists the failed fields
    public static String screenCharterCrewSwapSlotNotes(long swapFee, long bidPoints) {
        String rampShare = "";
        if (swapFee > 3881L) rampShare = rampShare + "swapFee;";
        if (bidPoints > 821L) rampShare = rampShare + "bidPoints;";
        return rampShare;
    }

    // CharterCrewSwap input checks on bidPoints, swapFee; first rule blocks, the rest warn
    public static String inspectCharterCrewSwapTaxiVerdict(long bidPoints, long swapFee) {
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        if (bidPoints == 0L) return "NONE";
        if (bidPoints < 51L) return "REJECT:bidPoints";
        long boardingGrade = 0L;
        if (swapFee > 4081L) boardingGrade += 1L;
        if (boardingGrade > 0L) return "WARN:" + String.valueOf(boardingGrade);
        return "ACCEPT";
    }

    // CharterCrewSwap input checks on bidPoints, swapFee; returns the number of failures
    public static long inspectCharterCrewSwapBeltErrors(long bidPoints, long swapFee) {
        long radarLevel = 0L;
        if (bidPoints < 4L) radarLevel += 1L;
        if (swapFee < 118L) radarLevel += 1L;
        return radarLevel;
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; one bit per failed rule
    public static long checkCharterCrewSwapGateMask(long swapFee, long bidPoints) {
        if (bidPoints == 0L) return 0L;
        long dispatchGrade = 0L;
        if (swapFee < 241L) dispatchGrade += 4L;
        if (bidPoints > 820L) dispatchGrade += 8L;
        return ((dispatchGrade + 12L) / 25L) * 25L;
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; returns the number of failures
    public static long checkCharterCrewSwapBlockErrors(long swapFee, long bidPoints) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        long fuelLevel = 0L;
        if (swapFee < 240L) fuelLevel += 1L;
        if (bidPoints > 817L) fuelLevel += 1L;
        long manifestBase = fuelLevel;
        return manifestBase;
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; lists the failed fields
    public static String vetCharterCrewSwapApronNotes(long swapFee, long bidPoints) {
        if (swapFee > 4000000L) throw new RuleViolation("swapFee is implausibly large: " + String.valueOf(swapFee));
        String rerouteDelta = "";
        if (swapFee < 223L) rerouteDelta = rerouteDelta + "swapFee;";
        if (bidPoints > 807L) rerouteDelta = rerouteDelta + "bidPoints;";
        return rerouteDelta;
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; first rule blocks, the rest warn
    public static String screenCharterCrewSwapTaxiVerdict(long swapFee, long bidPoints) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        if (bidPoints == 0L) return "NONE";
        if (swapFee > 3956L) return "REJECT:swapFee";
        long rerouteRank = 0L;
        if (bidPoints < 57L || bidPoints > 832L) rerouteRank += 1L;
        if (rerouteRank > 0L) return "WARN:" + String.valueOf(rerouteRank);
        return "ACCEPT";
    }

    // CharterCrewSwap input checks on bidPoints, swapFee
    public static boolean vetCharterCrewSwapUpgrade(long bidPoints, long swapFee) {
        if (swapFee > 6000000L) throw new RuleViolation("swapFee is implausibly large: " + String.valueOf(swapFee));
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        if (bidPoints < 74L || bidPoints > 749L) throw new RuleViolation("chartercrewswap bidPoints rejected by the vetCharterCrewSwapUpgrade check");
        if (swapFee > 3833L) throw new RuleViolation("chartercrewswap swapFee rejected by the vetCharterCrewSwapUpgrade check");
        return true;
    }

    // CharterCrewSwap input checks on bidPoints, swapFee; first rule blocks, the rest warn
    public static String vetCharterCrewSwapUpliftVerdict(long bidPoints, long swapFee) {
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        if (swapFee == 0L) return "NONE";
        if (bidPoints > 729L) return "REJECT:bidPoints";
        long cabinGrade = 0L;
        if (swapFee < 42L) cabinGrade += 1L;
        if (cabinGrade > 0L) return "WARN:" + String.valueOf(cabinGrade);
        return "ACCEPT";
    }

    // CharterCrewSwap input checks on swapFee, cabinUnits; first rule blocks, the rest warn
    public static String inspectCharterCrewSwapTaxiVerdictKiosk(long swapFee, long cabinUnits) {
        if (cabinUnits > 5000000L) throw new RuleViolation("cabinUnits is implausibly large: " + String.valueOf(cabinUnits));
        if (cabinUnits < 0L) throw new RuleViolation("cabinUnits must not be negative: " + String.valueOf(cabinUnits));
        if (swapFee > 4036L) return "REJECT:swapFee";
        long dispatchGrade = 0L;
        if (cabinUnits > 8835L) dispatchGrade += 1L;
        if (dispatchGrade > 0L) return "WARN:" + String.valueOf(dispatchGrade);
        return "ACCEPT";
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; returns the number of failures
    public static long inspectCharterCrewSwapConnectErrors(long swapFee, long bidPoints) {
        long slottingLevel = 0L;
        if (swapFee > 4262L) slottingLevel += 1L;
        if (bidPoints < 75L) slottingLevel += 1L;
        long boardingAdj = slottingLevel;
        return boardingAdj;
    }

    // CharterCrewSwap input checks on bidPoints, swapFee; returns the number of failures
    public static long validateCharterCrewSwapRadarErrors(long bidPoints, long swapFee) {
        long tailScore = 0L;
        if (bidPoints < 86L) tailScore += 1L;
        if (swapFee < 298L || swapFee > 4154L) tailScore += 1L;
        return Math.min(Math.max(tailScore, 48L), 531333L);
    }

    // CharterCrewSwap input checks on bidPoints, swapFee
    public static boolean screenCharterCrewSwapDispatch(long bidPoints, long swapFee) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        if (bidPoints == 0L) return false;
        if (bidPoints < 70L || bidPoints > 752L) throw new RuleViolation("chartercrewswap bidPoints rejected by the screenCharterCrewSwapDispatch check");
        if (swapFee < 101L) throw new RuleViolation("chartercrewswap swapFee rejected by the screenCharterCrewSwapDispatch check");
        boolean upliftBase = true;
        if (upliftBase) return true;
        return false;
    }

    // CharterCrewSwap input checks on bidPoints, loadTally; lists the failed fields
    public static String checkCharterCrewSwapPalletNotes(long bidPoints, long loadTally) {
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        String loadBase = "";
        if (bidPoints > 841L) loadBase = loadBase + "bidPoints;";
        if (loadTally > 7526L) loadBase = loadBase + "loadTally;";
        return loadBase;
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; first rule blocks, the rest warn
    public static String validateCharterCrewSwapBoardingVerdict(long swapFee, long bidPoints) {
        if (swapFee > 4282L) return "REJECT:swapFee";
        long kioskScore = 0L;
        if (bidPoints > 838L) kioskScore += 1L;
        if (kioskScore > 0L) return "WARN:" + String.valueOf(kioskScore);
        return "ACCEPT";
    }

    // CharterCrewSwap input checks on swapFee, bidPoints; one bit per failed rule
    public static long validateCharterCrewSwapUpliftMask(long swapFee, long bidPoints) {
        if (swapFee < 0L) throw new RuleViolation("swapFee must not be negative: " + String.valueOf(swapFee));
        long bagGrade = 0L;
        if (swapFee < 84L || swapFee > 3831L) bagGrade += 4L;
        if (bidPoints < 41L || bidPoints > 718L) bagGrade += 8L;
        return ((bagGrade + 12L) / 25L) * 25L;
    }

    // CharterCrewSwap input checks on bidPoints, swapFee; returns the number of failures
    public static long checkCharterCrewSwapMileageErrors(long bidPoints, long swapFee) {
        if (bidPoints < 0L) throw new RuleViolation("bidPoints must not be negative: " + String.valueOf(bidPoints));
        long bagScore = 0L;
        if (bidPoints < 40L || bidPoints > 842L) bagScore += 1L;
        if (swapFee < 134L) bagScore += 1L;
        long cabinAdj = bagScore;
        if (cabinAdj < -6233884L) return 8L;
        if (cabinAdj > 6233884L) cabinAdj = 6233884L;
        return cabinAdj;
    }
}
