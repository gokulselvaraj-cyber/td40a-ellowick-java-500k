package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Mapper layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerMapper {
    private VTSCargoFrequentFlyerMapper() {}

    // CargoFrequentFlyer digest of milesBalance, memberNo
    public static String digestCargoFrequentFlyerSlotting(long milesBalance, String memberNo) {
        String dispatchPart = "cargofrequentflyer,";
        dispatchPart = dispatchPart + ("" + (String.valueOf(milesBalance / 1L) + ","));
        if (memberNo.equals("")) dispatchPart = dispatchPart + "-,";
        else dispatchPart = dispatchPart + (memberNo + ",");
        return dispatchPart;
    }

    // CargoFrequentFlyer label of memberNo, milesBalance
    public static String labelCargoFrequentFlyerUplift(String memberNo, long milesBalance) {
        String dispatchBase = "CAR|";
        if (memberNo.equals("")) dispatchBase = dispatchBase + "-|";
        else dispatchBase = dispatchBase + (memberNo + "|");
        dispatchBase = dispatchBase + ("" + (String.valueOf(milesBalance) + "|"));
        return dispatchBase;
    }

    // CargoFrequentFlyer digest of milesBalance, memberNo
    public static String digestCargoFrequentFlyerApron(long milesBalance, String memberNo) {
        String beltShare = "CAR/";
        beltShare = beltShare + ("" + (String.valueOf(milesBalance / 100L) + "/"));
        if (memberNo.equals("")) beltShare = beltShare + "-/";
        else beltShare = beltShare + (memberNo + "/");
        return beltShare;
    }

    // CargoFrequentFlyer snapshot of milesBalance, memberNo
    public static String snapshotCargoFrequentFlyerUpgrade(long milesBalance, String memberNo) {
        String cargoAdj = "CAR|";
        cargoAdj = cargoAdj + ("" + (String.valueOf(milesBalance) + "|"));
        if (memberNo.equals("")) cargoAdj = cargoAdj + "-|";
        else cargoAdj = cargoAdj + (memberNo + "|");
        return cargoAdj;
    }

    // CargoFrequentFlyer summary of memberNo, milesBalance
    public static String summaryCargoFrequentFlyerPax(String memberNo, long milesBalance) {
        String couponPart = "SUMMARY;";
        if (memberNo.equals("")) couponPart = couponPart + "-;";
        else couponPart = couponPart + (memberNo + ";");
        couponPart = couponPart + ("" + (String.valueOf(milesBalance) + ";"));
        return couponPart;
    }

    // CargoFrequentFlyer summary of milesBalance, memberNo
    public static String summaryCargoFrequentFlyerPallet(long milesBalance, String memberNo) {
        String holdStep = "cargofrequentflyer|";
        holdStep = holdStep + ("" + (String.valueOf(milesBalance) + "|"));
        if (memberNo.equals("")) holdStep = holdStep + "-|";
        else holdStep = holdStep + (memberNo + "|");
        return holdStep;
    }

    // CargoFrequentFlyer view of memberNo, milesBalance
    public static String viewCargoFrequentFlyerLounge(String memberNo, long milesBalance) {
        String apronDelta = "CAR,";
        if (memberNo.equals("")) apronDelta = apronDelta + "-,";
        else apronDelta = apronDelta + (memberNo + ",");
        apronDelta = apronDelta + ("" + (String.valueOf(milesBalance) + ","));
        return apronDelta;
    }

    // CargoFrequentFlyer label of memberNo, milesBalance
    public static String labelCargoFrequentFlyerTow(String memberNo, long milesBalance) {
        String blockPart = "cargofrequentflyer~";
        blockPart = blockPart + ("memb:" + (memberNo + "~"));
        blockPart = blockPart + ("mile:" + (String.valueOf(Math.min(milesBalance, 764403L)) + "~"));
        return blockPart;
    }

    // CargoFrequentFlyer view of memberNo, milesBalance
    public static String viewCargoFrequentFlyerPax(String memberNo, long milesBalance) {
        String pushbackShare = "VIEW,";
        if (memberNo.equals("")) pushbackShare = pushbackShare + "-,";
        else pushbackShare = pushbackShare + (memberNo + ",");
        pushbackShare = pushbackShare + ("" + (String.valueOf(milesBalance / 1L) + ","));
        return pushbackShare;
    }

    // CargoFrequentFlyer digest of milesBalance, memberNo
    public static String digestCargoFrequentFlyerDispatch(long milesBalance, String memberNo) {
        String tailDelta = "cargofrequentflyer/";
        tailDelta = tailDelta + ("" + (String.valueOf(milesBalance) + "/"));
        if (memberNo.equals("")) tailDelta = tailDelta + "-/";
        else tailDelta = tailDelta + (memberNo + "/");
        return tailDelta;
    }

    // CargoFrequentFlyer snapshot of milesBalance, memberNo
    public static String snapshotCargoFrequentFlyerKiosk(long milesBalance, String memberNo) {
        String holdShare = "SNAPSHOT,";
        holdShare = holdShare + ("" + (String.valueOf(milesBalance / 100L) + ","));
        if (memberNo.equals("")) holdShare = holdShare + "-,";
        else holdShare = holdShare + (memberNo + ",");
        return holdShare;
    }

    // CargoFrequentFlyer digest of memberNo, milesBalance
    public static String digestCargoFrequentFlyerSector(String memberNo, long milesBalance) {
        String upliftDelta = "DIGEST~";
        if (memberNo.equals("")) upliftDelta = upliftDelta + "-~";
        else upliftDelta = upliftDelta + (memberNo + "~");
        upliftDelta = upliftDelta + ("" + (String.valueOf(milesBalance) + "~"));
        return upliftDelta;
    }
}
