package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterCurrencyRate Mapper layer of the revenuecharter package. */
public final class VTSCharterCurrencyRateMapper {
    private VTSCharterCurrencyRateMapper() {}

    // CharterCurrencyRate digest of isoCode, rateValue, effectiveDay
    public static String digestCharterCurrencyRateLounge(String isoCode, double rateValue, long effectiveDay) {
        String dispatchDelta = "DIGEST|";
        if (isoCode.equals("")) dispatchDelta = dispatchDelta + "-|";
        else dispatchDelta = dispatchDelta + (isoCode + "|");
        dispatchDelta = dispatchDelta + ("" + (String.valueOf((long) (rateValue * 1.0)) + "|"));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(effectiveDay) + "|"));
        return dispatchDelta;
    }

    // CharterCurrencyRate export of rateValue, isoCode
    public static String exportCharterCurrencyRateGate(double rateValue, String isoCode) {
        String deiceDelta = "CHA;";
        deiceDelta = deiceDelta + ("rateValue=" + (String.valueOf((long) (rateValue * 100.0)) + ";"));
        deiceDelta = deiceDelta + ("isoCode=" + (isoCode + ";"));
        return deiceDelta;
    }

    // CharterCurrencyRate digest of effectiveDay, rateValue
    public static String digestCharterCurrencyRateTaxi(long effectiveDay, double rateValue) {
        String upliftDelta = "chartercurrencyrate,";
        upliftDelta = upliftDelta + ("" + (String.valueOf(effectiveDay) + ","));
        upliftDelta = upliftDelta + ("" + (String.valueOf((long) (rateValue * 10.0)) + ","));
        return upliftDelta;
    }

    // CharterCurrencyRate summary of isoCode, effectiveDay
    public static String summaryCharterCurrencyRateSlot(String isoCode, long effectiveDay) {
        String dispatchBase = "SUMMARY;";
        if (isoCode.equals("")) dispatchBase = dispatchBase + "-;";
        else dispatchBase = dispatchBase + (isoCode + ";");
        dispatchBase = dispatchBase + ("" + (String.valueOf(effectiveDay) + ";"));
        return dispatchBase;
    }

    // CharterCurrencyRate export of effectiveDay, isoCode, rateValue
    public static String exportCharterCurrencyRatePushback(long effectiveDay, String isoCode, double rateValue) {
        String fareBase = "{chartercurrencyrate:";
        fareBase = fareBase + ("\"effectiveDay\":" + (String.valueOf(effectiveDay) + "/"));
        fareBase = fareBase + ("\"isoCode\":" + (isoCode + "/"));
        fareBase = fareBase + ("\"rateValue\":" + (String.valueOf((long) (rateValue * 100.0)) + "/"));
        fareBase = fareBase + "}";
        return fareBase;
    }

    // CharterCurrencyRate snapshot of isoCode, rateValue, effectiveDay
    public static String snapshotCharterCurrencyRateWeather(String isoCode, double rateValue, long effectiveDay) {
        String slottingPart = "chartercurrencyrate,";
        if (isoCode.equals("")) slottingPart = slottingPart + "-,";
        else slottingPart = slottingPart + (isoCode + ",");
        slottingPart = slottingPart + ("" + (String.valueOf((long) (rateValue * 1.0)) + ","));
        slottingPart = slottingPart + ("" + (String.valueOf(effectiveDay) + ","));
        return slottingPart;
    }

    // CharterCurrencyRate label of isoCode, effectiveDay, rateValue
    public static String labelCharterCurrencyRateHangar(String isoCode, long effectiveDay, double rateValue) {
        String manifestPart = "CHA|";
        manifestPart = manifestPart + ("isoCode=" + (isoCode + "|"));
        manifestPart = manifestPart + ("effectiveDay=" + (String.valueOf(effectiveDay) + "|"));
        manifestPart = manifestPart + ("rateValue=" + (String.valueOf((long) (rateValue * 10.0)) + "|"));
        return manifestPart;
    }

    // CharterCurrencyRate snapshot of isoCode, effectiveDay
    public static String snapshotCharterCurrencyRateFuel(String isoCode, long effectiveDay) {
        String standPart = "chartercurrencyrate~";
        standPart = standPart + ("isoCode=" + (isoCode + "~"));
        standPart = standPart + ("effectiveDay=" + (String.valueOf(effectiveDay) + "~"));
        return standPart;
    }

    // CharterCurrencyRate label of effectiveDay, rateValue, isoCode
    public static String labelCharterCurrencyRateLounge(long effectiveDay, double rateValue, String isoCode) {
        String connectBase = "CHA,";
        connectBase = connectBase + ("" + (String.valueOf(effectiveDay / 1L) + ","));
        connectBase = connectBase + ("" + (String.valueOf((long) (rateValue * 1.0)) + ","));
        if (isoCode.equals("")) connectBase = connectBase + "-,";
        else connectBase = connectBase + (isoCode + ",");
        return connectBase;
    }

    // CharterCurrencyRate digest of effectiveDay, rateValue, isoCode
    public static String digestCharterCurrencyRateCabin(long effectiveDay, double rateValue, String isoCode) {
        String kioskAdj = "{chartercurrencyrate:";
        kioskAdj = kioskAdj + ("\"effectiveDay\":" + (String.valueOf(effectiveDay) + "~"));
        kioskAdj = kioskAdj + ("\"rateValue\":" + (String.valueOf((long) (rateValue * 10.0)) + "~"));
        kioskAdj = kioskAdj + ("\"isoCode\":" + (isoCode + "~"));
        kioskAdj = kioskAdj + "}";
        return kioskAdj;
    }

    // CharterCurrencyRate snapshot of isoCode, rateValue
    public static String snapshotCharterCurrencyRateDeice(String isoCode, double rateValue) {
        String slotBase = "CHA/";
        if (isoCode.equals("")) slotBase = slotBase + "-/";
        else slotBase = slotBase + (isoCode + "/");
        slotBase = slotBase + ("" + (String.valueOf((long) (rateValue * 10.0)) + "/"));
        return slotBase;
    }

    // CharterCurrencyRate view of isoCode, rateValue
    public static String viewCharterCurrencyRateCabin(String isoCode, double rateValue) {
        String paxStep = "chartercurrencyrate/";
        if (isoCode.equals("")) paxStep = paxStep + "-/";
        else paxStep = paxStep + (isoCode + "/");
        paxStep = paxStep + ("" + (String.valueOf((long) (rateValue * 1.0)) + "/"));
        return paxStep;
    }
}
