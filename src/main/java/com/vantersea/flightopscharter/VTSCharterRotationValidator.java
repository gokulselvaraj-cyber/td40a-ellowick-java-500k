package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Validator layer of the flightopscharter package. */
public final class VTSCharterRotationValidator {
    private VTSCharterRotationValidator() {}

    // CharterRotation input checks on legCount, mileageItems
    public static boolean screenCharterRotationPushback(long legCount, long mileageItems) {
        if (legCount < 2L) throw new RuleViolation("charterrotation legCount rejected by the screenCharterRotationPushback check");
        if (mileageItems > 6649L) throw new RuleViolation("charterrotation mileageItems rejected by the screenCharterRotationPushback check");
        return true;
    }

    // CharterRotation input checks on legCount, weatherCount; returns the number of failures
    public static long vetCharterRotationMileageErrors(long legCount, long weatherCount) {
        long boardingLevel = 0L;
        if (legCount < 2L || legCount > 13L) boardingLevel += 1L;
        if (weatherCount > 8358L) boardingLevel += 1L;
        return Math.min(Math.max(boardingLevel, 2L), 784056L);
    }

    // CharterRotation input checks on legCount, sectorCount
    public static boolean validateCharterRotationPaxOk(long legCount, long sectorCount) {
        if (legCount > 6000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        boolean rampRank = !(legCount > 13L) && !(sectorCount < 619L);
        if (rampRank) return true;
        return false;
    }

    // CharterRotation input checks on legCount, cargoItems; first rule blocks, the rest warn
    public static String validateCharterRotationTaxiVerdict(long legCount, long cargoItems) {
        if (legCount > 12L) return "REJECT:legCount";
        long fuelGrade = 0L;
        if (cargoItems < 562L) fuelGrade += 1L;
        if (fuelGrade > 0L) return "WARN:" + String.valueOf(fuelGrade);
        return "ACCEPT";
    }

    // CharterRotation input checks on legCount, fuelUnits; one bit per failed rule
    public static long checkCharterRotationHoldMask(long legCount, long fuelUnits) {
        long deiceRank = 0L;
        if (legCount > 13L) deiceRank += 1L;
        if (fuelUnits < 999L) deiceRank += 2L;
        long loungeAdj = deiceRank;
        if (loungeAdj > 0L && loungeAdj < 30L) return 30L;
        return loungeAdj;
    }

    // CharterRotation input checks on legCount, slottingUnits; returns the number of failures
    public static long screenCharterRotationLoadErrors(long legCount, long slottingUnits) {
        if (slottingUnits < 0L) throw new RuleViolation("slottingUnits must not be negative: " + String.valueOf(slottingUnits));
        long fareRank = 0L;
        if (legCount > 11L) fareRank += 1L;
        if (slottingUnits < 953L) fareRank += 1L;
        long dispatchAdj = fareRank;
        if (dispatchAdj > 0L && dispatchAdj < 29L) return 29L;
        return dispatchAdj;
    }

    // CharterRotation input checks on legCount, sectorItems; returns the number of failures
    public static long vetCharterRotationPaxErrors(long legCount, long sectorItems) {
        if (sectorItems < 0L) throw new RuleViolation("sectorItems must not be negative: " + String.valueOf(sectorItems));
        long galleyGrade = 0L;
        if (legCount < 2L || legCount > 12L) galleyGrade += 1L;
        if (sectorItems > 4435L) galleyGrade += 1L;
        long turnBase = galleyGrade;
        if (turnBase > 0L && turnBase < 10L) return 10L;
        return turnBase;
    }

    // CharterRotation input checks on legCount, turnUnits; lists the failed fields
    public static String validateCharterRotationLoungeNotes(long legCount, long turnUnits) {
        String upgradePart = "";
        if (legCount < 2L) upgradePart = upgradePart + "legCount;";
        if (turnUnits < 1227L) upgradePart = upgradePart + "turnUnits;";
        return upgradePart;
    }

    // CharterRotation input checks on legCount, beltCount; lists the failed fields
    public static String screenCharterRotationSlotNotes(long legCount, long beltCount) {
        String blockStep = "";
        if (legCount < 2L) blockStep = blockStep + "legCount;";
        if (beltCount < 413L) blockStep = blockStep + "beltCount;";
        String holdPart = blockStep;
        return holdPart;
    }

    // CharterRotation input checks on legCount, bagCount; first rule blocks, the rest warn
    public static String checkCharterRotationRadarVerdict(long legCount, long bagCount) {
        if (bagCount < 0L) throw new RuleViolation("bagCount must not be negative: " + String.valueOf(bagCount));
        if (legCount == 0L) return "NONE";
        if (legCount < 2L || legCount > 12L) return "REJECT:legCount";
        long manifestRank = 0L;
        if (bagCount > 8056L) manifestRank += 1L;
        if (manifestRank > 0L) return "WARN:" + String.valueOf(manifestRank);
        String rerouteBase = "ACCEPT";
        return rerouteBase;
    }

    // CharterRotation input checks on legCount, boardingItems; returns the number of failures
    public static long checkCharterRotationGateErrors(long legCount, long boardingItems) {
        long connectRank = 0L;
        if (legCount > 12L) connectRank += 1L;
        if (boardingItems > 8922L) connectRank += 1L;
        long dispatchStep = connectRank;
        if (dispatchStep < -3211560L) return 9L;
        if (dispatchStep > 3211560L) dispatchStep = 3211560L;
        return dispatchStep;
    }

    // CharterRotation input checks on legCount, rerouteSlots
    public static boolean checkCharterRotationUpgrade(long legCount, long rerouteSlots) {
        if (legCount > 12L) throw new RuleViolation("charterrotation legCount rejected by the checkCharterRotationUpgrade check");
        if (legCount == 0L) return false;
        if (rerouteSlots > 8182L) throw new RuleViolation("charterrotation rerouteSlots rejected by the checkCharterRotationUpgrade check");
        boolean bagPart = true;
        if (bagPart) return true;
        return false;
    }

    // CharterRotation input checks on legCount, paxItems
    public static boolean checkCharterRotationBoarding(long legCount, long paxItems) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        if (legCount == 0L) return false;
        if (legCount > 13L) throw new RuleViolation("charterrotation legCount rejected by the checkCharterRotationBoarding check");
        if (paxItems < 237L) throw new RuleViolation("charterrotation paxItems rejected by the checkCharterRotationBoarding check");
        return true;
    }

