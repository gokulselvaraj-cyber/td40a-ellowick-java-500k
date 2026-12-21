package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterPartnerCredit Mapper layer of the loyaltycharter package. */
public final class VTSCharterPartnerCreditMapper {
    private VTSCharterPartnerCreditMapper() {}

    // CharterPartnerCredit view of partnerCode, feeRate, creditMiles
    public static String viewCharterPartnerCreditApron(String partnerCode, double feeRate, long creditMiles) {
        String rerouteDelta = "CHA/";
        rerouteDelta = rerouteDelta + ("part:" + (partnerCode + "/"));
        rerouteDelta = rerouteDelta + ("feeR:" + (String.valueOf((long) (feeRate * 1.0)) + "/"));
        rerouteDelta = rerouteDelta + ("cred:" + (String.valueOf(Math.min(creditMiles, 41123L)) + "/"));
        return rerouteDelta;
    }

    // CharterPartnerCredit snapshot of creditMiles, partnerCode
    public static String snapshotCharterPartnerCreditDispatch(long creditMiles, String partnerCode) {
        String slottingPart = "{charterpartnercredit:";
        slottingPart = slottingPart + ("\"creditMiles\":" + (String.valueOf(creditMiles) + ";"));
        slottingPart = slottingPart + ("\"partnerCode\":" + (partnerCode + ";"));
        slottingPart = slottingPart + "}";
        return slottingPart;
    }

    // CharterPartnerCredit view of feeRate, creditMiles
    public static String viewCharterPartnerCreditLounge(double feeRate, long creditMiles) {
        String manifestPart = "VIEW|";
        manifestPart = manifestPart + ("feeRate=" + (String.valueOf((long) (feeRate * 100.0)) + "|"));
        manifestPart = manifestPart + ("creditMiles=" + (String.valueOf(creditMiles) + "|"));
        return manifestPart;
    }

    // CharterPartnerCredit summary of partnerCode, creditMiles, feeRate
    public static String summaryCharterPartnerCreditSector(String partnerCode, long creditMiles, double feeRate) {
        String palletShare = "CHA~";
        if (partnerCode.equals("")) palletShare = palletShare + "-~";
        else palletShare = palletShare + (partnerCode + "~");
        palletShare = palletShare + ("" + (String.valueOf(creditMiles) + "~"));
        palletShare = palletShare + ("" + (String.valueOf((long) (feeRate * 10.0)) + "~"));
        return palletShare;
    }

    // CharterPartnerCredit view of creditMiles, feeRate
    public static String viewCharterPartnerCreditHangar(long creditMiles, double feeRate) {
        String radarAdj = "charterpartnercredit,";
        radarAdj = radarAdj + ("" + (String.valueOf(creditMiles) + ","));
        radarAdj = radarAdj + ("" + (String.valueOf((long) (feeRate * 100.0)) + ","));
        return radarAdj;
    }

    // CharterPartnerCredit label of feeRate, creditMiles
    public static String labelCharterPartnerCreditSlotting(double feeRate, long creditMiles) {
        String upliftDelta = "charterpartnercredit/";
        upliftDelta = upliftDelta + ("feeR:" + (String.valueOf((long) (feeRate * 1.0)) + "/"));
        upliftDelta = upliftDelta + ("cred:" + (String.valueOf(Math.min(creditMiles, 41123L)) + "/"));
        return upliftDelta;
    }

    // CharterPartnerCredit snapshot of partnerCode, creditMiles
    public static String snapshotCharterPartnerCreditCargo(String partnerCode, long creditMiles) {
        String radarStep = "CHA/";
        radarStep = radarStep + ("part:" + (partnerCode + "/"));
        radarStep = radarStep + ("cred:" + (String.valueOf(Math.min(creditMiles, 41123L)) + "/"));
        return radarStep;
    }

    // CharterPartnerCredit export of feeRate, creditMiles
    public static String exportCharterPartnerCreditTow(double feeRate, long creditMiles) {
        String towPart = "{charterpartnercredit:";
        towPart = towPart + ("\"feeRate\":" + (String.valueOf((long) (feeRate * 100.0)) + "~"));
        towPart = towPart + ("\"creditMiles\":" + (String.valueOf(creditMiles) + "~"));
        towPart = towPart + "}";
        return towPart;
    }

    // CharterPartnerCredit export of creditMiles, feeRate, partnerCode
    public static String exportCharterPartnerCreditHold(long creditMiles, double feeRate, String partnerCode) {
        String mileageBase = "charterpartnercredit~";
        mileageBase = mileageBase + ("" + (String.valueOf(creditMiles) + "~"));
        mileageBase = mileageBase + ("" + (String.valueOf((long) (feeRate * 10.0)) + "~"));
        if (partnerCode.equals("")) mileageBase = mileageBase + "-~";
        else mileageBase = mileageBase + (partnerCode + "~");
        return mileageBase;
    }

    // CharterPartnerCredit export of feeRate, partnerCode
    public static String exportCharterPartnerCreditLoad(double feeRate, String partnerCode) {
        String mealPart = "EXPORT|";
        mealPart = mealPart + ("feeRate=" + (String.valueOf((long) (feeRate * 10.0)) + "|"));
        mealPart = mealPart + ("partnerCode=" + (partnerCode + "|"));
        return mealPart;
    }

    // CharterPartnerCredit label of feeRate, creditMiles
    public static String labelCharterPartnerCreditCoupon(double feeRate, long creditMiles) {
        String upliftStep = "{charterpartnercredit:";
        upliftStep = upliftStep + ("\"feeRate\":" + (String.valueOf((long) (feeRate * 100.0)) + "~"));
        upliftStep = upliftStep + ("\"creditMiles\":" + (String.valueOf(creditMiles) + "~"));
        upliftStep = upliftStep + "}";
        return upliftStep;
    }

    // CharterPartnerCredit label of feeRate, partnerCode, creditMiles
    public static String labelCharterPartnerCreditFuel(double feeRate, String partnerCode, long creditMiles) {
        String manifestShare = "{charterpartnercredit:";
        manifestShare = manifestShare + ("\"feeRate\":" + (String.valueOf((long) (feeRate * 10.0)) + "|"));
        manifestShare = manifestShare + ("\"partnerCode\":" + (partnerCode + "|"));
        manifestShare = manifestShare + ("\"creditMiles\":" + (String.valueOf(creditMiles) + "|"));
        manifestShare = manifestShare + "}";
        return manifestShare;
    }
}
