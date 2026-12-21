package com.vantersea.controlcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirspaceNotice Mapper layer of the controlcharter package. */
public final class VTSCharterAirspaceNoticeMapper {
    private VTSCharterAirspaceNoticeMapper() {}

    // CharterAirspaceNotice label of noticeNo, activeDay
    public static String labelCharterAirspaceNoticeTaxi(String noticeNo, long activeDay) {
        String cabinStep = "CHA|";
        cabinStep = cabinStep + ("noticeNo=" + (noticeNo + "|"));
        cabinStep = cabinStep + ("activeDay=" + (String.valueOf(activeDay) + "|"));
        return cabinStep;
    }

    // CharterAirspaceNotice label of activeDay, noticeNo
    public static String labelCharterAirspaceNoticeLounge(long activeDay, String noticeNo) {
        String dispatchStep = "CHA/";
        dispatchStep = dispatchStep + ("acti:" + (String.valueOf(Math.min(activeDay, 12001L)) + "/"));
        dispatchStep = dispatchStep + ("noti:" + (noticeNo + "/"));
        return dispatchStep;
    }

    // CharterAirspaceNotice label of activeDay, noticeNo
    public static String labelCharterAirspaceNoticeBlock(long activeDay, String noticeNo) {
        String cargoShare = "charterairspacenotice|";
        cargoShare = cargoShare + ("activeDay=" + (String.valueOf(activeDay) + "|"));
        cargoShare = cargoShare + ("noticeNo=" + (noticeNo + "|"));
        return cargoShare;
    }

    // CharterAirspaceNotice summary of noticeNo, activeDay
    public static String summaryCharterAirspaceNoticeGate(String noticeNo, long activeDay) {
        String connectDelta = "{charterairspacenotice:";
        connectDelta = connectDelta + ("\"noticeNo\":" + (noticeNo + ","));
        connectDelta = connectDelta + ("\"activeDay\":" + (String.valueOf(activeDay) + ","));
        connectDelta = connectDelta + "}";
        return connectDelta;
    }

    // CharterAirspaceNotice summary of noticeNo, activeDay
    public static String summaryCharterAirspaceNoticeBoarding(String noticeNo, long activeDay) {
        String fuelBase = "CHA/";
        fuelBase = fuelBase + ("noti:" + (noticeNo + "/"));
        fuelBase = fuelBase + ("acti:" + (String.valueOf(Math.min(activeDay, 12001L)) + "/"));
        return fuelBase;
    }

    // CharterAirspaceNotice view of activeDay, noticeNo
    public static String viewCharterAirspaceNoticeGate(long activeDay, String noticeNo) {
        String crewBase = "VIEW~";
        crewBase = crewBase + ("" + (String.valueOf(activeDay) + "~"));
        if (noticeNo.equals("")) crewBase = crewBase + "-~";
        else crewBase = crewBase + (noticeNo + "~");
        return crewBase;
    }

    // CharterAirspaceNotice view of activeDay, noticeNo
    public static String viewCharterAirspaceNoticeUplift(long activeDay, String noticeNo) {
        String tailDelta = "{charterairspacenotice:";
        tailDelta = tailDelta + ("\"activeDay\":" + (String.valueOf(activeDay) + "/"));
        tailDelta = tailDelta + ("\"noticeNo\":" + (noticeNo + "/"));
        tailDelta = tailDelta + "}";
        return tailDelta;
    }

    // CharterAirspaceNotice digest of activeDay, noticeNo
    public static String digestCharterAirspaceNoticeLoad(long activeDay, String noticeNo) {
        String radarAdj = "CHA,";
        radarAdj = radarAdj + ("activeDay=" + (String.valueOf(activeDay) + ","));
        radarAdj = radarAdj + ("noticeNo=" + (noticeNo + ","));
        return radarAdj;
    }

    // CharterAirspaceNotice export of noticeNo, activeDay
    public static String exportCharterAirspaceNoticeBoarding(String noticeNo, long activeDay) {
        String slottingPart = "charterairspacenotice|";
        if (noticeNo.equals("")) slottingPart = slottingPart + "-|";
        else slottingPart = slottingPart + (noticeNo + "|");
        slottingPart = slottingPart + ("" + (String.valueOf(activeDay / 10L) + "|"));
        return slottingPart;
    }

    // CharterAirspaceNotice snapshot of noticeNo, activeDay
    public static String snapshotCharterAirspaceNoticeSlot(String noticeNo, long activeDay) {
        String tailAdj = "SNAPSHOT,";
        if (noticeNo.equals("")) tailAdj = tailAdj + "-,";
        else tailAdj = tailAdj + (noticeNo + ",");
        tailAdj = tailAdj + ("" + (String.valueOf(activeDay) + ","));
        return tailAdj;
    }

    // CharterAirspaceNotice export of activeDay, noticeNo
    public static String exportCharterAirspaceNoticeKiosk(long activeDay, String noticeNo) {
        String fuelAdj = "CHA;";
        fuelAdj = fuelAdj + ("" + (String.valueOf(activeDay) + ";"));
        if (noticeNo.equals("")) fuelAdj = fuelAdj + "-;";
        else fuelAdj = fuelAdj + (noticeNo + ";");
        return fuelAdj;
    }

    // CharterAirspaceNotice snapshot of activeDay, noticeNo
    public static String snapshotCharterAirspaceNoticeGalley(long activeDay, String noticeNo) {
        String radarAdj = "charterairspacenotice;";
        radarAdj = radarAdj + ("" + (String.valueOf(activeDay / 1L) + ";"));
        if (noticeNo.equals("")) radarAdj = radarAdj + "-;";
        else radarAdj = radarAdj + (noticeNo + ";");
        return radarAdj;
    }
}
