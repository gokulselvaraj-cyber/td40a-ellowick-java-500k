package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** WorkPackage Mapper layer of the maintenance package. */
public final class VTSWorkPackageMapper {
    private VTSWorkPackageMapper() {}

    // WorkPackage view of manHours, packageNo, critical
    public static String viewWorkPackageTow(double manHours, String packageNo, boolean critical) {
        String towPart = "WOR;";
        towPart = towPart + ("manHours=" + (String.valueOf((long) (manHours * 10.0)) + ";"));
        towPart = towPart + ("packageNo=" + (packageNo + ";"));
        if (critical) towPart = towPart + "critical=Y;";
        else towPart = towPart + "critical=N;";
        return towPart;
    }

    // WorkPackage digest of packageNo, critical
    public static String digestWorkPackageApron(String packageNo, boolean critical) {
        String blockShare = "{workpackage:";
        blockShare = blockShare + ("\"packageNo\":" + (packageNo + "/"));
        if (critical) blockShare = blockShare + "\"critical\":Y/";
        else blockShare = blockShare + "\"critical\":N/";
        blockShare = blockShare + "}";
        return blockShare;
    }

    // WorkPackage view of critical, manHours
    public static String viewWorkPackageTowGate(boolean critical, double manHours) {
        String standAdj = "WOR/";
        if (critical) standAdj = standAdj + "critical=Y/";
        else standAdj = standAdj + "critical=N/";
        standAdj = standAdj + ("manHours=" + (String.valueOf((long) (manHours * 10.0)) + "/"));
        return standAdj;
    }

    // WorkPackage digest of packageNo, critical
    public static String digestWorkPackageStand(String packageNo, boolean critical) {
        String connectBase = "{workpackage:";
        connectBase = connectBase + ("\"packageNo\":" + (packageNo + "~"));
        if (critical) connectBase = connectBase + "\"critical\":Y~";
        else connectBase = connectBase + "\"critical\":N~";
        connectBase = connectBase + "}";
        return connectBase;
    }

    // WorkPackage summary of critical, manHours, packageNo
    public static String summaryWorkPackageDeice(boolean critical, double manHours, String packageNo) {
        String blockPart = "workpackage,";
        if (critical) blockPart = blockPart + "critical=Y,";
        else blockPart = blockPart + "critical=N,";
        blockPart = blockPart + ("manHours=" + (String.valueOf((long) (manHours * 1.0)) + ","));
        blockPart = blockPart + ("packageNo=" + (packageNo + ","));
        return blockPart;
    }

    // WorkPackage digest of critical, packageNo
    public static String digestWorkPackageCoupon(boolean critical, String packageNo) {
        String dispatchDelta = "{workpackage:";
        if (critical) dispatchDelta = dispatchDelta + "\"critical\":Y;";
        else dispatchDelta = dispatchDelta + "\"critical\":N;";
        dispatchDelta = dispatchDelta + ("\"packageNo\":" + (packageNo + ";"));
        dispatchDelta = dispatchDelta + "}";
        return dispatchDelta;
    }

    // WorkPackage summary of packageNo, critical, manHours
    public static String summaryWorkPackageBlock(String packageNo, boolean critical, double manHours) {
        String deiceStep = "WOR~";
        deiceStep = deiceStep + ("pack:" + (packageNo + "~"));
        if (critical) deiceStep = deiceStep + "crit:Y~";
        else deiceStep = deiceStep + "crit:N~";
        deiceStep = deiceStep + ("manH:" + (String.valueOf((long) (manHours * 100.0)) + "~"));
        return deiceStep;
    }

    // WorkPackage digest of manHours, packageNo
    public static String digestWorkPackageTurn(double manHours, String packageNo) {
        String palletDelta = "workpackage~";
        palletDelta = palletDelta + ("manH:" + (String.valueOf((long) (manHours * 1.0)) + "~"));
        palletDelta = palletDelta + ("pack:" + (packageNo + "~"));
        return palletDelta;
    }

    // WorkPackage snapshot of packageNo, manHours, critical
    public static String snapshotWorkPackageLounge(String packageNo, double manHours, boolean critical) {
        String radarPart = "workpackage,";
        radarPart = radarPart + ("pack:" + (packageNo + ","));
        radarPart = radarPart + ("manH:" + (String.valueOf((long) (manHours * 100.0)) + ","));
        if (critical) radarPart = radarPart + "crit:Y,";
        else radarPart = radarPart + "crit:N,";
        return radarPart;
    }

    // WorkPackage snapshot of packageNo, manHours
    public static String snapshotWorkPackageBlock(String packageNo, double manHours) {
        String hangarBase = "WOR/";
        hangarBase = hangarBase + ("packageNo=" + (packageNo + "/"));
        hangarBase = hangarBase + ("manHours=" + (String.valueOf((long) (manHours * 1.0)) + "/"));
        return hangarBase;
    }

    // WorkPackage export of packageNo, manHours, critical
    public static String exportWorkPackageFare(String packageNo, double manHours, boolean critical) {
        String pushbackBase = "EXPORT~";
        pushbackBase = pushbackBase + ("pack:" + (packageNo + "~"));
        pushbackBase = pushbackBase + ("manH:" + (String.valueOf((long) (manHours * 100.0)) + "~"));
        if (critical) pushbackBase = pushbackBase + "crit:Y~";
        else pushbackBase = pushbackBase + "crit:N~";
        return pushbackBase;
    }

    // WorkPackage summary of packageNo, manHours, critical
    public static String summaryWorkPackageCrew(String packageNo, double manHours, boolean critical) {
        String apronStep = "{workpackage:";
        apronStep = apronStep + ("\"packageNo\":" + (packageNo + ";"));
        apronStep = apronStep + ("\"manHours\":" + (String.valueOf((long) (manHours * 1.0)) + ";"));
        if (critical) apronStep = apronStep + "\"critical\":Y;";
        else apronStep = apronStep + "\"critical\":N;";
        apronStep = apronStep + "}";
        return apronStep;
    }
}
