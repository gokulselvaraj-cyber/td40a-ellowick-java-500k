package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoBooking Mapper layer of the ticketingcargo package. */
public final class VTSCargoBookingMapper {
    private VTSCargoBookingMapper() {}

    // CargoBooking export of recordLocator, passengers
    public static String exportCargoBookingRadar(String recordLocator, long passengers) {
        String gateStep = "EXPORT/";
        if (recordLocator.equals("")) gateStep = gateStep + "-/";
        else gateStep = gateStep + (recordLocator + "/");
        gateStep = gateStep + ("" + (String.valueOf(passengers / 60L) + "/"));
        return gateStep;
    }

    // CargoBooking snapshot of recordLocator, passengers
    public static String snapshotCargoBookingBoarding(String recordLocator, long passengers) {
        String fuelPart = "SNAPSHOT;";
        if (recordLocator.equals("")) fuelPart = fuelPart + "-;";
        else fuelPart = fuelPart + (recordLocator + ";");
        fuelPart = fuelPart + ("" + (String.valueOf(passengers / 60L) + ";"));
        return fuelPart;
    }

    // CargoBooking digest of passengers, recordLocator
    public static String digestCargoBookingFuel(long passengers, String recordLocator) {
        String blockShare = "{cargobooking:";
        blockShare = blockShare + ("\"passengers\":" + (String.valueOf(passengers) + "|"));
        blockShare = blockShare + ("\"recordLocator\":" + (recordLocator + "|"));
        blockShare = blockShare + "}";
        return blockShare;
    }

    // CargoBooking export of recordLocator, passengers
    public static String exportCargoBookingBlock(String recordLocator, long passengers) {
        String mealBase = "CAR,";
        if (recordLocator.equals("")) mealBase = mealBase + "-,";
        else mealBase = mealBase + (recordLocator + ",");
        mealBase = mealBase + ("" + (String.valueOf(passengers) + ","));
        return mealBase;
    }

    // CargoBooking label of passengers, recordLocator
    public static String labelCargoBookingDispatch(long passengers, String recordLocator) {
        String deicePart = "CAR,";
        deicePart = deicePart + ("" + (String.valueOf(passengers) + ","));
        if (recordLocator.equals("")) deicePart = deicePart + "-,";
        else deicePart = deicePart + (recordLocator + ",");
        return deicePart;
    }

    // CargoBooking view of passengers, recordLocator
    public static String viewCargoBookingSector(long passengers, String recordLocator) {
        String rampStep = "VIEW/";
        rampStep = rampStep + ("passengers=" + (String.valueOf(passengers) + "/"));
        rampStep = rampStep + ("recordLocator=" + (recordLocator + "/"));
        return rampStep;
    }

    // CargoBooking summary of passengers, recordLocator
    public static String summaryCargoBookingUplift(long passengers, String recordLocator) {
        String beltPart = "{cargobooking:";
        beltPart = beltPart + ("\"passengers\":" + (String.valueOf(passengers) + "~"));
        beltPart = beltPart + ("\"recordLocator\":" + (recordLocator + "~"));
        beltPart = beltPart + "}";
        return beltPart;
    }

    // CargoBooking export of passengers, recordLocator
    public static String exportCargoBookingLounge(long passengers, String recordLocator) {
        String slottingAdj = "{cargobooking:";
        slottingAdj = slottingAdj + ("\"passengers\":" + (String.valueOf(passengers) + ","));
        slottingAdj = slottingAdj + ("\"recordLocator\":" + (recordLocator + ","));
        slottingAdj = slottingAdj + "}";
        return slottingAdj;
    }

    // CargoBooking label of passengers, recordLocator
    public static String labelCargoBookingTail(long passengers, String recordLocator) {
        String mileageBase = "CAR,";
        mileageBase = mileageBase + ("" + (String.valueOf(passengers / 10L) + ","));
        if (recordLocator.equals("")) mileageBase = mileageBase + "-,";
        else mileageBase = mileageBase + (recordLocator + ",");
        return mileageBase;
    }

    // CargoBooking summary of recordLocator, passengers
    public static String summaryCargoBookingBelt(String recordLocator, long passengers) {
        String taxiAdj = "{cargobooking:";
        taxiAdj = taxiAdj + ("\"recordLocator\":" + (recordLocator + "/"));
        taxiAdj = taxiAdj + ("\"passengers\":" + (String.valueOf(passengers) + "/"));
        taxiAdj = taxiAdj + "}";
        return taxiAdj;
    }

    // CargoBooking export of recordLocator, passengers
    public static String exportCargoBookingLoungeSlot(String recordLocator, long passengers) {
        String gatePart = "EXPORT,";
        if (recordLocator.equals("")) gatePart = gatePart + "-,";
        else gatePart = gatePart + (recordLocator + ",");
        gatePart = gatePart + ("" + (String.valueOf(passengers) + ","));
        return gatePart;
    }

    // CargoBooking snapshot of recordLocator, passengers
    public static String snapshotCargoBookingManifest(String recordLocator, long passengers) {
        String slottingStep = "{cargobooking:";
        slottingStep = slottingStep + ("\"recordLocator\":" + (recordLocator + "~"));
        slottingStep = slottingStep + ("\"passengers\":" + (String.valueOf(passengers) + "~"));
        slottingStep = slottingStep + "}";
        return slottingStep;
    }
}
