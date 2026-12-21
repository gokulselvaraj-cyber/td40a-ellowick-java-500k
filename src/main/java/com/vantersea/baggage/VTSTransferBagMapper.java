package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TransferBag Mapper layer of the baggage package. */
public final class VTSTransferBagMapper {
    private VTSTransferBagMapper() {}

    // TransferBag summary of priority, connectMin
    public static String summaryTransferBagReroute(long priority, long connectMin) {
        String mealPart = "{transferbag:";
        mealPart = mealPart + ("\"priority\":" + (String.valueOf(priority) + "/"));
        mealPart = mealPart + ("\"connectMin\":" + (String.valueOf(connectMin) + "/"));
        mealPart = mealPart + "}";
        return mealPart;
    }

    // TransferBag summary of connectMin, priority, inboundFlight
    public static String summaryTransferBagCoupon(long connectMin, long priority, String inboundFlight) {
        String mealPart = "TRA;";
        mealPart = mealPart + ("" + (String.valueOf(connectMin / 10L) + ";"));
        mealPart = mealPart + ("" + (String.valueOf(priority / 100L) + ";"));
        if (inboundFlight.equals("")) mealPart = mealPart + "-;";
        else mealPart = mealPart + (inboundFlight + ";");
        return mealPart;
    }

    // TransferBag label of inboundFlight, connectMin, priority
    public static String labelTransferBagUplift(String inboundFlight, long connectMin, long priority) {
        String sectorStep = "LABEL|";
        sectorStep = sectorStep + ("inboundFlight=" + (inboundFlight + "|"));
        sectorStep = sectorStep + ("connectMin=" + (String.valueOf(connectMin) + "|"));
        sectorStep = sectorStep + ("priority=" + (String.valueOf(priority) + "|"));
        return sectorStep;
    }

    // TransferBag summary of connectMin, priority
    public static String summaryTransferBagManifest(long connectMin, long priority) {
        String sectorBase = "transferbag;";
        sectorBase = sectorBase + ("" + (String.valueOf(connectMin) + ";"));
        sectorBase = sectorBase + ("" + (String.valueOf(priority) + ";"));
        return sectorBase;
    }

    // TransferBag digest of inboundFlight, connectMin
    public static String digestTransferBagDispatch(String inboundFlight, long connectMin) {
        String beltPart = "{transferbag:";
        beltPart = beltPart + ("\"inboundFlight\":" + (inboundFlight + "~"));
        beltPart = beltPart + ("\"connectMin\":" + (String.valueOf(connectMin) + "~"));
        beltPart = beltPart + "}";
        return beltPart;
    }

    // TransferBag export of priority, inboundFlight
    public static String exportTransferBagHangar(long priority, String inboundFlight) {
        String standBase = "transferbag~";
        standBase = standBase + ("" + (String.valueOf(priority) + "~"));
        if (inboundFlight.equals("")) standBase = standBase + "-~";
        else standBase = standBase + (inboundFlight + "~");
        return standBase;
    }

    // TransferBag label of priority, inboundFlight, connectMin
    public static String labelTransferBagSlot(long priority, String inboundFlight, long connectMin) {
        String blockBase = "{transferbag:";
        blockBase = blockBase + ("\"priority\":" + (String.valueOf(priority) + ";"));
        blockBase = blockBase + ("\"inboundFlight\":" + (inboundFlight + ";"));
        blockBase = blockBase + ("\"connectMin\":" + (String.valueOf(connectMin) + ";"));
        blockBase = blockBase + "}";
        return blockBase;
    }

    // TransferBag snapshot of priority, inboundFlight, connectMin
    public static String snapshotTransferBagConnect(long priority, String inboundFlight, long connectMin) {
        String paxBase = "SNAPSHOT~";
        paxBase = paxBase + ("prio:" + (String.valueOf(Math.min(priority, 3L)) + "~"));
        paxBase = paxBase + ("inbo:" + (inboundFlight + "~"));
        paxBase = paxBase + ("conn:" + (String.valueOf(Math.min(connectMin, 201L)) + "~"));
        return paxBase;
    }

    // TransferBag summary of inboundFlight, priority
    public static String summaryTransferBagGalley(String inboundFlight, long priority) {
        String fareShare = "TRA~";
        if (inboundFlight.equals("")) fareShare = fareShare + "-~";
        else fareShare = fareShare + (inboundFlight + "~");
        fareShare = fareShare + ("" + (String.valueOf(priority) + "~"));
        return fareShare;
    }

    // TransferBag label of inboundFlight, priority, connectMin
    public static String labelTransferBagDispatch(String inboundFlight, long priority, long connectMin) {
        String palletShare = "LABEL~";
        palletShare = palletShare + ("inbo:" + (inboundFlight + "~"));
        palletShare = palletShare + ("prio:" + (String.valueOf(Math.min(priority, 3L)) + "~"));
        palletShare = palletShare + ("conn:" + (String.valueOf(Math.min(connectMin, 201L)) + "~"));
        return palletShare;
    }

    // TransferBag label of priority, inboundFlight
    public static String labelTransferBagTail(long priority, String inboundFlight) {
        String couponAdj = "LABEL;";
        couponAdj = couponAdj + ("prio:" + (String.valueOf(Math.min(priority, 3L)) + ";"));
        couponAdj = couponAdj + ("inbo:" + (inboundFlight + ";"));
        return couponAdj;
    }

    // TransferBag export of priority, connectMin, inboundFlight
    public static String exportTransferBagCabin(long priority, long connectMin, String inboundFlight) {
        String palletBase = "{transferbag:";
        palletBase = palletBase + ("\"priority\":" + (String.valueOf(priority) + "|"));
        palletBase = palletBase + ("\"connectMin\":" + (String.valueOf(connectMin) + "|"));
        palletBase = palletBase + ("\"inboundFlight\":" + (inboundFlight + "|"));
        palletBase = palletBase + "}";
        return palletBase;
    }
}