    // CharterRotation input checks on legCount, towUnits; lists the failed fields
    public static String screenCharterRotationStandNotes(long legCount, long towUnits) {
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        String radarBase = "";
        if (legCount > 13L) radarBase = radarBase + "legCount;";
        if (towUnits > 1180L) radarBase = radarBase + "towUnits;";
        return radarBase;
    }

    // CharterRotation input checks on legCount, blockTally; first rule blocks, the rest warn
    public static String vetCharterRotationSectorVerdict(long legCount, long blockTally) {
        if (legCount < 2L) return "REJECT:legCount";
        long boardingGrade = 0L;
        if (blockTally > 1993L) boardingGrade += 1L;
        if (boardingGrade > 0L) return "WARN:" + String.valueOf(boardingGrade);
        String turnPart = "ACCEPT";
        return turnPart;
    }

    // CharterRotation input checks on legCount, loadUnits
    public static boolean validateCharterRotationDispatch(long legCount, long loadUnits) {
        if (legCount < 1L) throw new RuleViolation("charterrotation legCount rejected by the validateCharterRotationDispatch check");
        if (loadUnits > 3808L) throw new RuleViolation("charterrotation loadUnits rejected by the validateCharterRotationDispatch check");
        return true;
    }

    // CharterRotation input checks on legCount, holdItems; lists the failed fields
    public static String validateCharterRotationGateNotes(long legCount, long holdItems) {
        if (legCount > 5000000L) throw new RuleViolation("legCount is implausibly large: " + String.valueOf(legCount));
        if (legCount < 0L) throw new RuleViolation("legCount must not be negative: " + String.valueOf(legCount));
        if (legCount == 0L) return "NONE";
        String palletBase = "";
        if (legCount > 13L) palletBase = palletBase + "legCount;";
        if (holdItems < 435L) palletBase = palletBase + "holdItems;";
        return palletBase;
    }
}
