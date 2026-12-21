package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoContainer Calc layer of the baggagecargo package. */
public final class VTSCargoContainerCalc {
    private VTSCargoContainerCalc() {}

    // CargoContainer: turnaround buffer for cargocontainer
    public static double turnBufferMinCargoContainerConnect(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoContainer: de-icing fluid need for cargocontainer
    public static double deiceFluidLitresCargoContainerBag(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) * 0.95;
    }

    // CargoContainer: reserve fuel rule for cargocontainer
    public static double reserveFuelKgCargoContainerWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoContainer: ancillary revenue share for cargocontainer
    public static double ancillaryShareCargoContainerCargo(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 0.95;
    }

    // CargoContainer: crew duty hours for cargocontainer
    public static double crewDutyHoursCargoContainerWeather(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoContainer: takeoff mass for cargocontainer
    public static double takeoffMassKgCargoContainerCargo(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CargoContainer: takeoff mass for cargocontainer
    public static double takeoffMassKgCargoContainerRamp(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.min(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 241752.0);
    }

    // CargoContainer: de-icing fluid need for cargocontainer
    public static double deiceFluidLitresCargoContainerRadar(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 483818.0);
    }

    // CargoContainer: ancillary revenue share for cargocontainer
    public static double ancillaryShareCargoContainerUplift(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 291856.0);
    }

    // CargoContainer: trip fuel from burn and taxi rates for cargocontainer
    public static double tripFuelKgCargoContainerKiosk(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoContainer: ancillary revenue share for cargocontainer
    public static double ancillaryShareCargoContainerCrew(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoContainer: takeoff mass for cargocontainer
    public static double takeoffMassKgCargoContainerRampUplift(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 5.0);
    }

    // CargoContainer: excess baggage fee for cargocontainer
    public static double bagExcessFeeCargoContainerManifest(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 8.0);
    }

    // CargoContainer: yield per passenger mile for cargocontainer
    public static double yieldPerMileCargoContainerDispatch(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoContainer: takeoff mass for cargocontainer
    public static double takeoffMassKgCargoContainerBelt(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return Math.max(emptyKg + payloadKg + fuelKg - taxiKg * 1.0, 2.0);
    }

    // CargoContainer: turnaround buffer for cargocontainer
    public static double turnBufferMinCargoContainerLoad(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoContainer: ancillary revenue share for cargocontainer
    public static double ancillaryShareCargoContainerMileage(double ancillaryRevenue, double totalRevenue) {
        return ((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) * 1.05;
    }
}
