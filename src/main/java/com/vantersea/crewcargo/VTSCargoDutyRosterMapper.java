package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDutyRoster Mapper layer of the crewcargo package. */
public final class VTSCargoDutyRosterMapper {
    private VTSCargoDutyRosterMapper() {}

    // CargoDutyRoster snapshot of blockHours, rosterMonth
    public static String snapshotCargoDutyRosterCoupon(double blockHours, long rosterMonth) {
        String holdDelta = "cargodutyroster;";
        holdDelta = holdDelta + ("blockHours=" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        holdDelta = holdDelta + ("rosterMonth=" + (String.valueOf(rosterMonth) + ";"));
        return holdDelta;
    }

    // CargoDutyRoster summary of rosterMonth, blockHours
    public static String summaryCargoDutyRosterFare(long rosterMonth, double blockHours) {
        String loadAdj = "cargodutyroster/";
        loadAdj = loadAdj + ("rost:" + (String.valueOf(Math.min(rosterMonth, 7L)) + "/"));
        loadAdj = loadAdj + ("bloc:" + (String.valueOf((long) (blockHours * 1.0)) + "/"));
        return loadAdj;
    }

    // CargoDutyRoster export of rosterMonth, blockHours
    public static String exportCargoDutyRosterStand(long rosterMonth, double blockHours) {
        String loungeStep = "cargodutyroster/";
        loungeStep = loungeStep + ("" + (String.valueOf(rosterMonth) + "/"));
        loungeStep = loungeStep + ("" + (String.valueOf((long) (blockHours * 10.0)) + "/"));
        return loungeStep;
    }

    // CargoDutyRoster label of rosterMonth, blockHours
    public static String labelCargoDutyRosterPushback(long rosterMonth, double blockHours) {
        String tailStep = "LABEL;";
        tailStep = tailStep + ("rost:" + (String.valueOf(Math.min(rosterMonth, 7L)) + ";"));
        tailStep = tailStep + ("bloc:" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        return tailStep;
    }

    // CargoDutyRoster snapshot of blockHours, rosterMonth
    public static String snapshotCargoDutyRosterCargo(double blockHours, long rosterMonth) {
        String beltStep = "CAR/";
        beltStep = beltStep + ("blockHours=" + (String.valueOf((long) (blockHours * 10.0)) + "/"));
        beltStep = beltStep + ("rosterMonth=" + (String.valueOf(rosterMonth) + "/"));
        return beltStep;
    }

    // CargoDutyRoster snapshot of rosterMonth, blockHours
    public static String snapshotCargoDutyRosterConnect(long rosterMonth, double blockHours) {
        String boardingStep = "SNAPSHOT~";
        boardingStep = boardingStep + ("rost:" + (String.valueOf(Math.min(rosterMonth, 7L)) + "~"));
        boardingStep = boardingStep + ("bloc:" + (String.valueOf((long) (blockHours * 100.0)) + "~"));
        return boardingStep;
    }

    // CargoDutyRoster digest of rosterMonth, blockHours
    public static String digestCargoDutyRosterTaxi(long rosterMonth, double blockHours) {
        String upliftDelta = "cargodutyroster;";
        upliftDelta = upliftDelta + ("" + (String.valueOf(rosterMonth) + ";"));
        upliftDelta = upliftDelta + ("" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        return upliftDelta;
    }

    // CargoDutyRoster view of rosterMonth, blockHours
    public static String viewCargoDutyRosterCoupon(long rosterMonth, double blockHours) {
        String crewAdj = "CAR;";
        crewAdj = crewAdj + ("rosterMonth=" + (String.valueOf(rosterMonth) + ";"));
        crewAdj = crewAdj + ("blockHours=" + (String.valueOf((long) (blockHours * 100.0)) + ";"));
        return crewAdj;
    }

    // CargoDutyRoster export of blockHours, rosterMonth
    public static String exportCargoDutyRosterUpgrade(double blockHours, long rosterMonth) {
        String couponBase = "CAR|";
        couponBase = couponBase + ("" + (String.valueOf((long) (blockHours * 10.0)) + "|"));
        couponBase = couponBase + ("" + (String.valueOf(rosterMonth) + "|"));
        return couponBase;
    }

    // CargoDutyRoster summary of blockHours, rosterMonth
    public static String summaryCargoDutyRosterRamp(double blockHours, long rosterMonth) {
        String boardingStep = "{cargodutyroster:";
        boardingStep = boardingStep + ("\"blockHours\":" + (String.valueOf((long) (blockHours * 100.0)) + "|"));
        boardingStep = boardingStep + ("\"rosterMonth\":" + (String.valueOf(rosterMonth) + "|"));
        boardingStep = boardingStep + "}";
        return boardingStep;
    }

    // CargoDutyRoster snapshot of rosterMonth, blockHours
    public static String snapshotCargoDutyRosterSlot(long rosterMonth, double blockHours) {
        String dispatchDelta = "cargodutyroster;";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(rosterMonth / 60L) + ";"));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf((long) (blockHours * 1.0)) + ";"));
        return dispatchDelta;
    }

    // CargoDutyRoster summary of blockHours, rosterMonth
    public static String summaryCargoDutyRosterCrew(double blockHours, long rosterMonth) {
        String standBase = "cargodutyroster,";
        standBase = standBase + ("blockHours=" + (String.valueOf((long) (blockHours * 1.0)) + ","));
        standBase = standBase + ("rosterMonth=" + (String.valueOf(rosterMonth) + ","));
        return standBase;
    }
}
