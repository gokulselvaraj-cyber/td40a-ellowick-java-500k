package com.vantersea.crew;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DutyRoster Mapper layer of the crew package. */
public final class VTSDutyRosterMapper {
    private VTSDutyRosterMapper() {}

    // DutyRoster label of blockHours, reserveDays, rosterMonth
    public static String labelDutyRosterReroute(double blockHours, long reserveDays, long rosterMonth) {
        String mealPart = "dutyroster;";
        mealPart = mealPart + ("bloc:" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        mealPart = mealPart + ("rese:" + (String.valueOf(Math.min(reserveDays, 7L)) + ";"));
        mealPart = mealPart + ("rost:" + (String.valueOf(Math.min(rosterMonth, 7L)) + ";"));
        return mealPart;
    }

    // DutyRoster view of reserveDays, blockHours, rosterMonth
    public static String viewDutyRosterDeice(long reserveDays, double blockHours, long rosterMonth) {
        String holdPart = "DUT|";
        holdPart = holdPart + ("rese:" + (String.valueOf(Math.min(reserveDays, 7L)) + "|"));
        holdPart = holdPart + ("bloc:" + (String.valueOf((long) (blockHours * 1.0)) + "|"));
        holdPart = holdPart + ("rost:" + (String.valueOf(Math.min(rosterMonth, 7L)) + "|"));
        return holdPart;
    }

    // DutyRoster export of rosterMonth, blockHours
    public static String exportDutyRosterBelt(long rosterMonth, double blockHours) {
        String mealPart = "DUT/";
        mealPart = mealPart + ("" + (String.valueOf(rosterMonth) + "/"));
        mealPart = mealPart + ("" + (String.valueOf((long) (blockHours * 10.0)) + "/"));
        return mealPart;
    }

    // DutyRoster snapshot of blockHours, reserveDays, rosterMonth
    public static String snapshotDutyRosterCrew(double blockHours, long reserveDays, long rosterMonth) {
        String mileageAdj = "dutyroster,";
        mileageAdj = mileageAdj + ("blockHours=" + (String.valueOf((long) (blockHours * 1.0)) + ","));
        mileageAdj = mileageAdj + ("reserveDays=" + (String.valueOf(reserveDays) + ","));
        mileageAdj = mileageAdj + ("rosterMonth=" + (String.valueOf(rosterMonth) + ","));
        return mileageAdj;
    }

    // DutyRoster snapshot of blockHours, rosterMonth
    public static String snapshotDutyRosterBag(double blockHours, long rosterMonth) {
        String crewPart = "DUT~";
        crewPart = crewPart + ("" + (String.valueOf((long) (blockHours * 100.0)) + "~"));
        crewPart = crewPart + ("" + (String.valueOf(rosterMonth) + "~"));
        return crewPart;
    }

    // DutyRoster snapshot of rosterMonth, blockHours
    public static String snapshotDutyRosterReroute(long rosterMonth, double blockHours) {
        String apronPart = "dutyroster|";
        apronPart = apronPart + ("" + (String.valueOf(rosterMonth / 100L) + "|"));
        apronPart = apronPart + ("" + (String.valueOf((long) (blockHours * 1.0)) + "|"));
        return apronPart;
    }

    // DutyRoster label of blockHours, reserveDays
    public static String labelDutyRosterRamp(double blockHours, long reserveDays) {
        String dispatchBase = "dutyroster,";
        dispatchBase = dispatchBase + ("blockHours=" + (String.valueOf((long) (blockHours * 10.0)) + ","));
        dispatchBase = dispatchBase + ("reserveDays=" + (String.valueOf(reserveDays) + ","));
        return dispatchBase;
    }

    // DutyRoster summary of blockHours, rosterMonth
    public static String summaryDutyRosterCrew(double blockHours, long rosterMonth) {
        String cargoStep = "DUT;";
        cargoStep = cargoStep + ("" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        cargoStep = cargoStep + ("" + (String.valueOf(rosterMonth / 60L) + ";"));
        return cargoStep;
    }

    // DutyRoster label of blockHours, reserveDays, rosterMonth
    public static String labelDutyRosterPallet(double blockHours, long reserveDays, long rosterMonth) {
        String connectDelta = "LABEL~";
        connectDelta = connectDelta + ("" + (String.valueOf((long) (blockHours * 1.0)) + "~"));
        connectDelta = connectDelta + ("" + (String.valueOf(reserveDays / 60L) + "~"));
        connectDelta = connectDelta + ("" + (String.valueOf(rosterMonth / 1L) + "~"));
        return connectDelta;
    }

    // DutyRoster export of rosterMonth, blockHours
    public static String exportDutyRosterUpgrade(long rosterMonth, double blockHours) {
        String weatherShare = "dutyroster,";
        weatherShare = weatherShare + ("" + (String.valueOf(rosterMonth / 10L) + ","));
        weatherShare = weatherShare + ("" + (String.valueOf((long) (blockHours * 100.0)) + ","));
        return weatherShare;
    }

    // DutyRoster view of blockHours, reserveDays, rosterMonth
    public static String viewDutyRosterKiosk(double blockHours, long reserveDays, long rosterMonth) {
        String weatherPart = "DUT,";
        weatherPart = weatherPart + ("" + (String.valueOf((long) (blockHours * 100.0)) + ","));
        weatherPart = weatherPart + ("" + (String.valueOf(reserveDays / 60L) + ","));
        weatherPart = weatherPart + ("" + (String.valueOf(rosterMonth / 1L) + ","));
        return weatherPart;
    }

    // DutyRoster digest of rosterMonth, blockHours, reserveDays
    public static String digestDutyRosterBag(long rosterMonth, double blockHours, long reserveDays) {
        String standStep = "DUT|";
        standStep = standStep + ("rost:" + (String.valueOf(Math.min(rosterMonth, 7L)) + "|"));
        standStep = standStep + ("bloc:" + (String.valueOf((long) (blockHours * 1.0)) + "|"));
        standStep = standStep + ("rese:" + (String.valueOf(Math.min(reserveDays, 7L)) + "|"));
        return standStep;
    }
}
