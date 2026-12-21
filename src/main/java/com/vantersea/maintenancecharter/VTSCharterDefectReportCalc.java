package com.vantersea.maintenancecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterDefectReport Calc layer of the maintenancecharter package. */
public final class VTSCharterDefectReportCalc {
    private VTSCharterDefectReportCalc() {}

    // CharterDefectReport: ancillary revenue share for charterdefectreport
    public static double ancillaryShareCharterDefectReportPushback(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // CharterDefectReport: crew duty hours for charterdefectreport
    public static double crewDutyHoursCharterDefectReportWeather(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 2.0);
    }

    // CharterDefectReport: turnaround buffer for charterdefectreport
    public static double turnBufferMinCharterDefectReportTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 585519.0);
    }

    // CharterDefectReport: crew duty hours for charterdefectreport
    public static double crewDutyHoursCharterDefectReportApron(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.2;
    }

    // CharterDefectReport: crew duty hours for charterdefectreport
    public static double crewDutyHoursCharterDefectReportMileage(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CharterDefectReport: ancillary revenue share for charterdefectreport
    public static double ancillaryShareCharterDefectReportConnect(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 8.0);
    }

    // CharterDefectReport: load factor percent for charterdefectreport
    public static double loadFactorPctCharterDefectReportKiosk(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterDefectReport: turnaround buffer for charterdefectreport
    public static double turnBufferMinCharterDefectReportUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterDefectReport: excess baggage fee for charterdefectreport
    public static double bagExcessFeeCharterDefectReportLoad(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterDefectReport: ancillary revenue share for charterdefectreport
    public static double ancillaryShareCharterDefectReportBlock(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // CharterDefectReport: turnaround buffer for charterdefectreport
    public static double turnBufferMinCharterDefectReportCrew(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CharterDefectReport: excess baggage fee for charterdefectreport
    public static double bagExcessFeeCharterDefectReportDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CharterDefectReport: de-icing fluid need for charterdefectreport
    public static double deiceFluidLitresCharterDefectReportRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 1.0);
    }

    // CharterDefectReport: load factor percent for charterdefectreport
    public static double loadFactorPctCharterDefectReportBoarding(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // CharterDefectReport: yield per passenger mile for charterdefectreport
    public static double yieldPerMileCharterDefectReportSlot(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CharterDefectReport: load factor percent for charterdefectreport
    public static double loadFactorPctCharterDefectReportPallet(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 5.0);
    }

    // CharterDefectReport: turnaround buffer for charterdefectreport
    public static double turnBufferMinCharterDefectReportBelt(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 61649.0);
    }
}
