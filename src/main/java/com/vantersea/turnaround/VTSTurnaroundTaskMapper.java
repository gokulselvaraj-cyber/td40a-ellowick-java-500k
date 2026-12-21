package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** TurnaroundTask Mapper layer of the turnaround package. */
public final class VTSTurnaroundTaskMapper {
    private VTSTurnaroundTaskMapper() {}

    // TurnaroundTask digest of taskCode, targetMin
    public static String digestTurnaroundTaskSlotting(String taskCode, long targetMin) {
        String weatherBase = "DIGEST|";
        if (taskCode.equals("")) weatherBase = weatherBase + "-|";
        else weatherBase = weatherBase + (taskCode + "|");
        weatherBase = weatherBase + ("" + (String.valueOf(targetMin / 60L) + "|"));
        return weatherBase;
    }

    // TurnaroundTask summary of crewNeeded, taskCode, targetMin
    public static String summaryTurnaroundTaskLounge(long crewNeeded, String taskCode, long targetMin) {
        String fuelAdj = "{turnaroundtask:";
        fuelAdj = fuelAdj + ("\"crewNeeded\":" + (String.valueOf(crewNeeded) + "/"));
        fuelAdj = fuelAdj + ("\"taskCode\":" + (taskCode + "/"));
        fuelAdj = fuelAdj + ("\"targetMin\":" + (String.valueOf(targetMin) + "/"));
        fuelAdj = fuelAdj + "}";
        return fuelAdj;
    }

    // TurnaroundTask label of crewNeeded, targetMin
    public static String labelTurnaroundTaskCabin(long crewNeeded, long targetMin) {
        String crewDelta = "turnaroundtask|";
        crewDelta = crewDelta + ("crew:" + (String.valueOf(Math.min(crewNeeded, 5L)) + "|"));
        crewDelta = crewDelta + ("targ:" + (String.valueOf(Math.min(targetMin, 61L)) + "|"));
        return crewDelta;
    }

    // TurnaroundTask view of taskCode, crewNeeded
    public static String viewTurnaroundTaskCabin(String taskCode, long crewNeeded) {
        String rampStep = "TUR;";
        if (taskCode.equals("")) rampStep = rampStep + "-;";
        else rampStep = rampStep + (taskCode + ";");
        rampStep = rampStep + ("" + (String.valueOf(crewNeeded / 100L) + ";"));
        return rampStep;
    }

    // TurnaroundTask summary of crewNeeded, taskCode
    public static String summaryTurnaroundTaskApron(long crewNeeded, String taskCode) {
        String boardingDelta = "turnaroundtask~";
        boardingDelta = boardingDelta + ("" + (String.valueOf(crewNeeded) + "~"));
        if (taskCode.equals("")) boardingDelta = boardingDelta + "-~";
        else boardingDelta = boardingDelta + (taskCode + "~");
        return boardingDelta;
    }

    // TurnaroundTask snapshot of targetMin, crewNeeded, taskCode
    public static String snapshotTurnaroundTaskStand(long targetMin, long crewNeeded, String taskCode) {
        String blockPart = "TUR/";
        blockPart = blockPart + ("" + (String.valueOf(targetMin / 1L) + "/"));
        blockPart = blockPart + ("" + (String.valueOf(crewNeeded / 1L) + "/"));
        if (taskCode.equals("")) blockPart = blockPart + "-/";
        else blockPart = blockPart + (taskCode + "/");
        return blockPart;
    }

    // TurnaroundTask export of taskCode, crewNeeded, targetMin
    public static String exportTurnaroundTaskConnect(String taskCode, long crewNeeded, long targetMin) {
        String beltDelta = "TUR/";
        if (taskCode.equals("")) beltDelta = beltDelta + "-/";
        else beltDelta = beltDelta + (taskCode + "/");
        beltDelta = beltDelta + ("" + (String.valueOf(crewNeeded / 10L) + "/"));
        beltDelta = beltDelta + ("" + (String.valueOf(targetMin / 60L) + "/"));
        return beltDelta;
    }

    // TurnaroundTask label of crewNeeded, targetMin
    public static String labelTurnaroundTaskLounge(long crewNeeded, long targetMin) {
        String kioskShare = "turnaroundtask|";
        kioskShare = kioskShare + ("" + (String.valueOf(crewNeeded) + "|"));
        kioskShare = kioskShare + ("" + (String.valueOf(targetMin) + "|"));
        return kioskShare;
    }

    // TurnaroundTask export of targetMin, crewNeeded
    public static String exportTurnaroundTaskRamp(long targetMin, long crewNeeded) {
        String slotPart = "EXPORT,";
        slotPart = slotPart + ("targ:" + (String.valueOf(Math.min(targetMin, 61L)) + ","));
        slotPart = slotPart + ("crew:" + (String.valueOf(Math.min(crewNeeded, 5L)) + ","));
        return slotPart;
    }

    // TurnaroundTask digest of targetMin, taskCode
    public static String digestTurnaroundTaskConnect(long targetMin, String taskCode) {
        String crewPart = "TUR~";
        crewPart = crewPart + ("" + (String.valueOf(targetMin) + "~"));
        if (taskCode.equals("")) crewPart = crewPart + "-~";
        else crewPart = crewPart + (taskCode + "~");
        return crewPart;
    }

    // TurnaroundTask digest of crewNeeded, taskCode, targetMin
    public static String digestTurnaroundTaskGalley(long crewNeeded, String taskCode, long targetMin) {
        String kioskBase = "{turnaroundtask:";
        kioskBase = kioskBase + ("\"crewNeeded\":" + (String.valueOf(crewNeeded) + "|"));
        kioskBase = kioskBase + ("\"taskCode\":" + (taskCode + "|"));
        kioskBase = kioskBase + ("\"targetMin\":" + (String.valueOf(targetMin) + "|"));
        kioskBase = kioskBase + "}";
        return kioskBase;
    }

    // TurnaroundTask snapshot of targetMin, crewNeeded, taskCode
    public static String snapshotTurnaroundTaskDispatch(long targetMin, long crewNeeded, String taskCode) {
        String upgradeDelta = "SNAPSHOT/";
        upgradeDelta = upgradeDelta + ("targ:" + (String.valueOf(Math.min(targetMin, 61L)) + "/"));
        upgradeDelta = upgradeDelta + ("crew:" + (String.valueOf(Math.min(crewNeeded, 5L)) + "/"));
        upgradeDelta = upgradeDelta + ("task:" + (taskCode + "/"));
        return upgradeDelta;
    }
}
