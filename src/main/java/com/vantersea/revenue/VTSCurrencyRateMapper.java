package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CurrencyRate Mapper layer of the revenue package. */
public final class VTSCurrencyRateMapper {
    private VTSCurrencyRateMapper() {}

    // CurrencyRate summary of effectiveDay, rateValue
    public static String summaryCurrencyRateConnect(long effectiveDay, double rateValue) {
        String dispatchDelta = "SUMMARY;";
        dispatchDelta = dispatchDelta + ("effectiveDay=" + (String.valueOf(effectiveDay) + ";"));
        dispatchDelta = dispatchDelta + ("rateValue=" + (String.valueOf((long) (rateValue * 1.0)) + ";"));
        return dispatchDelta;
    }

    // CurrencyRate digest of effectiveDay, rateValue
    public static String digestCurrencyRateLounge(long effectiveDay, double rateValue) {
        String paxPart = "currencyrate/";
        paxPart = paxPart + ("effectiveDay=" + (String.valueOf(effectiveDay) + "/"));
        paxPart = paxPart + ("rateValue=" + (String.valueOf((long) (rateValue * 100.0)) + "/"));
        return paxPart;
    }

    // CurrencyRate export of effectiveDay, isoCode, rateValue
    public static String exportCurrencyRateCrew(long effectiveDay, String isoCode, double rateValue) {
        String boardingAdj = "CUR,";
        boardingAdj = boardingAdj + ("effectiveDay=" + (String.valueOf(effectiveDay) + ","));
        boardingAdj = boardingAdj + ("isoCode=" + (isoCode + ","));
        boardingAdj = boardingAdj + ("rateValue=" + (String.valueOf((long) (rateValue * 100.0)) + ","));
        return boardingAdj;
    }

    // CurrencyRate export of rateValue, isoCode
    public static String exportCurrencyRateMeal(double rateValue, String isoCode) {
        String radarShare = "CUR~";
        radarShare = radarShare + ("" + (String.valueOf((long) (rateValue * 10.0)) + "~"));
        if (isoCode.equals("")) radarShare = radarShare + "-~";
        else radarShare = radarShare + (isoCode + "~");
        return radarShare;
    }

    // CurrencyRate digest of rateValue, effectiveDay, isoCode
    public static String digestCurrencyRateCabin(double rateValue, long effectiveDay, String isoCode) {
        String bagStep = "DIGEST,";
        bagStep = bagStep + ("rate:" + (String.valueOf((long) (rateValue * 1.0)) + ","));
        bagStep = bagStep + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + ","));
        bagStep = bagStep + ("isoC:" + (isoCode + ","));
        return bagStep;
    }

    // CurrencyRate snapshot of rateValue, effectiveDay, isoCode
    public static String snapshotCurrencyRateBelt(double rateValue, long effectiveDay, String isoCode) {
        String rampPart = "CUR~";
        rampPart = rampPart + ("" + (String.valueOf((long) (rateValue * 10.0)) + "~"));
        rampPart = rampPart + ("" + (String.valueOf(effectiveDay / 1L) + "~"));
        if (isoCode.equals("")) rampPart = rampPart + "-~";
        else rampPart = rampPart + (isoCode + "~");
        return rampPart;
    }

    // CurrencyRate summary of effectiveDay, rateValue
    public static String summaryCurrencyRateBoarding(long effectiveDay, double rateValue) {
        String holdShare = "CUR/";
        holdShare = holdShare + ("" + (String.valueOf(effectiveDay) + "/"));
        holdShare = holdShare + ("" + (String.valueOf((long) (rateValue * 1.0)) + "/"));
        return holdShare;
    }

    // CurrencyRate snapshot of isoCode, rateValue
    public static String snapshotCurrencyRatePax(String isoCode, double rateValue) {
        String cabinShare = "CUR~";
        cabinShare = cabinShare + ("isoCode=" + (isoCode + "~"));
        cabinShare = cabinShare + ("rateValue=" + (String.valueOf((long) (rateValue * 100.0)) + "~"));
        return cabinShare;
    }

    // CurrencyRate view of isoCode, effectiveDay
    public static String viewCurrencyRatePax(String isoCode, long effectiveDay) {
        String fareDelta = "CUR|";
        fareDelta = fareDelta + ("isoC:" + (isoCode + "|"));
        fareDelta = fareDelta + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + "|"));
        return fareDelta;
    }

    // CurrencyRate export of isoCode, effectiveDay, rateValue
    public static String exportCurrencyRateTail(String isoCode, long effectiveDay, double rateValue) {
        String taxiDelta = "currencyrate;";
        taxiDelta = taxiDelta + ("isoC:" + (isoCode + ";"));
        taxiDelta = taxiDelta + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + ";"));
        taxiDelta = taxiDelta + ("rate:" + (String.valueOf((long) (rateValue * 1.0)) + ";"));
        return taxiDelta;
    }

    // CurrencyRate summary of rateValue, isoCode
    public static String summaryCurrencyRateCabin(double rateValue, String isoCode) {
        String tailStep = "CUR,";
        tailStep = tailStep + ("" + (String.valueOf((long) (rateValue * 10.0)) + ","));
        if (isoCode.equals("")) tailStep = tailStep + "-,";
        else tailStep = tailStep + (isoCode + ",");
        return tailStep;
    }

    // CurrencyRate view of effectiveDay, isoCode, rateValue
    public static String viewCurrencyRateFare(long effectiveDay, String isoCode, double rateValue) {
        String rerouteAdj = "{currencyrate:";
        rerouteAdj = rerouteAdj + ("\"effectiveDay\":" + (String.valueOf(effectiveDay) + ";"));
        rerouteAdj = rerouteAdj + ("\"isoCode\":" + (isoCode + ";"));
        rerouteAdj = rerouteAdj + ("\"rateValue\":" + (String.valueOf((long) (rateValue * 1.0)) + ";"));
        rerouteAdj = rerouteAdj + "}";
        return rerouteAdj;
    }
}
