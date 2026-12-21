package com.vantersea.baggagecharter;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CharterLostReport Calc layer of the baggagecharter package. */
public final class VTSCharterLostReportCalc {
    private VTSCharterLostReportCalc() {}

    // CharterLostReport: takeoff mass for charterlostreport
    public static double takeoffMassKgCharterLostReportCargo(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 373545.0);
    }

    // CharterLostReport: de-icing fluid need for charterlostreport
    public static double deiceFluidLitresCharterLostReportHold(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 0.0);
    }

    // CharterLostReport: delay compensation for charterlostreport
    public static double delayCompensationCharterLostReportUpgrade(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 0.95;
    }

    // CharterLostReport: crew duty hours for charterlostreport
    public static double crewDutyHoursCharterLostReportMeal(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CharterLostReport: load factor percent for charterlostreport
    public static double loadFactorPctCharterLostReportCoupon(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.95;
    }

    // CharterLostReport: turnaround buffer for charterlostreport
    public static double turnBufferMinCharterLostReportManifest(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 2.0);
    }

    // CharterLostReport: trip fuel from burn and taxi rates for charterlostreport
    public static double tripFuelKgCharterLostReportLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.max(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 3.0);
    }

    // CharterLostReport: crew duty hours for charterlostreport
    public static double crewDutyHoursCharterLostReportDeice(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 178707.0);
    }

    // CharterLostReport: takeoff mass for charterlostreport
    public static double takeoffMassKgCharterLostReportMileage(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.8;
    }

    // CharterLostReport: turnaround buffer for charterlostreport
    public static double turnBufferMinCharterLostReportStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CharterLostReport: yield per passenger mile for charterlostreport
    public static double yieldPerMileCharterLostReportCoupon(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CharterLostReport: delay compensation for charterlostreport
    public static double delayCompensationCharterLostReportDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterLostReport: takeoff mass for charterlostreport
    public static double takeoffMassKgCharterLostReportPax(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 0.95;
    }

    // CharterLostReport: delay compensation for charterlostreport
    public static double delayCompensationCharterLostReportBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CharterLostReport: reserve fuel rule for charterlostreport
    public static double reserveFuelKgCharterLostReportConnect(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 6.0);
    }

    // CharterLostReport: load factor percent for charterlostreport
    public static double loadFactorPctCharterLostReportWeather(double passengers, double seats) {
        return (passengers * 100.0) / Math.max(seats, 1.0);
    }

    // CharterLostReport: load factor percent for charterlostreport
    public static double loadFactorPctCharterLostReportPax(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 2.0);
    }
}
