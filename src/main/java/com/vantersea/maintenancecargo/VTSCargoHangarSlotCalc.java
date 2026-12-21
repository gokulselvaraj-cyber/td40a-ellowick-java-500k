package com.vantersea.maintenancecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoHangarSlot Calc layer of the maintenancecargo package. */
public final class VTSCargoHangarSlotCalc {
    private VTSCargoHangarSlotCalc() {}

    // CargoHangarSlot: ancillary revenue share for cargohangarslot
    public static double ancillaryShareCargoHangarSlotHangar(double ancillaryRevenue, double totalRevenue) {
        return (double) (long) (((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0)) + 0.5);
    }

    // CargoHangarSlot: yield per passenger mile for cargohangarslot
    public static double yieldPerMileCargoHangarSlotSlot(double revenue, double passengerMiles) {
        return Math.max((revenue * 100.0) / Math.max(passengerMiles, 1.0), 5.0);
    }

    // CargoHangarSlot: de-icing fluid need for cargohangarslot
    public static double deiceFluidLitresCargoHangarSlotKiosk(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoHangarSlot: ancillary revenue share for cargohangarslot
    public static double ancillaryShareCargoHangarSlotMeal(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 631440.0);
    }

    // CargoHangarSlot: reserve fuel rule for cargohangarslot
    public static double reserveFuelKgCargoHangarSlotWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoHangarSlot: trip fuel from burn and taxi rates for cargohangarslot
    public static double tripFuelKgCargoHangarSlotUplift(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return Math.min(burnKgPerMin * blockMin + taxiMin * taxiKgPerMin, 26348.0);
    }

    // CargoHangarSlot: de-icing fluid need for cargohangarslot
    public static double deiceFluidLitresCargoHangarSlotMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoHangarSlot: crew duty hours for cargohangarslot
    public static double crewDutyHoursCargoHangarSlotBoarding(double blockMin, double reportMin, double debriefMin) {
        return (double) (long) (((blockMin + reportMin + debriefMin) / 60.0) + 0.5);
    }

    // CargoHangarSlot: reserve fuel rule for cargohangarslot
    public static double reserveFuelKgCargoHangarSlotBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoHangarSlot: de-icing fluid need for cargohangarslot
    public static double deiceFluidLitresCargoHangarSlotUpgrade(double wingArea, double coveragePerSqm, double windFactor) {
        return Math.max(wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)), 5.0);
    }

    // CargoHangarSlot: turnaround buffer for cargohangarslot
    public static double turnBufferMinCargoHangarSlotConnect(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return (double) (long) (Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0) + 0.5);
    }

    // CargoHangarSlot: yield per passenger mile for cargohangarslot
    public static double yieldPerMileCargoHangarSlotFare(double revenue, double passengerMiles) {
        return (revenue * 100.0) / Math.max(passengerMiles, 1.0);
    }

    // CargoHangarSlot: delay compensation for cargohangarslot
    public static double delayCompensationCargoHangarSlotStand(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount) * 1.2;
    }

    // CargoHangarSlot: delay compensation for cargohangarslot
    public static double delayCompensationCargoHangarSlotTow(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(Math.min(delayMin * perMinute + passengers * mealCost, capAmount), 698203.0);
    }

    // CargoHangarSlot: reserve fuel rule for cargohangarslot
    public static double reserveFuelKgCargoHangarSlotWeatherTurn(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoHangarSlot: reserve fuel rule for cargohangarslot
    public static double reserveFuelKgCargoHangarSlotStand(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoHangarSlot: reserve fuel rule for cargohangarslot
    public static double reserveFuelKgCargoHangarSlotTail(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }
}
