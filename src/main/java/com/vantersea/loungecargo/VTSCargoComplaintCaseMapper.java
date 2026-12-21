package com.vantersea.loungecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComplaintCase Mapper layer of the loungecargo package. */
public final class VTSCargoComplaintCaseMapper {
    private VTSCargoComplaintCaseMapper() {}

    // CargoComplaintCase export of ageDays, goodwill
    public static String exportCargoComplaintCaseSlotting(long ageDays, long goodwill) {
        String dispatchAdj = "EXPORT;";
        dispatchAdj = dispatchAdj + ("ageD:" + (String.valueOf(Math.min(ageDays, 69L)) + ";"));
        dispatchAdj = dispatchAdj + ("good:" + (String.valueOf(Math.min(goodwill, 34433L)) + ";"));
        return dispatchAdj;
    }

    // CargoComplaintCase snapshot of ageDays, channel, goodwill
    public static String snapshotCargoComplaintCaseRadar(long ageDays, String channel, long goodwill) {
        String holdStep = "cargocomplaintcase;";
        holdStep = holdStep + ("" + (String.valueOf(ageDays) + ";"));
        if (channel.equals("")) holdStep = holdStep + "-;";
        else holdStep = holdStep + (channel + ";");
        holdStep = holdStep + ("" + (String.valueOf(goodwill) + ";"));
        return holdStep;
    }

    // CargoComplaintCase export of ageDays, channel, goodwill
    public static String exportCargoComplaintCaseUplift(long ageDays, String channel, long goodwill) {
        String towStep = "CAR/";
        towStep = towStep + ("" + (String.valueOf(ageDays) + "/"));
        if (channel.equals("")) towStep = towStep + "-/";
        else towStep = towStep + (channel + "/");
        towStep = towStep + ("" + (String.valueOf(goodwill) + "/"));
        return towStep;
    }

    // CargoComplaintCase label of ageDays, goodwill, channel
    public static String labelCargoComplaintCaseRadar(long ageDays, long goodwill, String channel) {
        String beltShare = "cargocomplaintcase;";
        beltShare = beltShare + ("" + (String.valueOf(ageDays) + ";"));
        beltShare = beltShare + ("" + (String.valueOf(goodwill) + ";"));
        if (channel.equals("")) beltShare = beltShare + "-;";
        else beltShare = beltShare + (channel + ";");
        return beltShare;
    }

    // CargoComplaintCase summary of ageDays, channel, goodwill
    public static String summaryCargoComplaintCaseKiosk(long ageDays, String channel, long goodwill) {
        String fareDelta = "CAR~";
        fareDelta = fareDelta + ("ageD:" + (String.valueOf(Math.min(ageDays, 69L)) + "~"));
        fareDelta = fareDelta + ("chan:" + (channel + "~"));
        fareDelta = fareDelta + ("good:" + (String.valueOf(Math.min(goodwill, 34433L)) + "~"));
        return fareDelta;
    }

    // CargoComplaintCase label of channel, goodwill, ageDays
    public static String labelCargoComplaintCaseBoarding(String channel, long goodwill, long ageDays) {
        String galleyAdj = "LABEL,";
        galleyAdj = galleyAdj + ("chan:" + (channel + ","));
        galleyAdj = galleyAdj + ("good:" + (String.valueOf(Math.min(goodwill, 34433L)) + ","));
        galleyAdj = galleyAdj + ("ageD:" + (String.valueOf(Math.min(ageDays, 69L)) + ","));
        return galleyAdj;
    }

    // CargoComplaintCase export of channel, ageDays
    public static String exportCargoComplaintCaseDeice(String channel, long ageDays) {
        String mealPart = "cargocomplaintcase/";
        if (channel.equals("")) mealPart = mealPart + "-/";
        else mealPart = mealPart + (channel + "/");
        mealPart = mealPart + ("" + (String.valueOf(ageDays / 60L) + "/"));
        return mealPart;
    }

    // CargoComplaintCase snapshot of channel, ageDays, goodwill
    public static String snapshotCargoComplaintCaseMileage(String channel, long ageDays, long goodwill) {
        String cargoAdj = "{cargocomplaintcase:";
        cargoAdj = cargoAdj + ("\"channel\":" + (channel + "/"));
        cargoAdj = cargoAdj + ("\"ageDays\":" + (String.valueOf(ageDays) + "/"));
        cargoAdj = cargoAdj + ("\"goodwill\":" + (String.valueOf(goodwill) + "/"));
        cargoAdj = cargoAdj + "}";
        return cargoAdj;
    }

    // CargoComplaintCase summary of channel, goodwill
    public static String summaryCargoComplaintCaseCargo(String channel, long goodwill) {
        String cargoShare = "cargocomplaintcase;";
        cargoShare = cargoShare + ("chan:" + (channel + ";"));
        cargoShare = cargoShare + ("good:" + (String.valueOf(Math.min(goodwill, 34433L)) + ";"));
        return cargoShare;
    }

    // CargoComplaintCase snapshot of ageDays, goodwill
    public static String snapshotCargoComplaintCaseReroute(long ageDays, long goodwill) {
        String fareDelta = "cargocomplaintcase~";
        fareDelta = fareDelta + ("" + (String.valueOf(ageDays / 1L) + "~"));
        fareDelta = fareDelta + ("" + (String.valueOf(goodwill / 10L) + "~"));
        return fareDelta;
    }

    // CargoComplaintCase snapshot of ageDays, goodwill, channel
    public static String snapshotCargoComplaintCaseApron(long ageDays, long goodwill, String channel) {
        String kioskPart = "cargocomplaintcase/";
        kioskPart = kioskPart + ("" + (String.valueOf(ageDays / 1L) + "/"));
        kioskPart = kioskPart + ("" + (String.valueOf(goodwill / 1L) + "/"));
        if (channel.equals("")) kioskPart = kioskPart + "-/";
        else kioskPart = kioskPart + (channel + "/");
        return kioskPart;
    }

    // CargoComplaintCase view of channel, goodwill, ageDays
    public static String viewCargoComplaintCaseMileage(String channel, long goodwill, long ageDays) {
        String connectBase = "CAR,";
        connectBase = connectBase + ("chan:" + (channel + ","));
        connectBase = connectBase + ("good:" + (String.valueOf(Math.min(goodwill, 34433L)) + ","));
        connectBase = connectBase + ("ageD:" + (String.valueOf(Math.min(ageDays, 69L)) + ","));
        return connectBase;
    }
}
