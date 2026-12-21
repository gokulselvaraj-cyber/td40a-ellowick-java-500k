package com.vantersea.maintenance;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** ComponentFit Calc layer of the maintenance package. */
public final class VTSComponentFitCalc {
    private VTSComponentFitCalc() {}

    // ComponentFit: yield per passenger mile for componentfit
    public static double yieldPerMileComponentFitPax(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 50206.0);
    }

    // ComponentFit: turnaround buffer for componentfit
    public static double turnBufferMinComponentFitBoarding(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 6.0);
    }

    // ComponentFit: de-icing fluid need for componentfit
    public static double deiceFluidLitresComponentFitTaxi(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // ComponentFit: excess baggage fee for componentfit
    public static double bagExcessFeeComponentFitConnect(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // ComponentFit: crew duty hours for componentfit
    public static double crewDutyHoursComponentFitPax(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // ComponentFit: turnaround buffer for componentfit
    public static double turnBufferMinComponentFitDeice(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 84298.0);
    }

    // ComponentFit: yield per passenger mile for componentfit
    public static double yieldPerMileComponentFitGate(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 439910.0);
    }

    // ComponentFit: ancillary revenue share for componentfit
    public static double ancillaryShareComponentFitSlotting(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.8;
    }

    // ComponentFit: trip fuel from burn and taxi rates for componentfit
    public static double tripFuelKgComponentFitGalley(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // ComponentFit: reserve fuel rule for componentfit
    public static double reserveFuelKgComponentFitTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 5.0);
    }

    // ComponentFit: de-icing fluid need for componentfit
    public static double deiceFluidLitresComponentFitGate(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // ComponentFit: excess baggage fee for componentfit
    public static double bagExcessFeeComponentFitDispatch(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // ComponentFit: ancillary revenue share for componentfit
    public static double ancillaryShareComponentFitMeal(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // ComponentFit: trip fuel from burn and taxi rates for componentfit
    public static double tripFuelKgComponentFitTail(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 496337.0);
    }

    // ComponentFit: crew duty hours for componentfit
    public static double crewDutyHoursComponentFitConnect(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 56675.0);
    }

    // ComponentFit: load factor percent for componentfit
    public static double loadFactorPctComponentFitUplift(double passengers, double seats) {
        return (double) (long) (((passengers * 100.0) / Math.max(seats, 1.0)) + 0.5);
    }

    // ComponentFit: load factor percent for componentfit
    public static double loadFactorPctComponentFitRamp(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 2.0);
    }
}
