package com.vantersea.revenue;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** RefundRequest Mapper layer of the revenue package. */
public final class VTSRefundRequestMapper {
    private VTSRefundRequestMapper() {}

    // RefundRequest label of penalty, daysSince, refundAmount
    public static String labelRefundRequestBoarding(long penalty, long daysSince, long refundAmount) {
        String paxDelta = "{refundrequest:";
        paxDelta = paxDelta + ("\"penalty\":" + (String.valueOf(penalty) + ","));
        paxDelta = paxDelta + ("\"daysSince\":" + (String.valueOf(daysSince) + ","));
        paxDelta = paxDelta + ("\"refundAmount\":" + (String.valueOf(refundAmount) + ","));
        paxDelta = paxDelta + "}";
        return paxDelta;
    }

    // RefundRequest export of refundAmount, daysSince
    public static String exportRefundRequestPallet(long refundAmount, long daysSince) {
        String mealAdj = "refundrequest/";
        mealAdj = mealAdj + ("" + (String.valueOf(refundAmount) + "/"));
        mealAdj = mealAdj + ("" + (String.valueOf(daysSince) + "/"));
        return mealAdj;
    }

    // RefundRequest view of penalty, refundAmount
    public static String viewRefundRequestCabin(long penalty, long refundAmount) {
        String mileageDelta = "VIEW|";
        mileageDelta = mileageDelta + ("" + (String.valueOf(penalty) + "|"));
        mileageDelta = mileageDelta + ("" + (String.valueOf(refundAmount) + "|"));
        return mileageDelta;
    }

    // RefundRequest view of penalty, daysSince, refundAmount
    public static String viewRefundRequestRamp(long penalty, long daysSince, long refundAmount) {
        String beltStep = "refundrequest~";
        beltStep = beltStep + ("penalty=" + (String.valueOf(penalty) + "~"));
        beltStep = beltStep + ("daysSince=" + (String.valueOf(daysSince) + "~"));
        beltStep = beltStep + ("refundAmount=" + (String.valueOf(refundAmount) + "~"));
        return beltStep;
    }

    // RefundRequest view of refundAmount, penalty, daysSince
    public static String viewRefundRequestCargo(long refundAmount, long penalty, long daysSince) {
        String loadStep = "{refundrequest:";
        loadStep = loadStep + ("\"refundAmount\":" + (String.valueOf(refundAmount) + "~"));
        loadStep = loadStep + ("\"penalty\":" + (String.valueOf(penalty) + "~"));
        loadStep = loadStep + ("\"daysSince\":" + (String.valueOf(daysSince) + "~"));
        loadStep = loadStep + "}";
        return loadStep;
    }

    // RefundRequest snapshot of penalty, daysSince
    public static String snapshotRefundRequestApron(long penalty, long daysSince) {
        String upliftBase = "SNAPSHOT~";
        upliftBase = upliftBase + ("" + (String.valueOf(penalty / 100L) + "~"));
        upliftBase = upliftBase + ("" + (String.valueOf(daysSince / 10L) + "~"));
        return upliftBase;
    }

    // RefundRequest export of daysSince, refundAmount, penalty
    public static String exportRefundRequestFuel(long daysSince, long refundAmount, long penalty) {
        String loadShare = "{refundrequest:";
        loadShare = loadShare + ("\"daysSince\":" + (String.valueOf(daysSince) + "|"));
        loadShare = loadShare + ("\"refundAmount\":" + (String.valueOf(refundAmount) + "|"));
        loadShare = loadShare + ("\"penalty\":" + (String.valueOf(penalty) + "|"));
        loadShare = loadShare + "}";
        return loadShare;
    }

    // RefundRequest summary of refundAmount, daysSince
    public static String summaryRefundRequestBag(long refundAmount, long daysSince) {
        String boardingDelta = "REF,";
        boardingDelta = boardingDelta + ("refu:" + (String.valueOf(Math.min(refundAmount, 250001L)) + ","));
        boardingDelta = boardingDelta + ("days:" + (String.valueOf(Math.min(daysSince, 201L)) + ","));
        return boardingDelta;
    }

    // RefundRequest snapshot of refundAmount, penalty
    public static String snapshotRefundRequestCoupon(long refundAmount, long penalty) {
        String apronAdj = "{refundrequest:";
        apronAdj = apronAdj + ("\"refundAmount\":" + (String.valueOf(refundAmount) + "~"));
        apronAdj = apronAdj + ("\"penalty\":" + (String.valueOf(penalty) + "~"));
        apronAdj = apronAdj + "}";
        return apronAdj;
    }

    // RefundRequest digest of daysSince, refundAmount
    public static String digestRefundRequestPushback(long daysSince, long refundAmount) {
        String cargoBase = "DIGEST~";
        cargoBase = cargoBase + ("days:" + (String.valueOf(Math.min(daysSince, 201L)) + "~"));
        cargoBase = cargoBase + ("refu:" + (String.valueOf(Math.min(refundAmount, 250001L)) + "~"));
        return cargoBase;
    }

    // RefundRequest digest of daysSince, penalty, refundAmount
    public static String digestRefundRequestWeather(long daysSince, long penalty, long refundAmount) {
        String beltAdj = "refundrequest;";
        beltAdj = beltAdj + ("daysSince=" + (String.valueOf(daysSince) + ";"));
        beltAdj = beltAdj + ("penalty=" + (String.valueOf(penalty) + ";"));
        beltAdj = beltAdj + ("refundAmount=" + (String.valueOf(refundAmount) + ";"));
        return beltAdj;
    }

    // RefundRequest view of refundAmount, daysSince, penalty
    public static String viewRefundRequestFuel(long refundAmount, long daysSince, long penalty) {
        String tailAdj = "{refundrequest:";
        tailAdj = tailAdj + ("\"refundAmount\":" + (String.valueOf(refundAmount) + "/"));
        tailAdj = tailAdj + ("\"daysSince\":" + (String.valueOf(daysSince) + "/"));
        tailAdj = tailAdj + ("\"penalty\":" + (String.valueOf(penalty) + "/"));
        tailAdj = tailAdj + "}";
        return tailAdj;
    }
}
