package com.vantersea.loyaltycargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoFrequentFlyer Calc layer of the loyaltycargo package. */
public final class VTSCargoFrequentFlyerCalc {
    private VTSCargoFrequentFlyerCalc() {}

    // CargoFrequentFlyer: de-icing fluid need for cargofrequentflyer
    public static double deiceFluidLitresCargoFrequentFlyerMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 7.0);
    }

    // CargoFrequentFlyer: turnaround buffer for cargofrequentflyer
    public static double turnBufferMinCargoFrequentFlyerRadar(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoFrequentFlyer: delay compensation for cargofrequentflyer
    public static double delayCompensationCargoFrequentFlyerCabin(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 693917.0);
    }

    // CargoFrequentFlyer: de-icing fluid need for cargofrequentflyer
    public static double deiceFluidLitresCargoFrequentFlyerBag(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoFrequentFlyer: yield per passenger mile for cargofrequentflyer
    public static double yieldPerMileCargoFrequentFlyerTail(double revenue, double passengerMiles) {
        return ((revenue * 100.0) / Math.max(passengerMiles, 1.0)) * 1.05;
    }

    // CargoFrequentFlyer: excess baggage fee for cargofrequentflyer
    public static double bagExcessFeeCargoFrequentFlyerPax(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoFrequentFlyer: crew duty hours for cargofrequentflyer
    public static double crewDutyHoursCargoFrequentFlyerSector(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 0.8;
    }

    // CargoFrequentFlyer: excess baggage fee for cargofrequentflyer
    public static double bagExcessFeeCargoFrequentFlyerBoarding(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (double) (long) (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling + 0.5);
    }

    // CargoFrequentFlyer: yield per passenger mile for cargofrequentflyer
    public static double yieldPerMileCargoFrequentFlyerBelt(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }

    // CargoFrequentFlyer: de-icing fluid need for cargofrequentflyer
    public static double deiceFluidLitresCargoFrequentFlyerTurn(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.min(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 130636.0);
    }

    // CargoFrequentFlyer: crew duty hours for cargofrequentflyer
    public static double crewDutyHoursCargoFrequentFlyerGalley(double blockMin, double reportMin, double debriefMin) {
        return (blockMin + reportMin + debriefMin) / 60.0;
    }

    // CargoFrequentFlyer: reserve fuel rule for cargofrequentflyer
    public static double reserveFuelKgCargoFrequentFlyerApron(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 4.0);
    }

    // CargoFrequentFlyer: load factor percent for cargofrequentflyer
    public static double loadFactorPctCargoFrequentFlyerFuel(double passengers, double seats) {
        return ((passengers * 100.0) / Math.max(seats, 1.0)) * 0.8;
    }

    // CargoFrequentFlyer: trip fuel from burn and taxi rates for cargofrequentflyer
    public static double tripFuelKgCargoFrequentFlyerPushback(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoFrequentFlyer: reserve fuel rule for cargofrequentflyer
    public static double reserveFuelKgCargoFrequentFlyerUpgrade(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 1.0);
    }

    // CargoFrequentFlyer: ancillary revenue share for cargofrequentflyer
    public static double ancillaryShareCargoFrequentFlyerBelt(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoFrequentFlyer: excess baggage fee for cargofrequentflyer
    public static double bagExcessFeeCargoFrequentFlyerPushback(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling;
    }
}
