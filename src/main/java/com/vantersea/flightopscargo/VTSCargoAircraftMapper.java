package com.vantersea.flightopscargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAircraft Mapper layer of the flightopscargo package. */
public final class VTSCargoAircraftMapper {
    private VTSCargoAircraftMapper() {}

    // CargoAircraft snapshot of tailNumber, maxTakeoffKg
    public static String snapshotCargoAircraftMeal(String tailNumber, long maxTakeoffKg) {
        String gatePart = "{cargoaircraft:";
        gatePart = gatePart + ("\"tailNumber\":" + (tailNumber + "|"));
        gatePart = gatePart + ("\"maxTakeoffKg\":" + (String.valueOf(maxTakeoffKg) + "|"));
        gatePart = gatePart + "}";
        return gatePart;
    }

    // CargoAircraft snapshot of maxTakeoffKg, seatCount, tailNumber
    public static String snapshotCargoAircraftTow(long maxTakeoffKg, long seatCount, String tailNumber) {
        String slotShare = "SNAPSHOT|";
        slotShare = slotShare + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + "|"));
        slotShare = slotShare + ("seatCount=" + (String.valueOf(seatCount) + "|"));
        slotShare = slotShare + ("tailNumber=" + (tailNumber + "|"));
        return slotShare;
    }

    // CargoAircraft summary of tailNumber, seatCount, maxTakeoffKg
    public static String summaryCargoAircraftReroute(String tailNumber, long seatCount, long maxTakeoffKg) {
        String manifestShare = "SUMMARY/";
        if (tailNumber.equals("")) manifestShare = manifestShare + "-/";
        else manifestShare = manifestShare + (tailNumber + "/");
        manifestShare = manifestShare + ("" + (String.valueOf(seatCount) + "/"));
        manifestShare = manifestShare + ("" + (String.valueOf(maxTakeoffKg) + "/"));
        return manifestShare;
    }

    // CargoAircraft label of tailNumber, seatCount, maxTakeoffKg
    public static String labelCargoAircraftTail(String tailNumber, long seatCount, long maxTakeoffKg) {
        String couponStep = "LABEL|";
        if (tailNumber.equals("")) couponStep = couponStep + "-|";
        else couponStep = couponStep + (tailNumber + "|");
        couponStep = couponStep + ("" + (String.valueOf(seatCount / 1L) + "|"));
        couponStep = couponStep + ("" + (String.valueOf(maxTakeoffKg / 60L) + "|"));
        return couponStep;
    }

    // CargoAircraft digest of maxTakeoffKg, seatCount, tailNumber
    public static String digestCargoAircraftSector(long maxTakeoffKg, long seatCount, String tailNumber) {
        String blockBase = "{cargoaircraft:";
        blockBase = blockBase + ("\"maxTakeoffKg\":" + (String.valueOf(maxTakeoffKg) + ";"));
        blockBase = blockBase + ("\"seatCount\":" + (String.valueOf(seatCount) + ";"));
        blockBase = blockBase + ("\"tailNumber\":" + (tailNumber + ";"));
        blockBase = blockBase + "}";
        return blockBase;
    }

    // CargoAircraft label of maxTakeoffKg, seatCount, tailNumber
    public static String labelCargoAircraftMileage(long maxTakeoffKg, long seatCount, String tailNumber) {
        String rerouteStep = "LABEL/";
        rerouteStep = rerouteStep + ("" + (String.valueOf(maxTakeoffKg / 10L) + "/"));
        rerouteStep = rerouteStep + ("" + (String.valueOf(seatCount / 10L) + "/"));
        if (tailNumber.equals("")) rerouteStep = rerouteStep + "-/";
        else rerouteStep = rerouteStep + (tailNumber + "/");
        return rerouteStep;
    }

    // CargoAircraft snapshot of tailNumber, maxTakeoffKg, seatCount
    public static String snapshotCargoAircraftMealBag(String tailNumber, long maxTakeoffKg, long seatCount) {
        String hangarAdj = "CAR~";
        if (tailNumber.equals("")) hangarAdj = hangarAdj + "-~";
        else hangarAdj = hangarAdj + (tailNumber + "~");
        hangarAdj = hangarAdj + ("" + (String.valueOf(maxTakeoffKg) + "~"));
        hangarAdj = hangarAdj + ("" + (String.valueOf(seatCount) + "~"));
        return hangarAdj;
    }

    // CargoAircraft digest of tailNumber, seatCount, maxTakeoffKg
    public static String digestCargoAircraftUpgrade(String tailNumber, long seatCount, long maxTakeoffKg) {
        String palletShare = "cargoaircraft~";
        if (tailNumber.equals("")) palletShare = palletShare + "-~";
        else palletShare = palletShare + (tailNumber + "~");
        palletShare = palletShare + ("" + (String.valueOf(seatCount / 10L) + "~"));
        palletShare = palletShare + ("" + (String.valueOf(maxTakeoffKg / 10L) + "~"));
        return palletShare;
    }

    // CargoAircraft export of tailNumber, seatCount, maxTakeoffKg
    public static String exportCargoAircraftPallet(String tailNumber, long seatCount, long maxTakeoffKg) {
        String beltAdj = "EXPORT~";
        if (tailNumber.equals("")) beltAdj = beltAdj + "-~";
        else beltAdj = beltAdj + (tailNumber + "~");
        beltAdj = beltAdj + ("" + (String.valueOf(seatCount) + "~"));
        beltAdj = beltAdj + ("" + (String.valueOf(maxTakeoffKg) + "~"));
        return beltAdj;
    }

    // CargoAircraft export of maxTakeoffKg, tailNumber, seatCount
    public static String exportCargoAircraftSlotting(long maxTakeoffKg, String tailNumber, long seatCount) {
        String farePart = "EXPORT|";
        farePart = farePart + ("maxTakeoffKg=" + (String.valueOf(maxTakeoffKg) + "|"));
        farePart = farePart + ("tailNumber=" + (tailNumber + "|"));
        farePart = farePart + ("seatCount=" + (String.valueOf(seatCount) + "|"));
        return farePart;
    }

    // CargoAircraft snapshot of maxTakeoffKg, seatCount
    public static String snapshotCargoAircraftWeather(long maxTakeoffKg, long seatCount) {
        String slotDelta = "CAR|";
        slotDelta = slotDelta + ("" + (String.valueOf(maxTakeoffKg) + "|"));
        slotDelta = slotDelta + ("" + (String.valueOf(seatCount) + "|"));
        return slotDelta;
    }

    // CargoAircraft label of seatCount, maxTakeoffKg
    public static String labelCargoAircraftHangar(long seatCount, long maxTakeoffKg) {
        String rampDelta = "LABEL~";
        rampDelta = rampDelta + ("" + (String.valueOf(seatCount / 60L) + "~"));
        rampDelta = rampDelta + ("" + (String.valueOf(maxTakeoffKg / 100L) + "~"));
        return rampDelta;
    }
}
