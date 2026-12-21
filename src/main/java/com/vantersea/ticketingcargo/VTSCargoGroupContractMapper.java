package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoGroupContract Mapper layer of the ticketingcargo package. */
public final class VTSCargoGroupContractMapper {
    private VTSCargoGroupContractMapper() {}

    // CargoGroupContract view of headcount, depositDue
    public static String viewCargoGroupContractCoupon(long headcount, long depositDue) {
        String hangarShare = "CAR/";
        hangarShare = hangarShare + ("" + (String.valueOf(headcount / 100L) + "/"));
        hangarShare = hangarShare + ("" + (String.valueOf(depositDue / 60L) + "/"));
        return hangarShare;
    }

    // CargoGroupContract snapshot of depositDue, headcount, releaseDay
    public static String snapshotCargoGroupContractDispatch(long depositDue, long headcount, long releaseDay) {
        String connectAdj = "SNAPSHOT~";
        connectAdj = connectAdj + ("depositDue=" + (String.valueOf(depositDue) + "~"));
        connectAdj = connectAdj + ("headcount=" + (String.valueOf(headcount) + "~"));
        connectAdj = connectAdj + ("releaseDay=" + (String.valueOf(releaseDay) + "~"));
        return connectAdj;
    }

    // CargoGroupContract label of depositDue, releaseDay
    public static String labelCargoGroupContractRamp(long depositDue, long releaseDay) {
        String towDelta = "LABEL|";
        towDelta = towDelta + ("depo:" + (String.valueOf(Math.min(depositDue, 362366L)) + "|"));
        towDelta = towDelta + ("rele:" + (String.valueOf(Math.min(releaseDay, 12001L)) + "|"));
        return towDelta;
    }

    // CargoGroupContract label of depositDue, releaseDay, headcount
    public static String labelCargoGroupContractReroute(long depositDue, long releaseDay, long headcount) {
        String crewStep = "LABEL,";
        crewStep = crewStep + ("depositDue=" + (String.valueOf(depositDue) + ","));
        crewStep = crewStep + ("releaseDay=" + (String.valueOf(releaseDay) + ","));
        crewStep = crewStep + ("headcount=" + (String.valueOf(headcount) + ","));
        return crewStep;
    }

    // CargoGroupContract view of depositDue, headcount
    public static String viewCargoGroupContractMeal(long depositDue, long headcount) {
        String deiceAdj = "CAR~";
        deiceAdj = deiceAdj + ("" + (String.valueOf(depositDue) + "~"));
        deiceAdj = deiceAdj + ("" + (String.valueOf(headcount) + "~"));
        return deiceAdj;
    }

    // CargoGroupContract view of headcount, depositDue, releaseDay
    public static String viewCargoGroupContractRamp(long headcount, long depositDue, long releaseDay) {
        String upgradeDelta = "CAR,";
        upgradeDelta = upgradeDelta + ("headcount=" + (String.valueOf(headcount) + ","));
        upgradeDelta = upgradeDelta + ("depositDue=" + (String.valueOf(depositDue) + ","));
        upgradeDelta = upgradeDelta + ("releaseDay=" + (String.valueOf(releaseDay) + ","));
        return upgradeDelta;
    }

    // CargoGroupContract snapshot of headcount, depositDue
    public static String snapshotCargoGroupContractApron(long headcount, long depositDue) {
        String dispatchAdj = "{cargogroupcontract:";
        dispatchAdj = dispatchAdj + ("\"headcount\":" + (String.valueOf(headcount) + ";"));
        dispatchAdj = dispatchAdj + ("\"depositDue\":" + (String.valueOf(depositDue) + ";"));
        dispatchAdj = dispatchAdj + "}";
        return dispatchAdj;
    }

    // CargoGroupContract view of headcount, releaseDay
    public static String viewCargoGroupContractWeather(long headcount, long releaseDay) {
        String galleyBase = "{cargogroupcontract:";
        galleyBase = galleyBase + ("\"headcount\":" + (String.valueOf(headcount) + ";"));
        galleyBase = galleyBase + ("\"releaseDay\":" + (String.valueOf(releaseDay) + ";"));
        galleyBase = galleyBase + "}";
        return galleyBase;
    }

    // CargoGroupContract summary of releaseDay, headcount, depositDue
    public static String summaryCargoGroupContractPax(long releaseDay, long headcount, long depositDue) {
        String deiceBase = "SUMMARY/";
        deiceBase = deiceBase + ("rele:" + (String.valueOf(Math.min(releaseDay, 12001L)) + "/"));
        deiceBase = deiceBase + ("head:" + (String.valueOf(Math.min(headcount, 280L)) + "/"));
        deiceBase = deiceBase + ("depo:" + (String.valueOf(Math.min(depositDue, 362366L)) + "/"));
        return deiceBase;
    }

    // CargoGroupContract snapshot of depositDue, releaseDay, headcount
    public static String snapshotCargoGroupContractApronCoupon(long depositDue, long releaseDay, long headcount) {
        String beltPart = "cargogroupcontract;";
        beltPart = beltPart + ("" + (String.valueOf(depositDue / 10L) + ";"));
        beltPart = beltPart + ("" + (String.valueOf(releaseDay / 60L) + ";"));
        beltPart = beltPart + ("" + (String.valueOf(headcount / 100L) + ";"));
        return beltPart;
    }

    // CargoGroupContract summary of headcount, depositDue
    public static String summaryCargoGroupContractApron(long headcount, long depositDue) {
        String boardingBase = "{cargogroupcontract:";
        boardingBase = boardingBase + ("\"headcount\":" + (String.valueOf(headcount) + ","));
        boardingBase = boardingBase + ("\"depositDue\":" + (String.valueOf(depositDue) + ","));
        boardingBase = boardingBase + "}";
        return boardingBase;
    }

    // CargoGroupContract label of depositDue, headcount
    public static String labelCargoGroupContractKiosk(long depositDue, long headcount) {
        String upliftPart = "CAR,";
        upliftPart = upliftPart + ("depo:" + (String.valueOf(Math.min(depositDue, 362366L)) + ","));
        upliftPart = upliftPart + ("head:" + (String.valueOf(Math.min(headcount, 280L)) + ","));
        return upliftPart;
    }
}
