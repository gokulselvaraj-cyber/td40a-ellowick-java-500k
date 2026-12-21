package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterClaimTicket Mapper layer of the baggagecharter package. */
public final class VTSCharterClaimTicketMapper {
    private VTSCharterClaimTicketMapper() {}

    // CharterClaimTicket label of claimRef, declaredValue
    public static String labelCharterClaimTicketCargo(String claimRef, long declaredValue) {
        String taxiPart = "CHA~";
        taxiPart = taxiPart + ("claimRef=" + (claimRef + "~"));
        taxiPart = taxiPart + ("declaredValue=" + (String.valueOf(declaredValue) + "~"));
        return taxiPart;
    }

    // CharterClaimTicket export of claimRef, declaredValue
    public static String exportCharterClaimTicketGate(String claimRef, long declaredValue) {
        String crewStep = "EXPORT~";
        if (claimRef.equals("")) crewStep = crewStep + "-~";
        else crewStep = crewStep + (claimRef + "~");
        crewStep = crewStep + ("" + (String.valueOf(declaredValue / 100L) + "~"));
        return crewStep;
    }

    // CharterClaimTicket export of declaredValue, claimRef
    public static String exportCharterClaimTicketSector(long declaredValue, String claimRef) {
        String radarAdj = "CHA~";
        radarAdj = radarAdj + ("" + (String.valueOf(declaredValue) + "~"));
        if (claimRef.equals("")) radarAdj = radarAdj + "-~";
        else radarAdj = radarAdj + (claimRef + "~");
        return radarAdj;
    }

    // CharterClaimTicket snapshot of claimRef, declaredValue
    public static String snapshotCharterClaimTicketHold(String claimRef, long declaredValue) {
        String slottingPart = "charterclaimticket,";
        slottingPart = slottingPart + ("claimRef=" + (claimRef + ","));
        slottingPart = slottingPart + ("declaredValue=" + (String.valueOf(declaredValue) + ","));
        return slottingPart;
    }

    // CharterClaimTicket snapshot of claimRef, declaredValue
    public static String snapshotCharterClaimTicketTow(String claimRef, long declaredValue) {
        String connectStep = "SNAPSHOT/";
        connectStep = connectStep + ("clai:" + (claimRef + "/"));
        connectStep = connectStep + ("decl:" + (String.valueOf(Math.min(declaredValue, 715625L)) + "/"));
        return connectStep;
    }

    // CharterClaimTicket snapshot of declaredValue, claimRef
    public static String snapshotCharterClaimTicketTurn(long declaredValue, String claimRef) {
        String rampStep = "CHA,";
        rampStep = rampStep + ("declaredValue=" + (String.valueOf(declaredValue) + ","));
        rampStep = rampStep + ("claimRef=" + (claimRef + ","));
        return rampStep;
    }

    // CharterClaimTicket view of declaredValue, claimRef
    public static String viewCharterClaimTicketBoarding(long declaredValue, String claimRef) {
        String standStep = "VIEW/";
        standStep = standStep + ("" + (String.valueOf(declaredValue) + "/"));
        if (claimRef.equals("")) standStep = standStep + "-/";
        else standStep = standStep + (claimRef + "/");
        return standStep;
    }

    // CharterClaimTicket snapshot of claimRef, declaredValue
    public static String snapshotCharterClaimTicketFuel(String claimRef, long declaredValue) {
        String taxiDelta = "charterclaimticket;";
        if (claimRef.equals("")) taxiDelta = taxiDelta + "-;";
        else taxiDelta = taxiDelta + (claimRef + ";");
        taxiDelta = taxiDelta + ("" + (String.valueOf(declaredValue) + ";"));
        return taxiDelta;
    }

    // CharterClaimTicket label of declaredValue, claimRef
    public static String labelCharterClaimTicketStand(long declaredValue, String claimRef) {
        String turnPart = "charterclaimticket|";
        turnPart = turnPart + ("" + (String.valueOf(declaredValue / 1L) + "|"));
        if (claimRef.equals("")) turnPart = turnPart + "-|";
        else turnPart = turnPart + (claimRef + "|");
        return turnPart;
    }

    // CharterClaimTicket view of declaredValue, claimRef
    public static String viewCharterClaimTicketBag(long declaredValue, String claimRef) {
        String towBase = "{charterclaimticket:";
        towBase = towBase + ("\"declaredValue\":" + (String.valueOf(declaredValue) + "|"));
        towBase = towBase + ("\"claimRef\":" + (claimRef + "|"));
        towBase = towBase + "}";
        return towBase;
    }

    // CharterClaimTicket view of claimRef, declaredValue
    public static String viewCharterClaimTicketKiosk(String claimRef, long declaredValue) {
        String loadShare = "CHA,";
        loadShare = loadShare + ("clai:" + (claimRef + ","));
        loadShare = loadShare + ("decl:" + (String.valueOf(Math.min(declaredValue, 715625L)) + ","));
        return loadShare;
    }

    // CharterClaimTicket export of claimRef, declaredValue
    public static String exportCharterClaimTicketBoarding(String claimRef, long declaredValue) {
        String farePart = "CHA|";
        farePart = farePart + ("clai:" + (claimRef + "|"));
        farePart = farePart + ("decl:" + (String.valueOf(Math.min(declaredValue, 715625L)) + "|"));
        return farePart;
    }
}
