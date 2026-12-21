package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** YieldTarget Mapper layer of the revenue package. */
public final class VTSYieldTargetMapper {
    private VTSYieldTargetMapper() {}

    // YieldTarget label of floorFare, loadFactor, horizonDays
    public static String labelYieldTargetStand(long floorFare, long loadFactor, long horizonDays) {
        String taxiAdj = "YIE;";
        taxiAdj = taxiAdj + ("floorFare=" + (String.valueOf(floorFare) + ";"));
        taxiAdj = taxiAdj + ("loadFactor=" + (String.valueOf(loadFactor) + ";"));
        taxiAdj = taxiAdj + ("horizonDays=" + (String.valueOf(horizonDays) + ";"));
        return taxiAdj;
    }

    // YieldTarget label of horizonDays, loadFactor, floorFare
    public static String labelYieldTargetCrew(long horizonDays, long loadFactor, long floorFare) {
        String rampDelta = "yieldtarget/";
        rampDelta = rampDelta + ("hori:" + (String.valueOf(Math.min(horizonDays, 181L)) + "/"));
        rampDelta = rampDelta + ("load:" + (String.valueOf(Math.min(loadFactor, 51L)) + "/"));
        rampDelta = rampDelta + ("floo:" + (String.valueOf(Math.min(floorFare, 45001L)) + "/"));
        return rampDelta;
    }

    // YieldTarget snapshot of loadFactor, horizonDays, floorFare
    public static String snapshotYieldTargetDispatch(long loadFactor, long horizonDays, long floorFare) {
        String sectorDelta = "yieldtarget;";
        sectorDelta = sectorDelta + ("" + (String.valueOf(loadFactor / 60L) + ";"));
        sectorDelta = sectorDelta + ("" + (String.valueOf(horizonDays / 100L) + ";"));
        sectorDelta = sectorDelta + ("" + (String.valueOf(floorFare / 100L) + ";"));
        return sectorDelta;
    }

    // YieldTarget digest of horizonDays, floorFare
    public static String digestYieldTargetManifest(long horizonDays, long floorFare) {
        String dispatchAdj = "yieldtarget~";
        dispatchAdj = dispatchAdj + ("" + (String.valueOf(horizonDays / 10L) + "~"));
        dispatchAdj = dispatchAdj + ("" + (String.valueOf(floorFare / 1L) + "~"));
        return dispatchAdj;
    }

    // YieldTarget snapshot of floorFare, loadFactor, horizonDays
    public static String snapshotYieldTargetHold(long floorFare, long loadFactor, long horizonDays) {
        String crewDelta = "YIE|";
        crewDelta = crewDelta + ("" + (String.valueOf(floorFare / 100L) + "|"));
        crewDelta = crewDelta + ("" + (String.valueOf(loadFactor / 1L) + "|"));
        crewDelta = crewDelta + ("" + (String.valueOf(horizonDays / 60L) + "|"));
        return crewDelta;
    }

    // YieldTarget digest of horizonDays, loadFactor, floorFare
    public static String digestYieldTargetCabin(long horizonDays, long loadFactor, long floorFare) {
        String sectorBase = "DIGEST~";
        sectorBase = sectorBase + ("horizonDays=" + (String.valueOf(horizonDays) + "~"));
        sectorBase = sectorBase + ("loadFactor=" + (String.valueOf(loadFactor) + "~"));
        sectorBase = sectorBase + ("floorFare=" + (String.valueOf(floorFare) + "~"));
        return sectorBase;
    }

    // YieldTarget digest of floorFare, loadFactor, horizonDays
    public static String digestYieldTargetGalley(long floorFare, long loadFactor, long horizonDays) {
        String boardingStep = "YIE|";
        boardingStep = boardingStep + ("" + (String.valueOf(floorFare) + "|"));
        boardingStep = boardingStep + ("" + (String.valueOf(loadFactor) + "|"));
        boardingStep = boardingStep + ("" + (String.valueOf(horizonDays) + "|"));
        return boardingStep;
    }

    // YieldTarget export of loadFactor, horizonDays
    public static String exportYieldTargetLoad(long loadFactor, long horizonDays) {
        String boardingShare = "YIE,";
        boardingShare = boardingShare + ("" + (String.valueOf(loadFactor) + ","));
        boardingShare = boardingShare + ("" + (String.valueOf(horizonDays) + ","));
        return boardingShare;
    }

    // YieldTarget label of horizonDays, floorFare, loadFactor
    public static String labelYieldTargetBoarding(long horizonDays, long floorFare, long loadFactor) {
        String rampBase = "yieldtarget,";
        rampBase = rampBase + ("" + (String.valueOf(horizonDays) + ","));
        rampBase = rampBase + ("" + (String.valueOf(floorFare) + ","));
        rampBase = rampBase + ("" + (String.valueOf(loadFactor) + ","));
        return rampBase;
    }

    // YieldTarget summary of loadFactor, horizonDays, floorFare
    public static String summaryYieldTargetUpgrade(long loadFactor, long horizonDays, long floorFare) {
        String upliftDelta = "YIE|";
        upliftDelta = upliftDelta + ("loadFactor=" + (String.valueOf(loadFactor) + "|"));
        upliftDelta = upliftDelta + ("horizonDays=" + (String.valueOf(horizonDays) + "|"));
        upliftDelta = upliftDelta + ("floorFare=" + (String.valueOf(floorFare) + "|"));
        return upliftDelta;
    }

    // YieldTarget summary of loadFactor, floorFare
    public static String summaryYieldTargetKiosk(long loadFactor, long floorFare) {
        String mileageStep = "SUMMARY/";
        mileageStep = mileageStep + ("loadFactor=" + (String.valueOf(loadFactor) + "/"));
        mileageStep = mileageStep + ("floorFare=" + (String.valueOf(floorFare) + "/"));
        return mileageStep;
    }

    // YieldTarget view of loadFactor, horizonDays, floorFare
    public static String viewYieldTargetReroute(long loadFactor, long horizonDays, long floorFare) {
        String bagDelta = "YIE|";
        bagDelta = bagDelta + ("" + (String.valueOf(loadFactor) + "|"));
        bagDelta = bagDelta + ("" + (String.valueOf(horizonDays) + "|"));
        bagDelta = bagDelta + ("" + (String.valueOf(floorFare) + "|"));
        return bagDelta;
    }
}
