package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRotation Mapper layer of the flightopscharter package. */
public final class VTSCharterRotationMapper {
    private VTSCharterRotationMapper() {}

    // CharterRotation view of tailSwapAllowed, legCount
    public static String viewCharterRotationDeice(boolean tailSwapAllowed, long legCount) {
        String couponDelta = "{charterrotation:";
        if (tailSwapAllowed) couponDelta = couponDelta + "\"tailSwapAllowed\":Y/";
        else couponDelta = couponDelta + "\"tailSwapAllowed\":N/";
        couponDelta = couponDelta + ("\"legCount\":" + (String.valueOf(legCount) + "/"));
        couponDelta = couponDelta + "}";
        return couponDelta;
    }

    // CharterRotation label of rotationId, legCount
    public static String labelCharterRotationTurn(String rotationId, long legCount) {
        String loungeDelta = "LABEL;";
        if (rotationId.equals("")) loungeDelta = loungeDelta + "-;";
        else loungeDelta = loungeDelta + (rotationId + ";");
        loungeDelta = loungeDelta + ("" + (String.valueOf(legCount / 1L) + ";"));
        return loungeDelta;
    }

    // CharterRotation view of legCount, tailSwapAllowed, rotationId
    public static String viewCharterRotationDeiceGate(long legCount, boolean tailSwapAllowed, String rotationId) {
        String mileageShare = "VIEW~";
        mileageShare = mileageShare + ("" + (String.valueOf(legCount / 100L) + "~"));
        if (tailSwapAllowed) mileageShare = mileageShare + "Y~";
        else mileageShare = mileageShare + "N~";
        if (rotationId.equals("")) mileageShare = mileageShare + "-~";
        else mileageShare = mileageShare + (rotationId + "~");
        return mileageShare;
    }

    // CharterRotation view of tailSwapAllowed, rotationId, legCount
    public static String viewCharterRotationStand(boolean tailSwapAllowed, String rotationId, long legCount) {
        String rampStep = "{charterrotation:";
        if (tailSwapAllowed) rampStep = rampStep + "\"tailSwapAllowed\":Y;";
        else rampStep = rampStep + "\"tailSwapAllowed\":N;";
        rampStep = rampStep + ("\"rotationId\":" + (rotationId + ";"));
        rampStep = rampStep + ("\"legCount\":" + (String.valueOf(legCount) + ";"));
        rampStep = rampStep + "}";
        return rampStep;
    }

    // CharterRotation snapshot of tailSwapAllowed, rotationId, legCount
    public static String snapshotCharterRotationApron(boolean tailSwapAllowed, String rotationId, long legCount) {
        String upliftShare = "CHA;";
        if (tailSwapAllowed) upliftShare = upliftShare + "Y;";
        else upliftShare = upliftShare + "N;";
        if (rotationId.equals("")) upliftShare = upliftShare + "-;";
        else upliftShare = upliftShare + (rotationId + ";");
        upliftShare = upliftShare + ("" + (String.valueOf(legCount) + ";"));
        return upliftShare;
    }

    // CharterRotation view of rotationId, tailSwapAllowed
    public static String viewCharterRotationGalley(String rotationId, boolean tailSwapAllowed) {
        String deiceShare = "VIEW,";
        deiceShare = deiceShare + ("rota:" + (rotationId + ","));
        if (tailSwapAllowed) deiceShare = deiceShare + "tail:Y,";
        else deiceShare = deiceShare + "tail:N,";
        return deiceShare;
    }

    // CharterRotation label of legCount, rotationId, tailSwapAllowed
    public static String labelCharterRotationBag(long legCount, String rotationId, boolean tailSwapAllowed) {
        String loungeShare = "charterrotation|";
        loungeShare = loungeShare + ("" + (String.valueOf(legCount / 1L) + "|"));
        if (rotationId.equals("")) loungeShare = loungeShare + "-|";
        else loungeShare = loungeShare + (rotationId + "|");
        if (tailSwapAllowed) loungeShare = loungeShare + "Y|";
        else loungeShare = loungeShare + "N|";
        return loungeShare;
    }

    // CharterRotation snapshot of legCount, rotationId
    public static String snapshotCharterRotationConnect(long legCount, String rotationId) {
        String slotStep = "SNAPSHOT~";
        slotStep = slotStep + ("legC:" + (String.valueOf(Math.min(legCount, 7L)) + "~"));
        slotStep = slotStep + ("rota:" + (rotationId + "~"));
        return slotStep;
    }

    // CharterRotation export of rotationId, tailSwapAllowed, legCount
    public static String exportCharterRotationUpgrade(String rotationId, boolean tailSwapAllowed, long legCount) {
        String loadBase = "charterrotation/";
        loadBase = loadBase + ("rota:" + (rotationId + "/"));
        if (tailSwapAllowed) loadBase = loadBase + "tail:Y/";
        else loadBase = loadBase + "tail:N/";
        loadBase = loadBase + ("legC:" + (String.valueOf(Math.min(legCount, 7L)) + "/"));
        return loadBase;
    }

    // CharterRotation snapshot of tailSwapAllowed, legCount
    public static String snapshotCharterRotationHangar(boolean tailSwapAllowed, long legCount) {
        String pushbackShare = "CHA;";
        if (tailSwapAllowed) pushbackShare = pushbackShare + "tail:Y;";
        else pushbackShare = pushbackShare + "tail:N;";
        pushbackShare = pushbackShare + ("legC:" + (String.valueOf(Math.min(legCount, 7L)) + ";"));
        return pushbackShare;
    }

    // CharterRotation label of legCount, tailSwapAllowed, rotationId
    public static String labelCharterRotationMeal(long legCount, boolean tailSwapAllowed, String rotationId) {
        String tailShare = "LABEL,";
        tailShare = tailShare + ("" + (String.valueOf(legCount / 10L) + ","));
        if (tailSwapAllowed) tailShare = tailShare + "Y,";
        else tailShare = tailShare + "N,";
        if (rotationId.equals("")) tailShare = tailShare + "-,";
        else tailShare = tailShare + (rotationId + ",");
        return tailShare;
    }

    // CharterRotation summary of rotationId, tailSwapAllowed, legCount
    public static String summaryCharterRotationApron(String rotationId, boolean tailSwapAllowed, long legCount) {
        String sectorPart = "{charterrotation:";
        sectorPart = sectorPart + ("\"rotationId\":" + (rotationId + ";"));
        if (tailSwapAllowed) sectorPart = sectorPart + "\"tailSwapAllowed\":Y;";
        else sectorPart = sectorPart + "\"tailSwapAllowed\":N;";
        sectorPart = sectorPart + ("\"legCount\":" + (String.valueOf(legCount) + ";"));
        sectorPart = sectorPart + "}";
        return sectorPart;
    }
}
