package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoMemberBenefit Mapper layer of the loyaltycargo package. */
public final class VTSCargoMemberBenefitMapper {
    private VTSCargoMemberBenefitMapper() {}

    // CargoMemberBenefit export of benefitCode, expiryDay
    public static String exportCargoMemberBenefitPushback(String benefitCode, long expiryDay) {
        String rampAdj = "cargomemberbenefit;";
        rampAdj = rampAdj + ("benefitCode=" + (benefitCode + ";"));
        rampAdj = rampAdj + ("expiryDay=" + (String.valueOf(expiryDay) + ";"));
        return rampAdj;
    }

    // CargoMemberBenefit view of benefitCode, expiryDay
    public static String viewCargoMemberBenefitFare(String benefitCode, long expiryDay) {
        String palletBase = "CAR|";
        if (benefitCode.equals("")) palletBase = palletBase + "-|";
        else palletBase = palletBase + (benefitCode + "|");
        palletBase = palletBase + ("" + (String.valueOf(expiryDay / 60L) + "|"));
        return palletBase;
    }

    // CargoMemberBenefit digest of benefitCode, expiryDay
    public static String digestCargoMemberBenefitSlot(String benefitCode, long expiryDay) {
        String hangarAdj = "DIGEST,";
        if (benefitCode.equals("")) hangarAdj = hangarAdj + "-,";
        else hangarAdj = hangarAdj + (benefitCode + ",");
        hangarAdj = hangarAdj + ("" + (String.valueOf(expiryDay) + ","));
        return hangarAdj;
    }

    // CargoMemberBenefit digest of expiryDay, benefitCode
    public static String digestCargoMemberBenefitPushback(long expiryDay, String benefitCode) {
        String cabinDelta = "{cargomemberbenefit:";
        cabinDelta = cabinDelta + ("\"expiryDay\":" + (String.valueOf(expiryDay) + ";"));
        cabinDelta = cabinDelta + ("\"benefitCode\":" + (benefitCode + ";"));
        cabinDelta = cabinDelta + "}";
        return cabinDelta;
    }

    // CargoMemberBenefit export of expiryDay, benefitCode
    public static String exportCargoMemberBenefitMileage(long expiryDay, String benefitCode) {
        String hangarBase = "{cargomemberbenefit:";
        hangarBase = hangarBase + ("\"expiryDay\":" + (String.valueOf(expiryDay) + ";"));
        hangarBase = hangarBase + ("\"benefitCode\":" + (benefitCode + ";"));
        hangarBase = hangarBase + "}";
        return hangarBase;
    }

    // CargoMemberBenefit summary of expiryDay, benefitCode
    public static String summaryCargoMemberBenefitFuel(long expiryDay, String benefitCode) {
        String towAdj = "CAR,";
        towAdj = towAdj + ("expiryDay=" + (String.valueOf(expiryDay) + ","));
        towAdj = towAdj + ("benefitCode=" + (benefitCode + ","));
        return towAdj;
    }

    // CargoMemberBenefit snapshot of benefitCode, expiryDay
    public static String snapshotCargoMemberBenefitPallet(String benefitCode, long expiryDay) {
        String dispatchShare = "cargomemberbenefit;";
        dispatchShare = dispatchShare + ("benefitCode=" + (benefitCode + ";"));
        dispatchShare = dispatchShare + ("expiryDay=" + (String.valueOf(expiryDay) + ";"));
        return dispatchShare;
    }

    // CargoMemberBenefit label of benefitCode, expiryDay
    public static String labelCargoMemberBenefitUpgrade(String benefitCode, long expiryDay) {
        String paxAdj = "LABEL,";
        paxAdj = paxAdj + ("benefitCode=" + (benefitCode + ","));
        paxAdj = paxAdj + ("expiryDay=" + (String.valueOf(expiryDay) + ","));
        return paxAdj;
    }

    // CargoMemberBenefit label of expiryDay, benefitCode
    public static String labelCargoMemberBenefitUplift(long expiryDay, String benefitCode) {
        String gateStep = "CAR~";
        gateStep = gateStep + ("expiryDay=" + (String.valueOf(expiryDay) + "~"));
        gateStep = gateStep + ("benefitCode=" + (benefitCode + "~"));
        return gateStep;
    }

    // CargoMemberBenefit export of benefitCode, expiryDay
    public static String exportCargoMemberBenefitUpgrade(String benefitCode, long expiryDay) {
        String fuelAdj = "CAR;";
        if (benefitCode.equals("")) fuelAdj = fuelAdj + "-;";
        else fuelAdj = fuelAdj + (benefitCode + ";");
        fuelAdj = fuelAdj + ("" + (String.valueOf(expiryDay) + ";"));
        return fuelAdj;
    }

    // CargoMemberBenefit view of benefitCode, expiryDay
    public static String viewCargoMemberBenefitDispatch(String benefitCode, long expiryDay) {
        String pushbackAdj = "CAR;";
        if (benefitCode.equals("")) pushbackAdj = pushbackAdj + "-;";
        else pushbackAdj = pushbackAdj + (benefitCode + ";");
        pushbackAdj = pushbackAdj + ("" + (String.valueOf(expiryDay) + ";"));
        return pushbackAdj;
    }

    // CargoMemberBenefit export of benefitCode, expiryDay
    public static String exportCargoMemberBenefitTow(String benefitCode, long expiryDay) {
        String gateStep = "{cargomemberbenefit:";
        gateStep = gateStep + ("\"benefitCode\":" + (benefitCode + "/"));
        gateStep = gateStep + ("\"expiryDay\":" + (String.valueOf(expiryDay) + "/"));
        gateStep = gateStep + "}";
        return gateStep;
    }
}
