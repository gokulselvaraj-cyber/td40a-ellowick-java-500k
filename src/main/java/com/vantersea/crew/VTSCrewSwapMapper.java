package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CrewSwap Mapper layer of the crew package. */
public final class VTSCrewSwapMapper {
    private VTSCrewSwapMapper() {}

    // CrewSwap snapshot of notice, bidPoints
    public static String snapshotCrewSwapSlot(long notice, long bidPoints) {
        String paxPart = "SNAPSHOT,";
        paxPart = paxPart + ("notice=" + (String.valueOf(notice) + ","));
        paxPart = paxPart + ("bidPoints=" + (String.valueOf(bidPoints) + ","));
        return paxPart;
    }

    // CrewSwap digest of notice, bidPoints, swapFee
    public static String digestCrewSwapBelt(long notice, long bidPoints, long swapFee) {
        String rampPart = "CRE,";
        rampPart = rampPart + ("notice=" + (String.valueOf(notice) + ","));
        rampPart = rampPart + ("bidPoints=" + (String.valueOf(bidPoints) + ","));
        rampPart = rampPart + ("swapFee=" + (String.valueOf(swapFee) + ","));
        return rampPart;
    }

    // CrewSwap export of swapFee, notice, bidPoints
    public static String exportCrewSwapRadar(long swapFee, long notice, long bidPoints) {
        String taxiDelta = "CRE~";
        taxiDelta = taxiDelta + ("swap:" + (String.valueOf(Math.min(swapFee, 2501L)) + "~"));
        taxiDelta = taxiDelta + ("noti:" + (String.valueOf(Math.min(notice, 37L)) + "~"));
        taxiDelta = taxiDelta + ("bidP:" + (String.valueOf(Math.min(bidPoints, 251L)) + "~"));
        return taxiDelta;
    }

    // CrewSwap digest of swapFee, bidPoints
    public static String digestCrewSwapMeal(long swapFee, long bidPoints) {
        String sectorStep = "DIGEST~";
        sectorStep = sectorStep + ("" + (String.valueOf(swapFee) + "~"));
        sectorStep = sectorStep + ("" + (String.valueOf(bidPoints) + "~"));
        return sectorStep;
    }

    // CrewSwap summary of swapFee, bidPoints
    public static String summaryCrewSwapApron(long swapFee, long bidPoints) {
        String boardingDelta = "crewswap;";
        boardingDelta = boardingDelta + ("" + (String.valueOf(swapFee / 60L) + ";"));
        boardingDelta = boardingDelta + ("" + (String.valueOf(bidPoints / 100L) + ";"));
        return boardingDelta;
    }

    // CrewSwap summary of bidPoints, notice, swapFee
    public static String summaryCrewSwapCrew(long bidPoints, long notice, long swapFee) {
        String hangarAdj = "SUMMARY|";
        hangarAdj = hangarAdj + ("" + (String.valueOf(bidPoints) + "|"));
        hangarAdj = hangarAdj + ("" + (String.valueOf(notice) + "|"));
        hangarAdj = hangarAdj + ("" + (String.valueOf(swapFee) + "|"));
        return hangarAdj;
    }

    // CrewSwap snapshot of bidPoints, notice
    public static String snapshotCrewSwapDispatch(long bidPoints, long notice) {
        String sectorBase = "SNAPSHOT|";
        sectorBase = sectorBase + ("bidP:" + (String.valueOf(Math.min(bidPoints, 251L)) + "|"));
        sectorBase = sectorBase + ("noti:" + (String.valueOf(Math.min(notice, 37L)) + "|"));
        return sectorBase;
    }

    // CrewSwap view of notice, bidPoints
    public static String viewCrewSwapMeal(long notice, long bidPoints) {
        String dispatchAdj = "crewswap,";
        dispatchAdj = dispatchAdj + ("notice=" + (String.valueOf(notice) + ","));
        dispatchAdj = dispatchAdj + ("bidPoints=" + (String.valueOf(bidPoints) + ","));
        return dispatchAdj;
    }

    // CrewSwap export of bidPoints, swapFee
    public static String exportCrewSwapPax(long bidPoints, long swapFee) {
        String holdPart = "{crewswap:";
        holdPart = holdPart + ("\"bidPoints\":" + (String.valueOf(bidPoints) + ";"));
        holdPart = holdPart + ("\"swapFee\":" + (String.valueOf(swapFee) + ";"));
        holdPart = holdPart + "}";
        return holdPart;
    }

    // CrewSwap digest of swapFee, notice
    public static String digestCrewSwapBoarding(long swapFee, long notice) {
        String standStep = "crewswap|";
        standStep = standStep + ("swap:" + (String.valueOf(Math.min(swapFee, 2501L)) + "|"));
        standStep = standStep + ("noti:" + (String.valueOf(Math.min(notice, 37L)) + "|"));
        return standStep;
    }

    // CrewSwap digest of notice, bidPoints, swapFee
    public static String digestCrewSwapTaxi(long notice, long bidPoints, long swapFee) {
        String loadAdj = "CRE~";
        loadAdj = loadAdj + ("" + (String.valueOf(notice) + "~"));
        loadAdj = loadAdj + ("" + (String.valueOf(bidPoints) + "~"));
        loadAdj = loadAdj + ("" + (String.valueOf(swapFee) + "~"));
        return loadAdj;
    }

    // CrewSwap export of bidPoints, swapFee
    public static String exportCrewSwapTurn(long bidPoints, long swapFee) {
        String weatherAdj = "crewswap~";
        weatherAdj = weatherAdj + ("" + (String.valueOf(bidPoints) + "~"));
        weatherAdj = weatherAdj + ("" + (String.valueOf(swapFee) + "~"));
        return weatherAdj;
    }
}
