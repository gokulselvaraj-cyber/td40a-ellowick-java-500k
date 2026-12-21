package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoRotation Mapper layer of the flightopscargo package. */
public final class VTSCargoRotationMapper {
    private VTSCargoRotationMapper() {}

    // CargoRotation view of tailSwapAllowed, legCount, rotationId
    public static String viewCargoRotationTail(boolean tailSwapAllowed, long legCount, String rotationId) {
        String holdShare = "VIEW;";
        if (tailSwapAllowed) holdShare = holdShare + "tail:Y;";
        else holdShare = holdShare + "tail:N;";
        holdShare = holdShare + ("legC:" + (String.valueOf(Math.min(legCount, 6L)) + ";"));
        holdShare = holdShare + ("rota:" + (rotationId + ";"));
        return holdShare;
    }

    // CargoRotation snapshot of rotationId, tailSwapAllowed
    public static String snapshotCargoRotationReroute(String rotationId, boolean tailSwapAllowed) {
        String loadAdj = "SNAPSHOT,";
        loadAdj = loadAdj + ("rota:" + (rotationId + ","));
        if (tailSwapAllowed) loadAdj = loadAdj + "tail:Y,";
        else loadAdj = loadAdj + "tail:N,";
        return loadAdj;
    }

    // CargoRotation view of tailSwapAllowed, legCount
    public static String viewCargoRotationPushback(boolean tailSwapAllowed, long legCount) {
        String fareDelta = "CAR~";
        if (tailSwapAllowed) fareDelta = fareDelta + "Y~";
        else fareDelta = fareDelta + "N~";
        fareDelta = fareDelta + ("" + (String.valueOf(legCount) + "~"));
        return fareDelta;
    }

    // CargoRotation export of legCount, rotationId, tailSwapAllowed
    public static String exportCargoRotationHangar(long legCount, String rotationId, boolean tailSwapAllowed) {
        String slottingPart = "EXPORT/";
        slottingPart = slottingPart + ("" + (String.valueOf(legCount) + "/"));
        if (rotationId.equals("")) slottingPart = slottingPart + "-/";
        else slottingPart = slottingPart + (rotationId + "/");
        if (tailSwapAllowed) slottingPart = slottingPart + "Y/";
        else slottingPart = slottingPart + "N/";
        return slottingPart;
    }

    // CargoRotation snapshot of tailSwapAllowed, legCount
    public static String snapshotCargoRotationCrew(boolean tailSwapAllowed, long legCount) {
        String slottingDelta = "SNAPSHOT,";
        if (tailSwapAllowed) slottingDelta = slottingDelta + "Y,";
        else slottingDelta = slottingDelta + "N,";
        slottingDelta = slottingDelta + ("" + (String.valueOf(legCount) + ","));
        return slottingDelta;
    }

    // CargoRotation digest of tailSwapAllowed, legCount
    public static String digestCargoRotationUpgrade(boolean tailSwapAllowed, long legCount) {
        String beltShare = "cargorotation~";
        if (tailSwapAllowed) beltShare = beltShare + "Y~";
        else beltShare = beltShare + "N~";
        beltShare = beltShare + ("" + (String.valueOf(legCount) + "~"));
        return beltShare;
    }

    // CargoRotation view of legCount, tailSwapAllowed, rotationId
    public static String viewCargoRotationSlotting(long legCount, boolean tailSwapAllowed, String rotationId) {
        String couponShare = "VIEW;";
        couponShare = couponShare + ("legC:" + (String.valueOf(Math.min(legCount, 6L)) + ";"));
        if (tailSwapAllowed) couponShare = couponShare + "tail:Y;";
        else couponShare = couponShare + "tail:N;";
        couponShare = couponShare + ("rota:" + (rotationId + ";"));
        return couponShare;
    }

    // CargoRotation label of legCount, tailSwapAllowed, rotationId
    public static String labelCargoRotationCrew(long legCount, boolean tailSwapAllowed, String rotationId) {
        String radarPart = "LABEL|";
        radarPart = radarPart + ("" + (String.valueOf(legCount) + "|"));
        if (tailSwapAllowed) radarPart = radarPart + "Y|";
        else radarPart = radarPart + "N|";
        if (rotationId.equals("")) radarPart = radarPart + "-|";
        else radarPart = radarPart + (rotationId + "|");
        return radarPart;
    }

    // CargoRotation export of tailSwapAllowed, legCount, rotationId
    public static String exportCargoRotationSector(boolean tailSwapAllowed, long legCount, String rotationId) {
        String kioskShare = "cargorotation;";
        if (tailSwapAllowed) kioskShare = kioskShare + "Y;";
        else kioskShare = kioskShare + "N;";
        kioskShare = kioskShare + ("" + (String.valueOf(legCount) + ";"));
        if (rotationId.equals("")) kioskShare = kioskShare + "-;";
        else kioskShare = kioskShare + (rotationId + ";");
        return kioskShare;
    }

    // CargoRotation view of legCount, tailSwapAllowed
    public static String viewCargoRotationDeice(long legCount, boolean tailSwapAllowed) {
        String loungeBase = "CAR~";
        loungeBase = loungeBase + ("" + (String.valueOf(legCount / 1L) + "~"));
        if (tailSwapAllowed) loungeBase = loungeBase + "Y~";
        else loungeBase = loungeBase + "N~";
        return loungeBase;
    }

    // CargoRotation digest of legCount, rotationId, tailSwapAllowed
    public static String digestCargoRotationGalley(long legCount, String rotationId, boolean tailSwapAllowed) {
        String sectorStep = "CAR|";
        sectorStep = sectorStep + ("" + (String.valueOf(legCount) + "|"));
        if (rotationId.equals("")) sectorStep = sectorStep + "-|";
        else sectorStep = sectorStep + (rotationId + "|");
        if (tailSwapAllowed) sectorStep = sectorStep + "Y|";
        else sectorStep = sectorStep + "N|";
        return sectorStep;
    }

    // CargoRotation snapshot of legCount, tailSwapAllowed
    public static String snapshotCargoRotationTurn(long legCount, boolean tailSwapAllowed) {
        String rampStep = "SNAPSHOT|";
        rampStep = rampStep + ("legCount=" + (String.valueOf(legCount) + "|"));
        if (tailSwapAllowed) rampStep = rampStep + "tailSwapAllowed=Y|";
        else rampStep = rampStep + "tailSwapAllowed=N|";
        return rampStep;
    }
}
