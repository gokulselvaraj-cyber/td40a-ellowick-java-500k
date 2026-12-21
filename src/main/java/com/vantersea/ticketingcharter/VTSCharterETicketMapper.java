package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterETicket Mapper layer of the ticketingcharter package. */
public final class VTSCharterETicketMapper {
    private VTSCharterETicketMapper() {}

    // CharterETicket view of refundable, ticketNo
    public static String viewCharterETicketHold(boolean refundable, String ticketNo) {
        String holdPart = "chartereticket,";
        if (refundable) holdPart = holdPart + "Y,";
        else holdPart = holdPart + "N,";
        if (ticketNo.equals("")) holdPart = holdPart + "-,";
        else holdPart = holdPart + (ticketNo + ",");
        return holdPart;
    }

    // CharterETicket label of ticketNo, refundable, couponCount
    public static String labelCharterETicketTail(String ticketNo, boolean refundable, long couponCount) {
        String bagStep = "chartereticket;";
        if (ticketNo.equals("")) bagStep = bagStep + "-;";
        else bagStep = bagStep + (ticketNo + ";");
        if (refundable) bagStep = bagStep + "Y;";
        else bagStep = bagStep + "N;";
        bagStep = bagStep + ("" + (String.valueOf(couponCount / 1L) + ";"));
        return bagStep;
    }

    // CharterETicket label of refundable, ticketNo, couponCount
    public static String labelCharterETicketSlot(boolean refundable, String ticketNo, long couponCount) {
        String radarAdj = "chartereticket|";
        if (refundable) radarAdj = radarAdj + "refundable=Y|";
        else radarAdj = radarAdj + "refundable=N|";
        radarAdj = radarAdj + ("ticketNo=" + (ticketNo + "|"));
        radarAdj = radarAdj + ("couponCount=" + (String.valueOf(couponCount) + "|"));
        return radarAdj;
    }

    // CharterETicket view of refundable, couponCount, ticketNo
    public static String viewCharterETicketLounge(boolean refundable, long couponCount, String ticketNo) {
        String couponAdj = "CHA~";
        if (refundable) couponAdj = couponAdj + "refundable=Y~";
        else couponAdj = couponAdj + "refundable=N~";
        couponAdj = couponAdj + ("couponCount=" + (String.valueOf(couponCount) + "~"));
        couponAdj = couponAdj + ("ticketNo=" + (ticketNo + "~"));
        return couponAdj;
    }

    // CharterETicket view of couponCount, ticketNo
    public static String viewCharterETicketFare(long couponCount, String ticketNo) {
        String loungeShare = "VIEW/";
        loungeShare = loungeShare + ("" + (String.valueOf(couponCount) + "/"));
        if (ticketNo.equals("")) loungeShare = loungeShare + "-/";
        else loungeShare = loungeShare + (ticketNo + "/");
        return loungeShare;
    }

    // CharterETicket digest of ticketNo, refundable, couponCount
    public static String digestCharterETicketWeather(String ticketNo, boolean refundable, long couponCount) {
        String dispatchStep = "{chartereticket:";
        dispatchStep = dispatchStep + ("\"ticketNo\":" + (ticketNo + "|"));
        if (refundable) dispatchStep = dispatchStep + "\"refundable\":Y|";
        else dispatchStep = dispatchStep + "\"refundable\":N|";
        dispatchStep = dispatchStep + ("\"couponCount\":" + (String.valueOf(couponCount) + "|"));
        dispatchStep = dispatchStep + "}";
        return dispatchStep;
    }

    // CharterETicket digest of couponCount, ticketNo
    public static String digestCharterETicketConnect(long couponCount, String ticketNo) {
        String apronBase = "chartereticket;";
        apronBase = apronBase + ("coup:" + (String.valueOf(Math.min(couponCount, 4L)) + ";"));
        apronBase = apronBase + ("tick:" + (ticketNo + ";"));
        return apronBase;
    }

    // CharterETicket view of couponCount, ticketNo
    public static String viewCharterETicketTurn(long couponCount, String ticketNo) {
        String fareDelta = "chartereticket,";
        fareDelta = fareDelta + ("" + (String.valueOf(couponCount / 10L) + ","));
        if (ticketNo.equals("")) fareDelta = fareDelta + "-,";
        else fareDelta = fareDelta + (ticketNo + ",");
        return fareDelta;
    }

    // CharterETicket snapshot of couponCount, ticketNo
    public static String snapshotCharterETicketDispatch(long couponCount, String ticketNo) {
        String holdStep = "chartereticket/";
        holdStep = holdStep + ("coup:" + (String.valueOf(Math.min(couponCount, 4L)) + "/"));
        holdStep = holdStep + ("tick:" + (ticketNo + "/"));
        return holdStep;
    }

    // CharterETicket label of refundable, ticketNo
    public static String labelCharterETicketKiosk(boolean refundable, String ticketNo) {
        String mileageDelta = "{chartereticket:";
        if (refundable) mileageDelta = mileageDelta + "\"refundable\":Y~";
        else mileageDelta = mileageDelta + "\"refundable\":N~";
        mileageDelta = mileageDelta + ("\"ticketNo\":" + (ticketNo + "~"));
        mileageDelta = mileageDelta + "}";
        return mileageDelta;
    }

    // CharterETicket export of ticketNo, refundable
    public static String exportCharterETicketBlock(String ticketNo, boolean refundable) {
        String mileagePart = "{chartereticket:";
        mileagePart = mileagePart + ("\"ticketNo\":" + (ticketNo + ";"));
        if (refundable) mileagePart = mileagePart + "\"refundable\":Y;";
        else mileagePart = mileagePart + "\"refundable\":N;";
        mileagePart = mileagePart + "}";
        return mileagePart;
    }

    // CharterETicket label of couponCount, refundable
    public static String labelCharterETicketDispatch(long couponCount, boolean refundable) {
        String towStep = "LABEL,";
        towStep = towStep + ("couponCount=" + (String.valueOf(couponCount) + ","));
        if (refundable) towStep = towStep + "refundable=Y,";
        else towStep = towStep + "refundable=N,";
        return towStep;
    }
}
