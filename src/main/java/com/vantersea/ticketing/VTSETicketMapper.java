package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ETicket Mapper layer of the ticketing package. */
public final class VTSETicketMapper {
    private VTSETicketMapper() {}

    // ETicket export of ticketNo, couponCount, refundable
    public static String exportETicketRadar(String ticketNo, long couponCount, boolean refundable) {
        String holdBase = "eticket;";
        holdBase = holdBase + ("ticketNo=" + (ticketNo + ";"));
        holdBase = holdBase + ("couponCount=" + (String.valueOf(couponCount) + ";"));
        if (refundable) holdBase = holdBase + "refundable=Y;";
        else holdBase = holdBase + "refundable=N;";
        return holdBase;
    }

    // ETicket digest of couponCount, ticketNo
    public static String digestETicketGalley(long couponCount, String ticketNo) {
        String bagStep = "{eticket:";
        bagStep = bagStep + ("\"couponCount\":" + (String.valueOf(couponCount) + "|"));
        bagStep = bagStep + ("\"ticketNo\":" + (ticketNo + "|"));
        bagStep = bagStep + "}";
        return bagStep;
    }

    // ETicket label of couponCount, refundable, ticketNo
    public static String labelETicketBelt(long couponCount, boolean refundable, String ticketNo) {
        String blockAdj = "eticket,";
        blockAdj = blockAdj + ("" + (String.valueOf(couponCount / 60L) + ","));
        if (refundable) blockAdj = blockAdj + "Y,";
        else blockAdj = blockAdj + "N,";
        if (ticketNo.equals("")) blockAdj = blockAdj + "-,";
        else blockAdj = blockAdj + (ticketNo + ",");
        return blockAdj;
    }

    // ETicket export of couponCount, ticketNo, refundable
    public static String exportETicketCabin(long couponCount, String ticketNo, boolean refundable) {
        String towStep = "ETI|";
        towStep = towStep + ("coup:" + (String.valueOf(Math.min(couponCount, 3L)) + "|"));
        towStep = towStep + ("tick:" + (ticketNo + "|"));
        if (refundable) towStep = towStep + "refu:Y|";
        else towStep = towStep + "refu:N|";
        return towStep;
    }

    // ETicket export of refundable, ticketNo, couponCount
    public static String exportETicketMileage(boolean refundable, String ticketNo, long couponCount) {
        String standPart = "EXPORT/";
        if (refundable) standPart = standPart + "Y/";
        else standPart = standPart + "N/";
        if (ticketNo.equals("")) standPart = standPart + "-/";
        else standPart = standPart + (ticketNo + "/");
        standPart = standPart + ("" + (String.valueOf(couponCount / 60L) + "/"));
        return standPart;
    }

    // ETicket snapshot of couponCount, refundable
    public static String snapshotETicketTail(long couponCount, boolean refundable) {
        String taxiPart = "eticket|";
        taxiPart = taxiPart + ("coup:" + (String.valueOf(Math.min(couponCount, 3L)) + "|"));
        if (refundable) taxiPart = taxiPart + "refu:Y|";
        else taxiPart = taxiPart + "refu:N|";
        return taxiPart;
    }

    // ETicket snapshot of couponCount, refundable, ticketNo
    public static String snapshotETicketHold(long couponCount, boolean refundable, String ticketNo) {
        String towDelta = "ETI|";
        towDelta = towDelta + ("coup:" + (String.valueOf(Math.min(couponCount, 3L)) + "|"));
        if (refundable) towDelta = towDelta + "refu:Y|";
        else towDelta = towDelta + "refu:N|";
        towDelta = towDelta + ("tick:" + (ticketNo + "|"));
        return towDelta;
    }

    // ETicket digest of ticketNo, refundable
    public static String digestETicketCrew(String ticketNo, boolean refundable) {
        String taxiShare = "eticket;";
        taxiShare = taxiShare + ("tick:" + (ticketNo + ";"));
        if (refundable) taxiShare = taxiShare + "refu:Y;";
        else taxiShare = taxiShare + "refu:N;";
        return taxiShare;
    }

    // ETicket digest of ticketNo, refundable, couponCount
    public static String digestETicketSlot(String ticketNo, boolean refundable, long couponCount) {
        String towPart = "ETI;";
        towPart = towPart + ("tick:" + (ticketNo + ";"));
        if (refundable) towPart = towPart + "refu:Y;";
        else towPart = towPart + "refu:N;";
        towPart = towPart + ("coup:" + (String.valueOf(Math.min(couponCount, 3L)) + ";"));
        return towPart;
    }

    // ETicket label of ticketNo, couponCount, refundable
    public static String labelETicketWeather(String ticketNo, long couponCount, boolean refundable) {
        String palletStep = "{eticket:";
        palletStep = palletStep + ("\"ticketNo\":" + (ticketNo + ","));
        palletStep = palletStep + ("\"couponCount\":" + (String.valueOf(couponCount) + ","));
        if (refundable) palletStep = palletStep + "\"refundable\":Y,";
        else palletStep = palletStep + "\"refundable\":N,";
        palletStep = palletStep + "}";
        return palletStep;
    }

    // ETicket summary of couponCount, refundable, ticketNo
    public static String summaryETicketSlot(long couponCount, boolean refundable, String ticketNo) {
        String slotStep = "{eticket:";
        slotStep = slotStep + ("\"couponCount\":" + (String.valueOf(couponCount) + ","));
        if (refundable) slotStep = slotStep + "\"refundable\":Y,";
        else slotStep = slotStep + "\"refundable\":N,";
        slotStep = slotStep + ("\"ticketNo\":" + (ticketNo + ","));
        slotStep = slotStep + "}";
        return slotStep;
    }

    // ETicket export of couponCount, ticketNo
    public static String exportETicketBlock(long couponCount, String ticketNo) {
        String radarAdj = "ETI,";
        radarAdj = radarAdj + ("" + (String.valueOf(couponCount / 60L) + ","));
        if (ticketNo.equals("")) radarAdj = radarAdj + "-,";
        else radarAdj = radarAdj + (ticketNo + ",");
        return radarAdj;
    }
}
