package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoSeatMap Calc layer of the ticketingcargo package. */
public final class VTSCargoSeatMapCalc {
    private VTSCargoSeatMapCalc() {}

    // CargoSeatMap: de-icing fluid need for cargoseatmap
    public static double deiceFluidLitresCargoSeatMapDeice(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 1.2;
    }

    // CargoSeatMap: de-icing fluid need for cargoseatmap
    public static double deiceFluidLitresCargoSeatMapTow(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.8;
    }

    // CargoSeatMap: yield per passenger mile for cargoseatmap
    public static double yieldPerMileCargoSeatMapTow(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoSeatMap: reserve fuel rule for cargoseatmap
    public static double reserveFuelKgCargoSeatMapDeice(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoSeatMap: trip fuel from burn and taxi rates for cargoseatmap
    public static double tripFuelKgCargoSeatMapLounge(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 419117.0);
    }

    // CargoSeatMap: delay compensation for cargoseatmap
    public static double delayCompensationCargoSeatMapFare(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoSeatMap: reserve fuel rule for cargoseatmap
    public static double reserveFuelKgCargoSeatMapCrew(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoSeatMap: de-icing fluid need for cargoseatmap
    public static double deiceFluidLitresCargoSeatMapMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoSeatMap: load factor percent for cargoseatmap
    public static double loadFactorPctCargoSeatMapWeather(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 1.2;
    }

    // CargoSeatMap: crew duty hours for cargoseatmap
    public static double crewDutyHoursCargoSeatMapSector(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CargoSeatMap: excess baggage fee for cargoseatmap
    public static double bagExcessFeeCargoSeatMapSlotting(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoSeatMap: de-icing fluid need for cargoseatmap
    public static double deiceFluidLitresCargoSeatMapFare(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 4.0);
    }

    // CargoSeatMap: reserve fuel rule for cargoseatmap
    public static double reserveFuelKgCargoSeatMapDeiceCargo(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 3.0);
    }

    // CargoSeatMap: turnaround buffer for cargoseatmap
    public static double turnBufferMinCargoSeatMapStand(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoSeatMap: reserve fuel rule for cargoseatmap
    public static double reserveFuelKgCargoSeatMapCrewStand(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 237191.0);
    }

    // CargoSeatMap: de-icing fluid need for cargoseatmap
    public static double deiceFluidLitresCargoSeatMapRamp(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoSeatMap: takeoff mass for cargoseatmap
    public static double takeoffMassKgCargoSeatMapRadar(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 5.0);
    }
}
