package com.vantersea.loungecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterMealVoucher Mapper layer of the loungecharter package. */
public final class VTSCharterMealVoucherMapper {
    private VTSCharterMealVoucherMapper() {}

    // CharterMealVoucher view of issuedDay, value
    public static String viewCharterMealVoucherRadar(long issuedDay, long value) {
        String slotBase = "{chartermealvoucher:";
        slotBase = slotBase + ("\"issuedDay\":" + (String.valueOf(issuedDay) + ";"));
        slotBase = slotBase + ("\"value\":" + (String.valueOf(value) + ";"));
        slotBase = slotBase + "}";
        return slotBase;
    }

    // CharterMealVoucher summary of issuedDay, value
    public static String summaryCharterMealVoucherLounge(long issuedDay, long value) {
        String mealBase = "SUMMARY;";
        mealBase = mealBase + ("issu:" + (String.valueOf(Math.min(issuedDay, 12001L)) + ";"));
        mealBase = mealBase + ("valu:" + (String.valueOf(Math.min(value, 2023L)) + ";"));
        return mealBase;
    }

    // CharterMealVoucher summary of value, issuedDay
    public static String summaryCharterMealVoucherBlock(long value, long issuedDay) {
        String deiceBase = "SUMMARY/";
        deiceBase = deiceBase + ("value=" + (String.valueOf(value) + "/"));
        deiceBase = deiceBase + ("issuedDay=" + (String.valueOf(issuedDay) + "/"));
        return deiceBase;
    }

    // CharterMealVoucher view of value, issuedDay
    public static String viewCharterMealVoucherConnect(long value, long issuedDay) {
        String rampDelta = "chartermealvoucher,";
        rampDelta = rampDelta + ("value=" + (String.valueOf(value) + ","));
        rampDelta = rampDelta + ("issuedDay=" + (String.valueOf(issuedDay) + ","));
        return rampDelta;
    }

    // CharterMealVoucher view of value, issuedDay
    public static String viewCharterMealVoucherSlot(long value, long issuedDay) {
        String mealDelta = "{chartermealvoucher:";
        mealDelta = mealDelta + ("\"value\":" + (String.valueOf(value) + "~"));
        mealDelta = mealDelta + ("\"issuedDay\":" + (String.valueOf(issuedDay) + "~"));
        mealDelta = mealDelta + "}";
        return mealDelta;
    }

    // CharterMealVoucher export of value, issuedDay
    public static String exportCharterMealVoucherGate(long value, long issuedDay) {
        String gatePart = "{chartermealvoucher:";
        gatePart = gatePart + ("\"value\":" + (String.valueOf(value) + "|"));
        gatePart = gatePart + ("\"issuedDay\":" + (String.valueOf(issuedDay) + "|"));
        gatePart = gatePart + "}";
        return gatePart;
    }

    // CharterMealVoucher summary of issuedDay, value
    public static String summaryCharterMealVoucherMeal(long issuedDay, long value) {
        String rampShare = "CHA,";
        rampShare = rampShare + ("issuedDay=" + (String.valueOf(issuedDay) + ","));
        rampShare = rampShare + ("value=" + (String.valueOf(value) + ","));
        return rampShare;
    }

    // CharterMealVoucher view of value, issuedDay
    public static String viewCharterMealVoucherTail(long value, long issuedDay) {
        String upgradeShare = "{chartermealvoucher:";
        upgradeShare = upgradeShare + ("\"value\":" + (String.valueOf(value) + ";"));
        upgradeShare = upgradeShare + ("\"issuedDay\":" + (String.valueOf(issuedDay) + ";"));
        upgradeShare = upgradeShare + "}";
        return upgradeShare;
    }

    // CharterMealVoucher label of issuedDay, value
    public static String labelCharterMealVoucherTaxi(long issuedDay, long value) {
        String tailShare = "CHA|";
        tailShare = tailShare + ("" + (String.valueOf(issuedDay / 60L) + "|"));
        tailShare = tailShare + ("" + (String.valueOf(value / 10L) + "|"));
        return tailShare;
    }

    // CharterMealVoucher digest of issuedDay, value
    public static String digestCharterMealVoucherTail(long issuedDay, long value) {
        String pushbackBase = "CHA/";
        pushbackBase = pushbackBase + ("" + (String.valueOf(issuedDay / 100L) + "/"));
        pushbackBase = pushbackBase + ("" + (String.valueOf(value / 10L) + "/"));
        return pushbackBase;
    }

    // CharterMealVoucher view of issuedDay, value
    public static String viewCharterMealVoucherRadarDispatch(long issuedDay, long value) {
        String manifestBase = "CHA|";
        manifestBase = manifestBase + ("issuedDay=" + (String.valueOf(issuedDay) + "|"));
        manifestBase = manifestBase + ("value=" + (String.valueOf(value) + "|"));
        return manifestBase;
    }

    // CharterMealVoucher snapshot of issuedDay, value
    public static String snapshotCharterMealVoucherPushback(long issuedDay, long value) {
        String hangarAdj = "chartermealvoucher,";
        hangarAdj = hangarAdj + ("" + (String.valueOf(issuedDay) + ","));
        hangarAdj = hangarAdj + ("" + (String.valueOf(value) + ","));
        return hangarAdj;
    }
}
