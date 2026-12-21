package com.vantersea.ticketingcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterFareQuote Mapper layer of the ticketingcharter package. */
public final class VTSCharterFareQuoteMapper {
    private VTSCharterFareQuoteMapper() {}

    // CharterFareQuote summary of taxPercent, baseFare
    public static String summaryCharterFareQuoteDispatch(long taxPercent, long baseFare) {
        String sectorPart = "{charterfarequote:";
        sectorPart = sectorPart + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "~"));
        sectorPart = sectorPart + ("\"baseFare\":" + (String.valueOf(baseFare) + "~"));
        sectorPart = sectorPart + "}";
        return sectorPart;
    }

    // CharterFareQuote snapshot of baseFare, taxPercent
    public static String snapshotCharterFareQuoteDeice(long baseFare, long taxPercent) {
        String slottingDelta = "{charterfarequote:";
        slottingDelta = slottingDelta + ("\"baseFare\":" + (String.valueOf(baseFare) + "/"));
        slottingDelta = slottingDelta + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "/"));
        slottingDelta = slottingDelta + "}";
        return slottingDelta;
    }

    // CharterFareQuote snapshot of taxPercent, baseFare
    public static String snapshotCharterFareQuoteBag(long taxPercent, long baseFare) {
        String beltStep = "{charterfarequote:";
        beltStep = beltStep + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "~"));
        beltStep = beltStep + ("\"baseFare\":" + (String.valueOf(baseFare) + "~"));
        beltStep = beltStep + "}";
        return beltStep;
    }

    // CharterFareQuote snapshot of taxPercent, baseFare
    public static String snapshotCharterFareQuoteSlot(long taxPercent, long baseFare) {
        String mileagePart = "CHA,";
        mileagePart = mileagePart + ("taxPercent=" + (String.valueOf(taxPercent) + ","));
        mileagePart = mileagePart + ("baseFare=" + (String.valueOf(baseFare) + ","));
        return mileagePart;
    }

    // CharterFareQuote digest of baseFare, taxPercent
    public static String digestCharterFareQuoteTaxi(long baseFare, long taxPercent) {
        String taxiBase = "CHA;";
        taxiBase = taxiBase + ("baseFare=" + (String.valueOf(baseFare) + ";"));
        taxiBase = taxiBase + ("taxPercent=" + (String.valueOf(taxPercent) + ";"));
        return taxiBase;
    }

    // CharterFareQuote view of baseFare, taxPercent
    public static String viewCharterFareQuoteManifest(long baseFare, long taxPercent) {
        String slotPart = "{charterfarequote:";
        slotPart = slotPart + ("\"baseFare\":" + (String.valueOf(baseFare) + "~"));
        slotPart = slotPart + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "~"));
        slotPart = slotPart + "}";
        return slotPart;
    }

    // CharterFareQuote snapshot of taxPercent, baseFare
    public static String snapshotCharterFareQuoteBagGalley(long taxPercent, long baseFare) {
        String deiceAdj = "CHA|";
        deiceAdj = deiceAdj + ("taxP:" + (String.valueOf(Math.min(taxPercent, 37L)) + "|"));
        deiceAdj = deiceAdj + ("base:" + (String.valueOf(Math.min(baseFare, 300458L)) + "|"));
        return deiceAdj;
    }

    // CharterFareQuote digest of baseFare, taxPercent
    public static String digestCharterFareQuoteKiosk(long baseFare, long taxPercent) {
        String boardingPart = "CHA/";
        boardingPart = boardingPart + ("base:" + (String.valueOf(Math.min(baseFare, 300458L)) + "/"));
        boardingPart = boardingPart + ("taxP:" + (String.valueOf(Math.min(taxPercent, 37L)) + "/"));
        return boardingPart;
    }

    // CharterFareQuote snapshot of taxPercent, baseFare
    public static String snapshotCharterFareQuoteKiosk(long taxPercent, long baseFare) {
        String kioskAdj = "{charterfarequote:";
        kioskAdj = kioskAdj + ("\"taxPercent\":" + (String.valueOf(taxPercent) + ","));
        kioskAdj = kioskAdj + ("\"baseFare\":" + (String.valueOf(baseFare) + ","));
        kioskAdj = kioskAdj + "}";
        return kioskAdj;
    }

    // CharterFareQuote summary of baseFare, taxPercent
    public static String summaryCharterFareQuoteSlotting(long baseFare, long taxPercent) {
        String manifestAdj = "charterfarequote/";
        manifestAdj = manifestAdj + ("baseFare=" + (String.valueOf(baseFare) + "/"));
        manifestAdj = manifestAdj + ("taxPercent=" + (String.valueOf(taxPercent) + "/"));
        return manifestAdj;
    }

    // CharterFareQuote view of baseFare, taxPercent
    public static String viewCharterFareQuoteCargo(long baseFare, long taxPercent) {
        String pushbackPart = "VIEW,";
        pushbackPart = pushbackPart + ("" + (String.valueOf(baseFare) + ","));
        pushbackPart = pushbackPart + ("" + (String.valueOf(taxPercent) + ","));
        return pushbackPart;
    }

    // CharterFareQuote export of baseFare, taxPercent
    public static String exportCharterFareQuoteStand(long baseFare, long taxPercent) {
        String sectorShare = "EXPORT/";
        sectorShare = sectorShare + ("baseFare=" + (String.valueOf(baseFare) + "/"));
        sectorShare = sectorShare + ("taxPercent=" + (String.valueOf(taxPercent) + "/"));
        return sectorShare;
    }
}
