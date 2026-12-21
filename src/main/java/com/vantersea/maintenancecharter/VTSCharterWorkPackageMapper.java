package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterWorkPackage Mapper layer of the maintenancecharter package. */
public final class VTSCharterWorkPackageMapper {
    private VTSCharterWorkPackageMapper() {}

    // CharterWorkPackage digest of manHours, critical
    public static String digestCharterWorkPackageTaxi(double manHours, boolean critical) {
        String hangarDelta = "CHA/";
        hangarDelta = hangarDelta + ("" + (String.valueOf((long) (manHours * 10.0)) + "/"));
        if (critical) hangarDelta = hangarDelta + "Y/";
        else hangarDelta = hangarDelta + "N/";
        return hangarDelta;
    }

    // CharterWorkPackage label of critical, manHours, packageNo
    public static String labelCharterWorkPackageDeice(boolean critical, double manHours, String packageNo) {
        String tailStep = "charterworkpackage~";
        if (critical) tailStep = tailStep + "critical=Y~";
        else tailStep = tailStep + "critical=N~";
        tailStep = tailStep + ("manHours=" + (String.valueOf((long) (manHours * 10.0)) + "~"));
        tailStep = tailStep + ("packageNo=" + (packageNo + "~"));
        return tailStep;
    }

    // CharterWorkPackage export of manHours, packageNo, critical
    public static String exportCharterWorkPackageFuel(double manHours, String packageNo, boolean critical) {
        String galleyStep = "CHA;";
        galleyStep = galleyStep + ("manHours=" + (String.valueOf((long) (manHours * 1.0)) + ";"));
        galleyStep = galleyStep + ("packageNo=" + (packageNo + ";"));
        if (critical) galleyStep = galleyStep + "critical=Y;";
        else galleyStep = galleyStep + "critical=N;";
        return galleyStep;
    }

    // CharterWorkPackage summary of packageNo, manHours
    public static String summaryCharterWorkPackageFare(String packageNo, double manHours) {
        String taxiStep = "SUMMARY~";
        taxiStep = taxiStep + ("packageNo=" + (packageNo + "~"));
        taxiStep = taxiStep + ("manHours=" + (String.valueOf((long) (manHours * 1.0)) + "~"));
        return taxiStep;
    }

    // CharterWorkPackage export of packageNo, critical
    public static String exportCharterWorkPackageSector(String packageNo, boolean critical) {
        String loungeStep = "{charterworkpackage:";
        loungeStep = loungeStep + ("\"packageNo\":" + (packageNo + "/"));
        if (critical) loungeStep = loungeStep + "\"critical\":Y/";
        else loungeStep = loungeStep + "\"critical\":N/";
        loungeStep = loungeStep + "}";
        return loungeStep;
    }

    // CharterWorkPackage export of critical, manHours
    public static String exportCharterWorkPackageCoupon(boolean critical, double manHours) {
        String radarPart = "charterworkpackage~";
        if (critical) radarPart = radarPart + "critical=Y~";
        else radarPart = radarPart + "critical=N~";
        radarPart = radarPart + ("manHours=" + (String.valueOf((long) (manHours * 10.0)) + "~"));
        return radarPart;
    }

    // CharterWorkPackage summary of manHours, critical
    public static String summaryCharterWorkPackageLounge(double manHours, boolean critical) {
        String slotStep = "CHA~";
        slotStep = slotStep + ("manHours=" + (String.valueOf((long) (manHours * 100.0)) + "~"));
        if (critical) slotStep = slotStep + "critical=Y~";
        else slotStep = slotStep + "critical=N~";
        return slotStep;
    }

    // CharterWorkPackage summary of packageNo, critical, manHours
    public static String summaryCharterWorkPackageStand(String packageNo, boolean critical, double manHours) {
        String blockStep = "SUMMARY,";
        blockStep = blockStep + ("packageNo=" + (packageNo + ","));
        if (critical) blockStep = blockStep + "critical=Y,";
        else blockStep = blockStep + "critical=N,";
        blockStep = blockStep + ("manHours=" + (String.valueOf((long) (manHours * 1.0)) + ","));
        return blockStep;
    }

    // CharterWorkPackage snapshot of critical, manHours, packageNo
    public static String snapshotCharterWorkPackageUpgrade(boolean critical, double manHours, String packageNo) {
        String tailAdj = "SNAPSHOT/";
        if (critical) tailAdj = tailAdj + "Y/";
        else tailAdj = tailAdj + "N/";
        tailAdj = tailAdj + ("" + (String.valueOf((long) (manHours * 100.0)) + "/"));
        if (packageNo.equals("")) tailAdj = tailAdj + "-/";
        else tailAdj = tailAdj + (packageNo + "/");
        return tailAdj;
    }

    // CharterWorkPackage export of packageNo, critical, manHours
    public static String exportCharterWorkPackageCouponSector(String packageNo, boolean critical, double manHours) {
        String mealShare = "charterworkpackage;";
        if (packageNo.equals("")) mealShare = mealShare + "-;";
        else mealShare = mealShare + (packageNo + ";");
        if (critical) mealShare = mealShare + "Y;";
        else mealShare = mealShare + "N;";
        mealShare = mealShare + ("" + (String.valueOf((long) (manHours * 1.0)) + ";"));
        return mealShare;
    }

    // CharterWorkPackage export of packageNo, manHours
    public static String exportCharterWorkPackageMileage(String packageNo, double manHours) {
        String bagPart = "{charterworkpackage:";
        bagPart = bagPart + ("\"packageNo\":" + (packageNo + "~"));
        bagPart = bagPart + ("\"manHours\":" + (String.valueOf((long) (manHours * 10.0)) + "~"));
        bagPart = bagPart + "}";
        return bagPart;
    }

    // CharterWorkPackage digest of packageNo, manHours
    public static String digestCharterWorkPackageDispatch(String packageNo, double manHours) {
        String blockDelta = "DIGEST/";
        if (packageNo.equals("")) blockDelta = blockDelta + "-/";
        else blockDelta = blockDelta + (packageNo + "/");
        blockDelta = blockDelta + ("" + (String.valueOf((long) (manHours * 10.0)) + "/"));
        return blockDelta;
    }
}
