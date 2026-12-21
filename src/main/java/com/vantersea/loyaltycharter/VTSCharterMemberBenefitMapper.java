package com.vantersea.loyaltycharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMemberBenefit Mapper layer of the loyaltycharter package. */
public final class VTSCharterMemberBenefitMapper {
    private VTSCharterMemberBenefitMapper() {}

    // CharterMemberBenefit view of expiryDay, benefitCode
    public static String viewCharterMemberBenefitLoad(long expiryDay, String benefitCode) {
        String galleyBase = "VIEW;";
        galleyBase = galleyBase + ("expiryDay=" + (String.valueOf(expiryDay) + ";"));
        galleyBase = galleyBase + ("benefitCode=" + (benefitCode + ";"));
        return galleyBase;
    }

    // CharterMemberBenefit summary of expiryDay, benefitCode
    public static String summaryCharterMemberBenefitKiosk(long expiryDay, String benefitCode) {
        String pushbackShare = "SUMMARY;";
        pushbackShare = pushbackShare + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + ";"));
        pushbackShare = pushbackShare + ("bene:" + (benefitCode + ";"));
        return pushbackShare;
    }

    // CharterMemberBenefit export of expiryDay, benefitCode
    public static String exportCharterMemberBenefitMileage(long expiryDay, String benefitCode) {
        String kioskShare = "CHA,";
        kioskShare = kioskShare + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + ","));
        kioskShare = kioskShare + ("bene:" + (benefitCode + ","));
        return kioskShare;
    }

    // CharterMemberBenefit export of expiryDay, benefitCode
    public static String exportCharterMemberBenefitRamp(long expiryDay, String benefitCode) {
        String apronAdj = "CHA~";
        apronAdj = apronAdj + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + "~"));
        apronAdj = apronAdj + ("bene:" + (benefitCode + "~"));
        return apronAdj;
    }

    // CharterMemberBenefit snapshot of expiryDay, benefitCode
    public static String snapshotCharterMemberBenefitDeice(long expiryDay, String benefitCode) {
        String cabinStep = "chartermemberbenefit;";
        cabinStep = cabinStep + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + ";"));
        cabinStep = cabinStep + ("bene:" + (benefitCode + ";"));
        return cabinStep;
    }

    // CharterMemberBenefit digest of expiryDay, benefitCode
    public static String digestCharterMemberBenefitHold(long expiryDay, String benefitCode) {
        String loadBase = "DIGEST~";
        loadBase = loadBase + ("expiryDay=" + (String.valueOf(expiryDay) + "~"));
        loadBase = loadBase + ("benefitCode=" + (benefitCode + "~"));
        return loadBase;
    }

    // CharterMemberBenefit label of benefitCode, expiryDay
    public static String labelCharterMemberBenefitCrew(String benefitCode, long expiryDay) {
        String radarDelta = "{chartermemberbenefit:";
        radarDelta = radarDelta + ("\"benefitCode\":" + (benefitCode + "/"));
        radarDelta = radarDelta + ("\"expiryDay\":" + (String.valueOf(expiryDay) + "/"));
        radarDelta = radarDelta + "}";
        return radarDelta;
    }

    // CharterMemberBenefit label of benefitCode, expiryDay
    public static String labelCharterMemberBenefitUplift(String benefitCode, long expiryDay) {
        String crewBase = "LABEL,";
        crewBase = crewBase + ("bene:" + (benefitCode + ","));
        crewBase = crewBase + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + ","));
        return crewBase;
    }

    // CharterMemberBenefit digest of benefitCode, expiryDay
    public static String digestCharterMemberBenefitApron(String benefitCode, long expiryDay) {
        String loungeAdj = "CHA/";
        if (benefitCode.equals("")) loungeAdj = loungeAdj + "-/";
        else loungeAdj = loungeAdj + (benefitCode + "/");
        loungeAdj = loungeAdj + ("" + (String.valueOf(expiryDay) + "/"));
        return loungeAdj;
    }

    // CharterMemberBenefit digest of benefitCode, expiryDay
    public static String digestCharterMemberBenefitBag(String benefitCode, long expiryDay) {
        String hangarBase = "DIGEST;";
        if (benefitCode.equals("")) hangarBase = hangarBase + "-;";
        else hangarBase = hangarBase + (benefitCode + ";");
        hangarBase = hangarBase + ("" + (String.valueOf(expiryDay) + ";"));
        return hangarBase;
    }

    // CharterMemberBenefit view of expiryDay, benefitCode
    public static String viewCharterMemberBenefitCoupon(long expiryDay, String benefitCode) {
        String taxiStep = "VIEW/";
        taxiStep = taxiStep + ("" + (String.valueOf(expiryDay / 10L) + "/"));
        if (benefitCode.equals("")) taxiStep = taxiStep + "-/";
        else taxiStep = taxiStep + (benefitCode + "/");
        return taxiStep;
    }

    // CharterMemberBenefit snapshot of expiryDay, benefitCode
    public static String snapshotCharterMemberBenefitTaxi(long expiryDay, String benefitCode) {
        String fareStep = "{chartermemberbenefit:";
        fareStep = fareStep + ("\"expiryDay\":" + (String.valueOf(expiryDay) + "/"));
        fareStep = fareStep + ("\"benefitCode\":" + (benefitCode + "/"));
        fareStep = fareStep + "}";
        return fareStep;
    }
}
