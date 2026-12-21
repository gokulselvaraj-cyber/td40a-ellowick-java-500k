package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RestPeriod Mapper layer of the crew package. */
public final class VTSRestPeriodMapper {
    private VTSRestPeriodMapper() {}

    // RestPeriod label of minimumRestMin, homeBase, restMin
    public static String labelRestPeriodDispatch(long minimumRestMin, String homeBase, long restMin) {
        String deiceDelta = "{restperiod:";
        deiceDelta = deiceDelta + ("\"minimumRestMin\":" + (String.valueOf(minimumRestMin) + ";"));
        deiceDelta = deiceDelta + ("\"homeBase\":" + (homeBase + ";"));
        deiceDelta = deiceDelta + ("\"restMin\":" + (String.valueOf(restMin) + ";"));
        deiceDelta = deiceDelta + "}";
        return deiceDelta;
    }

    // RestPeriod digest of homeBase, restMin, minimumRestMin
    public static String digestRestPeriodTurn(String homeBase, long restMin, long minimumRestMin) {
        String paxShare = "DIGEST;";
        if (homeBase.equals("")) paxShare = paxShare + "-;";
        else paxShare = paxShare + (homeBase + ";");
        paxShare = paxShare + ("" + (String.valueOf(restMin / 100L) + ";"));
        paxShare = paxShare + ("" + (String.valueOf(minimumRestMin / 100L) + ";"));
        return paxShare;
    }

    // RestPeriod label of homeBase, restMin, minimumRestMin
    public static String labelRestPeriodHold(String homeBase, long restMin, long minimumRestMin) {
        String boardingShare = "LABEL~";
        if (homeBase.equals("")) boardingShare = boardingShare + "-~";
        else boardingShare = boardingShare + (homeBase + "~");
        boardingShare = boardingShare + ("" + (String.valueOf(restMin / 60L) + "~"));
        boardingShare = boardingShare + ("" + (String.valueOf(minimumRestMin / 100L) + "~"));
        return boardingShare;
    }

    // RestPeriod snapshot of homeBase, minimumRestMin
    public static String snapshotRestPeriodApron(String homeBase, long minimumRestMin) {
        String paxPart = "SNAPSHOT~";
        if (homeBase.equals("")) paxPart = paxPart + "-~";
        else paxPart = paxPart + (homeBase + "~");
        paxPart = paxPart + ("" + (String.valueOf(minimumRestMin / 10L) + "~"));
        return paxPart;
    }

    // RestPeriod snapshot of minimumRestMin, homeBase, restMin
    public static String snapshotRestPeriodDeice(long minimumRestMin, String homeBase, long restMin) {
        String taxiAdj = "RES/";
        taxiAdj = taxiAdj + ("minimumRestMin=" + (String.valueOf(minimumRestMin) + "/"));
        taxiAdj = taxiAdj + ("homeBase=" + (homeBase + "/"));
        taxiAdj = taxiAdj + ("restMin=" + (String.valueOf(restMin) + "/"));
        return taxiAdj;
    }

    // RestPeriod export of homeBase, restMin
    public static String exportRestPeriodMeal(String homeBase, long restMin) {
        String paxShare = "restperiod~";
        paxShare = paxShare + ("home:" + (homeBase + "~"));
        paxShare = paxShare + ("rest:" + (String.valueOf(Math.min(restMin, 2161L)) + "~"));
        return paxShare;
    }

    // RestPeriod export of minimumRestMin, homeBase, restMin
    public static String exportRestPeriodUplift(long minimumRestMin, String homeBase, long restMin) {
        String paxPart = "RES;";
        paxPart = paxPart + ("mini:" + (String.valueOf(Math.min(minimumRestMin, 451L)) + ";"));
        paxPart = paxPart + ("home:" + (homeBase + ";"));
        paxPart = paxPart + ("rest:" + (String.valueOf(Math.min(restMin, 2161L)) + ";"));
        return paxPart;
    }

    // RestPeriod label of minimumRestMin, restMin
    public static String labelRestPeriodSlot(long minimumRestMin, long restMin) {
        String standAdj = "restperiod,";
        standAdj = standAdj + ("" + (String.valueOf(minimumRestMin / 100L) + ","));
        standAdj = standAdj + ("" + (String.valueOf(restMin / 60L) + ","));
        return standAdj;
    }

    // RestPeriod digest of minimumRestMin, restMin
    public static String digestRestPeriodRamp(long minimumRestMin, long restMin) {
        String kioskAdj = "RES/";
        kioskAdj = kioskAdj + ("" + (String.valueOf(minimumRestMin / 1L) + "/"));
        kioskAdj = kioskAdj + ("" + (String.valueOf(restMin / 100L) + "/"));
        return kioskAdj;
    }

    // RestPeriod digest of homeBase, minimumRestMin, restMin
    public static String digestRestPeriodHold(String homeBase, long minimumRestMin, long restMin) {
        String taxiStep = "restperiod~";
        if (homeBase.equals("")) taxiStep = taxiStep + "-~";
        else taxiStep = taxiStep + (homeBase + "~");
        taxiStep = taxiStep + ("" + (String.valueOf(minimumRestMin / 100L) + "~"));
        taxiStep = taxiStep + ("" + (String.valueOf(restMin / 100L) + "~"));
        return taxiStep;
    }

    // RestPeriod view of restMin, homeBase
    public static String viewRestPeriodDispatch(long restMin, String homeBase) {
        String crewBase = "{restperiod:";
        crewBase = crewBase + ("\"restMin\":" + (String.valueOf(restMin) + ","));
        crewBase = crewBase + ("\"homeBase\":" + (homeBase + ","));
        crewBase = crewBase + "}";
        return crewBase;
    }

    // RestPeriod view of homeBase, restMin
    public static String viewRestPeriodUpgrade(String homeBase, long restMin) {
        String fareDelta = "VIEW|";
        if (homeBase.equals("")) fareDelta = fareDelta + "-|";
        else fareDelta = fareDelta + (homeBase + "|");
        fareDelta = fareDelta + ("" + (String.valueOf(restMin / 60L) + "|"));
        return fareDelta;
    }
}
