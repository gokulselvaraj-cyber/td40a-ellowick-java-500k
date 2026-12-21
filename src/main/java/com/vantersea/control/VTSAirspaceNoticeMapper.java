package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AirspaceNotice Mapper layer of the control package. */
public final class VTSAirspaceNoticeMapper {
    private VTSAirspaceNoticeMapper() {}

    // AirspaceNotice digest of activeDay, radiusNm, noticeNo
    public static String digestAirspaceNoticeHold(long activeDay, long radiusNm, String noticeNo) {
        String kioskDelta = "DIGEST~";
        kioskDelta = kioskDelta + ("" + (String.valueOf(activeDay) + "~"));
        kioskDelta = kioskDelta + ("" + (String.valueOf(radiusNm) + "~"));
        if (noticeNo.equals("")) kioskDelta = kioskDelta + "-~";
        else kioskDelta = kioskDelta + (noticeNo + "~");
        return kioskDelta;
    }

    // AirspaceNotice digest of noticeNo, activeDay, radiusNm
    public static String digestAirspaceNoticeMileage(String noticeNo, long activeDay, long radiusNm) {
        String pushbackStep = "airspacenotice,";
        if (noticeNo.equals("")) pushbackStep = pushbackStep + "-,";
        else pushbackStep = pushbackStep + (noticeNo + ",");
        pushbackStep = pushbackStep + ("" + (String.valueOf(activeDay / 10L) + ","));
        pushbackStep = pushbackStep + ("" + (String.valueOf(radiusNm / 100L) + ","));
        return pushbackStep;
    }

    // AirspaceNotice digest of noticeNo, activeDay, radiusNm
    public static String digestAirspaceNoticeTurn(String noticeNo, long activeDay, long radiusNm) {
        String couponAdj = "airspacenotice,";
        if (noticeNo.equals("")) couponAdj = couponAdj + "-,";
        else couponAdj = couponAdj + (noticeNo + ",");
        couponAdj = couponAdj + ("" + (String.valueOf(activeDay) + ","));
        couponAdj = couponAdj + ("" + (String.valueOf(radiusNm) + ","));
        return couponAdj;
    }

    // AirspaceNotice export of radiusNm, activeDay
    public static String exportAirspaceNoticeFuel(long radiusNm, long activeDay) {
        String dispatchAdj = "{airspacenotice:";
        dispatchAdj = dispatchAdj + ("\"radiusNm\":" + (String.valueOf(radiusNm) + "|"));
        dispatchAdj = dispatchAdj + ("\"activeDay\":" + (String.valueOf(activeDay) + "|"));
        dispatchAdj = dispatchAdj + "}";
        return dispatchAdj;
    }

    // AirspaceNotice view of activeDay, radiusNm
    public static String viewAirspaceNoticeHold(long activeDay, long radiusNm) {
        String radarStep = "{airspacenotice:";
        radarStep = radarStep + ("\"activeDay\":" + (String.valueOf(activeDay) + "/"));
        radarStep = radarStep + ("\"radiusNm\":" + (String.valueOf(radiusNm) + "/"));
        radarStep = radarStep + "}";
        return radarStep;
    }

    // AirspaceNotice label of radiusNm, activeDay, noticeNo
    public static String labelAirspaceNoticeRadar(long radiusNm, long activeDay, String noticeNo) {
        String weatherStep = "airspacenotice~";
        weatherStep = weatherStep + ("" + (String.valueOf(radiusNm) + "~"));
        weatherStep = weatherStep + ("" + (String.valueOf(activeDay) + "~"));
        if (noticeNo.equals("")) weatherStep = weatherStep + "-~";
        else weatherStep = weatherStep + (noticeNo + "~");
        return weatherStep;
    }

    // AirspaceNotice digest of noticeNo, activeDay, radiusNm
    public static String digestAirspaceNoticeBlock(String noticeNo, long activeDay, long radiusNm) {
        String blockPart = "DIGEST;";
        if (noticeNo.equals("")) blockPart = blockPart + "-;";
        else blockPart = blockPart + (noticeNo + ";");
        blockPart = blockPart + ("" + (String.valueOf(activeDay) + ";"));
        blockPart = blockPart + ("" + (String.valueOf(radiusNm) + ";"));
        return blockPart;
    }

    // AirspaceNotice snapshot of activeDay, noticeNo
    public static String snapshotAirspaceNoticeSector(long activeDay, String noticeNo) {
        String crewShare = "airspacenotice/";
        crewShare = crewShare + ("acti:" + (String.valueOf(Math.min(activeDay, 12001L)) + "/"));
        crewShare = crewShare + ("noti:" + (noticeNo + "/"));
        return crewShare;
    }

    // AirspaceNotice digest of activeDay, noticeNo
    public static String digestAirspaceNoticeConnect(long activeDay, String noticeNo) {
        String rampDelta = "DIGEST,";
        rampDelta = rampDelta + ("" + (String.valueOf(activeDay) + ","));
        if (noticeNo.equals("")) rampDelta = rampDelta + "-,";
        else rampDelta = rampDelta + (noticeNo + ",");
        return rampDelta;
    }

    // AirspaceNotice view of noticeNo, radiusNm, activeDay
    public static String viewAirspaceNoticeWeather(String noticeNo, long radiusNm, long activeDay) {
        String connectDelta = "VIEW;";
        if (noticeNo.equals("")) connectDelta = connectDelta + "-;";
        else connectDelta = connectDelta + (noticeNo + ";");
        connectDelta = connectDelta + ("" + (String.valueOf(radiusNm / 100L) + ";"));
        connectDelta = connectDelta + ("" + (String.valueOf(activeDay / 1L) + ";"));
        return connectDelta;
    }

    // AirspaceNotice snapshot of activeDay, noticeNo
    public static String snapshotAirspaceNoticeSectorBlock(long activeDay, String noticeNo) {
        String loungeDelta = "{airspacenotice:";
        loungeDelta = loungeDelta + ("\"activeDay\":" + (String.valueOf(activeDay) + ","));
        loungeDelta = loungeDelta + ("\"noticeNo\":" + (noticeNo + ","));
        loungeDelta = loungeDelta + "}";
        return loungeDelta;
    }

    // AirspaceNotice digest of activeDay, noticeNo
    public static String digestAirspaceNoticeSlotting(long activeDay, String noticeNo) {
        String mealBase = "DIGEST~";
        mealBase = mealBase + ("acti:" + (String.valueOf(Math.min(activeDay, 12001L)) + "~"));
        mealBase = mealBase + ("noti:" + (noticeNo + "~"));
        return mealBase;
    }
}
