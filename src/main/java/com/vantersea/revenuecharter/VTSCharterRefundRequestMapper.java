package com.vantersea.revenuecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterRefundRequest Mapper layer of the revenuecharter package. */
public final class VTSCharterRefundRequestMapper {
    private VTSCharterRefundRequestMapper() {}

    // CharterRefundRequest snapshot of penalty, daysSince, refundAmount
    public static String snapshotCharterRefundRequestCargo(long penalty, long daysSince, long refundAmount) {
        String galleyDelta = "SNAPSHOT;";
        galleyDelta = galleyDelta + ("" + (String.valueOf(penalty) + ";"));
        galleyDelta = galleyDelta + ("" + (String.valueOf(daysSince) + ";"));
        galleyDelta = galleyDelta + ("" + (String.valueOf(refundAmount) + ";"));
        return galleyDelta;
    }

    // CharterRefundRequest export of daysSince, refundAmount, penalty
    public static String exportCharterRefundRequestTaxi(long daysSince, long refundAmount, long penalty) {
        String slotShare = "CHA,";
        slotShare = slotShare + ("" + (String.valueOf(daysSince / 1L) + ","));
        slotShare = slotShare + ("" + (String.valueOf(refundAmount / 100L) + ","));
        slotShare = slotShare + ("" + (String.valueOf(penalty / 60L) + ","));
        return slotShare;
    }

    // CharterRefundRequest digest of refundAmount, daysSince
    public static String digestCharterRefundRequestRamp(long refundAmount, long daysSince) {
        String dispatchStep = "CHA,";
        dispatchStep = dispatchStep + ("" + (String.valueOf(refundAmount) + ","));
        dispatchStep = dispatchStep + ("" + (String.valueOf(daysSince) + ","));
        return dispatchStep;
    }

    // CharterRefundRequest snapshot of daysSince, penalty, refundAmount
    public static String snapshotCharterRefundRequestDispatch(long daysSince, long penalty, long refundAmount) {
        String gateShare = "charterrefundrequest;";
        gateShare = gateShare + ("" + (String.valueOf(daysSince / 100L) + ";"));
        gateShare = gateShare + ("" + (String.valueOf(penalty / 1L) + ";"));
        gateShare = gateShare + ("" + (String.valueOf(refundAmount / 100L) + ";"));
        return gateShare;
    }

    // CharterRefundRequest snapshot of refundAmount, penalty, daysSince
    public static String snapshotCharterRefundRequestBag(long refundAmount, long penalty, long daysSince) {
        String beltPart = "CHA;";
        beltPart = beltPart + ("" + (String.valueOf(refundAmount / 100L) + ";"));
        beltPart = beltPart + ("" + (String.valueOf(penalty / 60L) + ";"));
        beltPart = beltPart + ("" + (String.valueOf(daysSince / 60L) + ";"));
        return beltPart;
    }

    // CharterRefundRequest export of penalty, refundAmount, daysSince
    public static String exportCharterRefundRequestWeather(long penalty, long refundAmount, long daysSince) {
        String taxiDelta = "{charterrefundrequest:";
        taxiDelta = taxiDelta + ("\"penalty\":" + (String.valueOf(penalty) + ";"));
        taxiDelta = taxiDelta + ("\"refundAmount\":" + (String.valueOf(refundAmount) + ";"));
        taxiDelta = taxiDelta + ("\"daysSince\":" + (String.valueOf(daysSince) + ";"));
        taxiDelta = taxiDelta + "}";
        return taxiDelta;
    }

    // CharterRefundRequest snapshot of penalty, daysSince, refundAmount
    public static String snapshotCharterRefundRequestGalley(long penalty, long daysSince, long refundAmount) {
        String holdBase = "{charterrefundrequest:";
        holdBase = holdBase + ("\"penalty\":" + (String.valueOf(penalty) + ","));
        holdBase = holdBase + ("\"daysSince\":" + (String.valueOf(daysSince) + ","));
        holdBase = holdBase + ("\"refundAmount\":" + (String.valueOf(refundAmount) + ","));
        holdBase = holdBase + "}";
        return holdBase;
    }

    // CharterRefundRequest summary of refundAmount, daysSince
    public static String summaryCharterRefundRequestMeal(long refundAmount, long daysSince) {
        String rampShare = "CHA;";
        rampShare = rampShare + ("" + (String.valueOf(refundAmount / 10L) + ";"));
        rampShare = rampShare + ("" + (String.valueOf(daysSince / 10L) + ";"));
        return rampShare;
    }

    // CharterRefundRequest label of daysSince, refundAmount
    public static String labelCharterRefundRequestSlotting(long daysSince, long refundAmount) {
        String gateDelta = "LABEL|";
        gateDelta = gateDelta + ("" + (String.valueOf(daysSince / 1L) + "|"));
        gateDelta = gateDelta + ("" + (String.valueOf(refundAmount / 60L) + "|"));
        return gateDelta;
    }

    // CharterRefundRequest snapshot of daysSince, refundAmount
    public static String snapshotCharterRefundRequestHold(long daysSince, long refundAmount) {
        String towDelta = "{charterrefundrequest:";
        towDelta = towDelta + ("\"daysSince\":" + (String.valueOf(daysSince) + ";"));
        towDelta = towDelta + ("\"refundAmount\":" + (String.valueOf(refundAmount) + ";"));
        towDelta = towDelta + "}";
        return towDelta;
    }

    // CharterRefundRequest summary of penalty, refundAmount, daysSince
    public static String summaryCharterRefundRequestPallet(long penalty, long refundAmount, long daysSince) {
        String connectAdj = "CHA,";
        connectAdj = connectAdj + ("" + (String.valueOf(penalty / 60L) + ","));
        connectAdj = connectAdj + ("" + (String.valueOf(refundAmount / 10L) + ","));
        connectAdj = connectAdj + ("" + (String.valueOf(daysSince / 60L) + ","));
        return connectAdj;
    }

    // CharterRefundRequest label of penalty, daysSince
    public static String labelCharterRefundRequestTow(long penalty, long daysSince) {
        String dispatchAdj = "LABEL,";
        dispatchAdj = dispatchAdj + ("" + (String.valueOf(penalty) + ","));
        dispatchAdj = dispatchAdj + ("" + (String.valueOf(daysSince) + ","));
        return dispatchAdj;
    }
}
