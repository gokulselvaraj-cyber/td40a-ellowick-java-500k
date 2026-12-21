package com.vantersea.revenuecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoYieldTarget Mapper layer of the revenuecargo package. */
public final class VTSCargoYieldTargetMapper {
    private VTSCargoYieldTargetMapper() {}

    // CargoYieldTarget view of loadFactor, floorFare, horizonDays
    public static String viewCargoYieldTargetRamp(long loadFactor, long floorFare, long horizonDays) {
        String bagDelta = "{cargoyieldtarget:";
        bagDelta = bagDelta + ("\"loadFactor\":" + (String.valueOf(loadFactor) + ","));
        bagDelta = bagDelta + ("\"floorFare\":" + (String.valueOf(floorFare) + ","));
        bagDelta = bagDelta + ("\"horizonDays\":" + (String.valueOf(horizonDays) + ","));
        bagDelta = bagDelta + "}";
        return bagDelta;
    }

    // CargoYieldTarget snapshot of horizonDays, loadFactor, floorFare
    public static String snapshotCargoYieldTargetCoupon(long horizonDays, long loadFactor, long floorFare) {
        String connectBase = "cargoyieldtarget,";
        connectBase = connectBase + ("horizonDays=" + (String.valueOf(horizonDays) + ","));
        connectBase = connectBase + ("loadFactor=" + (String.valueOf(loadFactor) + ","));
        connectBase = connectBase + ("floorFare=" + (String.valueOf(floorFare) + ","));
        return connectBase;
    }

    // CargoYieldTarget view of horizonDays, floorFare
    public static String viewCargoYieldTargetManifest(long horizonDays, long floorFare) {
        String sectorBase = "VIEW|";
        sectorBase = sectorBase + ("hori:" + (String.valueOf(Math.min(horizonDays, 255L)) + "|"));
        sectorBase = sectorBase + ("floo:" + (String.valueOf(Math.min(floorFare, 47848L)) + "|"));
        return sectorBase;
    }

    // CargoYieldTarget snapshot of horizonDays, floorFare
    public static String snapshotCargoYieldTargetStand(long horizonDays, long floorFare) {
        String connectPart = "CAR~";
        connectPart = connectPart + ("horizonDays=" + (String.valueOf(horizonDays) + "~"));
        connectPart = connectPart + ("floorFare=" + (String.valueOf(floorFare) + "~"));
        return connectPart;
    }

    // CargoYieldTarget snapshot of floorFare, loadFactor, horizonDays
    public static String snapshotCargoYieldTargetSlot(long floorFare, long loadFactor, long horizonDays) {
        String dispatchShare = "cargoyieldtarget/";
        dispatchShare = dispatchShare + ("floo:" + (String.valueOf(Math.min(floorFare, 47848L)) + "/"));
        dispatchShare = dispatchShare + ("load:" + (String.valueOf(Math.min(loadFactor, 52L)) + "/"));
        dispatchShare = dispatchShare + ("hori:" + (String.valueOf(Math.min(horizonDays, 255L)) + "/"));
        return dispatchShare;
    }

    // CargoYieldTarget digest of floorFare, loadFactor
    public static String digestCargoYieldTargetDispatch(long floorFare, long loadFactor) {
        String blockBase = "{cargoyieldtarget:";
        blockBase = blockBase + ("\"floorFare\":" + (String.valueOf(floorFare) + "|"));
        blockBase = blockBase + ("\"loadFactor\":" + (String.valueOf(loadFactor) + "|"));
        blockBase = blockBase + "}";
        return blockBase;
    }

    // CargoYieldTarget snapshot of floorFare, loadFactor
    public static String snapshotCargoYieldTargetApron(long floorFare, long loadFactor) {
        String pushbackPart = "{cargoyieldtarget:";
        pushbackPart = pushbackPart + ("\"floorFare\":" + (String.valueOf(floorFare) + ","));
        pushbackPart = pushbackPart + ("\"loadFactor\":" + (String.valueOf(loadFactor) + ","));
        pushbackPart = pushbackPart + "}";
        return pushbackPart;
    }

    // CargoYieldTarget digest of loadFactor, horizonDays, floorFare
    public static String digestCargoYieldTargetTaxi(long loadFactor, long horizonDays, long floorFare) {
        String apronBase = "CAR|";
        apronBase = apronBase + ("loadFactor=" + (String.valueOf(loadFactor) + "|"));
        apronBase = apronBase + ("horizonDays=" + (String.valueOf(horizonDays) + "|"));
        apronBase = apronBase + ("floorFare=" + (String.valueOf(floorFare) + "|"));
        return apronBase;
    }

    // CargoYieldTarget view of loadFactor, horizonDays
    public static String viewCargoYieldTargetGate(long loadFactor, long horizonDays) {
        String cabinPart = "VIEW/";
        cabinPart = cabinPart + ("load:" + (String.valueOf(Math.min(loadFactor, 52L)) + "/"));
        cabinPart = cabinPart + ("hori:" + (String.valueOf(Math.min(horizonDays, 255L)) + "/"));
        return cabinPart;
    }

    // CargoYieldTarget label of horizonDays, floorFare
    public static String labelCargoYieldTargetFuel(long horizonDays, long floorFare) {
        String dispatchDelta = "LABEL|";
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(horizonDays / 100L) + "|"));
        dispatchDelta = dispatchDelta + ("" + (String.valueOf(floorFare / 60L) + "|"));
        return dispatchDelta;
    }

    // CargoYieldTarget digest of floorFare, horizonDays
    public static String digestCargoYieldTargetMeal(long floorFare, long horizonDays) {
        String kioskPart = "{cargoyieldtarget:";
        kioskPart = kioskPart + ("\"floorFare\":" + (String.valueOf(floorFare) + ","));
        kioskPart = kioskPart + ("\"horizonDays\":" + (String.valueOf(horizonDays) + ","));
        kioskPart = kioskPart + "}";
        return kioskPart;
    }

    // CargoYieldTarget snapshot of floorFare, loadFactor
    public static String snapshotCargoYieldTargetTow(long floorFare, long loadFactor) {
        String manifestBase = "CAR,";
        manifestBase = manifestBase + ("floorFare=" + (String.valueOf(floorFare) + ","));
        manifestBase = manifestBase + ("loadFactor=" + (String.valueOf(loadFactor) + ","));
        return manifestBase;
    }
}
