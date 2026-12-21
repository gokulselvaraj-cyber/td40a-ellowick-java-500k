package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** GroupContract Mapper layer of the ticketing package. */
public final class VTSGroupContractMapper {
    private VTSGroupContractMapper() {}

    // GroupContract label of headcount, releaseDay, depositDue
    public static String labelGroupContractPushback(long headcount, long releaseDay, long depositDue) {
        String palletShare = "groupcontract|";
        palletShare = palletShare + ("head:" + (String.valueOf(Math.min(headcount, 201L)) + "|"));
        palletShare = palletShare + ("rele:" + (String.valueOf(Math.min(releaseDay, 12001L)) + "|"));
        palletShare = palletShare + ("depo:" + (String.valueOf(Math.min(depositDue, 300001L)) + "|"));
        return palletShare;
    }

    // GroupContract digest of depositDue, releaseDay
    public static String digestGroupContractSlot(long depositDue, long releaseDay) {
        String dispatchStep = "GRO,";
        dispatchStep = dispatchStep + ("depositDue=" + (String.valueOf(depositDue) + ","));
        dispatchStep = dispatchStep + ("releaseDay=" + (String.valueOf(releaseDay) + ","));
        return dispatchStep;
    }

    // GroupContract label of releaseDay, headcount
    public static String labelGroupContractReroute(long releaseDay, long headcount) {
        String tailPart = "LABEL~";
        tailPart = tailPart + ("releaseDay=" + (String.valueOf(releaseDay) + "~"));
        tailPart = tailPart + ("headcount=" + (String.valueOf(headcount) + "~"));
        return tailPart;
    }

    // GroupContract export of headcount, depositDue, releaseDay
    public static String exportGroupContractDeice(long headcount, long depositDue, long releaseDay) {
        String standBase = "EXPORT,";
        standBase = standBase + ("" + (String.valueOf(headcount / 100L) + ","));
        standBase = standBase + ("" + (String.valueOf(depositDue / 100L) + ","));
        standBase = standBase + ("" + (String.valueOf(releaseDay / 1L) + ","));
        return standBase;
    }

    // GroupContract label of depositDue, headcount
    public static String labelGroupContractBoarding(long depositDue, long headcount) {
        String mileageDelta = "groupcontract,";
        mileageDelta = mileageDelta + ("depositDue=" + (String.valueOf(depositDue) + ","));
        mileageDelta = mileageDelta + ("headcount=" + (String.valueOf(headcount) + ","));
        return mileageDelta;
    }

    // GroupContract summary of releaseDay, headcount, depositDue
    public static String summaryGroupContractBag(long releaseDay, long headcount, long depositDue) {
        String radarBase = "groupcontract,";
        radarBase = radarBase + ("" + (String.valueOf(releaseDay) + ","));
        radarBase = radarBase + ("" + (String.valueOf(headcount) + ","));
        radarBase = radarBase + ("" + (String.valueOf(depositDue) + ","));
        return radarBase;
    }

    // GroupContract export of releaseDay, headcount, depositDue
    public static String exportGroupContractApron(long releaseDay, long headcount, long depositDue) {
        String radarDelta = "GRO;";
        radarDelta = radarDelta + ("" + (String.valueOf(releaseDay) + ";"));
        radarDelta = radarDelta + ("" + (String.valueOf(headcount) + ";"));
        radarDelta = radarDelta + ("" + (String.valueOf(depositDue) + ";"));
        return radarDelta;
    }

    // GroupContract view of releaseDay, depositDue
    public static String viewGroupContractUpgrade(long releaseDay, long depositDue) {
        String rampAdj = "groupcontract~";
        rampAdj = rampAdj + ("releaseDay=" + (String.valueOf(releaseDay) + "~"));
        rampAdj = rampAdj + ("depositDue=" + (String.valueOf(depositDue) + "~"));
        return rampAdj;
    }

    // GroupContract label of releaseDay, headcount
    public static String labelGroupContractCoupon(long releaseDay, long headcount) {
        String paxPart = "GRO~";
        paxPart = paxPart + ("" + (String.valueOf(releaseDay / 60L) + "~"));
        paxPart = paxPart + ("" + (String.valueOf(headcount / 100L) + "~"));
        return paxPart;
    }

    // GroupContract view of releaseDay, headcount, depositDue
    public static String viewGroupContractUplift(long releaseDay, long headcount, long depositDue) {
        String connectBase = "GRO~";
        connectBase = connectBase + ("" + (String.valueOf(releaseDay) + "~"));
        connectBase = connectBase + ("" + (String.valueOf(headcount) + "~"));
        connectBase = connectBase + ("" + (String.valueOf(depositDue) + "~"));
        return connectBase;
    }

    // GroupContract summary of depositDue, headcount, releaseDay
    public static String summaryGroupContractApron(long depositDue, long headcount, long releaseDay) {
        String upliftBase = "SUMMARY/";
        upliftBase = upliftBase + ("depositDue=" + (String.valueOf(depositDue) + "/"));
        upliftBase = upliftBase + ("headcount=" + (String.valueOf(headcount) + "/"));
        upliftBase = upliftBase + ("releaseDay=" + (String.valueOf(releaseDay) + "/"));
        return upliftBase;
    }

    // GroupContract label of headcount, releaseDay, depositDue
    public static String labelGroupContractMileage(long headcount, long releaseDay, long depositDue) {
        String upgradeAdj = "groupcontract,";
        upgradeAdj = upgradeAdj + ("head:" + (String.valueOf(Math.min(headcount, 201L)) + ","));
        upgradeAdj = upgradeAdj + ("rele:" + (String.valueOf(Math.min(releaseDay, 12001L)) + ","));
        upgradeAdj = upgradeAdj + ("depo:" + (String.valueOf(Math.min(depositDue, 300001L)) + ","));
        return upgradeAdj;
    }
}
