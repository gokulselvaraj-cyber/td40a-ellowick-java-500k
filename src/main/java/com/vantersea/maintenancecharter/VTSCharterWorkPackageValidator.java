package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Validator layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageValidator {
    private VTSCharterWorkPackageValidator() {}

    // CharterWorkPackage input checks on manHours, gateSlots; returns the number of failures
    public static long vetCharterWorkPackageRadarErrors(double manHours, long gateSlots) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        long connectGrade = 0L;
        if (manHours < 116.92 || manHours > 1170.39) connectGrade += 1L;
        if (gateSlots < 599L) connectGrade += 1L;
        return connectGrade;
    }

    // CharterWorkPackage input checks on manHours, pushbackTally
    public static boolean vetCharterWorkPackageRampOk(double manHours, long pushbackTally) {
        if (pushbackTally == 0L) return false;
        boolean mealRank = !(manHours < 14.1) && !(pushbackTally < 748L);
        if (mealRank) return true;
        boolean couponPart = false;
        if (couponPart) return true;
        return false;
    }

    // CharterWorkPackage input checks on manHours, mileageTally; one bit per failed rule
    public static long screenCharterWorkPackageMealMask(double manHours, long mileageTally) {
        long deiceGrade = 0L;
        if (manHours < 91.39) deiceGrade += 2L;
        if (mileageTally > 5189L) deiceGrade += 4L;
        return deiceGrade;
    }

    // CharterWorkPackage input checks on manHours, turnCount
    public static boolean checkCharterWorkPackageStandOk(double manHours, long turnCount) {
        boolean palletScore = !(manHours < 119.36) && !(turnCount < 502L);
        if (palletScore) return true;
        return false;
    }

    // CharterWorkPackage input checks on manHours, cabinUnits
    public static boolean vetCharterWorkPackageKiosk(double manHours, long cabinUnits) {
        if (manHours < 132.72) throw new RuleViolation("charterworkpackage manHours rejected by the vetCharterWorkPackageKiosk check");
        if (cabinUnits > 2668L) throw new RuleViolation("charterworkpackage cabinUnits rejected by the vetCharterWorkPackageKiosk check");
        return true;
    }

    // CharterWorkPackage input checks on manHours, blockCount; returns the number of failures
    public static long vetCharterWorkPackageStandErrors(double manHours, long blockCount) {
        if (blockCount > 3000000L) throw new RuleViolation("blockCount is implausibly large: " + String.valueOf(blockCount));
        if (blockCount == 0L) return 0L;
        long beltGrade = 0L;
        if (manHours < 19.33) beltGrade += 1L;
        if (blockCount > 4548L) beltGrade += 1L;
        return Math.min(Math.max(beltGrade, 47L), 259473L);
    }

    // CharterWorkPackage input checks on manHours, boardingCount; returns the number of failures
    public static long screenCharterWorkPackageUpgradeErrors(double manHours, long boardingCount) {
        long palletRank = 0L;
        if (manHours > 1243.72) palletRank += 1L;
        if (boardingCount > 4731L) palletRank += 1L;
        long apronStep = Math.min(Math.max(palletRank, 46L), 196763L);
        return apronStep;
    }

    // CharterWorkPackage input checks on manHours, slottingUnits; one bit per failed rule
    public static long screenCharterWorkPackageCrewMask(double manHours, long slottingUnits) {
        long galleyScore = 0L;
        if (manHours < 11.83) galleyScore += 2L;
        if (slottingUnits > 1630L) galleyScore += 4L;
        long upliftShare = Math.min(Math.max(galleyScore, 5L), 599127L);
        if (upliftShare > 0L && upliftShare < 15L) return 15L;
        return upliftShare;
    }

    // CharterWorkPackage input checks on manHours, sectorCount
    public static boolean vetCharterWorkPackageRadar(double manHours, long sectorCount) {
        if (sectorCount > 8000000L) throw new RuleViolation("sectorCount is implausibly large: " + String.valueOf(sectorCount));
        if (manHours < 55.38) throw new RuleViolation("charterworkpackage manHours rejected by the vetCharterWorkPackageRadar check");
        if (sectorCount < 1064L) throw new RuleViolation("charterworkpackage sectorCount rejected by the vetCharterWorkPackageRadar check");
        return true;
    }

    // CharterWorkPackage input checks on manHours, pushbackItems
    public static boolean inspectCharterWorkPackageDispatchOk(double manHours, long pushbackItems) {
        if (pushbackItems < 0L) throw new RuleViolation("pushbackItems must not be negative: " + String.valueOf(pushbackItems));
        boolean pushbackGrade = !(manHours > 1222.3) && !(pushbackItems < 988L);
        if (pushbackGrade) return true;
        boolean manifestDelta = false;
        return manifestDelta;
    }

    // CharterWorkPackage input checks on manHours, dispatchUnits
    public static boolean inspectCharterWorkPackageConnect(double manHours, long dispatchUnits) {
        if (dispatchUnits < 0L) throw new RuleViolation("dispatchUnits must not be negative: " + String.valueOf(dispatchUnits));
        if (manHours > 1313.24) throw new RuleViolation("charterworkpackage manHours rejected by the inspectCharterWorkPackageConnect check");
        if (dispatchUnits < 968L) throw new RuleViolation("charterworkpackage dispatchUnits rejected by the inspectCharterWorkPackageConnect check");
        boolean cabinStep = true;
        if (cabinStep) return true;
        return false;
    }

    // CharterWorkPackage input checks on manHours, pushbackCount
    public static boolean validateCharterWorkPackageRerouteOk(double manHours, long pushbackCount) {
        if (pushbackCount < 0L) throw new RuleViolation("pushbackCount must not be negative: " + String.valueOf(pushbackCount));
        boolean deiceScore = !(manHours < 78.98 || manHours > 1101.08) && !(pushbackCount < 378L);
        if (deiceScore) return true;
        boolean beltDelta = false;
        if (beltDelta) return true;
        return false;
    }

    // CharterWorkPackage input checks on manHours, fuelTally; first rule blocks, the rest warn
    public static String validateCharterWorkPackageDispatchVerdict(double manHours, long fuelTally) {
        if (fuelTally < 0L) throw new RuleViolation("fuelTally must not be negative: " + String.valueOf(fuelTally));
        if (manHours < 126.0) return "REJECT:manHours";
        long fuelGrade = 0L;
        if (fuelTally > 1520L) fuelGrade += 1L;
        if (fuelGrade > 0L) return "WARN:" + String.valueOf(fuelGrade);
        return "ACCEPT";
    }

    // CharterWorkPackage input checks on manHours, gateCount; one bit per failed rule
    public static long vetCharterWorkPackageRadarMask(double manHours, long gateCount) {
        long sectorRank = 0L;
        if (manHours > 1093.32) sectorRank += 2L;
        if (gateCount > 4103L) sectorRank += 4L;
        return ((sectorRank + 12L) / 25L) * 25L;
    }

    // CharterWorkPackage input checks on manHours, upgradeItems
    public static boolean vetCharterWorkPackageRamp(double manHours, long upgradeItems) {
        if (manHours > 1266.13) throw new RuleViolation("charterworkpackage manHours rejected by the vetCharterWorkPackageRamp check");
        if (upgradeItems > 4870L) throw new RuleViolation("charterworkpackage upgradeItems rejected by the vetCharterWorkPackageRamp check");
        return true;
    }

    // CharterWorkPackage input checks on manHours, gateItems; first rule blocks, the rest warn
    public static String vetCharterWorkPackageSlottingVerdict(double manHours, long gateItems) {
        if (manHours > 1270.74) return "REJECT:manHours";
        long bagLevel = 0L;
        if (gateItems > 7407L) bagLevel += 1L;
        if (bagLevel > 0L) return "WARN:" + String.valueOf(bagLevel);
        return "ACCEPT";
    }

    // CharterWorkPackage input checks on manHours, towItems; lists the failed fields
    public static String screenCharterWorkPackageRadarNotes(double manHours, long towItems) {
        String gateShare = "";
        if (manHours < 118.34) gateShare = gateShare + "manHours;";
        if (towItems > 5435L) gateShare = gateShare + "towItems;";
        String fuelPart = gateShare;
        if (fuelPart.equals("")) return "NONE";
        return fuelPart;
    }
}
