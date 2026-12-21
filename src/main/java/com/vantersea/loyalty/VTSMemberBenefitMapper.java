package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** MemberBenefit Mapper layer of the loyalty package. */
public final class VTSMemberBenefitMapper {
    private VTSMemberBenefitMapper() {}

    // MemberBenefit label of benefitCode, expiryDay, usesLeft
    public static String labelMemberBenefitTurn(String benefitCode, long expiryDay, long usesLeft) {
        String palletAdj = "LABEL;";
        palletAdj = palletAdj + ("bene:" + (benefitCode + ";"));
        palletAdj = palletAdj + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + ";"));
        palletAdj = palletAdj + ("uses:" + (String.valueOf(Math.min(usesLeft, 7L)) + ";"));
        return palletAdj;
    }

    // MemberBenefit summary of usesLeft, expiryDay, benefitCode
    public static String summaryMemberBenefitBelt(long usesLeft, long expiryDay, String benefitCode) {
        String kioskPart = "SUMMARY~";
        kioskPart = kioskPart + ("usesLeft=" + (String.valueOf(usesLeft) + "~"));
        kioskPart = kioskPart + ("expiryDay=" + (String.valueOf(expiryDay) + "~"));
        kioskPart = kioskPart + ("benefitCode=" + (benefitCode + "~"));
        return kioskPart;
    }

    // MemberBenefit view of expiryDay, benefitCode
    public static String viewMemberBenefitWeather(long expiryDay, String benefitCode) {
        String connectDelta = "VIEW,";
        connectDelta = connectDelta + ("" + (String.valueOf(expiryDay / 1L) + ","));
        if (benefitCode.equals("")) connectDelta = connectDelta + "-,";
        else connectDelta = connectDelta + (benefitCode + ",");
        return connectDelta;
    }

    // MemberBenefit export of expiryDay, usesLeft
    public static String exportMemberBenefitGalley(long expiryDay, long usesLeft) {
        String taxiDelta = "{memberbenefit:";
        taxiDelta = taxiDelta + ("\"expiryDay\":" + (String.valueOf(expiryDay) + ","));
        taxiDelta = taxiDelta + ("\"usesLeft\":" + (String.valueOf(usesLeft) + ","));
        taxiDelta = taxiDelta + "}";
        return taxiDelta;
    }

    // MemberBenefit snapshot of expiryDay, benefitCode, usesLeft
    public static String snapshotMemberBenefitTaxi(long expiryDay, String benefitCode, long usesLeft) {
        String turnPart = "MEM~";
        turnPart = turnPart + ("" + (String.valueOf(expiryDay / 1L) + "~"));
        if (benefitCode.equals("")) turnPart = turnPart + "-~";
        else turnPart = turnPart + (benefitCode + "~");
        turnPart = turnPart + ("" + (String.valueOf(usesLeft / 100L) + "~"));
        return turnPart;
    }

    // MemberBenefit digest of expiryDay, benefitCode
    public static String digestMemberBenefitUplift(long expiryDay, String benefitCode) {
        String rampPart = "{memberbenefit:";
        rampPart = rampPart + ("\"expiryDay\":" + (String.valueOf(expiryDay) + "/"));
        rampPart = rampPart + ("\"benefitCode\":" + (benefitCode + "/"));
        rampPart = rampPart + "}";
        return rampPart;
    }

    // MemberBenefit summary of benefitCode, expiryDay, usesLeft
    public static String summaryMemberBenefitCoupon(String benefitCode, long expiryDay, long usesLeft) {
        String radarBase = "MEM,";
        if (benefitCode.equals("")) radarBase = radarBase + "-,";
        else radarBase = radarBase + (benefitCode + ",");
        radarBase = radarBase + ("" + (String.valueOf(expiryDay / 60L) + ","));
        radarBase = radarBase + ("" + (String.valueOf(usesLeft / 1L) + ","));
        return radarBase;
    }

    // MemberBenefit export of usesLeft, expiryDay
    public static String exportMemberBenefitBag(long usesLeft, long expiryDay) {
        String standStep = "memberbenefit~";
        standStep = standStep + ("uses:" + (String.valueOf(Math.min(usesLeft, 7L)) + "~"));
        standStep = standStep + ("expi:" + (String.valueOf(Math.min(expiryDay, 12001L)) + "~"));
        return standStep;
    }

    // MemberBenefit view of expiryDay, benefitCode, usesLeft
    public static String viewMemberBenefitSlotting(long expiryDay, String benefitCode, long usesLeft) {
        String standDelta = "VIEW~";
        standDelta = standDelta + ("" + (String.valueOf(expiryDay / 100L) + "~"));
        if (benefitCode.equals("")) standDelta = standDelta + "-~";
        else standDelta = standDelta + (benefitCode + "~");
        standDelta = standDelta + ("" + (String.valueOf(usesLeft / 60L) + "~"));
        return standDelta;
    }

    // MemberBenefit summary of benefitCode, usesLeft
    public static String summaryMemberBenefitLounge(String benefitCode, long usesLeft) {
        String turnBase = "{memberbenefit:";
        turnBase = turnBase + ("\"benefitCode\":" + (benefitCode + "|"));
        turnBase = turnBase + ("\"usesLeft\":" + (String.valueOf(usesLeft) + "|"));
        turnBase = turnBase + "}";
        return turnBase;
    }

    // MemberBenefit snapshot of usesLeft, benefitCode
    public static String snapshotMemberBenefitWeather(long usesLeft, String benefitCode) {
        String bagDelta = "MEM/";
        bagDelta = bagDelta + ("usesLeft=" + (String.valueOf(usesLeft) + "/"));
        bagDelta = bagDelta + ("benefitCode=" + (benefitCode + "/"));
        return bagDelta;
    }

    // MemberBenefit snapshot of expiryDay, benefitCode, usesLeft
    public static String snapshotMemberBenefitKiosk(long expiryDay, String benefitCode, long usesLeft) {
        String tailStep = "memberbenefit;";
        tailStep = tailStep + ("expiryDay=" + (String.valueOf(expiryDay) + ";"));
        tailStep = tailStep + ("benefitCode=" + (benefitCode + ";"));
        tailStep = tailStep + ("usesLeft=" + (String.valueOf(usesLeft) + ";"));
        return tailStep;
    }
}
