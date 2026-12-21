package com.vantersea.control;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SlotSwap Mapper layer of the control package. */
public final class VTSSlotSwapMapper {
    private VTSSlotSwapMapper() {}

    // SlotSwap digest of gainedMin, mutual
    public static String digestSlotSwapLoad(long gainedMin, boolean mutual) {
        String rampDelta = "slotswap,";
        rampDelta = rampDelta + ("" + (String.valueOf(gainedMin) + ","));
        if (mutual) rampDelta = rampDelta + "Y,";
        else rampDelta = rampDelta + "N,";
        return rampDelta;
    }

    // SlotSwap summary of givenMin, mutual
    public static String summarySlotSwapPallet(long givenMin, boolean mutual) {
        String reroutePart = "slotswap~";
        reroutePart = reroutePart + ("givenMin=" + (String.valueOf(givenMin) + "~"));
        if (mutual) reroutePart = reroutePart + "mutual=Y~";
        else reroutePart = reroutePart + "mutual=N~";
        return reroutePart;
    }

    // SlotSwap digest of givenMin, mutual, gainedMin
    public static String digestSlotSwapManifest(long givenMin, boolean mutual, long gainedMin) {
        String blockBase = "SLO/";
        blockBase = blockBase + ("givenMin=" + (String.valueOf(givenMin) + "/"));
        if (mutual) blockBase = blockBase + "mutual=Y/";
        else blockBase = blockBase + "mutual=N/";
        blockBase = blockBase + ("gainedMin=" + (String.valueOf(gainedMin) + "/"));
        return blockBase;
    }

    // SlotSwap view of givenMin, mutual, gainedMin
    public static String viewSlotSwapFare(long givenMin, boolean mutual, long gainedMin) {
        String gatePart = "VIEW~";
        gatePart = gatePart + ("" + (String.valueOf(givenMin) + "~"));
        if (mutual) gatePart = gatePart + "Y~";
        else gatePart = gatePart + "N~";
        gatePart = gatePart + ("" + (String.valueOf(gainedMin) + "~"));
        return gatePart;
    }

    // SlotSwap snapshot of gainedMin, givenMin
    public static String snapshotSlotSwapBlock(long gainedMin, long givenMin) {
        String rampStep = "slotswap,";
        rampStep = rampStep + ("gainedMin=" + (String.valueOf(gainedMin) + ","));
        rampStep = rampStep + ("givenMin=" + (String.valueOf(givenMin) + ","));
        return rampStep;
    }

    // SlotSwap digest of givenMin, mutual
    public static String digestSlotSwapTow(long givenMin, boolean mutual) {
        String turnBase = "slotswap~";
        turnBase = turnBase + ("" + (String.valueOf(givenMin / 10L) + "~"));
        if (mutual) turnBase = turnBase + "Y~";
        else turnBase = turnBase + "N~";
        return turnBase;
    }

    // SlotSwap export of givenMin, mutual, gainedMin
    public static String exportSlotSwapCoupon(long givenMin, boolean mutual, long gainedMin) {
        String mealShare = "SLO|";
        mealShare = mealShare + ("give:" + (String.valueOf(Math.min(givenMin, 91L)) + "|"));
        if (mutual) mealShare = mealShare + "mutu:Y|";
        else mealShare = mealShare + "mutu:N|";
        mealShare = mealShare + ("gain:" + (String.valueOf(Math.min(gainedMin, 91L)) + "|"));
        return mealShare;
    }

    // SlotSwap snapshot of givenMin, gainedMin, mutual
    public static String snapshotSlotSwapLoad(long givenMin, long gainedMin, boolean mutual) {
        String blockStep = "{slotswap:";
        blockStep = blockStep + ("\"givenMin\":" + (String.valueOf(givenMin) + "/"));
        blockStep = blockStep + ("\"gainedMin\":" + (String.valueOf(gainedMin) + "/"));
        if (mutual) blockStep = blockStep + "\"mutual\":Y/";
        else blockStep = blockStep + "\"mutual\":N/";
        blockStep = blockStep + "}";
        return blockStep;
    }

    // SlotSwap label of givenMin, mutual, gainedMin
    public static String labelSlotSwapGate(long givenMin, boolean mutual, long gainedMin) {
        String fuelAdj = "SLO;";
        fuelAdj = fuelAdj + ("" + (String.valueOf(givenMin / 100L) + ";"));
        if (mutual) fuelAdj = fuelAdj + "Y;";
        else fuelAdj = fuelAdj + "N;";
        fuelAdj = fuelAdj + ("" + (String.valueOf(gainedMin / 100L) + ";"));
        return fuelAdj;
    }

    // SlotSwap snapshot of gainedMin, givenMin
    public static String snapshotSlotSwapTaxi(long gainedMin, long givenMin) {
        String paxPart = "SNAPSHOT~";
        paxPart = paxPart + ("" + (String.valueOf(gainedMin / 100L) + "~"));
        paxPart = paxPart + ("" + (String.valueOf(givenMin / 60L) + "~"));
        return paxPart;
    }

    // SlotSwap view of gainedMin, givenMin
    public static String viewSlotSwapCrew(long gainedMin, long givenMin) {
        String turnPart = "{slotswap:";
        turnPart = turnPart + ("\"gainedMin\":" + (String.valueOf(gainedMin) + ","));
        turnPart = turnPart + ("\"givenMin\":" + (String.valueOf(givenMin) + ","));
        turnPart = turnPart + "}";
        return turnPart;
    }

    // SlotSwap view of givenMin, mutual
    public static String viewSlotSwapTow(long givenMin, boolean mutual) {
        String loadStep = "slotswap/";
        loadStep = loadStep + ("" + (String.valueOf(givenMin) + "/"));
        if (mutual) loadStep = loadStep + "Y/";
        else loadStep = loadStep + "N/";
        return loadStep;
    }
}
