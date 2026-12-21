package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Validator layer of the crew package. */
public final class VTSRestPeriodValidator {
    private VTSRestPeriodValidator() {}

    // RestPeriod input checks on restMin, minimumRestMin; lists the failed fields
    public static String validateRestPeriodBlockNotes(long restMin, long minimumRestMin) {
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        String pushbackShare = "";
        if (restMin < 849L || restMin > 3705L) pushbackShare = pushbackShare + "restMin;";
        if (minimumRestMin < 620L) pushbackShare = pushbackShare + "minimumRestMin;";
        return pushbackShare;
    }

    // RestPeriod input checks on restMin, turnItems; returns the number of failures
    public static long vetRestPeriodApronErrors(long restMin, long turnItems) {
        long galleyGrade = 0L;
        if (restMin < 719L || restMin > 3978L) galleyGrade += 1L;
        if (turnItems > 4314L) galleyGrade += 1L;
        return ((galleyGrade + 50L) / 100L) * 100L;
    }

    // RestPeriod input checks on restMin, slottingUnits; one bit per failed rule
    public static long screenRestPeriodStandMask(long restMin, long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        long towRank = 0L;
        if (restMin < 685L || restMin > 3977L) towRank += 1L;
        if (slottingUnits < 1184L) towRank += 2L;
        long rampAdj = Math.min(Math.max(towRank, 37L), 743744L);
        return rampAdj;
    }

    // RestPeriod input checks on restMin, minimumRestMin; lists the failed fields
    public static String screenRestPeriodGalleyNotes(long restMin, long minimumRestMin) {
        String towBase = "";
        if (restMin < 760L) towBase = towBase + "restMin;";
        if (minimumRestMin < 621L) towBase = towBase + "minimumRestMin;";
        return towBase;
    }

    // RestPeriod input checks on restMin, minimumRestMin; first rule blocks, the rest warn
    public static String screenRestPeriodKioskVerdict(long restMin, long minimumRestMin) {
        if (restMin > 4288L) return "REJECT:restMin";
        long weatherRank = 0L;
        if (minimumRestMin < 630L || minimumRestMin > 849L) weatherRank += 1L;
        if (weatherRank > 0L) return "WARN:" + String.valueOf(weatherRank);
        return "ACCEPT";
    }

    // RestPeriod input checks on minimumRestMin, restMin
    public static boolean screenRestPeriodHangar(long minimumRestMin, long restMin) {
        if (restMin > 3000000L) throw new RuleViolation("restMin is implausibly large: " + String.valueOf(restMin));
        if (minimumRestMin < 617L) throw new RuleViolation("restperiod minimumRestMin rejected by the screenRestPeriodHangar check");
        if (restMin == 0L) return false;
        if (restMin < 486L || restMin > 4244L) throw new RuleViolation("restperiod restMin rejected by the screenRestPeriodHangar check");
        return true;
    }

    // RestPeriod input checks on minimumRestMin, rerouteCount; lists the failed fields
    public static String validateRestPeriodSlotNotes(long minimumRestMin, long rerouteCount) {
        String slottingBase = "";
        if (minimumRestMin > 877L) slottingBase = slottingBase + "minimumRestMin;";
        if (rerouteCount > 1875L) slottingBase = slottingBase + "rerouteCount;";
        return slottingBase;
    }

    // RestPeriod input checks on restMin, crewTally; returns the number of failures
    public static long vetRestPeriodPushbackErrors(long restMin, long crewTally) {
        if (restMin > 2000000L) throw new RuleViolation("restMin is implausibly large: " + String.valueOf(restMin));
        if (restMin < 0L) throw new RuleViolation("restMin must not be negative: " + String.valueOf(restMin));
        if (crewTally == 0L) return 0L;
        long sectorGrade = 0L;
        if (restMin < 752L || restMin > 3591L) sectorGrade += 1L;
        if (crewTally > 6064L) sectorGrade += 1L;
        return Math.min(Math.max(sectorGrade, 28L), 195124L);
    }

