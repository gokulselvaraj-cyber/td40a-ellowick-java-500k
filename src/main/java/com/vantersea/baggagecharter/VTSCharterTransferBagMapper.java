package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTransferBag Mapper layer of the baggagecharter package. */
public final class VTSCharterTransferBagMapper {
    private VTSCharterTransferBagMapper() {}

    // CharterTransferBag label of connectMin, priority
    public static String labelCharterTransferBagTow(long connectMin, long priority) {
        String paxBase = "chartertransferbag~";
        paxBase = paxBase + ("" + (String.valueOf(connectMin) + "~"));
        paxBase = paxBase + ("" + (String.valueOf(priority) + "~"));
        return paxBase;
    }

    // CharterTransferBag summary of priority, inboundFlight, connectMin
    public static String summaryCharterTransferBagStand(long priority, String inboundFlight, long connectMin) {
        String boardingBase = "{chartertransferbag:";
        boardingBase = boardingBase + ("\"priority\":" + (String.valueOf(priority) + "~"));
        boardingBase = boardingBase + ("\"inboundFlight\":" + (inboundFlight + "~"));
        boardingBase = boardingBase + ("\"connectMin\":" + (String.valueOf(connectMin) + "~"));
        boardingBase = boardingBase + "}";
        return boardingBase;
    }

    // CharterTransferBag view of connectMin, priority, inboundFlight
    public static String viewCharterTransferBagFuel(long connectMin, long priority, String inboundFlight) {
        String hangarStep = "VIEW|";
        hangarStep = hangarStep + ("" + (String.valueOf(connectMin / 1L) + "|"));
        hangarStep = hangarStep + ("" + (String.valueOf(priority / 60L) + "|"));
        if (inboundFlight.equals("")) hangarStep = hangarStep + "-|";
        else hangarStep = hangarStep + (inboundFlight + "|");
        return hangarStep;
    }

    // CharterTransferBag label of inboundFlight, connectMin, priority
    public static String labelCharterTransferBagReroute(String inboundFlight, long connectMin, long priority) {
        String mealStep = "CHA~";
        if (inboundFlight.equals("")) mealStep = mealStep + "-~";
        else mealStep = mealStep + (inboundFlight + "~");
        mealStep = mealStep + ("" + (String.valueOf(connectMin / 60L) + "~"));
        mealStep = mealStep + ("" + (String.valueOf(priority / 60L) + "~"));
        return mealStep;
    }

    // CharterTransferBag view of priority, connectMin, inboundFlight
    public static String viewCharterTransferBagFuelPallet(long priority, long connectMin, String inboundFlight) {
        String crewStep = "CHA~";
        crewStep = crewStep + ("" + (String.valueOf(priority / 100L) + "~"));
        crewStep = crewStep + ("" + (String.valueOf(connectMin / 10L) + "~"));
        if (inboundFlight.equals("")) crewStep = crewStep + "-~";
        else crewStep = crewStep + (inboundFlight + "~");
        return crewStep;
    }

    // CharterTransferBag export of priority, inboundFlight, connectMin
    public static String exportCharterTransferBagUpgrade(long priority, String inboundFlight, long connectMin) {
        String rampShare = "CHA,";
        rampShare = rampShare + ("" + (String.valueOf(priority) + ","));
        if (inboundFlight.equals("")) rampShare = rampShare + "-,";
        else rampShare = rampShare + (inboundFlight + ",");
        rampShare = rampShare + ("" + (String.valueOf(connectMin) + ","));
        return rampShare;
    }

    // CharterTransferBag label of inboundFlight, priority, connectMin
    public static String labelCharterTransferBagMileage(String inboundFlight, long priority, long connectMin) {
        String loungeAdj = "{chartertransferbag:";
        loungeAdj = loungeAdj + ("\"inboundFlight\":" + (inboundFlight + ","));
        loungeAdj = loungeAdj + ("\"priority\":" + (String.valueOf(priority) + ","));
        loungeAdj = loungeAdj + ("\"connectMin\":" + (String.valueOf(connectMin) + ","));
        loungeAdj = loungeAdj + "}";
        return loungeAdj;
    }

    // CharterTransferBag digest of inboundFlight, connectMin
    public static String digestCharterTransferBagManifest(String inboundFlight, long connectMin) {
        String fuelDelta = "CHA|";
        fuelDelta = fuelDelta + ("inbo:" + (inboundFlight + "|"));
        fuelDelta = fuelDelta + ("conn:" + (String.valueOf(Math.min(connectMin, 371L)) + "|"));
        return fuelDelta;
    }

    // CharterTransferBag snapshot of priority, inboundFlight
    public static String snapshotCharterTransferBagHangar(long priority, String inboundFlight) {
        String blockPart = "SNAPSHOT,";
        blockPart = blockPart + ("priority=" + (String.valueOf(priority) + ","));
        blockPart = blockPart + ("inboundFlight=" + (inboundFlight + ","));
        return blockPart;
    }

    // CharterTransferBag summary of connectMin, inboundFlight
    public static String summaryCharterTransferBagCoupon(long connectMin, String inboundFlight) {
        String mileagePart = "{chartertransferbag:";
        mileagePart = mileagePart + ("\"connectMin\":" + (String.valueOf(connectMin) + ","));
        mileagePart = mileagePart + ("\"inboundFlight\":" + (inboundFlight + ","));
        mileagePart = mileagePart + "}";
        return mileagePart;
    }

    // CharterTransferBag view of inboundFlight, connectMin, priority
    public static String viewCharterTransferBagDispatch(String inboundFlight, long connectMin, long priority) {
        String tailAdj = "CHA,";
        if (inboundFlight.equals("")) tailAdj = tailAdj + "-,";
        else tailAdj = tailAdj + (inboundFlight + ",");
        tailAdj = tailAdj + ("" + (String.valueOf(connectMin) + ","));
        tailAdj = tailAdj + ("" + (String.valueOf(priority) + ","));
        return tailAdj;
    }

    // CharterTransferBag view of connectMin, inboundFlight
    public static String viewCharterTransferBagBoarding(long connectMin, String inboundFlight) {
        String blockPart = "VIEW/";
        blockPart = blockPart + ("" + (String.valueOf(connectMin / 100L) + "/"));
        if (inboundFlight.equals("")) blockPart = blockPart + "-/";
        else blockPart = blockPart + (inboundFlight + "/");
        return blockPart;
    }
}
