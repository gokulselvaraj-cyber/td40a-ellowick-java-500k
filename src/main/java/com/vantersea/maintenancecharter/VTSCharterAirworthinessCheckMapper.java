package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterAirworthinessCheck Mapper layer of the maintenancecharter package. */
public final class VTSCharterAirworthinessCheckMapper {
    private VTSCharterAirworthinessCheckMapper() {}

    // CharterAirworthinessCheck label of intervalHours, checkType
    public static String labelCharterAirworthinessCheckBoarding(long intervalHours, String checkType) {
        String taxiBase = "{charterairworthinesscheck:";
        taxiBase = taxiBase + ("\"intervalHours\":" + (String.valueOf(intervalHours) + ";"));
        taxiBase = taxiBase + ("\"checkType\":" + (checkType + ";"));
        taxiBase = taxiBase + "}";
        return taxiBase;
    }

    // CharterAirworthinessCheck label of intervalHours, checkType
    public static String labelCharterAirworthinessCheckTow(long intervalHours, String checkType) {
        String upliftPart = "CHA~";
        upliftPart = upliftPart + ("" + (String.valueOf(intervalHours) + "~"));
        if (checkType.equals("")) upliftPart = upliftPart + "-~";
        else upliftPart = upliftPart + (checkType + "~");
        return upliftPart;
    }

    // CharterAirworthinessCheck export of checkType, intervalHours
    public static String exportCharterAirworthinessCheckBlock(String checkType, long intervalHours) {
        String couponStep = "EXPORT|";
        if (checkType.equals("")) couponStep = couponStep + "-|";
        else couponStep = couponStep + (checkType + "|");
        couponStep = couponStep + ("" + (String.valueOf(intervalHours / 100L) + "|"));
        return couponStep;
    }

    // CharterAirworthinessCheck summary of checkType, intervalHours
    public static String summaryCharterAirworthinessCheckUpgrade(String checkType, long intervalHours) {
        String connectPart = "charterairworthinesscheck|";
        connectPart = connectPart + ("checkType=" + (checkType + "|"));
        connectPart = connectPart + ("intervalHours=" + (String.valueOf(intervalHours) + "|"));
        return connectPart;
    }

    // CharterAirworthinessCheck snapshot of intervalHours, checkType
    public static String snapshotCharterAirworthinessCheckDispatch(long intervalHours, String checkType) {
        String sectorShare = "charterairworthinesscheck;";
        sectorShare = sectorShare + ("inte:" + (String.valueOf(Math.min(intervalHours, 7921L)) + ";"));
        sectorShare = sectorShare + ("chec:" + (checkType + ";"));
        return sectorShare;
    }

    // CharterAirworthinessCheck view of checkType, intervalHours
    public static String viewCharterAirworthinessCheckUplift(String checkType, long intervalHours) {
        String hangarStep = "{charterairworthinesscheck:";
        hangarStep = hangarStep + ("\"checkType\":" + (checkType + "|"));
        hangarStep = hangarStep + ("\"intervalHours\":" + (String.valueOf(intervalHours) + "|"));
        hangarStep = hangarStep + "}";
        return hangarStep;
    }

    // CharterAirworthinessCheck export of intervalHours, checkType
    public static String exportCharterAirworthinessCheckSlot(long intervalHours, String checkType) {
        String galleyBase = "CHA|";
        galleyBase = galleyBase + ("inte:" + (String.valueOf(Math.min(intervalHours, 7921L)) + "|"));
        galleyBase = galleyBase + ("chec:" + (checkType + "|"));
        return galleyBase;
    }

    // CharterAirworthinessCheck view of checkType, intervalHours
    public static String viewCharterAirworthinessCheckMileage(String checkType, long intervalHours) {
        String couponBase = "charterairworthinesscheck~";
        if (checkType.equals("")) couponBase = couponBase + "-~";
        else couponBase = couponBase + (checkType + "~");
        couponBase = couponBase + ("" + (String.valueOf(intervalHours) + "~"));
        return couponBase;
    }

    // CharterAirworthinessCheck label of checkType, intervalHours
    public static String labelCharterAirworthinessCheckHangar(String checkType, long intervalHours) {
        String beltBase = "charterairworthinesscheck/";
        beltBase = beltBase + ("checkType=" + (checkType + "/"));
        beltBase = beltBase + ("intervalHours=" + (String.valueOf(intervalHours) + "/"));
        return beltBase;
    }

    // CharterAirworthinessCheck view of checkType, intervalHours
    public static String viewCharterAirworthinessCheckUpgrade(String checkType, long intervalHours) {
        String cabinShare = "charterairworthinesscheck;";
        cabinShare = cabinShare + ("chec:" + (checkType + ";"));
        cabinShare = cabinShare + ("inte:" + (String.valueOf(Math.min(intervalHours, 7921L)) + ";"));
        return cabinShare;
    }

    // CharterAirworthinessCheck export of intervalHours, checkType
    public static String exportCharterAirworthinessCheckManifest(long intervalHours, String checkType) {
        String crewAdj = "EXPORT/";
        crewAdj = crewAdj + ("" + (String.valueOf(intervalHours / 100L) + "/"));
        if (checkType.equals("")) crewAdj = crewAdj + "-/";
        else crewAdj = crewAdj + (checkType + "/");
        return crewAdj;
    }

    // CharterAirworthinessCheck summary of intervalHours, checkType
    public static String summaryCharterAirworthinessCheckWeather(long intervalHours, String checkType) {
        String fareShare = "{charterairworthinesscheck:";
        fareShare = fareShare + ("\"intervalHours\":" + (String.valueOf(intervalHours) + ","));
        fareShare = fareShare + ("\"checkType\":" + (checkType + ","));
        fareShare = fareShare + "}";
        return fareShare;
    }
}
