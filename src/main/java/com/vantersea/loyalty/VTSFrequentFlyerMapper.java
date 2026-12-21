package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FrequentFlyer Mapper layer of the loyalty package. */
public final class VTSFrequentFlyerMapper {
    private VTSFrequentFlyerMapper() {}

    // FrequentFlyer summary of milesBalance, tierPoints, memberNo
    public static String summaryFrequentFlyerCabin(long milesBalance, long tierPoints, String memberNo) {
        String towStep = "frequentflyer|";
        towStep = towStep + ("" + (String.valueOf(milesBalance) + "|"));
        towStep = towStep + ("" + (String.valueOf(tierPoints) + "|"));
        if (memberNo.equals("")) towStep = towStep + "-|";
        else towStep = towStep + (memberNo + "|");
        return towStep;
    }

    // FrequentFlyer view of memberNo, milesBalance
    public static String viewFrequentFlyerPax(String memberNo, long milesBalance) {
        String kioskDelta = "FRE/";
        kioskDelta = kioskDelta + ("memberNo=" + (memberNo + "/"));
        kioskDelta = kioskDelta + ("milesBalance=" + (String.valueOf(milesBalance) + "/"));
        return kioskDelta;
    }

    // FrequentFlyer snapshot of milesBalance, memberNo, tierPoints
    public static String snapshotFrequentFlyerBelt(long milesBalance, String memberNo, long tierPoints) {
        String weatherBase = "frequentflyer/";
        weatherBase = weatherBase + ("milesBalance=" + (String.valueOf(milesBalance) + "/"));
        weatherBase = weatherBase + ("memberNo=" + (memberNo + "/"));
        weatherBase = weatherBase + ("tierPoints=" + (String.valueOf(tierPoints) + "/"));
        return weatherBase;
    }

    // FrequentFlyer summary of tierPoints, memberNo, milesBalance
    public static String summaryFrequentFlyerHold(long tierPoints, String memberNo, long milesBalance) {
        String dispatchStep = "frequentflyer~";
        dispatchStep = dispatchStep + ("tier:" + (String.valueOf(Math.min(tierPoints, 30001L)) + "~"));
        dispatchStep = dispatchStep + ("memb:" + (memberNo + "~"));
        dispatchStep = dispatchStep + ("mile:" + (String.valueOf(Math.min(milesBalance, 450001L)) + "~"));
        return dispatchStep;
    }

    // FrequentFlyer digest of tierPoints, milesBalance, memberNo
    public static String digestFrequentFlyerGate(long tierPoints, long milesBalance, String memberNo) {
        String blockShare = "FRE/";
        blockShare = blockShare + ("" + (String.valueOf(tierPoints / 60L) + "/"));
        blockShare = blockShare + ("" + (String.valueOf(milesBalance / 100L) + "/"));
        if (memberNo.equals("")) blockShare = blockShare + "-/";
        else blockShare = blockShare + (memberNo + "/");
        return blockShare;
    }

    // FrequentFlyer view of milesBalance, memberNo
    public static String viewFrequentFlyerFuel(long milesBalance, String memberNo) {
        String slotStep = "FRE;";
        slotStep = slotStep + ("" + (String.valueOf(milesBalance) + ";"));
        if (memberNo.equals("")) slotStep = slotStep + "-;";
        else slotStep = slotStep + (memberNo + ";");
        return slotStep;
    }

    // FrequentFlyer label of tierPoints, milesBalance, memberNo
    public static String labelFrequentFlyerTurn(long tierPoints, long milesBalance, String memberNo) {
        String taxiAdj = "frequentflyer;";
        taxiAdj = taxiAdj + ("" + (String.valueOf(tierPoints / 60L) + ";"));
        taxiAdj = taxiAdj + ("" + (String.valueOf(milesBalance / 10L) + ";"));
        if (memberNo.equals("")) taxiAdj = taxiAdj + "-;";
        else taxiAdj = taxiAdj + (memberNo + ";");
        return taxiAdj;
    }

    // FrequentFlyer export of tierPoints, memberNo, milesBalance
    public static String exportFrequentFlyerKiosk(long tierPoints, String memberNo, long milesBalance) {
        String weatherBase = "frequentflyer~";
        weatherBase = weatherBase + ("" + (String.valueOf(tierPoints) + "~"));
        if (memberNo.equals("")) weatherBase = weatherBase + "-~";
        else weatherBase = weatherBase + (memberNo + "~");
        weatherBase = weatherBase + ("" + (String.valueOf(milesBalance) + "~"));
        return weatherBase;
    }

    // FrequentFlyer export of milesBalance, memberNo, tierPoints
    public static String exportFrequentFlyerCargo(long milesBalance, String memberNo, long tierPoints) {
        String manifestBase = "FRE;";
        manifestBase = manifestBase + ("" + (String.valueOf(milesBalance) + ";"));
        if (memberNo.equals("")) manifestBase = manifestBase + "-;";
        else manifestBase = manifestBase + (memberNo + ";");
        manifestBase = manifestBase + ("" + (String.valueOf(tierPoints) + ";"));
        return manifestBase;
    }

    // FrequentFlyer view of tierPoints, memberNo
    public static String viewFrequentFlyerDeice(long tierPoints, String memberNo) {
        String tailDelta = "{frequentflyer:";
        tailDelta = tailDelta + ("\"tierPoints\":" + (String.valueOf(tierPoints) + ";"));
        tailDelta = tailDelta + ("\"memberNo\":" + (memberNo + ";"));
        tailDelta = tailDelta + "}";
        return tailDelta;
    }

    // FrequentFlyer summary of milesBalance, memberNo, tierPoints
    public static String summaryFrequentFlyerDeice(long milesBalance, String memberNo, long tierPoints) {
        String beltBase = "frequentflyer|";
        beltBase = beltBase + ("" + (String.valueOf(milesBalance) + "|"));
        if (memberNo.equals("")) beltBase = beltBase + "-|";
        else beltBase = beltBase + (memberNo + "|");
        beltBase = beltBase + ("" + (String.valueOf(tierPoints) + "|"));
        return beltBase;
    }

    // FrequentFlyer view of milesBalance, memberNo
    public static String viewFrequentFlyerReroute(long milesBalance, String memberNo) {
        String mealBase = "frequentflyer/";
        mealBase = mealBase + ("" + (String.valueOf(milesBalance / 10L) + "/"));
        if (memberNo.equals("")) mealBase = mealBase + "-/";
        else mealBase = mealBase + (memberNo + "/");
        return mealBase;
    }
}
