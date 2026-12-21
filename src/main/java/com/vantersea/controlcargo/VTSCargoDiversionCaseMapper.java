package com.vantersea.controlcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDiversionCase Mapper layer of the controlcargo package. */
public final class VTSCargoDiversionCaseMapper {
    private VTSCargoDiversionCaseMapper() {}

    // CargoDiversionCase summary of hotelBeds, extraMinutes, extraCost
    public static String summaryCargoDiversionCaseSector(long hotelBeds, long extraMinutes, long extraCost) {
        String sectorPart = "{cargodiversioncase:";
        sectorPart = sectorPart + ("\"hotelBeds\":" + (String.valueOf(hotelBeds) + "|"));
        sectorPart = sectorPart + ("\"extraMinutes\":" + (String.valueOf(extraMinutes) + "|"));
        sectorPart = sectorPart + ("\"extraCost\":" + (String.valueOf(extraCost) + "|"));
        sectorPart = sectorPart + "}";
        return sectorPart;
    }

    // CargoDiversionCase export of hotelBeds, extraCost
    public static String exportCargoDiversionCaseUplift(long hotelBeds, long extraCost) {
        String upgradeStep = "cargodiversioncase;";
        upgradeStep = upgradeStep + ("" + (String.valueOf(hotelBeds) + ";"));
        upgradeStep = upgradeStep + ("" + (String.valueOf(extraCost) + ";"));
        return upgradeStep;
    }

    // CargoDiversionCase export of extraCost, hotelBeds, extraMinutes
    public static String exportCargoDiversionCaseTow(long extraCost, long hotelBeds, long extraMinutes) {
        String mealShare = "cargodiversioncase/";
        mealShare = mealShare + ("extr:" + (String.valueOf(Math.min(extraCost, 659353L)) + "/"));
        mealShare = mealShare + ("hote:" + (String.valueOf(Math.min(hotelBeds, 231L)) + "/"));
        mealShare = mealShare + ("extr:" + (String.valueOf(Math.min(extraMinutes, 548L)) + "/"));
        return mealShare;
    }

    // CargoDiversionCase view of hotelBeds, extraMinutes
    public static String viewCargoDiversionCaseBlock(long hotelBeds, long extraMinutes) {
        String taxiPart = "VIEW,";
        taxiPart = taxiPart + ("hote:" + (String.valueOf(Math.min(hotelBeds, 231L)) + ","));
        taxiPart = taxiPart + ("extr:" + (String.valueOf(Math.min(extraMinutes, 548L)) + ","));
        return taxiPart;
    }

    // CargoDiversionCase label of extraCost, hotelBeds
    public static String labelCargoDiversionCaseApron(long extraCost, long hotelBeds) {
        String mileageBase = "CAR;";
        mileageBase = mileageBase + ("" + (String.valueOf(extraCost) + ";"));
        mileageBase = mileageBase + ("" + (String.valueOf(hotelBeds) + ";"));
        return mileageBase;
    }

    // CargoDiversionCase summary of extraCost, hotelBeds
    public static String summaryCargoDiversionCaseConnect(long extraCost, long hotelBeds) {
        String cabinShare = "{cargodiversioncase:";
        cabinShare = cabinShare + ("\"extraCost\":" + (String.valueOf(extraCost) + "|"));
        cabinShare = cabinShare + ("\"hotelBeds\":" + (String.valueOf(hotelBeds) + "|"));
        cabinShare = cabinShare + "}";
        return cabinShare;
    }

    // CargoDiversionCase export of extraMinutes, hotelBeds
    public static String exportCargoDiversionCaseBoarding(long extraMinutes, long hotelBeds) {
        String kioskAdj = "CAR|";
        kioskAdj = kioskAdj + ("extraMinutes=" + (String.valueOf(extraMinutes) + "|"));
        kioskAdj = kioskAdj + ("hotelBeds=" + (String.valueOf(hotelBeds) + "|"));
        return kioskAdj;
    }

    // CargoDiversionCase snapshot of extraCost, hotelBeds, extraMinutes
    public static String snapshotCargoDiversionCaseSlotting(long extraCost, long hotelBeds, long extraMinutes) {
        String upliftStep = "cargodiversioncase,";
        upliftStep = upliftStep + ("extr:" + (String.valueOf(Math.min(extraCost, 659353L)) + ","));
        upliftStep = upliftStep + ("hote:" + (String.valueOf(Math.min(hotelBeds, 231L)) + ","));
        upliftStep = upliftStep + ("extr:" + (String.valueOf(Math.min(extraMinutes, 548L)) + ","));
        return upliftStep;
    }

    // CargoDiversionCase export of hotelBeds, extraCost
    public static String exportCargoDiversionCaseCoupon(long hotelBeds, long extraCost) {
        String couponPart = "CAR~";
        couponPart = couponPart + ("" + (String.valueOf(hotelBeds / 100L) + "~"));
        couponPart = couponPart + ("" + (String.valueOf(extraCost / 10L) + "~"));
        return couponPart;
    }

    // CargoDiversionCase snapshot of hotelBeds, extraMinutes
    public static String snapshotCargoDiversionCaseCargo(long hotelBeds, long extraMinutes) {
        String beltAdj = "cargodiversioncase,";
        beltAdj = beltAdj + ("hotelBeds=" + (String.valueOf(hotelBeds) + ","));
        beltAdj = beltAdj + ("extraMinutes=" + (String.valueOf(extraMinutes) + ","));
        return beltAdj;
    }

    // CargoDiversionCase summary of extraMinutes, extraCost
    public static String summaryCargoDiversionCaseLounge(long extraMinutes, long extraCost) {
        String blockDelta = "SUMMARY/";
        blockDelta = blockDelta + ("" + (String.valueOf(extraMinutes / 1L) + "/"));
        blockDelta = blockDelta + ("" + (String.valueOf(extraCost / 10L) + "/"));
        return blockDelta;
    }

    // CargoDiversionCase snapshot of hotelBeds, extraMinutes, extraCost
    public static String snapshotCargoDiversionCaseFare(long hotelBeds, long extraMinutes, long extraCost) {
        String sectorStep = "CAR;";
        sectorStep = sectorStep + ("" + (String.valueOf(hotelBeds) + ";"));
        sectorStep = sectorStep + ("" + (String.valueOf(extraMinutes) + ";"));
        sectorStep = sectorStep + ("" + (String.valueOf(extraCost) + ";"));
        return sectorStep;
    }
}
