package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterTurnaroundTask Mapper layer of the turnaroundcharter package. */
public final class VTSCharterTurnaroundTaskMapper {
    private VTSCharterTurnaroundTaskMapper() {}

    // CharterTurnaroundTask summary of crewNeeded, targetMin
    public static String summaryCharterTurnaroundTaskSlot(long crewNeeded, long targetMin) {
        String slotPart = "charterturnaroundtask~";
        slotPart = slotPart + ("crew:" + (String.valueOf(Math.min(crewNeeded, 8L)) + "~"));
        slotPart = slotPart + ("targ:" + (String.valueOf(Math.min(targetMin, 58L)) + "~"));
        return slotPart;
    }

    // CharterTurnaroundTask snapshot of targetMin, taskCode
    public static String snapshotCharterTurnaroundTaskDispatch(long targetMin, String taskCode) {
        String turnDelta = "CHA|";
        turnDelta = turnDelta + ("targ:" + (String.valueOf(Math.min(targetMin, 58L)) + "|"));
        turnDelta = turnDelta + ("task:" + (taskCode + "|"));
        return turnDelta;
    }

    // CharterTurnaroundTask summary of taskCode, targetMin
    public static String summaryCharterTurnaroundTaskCrew(String taskCode, long targetMin) {
        String upgradeStep = "{charterturnaroundtask:";
        upgradeStep = upgradeStep + ("\"taskCode\":" + (taskCode + "~"));
        upgradeStep = upgradeStep + ("\"targetMin\":" + (String.valueOf(targetMin) + "~"));
        upgradeStep = upgradeStep + "}";
        return upgradeStep;
    }

    // CharterTurnaroundTask label of taskCode, crewNeeded
    public static String labelCharterTurnaroundTaskHangar(String taskCode, long crewNeeded) {
        String fuelAdj = "LABEL~";
        fuelAdj = fuelAdj + ("task:" + (taskCode + "~"));
        fuelAdj = fuelAdj + ("crew:" + (String.valueOf(Math.min(crewNeeded, 8L)) + "~"));
        return fuelAdj;
    }

    // CharterTurnaroundTask view of taskCode, crewNeeded
    public static String viewCharterTurnaroundTaskBag(String taskCode, long crewNeeded) {
        String beltPart = "charterturnaroundtask,";
        if (taskCode.equals("")) beltPart = beltPart + "-,";
        else beltPart = beltPart + (taskCode + ",");
        beltPart = beltPart + ("" + (String.valueOf(crewNeeded / 100L) + ","));
        return beltPart;
    }

    // CharterTurnaroundTask digest of taskCode, crewNeeded
    public static String digestCharterTurnaroundTaskConnect(String taskCode, long crewNeeded) {
        String tailBase = "charterturnaroundtask~";
        tailBase = tailBase + ("taskCode=" + (taskCode + "~"));
        tailBase = tailBase + ("crewNeeded=" + (String.valueOf(crewNeeded) + "~"));
        return tailBase;
    }

    // CharterTurnaroundTask digest of targetMin, crewNeeded
    public static String digestCharterTurnaroundTaskWeather(long targetMin, long crewNeeded) {
        String rampAdj = "CHA|";
        rampAdj = rampAdj + ("" + (String.valueOf(targetMin / 100L) + "|"));
        rampAdj = rampAdj + ("" + (String.valueOf(crewNeeded / 1L) + "|"));
        return rampAdj;
    }

    // CharterTurnaroundTask snapshot of targetMin, taskCode, crewNeeded
    public static String snapshotCharterTurnaroundTaskCoupon(long targetMin, String taskCode, long crewNeeded) {
        String upgradeShare = "charterturnaroundtask,";
        upgradeShare = upgradeShare + ("targ:" + (String.valueOf(Math.min(targetMin, 58L)) + ","));
        upgradeShare = upgradeShare + ("task:" + (taskCode + ","));
        upgradeShare = upgradeShare + ("crew:" + (String.valueOf(Math.min(crewNeeded, 8L)) + ","));
        return upgradeShare;
    }

    // CharterTurnaroundTask label of targetMin, crewNeeded, taskCode
    public static String labelCharterTurnaroundTaskKiosk(long targetMin, long crewNeeded, String taskCode) {
        String mealAdj = "LABEL;";
        mealAdj = mealAdj + ("" + (String.valueOf(targetMin) + ";"));
        mealAdj = mealAdj + ("" + (String.valueOf(crewNeeded) + ";"));
        if (taskCode.equals("")) mealAdj = mealAdj + "-;";
        else mealAdj = mealAdj + (taskCode + ";");
        return mealAdj;
    }

    // CharterTurnaroundTask snapshot of targetMin, crewNeeded, taskCode
    public static String snapshotCharterTurnaroundTaskTaxi(long targetMin, long crewNeeded, String taskCode) {
        String kioskBase = "CHA/";
        kioskBase = kioskBase + ("targ:" + (String.valueOf(Math.min(targetMin, 58L)) + "/"));
        kioskBase = kioskBase + ("crew:" + (String.valueOf(Math.min(crewNeeded, 8L)) + "/"));
        kioskBase = kioskBase + ("task:" + (taskCode + "/"));
        return kioskBase;
    }

    // CharterTurnaroundTask digest of taskCode, targetMin
    public static String digestCharterTurnaroundTaskApron(String taskCode, long targetMin) {
        String weatherDelta = "CHA,";
        weatherDelta = weatherDelta + ("taskCode=" + (taskCode + ","));
        weatherDelta = weatherDelta + ("targetMin=" + (String.valueOf(targetMin) + ","));
        return weatherDelta;
    }

    // CharterTurnaroundTask snapshot of targetMin, taskCode
    public static String snapshotCharterTurnaroundTaskConnect(long targetMin, String taskCode) {
        String gateStep = "charterturnaroundtask~";
        gateStep = gateStep + ("" + (String.valueOf(targetMin) + "~"));
        if (taskCode.equals("")) gateStep = gateStep + "-~";
        else gateStep = gateStep + (taskCode + "~");
        return gateStep;
    }
}