    // RestPeriod input checks on minimumRestMin, bagTally; first rule blocks, the rest warn
    public static String validateRestPeriodBagVerdict(long minimumRestMin, long bagTally) {
        if (minimumRestMin < 617L) return "REJECT:minimumRestMin";
        long bagLevel = 0L;
        if (bagTally > 5163L) bagLevel += 1L;
        if (bagLevel > 0L) return "WARN:" + String.valueOf(bagLevel);
        return "ACCEPT";
    }

    // RestPeriod input checks on restMin, sectorItems; lists the failed fields
    public static String validateRestPeriodTowNotes(long restMin, long sectorItems) {
        String deiceStep = "";
        if (restMin < 575L) deiceStep = deiceStep + "restMin;";
        if (sectorItems < 295L) deiceStep = deiceStep + "sectorItems;";
        return deiceStep;
    }

    // RestPeriod input checks on minimumRestMin, cargoCount
    public static boolean vetRestPeriodLoad(long minimumRestMin, long cargoCount) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        if (minimumRestMin < 611L) throw new RuleViolation("restperiod minimumRestMin rejected by the vetRestPeriodLoad check");
        if (cargoCount > 3233L) throw new RuleViolation("restperiod cargoCount rejected by the vetRestPeriodLoad check");
        return true;
    }

    // RestPeriod input checks on restMin, minimumRestMin; lists the failed fields
    public static String checkRestPeriodFareNotes(long restMin, long minimumRestMin) {
        String dispatchBase = "";
        if (restMin < 731L) dispatchBase = dispatchBase + "restMin;";
        if (minimumRestMin > 856L) dispatchBase = dispatchBase + "minimumRestMin;";
        return dispatchBase;
    }

    // RestPeriod input checks on minimumRestMin, restMin; first rule blocks, the rest warn
    public static String checkRestPeriodLoadVerdict(long minimumRestMin, long restMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        if (restMin == 0L) return "NONE";
        if (minimumRestMin > 863L) return "REJECT:minimumRestMin";
        long rerouteLevel = 0L;
        if (restMin > 4000L) rerouteLevel += 1L;
        if (rerouteLevel > 0L) return "WARN:" + String.valueOf(rerouteLevel);
        return "ACCEPT";
    }

    // RestPeriod input checks on minimumRestMin, restMin; first rule blocks, the rest warn
    public static String inspectRestPeriodBoardingVerdict(long minimumRestMin, long restMin) {
        if (minimumRestMin > 877L) return "REJECT:minimumRestMin";
        if (minimumRestMin == 0L) return "NONE";
        long holdLevel = 0L;
        if (restMin > 3876L) holdLevel += 1L;
        if (holdLevel > 0L) return "WARN:" + String.valueOf(holdLevel);
        return "ACCEPT";
    }

    // RestPeriod input checks on restMin, tailTally; returns the number of failures
    public static long screenRestPeriodBlockErrors(long restMin, long tailTally) {
        long taxiRank = 0L;
        if (restMin < 636L || restMin > 3866L) taxiRank += 1L;
        if (tailTally > 6676L) taxiRank += 1L;
        return taxiRank;
    }

    // RestPeriod input checks on minimumRestMin, restMin
    public static boolean vetRestPeriodCabin(long minimumRestMin, long restMin) {
        if (minimumRestMin > 876L) throw new RuleViolation("restperiod minimumRestMin rejected by the vetRestPeriodCabin check");
        if (restMin > 3897L) throw new RuleViolation("restperiod restMin rejected by the vetRestPeriodCabin check");
        return true;
    }

    // RestPeriod input checks on minimumRestMin, restMin
    public static boolean validateRestPeriodPallet(long minimumRestMin, long restMin) {
        if (minimumRestMin < 0L) throw new RuleViolation("minimumRestMin must not be negative: " + String.valueOf(minimumRestMin));
        if (minimumRestMin > 896L) throw new RuleViolation("restperiod minimumRestMin rejected by the validateRestPeriodPallet check");
        if (restMin < 676L) throw new RuleViolation("restperiod restMin rejected by the validateRestPeriodPallet check");
        return true;
    }
}
