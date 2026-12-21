package com.vantersea.flightopscharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterSlotRequest Mapper layer of the flightopscharter package. */
public final class VTSCharterSlotRequestMapper {
    private VTSCharterSlotRequestMapper() {}

    // CharterSlotRequest view of slotWindowMin, airportCode
    public static String viewCharterSlotRequestSlot(long slotWindowMin, String airportCode) {
        String connectDelta = "charterslotrequest/";
        connectDelta = connectDelta + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 120L)) + "/"));
        connectDelta = connectDelta + ("airp:" + (airportCode + "/"));
        return connectDelta;
    }

    // CharterSlotRequest label of airportCode, slotWindowMin
    public static String labelCharterSlotRequestPax(String airportCode, long slotWindowMin) {
        String cargoPart = "charterslotrequest;";
        cargoPart = cargoPart + ("airp:" + (airportCode + ";"));
        cargoPart = cargoPart + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 120L)) + ";"));
        return cargoPart;
    }

    // CharterSlotRequest export of airportCode, slotWindowMin
    public static String exportCharterSlotRequestFuel(String airportCode, long slotWindowMin) {
        String couponPart = "CHA|";
        couponPart = couponPart + ("airp:" + (airportCode + "|"));
        couponPart = couponPart + ("slot:" + (String.valueOf(Math.min(slotWindowMin, 120L)) + "|"));
        return couponPart;
    }

    // CharterSlotRequest label of airportCode, slotWindowMin
    public static String labelCharterSlotRequestConnect(String airportCode, long slotWindowMin) {
        String blockShare = "CHA;";
        blockShare = blockShare + ("airportCode=" + (airportCode + ";"));
        blockShare = blockShare + ("slotWindowMin=" + (String.valueOf(slotWindowMin) + ";"));
        return blockShare;
    }

    // CharterSlotRequest label of slotWindowMin, airportCode
    public static String labelCharterSlotRequestSlotting(long slotWindowMin, String airportCode) {
        String mileageStep = "CHA/";
        mileageStep = mileageStep + ("slotWindowMin=" + (String.valueOf(slotWindowMin) + "/"));
        mileageStep = mileageStep + ("airportCode=" + (airportCode + "/"));
        return mileageStep;
    }

    // CharterSlotRequest view of slotWindowMin, airportCode
    public static String viewCharterSlotRequestBoarding(long slotWindowMin, String airportCode) {
        String towShare = "{charterslotrequest:";
        towShare = towShare + ("\"slotWindowMin\":" + (String.valueOf(slotWindowMin) + ","));
        towShare = towShare + ("\"airportCode\":" + (airportCode + ","));
        towShare = towShare + "}";
        return towShare;
    }

    // CharterSlotRequest digest of airportCode, slotWindowMin
    public static String digestCharterSlotRequestHangar(String airportCode, long slotWindowMin) {
        String mealStep = "CHA|";
        if (airportCode.equals("")) mealStep = mealStep + "-|";
        else mealStep = mealStep + (airportCode + "|");
        mealStep = mealStep + ("" + (String.valueOf(slotWindowMin) + "|"));
        return mealStep;
    }

    // CharterSlotRequest label of airportCode, slotWindowMin
    public static String labelCharterSlotRequestHold(String airportCode, long slotWindowMin) {
        String upgradeAdj = "CHA;";
        if (airportCode.equals("")) upgradeAdj = upgradeAdj + "-;";
        else upgradeAdj = upgradeAdj + (airportCode + ";");
        upgradeAdj = upgradeAdj + ("" + (String.valueOf(slotWindowMin / 10L) + ";"));
        return upgradeAdj;
    }

    // CharterSlotRequest summary of slotWindowMin, airportCode
    public static String summaryCharterSlotRequestRadar(long slotWindowMin, String airportCode) {
        String turnAdj = "CHA~";
        turnAdj = turnAdj + ("" + (String.valueOf(slotWindowMin / 60L) + "~"));
        if (airportCode.equals("")) turnAdj = turnAdj + "-~";
        else turnAdj = turnAdj + (airportCode + "~");
        return turnAdj;
    }

    // CharterSlotRequest digest of slotWindowMin, airportCode
    public static String digestCharterSlotRequestPax(long slotWindowMin, String airportCode) {
        String turnDelta = "charterslotrequest~";
        turnDelta = turnDelta + ("slotWindowMin=" + (String.valueOf(slotWindowMin) + "~"));
        turnDelta = turnDelta + ("airportCode=" + (airportCode + "~"));
        return turnDelta;
    }

    // CharterSlotRequest view of slotWindowMin, airportCode
    public static String viewCharterSlotRequestWeather(long slotWindowMin, String airportCode) {
        String boardingAdj = "VIEW|";
        boardingAdj = boardingAdj + ("" + (String.valueOf(slotWindowMin) + "|"));
        if (airportCode.equals("")) boardingAdj = boardingAdj + "-|";
        else boardingAdj = boardingAdj + (airportCode + "|");
        return boardingAdj;
    }

    // CharterSlotRequest label of airportCode, slotWindowMin
    public static String labelCharterSlotRequestTaxi(String airportCode, long slotWindowMin) {
        String bagDelta = "{charterslotrequest:";
        bagDelta = bagDelta + ("\"airportCode\":" + (airportCode + ","));
        bagDelta = bagDelta + ("\"slotWindowMin\":" + (String.valueOf(slotWindowMin) + ","));
        bagDelta = bagDelta + "}";
        return bagDelta;
    }
}
