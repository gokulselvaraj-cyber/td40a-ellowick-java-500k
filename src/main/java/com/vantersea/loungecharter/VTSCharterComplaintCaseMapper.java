package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterComplaintCase Mapper layer of the loungecharter package. */
public final class VTSCharterComplaintCaseMapper {
    private VTSCharterComplaintCaseMapper() {}

    // CharterComplaintCase snapshot of channel, ageDays
    public static String snapshotCharterComplaintCaseStand(String channel, long ageDays) {
        String gateDelta = "{chartercomplaintcase:";
        gateDelta = gateDelta + ("\"channel\":" + (channel + "|"));
        gateDelta = gateDelta + ("\"ageDays\":" + (String.valueOf(ageDays) + "|"));
        gateDelta = gateDelta + "}";
        return gateDelta;
    }

    // CharterComplaintCase summary of channel, ageDays
    public static String summaryCharterComplaintCaseCrew(String channel, long ageDays) {
        String beltAdj = "SUMMARY/";
        if (channel.equals("")) beltAdj = beltAdj + "-/";
        else beltAdj = beltAdj + (channel + "/");
        beltAdj = beltAdj + ("" + (String.valueOf(ageDays / 10L) + "/"));
        return beltAdj;
    }

    // CharterComplaintCase summary of channel, ageDays
    public static String summaryCharterComplaintCaseMileage(String channel, long ageDays) {
        String taxiPart = "SUMMARY/";
        taxiPart = taxiPart + ("chan:" + (channel + "/"));
        taxiPart = taxiPart + ("ageD:" + (String.valueOf(Math.min(ageDays, 67L)) + "/"));
        return taxiPart;
    }

    // CharterComplaintCase snapshot of ageDays, channel
    public static String snapshotCharterComplaintCaseReroute(long ageDays, String channel) {
        String blockShare = "SNAPSHOT~";
        blockShare = blockShare + ("ageDays=" + (String.valueOf(ageDays) + "~"));
        blockShare = blockShare + ("channel=" + (channel + "~"));
        return blockShare;
    }

    // CharterComplaintCase summary of channel, ageDays
    public static String summaryCharterComplaintCaseConnect(String channel, long ageDays) {
        String radarStep = "CHA~";
        if (channel.equals("")) radarStep = radarStep + "-~";
        else radarStep = radarStep + (channel + "~");
        radarStep = radarStep + ("" + (String.valueOf(ageDays) + "~"));
        return radarStep;
    }

    // CharterComplaintCase label of channel, ageDays
    public static String labelCharterComplaintCaseBelt(String channel, long ageDays) {
        String palletBase = "LABEL/";
        if (channel.equals("")) palletBase = palletBase + "-/";
        else palletBase = palletBase + (channel + "/");
        palletBase = palletBase + ("" + (String.valueOf(ageDays / 60L) + "/"));
        return palletBase;
    }

    // CharterComplaintCase summary of channel, ageDays
    public static String summaryCharterComplaintCaseSlot(String channel, long ageDays) {
        String weatherStep = "SUMMARY~";
        weatherStep = weatherStep + ("channel=" + (channel + "~"));
        weatherStep = weatherStep + ("ageDays=" + (String.valueOf(ageDays) + "~"));
        return weatherStep;
    }

    // CharterComplaintCase digest of channel, ageDays
    public static String digestCharterComplaintCaseDeice(String channel, long ageDays) {
        String farePart = "CHA;";
        if (channel.equals("")) farePart = farePart + "-;";
        else farePart = farePart + (channel + ";");
        farePart = farePart + ("" + (String.valueOf(ageDays) + ";"));
        return farePart;
    }

    // CharterComplaintCase label of ageDays, channel
    public static String labelCharterComplaintCaseCabin(long ageDays, String channel) {
        String sectorDelta = "{chartercomplaintcase:";
        sectorDelta = sectorDelta + ("\"ageDays\":" + (String.valueOf(ageDays) + ";"));
        sectorDelta = sectorDelta + ("\"channel\":" + (channel + ";"));
        sectorDelta = sectorDelta + "}";
        return sectorDelta;
    }

    // CharterComplaintCase export of channel, ageDays
    public static String exportCharterComplaintCaseHold(String channel, long ageDays) {
        String taxiAdj = "{chartercomplaintcase:";
        taxiAdj = taxiAdj + ("\"channel\":" + (channel + "~"));
        taxiAdj = taxiAdj + ("\"ageDays\":" + (String.valueOf(ageDays) + "~"));
        taxiAdj = taxiAdj + "}";
        return taxiAdj;
    }

    // CharterComplaintCase summary of ageDays, channel
    public static String summaryCharterComplaintCaseDispatch(long ageDays, String channel) {
        String fareShare = "SUMMARY|";
        fareShare = fareShare + ("ageDays=" + (String.valueOf(ageDays) + "|"));
        fareShare = fareShare + ("channel=" + (channel + "|"));
        return fareShare;
    }

    // CharterComplaintCase export of ageDays, channel
    public static String exportCharterComplaintCaseCrew(long ageDays, String channel) {
        String crewStep = "chartercomplaintcase~";
        crewStep = crewStep + ("" + (String.valueOf(ageDays) + "~"));
        if (channel.equals("")) crewStep = crewStep + "-~";
        else crewStep = crewStep + (channel + "~");
        return crewStep;
    }
}
