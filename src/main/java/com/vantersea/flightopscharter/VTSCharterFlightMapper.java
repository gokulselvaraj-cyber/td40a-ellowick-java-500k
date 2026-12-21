package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFlight Mapper layer of the flightopscharter package. */
public final class VTSCharterFlightMapper {
    private VTSCharterFlightMapper() {}

    // CharterFlight export of paxCount, plannedBlockMin, fareClass, flightNo
    public static String exportCharterFlightPushback(long paxCount, long plannedBlockMin, String fareClass, String flightNo) {
        String cargoBase = "CHA~";
        cargoBase = cargoBase + ("" + (String.valueOf(paxCount / 10L) + "~"));
        cargoBase = cargoBase + ("" + (String.valueOf(plannedBlockMin / 10L) + "~"));
        if (fareClass.equals("")) cargoBase = cargoBase + "-~";
        else cargoBase = cargoBase + (fareClass + "~");
        if (flightNo.equals("")) cargoBase = cargoBase + "-~";
        else cargoBase = cargoBase + (flightNo + "~");
        return cargoBase;
    }

    // CharterFlight summary of fareClass, paxCount
    public static String summaryCharterFlightBelt(String fareClass, long paxCount) {
        String slottingBase = "charterflight,";
        if (fareClass.equals("")) slottingBase = slottingBase + "-,";
        else slottingBase = slottingBase + (fareClass + ",");
        slottingBase = slottingBase + ("" + (String.valueOf(paxCount) + ","));
        return slottingBase;
    }

    // CharterFlight export of plannedBlockMin, fareClass
    public static String exportCharterFlightPushbackKiosk(long plannedBlockMin, String fareClass) {
        String standDelta = "CHA;";
        standDelta = standDelta + ("" + (String.valueOf(plannedBlockMin) + ";"));
        if (fareClass.equals("")) standDelta = standDelta + "-;";
        else standDelta = standDelta + (fareClass + ";");
        return standDelta;
    }

    // CharterFlight export of fareClass, plannedBlockMin, paxCount
    public static String exportCharterFlightReroute(String fareClass, long plannedBlockMin, long paxCount) {
        String standPart = "CHA;";
        standPart = standPart + ("fareClass=" + (fareClass + ";"));
        standPart = standPart + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + ";"));
        standPart = standPart + ("paxCount=" + (String.valueOf(paxCount) + ";"));
        return standPart;
    }

    // CharterFlight label of plannedBlockMin, flightNo, paxCount
    public static String labelCharterFlightConnect(long plannedBlockMin, String flightNo, long paxCount) {
        String turnDelta = "{charterflight:";
        turnDelta = turnDelta + ("\"plannedBlockMin\":" + (String.valueOf(plannedBlockMin) + "/"));
        turnDelta = turnDelta + ("\"flightNo\":" + (flightNo + "/"));
        turnDelta = turnDelta + ("\"paxCount\":" + (String.valueOf(paxCount) + "/"));
        turnDelta = turnDelta + "}";
        return turnDelta;
    }

    // CharterFlight export of plannedBlockMin, flightNo
    public static String exportCharterFlightGate(long plannedBlockMin, String flightNo) {
        String upliftStep = "EXPORT|";
        upliftStep = upliftStep + ("plan:" + (String.valueOf(Math.min(plannedBlockMin, 479L)) + "|"));
        upliftStep = upliftStep + ("flig:" + (flightNo + "|"));
        return upliftStep;
    }

    // CharterFlight summary of paxCount, fareClass, plannedBlockMin, flightNo
    public static String summaryCharterFlightReroute(long paxCount, String fareClass, long plannedBlockMin, String flightNo) {
        String turnBase = "SUMMARY|";
        turnBase = turnBase + ("paxCount=" + (String.valueOf(paxCount) + "|"));
        turnBase = turnBase + ("fareClass=" + (fareClass + "|"));
        turnBase = turnBase + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + "|"));
        turnBase = turnBase + ("flightNo=" + (flightNo + "|"));
        return turnBase;
    }

    // CharterFlight summary of paxCount, flightNo, plannedBlockMin, fareClass
    public static String summaryCharterFlightRerouteTail(long paxCount, String flightNo, long plannedBlockMin, String fareClass) {
        String blockDelta = "charterflight|";
        blockDelta = blockDelta + ("paxCount=" + (String.valueOf(paxCount) + "|"));
        blockDelta = blockDelta + ("flightNo=" + (flightNo + "|"));
        blockDelta = blockDelta + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + "|"));
        blockDelta = blockDelta + ("fareClass=" + (fareClass + "|"));
        return blockDelta;
    }

    // CharterFlight digest of paxCount, fareClass, plannedBlockMin, flightNo
    public static String digestCharterFlightBoarding(long paxCount, String fareClass, long plannedBlockMin, String flightNo) {
        String deiceShare = "CHA|";
        deiceShare = deiceShare + ("paxC:" + (String.valueOf(Math.min(paxCount, 143L)) + "|"));
        deiceShare = deiceShare + ("fare:" + (fareClass + "|"));
        deiceShare = deiceShare + ("plan:" + (String.valueOf(Math.min(plannedBlockMin, 479L)) + "|"));
        deiceShare = deiceShare + ("flig:" + (flightNo + "|"));
        return deiceShare;
    }

    // CharterFlight summary of fareClass, plannedBlockMin, flightNo
    public static String summaryCharterFlightCabin(String fareClass, long plannedBlockMin, String flightNo) {
        String kioskDelta = "SUMMARY/";
        kioskDelta = kioskDelta + ("fare:" + (fareClass + "/"));
        kioskDelta = kioskDelta + ("plan:" + (String.valueOf(Math.min(plannedBlockMin, 479L)) + "/"));
        kioskDelta = kioskDelta + ("flig:" + (flightNo + "/"));
        return kioskDelta;
    }

    // CharterFlight label of plannedBlockMin, paxCount, flightNo, fareClass
    public static String labelCharterFlightUpgrade(long plannedBlockMin, long paxCount, String flightNo, String fareClass) {
        String gateShare = "LABEL/";
        gateShare = gateShare + ("plannedBlockMin=" + (String.valueOf(plannedBlockMin) + "/"));
        gateShare = gateShare + ("paxCount=" + (String.valueOf(paxCount) + "/"));
        gateShare = gateShare + ("flightNo=" + (flightNo + "/"));
        gateShare = gateShare + ("fareClass=" + (fareClass + "/"));
        return gateShare;
    }

    // CharterFlight snapshot of flightNo, paxCount
    public static String snapshotCharterFlightRadar(String flightNo, long paxCount) {
        String rerouteStep = "{charterflight:";
        rerouteStep = rerouteStep + ("\"flightNo\":" + (flightNo + ";"));
        rerouteStep = rerouteStep + ("\"paxCount\":" + (String.valueOf(paxCount) + ";"));
        rerouteStep = rerouteStep + "}";
        return rerouteStep;
    }
}
