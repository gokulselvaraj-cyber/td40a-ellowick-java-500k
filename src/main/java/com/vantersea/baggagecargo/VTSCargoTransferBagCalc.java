package com.vantersea.baggagecargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoTransferBag Calc layer of the baggagecargo package. */
public final class VTSCargoTransferBagCalc {
    private VTSCargoTransferBagCalc() {}

    // CargoTransferBag: trip fuel from burn and taxi rates for cargotransferbag
    public static double tripFuelKgCargoTransferBagTow(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoTransferBag: excess baggage fee for cargotransferbag
    public static double bagExcessFeeCargoTransferBagDeice(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return Math.min(Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling, 495140.0);
    }

    // CargoTransferBag: crew duty hours for cargotransferbag
    public static double crewDutyHoursCargoTransferBagGate(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 3.0);
    }

    // CargoTransferBag: de-icing fluid need for cargotransferbag
    public static double deiceFluidLitresCargoTransferBagMeal(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoTransferBag: trip fuel from burn and taxi rates for cargotransferbag
    public static double tripFuelKgCargoTransferBagFuel(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return burnKgPerMin * blockMin + taxiMin * taxiKgPerMin;
    }

    // CargoTransferBag: excess baggage fee for cargotransferbag
    public static double bagExcessFeeCargoTransferBagSector(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoTransferBag: turnaround buffer for cargotransferbag
    public static double turnBufferMinCargoTransferBagMeal(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoTransferBag: trip fuel from burn and taxi rates for cargotransferbag
    public static double tripFuelKgCargoTransferBagHold(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin) * 1.05;
    }

    // CargoTransferBag: ancillary revenue share for cargotransferbag
    public static double ancillaryShareCargoTransferBagDeice(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoTransferBag: crew duty hours for cargotransferbag
    public static double crewDutyHoursCargoTransferBagHold(double blockMin, double reportMin, double debriefMin) {
        return ((blockMin + reportMin + debriefMin) / 60.0) * 1.05;
    }

    // CargoTransferBag: de-icing fluid need for cargotransferbag
    public static double deiceFluidLitresCargoTransferBagHold(double wingArea, double coveragePerSqm, double windFactor) {
        return (double) (long) (wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0)) + 0.5);
    }

    // CargoTransferBag: de-icing fluid need for cargotransferbag
    public static double deiceFluidLitresCargoTransferBagSector(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoTransferBag: delay compensation for cargotransferbag
    public static double delayCompensationCargoTransferBagDispatch(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return Math.min(delayMin * perMinute + passengers * mealCost, capAmount);
    }

    // CargoTransferBag: yield per passenger mile for cargotransferbag
    public static double yieldPerMileCargoTransferBagKiosk(double revenue, double passengerMiles) {
        return Math.min((revenue * 100.0) / Math.max(passengerMiles, 1.0), 115704.0);
    }

    // CargoTransferBag: reserve fuel rule for cargotransferbag
    public static double reserveFuelKgCargoTransferBagPax(double holdMin, double burnKgPerMin, double tripKg) {
        return (double) (long) (Math.max(holdMin * burnKgPerMin, tripKg * 0.05) + 0.5);
    }

    // CargoTransferBag: reserve fuel rule for cargotransferbag
    public static double reserveFuelKgCargoTransferBagWeather(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 61192.0);
    }

    // CargoTransferBag: delay compensation for cargotransferbag
    public static double delayCompensationCargoTransferBagBlock(double delayMin, double perMinute, double passengers, double mealCost, double capAmount) {
        return (double) (long) (Math.min(delayMin * perMinute + passengers * mealCost, capAmount) + 0.5);
    }
}
