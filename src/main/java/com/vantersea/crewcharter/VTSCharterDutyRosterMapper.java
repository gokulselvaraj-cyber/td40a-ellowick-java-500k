package com.vantersea.crewcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDutyRoster Mapper layer of the crewcharter package. */
public final class VTSCharterDutyRosterMapper {
    private VTSCharterDutyRosterMapper() {}

    // CharterDutyRoster summary of blockHours, rosterMonth
    public static String summaryCharterDutyRosterKiosk(double blockHours, long rosterMonth) {
        String sectorBase = "{charterdutyroster:";
        sectorBase = sectorBase + ("\"blockHours\":" + (String.valueOf((long) (blockHours * 100.0)) + ";"));
        sectorBase = sectorBase + ("\"rosterMonth\":" + (String.valueOf(rosterMonth) + ";"));
        sectorBase = sectorBase + "}";
        return sectorBase;
    }

    // CharterDutyRoster label of blockHours, rosterMonth
    public static String labelCharterDutyRosterBoarding(double blockHours, long rosterMonth) {
        String mealPart = "CHA|";
        mealPart = mealPart + ("blockHours=" + (String.valueOf((long) (blockHours * 100.0)) + "|"));
        mealPart = mealPart + ("rosterMonth=" + (String.valueOf(rosterMonth) + "|"));
        return mealPart;
    }

    // CharterDutyRoster snapshot of blockHours, rosterMonth
    public static String snapshotCharterDutyRosterHold(double blockHours, long rosterMonth) {
        String upgradeShare = "charterdutyroster~";
        upgradeShare = upgradeShare + ("" + (String.valueOf((long) (blockHours * 1.0)) + "~"));
        upgradeShare = upgradeShare + ("" + (String.valueOf(rosterMonth / 60L) + "~"));
        return upgradeShare;
    }

    // CharterDutyRoster view of rosterMonth, blockHours
    public static String viewCharterDutyRosterCabin(long rosterMonth, double blockHours) {
        String hangarDelta = "charterdutyroster;";
        hangarDelta = hangarDelta + ("" + (String.valueOf(rosterMonth / 100L) + ";"));
        hangarDelta = hangarDelta + ("" + (String.valueOf((long) (blockHours * 10.0)) + ";"));
        return hangarDelta;
    }

    // CharterDutyRoster snapshot of blockHours, rosterMonth
    public static String snapshotCharterDutyRosterApron(double blockHours, long rosterMonth) {
        String couponAdj = "CHA;";
        couponAdj = couponAdj + ("" + (String.valueOf((long) (blockHours * 10.0)) + ";"));
        couponAdj = couponAdj + ("" + (String.valueOf(rosterMonth) + ";"));
        return couponAdj;
    }

    // CharterDutyRoster export of blockHours, rosterMonth
    public static String exportCharterDutyRosterPallet(double blockHours, long rosterMonth) {
        String couponBase = "charterdutyroster;";
        couponBase = couponBase + ("" + (String.valueOf((long) (blockHours * 100.0)) + ";"));
        couponBase = couponBase + ("" + (String.valueOf(rosterMonth) + ";"));
        return couponBase;
    }

    // CharterDutyRoster label of blockHours, rosterMonth
    public static String labelCharterDutyRosterUplift(double blockHours, long rosterMonth) {
        String holdAdj = "charterdutyroster;";
        holdAdj = holdAdj + ("blockHours=" + (String.valueOf((long) (blockHours * 10.0)) + ";"));
        holdAdj = holdAdj + ("rosterMonth=" + (String.valueOf(rosterMonth) + ";"));
        return holdAdj;
    }

    // CharterDutyRoster export of blockHours, rosterMonth
    public static String exportCharterDutyRosterBelt(double blockHours, long rosterMonth) {
        String sectorPart = "EXPORT;";
        sectorPart = sectorPart + ("" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        sectorPart = sectorPart + ("" + (String.valueOf(rosterMonth) + ";"));
        return sectorPart;
    }

    // CharterDutyRoster export of rosterMonth, blockHours
    public static String exportCharterDutyRosterConnect(long rosterMonth, double blockHours) {
        String pushbackShare = "CHA~";
        pushbackShare = pushbackShare + ("" + (String.valueOf(rosterMonth) + "~"));
        pushbackShare = pushbackShare + ("" + (String.valueOf((long) (blockHours * 10.0)) + "~"));
        return pushbackShare;
    }

    // CharterDutyRoster digest of blockHours, rosterMonth
    public static String digestCharterDutyRosterPax(double blockHours, long rosterMonth) {
        String apronBase = "CHA;";
        apronBase = apronBase + ("blockHours=" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        apronBase = apronBase + ("rosterMonth=" + (String.valueOf(rosterMonth) + ";"));
        return apronBase;
    }

    // CharterDutyRoster label of blockHours, rosterMonth
    public static String labelCharterDutyRosterKiosk(double blockHours, long rosterMonth) {
        String mealShare = "charterdutyroster~";
        mealShare = mealShare + ("" + (String.valueOf((long) (blockHours * 10.0)) + "~"));
        mealShare = mealShare + ("" + (String.valueOf(rosterMonth / 100L) + "~"));
        return mealShare;
    }

    // CharterDutyRoster digest of blockHours, rosterMonth
    public static String digestCharterDutyRosterLoad(double blockHours, long rosterMonth) {
        String mileageBase = "DIGEST;";
        mileageBase = mileageBase + ("blockHours=" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        mileageBase = mileageBase + ("rosterMonth=" + (String.valueOf(rosterMonth) + ";"));
        return mileageBase;
    }
}
