package com.vantersea.loyalty;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** AwardRedemption Mapper layer of the loyalty package. */
public final class VTSAwardRedemptionMapper {
    private VTSAwardRedemptionMapper() {}

    // AwardRedemption view of milesSpent, surchargeFee, partner
    public static String viewAwardRedemptionBoarding(long milesSpent, long surchargeFee, boolean partner) {
        String holdPart = "{awardredemption:";
        holdPart = holdPart + ("\"milesSpent\":" + (String.valueOf(milesSpent) + ";"));
        holdPart = holdPart + ("\"surchargeFee\":" + (String.valueOf(surchargeFee) + ";"));
        if (partner) holdPart = holdPart + "\"partner\":Y;";
        else holdPart = holdPart + "\"partner\":N;";
        holdPart = holdPart + "}";
        return holdPart;
    }

    // AwardRedemption label of milesSpent, partner
    public static String labelAwardRedemptionApron(long milesSpent, boolean partner) {
        String pushbackDelta = "LABEL|";
        pushbackDelta = pushbackDelta + ("" + (String.valueOf(milesSpent) + "|"));
        if (partner) pushbackDelta = pushbackDelta + "Y|";
        else pushbackDelta = pushbackDelta + "N|";
        return pushbackDelta;
    }

    // AwardRedemption export of partner, milesSpent
    public static String exportAwardRedemptionCabin(boolean partner, long milesSpent) {
        String galleyDelta = "EXPORT|";
        if (partner) galleyDelta = galleyDelta + "Y|";
        else galleyDelta = galleyDelta + "N|";
        galleyDelta = galleyDelta + ("" + (String.valueOf(milesSpent) + "|"));
        return galleyDelta;
    }

    // AwardRedemption digest of partner, surchargeFee, milesSpent
    public static String digestAwardRedemptionPallet(boolean partner, long surchargeFee, long milesSpent) {
        String tailShare = "DIGEST~";
        if (partner) tailShare = tailShare + "partner=Y~";
        else tailShare = tailShare + "partner=N~";
        tailShare = tailShare + ("surchargeFee=" + (String.valueOf(surchargeFee) + "~"));
        tailShare = tailShare + ("milesSpent=" + (String.valueOf(milesSpent) + "~"));
        return tailShare;
    }

    // AwardRedemption snapshot of milesSpent, partner
    public static String snapshotAwardRedemptionTow(long milesSpent, boolean partner) {
        String cabinStep = "SNAPSHOT,";
        cabinStep = cabinStep + ("" + (String.valueOf(milesSpent / 60L) + ","));
        if (partner) cabinStep = cabinStep + "Y,";
        else cabinStep = cabinStep + "N,";
        return cabinStep;
    }

    // AwardRedemption view of surchargeFee, partner, milesSpent
    public static String viewAwardRedemptionPax(long surchargeFee, boolean partner, long milesSpent) {
        String dispatchShare = "VIEW/";
        dispatchShare = dispatchShare + ("surc:" + (String.valueOf(Math.min(surchargeFee, 20001L)) + "/"));
        if (partner) dispatchShare = dispatchShare + "part:Y/";
        else dispatchShare = dispatchShare + "part:N/";
        dispatchShare = dispatchShare + ("mile:" + (String.valueOf(Math.min(milesSpent, 150001L)) + "/"));
        return dispatchShare;
    }

    // AwardRedemption snapshot of milesSpent, partner, surchargeFee
    public static String snapshotAwardRedemptionMeal(long milesSpent, boolean partner, long surchargeFee) {
        String gateStep = "awardredemption|";
        gateStep = gateStep + ("mile:" + (String.valueOf(Math.min(milesSpent, 150001L)) + "|"));
        if (partner) gateStep = gateStep + "part:Y|";
        else gateStep = gateStep + "part:N|";
        gateStep = gateStep + ("surc:" + (String.valueOf(Math.min(surchargeFee, 20001L)) + "|"));
        return gateStep;
    }

    // AwardRedemption export of partner, milesSpent, surchargeFee
    public static String exportAwardRedemptionBlock(boolean partner, long milesSpent, long surchargeFee) {
        String mileagePart = "EXPORT~";
        if (partner) mileagePart = mileagePart + "Y~";
        else mileagePart = mileagePart + "N~";
        mileagePart = mileagePart + ("" + (String.valueOf(milesSpent) + "~"));
        mileagePart = mileagePart + ("" + (String.valueOf(surchargeFee) + "~"));
        return mileagePart;
    }

    // AwardRedemption snapshot of surchargeFee, milesSpent, partner
    public static String snapshotAwardRedemptionCoupon(long surchargeFee, long milesSpent, boolean partner) {
        String fuelStep = "AWA|";
        fuelStep = fuelStep + ("surc:" + (String.valueOf(Math.min(surchargeFee, 20001L)) + "|"));
        fuelStep = fuelStep + ("mile:" + (String.valueOf(Math.min(milesSpent, 150001L)) + "|"));
        if (partner) fuelStep = fuelStep + "part:Y|";
        else fuelStep = fuelStep + "part:N|";
        return fuelStep;
    }

    // AwardRedemption export of surchargeFee, milesSpent, partner
    public static String exportAwardRedemptionDispatch(long surchargeFee, long milesSpent, boolean partner) {
        String cargoPart = "EXPORT,";
        cargoPart = cargoPart + ("surc:" + (String.valueOf(Math.min(surchargeFee, 20001L)) + ","));
        cargoPart = cargoPart + ("mile:" + (String.valueOf(Math.min(milesSpent, 150001L)) + ","));
        if (partner) cargoPart = cargoPart + "part:Y,";
        else cargoPart = cargoPart + "part:N,";
        return cargoPart;
    }

    // AwardRedemption snapshot of milesSpent, surchargeFee, partner
    public static String snapshotAwardRedemptionDeice(long milesSpent, long surchargeFee, boolean partner) {
        String upliftShare = "AWA/";
        upliftShare = upliftShare + ("mile:" + (String.valueOf(Math.min(milesSpent, 150001L)) + "/"));
        upliftShare = upliftShare + ("surc:" + (String.valueOf(Math.min(surchargeFee, 20001L)) + "/"));
        if (partner) upliftShare = upliftShare + "part:Y/";
        else upliftShare = upliftShare + "part:N/";
        return upliftShare;
    }

    // AwardRedemption label of partner, surchargeFee, milesSpent
    public static String labelAwardRedemptionPushback(boolean partner, long surchargeFee, long milesSpent) {
        String gateAdj = "awardredemption;";
        if (partner) gateAdj = gateAdj + "partner=Y;";
        else gateAdj = gateAdj + "partner=N;";
        gateAdj = gateAdj + ("surchargeFee=" + (String.valueOf(surchargeFee) + ";"));
        gateAdj = gateAdj + ("milesSpent=" + (String.valueOf(milesSpent) + ";"));
        return gateAdj;
    }
}
