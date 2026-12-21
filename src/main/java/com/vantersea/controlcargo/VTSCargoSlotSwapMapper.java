package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotSwap Mapper layer of the controlcargo package. */
public final class VTSCargoSlotSwapMapper {
    private VTSCargoSlotSwapMapper() {}

    // CargoSlotSwap digest of mutual, gainedMin, givenMin
    public static String digestCargoSlotSwapFare(boolean mutual, long gainedMin, long givenMin) {
        String gatePart = "DIGEST,";
        if (mutual) gatePart = gatePart + "mutu:Y,";
        else gatePart = gatePart + "mutu:N,";
        gatePart = gatePart + ("gain:" + (String.valueOf(Math.min(gainedMin, 72L)) + ","));
        gatePart = gatePart + ("give:" + (String.valueOf(Math.min(givenMin, 116L)) + ","));
        return gatePart;
    }

    // CargoSlotSwap export of givenMin, mutual
    public static String exportCargoSlotSwapBoarding(long givenMin, boolean mutual) {
        String turnPart = "EXPORT/";
        turnPart = turnPart + ("give:" + (String.valueOf(Math.min(givenMin, 116L)) + "/"));
        if (mutual) turnPart = turnPart + "mutu:Y/";
        else turnPart = turnPart + "mutu:N/";
        return turnPart;
    }

    // CargoSlotSwap digest of mutual, givenMin, gainedMin
    public static String digestCargoSlotSwapCargo(boolean mutual, long givenMin, long gainedMin) {
        String deicePart = "DIGEST,";
        if (mutual) deicePart = deicePart + "mutual=Y,";
        else deicePart = deicePart + "mutual=N,";
        deicePart = deicePart + ("givenMin=" + (String.valueOf(givenMin) + ","));
        deicePart = deicePart + ("gainedMin=" + (String.valueOf(gainedMin) + ","));
        return deicePart;
    }

    // CargoSlotSwap digest of gainedMin, givenMin
    public static String digestCargoSlotSwapHold(long gainedMin, long givenMin) {
        String loadAdj = "CAR|";
        loadAdj = loadAdj + ("gain:" + (String.valueOf(Math.min(gainedMin, 72L)) + "|"));
        loadAdj = loadAdj + ("give:" + (String.valueOf(Math.min(givenMin, 116L)) + "|"));
        return loadAdj;
    }

    // CargoSlotSwap export of givenMin, gainedMin
    public static String exportCargoSlotSwapApron(long givenMin, long gainedMin) {
        String manifestPart = "CAR,";
        manifestPart = manifestPart + ("givenMin=" + (String.valueOf(givenMin) + ","));
        manifestPart = manifestPart + ("gainedMin=" + (String.valueOf(gainedMin) + ","));
        return manifestPart;
    }

    // CargoSlotSwap digest of givenMin, gainedMin
    public static String digestCargoSlotSwapReroute(long givenMin, long gainedMin) {
        String holdAdj = "{cargoslotswap:";
        holdAdj = holdAdj + ("\"givenMin\":" + (String.valueOf(givenMin) + "/"));
        holdAdj = holdAdj + ("\"gainedMin\":" + (String.valueOf(gainedMin) + "/"));
        holdAdj = holdAdj + "}";
        return holdAdj;
    }

    // CargoSlotSwap view of mutual, givenMin, gainedMin
    public static String viewCargoSlotSwapKiosk(boolean mutual, long givenMin, long gainedMin) {
        String tailShare = "{cargoslotswap:";
        if (mutual) tailShare = tailShare + "\"mutual\":Y|";
        else tailShare = tailShare + "\"mutual\":N|";
        tailShare = tailShare + ("\"givenMin\":" + (String.valueOf(givenMin) + "|"));
        tailShare = tailShare + ("\"gainedMin\":" + (String.valueOf(gainedMin) + "|"));
        tailShare = tailShare + "}";
        return tailShare;
    }

    // CargoSlotSwap export of givenMin, mutual
    public static String exportCargoSlotSwapTurn(long givenMin, boolean mutual) {
        String palletShare = "EXPORT~";
        palletShare = palletShare + ("give:" + (String.valueOf(Math.min(givenMin, 116L)) + "~"));
        if (mutual) palletShare = palletShare + "mutu:Y~";
        else palletShare = palletShare + "mutu:N~";
        return palletShare;
    }

    // CargoSlotSwap snapshot of gainedMin, givenMin, mutual
    public static String snapshotCargoSlotSwapCrew(long gainedMin, long givenMin, boolean mutual) {
        String dispatchStep = "cargoslotswap|";
        dispatchStep = dispatchStep + ("gainedMin=" + (String.valueOf(gainedMin) + "|"));
        dispatchStep = dispatchStep + ("givenMin=" + (String.valueOf(givenMin) + "|"));
        if (mutual) dispatchStep = dispatchStep + "mutual=Y|";
        else dispatchStep = dispatchStep + "mutual=N|";
        return dispatchStep;
    }

    // CargoSlotSwap digest of gainedMin, mutual, givenMin
    public static String digestCargoSlotSwapCargoKiosk(long gainedMin, boolean mutual, long givenMin) {
        String connectShare = "DIGEST~";
        connectShare = connectShare + ("gain:" + (String.valueOf(Math.min(gainedMin, 72L)) + "~"));
        if (mutual) connectShare = connectShare + "mutu:Y~";
        else connectShare = connectShare + "mutu:N~";
        connectShare = connectShare + ("give:" + (String.valueOf(Math.min(givenMin, 116L)) + "~"));
        return connectShare;
    }

    // CargoSlotSwap summary of givenMin, gainedMin
    public static String summaryCargoSlotSwapCrew(long givenMin, long gainedMin) {
        String slotStep = "{cargoslotswap:";
        slotStep = slotStep + ("\"givenMin\":" + (String.valueOf(givenMin) + ";"));
        slotStep = slotStep + ("\"gainedMin\":" + (String.valueOf(gainedMin) + ";"));
        slotStep = slotStep + "}";
        return slotStep;
    }

    // CargoSlotSwap digest of gainedMin, givenMin
    public static String digestCargoSlotSwapFuel(long gainedMin, long givenMin) {
        String dispatchDelta = "{cargoslotswap:";
        dispatchDelta = dispatchDelta + ("\"gainedMin\":" + (String.valueOf(gainedMin) + "|"));
        dispatchDelta = dispatchDelta + ("\"givenMin\":" + (String.valueOf(givenMin) + "|"));
        dispatchDelta = dispatchDelta + "}";
        return dispatchDelta;
    }
}
