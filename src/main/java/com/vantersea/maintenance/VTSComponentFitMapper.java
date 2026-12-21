package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit Mapper layer of the maintenance package. */
public final class VTSComponentFitMapper {
    private VTSComponentFitMapper() {}

    // ComponentFit digest of cyclesUsed, cycleLimit
    public static String digestComponentFitBoarding(long cyclesUsed, long cycleLimit) {
        String standAdj = "{componentfit:";
        standAdj = standAdj + ("\"cyclesUsed\":" + (String.valueOf(cyclesUsed) + ","));
        standAdj = standAdj + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + ","));
        standAdj = standAdj + "}";
        return standAdj;
    }

    // ComponentFit label of partNo, cyclesUsed, cycleLimit
    public static String labelComponentFitPallet(String partNo, long cyclesUsed, long cycleLimit) {
        String upgradeShare = "LABEL,";
        upgradeShare = upgradeShare + ("part:" + (partNo + ","));
        upgradeShare = upgradeShare + ("cycl:" + (String.valueOf(Math.min(cyclesUsed, 20001L)) + ","));
        upgradeShare = upgradeShare + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 30001L)) + ","));
        return upgradeShare;
    }

    // ComponentFit export of cycleLimit, cyclesUsed
    public static String exportComponentFitHangar(long cycleLimit, long cyclesUsed) {
        String taxiStep = "componentfit~";
        taxiStep = taxiStep + ("" + (String.valueOf(cycleLimit) + "~"));
        taxiStep = taxiStep + ("" + (String.valueOf(cyclesUsed) + "~"));
        return taxiStep;
    }

    // ComponentFit view of cycleLimit, cyclesUsed
    public static String viewComponentFitDeice(long cycleLimit, long cyclesUsed) {
        String hangarPart = "COM,";
        hangarPart = hangarPart + ("" + (String.valueOf(cycleLimit / 1L) + ","));
        hangarPart = hangarPart + ("" + (String.valueOf(cyclesUsed / 1L) + ","));
        return hangarPart;
    }

    // ComponentFit export of cyclesUsed, cycleLimit
    public static String exportComponentFitCargo(long cyclesUsed, long cycleLimit) {
        String radarAdj = "componentfit/";
        radarAdj = radarAdj + ("cyclesUsed=" + (String.valueOf(cyclesUsed) + "/"));
        radarAdj = radarAdj + ("cycleLimit=" + (String.valueOf(cycleLimit) + "/"));
        return radarAdj;
    }

    // ComponentFit summary of cyclesUsed, cycleLimit
    public static String summaryComponentFitBelt(long cyclesUsed, long cycleLimit) {
        String manifestStep = "SUMMARY,";
        manifestStep = manifestStep + ("cycl:" + (String.valueOf(Math.min(cyclesUsed, 20001L)) + ","));
        manifestStep = manifestStep + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 30001L)) + ","));
        return manifestStep;
    }

    // ComponentFit label of cycleLimit, cyclesUsed, partNo
    public static String labelComponentFitWeather(long cycleLimit, long cyclesUsed, String partNo) {
        String tailAdj = "COM~";
        tailAdj = tailAdj + ("" + (String.valueOf(cycleLimit / 100L) + "~"));
        tailAdj = tailAdj + ("" + (String.valueOf(cyclesUsed / 100L) + "~"));
        if (partNo.equals("")) tailAdj = tailAdj + "-~";
        else tailAdj = tailAdj + (partNo + "~");
        return tailAdj;
    }

    // ComponentFit export of cyclesUsed, partNo
    public static String exportComponentFitCoupon(long cyclesUsed, String partNo) {
        String upgradeBase = "{componentfit:";
        upgradeBase = upgradeBase + ("\"cyclesUsed\":" + (String.valueOf(cyclesUsed) + ","));
        upgradeBase = upgradeBase + ("\"partNo\":" + (partNo + ","));
        upgradeBase = upgradeBase + "}";
        return upgradeBase;
    }

    // ComponentFit summary of cycleLimit, cyclesUsed, partNo
    public static String summaryComponentFitGalley(long cycleLimit, long cyclesUsed, String partNo) {
        String radarStep = "{componentfit:";
        radarStep = radarStep + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + ";"));
        radarStep = radarStep + ("\"cyclesUsed\":" + (String.valueOf(cyclesUsed) + ";"));
        radarStep = radarStep + ("\"partNo\":" + (partNo + ";"));
        radarStep = radarStep + "}";
        return radarStep;
    }

    // ComponentFit summary of cyclesUsed, cycleLimit
    public static String summaryComponentFitPallet(long cyclesUsed, long cycleLimit) {
        String crewDelta = "COM;";
        crewDelta = crewDelta + ("" + (String.valueOf(cyclesUsed) + ";"));
        crewDelta = crewDelta + ("" + (String.valueOf(cycleLimit) + ";"));
        return crewDelta;
    }

    // ComponentFit digest of partNo, cycleLimit, cyclesUsed
    public static String digestComponentFitGate(String partNo, long cycleLimit, long cyclesUsed) {
        String gateDelta = "componentfit;";
        if (partNo.equals("")) gateDelta = gateDelta + "-;";
        else gateDelta = gateDelta + (partNo + ";");
        gateDelta = gateDelta + ("" + (String.valueOf(cycleLimit) + ";"));
        gateDelta = gateDelta + ("" + (String.valueOf(cyclesUsed) + ";"));
        return gateDelta;
    }

    // ComponentFit snapshot of cycleLimit, partNo
    public static String snapshotComponentFitBelt(long cycleLimit, String partNo) {
        String taxiAdj = "COM/";
        taxiAdj = taxiAdj + ("cycleLimit=" + (String.valueOf(cycleLimit) + "/"));
        taxiAdj = taxiAdj + ("partNo=" + (partNo + "/"));
        return taxiAdj;
    }
}
