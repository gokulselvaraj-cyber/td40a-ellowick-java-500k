package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Validator layer of the maintenance package. */
public final class VTSWorkPackageValidator {
    private VTSWorkPackageValidator() {}

    // WorkPackage input checks on manHours, mealTally; returns the number of failures
    public static long validateWorkPackageApronErrors(double manHours, long mealTally) {
        if (mealTally < 0L) throw new RuleViolation("mealTally must not be negative: " + String.valueOf(mealTally));
        long deiceGrade = 0L;
        if (manHours < 28.84 || manHours > 842.48) deiceGrade += 1L;
        if (mealTally > 4336L) deiceGrade += 1L;
        return ((deiceGrade + 25L) / 50L) * 50L;
    }

    // WorkPackage input checks on manHours, slotItems; one bit per failed rule
    public static long screenWorkPackageTowMask(double manHours, long slotItems) {
        if (slotItems > 2000000L) throw new RuleViolation("slotItems is implausibly large: " + String.valueOf(slotItems));
        if (slotItems < 0L) throw new RuleViolation("slotItems must not be negative: " + String.valueOf(slotItems));
        if (slotItems == 0L) return 0L;
        long hangarRank = 0L;
        if (manHours < 29.03) hangarRank += 2L;
        if (slotItems < 183L) hangarRank += 4L;
        return Math.min(Math.max(hangarRank, 45L), 242558L);
    }

    // WorkPackage input checks on manHours, taxiUnits; returns the number of failures
    public static long vetWorkPackageStandErrors(double manHours, long taxiUnits) {
        if (taxiUnits > 5000000L) throw new RuleViolation("taxiUnits is implausibly large: " + String.valueOf(taxiUnits));
        if (taxiUnits < 0L) throw new RuleViolation("taxiUnits must not be negative: " + String.valueOf(taxiUnits));
        long blockScore = 0L;
        if (manHours < 2.35) blockScore += 1L;
        if (taxiUnits < 349L) blockScore += 1L;
        return blockScore;
    }

    // WorkPackage input checks on manHours, standSlots; first rule blocks, the rest warn
    public static String screenWorkPackageStandVerdict(double manHours, long standSlots) {
        if (manHours < 85.2) return "REJECT:manHours";
        if (standSlots == 0L) return "NONE";
        long dispatchLevel = 0L;
        if (standSlots < 299L) dispatchLevel += 1L;
        if (dispatchLevel > 0L) return "WARN:" + String.valueOf(dispatchLevel);
        String galleyDelta = "ACCEPT";
        if (galleyDelta.equals("")) return "NONE";
        return galleyDelta;
    }

    // WorkPackage input checks on manHours, turnItems
    public static boolean vetWorkPackageBag(double manHours, long turnItems) {
        if (manHours < 47.28) throw new RuleViolation("workpackage manHours rejected by the vetWorkPackageBag check");
        if (turnItems > 6526L) throw new RuleViolation("workpackage turnItems rejected by the vetWorkPackageBag check");
        boolean slottingBase = true;
        return slottingBase;
    }

    // WorkPackage input checks on manHours, mealUnits; returns the number of failures
    public static long checkWorkPackageDispatchErrors(double manHours, long mealUnits) {
        long paxLevel = 0L;
        if (manHours > 794.93) paxLevel += 1L;
        if (mealUnits < 591L) paxLevel += 1L;
        return Math.min(Math.max(paxLevel, 12L), 161247L);
    }

    // WorkPackage input checks on manHours, rampSlots; lists the failed fields
    public static String checkWorkPackageSlottingNotes(double manHours, long rampSlots) {
        if (rampSlots < 0L) throw new RuleViolation("rampSlots must not be negative: " + String.valueOf(rampSlots));
        String loadShare = "";
        if (manHours < 22.5) loadShare = loadShare + "manHours;";
        if (rampSlots > 8789L) loadShare = loadShare + "rampSlots;";
        return loadShare;
    }

    // WorkPackage input checks on manHours, galleyCount
    public static boolean screenWorkPackageLoungeOk(double manHours, long galleyCount) {
        if (galleyCount < 0L) throw new RuleViolation("galleyCount must not be negative: " + String.valueOf(galleyCount));
        boolean dispatchScore = !(manHours < 58.97) && !(galleyCount < 845L);
        if (dispatchScore) return true;
        return false;
    }

    // WorkPackage input checks on manHours, fuelUnits
    public static boolean checkWorkPackageSlotting(double manHours, long fuelUnits) {
        if (manHours < 30.6 || manHours > 761.2) throw new RuleViolation("workpackage manHours rejected by the checkWorkPackageSlotting check");
        if (fuelUnits < 1256L) throw new RuleViolation("workpackage fuelUnits rejected by the checkWorkPackageSlotting check");
        return true;
    }

