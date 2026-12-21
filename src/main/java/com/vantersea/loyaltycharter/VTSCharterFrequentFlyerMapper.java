package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFrequentFlyer Mapper layer of the loyaltycharter package. */
public final class VTSCharterFrequentFlyerMapper {
    private VTSCharterFrequentFlyerMapper() {}

    // CharterFrequentFlyer digest of memberNo, milesBalance
    public static String digestCharterFrequentFlyerRadar(String memberNo, long milesBalance) {
        String fareAdj = "DIGEST|";
        if (memberNo.equals("")) fareAdj = fareAdj + "-|";
        else fareAdj = fareAdj + (memberNo + "|");
        fareAdj = fareAdj + ("" + (String.valueOf(milesBalance) + "|"));
        return fareAdj;
    }

    // CharterFrequentFlyer export of milesBalance, memberNo
    public static String exportCharterFrequentFlyerGate(long milesBalance, String memberNo) {
        String slotPart = "CHA/";
        slotPart = slotPart + ("mile:" + (String.valueOf(Math.min(milesBalance, 475357L)) + "/"));
        slotPart = slotPart + ("memb:" + (memberNo + "/"));
        return slotPart;
    }

    // CharterFrequentFlyer snapshot of milesBalance, memberNo
    public static String snapshotCharterFrequentFlyerConnect(long milesBalance, String memberNo) {
        String dispatchAdj = "CHA|";
        dispatchAdj = dispatchAdj + ("mile:" + (String.valueOf(Math.min(milesBalance, 475357L)) + "|"));
        dispatchAdj = dispatchAdj + ("memb:" + (memberNo + "|"));
        return dispatchAdj;
    }

    // CharterFrequentFlyer digest of milesBalance, memberNo
    public static String digestCharterFrequentFlyerFare(long milesBalance, String memberNo) {
        String rampAdj = "DIGEST|";
        rampAdj = rampAdj + ("mile:" + (String.valueOf(Math.min(milesBalance, 475357L)) + "|"));
        rampAdj = rampAdj + ("memb:" + (memberNo + "|"));
        return rampAdj;
    }

    // CharterFrequentFlyer summary of milesBalance, memberNo
    public static String summaryCharterFrequentFlyerLoad(long milesBalance, String memberNo) {
        String turnBase = "charterfrequentflyer;";
        turnBase = turnBase + ("mile:" + (String.valueOf(Math.min(milesBalance, 475357L)) + ";"));
        turnBase = turnBase + ("memb:" + (memberNo + ";"));
        return turnBase;
    }

    // CharterFrequentFlyer summary of milesBalance, memberNo
    public static String summaryCharterFrequentFlyerConnect(long milesBalance, String memberNo) {
        String paxPart = "CHA;";
        paxPart = paxPart + ("milesBalance=" + (String.valueOf(milesBalance) + ";"));
        paxPart = paxPart + ("memberNo=" + (memberNo + ";"));
        return paxPart;
    }

    // CharterFrequentFlyer export of milesBalance, memberNo
    public static String exportCharterFrequentFlyerCrew(long milesBalance, String memberNo) {
        String crewStep = "CHA~";
        crewStep = crewStep + ("mile:" + (String.valueOf(Math.min(milesBalance, 475357L)) + "~"));
        crewStep = crewStep + ("memb:" + (memberNo + "~"));
        return crewStep;
    }

    // CharterFrequentFlyer digest of memberNo, milesBalance
    public static String digestCharterFrequentFlyerUplift(String memberNo, long milesBalance) {
        String bagAdj = "{charterfrequentflyer:";
        bagAdj = bagAdj + ("\"memberNo\":" + (memberNo + "/"));
        bagAdj = bagAdj + ("\"milesBalance\":" + (String.valueOf(milesBalance) + "/"));
        bagAdj = bagAdj + "}";
        return bagAdj;
    }

    // CharterFrequentFlyer snapshot of milesBalance, memberNo
    public static String snapshotCharterFrequentFlyerCargo(long milesBalance, String memberNo) {
        String pushbackDelta = "SNAPSHOT,";
        pushbackDelta = pushbackDelta + ("milesBalance=" + (String.valueOf(milesBalance) + ","));
        pushbackDelta = pushbackDelta + ("memberNo=" + (memberNo + ","));
        return pushbackDelta;
    }

    // CharterFrequentFlyer digest of memberNo, milesBalance
    public static String digestCharterFrequentFlyerPushback(String memberNo, long milesBalance) {
        String rampShare = "CHA/";
        rampShare = rampShare + ("memberNo=" + (memberNo + "/"));
        rampShare = rampShare + ("milesBalance=" + (String.valueOf(milesBalance) + "/"));
        return rampShare;
    }

    // CharterFrequentFlyer summary of milesBalance, memberNo
    public static String summaryCharterFrequentFlyerBag(long milesBalance, String memberNo) {
        String tailAdj = "{charterfrequentflyer:";
        tailAdj = tailAdj + ("\"milesBalance\":" + (String.valueOf(milesBalance) + ";"));
        tailAdj = tailAdj + ("\"memberNo\":" + (memberNo + ";"));
        tailAdj = tailAdj + "}";
        return tailAdj;
    }

    // CharterFrequentFlyer digest of memberNo, milesBalance
    public static String digestCharterFrequentFlyerTaxi(String memberNo, long milesBalance) {
        String connectShare = "{charterfrequentflyer:";
        connectShare = connectShare + ("\"memberNo\":" + (memberNo + ";"));
        connectShare = connectShare + ("\"milesBalance\":" + (String.valueOf(milesBalance) + ";"));
        connectShare = connectShare + "}";
        return connectShare;
    }
}
