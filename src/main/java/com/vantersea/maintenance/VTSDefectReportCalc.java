package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** DefectReport Calc layer of the maintenance package. */
public final class VTSDefectReportCalc {
    private VTSDefectReportCalc() {}

    // DefectReport: ancillary revenue share for defectreport
    public static double ancillaryShareDefectReportStand(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 4.0);
    }

    // DefectReport: ancillary revenue share for defectreport
    public static double ancillaryShareDefectReportWeather(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // DefectReport: takeoff mass for defectreport
    public static double takeoffMassKgDefectReportStand(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // DefectReport: turnaround buffer for defectreport
    public static double turnBufferMinDefectReportBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // DefectReport: yield per passenger mile for defectreport
    public static double yieldPerMileDefectReportKiosk(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 5.0);
    }

    // DefectReport: delay compensation for defectreport
    public static double delayCompensationDefectReportDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // DefectReport: ancillary revenue share for defectreport
    public static double ancillaryShareDefectReportLounge(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // DefectReport: ancillary revenue share for defectreport
    public static double ancillaryShareDefectReportGalley(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // DefectReport: ancillary revenue share for defectreport
    public static double ancillaryShareDefectReportStandTail(double ancillaryRevenue, double totalRevenue) {
        return Math.max((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 3.0);
    }

    // DefectReport: trip fuel from burn and taxi rates for defectreport
    public static double tripFuelKgDefectReportPax(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 370621.0);
    }

    // DefectReport: turnaround buffer for defectreport
    public static double turnBufferMinDefectReportTurn(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // DefectReport: load factor percent for defectreport
    public static double loadFactorPctDefectReportTow(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 7.0);
    }

    // DefectReport: turnaround buffer for defectreport
    public static double turnBufferMinDefectReportRamp(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // DefectReport: takeoff mass for defectreport
    public static double takeoffMassKgDefectReportStandTaxi(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // DefectReport: reserve fuel rule for defectreport
    public static double reserveFuelKgDefectReportCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // DefectReport: de-icing fluid need for defectreport
    public static double deiceFluidLitresDefectReportDispatch(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // DefectReport: crew duty hours for defectreport
    public static double crewDutyHoursDefectReportBlock(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }
}
