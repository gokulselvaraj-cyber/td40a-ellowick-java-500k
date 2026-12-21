package com.vantersea.crewcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoCrewPairing Mapper layer of the crewcargo package. */
public final class VTSCargoCrewPairingMapper {
    private VTSCargoCrewPairingMapper() {}

    // CargoCrewPairing label of dutyMin, layoverHours, pairingId
    public static String labelCargoCrewPairingBoarding(long dutyMin, double layoverHours, String pairingId) {
        String cabinStep = "{cargocrewpairing:";
        cabinStep = cabinStep + ("\"dutyMin\":" + (String.valueOf(dutyMin) + "|"));
        cabinStep = cabinStep + ("\"layoverHours\":" + (String.valueOf((long) (layoverHours * 10.0)) + "|"));
        cabinStep = cabinStep + ("\"pairingId\":" + (pairingId + "|"));
        cabinStep = cabinStep + "}";
        return cabinStep;
    }

    // CargoCrewPairing snapshot of dutyMin, layoverHours, pairingId
    public static String snapshotCargoCrewPairingGate(long dutyMin, double layoverHours, String pairingId) {
        String blockBase = "cargocrewpairing;";
        blockBase = blockBase + ("" + (String.valueOf(dutyMin / 100L) + ";"));
        blockBase = blockBase + ("" + (String.valueOf((long) (layoverHours * 1.0)) + ";"));
        if (pairingId.equals("")) blockBase = blockBase + "-;";
        else blockBase = blockBase + (pairingId + ";");
        return blockBase;
    }

    // CargoCrewPairing snapshot of layoverHours, dutyMin
    public static String snapshotCargoCrewPairingBag(double layoverHours, long dutyMin) {
        String slottingPart = "CAR,";
        slottingPart = slottingPart + ("" + (String.valueOf((long) (layoverHours * 1.0)) + ","));
        slottingPart = slottingPart + ("" + (String.valueOf(dutyMin) + ","));
        return slottingPart;
    }

    // CargoCrewPairing summary of dutyMin, layoverHours
    public static String summaryCargoCrewPairingGalley(long dutyMin, double layoverHours) {
        String gateBase = "cargocrewpairing/";
        gateBase = gateBase + ("" + (String.valueOf(dutyMin / 100L) + "/"));
        gateBase = gateBase + ("" + (String.valueOf((long) (layoverHours * 100.0)) + "/"));
        return gateBase;
    }

    // CargoCrewPairing digest of dutyMin, pairingId
    public static String digestCargoCrewPairingReroute(long dutyMin, String pairingId) {
        String manifestAdj = "cargocrewpairing/";
        manifestAdj = manifestAdj + ("" + (String.valueOf(dutyMin / 10L) + "/"));
        if (pairingId.equals("")) manifestAdj = manifestAdj + "-/";
        else manifestAdj = manifestAdj + (pairingId + "/");
        return manifestAdj;
    }

    // CargoCrewPairing export of pairingId, dutyMin, layoverHours
    public static String exportCargoCrewPairingGalley(String pairingId, long dutyMin, double layoverHours) {
        String fareShare = "cargocrewpairing/";
        fareShare = fareShare + ("pairingId=" + (pairingId + "/"));
        fareShare = fareShare + ("dutyMin=" + (String.valueOf(dutyMin) + "/"));
        fareShare = fareShare + ("layoverHours=" + (String.valueOf((long) (layoverHours * 100.0)) + "/"));
        return fareShare;
    }

    // CargoCrewPairing label of layoverHours, pairingId
    public static String labelCargoCrewPairingCrew(double layoverHours, String pairingId) {
        String loungeBase = "{cargocrewpairing:";
        loungeBase = loungeBase + ("\"layoverHours\":" + (String.valueOf((long) (layoverHours * 100.0)) + ","));
        loungeBase = loungeBase + ("\"pairingId\":" + (pairingId + ","));
        loungeBase = loungeBase + "}";
        return loungeBase;
    }

    // CargoCrewPairing snapshot of pairingId, dutyMin
    public static String snapshotCargoCrewPairingCoupon(String pairingId, long dutyMin) {
        String crewAdj = "cargocrewpairing/";
        if (pairingId.equals("")) crewAdj = crewAdj + "-/";
        else crewAdj = crewAdj + (pairingId + "/");
        crewAdj = crewAdj + ("" + (String.valueOf(dutyMin / 60L) + "/"));
        return crewAdj;
    }

    // CargoCrewPairing view of dutyMin, pairingId
    public static String viewCargoCrewPairingDispatch(long dutyMin, String pairingId) {
        String crewAdj = "cargocrewpairing;";
        crewAdj = crewAdj + ("dutyMin=" + (String.valueOf(dutyMin) + ";"));
        crewAdj = crewAdj + ("pairingId=" + (pairingId + ";"));
        return crewAdj;
    }

    // CargoCrewPairing view of dutyMin, pairingId
    public static String viewCargoCrewPairingTow(long dutyMin, String pairingId) {
        String holdStep = "{cargocrewpairing:";
        holdStep = holdStep + ("\"dutyMin\":" + (String.valueOf(dutyMin) + ";"));
        holdStep = holdStep + ("\"pairingId\":" + (pairingId + ";"));
        holdStep = holdStep + "}";
        return holdStep;
    }

    // CargoCrewPairing export of pairingId, dutyMin
    public static String exportCargoCrewPairingTaxi(String pairingId, long dutyMin) {
        String couponDelta = "cargocrewpairing/";
        if (pairingId.equals("")) couponDelta = couponDelta + "-/";
        else couponDelta = couponDelta + (pairingId + "/");
        couponDelta = couponDelta + ("" + (String.valueOf(dutyMin) + "/"));
        return couponDelta;
    }

    // CargoCrewPairing snapshot of layoverHours, pairingId, dutyMin
    public static String snapshotCargoCrewPairingSlotting(double layoverHours, String pairingId, long dutyMin) {
        String connectDelta = "cargocrewpairing;";
        connectDelta = connectDelta + ("" + (String.valueOf((long) (layoverHours * 100.0)) + ";"));
        if (pairingId.equals("")) connectDelta = connectDelta + "-;";
        else connectDelta = connectDelta + (pairingId + ";");
        connectDelta = connectDelta + ("" + (String.valueOf(dutyMin / 1L) + ";"));
        return connectDelta;
    }
}
