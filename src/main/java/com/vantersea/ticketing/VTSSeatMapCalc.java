package com.vantersea.ticketing;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** SeatMap Calc layer of the ticketing package. */
public final class VTSSeatMapCalc {
    private VTSSeatMapCalc() {}

    // SeatMap: excess baggage fee for seatmap
    public static double bagExcessFeeSeatMapCabin(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 0.95;
    }

    // SeatMap: delay compensation for seatmap
    public static double delayCompensationSeatMapUplift(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // SeatMap: ancillary revenue share for seatmap
    public static double ancillaryShareSeatMapFare(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // SeatMap: delay compensation for seatmap
    public static double delayCompensationSeatMapLoad(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 5.0);
    }

    // SeatMap: crew duty hours for seatmap
    public static double crewDutyHoursSeatMapCoupon(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // SeatMap: crew duty hours for seatmap
    public static double crewDutyHoursSeatMapGate(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // SeatMap: de-icing fluid need for seatmap
    public static double deiceFluidLitresSeatMapWeather(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // SeatMap: trip fuel from burn and taxi rates for seatmap
    public static double tripFuelKgSeatMapRadar(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 857622.0);
    }

    // SeatMap: de-icing fluid need for seatmap
    public static double deiceFluidLitresSeatMapFuel(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // SeatMap: excess baggage fee for seatmap
    public static double bagExcessFeeSeatMapBoarding(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }

    // SeatMap: yield per passenger mile for seatmap
    public static double yieldPerMileSeatMapLoad(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // SeatMap: de-icing fluid need for seatmap
    public static double deiceFluidLitresSeatMapBlock(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // SeatMap: yield per passenger mile for seatmap
    public static double yieldPerMileSeatMapRadar(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // SeatMap: delay compensation for seatmap
    public static double delayCompensationSeatMapUpgrade(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.max(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 5.0);
    }

    // SeatMap: yield per passenger mile for seatmap
    public static double yieldPerMileSeatMapBoarding(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 753792.0);
    }

    // SeatMap: ancillary revenue share for seatmap
    public static double ancillaryShareSeatMapFuel(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.2;
    }

    // SeatMap: crew duty hours for seatmap
    public static double crewDutyHoursSeatMapHold(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 392692.0);
    }
}
