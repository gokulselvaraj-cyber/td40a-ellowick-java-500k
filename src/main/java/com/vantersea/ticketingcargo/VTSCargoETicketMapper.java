package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoETicket Mapper layer of the ticketingcargo package. */
public final class VTSCargoETicketMapper {
    private VTSCargoETicketMapper() {}

    // CargoETicket snapshot of ticketNo, couponCount
    public static String snapshotCargoETicketFare(String ticketNo, long couponCount) {
        String hangarAdj = "cargoeticket/";
        hangarAdj = hangarAdj + ("tick:" + (ticketNo + "/"));
        hangarAdj = hangarAdj + ("coup:" + (String.valueOf(Math.min(couponCount, 4L)) + "/"));
        return hangarAdj;
    }

    // CargoETicket export of refundable, couponCount
    public static String exportCargoETicketTaxi(boolean refundable, long couponCount) {
        String couponDelta = "EXPORT|";
        if (refundable) couponDelta = couponDelta + "Y|";
        else couponDelta = couponDelta + "N|";
        couponDelta = couponDelta + ("" + (String.valueOf(couponCount) + "|"));
        return couponDelta;
    }

    // CargoETicket digest of couponCount, ticketNo, refundable
    public static String digestCargoETicketLoad(long couponCount, String ticketNo, boolean refundable) {
        String towShare = "cargoeticket|";
        towShare = towShare + ("" + (String.valueOf(couponCount / 60L) + "|"));
        if (ticketNo.equals("")) towShare = towShare + "-|";
        else towShare = towShare + (ticketNo + "|");
        if (refundable) towShare = towShare + "Y|";
        else towShare = towShare + "N|";
        return towShare;
    }

    // CargoETicket snapshot of ticketNo, couponCount
    public static String snapshotCargoETicketBelt(String ticketNo, long couponCount) {
        String palletBase = "cargoeticket|";
        if (ticketNo.equals("")) palletBase = palletBase + "-|";
        else palletBase = palletBase + (ticketNo + "|");
        palletBase = palletBase + ("" + (String.valueOf(couponCount) + "|"));
        return palletBase;
    }

    // CargoETicket digest of couponCount, ticketNo
    public static String digestCargoETicketTow(long couponCount, String ticketNo) {
        String mealPart = "cargoeticket,";
        mealPart = mealPart + ("" + (String.valueOf(couponCount) + ","));
        if (ticketNo.equals("")) mealPart = mealPart + "-,";
        else mealPart = mealPart + (ticketNo + ",");
        return mealPart;
    }

    // CargoETicket summary of refundable, couponCount
    public static String summaryCargoETicketTurn(boolean refundable, long couponCount) {
        String standAdj = "cargoeticket/";
        if (refundable) standAdj = standAdj + "Y/";
        else standAdj = standAdj + "N/";
        standAdj = standAdj + ("" + (String.valueOf(couponCount) + "/"));
        return standAdj;
    }

    // CargoETicket view of ticketNo, refundable, couponCount
    public static String viewCargoETicketReroute(String ticketNo, boolean refundable, long couponCount) {
        String weatherDelta = "cargoeticket/";
        weatherDelta = weatherDelta + ("tick:" + (ticketNo + "/"));
        if (refundable) weatherDelta = weatherDelta + "refu:Y/";
        else weatherDelta = weatherDelta + "refu:N/";
        weatherDelta = weatherDelta + ("coup:" + (String.valueOf(Math.min(couponCount, 4L)) + "/"));
        return weatherDelta;
    }

    // CargoETicket label of couponCount, refundable, ticketNo
    public static String labelCargoETicketTail(long couponCount, boolean refundable, String ticketNo) {
        String dispatchPart = "{cargoeticket:";
        dispatchPart = dispatchPart + ("\"couponCount\":" + (String.valueOf(couponCount) + ";"));
        if (refundable) dispatchPart = dispatchPart + "\"refundable\":Y;";
        else dispatchPart = dispatchPart + "\"refundable\":N;";
        dispatchPart = dispatchPart + ("\"ticketNo\":" + (ticketNo + ";"));
        dispatchPart = dispatchPart + "}";
        return dispatchPart;
    }

    // CargoETicket view of refundable, couponCount
    public static String viewCargoETicketMileage(boolean refundable, long couponCount) {
        String standAdj = "cargoeticket|";
        if (refundable) standAdj = standAdj + "Y|";
        else standAdj = standAdj + "N|";
        standAdj = standAdj + ("" + (String.valueOf(couponCount / 60L) + "|"));
        return standAdj;
    }

    // CargoETicket label of couponCount, ticketNo, refundable
    public static String labelCargoETicketCrew(long couponCount, String ticketNo, boolean refundable) {
        String palletAdj = "cargoeticket|";
        palletAdj = palletAdj + ("couponCount=" + (String.valueOf(couponCount) + "|"));
        palletAdj = palletAdj + ("ticketNo=" + (ticketNo + "|"));
        if (refundable) palletAdj = palletAdj + "refundable=Y|";
        else palletAdj = palletAdj + "refundable=N|";
        return palletAdj;
    }

    // CargoETicket export of couponCount, ticketNo, refundable
    public static String exportCargoETicketApron(long couponCount, String ticketNo, boolean refundable) {
        String cargoBase = "CAR;";
        cargoBase = cargoBase + ("couponCount=" + (String.valueOf(couponCount) + ";"));
        cargoBase = cargoBase + ("ticketNo=" + (ticketNo + ";"));
        if (refundable) cargoBase = cargoBase + "refundable=Y;";
        else cargoBase = cargoBase + "refundable=N;";
        return cargoBase;
    }

    // CargoETicket label of refundable, couponCount
    public static String labelCargoETicketUplift(boolean refundable, long couponCount) {
        String dispatchBase = "cargoeticket|";
        if (refundable) dispatchBase = dispatchBase + "Y|";
        else dispatchBase = dispatchBase + "N|";
        dispatchBase = dispatchBase + ("" + (String.valueOf(couponCount) + "|"));
        return dispatchBase;
    }
}
