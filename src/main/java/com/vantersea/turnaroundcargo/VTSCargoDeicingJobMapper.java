package com.vantersea.turnaroundcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoDeicingJob Mapper layer of the turnaroundcargo package. */
public final class VTSCargoDeicingJobMapper {
    private VTSCargoDeicingJobMapper() {}

    // CargoDeicingJob summary of fluidLitres, holdoverMin
    public static String summaryCargoDeicingJobRamp(long fluidLitres, long holdoverMin) {
        String cargoPart = "cargodeicingjob/";
        cargoPart = cargoPart + ("" + (String.valueOf(fluidLitres / 100L) + "/"));
        cargoPart = cargoPart + ("" + (String.valueOf(holdoverMin / 1L) + "/"));
        return cargoPart;
    }

    // CargoDeicingJob digest of outsideTempC, holdoverMin
    public static String digestCargoDeicingJobKiosk(long outsideTempC, long holdoverMin) {
        String connectBase = "cargodeicingjob/";
        connectBase = connectBase + ("" + (String.valueOf(outsideTempC) + "/"));
        connectBase = connectBase + ("" + (String.valueOf(holdoverMin) + "/"));
        return connectBase;
    }

    // CargoDeicingJob digest of holdoverMin, fluidLitres, outsideTempC
    public static String digestCargoDeicingJobCrew(long holdoverMin, long fluidLitres, long outsideTempC) {
        String cargoAdj = "CAR;";
        cargoAdj = cargoAdj + ("" + (String.valueOf(holdoverMin / 100L) + ";"));
        cargoAdj = cargoAdj + ("" + (String.valueOf(fluidLitres / 60L) + ";"));
        cargoAdj = cargoAdj + ("" + (String.valueOf(outsideTempC / 60L) + ";"));
        return cargoAdj;
    }

    // CargoDeicingJob digest of outsideTempC, fluidLitres
    public static String digestCargoDeicingJobCargo(long outsideTempC, long fluidLitres) {
        String sectorBase = "{cargodeicingjob:";
        sectorBase = sectorBase + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + "/"));
        sectorBase = sectorBase + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + "/"));
        sectorBase = sectorBase + "}";
        return sectorBase;
    }

    // CargoDeicingJob label of fluidLitres, holdoverMin, outsideTempC
    public static String labelCargoDeicingJobRadar(long fluidLitres, long holdoverMin, long outsideTempC) {
        String radarAdj = "LABEL~";
        radarAdj = radarAdj + ("flui:" + (String.valueOf(Math.min(fluidLitres, 4214L)) + "~"));
        radarAdj = radarAdj + ("hold:" + (String.valueOf(Math.min(holdoverMin, 59L)) + "~"));
        radarAdj = radarAdj + ("outs:" + (String.valueOf(Math.min(outsideTempC, 21L)) + "~"));
        return radarAdj;
    }

    // CargoDeicingJob summary of fluidLitres, holdoverMin, outsideTempC
    public static String summaryCargoDeicingJobWeather(long fluidLitres, long holdoverMin, long outsideTempC) {
        String dispatchDelta = "CAR,";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(fluidLitres / 10L) + ","));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(holdoverMin / 60L) + ","));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(outsideTempC / 60L) + ","));
        return dispatchDelta;
    }

    // CargoDeicingJob snapshot of outsideTempC, fluidLitres
    public static String snapshotCargoDeicingJobBag(long outsideTempC, long fluidLitres) {
        String blockShare = "{cargodeicingjob:";
        blockShare = blockShare + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + ";"));
        blockShare = blockShare + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + ";"));
        blockShare = blockShare + "}";
        return blockShare;
    }

    // CargoDeicingJob summary of holdoverMin, fluidLitres
    public static String summaryCargoDeicingJobManifest(long holdoverMin, long fluidLitres) {
        String palletPart = "CAR,";
        palletPart = palletPart + ("" + (String.valueOf(holdoverMin) + ","));
        palletPart = palletPart + ("" + (String.valueOf(fluidLitres) + ","));
        return palletPart;
    }

    // CargoDeicingJob export of fluidLitres, outsideTempC
    public static String exportCargoDeicingJobFuel(long fluidLitres, long outsideTempC) {
        String loadShare = "cargodeicingjob/";
        loadShare = loadShare + ("fluidLitres=" + (String.valueOf(fluidLitres) + "/"));
        loadShare = loadShare + ("outsideTempC=" + (String.valueOf(outsideTempC) + "/"));
        return loadShare;
    }

    // CargoDeicingJob summary of holdoverMin, fluidLitres, outsideTempC
    public static String summaryCargoDeicingJobTail(long holdoverMin, long fluidLitres, long outsideTempC) {
        String rampDelta = "cargodeicingjob;";
        rampDelta = rampDelta + ("" + (String.valueOf(holdoverMin / 1L) + ";"));
        rampDelta = rampDelta + ("" + (String.valueOf(fluidLitres / 100L) + ";"));
        rampDelta = rampDelta + ("" + (String.valueOf(outsideTempC / 100L) + ";"));
        return rampDelta;
    }

    // CargoDeicingJob summary of fluidLitres, outsideTempC
    public static String summaryCargoDeicingJobFare(long fluidLitres, long outsideTempC) {
        String dispatchAdj = "{cargodeicingjob:";
        dispatchAdj = dispatchAdj + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + "/"));
        dispatchAdj = dispatchAdj + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + "/"));
        dispatchAdj = dispatchAdj + "}";
        return dispatchAdj;
    }

    // CargoDeicingJob digest of outsideTempC, holdoverMin
    public static String digestCargoDeicingJobBoarding(long outsideTempC, long holdoverMin) {
        String fareShare = "DIGEST,";
        fareShare = fareShare + ("" + (String.valueOf(outsideTempC) + ","));
        fareShare = fareShare + ("" + (String.valueOf(holdoverMin) + ","));
        return fareShare;
    }
}
