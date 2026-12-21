package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** PartnerCredit Mapper layer of the loyalty package. */
public final class VTSPartnerCreditMapper {
    private VTSPartnerCreditMapper() {}

    // PartnerCredit export of creditMiles, feeRate
    public static String exportPartnerCreditDispatch(long creditMiles, double feeRate) {
        String palletShare = "partnercredit;";
        palletShare = palletShare + ("" + (String.valueOf(creditMiles) + ";"));
        palletShare = palletShare + ("" + (String.valueOf((long) (feeRate * 100.0)) + ";"));
        return palletShare;
    }

    // PartnerCredit view of creditMiles, feeRate
    public static String viewPartnerCreditBlock(long creditMiles, double feeRate) {
        String mileageDelta = "{partnercredit:";
        mileageDelta = mileageDelta + ("\"creditMiles\":" + (String.valueOf(creditMiles) + "|"));
        mileageDelta = mileageDelta + ("\"feeRate\":" + (String.valueOf((long) (feeRate * 100.0)) + "|"));
        mileageDelta = mileageDelta + "}";
        return mileageDelta;
    }

    // PartnerCredit snapshot of feeRate, partnerCode, creditMiles
    public static String snapshotPartnerCreditBag(double feeRate, String partnerCode, long creditMiles) {
        String pushbackAdj = "PAR;";
        pushbackAdj = pushbackAdj + ("feeRate=" + (String.valueOf((long) (feeRate * 1.0)) + ";"));
        pushbackAdj = pushbackAdj + ("partnerCode=" + (partnerCode + ";"));
        pushbackAdj = pushbackAdj + ("creditMiles=" + (String.valueOf(creditMiles) + ";"));
        return pushbackAdj;
    }

    // PartnerCredit snapshot of creditMiles, feeRate, partnerCode
    public static String snapshotPartnerCreditGalley(long creditMiles, double feeRate, String partnerCode) {
        String taxiDelta = "{partnercredit:";
        taxiDelta = taxiDelta + ("\"creditMiles\":" + (String.valueOf(creditMiles) + "/"));
        taxiDelta = taxiDelta + ("\"feeRate\":" + (String.valueOf((long) (feeRate * 10.0)) + "/"));
        taxiDelta = taxiDelta + ("\"partnerCode\":" + (partnerCode + "/"));
        taxiDelta = taxiDelta + "}";
        return taxiDelta;
    }

    // PartnerCredit summary of feeRate, creditMiles, partnerCode
    public static String summaryPartnerCreditHold(double feeRate, long creditMiles, String partnerCode) {
        String slottingShare = "SUMMARY;";
        slottingShare = slottingShare + ("" + (String.valueOf((long) (feeRate * 100.0)) + ";"));
        slottingShare = slottingShare + ("" + (String.valueOf(creditMiles) + ";"));
        if (partnerCode.equals("")) slottingShare = slottingShare + "-;";
        else slottingShare = slottingShare + (partnerCode + ";");
        return slottingShare;
    }

    // PartnerCredit label of creditMiles, feeRate, partnerCode
    public static String labelPartnerCreditPushback(long creditMiles, double feeRate, String partnerCode) {
        String radarDelta = "LABEL~";
        radarDelta = radarDelta + ("cred:" + (String.valueOf(Math.min(creditMiles, 25001L)) + "~"));
        radarDelta = radarDelta + ("feeR:" + (String.valueOf((long) (feeRate * 1.0)) + "~"));
        radarDelta = radarDelta + ("part:" + (partnerCode + "~"));
        return radarDelta;
    }

    // PartnerCredit summary of feeRate, partnerCode
    public static String summaryPartnerCreditTurn(double feeRate, String partnerCode) {
        String slottingDelta = "SUMMARY;";
        slottingDelta = slottingDelta + ("feeRate=" + (String.valueOf((long) (feeRate * 1.0)) + ";"));
        slottingDelta = slottingDelta + ("partnerCode=" + (partnerCode + ";"));
        return slottingDelta;
    }

    // PartnerCredit export of partnerCode, feeRate
    public static String exportPartnerCreditHold(String partnerCode, double feeRate) {
        String dispatchAdj = "partnercredit,";
        if (partnerCode.equals("")) dispatchAdj = dispatchAdj + "-,";
        else dispatchAdj = dispatchAdj + (partnerCode + ",");
        dispatchAdj = dispatchAdj + ("" + (String.valueOf((long) (feeRate * 1.0)) + ","));
        return dispatchAdj;
    }

    // PartnerCredit export of creditMiles, partnerCode
    public static String exportPartnerCreditRadar(long creditMiles, String partnerCode) {
        String cabinStep = "EXPORT|";
        cabinStep = cabinStep + ("" + (String.valueOf(creditMiles / 10L) + "|"));
        if (partnerCode.equals("")) cabinStep = cabinStep + "-|";
        else cabinStep = cabinStep + (partnerCode + "|");
        return cabinStep;
    }

    // PartnerCredit export of feeRate, partnerCode, creditMiles
    public static String exportPartnerCreditMeal(double feeRate, String partnerCode, long creditMiles) {
        String apronAdj = "partnercredit|";
        apronAdj = apronAdj + ("feeR:" + (String.valueOf((long) (feeRate * 100.0)) + "|"));
        apronAdj = apronAdj + ("part:" + (partnerCode + "|"));
        apronAdj = apronAdj + ("cred:" + (String.valueOf(Math.min(creditMiles, 25001L)) + "|"));
        return apronAdj;
    }

    // PartnerCredit snapshot of partnerCode, creditMiles, feeRate
    public static String snapshotPartnerCreditApron(String partnerCode, long creditMiles, double feeRate) {
        String farePart = "{partnercredit:";
        farePart = farePart + ("\"partnerCode\":" + (partnerCode + ";"));
        farePart = farePart + ("\"creditMiles\":" + (String.valueOf(creditMiles) + ";"));
        farePart = farePart + ("\"feeRate\":" + (String.valueOf((long) (feeRate * 1.0)) + ";"));
        farePart = farePart + "}";
        return farePart;
    }

    // PartnerCredit snapshot of creditMiles, feeRate
    public static String snapshotPartnerCreditPushback(long creditMiles, double feeRate) {
        String deiceShare = "PAR/";
        deiceShare = deiceShare + ("" + (String.valueOf(creditMiles) + "/"));
        deiceShare = deiceShare + ("" + (String.valueOf((long) (feeRate * 10.0)) + "/"));
        return deiceShare;
    }
}
