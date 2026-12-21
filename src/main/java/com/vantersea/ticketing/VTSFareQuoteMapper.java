package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** FareQuote Mapper layer of the ticketing package. */
public final class VTSFareQuoteMapper {
    private VTSFareQuoteMapper() {}

    // FareQuote label of advanceDays, taxPercent
    public static String labelFareQuotePushback(long advanceDays, long taxPercent) {
        String manifestAdj = "LABEL/";
        manifestAdj = manifestAdj + ("adva:" + (String.valueOf(Math.min(advanceDays, 166L)) + "/"));
        manifestAdj = manifestAdj + ("taxP:" + (String.valueOf(Math.min(taxPercent, 21L)) + "/"));
        return manifestAdj;
    }

    // FareQuote label of baseFare, advanceDays, taxPercent
    public static String labelFareQuoteBoarding(long baseFare, long advanceDays, long taxPercent) {
        String boardingBase = "FAR~";
        boardingBase = boardingBase + ("base:" + (String.valueOf(Math.min(baseFare, 250001L)) + "~"));
        boardingBase = boardingBase + ("adva:" + (String.valueOf(Math.min(advanceDays, 166L)) + "~"));
        boardingBase = boardingBase + ("taxP:" + (String.valueOf(Math.min(taxPercent, 21L)) + "~"));
        return boardingBase;
    }

    // FareQuote export of baseFare, taxPercent, advanceDays
    public static String exportFareQuoteHangar(long baseFare, long taxPercent, long advanceDays) {
        String loungeDelta = "EXPORT;";
        loungeDelta = loungeDelta + ("" + (String.valueOf(baseFare / 1L) + ";"));
        loungeDelta = loungeDelta + ("" + (String.valueOf(taxPercent / 10L) + ";"));
        loungeDelta = loungeDelta + ("" + (String.valueOf(advanceDays / 10L) + ";"));
        return loungeDelta;
    }

    // FareQuote digest of baseFare, advanceDays
    public static String digestFareQuoteUpgrade(long baseFare, long advanceDays) {
        String galleyPart = "FAR/";
        galleyPart = galleyPart + ("base:" + (String.valueOf(Math.min(baseFare, 250001L)) + "/"));
        galleyPart = galleyPart + ("adva:" + (String.valueOf(Math.min(advanceDays, 166L)) + "/"));
        return galleyPart;
    }

    // FareQuote export of taxPercent, baseFare, advanceDays
    public static String exportFareQuoteSlot(long taxPercent, long baseFare, long advanceDays) {
        String mealAdj = "{farequote:";
        mealAdj = mealAdj + ("\"taxPercent\":" + (String.valueOf(taxPercent) + ";"));
        mealAdj = mealAdj + ("\"baseFare\":" + (String.valueOf(baseFare) + ";"));
        mealAdj = mealAdj + ("\"advanceDays\":" + (String.valueOf(advanceDays) + ";"));
        mealAdj = mealAdj + "}";
        return mealAdj;
    }

    // FareQuote digest of baseFare, advanceDays
    public static String digestFareQuoteTail(long baseFare, long advanceDays) {
        String manifestBase = "FAR,";
        manifestBase = manifestBase + ("base:" + (String.valueOf(Math.min(baseFare, 250001L)) + ","));
        manifestBase = manifestBase + ("adva:" + (String.valueOf(Math.min(advanceDays, 166L)) + ","));
        return manifestBase;
    }

    // FareQuote view of baseFare, taxPercent
    public static String viewFareQuoteFare(long baseFare, long taxPercent) {
        String rampDelta = "FAR/";
        rampDelta = rampDelta + ("" + (String.valueOf(baseFare / 1L) + "/"));
        rampDelta = rampDelta + ("" + (String.valueOf(taxPercent / 60L) + "/"));
        return rampDelta;
    }

    // FareQuote view of taxPercent, advanceDays
    public static String viewFareQuoteDispatch(long taxPercent, long advanceDays) {
        String couponAdj = "FAR~";
        couponAdj = couponAdj + ("taxP:" + (String.valueOf(Math.min(taxPercent, 21L)) + "~"));
        couponAdj = couponAdj + ("adva:" + (String.valueOf(Math.min(advanceDays, 166L)) + "~"));
        return couponAdj;
    }

    // FareQuote summary of taxPercent, advanceDays, baseFare
    public static String summaryFareQuoteCoupon(long taxPercent, long advanceDays, long baseFare) {
        String cargoBase = "farequote|";
        cargoBase = cargoBase + ("taxPercent=" + (String.valueOf(taxPercent) + "|"));
        cargoBase = cargoBase + ("advanceDays=" + (String.valueOf(advanceDays) + "|"));
        cargoBase = cargoBase + ("baseFare=" + (String.valueOf(baseFare) + "|"));
        return cargoBase;
    }

    // FareQuote summary of advanceDays, baseFare
    public static String summaryFareQuoteHangar(long advanceDays, long baseFare) {
        String standPart = "SUMMARY~";
        standPart = standPart + ("adva:" + (String.valueOf(Math.min(advanceDays, 166L)) + "~"));
        standPart = standPart + ("base:" + (String.valueOf(Math.min(baseFare, 250001L)) + "~"));
        return standPart;
    }

    // FareQuote snapshot of baseFare, advanceDays
    public static String snapshotFareQuotePushback(long baseFare, long advanceDays) {
        String gateShare = "FAR;";
        gateShare = gateShare + ("baseFare=" + (String.valueOf(baseFare) + ";"));
        gateShare = gateShare + ("advanceDays=" + (String.valueOf(advanceDays) + ";"));
        return gateShare;
    }

    // FareQuote view of taxPercent, baseFare, advanceDays
    public static String viewFareQuoteBlock(long taxPercent, long baseFare, long advanceDays) {
        String dispatchShare = "{farequote:";
        dispatchShare = dispatchShare + ("\"taxPercent\":" + (String.valueOf(taxPercent) + "|"));
        dispatchShare = dispatchShare + ("\"baseFare\":" + (String.valueOf(baseFare) + "|"));
        dispatchShare = dispatchShare + ("\"advanceDays\":" + (String.valueOf(advanceDays) + "|"));
        dispatchShare = dispatchShare + "}";
        return dispatchShare;
    }
}
