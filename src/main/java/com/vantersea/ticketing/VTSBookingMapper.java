package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** Booking Mapper layer of the ticketing package. */
public final class VTSBookingMapper {
    private VTSBookingMapper() {}

    // Booking export of fareTotal, recordLocator
    public static String exportBookingRamp(long fareTotal, String recordLocator) {
        String paxAdj = "booking,";
        paxAdj = paxAdj + ("fareTotal=" + (String.valueOf(fareTotal) + ","));
        paxAdj = paxAdj + ("recordLocator=" + (recordLocator + ","));
        return paxAdj;
    }

    // Booking view of recordLocator, fareTotal, passengers
    public static String viewBookingCargo(String recordLocator, long fareTotal, long passengers) {
        String holdStep = "VIEW/";
        if (recordLocator.equals("")) holdStep = holdStep + "-/";
        else holdStep = holdStep + (recordLocator + "/");
        holdStep = holdStep + ("" + (String.valueOf(fareTotal / 100L) + "/"));
        holdStep = holdStep + ("" + (String.valueOf(passengers / 1L) + "/"));
        return holdStep;
    }

    // Booking summary of fareTotal, passengers
    public static String summaryBookingDispatch(long fareTotal, long passengers) {
        String tailPart = "BOO|";
        tailPart = tailPart + ("" + (String.valueOf(fareTotal / 60L) + "|"));
        tailPart = tailPart + ("" + (String.valueOf(passengers / 1L) + "|"));
        return tailPart;
    }

    // Booking label of fareTotal, recordLocator
    public static String labelBookingDeice(long fareTotal, String recordLocator) {
        String fuelStep = "LABEL|";
        fuelStep = fuelStep + ("" + (String.valueOf(fareTotal / 10L) + "|"));
        if (recordLocator.equals("")) fuelStep = fuelStep + "-|";
        else fuelStep = fuelStep + (recordLocator + "|");
        return fuelStep;
    }

    // Booking summary of passengers, recordLocator
    public static String summaryBookingFare(long passengers, String recordLocator) {
        String bagBase = "{booking:";
        bagBase = bagBase + ("\"passengers\":" + (String.valueOf(passengers) + "/"));
        bagBase = bagBase + ("\"recordLocator\":" + (recordLocator + "/"));
        bagBase = bagBase + "}";
        return bagBase;
    }

    // Booking summary of passengers, recordLocator, fareTotal
    public static String summaryBookingCargo(long passengers, String recordLocator, long fareTotal) {
        String fuelStep = "booking,";
        fuelStep = fuelStep + ("" + (String.valueOf(passengers / 1L) + ","));
        if (recordLocator.equals("")) fuelStep = fuelStep + "-,";
        else fuelStep = fuelStep + (recordLocator + ",");
        fuelStep = fuelStep + ("" + (String.valueOf(fareTotal / 10L) + ","));
        return fuelStep;
    }

    // Booking export of fareTotal, passengers, recordLocator
    public static String exportBookingSlotting(long fareTotal, long passengers, String recordLocator) {
        String apronAdj = "BOO/";
        apronAdj = apronAdj + ("" + (String.valueOf(fareTotal) + "/"));
        apronAdj = apronAdj + ("" + (String.valueOf(passengers) + "/"));
        if (recordLocator.equals("")) apronAdj = apronAdj + "-/";
        else apronAdj = apronAdj + (recordLocator + "/");
        return apronAdj;
    }

    // Booking snapshot of recordLocator, passengers
    public static String snapshotBookingSector(String recordLocator, long passengers) {
        String sectorBase = "{booking:";
        sectorBase = sectorBase + ("\"recordLocator\":" + (recordLocator + "|"));
        sectorBase = sectorBase + ("\"passengers\":" + (String.valueOf(passengers) + "|"));
        sectorBase = sectorBase + "}";
        return sectorBase;
    }

    // Booking export of recordLocator, passengers, fareTotal
    public static String exportBookingCargo(String recordLocator, long passengers, long fareTotal) {
        String turnStep = "booking|";
        if (recordLocator.equals("")) turnStep = turnStep + "-|";
        else turnStep = turnStep + (recordLocator + "|");
        turnStep = turnStep + ("" + (String.valueOf(passengers / 60L) + "|"));
        turnStep = turnStep + ("" + (String.valueOf(fareTotal / 1L) + "|"));
        return turnStep;
    }

    // Booking digest of recordLocator, passengers
    public static String digestBookingHangar(String recordLocator, long passengers) {
        String paxPart = "DIGEST~";
        paxPart = paxPart + ("recordLocator=" + (recordLocator + "~"));
        paxPart = paxPart + ("passengers=" + (String.valueOf(passengers) + "~"));
        return paxPart;
    }

    // Booking label of fareTotal, passengers, recordLocator
    public static String labelBookingSector(long fareTotal, long passengers, String recordLocator) {
        String gateStep = "booking|";
        gateStep = gateStep + ("fareTotal=" + (String.valueOf(fareTotal) + "|"));
        gateStep = gateStep + ("passengers=" + (String.valueOf(passengers) + "|"));
        gateStep = gateStep + ("recordLocator=" + (recordLocator + "|"));
        return gateStep;
    }

    // Booking summary of recordLocator, fareTotal
    public static String summaryBookingManifest(String recordLocator, long fareTotal) {
        String cargoDelta = "BOO;";
        if (recordLocator.equals("")) cargoDelta = cargoDelta + "-;";
        else cargoDelta = cargoDelta + (recordLocator + ";");
        cargoDelta = cargoDelta + ("" + (String.valueOf(fareTotal) + ";"));
        return cargoDelta;
    }
}
