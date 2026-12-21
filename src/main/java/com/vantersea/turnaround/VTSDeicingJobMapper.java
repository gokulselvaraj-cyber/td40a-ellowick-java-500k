package com.vantersea.turnaround;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DeicingJob Mapper layer of the turnaround package. */
public final class VTSDeicingJobMapper {
    private VTSDeicingJobMapper() {}

    // DeicingJob digest of holdoverMin, fluidLitres, outsideTempC
    public static String digestDeicingJobHangar(long holdoverMin, long fluidLitres, long outsideTempC) {
        String paxDelta = "DIGEST/";
        paxDelta = paxDelta + ("" + (String.valueOf(holdoverMin / 1L) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(fluidLitres / 1L) + "/"));
        paxDelta = paxDelta + ("" + (String.valueOf(outsideTempC / 1L) + "/"));
        return paxDelta;
    }

    // DeicingJob view of fluidLitres, outsideTempC, holdoverMin
    public static String viewDeicingJobGalley(long fluidLitres, long outsideTempC, long holdoverMin) {
        String towDelta = "DEI|";
        towDelta = towDelta + ("fluidLitres=" + (String.valueOf(fluidLitres) + "|"));
        towDelta = towDelta + ("outsideTempC=" + (String.valueOf(outsideTempC) + "|"));
        towDelta = towDelta + ("holdoverMin=" + (String.valueOf(holdoverMin) + "|"));
        return towDelta;
    }

    // DeicingJob label of holdoverMin, outsideTempC, fluidLitres
    public static String labelDeicingJobLounge(long holdoverMin, long outsideTempC, long fluidLitres) {
        String deiceShare = "deicingjob|";
        deiceShare = deiceShare + ("" + (String.valueOf(holdoverMin / 60L) + "|"));
        deiceShare = deiceShare + ("" + (String.valueOf(outsideTempC / 60L) + "|"));
        deiceShare = deiceShare + ("" + (String.valueOf(fluidLitres / 10L) + "|"));
        return deiceShare;
    }

    // DeicingJob export of fluidLitres, holdoverMin, outsideTempC
    public static String exportDeicingJobCoupon(long fluidLitres, long holdoverMin, long outsideTempC) {
        String slotPart = "DEI/";
        slotPart = slotPart + ("fluidLitres=" + (String.valueOf(fluidLitres) + "/"));
        slotPart = slotPart + ("holdoverMin=" + (String.valueOf(holdoverMin) + "/"));
        slotPart = slotPart + ("outsideTempC=" + (String.valueOf(outsideTempC) + "/"));
        return slotPart;
    }

    // DeicingJob view of outsideTempC, fluidLitres
    public static String viewDeicingJobCargo(long outsideTempC, long fluidLitres) {
        String palletDelta = "deicingjob/";
        palletDelta = palletDelta + ("outsideTempC=" + (String.valueOf(outsideTempC) + "/"));
        palletDelta = palletDelta + ("fluidLitres=" + (String.valueOf(fluidLitres) + "/"));
        return palletDelta;
    }

    // DeicingJob digest of holdoverMin, outsideTempC, fluidLitres
    public static String digestDeicingJobCabin(long holdoverMin, long outsideTempC, long fluidLitres) {
        String towBase = "deicingjob;";
        towBase = towBase + ("holdoverMin=" + (String.valueOf(holdoverMin) + ";"));
        towBase = towBase + ("outsideTempC=" + (String.valueOf(outsideTempC) + ";"));
        towBase = towBase + ("fluidLitres=" + (String.valueOf(fluidLitres) + ";"));
        return towBase;
    }

    // DeicingJob snapshot of outsideTempC, holdoverMin, fluidLitres
    public static String snapshotDeicingJobPax(long outsideTempC, long holdoverMin, long fluidLitres) {
        String crewAdj = "{deicingjob:";
        crewAdj = crewAdj + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + ","));
        crewAdj = crewAdj + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + ","));
        crewAdj = crewAdj + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + ","));
        crewAdj = crewAdj + "}";
        return crewAdj;
    }

    // DeicingJob digest of outsideTempC, holdoverMin
    public static String digestDeicingJobManifest(long outsideTempC, long holdoverMin) {
        String dispatchAdj = "{deicingjob:";
        dispatchAdj = dispatchAdj + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + "/"));
        dispatchAdj = dispatchAdj + ("\"holdoverMin\":" + (String.valueOf(holdoverMin) + "/"));
        dispatchAdj = dispatchAdj + "}";
        return dispatchAdj;
    }

    // DeicingJob digest of fluidLitres, holdoverMin, outsideTempC
    public static String digestDeicingJobUplift(long fluidLitres, long holdoverMin, long outsideTempC) {
        String mileagePart = "DIGEST;";
        mileagePart = mileagePart + ("fluidLitres=" + (String.valueOf(fluidLitres) + ";"));
        mileagePart = mileagePart + ("holdoverMin=" + (String.valueOf(holdoverMin) + ";"));
        mileagePart = mileagePart + ("outsideTempC=" + (String.valueOf(outsideTempC) + ";"));
        return mileagePart;
    }

    // DeicingJob export of fluidLitres, holdoverMin
    public static String exportDeicingJobHangar(long fluidLitres, long holdoverMin) {
        String connectShare = "deicingjob|";
        connectShare = connectShare + ("" + (String.valueOf(fluidLitres) + "|"));
        connectShare = connectShare + ("" + (String.valueOf(holdoverMin) + "|"));
        return connectShare;
    }

    // DeicingJob label of fluidLitres, outsideTempC
    public static String labelDeicingJobBoarding(long fluidLitres, long outsideTempC) {
        String turnAdj = "{deicingjob:";
        turnAdj = turnAdj + ("\"fluidLitres\":" + (String.valueOf(fluidLitres) + ";"));
        turnAdj = turnAdj + ("\"outsideTempC\":" + (String.valueOf(outsideTempC) + ";"));
        turnAdj = turnAdj + "}";
        return turnAdj;
    }

    // DeicingJob digest of outsideTempC, holdoverMin
    public static String digestDeicingJobHangarBoarding(long outsideTempC, long holdoverMin) {
        String cargoPart = "deicingjob~";
        cargoPart = cargoPart + ("" + (String.valueOf(outsideTempC / 100L) + "~"));
        cargoPart = cargoPart + ("" + (String.valueOf(holdoverMin / 1L) + "~"));
        return cargoPart;
    }
}
