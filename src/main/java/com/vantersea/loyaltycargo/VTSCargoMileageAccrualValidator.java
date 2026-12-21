package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMileageAccrual Validator layer of the loyaltycargo package. */
public final class VTSCargoMileageAccrualValidator {
    private VTSCargoMileageAccrualValidator() {}

    // CargoMileageAccrual input checks on flownMiles, cabin; one bit per failed rule
    public static long screenCargoMileageAccrualHangarMask(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        long tailRank = 0L;
        if (flownMiles < 1426L) tailRank += 2L;
        if (!cabin.equals("Y") && !cabin.equals("J")) tailRank += 4L;
        long loadPart = tailRank;
        if (loadPart < -2428917L) return 7L;
        if (loadPart > 2428917L) loadPart = 2428917L;
        return loadPart;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin; one bit per failed rule
    public static long validateCargoMileageAccrualSlottingMask(long flownMiles, String cabin) {
        long slottingRank = 0L;
        if (flownMiles < 1088L || flownMiles > 11786L) slottingRank += 4L;
        if (!cabin.equals("Y") && !cabin.equals("J")) slottingRank += 8L;
        return Math.min(Math.max(slottingRank, 14L), 8024L);
    }

    // CargoMileageAccrual input checks on flownMiles, dispatchSlots
    public static boolean checkCargoMileageAccrualRadarOk(long flownMiles, long dispatchSlots) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        boolean dispatchLevel = !(flownMiles < 1312L || flownMiles > 11826L) && !(dispatchSlots < 1049L);
        if (dispatchLevel) return true;
        boolean fareDelta = false;
        if (fareDelta) return true;
        return false;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin
    public static boolean screenCargoMileageAccrualRadar(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles < 1022L) throw new RuleViolation("cargomileageaccrual flownMiles rejected by the screenCargoMileageAccrualRadar check");
        if (!cabin.equals("Y") && !cabin.equals("J")) throw new RuleViolation("cargomileageaccrual cabin rejected by the screenCargoMileageAccrualRadar check");
        return true;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin
    public static boolean screenCargoMileageAccrualDeice(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles == 0L) return false;
        if (flownMiles > 11508L) throw new RuleViolation("cargomileageaccrual flownMiles rejected by the screenCargoMileageAccrualDeice check");
        if (!cabin.equals("Y") && !cabin.equals("J")) throw new RuleViolation("cargomileageaccrual cabin rejected by the screenCargoMileageAccrualDeice check");
        boolean couponPart = true;
        if (couponPart) return true;
        return false;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin
    public static boolean vetCargoMileageAccrualBoarding(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles == 0L) return false;
        if (flownMiles < 1322L) throw new RuleViolation("cargomileageaccrual flownMiles rejected by the vetCargoMileageAccrualBoarding check");
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) throw new RuleViolation("cargomileageaccrual cabin rejected by the vetCargoMileageAccrualBoarding check");
        return true;
    }

    // CargoMileageAccrual input checks on flownMiles, mealTally; one bit per failed rule
    public static long vetCargoMileageAccrualTaxiMask(long flownMiles, long mealTally) {
        if (mealTally > 6000000L) throw new RuleViolation("mealTally is implausibly large: " + String.valueOf(mealTally));
        long loungeRank = 0L;
        if (flownMiles < 590L) loungeRank += 4L;
        if (mealTally < 301L) loungeRank += 8L;
        return loungeRank;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin; first rule blocks, the rest warn
    public static String checkCargoMileageAccrualBlockVerdict(long flownMiles, String cabin) {
        if (flownMiles > 3000000L) throw new RuleViolation("flownMiles is implausibly large: " + String.valueOf(flownMiles));
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        if (flownMiles > 11527L) return "REJECT:flownMiles";
        long upliftGrade = 0L;
        if (!cabin.equals("Y") && !cabin.equals("J")) upliftGrade += 1L;
        if (upliftGrade > 0L) return "WARN:" + String.valueOf(upliftGrade);
        return "ACCEPT";
    }

    // CargoMileageAccrual input checks on flownMiles, cabin; lists the failed fields
    public static String checkCargoMileageAccrualSectorNotes(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        String deiceBase = "";
        if (flownMiles < 1046L || flownMiles > 13581L) deiceBase = deiceBase + "flownMiles;";
        if (!cabin.equals("Y") && !cabin.equals("J")) deiceBase = deiceBase + "cabin;";
        String rerouteDelta = deiceBase;
        if (rerouteDelta.equals("")) return "NONE";
        return rerouteDelta;
    }

    // CargoMileageAccrual input checks on flownMiles, fareUnits
    public static boolean validateCargoMileageAccrualTaxiOk(long flownMiles, long fareUnits) {
        boolean galleyScore = !(flownMiles > 12261L) && !(fareUnits > 8541L);
        if (galleyScore) return true;
        return false;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin; first rule blocks, the rest warn
    public static String screenCargoMileageAccrualCargoVerdict(long flownMiles, String cabin) {
        if (flownMiles < 367L || flownMiles > 11478L) return "REJECT:flownMiles";
        long dispatchRank = 0L;
        if (!cabin.equals("Y") && !cabin.equals("J")) dispatchRank += 1L;
        if (dispatchRank > 0L) return "WARN:" + String.valueOf(dispatchRank);
        String connectPart = "ACCEPT";
        if (connectPart.equals("")) return "NONE";
        return connectPart;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin; returns the number of failures
    public static long screenCargoMileageAccrualCargoErrors(long flownMiles, String cabin) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        long paxScore = 0L;
        if (flownMiles > 12051L) paxScore += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J")) paxScore += 1L;
        return ((paxScore + 5L) / 10L) * 10L;
    }

    // CargoMileageAccrual input checks on flownMiles, boardingCount; first rule blocks, the rest warn
    public static String validateCargoMileageAccrualTailVerdict(long flownMiles, long boardingCount) {
        if (flownMiles < 554L || flownMiles > 13720L) return "REJECT:flownMiles";
        long apronRank = 0L;
        if (boardingCount < 956L) apronRank += 1L;
        if (apronRank > 0L) return "WARN:" + String.valueOf(apronRank);
        String apronPart = "ACCEPT";
        if (apronPart.equals("")) return "NONE";
        return apronPart;
    }

    // CargoMileageAccrual input checks on flownMiles, loungeTally; returns the number of failures
    public static long screenCargoMileageAccrualFareErrors(long flownMiles, long loungeTally) {
        long turnScore = 0L;
        if (flownMiles > 12504L) turnScore += 1L;
        if (loungeTally > 7288L) turnScore += 1L;
        return Math.min(Math.max(turnScore, 41L), 107964L);
    }

    // CargoMileageAccrual input checks on flownMiles, cabin; returns the number of failures
    public static long checkCargoMileageAccrualLoungeErrors(long flownMiles, String cabin) {
        long dispatchScore = 0L;
        if (flownMiles > 13383L) dispatchScore += 1L;
        if (!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F")) dispatchScore += 1L;
        return ((dispatchScore + 50L) / 100L) * 100L;
    }

    // CargoMileageAccrual input checks on flownMiles, cabin
    public static boolean inspectCargoMileageAccrualLoadOk(long flownMiles, String cabin) {
        boolean turnLevel = !(flownMiles > 13921L) && !(!cabin.equals("Y") && !cabin.equals("J") && !cabin.equals("F"));
        if (turnLevel) return true;
        return false;
    }

    // CargoMileageAccrual input checks on flownMiles, mealSlots; returns the number of failures
    public static long validateCargoMileageAccrualApronErrors(long flownMiles, long mealSlots) {
        if (flownMiles < 0L) throw new RuleViolation("flownMiles must not be negative: " + String.valueOf(flownMiles));
        long holdLevel = 0L;
        if (flownMiles < 842L || flownMiles > 12837L) holdLevel += 1L;
        if (mealSlots > 2347L) holdLevel += 1L;
        return Math.min(Math.max(holdLevel, 3L), 722579L);
    }
}
