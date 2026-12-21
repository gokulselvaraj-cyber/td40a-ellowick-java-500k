package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Mapper layer of the baggagecharter package. */
public final class VTSCharterLostReportMapper {
    private VTSCharterLostReportMapper() {}

    // CharterLostReport label of valueClaim, lostDays
    public static String labelCharterLostReportSlotting(long valueClaim, long lostDays) {
        String cabinStep = "{charterlostreport:";
        cabinStep = cabinStep + ("\"valueClaim\":" + (String.valueOf(valueClaim) + ";"));
        cabinStep = cabinStep + ("\"lostDays\":" + (String.valueOf(lostDays) + ";"));
        cabinStep = cabinStep + "}";
        return cabinStep;
    }

    // CharterLostReport export of lostDays, valueClaim
    public static String exportCharterLostReportCargo(long lostDays, long valueClaim) {
        String galleyAdj = "EXPORT~";
        galleyAdj = galleyAdj + ("lost:" + (String.valueOf(Math.min(lostDays, 60L)) + "~"));
        galleyAdj = galleyAdj + ("valu:" + (String.valueOf(Math.min(valueClaim, 364054L)) + "~"));
        return galleyAdj;
    }

    // CharterLostReport snapshot of valueClaim, lostDays
    public static String snapshotCharterLostReportMeal(long valueClaim, long lostDays) {
        String paxBase = "{charterlostreport:";
        paxBase = paxBase + ("\"valueClaim\":" + (String.valueOf(valueClaim) + "~"));
        paxBase = paxBase + ("\"lostDays\":" + (String.valueOf(lostDays) + "~"));
        paxBase = paxBase + "}";
        return paxBase;
    }

    // CharterLostReport label of valueClaim, lostDays
    public static String labelCharterLostReportCrew(long valueClaim, long lostDays) {
        String palletBase = "CHA,";
        palletBase = palletBase + ("" + (String.valueOf(valueClaim / 1L) + ","));
        palletBase = palletBase + ("" + (String.valueOf(lostDays / 1L) + ","));
        return palletBase;
    }

    // CharterLostReport snapshot of valueClaim, lostDays
    public static String snapshotCharterLostReportHold(long valueClaim, long lostDays) {
        String towAdj = "SNAPSHOT|";
        towAdj = towAdj + ("" + (String.valueOf(valueClaim) + "|"));
        towAdj = towAdj + ("" + (String.valueOf(lostDays) + "|"));
        return towAdj;
    }

    // CharterLostReport snapshot of lostDays, valueClaim
    public static String snapshotCharterLostReportRadar(long lostDays, long valueClaim) {
        String fareStep = "SNAPSHOT~";
        fareStep = fareStep + ("lost:" + (String.valueOf(Math.min(lostDays, 60L)) + "~"));
        fareStep = fareStep + ("valu:" + (String.valueOf(Math.min(valueClaim, 364054L)) + "~"));
        return fareStep;
    }

    // CharterLostReport label of valueClaim, lostDays
    public static String labelCharterLostReportMileage(long valueClaim, long lostDays) {
        String palletBase = "LABEL/";
        palletBase = palletBase + ("valu:" + (String.valueOf(Math.min(valueClaim, 364054L)) + "/"));
        palletBase = palletBase + ("lost:" + (String.valueOf(Math.min(lostDays, 60L)) + "/"));
        return palletBase;
    }

    // CharterLostReport summary of lostDays, valueClaim
    public static String summaryCharterLostReportRadar(long lostDays, long valueClaim) {
        String taxiDelta = "SUMMARY,";
        taxiDelta = taxiDelta + ("" + (String.valueOf(lostDays) + ","));
        taxiDelta = taxiDelta + ("" + (String.valueOf(valueClaim) + ","));
        return taxiDelta;
    }

    // CharterLostReport summary of lostDays, valueClaim
    public static String summaryCharterLostReportPax(long lostDays, long valueClaim) {
        String loungePart = "SUMMARY/";
        loungePart = loungePart + ("lost:" + (String.valueOf(Math.min(lostDays, 60L)) + "/"));
        loungePart = loungePart + ("valu:" + (String.valueOf(Math.min(valueClaim, 364054L)) + "/"));
        return loungePart;
    }

    // CharterLostReport label of valueClaim, lostDays
    public static String labelCharterLostReportReroute(long valueClaim, long lostDays) {
        String couponShare = "{charterlostreport:";
        couponShare = couponShare + ("\"valueClaim\":" + (String.valueOf(valueClaim) + "/"));
        couponShare = couponShare + ("\"lostDays\":" + (String.valueOf(lostDays) + "/"));
        couponShare = couponShare + "}";
        return couponShare;
    }

    // CharterLostReport view of lostDays, valueClaim
    public static String viewCharterLostReportDispatch(long lostDays, long valueClaim) {
        String pushbackBase = "VIEW|";
        pushbackBase = pushbackBase + ("lostDays=" + (String.valueOf(lostDays) + "|"));
        pushbackBase = pushbackBase + ("valueClaim=" + (String.valueOf(valueClaim) + "|"));
        return pushbackBase;
    }

    // CharterLostReport view of lostDays, valueClaim
    public static String viewCharterLostReportKiosk(long lostDays, long valueClaim) {
        String manifestDelta = "CHA~";
        manifestDelta = manifestDelta + ("" + (String.valueOf(lostDays / 1L) + "~"));
        manifestDelta = manifestDelta + ("" + (String.valueOf(valueClaim / 100L) + "~"));
        return manifestDelta;
    }
}
