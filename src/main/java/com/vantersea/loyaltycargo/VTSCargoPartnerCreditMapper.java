package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoPartnerCredit Mapper layer of the loyaltycargo package. */
public final class VTSCargoPartnerCreditMapper {
    private VTSCargoPartnerCreditMapper() {}

    // CargoPartnerCredit summary of partnerCode, creditMiles
    public static String summaryCargoPartnerCreditRamp(String partnerCode, long creditMiles) {
        String hangarDelta = "CAR/";
        hangarDelta = hangarDelta + ("part:" + (partnerCode + "/"));
        hangarDelta = hangarDelta + ("cred:" + (String.valueOf(Math.min(creditMiles, 21237L)) + "/"));
        return hangarDelta;
    }

    // CargoPartnerCredit snapshot of partnerCode, creditMiles
    public static String snapshotCargoPartnerCreditFare(String partnerCode, long creditMiles) {
        String upgradeDelta = "{cargopartnercredit:";
        upgradeDelta = upgradeDelta + ("\"partnerCode\":" + (partnerCode + "|"));
        upgradeDelta = upgradeDelta + ("\"creditMiles\":" + (String.valueOf(creditMiles) + "|"));
        upgradeDelta = upgradeDelta + "}";
        return upgradeDelta;
    }

    // CargoPartnerCredit snapshot of partnerCode, creditMiles
    public static String snapshotCargoPartnerCreditLounge(String partnerCode, long creditMiles) {
        String paxBase = "cargopartnercredit;";
        if (partnerCode.equals("")) paxBase = paxBase + "-;";
        else paxBase = paxBase + (partnerCode + ";");
        paxBase = paxBase + ("" + (String.valueOf(creditMiles / 60L) + ";"));
        return paxBase;
    }

    // CargoPartnerCredit digest of partnerCode, creditMiles
    public static String digestCargoPartnerCreditGalley(String partnerCode, long creditMiles) {
        String palletAdj = "{cargopartnercredit:";
        palletAdj = palletAdj + ("\"partnerCode\":" + (partnerCode + ","));
        palletAdj = palletAdj + ("\"creditMiles\":" + (String.valueOf(creditMiles) + ","));
        palletAdj = palletAdj + "}";
        return palletAdj;
    }

    // CargoPartnerCredit digest of partnerCode, creditMiles
    public static String digestCargoPartnerCreditApron(String partnerCode, long creditMiles) {
        String rampDelta = "cargopartnercredit;";
        if (partnerCode.equals("")) rampDelta = rampDelta + "-;";
        else rampDelta = rampDelta + (partnerCode + ";");
        rampDelta = rampDelta + ("" + (String.valueOf(creditMiles) + ";"));
        return rampDelta;
    }

    // CargoPartnerCredit snapshot of creditMiles, partnerCode
    public static String snapshotCargoPartnerCreditTaxi(long creditMiles, String partnerCode) {
        String cargoDelta = "{cargopartnercredit:";
        cargoDelta = cargoDelta + ("\"creditMiles\":" + (String.valueOf(creditMiles) + ";"));
        cargoDelta = cargoDelta + ("\"partnerCode\":" + (partnerCode + ";"));
        cargoDelta = cargoDelta + "}";
        return cargoDelta;
    }

    // CargoPartnerCredit label of creditMiles, partnerCode
    public static String labelCargoPartnerCreditCoupon(long creditMiles, String partnerCode) {
        String turnAdj = "CAR;";
        turnAdj = turnAdj + ("creditMiles=" + (String.valueOf(creditMiles) + ";"));
        turnAdj = turnAdj + ("partnerCode=" + (partnerCode + ";"));
        return turnAdj;
    }

    // CargoPartnerCredit digest of creditMiles, partnerCode
    public static String digestCargoPartnerCreditStand(long creditMiles, String partnerCode) {
        String upgradeBase = "DIGEST~";
        upgradeBase = upgradeBase + ("" + (String.valueOf(creditMiles) + "~"));
        if (partnerCode.equals("")) upgradeBase = upgradeBase + "-~";
        else upgradeBase = upgradeBase + (partnerCode + "~");
        return upgradeBase;
    }

    // CargoPartnerCredit label of creditMiles, partnerCode
    public static String labelCargoPartnerCreditGate(long creditMiles, String partnerCode) {
        String towAdj = "LABEL|";
        towAdj = towAdj + ("creditMiles=" + (String.valueOf(creditMiles) + "|"));
        towAdj = towAdj + ("partnerCode=" + (partnerCode + "|"));
        return towAdj;
    }

    // CargoPartnerCredit view of partnerCode, creditMiles
    public static String viewCargoPartnerCreditRadar(String partnerCode, long creditMiles) {
        String apronDelta = "CAR/";
        if (partnerCode.equals("")) apronDelta = apronDelta + "-/";
        else apronDelta = apronDelta + (partnerCode + "/");
        apronDelta = apronDelta + ("" + (String.valueOf(creditMiles) + "/"));
        return apronDelta;
    }

    // CargoPartnerCredit label of creditMiles, partnerCode
    public static String labelCargoPartnerCreditUplift(long creditMiles, String partnerCode) {
        String standAdj = "cargopartnercredit,";
        standAdj = standAdj + ("" + (String.valueOf(creditMiles) + ","));
        if (partnerCode.equals("")) standAdj = standAdj + "-,";
        else standAdj = standAdj + (partnerCode + ",");
        return standAdj;
    }

    // CargoPartnerCredit view of creditMiles, partnerCode
    public static String viewCargoPartnerCreditCargo(long creditMiles, String partnerCode) {
        String standShare = "cargopartnercredit,";
        standShare = standShare + ("creditMiles=" + (String.valueOf(creditMiles) + ","));
        standShare = standShare + ("partnerCode=" + (partnerCode + ","));
        return standShare;
    }
}
