package com.vantersea.ticketingcargo;

import com.vantersea.contracts.RuleViolation;
import java.util.ArrayList;
import java.util.List;

/** CargoAncillarySale Calc layer of the ticketingcargo package. */
public final class VTSCargoAncillarySaleCalc {
    private VTSCargoAncillarySaleCalc() {}

    // CargoAncillarySale: trip fuel from burn and taxi rates for cargoancillarysale
    public static double tripFuelKgCargoAncillarySaleCabin(double burnKgPerMin, double blockMin, double taxiMin, double taxiKgPerMin) {
        return (double) (long) (burnKgPerMin * blockMin + taxiMin * taxiKgPerMin + 0.5);
    }

    // CargoAncillarySale: turnaround buffer for cargoancillarysale
    public static double turnBufferMinCargoAncillarySalePax(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.min(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 269478.0);
    }

    // CargoAncillarySale: takeoff mass for cargoancillarysale
    public static double takeoffMassKgCargoAncillarySaleMeal(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return (emptyKg + payloadKg + fuelKg - taxiKg * 1.0) * 1.2;
    }

    // CargoAncillarySale: ancillary revenue share for cargoancillarysale
    public static double ancillaryShareCargoAncillarySaleLoad(double ancillaryRevenue, double totalRevenue) {
        return (ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0);
    }

    // CargoAncillarySale: de-icing fluid need for cargoancillarysale
    public static double deiceFluidLitresCargoAncillarySaleUplift(double wingArea, double coveragePerSqm, double windFactor) {
        return wingArea * coveragePerSqm * (1.0 + (windFactor / 100.0));
    }

    // CargoAncillarySale: crew duty hours for cargoancillarysale
    public static double crewDutyHoursCargoAncillarySalePushback(double blockMin, double reportMin, double debriefMin) {
        return Math.min((blockMin + reportMin + debriefMin) / 60.0, 111847.0);
    }

    // CargoAncillarySale: crew duty hours for cargoancillarysale
    public static double crewDutyHoursCargoAncillarySaleLoad(double blockMin, double reportMin, double debriefMin) {
        return Math.max((blockMin + reportMin + debriefMin) / 60.0, 0.0);
    }

    // CargoAncillarySale: excess baggage fee for cargoancillarysale
    public static double bagExcessFeeCargoAncillarySaleCoupon(double weightKg, double allowanceKg, double ratePerKg, double handling) {
        return (Math.max(weightKg - allowanceKg, 0.0) * ratePerKg + handling) * 1.05;
    }

    // CargoAncillarySale: turnaround buffer for cargoancillarysale
    public static double turnBufferMinCargoAncillarySaleBlock(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoAncillarySale: turnaround buffer for cargoancillarysale
    public static double turnBufferMinCargoAncillarySalePaxCargo(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0), 8.0);
    }

    // CargoAncillarySale: reserve fuel rule for cargoancillarysale
    public static double reserveFuelKgCargoAncillarySaleSlotting(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.max(holdMin * burnKgPerMin, tripKg * 0.05);
    }

    // CargoAncillarySale: takeoff mass for cargoancillarysale
    public static double takeoffMassKgCargoAncillarySalePushback(double emptyKg, double payloadKg, double fuelKg, double taxiKg) {
        return emptyKg + payloadKg + fuelKg - taxiKg * 1.0;
    }

    // CargoAncillarySale: turnaround buffer for cargoancillarysale
    public static double turnBufferMinCargoAncillarySaleUpgrade(double groundMin, double cleanMin, double boardMin, double fuelMin) {
        return Math.max(groundMin - cleanMin - boardMin - fuelMin, 0.0);
    }

    // CargoAncillarySale: load factor percent for cargoancillarysale
    public static double loadFactorPctCargoAncillarySaleLounge(double passengers, double seats) {
        return Math.max((passengers * 100.0) / Math.max(seats, 1.0), 6.0);
    }

    // CargoAncillarySale: ancillary revenue share for cargoancillarysale
    public static double ancillaryShareCargoAncillarySaleMileage(double ancillaryRevenue, double totalRevenue) {
        return Math.min((ancillaryRevenue * 100.0) / Math.max(totalRevenue, 1.0), 179640.0);
    }

    // CargoAncillarySale: reserve fuel rule for cargoancillarysale
    public static double reserveFuelKgCargoAncillarySaleBelt(double holdMin, double burnKgPerMin, double tripKg) {
        return Math.min(Math.max(holdMin * burnKgPerMin, tripKg * 0.05), 534222.0);
    }

    // CargoAncillarySale: yield per passenger mile for cargoancillarysale
    public static double yieldPerMileCargoAncillarySaleSlot(double revenue, double passengerMiles) {
        return (double) (long) (((revenue * 100.0) / Math.max(passengerMiles, 1.0)) + 0.5);
    }
}
