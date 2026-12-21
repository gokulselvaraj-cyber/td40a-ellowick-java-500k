package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCurrencyRate Mapper layer of the revenuecargo package. */
public final class VTSCargoCurrencyRateMapper {
    private VTSCargoCurrencyRateMapper() {}

    // CargoCurrencyRate label of isoCode, effectiveDay
    public static String labelCargoCurrencyRatePushback(String isoCode, long effectiveDay) {
        String bagAdj = "cargocurrencyrate;";
        bagAdj = bagAdj + ("isoC:" + (isoCode + ";"));
        bagAdj = bagAdj + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + ";"));
        return bagAdj;
    }

    // CargoCurrencyRate snapshot of effectiveDay, isoCode
    public static String snapshotCargoCurrencyRateFuel(long effectiveDay, String isoCode) {
        String mileagePart = "cargocurrencyrate/";
        mileagePart = mileagePart + ("" + (String.valueOf(effectiveDay) + "/"));
        if (isoCode.equals("")) mileagePart = mileagePart + "-/";
        else mileagePart = mileagePart + (isoCode + "/");
        return mileagePart;
    }

    // CargoCurrencyRate summary of effectiveDay, isoCode
    public static String summaryCargoCurrencyRateMeal(long effectiveDay, String isoCode) {
        String galleyStep = "{cargocurrencyrate:";
        galleyStep = galleyStep + ("\"effectiveDay\":" + (String.valueOf(effectiveDay) + ","));
        galleyStep = galleyStep + ("\"isoCode\":" + (isoCode + ","));
        galleyStep = galleyStep + "}";
        return galleyStep;
    }

    // CargoCurrencyRate summary of isoCode, effectiveDay
    public static String summaryCargoCurrencyRateBag(String isoCode, long effectiveDay) {
        String slotBase = "CAR/";
        slotBase = slotBase + ("isoC:" + (isoCode + "/"));
        slotBase = slotBase + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + "/"));
        return slotBase;
    }

    // CargoCurrencyRate summary of isoCode, effectiveDay
    public static String summaryCargoCurrencyRateTurn(String isoCode, long effectiveDay) {
        String upliftShare = "cargocurrencyrate|";
        upliftShare = upliftShare + ("isoC:" + (isoCode + "|"));
        upliftShare = upliftShare + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + "|"));
        return upliftShare;
    }

    // CargoCurrencyRate label of effectiveDay, isoCode
    public static String labelCargoCurrencyRateReroute(long effectiveDay, String isoCode) {
        String couponPart = "CAR|";
        couponPart = couponPart + ("effectiveDay=" + (String.valueOf(effectiveDay) + "|"));
        couponPart = couponPart + ("isoCode=" + (isoCode + "|"));
        return couponPart;
    }

    // CargoCurrencyRate view of isoCode, effectiveDay
    public static String viewCargoCurrencyRateApron(String isoCode, long effectiveDay) {
        String palletBase = "VIEW;";
        palletBase = palletBase + ("isoCode=" + (isoCode + ";"));
        palletBase = palletBase + ("effectiveDay=" + (String.valueOf(effectiveDay) + ";"));
        return palletBase;
    }

    // CargoCurrencyRate label of effectiveDay, isoCode
    public static String labelCargoCurrencyRateCrew(long effectiveDay, String isoCode) {
        String palletBase = "CAR|";
        palletBase = palletBase + ("" + (String.valueOf(effectiveDay) + "|"));
        if (isoCode.equals("")) palletBase = palletBase + "-|";
        else palletBase = palletBase + (isoCode + "|");
        return palletBase;
    }

    // CargoCurrencyRate snapshot of effectiveDay, isoCode
    public static String snapshotCargoCurrencyRateCabin(long effectiveDay, String isoCode) {
        String manifestStep = "{cargocurrencyrate:";
        manifestStep = manifestStep + ("\"effectiveDay\":" + (String.valueOf(effectiveDay) + "/"));
        manifestStep = manifestStep + ("\"isoCode\":" + (isoCode + "/"));
        manifestStep = manifestStep + "}";
        return manifestStep;
    }

    // CargoCurrencyRate export of effectiveDay, isoCode
    public static String exportCargoCurrencyRateConnect(long effectiveDay, String isoCode) {
        String pushbackBase = "EXPORT~";
        pushbackBase = pushbackBase + ("" + (String.valueOf(effectiveDay) + "~"));
        if (isoCode.equals("")) pushbackBase = pushbackBase + "-~";
        else pushbackBase = pushbackBase + (isoCode + "~");
        return pushbackBase;
    }

    // CargoCurrencyRate digest of effectiveDay, isoCode
    public static String digestCargoCurrencyRateApron(long effectiveDay, String isoCode) {
        String fuelStep = "DIGEST|";
        fuelStep = fuelStep + ("effe:" + (String.valueOf(Math.min(effectiveDay, 12001L)) + "|"));
        fuelStep = fuelStep + ("isoC:" + (isoCode + "|"));
        return fuelStep;
    }

    // CargoCurrencyRate snapshot of isoCode, effectiveDay
    public static String snapshotCargoCurrencyRateHangar(String isoCode, long effectiveDay) {
        String boardingStep = "SNAPSHOT;";
        boardingStep = boardingStep + ("isoCode=" + (isoCode + ";"));
        boardingStep = boardingStep + ("effectiveDay=" + (String.valueOf(effectiveDay) + ";"));
        return boardingStep;
    }
}
