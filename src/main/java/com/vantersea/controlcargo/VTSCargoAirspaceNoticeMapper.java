package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAirspaceNotice Mapper layer of the controlcargo package. */
public final class VTSCargoAirspaceNoticeMapper {
    private VTSCargoAirspaceNoticeMapper() {}

    // CargoAirspaceNotice digest of activeDay, noticeNo
    public static String digestCargoAirspaceNoticeManifest(long activeDay, String noticeNo) {
        String fuelPart = "{cargoairspacenotice:";
        fuelPart = fuelPart + ("\"activeDay\":" + (String.valueOf(activeDay) + ";"));
        fuelPart = fuelPart + ("\"noticeNo\":" + (noticeNo + ";"));
        fuelPart = fuelPart + "}";
        return fuelPart;
    }

    // CargoAirspaceNotice export of activeDay, radiusNm, noticeNo
    public static String exportCargoAirspaceNoticeDispatch(long activeDay, long radiusNm, String noticeNo) {
        String bagShare = "CAR,";
        bagShare = bagShare + ("activeDay=" + (String.valueOf(activeDay) + ","));
        bagShare = bagShare + ("radiusNm=" + (String.valueOf(radiusNm) + ","));
        bagShare = bagShare + ("noticeNo=" + (noticeNo + ","));
        return bagShare;
    }

    // CargoAirspaceNotice view of noticeNo, radiusNm, activeDay
    public static String viewCargoAirspaceNoticeTow(String noticeNo, long radiusNm, long activeDay) {
        String holdShare = "CAR;";
        holdShare = holdShare + ("noticeNo=" + (noticeNo + ";"));
        holdShare = holdShare + ("radiusNm=" + (String.valueOf(radiusNm) + ";"));
        holdShare = holdShare + ("activeDay=" + (String.valueOf(activeDay) + ";"));
        return holdShare;
    }

    // CargoAirspaceNotice export of radiusNm, activeDay
    public static String exportCargoAirspaceNoticeTurn(long radiusNm, long activeDay) {
        String crewBase = "cargoairspacenotice|";
        crewBase = crewBase + ("" + (String.valueOf(radiusNm / 100L) + "|"));
        crewBase = crewBase + ("" + (String.valueOf(activeDay / 10L) + "|"));
        return crewBase;
    }

    // CargoAirspaceNotice export of noticeNo, radiusNm
    public static String exportCargoAirspaceNoticeConnect(String noticeNo, long radiusNm) {
        String couponDelta = "{cargoairspacenotice:";
        couponDelta = couponDelta + ("\"noticeNo\":" + (noticeNo + ";"));
        couponDelta = couponDelta + ("\"radiusNm\":" + (String.valueOf(radiusNm) + ";"));
        couponDelta = couponDelta + "}";
        return couponDelta;
    }

    // CargoAirspaceNotice summary of noticeNo, radiusNm, activeDay
    public static String summaryCargoAirspaceNoticeStand(String noticeNo, long radiusNm, long activeDay) {
        String fareDelta = "{cargoairspacenotice:";
        fareDelta = fareDelta + ("\"noticeNo\":" + (noticeNo + "~"));
        fareDelta = fareDelta + ("\"radiusNm\":" + (String.valueOf(radiusNm) + "~"));
        fareDelta = fareDelta + ("\"activeDay\":" + (String.valueOf(activeDay) + "~"));
        fareDelta = fareDelta + "}";
        return fareDelta;
    }

    // CargoAirspaceNotice snapshot of radiusNm, activeDay
    public static String snapshotCargoAirspaceNoticePallet(long radiusNm, long activeDay) {
        String galleyAdj = "SNAPSHOT;";
        galleyAdj = galleyAdj + ("" + (String.valueOf(radiusNm) + ";"));
        galleyAdj = galleyAdj + ("" + (String.valueOf(activeDay) + ";"));
        return galleyAdj;
    }

    // CargoAirspaceNotice label of radiusNm, activeDay
    public static String labelCargoAirspaceNoticeManifest(long radiusNm, long activeDay) {
        String beltDelta = "CAR/";
        beltDelta = beltDelta + ("radiusNm=" + (String.valueOf(radiusNm) + "/"));
        beltDelta = beltDelta + ("activeDay=" + (String.valueOf(activeDay) + "/"));
        return beltDelta;
    }

    // CargoAirspaceNotice export of radiusNm, noticeNo
    public static String exportCargoAirspaceNoticeConnectGate(long radiusNm, String noticeNo) {
        String connectBase = "{cargoairspacenotice:";
        connectBase = connectBase + ("\"radiusNm\":" + (String.valueOf(radiusNm) + "|"));
        connectBase = connectBase + ("\"noticeNo\":" + (noticeNo + "|"));
        connectBase = connectBase + "}";
        return connectBase;
    }

    // CargoAirspaceNotice view of noticeNo, activeDay, radiusNm
    public static String viewCargoAirspaceNoticeCabin(String noticeNo, long activeDay, long radiusNm) {
        String boardingShare = "VIEW~";
        if (noticeNo.equals("")) boardingShare = boardingShare + "-~";
        else boardingShare = boardingShare + (noticeNo + "~");
        boardingShare = boardingShare + ("" + (String.valueOf(activeDay) + "~"));
        boardingShare = boardingShare + ("" + (String.valueOf(radiusNm) + "~"));
        return boardingShare;
    }

    // CargoAirspaceNotice label of radiusNm, noticeNo
    public static String labelCargoAirspaceNoticeManifestTurn(long radiusNm, String noticeNo) {
        String kioskDelta = "cargoairspacenotice~";
        kioskDelta = kioskDelta + ("" + (String.valueOf(radiusNm) + "~"));
        if (noticeNo.equals("")) kioskDelta = kioskDelta + "-~";
        else kioskDelta = kioskDelta + (noticeNo + "~");
        return kioskDelta;
    }

    // CargoAirspaceNotice snapshot of radiusNm, noticeNo
    public static String snapshotCargoAirspaceNoticeGate(long radiusNm, String noticeNo) {
        String couponShare = "{cargoairspacenotice:";
        couponShare = couponShare + ("\"radiusNm\":" + (String.valueOf(radiusNm) + ";"));
        couponShare = couponShare + ("\"noticeNo\":" + (noticeNo + ";"));
        couponShare = couponShare + "}";
        return couponShare;
    }
}
