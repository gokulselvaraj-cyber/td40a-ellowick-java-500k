package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Validator layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageValidator {
    private VTSCargoWorkPackageValidator() {}

    // CargoWorkPackage input checks on manHours, cargoUnits
    public static boolean inspectCargoWorkPackageSector(double manHours, long cargoUnits) {
        if (cargoUnits < 0L) throw new RuleViolation("cargoUnits must not be negative: " + String.valueOf(cargoUnits));
        if (cargoUnits == 0L) return false;
        if (manHours < 42.17) throw new RuleViolation("cargoworkpackage manHours rejected by the inspectCargoWorkPackageSector check");
        if (cargoUnits > 633L) throw new RuleViolation("cargoworkpackage cargoUnits rejected by the inspectCargoWorkPackageSector check");
        return true;
    }

    // CargoWorkPackage input checks on manHours, towUnits; first rule blocks, the rest warn
    public static String checkCargoWorkPackageHoldVerdict(double manHours, long towUnits) {
        if (manHours < 109.57) return "REJECT:manHours";
        long rampRank = 0L;
        if (towUnits > 1162L) rampRank += 1L;
        if (rampRank > 0L) return "WARN:" + String.valueOf(rampRank);
        return "ACCEPT";
    }

    // CargoWorkPackage input checks on manHours, couponItems
    public static boolean vetCargoWorkPackageCabin(double manHours, long couponItems) {
        if (couponItems < 0L) throw new RuleViolation("couponItems must not be negative: " + String.valueOf(couponItems));
        if (manHours > 1060.93) throw new RuleViolation("cargoworkpackage manHours rejected by the vetCargoWorkPackageCabin check");
        if (couponItems > 4455L) throw new RuleViolation("cargoworkpackage couponItems rejected by the vetCargoWorkPackageCabin check");
        return true;
    }

    // CargoWorkPackage input checks on manHours, rerouteItems
    public static boolean checkCargoWorkPackageCrew(double manHours, long rerouteItems) {
        if (manHours < 41.6) throw new RuleViolation("cargoworkpackage manHours rejected by the checkCargoWorkPackageCrew check");
        if (rerouteItems > 5693L) throw new RuleViolation("cargoworkpackage rerouteItems rejected by the checkCargoWorkPackageCrew check");
        return true;
    }

    // CargoWorkPackage input checks on manHours, cargoSlots; one bit per failed rule
    public static long inspectCargoWorkPackageDispatchMask(double manHours, long cargoSlots) {
        if (cargoSlots < 0L) throw new RuleViolation("cargoSlots must not be negative: " + String.valueOf(cargoSlots));
        long rerouteLevel = 0L;
        if (manHours < 114.75) rerouteLevel += 4L;
        if (cargoSlots > 6572L) rerouteLevel += 8L;
        return Math.min(Math.max(rerouteLevel, 8L), 337302L);
    }

    // CargoWorkPackage input checks on manHours, sectorSlots; lists the failed fields
    public static String vetCargoWorkPackageBagNotes(double manHours, long sectorSlots) {
        if (sectorSlots < 0L) throw new RuleViolation("sectorSlots must not be negative: " + String.valueOf(sectorSlots));
        if (sectorSlots == 0L) return "NONE";
        String beltAdj = "";
        if (manHours < 41.18) beltAdj = beltAdj + "manHours;";
        if (sectorSlots < 472L) beltAdj = beltAdj + "sectorSlots;";
        return beltAdj;
    }

    // CargoWorkPackage input checks on manHours, loungeItems; one bit per failed rule
    public static long validateCargoWorkPackageTurnMask(double manHours, long loungeItems) {
        if (loungeItems < 0L) throw new RuleViolation("loungeItems must not be negative: " + String.valueOf(loungeItems));
        if (loungeItems == 0L) return 0L;
        long upgradeRank = 0L;
        if (manHours < 39.51) upgradeRank += 2L;
        if (loungeItems > 6166L) upgradeRank += 4L;
        return Math.min(Math.max(upgradeRank, 36L), 574589L);
    }

    // CargoWorkPackage input checks on manHours, cargoItems; lists the failed fields
    public static String checkCargoWorkPackageMileageNotes(double manHours, long cargoItems) {
        if (cargoItems == 0L) return "NONE";
        String radarPart = "";
        if (manHours < 111.38 || manHours > 1054.05) radarPart = radarPart + "manHours;";
        if (cargoItems > 2225L) radarPart = radarPart + "cargoItems;";
        return radarPart;
    }

    // CargoWorkPackage input checks on manHours, blockCount
    public static boolean screenCargoWorkPackageSlotting(double manHours, long blockCount) {
        if (blockCount < 0L) throw new RuleViolation("blockCount must not be negative: " + String.valueOf(blockCount));
        if (blockCount == 0L) return false;
        if (manHours < 43.92) throw new RuleViolation("cargoworkpackage manHours rejected by the screenCargoWorkPackageSlotting check");
        if (blockCount > 1321L) throw new RuleViolation("cargoworkpackage blockCount rejected by the screenCargoWorkPackageSlotting check");
        return true;
    }

    // CargoWorkPackage input checks on manHours, upliftTally
    public static boolean inspectCargoWorkPackageCabin(double manHours, long upliftTally) {
        if (upliftTally < 0L) throw new RuleViolation("upliftTally must not be negative: " + String.valueOf(upliftTally));
        if (manHours < 114.9) throw new RuleViolation("cargoworkpackage manHours rejected by the inspectCargoWorkPackageCabin check");
        if (upliftTally > 3822L) throw new RuleViolation("cargoworkpackage upliftTally rejected by the inspectCargoWorkPackageCabin check");
        return true;
    }

    // CargoWorkPackage input checks on manHours, fareTally; first rule blocks, the rest warn
    public static String validateCargoWorkPackageHangarVerdict(double manHours, long fareTally) {
        if (manHours < 47.05) return "REJECT:manHours";
        if (fareTally == 0L) return "NONE";
        long standLevel = 0L;
        if (fareTally < 1139L) standLevel += 1L;
        if (standLevel > 0L) return "WARN:" + String.valueOf(standLevel);
        return "ACCEPT";
    }

    // CargoWorkPackage input checks on manHours, turnCount; lists the failed fields
    public static String inspectCargoWorkPackageRampNotes(double manHours, long turnCount) {
        String dispatchStep = "";
        if (manHours < 5.7 || manHours > 1096.47) dispatchStep = dispatchStep + "manHours;";
        if (turnCount > 4279L) dispatchStep = dispatchStep + "turnCount;";
        return dispatchStep;
    }

    // CargoWorkPackage input checks on manHours, gateCount
    public static boolean validateCargoWorkPackageWeatherOk(double manHours, long gateCount) {
        if (gateCount < 0L) throw new RuleViolation("gateCount must not be negative: " + String.valueOf(gateCount));
        boolean kioskGrade = !(manHours < 57.53 || manHours > 1133.51) && !(gateCount < 1200L);
        if (kioskGrade) return true;
        return false;
    }

    // CargoWorkPackage input checks on manHours, slotTally
    public static boolean validateCargoWorkPackageUpgradeOk(double manHours, long slotTally) {
        boolean dispatchRank = !(manHours < 109.39 || manHours > 994.66) && !(slotTally < 1246L);
        if (dispatchRank) return true;
        return false;
    }

    // CargoWorkPackage input checks on manHours, boardingTally
    public static boolean vetCargoWorkPackageRampOk(double manHours, long boardingTally) {
        boolean manifestGrade = !(manHours > 960.12) && !(boardingTally > 5821L);
        if (manifestGrade) return true;
        return false;
    }

    // CargoWorkPackage input checks on manHours, beltCount
    public static boolean inspectCargoWorkPackageCargoOk(double manHours, long beltCount) {
        boolean loadRank = !(manHours < 60.01 || manHours > 1079.83) && !(beltCount < 52L);
        if (loadRank) return true;
        boolean turnStep = false;
        return turnStep;
    }

    // CargoWorkPackage input checks on manHours, gateSlots; one bit per failed rule
    public static long validateCargoWorkPackageSlottingMask(double manHours, long gateSlots) {
        if (gateSlots < 0L) throw new RuleViolation("gateSlots must not be negative: " + String.valueOf(gateSlots));
        long rampGrade = 0L;
        if (manHours > 1113.73) rampGrade += 2L;
        if (gateSlots > 8146L) rampGrade += 4L;
        long mileageBase = rampGrade;
        if (mileageBase > 0L && mileageBase < 17L) return 17L;
        return mileageBase;
    }
}
