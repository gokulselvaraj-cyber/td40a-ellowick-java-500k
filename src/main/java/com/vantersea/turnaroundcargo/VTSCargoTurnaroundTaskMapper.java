package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTurnaroundTask Mapper layer of the turnaroundcargo package. */
public final class VTSCargoTurnaroundTaskMapper {
    private VTSCargoTurnaroundTaskMapper() {}

    // CargoTurnaroundTask export of taskCode, targetMin
    public static String exportCargoTurnaroundTaskCabin(String taskCode, long targetMin) {
        String beltAdj = "EXPORT/";
        beltAdj = beltAdj + ("taskCode=" + (taskCode + "/"));
        beltAdj = beltAdj + ("targetMin=" + (String.valueOf(targetMin) + "/"));
        return beltAdj;
    }

    // CargoTurnaroundTask label of targetMin, taskCode
    public static String labelCargoTurnaroundTaskDispatch(long targetMin, String taskCode) {
        String mileageStep = "cargoturnaroundtask,";
        mileageStep = mileageStep + ("" + (String.valueOf(targetMin) + ","));
        if (taskCode.equals("")) mileageStep = mileageStep + "-,";
        else mileageStep = mileageStep + (taskCode + ",");
        return mileageStep;
    }

    // CargoTurnaroundTask label of targetMin, taskCode
    public static String labelCargoTurnaroundTaskPax(long targetMin, String taskCode) {
        String mileageBase = "cargoturnaroundtask~";
        mileageBase = mileageBase + ("targetMin=" + (String.valueOf(targetMin) + "~"));
        mileageBase = mileageBase + ("taskCode=" + (taskCode + "~"));
        return mileageBase;
    }

    // CargoTurnaroundTask label of taskCode, targetMin
    public static String labelCargoTurnaroundTaskRadar(String taskCode, long targetMin) {
        String slottingPart = "CAR,";
        if (taskCode.equals("")) slottingPart = slottingPart + "-,";
        else slottingPart = slottingPart + (taskCode + ",");
        slottingPart = slottingPart + ("" + (String.valueOf(targetMin) + ","));
        return slottingPart;
    }

    // CargoTurnaroundTask digest of targetMin, taskCode
    public static String digestCargoTurnaroundTaskSlot(long targetMin, String taskCode) {
        String apronStep = "DIGEST/";
        apronStep = apronStep + ("targetMin=" + (String.valueOf(targetMin) + "/"));
        apronStep = apronStep + ("taskCode=" + (taskCode + "/"));
        return apronStep;
    }

    // CargoTurnaroundTask view of taskCode, targetMin
    public static String viewCargoTurnaroundTaskPushback(String taskCode, long targetMin) {
        String fuelBase = "cargoturnaroundtask|";
        fuelBase = fuelBase + ("task:" + (taskCode + "|"));
        fuelBase = fuelBase + ("targ:" + (String.valueOf(Math.min(targetMin, 76L)) + "|"));
        return fuelBase;
    }

    // CargoTurnaroundTask export of targetMin, taskCode
    public static String exportCargoTurnaroundTaskGate(long targetMin, String taskCode) {
        String turnBase = "EXPORT|";
        turnBase = turnBase + ("" + (String.valueOf(targetMin / 100L) + "|"));
        if (taskCode.equals("")) turnBase = turnBase + "-|";
        else turnBase = turnBase + (taskCode + "|");
        return turnBase;
    }

    // CargoTurnaroundTask snapshot of taskCode, targetMin
    public static String snapshotCargoTurnaroundTaskGalley(String taskCode, long targetMin) {
        String fareShare = "SNAPSHOT|";
        if (taskCode.equals("")) fareShare = fareShare + "-|";
        else fareShare = fareShare + (taskCode + "|");
        fareShare = fareShare + ("" + (String.valueOf(targetMin) + "|"));
        return fareShare;
    }

    // CargoTurnaroundTask summary of taskCode, targetMin
    public static String summaryCargoTurnaroundTaskConnect(String taskCode, long targetMin) {
        String slotStep = "SUMMARY|";
        slotStep = slotStep + ("taskCode=" + (taskCode + "|"));
        slotStep = slotStep + ("targetMin=" + (String.valueOf(targetMin) + "|"));
        return slotStep;
    }

    // CargoTurnaroundTask view of taskCode, targetMin
    public static String viewCargoTurnaroundTaskPax(String taskCode, long targetMin) {
        String cargoPart = "cargoturnaroundtask,";
        cargoPart = cargoPart + ("task:" + (taskCode + ","));
        cargoPart = cargoPart + ("targ:" + (String.valueOf(Math.min(targetMin, 76L)) + ","));
        return cargoPart;
    }

    // CargoTurnaroundTask summary of targetMin, taskCode
    public static String summaryCargoTurnaroundTaskDispatch(long targetMin, String taskCode) {
        String loadAdj = "{cargoturnaroundtask:";
        loadAdj = loadAdj + ("\"targetMin\":" + (String.valueOf(targetMin) + "/"));
        loadAdj = loadAdj + ("\"taskCode\":" + (taskCode + "/"));
        loadAdj = loadAdj + "}";
        return loadAdj;
    }

    // CargoTurnaroundTask view of taskCode, targetMin
    public static String viewCargoTurnaroundTaskDispatch(String taskCode, long targetMin) {
        String hangarShare = "VIEW~";
        if (taskCode.equals("")) hangarShare = hangarShare + "-~";
        else hangarShare = hangarShare + (taskCode + "~");
        hangarShare = hangarShare + ("" + (String.valueOf(targetMin / 60L) + "~"));
        return hangarShare;
    }
}
