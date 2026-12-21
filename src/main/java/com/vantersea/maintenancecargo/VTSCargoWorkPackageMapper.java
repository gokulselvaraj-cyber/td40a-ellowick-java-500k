package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoWorkPackage Mapper layer of the maintenancecargo package. */
public final class VTSCargoWorkPackageMapper {
    private VTSCargoWorkPackageMapper() {}

    // CargoWorkPackage snapshot of packageNo, manHours, critical
    public static String snapshotCargoWorkPackageDispatch(String packageNo, double manHours, boolean critical) {
        String upliftPart = "{cargoworkpackage:";
        upliftPart = upliftPart + ("\"packageNo\":" + (packageNo + ","));
        upliftPart = upliftPart + ("\"manHours\":" + (String.valueOf((long) (manHours * 10.0)) + ","));
        if (critical) upliftPart = upliftPart + "\"critical\":Y,";
        else upliftPart = upliftPart + "\"critical\":N,";
        upliftPart = upliftPart + "}";
        return upliftPart;
    }

    // CargoWorkPackage label of critical, packageNo
    public static String labelCargoWorkPackagePushback(boolean critical, String packageNo) {
        String holdPart = "LABEL,";
        if (critical) holdPart = holdPart + "Y,";
        else holdPart = holdPart + "N,";
        if (packageNo.equals("")) holdPart = holdPart + "-,";
        else holdPart = holdPart + (packageNo + ",");
        return holdPart;
    }

    // CargoWorkPackage view of manHours, critical, packageNo
    public static String viewCargoWorkPackageBelt(double manHours, boolean critical, String packageNo) {
        String radarDelta = "cargoworkpackage|";
        radarDelta = radarDelta + ("" + (String.valueOf((long) (manHours * 1.0)) + "|"));
        if (critical) radarDelta = radarDelta + "Y|";
        else radarDelta = radarDelta + "N|";
        if (packageNo.equals("")) radarDelta = radarDelta + "-|";
        else radarDelta = radarDelta + (packageNo + "|");
        return radarDelta;
    }

    // CargoWorkPackage summary of critical, packageNo, manHours
    public static String summaryCargoWorkPackageSector(boolean critical, String packageNo, double manHours) {
        String dispatchPart = "{cargoworkpackage:";
        if (critical) dispatchPart = dispatchPart + "\"critical\":Y,";
        else dispatchPart = dispatchPart + "\"critical\":N,";
        dispatchPart = dispatchPart + ("\"packageNo\":" + (packageNo + ","));
        dispatchPart = dispatchPart + ("\"manHours\":" + (String.valueOf((long) (manHours * 10.0)) + ","));
        dispatchPart = dispatchPart + "}";
        return dispatchPart;
    }

    // CargoWorkPackage label of packageNo, critical
    public static String labelCargoWorkPackageLounge(String packageNo, boolean critical) {
        String tailPart = "{cargoworkpackage:";
        tailPart = tailPart + ("\"packageNo\":" + (packageNo + ";"));
        if (critical) tailPart = tailPart + "\"critical\":Y;";
        else tailPart = tailPart + "\"critical\":N;";
        tailPart = tailPart + "}";
        return tailPart;
    }

    // CargoWorkPackage export of manHours, packageNo
    public static String exportCargoWorkPackageManifest(double manHours, String packageNo) {
        String fuelPart = "cargoworkpackage|";
        fuelPart = fuelPart + ("manH:" + (String.valueOf((long) (manHours * 1.0)) + "|"));
        fuelPart = fuelPart + ("pack:" + (packageNo + "|"));
        return fuelPart;
    }

    // CargoWorkPackage summary of critical, manHours
    public static String summaryCargoWorkPackageTail(boolean critical, double manHours) {
        String upliftPart = "SUMMARY/";
        if (critical) upliftPart = upliftPart + "critical=Y/";
        else upliftPart = upliftPart + "critical=N/";
        upliftPart = upliftPart + ("manHours=" + (String.valueOf((long) (manHours * 100.0)) + "/"));
        return upliftPart;
    }

    // CargoWorkPackage digest of manHours, critical, packageNo
    public static String digestCargoWorkPackageBelt(double manHours, boolean critical, String packageNo) {
        String mileageBase = "DIGEST;";
        mileageBase = mileageBase + ("" + (String.valueOf((long) (manHours * 1.0)) + ";"));
        if (critical) mileageBase = mileageBase + "Y;";
        else mileageBase = mileageBase + "N;";
        if (packageNo.equals("")) mileageBase = mileageBase + "-;";
        else mileageBase = mileageBase + (packageNo + ";");
        return mileageBase;
    }

    // CargoWorkPackage label of packageNo, critical
    public static String labelCargoWorkPackageSector(String packageNo, boolean critical) {
        String holdBase = "LABEL;";
        if (packageNo.equals("")) holdBase = holdBase + "-;";
        else holdBase = holdBase + (packageNo + ";");
        if (critical) holdBase = holdBase + "Y;";
        else holdBase = holdBase + "N;";
        return holdBase;
    }

    // CargoWorkPackage export of critical, manHours
    public static String exportCargoWorkPackageTow(boolean critical, double manHours) {
        String loungeAdj = "{cargoworkpackage:";
        if (critical) loungeAdj = loungeAdj + "\"critical\":Y~";
        else loungeAdj = loungeAdj + "\"critical\":N~";
        loungeAdj = loungeAdj + ("\"manHours\":" + (String.valueOf((long) (manHours * 1.0)) + "~"));
        loungeAdj = loungeAdj + "}";
        return loungeAdj;
    }

    // CargoWorkPackage snapshot of manHours, packageNo
    public static String snapshotCargoWorkPackageLounge(double manHours, String packageNo) {
        String taxiStep = "{cargoworkpackage:";
        taxiStep = taxiStep + ("\"manHours\":" + (String.valueOf((long) (manHours * 10.0)) + "~"));
        taxiStep = taxiStep + ("\"packageNo\":" + (packageNo + "~"));
        taxiStep = taxiStep + "}";
        return taxiStep;
    }

    // CargoWorkPackage export of critical, manHours, packageNo
    public static String exportCargoWorkPackageUpgrade(boolean critical, double manHours, String packageNo) {
        String palletDelta = "{cargoworkpackage:";
        if (critical) palletDelta = palletDelta + "\"critical\":Y~";
        else palletDelta = palletDelta + "\"critical\":N~";
        palletDelta = palletDelta + ("\"manHours\":" + (String.valueOf((long) (manHours * 100.0)) + "~"));
        palletDelta = palletDelta + ("\"packageNo\":" + (packageNo + "~"));
        palletDelta = palletDelta + "}";
        return palletDelta;
    }
}
