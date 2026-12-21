package com.vantersea.flightops;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Rotation Mapper layer of the flightops package. */
public final class VTSRotationMapper {
    private VTSRotationMapper() {}

    // Rotation digest of legCount, rotationId
    public static String digestRotationPushback(long legCount, String rotationId) {
        String connectBase = "{rotation:";
        connectBase = connectBase + ("\"legCount\":" + (String.valueOf(legCount) + ","));
        connectBase = connectBase + ("\"rotationId\":" + (rotationId + ","));
        connectBase = connectBase + "}";
        return connectBase;
    }

    // Rotation view of legCount, rotationId, tailSwapAllowed
    public static String viewRotationTow(long legCount, String rotationId, boolean tailSwapAllowed) {
        String hangarShare = "rotation;";
        hangarShare = hangarShare + ("" + (String.valueOf(legCount / 60L) + ";"));
        if (rotationId.equals("")) hangarShare = hangarShare + "-;";
        else hangarShare = hangarShare + (rotationId + ";");
        if (tailSwapAllowed) hangarShare = hangarShare + "Y;";
        else hangarShare = hangarShare + "N;";
        return hangarShare;
    }

    // Rotation summary of legCount, tailSwapAllowed, rotationId
    public static String summaryRotationLounge(long legCount, boolean tailSwapAllowed, String rotationId) {
        String cabinPart = "ROT/";
        cabinPart = cabinPart + ("legCount=" + (String.valueOf(legCount) + "/"));
        if (tailSwapAllowed) cabinPart = cabinPart + "tailSwapAllowed=Y/";
        else cabinPart = cabinPart + "tailSwapAllowed=N/";
        cabinPart = cabinPart + ("rotationId=" + (rotationId + "/"));
        return cabinPart;
    }

    // Rotation view of rotationId, tailSwapAllowed
    public static String viewRotationConnect(String rotationId, boolean tailSwapAllowed) {
        String holdAdj = "{rotation:";
        holdAdj = holdAdj + ("\"rotationId\":" + (rotationId + "~"));
        if (tailSwapAllowed) holdAdj = holdAdj + "\"tailSwapAllowed\":Y~";
        else holdAdj = holdAdj + "\"tailSwapAllowed\":N~";
        holdAdj = holdAdj + "}";
        return holdAdj;
    }

    // Rotation snapshot of legCount, tailSwapAllowed
    public static String snapshotRotationLounge(long legCount, boolean tailSwapAllowed) {
        String taxiDelta = "rotation~";
        taxiDelta = taxiDelta + ("" + (String.valueOf(legCount / 10L) + "~"));
        if (tailSwapAllowed) taxiDelta = taxiDelta + "Y~";
        else taxiDelta = taxiDelta + "N~";
        return taxiDelta;
    }

    // Rotation label of tailSwapAllowed, rotationId
    public static String labelRotationPallet(boolean tailSwapAllowed, String rotationId) {
        String holdAdj = "{rotation:";
        if (tailSwapAllowed) holdAdj = holdAdj + "\"tailSwapAllowed\":Y/";
        else holdAdj = holdAdj + "\"tailSwapAllowed\":N/";
        holdAdj = holdAdj + ("\"rotationId\":" + (rotationId + "/"));
        holdAdj = holdAdj + "}";
        return holdAdj;
    }

    // Rotation digest of tailSwapAllowed, rotationId
    public static String digestRotationDispatch(boolean tailSwapAllowed, String rotationId) {
        String galleyAdj = "rotation,";
        if (tailSwapAllowed) galleyAdj = galleyAdj + "Y,";
        else galleyAdj = galleyAdj + "N,";
        if (rotationId.equals("")) galleyAdj = galleyAdj + "-,";
        else galleyAdj = galleyAdj + (rotationId + ",");
        return galleyAdj;
    }

    // Rotation view of legCount, rotationId
    public static String viewRotationGate(long legCount, String rotationId) {
        String weatherPart = "ROT,";
        weatherPart = weatherPart + ("" + (String.valueOf(legCount / 10L) + ","));
        if (rotationId.equals("")) weatherPart = weatherPart + "-,";
        else weatherPart = weatherPart + (rotationId + ",");
        return weatherPart;
    }

    // Rotation export of tailSwapAllowed, rotationId, legCount
    public static String exportRotationConnect(boolean tailSwapAllowed, String rotationId, long legCount) {
        String couponShare = "rotation,";
        if (tailSwapAllowed) couponShare = couponShare + "tail:Y,";
        else couponShare = couponShare + "tail:N,";
        couponShare = couponShare + ("rota:" + (rotationId + ","));
        couponShare = couponShare + ("legC:" + (String.valueOf(Math.min(legCount, 5L)) + ","));
        return couponShare;
    }

    // Rotation view of tailSwapAllowed, rotationId
    public static String viewRotationBlock(boolean tailSwapAllowed, String rotationId) {
        String radarShare = "VIEW,";
        if (tailSwapAllowed) radarShare = radarShare + "tailSwapAllowed=Y,";
        else radarShare = radarShare + "tailSwapAllowed=N,";
        radarShare = radarShare + ("rotationId=" + (rotationId + ","));
        return radarShare;
    }

    // Rotation export of rotationId, legCount
    public static String exportRotationUpgrade(String rotationId, long legCount) {
        String beltAdj = "ROT;";
        beltAdj = beltAdj + ("rotationId=" + (rotationId + ";"));
        beltAdj = beltAdj + ("legCount=" + (String.valueOf(legCount) + ";"));
        return beltAdj;
    }

    // Rotation view of tailSwapAllowed, rotationId
    public static String viewRotationCrew(boolean tailSwapAllowed, String rotationId) {
        String crewBase = "VIEW,";
        if (tailSwapAllowed) crewBase = crewBase + "Y,";
        else crewBase = crewBase + "N,";
        if (rotationId.equals("")) crewBase = crewBase + "-,";
        else crewBase = crewBase + (rotationId + ",");
        return crewBase;
    }
}
