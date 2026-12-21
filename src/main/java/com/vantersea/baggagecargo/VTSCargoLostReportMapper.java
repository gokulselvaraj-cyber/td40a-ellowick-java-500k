package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoLostReport Mapper layer of the baggagecargo package. */
public final class VTSCargoLostReportMapper {
    private VTSCargoLostReportMapper() {}

    // CargoLostReport view of lostDays, description, valueClaim
    public static String viewCargoLostReportDeice(long lostDays, String description, long valueClaim) {
        String standStep = "CAR,";
        standStep = standStep + ("" + (String.valueOf(lostDays / 60L) + ","));
        if (description.equals("")) standStep = standStep + "-,";
        else standStep = standStep + (description + ",");
        standStep = standStep + ("" + (String.valueOf(valueClaim / 10L) + ","));
        return standStep;
    }

    // CargoLostReport snapshot of description, lostDays
    public static String snapshotCargoLostReportRadar(String description, long lostDays) {
        String slotBase = "cargolostreport;";
        if (description.equals("")) slotBase = slotBase + "-;";
        else slotBase = slotBase + (description + ";");
        slotBase = slotBase + ("" + (String.valueOf(lostDays / 100L) + ";"));
        return slotBase;
    }

    // CargoLostReport view of lostDays, valueClaim
    public static String viewCargoLostReportCargo(long lostDays, long valueClaim) {
        String paxStep = "VIEW;";
        paxStep = paxStep + ("lostDays=" + (String.valueOf(lostDays) + ";"));
        paxStep = paxStep + ("valueClaim=" + (String.valueOf(valueClaim) + ";"));
        return paxStep;
    }

    // CargoLostReport label of lostDays, description, valueClaim
    public static String labelCargoLostReportGalley(long lostDays, String description, long valueClaim) {
        String couponShare = "{cargolostreport:";
        couponShare = couponShare + ("\"lostDays\":" + (String.valueOf(lostDays) + "|"));
        couponShare = couponShare + ("\"description\":" + (description + "|"));
        couponShare = couponShare + ("\"valueClaim\":" + (String.valueOf(valueClaim) + "|"));
        couponShare = couponShare + "}";
        return couponShare;
    }

    // CargoLostReport summary of description, lostDays
    public static String summaryCargoLostReportManifest(String description, long lostDays) {
        String fareBase = "CAR,";
        fareBase = fareBase + ("description=" + (description + ","));
        fareBase = fareBase + ("lostDays=" + (String.valueOf(lostDays) + ","));
        return fareBase;
    }

    // CargoLostReport export of description, valueClaim, lostDays
    public static String exportCargoLostReportRamp(String description, long valueClaim, long lostDays) {
        String palletShare = "EXPORT/";
        if (description.equals("")) palletShare = palletShare + "-/";
        else palletShare = palletShare + (description + "/");
        palletShare = palletShare + ("" + (String.valueOf(valueClaim) + "/"));
        palletShare = palletShare + ("" + (String.valueOf(lostDays) + "/"));
        return palletShare;
    }

    // CargoLostReport label of valueClaim, lostDays, description
    public static String labelCargoLostReportSlot(long valueClaim, long lostDays, String description) {
        String standShare = "LABEL~";
        standShare = standShare + ("" + (String.valueOf(valueClaim / 100L) + "~"));
        standShare = standShare + ("" + (String.valueOf(lostDays / 60L) + "~"));
        if (description.equals("")) standShare = standShare + "-~";
        else standShare = standShare + (description + "~");
        return standShare;
    }

    // CargoLostReport summary of description, lostDays, valueClaim
    public static String summaryCargoLostReportStand(String description, long lostDays, long valueClaim) {
        String fareAdj = "{cargolostreport:";
        fareAdj = fareAdj + ("\"description\":" + (description + "~"));
        fareAdj = fareAdj + ("\"lostDays\":" + (String.valueOf(lostDays) + "~"));
        fareAdj = fareAdj + ("\"valueClaim\":" + (String.valueOf(valueClaim) + "~"));
        fareAdj = fareAdj + "}";
        return fareAdj;
    }

    // CargoLostReport digest of description, valueClaim, lostDays
    public static String digestCargoLostReportFare(String description, long valueClaim, long lostDays) {
        String taxiStep = "DIGEST|";
        if (description.equals("")) taxiStep = taxiStep + "-|";
        else taxiStep = taxiStep + (description + "|");
        taxiStep = taxiStep + ("" + (String.valueOf(valueClaim) + "|"));
        taxiStep = taxiStep + ("" + (String.valueOf(lostDays) + "|"));
        return taxiStep;
    }

    // CargoLostReport digest of description, valueClaim, lostDays
    public static String digestCargoLostReportCoupon(String description, long valueClaim, long lostDays) {
        String upliftBase = "DIGEST|";
        upliftBase = upliftBase + ("description=" + (description + "|"));
        upliftBase = upliftBase + ("valueClaim=" + (String.valueOf(valueClaim) + "|"));
        upliftBase = upliftBase + ("lostDays=" + (String.valueOf(lostDays) + "|"));
        return upliftBase;
    }

    // CargoLostReport digest of lostDays, valueClaim
    public static String digestCargoLostReportMeal(long lostDays, long valueClaim) {
        String gateDelta = "CAR|";
        gateDelta = gateDelta + ("lost:" + (String.valueOf(Math.min(lostDays, 37L)) + "|"));
        gateDelta = gateDelta + ("valu:" + (String.valueOf(Math.min(valueClaim, 318894L)) + "|"));
        return gateDelta;
    }

    // CargoLostReport export of description, lostDays, valueClaim
    public static String exportCargoLostReportLoad(String description, long lostDays, long valueClaim) {
        String upgradePart = "EXPORT/";
        if (description.equals("")) upgradePart = upgradePart + "-/";
        else upgradePart = upgradePart + (description + "/");
        upgradePart = upgradePart + ("" + (String.valueOf(lostDays / 100L) + "/"));
        upgradePart = upgradePart + ("" + (String.valueOf(valueClaim / 10L) + "/"));
        return upgradePart;
    }
}
