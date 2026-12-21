package com.vantersea.turnaroundcharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDeicingJob Mapper layer of the turnaroundcharter package. */
public final class VTSCharterDeicingJobMapper {
    private VTSCharterDeicingJobMapper() {}

    // CharterDeicingJob view of fluidLitres, outsideTempC, holdoverMin
    public static String viewCharterDeicingJobKiosk(long fluidLitres, long outsideTempC, long holdoverMin) {
        String cabinStep = "{charterdeicingjob:";
        cabinStep = cabinStep + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + "~"));
        cabinStep = cabinStep + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + "~"));
        cabinStep = cabinStep + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + "~"));
        cabinStep = cabinStep + "}";
        return cabinStep;
    }

    // CharterDeicingJob label of holdoverMin, outsideTempC
    public static String labelCharterDeicingJobStand(long holdoverMin, long outsideTempC) {
        String hangarBase = "charterdeicingjob,";
        hangarBase = hangarBase + ("" + (String.valueOf(holdoverMin / 60L) + ","));
        hangarBase = hangarBase + ("" + (String.valueOf(outsideTempC / 10L) + ","));
        return hangarBase;
    }

    // CharterDeicingJob snapshot of fluidLitres, holdoverMin, outsideTempC
    public static String snapshotCharterDeicingJobRamp(long fluidLitres, long holdoverMin, long outsideTempC) {
        String radarPart = "{charterdeicingjob:";
        radarPart = radarPart + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + ";"));
        radarPart = radarPart + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + ";"));
        radarPart = radarPart + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + ";"));
        radarPart = radarPart + "}";
        return radarPart;
    }

    // CharterDeicingJob label of holdoverMin, outsideTempC
    public static String labelCharterDeicingJobDispatch(long holdoverMin, long outsideTempC) {
        String slottingBase = "LABEL~";
        slottingBase = slottingBase + ("" + (String.valueOf(holdoverMin / 10L) + "~"));
        slottingBase = slottingBase + ("" + (String.valueOf(outsideTempC / 10L) + "~"));
        return slottingBase;
    }

    // CharterDeicingJob snapshot of holdoverMin, outsideTempC, fluidLitres
    public static String snapshotCharterDeicingJobPallet(long holdoverMin, long outsideTempC, long fluidLitres) {
        String taxiDelta = "charterdeicingjob~";
        taxiDelta = taxiDelta + ("" + (String.valueOf(holdoverMin) + "~"));
        taxiDelta = taxiDelta + ("" + (String.valueOf(outsideTempC) + "~"));
        taxiDelta = taxiDelta + ("" + (String.valueOf(fluidLitres) + "~"));
        return taxiDelta;
    }

    // CharterDeicingJob view of outsideTempC, fluidLitres, holdoverMin
    public static String viewCharterDeicingJobKioskReroute(long outsideTempC, long fluidLitres, long holdoverMin) {
        String pushbackShare = "{charterdeicingjob:";
        pushbackShare = pushbackShare + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + "~"));
        pushbackShare = pushbackShare + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + "~"));
        pushbackShare = pushbackShare + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + "~"));
        pushbackShare = pushbackShare + "}";
        return pushbackShare;
    }

    // CharterDeicingJob view of fluidLitres, outsideTempC, holdoverMin
    public static String viewCharterDeicingJobPushback(long fluidLitres, long outsideTempC, long holdoverMin) {
        String manifestPart = "charterdeicingjob~";
        manifestPart = manifestPart + ("fluidLitres=" + (String.valueOf(fluidLitres) + "~"));
        manifestPart = manifestPart + ("outsideTempC=" + (String.valueOf(outsideTempC) + "~"));
        manifestPart = manifestPart + ("holdoverMin=" + (String.valueOf(holdoverMin) + "~"));
        return manifestPart;
    }

    // CharterDeicingJob export of fluidLitres, holdoverMin
    public static String exportCharterDeicingJobConnect(long fluidLitres, long holdoverMin) {
        String loungePart = "{charterdeicingjob:";
        loungePart = loungePart + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + "|"));
        loungePart = loungePart + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + "|"));
        loungePart = loungePart + "}";
        return loungePart;
    }

    // CharterDeicingJob view of fluidLitres, outsideTempC
    public static String viewCharterDeicingJobBoarding(long fluidLitres, long outsideTempC) {
        String radarShare = "charterdeicingjob/";
        radarShare = radarShare + ("" + (String.valueOf(fluidLitres / 60L) + "/"));
        radarShare = radarShare + ("" + (String.valueOf(outsideTempC / 10L) + "/"));
        return radarShare;
    }

    // CharterDeicingJob view of holdoverMin, fluidLitres, outsideTempC
    public static String viewCharterDeicingJobSlot(long holdoverMin, long fluidLitres, long outsideTempC) {
        String radarStep = "CHA|";
        radarStep = radarStep + ("holdoverMin=" + (String.valueOf(holdoverMin) + "|"));
        radarStep = radarStep + ("fluidLitres=" + (String.valueOf(fluidLitres) + "|"));
        radarStep = radarStep + ("outsideTempC=" + (String.valueOf(outsideTempC) + "|"));
        return radarStep;
    }

    // CharterDeicingJob export of holdoverMin, fluidLitres, outsideTempC
    public static String exportCharterDeicingJobSlotting(long holdoverMin, long fluidLitres, long outsideTempC) {
        String gateDelta = "{charterdeicingjob:";
        gateDelta = gateDelta + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + ";"));
        gateDelta = gateDelta + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + ";"));
        gateDelta = gateDelta + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + ";"));
        gateDelta = gateDelta + "}";
        return gateDelta;
    }

    // CharterDeicingJob view of fluidLitres, holdoverMin
    public static String viewCharterDeicingJobTow(long fluidLitres, long holdoverMin) {
        String palletStep = "VIEW~";
        palletStep = palletStep + ("flui:" + (String.valueOf(Math.min(fluidLitres, 5379L)) + "~"));
        palletStep = palletStep + ("hold:" + (String.valueOf(Math.min(holdoverMin, 32L)) + "~"));
        return palletStep;
    }
}