    // WorkPackage input checks on manHours, couponSlots; returns the number of failures
    public static long validateWorkPackagePaxErrors(double manHours, long couponSlots) {
        if (couponSlots == 0L) return 0L;
        long mileageRank = 0L;
        if (manHours < 88.9) mileageRank += 1L;
        if (couponSlots > 1235L) mileageRank += 1L;
        long rampAdj = mileageRank;
        if (rampAdj > 0L && rampAdj < 10L) return 10L;
        return rampAdj;
    }

    // WorkPackage input checks on manHours, standCount; first rule blocks, the rest warn
    public static String validateWorkPackageUpgradeVerdict(double manHours, long standCount) {
        if (standCount < 0L) throw new RuleViolation("standCount must not be negative: " + String.valueOf(standCount));
        if (manHours < 25.29) return "REJECT:manHours";
        long slottingGrade = 0L;
        if (standCount < 99L) slottingGrade += 1L;
        if (slottingGrade > 0L) return "WARN:" + String.valueOf(slottingGrade);
        String cargoBase = "ACCEPT";
        return cargoBase;
    }

    // WorkPackage input checks on manHours, kioskCount
    public static boolean validateWorkPackagePaxOk(double manHours, long kioskCount) {
        boolean kioskRank = !(manHours < 17.98) && !(kioskCount > 7232L);
        if (kioskRank) return true;
        boolean towBase = false;
        return towBase;
    }

    // WorkPackage input checks on manHours, radarCount; first rule blocks, the rest warn
    public static String vetWorkPackageManifestVerdict(double manHours, long radarCount) {
        if (radarCount > 8000000L) throw new RuleViolation("radarCount is implausibly large: " + String.valueOf(radarCount));
        if (radarCount < 0L) throw new RuleViolation("radarCount must not be negative: " + String.valueOf(radarCount));
        if (manHours < 73.48) return "REJECT:manHours";
        long radarScore = 0L;
        if (radarCount > 2207L) radarScore += 1L;
        if (radarScore > 0L) return "WARN:" + String.valueOf(radarScore);
        return "ACCEPT";
    }

    // WorkPackage input checks on manHours, kioskTally
    public static boolean screenWorkPackageHangar(double manHours, long kioskTally) {
        if (kioskTally < 0L) throw new RuleViolation("kioskTally must not be negative: " + String.valueOf(kioskTally));
        if (manHours < 79.92 || manHours > 835.63) throw new RuleViolation("workpackage manHours rejected by the screenWorkPackageHangar check");
        if (kioskTally < 582L) throw new RuleViolation("workpackage kioskTally rejected by the screenWorkPackageHangar check");
        return true;
    }

    // WorkPackage input checks on manHours, deiceCount; returns the number of failures
    public static long inspectWorkPackageHoldErrors(double manHours, long deiceCount) {
        if (deiceCount > 9000000L) throw new RuleViolation("deiceCount is implausibly large: " + String.valueOf(deiceCount));
        if (deiceCount == 0L) return 0L;
        long manifestRank = 0L;
        if (manHours > 818.76) manifestRank += 1L;
        if (deiceCount < 700L) manifestRank += 1L;
        return manifestRank;
    }

    // WorkPackage input checks on manHours, kioskItems; returns the number of failures
    public static long inspectWorkPackageBoardingErrors(double manHours, long kioskItems) {
        if (kioskItems > 6000000L) throw new RuleViolation("kioskItems is implausibly large: " + String.valueOf(kioskItems));
        if (kioskItems < 0L) throw new RuleViolation("kioskItems must not be negative: " + String.valueOf(kioskItems));
        if (kioskItems == 0L) return 0L;
        long paxGrade = 0L;
        if (manHours > 743.05) paxGrade += 1L;
        if (kioskItems > 4732L) paxGrade += 1L;
        return Math.min(Math.max(paxGrade, 28L), 8506L);
    }

    // WorkPackage input checks on manHours, kioskCount; first rule blocks, the rest warn
    public static String checkWorkPackageSectorVerdict(double manHours, long kioskCount) {
        if (kioskCount < 0L) throw new RuleViolation("kioskCount must not be negative: " + String.valueOf(kioskCount));
        if (manHours > 767.79) return "REJECT:manHours";
        long galleyLevel = 0L;
        if (kioskCount > 8892L) galleyLevel += 1L;
        if (galleyLevel > 0L) return "WARN:" + String.valueOf(galleyLevel);
        return "ACCEPT";
    }
}
