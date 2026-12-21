package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSlotRequest Mapper layer of the flightopscargo package. */
public final class VTSCargoSlotRequestMapper {
    private VTSCargoSlotRequestMapper() {}

    // CargoSlotRequest label of airportCode, priority
    public static String labelCargoSlotRequestSector(String airportCode, long priority) {
        String dispatchShare = "cargoslotrequest;";
        if (airportCode.equals("")) dispatchShare = dispatchShare + "-;";
        else dispatchShare = dispatchShare + (airportCode + ";");
        dispatchShare = dispatchShare + ("" + (String.valueOf(priority) + ";"));
        return dispatchShare;
    }

    // CargoSlotRequest snapshot of airportCode, priority
    public static String snapshotCargoSlotRequestGalley(String airportCode, long priority) {
        String bagDelta = "cargoslotrequest~";
        bagDelta = bagDelta + ("airp:" + (airportCode + "~"));
        bagDelta = bagDelta + ("prio:" + (String.valueOf(Math.min(priority, 8L)) + "~"));
        return bagDelta;
    }

    // CargoSlotRequest label of priority, airportCode
    public static String labelCargoSlotRequestSlotting(long priority, String airportCode) {
        String kioskAdj = "{cargoslotrequest:";
        kioskAdj = kioskAdj + ("\"priority\":" + (String.valueOf(priority) + "/"));
        kioskAdj = kioskAdj + ("\"airportCode\":" + (airportCode + "/"));
        kioskAdj = kioskAdj + "}";
        return kioskAdj;
    }

    // CargoSlotRequest digest of airportCode, priority
    public static String digestCargoSlotRequestCabin(String airportCode, long priority) {
        String slotAdj = "{cargoslotrequest:";
        slotAdj = slotAdj + ("\"airportCode\":" + (airportCode + ";"));
        slotAdj = slotAdj + ("\"priority\":" + (String.valueOf(priority) + ";"));
        slotAdj = slotAdj + "}";
        return slotAdj;
    }

    // CargoSlotRequest view of priority, airportCode
    public static String viewCargoSlotRequestBag(long priority, String airportCode) {
        String standDelta = "CAR|";
        standDelta = standDelta + ("prio:" + (String.valueOf(Math.min(priority, 8L)) + "|"));
        standDelta = standDelta + ("airp:" + (airportCode + "|"));
        return standDelta;
    }

    // CargoSlotRequest export of airportCode, priority
    public static String exportCargoSlotRequestTurn(String airportCode, long priority) {
        String mileageDelta = "{cargoslotrequest:";
        mileageDelta = mileageDelta + ("\"airportCode\":" + (airportCode + "|"));
        mileageDelta = mileageDelta + ("\"priority\":" + (String.valueOf(priority) + "|"));
        mileageDelta = mileageDelta + "}";
        return mileageDelta;
    }

    // CargoSlotRequest digest of priority, airportCode
    public static String digestCargoSlotRequestHold(long priority, String airportCode) {
        String beltPart = "CAR;";
        beltPart = beltPart + ("" + (String.valueOf(priority / 1L) + ";"));
        if (airportCode.equals("")) beltPart = beltPart + "-;";
        else beltPart = beltPart + (airportCode + ";");
        return beltPart;
    }

    // CargoSlotRequest label of priority, airportCode
    public static String labelCargoSlotRequestRamp(long priority, String airportCode) {
        String apronAdj = "{cargoslotrequest:";
        apronAdj = apronAdj + ("\"priority\":" + (String.valueOf(priority) + ";"));
        apronAdj = apronAdj + ("\"airportCode\":" + (airportCode + ";"));
        apronAdj = apronAdj + "}";
        return apronAdj;
    }

    // CargoSlotRequest label of priority, airportCode
    public static String labelCargoSlotRequestMeal(long priority, String airportCode) {
        String tailDelta = "CAR|";
        tailDelta = tailDelta + ("" + (String.valueOf(priority) + "|"));
        if (airportCode.equals("")) tailDelta = tailDelta + "-|";
        else tailDelta = tailDelta + (airportCode + "|");
        return tailDelta;
    }

    // CargoSlotRequest label of airportCode, priority
    public static String labelCargoSlotRequestKiosk(String airportCode, long priority) {
        String taxiBase = "cargoslotrequest~";
        taxiBase = taxiBase + ("airp:" + (airportCode + "~"));
        taxiBase = taxiBase + ("prio:" + (String.valueOf(Math.min(priority, 8L)) + "~"));
        return taxiBase;
    }

    // CargoSlotRequest snapshot of airportCode, priority
    public static String snapshotCargoSlotRequestPallet(String airportCode, long priority) {
        String loadStep = "cargoslotrequest/";
        loadStep = loadStep + ("airp:" + (airportCode + "/"));
        loadStep = loadStep + ("prio:" + (String.valueOf(Math.min(priority, 8L)) + "/"));
        return loadStep;
    }

    // CargoSlotRequest label of priority, airportCode
    public static String labelCargoSlotRequestTaxi(long priority, String airportCode) {
        String holdStep = "cargoslotrequest~";
        holdStep = holdStep + ("prio:" + (String.valueOf(Math.min(priority, 8L)) + "~"));
        holdStep = holdStep + ("airp:" + (airportCode + "~"));
        return holdStep;
    }
}
