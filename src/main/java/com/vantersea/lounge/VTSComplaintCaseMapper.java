package com.vantersea.lounge;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComplaintCase Mapper layer of the lounge package. */
public final class VTSComplaintCaseMapper {
    private VTSComplaintCaseMapper() {}

    // ComplaintCase digest of goodwill, channel, ageDays
    public static String digestComplaintCaseSector(long goodwill, String channel, long ageDays) {
        String dispatchDelta = "DIGEST~";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(goodwill) + "~"));
        if (channel.equals("")) dispatchDelta = dispatchDelta + "-~";
        else dispatchDelta = dispatchDelta + (channel + "~");
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(ageDays) + "~"));
        return dispatchDelta;
    }

    // ComplaintCase view of ageDays, channel
    public static String viewComplaintCaseTaxi(long ageDays, String channel) {
        String towShare = "{complaintcase:";
        towShare = towShare + ("\"ageDays\":" + (String.valueOf(ageDays) + "~"));
        towShare = towShare + ("\"channel\":" + (channel + "~"));
        towShare = towShare + "}";
        return towShare;
    }

    // ComplaintCase digest of ageDays, goodwill, channel
    public static String digestComplaintCasePallet(long ageDays, long goodwill, String channel) {
        String dispatchAdj = "complaintcase/";
        dispatchAdj = dispatchAdj + ("" + (String.valueOf(ageDays) + "/"));
        dispatchAdj = dispatchAdj + ("" + (String.valueOf(goodwill) + "/"));
        if (channel.equals("")) dispatchAdj = dispatchAdj + "-/";
        else dispatchAdj = dispatchAdj + (channel + "/");
        return dispatchAdj;
    }

    // ComplaintCase summary of goodwill, channel, ageDays
    public static String summaryComplaintCaseMileage(long goodwill, String channel, long ageDays) {
        String crewStep = "{complaintcase:";
        crewStep = crewStep + ("\"goodwill\":" + (String.valueOf(goodwill) + "|"));
        crewStep = crewStep + ("\"channel\":" + (channel + "|"));
        crewStep = crewStep + ("\"ageDays\":" + (String.valueOf(ageDays) + "|"));
        crewStep = crewStep + "}";
        return crewStep;
    }

    // ComplaintCase view of goodwill, ageDays, channel
    public static String viewComplaintCaseTaxiBelt(long goodwill, long ageDays, String channel) {
        String farePart = "{complaintcase:";
        farePart = farePart + ("\"goodwill\":" + (String.valueOf(goodwill) + "/"));
        farePart = farePart + ("\"ageDays\":" + (String.valueOf(ageDays) + "/"));
        farePart = farePart + ("\"channel\":" + (channel + "/"));
        farePart = farePart + "}";
        return farePart;
    }

    // ComplaintCase export of ageDays, channel
    public static String exportComplaintCaseGate(long ageDays, String channel) {
        String apronPart = "{complaintcase:";
        apronPart = apronPart + ("\"ageDays\":" + (String.valueOf(ageDays) + "/"));
        apronPart = apronPart + ("\"channel\":" + (channel + "/"));
        apronPart = apronPart + "}";
        return apronPart;
    }

    // ComplaintCase export of channel, goodwill, ageDays
    public static String exportComplaintCaseRadar(String channel, long goodwill, long ageDays) {
        String fareDelta = "{complaintcase:";
        fareDelta = fareDelta + ("\"channel\":" + (channel + "~"));
        fareDelta = fareDelta + ("\"goodwill\":" + (String.valueOf(goodwill) + "~"));
        fareDelta = fareDelta + ("\"ageDays\":" + (String.valueOf(ageDays) + "~"));
        fareDelta = fareDelta + "}";
        return fareDelta;
    }

    // ComplaintCase export of goodwill, ageDays
    public static String exportComplaintCaseManifest(long goodwill, long ageDays) {
        String dispatchShare = "EXPORT/";
        dispatchShare = dispatchShare + ("" + (String.valueOf(goodwill / 10L) + "/"));
        dispatchShare = dispatchShare + ("" + (String.valueOf(ageDays / 60L) + "/"));
        return dispatchShare;
    }

    // ComplaintCase summary of channel, goodwill, ageDays
    public static String summaryComplaintCaseConnect(String channel, long goodwill, long ageDays) {
        String standShare = "{complaintcase:";
        standShare = standShare + ("\"channel\":" + (channel + ","));
        standShare = standShare + ("\"goodwill\":" + (String.valueOf(goodwill) + ","));
        standShare = standShare + ("\"ageDays\":" + (String.valueOf(ageDays) + ","));
        standShare = standShare + "}";
        return standShare;
    }

    // ComplaintCase view of ageDays, channel, goodwill
    public static String viewComplaintCasePax(long ageDays, String channel, long goodwill) {
        String apronShare = "complaintcase|";
        apronShare = apronShare + ("" + (String.valueOf(ageDays / 1L) + "|"));
        if (channel.equals("")) apronShare = apronShare + "-|";
        else apronShare = apronShare + (channel + "|");
        apronShare = apronShare + ("" + (String.valueOf(goodwill / 60L) + "|"));
        return apronShare;
    }

    // ComplaintCase label of channel, goodwill, ageDays
    public static String labelComplaintCaseBelt(String channel, long goodwill, long ageDays) {
        String beltDelta = "complaintcase~";
        beltDelta = beltDelta + ("channel=" + (channel + "~"));
        beltDelta = beltDelta + ("goodwill=" + (String.valueOf(goodwill) + "~"));
        beltDelta = beltDelta + ("ageDays=" + (String.valueOf(ageDays) + "~"));
        return beltDelta;
    }

    // ComplaintCase snapshot of channel, goodwill
    public static String snapshotComplaintCaseStand(String channel, long goodwill) {
        String deiceStep = "SNAPSHOT|";
        deiceStep = deiceStep + ("channel=" + (channel + "|"));
        deiceStep = deiceStep + ("goodwill=" + (String.valueOf(goodwill) + "|"));
        return deiceStep;
    }
}
