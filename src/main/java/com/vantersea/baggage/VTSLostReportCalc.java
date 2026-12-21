package com.vantersea.baggage;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** LostReport Calc layer of the baggage package. */
public final class VTSLostReportCalc {
    private VTSLostReportCalc() {}

    // LostReport: yield per passenger mile for lostreport
    public static double yieldPerMileLostReportBoarding(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 540345.0);
    }

    // LostReport: excess baggage fee for lostreport
    public static double bagExcessFeeLostReportSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 4.0);
    }

    // LostReport: turnaround buffer for lostreport
    public static double turnBufferMinLostReportFuel(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 3.0);
    }

    // LostReport: de-icing fluid need for lostreport
    public static double deiceFluidLitresLostReportApron(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 580854.0);
    }

    // LostReport: delay compensation for lostreport
    public static double delayCompensationLostReportLounge(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 3.0);
    }

    // LostReport: ancillary revenue share for lostreport
    public static double ancillaryShareLostReportUplift(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 551928.0);
    }

    // LostReport: ancillary revenue share for lostreport
    public static double ancillaryShareLostReportTaxi(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // LostReport: delay compensation for lostreport
    public static double delayCompensationLostReportDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // LostReport: crew duty hours for lostreport
    public static double crewDutyHoursLostReportRadar(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // LostReport: takeoff mass for lostreport
    public static double takeoffMassKgLostReportMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 9.0);
    }

    // LostReport: takeoff mass for lostreport
    public static double takeoffMassKgLostReportSlot(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // LostReport: delay compensation for lostreport
    public static double delayCompensationLostReportBelt(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }

    // LostReport: crew duty hours for lostreport
    public static double crewDutyHoursLostReportReroute(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // LostReport: de-icing fluid need for lostreport
    public static double deiceFluidLitresLostReportBoarding(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.05;
    }

    // LostReport: ancillary revenue share for lostreport
    public static double ancillaryShareLostReportTaxiGate(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 690968.0);
    }

    // LostReport: turnaround buffer for lostreport
    public static double turnBufferMinLostReportHangar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) * 1.2;
    }

    // LostReport: delay compensation for lostreport
    public static double delayCompensationLostReportPushback(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.8;
    }
}
