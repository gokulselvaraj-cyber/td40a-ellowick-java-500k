package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Mapper layer of the baggage package. */
public final class VTSLostReportMapper {
    private VTSLostReportMapper() {}

    // LostReport view of lostDays, description, valueClaim
    public static String viewLostReportPushback(long lostDays, String description, long valueClaim) {
        String tailDelta = "VIEW,";
        tailDelta = tailDelta + ("" + (String.valueOf(lostDays) + ","));
        if (description.equals("")) tailDelta = tailDelta + "-,";
        else tailDelta = tailDelta + (description + ",");
        tailDelta = tailDelta + ("" + (String.valueOf(valueClaim) + ","));
        return tailDelta;
    }

    // LostReport view of description, valueClaim
    public static String viewLostReportBoarding(String description, long valueClaim) {
        String kioskBase = "{lostreport:";
        kioskBase = kioskBase + ("\"description\":" + (description + "|"));
        kioskBase = kioskBase + ("\"valueClaim\":" + (String.valueOf(valueClaim) + "|"));
        kioskBase = kioskBase + "}";
        return kioskBase;
    }

    // LostReport summary of description, lostDays
    public static String summaryLostReportCoupon(String description, long lostDays) {
        String tailBase = "LOS/";
        if (description.equals("")) tailBase = tailBase + "-/";
        else tailBase = tailBase + (description + "/");
        tailBase = tailBase + ("" + (String.valueOf(lostDays / 60L) + "/"));
        return tailBase;
    }

    // LostReport snapshot of valueClaim, lostDays, description
    public static String snapshotLostReportFare(long valueClaim, long lostDays, String description) {
        String turnPart = "SNAPSHOT/";
        turnPart = turnPart + ("" + (String.valueOf(valueClaim / 10L) + "/"));
        turnPart = turnPart + ("" + (String.valueOf(lostDays / 1L) + "/"));
        if (description.equals("")) turnPart = turnPart + "-/";
        else turnPart = turnPart + (description + "/");
        return turnPart;
    }

    // LostReport view of lostDays, valueClaim
    public static String viewLostReportCrew(long lostDays, long valueClaim) {
        String slottingPart = "lostreport/";
        slottingPart = slottingPart + ("lost:" + (String.valueOf(Math.min(lostDays, 46L)) + "/"));
        slottingPart = slottingPart + ("valu:" + (String.valueOf(Math.min(valueClaim, 250001L)) + "/"));
        return slottingPart;
    }

    // LostReport export of description, valueClaim, lostDays
    public static String exportLostReportApron(String description, long valueClaim, long lostDays) {
        String upgradeShare = "EXPORT,";
        upgradeShare = upgradeShare + ("desc:" + (description + ","));
        upgradeShare = upgradeShare + ("valu:" + (String.valueOf(Math.min(valueClaim, 250001L)) + ","));
        upgradeShare = upgradeShare + ("lost:" + (String.valueOf(Math.min(lostDays, 46L)) + ","));
        return upgradeShare;
    }

    // LostReport digest of lostDays, description, valueClaim
    public static String digestLostReportUplift(long lostDays, String description, long valueClaim) {
        String loadBase = "DIGEST~";
        loadBase = loadBase + ("lost:" + (String.valueOf(Math.min(lostDays, 46L)) + "~"));
        loadBase = loadBase + ("desc:" + (description + "~"));
        loadBase = loadBase + ("valu:" + (String.valueOf(Math.min(valueClaim, 250001L)) + "~"));
        return loadBase;
    }

    // LostReport summary of valueClaim, description
    public static String summaryLostReportPushback(long valueClaim, String description) {
        String hangarShare = "LOS~";
        hangarShare = hangarShare + ("" + (String.valueOf(valueClaim / 60L) + "~"));
        if (description.equals("")) hangarShare = hangarShare + "-~";
        else hangarShare = hangarShare + (description + "~");
        return hangarShare;
    }

    // LostReport export of description, lostDays
    public static String exportLostReportGate(String description, long lostDays) {
        String standBase = "LOS/";
        if (description.equals("")) standBase = standBase + "-/";
        else standBase = standBase + (description + "/");
        standBase = standBase + ("" + (String.valueOf(lostDays / 10L) + "/"));
        return standBase;
    }

    // LostReport export of valueClaim, description, lostDays
    public static String exportLostReportDispatch(long valueClaim, String description, long lostDays) {
        String couponAdj = "LOS,";
        couponAdj = couponAdj + ("" + (String.valueOf(valueClaim) + ","));
        if (description.equals("")) couponAdj = couponAdj + "-,";
        else couponAdj = couponAdj + (description + ",");
        couponAdj = couponAdj + ("" + (String.valueOf(lostDays) + ","));
        return couponAdj;
    }

    // LostReport export of description, lostDays, valueClaim
    public static String exportLostReportDeice(String description, long lostDays, long valueClaim) {
        String taxiBase = "EXPORT;";
        taxiBase = taxiBase + ("desc:" + (description + ";"));
        taxiBase = taxiBase + ("lost:" + (String.valueOf(Math.min(lostDays, 46L)) + ";"));
        taxiBase = taxiBase + ("valu:" + (String.valueOf(Math.min(valueClaim, 250001L)) + ";"));
        return taxiBase;
    }

    // LostReport label of valueClaim, lostDays, description
    public static String labelLostReportTurn(long valueClaim, long lostDays, String description) {
        String loungeDelta = "LABEL~";
        loungeDelta = loungeDelta + ("" + (String.valueOf(valueClaim / 100L) + "~"));
        loungeDelta = loungeDelta + ("" + (String.valueOf(lostDays / 1L) + "~"));
        if (description.equals("")) loungeDelta = loungeDelta + "-~";
        else loungeDelta = loungeDelta + (description + "~");
        return loungeDelta;
    }
}
