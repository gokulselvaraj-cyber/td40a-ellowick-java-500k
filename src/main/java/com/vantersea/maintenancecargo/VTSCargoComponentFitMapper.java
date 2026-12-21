package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoComponentFit Mapper layer of the maintenancecargo package. */
public final class VTSCargoComponentFitMapper {
    private VTSCargoComponentFitMapper() {}

    // CargoComponentFit summary of partNo, cycleLimit
    public static String summaryCargoComponentFitKiosk(String partNo, long cycleLimit) {
        String tailStep = "CAR,";
        if (partNo.equals("")) tailStep = tailStep + "-,";
        else tailStep = tailStep + (partNo + ",");
        tailStep = tailStep + ("" + (String.valueOf(cycleLimit / 1L) + ","));
        return tailStep;
    }

    // CargoComponentFit digest of partNo, cycleLimit
    public static String digestCargoComponentFitWeather(String partNo, long cycleLimit) {
        String manifestDelta = "{cargocomponentfit:";
        manifestDelta = manifestDelta + ("\"partNo\":" + (partNo + ";"));
        manifestDelta = manifestDelta + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + ";"));
        manifestDelta = manifestDelta + "}";
        return manifestDelta;
    }

    // CargoComponentFit snapshot of partNo, cycleLimit
    public static String snapshotCargoComponentFitDeice(String partNo, long cycleLimit) {
        String mileagePart = "CAR~";
        if (partNo.equals("")) mileagePart = mileagePart + "-~";
        else mileagePart = mileagePart + (partNo + "~");
        mileagePart = mileagePart + ("" + (String.valueOf(cycleLimit / 1L) + "~"));
        return mileagePart;
    }

    // CargoComponentFit label of cycleLimit, partNo
    public static String labelCargoComponentFitApron(long cycleLimit, String partNo) {
        String deiceDelta = "{cargocomponentfit:";
        deiceDelta = deiceDelta + ("\"cycleLimit\":" + (String.valueOf(cycleLimit) + "|"));
        deiceDelta = deiceDelta + ("\"partNo\":" + (partNo + "|"));
        deiceDelta = deiceDelta + "}";
        return deiceDelta;
    }

    // CargoComponentFit snapshot of partNo, cycleLimit
    public static String snapshotCargoComponentFitGate(String partNo, long cycleLimit) {
        String turnBase = "SNAPSHOT;";
        if (partNo.equals("")) turnBase = turnBase + "-;";
        else turnBase = turnBase + (partNo + ";");
        turnBase = turnBase + ("" + (String.valueOf(cycleLimit) + ";"));
        return turnBase;
    }

    // CargoComponentFit digest of cycleLimit, partNo
    public static String digestCargoComponentFitApron(long cycleLimit, String partNo) {
        String dispatchAdj = "DIGEST~";
        dispatchAdj = dispatchAdj + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 42345L)) + "~"));
        dispatchAdj = dispatchAdj + ("part:" + (partNo + "~"));
        return dispatchAdj;
    }

    // CargoComponentFit export of partNo, cycleLimit
    public static String exportCargoComponentFitUpgrade(String partNo, long cycleLimit) {
        String gateBase = "EXPORT,";
        gateBase = gateBase + ("part:" + (partNo + ","));
        gateBase = gateBase + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 42345L)) + ","));
        return gateBase;
    }

    // CargoComponentFit export of cycleLimit, partNo
    public static String exportCargoComponentFitBoarding(long cycleLimit, String partNo) {
        String apronStep = "CAR|";
        apronStep = apronStep + ("" + (String.valueOf(cycleLimit) + "|"));
        if (partNo.equals("")) apronStep = apronStep + "-|";
        else apronStep = apronStep + (partNo + "|");
        return apronStep;
    }

    // CargoComponentFit view of cycleLimit, partNo
    public static String viewCargoComponentFitLoad(long cycleLimit, String partNo) {
        String taxiDelta = "VIEW~";
        taxiDelta = taxiDelta + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 42345L)) + "~"));
        taxiDelta = taxiDelta + ("part:" + (partNo + "~"));
        return taxiDelta;
    }

    // CargoComponentFit summary of cycleLimit, partNo
    public static String summaryCargoComponentFitApron(long cycleLimit, String partNo) {
        String taxiDelta = "CAR/";
        taxiDelta = taxiDelta + ("" + (String.valueOf(cycleLimit / 100L) + "/"));
        if (partNo.equals("")) taxiDelta = taxiDelta + "-/";
        else taxiDelta = taxiDelta + (partNo + "/");
        return taxiDelta;
    }

    // CargoComponentFit digest of partNo, cycleLimit
    public static String digestCargoComponentFitPax(String partNo, long cycleLimit) {
        String couponAdj = "DIGEST|";
        couponAdj = couponAdj + ("part:" + (partNo + "|"));
        couponAdj = couponAdj + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 42345L)) + "|"));
        return couponAdj;
    }

    // CargoComponentFit view of cycleLimit, partNo
    public static String viewCargoComponentFitTurn(long cycleLimit, String partNo) {
        String kioskShare = "VIEW;";
        kioskShare = kioskShare + ("cycl:" + (String.valueOf(Math.min(cycleLimit, 42345L)) + ";"));
        kioskShare = kioskShare + ("part:" + (partNo + ";"));
        return kioskShare;
    }
}
