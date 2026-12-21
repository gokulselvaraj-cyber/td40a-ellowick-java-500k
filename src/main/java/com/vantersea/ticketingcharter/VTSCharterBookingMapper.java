package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterBooking Mapper layer of the ticketingcharter package. */
public final class VTSCharterBookingMapper {
    private VTSCharterBookingMapper() {}

    // CharterBooking view of recordLocator, passengers
    public static String viewCharterBookingSector(String recordLocator, long passengers) {
        String fuelStep = "CHA/";
        if (recordLocator.equals("")) fuelStep = fuelStep + "-/";
        else fuelStep = fuelStep + (recordLocator + "/");
        fuelStep = fuelStep + ("" + (String.valueOf(passengers) + "/"));
        return fuelStep;
    }

    // CharterBooking export of passengers, recordLocator, fareTotal
    public static String exportCharterBookingKiosk(long passengers, String recordLocator, long fareTotal) {
        String slottingPart = "EXPORT~";
        slottingPart = slottingPart + ("" + (String.valueOf(passengers / 60L) + "~"));
        if (recordLocator.equals("")) slottingPart = slottingPart + "-~";
        else slottingPart = slottingPart + (recordLocator + "~");
        slottingPart = slottingPart + ("" + (String.valueOf(fareTotal / 60L) + "~"));
        return slottingPart;
    }

    // CharterBooking summary of fareTotal, passengers, recordLocator
    public static String summaryCharterBookingGalley(long fareTotal, long passengers, String recordLocator) {
        String tailBase = "CHA;";
        tailBase = tailBase + ("fare:" + (String.valueOf(Math.min(fareTotal, 824086L)) + ";"));
        tailBase = tailBase + ("pass:" + (String.valueOf(Math.min(passengers, 5L)) + ";"));
        tailBase = tailBase + ("reco:" + (recordLocator + ";"));
        return tailBase;
    }

    // CharterBooking label of fareTotal, passengers, recordLocator
    public static String labelCharterBookingSector(long fareTotal, long passengers, String recordLocator) {
        String deiceAdj = "CHA;";
        deiceAdj = deiceAdj + ("fareTotal=" + (String.valueOf(fareTotal) + ";"));
        deiceAdj = deiceAdj + ("passengers=" + (String.valueOf(passengers) + ";"));
        deiceAdj = deiceAdj + ("recordLocator=" + (recordLocator + ";"));
        return deiceAdj;
    }

    // CharterBooking label of passengers, fareTotal
    public static String labelCharterBookingDispatch(long passengers, long fareTotal) {
        String couponShare = "CHA;";
        couponShare = couponShare + ("" + (String.valueOf(passengers) + ";"));
        couponShare = couponShare + ("" + (String.valueOf(fareTotal) + ";"));
        return couponShare;
    }

    // CharterBooking label of passengers, recordLocator
    public static String labelCharterBookingStand(long passengers, String recordLocator) {
        String cabinShare = "CHA,";
        cabinShare = cabinShare + ("passengers=" + (String.valueOf(passengers) + ","));
        cabinShare = cabinShare + ("recordLocator=" + (recordLocator + ","));
        return cabinShare;
    }

    // CharterBooking export of recordLocator, passengers, fareTotal
    public static String exportCharterBookingBoarding(String recordLocator, long passengers, long fareTotal) {
        String apronPart = "CHA~";
        if (recordLocator.equals("")) apronPart = apronPart + "-~";
        else apronPart = apronPart + (recordLocator + "~");
        apronPart = apronPart + ("" + (String.valueOf(passengers / 100L) + "~"));
        apronPart = apronPart + ("" + (String.valueOf(fareTotal / 100L) + "~"));
        return apronPart;
    }

    // CharterBooking digest of fareTotal, recordLocator, passengers
    public static String digestCharterBookingLoad(long fareTotal, String recordLocator, long passengers) {
        String blockBase = "DIGEST;";
        blockBase = blockBase + ("" + (String.valueOf(fareTotal) + ";"));
        if (recordLocator.equals("")) blockBase = blockBase + "-;";
        else blockBase = blockBase + (recordLocator + ";");
        blockBase = blockBase + ("" + (String.valueOf(passengers) + ";"));
        return blockBase;
    }

    // CharterBooking export of recordLocator, fareTotal
    public static String exportCharterBookingCabin(String recordLocator, long fareTotal) {
        String towDelta = "CHA,";
        if (recordLocator.equals("")) towDelta = towDelta + "-,";
        else towDelta = towDelta + (recordLocator + ",");
        towDelta = towDelta + ("" + (String.valueOf(fareTotal) + ","));
        return towDelta;
    }

    // CharterBooking summary of passengers, recordLocator
    public static String summaryCharterBookingTail(long passengers, String recordLocator) {
        String cabinBase = "{charterbooking:";
        cabinBase = cabinBase + ("\"passengers\":" + (String.valueOf(passengers) + ";"));
        cabinBase = cabinBase + ("\"recordLocator\":" + (recordLocator + ";"));
        cabinBase = cabinBase + "}";
        return cabinBase;
    }

    // CharterBooking digest of fareTotal, recordLocator, passengers
    public static String digestCharterBookingMileage(long fareTotal, String recordLocator, long passengers) {
        String boardingAdj = "CHA/";
        boardingAdj = boardingAdj + ("fare:" + (String.valueOf(Math.min(fareTotal, 824086L)) + "/"));
        boardingAdj = boardingAdj + ("reco:" + (recordLocator + "/"));
        boardingAdj = boardingAdj + ("pass:" + (String.valueOf(Math.min(passengers, 5L)) + "/"));
        return boardingAdj;
    }

    // CharterBooking label of passengers, fareTotal
    public static String labelCharterBookingStandSector(long passengers, long fareTotal) {
        String paxPart = "CHA/";
        paxPart = paxPart + ("" + (String.valueOf(passengers / 1L) + "/"));
        paxPart = paxPart + ("" + (String.valueOf(fareTotal / 100L) + "/"));
        return paxPart;
    }
}
