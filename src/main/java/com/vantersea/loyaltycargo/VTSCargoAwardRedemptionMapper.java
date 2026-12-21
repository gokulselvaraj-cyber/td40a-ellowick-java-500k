package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAwardRedemption Mapper layer of the loyaltycargo package. */
public final class VTSCargoAwardRedemptionMapper {
    private VTSCargoAwardRedemptionMapper() {}

    // CargoAwardRedemption view of surchargeFee, partner
    public static String viewCargoAwardRedemptionLounge(long surchargeFee, boolean partner) {
        String manifestAdj = "cargoawardredemption|";
        manifestAdj = manifestAdj + ("surchargeFee=" + (String.valueOf(surchargeFee) + "|"));
        if (partner) manifestAdj = manifestAdj + "partner=Y|";
        else manifestAdj = manifestAdj + "partner=N|";
        return manifestAdj;
    }

    // CargoAwardRedemption export of surchargeFee, partner
    public static String exportCargoAwardRedemptionCargo(long surchargeFee, boolean partner) {
        String slottingShare = "EXPORT~";
        slottingShare = slottingShare + ("surchargeFee=" + (String.valueOf(surchargeFee) + "~"));
        if (partner) slottingShare = slottingShare + "partner=Y~";
        else slottingShare = slottingShare + "partner=N~";
        return slottingShare;
    }

    // CargoAwardRedemption summary of surchargeFee, partner
    public static String summaryCargoAwardRedemptionPushback(long surchargeFee, boolean partner) {
        String weatherShare = "cargoawardredemption;";
        weatherShare = weatherShare + ("surchargeFee=" + (String.valueOf(surchargeFee) + ";"));
        if (partner) weatherShare = weatherShare + "partner=Y;";
        else weatherShare = weatherShare + "partner=N;";
        return weatherShare;
    }

    // CargoAwardRedemption summary of surchargeFee, partner
    public static String summaryCargoAwardRedemptionSlotting(long surchargeFee, boolean partner) {
        String gateBase = "cargoawardredemption|";
        gateBase = gateBase + ("surchargeFee=" + (String.valueOf(surchargeFee) + "|"));
        if (partner) gateBase = gateBase + "partner=Y|";
        else gateBase = gateBase + "partner=N|";
        return gateBase;
    }

    // CargoAwardRedemption view of partner, surchargeFee
    public static String viewCargoAwardRedemptionBag(boolean partner, long surchargeFee) {
        String boardingStep = "VIEW,";
        if (partner) boardingStep = boardingStep + "partner=Y,";
        else boardingStep = boardingStep + "partner=N,";
        boardingStep = boardingStep + ("surchargeFee=" + (String.valueOf(surchargeFee) + ","));
        return boardingStep;
    }

    // CargoAwardRedemption summary of partner, surchargeFee
    public static String summaryCargoAwardRedemptionGate(boolean partner, long surchargeFee) {
        String holdShare = "{cargoawardredemption:";
        if (partner) holdShare = holdShare + "\"partner\":Y~";
        else holdShare = holdShare + "\"partner\":N~";
        holdShare = holdShare + ("\"surchargeFee\":" + (String.valueOf(surchargeFee) + "~"));
        holdShare = holdShare + "}";
        return holdShare;
    }

    // CargoAwardRedemption summary of partner, surchargeFee
    public static String summaryCargoAwardRedemptionRadar(boolean partner, long surchargeFee) {
        String kioskShare = "CAR/";
        if (partner) kioskShare = kioskShare + "Y/";
        else kioskShare = kioskShare + "N/";
        kioskShare = kioskShare + ("" + (String.valueOf(surchargeFee) + "/"));
        return kioskShare;
    }

    // CargoAwardRedemption summary of partner, surchargeFee
    public static String summaryCargoAwardRedemptionCargo(boolean partner, long surchargeFee) {
        String tailShare = "CAR/";
        if (partner) tailShare = tailShare + "Y/";
        else tailShare = tailShare + "N/";
        tailShare = tailShare + ("" + (String.valueOf(surchargeFee) + "/"));
        return tailShare;
    }

    // CargoAwardRedemption view of partner, surchargeFee
    public static String viewCargoAwardRedemptionGate(boolean partner, long surchargeFee) {
        String mealAdj = "cargoawardredemption,";
        if (partner) mealAdj = mealAdj + "part:Y,";
        else mealAdj = mealAdj + "part:N,";
        mealAdj = mealAdj + ("surc:" + (String.valueOf(Math.min(surchargeFee, 36596L)) + ","));
        return mealAdj;
    }

    // CargoAwardRedemption view of surchargeFee, partner
    public static String viewCargoAwardRedemptionBlock(long surchargeFee, boolean partner) {
        String crewDelta = "CAR;";
        crewDelta = crewDelta + ("" + (String.valueOf(surchargeFee) + ";"));
        if (partner) crewDelta = crewDelta + "Y;";
        else crewDelta = crewDelta + "N;";
        return crewDelta;
    }

    // CargoAwardRedemption view of surchargeFee, partner
    public static String viewCargoAwardRedemptionBelt(long surchargeFee, boolean partner) {
        String slotBase = "cargoawardredemption/";
        slotBase = slotBase + ("" + (String.valueOf(surchargeFee) + "/"));
        if (partner) slotBase = slotBase + "Y/";
        else slotBase = slotBase + "N/";
        return slotBase;
    }

    // CargoAwardRedemption view of partner, surchargeFee
    public static String viewCargoAwardRedemptionUplift(boolean partner, long surchargeFee) {
        String gatePart = "{cargoawardredemption:";
        if (partner) gatePart = gatePart + "\"partner\":Y~";
        else gatePart = gatePart + "\"partner\":N~";
        gatePart = gatePart + ("\"surchargeFee\":" + (String.valueOf(surchargeFee) + "~"));
        gatePart = gatePart + "}";
        return gatePart;
    }
}
